package age.of.civilizations2.jakowski.lukasz.Button.Diplomacy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.ButtonM;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Ideology_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Ideology_Vassal_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_TextDesc;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.List;

public class Button_Diplomacy_LiberityDesire extends ButtonM {
   public int iCivID = 0;
   private boolean row = false;
   public Color textColor;
   private String sLiberty;
   private int iImageID = 0;

   public Button_Diplomacy_LiberityDesire(
      int nCivID, int nLibertyDesire, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable
   ) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      super.init("" + nLibertyDesire + "%", iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false);
      this.iCivID = nCivID;
      this.textColor = nLibertyDesire > 50 ? CFG.COLOR_NEGATIVE_1 : CFG.COLOR_NEUTRAL;
      this.sLiberty = CFG.lang.get("LibertyDesire");
      this.iImageID = Images.diploVassal;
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
      return (float)CFG.TEXT_HEIGHT_DEFAULT / nHeight;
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

      try {
         CFG.ideologiesMgr
            .getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology())
            .getCrownImageScaled()
            .drawO(
               oSB,
               this.getPosXE()
                  + this.getWidthE()
                  - CFG.PADD * 2
                  - this.getTextWidthU()
                  - (int)(
                     CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getWidth()
                        * this.getImageScale(
                           CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getHeight()
                        )
                  )
                  + iTranslateX,
               this.getPosY()
                  + this.getHeightE() / 2
                  - (int)(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getHeight()
                           * this.getImageScale(
                              CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getHeight()
                           )
                     )
                     / 2
                  + iTranslateY
                  - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getHeight(),
               (int)(
                  CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getWidth()
                     * this.getImageScale(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getHeight()
                     )
               ),
               (int)(
                  CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getHeight()
                     * this.getImageScale(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getHeight()
                     )
               )
            );
         Rectangle clipBounds = new Rectangle(
            this.getPosXE() + iTranslateX,
            CFG.GAMEHEIGHT - this.getPosY() - iTranslateY,
            this.getWidthE()
               - CFG.PADD * 2
               - (int)(this.getTextWidthU() * 0.6)
               - (int)(
                  CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getWidth()
                     * this.getImageScale(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology()).getCrownImageScaled().getHeight()
                     )
               )
               - CFG.PADD,
            -this.getHeightE()
         );
         oSB.flush();
         ScissorStack.pushScissors(clipBounds);
      } catch (IndexOutOfBoundsException ex) {
         IMGManager.getIMG(this.iImageID)
            .drawO(
               oSB,
               this.getPosXE()
                  + this.getWidthE()
                  - CFG.PADD * 2
                  - (int)(this.getTextWidthU() * 0.6)
                  - (int)(IMGManager.getIMG(this.iImageID).getWidth() * this.getImageScale(IMGManager.getIMG(this.iImageID).getHeight()))
                  + iTranslateX,
               this.getPosY()
                  + 1
                  + this.getHeightE() / 2
                  - (int)(IMGManager.getIMG(this.iImageID).getHeight() * this.getImageScale(IMGManager.getIMG(this.iImageID).getHeight())) / 2
                  + iTranslateY
                  - IMGManager.getIMG(this.iImageID).getHeight(),
               (int)(IMGManager.getIMG(this.iImageID).getWidth() * this.getImageScale(IMGManager.getIMG(this.iImageID).getHeight())),
               (int)(IMGManager.getIMG(this.iImageID).getHeight() * this.getImageScale(IMGManager.getIMG(this.iImageID).getHeight()))
            );
         Rectangle clipBounds = new Rectangle(
            this.getPosXE() + iTranslateX,
            CFG.GAMEHEIGHT - this.getPosY() - iTranslateY,
            this.getWidthE()
               - CFG.PADD * 2
               - (int)(this.getTextWidthU() * 0.6)
               - (int)(IMGManager.getIMG(this.iImageID).getWidth() * this.getImageScale(IMGManager.getIMG(this.iImageID).getHeight()))
               - CFG.PADD,
            -this.getHeightE()
         );
         oSB.flush();
         ScissorStack.pushScissors(clipBounds);
      }

      Renderer.drawText(
         oSB,
         CFG.FONT_BOLD_SMALL,
         this.sLiberty,
         this.getPosXE() + CFG.CIV_FLAG_WIDTH + CFG.PADD * 2 + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         this.getColorE(isActive)
      );

      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var7) {
      }

      Renderer.drawText(
         oSB,
         CFG.FONT_BOLD_SMALL,
         this.getTextE(),
         this.getPosXE() + this.getWidthE() - this.getTextWidthU() - CFG.PADD + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         this.textColor
      );
   }

   @Override
   public void buildElemHover() {
      try {
         List<MEHover_2E> nElements = new ArrayList<>();
         List<ME_Hover_2Type> nData = new ArrayList<>();
         nData.add(new ME_Hover_2Type_Flag_Big(CFG.getActiveCivInfoId()));
         nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("LibertyDesire") + ": "));
         nData.add(new ME_Hover_2Type_Text_Big("" + this.getTextE(), this.textColor));
         nData.add(new ME_Hover_2Type_Ideology_Vassal_Big(CFG.core.getCiv(CFG.getActiveCivInfoId()).getIdeology(), CFG.PADD, 0));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_Space());
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Lord") + ": "));
         nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getPuppetOfCiv()).getCivName(), CFG.COLOR_HOVER_TITLE));
         nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getCiv(CFG.getActiveCivInfoId()).getPuppetOfCiv(), CFG.PADD, 0));
         nData.add(new ME_Hover_2Type_Ideology_Big(CFG.core.getCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getPuppetOfCiv()).getIdeology(), CFG.PADD, 0));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_Space());
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_TextDesc(CFG.lang.get("TheLibertyDesireOfAVassalIncreasesWhenRelationsAreNegative")));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         nData.add(new ME_Hover_2Type_TextDesc(CFG.lang.get("LibertyDesireDesc2")));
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
