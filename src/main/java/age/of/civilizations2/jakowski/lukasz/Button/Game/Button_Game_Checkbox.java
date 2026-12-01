package age.of.civilizations2.jakowski.lukasz.Button.Game;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Game_Checkbox extends ButtonM {
   public Button_Game_Checkbox(String sText, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean checkBoxState) {
      super.init(sText, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_H, isClickable, true, false, checkBoxState, null);
      super.setCheckbox(true);
   }

   @Override
   public final void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (isActive) {
         if (this.getCheckboxSt()) {
            IMGManager.getIMG(Images.btnClearCheckboxFalse)
               .draw2O(
                  oSB,
                  this.getPosXE() + iTranslateX,
                  this.getPosY() - IMGManager.getIMG(Images.btnhClear).getHeight() + iTranslateY,
                  this.getWidthE() - IMGManager.getIMG(Images.btnhClear).getWidth(),
                  IMGManager.getIMG(Images.btnhClear).getHeight()
               );
            IMGManager.getIMG(Images.btnClearCheckboxFalse)
               .drawO(
                  oSB, this.getPosXE() + this.getWidthE() - IMGManager.getIMG(Images.btnhClear).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true
               );
         } else {
            IMGManager.getIMG(Images.btnClearCheckboxTrue)
               .draw2O(
                  oSB,
                  this.getPosXE() + iTranslateX,
                  this.getPosY() - IMGManager.getIMG(Images.btnhClear).getHeight() + iTranslateY,
                  this.getWidthE() - IMGManager.getIMG(Images.btnhClear).getWidth(),
                  IMGManager.getIMG(Images.btnhClear).getHeight()
               );
            IMGManager.getIMG(Images.btnClearCheckboxTrue)
               .drawO(
                  oSB, this.getPosXE() + this.getWidthE() - IMGManager.getIMG(Images.btnhClear).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true
               );
         }
      } else if (this.getCheckboxSt()) {
         IMGManager.getIMG(Images.btnClearCheckboxTrue)
            .draw2O(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.btnhClear).getHeight() + iTranslateY,
               this.getWidthE() - IMGManager.getIMG(Images.btnhClear).getWidth(),
               IMGManager.getIMG(Images.btnhClear).getHeight()
            );
         IMGManager.getIMG(Images.btnClearCheckboxTrue)
            .drawO(oSB, this.getPosXE() + this.getWidthE() - IMGManager.getIMG(Images.btnhClear).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true);
      } else {
         IMGManager.getIMG(Images.btnClearCheckboxFalse)
            .draw2O(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.btnhClear).getHeight() + iTranslateY,
               this.getWidthE() - IMGManager.getIMG(Images.btnhClear).getWidth(),
               IMGManager.getIMG(Images.btnhClear).getHeight()
            );
         IMGManager.getIMG(Images.btnClearCheckboxFalse)
            .drawO(oSB, this.getPosXE() + this.getWidthE() - IMGManager.getIMG(Images.btnhClear).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true);
      }
   }

   @Override
   public final Color getColorE(boolean isActive) {
      return isActive
         ? CFG.COLOR_HOVER_TITLE
         : (
            this.getIsClickable()
               ? (
                  this.getCheckboxSt()
                     ? (this.getIsHovered() ? new Color(0.33F, 0.48F, 0.008F, 1.0F) : new Color(0.396F, 0.576F, 0.012F, 1.0F))
                     : (this.getIsHovered() ? new Color(0.584F, 0.075F, 0.004F, 1.0F) : new Color(0.643F, 0.113F, 0.008F, 1.0F))
               )
               : new Color(0.674F, 0.09F, 0.066F, 0.5F)
         );
   }
}
