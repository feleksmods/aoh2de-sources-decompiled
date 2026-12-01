package age.of.civilizations2.jakowski.lukasz.Button2;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Colors;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextIcon_FlagRect extends ButtonM {
   public int civID;
   public int iconWidth;
   public int iconHeight;
   public int maxIconWidth;

   public TextIcon_FlagRect(String sText, int civID, int iPosX, int iPosY, int nWidth, int nHeight) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      this.init(sText, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
      this.civID = civID;
      float iconScale = this.getImageScale(Images.flagRectSmall) * 1.2F;
      this.iconWidth = (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * iconScale);
      this.iconHeight = (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * iconScale);
      this.maxIconWidth = this.iconWidth;
      int tWMax = 0;

      while (this.iTextWidth > this.getWidthE() - this.maxIconWidth - CFG.PADD * 2 && this.getTextE().length() > 5) {
         if (++tWMax >= 100) {
            break;
         }

         this.setTextE(this.getTextE().substring(0, Math.max(1, this.getTextE().length() - 3)) + ".");
      }
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      oSB.setColor(
         new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, !this.getIsHovered() && !isActive ? 0.5F : 0.6F)
      );
      Renderer.drawBox2(oSB, Images.statsRectBG, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE(), 1.0F);
      oSB.setColor(Color.WHITE);
      oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
      Renderer.drawBox2(
         oSB, Images.statsRectBG, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.maxIconWidth + CFG.PADD * 2, this.getHeightE(), 1.0F
      );
      oSB.setColor(Color.WHITE);
      oSB.setColor(TextIcon.getColor_gradientXY());
      IMGManager.getIMG(Images.gradientXY)
         .draw(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.maxIconWidth + CFG.PADD * 2, this.getHeightE());
      oSB.setColor(TextIcon.getColor_gradientFull());
      IMGManager.getIMG(Images.gradientFull).draw(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.maxIconWidth + CFG.PADD * 2, 1);
      IMGManager.getIMG(Images.gradientFull)
         .draw(oSB, this.getPosXE() + iTranslateX, this.getPosY() + this.getHeightE() - 1 + iTranslateY, this.maxIconWidth + CFG.PADD * 2, 1);
      oSB.setColor(Color.WHITE);
      if (this.getIsHovered() || isActive) {
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
         Renderer.drawBox2(
            oSB, Images.statsRectBGBorder, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE(), 1.0F
         );
         oSB.setColor(Color.WHITE);
      }
   }

   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
      return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (this.civID >= 0) {
         CFG.core
            .getCiv(this.civID)
            .getFlagC()
            .draw(
               oSB,
               this.getPosXE() + CFG.PADD + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX,
               this.getPosY() + (this.getHeightE() - this.iconHeight) / 2 + iTranslateY,
               this.iconWidth,
               this.iconHeight
            );
      } else {
         IMGManager.getIMG(Images.randomCivilizationFlag)
            .draw(
               oSB,
               this.getPosXE() + CFG.PADD + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX,
               this.getPosY() + (this.getHeightE() - this.iconHeight) / 2 + iTranslateY,
               this.iconWidth,
               this.iconHeight
            );
      }

      IMGManager.getIMG(Images.flagRectSmall)
         .draw(
            oSB,
            this.getPosXE() + CFG.PADD + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX,
            this.getPosY() + (this.getHeightE() - this.iconHeight) / 2 + iTranslateY,
            this.iconWidth,
            this.iconHeight
         );
      Renderer.drawText(
         oSB,
         this.fontID,
         this.getTextToDrawElem(),
         this.getPosXE()
            + CFG.PADD * 2
            + this.maxIconWidth
            + (this.getWidthE() - (CFG.PADD * 2 + this.maxIconWidth)) / 2
            - this.getTextWidthU() / 2
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.iTextHeight / 2 + iTranslateY,
         this.getColorE(isActive)
      );
   }

   private final float getImageScale(int iImageID) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(iImageID).getHeight();
   }

   @Override
   public Color getColorE(boolean isActive) {
      return Colors.getColorButtonHover(isActive, this.getIsHovered());
   }

   @Override
   public int getCurr() {
      return this.civID;
   }

   @Override
   public void setCurr(int nCurrent) {
      this.civID = nCurrent;
   }

   @Override
   public void setTextE(String sText) {
      this.sText = sText;

      try {
         if (sText != null && sText.length() > 0) {
            CFG.glyphLay.setText(CFG.fontMain.get(0), this.getTextE());
            this.iTextWidth = (int)CFG.glyphLay.width;
            this.iTextHeight = (int)CFG.glyphLay.height;
         } else {
            this.iTextWidth = this.iTextHeight = 0;
         }
      } catch (Exception var3) {
      }

      int tWMax = 0;

      while (this.iTextWidth > this.getWidthE() - this.maxIconWidth - CFG.PADD * 2 && this.getTextE().length() > 5) {
         if (++tWMax >= 100) {
            break;
         }

         this.setTextE(this.getTextE().substring(0, Math.max(1, this.getTextE().length() - 3)) + ".");
      }
   }
}
