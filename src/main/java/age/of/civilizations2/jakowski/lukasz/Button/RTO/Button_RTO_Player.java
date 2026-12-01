package age.of.civilizations2.jakowski.lukasz.Button.RTO;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_RTO_Player extends Button_RTO {
   public Button_RTO_Player(int nID, int nCivID, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable) {
      super(nID, nCivID, iPosX, iPosY, iWidth, iHeight, isClickable);
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (isActive) {
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
      } else {
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
      }

      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE()
         );
      oSB.setColor(new Color(0.20392157F, 0.23921569F, 0.26666668F, 0.1F));
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.pix255).getHeight() * 2 + iTranslateY,
            this.getWidthE(),
            1
         );
      oSB.setColor(new Color(0.20392157F, 0.23921569F, 0.26666668F, 0.45F));
      IMGManager.getIMG(Images.line32)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.line32).getHeight() * 2 + iTranslateY,
            this.getWidthE(),
            1
         );
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      try {
         CFG.core
            .getCiv(this.iCivID)
            .getFlagC()
            .drawO(
               oSB,
               this.getTextPosElem() + this.getPosXE() + iTranslateX,
               this.getPosY() - CFG.core.getCiv(this.iCivID).getFlagC().getHeight() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY,
               CFG.CIV_FLAG_WIDTH,
               CFG.CIV_FLAG_HEIGHT
            );
      } catch (IndexOutOfBoundsException ex) {
         IMGManager.getIMG(Images.randomCivilizationFlag)
            .drawO(
               oSB,
               this.getTextPosElem() + this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.randomCivilizationFlag).getHeight() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY,
               CFG.CIV_FLAG_WIDTH,
               CFG.CIV_FLAG_HEIGHT
            );
      }

      IMGManager.getIMG(Images.flagRectSmall)
         .drawO(oSB, this.getTextPosElem() + this.getPosXE() + iTranslateX, this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
      Renderer.drawText(
         oSB,
         this.fontID,
         "" + this.getTextE(),
         this.getTextPosElem() + this.getPosXE() + CFG.CIV_FLAG_WIDTH + CFG.PADD + iTranslateX,
         this.getPosY() + (this.getHeightE() - this.getTextHeight()) / 2 + iTranslateY,
         this.getColorE(isActive)
      );
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive
         ? CFG.COLOR_HOVER_TITLE
         : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT : CFG.COLOR_TEXT_CIV_NAME) : CFG.COLOR_BUTTON_GAME_TEXT_NOT_CLICKABLE);
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }
}
