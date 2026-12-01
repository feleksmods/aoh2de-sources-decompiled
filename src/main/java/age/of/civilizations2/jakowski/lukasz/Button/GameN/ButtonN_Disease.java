package age.of.civilizations2.jakowski.lukasz.Button.GameN;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.ButtonDiplomacy;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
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

public class ButtonN_Disease extends ButtonM {
   public long lTime = 0L;
   public float fAlphaMod = 0.0F;
   public boolean backAnimation = false;
   public static final float TEXT_COST_SCALE = 0.7F;
   public static final float TEXT_MOVEMENT_COST_SCALE = 0.7F;
   public boolean row = false;
   private int iProvinceID = 0;
   private String sDeathsTEXT;
   private int iDeathsTEXTWidth;
   private String sDeaths;
   private int iDeathsWidth;
   private Color relationColor;
   public Color oColor;
   public String sProvinces;
   public int iDiseaseID;
   public int fontID2 = 0;

   public ButtonN_Disease(int iDiseaseID, Color nColor, String sText, int nOutbreakProvinceID, int nDeaths, String sProvinces, int iPosX, int iPosY, int iWidth) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      this.fontID2 = CFG.FONT_BOLD_SMALL;
      super.init(sText, 0, iPosX, iPosY, iWidth, CFG.BUTTON_H, true, true, false, false);
      this.iProvinceID = nOutbreakProvinceID;
      this.oColor = nColor;
      this.iDiseaseID = iDiseaseID;
      this.fontID = CFG.FONT_BOLD_SMALL;
      this.fontID2 = CFG.FONT_BOLD_SMALL;
      this.sDeaths = CFG.getNumberWthSpaces("" + nDeaths);
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID2), this.sDeaths);
      this.iDeathsWidth = (int)CFG.glyphLay.width;
      this.sDeathsTEXT = CFG.lang.get("Deaths") + ": ";
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID2), this.sDeathsTEXT);
      this.iDeathsTEXTWidth = (int)CFG.glyphLay.width;
      this.relationColor = nDeaths > 0 ? CFG.COLOR_NEGATIVE_2 : CFG.COLOR_NEUTRAL2;
      this.sProvinces = sProvinces;
   }

   @Override
   public ButtonM.Checkbox buildCheckbox() {
      return this.checkbox
         ? new ButtonM.Checkbox() {
            @Override
            public void drawCheckBox(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean scrollableY) {
               if (ButtonN_Disease.this.getCheckboxSt()) {
                  oSB.setColor(new Color(CFG.COLOR_POSITIVE.r, CFG.COLOR_POSITIVE.g, CFG.COLOR_POSITIVE.b, 0.2F));
                  IMGManager.getIMG(Images.patternSquareTiny)
                     .draw2O(
                        oSB,
                        ButtonN_Disease.this.getPosXE() + iTranslateX,
                        ButtonN_Disease.this.getPosY() - IMGManager.getIMG(Images.patternSquareTiny).getHeight() + 1 + iTranslateY,
                        ButtonDiplomacy.iDiploWidth,
                        ButtonN_Disease.this.getHeightE() - 2,
                        true,
                        false
                     );
                  oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
                  IMGManager.getIMG(Images.gradient)
                     .drawO(
                        oSB,
                        ButtonN_Disease.this.getPosXE() + iTranslateX,
                        ButtonN_Disease.this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + 1 + iTranslateY,
                        ButtonDiplomacy.iDiploWidth,
                        ButtonN_Disease.this.getHeightE() / 4,
                        false,
                        false
                     );
                  IMGManager.getIMG(Images.gradient)
                     .drawO(
                        oSB,
                        ButtonN_Disease.this.getPosXE() + iTranslateX,
                        ButtonN_Disease.this.getPosY()
                           - IMGManager.getIMG(Images.gradient).getHeight()
                           + ButtonN_Disease.this.getHeightE()
                           - 1
                           + iTranslateY
                           - ButtonN_Disease.this.getHeightE() / 4,
                        ButtonDiplomacy.iDiploWidth,
                        ButtonN_Disease.this.getHeightE() / 4,
                        false,
                        true
                     );
                  oSB.setColor(Color.WHITE);
               }
            }
         }
         : new ButtonM.Checkbox() {
            @Override
            public void drawCheckBox(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean scrollableY) {
            }
         };
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      oSB.setColor(new Color(this.oColor.r, this.oColor.g, this.oColor.b, 0.125F));
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            ButtonDiplomacy.iDiploWidth,
            this.getHeightE()
         );
      oSB.setColor(new Color(this.oColor.r, this.oColor.g, this.oColor.b, 0.625F));
      IMGManager.getIMG(Images.patternSquareTiny)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.patternSquareTiny).getHeight() + iTranslateY,
            ButtonDiplomacy.iDiploWidth,
            this.getHeightE(),
            true,
            false
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth - CFG.PADD * 2 + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            CFG.PADD * 2,
            this.getHeightE(),
            true,
            false
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            CFG.PADD * 2,
            this.getHeightE(),
            false,
            false
         );
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.35F));
      IMGManager.getIMG(Images.line32Vertical)
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.line32Vertical).getHeight() + iTranslateY,
            1,
            this.getHeightE()
         );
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

      try {
         if (CFG.core.getProv(CFG.core.getActiveProvID()).provGD.provincePlague != null
            && CFG.core.getProv(CFG.core.getActiveProvID()).provGD.provincePlague.iPlagueID_InGame == this.iDiseaseID) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.825F));
            IMGManager.getIMG(Images.sliderGradient)
               .drawO(
                  oSB,
                  this.getPosXE() + ButtonDiplomacy.iDiploWidth + iTranslateX,
                  this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
                  this.getWidthE() - ButtonDiplomacy.iDiploWidth,
                  this.getHeightE()
               );
         }
      } catch (IndexOutOfBoundsException var6) {
      } catch (NullPointerException var7) {
      }

      oSB.setColor(Color.WHITE);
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

      if (this.iProvinceID >= 0 && CFG.core.getProv(this.iProvinceID).getCivId() > 0) {
         CFG.core
            .getCiv(CFG.core.getProv(this.iProvinceID).getCivId())
            .getFlagC()
            .drawO(
               oSB,
               this.getPosXE() + ButtonDiplomacy.iDiploWidth / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - CFG.CIV_FLAG_HEIGHT / 2
                  - CFG.core.getCiv(CFG.core.getProv(this.iProvinceID).getCivId()).getFlagC().getHeight()
                  + iTranslateY,
               CFG.CIV_FLAG_WIDTH,
               CFG.CIV_FLAG_HEIGHT
            );
      } else {
         IMGManager.getIMG(Images.randomCivilizationFlag)
            .drawO(
               oSB,
               this.getPosXE() + ButtonDiplomacy.iDiploWidth / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
               this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY - IMGManager.getIMG(Images.randomCivilizationFlag).getHeight(),
               CFG.CIV_FLAG_WIDTH,
               CFG.CIV_FLAG_HEIGHT
            );
      }

      IMGManager.getIMG(Images.flagRectSmall)
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY - IMGManager.getIMG(Images.flagRectSmall).getHeight(),
            CFG.CIV_FLAG_WIDTH,
            CFG.CIV_FLAG_HEIGHT
         );
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.disease)
         .drawO(
            oSB,
            this.getPosXE() + CFG.PADD + ButtonDiplomacy.iDiploWidth + this.iDeathsWidth + this.iDeathsTEXTWidth + CFG.PADD + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               + CFG.PADD / 2
               + this.getTextHeight() / 2
               - (int)(IMGManager.getIMG(Images.disease).getHeight() * this.getImageScale(Images.disease, 1.0F)) / 2
               - IMGManager.getIMG(Images.disease).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.disease).getWidth() * this.getImageScale(Images.disease, 1.0F)),
            (int)(IMGManager.getIMG(Images.disease).getHeight() * this.getImageScale(Images.disease, 1.0F))
         );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.getTextE(),
         this.getPosXE() + CFG.PADD + ButtonDiplomacy.iDiploWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() - CFG.PADD / 2 + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID2,
         this.sDeathsTEXT,
         this.getPosXE() + CFG.PADD + ButtonDiplomacy.iDiploWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 + CFG.PADD / 2 + iTranslateY,
         CFG.COLOR_TEXT_GRAY_NS_HOVER
      );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID2,
         this.sDeaths,
         this.getPosXE() + CFG.PADD + ButtonDiplomacy.iDiploWidth + this.iDeathsTEXTWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 + CFG.PADD / 2 + iTranslateY,
         this.relationColor
      );
   }

   public float getImageScale(int nImageID, float nTextScale) {
      return CFG.TEXT_HEIGHT_DEFAULT * nTextScale / IMGManager.getIMG(nImageID).getHeight();
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive
         ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE
         : (
            this.getIsClickable()
               ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : CFG.COLOR_TEXT_GRAY_NS)
               : new Color(CFG.COLOR_NEGATIVE_2.r, CFG.COLOR_NEGATIVE_2.g, CFG.COLOR_NEGATIVE_2.b, 0.525F)
         );
   }

   @Override
   public void buildElemHover() {
      try {
         List<MEHover_2E> nElements = new ArrayList<>();
         List<ME_Hover_2Type> nData = new ArrayList<>();
         nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Name") + ": "));
         nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_NEGATIVE_2));
         nData.add(new ME_Hover_2Type_Image_Big(Images.disease, CFG.PADD, 0));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_Space());
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Deaths") + ": "));
         nData.add(new ME_Hover_2Type_Text(this.sDeaths, CFG.COLOR_NEGATIVE_2));
         nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_Text(CFG.lang.get("OutbreakOfDisease") + ": "));
         nData.add(
            new ME_Hover_2Type_Text(
               CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.iProvinceID)
                  ? CFG.core.getProv(this.iProvinceID).getName()
                  : CFG.lang.get("Undiscovered"),
               CFG.COLOR_TEXT_NUM_OF_PROVINCES
            )
         );
         nData.add(
            new ME_Hover_2Type_Flag(
               CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.iProvinceID) ? CFG.core.getProv(this.iProvinceID).getCivId() : -1, CFG.PADD, 0
            )
         );
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_Space());
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Provinces") + ": "));
         nData.add(new ME_Hover_2Type_Text(this.sProvinces, CFG.COLOR_HOVER_TITLE));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         this.menuElemHover = new ME_Hover_v2(nElements);
      } catch (IndexOutOfBoundsException e) {
         this.menuElemHover = null;
      } catch (NullPointerException ex) {
         this.menuElemHover = null;
      }
   }

   @Override
   public void setCurr(int nCurrent) {
      this.row = nCurrent == 1;
   }

   @Override
   public int getCurr() {
      return this.iProvinceID;
   }
}
