package age.of.civilizations2.jakowski.lukasz.Button;

import age.of.civilizations2.jakowski.lukasz.CFG;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Keyboard extends ButtonM {
   public Button_Keyboard(String sText, int iPosX, int iPosY, int iWidth, int iHeight, ButtonM.TypeOfButton typeOfButton, boolean isClickable) {
      super.init(sText, -1, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, typeOfButton);
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      switch (this.typeOfButton) {
         case KEYBOARD:
            if (isActive) {
               CFG.drawRect_NewGameBoxEDGE(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            } else {
               CFG.drawRect_NewGameBoxDefault(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            }
            break;
         case KEYBOARD_NUM:
            if (isActive) {
               CFG.drawRect_NewGameBoxDefault(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            } else {
               CFG.drawRect_NewGameBoxEDGE(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            }
            break;
         case KEYBOARD_ACTIVE:
            if (isActive) {
               CFG.drawRect_NewGameBoxEDGE(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            } else {
               CFG.drawRect_NewGameBoxDefault(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            }
            break;
         case KEYBOARD_SAVE:
            if (isActive) {
               CFG.drawRect_NewGameBoxDefault(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            } else {
               CFG.drawRect_NewGameBoxEDGE(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            }
            break;
         case KEYBOARD_OPTIONS:
            if (isActive) {
               CFG.drawRect_NewGameBoxDefault(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            } else {
               CFG.drawRect_NewGameBoxEDGE(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
            }
      }
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive
         ? new Color(0.3882353F, 0.35686275F, 0.32156864F, 1.0F)
         : (this.getIsClickable() ? new Color(0.74509805F, 0.73333335F, 0.7176471F, 1.0F) : new Color(0.49F, 0.49F, 0.49F, 0.5F));
   }
}
