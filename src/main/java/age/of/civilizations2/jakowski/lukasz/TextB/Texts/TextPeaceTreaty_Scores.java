package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Ideology_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.TextB.Text;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class TextPeaceTreaty_Scores extends Text {
   private boolean row = false;
   private int iCivID;
   private Color colorWarScore;

   public TextPeaceTreaty_Scores(int nCivID, int iVicPointsLeft, int iPosX, int iPosY, int iWidth) {
      super(
         "" + iVicPointsLeft,
         CFG.PADD * 2,
         iPosX,
         iPosY,
         iWidth,
         Math.max(CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4, IMGManager.getIMG(Images.flagRect2).getHeight() + CFG.PADD * 4),
         CFG.FONT_BOLD_SMALL
      );
      this.iCivID = nCivID;
      if (iVicPointsLeft > 0) {
         this.colorWarScore = CFG.COLOR_TEXT_NUM_OF_PROVINCES;
      } else if (iVicPointsLeft < 0) {
         this.colorWarScore = CFG.COLOR_NEGATIVE_2;
      } else {
         this.colorWarScore = CFG.COLOR_NEUTRAL;
      }

      if (this.getWidthE() > iWidth) {
         this.setWidthE(iWidth);
      }
   }

   @Override
   public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      if (this.row) {
         if (!isActive && !this.getIsHovered()) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.9F));
         } else {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.8F));
         }

         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE(),
               false,
               false
            );
         this.drawActive(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE() / 2,
               this.getHeightE(),
               false,
               false
            );
         oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               false,
               false
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               false,
               false
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               false,
               false
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 2 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               false,
               false
            );
         oSB.setColor(Color.WHITE);
      } else {
         if (!isActive && !this.getIsHovered()) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.75F));
         } else {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.65F));
         }

         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE(),
               false,
               false
            );
         this.drawActive(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE() / 2,
               this.getHeightE(),
               false,
               false
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               false,
               false
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               false,
               false
            );
         oSB.setColor(Color.WHITE);
      }

      if (isActive) {
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.7F));
      } else if (this.getIsHovered()) {
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.775F));
      } else {
         oSB.setColor(Color.WHITE);
      }

      IMGManager.getIMG(Images.victoryPoints)
         .drawO(
            oSB,
            this.getPosXE() + CFG.PADD + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 2 + this.getTextWidthU() + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.victoryPoints).getHeight() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight())) / 2
               + iTranslateY
               - IMGManager.getIMG(Images.victoryPoints).getHeight(),
            (int)(IMGManager.getIMG(Images.victoryPoints).getWidth() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight())),
            (int)(IMGManager.getIMG(Images.victoryPoints).getHeight() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight()))
         );
      Core.drawFlagRect(
         oSB,
         this.getPosXE() + CFG.PADD + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.flagRect2).getHeight() / 2 + iTranslateY,
         this.iCivID
      );
      oSB.setColor(Color.WHITE);
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sText,
         this.getPosXE() + CFG.PADD + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.iTextHeight / 2 + iTranslateY,
         this.colorWarScore
      );
   }

   public void drawActive(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      if (CFG.peaceTreatyData.brushCivID == this.getCurr()) {
         oSB.setColor(new Color(CFG.COLOR_POSITIVE.r, CFG.COLOR_POSITIVE.g, CFG.COLOR_POSITIVE.b, 0.825F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE() * 3 / 4,
               this.getHeightE(),
               false,
               false
            );
      }
   }

   private final float getImageScale(int nHeight) {
      return CFG.TEXT_HEIGHT_DEFAULT * 1.1F / nHeight;
   }

   @Override
   public Color getColor(boolean isActive) {
      return isActive
         ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE
         : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : CFG.COLOR_TEXT_GRAY_NS) : new Color(0.78F, 0.78F, 0.78F, 0.7F));
   }

   @Override
   public void buildElemHover() {
      List<MEHover_2E> nElements = new ArrayList<>();
      List<ME_Hover_2Type> nData = new ArrayList<>();
      nData.add(new ME_Hover_2Type_Flag_Big(this.iCivID));
      nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.iCivID).getCivName(), CFG.COLOR_HOVER_TITLE));
      nData.add(new ME_Hover_2Type_Ideology_Big(CFG.core.getCiv(this.iCivID).getIdeology(), CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Score") + ": "));
      nData.add(new ME_Hover_2Type_Text("" + this.getTextE(), this.colorWarScore));
      nData.add(new ME_Hover_2Type_Image(Images.victoryPoints, CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();

      for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         if (CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == this.iCivID) {
            for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.size(); j++) {
               nData.add(new ME_Hover_2Type_Flag(this.iCivID));
               nData.add(new ME_Hover_2Type_Text(CFG.core.getProv(CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).getName()));
               nData.add(new ME_Hover_2Type_Image(Images.victoryPoints, CFG.PADD, CFG.PADD));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + CFG.peaceTreatyData.drawProvOwners.get(CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).iProvinceValue,
                     CFG.COLOR_TEXT_NUM_OF_PROVINCES
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }
            break;
         }
      }

      for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
         if (CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == this.iCivID) {
            for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.size(); j++) {
               nData.add(new ME_Hover_2Type_Flag(this.iCivID));
               nData.add(new ME_Hover_2Type_Text(CFG.core.getProv(CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).getName()));
               nData.add(new ME_Hover_2Type_Image(Images.victoryPoints, CFG.PADD, CFG.PADD));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + CFG.peaceTreatyData.drawProvOwners.get(CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).iProvinceValue,
                     CFG.COLOR_TEXT_NUM_OF_PROVINCES
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }
            break;
         }
      }

      this.menuElemHover = new ME_Hover_v2(nElements);
   }

   @Override
   public void setCurr(int nCurrent) {
      this.row = nCurrent == 0;
   }

   @Override
   public int getSFXElem() {
      return SFXManager.SFX_CLICK2;
   }

   @Override
   public void setTextE(String sText) {
      this.sText = sText;

      try {
         CFG.glyphLay.setText(CFG.fontMain.get(0), sText);
         this.iTextWidth = (int)CFG.glyphLay.width;
         this.iTextHeight = (int)CFG.glyphLay.height;
         if (this.getHeightE() < this.iTextHeight) {
            this.setHeightE(this.iTextHeight);
         }
      } catch (NullPointerException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }
      } catch (IndexOutOfBoundsException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }
      }
   }

   @Override
   public int getCurr() {
      return this.iCivID;
   }

   @Override
   public void actionElem(int iID) {
      CFG.peaceTreatyData.brushCivID = this.getCurr();

      try {
         CFG.toastM.addM(CFG.core.getCiv(CFG.peaceTreatyData.brushCivID).getCivName(), CFG.COLOR_POSITIVE);
         CFG.toastM.setTimeInView(1500);
      } catch (IndexOutOfBoundsException var3) {
      }
   }
}
