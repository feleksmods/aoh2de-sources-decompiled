package age.of.civilizations2.jakowski.lukasz.MapA;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class MinimapInfo extends MenuElemUI {
   private float scale;

   public MinimapInfo(int nPosX, int nPosY, int nWidth) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.MINIMAPINFO;
      this.setPosX(nPosX);
      this.setPosY(nPosY);
      this.scale = (float)nWidth / CFG.map.getMpB().getWidthM();
      this.setWidthE(nWidth);
      this.setHeightE((int)(CFG.map.getMpB().getHeightM() * this.scale));
   }

   @Override
   public final void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      oSB.end();
      AoCGame.viewport
         .setWorldSize(
            CFG.GAMEWIDTH * ((float)CFG.map.getMpB().getWidthM() / this.getWidthE()),
            CFG.GAMEHEIGHT * ((float)CFG.map.getMpB().getHeightM() / this.getHeightE())
         );
      AoCGame.viewport.apply();
      AoCGame.cameraOrt
         .setToOrtho(
            true,
            CFG.GAMEWIDTH * ((float)CFG.map.getMpB().getWidthM() / this.getWidthE()),
            -(CFG.GAMEHEIGHT * ((float)CFG.map.getMpB().getHeightM() / this.getHeightE()))
         );
      oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
      oSB.begin();
      CFG.map
         .getMpB()
         .drawMap(
            oSB,
            (int)((this.getPosXE() + iTranslateX) * ((float)CFG.map.getMpB().getWidthM() / this.getWidthE())),
            (int)((this.getPosY() + iTranslateY) * ((float)CFG.map.getMpB().getHeightM() / this.getHeightE()))
         );
      CFG.core
         .drawProvinces(
            oSB,
            (int)((this.getPosXE() + iTranslateX) * ((float)CFG.map.getMpB().getWidthM() / this.getWidthE())),
            (int)((this.getPosY() + iTranslateY) * ((float)CFG.map.getMpB().getHeightM() / this.getHeightE())),
            1.0F,
            255
         );
      oSB.end();
      AoCGame.cameraOrt.setToOrtho(false, CFG.GAMEWIDTH, -CFG.GAMEHEIGHT);
      AoCGame.viewport.setWorldSize(CFG.GAMEWIDTH, CFG.GAMEHEIGHT);
      AoCGame.viewport.apply();
      oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
      oSB.begin();
   }
}
