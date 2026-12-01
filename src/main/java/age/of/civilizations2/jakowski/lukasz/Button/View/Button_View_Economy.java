package age.of.civilizations2.jakowski.lukasz.Button.View;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Menus.Info.Menu_InGame_ProvInfo;
import age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest2.Menu_InGame_View_Army;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_View_Economy extends ButtonM {
   private boolean row = false;
   private int iProvinceID = 0;
   private String sPopulation;
   private int iPopulationWidth = 0;
   private String sPopulationDiff;
   private int iPopulationDiffWidth = 0;
   public Color differenceColor;
   private String sPopulationPerc;
   private int iPopulationPercWidth = 0;
   public boolean isFestivalOrganized = false;
   public String sLevel = "";
   public int iLevelWidth = 0;
   public float fPerc = 0.0F;

   public Button_View_Economy(int iRow, String sText, int nProvinceID, int totalPop, int iPosX, int iPosY, int iWidth, boolean isFestivalOrganized) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      super.init(sText, 0, iPosX, iPosY, iWidth, Menu_InGame_View_Army.getButtonHeight(), true, true, false, false);
      this.row = iRow % 2 == 0;
      this.iProvinceID = nProvinceID;
      if (CFG.core.getProv(this.iProvinceID).getCivId() == 0) {
         this.fPerc = -1.0F;
      } else {
         this.fPerc = Math.min(1.0F, CFG.core.getProv(this.iProvinceID).getEco() / CFG.gameUpdate.getMaxProvEconomy(this.iProvinceID));
      }

      this.sPopulation = "" + CFG.getNumberWthSpaces("" + CFG.core.getProv(this.iProvinceID).getEco());
      CFG.glyphLay.setText(CFG.fontMain.get(CFG.FONT_BOLD_SMALL), "" + this.sPopulation);
      this.iPopulationWidth = (int)CFG.glyphLay.width;
      if (totalPop == 0) {
         this.sPopulationPerc = "";
      } else {
         this.sPopulationPerc = ""
            + Math.max(0.0F, Math.min(100.0F, (int)((float)CFG.core.getProv(this.iProvinceID).getEco() / totalPop * 10000.0F) / 100.0F))
            + "%";
      }

      CFG.glyphLay.setText(CFG.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sPopulationPerc);
      this.iPopulationPercWidth = (int)CFG.glyphLay.width;
      long difference = CFG.core.getProv(this.iProvinceID).getEco() - CFG.core.getProv(this.iProvinceID).provGD.startingEconomy;
      this.sPopulationDiff = (difference > 0L ? "+" : "") + CFG.getNumberWthSpaces("" + difference);
      CFG.glyphLay.setText(CFG.fontMain.get(CFG.FONT_REGULAR_SMALL), "" + this.sPopulationDiff);
      this.iPopulationDiffWidth = (int)CFG.glyphLay.width;
      if (difference > 0L) {
         this.differenceColor = CFG.COLOR_POSITIVE;
      } else if (difference < 0L) {
         this.differenceColor = CFG.COLOR_NEGATIVE_1;
      } else {
         this.differenceColor = CFG.COLOR_NEUTRAL;
      }

      this.isFestivalOrganized = isFestivalOrganized;
      if (CFG.core.getProv(nProvinceID).getLvlOfWorkshop() > 0) {
         this.sLevel = "" + CFG.core.getProv(nProvinceID).getLvlOfWorkshop();
         CFG.glyphLay.setText(CFG.fontMain.get(CFG.FONT_BOLD_SMALL), this.sLevel);
         this.iLevelWidth = (int)CFG.glyphLay.width;
      }
   }

   public Color getColorProgress() {
      return new Color(CFG.COLOR_ECONOMY.r, CFG.COLOR_ECONOMY.g, CFG.COLOR_ECONOMY.b, 0.7F);
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (this.row) {
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.1F));
         IMGManager.getIMG(Images.pix255)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE()
            );
         if (isActive || this.getIsHovered()) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.65F));
            IMGManager.getIMG(Images.line32Off1)
               .drawO(
                  oSB,
                  this.getPosXE() + iTranslateX,
                  this.getPosY() + 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
                  this.getWidthE(),
                  this.getHeightE() - 2,
                  true,
                  false
               );
         }

         oSB.setColor(new Color(CFG.COLOR_BOX_GRADIENT.r, CFG.COLOR_BOX_GRADIENT.g, CFG.COLOR_BOX_GRADIENT.b, 0.275F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE() / 2,
               this.getHeightE()
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() - this.getWidthE() / 2 + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE() / 2,
               this.getHeightE(),
               true,
               false
            );
         oSB.setColor(new Color(CFG.COLOR_BOX_GRADIENT.r, CFG.COLOR_BOX_GRADIENT.g, CFG.COLOR_BOX_GRADIENT.b, 0.35F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE() / 4
            );
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - this.getHeightE() / 4 - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE() / 4,
               false,
               true
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
         IMGManager.getIMG(Images.pix255)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
               this.getWidthE(),
               1
            );
         IMGManager.getIMG(Images.pix255)
            .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, this.getWidthE(), 1);
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
         IMGManager.getIMG(Images.line32Off1)
            .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY, this.getWidthE(), 1);
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1
            );
      } else {
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.6F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE() / 2,
               this.getHeightE()
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() - this.getWidthE() / 2 + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE() / 2,
               this.getHeightE(),
               true,
               false
            );
         if (isActive || this.getIsHovered()) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.45F));
            IMGManager.getIMG(Images.line32Off1)
               .drawO(
                  oSB,
                  this.getPosXE() + iTranslateX,
                  this.getPosY() + 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
                  this.getWidthE(),
                  this.getHeightE() - 2,
                  true,
                  false
               );
         }

         oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.45F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE() / 4
            );
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - this.getHeightE() / 4 - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE() / 4,
               false,
               true
            );
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.85F));
         IMGManager.getIMG(Images.line32Off1)
            .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY, this.getWidthE(), 1);
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfWorkshop() > 0 && this.isFestivalOrganized) {
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.525F));
         IMGManager.getIMG(Images.pattern)
            .draw2O(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.pattern).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE()
            );
      } else if (this.isFestivalOrganized) {
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.525F));
         IMGManager.getIMG(Images.pattern)
            .draw2O(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.pattern).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE()
            );
      }

      if (this.iProvinceID == CFG.core.getActiveProvID()) {
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.825F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE()
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfWorkshop() > 0 && this.isFestivalOrganized) {
         oSB.setColor(Color.WHITE);
         IMGManager.getIMG(Images.bWorkshop)
            .drawO(
               oSB,
               this.getPosXE()
                  + this.getWidthE()
                  - CFG.PADD * 2
                  - this.iPopulationPercWidth
                  - (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()))
                  + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bWorkshop).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bWorkshop).getHeight(),
               (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight())),
               (int)(IMGManager.getIMG(Images.bWorkshop).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()))
            );
         IMGManager.getIMG(Images.economy)
            .drawO(
               oSB,
               this.getPosXE()
                  + this.getWidthE()
                  - CFG.PADD * 2
                  - CFG.PADD
                  - (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()))
                  - this.iPopulationPercWidth
                  - (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight()))
                  + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.economy).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.economy).getHeight(),
               (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight())),
               (int)(IMGManager.getIMG(Images.economy).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight()))
            );
         Renderer.drawTextWithShadow(
            oSB,
            CFG.FONT_BOLD_SMALL,
            this.sLevel,
            this.getPosXE()
               + this.getWidthE()
               - CFG.PADD
               - CFG.PADD * 2
               - (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()))
               - this.iPopulationPercWidth
               - (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight()))
               - CFG.PADD
               - this.iLevelWidth
               + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
            CFG.COLOR_TEXT_NUM_OF_PROVINCES
         );
      } else {
         oSB.setColor(Color.WHITE);
         if (this.isFestivalOrganized) {
            IMGManager.getIMG(Images.economy)
               .drawO(
                  oSB,
                  this.getPosXE()
                     + this.getWidthE()
                     - CFG.PADD * 2
                     - this.iPopulationPercWidth
                     - (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight()))
                     + iTranslateX,
                  this.getPosY()
                     + this.getHeightE() / 2
                     - (int)(IMGManager.getIMG(Images.economy).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight())) / 2
                     + iTranslateY
                     - IMGManager.getIMG(Images.economy).getHeight(),
                  (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight())),
                  (int)(IMGManager.getIMG(Images.economy).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.economy).getHeight()))
               );
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfWorkshop() > 0) {
            IMGManager.getIMG(Images.bWorkshop)
               .drawO(
                  oSB,
                  this.getPosXE()
                     + this.getWidthE()
                     - CFG.PADD * 2
                     - this.iPopulationPercWidth
                     - (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()))
                     + iTranslateX,
                  this.getPosY()
                     + this.getHeightE() / 2
                     - (int)(IMGManager.getIMG(Images.bWorkshop).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight())) / 2
                     + iTranslateY
                     - IMGManager.getIMG(Images.bWorkshop).getHeight(),
                  (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight())),
                  (int)(IMGManager.getIMG(Images.bWorkshop).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()))
               );
            Renderer.drawTextWithShadow(
               oSB,
               CFG.FONT_BOLD_SMALL,
               this.sLevel,
               this.getPosXE()
                  + this.getWidthE()
                  - CFG.PADD * 2
                  - this.iPopulationPercWidth
                  - (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()))
                  - CFG.PADD
                  - this.iLevelWidth
                  + iTranslateX,
               this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
               CFG.COLOR_TEXT_NUM_OF_PROVINCES
            );
         }
      }

      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      Core.drawFlagRect(
         oSB,
         this.getPosXE() + CFG.PADD + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.flagRect2).getHeight() / 2 + iTranslateY,
         CFG.core.getProv(this.iProvinceID).getCivId()
      );
      if (this.fPerc >= 0.0F) {
         int nW = IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 2;
         int nX = this.getPosXE() + this.getWidthE() - CFG.PADD - nW + iTranslateX;
         int nY = this.getPosY() + this.getHeightE() - CFG.PADD - CFG.PADD + iTranslateY;
         int nH = CFG.PADD;
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.4F));
         IMGManager.getIMG(Images.pix255).draw(oSB, nX, nY, nW, nH);
         oSB.setColor(this.getColorProgress());
         if ((int)(nW * this.fPerc) > 0) {
            IMGManager.getIMG(Images.pix255).draw(oSB, nX, nY + 1, (int)(nW * this.fPerc), nH - 2);
         }

         oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE.r, CFG.COLOR_NEW_GAME_EDGE_LINE.g, CFG.COLOR_NEW_GAME_EDGE_LINE.b, 0.65F));
         IMGManager.getIMG(Images.pix255).draw(oSB, nX, nY, nW, 1);
         IMGManager.getIMG(Images.pix255).draw(oSB, nX, nY + nH - 1, nW, 1);
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
         IMGManager.getIMG(Images.pix255).draw(oSB, nX, nY + 1, nW, 1);
         IMGManager.getIMG(Images.pix255).draw(oSB, nX, nY + nH - 2, nW, 1);
         oSB.setColor(Color.WHITE);
      }

      Renderer.drawText(
         oSB,
         CFG.FONT_BOLD_SMALL,
         this.getTextE(),
         this.getPosXE() + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() - CFG.PADD + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawText(
         oSB,
         CFG.FONT_BOLD_SMALL,
         "" + this.sPopulation,
         this.getPosXE() + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 + CFG.PADD + iTranslateY,
         CFG.COLOR_ECONOMY
      );
      IMGManager.getIMG(Images.economy)
         .draw(
            oSB,
            this.getPosXE() + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 3 + this.iPopulationWidth + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 + CFG.PADD + iTranslateY,
            (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale(Images.economy, 1.0F)),
            (int)(IMGManager.getIMG(Images.economy).getHeight() * this.getImageScale(Images.economy, 1.0F))
         );
      Renderer.drawText(
         oSB,
         CFG.FONT_REGULAR_SMALL,
         "" + this.sPopulationDiff,
         this.getPosXE()
            + IMGManager.getIMG(Images.flagRect2).getWidth()
            + CFG.PADD * 4
            + this.iPopulationWidth
            + (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale(Images.economy, 1.0F))
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 + CFG.PADD + iTranslateY,
         this.differenceColor
      );
      IMGManager.getIMG(Images.economy)
         .draw(
            oSB,
            this.getPosXE()
               + IMGManager.getIMG(Images.flagRect2).getWidth()
               + CFG.PADD * 5
               + this.iPopulationWidth
               + this.iPopulationDiffWidth
               + (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale(Images.economy, 1.0F))
               + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 + CFG.PADD + iTranslateY,
            (int)(IMGManager.getIMG(Images.economy).getWidth() * this.getImageScale(Images.economy, 1.0F)),
            (int)(IMGManager.getIMG(Images.economy).getHeight() * this.getImageScale(Images.economy, 1.0F))
         );
      Renderer.drawText(
         oSB,
         CFG.FONT_REGULAR_SMALL,
         this.sPopulationPerc,
         this.getPosXE() + this.getWidthE() - CFG.PADD - this.iPopulationPercWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         CFG.COLOR_TEXT_GRAY_NS_ACTIVE
      );
   }

   public float getImageScale(int nImageID, float nTextScale) {
      return CFG.TEXT_HEIGHT_DEFAULT * nTextScale / IMGManager.getIMG(nImageID).getHeight();
   }

   private final float getImageScale2(int nHeight) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / nHeight;
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive
         ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE
         : (
            this.getIsClickable()
               ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : (this.isFestivalOrganized ? CFG.COLOR_POSITIVE : CFG.COLOR_TEXT_GRAY_NS))
               : new Color(CFG.COLOR_NEGATIVE_2.r, CFG.COLOR_NEGATIVE_2.g, CFG.COLOR_NEGATIVE_2.b, 0.6F)
         );
   }

   @Override
   public int getCurr() {
      return this.iProvinceID;
   }

   private final float getImageScale(int nHeight) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / nHeight;
   }

   @Override
   public void buildElemHover() {
      this.menuElemHover = Menu_InGame_ProvInfo.getHoverEconomy(this.iProvinceID);
   }
}
