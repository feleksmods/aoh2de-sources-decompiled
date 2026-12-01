package age.of.civilizations2.jakowski.lukasz.Button2;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Colors;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextIcon_FlagDiplomacy2 extends ButtonM {
   public int civID;
   public int iconWidth;
   public int iconHeight;
   public int maxIconWidth;

   public TextIcon_FlagDiplomacy2(String sText, int civID, int iPosX, int iPosY, int nWidth, int nHeight) {
      this.fontID = CFG.FONT_BOLD;
      this.init(sText, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
      this.civID = civID;
      this.iconWidth = IMGManager.getIMG(Images.flagDiplomacyOver).getWidth();
      this.iconHeight = IMGManager.getIMG(Images.flagDiplomacyOver).getHeight();
      this.maxIconWidth = this.iconWidth;
   }

   public static int getButtonHeight() {
      return IMGManager.getIMG(Images.flagDiplomacyOver).getHeight() + CFG.PADD * 2;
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
      Core.drawFlagDiplomacyGovernment_Wave(oSB, this.getPosXE() + CFG.PADD + iTranslateX, this.getPosY() + CFG.PADD + iTranslateY, this.civID);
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
}
