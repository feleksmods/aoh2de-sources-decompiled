package age.of.civilizations2.jakowski.lukasz.Button.Peace;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Button_PeaceTreaty_VicPoints extends ButtonM {
   public static final float TEXT_SCALE = 0.6F;
   public int iCivID = 0;
   private boolean row = false;
   private String sVicPoints;
   private int iVicPointsWidth = 0;

   public Button_PeaceTreaty_VicPoints(int nCivID, int nPointsLeft, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable) {
      super.init("" + nPointsLeft, 0, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false);
      this.iCivID = nCivID;
      this.sVicPoints = CFG.lang.get("VictoryPoints") + ": ";
      CFG.glyphLay.setText(CFG.fontMain.get(0), this.sVicPoints);
      this.iVicPointsWidth = (int)(CFG.glyphLay.width * 0.6F);
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (this.row) {
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.4F));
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
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1
            );
         IMGManager.getIMG(Images.line32Off1)
            .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY, this.getWidthE(), 1);
         if (isActive || this.getIsHovered()) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.35F));
            IMGManager.getIMG(Images.sliderGradient)
               .drawO(
                  oSB,
                  this.getPosXE() + iTranslateX,
                  this.getPosY() + 1 - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
                  this.getWidthE(),
                  this.getHeightE() - 2,
                  true,
                  false
               );
         }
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
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1
            );
         IMGManager.getIMG(Images.line32Off1)
            .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY, this.getWidthE(), 1);
         if (isActive || this.getIsHovered()) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.45F));
            IMGManager.getIMG(Images.sliderGradient)
               .drawO(
                  oSB,
                  this.getPosXE() + iTranslateX,
                  this.getPosY() + 1 - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
                  this.getWidthE(),
                  this.getHeightE() - 2,
                  true,
                  false
               );
         }
      }

      oSB.setColor(Color.WHITE);
   }

   private final float getImageScale(int nHeight) {
      return CFG.TEXT_HEIGHT_DEFAULT * 0.8F / nHeight;
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      CFG.core
         .getCiv(this.iCivID)
         .getFlagC()
         .drawO(
            oSB,
            this.getPosXE() + CFG.PADD + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - CFG.core.getCiv(this.iCivID).getFlagC().getHeight() + iTranslateY,
            CFG.CIV_FLAG_WIDTH,
            CFG.CIV_FLAG_HEIGHT
         );
      IMGManager.getIMG(Images.flagRectSmall)
         .drawO(oSB, this.getPosXE() + CFG.PADD + iTranslateX, this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
      IMGManager.getIMG(Images.victoryPoints)
         .drawO(
            oSB,
            this.getPosXE() + CFG.CIV_FLAG_WIDTH + CFG.PADD * 2 + this.iVicPointsWidth + (int)(this.getTextWidthU() * 0.6F) + CFG.PADD + iTranslateX,
            this.getPosY()
               + 1
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.victoryPoints).getHeight() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight())) / 2
               + iTranslateY
               - IMGManager.getIMG(Images.victoryPoints).getHeight(),
            (int)(IMGManager.getIMG(Images.victoryPoints).getWidth() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight())),
            (int)(IMGManager.getIMG(Images.victoryPoints).getHeight() * this.getImageScale(IMGManager.getIMG(Images.victoryPoints).getHeight()))
         );
      CFG.fontMain.get(0).getData().setScale(0.6F);
      CFG.drawTextDefault(
         oSB,
         this.sVicPoints,
         this.getPosXE() + CFG.CIV_FLAG_WIDTH + CFG.PADD * 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() * 0.6F / 2.0F) + iTranslateY,
         this.getColorE(isActive)
      );
      CFG.drawTextDefault(
         oSB,
         this.getTextE(),
         this.getPosXE() + CFG.CIV_FLAG_WIDTH + CFG.PADD * 2 + this.iVicPointsWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() * 0.6F / 2.0F) + iTranslateY,
         CFG.COLOR_TEXT_NUM_OF_PROVINCES
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
   }

   @Override
   public void buildElemHover() {
      try {
         List<MEHover_2E> nElements = new ArrayList<>();
         List<ME_Hover_2Type> nData = new ArrayList<>();
         nData.add(new ME_Hover_2Type_Flag_Big(CFG.getActiveCivInfoId()));
         nData.add(new ME_Hover_2Type_Image_Big(Images.victoryPoints, 0, CFG.PADD));
         nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
         nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Opinion") + ": "));
         nData.add(
            new ME_Hover_2Type_Text_Big(
               "" + (int)(CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) * 10.0F) / 10.0F,
               this.getOpinionColor((int)CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()))
            )
         );
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         this.menuElemHover = new ME_Hover_v2(nElements);
      } catch (IndexOutOfBoundsException ex) {
         this.menuElemHover = null;
      }
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive
         ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE
         : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : CFG.COLOR_TEXT_GRAY_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
   }

   public final Color getOpinionColor(int nOpinion) {
      return nOpinion > 0 ? CFG.COLOR_POSITIVE : (nOpinion == 0 ? CFG.COLOR_NEUTRAL : CFG.COLOR_NEGATIVE_2);
   }

   @Override
   public void setCurr(int nCurrent) {
      this.row = nCurrent == 1;
   }

   @Override
   public int getCurr() {
      return this.iCivID;
   }
}
