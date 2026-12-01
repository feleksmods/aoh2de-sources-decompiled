package age.of.civilizations2.jakowski.lukasz.Sliders.ZRest;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Sliders.Slider;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Slider_InGame extends Slider {
   public Slider_InGame(int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
      super.initSlider("", iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
   }

   public Slider_InGame(String sText, int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
      super.initSlider(sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
   }

   @Override
   public void drawSliderBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      this.drawSliderBG_UpdateAnimation();
      oSB.setColor(this.getColorLEFT().r, this.getColorLEFT().g, this.getColorLEFT().b, 0.7F);
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - this.sliderHeight() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            this.iCurrentPosX + this.iDifference_CurrentPosX,
            this.sliderHeight()
         );
      oSB.setColor(this.getColorLEFT().r * 1.3F, this.getColorLEFT().g * 1.3F, this.getColorLEFT().b * 1.3F, 1.0F);
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - this.sliderHeight() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            this.iCurrentPosX + this.iDifference_CurrentPosX,
            this.sliderHeight()
         );
      oSB.setColor(this.getColorRIGHT().r, this.getColorRIGHT().g, this.getColorRIGHT().b, 0.6F);
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + this.iCurrentPosX + this.iDifference_CurrentPosX + iTranslateX,
            this.getPosY() + this.getHeightE() - this.sliderHeight() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            this.getWidthE() - this.iCurrentPosX - this.iDifference_CurrentPosX,
            this.sliderHeight()
         );
      oSB.setColor(this.getColorRIGHT().r, this.getColorRIGHT().g, this.getColorRIGHT().b, 0.6F);
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + this.iCurrentPosX + this.iDifference_CurrentPosX + iTranslateX,
            this.getPosY() + this.getHeightE() - this.sliderHeight() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            this.getWidthE() - this.iCurrentPosX - this.iDifference_CurrentPosX,
            this.sliderHeight(),
            true,
            false
         );
   }

   @Override
   public void drawSliderBorder(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.getIsClickable() ? 1.0F : 0.5F));
      IMGManager.getIMG(Images.slider_rect_edge)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - this.sliderHeight() - IMGManager.getIMG(Images.slider_rect_edge).getHeight() + iTranslateY,
            this.getWidthE() - IMGManager.getIMG(Images.slider_rect_edge).getWidth(),
            this.sliderHeight() - IMGManager.getIMG(Images.slider_rect_edge).getHeight()
         );
      IMGManager.getIMG(Images.slider_rect_edge)
         .draw2O(
            oSB,
            this.getPosXE() + this.getWidthE() - IMGManager.getIMG(Images.slider_rect_edge).getWidth() + iTranslateX,
            this.getPosY() + this.getHeightE() - this.sliderHeight() - IMGManager.getIMG(Images.slider_rect_edge).getHeight() + iTranslateY,
            IMGManager.getIMG(Images.slider_rect_edge).getWidth(),
            this.sliderHeight() - IMGManager.getIMG(Images.slider_rect_edge).getHeight(),
            true,
            false
         );
      IMGManager.getIMG(Images.slider_rect_edge)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.slider_rect_edge).getHeight() * 2 + iTranslateY,
            this.getWidthE() - IMGManager.getIMG(Images.slider_rect_edge).getWidth(),
            IMGManager.getIMG(Images.slider_rect_edge).getHeight(),
            false,
            true
         );
      IMGManager.getIMG(Images.slider_rect_edge)
         .draw2O(
            oSB,
            this.getPosXE() + this.getWidthE() - IMGManager.getIMG(Images.slider_rect_edge).getWidth() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.slider_rect_edge).getHeight() * 2 + iTranslateY,
            IMGManager.getIMG(Images.slider_rect_edge).getWidth(),
            IMGManager.getIMG(Images.slider_rect_edge).getHeight(),
            true,
            true
         );
   }

   @Override
   public void drawSliderText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      Renderer.drawText(
         oSB,
         this.fontID,
         this.getDrawText(),
         this.getPosXE() + CFG.PADD * 2 + iTranslateX,
         this.getPosY() + this.getHeightE() - CFG.PADD * 2 - this.getTextHeight() + iTranslateY,
         new Color(0.945F, 0.945F, 0.945F, 1.0F)
      );
      Renderer.drawText(
         oSB,
         this.fontID,
         this.getDrawText(),
         this.getPosXE() + this.getWidthE() - CFG.PADD * 2 - this.getTextWidthU() + iTranslateX,
         this.getPosY() + this.getHeightE() - CFG.PADD * 2 - this.getTextHeight() + iTranslateY,
         new Color(this.getColorLEFT().r * 1.85F, this.getColorLEFT().g * 1.85F, this.getColorLEFT().b * 2.4F, 1.0F)
      );
   }

   private final int sliderHeight() {
      return CFG.PADD * 4 + CFG.TEXT_HEIGHT_DEFAULT;
   }
}
