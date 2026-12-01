package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Province_Core implements Serializable {
   private static final long serialVersionUID = 0L;
   private List<Integer> lCivs;
   private List<Integer> lSinceTurnID;
   private int iCivsSize = 0;
   private List<Integer> lOwnership_Civs;
   private List<Integer> lOwnership_NumberOfTurns;
   private int iOwnership_CivsSize = 0;

   public Province_Core() {
      this.lCivs = new ArrayList<>();
      this.lSinceTurnID = new ArrayList<>();
      this.iCivsSize = 0;
      this.lOwnership_Civs = new ArrayList<>();
      this.lOwnership_NumberOfTurns = new ArrayList<>();
      this.iOwnership_CivsSize = 0;
   }

   public final void addNewCore(int nCivID, int nTurnID) {
      for (int i = 0; i < this.iCivsSize; i++) {
         if (this.lCivs.get(i) == nCivID) {
            return;
         }
      }

      this.lCivs.add(nCivID);
      this.lSinceTurnID.add(nTurnID);
      this.iCivsSize = this.lCivs.size();
   }

   public final void removeCore(int nCivID) {
      for (int i = 0; i < this.iCivsSize; i++) {
         if (this.lCivs.get(i) == nCivID) {
            this.lCivs.remove(i);
            this.lSinceTurnID.remove(i);
            this.iCivsSize = this.lCivs.size();
            break;
         }
      }

      for (int i = 0; i < this.iOwnership_CivsSize; i++) {
         if (this.lOwnership_Civs.get(i) == nCivID) {
            this.lOwnership_Civs.remove(i);
            this.lOwnership_NumberOfTurns.remove(i);
            this.iOwnership_CivsSize = this.lOwnership_Civs.size();
            break;
         }
      }
   }

   public final void increaseOwnership(int nCivID, int nProvinceID) {
      for (int i = 0; i < this.iOwnership_CivsSize; i++) {
         if (this.lOwnership_Civs.get(i) == nCivID) {
            this.lOwnership_NumberOfTurns.set(i, this.lOwnership_NumberOfTurns.get(i) + 1);
            if (this.lOwnership_NumberOfTurns.get(i) == this.getNumOfTurnsOwnershipToGetACore()) {
               this.addNewCore(nCivID, GameCalendar.TURNID);
            }

            return;
         }
      }

      this.lOwnership_Civs.add(nCivID);
      this.lOwnership_NumberOfTurns.add(1);
      this.iOwnership_CivsSize = this.lOwnership_Civs.size();
   }

   public final void clearData() {
      this.lCivs = new ArrayList<>();
      this.lSinceTurnID = new ArrayList<>();
      this.iCivsSize = 0;
      this.lOwnership_Civs = new ArrayList<>();
      this.lOwnership_NumberOfTurns = new ArrayList<>();
      this.iOwnership_CivsSize = 0;
   }

   public final boolean getHaveACore(int nCivID) {
      for (int i = 0; i < this.getCivsSize(); i++) {
         if (nCivID == this.getCivID(i)) {
            return true;
         }
      }

      return false;
   }

   public final int getNumOfTurnsOwnershipToGetACore() {
      return this.iCivsSize == 0
         ? GameValues.gvCore.NUMBER_OF_TURNS_REQUIRED_TO_GAIN_CORE_WITHOUT_ANY_CORE
         : GameValues.gvCore.NUMBER_OF_TURNS_REQUIRED_TO_GAIN_CORE
            + GameValues.gvCore.NUMBER_OF_TURNS_REQUIRED_TO_GAIN_CORE_EXTRA_PER_CORE * this.getCivsSize();
   }

   public final boolean getHaveOwnership(int nCivID) {
      for (int i = 0; i < this.getOwnership_CivsSize(); i++) {
         if (nCivID == this.getOwnership_CivID(i)) {
            return true;
         }
      }

      return false;
   }

   public final void resetOwnership(int nCivID) {
      for (int i = 0; i < this.getOwnership_CivsSize(); i++) {
         if (nCivID == this.getOwnership_CivID(i)) {
            this.lOwnership_NumberOfTurns.set(i, 1);
            return;
         }
      }
   }

   public final int getNumOfOwnership(int nCivID) {
      for (int i = 0; i < this.getOwnership_CivsSize(); i++) {
         if (nCivID == this.getOwnership_CivID(i)) {
            return this.getOwnership_NumOfTurns(i);
         }
      }

      return 0;
   }

   private final boolean getIsLargestGroup(int nCivID, int nProvinceID) {
      int tempPop = CFG.core.getProv(nProvinceID).getPop().getPopulationOfCivID(nCivID);

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getPop().getNatsSize(); i++) {
         if (CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) > tempPop) {
            return false;
         }
      }

      return true;
   }

   public final int getCivID(int i) {
      return this.lCivs.get(i);
   }

   public final void setCivID_Editor(int i, int nCivID) {
      this.lCivs.set(i, nCivID);
   }

   public final int getSinceTurnID(int i) {
      return this.lSinceTurnID.get(i);
   }

   public final int getCivsSize() {
      return this.iCivsSize;
   }

   public final int getOwnership_CivID(int i) {
      return this.lOwnership_Civs.get(i);
   }

   public final int getOwnership_NumOfTurns(int i) {
      return this.lOwnership_NumberOfTurns.get(i);
   }

   public final int getOwnership_CivsSize() {
      return this.iOwnership_CivsSize;
   }
}
