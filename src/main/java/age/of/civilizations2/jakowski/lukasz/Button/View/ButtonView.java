package age.of.civilizations2.jakowski.lukasz.Button.View;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class ButtonView extends ButtonM {
   public ButtonView(String sText, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable) {
      super.init(sText, -1, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, null);
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      IMGManager.getIMG(isActive ? Images.top_view_right_h : Images.top_view_right)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getHeightE() - IMGManager.getIMG(Images.top_view_right).getHeight() * 2,
            this.getWidthE(),
            IMGManager.getIMG(Images.top_view_right).getHeight(),
            true
         );
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (isActive) {
         CFG.fontMain.get(0).getData().setScale(0.6F);
         CFG.drawTextDefault(
            oSB,
            this.getTextE(),
            this.getPosXE()
               + (this.getTextPosElem() < 0 ? this.getWidthE() / 2 - (int)(this.getTextWidthU() * 0.6F / 2.0F) : this.getTextPosElem())
               + iTranslateX,
            this.getPosY()
               + IMGManager.getIMG(Images.topBar).getHeight()
               + (this.getHeightE() - IMGManager.getIMG(Images.topBar).getHeight() - 2) / 2
               - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.6F / 2.0F)
               + iTranslateY,
            this.getColorE(isActive)
         );
         CFG.fontMain.get(0).getData().setScale(1.0F);
      } else {
         CFG.fontMain.get(0).getData().setScale(0.6F);
         CFG.drawTextDefault(
            oSB,
            this.getTextE(),
            this.getPosXE()
               + (this.getTextPosElem() < 0 ? this.getWidthE() / 2 - (int)(this.getTextWidthU() * 0.6F / 2.0F) : this.getTextPosElem())
               + iTranslateX,
            this.getPosY()
               + IMGManager.getIMG(Images.topBar).getHeight()
               + (this.getHeightE() - IMGManager.getIMG(Images.topBar).getHeight() - 2) / 2
               - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.6F / 2.0F)
               + iTranslateY,
            this.getColorE(isActive)
         );
         CFG.fontMain.get(0).getData().setScale(1.0F);
      }
   }

   @Override
   public final Color getColorE(boolean isActive) {
      return isActive
         ? CFG.COLOR_TEXT_TOP_VIEWS_ACTIVE
         : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_TOP_VIEWS_HOVER : CFG.COLOR_TEXT_TOP_VIEWS) : CFG.COLOR_TEXT_TOP_VIEWS_NOT_CLICKABLE);
   }
}
