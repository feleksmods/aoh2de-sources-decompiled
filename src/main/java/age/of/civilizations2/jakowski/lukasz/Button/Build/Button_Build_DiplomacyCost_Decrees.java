package age.of.civilizations2.jakowski.lukasz.Button.Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.ButtonDiplomacy;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Build_DiplomacyCost_Decrees extends Button_Build_DiplomacyCost {
   public String textL;
   public int iTextLW;
   public String textR;
   public int iTextRW;
   public int iconIMG;
   public Color colorRight;

   public Button_Build_DiplomacyCost_Decrees(
      String sText,
      int nImageID,
      int nCost,
      int nMovementCost,
      int iPosX,
      int iPosY,
      int iWidth,
      boolean isClickable,
      boolean isBuildMax,
      int inConstruction,
      float fTech,
      String textL,
      String textR,
      int iconIMG,
      Color colorRight
   ) {
      super(sText, nImageID, nCost, nMovementCost, iPosX, iPosY, iWidth, isClickable, isBuildMax, inConstruction, fTech);
      this.textL = textL;
      this.textR = textR;
      this.iconIMG = iconIMG;
      this.colorRight = colorRight;
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), textL);
      this.iTextLW = (int)CFG.glyphLay.width;
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), textR);
      this.iTextRW = (int)CFG.glyphLay.width;
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (this.getIsHovered()) {
         if (this.lTime < System.currentTimeMillis() - 30L) {
            if (this.backAnimation) {
               this.fAlphaMod -= 0.02F;
               if (this.fAlphaMod < 0.0F) {
                  this.backAnimation = false;
               }
            } else {
               this.fAlphaMod += 0.02F;
               if (this.fAlphaMod > 0.4F) {
                  this.backAnimation = true;
               }
            }

            this.lTime = System.currentTimeMillis();
         }

         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F - this.fAlphaMod));
         CFG.setRenderO(true);
      } else {
         this.backAnimation = false;
         this.fAlphaMod = 0.0F;
         this.lTime = System.currentTimeMillis();
      }

      IMGManager.getIMG(this.iImageID)
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth / 2 - IMGManager.getIMG(this.iImageID).getWidth() / 2 + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(this.iImageID).getHeight() / 2 + iTranslateY
         );
      oSB.setColor(Color.WHITE);
      if (!this.inConstruction) {
         if (this.iTechWidth > 0) {
            IMGManager.getIMG(Images.technology)
               .drawO(
                  oSB,
                  this.getPosXE()
                     + this.getWidthE()
                     - CFG.PADD * 2
                     - (int)(IMGManager.getIMG(Images.technology).getWidth() * this.getImageScale(Images.technology, ICON_SCALE))
                     + iTranslateX,
                  this.getPosY()
                     + this.getHeightE() / 2
                     - IMGManager.getIMG(Images.technology).getHeight()
                     - (int)(IMGManager.getIMG(Images.technology).getHeight() * this.getImageScale(Images.technology, ICON_SCALE)) / 2
                     + iTranslateY,
                  (int)(IMGManager.getIMG(Images.technology).getWidth() * this.getImageScale(Images.technology, ICON_SCALE)),
                  (int)(IMGManager.getIMG(Images.technology).getHeight() * this.getImageScale(Images.technology, ICON_SCALE))
               );
            Renderer.drawTextWithShadow(
               oSB,
               this.fontID,
               this.sTech,
               this.getPosXE()
                  + this.getWidthE()
                  - CFG.PADD * 2
                  - this.iTechWidth
                  - (int)(IMGManager.getIMG(Images.technology).getWidth() * this.getImageScale(Images.technology, ICON_SCALE))
                  - CFG.PADD
                  + iTranslateX,
               this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
               CFG.COLOR_NEGATIVE_2
            );
         } else if (this.sCost.length() > 0 && this.sMovementCost.length() > 0) {
            if (this.sCost.length() > 0) {
               IMGManager.getIMG(Images.topGold())
                  .drawO(
                     oSB,
                     this.getPosXE()
                        + this.getWidthE()
                        - CFG.PADD * 2
                        - (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(Images.topGold(), ICON_SCALE))
                        + iTranslateX,
                     this.getPosY()
                        + this.getHeightE() / 2
                        - (int)(IMGManager.getIMG(Images.topGold()).getHeight() * this.getImageScale(Images.topGold(), ICON_SCALE))
                        - IMGManager.getIMG(Images.topGold()).getHeight()
                        - CFG.PADD / 2
                        + iTranslateY,
                     (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(Images.topGold(), ICON_SCALE)),
                     (int)(IMGManager.getIMG(Images.topGold()).getHeight() * this.getImageScale(Images.topGold(), ICON_SCALE))
                  );
               Renderer.drawTextWithShadow(
                  oSB,
                  this.fontID,
                  this.sCost,
                  this.getPosXE()
                     + this.getWidthE()
                     - CFG.PADD * 2
                     - Math.max(
                        (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE)),
                        (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(Images.topGold(), ICON_SCALE))
                     )
                     - CFG.PADD
                     - this.iCostWidth
                     + iTranslateX,
                  this.getPosY() + this.getHeightE() / 2 - CFG.PADD / 2 - this.getTextHeight() + iTranslateY,
                  this.canBuild_MoneyCost ? CFG.COLOR_GOLD : CFG.COLOR_NEGATIVE_2
               );
            }

            if (this.sMovementCost.length() > 0) {
               IMGManager.getIMG(Images.topDiplomacyPoints)
                  .drawO(
                     oSB,
                     this.getPosXE()
                        + this.getWidthE()
                        - CFG.PADD * 2
                        - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE))
                        + iTranslateX,
                     this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() + CFG.PADD / 2 + iTranslateY,
                     (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE)),
                     (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE))
                  );
               Renderer.drawTextWithShadow(
                  oSB,
                  this.fontID,
                  this.sMovementCost,
                  this.getPosXE()
                     + this.getWidthE()
                     - CFG.PADD * 2
                     - this.iMovementCostWidth
                     - Math.max(
                        (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE)),
                        (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(Images.topGold(), ICON_SCALE))
                     )
                     - CFG.PADD
                     + iTranslateX,
                  this.getPosY() + this.getHeightE() / 2 + CFG.PADD / 2 + iTranslateY,
                  this.canBuild_Movement ? CFG.COLOR_DIPLOMACY_POINTS : CFG.COLOR_NEGATIVE_2
               );
            }
         } else if (this.sMovementCost.length() > 0) {
            IMGManager.getIMG(Images.topDiplomacyPoints)
               .drawO(
                  oSB,
                  this.getPosXE()
                     + this.getWidthE()
                     - CFG.PADD * 2
                     - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE))
                     + iTranslateX,
                  this.getPosY()
                     + this.getHeightE() / 2
                     - IMGManager.getIMG(Images.topDiplomacyPoints).getHeight()
                     - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE)) / 2
                     + iTranslateY,
                  (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE)),
                  (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE))
               );
            Renderer.drawTextWithShadow(
               oSB,
               this.fontID,
               this.sMovementCost,
               this.getPosXE()
                  + this.getWidthE()
                  - CFG.PADD * 2
                  - this.iMovementCostWidth
                  - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints, ICON_SCALE))
                  - CFG.PADD
                  + iTranslateX,
               this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
               this.canBuild_Movement ? CFG.COLOR_DIPLOMACY_POINTS : CFG.COLOR_NEGATIVE_2
            );
         } else if (this.getCheckboxSt()) {
            IMGManager.getIMG(Images.iconTrue)
               .drawO(
                  oSB,
                  this.getPosXE()
                     + this.getWidthE()
                     - CFG.PADD * 2
                     - (int)(IMGManager.getIMG(Images.iconTrue).getWidth() * this.getImageScale(Images.iconTrue, ICON_SCALE))
                     + iTranslateX,
                  this.getPosY()
                     + this.getHeightE() / 2
                     - IMGManager.getIMG(Images.iconTrue).getHeight()
                     - (int)(IMGManager.getIMG(Images.iconTrue).getHeight() * this.getImageScale(Images.iconTrue, ICON_SCALE)) / 2
                     + iTranslateY,
                  (int)(IMGManager.getIMG(Images.iconTrue).getWidth() * this.getImageScale(Images.iconTrue, ICON_SCALE)),
                  (int)(IMGManager.getIMG(Images.iconTrue).getHeight() * this.getImageScale(Images.iconTrue, ICON_SCALE))
               );
         }
      } else {
         IMGManager.getIMG(Images.time)
            .drawO(
               oSB,
               this.getPosXE()
                  + this.getWidthE()
                  - CFG.PADD * 2
                  - (int)(IMGManager.getIMG(Images.time).getWidth() * this.getImageScale(Images.time, ICON_SCALE))
                  + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - IMGManager.getIMG(Images.time).getHeight()
                  - (int)(IMGManager.getIMG(Images.time).getHeight() * this.getImageScale(Images.time, ICON_SCALE)) / 2
                  + iTranslateY,
               (int)(IMGManager.getIMG(Images.time).getWidth() * this.getImageScale(Images.time, ICON_SCALE)),
               (int)(IMGManager.getIMG(Images.time).getHeight() * this.getImageScale(Images.time, ICON_SCALE))
            );
         Renderer.drawTextWithShadow(
            oSB,
            this.fontID,
            this.sConstruction,
            this.getPosXE()
               + this.getWidthE()
               - CFG.PADD * 2
               - this.iConstructionWidth
               - (int)(IMGManager.getIMG(Images.time).getWidth() * this.getImageScale(Images.time, ICON_SCALE))
               - CFG.PADD
               + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
            CFG.COLOR_NEUTRAL
         );
      }

      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.getTextE(),
         this.getPosXE() + CFG.PADD + ButtonDiplomacy.iDiploWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - CFG.PADD / 2 - this.getTextHeight() + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.textL,
         this.getPosXE() + CFG.PADD + ButtonDiplomacy.iDiploWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 + CFG.PADD / 2 + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.textR,
         this.getPosXE() + CFG.PADD + ButtonDiplomacy.iDiploWidth + this.iTextLW + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 + CFG.PADD / 2 + iTranslateY,
         this.colorRight
      );
      IMGManager.getIMG(this.iconIMG)
         .drawO(
            oSB,
            this.getPosXE() + CFG.PADD + ButtonDiplomacy.iDiploWidth + this.iTextLW + this.iTextRW + CFG.PADD + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(this.iconIMG).getHeight() + CFG.PADD / 2 + iTranslateY,
            (int)(IMGManager.getIMG(this.iconIMG).getWidth() * this.getImageScale(this.iconIMG, ICON_SCALE)),
            (int)(IMGManager.getIMG(this.iconIMG).getHeight() * this.getImageScale(this.iconIMG, ICON_SCALE))
         );
   }
}
