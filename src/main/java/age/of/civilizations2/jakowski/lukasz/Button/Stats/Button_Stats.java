package age.of.civilizations2.jakowski.lukasz.Button.Stats;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Stats extends ButtonM {
   public int iMinWidth = 0;

   public Button_Stats(String sText, float FONT_SCALE, int iPosX, int iPosY, int iMinWidth, int iHeight, boolean isClickable, boolean isVisible) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      super.init(sText, CFG.PADD, iPosX, iPosY - 1, iMinWidth, iHeight + 2, isClickable, isVisible, false, false, null);
      this.iMinWidth = iMinWidth;
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.getTextToDrawElem(),
         this.getPosXE() + this.getTextPosElem() + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.iTextHeight / 2 + iTranslateY,
         this.getColorE(isActive)
      );
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive
         ? new Color(0.56F, 0.56F, 0.56F, 1.0F)
         : (
            this.getIsClickable()
               ? (this.getIsHovered() ? new Color(0.68F, 0.68F, 0.68F, 1.0F) : new Color(0.82F, 0.82F, 0.82F, 1.0F))
               : new Color(0.78F, 0.78F, 0.78F, 0.7F)
         );
   }

   @Override
   public void setTextE(String sText) {
      this.sText = sText;
      this.setWidthE(this.iMinWidth);

      try {
         CFG.glyphLay.setText(CFG.fontMain.get(0), sText);
         this.iTextWidth = (int)CFG.glyphLay.width;
         this.iTextHeight = (int)CFG.glyphLay.height;
         if (super.getWidthE() < this.iTextWidth + CFG.PADD * 2) {
            this.setWidthE(this.iTextWidth + CFG.PADD * 2);
         }
      } catch (Exception var3) {
      }
   }
}
