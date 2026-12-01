package age.of.civilizations2.jakowski.lukasz.Sliders.ZRest;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Sliders.Slider;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Slider_Perc extends Slider {
   public Slider_Perc(int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
      super("", iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
   }

   public Slider_Perc(String sText, int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
      super(sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
   }

   @Override
   public void drawSliderBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      super.drawSliderBG(oSB, iTranslateX, iTranslateY, isActive, scrollableY);

      for (int i = 1; i < 10; i++) {
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.04F));
         IMGManager.getIMG(Images.line32Vertical)
            .draw2O(
               oSB,
               this.getPosXE() + this.getWidthE() / 10 * i + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Vertical).getHeight() + iTranslateY,
               1,
               this.getHeightE()
            );
         oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.8F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() / 10 * i + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               1,
               Math.max(CFG.PADD, this.getHeightE() / 6)
            );
      }

      oSB.setColor(Color.WHITE);
   }
}
