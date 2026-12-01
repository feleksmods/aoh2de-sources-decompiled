package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.TextB.Text;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextActionInfo_MovementCost_Right extends Text {
   public TextActionInfo_MovementCost_Right(String sText, int iPosX, int iPosY) {
      super(sText, CFG.PADD, iPosX, iPosY, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2);
      this.setWidthE((int)(this.getWidthE() * 0.8F) + CFG.PADD * 3 + CFG.PADD + IMGManager.getIMG(Images.topMovementPoints).getWidth());
      this.setPosX(CFG.GAMEWIDTH - this.getWidthE());
   }

   @Override
   public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      iTranslateX += (int)(this.getWidthE() - this.getWidthE() * CFG.fMOVE_MENU_PERCENTAGE / 100.0F);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.9F));
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.civNameBG).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE() - IMGManager.getIMG(Images.civNameBG).getHeight(),
            false,
            false
         );
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY()
               + this.getHeightE()
               - IMGManager.getIMG(Images.civNameBG).getHeight()
               - IMGManager.getIMG(Images.civNameBG).getHeight()
               + iTranslateY,
            this.getWidthE(),
            IMGManager.getIMG(Images.civNameBG).getHeight(),
            false,
            true
         );
      oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.75F));
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - 1 - IMGManager.getIMG(Images.civNameBG).getHeight() + iTranslateY,
            this.getWidthE(),
            1,
            false,
            false
         );
      IMGManager.getIMG(Images.civNameBG)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.civNameBG).getHeight() + iTranslateY,
            this.getWidthE(),
            1,
            false,
            false
         );
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.topMovementPoints)
         .drawO(
            oSB,
            this.getPosXE() + this.getWidthE() - CFG.PADD - IMGManager.getIMG(Images.topMovementPoints).getWidth() + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.topMovementPoints).getHeight() / 2
         );
      CFG.fontMain.get(0).getData().setScale(0.8F);
      CFG.drawTextDefaultWithShadow(
         oSB,
         this.sText,
         this.getPosXE()
            - IMGManager.getIMG(Images.topMovementPoints).getWidth()
            - CFG.PADD
            + this.getWidthE()
            - (int)(this.getTextWidthU() * 0.8F)
            - CFG.PADD
            + iTranslateX,
         this.getPosY() + (int)((this.getHeightE() - this.iTextHeight * 0.8F) / 2.0F) + iTranslateY,
         this.getColor(isActive)
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
   }

   @Override
   public Color getColor(boolean isActive) {
      return isActive ? CFG.COLOR_MOVEMENT_ACTIVE : (this.getIsHovered() ? CFG.COLOR_MOVEMENT_HOVER : CFG.COLOR_MOVEMENT);
   }

   @Override
   public int getSFXElem() {
      return SFXManager.SFX_MOVE_ARMY;
   }
}
