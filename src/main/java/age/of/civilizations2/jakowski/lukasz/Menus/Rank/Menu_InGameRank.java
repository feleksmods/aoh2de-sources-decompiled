package age.of.civilizations2.jakowski.lukasz.Menus.Rank;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Keyboard;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.Options.Button_Opt_NS_MapModes_R2;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.ButtonStats;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.Button_Stats_Flag_Clip2;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.Button_Stats_Title;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph2.Graph2;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Graph;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_TextDesc;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Provinces.Menu_InGame_CivProvinces;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGameRank extends Menu {
   public static int iSort = 4;
   public static boolean detailsMode = false;
   public static String sSearch = "";
   public static String searchText = "";

   public Menu_InGameRank(int tInit) {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH + CFG.CIV_INFO_MENU_WIDTH;
      int tempMenuPosY = IMGManager.getIMG(Images.topFlagFrame).getHeight() + CFG.PADD * 4 + CFG.BUTTON_H * 3 / 5 + CFG.PADD * 2;
      if (tempWidth > CFG.GAMEWIDTH) {
         tempWidth = CFG.GAMEWIDTH - CFG.PADD * 4;
      }

      sSearch = CFG.lang.get("Search") + ": ";
      this.initMenu(
         null,
         CFG.PADD * 2 + AoCGame.LEFT,
         IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD + CFG.BUTTON_H * 3 / 4,
         tempWidth,
         CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2 - tempMenuPosY - CFG.PADD,
         menuElements,
         false,
         false
      );
   }

   public Menu_InGameRank() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int searchH = (int)(CFG.BUTTON_H * 0.7F);
      int tPosY = CFG.PADD + CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4 + searchH;
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH + CFG.CIV_INFO_MENU_WIDTH;
      if (tempWidth > CFG.GAMEWIDTH) {
         tempWidth = CFG.GAMEWIDTH - CFG.PADD * 4;
      }

      int tElemHeight = CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4;
      int tElemHeight2 = CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 3;
      int tElemHeight2_Small = tElemHeight2;
      int tElemHeight_Top3 = Math.max(tElemHeight2_Small, IMGManager.getIMG(Images.flagRect2).getHeight() + CFG.PADD * 3);
      menuElements.add(
         new Button_Opt_NS_MapModes_R2(-2, null, CFG.PADD * 2, CFG.PADD, 0, CFG.BUTTON_W - CFG.PADD * 4, (int)(CFG.BUTTON_H * 0.7F), true, true, 0) {
            @Override
            public int getWidthE() {
               return Menu_InGameRank.this.getWidthM() - this.getPosXE() * 2;
            }

            @Override
            public String getTextToDrawElem() {
               return Menu_InGameRank.sSearch + Menu_InGameRank.searchText;
            }
         }
      );
      int tYT = menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE();
      menuElements.add(new Button_Stats_Title(CFG.lang.get("Civilizations"), CFG.PADD * 2, 2, tYT, CFG.BUTTON_W * 2, tElemHeight) {
         @Override
         public int getWidthE() {
            return Menu_InGameRank.this.getElementW() * 4 + CFG.PADD * 2 - 2;
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGameRank.iSort == 0 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
         }

         @Override
         public void buildElemHover() {
            List<MEHover_2E> nElements = new ArrayList<>();
            List<ME_Hover_2Type> nData = new ArrayList<>();
            nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("SortBy") + ": "));
            nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }
      });
      menuElements.add(
         new Button_Stats_Title(CFG.lang.get("PopulationScore"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 2, tYT, CFG.BUTTON_W, tElemHeight) {
            @Override
            public int getPosXE() {
               return Menu_InGameRank.this.getElementW() * 4 + CFG.PADD * 2;
            }

            @Override
            public int getWidthE() {
               return Menu_InGameRank.this.getElementW();
            }

            @Override
            public Color getColorE(boolean isActive) {
               return Menu_InGameRank.iSort == 1 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
            }

            @Override
            public void setTextE(String sText) {
               try {
                  super.setTextE(sText);
                  int tWMax = 0;

                  while (this.iTextWidth > this.getWidthE() - CFG.PADD && this.getTextE().length() > 5) {
                     if (++tWMax >= 100) {
                        break;
                     }

                     super.setTextE(this.getTextE().substring(0, Math.max(1, this.getTextE().length() - 3)) + "..");
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("SortBy") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("PopulationScore"), CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Image_Big(Images.pop, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(
                  new ME_Hover_2Type_TextDesc(
                     CFG.lang.get("Population") + ", " + CFG.lang.get("Stability") + ", " + CFG.lang.get("TechnologyLevel"), CFG.COLOR_NEUTRAL
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.add(
         new Button_Stats_Title(CFG.lang.get("EconomicScore"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 3, tYT, CFG.BUTTON_W, tElemHeight) {
            @Override
            public int getPosXE() {
               return Menu_InGameRank.this.getElementW() * 5 + CFG.PADD * 2;
            }

            @Override
            public void setTextE(String sText) {
               try {
                  super.setTextE(sText);
                  int tWMax = 0;

                  while (this.iTextWidth > this.getWidthE() - CFG.PADD && this.getTextE().length() > 5) {
                     if (++tWMax >= 100) {
                        break;
                     }

                     super.setTextE(this.getTextE().substring(0, Math.max(1, this.getTextE().length() - 3)) + "..");
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            @Override
            public int getWidthE() {
               return Menu_InGameRank.this.getElementW();
            }

            @Override
            public Color getColorE(boolean isActive) {
               return Menu_InGameRank.iSort == 2 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("SortBy") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("EconomicScore"), CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Image_Big(Images.economy, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(
                  new ME_Hover_2Type_TextDesc(
                     CFG.lang.get("Economy") + ", " + CFG.lang.get("Development") + ", " + CFG.lang.get("Stability"), CFG.COLOR_NEUTRAL
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.add(
         new Button_Stats_Title(CFG.lang.get("Prestige"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 4, tYT, CFG.BUTTON_W, tElemHeight) {
            @Override
            public int getPosXE() {
               return Menu_InGameRank.this.getElementW() * 6 + CFG.PADD * 2;
            }

            @Override
            public void setTextE(String sText) {
               try {
                  super.setTextE(sText);
                  int tWMax = 0;

                  while (this.iTextWidth > this.getWidthE() - CFG.PADD && this.getTextE().length() > 5) {
                     if (++tWMax >= 100) {
                        break;
                     }

                     super.setTextE(this.getTextE().substring(0, Math.max(1, this.getTextE().length() - 3)) + "..");
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            @Override
            public int getWidthE() {
               return Menu_InGameRank.this.getElementW();
            }

            @Override
            public Color getColorE(boolean isActive) {
               return Menu_InGameRank.iSort == 3 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("SortBy") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Prestige"), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(
                  new ME_Hover_2Type_TextDesc(
                     CFG.lang.get("GrowthRate") + ", " + CFG.lang.get("TechnologyLevel") + ", " + CFG.lang.get("Development"), CFG.COLOR_NEUTRAL
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.add(
         new Button_Stats_Title(CFG.lang.get("TotalScore"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 5, tYT, CFG.BUTTON_W, tElemHeight) {
            @Override
            public int getPosXE() {
               return Menu_InGameRank.this.getElementW() * 7 + CFG.PADD * 2;
            }

            @Override
            public void setTextE(String sText) {
               try {
                  super.setTextE(sText);
                  int tWMax = 0;

                  while (this.iTextWidth > this.getWidthE() - CFG.PADD && this.getTextE().length() > 5) {
                     if (++tWMax >= 100) {
                        break;
                     }

                     super.setTextE(this.getTextE().substring(0, Math.max(1, this.getTextE().length() - 3)) + "..");
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            @Override
            public int getWidthE() {
               return Menu_InGameRank.this.getW() - Menu_InGameRank.this.getElementW() * 7 + CFG.PADD * 2 - 2;
            }

            @Override
            public Color getColorE(boolean isActive) {
               return Menu_InGameRank.iSort == 4 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("SortBy") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("TotalScore"), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(
                  new ME_Hover_2Type_TextDesc(
                     CFG.lang.get("PopulationScore") + " + " + CFG.lang.get("EconomicScore") + " + " + CFG.lang.get("Prestige"), CFG.COLOR_NEUTRAL
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      List<Integer> tSorted = new ArrayList<>();
      String tSearchText = searchText.toLowerCase();
      if (iSort == 0) {
         if (!tSearchText.isEmpty()) {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getSortedCivsAZ(i - 1)).getCivName().toLowerCase().contains(tSearchText)) {
                  tSorted.add(CFG.core.getSortedCivsAZ(i - 1));
               }
            }
         } else {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               tSorted.add(CFG.core.getSortedCivsAZ(i - 1));
            }
         }
      } else if (iSort == 1) {
         List<Integer> tempIDS = new ArrayList<>();
         List<Integer> tempScore = new ArrayList<>();
         if (!tSearchText.isEmpty()) {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getSortedCivsAZ(i - 1)).getCivName().toLowerCase().contains(tSearchText)) {
                  tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
                  tempScore.add(CFG.gameAction.buildRank_Score_Population(CFG.core.getSortedCivsAZ(i - 1)));
               }
            }
         } else {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
               tempScore.add(CFG.gameAction.buildRank_Score_Population(CFG.core.getSortedCivsAZ(i - 1)));
            }
         }

         int tAddID = 0;

         while (tempIDS.size() > 0) {
            tAddID = 0;

            for (int i = 1; i < tempIDS.size(); i++) {
               if (tempScore.get(tAddID) < tempScore.get(i)) {
                  tAddID = i;
               }
            }

            tSorted.add(tempIDS.get(tAddID));
            tempIDS.remove(tAddID);
            tempScore.remove(tAddID);
         }
      } else if (iSort == 2) {
         List<Integer> tempIDS = new ArrayList<>();
         List<Integer> tempScore = new ArrayList<>();
         if (!tSearchText.isEmpty()) {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getSortedCivsAZ(i - 1)).getCivName().toLowerCase().contains(tSearchText)) {
                  tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
                  tempScore.add(CFG.gameAction.buildRank_Score_Economy(CFG.core.getSortedCivsAZ(i - 1)));
               }
            }
         } else {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
               tempScore.add(CFG.gameAction.buildRank_Score_Economy(CFG.core.getSortedCivsAZ(i - 1)));
            }
         }

         int tAddID = 0;

         while (tempIDS.size() > 0) {
            tAddID = 0;

            for (int i = 1; i < tempIDS.size(); i++) {
               if (tempScore.get(tAddID) < tempScore.get(i)) {
                  tAddID = i;
               }
            }

            tSorted.add(tempIDS.get(tAddID));
            tempIDS.remove(tAddID);
            tempScore.remove(tAddID);
         }
      } else if (iSort == 3) {
         List<Integer> tempIDS = new ArrayList<>();
         List<Integer> tempScore = new ArrayList<>();
         if (!tSearchText.isEmpty()) {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getSortedCivsAZ(i - 1)).getCivName().toLowerCase().contains(tSearchText)) {
                  tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
                  tempScore.add(CFG.gameAction.buildRank_Score_Prestige(CFG.core.getSortedCivsAZ(i - 1)));
               }
            }
         } else {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
               tempScore.add(CFG.gameAction.buildRank_Score_Prestige(CFG.core.getSortedCivsAZ(i - 1)));
            }
         }

         int tAddID = 0;

         while (tempIDS.size() > 0) {
            tAddID = 0;

            for (int i = 1; i < tempIDS.size(); i++) {
               if (tempScore.get(tAddID) < tempScore.get(i)) {
                  tAddID = i;
               }
            }

            tSorted.add(tempIDS.get(tAddID));
            tempIDS.remove(tAddID);
            tempScore.remove(tAddID);
         }
      } else {
         List<Integer> tempIDS = new ArrayList<>();
         List<Integer> tempScore = new ArrayList<>();

         try {
            if (!tSearchText.isEmpty()) {
               for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                  if (CFG.core.getCiv(CFG.core.getSortedCivsAZ(i - 1)).getCivName().toLowerCase().contains(tSearchText)) {
                     tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
                     tempScore.add(CFG.core.getCiv(CFG.core.getSortedCivsAZ(i - 1)).getRankScore());
                  }
               }
            } else {
               for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                  tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
                  tempScore.add(CFG.core.getCiv(CFG.core.getSortedCivsAZ(i - 1)).getRankScore());
               }
            }
         } catch (IndexOutOfBoundsException ex) {
            tempIDS.clear();
            tempScore.clear();
            CFG.core.sortCivilizationsAZ();

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               tempIDS.add(CFG.core.getSortedCivsAZ(i - 1));
               tempScore.add(CFG.core.getCiv(CFG.core.getSortedCivsAZ(i - 1)).getRankScore());
            }
         }

         int tAddID = 0;

         while (tempIDS.size() > 0) {
            tAddID = 0;

            for (int i = 1; i < tempIDS.size(); i++) {
               if (tempScore.get(tAddID) < tempScore.get(i)) {
                  tAddID = i;
               }
            }

            tSorted.add(tempIDS.get(tAddID));
            tempIDS.remove(tAddID);
            tempScore.remove(tAddID);
         }
      }

      int i = 0;

      for (int iSize = tSorted.size(); i < iSize; i++) {
         tElemHeight2 = tElemHeight_Top3;
         if (CFG.FOG_OF_WAR == 2) {
            if (CFG.getMetCiv(tSorted.get(i))) {
               menuElements.add(
                  new Button_Stats_Flag_Clip2(
                     tSorted.get(i),
                     "" + (i + 1) + ". " + CFG.core.getCiv(tSorted.get(i)).getCivName(),
                     CFG.PADD,
                     CFG.PADD * 2,
                     tPosY,
                     CFG.BUTTON_W * 2,
                     tElemHeight2,
                     CFG.getCivilizationRanking_IMG_STAR_CIVID(tSorted.get(i))
                  ) {
                     @Override
                     public int getWidthE() {
                        return Menu_InGameRank.this.getElementW() * 4;
                     }

                     @Override
                     public Color getColorE(boolean isActive) {
                        return isActive
                           ? CFG.COLOR_TEXT_GRAY_LEFT_NS_ACTIVE
                           : (
                              this.getIsClickable()
                                 ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_LEFT_NS_HOVER : CFG.COLOR_TEXT_GRAY_LEFT_NS)
                                 : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE
                           );
                     }

                     @Override
                     public void actionElemPPM() {
                        CFG.core.setActiveProvID(-1);
                        Menu_InGame_CivProvinces.PAGES = 1;
                        Menu_InGame_CivProvinces.ACTIVE_PAGE = 0;
                        Menu_InGame_CivProvinces.civID = this.getCurr();
                        CFG.menus.rebuildInGame_CivProvinces();
                     }
                  }
               );
            } else {
               menuElements.add(
                  new Button_Stats_Flag_Clip2(
                     -1,
                     "" + (i + 1) + ". " + CFG.lang.get("Undiscovered"),
                     CFG.PADD,
                     CFG.PADD * 2,
                     tPosY,
                     CFG.BUTTON_W * 2,
                     tElemHeight2,
                     CFG.getCivilizationRanking_IMG_STAR_CIVID(tSorted.get(i))
                  ) {
                     @Override
                     public int getWidthE() {
                        return Menu_InGameRank.this.getElementW() * 4;
                     }

                     @Override
                     public Color getColorE(boolean isActive) {
                        return isActive
                           ? CFG.COLOR_TEXT_GRAY_LEFT_NS_ACTIVE
                           : (
                              this.getIsClickable()
                                 ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_LEFT_NS_HOVER : CFG.COLOR_TEXT_GRAY_LEFT_NS)
                                 : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE
                           );
                     }
                  }
               );
            }
         } else {
            menuElements.add(
               new Button_Stats_Flag_Clip2(
                  tSorted.get(i),
                  "" + (i + 1) + ". " + CFG.core.getCiv(tSorted.get(i)).getCivName(),
                  CFG.PADD,
                  CFG.PADD * 2,
                  tPosY,
                  CFG.BUTTON_W * 2,
                  tElemHeight2,
                  CFG.getCivilizationRanking_IMG_STAR_CIVID(tSorted.get(i))
               ) {
                  @Override
                  public int getWidthE() {
                     return Menu_InGameRank.this.getElementW() * 4;
                  }

                  @Override
                  public Color getColorE(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_TEXT_GRAY_LEFT_NS_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_LEFT_NS_HOVER : CFG.COLOR_TEXT_GRAY_LEFT_NS)
                              : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE
                        );
                  }

                  @Override
                  public void actionElemPPM() {
                     CFG.core.setActiveProvID(-1);
                     Menu_InGame_CivProvinces.PAGES = 1;
                     Menu_InGame_CivProvinces.ACTIVE_PAGE = 0;
                     Menu_InGame_CivProvinces.civID = this.getCurr();
                     CFG.menus.rebuildInGame_CivProvinces();
                  }
               }
            );
         }

         int buttonCivID = CFG.FOG_OF_WAR == 2 ? (CFG.getMetCiv(tSorted.get(i)) ? tSorted.get(i) : -1) : tSorted.get(i);
         menuElements.add(
            new ButtonStats(
               buttonCivID,
               detailsMode
                  ? CFG.getNumber_SHORT(CFG.core.getCiv(tSorted.get(i)).countPop())
                  : CFG.getNumberWthSpaces("" + CFG.gameAction.buildRank_Score_Population(tSorted.get(i))),
               CFG.PADD,
               CFG.PADD * 2 + CFG.BUTTON_W * 2,
               tPosY,
               CFG.BUTTON_W,
               tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGameRank.this.getElementW() * 4 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGameRank.this.getElementW();
               }

               @Override
               public void actionElem(int iID) {
                  Menu_InGameRank.detailsMode = !Menu_InGameRank.detailsMode;
                  CFG.menus.rebuildInGame_Rank();
               }

               @Override
               public Color getColorE(boolean isActive) {
                  if (Menu_InGameRank.detailsMode) {
                     return isActive ? CFG.COLOR_POPULATION_ACTIVE : (this.getIsHovered() ? CFG.COLOR_POPULATION_HOVER : CFG.COLOR_POPULATION);
                  } else {
                     return super.getColorE(isActive);
                  }
               }

               @Override
               public void buildElemHover() {
                  try {
                     if (this.getCurr() > 0) {
                        this.menuElemHover = CFG.core.getHover_PopulationOfCiv(this.getCurr());
                     } else {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Flag_Big(-1));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Undiscovered"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        this.menuElemHover = new ME_Hover_v2(nElements);
                     }
                  } catch (IndexOutOfBoundsException var3) {
                  }
               }
            }
         );
         menuElements.add(
            new ButtonStats(
               buttonCivID,
               detailsMode
                  ? CFG.getNumber_SHORT(CFG.core.getCiv(tSorted.get(i)).countEco())
                  : CFG.getNumberWthSpaces("" + CFG.gameAction.buildRank_Score_Economy(tSorted.get(i))),
               CFG.PADD,
               CFG.PADD * 2 + CFG.BUTTON_W * 3,
               tPosY,
               CFG.BUTTON_W,
               tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGameRank.this.getElementW() * 5 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGameRank.this.getElementW();
               }

               @Override
               public Color getColorE(boolean isActive) {
                  if (Menu_InGameRank.detailsMode) {
                     return isActive ? CFG.COLOR_ECONOMY_ACTIVE : (this.getIsHovered() ? CFG.COLOR_ECONOMY_HOVER : CFG.COLOR_ECONOMY);
                  } else {
                     return super.getColorE(isActive);
                  }
               }

               @Override
               public void actionElem(int iID) {
                  Menu_InGameRank.detailsMode = !Menu_InGameRank.detailsMode;
                  CFG.menus.rebuildInGame_Rank();
               }

               @Override
               public void buildElemHover() {
                  try {
                     if (this.getCurr() > 0) {
                        this.menuElemHover = CFG.core.getHover_EcoOfCiv(this.getCurr());
                     } else {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Flag_Big(-1));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Undiscovered"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        this.menuElemHover = new ME_Hover_v2(nElements);
                     }
                  } catch (IndexOutOfBoundsException var3) {
                  }
               }
            }
         );
         menuElements.add(
            new ButtonStats(
               buttonCivID,
               CFG.getNumberWthSpaces("" + CFG.gameAction.buildRank_Score_Prestige(tSorted.get(i))),
               CFG.PADD,
               CFG.PADD * 2 + CFG.BUTTON_W * 4,
               tPosY,
               CFG.BUTTON_W,
               tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGameRank.this.getElementW() * 6 + CFG.PADD * 2;
               }

               @Override
               public void actionElem(int iID) {
                  Menu_InGameRank.detailsMode = !Menu_InGameRank.detailsMode;
                  CFG.menus.rebuildInGame_Rank();
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Prestige") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.rank, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }

               @Override
               public int getWidthE() {
                  return Menu_InGameRank.this.getElementW();
               }
            }
         );
         menuElements.add(
            new ButtonStats(
               buttonCivID,
               CFG.getNumberWthSpaces("" + CFG.core.getCiv(tSorted.get(i)).getRankScore()),
               CFG.PADD,
               CFG.PADD * 2 + CFG.BUTTON_W * 5,
               tPosY,
               CFG.BUTTON_W,
               tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGameRank.this.getElementW() * 7 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGameRank.this.getW() - Menu_InGameRank.this.getElementW() * 7;
               }

               @Override
               public void actionElem(int iID) {
                  Menu_InGameRank.detailsMode = !Menu_InGameRank.detailsMode;
                  CFG.menus.rebuildInGame_Rank();
               }

               @Override
               public void buildElemHover() {
                  try {
                     List<MEHover_2E> nElements = new ArrayList<>();
                     List<ME_Hover_2Type> nData = new ArrayList<>();
                     if (this.getCurr() > 0) {
                        nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("TotalScore") + ": "));
                        nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).getRankScore()), CFG.COLOR_HOVER_TITLE));
                        nData.add(new ME_Hover_2Type_Image(Images.rank, CFG.PADD, 0));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.CIV_RANK, this.getCurr()));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                     } else {
                        nData.add(new ME_Hover_2Type_Flag_Big(-1));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Undiscovered"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                     }

                     this.menuElemHover = new ME_Hover_v2(nElements);
                  } catch (IndexOutOfBoundsException var3) {
                  }
               }
            }
         );
         tPosY += tElemHeight2;
      }

      i = IMGManager.getIMG(Images.topFlagFrame).getHeight() + CFG.PADD * 4 + CFG.BUTTON_H * 3 / 4 + CFG.PADD * 2;
      this.initMenu(
         new TitleM_TextSmall(null, CFG.BUTTON_H * 3 / 4, true, true) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.gameTopEdge)
                  .draw2O(
                     oSB,
                     nPosX - Core.PADDING + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.gameTopEdge).getHeight() - Core.PADDING,
                     nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth() + Core.PADDING * 2,
                     this.getHeightT() + Core.PADDING
                  );
               IMGManager.getIMG(Images.gameTopEdge)
                  .draw2O(
                     oSB,
                     nPosX + Core.PADDING + nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth() + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.gameTopEdge).getHeight() - Core.PADDING,
                     IMGManager.getIMG(Images.gameTopEdge).getWidth(),
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(new Color(0.11764706F, 0.30588236F, 0.6039216F, 0.165F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     nPosX + 2 + iTranslateX,
                     nPosY - this.getHeightT() + 2 - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     nWidth - 4,
                     this.getHeightT() - 2,
                     false,
                     true
                  );
               oSB.setColor(new Color(0.11764706F, 0.30588236F, 0.6039216F, 0.375F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     nPosX + 2 + iTranslateX,
                     nPosY - this.getHeightT() * 2 / 3 - IMGManager.getIMG(Images.gradient).getHeight(),
                     nWidth - 4,
                     this.getHeightT() * 2 / 3,
                     false,
                     true
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(oSB, nPosX + 2 + iTranslateX, nPosY - CFG.PADD - IMGManager.getIMG(Images.gradient).getHeight(), nWidth - 4, CFG.PADD, false, true);
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth - 4, 1);
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.45F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(), (nWidth - 4) / 2, 1);
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + 2 + (nWidth - 4) - (nWidth - 4) / 2 + iTranslateX,
                     nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (nWidth - 4) / 2,
                     1,
                     true,
                     false
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.425F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     nPosY + 1 - this.getHeightT() / 2 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (nWidth - CFG.PADD * 6 - this.getTextWidth()) / 2,
                     1,
                     true,
                     false
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + nWidth / 2 + CFG.PADD + this.getTextWidth() / 2 + iTranslateX,
                     nPosY + 1 - this.getHeightT() / 2 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (nWidth - CFG.PADD * 6 - this.getTextWidth()) / 2,
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.325F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     nPosY + 2 - this.getHeightT() / 2 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (nWidth - CFG.PADD * 6 - this.getTextWidth()) / 2,
                     1,
                     true,
                     false
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + nWidth / 2 + CFG.PADD + this.getTextWidth() / 2 + iTranslateX,
                     nPosY + 2 - this.getHeightT() / 2 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (nWidth - CFG.PADD * 6 - this.getTextWidth()) / 2,
                     1
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     nPosY - this.getHeightT() / 2 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (nWidth - CFG.PADD * 6 - this.getTextWidth()) / 2,
                     1,
                     true,
                     false
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + nWidth / 2 + CFG.PADD + this.getTextWidth() / 2 + iTranslateX,
                     nPosY - this.getHeightT() / 2 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (nWidth - CFG.PADD * 6 - this.getTextWidth()) / 2,
                     1
                  );
               oSB.setColor(Color.WHITE);
               Renderer.drawText(
                  oSB,
                  CFG.FONT_BOLD_SMALL,
                  this.getText(),
                  nPosX + (nWidth - this.getTextWidth()) / 2 + iTranslateX,
                  2 + nPosY - this.getHeightT() + (this.getHeightT() - this.getTextHeight()) / 2,
                  Color.WHITE
               );
            }
         },
         CFG.PADD * 2 + AoCGame.LEFT,
         IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD + CFG.BUTTON_H * 3 / 4,
         tempWidth,
         menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD + i
               > CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2
            ? CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2 - i
            : menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD,
         menuElements,
         true,
         true
      );
      this.updateLang();

      for (int ix = 0; ix < this.getMenuElemsSize() - 1; ix++) {
         this.getMenuElem(ix + 1).setCurr(ix / 5 % 2);
      }
   }

   @Override
   public void updateLang() {
      try {
         if (!CFG.SPECTATOR_MODE) {
            try {
               this.getTitleM().setText(CFG.lang.get("Ranking") + " #" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getRankPos());
            } catch (Exception exz) {
               this.getTitleM().setText(CFG.lang.get("Ranking"));
            }
         } else {
            this.getTitleM().setText(CFG.lang.get("Ranking"));
         }
      } catch (Exception var3) {
      }
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            this.getPosX() - Core.PADDING + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
            this.getWidthM() - IMGManager.getIMG(Images.gameTopEdge).getWidth() + Core.PADDING * 2,
            this.getHeightM() + 2 + Core.PADDING,
            false,
            true
         );
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            this.getPosX() + Core.PADDING + this.getWidthM() - IMGManager.getIMG(Images.gameTopEdge).getWidth() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
            IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            this.getHeightM() + 2 + Core.PADDING,
            true,
            true
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosX() + 2 + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthM() - 4,
            this.getHeightM() / 4
         );
      IMGManager.getIMG(Images.pix255)
         .drawO(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, this.getWidthM() - 4, 1);
      oSB.setColor(Color.WHITE);
      this.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      this.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.65F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX() + this.getMenuElem(0).getPosXE() + iTranslateX,
            this.getMenuPosY()
               - 1
               + this.getMenuElem(0).getPosY()
               - IMGManager.getIMG(Images.line32Off1).getHeight()
               + this.getMenuElem(0).getHeightE()
               + iTranslateY,
            this.getWidthM() - 4,
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosX() + this.getMenuElem(0).getPosXE() + iTranslateX,
            this.getMenuPosY() + this.getMenuElem(0).getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + this.getMenuElem(0).getHeightE() + iTranslateY,
            this.getWidthM() - 4,
            1
         );
      oSB.setColor(Color.WHITE);
      this.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void actionCloseMenu() {
      super.actionCloseMenu();
      Keyboard.rankSearch = false;
   }

   @Override
   public void setVisibleM(boolean visible) {
      super.setVisibleM(visible);
      if (!visible) {
         Keyboard.rankSearch = false;
      }
   }

   @Override
   public final void actionEL(int iID) {
      if (iID == 0) {
         if (CFG.menus.getKeyboard().getVisibleM()) {
            Keyboard.rankSearch = false;
            CFG.menus.getKeyboard().setVisibleM(false);
         } else {
            Keyboard.mapModeSearch = false;
            Keyboard.commandsMode = false;
            Keyboard.changeAllianceNameMode = -1;
            Keyboard.changeCivilizationNameMode = -1;
            Keyboard.rankSearch = true;
            CFG.showKeyboard_Rank();
         }
      }

      switch (iID) {
         case 1:
            if (iSort != 0) {
               iSort = 0;
               CFG.menus.rebuildInGame_Rank();
            }

            return;
         case 2:
            if (iSort != 1) {
               iSort = 1;
               CFG.menus.rebuildInGame_Rank();
            }

            return;
         case 3:
            if (iSort != 2) {
               iSort = 2;
               CFG.menus.rebuildInGame_Rank();
            }

            return;
         case 4:
            if (iSort != 3) {
               iSort = 3;
               CFG.menus.rebuildInGame_Rank();
            }

            return;
         case 5:
            if (iSort != 4) {
               iSort = 4;
               CFG.menus.rebuildInGame_Rank();
            }

            return;
         default:
            if ((iID - 1) % 5 == 0) {
               if (this.getMenuElem(iID).getCurr() > 0) {
                  CFG.map.getMpC().centerToProvID(CFG.core.getCiv(this.getMenuElem(iID).getCurr()).getCapitalProvID());
               } else {
                  CFG.toastM.addM(CFG.lang.get("UndiscoveredCivilization"), CFG.COLOR_HOVER_TITLE);
               }
            }

            super.actionEL(iID);
      }
   }

   public final int getW() {
      return this.getWidthM() - CFG.PADD * 4;
   }

   public final int getElementW() {
      return this.getW() / 8;
   }
}
