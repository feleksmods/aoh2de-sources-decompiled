package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextActionInfo_Cost extends TextActionInfo {
   public TextActionInfo_Cost(String sText, int iPosX, int iPosY) {
      super(sText, iPosX, iPosY);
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
            (int)(this.getWidthE() * 0.8F)
               + CFG.PADD * 4
               + (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(IMGManager.getIMG(Images.topGold()).getHeight())),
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
            (int)(this.getWidthE() * 0.8F)
               + CFG.PADD * 4
               + (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(IMGManager.getIMG(Images.topGold()).getHeight())),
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
            (int)(this.getWidthE() * 0.8F)
               + CFG.PADD * 4
               + (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(IMGManager.getIMG(Images.topGold()).getHeight())),
            1,
            true,
            false
         );
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.civNameBG).getHeight() + iTranslateY,
            (int)(this.getWidthE() * 0.8F)
               + CFG.PADD * 4
               + (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(IMGManager.getIMG(Images.topGold()).getHeight())),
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
      IMGManager.getIMG(Images.topGold())
         .drawO(
            oSB,
            this.getPosXE() + (int)(this.getWidthE() * 0.8F) + CFG.PADD + this.textPosition.getTextPosition() + iTranslateX,
            this.getPosY()
               + (int)(
                     this.getHeightE() - IMGManager.getIMG(Images.topGold()).getHeight() * this.getImageScale(IMGManager.getIMG(Images.topGold()).getHeight())
                  )
                  / 2
               - IMGManager.getIMG(Images.topGold()).getHeight(),
            (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(IMGManager.getIMG(Images.topGold()).getHeight())),
            (int)(IMGManager.getIMG(Images.topGold()).getHeight() * this.getImageScale(IMGManager.getIMG(Images.topGold()).getHeight()))
         );
   }

   private final float getImageScale(int nImageHeight) {
      return CFG.TEXT_HEIGHT_DEFAULT * 0.8F / nImageHeight < 1.0F ? CFG.TEXT_HEIGHT_DEFAULT * 0.8F / nImageHeight : 1.0F;
   }
}
