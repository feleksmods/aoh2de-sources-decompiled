package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.Plagues.Nuke.NukeManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_TextDesc;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.TextB.Text;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class TextOutliner_Nukes extends Text {
   private boolean row = false;
   private int iCivID;
   public int iconWidth;
   public int iconHeight;
   public Color colorText;

   public TextOutliner_Nukes(int nCivID, String researchProgress, int iPosX, int iPosY, int iWidth) {
      super(
         researchProgress,
         CFG.PADD * 2,
         iPosX,
         iPosY,
         iWidth,
         Math.max(CFG.BUTTON_H / 2, Math.max(CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4, CFG.CIV_FLAG_HEIGHT + CFG.PADD * 4)),
         CFG.FONT_BOLD_SMALL
      );
      this.iCivID = nCivID;
      this.colorText = CFG.COLOR_HAPPINESS_MAX;
      if (this.getWidthE() > iWidth) {
         this.setWidthE(iWidth);
      }

      int nIMGID = Images.nuke;
      float iconScale = TextOutliner_TechLevel.getImageScale(nIMGID);
      this.iconWidth = (int)(IMGManager.getIMG(nIMGID).getWidth() * iconScale);
      this.iconHeight = (int)(IMGManager.getIMG(nIMGID).getHeight() * iconScale);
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
               true,
               false
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() - this.getWidthE() / 2 + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE() / 2,
               this.getHeightE(),
               true,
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
               true,
               false
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               true,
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
               true,
               false
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 2 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               true,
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
               true,
               false
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + this.getWidthE() - this.getWidthE() / 2 + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE() / 2,
               this.getHeightE(),
               true,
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
               true,
               false
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosXE() + iTranslateX,
               this.getPosY() + this.getHeightE() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthE(),
               1,
               true,
               false
            );
         oSB.setColor(Color.WHITE);
      }

      oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.325F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthE() - CFG.CIV_FLAG_WIDTH / 2 - CFG.PADD - IMGManager.getIMG(Images.research).getWidth(),
            CFG.CIV_FLAG_HEIGHT,
            true,
            false
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthE() - CFG.CIV_FLAG_WIDTH / 2 - CFG.PADD - IMGManager.getIMG(Images.research).getWidth(),
            1,
            true,
            false
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - CFG.CIV_FLAG_HEIGHT / 2
               - IMGManager.getIMG(Images.line32Off1).getHeight()
               + CFG.CIV_FLAG_HEIGHT
               - 1
               + iTranslateY,
            this.getWidthE() - CFG.CIV_FLAG_WIDTH / 2 - CFG.PADD - IMGManager.getIMG(Images.research).getWidth(),
            1,
            true,
            false
         );
      if (isActive) {
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.7F));
      } else if (this.getIsHovered()) {
         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.775F));
      } else {
         oSB.setColor(Color.WHITE);
      }

      int imgID = Images.nuke;
      IMGManager.getIMG(imgID)
         .draw(
            oSB,
            this.getPosXE() + this.getWidthE() - this.iconWidth - CFG.PADD - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - this.iconHeight / 2 + iTranslateY,
            this.iconWidth,
            this.iconHeight
         );
      CFG.core
         .getCiv(this.iCivID)
         .getFlagC()
         .drawO(
            oSB,
            this.getPosXE() + this.getWidthE() - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - CFG.core.getCiv(this.iCivID).getFlagC().getHeight() + iTranslateY,
            CFG.CIV_FLAG_WIDTH,
            CFG.CIV_FLAG_HEIGHT
         );
      IMGManager.getIMG(Images.flagRectSmall)
         .drawO(
            oSB,
            this.getPosXE() + this.getWidthE() - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY
         );
      oSB.setColor(Color.WHITE);
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sText,
         this.getPosXE() + this.getWidthE() - CFG.CIV_FLAG_WIDTH / 2 - CFG.PADD * 2 - this.iconWidth - this.getTextWidthU() + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         isActive
            ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE
            : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : CFG.COLOR_TEXT_GRAY_NS) : new Color(0.78F, 0.78F, 0.78F, 0.7F))
      );
   }

   @Override
   public void buildElemHover() {
      List<MEHover_2E> nElements = new ArrayList<>();
      List<ME_Hover_2Type> nData = new ArrayList<>();
      nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("AtomicBombs") + ": "));
      nData.add(
         new ME_Hover_2Type_Text_Big(
            ""
               + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.iNukes
               + " / "
               + NukeManager.getAtomicBombsLimit(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
            CFG.COLOR_HOVER_TITLE
         )
      );
      nData.add(new ME_Hover_2Type_Image_Big(Images.nuke, CFG.PADD, 0));
      nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      if (!CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nukesConstruction.isEmpty()) {
         nData.add(new ME_Hover_2Type_Space());
         nElements.add(new MEHover_2E(nData));
         nData.clear();

         for (int a = 0; a < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nukesConstruction.size(); a++) {
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Progress") + ": "));
            nData.add(
               new ME_Hover_2Type_Text(
                  ""
                     + CFG.getPrecision2(
                        (
                              1.0F
                                 - (float)CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nukesConstruction.get(a).intValue()
                                    / NukeManager.getAtomicBombConstructionTime(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                           )
                           * 100.0F,
                        10
                     )
                     + "%",
                  CFG.COLOR_HOVER_TITLE
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.nuke, CFG.PADD, CFG.PADD));
            nData.add(
               new ME_Hover_2Type_Text(
                  CFG.lang.get("TurnsX", CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nukesConstruction.get(a))
               )
            );
            nData.add(new ME_Hover_2Type_Image(Images.time, CFG.PADD, 0));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
         }
      }

      nData.add(new ME_Hover_2Type_Space());
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      if (CFG.NUKES_MIN_YEAR_ENABLED) {
         nData.add(new ME_Hover_2Type_Text(CFG.lang.get("MinimumYearForNukes") + ": "));
         nData.add(
            new ME_Hover_2Type_Text(
               "" + GameValues.gvAtomic.ATOMIC_BOMB_MIN_YEAR,
               GameCalendar.currYear >= GameValues.gvAtomic.ATOMIC_BOMB_MIN_YEAR ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : CFG.COLOR_NEGATIVE_2
            )
         );
         nData.add(new ME_Hover_2Type_Image(Images.time, CFG.PADD, 0));
         nData.add(
            new ME_Hover_2Type_Image(GameCalendar.currYear >= GameValues.gvAtomic.ATOMIC_BOMB_MIN_YEAR ? Images.iconTrue : Images.iconFalse, CFG.PADD, 0)
         );
         nElements.add(new MEHover_2E(nData));
         nData.clear();
      }

      nData.add(new ME_Hover_2Type_Text(CFG.lang.get("RequiredTechnologyLevel") + ": "));
      nData.add(new ME_Hover_2Type_Text("" + CFG.getPrecision2(CFG.NUKES_REQUIRED_TECH_LVL, 100), CFG.COLOR_HOVER_TITLE));
      nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
      nData.add(new ME_Hover_2Type_Flag(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_Space());
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_Text(CFG.lang.get("NukesRestrictedToTopCivilizations") + ": "));
      nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + CFG.NUKES_TOP_CIVS) + " / " + (CFG.core.getCivsSize() - 1), CFG.COLOR_HOVER_TITLE));
      nData.add(new ME_Hover_2Type_Image(Images.rank, CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_TextDesc(CFG.lang.get("NuclearWeaponsCanOnlyBeBuiltByTheTopRankedCivs")));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Ranking") + ": "));
      nData.add(new ME_Hover_2Type_Text("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getRankPos(), CFG.COLOR_HOVER_TITLE));
      nData.add(new ME_Hover_2Type_Flag(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.PADD, 0));
      nElements.add(new MEHover_2E(nData));
      nData.clear();
      this.menuElemHover = new ME_Hover_v2(nElements);
   }

   @Override
   public void setCurr(int nCurrent) {
      this.row = nCurrent == 0;
   }

   @Override
   public void setTextE(String sText) {
      this.sText = sText;

      try {
         CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), sText);
         this.iTextWidth = (int)CFG.glyphLay.width;
         this.iTextHeight = (int)CFG.glyphLay.height;
         if (this.getHeightE() < this.iTextHeight) {
            this.setHeightE(this.iTextHeight);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   @Override
   public void actionElem(int iID) {
   }
}
