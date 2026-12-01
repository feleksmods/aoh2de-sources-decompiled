package age.of.civilizations2.jakowski.lukasz.Button.Diplomacy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Diplomacy_War_Cost extends Button_Diplomacy_War {
   private String sDiploCost;
   private int iDiploCostWidth = 0;

   public Button_Diplomacy_War_Cost(int nAggressor, int nDefender, int iPosX, int iPosY, int iWidth) {
      super(nAggressor, nDefender, iPosX, iPosY, iWidth);
      this.sDiploCost = "" + GameValues.gvUltimatum.COST_ULTIMATUM_DIPLOMACY_POINTS / 10.0F;
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), this.sDiploCost);
      this.iDiploCostWidth = (int)CFG.glyphLay.width;
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      super.drawTextE(oSB, iTranslateX, iTranslateY, isActive);
      IMGManager.getIMG(Images.topDiplomacyPoints)
         .drawO(
            oSB,
            this.getPosXE()
               + this.getWidthE()
               - CFG.PADD * 2
               - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints))
               + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints)) / 2
               - IMGManager.getIMG(Images.topDiplomacyPoints).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints)),
            (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints))
         );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sDiploCost,
         this.getPosXE()
            + this.getWidthE()
            - CFG.PADD * 3
            - this.iDiploCostWidth
            - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints))
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(CFG.TEXT_HEIGHT_DEFAULT / 2.0F) + iTranslateY,
         CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getDiploPoints() >= GameValues.gvAllianceOffer.COST_OFFER_ALLIANCE_DIPLOMACY_POINTS
            ? Color.WHITE
            : CFG.COLOR_NEGATIVE_2
      );
   }

   private final float getImageScale(int nImageID) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight() < 1.0F
         ? (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight()
         : 1.0F;
   }
}
