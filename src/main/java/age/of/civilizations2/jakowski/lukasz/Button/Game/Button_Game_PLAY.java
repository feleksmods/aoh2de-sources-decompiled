package age.of.civilizations2.jakowski.lukasz.Button.Game;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.TextB.Sparks.SparksAnimation;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Game_PLAY extends Button_Game {
   private long lTime = 0L;
   private float fAlphaMod = 0.0F;
   private boolean backAnimation = false;
   private long lTimeAnimation = 0L;
   private int animationState = 0;
   public static final int ANIMATION_T = 1500;
   public SparksAnimation sparksAnimation = new SparksAnimation();

   public Button_Game_PLAY(String sText, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
      super(sText, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
      this.lTimeAnimation = System.currentTimeMillis();
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      super.drawButtonBGE(oSB, iTranslateX, iTranslateY, isActive);
      if (this.getIsHovered()) {
         oSB.setColor(SparksAnimation.sparksColors2);
         this.sparksAnimation.draw2(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
      }

      oSB.setColor(Color.WHITE);
      if (this.lTime < System.currentTimeMillis() - 26L) {
         if (this.backAnimation) {
            this.fAlphaMod -= 0.02F;
            if (this.fAlphaMod < 0.0F) {
               this.backAnimation = false;
            }
         } else {
            this.fAlphaMod += 0.02F;
            if (this.fAlphaMod > 0.3F) {
               this.backAnimation = true;
            }
         }

         this.lTime = System.currentTimeMillis();
      }

      oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.35F - this.fAlphaMod));
      CFG.setRenderO(true);
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE() - 2
         );
      if (this.animationState >= 0) {
         if (this.animationState == 0) {
            float drawPerc = Math.min(1.0F * (float)(System.currentTimeMillis() - this.lTimeAnimation) / 1500.0F, 1.0F);
            oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, this.getIsHovered() ? 0.625F : 0.525F));
            IMGManager.getIMG(Images.line32Off1)
               .drawO(
                  oSB,
                  this.getPosXE() + CFG.PADD + iTranslateX,
                  this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
                  (int)((this.getWidthE() - CFG.PADD * 2) * drawPerc),
                  1
               );
            IMGManager.getIMG(Images.line32Off1)
               .drawO(
                  oSB,
                  this.getPosXE() + CFG.PADD + iTranslateX,
                  this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
                  (int)((this.getWidthE() - CFG.PADD * 2) * drawPerc),
                  1
               );
            if (this.lTimeAnimation < System.currentTimeMillis() - 1500L) {
               this.animationState++;
               this.lTimeAnimation = System.currentTimeMillis();
            }
         } else {
            float drawPerc = Math.min(1.0F * (float)(System.currentTimeMillis() - this.lTimeAnimation) / 1500.0F, 1.0F);
            oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, this.getIsHovered() ? 0.625F : 0.525F));
            IMGManager.getIMG(Images.line32Off1)
               .drawO(
                  oSB,
                  this.getPosXE() + CFG.PADD + (int)((this.getWidthE() - CFG.PADD * 2) * drawPerc) + iTranslateX,
                  this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
                  this.getWidthE() - CFG.PADD * 2 - (int)((this.getWidthE() - CFG.PADD * 2) * drawPerc),
                  1
               );
            IMGManager.getIMG(Images.line32Off1)
               .drawO(
                  oSB,
                  this.getPosXE() + CFG.PADD + (int)((this.getWidthE() - CFG.PADD * 2) * drawPerc) + iTranslateX,
                  this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
                  this.getWidthE() - CFG.PADD * 2 - (int)((this.getWidthE() - CFG.PADD * 2) * drawPerc),
                  1
               );
            if (this.lTimeAnimation < System.currentTimeMillis() - 1500L) {
               this.animationState = 0;
               this.lTimeAnimation = System.currentTimeMillis();
            }
         }

         CFG.setRenderO(true);
      }

      oSB.setColor(Color.WHITE);
   }
}
