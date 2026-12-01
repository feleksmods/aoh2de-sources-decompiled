package age.of.civilizations2.jakowski.lukasz.Button.Diplomacy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;

public class ButtonDiplomacy_InGame extends ButtonDiplomacy {
   public ButtonDiplomacy_InGame(int iDiploImageID, List<Integer> nCivs, int iPosX, int iPosY, int iWidth) {
      super(iDiploImageID, nCivs, iPosX, iPosY, iWidth);
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      super.drawButtonBGE(oSB, iTranslateX, iTranslateY, isActive);
   }

   @Override
   public void setAnotherView(boolean inAnotherView) {
      if (this.iHoveredID >= 0 && this.lCivs.get(this.iHoveredID) >= 0) {
         CFG.core.disableDrawCivilizationRegions(CFG.getActiveCivInfoId());
         CFG.setActiveCivInfoId(this.lCivs.get(this.iHoveredID));

         try {
            if (CFG.FOG_OF_WAR == 2) {
               if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID())) {
                  CFG.core.setActiveProvID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID());
               } else {
                  for (int i = 0; i < CFG.core.getCiv(CFG.getActiveCivInfoId()).getNumOfProvs(); i++) {
                     if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(i))) {
                        CFG.core.setActiveProvID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(i));
                        break;
                     }
                  }
               }
            } else {
               CFG.core.setActiveProvID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID());
            }
         } catch (Exception var3) {
         }

         CFG.updateActiveCivilizationInfoInGame();
         if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DIPLOMACY_MODE) {
            if (CFG.FOG_OF_WAR == 2) {
               CFG.core.enableDrawCivilizationRegions_FogOfWar(CFG.getActiveCivInfoId(), 1);
            } else {
               CFG.core.enableDrawCivilizationRegions(CFG.getActiveCivInfoId(), 1);
            }
         }
      }
   }
}
