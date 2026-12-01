package age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Relations;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.ButtonStats;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Button_Diplomacy_ImproveRelations extends ButtonStats {
   private static final float FONT_SCALE = 0.7F;
   private int iCivA;
   private int iCivB;
   private String sCivBName;
   private String sRelation;
   private int iRelationWidth = 0;
   private String sCurrentRelation;
   private int iCurrentRelationWidth = 0;
   private String sDiploCost;
   private int iDiploCostWidth = 0;

   public Button_Diplomacy_ImproveRelations(String sText, float iRelationDiff, int nAggressor, int nDefender, int iPosX, int iPosY, int iWidth) {
      super(sText, 0, iPosX, iPosY, iWidth, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4);
      this.iCivA = nAggressor;
      this.iCivB = nDefender;
      this.sCivBName = CFG.core.getCiv(nDefender).getCivName();
      this.sDiploCost = "" + GameValues.gvRelationImprove.COST_OFFER_IMPROVE_RELATIONS_DIPLOMACY_POINTS / 10.0F;
      CFG.glyphLay.setText(CFG.fontMain.get(0), this.sDiploCost);
      this.iDiploCostWidth = (int)(CFG.glyphLay.width * 0.7F);
      this.sRelation = "";
      CFG.glyphLay.setText(CFG.fontMain.get(0), this.sRelation);
      this.iRelationWidth = (int)(CFG.glyphLay.width * 0.7F);
      this.sCurrentRelation = ""
         + (CFG.core.getCivRelationOfCivB(this.iCivB, this.iCivA) > 0.0F ? "+" : "")
         + (int)(CFG.core.getCivRelationOfCivB(this.iCivB, this.iCivA) * 10.0F) / 10.0F
         + " ";
      CFG.glyphLay.setText(CFG.fontMain.get(0), this.sCurrentRelation);
      this.iCurrentRelationWidth = (int)(CFG.glyphLay.width * 0.7F);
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
      try {
         oSB.setColor(
            new Color(
               CFG.core.getCiv(this.iCivB).getR() / 255.0F, CFG.core.getCiv(this.iCivB).getG() / 255.0F, CFG.core.getCiv(this.iCivB).getB() / 255.0F, 1.0F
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
            this.getPosXE() + this.iRelationWidth + this.iCurrentRelationWidth + CFG.PADD * 3 + (int)(this.getTextWidthU() * 0.7F) + iTranslateX,
            this.getPosY() + CFG.PADD * 2 - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            2,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      oSB.setColor(Color.WHITE);
      CFG.core
         .getCiv(this.iCivB)
         .getFlagC()
         .drawO(
            oSB,
            this.getPosXE() + this.iRelationWidth + this.iCurrentRelationWidth + CFG.PADD * 2 + (int)(this.getTextWidthU() * 0.7F) + 2 + iTranslateX,
            this.getPosY()
               + CFG.PADD * 2
               + (CFG.TEXT_HEIGHT_DEFAULT - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))) / 2
               - CFG.core.getCiv(this.iCivB).getFlagC().getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)),
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      IMGManager.getIMG(Images.flagRectSmall)
         .drawO(
            oSB,
            this.getPosXE() + this.iRelationWidth + this.iCurrentRelationWidth + CFG.PADD * 2 + (int)(this.getTextWidthU() * 0.7F) + 2 + iTranslateX,
            this.getPosY()
               + CFG.PADD * 2
               + (CFG.TEXT_HEIGHT_DEFAULT - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))) / 2
               - IMGManager.getIMG(Images.flagRectSmall).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)),
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      CFG.fontMain.get(0).getData().setScale(0.7F);
      CFG.drawTextDefaultWithShadow(
         oSB,
         this.getTextE(),
         this.getPosXE() + CFG.PADD * 2 + iTranslateX,
         this.getPosY() + CFG.PADD * 2 + (int)((CFG.TEXT_HEIGHT_DEFAULT - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F) + iTranslateY,
         CFG.COLOR_HOVER_TITLE
      );
      CFG.drawTextDefaultWithShadow(
         oSB,
         this.sCurrentRelation,
         this.getPosXE() + CFG.PADD * 2 + (int)(this.getTextWidthU() * 0.7F) + iTranslateX,
         this.getPosY() + CFG.PADD * 2 + (int)((CFG.TEXT_HEIGHT_DEFAULT - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F) + iTranslateY,
         CFG.core.getCivRelationOfCivB(this.iCivB, this.iCivA) > 0.0F
            ? CFG.COLOR_POSITIVE
            : (CFG.core.getCivRelationOfCivB(this.iCivB, this.iCivA) == 0.0F ? CFG.COLOR_NEUTRAL : CFG.COLOR_NEGATIVE_2)
      );
      CFG.drawTextDefaultWithShadow(
         oSB,
         this.sCivBName,
         this.getPosXE()
            + this.iRelationWidth
            + this.iCurrentRelationWidth
            + CFG.PADD * 3
            + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall))
            + (int)(this.getTextWidthU() * 0.7F)
            + 2
            + iTranslateX,
         this.getPosY() + CFG.PADD * 2 + (int)((CFG.TEXT_HEIGHT_DEFAULT - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F) + iTranslateY,
         this.getColorE(isActive)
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
               + CFG.PADD * 2
               + (CFG.TEXT_HEIGHT_DEFAULT - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints)))
                  / 2
               - IMGManager.getIMG(Images.topDiplomacyPoints).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints)),
            (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getHeight() * this.getImageScale(Images.topDiplomacyPoints))
         );
      CFG.drawTextDefaultWithShadow(
         oSB,
         this.sDiploCost,
         this.getPosXE()
            + this.getWidthE()
            - CFG.PADD * 3
            - this.iDiploCostWidth
            - (int)(IMGManager.getIMG(Images.topDiplomacyPoints).getWidth() * this.getImageScale(Images.topDiplomacyPoints))
            + iTranslateX,
         this.getPosY() + CFG.PADD * 2 + (int)((CFG.TEXT_HEIGHT_DEFAULT - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F) + iTranslateY,
         CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getDiploPoints()
               >= GameValues.gvRelationImprove.COST_OFFER_IMPROVE_RELATIONS_DIPLOMACY_POINTS
            ? Color.WHITE
            : CFG.COLOR_NEGATIVE_2
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
      oSB.setColor(Color.WHITE);
   }

   private final float getImageScale(int nImageID) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight() < 1.0F
         ? (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight()
         : 1.0F;
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE : (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : CFG.COLOR_TEXT_GRAY_NS);
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   @Override
   public void buildElemHover() {
      List<MEHover_2E> nElements = new ArrayList<>();
      List<ME_Hover_2Type> nData = new ArrayList<>();
      nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("ImproveRelation"), CFG.COLOR_HOVER_TITLE));
      nData.add(new ME_Hover_2Type_Flag_Big(this.iCivA, CFG.PADD, CFG.PADD));
      nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.iCivA).getCivName()));
      nData.add(new ME_Hover_2Type_Image_Big(Images.diploRelationsInc, CFG.PADD, CFG.PADD));
      nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.iCivB).getCivName()));
      nData.add(new ME_Hover_2Type_Flag_Big(this.iCivB, CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_Text(CFG.lang.get("DiplomacyPoints") + ": ", CFG.COLOR_HOVER_TITLE));
      nData.add(new ME_Hover_2Type_Text("-" + this.sDiploCost, CFG.COLOR_NEGATIVE_2));
      nData.add(new ME_Hover_2Type_Image(Images.topDiplomacyPoints, CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      this.menuElemHover = new ME_Hover_v2(nElements);
   }

   @Override
   public int getSFXElem() {
      return SFXManager.SFX_CLICK2;
   }
}
