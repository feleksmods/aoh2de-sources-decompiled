package age.of.civilizations2.jakowski.lukasz.Button.Diplomacy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.ButtonStats;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Diplomacy_Abadon extends ButtonStats {
   private int iCivA;
   private String sCurrentRelation;
   private int iCurrentRelationWidth = 0;
   private String sDiploCost;
   private int iDiploCostWidth = 0;

   public Button_Diplomacy_Abadon(String sText, String nDiploCost, int nAggressor, int nProvinceID, int iPosX, int iPosY, int iWidth) {
      super(sText, 0, iPosX, iPosY, iWidth, Math.max(CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4, CFG.BUTTON_H * 3 / 4));
      this.iCivA = nAggressor;
      this.sDiploCost = nDiploCost;
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), this.sDiploCost);
      this.iDiploCostWidth = (int)CFG.glyphLay.width;
      this.sCurrentRelation = "" + (CFG.core.getProv(nProvinceID).getName().length() > 0 ? CFG.core.getProv(nProvinceID).getName() : CFG.lang.get("Province"));
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), this.sCurrentRelation);
      this.iCurrentRelationWidth = (int)CFG.glyphLay.width;
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.25F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE()
         );
      oSB.setColor(Color.WHITE);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE() * 3 / 5,
            false,
            false
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.275F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            this.getWidthE() / 4,
            this.getHeightE(),
            false,
            false
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + this.getWidthE() - this.getWidthE() / 4 + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            this.getWidthE() / 4,
            this.getHeightE(),
            true,
            false
         );
      super.drawButtonBGE(oSB, iTranslateX, iTranslateY, isActive);
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.3F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthE(),
            CFG.PADD,
            false,
            false
         );
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - CFG.PADD - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthE(),
            CFG.PADD,
            false,
            true
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth - CFG.PADD * 2 + iTranslateX,
            this.getPosY() + 1 - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            CFG.PADD * 2,
            this.getHeightE() - 2,
            true,
            false
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + 1 - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            CFG.PADD * 2,
            this.getHeightE() - 2,
            false,
            false
         );
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.35F));
      IMGManager.getIMG(Images.line32Vertical)
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth + iTranslateX,
            this.getPosY() + 1 - IMGManager.getIMG(Images.line32Vertical).getHeight() + iTranslateY,
            1,
            this.getHeightE() - 2
         );
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.45F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthE() - 4,
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.7F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - 2 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthE() - 4,
            1
         );
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.provinces)
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth / 2 - IMGManager.getIMG(Images.provinces).getWidth() / 2 + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.provinces).getHeight() / 2 + iTranslateY
         );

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
            this.getPosXE() + ButtonDiplomacy.iDiploWidth + CFG.PADD * 2 + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall)) / 2
               - IMGManager.getIMG(Images.pix255).getHeight()
               + iTranslateY,
            2,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      oSB.setColor(Color.WHITE);
      CFG.core
         .getCiv(this.iCivA)
         .getFlagC()
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth + CFG.PADD * 2 + 2 + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall)) / 2
               - CFG.core.getCiv(this.iCivA).getFlagC().getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)),
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      IMGManager.getIMG(Images.flagRectSmall)
         .drawO(
            oSB,
            this.getPosXE() + ButtonDiplomacy.iDiploWidth + CFG.PADD * 2 + 2 + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall)) / 2
               - IMGManager.getIMG(Images.flagRectSmall).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)),
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.getTextE(),
         this.getPosXE()
            + ButtonDiplomacy.iDiploWidth
            + CFG.PADD * 3
            + 2
            + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall))
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() / 2.0F) + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sCurrentRelation,
         this.getPosXE()
            + ButtonDiplomacy.iDiploWidth
            + CFG.PADD * 3
            + 2
            + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall))
            + this.getTextWidthU()
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() / 2.0F) + iTranslateY,
         CFG.COLOR_TEXT_NUM_OF_PROVINCES
      );
      IMGManager.getIMG(Images.topDiplomacyPoints)
         .drawO(
            oSB,
            this.getPosXE()
               + this.getWidthE()
               - CFG.PADD * 2
               - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints))
               + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints)) / 2
               - IMGManager.getIMG(Images.topDiplomacyPoints).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints)),
            (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints))
         );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sDiploCost,
         this.getPosXE()
            + this.getWidthE()
            - CFG.PADD * 3
            - this.iDiploCostWidth
            - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints))
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() / 2.0F) + iTranslateY,
         CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getDiploPoints() >= GameValues.gvDiplomacy.COST_ABANDON
            ? Color.WHITE
            : CFG.COLOR_NEGATIVE_2
      );
      oSB.setColor(Color.WHITE);
   }

   private final float getImageScale(int nImageID) {
      return 1.0F;
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE : (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : CFG.COLOR_TEXT_GRAY_NS);
   }

   @Override
   public int getSFXElem() {
      return SFXManager.SFX_CLICK2;
   }
}
