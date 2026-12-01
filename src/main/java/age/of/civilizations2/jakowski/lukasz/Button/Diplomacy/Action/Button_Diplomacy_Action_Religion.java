package age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Action;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.ButtonDiplomacy;
import age.of.civilizations2.jakowski.lukasz.TextB.Sparks.SparksAnimation;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Diplomacy_Action_Religion extends ButtonM {
   public int religionID = 0;
   private boolean row = false;
   public SparksAnimation sparksAnimation;
   public Button_Diplomacy_Action_Religion.TextD taxation;
   public Button_Diplomacy_Action_Religion.TextD goods;
   public Button_Diplomacy_Action_Religion.TextD investments;
   public Button_Diplomacy_Action_Religion.TextD research;
   public Button_Diplomacy_Action_Religion.TextD militaryUpkeep;

   public Button_Diplomacy_Action_Religion(
      int nReligionID, String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable
   ) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      super.init(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false);
      this.sparksAnimation = new SparksAnimation();
      this.religionID = nReligionID;
   }

   public Button_Diplomacy_Action_Religion(
      int nReligionID, String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable, boolean checkBox
   ) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      super.init(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, true, checkBox, false);
      this.sparksAnimation = new SparksAnimation();
      this.religionID = nReligionID;
      if (CFG.religionManager.getReligion(nReligionID).ACCEPTABLE_TAXATION != 0.0F) {
         this.taxation = new Button_Diplomacy_Action_Religion.TextD(
            (CFG.religionManager.getReligion(nReligionID).ACCEPTABLE_TAXATION > 0.0F ? "+" : "")
               + (int)(CFG.religionManager.getReligion(nReligionID).ACCEPTABLE_TAXATION * 100.0F)
               + "%"
         );
      }

      if (CFG.religionManager.getReligion(nReligionID).MIN_GOODS != 0.0F) {
         this.goods = new Button_Diplomacy_Action_Religion.TextD(
            (CFG.religionManager.getReligion(nReligionID).MIN_GOODS > 0.0F ? "+" : "")
               + (int)(CFG.religionManager.getReligion(nReligionID).MIN_GOODS * 100.0F)
               + "%"
         );
      }

      if (CFG.religionManager.getReligion(nReligionID).MIN_INVESTMENTS != 0.0F) {
         this.investments = new Button_Diplomacy_Action_Religion.TextD(
            (CFG.religionManager.getReligion(nReligionID).MIN_INVESTMENTS > 0.0F ? "+" : "")
               + (int)(CFG.religionManager.getReligion(nReligionID).MIN_INVESTMENTS * 100.0F)
               + "%"
         );
      }

      if (CFG.religionManager.getReligion(nReligionID).RESEARCH_COST != 0.0F) {
         this.research = new Button_Diplomacy_Action_Religion.TextD(
            (CFG.religionManager.getReligion(nReligionID).RESEARCH_COST > 0.0F ? "+" : "")
               + (int)(CFG.religionManager.getReligion(nReligionID).RESEARCH_COST * 100.0F)
               + "%"
         );
      }

      if (CFG.religionManager.getReligion(nReligionID).MILITARY_UPKEEP != 0.0F) {
         this.militaryUpkeep = new Button_Diplomacy_Action_Religion.TextD(
            (CFG.religionManager.getReligion(nReligionID).MILITARY_UPKEEP > 0.0F ? "+" : "")
               + (int)(CFG.religionManager.getReligion(nReligionID).MILITARY_UPKEEP * 100.0F)
               + "%"
         );
      }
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

      if (this.getIsHovered()) {
         oSB.setColor(SparksAnimation.sparksColors2);
         this.sparksAnimation.draw2(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
      }

      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      float scale = (float)IMGManager.getIMG(Images.technology).getHeight() / CFG.religionManager.religionImages.get(this.religionID).getHeight();
      CFG.religionManager
         .religionImages
         .get(this.religionID)
         .draw(
            oSB,
            this.getPosXE()
               + (ButtonDiplomacy.iDiploWidth - (int)(CFG.religionManager.religionImages.get(this.religionID).getWidth() * scale)) / 2
               + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - (int)(CFG.religionManager.religionImages.get(this.religionID).getHeight() * scale) / 2 + iTranslateY,
            (int)(CFG.religionManager.religionImages.get(this.religionID).getWidth() * scale),
            (int)(CFG.religionManager.religionImages.get(this.religionID).getHeight() * scale)
         );
      Renderer.drawText(
         oSB,
         this.fontID,
         this.getTextE(),
         this.getPosXE() + ButtonDiplomacy.iDiploWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         this.getColorE(isActive)
      );
      int pX = this.getPosXE() + this.getWidthE() - CFG.PADD * 2 + iTranslateX;
      int pYI = this.getPosY() + this.getHeightE() / 2 + iTranslateY;
      int pYT = this.getPosY() + this.getHeightE() / 2 - CFG.TEXT_HEIGHT_DEFAULT_SMALL / 2 + iTranslateY;
      int img = Images.topGold();
      int imgW = 0;
      int imgH = 0;
      if (this.taxation != null) {
         img = Images.topGold();
         imgW = (int)(IMGManager.getIMG(img).getWidth() * this.getImageScale(img));
         imgH = (int)(IMGManager.getIMG(img).getHeight() * this.getImageScale(img));
         pX -= this.taxation.textW;
         Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.taxation.text, pX, pYT, this.getColorE(isActive));
         pX += -CFG.PADD - imgW;
         IMGManager.getIMG(img).draw(oSB, pX, pYI - imgH / 2, imgW, imgH);
         pX += -CFG.PADD;
      }

      if (this.goods != null) {
         img = Images.goods;
         imgW = (int)(IMGManager.getIMG(img).getWidth() * this.getImageScale(img));
         imgH = (int)(IMGManager.getIMG(img).getHeight() * this.getImageScale(img));
         pX -= this.goods.textW;
         Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.goods.text, pX, pYT, this.getColorE(isActive));
         pX += -CFG.PADD - imgW;
         IMGManager.getIMG(img).draw(oSB, pX, pYI - imgH / 2, imgW, imgH);
         pX += -CFG.PADD;
      }

      if (this.investments != null) {
         img = Images.development;
         imgW = (int)(IMGManager.getIMG(img).getWidth() * this.getImageScale(img));
         imgH = (int)(IMGManager.getIMG(img).getHeight() * this.getImageScale(img));
         pX -= this.investments.textW;
         Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.investments.text, pX, pYT, this.getColorE(isActive));
         pX += -CFG.PADD - imgW;
         IMGManager.getIMG(img).draw(oSB, pX, pYI - imgH / 2, imgW, imgH);
         pX += -CFG.PADD;
      }

      if (this.research != null) {
         img = Images.research;
         imgW = (int)(IMGManager.getIMG(img).getWidth() * this.getImageScale(img));
         imgH = (int)(IMGManager.getIMG(img).getHeight() * this.getImageScale(img));
         pX -= this.research.textW;
         Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.research.text, pX, pYT, this.getColorE(isActive));
         pX += -CFG.PADD - imgW;
         IMGManager.getIMG(img).draw(oSB, pX, pYI - imgH / 2, imgW, imgH);
         pX += -CFG.PADD;
      }

      if (this.militaryUpkeep != null) {
         img = Images.diploArmy;
         imgW = (int)(IMGManager.getIMG(img).getWidth() * this.getImageScale(img));
         imgH = (int)(IMGManager.getIMG(img).getHeight() * this.getImageScale(img));
         pX -= this.militaryUpkeep.textW;
         Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.militaryUpkeep.text, pX, pYT, this.getColorE(isActive));
         pX += -CFG.PADD - imgW;
         IMGManager.getIMG(img).draw(oSB, pX, pYI - imgH / 2, imgW, imgH);
         pX += -CFG.PADD;
      }
   }

   public float getImageScale(int nImageID) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight();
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
   public void setCurr(int nCurrent) {
      this.row = nCurrent == 1;
   }

   @Override
   public int getCurr() {
      return this.religionID;
   }

   public class TextD {
      public String text;
      public int textW;

      public TextD(String nText) {
         this.text = nText;
         CFG.glyphLay.setText(CFG.fontMain.get(CFG.FONT_BOLD_SMALL), this.text);
         this.textW = (int)CFG.glyphLay.width;
      }
   }
}
