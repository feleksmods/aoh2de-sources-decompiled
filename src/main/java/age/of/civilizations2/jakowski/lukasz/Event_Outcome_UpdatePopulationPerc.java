package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import java.util.ArrayList;
import java.util.List;

public class Event_Outcome_UpdatePopulationPerc extends Event_Outcome {
   private static final long serialVersionUID = 350429450684878796L;
   public int iCivID = -1;
   public List<Integer> lProvinces = new ArrayList<>();
   public int iValue = 0;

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
      return this.iValue;
   }

   @Override
   public void setValue(int nValue) {
      this.iValue = nValue;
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
   public void outcomeAction() {
      for (int i = 0; i < this.getProvinces().size(); i++) {
         if (this.canMakeAction(i)) {
            for (int j = 0; j < CFG.core.getProv(this.getProvinces().get(i)).getPop().getNatsSize(); j++) {
               CFG.core
                  .getProv(this.getProvinces().get(i))
                  .getPop()
                  .setPopulationOfCivID(
                     CFG.core.getProv(this.getProvinces().get(i)).getPop().getCivID(j),
                     CFG.core.getProv(this.getProvinces().get(i)).getPop().getPopulationID(j)
                        + (int)(CFG.core.getProv(this.getProvinces().get(i)).getPop().getPopulationID(j) * (this.getValue() / 100.0F))
                  );
            }
         }
      }
   }

   public boolean canMakeAction(int i) {
      try {
         return !CFG.core.getProv(this.getProvinces().get(i)).getSeaProv()
            && CFG.core.getProv(this.getProvinces().get(i)).getWastelandLvl() < 0
            && this.getCivID() >= 0
            && this.getCivID() < CFG.core.getCivsSize()
            && (this.getCivID() <= 0 || this.getCivID() == CFG.core.getProv(this.getProvinces().get(i)).getCivId());
      } catch (IndexOutOfBoundsException var3) {
         return false;
      }
   }

   @Override
   public String getConditionText() {
      try {
         return CFG.lang.get("UpdatePopulationPercentage") + ": " + CFG.core.getCiv(this.getCivID()).getCivName() + ", " + this.getValue() + "%";
      } catch (IndexOutOfBoundsException ex) {
         return CFG.lang.get("UpdatePopulationPercentage");
      }
   }

   @Override
   public List<MEHover_2E> getHoverText() {
      try {
         List<MEHover_2E> tElements = new ArrayList<>();
         List<ME_Hover_2Type> tData = new ArrayList<>();
         if (this.getProvinces().size() < 5) {
            for (int i = 0; i < this.getProvinces().size(); i++) {
               if (this.canMakeAction(i)) {
                  tData.add(new ME_Hover_2Type_Flag(CFG.core.getProv(this.getProvinces().get(i)).getCivId()));
                  tData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": ", CFG.COLOR_HOVER_TITLE));
                  tData.add(
                     new ME_Hover_2Type_Text(
                        (
                              CFG.core.getProv(this.getProvinces().get(i)).getName().length() == 0
                                 ? this.getProvinces().get(i)
                                 : CFG.core.getProv(this.getProvinces().get(i)).getName()
                           )
                           + ": "
                     )
                  );
                  tData.add(
                     new ME_Hover_2Type_Text(
                        (this.getValue() > 0 ? "+" : "") + CFG.getNumberWthSpaces("" + this.getValue()) + "%",
                        this.getValue() > 0 ? CFG.COLOR_POSITIVE : (this.getValue() == 0 ? CFG.COLOR_NEUTRAL2 : CFG.COLOR_NEGATIVE_2)
                     )
                  );
                  tElements.add(new MEHover_2E(tData));
                  tData.clear();
               }
            }
         } else {
            tData.add(new ME_Hover_2Type_Flag(this.getCivID()));
            tData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": ", CFG.COLOR_HOVER_TITLE));
            tData.add(new ME_Hover_2Type_Text(CFG.lang.get("Provinces") + ": "));
            tData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + this.getProvinces().size()), CFG.COLOR_HOVER_TITLE));
            tData.add(new ME_Hover_2Type_Image(Images.provinces, CFG.PADD, CFG.PADD));
            tData.add(
               new ME_Hover_2Type_Text(
                  (this.getValue() > 0 ? "+" : "") + CFG.getNumberWthSpaces("" + this.getValue()) + "%",
                  this.getValue() > 0 ? CFG.COLOR_POSITIVE : (this.getValue() == 0 ? CFG.COLOR_NEUTRAL2 : CFG.COLOR_NEGATIVE_2)
               )
            );
            tData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
            tElements.add(new MEHover_2E(tData));
            tData.clear();
         }

         return tElements;
      } catch (Exception var4) {
         return new ArrayList<>();
      }
   }

   @Override
   public final void editViewID() {
      CFG.menus.setMenuID(View.eCREATE_SCENARIO_EVENTS_OUT_UPDATEPOPULATION_PERC);
   }
}
