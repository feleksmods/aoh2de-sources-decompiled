package age.of.civilizations2.jakowski.lukasz.Menus.Budget;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.Button_Transparent;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.ButtonStats;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.Button_Stats_Flag_Clip;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.Button_Stats_Title;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph2.Graph2;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Graph;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_FA_RightRank extends Menu {
   public static int iViewMode = 1;
   public static final int iViewsSize = 3;
   public static int iSort = 1;
   public static long lTime = 0L;

   public static final String getViewName() {
      switch (iViewMode) {
         case 0:
            return CFG.lang.get("Provinces");
         case 1:
            return CFG.lang.get("Population");
         case 2:
            return CFG.lang.get("TechnologyLevel");
         case 3:
            return CFG.lang.get("RankScore");
         default:
            return CFG.lang.get("Provinces");
      }
   }

   public Menu_InGame_FA_RightRank() {
      int tempHeight = 0;
      int tempWidth = 0;
      int tElemHeight2 = Math.max(CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2, IMGManager.getIMG(Images.flagRect2).getHeight() + CFG.PADD * 2);
      if ((!CFG.isAndroid() || !CFG.LANDSCAPE) && !CFG.isIOS() && AoCGame.LEFT == 0) {
         tempHeight = CFG.GAMEHEIGHT
            - (
               IMGManager.getIMG(Images.topFlagBG).getHeight()
                  + CFG.PADD * 2
                  + IMGManager.getIMG(Images.topFlagFrame).getHeight()
                  + CFG.PADD * 4
                  + CFG.TEXT_HEIGHT_DEFAULT
                  + CFG.PADD * 4
            )
            - CFG.map.getMpB().getMinimapHeight()
            - CFG.PADD * 2
            - CFG.BUTTON_H * 3 / 4;
         tempWidth = (int)(CFG.GAMEWIDTH - CFG.GAMEWIDTH * GameValues.gvInGame.FLAG_BUDGET_WIDTH - CFG.PADD * 2);
      } else {
         tempHeight = CFG.GAMEHEIGHT
            - (
               IMGManager.getIMG(Images.topFlagBG).getHeight()
                  + CFG.PADD * 2
                  + IMGManager.getIMG(Images.topFlagFrame).getHeight()
                  + CFG.PADD * 4
                  + CFG.TEXT_HEIGHT_DEFAULT
                  + CFG.PADD * 4
            )
            - CFG.PADD * 2
            - CFG.BUTTON_H * 3 / 4;
         tempWidth = (int)(Menu_InGame_FA_Top.getWindowWidth() - Menu_InGame_FA_Top.getWindowWidth() * GameValues.gvInGame.FLAG_BUDGET_WIDTH - CFG.PADD * 2);
      }

      int tY = 0;
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(
         new Button_Stats_Title("<", -1, 1, tY, (int)Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2F), CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 6) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Previous"), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
               super.drawButtonBGE(oSB, iTranslateX, iTranslateY, isActive);
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.line32Vertical)
                  .drawO(
                     oSB,
                     this.getPosXE() + this.getWidthE() - 1 + iTranslateX,
                     this.getPosY() - IMGManager.getIMG(Images.line32Vertical).getHeight() + iTranslateY,
                     1,
                     this.getHeightE()
                  );
               oSB.setColor(Color.WHITE);
            }

            @Override
            public void actionElem(int iID) {
               if (--Menu_InGame_FA_RightRank.iViewMode < 0) {
                  Menu_InGame_FA_RightRank.iViewMode = 3;
               }

               CFG.menus.rebuildInGame_FlagActionRightBoth();
            }
         }
      );
      menuElements.add(
         new Button_Stats_Title(
            getViewName(),
            -1,
            1 + (int)Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2F),
            tY,
            (int)(tempWidth - tempWidth * 7 / 10 - 3 - Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2F) * 2.0),
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 6
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivName(), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void actionElem(int iID) {
               CFG.menus.rebuildInGame_FlagActionRightLeft();
            }
         }
      );
      menuElements.add(
         new Button_Stats_Title(
            ">",
            -1,
            1 + (int)(tempWidth - tempWidth * 7 / 10 - 3 - Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2F)),
            tY,
            (int)Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2F),
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 6
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Next"), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
               super.drawButtonBGE(oSB, iTranslateX, iTranslateY, isActive);
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.line32Vertical)
                  .drawO(
                     oSB,
                     this.getPosXE() + iTranslateX,
                     this.getPosY() - IMGManager.getIMG(Images.line32Vertical).getHeight() + iTranslateY,
                     1,
                     this.getHeightE()
                  );
               oSB.setColor(Color.WHITE);
            }

            @Override
            public void actionElem(int iID) {
               if (++Menu_InGame_FA_RightRank.iViewMode > 3) {
                  Menu_InGame_FA_RightRank.iViewMode = 0;
               }

               CFG.menus.rebuildInGame_FlagActionRightBoth();
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      menuElements.add(
         new Button_Stats_Title(CFG.lang.get("Name"), CFG.PADD * 2, 1, tY, (tempWidth - tempWidth * 7 / 10) * 3 / 5, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4) {
            @Override
            public Color getColorE(boolean isActive) {
               return Menu_InGame_FA_RightRank.iSort == 0 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("SortBy") + ": "));
               nData.add(new ME_Hover_2Type_Text(this.getTextE(), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void actionElem(int iID) {
               if (Menu_InGame_FA_RightRank.iSort != 0) {
                  Menu_InGame_FA_RightRank.iSort = 0;
                  CFG.menus.rebuildInGame_FlagActionRightRight();
               }
            }
         }
      );
      menuElements.add(
         new Button_Stats_Title(
            getViewName(),
            CFG.PADD * 2,
            (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1,
            tY,
            tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4
         ) {
            @Override
            public Color getColorE(boolean isActive) {
               return Menu_InGame_FA_RightRank.iSort == 1 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("SortBy") + ": "));
               nData.add(new ME_Hover_2Type_Text(this.getTextE(), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void actionElem(int iID) {
               if (Menu_InGame_FA_RightRank.iSort != 1) {
                  Menu_InGame_FA_RightRank.iSort = 1;
                  CFG.menus.rebuildInGame_FlagActionRightRight();
               }
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      if (iViewMode == 0) {
         List<Integer> tSorted = new ArrayList<>();
         if (iSort == 0) {
            for (int i = 0; i < CFG.core.getSortedCivsSize(); i++) {
               tSorted.add(CFG.core.getSortedCivsAZ(i));
            }
         } else {
            List<Integer> tempCivs = new ArrayList<>();

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  tempCivs.add(i);
               }
            }

            while (tempCivs.size() > 0) {
               int tBest = 0;

               for (int j = 1; j < tempCivs.size(); j++) {
                  if (CFG.core.getCiv(tempCivs.get(j)).getNumOfProvs() > CFG.core.getCiv(tempCivs.get(tBest)).getNumOfProvs()) {
                     tBest = j;
                  }
               }

               tSorted.add(tempCivs.get(tBest));
               tempCivs.remove(tBest);
            }
         }

         for (int i = 0; i < tSorted.size(); i++) {
            menuElements.add(
               new Button_Stats_Flag_Clip(
                  CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tSorted.get(i)) ? -1 : tSorted.get(i),
                  CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tSorted.get(i))
                     ? "" + (i + 1) + ". " + CFG.lang.get("Undiscovered")
                     : "" + (i + 1) + ". " + CFG.core.getCiv(tSorted.get(i)).getCivName(),
                  CFG.PADD,
                  1,
                  tY,
                  (tempWidth - tempWidth * 7 / 10) * 3 / 5,
                  tElemHeight2
               ) {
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
                  public void actionElem(int iID) {
                     if (this.getCurr() >= 0) {
                        CFG.menus.menuInGame_FlagActionBotRightLeft_LoadData(this.getCurr());
                     }
                  }

                  @Override
                  public void buildElemHover() {
                     if (this.getCurr() >= 0) {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr(), 0, CFG.PADD));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        if (this.getCurr() > 0) {
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Provinces") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).getNumOfProvs()), CFG.COLOR_HOVER_TITLE)
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.provinces, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.CIV_PROVINCES, this.getCurr()));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        }

                        this.menuElemHover = new ME_Hover_v2(nElements);
                     } else {
                        ME_Hover_v2.resetAnimation_2();
                        this.menuElemHover = null;
                     }
                  }
               }
            );
            menuElements.add(
               new ButtonStats(
                  "" + CFG.core.getCiv(tSorted.get(i)).getNumOfProvs(),
                  CFG.PADD,
                  (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1,
                  tY,
                  tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3,
                  tElemHeight2
               ) {}
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      } else if (iViewMode == 1) {
         List<Integer> tSorted = new ArrayList<>();
         if (iSort == 0) {
            for (int i = 0; i < CFG.core.getSortedCivsSize(); i++) {
               tSorted.add(CFG.core.getSortedCivsAZ(i));
            }
         } else {
            List<Integer> tempCivs = new ArrayList<>();
            List<Integer> tempCivsPop = new ArrayList<>();

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  tempCivs.add(i);
                  tempCivsPop.add((int)Math.max(1L, CFG.core.getCiv(i).countPop()));
               }
            }

            while (tempCivs.size() > 0) {
               int tBest = 0;

               for (int j = 1; j < tempCivs.size(); j++) {
                  if (tempCivsPop.get(j) > tempCivsPop.get(tBest)) {
                     tBest = j;
                  }
               }

               tSorted.add(tempCivs.get(tBest));
               tempCivs.remove(tBest);
               tempCivsPop.remove(tBest);
            }
         }

         for (int i = 0; i < tSorted.size(); i++) {
            menuElements.add(
               new Button_Stats_Flag_Clip(
                  CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tSorted.get(i)) ? -1 : tSorted.get(i),
                  CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tSorted.get(i))
                     ? "" + (i + 1) + ". " + CFG.lang.get("Undiscovered")
                     : "" + (i + 1) + ". " + CFG.core.getCiv(tSorted.get(i)).getCivName(),
                  CFG.PADD,
                  1,
                  tY,
                  (tempWidth - tempWidth * 7 / 10) * 3 / 5,
                  tElemHeight2
               ) {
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
                  public void actionElem(int iID) {
                     if (this.getCurr() >= 0) {
                        CFG.menus.menuInGame_FlagActionBotRightLeft_LoadData(this.getCurr());
                     }
                  }

                  @Override
                  public void buildElemHover() {
                     if (this.getCurr() >= 0) {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        if (this.getCurr() > 0) {
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countPop()), CFG.COLOR_POPULATION)
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.CIV_POPULATION, this.getCurr()));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        }

                        this.menuElemHover = new ME_Hover_v2(nElements);
                     } else {
                        ME_Hover_v2.resetAnimation_2();
                        this.menuElemHover = null;
                     }
                  }
               }
            );
            menuElements.add(
               new ButtonStats(
                  "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(tSorted.get(i)).countPop()),
                  CFG.PADD,
                  (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1,
                  tY,
                  tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3,
                  tElemHeight2
               ) {}
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      } else if (iViewMode == 2) {
         List<Integer> tSorted = new ArrayList<>();
         if (iSort == 0) {
            for (int i = 0; i < CFG.core.getSortedCivsSize(); i++) {
               tSorted.add(CFG.core.getSortedCivsAZ(i));
            }
         } else {
            List<Integer> tempCivs = new ArrayList<>();

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getTechLevel() > 0.0F) {
                  tempCivs.add(i);
               }
            }

            while (tempCivs.size() > 0) {
               int tBest = 0;

               for (int j = 1; j < tempCivs.size(); j++) {
                  if (CFG.core.getCiv(tempCivs.get(j)).getTechLevel() > CFG.core.getCiv(tempCivs.get(tBest)).getTechLevel()) {
                     tBest = j;
                  }
               }

               tSorted.add(tempCivs.get(tBest));
               tempCivs.remove(tBest);
            }
         }

         for (int i = 0; i < tSorted.size(); i++) {
            menuElements.add(
               new Button_Stats_Flag_Clip(
                  CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tSorted.get(i)) ? -1 : tSorted.get(i),
                  CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tSorted.get(i))
                     ? "" + (i + 1) + ". " + CFG.lang.get("Undiscovered")
                     : "" + (i + 1) + ". " + CFG.core.getCiv(tSorted.get(i)).getCivName(),
                  CFG.PADD,
                  1,
                  tY,
                  (tempWidth - tempWidth * 7 / 10) * 3 / 5,
                  tElemHeight2
               ) {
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
                  public void actionElem(int iID) {
                     if (this.getCurr() >= 0) {
                        CFG.menus.menuInGame_FlagActionBotRightLeft_LoadData(this.getCurr());
                     }
                  }

                  @Override
                  public void buildElemHover() {
                     if (this.getCurr() >= 0) {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        if (this.getCurr() > 0) {
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("TechnologyLevel") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text("" + CFG.getPrecision2(CFG.core.getCiv(this.getCurr()).getTechLevel(), 100), CFG.COLOR_HOVER_TITLE)
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        }

                        this.menuElemHover = new ME_Hover_v2(nElements);
                     } else {
                        ME_Hover_v2.resetAnimation_2();
                        this.menuElemHover = null;
                     }
                  }
               }
            );
            menuElements.add(
               new ButtonStats(
                  "" + (int)(CFG.core.getCiv(tSorted.get(i)).getTechLevel() * 100.0F) / 100.0F,
                  CFG.PADD,
                  (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1,
                  tY,
                  tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3,
                  tElemHeight2
               ) {}
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      } else if (iViewMode == 3) {
         List<Integer> tSorted = new ArrayList<>();
         if (iSort == 0) {
            for (int i = 0; i < CFG.core.getSortedCivsSize(); i++) {
               tSorted.add(CFG.core.getSortedCivsAZ(i));
            }
         } else {
            List<Integer> tempCivs = new ArrayList<>();

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getRankScore() > 0) {
                  tempCivs.add(i);
               }
            }

            while (tempCivs.size() > 0) {
               int tBest = 0;

               for (int j = 1; j < tempCivs.size(); j++) {
                  if (CFG.core.getCiv(tempCivs.get(j)).getRankScore() > CFG.core.getCiv(tempCivs.get(tBest)).getRankScore()) {
                     tBest = j;
                  }
               }

               tSorted.add(tempCivs.get(tBest));
               tempCivs.remove(tBest);
            }
         }

         for (int i = 0; i < tSorted.size(); i++) {
            menuElements.add(
               new Button_Stats_Flag_Clip(
                  CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tSorted.get(i)) ? -1 : tSorted.get(i),
                  CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tSorted.get(i))
                     ? "" + (i + 1) + ". " + CFG.lang.get("Undiscovered")
                     : "" + (i + 1) + ". " + CFG.core.getCiv(tSorted.get(i)).getCivName(),
                  CFG.PADD,
                  1,
                  tY,
                  (tempWidth - tempWidth * 7 / 10) * 3 / 5,
                  tElemHeight2
               ) {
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
                  public void actionElem(int iID) {
                     if (this.getCurr() >= 0) {
                        CFG.menus.menuInGame_FlagActionBotRightLeft_LoadData(this.getCurr());
                     }
                  }

                  @Override
                  public void buildElemHover() {
                     if (this.getCurr() >= 0) {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        if (this.getCurr() > 0) {
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("RankScore") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).getRankScore()), CFG.COLOR_HOVER_TITLE)
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.victoryPoints, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.CIV_RANK, this.getCurr()));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        }

                        this.menuElemHover = new ME_Hover_v2(nElements);
                     } else {
                        ME_Hover_v2.resetAnimation_2();
                        this.menuElemHover = null;
                     }
                  }
               }
            );
            menuElements.add(
               new ButtonStats(
                  "" + CFG.core.getCiv(tSorted.get(i)).getRankScore(),
                  CFG.PADD,
                  (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1,
                  tY,
                  tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3,
                  tElemHeight2
               ) {}
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      }

      menuElements.add(
         new Button_Transparent(
            0,
            0,
            tempWidth - tempWidth * 7 / 10,
            tempHeight - tempHeight / 2 - 2 < menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE()
               ? menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE()
               : tempHeight - tempHeight / 2 - 2,
            true
         )
      );
      this.initMenu(
         null,
         (int)(
            Menu_InGame_FA_Top.getWindowWidth()
               - Menu_InGame_FA_Top.getWindowWidth() * (1.0F - GameValues.gvInGame.FLAG_BUDGET_WIDTH)
               + tempWidth * 7 / 10
               + AoCGame.LEFT
         ),
         tempHeight / 2
            + IMGManager.getIMG(Images.topFlagBG).getHeight()
            + CFG.PADD * 2
            + IMGManager.getIMG(Images.topFlagFrame).getHeight()
            + CFG.PADD * 4
            + CFG.TEXT_HEIGHT_DEFAULT
            + CFG.PADD * 4
            + CFG.BUTTON_H * 3 / 4,
         tempWidth - tempWidth * 7 / 10,
         tempHeight - tempHeight / 2 - 2,
         menuElements,
         false,
         false
      );

      for (int i = 3; i < menuElements.size(); i++) {
         this.getMenuElem(i).setCurr(((i - 3) / 2 + 1) % 2);
      }
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
            this.getWidthM() + Core.PADDING,
            this.getHeightM() + 2 + Core.PADDING,
            true,
            true
         );
      oSB.setColor(new Color(0.025F, 0.025F, 0.025F, 0.25F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthM(),
            this.getHeightM() + 2
         );
      oSB.setColor(new Color(0.025F, 0.025F, 0.025F, 0.75F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthM() - 2,
            CFG.BUTTON_H / 4
         );
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            CFG.BUTTON_H / 4,
            this.getHeightM()
         );
      oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE));
      IMGManager.getIMG(Images.pix255)
         .drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, 1, this.getHeightM());
      oSB.setColor(Color.WHITE);
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void onHovered() {
      CFG.menus.setOrderOfMenu_InGame_FlagAction();
   }

   @Override
   public void actionEL(int iID) {
      this.getMenuElem(iID).actionElem(iID);
   }

   @Override
   public void setVisibleM(boolean visible) {
      super.setVisibleM(visible);
      lTime = System.currentTimeMillis();
   }

   @Override
   public boolean getVisibleM() {
      return CFG.isAndroid() && !CFG.LANDSCAPE ? false : super.getVisibleM();
   }
}
