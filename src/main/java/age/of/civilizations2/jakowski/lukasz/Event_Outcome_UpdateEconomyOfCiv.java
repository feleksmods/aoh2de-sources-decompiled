package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import java.util.ArrayList;
import java.util.List;

public class Event_Outcome_UpdateEconomyOfCiv extends Event_Outcome {
   private static final long serialVersionUID = -3423667768389191657L;
   public int iCivID = -1;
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
      if (this.canMakeAction()) {
         if (this.getCivID() < 0) {
            try {
               int randID = 0;

               for (int a = 0; a < 500; a++) {
                  int randA = CFG.oR.nextInt(CFG.core.getCivsSize());
                  if (randA > 0 && CFG.core.getCiv(randA).getNumOfProvs() > 0) {
                     randID = randA;
                     break;
                  }
               }

               if (randID > 0) {
                  for (int i = 0; i < CFG.core.getCiv(randID).getNumOfProvs(); i++) {
                     CFG.core
                        .getProv(CFG.core.getCiv(randID).getProvID(i))
                        .setEco(
                           CFG.core.getProv(CFG.core.getCiv(randID).getProvID(i)).getEco()
                              + (int)(CFG.core.getProv(CFG.core.getCiv(randID).getProvID(i)).getEco() * (this.getValue() / 100.0F))
                        );
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         } else if (this.getCivID() == 0) {
            for (int a = 1; a < CFG.core.getCivsSize(); a++) {
               if (CFG.core.getCiv(a).getNumOfProvs() > 0) {
                  for (int i = 0; i < CFG.core.getCiv(a).getNumOfProvs(); i++) {
                     CFG.core
                        .getProv(CFG.core.getCiv(a).getProvID(i))
                        .setEco(
                           CFG.core.getProv(CFG.core.getCiv(a).getProvID(i)).getEco()
                              + (int)(CFG.core.getProv(CFG.core.getCiv(a).getProvID(i)).getEco() * (this.getValue() / 100.0F))
                        );
                  }
               }
            }
         } else {
            for (int i = 0; i < CFG.core.getCiv(this.getCivID()).getNumOfProvs(); i++) {
               CFG.core
                  .getProv(CFG.core.getCiv(this.getCivID()).getProvID(i))
                  .setEco(
                     CFG.core.getProv(CFG.core.getCiv(this.getCivID()).getProvID(i)).getEco()
                        + (int)(CFG.core.getProv(CFG.core.getCiv(this.getCivID()).getProvID(i)).getEco() * (this.getValue() / 100.0F))
                  );
            }
         }
      }
   }

   public boolean canMakeAction() {
      try {
         return this.iCivID <= 0
            ? true
            : this.getCivID() > 0 && this.getCivID() < CFG.core.getCivsSize() && CFG.core.getCiv(this.getCivID()).getNumOfProvs() > 0;
      } catch (IndexOutOfBoundsException var2) {
         return false;
      }
   }

   @Override
   public String getConditionText() {
      try {
         if (this.getCivID() < 0) {
            return CFG.lang.get("UpdateEconomyOfCiv")
               + ": "
               + CFG.lang.get("RandomCivilization")
               + ", "
               + (this.getValue() > 0 ? "+" : "")
               + this.getValue()
               + "%";
         } else {
            return this.getCivID() == 0
               ? CFG.lang.get("UpdateEconomyOfCiv") + ": " + CFG.lang.get("AllCivilizations") + ", " + (this.getValue() > 0 ? "+" : "") + this.getValue() + "%"
               : CFG.lang.get("UpdateEconomyOfCiv") + ": " + CFG.core.getCiv(this.getCivID()).getCivName() + ", " + this.getValue() + "%";
         }
      } catch (IndexOutOfBoundsException ex) {
         return CFG.lang.get("UpdateEconomyOfCiv");
      }
   }

   @Override
   public List<MEHover_2E> getHoverText() {
      try {
         List<MEHover_2E> tElements = new ArrayList<>();
         List<ME_Hover_2Type> tData = new ArrayList<>();
         if (this.canMakeAction()) {
            if (this.getCivID() < 0) {
               tData.add(new ME_Hover_2Type_Text(CFG.lang.get("RandomCivilization") + ": "));
            } else if (this.getCivID() == 0) {
               tData.add(new ME_Hover_2Type_Text(CFG.lang.get("AllCivilizations") + ": "));
            } else {
               tData.add(new ME_Hover_2Type_Flag(this.getCivID()));
            }

            tData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": ", CFG.COLOR_HOVER_TITLE));
            tData.add(
               new ME_Hover_2Type_Text(
                  (this.getValue() > 0 ? "+" : "") + CFG.getNumberWthSpaces("" + this.getValue()) + "%",
                  this.getValue() > 0 ? CFG.COLOR_POSITIVE : (this.getValue() == 0 ? CFG.COLOR_NEUTRAL2 : CFG.COLOR_NEGATIVE_2)
               )
            );
            tData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
            tElements.add(new MEHover_2E(tData));
            tData.clear();
         }

         return tElements;
      } catch (Exception var3) {
         return new ArrayList<>();
      }
   }

   @Override
   public final void editViewID() {
      CFG.menus.setMenuID(View.eCREATE_SCENARIO_EVENTS_OUT_UPDATEECONOMY_OFCIV);
   }
}
