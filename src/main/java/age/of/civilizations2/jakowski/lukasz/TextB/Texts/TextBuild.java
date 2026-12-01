package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.TextB.Text;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextBuild extends Text {
   public static final float TEXT_SCALE = 0.7F;

   public TextBuild(String sText, int iPosX, int iPosY) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.TEXT;
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setHeightE(CFG.TEXT_HEIGHT_DEFAULT);
      this.setTextE(sText);
   }

   @Override
   public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      CFG.fontMain.get(0).getData().setScale(0.7F);
      CFG.drawTextDefaultWithShadow(
         oSB,
         this.sText,
         this.getPosXE() + iTranslateX,
         this.getPosY() + (int)((this.getHeightE() - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F) + iTranslateY,
         this.getColor(isActive)
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
   }
}
