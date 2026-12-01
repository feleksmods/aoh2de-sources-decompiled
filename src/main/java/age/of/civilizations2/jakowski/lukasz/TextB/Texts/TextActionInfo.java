package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.TextB.Text;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextActionInfo extends Text {
   public static final float ALPHA = 0.9F;
   public static final float ALPHA_LINE = 0.75F;
   public static final float FONT_SCALE = 0.8F;

   public TextActionInfo(String sText, int iPosX, int iPosY) {
      super(sText, CFG.PADD, iPosX, iPosY, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2);
   }

   @Override
   public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      iTranslateX -= (int)(this.getWidthE() - this.getWidthE() * CFG.fMOVE_MENU_PERCENTAGE / 100.0F);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.9F));
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.civNameBG).getHeight() + iTranslateY,
            (int)(this.getWidthE() * 0.8F) + CFG.PADD * 3,
            this.getHeightE() - IMGManager.getIMG(Images.civNameBG).getHeight(),
            true,
            false
         );
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY()
               + this.getHeightE()
               - IMGManager.getIMG(Images.civNameBG).getHeight()
               - IMGManager.getIMG(Images.civNameBG).getHeight()
               + iTranslateY,
            (int)(this.getWidthE() * 0.8F) + CFG.PADD * 3,
            IMGManager.getIMG(Images.civNameBG).getHeight(),
            true,
            true
         );
      oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.75F));
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - 1 - IMGManager.getIMG(Images.civNameBG).getHeight() + iTranslateY,
            (int)(this.getWidthE() * 0.8F) + CFG.PADD * 3,
            1,
            true,
            false
         );
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.civNameBG).getHeight() + iTranslateY,
            (int)(this.getWidthE() * 0.8F) + CFG.PADD * 3,
            1,
            true,
            false
         );
      oSB.setColor(Color.WHITE);
      CFG.fontMain.get(0).getData().setScale(0.8F);
      CFG.drawTextDefaultWithShadow(
         oSB,
         this.sText,
         this.getPosXE() + this.textPosition.getTextPosition() + iTranslateX,
         this.getPosY() + (int)((this.getHeightE() - this.iTextHeight * 0.8F) / 2.0F) + iTranslateY,
         this.getColor(isActive)
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
   }

   @Override
   public Color getColor(boolean isActive) {
      return isActive ? CFG.COLOR_NEUTRAL : (this.getIsClickable() ? CFG.COLOR_NEUTRAL2 : new Color(0.78F, 0.78F, 0.78F, 0.7F));
   }
}
