package age.of.civilizations2.jakowski.lukasz.Menus.Rank;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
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
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Civilization.Menu_InGame_Civ;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Rank_List extends Menu {
   public static int iSort = 4;
   public static boolean detailsMode = false;
   public static List<Integer> rankCivsAll = new ArrayList<>();
   public static int imageID = 0;

   public Menu_InGame_Rank_List(List<Integer> rankCivs) {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tPosY = CFG.PADD + CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4;
      int tempWidth = (int)(CFG.CIV_INFO_MENU_WIDTH * 2.75F);
      if (tempWidth > CFG.GAMEWIDTH) {
         tempWidth = CFG.GAMEWIDTH - CFG.PADD * 4;
      }

      int tElemHeight = CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4;
      int tElemHeight2 = CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 3;
      int tElemHeight2_Small = tElemHeight2;
      int tElemHeight_Top3 = Math.max(tElemHeight2_Small, IMGManager.getIMG(Images.flagRect2).getHeight() + CFG.PADD * 3);
      if (iSort == 0) {
         iSort = 4;
      }

      rankCivsAll.clear();

      for (int i = 0; i < rankCivs.size(); i++) {
         rankCivsAll.add(rankCivs.get(i));
      }

      menuElements.add(new Button_Stats_Title(CFG.lang.get("Civilizations"), CFG.PADD * 2, 2, 0, CFG.BUTTON_W * 2, tElemHeight) {
         @Override
         public int getWidthE() {
            return Menu_InGame_Rank_List.this.getElementW() * 2 + CFG.PADD * 2 - 2;
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_Rank_List.iSort == 0 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
         }
      });
      menuElements.add(new Button_Stats_Title(CFG.lang.get("PopulationScore"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 2, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_Rank_List.this.getElementW() * 2 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_Rank_List.this.getElementW();
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_Rank_List.iSort == 1 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("SortBy") + ": "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("PopulationScore"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }
      });
      menuElements.add(new Button_Stats_Title(CFG.lang.get("EconomicScore"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 3, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_Rank_List.this.getElementW() * 3 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_Rank_List.this.getElementW();
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_Rank_List.iSort == 2 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("SortBy") + ": "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("EconomicScore"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }
      });
      menuElements.add(new Button_Stats_Title(CFG.lang.get("Prestige"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 4, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_Rank_List.this.getElementW() * 4 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_Rank_List.this.getElementW();
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_Rank_List.iSort == 3 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("SortBy") + ": "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Prestige"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }
      });
      menuElements.add(new Button_Stats_Title(CFG.lang.get("TotalScore"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 5, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_Rank_List.this.getElementW() * 5 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_Rank_List.this.getW() - Menu_InGame_Rank_List.this.getElementW() * 5 + CFG.PADD * 2 - 2;
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_Rank_List.iSort == 4 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("SortBy") + ": "));
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("TotalScore"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }
      });
      List<Integer> tSorted = new ArrayList<>();
      if (iSort == 1) {
         List<Integer> tempIDS = new ArrayList<>();
         List<Integer> tempScore = new ArrayList<>();

         for (int i = 0; i < rankCivs.size(); i++) {
            tempIDS.add(rankCivs.get(i));
            tempScore.add(CFG.gameAction.buildRank_Score_Population(rankCivs.get(i)));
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

         for (int i = 0; i < rankCivs.size(); i++) {
            tempIDS.add(rankCivs.get(i));
            tempScore.add(CFG.gameAction.buildRank_Score_Economy(rankCivs.get(i)));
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

         for (int i = 0; i < rankCivs.size(); i++) {
            tempIDS.add(rankCivs.get(i));
            tempScore.add(CFG.gameAction.buildRank_Score_Prestige(rankCivs.get(i)));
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
            for (int i = 0; i < rankCivs.size(); i++) {
               tempIDS.add(rankCivs.get(i));
               tempScore.add(CFG.core.getCiv(rankCivs.get(i)).getRankScore());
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
                     "" + CFG.core.getCiv(tSorted.get(i)).getRankPos() + ". " + CFG.core.getCiv(tSorted.get(i)).getCivName(),
                     CFG.PADD,
                     CFG.PADD * 2,
                     tPosY,
                     CFG.BUTTON_W * 2,
                     tElemHeight2,
                     CFG.getCivilizationRanking_IMG_STAR_CIVID(tSorted.get(i))
                  ) {
                     @Override
                     public int getWidthE() {
                        return Menu_InGame_Rank_List.this.getElementW() * 2;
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
            } else {
               menuElements.add(
                  new Button_Stats_Flag_Clip2(
                     -1,
                     "X. " + CFG.lang.get("Undiscovered"),
                     CFG.PADD,
                     CFG.PADD * 2,
                     tPosY,
                     CFG.BUTTON_W * 2,
                     tElemHeight2,
                     CFG.getCivilizationRanking_IMG_STAR_CIVID(tSorted.get(i))
                  ) {
                     @Override
                     public int getWidthE() {
                        return Menu_InGame_Rank_List.this.getElementW() * 2;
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
                  "" + CFG.core.getCiv(tSorted.get(i)).getRankPos() + ". " + CFG.core.getCiv(tSorted.get(i)).getCivName(),
                  CFG.PADD,
                  CFG.PADD * 2,
                  tPosY,
                  CFG.BUTTON_W * 2,
                  tElemHeight2,
                  CFG.getCivilizationRanking_IMG_STAR_CIVID(tSorted.get(i))
               ) {
                  @Override
                  public int getWidthE() {
                     return Menu_InGame_Rank_List.this.getElementW() * 2;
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

         int buttonCivID = CFG.FOG_OF_WAR == 2 ? (CFG.getMetCiv(tSorted.get(i)) ? tSorted.get(i) : -1) : tSorted.get(i);
         menuElements.add(
            new ButtonStats(
               buttonCivID,
               detailsMode
                  ? CFG.getNumberWthSpaces("" + CFG.core.getCiv(tSorted.get(i)).countPop())
                  : CFG.getNumberWthSpaces("" + CFG.gameAction.buildRank_Score_Population(tSorted.get(i))),
               CFG.PADD,
               CFG.PADD * 2 + CFG.BUTTON_W * 2,
               tPosY,
               CFG.BUTTON_W,
               tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGame_Rank_List.this.getElementW() * 2 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_Rank_List.this.getElementW();
               }

               @Override
               public void actionElem(int iID) {
                  Menu_InGame_Rank_List.detailsMode = !Menu_InGame_Rank_List.detailsMode;
                  List<Integer> nCivsAll = new ArrayList<>();

                  for (int a = 0; a < Menu_InGame_Rank_List.rankCivsAll.size(); a++) {
                     nCivsAll.add(Menu_InGame_Rank_List.rankCivsAll.get(a));
                  }

                  CFG.menus.rebuildInGame_Rank_List(nCivsAll);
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
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                        nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countPop()), CFG.COLOR_POPULATION));
                        nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.CIV_POPULATION, this.getCurr()));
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
         menuElements.add(
            new ButtonStats(
               buttonCivID,
               detailsMode
                  ? CFG.getNumberWthSpaces("" + CFG.core.getCiv(tSorted.get(i)).countEco())
                  : CFG.getNumberWthSpaces("" + CFG.gameAction.buildRank_Score_Economy(tSorted.get(i))),
               CFG.PADD,
               CFG.PADD * 2 + CFG.BUTTON_W * 3,
               tPosY,
               CFG.BUTTON_W,
               tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGame_Rank_List.this.getElementW() * 3 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_Rank_List.this.getElementW();
               }

               @Override
               public void actionElem(int iID) {
                  Menu_InGame_Rank_List.detailsMode = !Menu_InGame_Rank_List.detailsMode;
                  List<Integer> nCivsAll = new ArrayList<>();

                  for (int a = 0; a < Menu_InGame_Rank_List.rankCivsAll.size(); a++) {
                     nCivsAll.add(Menu_InGame_Rank_List.rankCivsAll.get(a));
                  }

                  CFG.menus.rebuildInGame_Rank_List(nCivsAll);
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
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                        nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countEco()), CFG.COLOR_ECONOMY));
                        nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.CIV_ECONOMY, this.getCurr()));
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
                  return Menu_InGame_Rank_List.this.getElementW() * 4 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_Rank_List.this.getElementW();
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
                  return Menu_InGame_Rank_List.this.getElementW() * 5 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_Rank_List.this.getW() - Menu_InGame_Rank_List.this.getElementW() * 5;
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
                     nPosY - this.getHeightT() - Core.PADDING - IMGManager.getIMG(Images.gameTopEdge).getHeight(),
                     nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth() + Core.PADDING * 2,
                     this.getHeightT() + Core.PADDING
                  );
               IMGManager.getIMG(Images.gameTopEdge)
                  .draw2O(
                     oSB,
                     nPosX + Core.PADDING + nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth() + iTranslateX,
                     nPosY - Core.PADDING - this.getHeightT() - IMGManager.getIMG(Images.gameTopEdge).getHeight(),
                     IMGManager.getIMG(Images.gameTopEdge).getWidth(),
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(new Color(0.11764706F, 0.30588236F, 0.40784314F, 0.165F));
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
               oSB.setColor(new Color(0.11764706F, 0.30588236F, 0.40784314F, 0.375F));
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

               try {
                  IMGManager.getIMG(Menu_InGame_Rank_List.imageID)
                     .draw(
                        oSB,
                        nPosX + CFG.PADD * 4 + iTranslateX,
                        2 + nPosY - this.getHeightT() + IMGManager.getIMG(Menu_InGame_Rank_List.imageID).getHeight() / 2
                     );
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }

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
         Menu_InGame_Civ.getMenuCivInfoWidth() + CFG.PADD * 2,
         i,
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

      for (int ix = 0; ix < this.getMenuElemsSize(); ix++) {
         this.getMenuElem(ix).setCurr(ix / 5 % 2);
      }
   }

   @Override
   public void updateLang() {
      try {
         this.getTitleM().setText(CFG.lang.get("Ranking"));
      } catch (Exception var2) {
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
   public final void actionEL(int iID) {
      switch (iID) {
         case 0:
            return;
         case 1:
            if (iSort != iID) {
               iSort = iID;
               List<Integer> nCivsAll = new ArrayList<>();

               for (int a = 0; a < rankCivsAll.size(); a++) {
                  nCivsAll.add(rankCivsAll.get(a));
               }

               CFG.menus.rebuildInGame_Rank_List(nCivsAll);
            }

            return;
         case 2:
            if (iSort != iID) {
               iSort = iID;
               List<Integer> nCivsAll = new ArrayList<>();

               for (int a = 0; a < rankCivsAll.size(); a++) {
                  nCivsAll.add(rankCivsAll.get(a));
               }

               CFG.menus.rebuildInGame_Rank_List(nCivsAll);
            }

            return;
         case 3:
            if (iSort != iID) {
               iSort = iID;
               List<Integer> nCivsAll = new ArrayList<>();

               for (int a = 0; a < rankCivsAll.size(); a++) {
                  nCivsAll.add(rankCivsAll.get(a));
               }

               CFG.menus.rebuildInGame_Rank_List(nCivsAll);
            }

            return;
         case 4:
            if (iSort != iID) {
               iSort = iID;
               List<Integer> nCivsAll = new ArrayList<>();

               for (int a = 0; a < rankCivsAll.size(); a++) {
                  nCivsAll.add(rankCivsAll.get(a));
               }

               CFG.menus.rebuildInGame_Rank_List(nCivsAll);
            }

            return;
         default:
            if (iID % 5 == 0) {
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
      return this.getW() / 6;
   }
}
