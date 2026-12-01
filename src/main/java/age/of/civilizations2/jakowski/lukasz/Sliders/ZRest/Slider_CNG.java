package age.of.civilizations2.jakowski.lukasz.Sliders.ZRest;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Slider_CNG extends Slider_BG {
   public Slider_CNG(int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
      super(iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
   }

   public Slider_CNG(String sText, int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
      super(sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
   }

   @Override
   public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      if (isActive) {
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
      } else {
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
      }

      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() - CFG.PADD * 2 + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() - CFG.PADD + iTranslateY,
            this.getWidthE() + CFG.PADD * 4,
            this.getHeightE() + CFG.PADD * 2
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() - CFG.PADD * 2 + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() - CFG.PADD + iTranslateY,
            this.getWidthE() + CFG.PADD * 4,
            this.getHeightE() / 4
         );
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() - CFG.PADD * 2 + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + CFG.PADD + this.getHeightE() - this.getHeightE() / 4 + iTranslateY,
            this.getWidthE() + CFG.PADD * 4,
            this.getHeightE() / 4,
            false,
            true
         );
      oSB.setColor(new Color(0.20392157F, 0.23921569F, 0.26666668F, 0.35F));
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() - CFG.PADD * 2 + iTranslateX,
            this.getPosY() + this.getHeightE() + CFG.PADD - IMGManager.getIMG(Images.pix255).getHeight() * 2 + iTranslateY,
            this.getWidthE() + CFG.PADD * 4,
            1
         );
      oSB.setColor(new Color(0.20392157F, 0.23921569F, 0.26666668F, 0.65F));
      IMGManager.getIMG(Images.line32)
         .drawO(
            oSB,
            this.getPosXE() - CFG.PADD * 2 + iTranslateX,
            this.getPosY() + this.getHeightE() + CFG.PADD - IMGManager.getIMG(Images.line32).getHeight() * 2 + iTranslateY,
            this.getWidthE() + CFG.PADD * 4,
            1
         );
      oSB.setColor(Color.WHITE);
      this.drawSliderBG(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
      this.drawSliderText(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
      super.drawSliderBorder(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawSliderBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      this.drawSliderBG_UpdateAnimation();
      oSB.setColor(CFG.COLOR_GRADIENT_DARK_BLUE);
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE()
         );
      oSB.setColor(0.05F, 0.07F, 0.12F, 1.0F);
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE() / 4,
            false,
            false
         );
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - this.getHeightE() / 4 - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE() / 4,
            true,
            true
         );
      oSB.setColor(this.getColorLEFT());
      IMGManager.getIMG(Images.pix255)
         .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - 1 + iTranslateY, this.iCurrentPosX + this.iDifference_CurrentPosX, this.getHeightE());
      oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
      IMGManager.getIMG(Images.pix255)
         .drawO(oSB, this.getPosXE() + this.iCurrentPosX + this.iDifference_CurrentPosX + iTranslateX, this.getPosY() - 1 + iTranslateY, 1, this.getHeightE());
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawSliderText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.getDrawText(),
         this.getPosXE() + this.getWidthE() / 2 - this.getTextWidthU() / 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         this.getColor(isActive)
      );
   }

   public Color getColor(boolean isActive) {
      return isActive
         ? new Color(0.66F, 0.658F, 0.665F, 1.0F)
         : (
            this.getIsClickable()
               ? (this.getIsHovered() ? CFG.COLOR_BUTTON_MENU_TEXT_HOVERED : CFG.COLOR_BUTTON_MENU_TEXT)
               : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE
         );
   }
}
