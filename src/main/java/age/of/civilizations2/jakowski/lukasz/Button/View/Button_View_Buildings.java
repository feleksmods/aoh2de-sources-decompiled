package age.of.civilizations2.jakowski.lukasz.Button.View;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest2.Menu_InGame_View_Army;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Button_View_Buildings extends ButtonM {
   private boolean row = false;
   private int iProvinceID = 0;
   private String sPopulation;
   private int iPopulationWidth = 0;
   private int iLargestNationality = 0;
   public boolean isAssimiliate = false;

   public Button_View_Buildings(int iRow, String sText, int nProvinceID, int totalPop, int iPosX, int iPosY, int iWidth, boolean isAssimiliate) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      super.init(sText, 0, iPosX, iPosY, iWidth, Menu_InGame_View_Army.getButtonHeight(), true, true, false, false);
      this.row = iRow % 2 == 0;
      this.iProvinceID = nProvinceID;
      this.iLargestNationality = CFG.core.getProv(this.iProvinceID).getCivId();
      this.sPopulation = "" + totalPop;
      CFG.glyphLay.setText(CFG.fontMain.get(CFG.FONT_BOLD_SMALL), "" + this.sPopulation);
      this.iPopulationWidth = (int)CFG.glyphLay.width;
      this.isAssimiliate = isAssimiliate;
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

      if (this.isAssimiliate) {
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

      oSB.setColor(Color.WHITE);
      int nX = 0;
      if (CFG.core.getProv(this.iProvinceID).getLvlOfFort() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bFort).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bFort).getHeight()));
         IMGManager.getIMG(Images.bFort)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bFort).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bFort).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bFort).getHeight(),
               (int)(IMGManager.getIMG(Images.bFort).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bFort).getHeight())),
               (int)(IMGManager.getIMG(Images.bFort).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bFort).getHeight()))
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfWatchTower() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bTower).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bTower).getHeight()));
         IMGManager.getIMG(Images.bTower)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bTower).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bTower).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bTower).getHeight(),
               (int)(IMGManager.getIMG(Images.bTower).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bTower).getHeight())),
               (int)(IMGManager.getIMG(Images.bTower).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bTower).getHeight()))
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfPort() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bPort).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bPort).getHeight()));
         IMGManager.getIMG(Images.bPort)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bPort).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bPort).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bPort).getHeight(),
               (int)(IMGManager.getIMG(Images.bPort).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bPort).getHeight())),
               (int)(IMGManager.getIMG(Images.bPort).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bPort).getHeight()))
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfFarm() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bFarm).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bFarm).getHeight()));
         IMGManager.getIMG(Images.bFarm)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bFarm).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bFarm).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bFarm).getHeight(),
               (int)(IMGManager.getIMG(Images.bFarm).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bFarm).getHeight())),
               (int)(IMGManager.getIMG(Images.bFarm).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bFarm).getHeight()))
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfWorkshop() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()));
         IMGManager.getIMG(Images.bWorkshop)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bWorkshop).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bWorkshop).getHeight(),
               (int)(IMGManager.getIMG(Images.bWorkshop).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight())),
               (int)(IMGManager.getIMG(Images.bWorkshop).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bWorkshop).getHeight()))
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfMarket() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bMarket).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bMarket).getHeight()));
         IMGManager.getIMG(Images.bMarket)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bMarket).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bMarket).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bMarket).getHeight(),
               (int)(IMGManager.getIMG(Images.bMarket).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bMarket).getHeight())),
               (int)(IMGManager.getIMG(Images.bMarket).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bMarket).getHeight()))
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfLibrary() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bLibrary).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bLibrary).getHeight()));
         IMGManager.getIMG(Images.bLibrary)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bLibrary).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bLibrary).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bLibrary).getHeight(),
               (int)(IMGManager.getIMG(Images.bLibrary).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bLibrary).getHeight())),
               (int)(IMGManager.getIMG(Images.bLibrary).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bLibrary).getHeight()))
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfArmoury() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bArmoury).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bArmoury).getHeight()));
         IMGManager.getIMG(Images.bArmoury)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bArmoury).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bArmoury).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bArmoury).getHeight(),
               (int)(IMGManager.getIMG(Images.bArmoury).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bArmoury).getHeight())),
               (int)(IMGManager.getIMG(Images.bArmoury).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bArmoury).getHeight()))
            );
      }

      if (CFG.core.getProv(this.iProvinceID).getLvlOfSupply() > 0) {
         nX -= CFG.PADD + (int)(IMGManager.getIMG(Images.bSupply).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bSupply).getHeight()));
         IMGManager.getIMG(Images.bSupply)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() + nX + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(Images.bSupply).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bSupply).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(Images.bSupply).getHeight(),
               (int)(IMGManager.getIMG(Images.bSupply).getWidth() * this.getImageScale2(IMGManager.getIMG(Images.bSupply).getHeight())),
               (int)(IMGManager.getIMG(Images.bSupply).getHeight() * this.getImageScale2(IMGManager.getIMG(Images.bSupply).getHeight()))
            );
      }

      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      Core.drawFlagRect(
         oSB,
         this.getPosXE() + CFG.PADD + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.flagRect2).getHeight() / 2 + iTranslateY,
         this.iLargestNationality
      );
      Renderer.drawText(
         oSB,
         CFG.FONT_BOLD_SMALL,
         this.getTextE(),
         this.getPosXE() + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawText(
         oSB,
         CFG.FONT_BOLD_SMALL,
         "" + this.sPopulation,
         this.getPosXE() + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 2 + this.getTextWidthU() + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         CFG.COLOR_TEXT_NUM_OF_PROVINCES
      );
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive
         ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE
         : (
            this.getIsClickable()
               ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : CFG.COLOR_TEXT_GRAY_NS)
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

   private final float getImageScale2(int nHeight) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / nHeight * 1.2F;
   }

   @Override
   public void buildElemHover() {
      try {
         List<MEHover_2E> nElements = new ArrayList<>();
         List<ME_Hover_2Type> nData = new ArrayList<>();
         if (CFG.core.getProv(this.iProvinceID).getLvlOfFort() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getFort_Name(CFG.core.getProv(this.iProvinceID).getLvlOfFort())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bFort, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfFort(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("HidesTheArmyFromTheSightOfViewOfWatchTower"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("DefenseBonus") + ": "));
            nData.add(
               new ME_Hover_2Type_Text("+" + BuildingsManager.getFort_DefenseBonus(CFG.core.getProv(this.iProvinceID).getLvlOfFort()) + "%", CFG.COLOR_POSITIVE)
            );
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfWatchTower() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getTower_Name(CFG.core.getProv(this.iProvinceID).getLvlOfWatchTower())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bTower, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfWatchTower(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AllowsToSeeTheArmyInNeighboringProvinces"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("DefenseBonus") + ": "));
            nData.add(
               new ME_Hover_2Type_Text(
                  "+" + BuildingsManager.getTower_DefenseBonus(CFG.core.getProv(this.iProvinceID).getLvlOfWatchTower()) + "%", CFG.COLOR_POSITIVE
               )
            );
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfPort() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getPort_Name(CFG.core.getProv(this.iProvinceID).getLvlOfPort())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bPort, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfPort(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AllowsYourArmyGoToTheSea"), CFG.COLOR_HOVER_TITLE));
            nData.add(new ME_Hover_2Type_Image(Images.icon_move_sea, CFG.PADD, 0));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("IncomeProduction") + ": "));
            nData.add(
               new ME_Hover_2Type_Text(
                  "+" + (int)(BuildingsManager.getPort_IncomeProduction(CFG.core.getProv(this.iProvinceID).getLvlOfPort()) * 100.0F) + "%", CFG.COLOR_POSITIVE
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfLibrary() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getLibrary_Name(CFG.core.getProv(this.iProvinceID).getLvlOfLibrary())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bLibrary, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfLibrary(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("+1"), CFG.COLOR_RESEARCH));
            nData.add(new ME_Hover_2Type_Image(Images.research, CFG.PADD, CFG.PADD));
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang
                     .get(
                        "ResearchPerTurnForEveryXPeopleInProvince",
                        BuildingsManager.getLibrary_ResearchPerPopulation(CFG.core.getProv(this.iProvinceID).getLvlOfLibrary())
                     ),
                  CFG.COLOR_HOVER_TITLE
               )
            );
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfFarm() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getFarm_Name(CFG.core.getProv(this.iProvinceID).getLvlOfFarm())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bFarm, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfFarm(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("GrowthRate") + ": "));
            nData.add(
               new ME_Hover_2Type_Text(
                  "+" + (int)(BuildingsManager.getFarm_GrowthRateBonus(CFG.core.getProv(this.iProvinceID).getLvlOfFarm()) * 100.0F) + "%", CFG.COLOR_POSITIVE
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.popGrowth, CFG.PADD, 0));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfWorkshop() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getWorkshop_Name(CFG.core.getProv(this.iProvinceID).getLvlOfWorkshop())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bWorkshop, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfWorkshop(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("IncomeProduction") + ": "));
            nData.add(
               new ME_Hover_2Type_Text(
                  "+" + (int)(BuildingsManager.getWorkshop_IncomeProduction(CFG.core.getProv(this.iProvinceID).getLvlOfWorkshop()) * 100.0F) + "%",
                  CFG.COLOR_POSITIVE
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.popGrowth, CFG.PADD, 0));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfMarket() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getMarket_Name(CFG.core.getProv(this.iProvinceID).getLvlOfMarket())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bMarket, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfMarket(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("IncomeTaxation") + ": "));
            nData.add(
               new ME_Hover_2Type_Text(
                  "+" + (int)(BuildingsManager.getMarket_IncomeTaxation(CFG.core.getProv(this.iProvinceID).getLvlOfMarket()) * 100.0F) + "%",
                  CFG.COLOR_POSITIVE
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.popGrowth, CFG.PADD, 0));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfArmoury() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getArmoury_Name(CFG.core.getProv(this.iProvinceID).getLvlOfArmoury())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bArmoury, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfArmoury(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("ReducesTheCostOfRecruitmentPerUnitByOneGold"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         if (CFG.core.getProv(this.iProvinceID).getLvlOfSupply() > 0) {
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get(BuildingsManager.getSupply_Name(CFG.core.getProv(this.iProvinceID).getLvlOfSupply())), CFG.COLOR_TEXT_NUM_OF_PROVINCES
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.bSupply, CFG.PADD, CFG.PADD));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Level") + ": ", CFG.COLOR_NEUTRAL));
            nData.add(new ME_Hover_2Type_Text("" + CFG.core.getProv(this.iProvinceID).getLvlOfSupply(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            nData.add(new ME_Hover_2Type_Text(" - "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("MilitaryUpkeep") + ": "));
            nData.add(
               new ME_Hover_2Type_Text(
                  "-" + (int)(BuildingsManager.getSupply_Bonus(CFG.core.getProv(this.iProvinceID).getLvlOfSupply()) * 100.0F) + "%", CFG.COLOR_POSITIVE
               )
            );
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }

         this.menuElemHover = new ME_Hover_v2(nElements);
      } catch (IndexOutOfBoundsException var3) {
      }
   }
}
