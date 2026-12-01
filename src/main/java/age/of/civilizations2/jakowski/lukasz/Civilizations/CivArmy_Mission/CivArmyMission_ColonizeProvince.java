package age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.GameManager;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Construction.ConstructionType;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy_PortToBuild;
import java.util.ArrayList;
import java.util.List;

public class CivArmyMission_ColonizeProvince extends CivArmyMission {
   private int iCivID;
   private int iColonizeProvinceID;

   public CivArmyMission_ColonizeProvince(int nCivID, int colonizeProvinceID) {
      this.toProvinceID = colonizeProvinceID;
      this.iColonizeProvinceID = colonizeProvinceID;
      this.MISSION_ID = -1;
      this.iCivID = nCivID;
      this.MISSION_TYPE = CivArmyMission_Type.COLONIZE_PROVINCE;
      this.TURN_ID = GameCalendar.TURNID;
      this.iObsolete = (int)Math.max(CFG.core.getProvinSize() * 0.01F, 30.0F);
      this.iArmy = 0;
      this.generateColonizeData();
   }

   public final boolean generateColonizeData() {
      this.iProvinceID = -1;
      if (CFG.core.getCiv(this.iCivID).iBudget < 0) {
         this.iObsolete = 0;
         CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = 1;
         return false;
      }

      List<Boolean> haveAccessToBasins = new ArrayList<>();

      for (int i = 0; i < CFG.map.numOfBasins; i++) {
         haveAccessToBasins.add(false);
      }

      List<Integer> lPossibleProvincesFrom = new ArrayList<>();
      List<Integer> lPossibleProvincesTo = new ArrayList<>();

      for (int i = 0; i < CFG.core.getProv(this.iColonizeProvinceID).getNeighSeaProvincesSize(); i++) {
         haveAccessToBasins.set(CFG.core.getProv(CFG.core.getProv(this.iColonizeProvinceID).getNeighSeaProvinces(i)).getBasinID(), true);
         lPossibleProvincesTo.add(CFG.core.getProv(this.iColonizeProvinceID).getNeighSeaProvinces(i));
      }

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
         if (!CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).isOccupied()
            && CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getLvlOfPort() > 0) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getNeighSeaProvincesSize(); j++) {
               if (haveAccessToBasins.get(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getNeighSeaProvinces(j)).getBasinID())) {
                  lPossibleProvincesFrom.add(CFG.core.getCiv(this.iCivID).getProvID(i));
                  break;
               }
            }
         }
      }

      if (!lPossibleProvincesFrom.isEmpty()) {
         int tBestID = -1;
         int tBestRouteSize = -1;
         int tBestID_To = -1;

         for (int i = lPossibleProvincesFrom.size() - 1; i >= 0; i--) {
            for (int j = lPossibleProvincesTo.size() - 1; j >= 0; j--) {
               RegroupArmy tryRegroupArmy = new RegroupArmy(this.iCivID, lPossibleProvincesFrom.get(i), lPossibleProvincesTo.get(j));
               if (tryRegroupArmy.getRouteSize() > 0) {
                  if (tBestID < 0) {
                     tBestID = i;
                     tBestID_To = j;
                     tBestRouteSize = tryRegroupArmy.getRouteSize();
                  } else if (tBestRouteSize > tryRegroupArmy.getRouteSize()) {
                     tBestID = i;
                     tBestID_To = j;
                     tBestRouteSize = tryRegroupArmy.getRouteSize();
                  } else if (tBestRouteSize == tryRegroupArmy.getRouteSize() && CFG.oR.nextInt(100) < 50) {
                     tBestID = i;
                     tBestID_To = j;
                     tBestRouteSize = tryRegroupArmy.getRouteSize();
                  }
               }
            }
         }

         if (tBestID >= 0) {
            if (CFG.core.getProv(lPossibleProvincesFrom.get(tBestID)).getArmyCivID1(this.iCivID) > 0) {
               this.iArmy = Math.min(CFG.core.getProv(lPossibleProvincesFrom.get(tBestID)).getArmyCivID1(this.iCivID), 1 + CFG.oR.nextInt(9));
            } else {
               this.iArmy = Math.max(2, 1 + CFG.oR.nextInt(9));
            }

            RegroupArmy tryRegroupArmy = new RegroupArmy(this.iCivID, lPossibleProvincesFrom.get(tBestID), lPossibleProvincesTo.get(tBestID_To));
            if (tryRegroupArmy.getRouteSize() > 0) {
               this.iProvinceID = lPossibleProvincesFrom.get(tBestID);
               this.toProvinceID = lPossibleProvincesTo.get(tBestID_To);
               this.iObsolete = Math.max(this.iObsolete, (int)(tryRegroupArmy.getRouteSize() * 1.25F));
               this.lockTreasury();
               return true;
            }
         }
      }

      lPossibleProvincesFrom.clear();

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
         if (!CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).isOccupied()) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getNeighSeaProvincesSize(); j++) {
               if (haveAccessToBasins.get(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getNeighSeaProvinces(j)).getBasinID())) {
                  lPossibleProvincesFrom.add(CFG.core.getCiv(this.iCivID).getProvID(i));
                  break;
               }
            }
         }
      }

      if (!lPossibleProvincesFrom.isEmpty()) {
         int tBestID = -1;
         int tBestRouteSize = -1;
         int tBestID_To = -1;

         for (int i = lPossibleProvincesFrom.size() - 1; i >= 0; i--) {
            for (int j = lPossibleProvincesTo.size() - 1; j >= 0; j--) {
               RegroupArmy_PortToBuild tryRegroupArmy = new RegroupArmy_PortToBuild(this.iCivID, lPossibleProvincesFrom.get(i), lPossibleProvincesTo.get(j));
               if (tryRegroupArmy.getRouteSize() > 0) {
                  if (tBestID < 0) {
                     tBestID = i;
                     tBestID_To = j;
                     tBestRouteSize = tryRegroupArmy.getRouteSize();
                  } else if (tBestRouteSize > tryRegroupArmy.getRouteSize()) {
                     tBestID = i;
                     tBestID_To = j;
                     tBestRouteSize = tryRegroupArmy.getRouteSize();
                  } else if (tBestRouteSize == tryRegroupArmy.getRouteSize() && CFG.oR.nextInt(100) < 50) {
                     tBestID = i;
                     tBestID_To = j;
                     tBestRouteSize = tryRegroupArmy.getRouteSize();
                  }
               }
            }
         }

         if (tBestID >= 0) {
            if (CFG.core.getProv(lPossibleProvincesFrom.get(tBestID)).getArmyCivID1(this.iCivID) > 0) {
               this.iArmy = Math.min(CFG.core.getProv(lPossibleProvincesFrom.get(tBestID)).getArmyCivID1(this.iCivID), 1 + CFG.oR.nextInt(9));
            } else {
               this.iArmy = Math.max(2, 1 + CFG.oR.nextInt(9));
            }

            RegroupArmy_PortToBuild tryRegroupArmy = new RegroupArmy_PortToBuild(
               this.iCivID, lPossibleProvincesFrom.get(tBestID), lPossibleProvincesTo.get(tBestID_To)
            );
            if (tryRegroupArmy.getRouteSize() > 0) {
               this.iProvinceID = lPossibleProvincesFrom.get(tBestID);
               this.toProvinceID = lPossibleProvincesTo.get(tBestID_To);
               this.iObsolete = Math.max(this.iObsolete, (int)(tryRegroupArmy.getRouteSize() * 1.25F));
               this.lockTreasury();
               return true;
            }
         }
      }

      if (this.iProvinceID < 0) {
         this.iObsolete = 0;
         CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = 1;
         return false;
      } else {
         return true;
      }
   }

   @Override
   public boolean canMakeAction(int nCivID, int iTurnsLeft) {
      return true;
   }

   @Override
   public boolean action(int nCivID) {
      if (CFG.core.getProv(this.iColonizeProvinceID).getCivId() != 0) {
         CFG.core
            .setCivRelationOfCivB(
               this.iCivID,
               CFG.core.getProv(this.iColonizeProvinceID).getCivId(),
               CFG.core.getCivRelationOfCivB(this.iCivID, CFG.core.getProv(this.iColonizeProvinceID).getCivId()) - 0.25F - CFG.oR.nextInt(425) / 100.0F
            );
         List<Integer> tProv = new ArrayList<>();

         for (int i = 0; i < CFG.core.getProv(this.toProvinceID).getNeighProvincesSize(); i++) {
            if (CFG.core.getProv(this.toProvinceID).getNeighProvinces(i) != this.iColonizeProvinceID
               && !CFG.core.getProv(CFG.core.getProv(this.toProvinceID).getNeighProvinces(i)).getSeaProv()
               && CFG.core.getProv(CFG.core.getProv(this.toProvinceID).getNeighProvinces(i)).getCivId() == 0) {
               tProv.add(CFG.core.getProv(this.toProvinceID).getNeighProvinces(i));
            }
         }

         if (tProv.isEmpty()) {
            this.iObsolete = 0;
            CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = 1;
            return true;
         }

         int tBest = 0;

         for (int i = tProv.size() - 1; i > 0; i--) {
            if (CFG.core.getProv(tProv.get(tBest)).getGrowthRate_Pop() < CFG.core.getProv(tProv.get(i)).getGrowthRate_Pop()) {
               tBest = i;
            }
         }

         this.iColonizeProvinceID = tProv.get(tBest);
      }

      if (this.iProvinceID != this.toProvinceID) {
         if (this.action_RecruitArmy()) {
            RegroupArmy_PortToBuild tryRegroupArmy = new RegroupArmy_PortToBuild(nCivID, this.iProvinceID, this.toProvinceID);
            if (tryRegroupArmy.getRouteSize() > 0) {
               int moveToProvinceID = tryRegroupArmy.getRoute(0);
               if (!CFG.core.getProv(this.iProvinceID).getSeaProv()
                  && CFG.core.getProv(tryRegroupArmy.getRoute(0)).getSeaProv()
                  && !this.action_BuildPort(this.iProvinceID, tryRegroupArmy.getRoute(0))) {
                  return false;
               }

               if (CFG.gameAction.moveArmyAction(this.iProvinceID, tryRegroupArmy.getRoute(0), this.iArmy, nCivID, true, false)) {
                  this.iProvinceID = tryRegroupArmy.getRoute(0);
                  return false;
               }
            }
         }

         CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = 1;
         return true;
      } else if (GameManager.colonizeProvince(this.iColonizeProvinceID, this.iCivID, false)) {
         CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = 1;
         CFG.core.getCiv(this.iCivID).buildCivPersonality_Colonization();
         if (!CFG.gameAction.moveArmyAction(this.iProvinceID, this.iColonizeProvinceID, this.iArmy, nCivID, true, false)) {
            CFG.core
               .getCiv(this.iCivID)
               .civGD
               .civPlans
               .addNewArmyMission(
                  this.iProvinceID, new CivArmyMission_RegroupAfterRecruitment(this.iCivID, this.iProvinceID, this.iColonizeProvinceID, this.iArmy)
               );
         }

         return true;
      } else {
         this.lockTreasury();
         return false;
      }
   }

   public final boolean action_RecruitArmy() {
      if (CFG.core.getProv(this.iProvinceID).getArmyCivID1(this.iCivID) < 1) {
         if (CFG.core.getProv(this.iProvinceID).getTrueOwnerOfProv() == this.iCivID && !CFG.core.getProv(this.iProvinceID).getSeaProv()) {
            return CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(this.iCivID).getIdeology()).COST_OF_RECRUIT <= CFG.core.getCiv(this.iCivID).getMovemPoints()
                  && CFG.core.getCiv(this.iCivID).recruitArmy_AI(this.iProvinceID, this.iArmy)
               ? false
               : false;
         }

         this.generateColonizeData();
         return false;
      } else {
         return true;
      }
   }

   public final boolean action_BuildPort(int nFromProvinceID, int toProvinceID) {
      if (CFG.core.getProv(nFromProvinceID).getLvlOfPort() == 0) {
         if (CFG.core.getProv(nFromProvinceID).getCivId() == this.iCivID) {
            if (CFG.core.getCiv(this.iCivID).isInConstruction(nFromProvinceID, ConstructionType.PORT) == 0) {
               if (BuildingsManager.constructPort(nFromProvinceID, this.iCivID)) {
                  return false;
               }

               this.lockTreasury_Port(nFromProvinceID);
               return false;
            } else {
               return false;
            }
         } else {
            this.generateColonizeData();
            return false;
         }
      } else {
         return true;
      }
   }

   public final void lockTreasury() {
      int colonizeCost = (int)(GameManager.getColonizeCost(this.iColonizeProvinceID, this.iCivID) * 1.05F);
      CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = Math.max(CFG.core.getCiv(this.iCivID).civGD.iLockTreasury, colonizeCost);
      if (CFG.core.getCiv(this.iCivID).iBudget > 0) {
         if (CFG.core.getCiv(this.iCivID).getGold() > 0L && CFG.core.getCiv(this.iCivID).getGold() < colonizeCost) {
            this.iObsolete = Math.max(this.iObsolete, Math.max(2, (int)Math.ceil((float)CFG.core.getCiv(this.iCivID).getGold() / colonizeCost)));
         } else {
            this.iObsolete = Math.max(2, this.iObsolete);
         }
      }
   }

   public final void lockTreasury_Port(int nProvinceID) {
      int colonizeCost = (int)(BuildingsManager.getPort_BuildCost(CFG.core.getProv(nProvinceID).getLvlOfPort() + 1, nProvinceID) * 1.05F);
      CFG.core.getCiv(this.iCivID).civGD.iLockTreasury = Math.max(CFG.core.getCiv(this.iCivID).civGD.iLockTreasury, colonizeCost);
      if (CFG.core.getCiv(this.iCivID).iBudget > 0) {
         if (CFG.core.getCiv(this.iCivID).getGold() > 0L && CFG.core.getCiv(this.iCivID).getGold() < colonizeCost) {
            this.iObsolete = Math.max(this.iObsolete, Math.max(2, (int)Math.ceil((float)CFG.core.getCiv(this.iCivID).getGold() / colonizeCost)));
         } else {
            this.iObsolete = Math.max(2, this.iObsolete);
         }
      }
   }
}
