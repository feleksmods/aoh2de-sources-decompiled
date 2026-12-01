package age.of.civilizations2.jakowski.lukasz.Button.GameN.Options;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Opt_MapModes extends Button_Opt {
   public int imgID = -1;
   private int iCurrent = 0;

   public Button_Opt_MapModes(int iCurrent, String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable) {
      super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable);
      this.iCurrent = iCurrent;
   }

   public Button_Opt_MapModes(
      int iCurrent, String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable, boolean checkboxState
   ) {
      super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, checkboxState);
      this.iCurrent = iCurrent;
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.35F));
      IMGManager.getIMG(Images.pix255)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY - IMGManager.getIMG(Images.pix255).getHeight(),
            this.getWidthE(),
            this.getHeightE() - CFG.PADD
         );
      oSB.setColor(
         new Color(CFG.COLOR_BOX_GRADIENT.r, CFG.COLOR_BOX_GRADIENT.g, CFG.COLOR_BOX_GRADIENT.b, isActive ? 0.225F : (this.getIsHovered() ? 0.175F : 0.4F))
      );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY - IMGManager.getIMG(Images.sliderGradient).getHeight(),
            this.getWidthE() / 2,
            this.getHeightE() - CFG.PADD,
            false,
            false
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX + this.getWidthE() - this.getWidthE() / 2,
            this.getPosY() + CFG.PADD / 2 + iTranslateY - IMGManager.getIMG(Images.sliderGradient).getHeight(),
            this.getWidthE() / 2,
            this.getHeightE() - CFG.PADD,
            true,
            false
         );
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.45F);
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY - IMGManager.getIMG(Images.gradient).getHeight(),
            this.getWidthE(),
            (this.getHeightE() - CFG.PADD) / 5
         );
      oSB.setColor(0.0F, 0.0F, 0.0F, 0.375F);
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY()
               + CFG.PADD / 2
               + iTranslateY
               + (this.getHeightE() - CFG.PADD)
               - (this.getHeightE() - CFG.PADD) / 5
               - IMGManager.getIMG(Images.gradient).getHeight(),
            this.getWidthE(),
            (this.getHeightE() - CFG.PADD) / 5,
            false,
            true
         );
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, !isActive && !this.getIsHovered() ? 0.3F : 0.4F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY - IMGManager.getIMG(Images.sliderGradient).getHeight(),
            this.getWidthE(),
            1
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY + (this.getHeightE() - CFG.PADD) - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
            this.getWidthE(),
            1
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY - IMGManager.getIMG(Images.sliderGradient).getHeight(),
            this.getWidthE(),
            1,
            true,
            false
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY + (this.getHeightE() - CFG.PADD) - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
            this.getWidthE(),
            1,
            true,
            false
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, !isActive && !this.getIsHovered() ? 0.225F : 0.325F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY - IMGManager.getIMG(Images.line32Off1).getHeight(),
            this.getWidthE(),
            1
         );
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + iTranslateY + (this.getHeightE() - CFG.PADD) - 1 - IMGManager.getIMG(Images.line32Off1).getHeight(),
            this.getWidthE(),
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.175F));
      CFG.drawRect(
         oSB, this.getPosXE() + iTranslateX - 1, this.getPosY() + CFG.PADD / 2 + iTranslateY - 2, this.getWidthE() + 2, this.getHeightE() - CFG.PADD + 2
      );
      oSB.setColor(Color.WHITE);
   }

   @Override
   public ButtonM.Checkbox buildCheckbox() {
      return this.checkbox
         ? new ButtonM.Checkbox() {
            @Override
            public void drawCheckBox(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean scrollableY) {
               if (Button_Opt_MapModes.this.getCheckboxSt()) {
                  oSB.setColor(CFG.COLOR_TEXT_CHECKBOX_TRUE);
               } else {
                  oSB.setColor(CFG.COLOR_TEXT_CHECKBOX_FALSE);
               }

               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     Button_Opt_MapModes.this.getPosXE() + iTranslateX,
                     Button_Opt_MapModes.this.getPosY()
                        + CFG.PADD / 2
                        + (Button_Opt_MapModes.this.getHeightE() - CFG.PADD) / 4
                        + iTranslateY
                        - IMGManager.getIMG(Images.gradient).getHeight(),
                     Button_Opt_MapModes.this.getWidthE(),
                     (Button_Opt_MapModes.this.getHeightE() - CFG.PADD) * 3 / 4,
                     false,
                     true
                  );
               oSB.setColor(0.0F, 0.0F, 0.0F, 0.375F);
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     Button_Opt_MapModes.this.getPosXE() + iTranslateX,
                     Button_Opt_MapModes.this.getPosY()
                        + CFG.PADD / 2
                        + iTranslateY
                        + (Button_Opt_MapModes.this.getHeightE() - CFG.PADD)
                        - (Button_Opt_MapModes.this.getHeightE() - CFG.PADD) / 5
                        - IMGManager.getIMG(Images.gradient).getHeight(),
                     Button_Opt_MapModes.this.getWidthE(),
                     (Button_Opt_MapModes.this.getHeightE() - CFG.PADD) / 5,
                     false,
                     true
                  );
               oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.65F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Button_Opt_MapModes.this.getPosXE() + iTranslateX,
                     Button_Opt_MapModes.this.getPosY() + iTranslateY - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Button_Opt_MapModes.this.getWidthE() / 4,
                     Button_Opt_MapModes.this.getHeightE(),
                     false,
                     false
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Button_Opt_MapModes.this.getPosXE() + Button_Opt_MapModes.this.getWidthE() - Button_Opt_MapModes.this.getWidthE() / 4 + iTranslateX,
                     Button_Opt_MapModes.this.getPosY() + iTranslateY - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Button_Opt_MapModes.this.getWidthE() / 4,
                     Button_Opt_MapModes.this.getHeightE(),
                     true,
                     false
                  );
               oSB.setColor(Color.WHITE);
            }
         }
         : new ButtonM.Checkbox() {
            @Override
            public void drawCheckBox(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean scrollableY) {
            }
         };
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (this.imgID >= 0) {
         IMGManager.getIMG(this.imgID)
            .draw(
               oSB,
               this.getPosXE() + CFG.PADD + iTranslateX,
               this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(this.imgID).getHeight() / 2 + iTranslateY
            );
      }

      if (this.getTextPosElem() < 0) {
         if (isActive) {
            Renderer.drawText(
               oSB,
               this.fontID,
               this.getTextToDrawElem(),
               this.getPosXE() + this.getWidthE() / 2 - this.getTextWidthU() / 2 + iTranslateX,
               this.getPosY() + CFG.PADD / 2 + (this.getHeightE() - CFG.PADD) / 2 - this.getTextHeight() / 2 + iTranslateY,
               this.getColorE(isActive)
            );
         } else {
            Renderer.drawTextWithShadow(
               oSB,
               this.fontID,
               this.getTextToDrawElem(),
               this.getPosXE() + this.getWidthE() / 2 - this.getTextWidthU() / 2 + iTranslateX,
               this.getPosY() + CFG.PADD / 2 + (this.getHeightE() - CFG.PADD) / 2 - this.getTextHeight() / 2 + iTranslateY,
               this.getColorE(isActive)
            );
         }
      } else if (isActive) {
         Renderer.drawText(
            oSB,
            this.fontID,
            this.getTextToDrawElem(),
            this.getPosXE() + this.getTextPosElem() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + (this.getHeightE() - CFG.PADD) / 2 - this.getTextHeight() / 2 + iTranslateY,
            this.getColorE(isActive)
         );
      } else {
         Renderer.drawTextWithShadow(
            oSB,
            this.fontID,
            this.getTextToDrawElem(),
            this.getPosXE() + this.getTextPosElem() + iTranslateX,
            this.getPosY() + CFG.PADD / 2 + (this.getHeightE() - CFG.PADD) / 2 - this.getTextHeight() / 2 + iTranslateY,
            this.getColorE(isActive)
         );
      }
   }

   @Override
   public boolean getCheckboxSt() {
      return this.getCurr() == CFG.mapModesManager.getActiveMapModeID();
   }

   @Override
   public void setCurr(int nCurrent) {
      this.iCurrent = nCurrent;
   }

   @Override
   public int getCurr() {
      return this.iCurrent;
   }

   @Override
   public void setText2(String sText) {
      try {
         this.imgID = Integer.parseInt(sText);
      } catch (Exception ex) {
         this.imgID = -1;
      }
   }

   @Override
   public final Color getColorE(boolean isActive) {
      return !isActive && !this.getCheckboxSt()
         ? (
            this.getIsClickable()
               ? (this.getIsHovered() ? CFG.COLOR_TEXT_TOP_VIEWS_HOVER : CFG.COLOR_TEXT_GRAY_NS_ACTIVE)
               : CFG.COLOR_TEXT_TOP_VIEWS_NOT_CLICKABLE
         )
         : CFG.COLOR_TEXT_TOP_VIEWS_ACTIVE;
   }
}
