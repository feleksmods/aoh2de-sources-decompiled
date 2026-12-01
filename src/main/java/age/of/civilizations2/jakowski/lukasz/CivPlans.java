package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.AI.AI_WarPreparations;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Messages.War.Spy.Message_SpyPreparingForWar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CivPlans implements Serializable {
   private static final long serialVersionUID = 0L;
   public List<AI_WarPreparations> warPreps = new ArrayList<>();
   public int iWarPrepsSize = 0;
   public List<CivArmyMission> armiesMissions = new ArrayList<>();

   public final void addNewWarPreps(int iLeaderCivID, int iCivID, int onCivID, int numOfTurns) {
      if (!CFG.core.getCivsAtWar(iCivID, onCivID)) {
         if (this.isPreparingForTheWar(onCivID)) {
            this.updatePrepsTime(onCivID, numOfTurns);
            return;
         }

         if (CFG.core.getCiv(onCivID).getIsPlayer()
            && (CFG.core.getCiv(iCivID).getPuppetOfCiv() == iCivID || !GameValues.gvWar.SPY_MESSAGE_ABOUT_AI_PREPARING_FOR_WAR_ONLY_FROM_LORDS)
            && CFG.oR.nextInt(1000) < CFG.GET_SPY_MESSAGE_ABOUT_AI_PREPARING_FOR_WAR_CHANCE_1000) {
            CFG.core.getCiv(onCivID).getCivDiploGD().messageBox.addMessage(new Message_SpyPreparingForWar(iCivID, onCivID));
         }

         this.warPreps.add(new AI_WarPreparations(iLeaderCivID, onCivID, true, numOfTurns));
         this.iWarPrepsSize = this.warPreps.size();

         try {
            CFG.core.getCiv(iCivID).uFOL = true;
            CFG.core.getCiv(onCivID).uFOL = true;
         } catch (Exception var6) {
         }
      }
   }

   public final boolean isPreparingForTheWar() {
      return !this.warPreps.isEmpty();
   }

   public final boolean checkWarPreparations(int nCivID) {
      for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.size(); i++) {
         if (CFG.core.getCivsAtWar(nCivID, CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(i).onCivID)) {
            CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.remove(i--);
            this.iWarPrepsSize = this.warPreps.size();
         }
      }

      return !this.warPreps.isEmpty();
   }

   public final boolean isPreparingForTheWar(int onCivID) {
      for (int i = 0; i < this.warPreps.size(); i++) {
         if (this.warPreps.get(i).onCivID == onCivID) {
            return true;
         }
      }

      return false;
   }

   public final boolean isPreparingForTheWar(int iWarLeaderID, int onCivID) {
      for (int i = 0; i < this.warPreps.size(); i++) {
         if (this.warPreps.get(i).onCivID == onCivID && this.warPreps.get(i).iLeaderCivID == iWarLeaderID) {
            return true;
         }
      }

      return false;
   }

   public final void updatePrepsTime(int onCivID, int numOfTurns) {
      for (int i = 0; i < this.warPreps.size(); i++) {
         if (this.warPreps.get(i).onCivID == onCivID) {
            this.warPreps.get(i).iNumOfTurnsLeft = numOfTurns;
            return;
         }
      }
   }

   public final int getPrepsTime(int onCivID) {
      for (int i = 0; i < this.warPreps.size(); i++) {
         if (this.warPreps.get(i).onCivID == onCivID) {
            return this.warPreps.get(i).iNumOfTurnsLeft;
         }
      }

      return 0;
   }

   public final int getPreps_LeaderCivID(int onCivID) {
      for (int i = 0; i < this.warPreps.size(); i++) {
         if (this.warPreps.get(i).onCivID == onCivID) {
            return this.warPreps.get(i).iLeaderCivID;
         }
      }

      return 0;
   }

   public final boolean addNewArmyMission(int nProvinceID, CivArmyMission nMission) {
      for (int i = this.armiesMissions.size() - 1; i >= 0; i--) {
         if (this.armiesMissions.get(i).iProvinceID == nProvinceID) {
            return false;
         }
      }

      this.armiesMissions.add(nMission);
      return true;
   }

   public final void checkArmyMissions(int nCivID) {
      for (int i = 0; i < this.armiesMissions.size(); i++) {
         if (CFG.core.getProv(this.armiesMissions.get(i).iProvinceID).getArmyCivID1(nCivID) <= 0) {
            this.armiesMissions.remove(i--);
         }
      }
   }

   public final void removeMission(int nProvinceID) {
      for (int i = 0; i < this.armiesMissions.size(); i++) {
         if (this.armiesMissions.get(nProvinceID).iProvinceID == nProvinceID) {
            this.armiesMissions.remove(i--);
            return;
         }
      }
   }

   public final boolean haveMission(int nProvinceID) {
      for (int i = 0; i < this.armiesMissions.size(); i++) {
         if (this.armiesMissions.get(i).iProvinceID == nProvinceID) {
            return true;
         }
      }

      return false;
   }

   public final int haveMission_Army(int nProvinceID) {
      int out = 0;

      for (int i = 0; i < this.armiesMissions.size(); i++) {
         if (this.armiesMissions.get(i).iProvinceID == nProvinceID) {
            out += this.armiesMissions.get(i).iArmy;
         }
      }

      return out;
   }

   public final int haveMission_Army_ToProvinceID(int nProvinceID) {
      for (int i = 0; i < this.armiesMissions.size(); i++) {
         if (this.armiesMissions.get(i).toProvinceID == nProvinceID) {
            return this.armiesMissions.get(i).iArmy;
         }
      }

      return 0;
   }

   public final void updateObsolateMissions() {
      for (int i = 0; i < this.armiesMissions.size(); i++) {
         if (this.armiesMissions.get(i).iObsolete-- <= 0) {
            this.armiesMissions.remove(i--);
         }
      }
   }
}
