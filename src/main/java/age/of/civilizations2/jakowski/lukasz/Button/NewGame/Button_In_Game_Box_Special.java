package age.of.civilizations2.jakowski.lukasz.Button.NewGame;

import age.of.civilizations2.jakowski.lukasz.CFG;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_In_Game_Box_Special extends Button_InGameBox {
   public Button_In_Game_Box_Special(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, boolean isClickable) {
      super(sText, iTextPositionX, iPosX, iPosY, iWidth, isClickable);
   }

   public Button_In_Game_Box_Special(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable) {
      super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable);
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (isActive) {
         CFG.fontMain.get(0).getData().setScale(0.8F);
         CFG.drawTextDefault(
            oSB,
            this.getTextToDrawElem(),
            this.getPosXE()
               + (this.getTextPosElem() < 0 ? this.getWidthE() / 2 - (int)(this.getTextWidthU() * 0.8F / 2.0F) : this.getTextPosElem())
               + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.8F / 2.0F) + iTranslateY,
            this.getColorE(isActive)
         );
         CFG.fontMain.get(0).getData().setScale(1.0F);
      } else {
         CFG.fontMain.get(0).getData().setScale(0.8F);
         CFG.drawTextDefault(
            oSB,
            this.getTextToDrawElem(),
            this.getPosXE()
               + (this.getTextPosElem() < 0 ? this.getWidthE() / 2 - (int)(this.getTextWidthU() * 0.8F / 2.0F) : this.getTextPosElem())
               + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.8F / 2.0F) + iTranslateY,
            this.getColorE(isActive)
         );
         CFG.fontMain.get(0).getData().setScale(1.0F);
      }
   }
}
