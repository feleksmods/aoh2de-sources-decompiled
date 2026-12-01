package age.of.civilizations2.jakowski.lukasz.Button.Peace;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

public class Button_PeaceTreaty_Demands_Province2 extends Button_PeaceTreaty_Demands_Province {
   public Button_PeaceTreaty_Demands_Province2(int nProvinceID, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable) {
      super(nProvinceID, iPosX, iPosY, iWidth, iHeight, isClickable);
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      oSB.setColor(Color.WHITE);

      try {
         if (CFG.peaceTreatyData.drawProvOwners.get(this.iProvinceID).isTaken > 0 && CFG.peaceTreatyData.drawProvOwners.get(this.iProvinceID).iCivID > 0) {
            CFG.core
               .getCiv(CFG.peaceTreatyData.drawProvOwners.get(this.iProvinceID).iCivID)
               .getFlagC()
               .drawO(
                  oSB,
                  this.getPosXE()
                     + MAX_WDITH_LEFT / 2
                     - (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale2(Images.flagRectSmall)) / 2
                     + iTranslateX,
                  this.getPosY()
                     + this.getHeightE() / 2
                     - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale2(Images.flagRectSmall)) / 2
                     - CFG.core.getCiv(CFG.peaceTreatyData.drawProvOwners.get(this.iProvinceID).iCivID).getFlagC().getHeight()
                     + iTranslateY,
                  (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale2(Images.flagRectSmall)),
                  (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale2(Images.flagRectSmall))
               );
            IMGManager.getIMG(Images.flagRectSmall)
               .drawO(
                  oSB,
                  this.getPosXE()
                     + MAX_WDITH_LEFT / 2
                     - (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale2(Images.flagRectSmall)) / 2
                     + iTranslateX,
                  this.getPosY()
                     + this.getHeightE() / 2
                     - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale2(Images.flagRectSmall)) / 2
                     - IMGManager.getIMG(Images.flagRectSmall).getHeight()
                     + iTranslateY,
                  (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale2(Images.flagRectSmall)),
                  (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale2(Images.flagRectSmall))
               );
         } else {
            IMGManager.getIMG(this.iImageID)
               .drawO(
                  oSB,
                  this.getPosXE() + MAX_WDITH_LEFT / 2 - IMGManager.getIMG(this.iImageID).getWidth() / 2 + iTranslateX,
                  this.getPosY() + 1 + this.getHeightE() / 2 - IMGManager.getIMG(this.iImageID).getHeight() / 2 + iTranslateY
               );
         }
      } catch (IndexOutOfBoundsException var8) {
      } catch (NullPointerException var9) {
      }

      IMGManager.getIMG(Images.victoryPoints)
         .drawO(
            oSB,
            this.getPosXE()
               + this.getWidthE()
               - CFG.PADD * 2
               - (int)(IMGManager.getIMG(Images.victoryPoints).getWidth() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight()))
               + iTranslateX,
            this.getPosY()
               + 1
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.victoryPoints).getHeight() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight())) / 2
               + iTranslateY
               - IMGManager.getIMG(Images.victoryPoints).getHeight(),
            (int)(IMGManager.getIMG(Images.victoryPoints).getWidth() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight())),
            (int)(IMGManager.getIMG(Images.victoryPoints).getHeight() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight()))
         );
      Rectangle clipBounds = new Rectangle(
         this.getPosXE() + iTranslateX,
         CFG.GAMEHEIGHT - this.getPosY() - iTranslateY,
         this.getWidthE()
            - CFG.PADD * 3
            - this.iValueWidth
            - (int)(IMGManager.getIMG(Images.victoryPoints).getWidth() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight())),
         -this.getHeightE()
      );
      oSB.flush();
      ScissorStack.pushScissors(clipBounds);
      Renderer.drawText(
         oSB,
         this.fontID,
         this.getTextE(),
         this.getPosXE() + MAX_WDITH_LEFT + CFG.PADD * 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         this.getColorE(isActive)
      );

      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var7) {
      }

      Renderer.drawText(
         oSB,
         this.fontID,
         this.sValue,
         this.getPosXE()
            + this.getWidthE()
            - CFG.PADD * 3
            - this.iValueWidth
            - (int)(IMGManager.getIMG(Images.victoryPoints).getWidth() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight()))
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         CFG.COLOR_TEXT_NUM_OF_PROVINCES
      );
   }
}
