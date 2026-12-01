package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import java.util.ArrayList;
import java.util.List;

public class Event_Outcome_PlayerCiv extends Event_Outcome {
   private static final long serialVersionUID = 2940259767308827562L;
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
      try {
         if (this.canMakeAction()) {
            CFG.core.getPlayer(CFG.PLAYER_TURN_ID).setCivId(this.getCivID());
            CFG.menus.setMenuIDWithoutAnim(View.eINGAME);

            try {
               if (CFG.FOG_OF_WAR != 2) {
                  CFG.gameAction.buildFogOfWar(0);
               } else {
                  CFG.gameAction.buildFogOfWar(0);
                  CFG.core.getPlayer(0).buildMetProvsAndCivs();

                  for (int i = 0; i < CFG.core.getProvinSize(); i++) {
                     CFG.core.getProv(i).updateProvinceBorder();
                  }

                  Render.updateDrawCivRegionNames_FogOfWar();
               }

               for (int i = 0; i < CFG.core.getProvinSize(); i++) {
                  CFG.core.getProv(i).updateDrawArmyInProv();
               }

               CFG.map.getMpB().disposeMinimapOfCivilizations();
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            try {
               CFG.gameAction.loadActivePlayerData();
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         }
      } catch (Exception var4) {
      }
   }

   public boolean canMakeAction() {
      try {
         return this.getCivID() >= 0 && this.getCivID() < CFG.core.getCivsSize() && CFG.core.getCiv(this.getCivID()).getNumOfProvs() > 0;
      } catch (Exception var2) {
         return false;
      }
   }

   @Override
   public String getConditionText() {
      try {
         return CFG.lang.get("Player") + ", " + CFG.lang.get("Civilization") + " -> " + CFG.core.getCiv(this.getCivID()).getCivName();
      } catch (IndexOutOfBoundsException ex) {
         return CFG.lang.get("Player") + ", " + CFG.lang.get("Civilization") + " -> ";
      }
   }

   @Override
   public List<MEHover_2E> getHoverText() {
      try {
         List<MEHover_2E> tElements = new ArrayList<>();
         List<ME_Hover_2Type> tData = new ArrayList<>();
         if (this.canMakeAction()) {
            tData.add(new ME_Hover_2Type_Flag(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
            tData.add(new ME_Hover_2Type_Text(CFG.lang.get("Player") + ", " + CFG.lang.get("Civilization") + " -> "));
            tData.add(new ME_Hover_2Type_Text(CFG.core.getCiv(this.getCivID()).getCivName(), CFG.COLOR_HOVER_TITLE));
            tData.add(new ME_Hover_2Type_Flag(this.getCivID(), CFG.PADD, 0));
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
      CFG.menus.setMenuID(View.eCREATE_SCENARIO_EVENTS_OUT_PLAYERCIV);
   }
}
