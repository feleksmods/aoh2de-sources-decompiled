package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import java.util.ArrayList;
import java.util.List;

public class Event_Outcome_GlobalArmyPerc extends Event_Outcome {
   private static final long serialVersionUID = 350429450684878796L;
   public int iCivID = -1;
   public List<Integer> lProvinces = new ArrayList<>();
   public int iValue = 0;

   @Override
   public int getValue() {
      return this.iValue;
   }

   @Override
   public void setValue(int nValue) {
      this.iValue = nValue;
   }

   @Override
   public void outcomeAction() {
      try {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            if (CFG.core.getProv(i).getWastelandLvl() < 0) {
               for (int z = CFG.core.getProv(i).getCivsSize() - 1; z >= 0; z--) {
                  if (CFG.core.getProv(i).getArmyID(z) > 0) {
                     CFG.core.getProv(i).updateArmy4(CFG.core.getProv(i).getCivId(z), (int)(CFG.core.getProv(i).getArmyID(z) * (1.0F + this.iValue / 1000.0F)));
                  }
               }
            }
         }

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            CFG.core.getCiv(i).updateNumberOfUnits();
         }

         CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   @Override
   public String getConditionText() {
      try {
         return CFG.lang.get("GlobalEvent") + ": " + CFG.lang.get("Army") + ": " + CFG.getPrecision2(this.getValue() / 10.0F, 100) + "%";
      } catch (IndexOutOfBoundsException ex) {
         return CFG.lang.get("GlobalEvent") + ": " + CFG.lang.get("Army");
      }
   }

   @Override
   public List<MEHover_2E> getHoverText() {
      try {
         List<MEHover_2E> tElements = new ArrayList<>();
         List<ME_Hover_2Type> tData = new ArrayList<>();
         tData.add(new ME_Hover_2Type_Image(Images.editorMap, 0, CFG.PADD));
         tData.add(new ME_Hover_2Type_Text(CFG.lang.get("GlobalEvent") + ": ", CFG.COLOR_HOVER_TITLE));
         tData.add(new ME_Hover_2Type_Text(CFG.lang.get("Army") + ": "));
         tData.add(
            new ME_Hover_2Type_Text(
               (this.getValue() > 0 ? "+" : "") + CFG.getPrecision2(this.getValue() / 10.0F, 100) + "%",
               this.getValue() > 0 ? CFG.COLOR_POSITIVE : (this.getValue() == 0 ? CFG.COLOR_NEUTRAL2 : CFG.COLOR_NEGATIVE_2)
            )
         );
         tData.add(new ME_Hover_2Type_Image(Images.diploArmy, CFG.PADD, 0));
         tElements.add(new MEHover_2E(tData));
         tData.clear();
         return tElements;
      } catch (Exception var3) {
         return new ArrayList<>();
      }
   }

   @Override
   public final void editViewID() {
      CFG.menus.setMenuID(View.eCREATE_SCENARIO_EVENTS_OUT_GLOBAL_ARMY_PERC);
   }
}
