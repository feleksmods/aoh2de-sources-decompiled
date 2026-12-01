package age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.AI.AI_NeighProvinces;
import age.of.civilizations2.jakowski.lukasz.AI.AI_NeighProvinces_Army;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy;
import java.util.ArrayList;
import java.util.List;

public class CivArmyMission_ExpandNeutralProvince extends CivArmyMission {
   private int iCivID;
   private int iConquerProvinceID;
   private int iRegroupArmyPlace = -1;
   private int iRangeOfRegroup = 3;

   public CivArmyMission_ExpandNeutralProvince(int nCivID, int conquerProvinceID) {
      this.toProvinceID = conquerProvinceID;
      this.iConquerProvinceID = conquerProvinceID;
      this.MISSION_ID = -1;
      this.iCivID = nCivID;
      this.MISSION_TYPE = CivArmyMission_Type.EXPAND_NETURAL_PROVINCE;
      this.TURN_ID = GameCalendar.TURNID;
      this.iObsolete = 4;
      this.iArmy = 0;
      this.action(nCivID);
   }

   @Override
   public boolean action(int nCivID) {
      List<Integer> possibleFrom = new ArrayList<>();
      if (CFG.core.getProv(this.iConquerProvinceID).getCivId() != 0) {
         this.iObsolete = -1;
         return true;
      }

      for (int i = 0; i < CFG.core.getProv(this.iConquerProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(this.iConquerProvinceID).getNeighProvinces(i)).getCivId() == this.iCivID) {
            possibleFrom.add(CFG.core.getProv(this.iConquerProvinceID).getNeighProvinces(i));
         }
      }

      if (possibleFrom.size() == 0) {
         this.iObsolete = -1;
         return true;
      }

      if (CFG.core.getProv(this.iConquerProvinceID).getArmyID(0)
         > CFG.core.getCiv(this.iCivID).getNumberOfUnits()
            + CFG.core.getCiv(this.iCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT) {
         CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = (
               CFG.core.getProv(this.iConquerProvinceID).getArmyID(0)
                  + GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                  - CFG.core.getCiv(this.iCivID).getNumberOfUnits()
            )
            * GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT;
         this.iObsolete++;
      }

      List<Integer> canMoveImmediately = new ArrayList<>();

      for (int i = possibleFrom.size() - 1; i >= 0; i--) {
         if (CFG.core.getProv(possibleFrom.get(i)).getArmyCivID1(this.iCivID)
               - CFG.core.getCiv(this.iCivID).civGD.civPlans.haveMission_Army(possibleFrom.get(i))
            > CFG.core.getProv(this.iConquerProvinceID).getArmyID(0)) {
            canMoveImmediately.add(possibleFrom.get(i));
         }
      }

      if (canMoveImmediately.size() > 0) {
         int randID = CFG.oR.nextInt(canMoveImmediately.size());
         int numOfNeutral = 0;

         for (int k = 0; k < CFG.core.getProv(canMoveImmediately.get(randID)).getNeighProvincesSize(); k++) {
            if (CFG.core.getProv(CFG.core.getProv(canMoveImmediately.get(randID)).getNeighProvinces(k)).getCivId() == 0) {
               numOfNeutral++;
            }
         }

         int tArmyToMove = CFG.core.getProv(canMoveImmediately.get(randID)).getArmyCivID1(this.iCivID);
         if (numOfNeutral > 1) {
            tArmyToMove = CFG.core.getProv(this.iConquerProvinceID).getArmyID(0) + 5 + CFG.oR.nextInt(5);
         }

         if (CFG.gameAction.moveArmyAction(canMoveImmediately.get(randID), this.iConquerProvinceID, tArmyToMove, this.iCivID, true, false)) {
            this.iProvinceID = canMoveImmediately.get(randID);
            this.iObsolete = -1;
            return true;
         } else {
            return false;
         }
      } else {
         canMoveImmediately.clear();
         int nArmiesInNeighbooringProvinces = 0;

         for (int i = possibleFrom.size() - 1; i >= 0; i--) {
            if (CFG.core.getProv(possibleFrom.get(i)).getArmyCivID1(this.iCivID)
                  - CFG.core.getCiv(this.iCivID).civGD.civPlans.haveMission_Army(possibleFrom.get(i))
               > 0) {
               canMoveImmediately.add(possibleFrom.get(i));
               nArmiesInNeighbooringProvinces += CFG.core.getProv(possibleFrom.get(i)).getArmyCivID1(this.iCivID)
                  - CFG.core.getCiv(this.iCivID).civGD.civPlans.haveMission_Army(possibleFrom.get(i));
            }
         }

         if (CFG.core.getProv(this.iConquerProvinceID).getArmyID(0) + 4 < nArmiesInNeighbooringProvinces) {
            List<Integer> sortedByArmy = new ArrayList<>();

            while (canMoveImmediately.size() > 0) {
               int tBest = 0;

               for (int i = canMoveImmediately.size() - 1; i > 0; i--) {
                  if (CFG.core.getProv(canMoveImmediately.get(tBest)).getArmyCivID1(this.iCivID)
                        - CFG.core.getCiv(this.iCivID).civGD.civPlans.haveMission_Army(canMoveImmediately.get(tBest))
                     < CFG.core.getProv(canMoveImmediately.get(i)).getArmyCivID1(this.iCivID)
                        - CFG.core.getCiv(this.iCivID).civGD.civPlans.haveMission_Army(canMoveImmediately.get(i))) {
                     tBest = i;
                  }
               }

               sortedByArmy.add(canMoveImmediately.get(tBest));
               canMoveImmediately.remove(tBest);
            }

            for (int i = 0; i < sortedByArmy.size(); i++) {
               if (!CFG.gameAction
                  .moveArmyAction(
                     sortedByArmy.get(i),
                     this.iConquerProvinceID,
                     CFG.core.getProv(sortedByArmy.get(i)).getArmyCivID1(this.iCivID)
                        - CFG.core.getCiv(this.iCivID).civGD.civPlans.haveMission_Army(sortedByArmy.get(i)),
                     nCivID,
                     true,
                     false
                  )) {
                  return false;
               }
            }
         }

         if (this.iRegroupArmyPlace < 0) {
            this.iRegroupArmyPlace = possibleFrom.get(0);
            this.iProvinceID = this.iRegroupArmyPlace;
            this.iArmy = CFG.core.getProv(this.iRegroupArmyPlace).getArmyCivID1(this.iCivID);
         } else if (CFG.core.getProv(this.iRegroupArmyPlace).getCivId() != nCivID) {
            this.iRegroupArmyPlace = possibleFrom.get(0);
            this.iProvinceID = this.iRegroupArmyPlace;
            this.iArmy = CFG.core.getProv(this.iRegroupArmyPlace).getArmyCivID1(this.iCivID);
         } else {
            if (CFG.core.getProv(this.iRegroupArmyPlace).getArmyCivID1(this.iCivID) > 2) {
               CFG.gameAction
                  .moveArmyAction(
                     this.iRegroupArmyPlace,
                     this.iConquerProvinceID,
                     CFG.core.getProv(this.iRegroupArmyPlace).getArmyCivID1(this.iCivID),
                     this.iCivID,
                     true,
                     false
                  );
            }

            this.iProvinceID = this.iRegroupArmyPlace;
            this.iArmy = CFG.core.getProv(this.iRegroupArmyPlace).getArmyCivID1(this.iCivID);
         }

         int requiredArmy = CFG.core.getProv(this.iConquerProvinceID).getArmyID(0)
            - CFG.core.getCiv(nCivID).isMovingUnitsToProvID_Num(this.iConquerProvinceID)
            - CFG.core.getCiv(nCivID).isRegroupingArmy_ToProvID(this.iRegroupArmyPlace);
         if (CFG.core.getCiv(nCivID).getNumberOfUnits() > requiredArmy) {
            if (requiredArmy <= 0) {
               return false;
            }

            List<AI_NeighProvinces_Army> closestArmy = CFG.oAI
               .getAllNeighboringProvcsInRange_WithArmyToRegroup(
                  this.iRegroupArmyPlace, nCivID, this.iRangeOfRegroup, true, false, new ArrayList<>(), new ArrayList<>(), requiredArmy
               );
            int nClosestArmy_Num = 0;

            for (int i = closestArmy.size() - 1; i >= 0; i--) {
               nClosestArmy_Num += closestArmy.get(i).iArmy;
            }

            if (nClosestArmy_Num <= requiredArmy) {
               if (CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT) {
                  List<AI_NeighProvinces> listOfPossibleProvincesToRecruit = CFG.oAI
                     .getAllNeighboringProvincesInRange_Recruit(this.iRegroupArmyPlace, nCivID, 3, true, false, new ArrayList<>(), new ArrayList<>());
                  if (this.iRegroupArmyPlace >= 0
                     && !CFG.core.getProv(this.iRegroupArmyPlace).isOccupied()
                     && CFG.core.getProv(this.iRegroupArmyPlace).getCivId() == nCivID) {
                     listOfPossibleProvincesToRecruit.add(new AI_NeighProvinces(this.iRegroupArmyPlace, 1));
                  }

                  if (listOfPossibleProvincesToRecruit.size() > 0) {
                     int tempRand = 0;
                     int tBest = 0;
                     int tBestArmy = CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(tBest).iProvinceID);

                     for (int k = 1; k < listOfPossibleProvincesToRecruit.size(); k++) {
                        if (tBestArmy < CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(k).iProvinceID)) {
                           tBest = k;
                           tBestArmy = CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(k).iProvinceID);
                        }
                     }

                     tempRand = tBest;
                     int tArmyToRecruit = Math.min(
                        requiredArmy,
                        Math.min(
                           CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID),
                           (int)(
                              CFG.core.getCiv(nCivID).getGold()
                                 / (
                                    CFG.core.getProv(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID).getLvlOfArmoury() > 0
                                       ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                          - GameValues.gvBuildingArmoury.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT_REDUCTION
                                             * CFG.core.getProv(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID).getLvlOfArmoury()
                                       : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                 )
                           )
                        )
                     );
                     CFG.core.getCiv(nCivID).recruitArmy_AI(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, tArmyToRecruit);
                     int tempArmy = CFG.core.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID);
                     if (tempArmy > 0) {
                        CFG.core
                           .getCiv(nCivID)
                           .civGD
                           .civPlans
                           .armiesMissions
                           .add(
                              new CivArmyMission_RegroupAfterRecruitment(
                                 nCivID, listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, this.iRegroupArmyPlace, tempArmy
                              )
                           );
                     }
                  }
               }

               return false;
            }

            for (int i = closestArmy.size() - 1; i >= 0; i--) {
               boolean alreadyNeighboors = false;

               for (int j = 0; j < CFG.core.getProv(closestArmy.get(i).iProvinceID).getNeighProvincesSize(); j++) {
                  if (this.iConquerProvinceID == CFG.core.getProv(closestArmy.get(i).iProvinceID).getNeighProvinces(j)) {
                     alreadyNeighboors = true;
                     break;
                  }
               }

               if (!alreadyNeighboors) {
                  RegroupArmy tryRegroupArmy = new RegroupArmy(nCivID, closestArmy.get(i).iProvinceID, this.iRegroupArmyPlace);
                  if (tryRegroupArmy.getRouteSize() > 0) {
                     if (tryRegroupArmy.getRouteSize() == 1) {
                        if (!CFG.gameAction
                           .moveArmyAction(closestArmy.get(i).iProvinceID, this.iRegroupArmyPlace, closestArmy.get(i).iArmy, nCivID, true, false)) {
                           return false;
                        }

                        requiredArmy -= closestArmy.get(i).iArmy;
                     } else {
                        if (!CFG.gameAction
                           .moveArmyAction(closestArmy.get(i).iProvinceID, tryRegroupArmy.getRoute(0), closestArmy.get(i).iArmy, nCivID, true, false)) {
                           return false;
                        }

                        tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                        tryRegroupArmy.removeRoute(0);
                        tryRegroupArmy.setNumOfUnits(closestArmy.get(i).iArmy);
                        CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                        requiredArmy -= closestArmy.get(i).iArmy;
                     }
                  }
               }

               if (requiredArmy < 0) {
                  return false;
               }
            }
         }

         if (requiredArmy > 0) {
            int recrutiableUnits_Treasury = (int)(CFG.core.getCiv(nCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT);
            if (recrutiableUnits_Treasury > requiredArmy) {
               canMoveImmediately.clear();

               for (int i = possibleFrom.size() - 1; i >= 0; i--) {
                  if (CFG.gameAction.gMARY(possibleFrom.get(i), nCivID) > requiredArmy) {
                     canMoveImmediately.add(possibleFrom.get(i));
                  }
               }

               if (canMoveImmediately.size() != 0) {
                  int tRand = CFG.oR.nextInt(canMoveImmediately.size());
                  CFG.core.getCiv(nCivID).recruitArmy_AI(canMoveImmediately.get(tRand), requiredArmy + 5 + CFG.oR.nextInt(5));
                  return false;
               }

               int tBest = 0;

               for (int i = possibleFrom.size() - 1; i > 0; i--) {
                  if (CFG.gameAction.gMARY(possibleFrom.get(i), nCivID) > CFG.gameAction.gMARY(possibleFrom.get(tBest), nCivID)) {
                     tBest = i;
                  }
               }

               CFG.core.getCiv(nCivID).recruitArmy_AI(possibleFrom.get(tBest), requiredArmy + 5 + CFG.oR.nextInt(5));
            } else {
               this.iRangeOfRegroup = 6;
            }
         }

         int i = 0;

         while (
            i < possibleFrom.size()
               && CFG.gameAction
                  .moveArmyAction(
                     possibleFrom.get(i), this.iConquerProvinceID, CFG.core.getProv(possibleFrom.get(i)).getArmyCivID1(this.iCivID), this.iCivID, true, false
                  )
         ) {
            i++;
         }

         return false;
      }
   }

   @Override
   public void onRemove() {
      CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = -1;
   }
}
