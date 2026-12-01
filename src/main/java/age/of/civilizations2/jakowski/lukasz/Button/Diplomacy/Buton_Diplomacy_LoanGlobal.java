package age.of.civilizations2.jakowski.lukasz.Button.Diplomacy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.ButtonStats;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Buton_Diplomacy_LoanGlobal extends ButtonStats {
   public int loanID;
   public int iCivA;
   private String sTurnLeft;
   private int iTurnLeftWidth;
   private String sTurnLeftDate;
   private int iTurnLeftDateWidth;
   private int iMoneyPerTurn;
   private String sCivName;
   private int iCivNameWidth;

   public Buton_Diplomacy_LoanGlobal(int i, int iCivA, int iMoneyPerTurn, int iMoney, int iTurnsLeft, int iPosX, int iPosY, int iWidth) {
      super("" + CFG.getNumberWthSpaces("" + iMoney), 0, iPosX, iPosY, iWidth, Math.max(CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4, CFG.BUTTON_H * 4 / 5), false);
      this.row = i % 2 == 0;
      this.loanID = i;
      this.iCivA = iCivA;
      this.iMoneyPerTurn = iMoneyPerTurn;
      this.sTurnLeft = CFG.lang.get("TurnsX", iTurnsLeft) + " ";
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), this.sTurnLeft);
      this.iTurnLeftWidth = (int)CFG.glyphLay.width;
      this.sCivName = CFG.core.getCiv(iCivA).getCivName() + ": ";
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), this.sCivName);
      this.iCivNameWidth = (int)CFG.glyphLay.width;
      this.sTurnLeftDate = "[" + GameCalendar.getDate_ByTurnID(GameCalendar.TURNID + iTurnsLeft) + "]";
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), this.sTurnLeftDate);
      this.iTurnLeftDateWidth = (int)CFG.glyphLay.width;
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (this.row) {
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.15F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE()
            );
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE()
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE() / 6,
               this.getHeightE()
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() - this.getWidthE() / 6 + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE() / 6,
               this.getHeightE(),
               true,
               false
            );
      } else {
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.05F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE()
            );
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE()
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE() / 6,
               this.getHeightE()
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() - this.getWidthE() / 6 + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               this.getWidthE() / 6,
               this.getHeightE(),
               true,
               false
            );
      }

      if (isActive || this.getIsHovered()) {
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, isActive ? 0.345F : 0.265F));
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               this.getHeightE() - 2
            );
      }

      if (this.row) {
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.625F));
         IMGManager.getIMG(Images.pix255)
            .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, this.getWidthE(), 1);
         IMGManager.getIMG(Images.pix255)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
               this.getWidthE()
            );
      } else {
         oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.375F));
         IMGManager.getIMG(Images.pix255)
            .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, this.getWidthE(), 1);
         IMGManager.getIMG(Images.pix255)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
               this.getWidthE()
            );
      }

      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      try {
         oSB.setColor(
            new Color(
               CFG.core.getCiv(this.iCivA).getR() / 255.0F, CFG.core.getCiv(this.iCivA).getG() / 255.0F, CFG.core.getCiv(this.iCivA).getB() / 255.0F, 1.0F
            )
         );
      } catch (IndexOutOfBoundsException ex) {
         oSB.setColor(
            new Color(
               CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getR(),
               CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getG(),
               CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getB(),
               1.0F
            )
         );
      }

      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + CFG.PADD * 2 + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall)) / 2
               - IMGManager.getIMG(Images.pix255).getHeight()
               + iTranslateY,
            2,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      oSB.setColor(Color.WHITE);
      Core.drawFlagRect(
         oSB,
         this.getPosXE() + CFG.PADD * 2 + 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.flagRect2).getHeight() / 2 + iTranslateY,
         this.iCivA
      );
      IMGManager.getIMG(Images.diploLoan)
         .draw(
            oSB,
            this.getPosXE() + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 3 + 2 + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.diploLoan).getHeight() / 2 + iTranslateY
         );
      IMGManager.getIMG(Images.topGold())
         .drawO(
            oSB,
            this.getPosXE()
               + IMGManager.getIMG(Images.flagRect2).getWidth()
               + CFG.PADD * 6
               + this.iCivNameWidth
               + IMGManager.getIMG(Images.diploLoan).getWidth()
               + 2
               + this.getTextWidthU()
               + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.topGold()).getHeight() * this.getImageScale(Images.topGold())) / 2
               - IMGManager.getIMG(Images.topGold()).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.topGold()).getWidth() * this.getImageScale(Images.topGold())),
            (int)(IMGManager.getIMG(Images.topGold()).getHeight() * this.getImageScale(Images.topGold()))
         );
      IMGManager.getIMG(Images.time)
         .drawO(
            oSB,
            this.getPosXE()
               + this.getWidthE()
               - (int)(IMGManager.getIMG(Images.time).getWidth() * this.getImageScale(Images.time))
               - CFG.PADD * 2
               + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.time).getHeight() * this.getImageScale(Images.time)) / 2
               - IMGManager.getIMG(Images.time).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.time).getWidth() * this.getImageScale(Images.time)),
            (int)(IMGManager.getIMG(Images.time).getHeight() * this.getImageScale(Images.time))
         );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.getTextE(),
         this.getPosXE()
            + IMGManager.getIMG(Images.flagRect2).getWidth()
            + CFG.PADD * 5
            + this.iCivNameWidth
            + IMGManager.getIMG(Images.diploLoan).getWidth()
            + 2
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() / 2.0F) + iTranslateY,
         isActive ? CFG.COLOR_GOLD_ACTIVE : (this.getIsHovered() ? CFG.COLOR_GOLD_HOVER : CFG.COLOR_GOLD)
      );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sCivName,
         this.getPosXE() + IMGManager.getIMG(Images.flagRect2).getWidth() + CFG.PADD * 4 + IMGManager.getIMG(Images.diploLoan).getWidth() + 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() / 2.0F) + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sTurnLeft,
         this.getPosXE()
            + this.getWidthE()
            - CFG.PADD * 3
            - (int)(IMGManager.getIMG(Images.time).getWidth() * this.getImageScale(Images.time))
            - this.iTurnLeftWidth
            - this.iTurnLeftDateWidth
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() / 2.0F) + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sTurnLeftDate,
         this.getPosXE()
            + this.getWidthE()
            - CFG.PADD * 3
            - (int)(IMGManager.getIMG(Images.time).getWidth() * this.getImageScale(Images.time))
            - this.iTurnLeftDateWidth
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() / 2.0F) + iTranslateY,
         CFG.COLOR_NEUTRAL
      );
      oSB.setColor(Color.WHITE);
   }

   @Override
   public ButtonM.Checkbox buildCheckbox() {
      return this.checkbox
         ? new ButtonM.Checkbox() {
            @Override
            public void drawCheckBox(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean scrollableY) {
               if (Buton_Diplomacy_LoanGlobal.this.getCheckboxSt()) {
                  oSB.setColor(new Color(0.55F, 0.8F, 0.0F, 0.2F));
               } else {
                  oSB.setColor(new Color(0.8F, 0.137F, 0.0F, 0.15F));
               }

               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Buton_Diplomacy_LoanGlobal.this.getPosXE() + iTranslateX,
                     Buton_Diplomacy_LoanGlobal.this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + 1 + iTranslateY,
                     Buton_Diplomacy_LoanGlobal.this.getWidthE(),
                     Buton_Diplomacy_LoanGlobal.this.getHeightE() - 2,
                     true,
                     false
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     Buton_Diplomacy_LoanGlobal.this.getPosXE() + iTranslateX,
                     Buton_Diplomacy_LoanGlobal.this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + 1 + iTranslateY,
                     Buton_Diplomacy_LoanGlobal.this.getWidthE(),
                     Buton_Diplomacy_LoanGlobal.this.getHeightE() / 4,
                     false,
                     false
                  );
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     Buton_Diplomacy_LoanGlobal.this.getPosXE() + iTranslateX,
                     Buton_Diplomacy_LoanGlobal.this.getPosY()
                        - IMGManager.getIMG(Images.gradient).getHeight()
                        + Buton_Diplomacy_LoanGlobal.this.getHeightE()
                        - 1
                        + iTranslateY
                        - Buton_Diplomacy_LoanGlobal.this.getHeightE() / 4,
                     Buton_Diplomacy_LoanGlobal.this.getWidthE(),
                     Buton_Diplomacy_LoanGlobal.this.getHeightE() / 4,
                     false,
                     true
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

   private final float getImageScale(int nImageID) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight() < 1.0F
         ? (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight()
         : 1.0F;
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE : (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS : CFG.COLOR_TEXT_GRAY_NS_HOVER);
   }

   @Override
   public void buildElemHover() {
      List<MEHover_2E> nElements = new ArrayList<>();
      List<ME_Hover_2Type> nData = new ArrayList<>();
      nData.add(new ME_Hover_2Type_Flag_Big(this.iCivA, 0, CFG.PADD));
      nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.iCivA).getCivName() + ": "));
      nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Loan"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
      nData.add(new ME_Hover_2Type_Image_Big(Images.diploLoan, CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_Space());
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_Text(CFG.lang.get("GoldPerTurn") + ": "));
      nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + this.iMoneyPerTurn), CFG.COLOR_NEGATIVE_2));
      nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Total") + ": "));
      nData.add(new ME_Hover_2Type_Text("" + this.getTextE(), CFG.COLOR_NEGATIVE_2));
      nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      this.menuElemHover = new ME_Hover_v2(nElements);
   }

   @Override
   public int getSFXElem() {
      return SFXManager.SFX_CLICK2;
   }

   @Override
   public int getCurr() {
      return this.iCivA;
   }
}
