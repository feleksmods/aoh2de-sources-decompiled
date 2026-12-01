package age.of.civilizations2.jakowski.lukasz.Menus.Budget;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Colors;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.NewTurn;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.TechManager;
import age.of.civilizations2.jakowski.lukasz.Button.Button_Transparent;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph2.Graph2;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Graph;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Ideology_Vassal;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Ideology_Vassal_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Civilization.Menu_InGame_Civ;
import age.of.civilizations2.jakowski.lukasz.Menus.ZRest.Menu_InGame_2;
import age.of.civilizations2.jakowski.lukasz.Sliders.InGame.Slider_InGame_Goods;
import age.of.civilizations2.jakowski.lukasz.Sliders.InGame.Slider_InGame_Investments;
import age.of.civilizations2.jakowski.lukasz.Sliders.InGame.Slider_InGame_Military;
import age.of.civilizations2.jakowski.lukasz.Sliders.InGame.Slider_InGame_Research;
import age.of.civilizations2.jakowski.lukasz.Sliders.InGame.Slider_InGame_Taxes;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextBudgetTitle_TextLeft;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextEconomyTitle;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextEconomy_Balance_Graph;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextEconomy_SliderDesc_Research;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextEconomy_Total;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextEconomy_Value;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextInvestemnts_SliderDesc;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextInvestemnts_SliderDescGoods;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Budget extends Menu {
   public static final int MAX_SHOW = 9;
   public static final int HOVER_LIMIT = 5;
   public static int maxIconWidth = -1;
   public static final int ANIMATION_TIME = 0;

   public static final float getImageScale(int iImageID) {
      return Math.min(1.0F, (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(iImageID).getHeight());
   }

   public static final ME_Hover getIncomeTaxation() {
      List<MEHover_2E> nElements = new ArrayList<>();
      List<ME_Hover_2Type> nData = new ArrayList<>();
      List<Integer> tempIDs = new ArrayList<>();
      List<Integer> tempIncome = new ArrayList<>();

      for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumOfProvs(); i++) {
         tempIDs.add(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(i));
         tempIncome.add((int)CFG.gameUpdate.getProvIncomeTaxation(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(i)));
      }

      List<Integer> sortedIDs = new ArrayList<>();
      List<Integer> sortedIncome = new ArrayList<>();

      while (tempIDs.size() > 0) {
         int tBest = 0;

         for (int i = 1; i < tempIDs.size(); i++) {
            if (tempIncome.get(tBest) < tempIncome.get(i)) {
               tBest = i;
            }
         }

         sortedIDs.add(tempIDs.get(tBest));
         sortedIncome.add(tempIncome.get(tBest));
         tempIDs.remove(tBest);
         tempIncome.remove(tBest);
      }

      for (int i = 0; i < 9 && i < sortedIDs.size(); i++) {
         nData.add(new ME_Hover_2Type_Text(CFG.core.getProv(sortedIDs.get(i)).getName() + ": "));
         nData.add(new ME_Hover_2Type_Text("" + sortedIncome.get(i), CFG.COLOR_HOVER_TITLE));
         nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
      }

      if (sortedIDs.size() > 9) {
         int rest = 0;

         for (int i = 9; i < sortedIDs.size(); i++) {
            rest += sortedIncome.get(i);
         }

         nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AndTheRest") + ": "));
         nData.add(new ME_Hover_2Type_Text("" + rest, CFG.COLOR_HOVER_TITLE));
         nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
      }

      return new ME_Hover_v2(nElements);
   }

   public Menu_InGame_Budget() {
      int tempHeight = 0;
      int tempWidth = 0;
      int tY = CFG.PADD;
      if (CFG.isAndroid() && !CFG.LANDSCAPE) {
         tempWidth = CFG.GAMEWIDTH - CFG.PADD * 4;
      } else if (CFG.getIsDesktop()) {
         tempWidth = (int)(CFG.GAMEWIDTH * GameValues.gvInGame.BUDGET_MENU_WIDTH_PERC_OF_MAX_WIDTH - CFG.PADD * 2);
      } else {
         tempWidth = (int)(CFG.GAMEWIDTH * GameValues.gvInGame.BUDGET_MENU_WIDTH_PERC_OF_MAX_WIDTH_MOBILE - CFG.PADD * 2);
      }

      List<MenuElemUI> menuElements = new ArrayList<>();
      CFG.gameUpdate.getBalance_UpdateBudgetPrepare(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      int tempBalance = 0;
      if (maxIconWidth < 0) {
         int nIMGID = Images.diploArmy;
         maxIconWidth = Math.max(maxIconWidth, (int)(IMGManager.getIMG(nIMGID).getWidth() * getImageScale(nIMGID)));
         nIMGID = Images.goods;
         maxIconWidth = Math.max(maxIconWidth, (int)(IMGManager.getIMG(nIMGID).getWidth() * getImageScale(nIMGID)));
         nIMGID = Images.topGold();
         maxIconWidth = Math.max(maxIconWidth, (int)(IMGManager.getIMG(nIMGID).getWidth() * getImageScale(nIMGID)));
         nIMGID = Images.technology;
         maxIconWidth = Math.max(maxIconWidth, (int)(IMGManager.getIMG(nIMGID).getWidth() * getImageScale(nIMGID)));
         nIMGID = Images.development;
         maxIconWidth = Math.max(maxIconWidth, (int)(IMGManager.getIMG(nIMGID).getWidth() * getImageScale(nIMGID)));
         nIMGID = Images.economy;
         maxIconWidth = Math.max(maxIconWidth, (int)(IMGManager.getIMG(nIMGID).getWidth() * getImageScale(nIMGID)));
         nIMGID = Images.research;
         maxIconWidth = Math.max(maxIconWidth, (int)(IMGManager.getIMG(nIMGID).getWidth() * getImageScale(nIMGID)));
         nIMGID = Images.pop;
         maxIconWidth = Math.max(maxIconWidth, (int)(IMGManager.getIMG(nIMGID).getWidth() * getImageScale(nIMGID)));
      }

      menuElements.add(
         new TextEconomyTitle(
            CFG.lang.get("Income"), -1, CFG.PADD * 2, tY, (tempWidth - CFG.PADD * 4) / 2, Math.max(CFG.BUTTON_H / 2, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 3)
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Income")));
               nData.add(new ME_Hover_2Type_Image_Big(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_INCOME, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               List<Integer> tempProvs = new ArrayList<>();
               int civID = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();

               for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
                  if (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(civID).getProvID(i))) {
                     tempProvs.add(CFG.core.getCiv(civID).getProvID(i));
                  }
               }

               int i = 0;

               for (int added = 0; i < tempProvs.size() && added < 5; i++) {
                  int bestID = 0;

                  for (int a = 1; a < tempProvs.size(); a++) {
                     if (CFG.gameUpdate.getProvIncomeAndExpenses_Total(tempProvs.get(bestID)) < CFG.gameUpdate.getProvIncomeAndExpenses_Total(tempProvs.get(a))
                        )
                      {
                        bestID = a;
                     }
                  }

                  nData.add(new ME_Hover_2Type_Text(i + 1 + ". " + CFG.core.getProv(tempProvs.get(bestID)).getProvName() + ": "));
                  int value = (int)CFG.gameUpdate.getProvIncomeAndExpenses_Total(tempProvs.get(bestID));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "" + CFG.getNumberWthSpaces("" + value), value > 0 ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  tempProvs.remove(bestID);
                  added++;
               }

               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      int tempValue = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).incomeTaxation;
      menuElements.add(
         new TextEconomy_Value(
            "" + tempValue, CFG.lang.get("Taxation"), CFG.PADD * 2, tY, (tempWidth - CFG.PADD * 4) / 2, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Population") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text_Big(
                     "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).countPop()), CFG.COLOR_POPULATION
                  )
               );
               nData.add(new ME_Hover_2Type_Image_Big(Images.pop, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.CIV_POPULATION, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Technology") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel() * 100.0F) / 100.0F, CFG.COLOR_HOVER_TITLE
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Happiness") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getHappiness() + "%",
                     CFG.getColorStep(
                        CFG.COLOR_HAPPINESS_MIN,
                        CFG.COLOR_HAPPINESS_MAX,
                        CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getHappiness(),
                        100,
                        1.0F
                     )
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.happiness, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               List<Integer> tempProvs = new ArrayList<>();
               int civID = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();

               for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
                  if (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(civID).getProvID(i))) {
                     tempProvs.add(CFG.core.getCiv(civID).getProvID(i));
                  }
               }

               int i = 0;

               for (int added = 0; i < tempProvs.size() && added < 5; i++) {
                  int bestID = 0;

                  for (int a = 1; a < tempProvs.size(); a++) {
                     if (CFG.gameUpdate.getProvIncomeTaxation(tempProvs.get(bestID)) < CFG.gameUpdate.getProvIncomeTaxation(tempProvs.get(a))) {
                        bestID = a;
                     }
                  }

                  nData.add(new ME_Hover_2Type_Text(i + 1 + ". " + CFG.core.getProv(tempProvs.get(bestID)).getProvName() + ": "));
                  int value = (int)CFG.gameUpdate.getProvIncomeTaxation(tempProvs.get(bestID));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "" + CFG.getNumberWthSpaces("" + value), value > 0 ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  tempProvs.remove(bestID);
                  added++;
               }

               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tempValue = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).incomeProduction;
      menuElements.add(
         new TextEconomy_Value(
            "" + tempValue, CFG.lang.get("Production"), CFG.PADD * 2, tY, (tempWidth - CFG.PADD * 4) / 2, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Economy") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text_Big(
                     "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).countEco()), CFG.COLOR_ECONOMY
                  )
               );
               nData.add(new ME_Hover_2Type_Image_Big(Images.economy, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.CIV_ECONOMY, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Technology") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel() * 100.0F) / 100.0F, CFG.COLOR_HOVER_TITLE
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AverageDevelopment") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text("" + CFG.core.countAverageDevelopmentLevel(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()), CFG.COLOR_HOVER_TITLE)
               );
               nData.add(new ME_Hover_2Type_Image(Images.development, CFG.PADD, CFG.PADD));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "["
                        + (int)(
                           CFG.core.countAverageDevelopmentLevel_Float(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                              / CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel()
                              * 100.0F
                        )
                        + "%",
                     CFG.COLOR_NEUTRAL
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
               nData.add(new ME_Hover_2Type_Text("]", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               List<Integer> tempProvs = new ArrayList<>();
               int civID = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();

               for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
                  if (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(civID).getProvID(i))) {
                     tempProvs.add(CFG.core.getCiv(civID).getProvID(i));
                  }
               }

               int i = 0;

               for (int added = 0; i < tempProvs.size() && added < 5; i++) {
                  int bestID = 0;

                  for (int a = 1; a < tempProvs.size(); a++) {
                     if (CFG.gameUpdate.getProvIncomeProduction(tempProvs.get(bestID)) < CFG.gameUpdate.getProvIncomeProduction(tempProvs.get(a))) {
                        bestID = a;
                     }
                  }

                  nData.add(new ME_Hover_2Type_Text(i + 1 + ". " + CFG.core.getProv(tempProvs.get(bestID)).getProvName() + ": "));
                  int value = (int)CFG.gameUpdate.getProvIncomeProduction(tempProvs.get(bestID));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "" + CFG.getNumberWthSpaces("" + value), value > 0 ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  tempProvs.remove(bestID);
                  added++;
               }

               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tempValue = (int)CFG.gameUpdate.getIncome_FromVassalsOfCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         + (int)CFG.gameUpdate.getIncome_Debuff_IsVassal(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         + (int)CFG.gameUpdate.getIncome_BuffWarReparations(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         + (int)CFG.gameUpdate.getIncome_DebuffWarReparations(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      menuElements.add(
         new TextEconomy_Value("" + tempValue, CFG.lang.get("Others"), CFG.PADD * 2, tY, (tempWidth - CFG.PADD * 4) / 2, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Vassals"), CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Ideology_Vassal(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();

               for (int i = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() - 1; i > 0; i--) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getPuppetOfCiv() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
                     nData.add(new ME_Hover_2Type_Flag(i));
                     nData.add(new ME_Hover_2Type_Text("" + CFG.core.getCiv(i).getCivName() + ": "));
                     nData.add(
                        new ME_Hover_2Type_Text(
                           "" + (int)CFG.gameUpdate.getIncomeVassals(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), i), CFG.COLOR_POSITIVE
                        )
                     );
                     nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                     nData.add(
                        new ME_Hover_2Type_Text(
                           " [" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getVassal_Tribute(i) + "%]", CFG.COLOR_NEUTRAL
                        )
                     );
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                  }
               }

               for (int i = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() + 1; i < CFG.core.getCivsSize(); i++) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getPuppetOfCiv() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
                     nData.add(new ME_Hover_2Type_Flag(i));
                     nData.add(new ME_Hover_2Type_Text("" + CFG.core.getCiv(i).getCivName() + ": "));
                     nData.add(
                        new ME_Hover_2Type_Text(
                           "" + (int)CFG.gameUpdate.getIncomeVassals(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), i), CFG.COLOR_POSITIVE
                        )
                     );
                     nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                     nData.add(
                        new ME_Hover_2Type_Text(
                           " [" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getVassal_Tribute(i) + "%]", CFG.COLOR_NEUTRAL
                        )
                     );
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                  }
               }

               if (nElements.size() <= 1) {
                  nElements.clear();
                  nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("NoVassals"), CFG.COLOR_HOVER_TITLE));
                  nData.add(
                     new ME_Hover_2Type_Ideology_Vassal_Big(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology(), CFG.PADD, 0)
                  );
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
               }

               if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivId()
                  != CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getPuppetOfCiv()) {
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Lord") + ": "));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getPuppetOfCiv()).getCivName(),
                        CFG.COLOR_HOVER_TITLE
                     )
                  );
                  nData.add(new ME_Hover_2Type_Flag(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getPuppetOfCiv(), CFG.PADD, CFG.PADD));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "-"
                           + (int)CFG.gameUpdate
                              .getIncomeVassals(
                                 CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getPuppetOfCiv(),
                                 CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                              ),
                        CFG.COLOR_NEGATIVE_2
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        " ["
                           + CFG.core
                              .getCiv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getPuppetOfCiv())
                              .getVassal_Tribute(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                           + "%]",
                        CFG.COLOR_NEUTRAL
                     )
                  );
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
               }

               if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsGetsSize() > 0
                  || CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsPaysSize() > 0) {
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("WarReparations"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image(Images.diploTruce, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();

                  for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsGetsSize(); i++) {
                     nData.add(new ME_Hover_2Type_Flag(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsGets(i).iFromCivID));
                     nData.add(
                        new ME_Hover_2Type_Text(
                           ""
                              + CFG.core
                                 .getCiv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsGets(i).iFromCivID)
                                 .getCivName()
                              + ": "
                        )
                     );
                     nData.add(
                        new ME_Hover_2Type_Text(
                           ""
                              + (int)CFG.gameUpdate
                                 .getWarReparations_Money(
                                    CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsGets(i).iFromCivID
                                 ),
                           CFG.COLOR_POSITIVE
                        )
                     );
                     nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, CFG.PADD));
                     nData.add(
                        new ME_Hover_2Type_Text(
                           "" + CFG.lang.get("TurnsX", CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsGets(i).iTurnsLeft),
                           CFG.COLOR_NEUTRAL
                        )
                     );
                     nData.add(new ME_Hover_2Type_Image(Images.time, CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                  }

                  for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsPaysSize(); i++) {
                     nData.add(new ME_Hover_2Type_Flag(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsPays(i).iFromCivID));
                     nData.add(
                        new ME_Hover_2Type_Text(
                           ""
                              + CFG.core
                                 .getCiv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsPays(i).iFromCivID)
                                 .getCivName()
                              + ": "
                        )
                     );
                     nData.add(
                        new ME_Hover_2Type_Text(
                           "-" + (int)CFG.gameUpdate.getWarReparations_Money(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()), CFG.COLOR_NEGATIVE_2
                        )
                     );
                     nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, CFG.PADD));
                     nData.add(
                        new ME_Hover_2Type_Text(
                           "" + CFG.lang.get("TurnsX", CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarReparationsPays(i).iTurnsLeft),
                           CFG.COLOR_NEUTRAL
                        )
                     );
                     nData.add(new ME_Hover_2Type_Image(Images.time, CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                  }
               }

               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tempValue = (int)CFG.gameUpdate.getIncome(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      tempBalance = tempValue;
      menuElements.add(
         new TextEconomy_Total(
            "" + CFG.getNumberWthSpaces("" + tempValue),
            CFG.lang.get("TotalIncome"),
            CFG.PADD * 2,
            tY,
            (tempWidth - CFG.PADD * 4) / 2,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 3
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               int tempValue = (int)CFG.gameUpdate.getIncome(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               int tempBalance = tempValue;
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Income") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + tempValue), tempValue > 0 ? CFG.COLOR_POSITIVE : CFG.COLOR_NEUTRAL));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               tempValue = (int)CFG.gameUpdate.getExpenses(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Expenses") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + tempValue), tempValue > 0 ? CFG.COLOR_NEGATIVE_2 : CFG.COLOR_NEUTRAL));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               tempBalance -= tempValue;
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Balance") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     (tempBalance > 0 ? "+" : "") + CFG.getNumberWthSpaces("" + tempBalance),
                     tempBalance > 0 ? CFG.COLOR_POSITIVE : (tempBalance < 0 ? CFG.COLOR_NEGATIVE_2 : CFG.COLOR_NEUTRAL)
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tY = CFG.PADD;
      menuElements.add(
         new TextEconomyTitle(
            CFG.lang.get("Expenses"),
            -1,
            CFG.PADD * 2 + (tempWidth - CFG.PADD * 4) / 2,
            tY,
            (tempWidth - CFG.PADD * 4) / 2,
            Math.max(CFG.BUTTON_H / 2, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 3)
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Expenses")));
               nData.add(new ME_Hover_2Type_Image_Big(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_EXPENSES, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();

               try {
                  List<Integer> tempProvs = new ArrayList<>();
                  int civID = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();

                  for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
                     if (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(civID).getProvID(i))) {
                        tempProvs.add(CFG.core.getCiv(civID).getProvID(i));
                     }
                  }

                  int i = 0;

                  for (int added = 0; i < tempProvs.size() && added < 5; i++) {
                     int bestID = 0;

                     for (int a = 1; a < tempProvs.size(); a++) {
                        if (CFG.gameUpdate.getProvinceAdministrationCost(tempProvs.get(bestID), CFG.core.getCiv(civID).getCapitalProvID())
                           < CFG.gameUpdate.getProvinceAdministrationCost(tempProvs.get(a), CFG.core.getCiv(civID).getCapitalProvID())) {
                           bestID = a;
                        }
                     }

                     nData.add(new ME_Hover_2Type_Text(i + 1 + ". " + CFG.core.getProv(tempProvs.get(bestID)).getProvName() + ": "));
                     int value = (int)CFG.gameUpdate.getProvinceAdministrationCost(tempProvs.get(bestID), CFG.core.getCiv(civID).getCapitalProvID());
                     nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + value), Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
                     nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     tempProvs.remove(bestID);
                     added++;
                  }
               } catch (Exception var9) {
               }

               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tempValue = -CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).administrationCosts
         - (int)CFG.gameUpdate.getInflationInterestCost(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         - (int)CFG.gameUpdate.getInflation(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         - CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoans_GoldTotalPerTurn()
         - CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoansFromCiv_GoldTotalPerTurn();
      menuElements.add(
         new TextEconomy_Value(
            "" + Math.abs(tempValue),
            CFG.lang.get("Administration"),
            CFG.PADD * 2 + (tempWidth - CFG.PADD * 4) / 2,
            tY,
            (tempWidth - CFG.PADD * 4) / 2,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("AdministrationCost") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text_Big("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).administrationCosts, CFG.COLOR_NEGATIVE_2)
               );
               nData.add(new ME_Hover_2Type_Image_Big(Images.topGold(), CFG.PADD, 0));
               nData.add(new ME_Hover_2Type_Image_Big(Images.administration, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Inflation") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)CFG.gameUpdate.getInflation(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
                     (int)CFG.gameUpdate.getInflation(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) > 0 ? CFG.COLOR_NEGATIVE_2 : CFG.COLOR_NEUTRAL2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, CFG.PADD));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "[" + (int)(CFG.gameUpdate.getInflationPerc(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) * 10000.0F) / 100.0F + "%]",
                     CFG.COLOR_NEUTRAL
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Interest") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)CFG.gameUpdate.getInflationInterestCost(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
                     (int)CFG.gameUpdate.getInflationInterestCost(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) > 0
                        ? CFG.COLOR_NEGATIVE_2
                        : CFG.COLOR_NEUTRAL2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();

               for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoansSize(); i++) {
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Loan") + ": "));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoan(i).iGoldPerTurn),
                        CFG.COLOR_NEGATIVE_2
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, CFG.PADD));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "[" + CFG.lang.get("TurnsX", CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoan(i).iTurnsLeft) + "]",
                        CFG.COLOR_NEUTRAL
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.diploLoan, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
               }

               for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoansFromCivSize(); i++) {
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Loan") + ": "));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoanFromCiv(i).iGoldPerTurn),
                        CFG.COLOR_NEGATIVE_2
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, CFG.PADD));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "[" + CFG.lang.get("TurnsX", CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoanFromCiv(i).iTurnsLeft) + "]",
                        CFG.COLOR_NEUTRAL
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.diploLoan, CFG.PADD, 0));
                  nData.add(
                     new ME_Hover_2Type_Flag(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoanFromCiv(i).fromCivID, CFG.PADD, CFG.PADD)
                  );
                  nData.add(
                     new ME_Hover_2Type_Text(
                        CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoanFromCiv(i).fromCivID).getCivName()
                     )
                  );
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
               }

               try {
                  nData.add(new ME_Hover_2Type_Space());
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  List<Integer> tempProvs = new ArrayList<>();
                  int civID = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();

                  for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
                     if (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(civID).getProvID(i))) {
                        tempProvs.add(CFG.core.getCiv(civID).getProvID(i));
                     }
                  }

                  int i = 0;

                  for (int added = 0; i < tempProvs.size() && added < 5; i++) {
                     int bestID = 0;

                     for (int a = 1; a < tempProvs.size(); a++) {
                        if (CFG.gameUpdate.getProvinceAdministrationCost(tempProvs.get(bestID), CFG.core.getCiv(civID).getCapitalProvID())
                           < CFG.gameUpdate.getProvinceAdministrationCost(tempProvs.get(a), CFG.core.getCiv(civID).getCapitalProvID())) {
                           bestID = a;
                        }
                     }

                     nData.add(new ME_Hover_2Type_Text(i + 1 + ". " + CFG.core.getProv(tempProvs.get(bestID)).getProvName() + ": "));
                     int value = (int)CFG.gameUpdate.getProvinceAdministrationCost(tempProvs.get(bestID), CFG.core.getCiv(civID).getCapitalProvID());
                     nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + value), Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
                     nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     tempProvs.remove(bestID);
                     added++;
                  }
               } catch (Exception var9) {
               }

               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tempValue = -((int)CFG.gameUpdate.getMilitaryUpkeep_Total(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
      menuElements.add(
         new TextEconomy_Value(
            "" + Math.abs(tempValue),
            CFG.lang.get("Military"),
            CFG.PADD * 2 + (tempWidth - CFG.PADD * 4) / 2,
            tY,
            (tempWidth - CFG.PADD * 4) / 2,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Army") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text_Big(
                     "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumberOfUnits()),
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nData.add(new ME_Hover_2Type_Image_Big(Images.diploArmy, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_ARMY_SIZE, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               int nUpkeep = (int)CFG.gameUpdate.getMilitaryUpkeep_Total(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("MilitaryUpkeep") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + nUpkeep, nUpkeep == 0 ? CFG.COLOR_NEUTRAL : CFG.COLOR_NEGATIVE_2));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_MILITARY_SPENDING, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)((float)nUpkeep / CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumberOfUnits() * 100.0F) / 100.0F,
                     CFG.COLOR_GOLD
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("PerUnit")));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Flag(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("WarWeariness") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getWarWeariness() * 10000.0F) / 100.0F + "%",
                     CFG.COLOR_NEUTRAL2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.diploWeariness, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("BudgetSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + CFG.gameUpdate
                           .getMilitarySpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           )
                        + "%",
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tempValue = -(
            (int)CFG.gameUpdate
               .getInvestments_Total(
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
               )
         )
         - (int)CFG.gameUpdate
            .getGoodsSpending(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget);
      menuElements.add(
         new TextEconomy_Value(
            "" + Math.abs(tempValue),
            CFG.lang.get("Spendings"),
            CFG.PADD * 2 + (tempWidth - CFG.PADD * 4) / 2,
            tY,
            (tempWidth - CFG.PADD * 4) / 2,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Goods") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + (int)CFG.gameUpdate
                           .getGoodsSpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           ),
                     (int)CFG.gameUpdate
                              .getGoodsSpending(
                                 CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                              )
                           > 0
                        ? CFG.COLOR_NEGATIVE_2
                        : CFG.COLOR_NEUTRAL2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Research") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + (int)CFG.gameUpdate
                           .getResearchSpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           ),
                     (int)CFG.gameUpdate
                              .getResearchSpending(
                                 CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                              )
                           > 0
                        ? CFG.COLOR_NEGATIVE_2
                        : CFG.COLOR_NEUTRAL2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Investments") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + (int)CFG.gameUpdate
                           .getInvestmentsSpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           ),
                     (int)CFG.gameUpdate
                              .getInvestmentsSpending(
                                 CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                              )
                           > 0
                        ? CFG.COLOR_NEGATIVE_2
                        : CFG.COLOR_NEUTRAL2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tempValue = -((int)CFG.gameUpdate.getExpenses(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
      tempBalance += tempValue;
      menuElements.add(
         new TextEconomy_Total(
            "" + CFG.getNumberWthSpaces("" + Math.abs(tempValue)),
            CFG.lang.get("TotalExpenses"),
            CFG.PADD * 2 + (tempWidth - CFG.PADD * 4) / 2,
            tY,
            (tempWidth - CFG.PADD * 4) / 2,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 3
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               int tempValue = (int)CFG.gameUpdate.getIncome(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               int tempBalance = tempValue;
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Income") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + tempValue), tempValue > 0 ? CFG.COLOR_POSITIVE : CFG.COLOR_NEUTRAL));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               tempValue = (int)CFG.gameUpdate.getExpenses(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Expenses") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + tempValue), tempValue > 0 ? CFG.COLOR_NEGATIVE_2 : CFG.COLOR_NEUTRAL));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               tempBalance -= tempValue;
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Balance") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     (tempBalance > 0 ? "+" : "") + CFG.getNumberWthSpaces("" + tempBalance),
                     tempBalance > 0 ? CFG.COLOR_POSITIVE : (tempBalance < 0 ? CFG.COLOR_NEGATIVE_2 : CFG.COLOR_NEUTRAL)
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      int balanceY = tY;
      int balanceH = CFG.TEXT_HEIGHT_DEFAULT * 2 + CFG.PADD * 5;
      tempValue = tempBalance;
      menuElements.add(
         new TextEconomy_Balance_Graph(
            "" + CFG.getNumberWthSpaces("" + tempValue),
            CFG.lang.get("Balance") + ": ",
            CFG.PADD * 2 + (tempWidth - CFG.PADD * 4) / 2,
            tY,
            (tempWidth - CFG.PADD * 4) / 2,
            balanceH,
            Graph2.GraphType.PLAYER_BALANCE
         ) {
            @Override
            public int getSFXElem() {
               return SFXManager.SFX_GOLD;
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               int tempValue = (int)CFG.gameUpdate.getIncome(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               int tempBalance = tempValue;
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Income") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + tempValue), tempValue > 0 ? CFG.COLOR_POSITIVE : CFG.COLOR_NEUTRAL));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_INCOME, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               tempValue = (int)CFG.gameUpdate.getExpenses(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Expenses") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + tempValue), tempValue > 0 ? CFG.COLOR_NEGATIVE_2 : CFG.COLOR_NEUTRAL));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               tempBalance -= tempValue;
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Balance") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text_Big(
                     (tempBalance > 0 ? "+" : "") + CFG.getNumberWthSpaces("" + tempBalance),
                     tempBalance > 0 ? CFG.COLOR_POSITIVE : (tempBalance < 0 ? CFG.COLOR_NEGATIVE_2 : CFG.COLOR_NEUTRAL)
                  )
               );
               nData.add(new ME_Hover_2Type_Image_Big(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_BALANCE, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tempValue);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();

      for (int i = 0; i < menuElements.size(); i++) {
         menuElements.get(i).setCurr(i % 2);
      }

      tY += CFG.PADD * 2;
      int taxesPosY = tY;
      int taxesH = CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2 + CFG.PADD * 5;
      int taxesGraphW = Math.max(CFG.BUTTON_W + CFG.BUTTON_W / 2, (int)((tempWidth - CFG.PADD * 4) * 0.125F)) - CFG.PADD;
      int taxesGraphX = CFG.PADD * 2 + (tempWidth - CFG.PADD * 4 - taxesGraphW);
      float tFValue = CFG.gameUpdate.getHappinessChange_ByTaxation(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      menuElements.add(
         new Slider_InGame_Taxes(
            "" + (tFValue > 0.0F ? "+" : "") + tFValue,
            CFG.lang.get("Taxes"),
            CFG.PADD * 2,
            tY,
            tempWidth - CFG.PADD * 4 - taxesGraphW,
            taxesH,
            0,
            100,
            (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTaxationLvl() * 100.0F)
         ) {
            @Override
            public String getDrawText() {
               return this.getCurr() + "%";
            }

            @Override
            public Color getColorLEFT() {
               return CFG.getColorStep(
                  new Color(0.023529412F, 0.3254902F, 0.40392157F, 0.65F),
                  new Color(CFG.COLOR_NEGATIVE_2.r, CFG.COLOR_NEGATIVE_2.g, CFG.COLOR_NEGATIVE_2.b, 0.65F),
                  this.getCurr(),
                  100,
                  0.65F
               );
            }

            @Override
            public int getSFXElem() {
               return SFXManager.SFX_GOLD;
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax(tFValue >= 0.0F ? 0 : (tFValue <= -0.8F ? 2 : 1));
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      String bTextLeft = "";

      try {
         bTextLeft = CFG.lang
            .get(GameValues.gvAdministrationPolicy.POLICY_NAME[CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.policyID]);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      menuElements.add(
         new TextBudgetTitle_TextLeft(
            CFG.lang.get("BudgetSpendings"), -1, 2 + CFG.PADD, tY, tempWidth - 4 - CFG.PADD * 2, CFG.BUTTON_H / 2 + CFG.PADD, bTextLeft, Images.gov
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Budget") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text_Big(
                     "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget),
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget > 0
                        ? CFG.COLOR_POSITIVE
                        : (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget == 0 ? CFG.COLOR_NEUTRAL2 : CFG.COLOR_NEGATIVE_2)
                  )
               );
               nData.add(new ME_Hover_2Type_Image_Big(Images.topGold(), CFG.PADD, 0));
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Budget") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.lang.get("TotalIncome") + " ", CFG.COLOR_POSITIVE));
               nData.add(new ME_Hover_2Type_Text("- " + CFG.lang.get("AdministrationCost"), CFG.COLOR_NEGATIVE_2));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("MilitarySpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + CFG.gameUpdate
                           .getMilitarySpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           )
                        + "%",
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.diploArmy, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("GoodsSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingGoodsB() * 100.0F) + "%", CFG.COLOR_HOVER_TITLE
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.goods, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("ResearchSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingResearchB() * 100.0F) + "%",
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.research, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("InvestmentsSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingInvestmentsB() * 100.0F) + "%",
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.development, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_TEXT_GRAY_NS_HOVER
                  : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS : Color.WHITE) : new Color(0.78F, 0.78F, 0.78F, 0.7F));
            }

            @Override
            public void actionElemPPM() {
               CFG.menus.rebuildInGame_AdministrationPolicy();
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      menuElements.add(
         new Slider_InGame_Goods(
            CFG.lang.get("Goods"),
            CFG.PADD * 2,
            tY,
            tempWidth - CFG.PADD * 4,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2 + CFG.PADD * 5,
            0,
            100,
            (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingGoodsB() * 100.0F)
         ) {
            @Override
            public String getDrawText() {
               return this.getCurr() + "%";
            }

            @Override
            public Color getColorLEFT() {
               return this.getCurr()
                     < (int)(
                        CFG.ideologiesMgr
                              .getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology())
                              .getMin_Goods(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                           * 100.0F
                     )
                  ? CFG.getColorStep(
                     new Color(0.54901963F, 0.078431375F, 0.078431375F, 0.65F),
                     new Color(0.7058824F, 0.078431375F, 0.078431375F, 0.65F),
                     (int)(
                           CFG.ideologiesMgr
                                 .getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology())
                                 .getMin_Goods(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                              * 100.0F
                        )
                        - this.getCurr(),
                     (int)(
                        CFG.ideologiesMgr
                              .getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology())
                              .getMin_Goods(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                           * 100.0F
                     ),
                     0.65F
                  )
                  : CFG.getColorStep(
                     new Color(0.019607844F, 0.39215687F, 0.1764706F, 0.65F),
                     new Color(0.039215688F, 0.5686275F, 0.29411766F, 0.65F),
                     this.getCurr(),
                     100,
                     0.65F
                  );
            }

            @Override
            public Color getColor(boolean isActive) {
               return this.getCurr()
                     >= (int)(
                        CFG.ideologiesMgr
                              .getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology())
                              .getMin_Goods(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                           * 100.0F
                     )
                  ? super.getColor(isActive)
                  : CFG.COLOR_NEGATIVE_2;
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      menuElements.add(
         new TextInvestemnts_SliderDescGoods(
            CFG.lang.get("AverageGrowthRate") + ": " + CFG.core.countAvarageGrowthRate(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) + "%",
            CFG.lang.get("Population") + ": ",
            CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).countPop()),
            CFG.PADD * 2,
            tY,
            tempWidth - CFG.PADD * 4,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("hGoods"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nData.add(new ME_Hover_2Type_Image_Big(Images.pop, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("hGoods2")));
               nData.add(new ME_Hover_2Type_Image(Images.popGrowth, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(
                  new ME_Hover_2Type_Text(
                     CFG.lang
                        .get(
                           "hGoods3",
                           ""
                              + (int)(
                                 CFG.ideologiesMgr
                                       .getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology())
                                       .getMin_Goods(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                    * 100.0F
                              )
                        )
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("hGoods4")));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("BudgetSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingGoodsB() * 100.0F) + "%", CFG.COLOR_HOVER_TITLE
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Spendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + CFG.getNumberWthSpaces(
                           ""
                              + (int)CFG.gameUpdate
                                 .getGoodsSpending(
                                    CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                                    CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                                 )
                        ),
                     CFG.COLOR_NEGATIVE_2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).countPop()), CFG.COLOR_POPULATION
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               int popGrowth = NewTurn.getUpdateGameData_PopulationGrowth_WithoutRandom(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               String nPopGrowth = (popGrowth < 0 ? "-" : (popGrowth > 0 ? "+" : "")) + CFG.getNumberWthSpaces("" + Math.abs(popGrowth));
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("EstimatedPopulationGrowth") + ": "));
               nData.add(new ME_Hover_2Type_Text(nPopGrowth, popGrowth > 0 ? CFG.COLOR_POPULATION : (popGrowth < 0 ? CFG.COLOR_NEGATIVE_1 : CFG.COLOR_NEUTRAL)));
               nData.add(new ME_Hover_2Type_Image(Images.popGrowth, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      menuElements.add(
         new Slider_InGame_Research(
            CFG.lang.get("Research"),
            CFG.PADD * 2,
            tY,
            tempWidth - CFG.PADD * 4,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2 + CFG.PADD * 5,
            0,
            100,
            (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingResearchB() * 100.0F),
            CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold() >= GameValues.gvTechnology.MIN_MONEY_REQUIRED_TO_ENABLE_RESEARCH
         ) {
            @Override
            public String getDrawText() {
               return this.getCurr() + "%";
            }

            @Override
            public Color getColorLEFT() {
               return CFG.getColorStep(
                  new Color(0.07058824F, 0.18431373F, 0.3882353F, 0.65F), new Color(0.105882354F, 0.27450982F, 0.57254905F, 0.65F), this.getCurr(), 100, 0.65F
               );
            }

            @Override
            public int getSFXElem() {
               return SFXManager.SFX_TECHNOLOGY;
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      menuElements.add(
         new TextEconomy_SliderDesc_Research(
            CFG.lang.get("Progress") + ": ",
            "" + CFG.getNumberWthSpaces("" + (int)CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getResearchProgressT()),
            " / " + CFG.getNumberWthSpaces("" + TechManager.getResearchNextLevel(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) + " ",
            "["
               + CFG.getPercentage_Max100(
                  (int)CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getResearchProgressT(),
                  TechManager.getResearchNextLevel(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
                  4
               )
               + "%]",
            (!Menu_InGame_Civ.getUseMenu_UI2() ? CFG.lang.get("TechnologyLevel") + ": " : "")
               + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel() * 100.0F) / 100.0F,
            CFG.PADD * 2,
            tY,
            tempWidth - CFG.PADD * 4,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Tech1"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nData.add(new ME_Hover_2Type_Image_Big(Images.technology, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Tech2")));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("TechnologyLevel") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel() * 100.0F) / 100.0F, CFG.COLOR_HOVER_TITLE
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Max") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + GameValues.gvTechnology.MAX_TECHNOLOGY_LEVEL, CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("ResearchProgress") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + CFG.getNumberWthSpaces("" + (int)CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getResearchProgressT())
                        + " / "
                        + CFG.getNumberWthSpaces("" + TechManager.getResearchNextLevel(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())),
                     CFG.COLOR_NEUTRAL2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.research, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("BudgetSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingResearchB() * 100.0F) + "%",
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Spendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + CFG.getNumberWthSpaces(
                           ""
                              + (int)CFG.gameUpdate
                                 .getResearchSpending(
                                    CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                                    CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                                 )
                        ),
                     CFG.COLOR_NEGATIVE_2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public int getSFXElem() {
               return SFXManager.SFX_TECHNOLOGY;
            }
         }
      );
      menuElements.get(menuElements.size() - 1)
         .setMin(
            (int)(
               CFG.gameUpdate
                     .getResearchSpending(
                        CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                     )
                  * (1.0F + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getModifier_Research())
            )
         );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      menuElements.add(
         new Slider_InGame_Investments(
            CFG.lang.get("Investments"),
            CFG.PADD * 2,
            tY,
            tempWidth - CFG.PADD * 4,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2 + CFG.PADD * 5,
            0,
            100,
            (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingInvestmentsB() * 100.0F)
         ) {
            @Override
            public String getDrawText() {
               return this.getCurr() + "%";
            }

            @Override
            public Color getColorLEFT() {
               return this.getCurr()
                     < (int)(
                        CFG.ideologiesMgr
                              .getInvestments(
                                 CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology(),
                                 CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                              )
                           * 100.0F
                     )
                  ? CFG.getColorStep(
                     new Color(0.54901963F, 0.078431375F, 0.078431375F, 0.65F),
                     new Color(0.7058824F, 0.078431375F, 0.078431375F, 0.65F),
                     (int)(
                           CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology()).MIN_INVESTMENTS
                              * 100.0F
                        )
                        - this.getCurr(),
                     (int)(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology()).MIN_INVESTMENTS
                           * 100.0F
                     ),
                     0.65F
                  )
                  : CFG.getColorStep(
                     new Color(0.105882354F, 0.16078432F, 0.2901961F, 0.65F),
                     new Color(0.20392157F, 0.2784314F, 0.45490196F, 0.65F),
                     this.getCurr(),
                     100,
                     0.65F
                  );
            }

            @Override
            public Color getColor(boolean isActive) {
               return this.getCurr()
                     >= (int)(
                        CFG.ideologiesMgr
                              .getInvestments(
                                 CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology(),
                                 CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                              )
                           * 100.0F
                     )
                  ? super.getColor(isActive)
                  : CFG.COLOR_NEGATIVE_2;
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      menuElements.add(
         new TextInvestemnts_SliderDesc(
            CFG.lang.get("AverageDevelopment")
               + ": "
               + CFG.core.countAverageDevelopmentLevel(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
               + " ["
               + (int)(
                  CFG.core.countAverageDevelopmentLevel_Float(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                     / CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel()
                     * 100.0F
               )
               + "%]",
            CFG.lang.get("Economy") + ": ",
            CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).countEco()),
            CFG.PADD * 2,
            tY,
            tempWidth - CFG.PADD * 4,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("BuildYourEconomicPowerBySpendingGoldOnInvestments"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nData.add(new ME_Hover_2Type_Image_Big(Images.development, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("DevelopmentLevelAndEconomyWillBeIncreased")));
               nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AverageDevelopment") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text("" + CFG.core.countAverageDevelopmentLevel(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()), CFG.COLOR_HOVER_TITLE)
               );
               nData.add(new ME_Hover_2Type_Image(Images.development, CFG.PADD, 0));
               nData.add(
                  new ME_Hover_2Type_Text(
                     " ["
                        + (int)(
                           CFG.core.countAverageDevelopmentLevel_Float(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                              / CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel()
                              * 100.0F
                        )
                        + "%",
                     CFG.COLOR_NEUTRAL
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.technology, 0, 0));
               nData.add(new ME_Hover_2Type_Text("]", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Tech4"), CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Tech5"), CFG.COLOR_NEUTRAL));
               nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("BudgetSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + (int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingInvestmentsB() * 100.0F) + "%",
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Spendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + CFG.getNumberWthSpaces(
                           ""
                              + (int)CFG.gameUpdate
                                 .getInvestmentsSpending(
                                    CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                                    CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                                 )
                        ),
                     CFG.COLOR_NEGATIVE_2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      int militaryH = CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2 + CFG.PADD * 5;
      int militaryY = tY;
      menuElements.add(
         new Slider_InGame_Military(
            CFG.lang.get("Military"),
            CFG.PADD * 2,
            tY,
            tempWidth - CFG.PADD * 4 - taxesGraphW,
            militaryH,
            0,
            100,
            CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget < 0
                  && CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumberOfUnits() > 0
               ? 100
               : CFG.gameUpdate
                  .getMilitarySpending(
                     CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                  )
         ) {
            @Override
            public String getDrawText() {
               return this.getCurr() + "%";
            }

            @Override
            public Color getColorLEFT() {
               return new Color(0.39215687F, 0.078431375F, 0.078431375F, 0.65F);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Army") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text_Big("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumberOfUnits(), CFG.COLOR_HOVER_TITLE)
               );
               nData.add(new ME_Hover_2Type_Image_Big(Images.diploArmy, CFG.PADD, 0));
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_ARMY_SIZE, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("BudgetSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + CFG.gameUpdate
                           .getMilitarySpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           )
                        + "%",
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("MilitaryUpkeep") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + CFG.getNumberWthSpaces("" + (int)CFG.gameUpdate.getMilitaryUpkeep_Total(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())),
                     CFG.COLOR_NEGATIVE_2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               float upkeepPerUnit = 0.0F;
               if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumberOfUnits() > 0) {
                  upkeepPerUnit = CFG.gameUpdate.getMilitaryUpkeep_Total(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                     / CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumberOfUnits();
               }

               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("UpkeepPerUnit") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.getPrecision2(upkeepPerUnit, 100), CFG.COLOR_NEGATIVE_2));
               nData.add(new ME_Hover_2Type_Image(Images.diploArmy, CFG.PADD, 0));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_MILITARY_SPENDING, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setClickable(false);
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      int lastElementID_PosY = menuElements.size() - 1;
      menuElements.add(
         new TextEconomy_Balance_Graph(
            "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold()),
            CFG.lang.get("Treasury") + ": ",
            CFG.PADD * 2,
            balanceY,
            (tempWidth - CFG.PADD * 4) / 2,
            balanceH,
            Graph2.GraphType.PLAYER_TREASURY
         ) {
            @Override
            public int getSFXElem() {
               return SFXManager.SFX_GOLD;
            }

            @Override
            public void setMax(int iMax) {
               this.textColor = iMax == 0 ? CFG.COLOR_NEUTRAL2 : (iMax > 0 ? CFG.COLOR_GOLD : CFG.COLOR_NEGATIVE_2);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               long tempValue = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Treasury") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big("" + CFG.getNumberWthSpaces("" + tempValue), tempValue > 0L ? CFG.COLOR_GOLD : CFG.COLOR_NEUTRAL));
               nData.add(new ME_Hover_2Type_Image_Big(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_TREASURY, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setMax((int)CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold());
      menuElements.add(
         new Graph2(
            "A",
            "B",
            taxesGraphX + CFG.PADD * 2,
            taxesPosY + CFG.PADD,
            taxesGraphW - CFG.PADD,
            taxesH - CFG.PADD * 2,
            true,
            1,
            Graph2.GraphType.PLAYER_HAPPINESS,
            false,
            CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
            true
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               int tempValue = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getHappiness();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Happiness") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text_Big("" + tempValue + "%", CFG.getColorStep(CFG.COLOR_HAPPINESS_MIN, CFG.COLOR_HAPPINESS_MAX, tempValue, 100, 1.0F))
               );
               nData.add(new ME_Hover_2Type_Image_Big(CFG.getHappinessImage(tempValue), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_HAPPINESS, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
               super.drawE(oSB, iTranslateX, iTranslateY, isActive, scrollableY);

               try {
                  int imgID = CFG.getHappinessImage(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getHappiness());
                  oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.05F));
                  IMGManager.getIMG(imgID)
                     .draw(
                        oSB,
                        this.getPosXE() + this.getWidthE() - CFG.PADD - IMGManager.getIMG(imgID).getWidth() + iTranslateX,
                        this.getPosY() + this.getHeightE() - CFG.PADD - IMGManager.getIMG(imgID).getHeight() + iTranslateY
                     );
               } catch (Exception var7) {
               }

               oSB.setColor(Color.WHITE);
            }
         }
      );
      menuElements.add(
         new Graph2(
            "A",
            "B",
            taxesGraphX + CFG.PADD * 2,
            militaryY + CFG.PADD,
            taxesGraphW - CFG.PADD,
            militaryH - CFG.PADD * 2,
            true,
            1,
            Graph2.GraphType.PLAYER_MILITARY_SPENDING,
            false,
            CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
            true
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
               nData.add(
                  new ME_Hover_2Type_Text_Big(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES)
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Army") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumberOfUnits(), CFG.COLOR_HOVER_TITLE)
               );
               nData.add(new ME_Hover_2Type_Image(Images.diploArmy, CFG.PADD, 0));
               nData.add(new ME_Hover_2Type_Flag(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_ARMY_SIZE, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("BudgetSpendings") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     ""
                        + CFG.gameUpdate
                           .getMilitarySpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           )
                        + "%",
                     CFG.COLOR_HOVER_TITLE
                  )
               );
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("MilitaryUpkeep") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + CFG.getNumberWthSpaces("" + (int)CFG.gameUpdate.getMilitaryUpkeep_Total(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())),
                     CFG.COLOR_NEGATIVE_2
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Graph(Graph2.GraphType.PLAYER_MILITARY_SPENDING, CFG.PLAYER_TURN_ID));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
               super.drawE(oSB, iTranslateX, iTranslateY, isActive, scrollableY);

               try {
                  int imgID = Images.diploArmy;
                  oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.05F));
                  IMGManager.getIMG(imgID)
                     .draw(
                        oSB,
                        this.getPosXE() + this.getWidthE() - CFG.PADD - IMGManager.getIMG(imgID).getWidth() + iTranslateX,
                        this.getPosY() + this.getHeightE() - CFG.PADD - IMGManager.getIMG(imgID).getHeight() + iTranslateY
                     );
               } catch (Exception var7) {
               }

               oSB.setColor(Color.WHITE);
            }
         }
      );
      Menu_InGame_FA_GraphMain.lTime = System.currentTimeMillis();
      menuElements.add(
         new Button_Transparent(
            0, 0, tempWidth, menuElements.get(lastElementID_PosY).getPosY() + menuElements.get(lastElementID_PosY).getHeightE() + CFG.PADD, true
         )
      );
      this.initMenu(
         new TitleM_TextSmall(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivName(), CFG.BUTTON_H * 3 / 4, true, false) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.dialog_title)
                  .draw2O(
                     oSB,
                     nPosX - 2 - Core.PADDING + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.dialog_title).getHeight() - Core.PADDING,
                     nWidth + Core.PADDING * 2 + 4 - IMGManager.getIMG(Images.dialog_title).getWidth(),
                     this.getHeightT() + Core.PADDING
                  );
               IMGManager.getIMG(Images.dialog_title)
                  .draw2O(
                     oSB,
                     nPosX + nWidth + Core.PADDING + 2 - IMGManager.getIMG(Images.dialog_title).getWidth() + iTranslateX,
                     nPosY - this.getHeightT() - Core.PADDING - IMGManager.getIMG(Images.dialog_title).getHeight(),
                     IMGManager.getIMG(Images.dialog_title).getWidth(),
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(
                  new Color(
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getR() / 255.0F,
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getG() / 255.0F,
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getB() / 255.0F,
                     0.165F
                  )
               );
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() + 2 - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     nWidth,
                     this.getHeightT() - 2,
                     false,
                     true
                  );
               oSB.setColor(
                  new Color(
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getR() / 255.0F,
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getG() / 255.0F,
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getB() / 255.0F,
                     0.375F
                  )
               );
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() * 2 / 3 - IMGManager.getIMG(Images.gradient).getHeight(),
                     nWidth,
                     this.getHeightT() * 2 / 3,
                     false,
                     true
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(oSB, nPosX + iTranslateX, nPosY - CFG.PADD - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, CFG.PADD, false, true);
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1);
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
               IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX + iTranslateX, nPosY - 2 - IMGManager.getIMG(Images.line32Off1).getHeight(), nWidth, 1);
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F));
               IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), nWidth, 1);
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.45F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(oSB, nPosX + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, 1);
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + nWidth - nWidth / 2 + iTranslateX,
                     nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     nWidth / 2,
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
               Core.drawFlagRect(
                  oSB,
                  nPosX + CFG.PADD * 2 + iTranslateX,
                  nPosY - this.getHeightT() + this.getHeightT() / 2 + 1 - IMGManager.getIMG(Images.flagRect2).getHeight() / 2,
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
               );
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
         Math.min(
            menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + 1,
            CFG.GAMEHEIGHT - (IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD + CFG.BUTTON_H * 3 / 5) - CFG.PADD * 2
         ),
         menuElements,
         false,
         true
      );
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            this.getPosX() - 2 - Core.PADDING + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
            this.getWidthM() + 4 - IMGManager.getIMG(Images.gameTopEdge).getWidth() + Core.PADDING * 2,
            this.getHeightM() + CFG.PADD + Core.PADDING,
            false,
            true
         );
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            this.getPosX() + Core.PADDING - 2 + this.getWidthM() + 4 - IMGManager.getIMG(Images.gameTopEdge).getWidth() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
            IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            this.getHeightM() + CFG.PADD + Core.PADDING,
            true,
            true
         );
      oSB.setColor(new Color(0.025F, 0.025F, 0.025F, 0.25F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
            this.getWidthM(),
            this.getHeightM() + CFG.PADD - 2,
            true,
            false
         );
      oSB.setColor(new Color(0.025F, 0.025F, 0.025F, 0.75F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosX() + 2 + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthM() - 2,
            CFG.BUTTON_H / 4
         );
      oSB.setColor(Color.WHITE);
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   private final void updateIncomeAndExpenses() {
      int tempBalance = 0;
      int tempValue = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).incomeTaxation;
      this.getMenuElem(1).setTextE("" + tempValue);
      this.getMenuElem(1).setMax(tempValue);
      tempValue = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).incomeProduction;
      this.getMenuElem(2).setTextE("" + tempValue);
      this.getMenuElem(2).setMax(tempValue);
      tempValue = (int)CFG.gameUpdate.getIncome_FromVassalsOfCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         + (int)CFG.gameUpdate.getIncome_Debuff_IsVassal(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         + (int)CFG.gameUpdate.getIncome_DebuffWarReparations(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         + (int)CFG.gameUpdate.getIncome_BuffWarReparations(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      this.getMenuElem(3).setTextE("" + tempValue);
      this.getMenuElem(3).setMax(tempValue);
      tempValue = (int)CFG.gameUpdate.getIncome(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      tempBalance = tempValue;
      this.getMenuElem(4).setTextE("" + CFG.getNumberWthSpaces("" + Math.abs(tempValue)));
      this.getMenuElem(4).setMax(tempValue);
      tempValue = -CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).administrationCosts
         - (int)CFG.gameUpdate.getInflationInterestCost(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         - (int)CFG.gameUpdate.getInflation(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
         - CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoans_GoldTotalPerTurn()
         - CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getLoansFromCiv_GoldTotalPerTurn();
      this.getMenuElem(6).setTextE("" + Math.abs(tempValue));
      this.getMenuElem(6).setMax(tempValue);
      tempValue = -(
            (int)CFG.gameUpdate
               .getInvestments_Total(
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
               )
         )
         - (int)CFG.gameUpdate
            .getGoodsSpending(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget);
      this.getMenuElem(8).setTextE("" + Math.abs(tempValue));
      this.getMenuElem(8).setMax(tempValue);
      tempValue = -((int)CFG.gameUpdate.getExpenses(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
      tempBalance += tempValue;
      this.getMenuElem(9).setTextE("" + CFG.getNumberWthSpaces("" + Math.abs(tempValue)));
      this.getMenuElem(9).setMax(tempValue);
      this.getMenuElem(10).setTextE("" + CFG.getNumberWthSpaces("" + tempBalance));
      this.getMenuElem(10).setMax(tempBalance);
      float tFValue = CFG.gameUpdate.getHappinessChange_ByTaxation(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      if (tFValue < 0.001 && tFValue > -0.001) {
         tFValue = 0.0F;
      }

      this.getMenuElem(11).setTextE("" + (tFValue > 0.0F ? "+" : "") + tFValue);
      this.getMenuElem(11).setMax(tFValue >= 0.0F ? 0 : (tFValue <= -0.8F ? 2 : 1));
      this.getMenuElem(19)
         .setCurr(
            CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget < 0
                  && CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumberOfUnits() > 0
               ? 100
               : CFG.gameUpdate
                  .getMilitarySpending(
                     CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                  )
         );
      this.getMenuElem(13).setCurr((int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingGoodsB() * 100.0F));
      this.getMenuElem(15).setCurr((int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingResearchB() * 100.0F));
      this.getMenuElem(16)
         .setMin(
            (int)(
               CFG.gameUpdate
                     .getResearchSpending(
                        CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                     )
                  * (1.0F + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getModifier_Research())
            )
         );
      this.getMenuElem(17).setCurr((int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingInvestmentsB() * 100.0F));
      Menu_InGame_2.updateOverBudget();
   }

   @Override
   public void onHovered() {
      CFG.menus.setOrderOfMenu_InGame_FlagAction();
   }

   @Override
   public void actionEL(int iID) {
      switch (iID) {
         case 0:
         case 1:
         case 2:
         case 4:
         case 5:
         case 7:
         case 8:
         case 9:
         case 10:
         case 14:
         case 16:
         default:
            break;
         case 3:
            if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.vassals.size() > 0) {
               CFG.menus.rebuildInGame_Tribute();
               CFG.toastM.addM(CFG.lang.get("Vassals"), CFG.COLOR_HOVER_TITLE);
            }
            break;
         case 6:
            CFG.toastM.addM(CFG.lang.get("hAdministrationCost"), CFG.COLOR_HOVER_TITLE);
            CFG.toastM.setTimeInView(4500);
            break;
         case 11:
            CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).setTaxationLvl(this.getMenuElem(iID).getCurr() / 100.0F);
            CFG.gameUpdate.getBalance_UpdateBudgetPrepare(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
            CFG.gameUpdate
               .updateSpendingOfCivID(
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
               );
            this.updateIncomeAndExpenses();
            if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_INCOME_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
               CFG.menus.setVisible_InGame_ViewIncome(true);
            }
            break;
         case 12:
            if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nationalBankBuilt) {
               CFG.menus.rebuildInGame_NationalBank(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
            } else {
               CFG.menus.rebuildInGame_BuildBank();
            }

            CFG.toastM
               .addM(
                  CFG.lang.get("Budget") + ": " + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget),
                  CFG.COLOR_HOVER_TITLE
               );
            CFG.toastM.setTimeInView(4500);
            break;
         case 13:
            if (this.getMenuElem(13).getCurr() + this.getMenuElem(15).getCurr() + this.getMenuElem(17).getCurr() + this.getMenuElem(19).getCurr()
               > GameValues.gvAiBudget.BUDGET_MAX) {
               if (this.getMenuElem(15).getCurr() + this.getMenuElem(17).getCurr() > 0) {
                  CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).setSpendingGoodsB(this.getMenuElem(13).getCurr() / 100.0F);
                  CFG.gameUpdate
                     .updateSpendingOfCivID(
                        CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                     );
                  this.getMenuElem(13).setCurr((int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingGoodsB() * 100.0F));
                  this.getMenuElem(15).setCurr((int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingResearchB() * 100.0F));
                  this.getMenuElem(17).setCurr((int)(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getSpendingInvestmentsB() * 100.0F));
                  if (this.getMenuElem(13).getCurr() + this.getMenuElem(15).getCurr() + this.getMenuElem(17).getCurr() + this.getMenuElem(19).getCurr()
                     > GameValues.gvAiBudget.BUDGET_MAX) {
                     this.getMenuElem(13)
                        .setCurr(
                           GameValues.gvAiBudget.BUDGET_MAX - this.getMenuElem(19).getCurr() - this.getMenuElem(15).getCurr() - this.getMenuElem(17).getCurr()
                        );
                  }
               } else {
                  this.getMenuElem(13)
                     .setCurr(
                        GameValues.gvAiBudget.BUDGET_MAX - this.getMenuElem(19).getCurr() - this.getMenuElem(15).getCurr() - this.getMenuElem(17).getCurr()
                     );
               }
            }

            this.updateResearchAndInvestments();
            this.getMenuElem(13).setCurr(this.getMenuElem(13).getCurr());
            this.getMenuElem(17).setCurr(this.getMenuElem(17).getCurr());
            this.getMenuElem(16)
               .setMin(
                  (int)(
                     CFG.gameUpdate
                           .getResearchSpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           )
                        * (1.0F + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getModifier_Research())
                  )
               );
            break;
         case 15:
            if (this.getMenuElem(15).getCurr() + this.getMenuElem(19).getCurr() + this.getMenuElem(13).getCurr() > GameValues.gvAiBudget.BUDGET_MAX) {
               this.getMenuElem(15).setCurr(GameValues.gvAiBudget.BUDGET_MAX - this.getMenuElem(19).getCurr() - this.getMenuElem(13).getCurr());
            }

            if (this.getMenuElem(15).getCurr() + this.getMenuElem(17).getCurr() + this.getMenuElem(19).getCurr() + this.getMenuElem(13).getCurr()
               > GameValues.gvAiBudget.BUDGET_MAX) {
               this.getMenuElem(17)
                  .setCurr(GameValues.gvAiBudget.BUDGET_MAX - this.getMenuElem(15).getCurr() - this.getMenuElem(19).getCurr() - this.getMenuElem(13).getCurr());
            }

            this.updateResearchAndInvestments();
            this.getMenuElem(17).setCurr(this.getMenuElem(17).getCurr());
            this.getMenuElem(16)
               .setMin(
                  (int)(
                     CFG.gameUpdate
                           .getResearchSpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           )
                        * (1.0F + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getModifier_Research())
                  )
               );
            break;
         case 17:
            if (this.getMenuElem(17).getCurr() + this.getMenuElem(19).getCurr() + this.getMenuElem(13).getCurr() > GameValues.gvAiBudget.BUDGET_MAX) {
               this.getMenuElem(17).setCurr(GameValues.gvAiBudget.BUDGET_MAX - this.getMenuElem(19).getCurr() - this.getMenuElem(13).getCurr());
            }

            if (this.getMenuElem(15).getCurr() + this.getMenuElem(17).getCurr() + this.getMenuElem(19).getCurr() + this.getMenuElem(13).getCurr()
               > GameValues.gvAiBudget.BUDGET_MAX) {
               this.getMenuElem(15)
                  .setCurr(GameValues.gvAiBudget.BUDGET_MAX - this.getMenuElem(17).getCurr() - this.getMenuElem(19).getCurr() - this.getMenuElem(13).getCurr());
            }

            this.updateResearchAndInvestments();
            this.getMenuElem(17).setCurr(this.getMenuElem(17).getCurr());
            this.getMenuElem(16)
               .setMin(
                  (int)(
                     CFG.gameUpdate
                           .getResearchSpending(
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget
                           )
                        * (1.0F + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getModifier_Research())
                  )
               );
      }
   }

   private final void updateResearchAndInvestments() {
      if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).iBudget <= 0) {
         this.getMenuElem(13).setCurr(0);
         this.getMenuElem(15).setCurr(0);
         this.getMenuElem(16).setMin(0);
         this.getMenuElem(17).setCurr(0);
      }

      CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).setSpendingGoodsB(this.getMenuElem(13).getCurr() / 100.0F);
      CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).setSpendingResearchB(this.getMenuElem(15).getCurr() / 100.0F);
      CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).setSpendingInvestmentsB(this.getMenuElem(17).getCurr() / 100.0F);
      this.updateIncomeAndExpenses();
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }
}
