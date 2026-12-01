package age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.AI.AI_NeighProvinces;
import age.of.civilizations2.jakowski.lukasz.AI.Province.AI_ProvinceInfo_War;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Construction.ConstructionType;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy_AtWar;
import java.util.ArrayList;
import java.util.List;

public class CivArmyMission_NavalInvasion extends CivArmyMission {
   private int iCivID;
   public int moveArmyInNextXTurns = 1;
   public int numOfUnitsMoved = 0;

   public CivArmyMission_NavalInvasion(int nCivID, int fromProvinceID, int toProvinceID) {
      this.iProvinceID = fromProvinceID;
      this.toProvinceID = toProvinceID;
      this.MISSION_ID = -1;
      this.iCivID = nCivID;
      this.MISSION_TYPE = CivArmyMission_Type.NAVAL_INVASION;
      this.TURN_ID = GameCalendar.TURNID;
      this.iObsolete = 10;
      this.iArmy = (int)(CFG.core.getProv(fromProvinceID).getArmyCivID1(nCivID) * (0.685F + CFG.oR.nextInt(25) / 100.0F));
   }

   @Override
   public boolean canMakeAction(int nCivID, int iTurnsLeft) {
      return true;
   }

   @Override
   public boolean action(int nCivID) {
      return GameValues.gvAiWar.USE_NEW_NAVAL_INVASION ? this.actionMission_New(nCivID) : this.actionMission_Old(nCivID);
   }

   public boolean actionMission_New(int nCivID) {
      if (!CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(this.toProvinceID).getCivId())) {
         if (!CFG.core.getCivsAreAllied(nCivID, CFG.core.getProv(this.toProvinceID).getCivId())) {
            this.iObsolete = 0;
            return true;
         }

         if (!CFG.core
            .getCiv(CFG.core.getProv(this.toProvinceID).getCivId())
            .getCivRegion(CFG.core.getProv(this.toProvinceID).getCivRegionID())
            .checkRegionBordersWithEnemy(nCivID)) {
            this.iObsolete = 0;
            return true;
         }
      }

      if (CFG.core.getProv(this.iProvinceID).getBordersWithEnemy()) {
         this.iObsolete = 0;
         return true;
      }

      if (CFG.core
         .getCiv(CFG.core.getProv(this.iProvinceID).getCivId())
         .getCivRegion(CFG.core.getProv(this.iProvinceID).getCivRegionID())
         .checkRegionBordersWithEnemy(nCivID)) {
         this.iObsolete = 0;
         return true;
      }

      if (CFG.core.getCiv(nCivID).getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE) {
         return false;
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfPort() <= 0 || this.action_BuildPort(this.iProvinceID, this.toProvinceID)) {
         if (CFG.core.getProv(this.iProvinceID).getArmyCivID1(nCivID) > 0 && this.moveArmyInNextXTurns-- <= 0) {
            RegroupArmy_AtWar tryRegroupArmy = new RegroupArmy_AtWar(nCivID, this.iProvinceID, this.toProvinceID);
            if (tryRegroupArmy.getRouteSize() <= 0) {
               this.iObsolete = 0;
               return true;
            }

            int tArmyToRecruit_PRE = CFG.core.getProv(this.iProvinceID).getArmyCivID1(nCivID);
            int enemyArmy = 0;
            if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(this.toProvinceID).getCivId())) {
               for (int i = 0;
                  i
                     < CFG.core
                        .getCiv(CFG.core.getProv(this.toProvinceID).getCivId())
                        .getCivRegion(CFG.core.getProv(this.toProvinceID).getCivRegionID())
                        .getProvincesSize();
                  i++
               ) {
                  enemyArmy += CFG.core
                     .getProvinceArmy(
                        CFG.core
                           .getCiv(CFG.core.getProv(this.toProvinceID).getCivId())
                           .getCivRegion(CFG.core.getProv(this.toProvinceID).getCivRegionID())
                           .getProvince(i)
                     );
               }
            } else if (!CFG.core
               .getCiv(CFG.core.getProv(this.toProvinceID).getCivId())
               .getCivRegion(CFG.core.getProv(this.toProvinceID).getCivRegionID())
               .checkRegionBordersWithEnemy(nCivID)) {
               this.iObsolete = 0;
               return true;
            }

            if (enemyArmy * 0.675F > CFG.core.getCiv(nCivID).getNumberOfUnits()) {
               this.moveArmyInNextXTurns = Math.max(this.moveArmyInNextXTurns, 3);
               this.action_RecruitArmy(nCivID);
               return false;
            }

            if (enemyArmy * 0.575F > tArmyToRecruit_PRE + this.numOfUnitsMoved) {
               this.moveArmyInNextXTurns = Math.max(this.moveArmyInNextXTurns, 3);
               this.action_RecruitArmy(nCivID);
               return false;
            }

            if (CFG.core.getProv(this.iProvinceID).isOccupied()) {
               tArmyToRecruit_PRE = CFG.core.getProv(this.iProvinceID).getArmyCivID1(nCivID);
            } else {
               if (tArmyToRecruit_PRE > enemyArmy * 1.175F) {
                  if ((float)CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).getGold()
                        + Math.max(0.0F, CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).iBudget * 1.5F)
                     > 0.0F) {
                     if (tArmyToRecruit_PRE
                        > (float)(
                              enemyArmy
                                 + CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).getGold()
                                    / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                           )
                           * 1.175F) {
                        tArmyToRecruit_PRE = (int)Math.min(
                           tArmyToRecruit_PRE,
                           GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                 + CFG.oR.nextInt(GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * 4)
                              + Math.ceil(
                                 (
                                       enemyArmy
                                          + (
                                                (float)CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).getGold()
                                                   + Math.max(0.0F, CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).iBudget * 1.5F)
                                             )
                                             / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                    )
                                    * 1.175F
                                    * (1.745F + CFG.oR.nextInt(925) / 1000.0F)
                              )
                        );
                     }
                  } else {
                     tArmyToRecruit_PRE = (int)Math.min(
                        tArmyToRecruit_PRE, 5 + CFG.oR.nextInt(10) + Math.ceil(enemyArmy * (1.745F + CFG.oR.nextInt(925) / 1000.0F))
                     );
                  }
               }

               if (tArmyToRecruit_PRE > CFG.core.getCiv(nCivID).getNumberOfUnits() * (0.725F + CFG.oR.nextInt(105) / 1000.0F)) {
                  tArmyToRecruit_PRE = (int)(CFG.core.getCiv(nCivID).getNumberOfUnits() * (0.725F + CFG.oR.nextInt(105) / 1000.0F));
                  this.action_RecruitArmy(nCivID);
               }

               if (CFG.core.getCiv(nCivID).getBordersWithEnemy() == 0
                  && CFG.core.getProv(this.iProvinceID).getCivId() == nCivID
                  && CFG.core.getProv(this.toProvinceID).getCivId() != nCivID) {
                  tArmyToRecruit_PRE = (int)Math.ceil(tArmyToRecruit_PRE * (0.46F + CFG.oR.nextInt(33) / 100.0F));
               }
            }

            if (tryRegroupArmy.getRouteSize() == 1) {
               if (CFG.gameAction.moveArmyAction(this.iProvinceID, this.toProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                  this.moveArmyInNextXTurns = 3;
                  this.numOfUnitsMoved += tArmyToRecruit_PRE;
                  CFG.core.getCiv(nCivID).civGD.iNextPossibleNavalInvasionTurnID = GameCalendar.TURNID
                     + GameValues.gvAiWar.NAVAL_INVASION_DELAY_MIN_TURNS
                     + CFG.oR.nextInt(GameValues.gvAiWar.NAVAL_INVASION_DELAY_RANDOM_TURNS)
                     + (GameValues.gvAiWar.ENABLE_NAVAL_INVASION_DELAY_DISTANCE ? tryRegroupArmy.getRouteSize() : 0);
                  this.iObsolete = 0;
                  return true;
               }

               this.moveArmyInNextXTurns = 1;
            } else if (CFG.gameAction.moveArmyAction(this.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false)) {
               tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
               tryRegroupArmy.removeRoute(0);
               tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
               CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
               this.moveArmyInNextXTurns = 3;
               this.numOfUnitsMoved += tArmyToRecruit_PRE;
               CFG.core.getCiv(nCivID).civGD.iNextPossibleNavalInvasionTurnID = GameCalendar.TURNID
                  + GameValues.gvAiWar.NAVAL_INVASION_DELAY_MIN_TURNS
                  + CFG.oR.nextInt(GameValues.gvAiWar.NAVAL_INVASION_DELAY_RANDOM_TURNS)
                  + (GameValues.gvAiWar.ENABLE_NAVAL_INVASION_DELAY_DISTANCE ? tryRegroupArmy.getRouteSize() : 0);
               this.iObsolete = 0;
               return true;
            }
         }

         this.action_RecruitArmy(nCivID);
         if (CFG.core.getCiv(nCivID).getMovemPoints()
               >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT
                  + CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE
            && this.iObsolete > 1) {
            List<AI_NeighProvinces> listOfPossibleProvinces = CFG.oAI
               .getAllNeighboringProvincesInRange_Regroup_ForNavalInvasion(this.iProvinceID, nCivID, this.iObsolete, new ArrayList<>(), new ArrayList<>());
            if (!listOfPossibleProvinces.isEmpty()) {
               while (
                  CFG.core.getCiv(nCivID).getMovemPoints()
                        >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT
                           + CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE
                     && listOfPossibleProvinces.size() > 0
               ) {
                  int iBestID = 0;

                  for (int i = listOfPossibleProvinces.size() - 1; i > 0; i--) {
                     if (CFG.core.getProv(listOfPossibleProvinces.get(i).iProvinceID).getArmyCivID1(nCivID)
                        > CFG.core.getProv(listOfPossibleProvinces.get(iBestID).iProvinceID).getArmyCivID1(nCivID)) {
                        iBestID = i;
                     }
                  }

                  int tArmyToRecruit_PRE = CFG.core.getProv(listOfPossibleProvinces.get(iBestID).iProvinceID).getArmyCivID1(nCivID)
                     - CFG.core.getCiv(nCivID).civGD.civPlans.haveMission_Army(listOfPossibleProvinces.get(iBestID).iProvinceID);
                  if (tArmyToRecruit_PRE > 0) {
                     RegroupArmy tryRegroupArmy = new RegroupArmy(nCivID, listOfPossibleProvinces.get(iBestID).iProvinceID, this.iProvinceID);
                     if (tryRegroupArmy.getRouteSize() > 0) {
                        if (tryRegroupArmy.getRouteSize() == 1) {
                           if (!CFG.gameAction
                              .moveArmyAction(listOfPossibleProvinces.get(iBestID).iProvinceID, this.iProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                           }
                        } else if (CFG.gameAction
                           .moveArmyAction(
                              listOfPossibleProvinces.get(iBestID).iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false
                           )) {
                           tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                           tryRegroupArmy.removeRoute(0);
                           tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
                           CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                        }
                     }
                  }

                  listOfPossibleProvinces.remove(iBestID);
               }
            }
         }
      }

      this.iArmy = (int)(CFG.core.getProv(this.iProvinceID).getArmyCivID1(nCivID) * (0.685F + CFG.oR.nextInt(25) / 100.0F));
      return false;
   }

   public boolean actionMission_Old(int nCivID) {
      if (!CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(this.toProvinceID).getCivId())) {
         if (!CFG.core.getCivsAreAllied(nCivID, CFG.core.getProv(this.toProvinceID).getCivId())) {
            this.iObsolete = 0;
            return true;
         }

         if (!CFG.core
            .getCiv(CFG.core.getProv(this.toProvinceID).getCivId())
            .getCivRegion(CFG.core.getProv(this.toProvinceID).getCivRegionID())
            .checkRegionBordersWithEnemy(nCivID)) {
            this.iObsolete = 0;
            return true;
         }
      }

      if (CFG.core.getProv(this.iProvinceID).getBordersWithEnemy()) {
         this.iObsolete = 0;
         return true;
      }

      if (CFG.core
         .getCiv(CFG.core.getProv(this.iProvinceID).getCivId())
         .getCivRegion(CFG.core.getProv(this.iProvinceID).getCivRegionID())
         .checkRegionBordersWithEnemy(nCivID)) {
         this.iObsolete = 0;
         return true;
      }

      if (CFG.core.getCiv(nCivID).getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE * 2.5F) {
         return false;
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfPort() <= 0 || this.action_BuildPort(this.iProvinceID, this.toProvinceID)) {
         if (CFG.core.getProv(this.iProvinceID).getArmyCivID1(nCivID) > 0 && this.moveArmyInNextXTurns-- <= 0) {
            RegroupArmy_AtWar tryRegroupArmy = new RegroupArmy_AtWar(nCivID, this.iProvinceID, this.toProvinceID);
            if (tryRegroupArmy.getRouteSize() <= 0) {
               this.iObsolete = 0;
               return true;
            }

            int tArmyToRecruit_PRE = CFG.core.getProv(this.iProvinceID).getArmyCivID1(nCivID);
            int enemyArmy = 0;
            if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(this.toProvinceID).getCivId())) {
               for (int i = 0;
                  i
                     < CFG.core
                        .getCiv(CFG.core.getProv(this.toProvinceID).getCivId())
                        .getCivRegion(CFG.core.getProv(this.toProvinceID).getCivRegionID())
                        .getProvincesSize();
                  i++
               ) {
                  enemyArmy += CFG.core
                     .getProvinceArmy(
                        CFG.core
                           .getCiv(CFG.core.getProv(this.toProvinceID).getCivId())
                           .getCivRegion(CFG.core.getProv(this.toProvinceID).getCivRegionID())
                           .getProvince(i)
                     );
               }
            } else if (!CFG.core
               .getCiv(CFG.core.getProv(this.toProvinceID).getCivId())
               .getCivRegion(CFG.core.getProv(this.toProvinceID).getCivRegionID())
               .checkRegionBordersWithEnemy(nCivID)) {
               this.iObsolete = 0;
               return true;
            }

            if (enemyArmy * 0.825F > CFG.core.getCiv(nCivID).getNumberOfUnits()) {
               this.moveArmyInNextXTurns = Math.max(this.moveArmyInNextXTurns, 3);
               return false;
            }

            if (enemyArmy * 0.915F > tArmyToRecruit_PRE + this.numOfUnitsMoved) {
               this.moveArmyInNextXTurns = Math.max(this.moveArmyInNextXTurns, 3);
               return false;
            }

            if (tArmyToRecruit_PRE > enemyArmy * 1.175F) {
               if ((float)CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).getGold()
                     + Math.max(0.0F, CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).iBudget * 1.5F)
                  > 0.0F) {
                  if (tArmyToRecruit_PRE
                     > (float)(
                           enemyArmy
                              + CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).getGold()
                                 / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                        )
                        * 1.175F) {
                     tArmyToRecruit_PRE = (int)Math.min(
                        tArmyToRecruit_PRE,
                        GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                              + CFG.oR.nextInt(GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * 4)
                           + Math.ceil(
                              (
                                    enemyArmy
                                       + (
                                             (float)CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).getGold()
                                                + Math.max(0.0F, CFG.core.getCiv(CFG.core.getProv(this.toProvinceID).getCivId()).iBudget * 1.5F)
                                          )
                                          / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                 )
                                 * 1.175F
                                 * (1.745F + CFG.oR.nextInt(925) / 1000.0F)
                           )
                     );
                  }
               } else {
                  tArmyToRecruit_PRE = (int)Math.min(
                     tArmyToRecruit_PRE, 5 + CFG.oR.nextInt(10) + Math.ceil(enemyArmy * (1.745F + CFG.oR.nextInt(925) / 1000.0F))
                  );
               }
            }

            if (tArmyToRecruit_PRE > CFG.core.getCiv(nCivID).getNumberOfUnits() * (0.525F + CFG.oR.nextInt(150) / 1000.0F)) {
               tArmyToRecruit_PRE = (int)((CFG.core.getCiv(nCivID).getNumberOfUnits() - this.numOfUnitsMoved) * (0.525F + CFG.oR.nextInt(150) / 1000.0F));
               if (tArmyToRecruit_PRE <= 0) {
                  this.moveArmyInNextXTurns = 6 + tryRegroupArmy.getRouteSize();
                  this.iArmy = 0;
                  return false;
               }
            } else if (tArmyToRecruit_PRE + this.numOfUnitsMoved > CFG.core.getCiv(nCivID).getNumberOfUnits() * 0.525F) {
               this.moveArmyInNextXTurns = 5 + tryRegroupArmy.getRouteSize();
               this.iArmy = 0;
               return false;
            }

            if (CFG.core.getCiv(nCivID).getBordersWithEnemy() == 0
               && CFG.core.getProv(this.iProvinceID).getCivId() == nCivID
               && CFG.core.getProv(this.toProvinceID).getCivId() != nCivID) {
               tArmyToRecruit_PRE = (int)Math.ceil(tArmyToRecruit_PRE * (0.46F + CFG.oR.nextInt(33) / 100.0F));
            }

            if (tryRegroupArmy.getRouteSize() == 1) {
               if (CFG.gameAction.moveArmyAction(this.iProvinceID, this.toProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                  this.moveArmyInNextXTurns = 3;
                  this.numOfUnitsMoved += tArmyToRecruit_PRE;
                  CFG.core.getCiv(nCivID).civGD.iNextPossibleNavalInvasionTurnID = GameCalendar.TURNID + 4 + tryRegroupArmy.getRouteSize() + CFG.oR.nextInt(14);
                  this.iObsolete = 0;
                  return true;
               }

               this.moveArmyInNextXTurns = 1;
            } else if (CFG.gameAction.moveArmyAction(this.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false)) {
               tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
               tryRegroupArmy.removeRoute(0);
               tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
               CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
               this.moveArmyInNextXTurns = 3;
               this.numOfUnitsMoved += tArmyToRecruit_PRE;
               CFG.core.getCiv(nCivID).civGD.iNextPossibleNavalInvasionTurnID = GameCalendar.TURNID + 4 + tryRegroupArmy.getRouteSize() + CFG.oR.nextInt(14);
               this.iObsolete = 0;
               return true;
            }
         }

         this.action_RecruitArmy(nCivID);
         if (CFG.core.getCiv(nCivID).getMovemPoints()
               >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT
                  + CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE
            && this.iObsolete > 1) {
            List<AI_NeighProvinces> listOfPossibleProvinces = CFG.oAI
               .getAllNeighboringProvincesInRange_Regroup_ForNavalInvasion(this.iProvinceID, nCivID, this.iObsolete, new ArrayList<>(), new ArrayList<>());
            if (listOfPossibleProvinces.size() > 0) {
               while (
                  CFG.core.getCiv(nCivID).getMovemPoints()
                        >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT
                           + CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE
                     && listOfPossibleProvinces.size() > 0
               ) {
                  int iBestID = 0;

                  for (int i = listOfPossibleProvinces.size() - 1; i > 0; i--) {
                     if (CFG.core.getProv(listOfPossibleProvinces.get(i).iProvinceID).getArmyCivID1(nCivID)
                        > CFG.core.getProv(listOfPossibleProvinces.get(iBestID).iProvinceID).getArmyCivID1(nCivID)) {
                        iBestID = i;
                     }
                  }

                  int tArmyToRecruit_PRE = CFG.core.getProv(listOfPossibleProvinces.get(iBestID).iProvinceID).getArmyCivID1(nCivID)
                     - CFG.core.getCiv(nCivID).civGD.civPlans.haveMission_Army(listOfPossibleProvinces.get(iBestID).iProvinceID);
                  if (tArmyToRecruit_PRE > 0) {
                     RegroupArmy tryRegroupArmy = new RegroupArmy(nCivID, listOfPossibleProvinces.get(iBestID).iProvinceID, this.iProvinceID);
                     if (tryRegroupArmy.getRouteSize() > 0) {
                        if (tryRegroupArmy.getRouteSize() == 1) {
                           if (!CFG.gameAction
                              .moveArmyAction(listOfPossibleProvinces.get(iBestID).iProvinceID, this.iProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                           }
                        } else if (CFG.gameAction
                           .moveArmyAction(
                              listOfPossibleProvinces.get(iBestID).iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false
                           )) {
                           tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                           tryRegroupArmy.removeRoute(0);
                           tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
                           CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                        }
                     }
                  }

                  listOfPossibleProvinces.remove(iBestID);
               }
            }
         }
      }

      this.iArmy = (int)(CFG.core.getProv(this.iProvinceID).getArmyCivID1(nCivID) * (0.685F + CFG.oR.nextInt(25) / 100.0F));
      return false;
   }

   public final boolean action_RecruitArmy(int nCivID) {
      if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(this.iCivID).getIdeology()).COST_OF_RECRUIT <= CFG.core.getCiv(this.iCivID).getMovemPoints()) {
         List<AI_ProvinceInfo_War> nProvinces = new ArrayList<>();
         nProvinces.add(new AI_ProvinceInfo_War(this.iProvinceID, 100, true));
         CFG.oAI.getAIStyle(CFG.core.getCiv(nCivID).getAIStyleID()).moveAtWar_Recruit(nCivID, nProvinces, new ArrayList<>(), true);
      }

      return true;
   }

   public final boolean action_BuildPort(int nFromProvinceID, int toProvinceID) {
      if (CFG.core.getProv(nFromProvinceID).getLvlOfPort() == 0) {
         if (CFG.core.getProv(nFromProvinceID).getCivId() == this.iCivID) {
            if (CFG.core.getCiv(this.iCivID).isInConstruction(nFromProvinceID, ConstructionType.PORT) == 0) {
               if (BuildingsManager.constructPort(nFromProvinceID, this.iCivID)) {
                  this.iObsolete = 10;
                  return false;
               } else {
                  this.lockTreasury_Port(nFromProvinceID);
                  return false;
               }
            } else {
               return false;
            }
         } else {
            this.iObsolete = 0;
            return false;
         }
      } else {
         return true;
      }
   }

   public final void lockTreasury_Port(int nProvinceID) {
      int colonizeCost = (int)(BuildingsManager.getPort_BuildCost(CFG.core.getProv(nProvinceID).getLvlOfPort() + 1, nProvinceID) * 1.05F);
      CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = Math.max(CFG.core.getCiv(this.iCivID).civGD.iLockTreasury, colonizeCost);
      if (CFG.core.getCiv(this.iCivID).iBudget > 0 && CFG.core.getCiv(this.iCivID).getGold() > 0L && CFG.core.getCiv(this.iCivID).getGold() < colonizeCost) {
      }
   }
}
