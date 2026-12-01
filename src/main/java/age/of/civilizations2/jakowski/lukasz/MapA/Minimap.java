package age.of.civilizations2.jakowski.lukasz.MapA;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

public class Minimap extends MenuElemUI {
   private int iWindowPosX;
   private int iWindowPosY;
   private int iWidnowHeight;

   public Minimap(int nPosX, int nPosY) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.MINIMAP;
      this.setPosX(nPosX);
      this.setPosY(nPosY);
      this.setWidthE(CFG.map.getMpB().getMinimapWidth());
      this.setHeightE(CFG.map.getMpB().getMinimapHeight());
   }

   @Override
   public final void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      oSB.setColor(Color.BLACK);
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            CFG.map.getMpB().getMinimapOfCivilizationsWidth(),
            CFG.map.getMpB().getMinimapOfCivilizationsHeight()
         );
      oSB.setColor(Color.WHITE);
      CFG.map.getMpB().drawMinimapTexture(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY);
      if (this.getIsHovered()) {
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.025F));
         IMGManager.getIMG(Images.pix255)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
               CFG.map.getMpB().getMinimapOfCivilizationsWidth(),
               CFG.map.getMpB().getMinimapOfCivilizationsHeight()
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               CFG.map.getMpB().getMinimapOfCivilizationsWidth(),
               CFG.map.getMpB().getMinimapOfCivilizationsHeight() / 7
            );
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY()
                  - IMGManager.getIMG(Images.gradient).getHeight()
                  + CFG.map.getMpB().getMinimapOfCivilizationsHeight()
                  - CFG.map.getMpB().getMinimapOfCivilizationsHeight() / 7
                  + iTranslateY,
               CFG.map.getMpB().getMinimapOfCivilizationsWidth(),
               CFG.map.getMpB().getMinimapOfCivilizationsHeight() / 7,
               false,
               true
            );
         oSB.setColor(Color.WHITE);
      }

      CFG.map
         .getMpB()
         .getMinimapOverlay()
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - CFG.map.getMpB().getMinimapOverlay().getHeight() + iTranslateY,
            CFG.map.getMpB().getMinimapWidth() - CFG.map.getMpB().getMinimapOverlay().getWidth(),
            CFG.map.getMpB().getMinimapHeight() - CFG.map.getMpB().getMinimapOverlay().getHeight()
         );
      CFG.map
         .getMpB()
         .getMinimapOverlay()
         .draw2O(
            oSB,
            this.getPosXE() + CFG.map.getMpB().getMinimapWidth() - CFG.map.getMpB().getMinimapOverlay().getWidth() + iTranslateX,
            this.getPosY() - CFG.map.getMpB().getMinimapOverlay().getHeight() + iTranslateY,
            CFG.map.getMpB().getMinimapOverlay().getWidth(),
            CFG.map.getMpB().getMinimapHeight() - CFG.map.getMpB().getMinimapOverlay().getHeight(),
            true,
            false
         );
      CFG.map
         .getMpB()
         .getMinimapOverlay()
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.map.getMpB().getMinimapHeight() - CFG.map.getMpB().getMinimapOverlay().getHeight() * 2 + iTranslateY,
            CFG.map.getMpB().getMinimapWidth() - CFG.map.getMpB().getMinimapOverlay().getWidth(),
            CFG.map.getMpB().getMinimapOverlay().getHeight(),
            false,
            true
         );
      CFG.map
         .getMpB()
         .getMinimapOverlay()
         .draw2O(
            oSB,
            this.getPosXE() + CFG.map.getMpB().getMinimapWidth() - CFG.map.getMpB().getMinimapOverlay().getWidth() + iTranslateX,
            this.getPosY() + CFG.map.getMpB().getMinimapHeight() - CFG.map.getMpB().getMinimapOverlay().getHeight() * 2 + iTranslateY,
            CFG.map.getMpB().getMinimapOverlay().getWidth(),
            CFG.map.getMpB().getMinimapOverlay().getHeight(),
            true,
            true
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
      if (CFG.map.getMpB().fMinimapScaled_Scale != 1.0F) {
         Rectangle clipBounds = new Rectangle(
            this.getPosXE() + iTranslateX, CFG.GAMEHEIGHT - this.getPosY() - iTranslateY, this.getWidthE(), -this.getHeightE()
         );
         oSB.flush();
         ScissorStack.pushScissors(clipBounds);
         this.iWindowPosX = (int)(
            -(CFG.map.getMpC().getPX() + CFG.map.getMpB().iMinimapScaled_PosX) / CFG.map.getMpS().getMinimapScaled_ScaleX()
               - (
                  CFG.map.getMpB().minimapIsBelowZero
                        && -CFG.map.getMpC().getPX() > CFG.map.getMpB().getWidthM() - CFG.map.getMpB().getWidthM() / CFG.map.getMpB().fMinimapScaled_Scale
                     ? CFG.map.getMpB().getWidthM() / CFG.map.getMpS().getMinimapScaled_ScaleX()
                     : 0.0F
               )
         );
         this.iWindowPosY = (int)(-(CFG.map.getMpC().getPY() + CFG.map.getMpB().iMinimapScaled_PosY) / CFG.map.getMpS().getMinimapScaled_ScaleY());
         this.iWidnowHeight = (int)(
            this.iWindowPosY + CFG.GAMEHEIGHT / CFG.map.getMpS().getMinimapScaled_ScaleY() / CFG.map.getMpS().getCurrSc() > this.getHeightE() - 2
               ? this.getHeightE() - 2 - this.iWindowPosY
               : CFG.GAMEHEIGHT / CFG.map.getMpS().getMinimapScaled_ScaleY() / CFG.map.getMpS().getCurrSc()
         );
         CFG.drawRect(
            oSB,
            this.getPosXE() + this.iWindowPosX - 1 + iTranslateX,
            1 + this.getPosY() + this.iWindowPosY - 1 + iTranslateY,
            2
               + (int)(
                  CFG.GAMEWIDTH / CFG.map.getMpS().getMinimapScaled_ScaleX() / CFG.map.getMpS().getCurrSc() + this.iWindowPosX > this.getWidthE()
                     ? this.getWidthE() - this.iWindowPosX
                     : CFG.GAMEWIDTH / CFG.map.getMpS().getMinimapScaled_ScaleX() / CFG.map.getMpS().getCurrSc()
               ),
            this.iWidnowHeight + 2
         );
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.8F));
         CFG.drawRect(
            oSB,
            this.getPosXE() + this.iWindowPosX + iTranslateX,
            1 + this.getPosY() + this.iWindowPosY + iTranslateY,
            (int)(
               CFG.GAMEWIDTH / CFG.map.getMpS().getMinimapScaled_ScaleX() / CFG.map.getMpS().getCurrSc() + this.iWindowPosX > this.getWidthE()
                  ? this.getWidthE() - this.iWindowPosX
                  : CFG.GAMEWIDTH / CFG.map.getMpS().getMinimapScaled_ScaleX() / CFG.map.getMpS().getCurrSc()
            ),
            this.iWidnowHeight
         );

         try {
            oSB.flush();
            ScissorStack.popScissors();
         } catch (IllegalStateException var8) {
         }
      } else {
         this.iWindowPosX = (int)(-CFG.map.getMpC().getPX() / CFG.map.getMpS().getMinimapScaleX());
         this.iWindowPosY = (int)(
            -CFG.map.getMpC().getPY() / CFG.map.getMpS().getMinimapScaleY() < 0.0F ? 0.0F : -CFG.map.getMpC().getPY() / CFG.map.getMpS().getMinimapScaleY()
         );
         this.iWidnowHeight = (int)(
            this.iWindowPosY + CFG.GAMEHEIGHT / CFG.map.getMpS().getMinimapScaleY() / CFG.map.getMpS().getCurrSc() > this.getHeightE() - 2
               ? this.getHeightE() - 2 - this.iWindowPosY
               : CFG.GAMEHEIGHT / CFG.map.getMpS().getMinimapScaleY() / CFG.map.getMpS().getCurrSc()
         );
         CFG.drawRect(
            oSB,
            this.getPosXE() + this.iWindowPosX - 1 + iTranslateX,
            1 + this.getPosY() + this.iWindowPosY - 1 + iTranslateY,
            2
               + (int)(
                  CFG.GAMEWIDTH / CFG.map.getMpS().getMinimapScaleX() / CFG.map.getMpS().getCurrSc() + this.iWindowPosX > this.getWidthE()
                     ? this.getWidthE() - this.iWindowPosX
                     : CFG.GAMEWIDTH / CFG.map.getMpS().getMinimapScaleX() / CFG.map.getMpS().getCurrSc()
               ),
            this.iWidnowHeight + 2
         );
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
         CFG.drawRect(
            oSB,
            this.getPosXE() + this.iWindowPosX + iTranslateX,
            1 + this.getPosY() + this.iWindowPosY + iTranslateY,
            (int)(
               CFG.GAMEWIDTH / CFG.map.getMpS().getMinimapScaleX() / CFG.map.getMpS().getCurrSc() + this.iWindowPosX > this.getWidthE()
                  ? this.getWidthE() - this.iWindowPosX
                  : CFG.GAMEWIDTH / CFG.map.getMpS().getMinimapScaleX() / CFG.map.getMpS().getCurrSc()
            ),
            this.iWidnowHeight
         );
         if (CFG.map.getMpC().getSecondSideOfMap()) {
            oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
            CFG.drawRect(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + 1 + this.iWindowPosY + iTranslateY,
               (int)Math.abs(
                  CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc() / CFG.map.getMpS().getMinimapScaleX()
                     - (CFG.map.getMpB().getWidthM() + CFG.map.getMpC().getPX()) / CFG.map.getMpS().getMinimapScaleX()
               ),
               this.iWidnowHeight
            );
            oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
            CFG.drawRect(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + 1 + this.iWindowPosY + iTranslateY,
               (int)Math.abs(
                  CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc() / CFG.map.getMpS().getMinimapScaleX()
                     - (CFG.map.getMpB().getWidthM() + CFG.map.getMpC().getPX()) / CFG.map.getMpS().getMinimapScaleX()
               ),
               this.iWidnowHeight
            );
         }
      }

      oSB.setColor(CFG.COLOR_MINIMAP_BORDER);
      CFG.drawRect(oSB, this.getPosXE() + iTranslateX, this.getPosY() - 1 + iTranslateY, this.getWidthE(), this.getHeightE());
      oSB.setColor(Color.WHITE);
   }

   @Override
   public int getWidthE() {
      return CFG.map.getMpB().getMinimapWidth();
   }

   @Override
   public int getHeightE() {
      return CFG.map.getMpB().getMinimapHeight();
   }
}
