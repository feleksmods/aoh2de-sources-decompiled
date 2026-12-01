package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

public class Event_Conditions_ControlsProvinces extends Event_Conditions {
   private static final long serialVersionUID = -656004182748948576L;
   public int iCivID = -1;
   public List<Integer> lProvinces = new ArrayList<>();
   public int iPercentage = 100;

   @Override
   public int getCivID() {
      return this.iCivID;
   }

   @Override
   public void setCivID(int nCivID) {
      this.iCivID = nCivID;
   }

   @Override
   public int getValue() {
      return this.iPercentage;
   }

   @Override
   public void setValue(int nValue) {
      this.iPercentage = nValue;
   }

   @Override
   public List<Integer> getProvinces() {
      return this.lProvinces;
   }

   @Override
   public void setProvinces(List<Integer> nProvinces) {
      this.lProvinces.clear();

      for (int i = 0; i < nProvinces.size(); i++) {
         this.lProvinces.add(nProvinces.get(i));
      }
   }

   @Override
   public boolean updateCivIDAfterRemove(int nRemovedCivID) {
      if (this.iCivID == nRemovedCivID) {
         this.iCivID = -1;
         return true;
      }

      if (nRemovedCivID < this.iCivID) {
         this.iCivID--;
      }

      return false;
   }

   @Override
   public boolean outCondition() {
      float numOfControlledProvinces = 0.0F;

      try {
         for (int i = 0; i < this.lProvinces.size(); i++) {
            if (CFG.core.getProv(this.lProvinces.get(i)).getCivId() == this.getCivID()
               && CFG.core.getProv(this.lProvinces.get(i)).getTrueOwnerOfProv() == this.getCivID()) {
               numOfControlledProvinces++;
            }
         }
      } catch (IndexOutOfBoundsException ex) {
         return false;
      }

      return !(numOfControlledProvinces / this.lProvinces.size() < this.getValue() / 100.0F);
   }

   @Override
   public String getConditionText() {
      try {
         return CFG.lang.get("ControlsProvinces") + ": " + CFG.core.getCiv(this.getCivID()).getCivName();
      } catch (IndexOutOfBoundsException ex) {
         return CFG.lang.get("ControlsProvinces");
      }
   }

   @Override
   public final void editViewID() {
      CFG.menus.setMenuID(View.eCREATE_SCENARIO_EVENTS_COND_CONTROLS_PROVINCES);
   }
}
