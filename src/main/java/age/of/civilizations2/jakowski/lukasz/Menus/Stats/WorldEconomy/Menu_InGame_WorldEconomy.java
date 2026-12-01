package age.of.civilizations2.jakowski.lukasz.Menus.Stats.WorldEconomy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.ButtonStats;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.Button_Stats_Color;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.Button_Stats_Flag_Clip;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.Button_Stats_Flag_Clip_ProvinceID;
import age.of.civilizations2.jakowski.lukasz.Button.Stats.Button_Stats_Title;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_WorldEconomy extends Menu {
   public static int iSort = 0;

   public Menu_InGame_WorldEconomy(int tInit) {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 3;
      int tempMenuPosY = IMGManager.getIMG(Images.topFlagFrame).getHeight() + CFG.PADD * 4 + CFG.BUTTON_H * 3 / 5 + CFG.PADD * 2;
      this.initMenu(null, CFG.GAMEWIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, 5, menuElements, false, false);
   }

   public Menu_InGame_WorldEconomy() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 3;
      int tElemHeight = CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4;
      int tElemHeight2 = Math.max(CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4, IMGManager.getIMG(Images.flagRect2).getHeight() + CFG.PADD * 4);
      menuElements.add(new Button_Stats_Title(CFG.lang.get("Name"), CFG.PADD * 2, 2, 0, CFG.BUTTON_W * 2, tElemHeight) {
         @Override
         public int getWidthE() {
            return Menu_InGame_WorldEconomy.this.getElementW() * 2 + CFG.PADD * 2 - 2;
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_WorldEconomy.iSort == 0 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
      });
      menuElements.add(new Button_Stats_Title(CFG.lang.get("Economy"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 2, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_WorldEconomy.this.getElementW() * 2 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_WorldEconomy.this.getElementW();
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_WorldEconomy.iSort == 1 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
      });
      menuElements.add(new Button_Stats_Title(CFG.lang.get("Civilizations"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 3, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_WorldEconomy.this.getElementW() * 3 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_WorldEconomy.this.getElementW();
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_WorldEconomy.iSort == 2 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
      });
      menuElements.add(new Button_Stats_Title(CFG.lang.get("Provinces"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 4, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_WorldEconomy.this.getElementW() * 4 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_WorldEconomy.this.getElementW();
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_WorldEconomy.iSort == 3 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
      });
      menuElements.add(new Button_Stats_Title("#1 " + CFG.lang.get("Economy"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 4, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_WorldEconomy.this.getElementW() * 5 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_WorldEconomy.this.getElementW();
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_WorldEconomy.iSort == 4 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
      });
      menuElements.add(new Button_Stats_Title("#1 " + CFG.lang.get("City"), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 5, 0, CFG.BUTTON_W, tElemHeight) {
         @Override
         public int getPosXE() {
            return Menu_InGame_WorldEconomy.this.getElementW() * 6 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_WorldEconomy.this.getW() - Menu_InGame_WorldEconomy.this.getElementW() * 6 + CFG.PADD * 2 - 2;
         }

         @Override
         public Color getColorE(boolean isActive) {
            return Menu_InGame_WorldEconomy.iSort == 5 ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColorE(isActive);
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
      });
      int tPosY = CFG.PADD + tElemHeight;
      List<Long> tEconomy = new ArrayList<>();
      List<List<Integer>> tCivilizations = new ArrayList<>();
      List<Integer> tProvinces = new ArrayList<>();
      List<Integer> tLargestCity = new ArrayList<>();
      List<List<Long>> tMostEconomy2 = new ArrayList<>();
      List<Integer> tMostEconomyID = new ArrayList<>();

      for (int i = 0; i < CFG.map.getMapContinents().getContinentsSize(); i++) {
         tEconomy.add(0L);
         tCivilizations.add(new ArrayList<>());
         tProvinces.add(0);
         tLargestCity.add(-1);
         tMostEconomy2.add(new ArrayList<>());
         tMostEconomyID.add(0);
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (CFG.core.getProv(i).getWastelandLvl() < 0 && !CFG.core.getProv(i).getSeaProv()) {
            tEconomy.set(CFG.core.getProv(i).getContinent(), tEconomy.get(CFG.core.getProv(i).getContinent()) + CFG.core.getProv(i).getEco());
            tProvinces.set(CFG.core.getProv(i).getContinent(), tProvinces.get(CFG.core.getProv(i).getContinent()) + 1);
            if (CFG.core.getProv(i).getCivId() > 0) {
               boolean tAdd = true;

               for (int j = 0; j < tCivilizations.get(CFG.core.getProv(i).getContinent()).size(); j++) {
                  if (tCivilizations.get(CFG.core.getProv(i).getContinent()).get(j) == CFG.core.getProv(i).getCivId()) {
                     tAdd = false;
                     tMostEconomy2.get(CFG.core.getProv(i).getContinent())
                        .set(j, tMostEconomy2.get(CFG.core.getProv(i).getContinent()).get(j) + CFG.core.getProv(i).getEco());
                     break;
                  }
               }

               if (tAdd) {
                  tCivilizations.get(CFG.core.getProv(i).getContinent()).add(CFG.core.getProv(i).getCivId());
                  tMostEconomy2.get(CFG.core.getProv(i).getContinent()).add((long)CFG.core.getProv(i).getEco());
               }
            }

            if (tLargestCity.get(CFG.core.getProv(i).getContinent()) < 0) {
               tLargestCity.set(CFG.core.getProv(i).getContinent(), i);
            } else if (CFG.core.getProv(tLargestCity.get(CFG.core.getProv(i).getContinent())).getEco() < CFG.core.getProv(i).getEco()) {
               tLargestCity.set(CFG.core.getProv(i).getContinent(), i);
            }
         }
      }

      for (int i = 0; i < tMostEconomy2.size(); i++) {
         for (int j = 1; j < tMostEconomy2.get(i).size(); j++) {
            if (tMostEconomy2.get(i).get(j) > tMostEconomy2.get(i).get(tMostEconomyID.get(i))) {
               tMostEconomyID.set(i, j);
            }
         }
      }

      long tTotalPop = 0L;
      int tCivsTotal = 0;
      int tProvincesTotal = 0;
      int tLargestCityTotal = -1;
      int tMostPopulousTotal = 1;
      int tempMostPopulation = (int)Math.max(1L, CFG.core.getCiv(tMostPopulousTotal).countEco());

      for (int i = 0; i < tEconomy.size(); i++) {
         tTotalPop += tEconomy.get(i);
         tProvincesTotal += tProvinces.get(i);
         if (tLargestCityTotal < 0) {
            if (tLargestCity.get(i) >= 0) {
               tLargestCityTotal = tLargestCity.get(i);
            }
         } else if (tLargestCity.get(i) >= 0 && CFG.core.getProv(tLargestCityTotal).getEco() < CFG.core.getProv(tLargestCity.get(i)).getEco()) {
            tLargestCityTotal = tLargestCity.get(i);
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            tCivsTotal++;
            if (CFG.core.getCiv(i).countEco() > tempMostPopulation) {
               tMostPopulousTotal = i;
               tempMostPopulation = (int)Math.max(1L, CFG.core.getCiv(tMostPopulousTotal).countEco());
            }
         }
      }

      menuElements.add(
         new Button_Stats_Color(
            new Color(1.0F, 1.0F, 1.0F, 0.95F),
            "" + CFG.map.getMapName_Just(CFG.map.getActiveMapIDN()),
            CFG.PADD,
            CFG.PADD * 2,
            tPosY,
            CFG.BUTTON_W * 2,
            tElemHeight2
         ) {
            @Override
            public int getWidthE() {
               return Menu_InGame_WorldEconomy.this.getElementW() * 2;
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
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.add(new ButtonStats(CFG.getNumberWthSpaces("" + tTotalPop), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 2, tPosY, CFG.BUTTON_W, tElemHeight2) {
         @Override
         public int getPosXE() {
            return Menu_InGame_WorldEconomy.this.getElementW() * 2 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_WorldEconomy.this.getElementW();
         }

         @Override
         public void buildElemHover() {
            List<MEHover_2E> nElements = new ArrayList<>();
            List<ME_Hover_2Type> nData = new ArrayList<>();
            nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Economy") + ": "));
            nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_POPULATION));
            nData.add(new ME_Hover_2Type_Image_Big(Images.economy, CFG.PADD, 0));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }
      });
      menuElements.add(new ButtonStats(CFG.getNumberWthSpaces("" + tCivsTotal), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 3, tPosY, CFG.BUTTON_W, tElemHeight2) {
         @Override
         public int getPosXE() {
            return Menu_InGame_WorldEconomy.this.getElementW() * 3 + CFG.PADD * 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_WorldEconomy.this.getElementW();
         }

         @Override
         public void buildElemHover() {
            List<MEHover_2E> nElements = new ArrayList<>();
            List<ME_Hover_2Type> nData = new ArrayList<>();
            nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Civilizations") + ": "));
            nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nData.add(new ME_Hover_2Type_Image_Big(Images.diploLord, CFG.PADD, 0));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }
      });
      menuElements.add(
         new ButtonStats(CFG.getNumberWthSpaces("" + tProvincesTotal), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 4, tPosY, CFG.BUTTON_W, tElemHeight2) {
            @Override
            public int getPosXE() {
               return Menu_InGame_WorldEconomy.this.getElementW() * 4 + CFG.PADD * 2;
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_WorldEconomy.this.getElementW();
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Provinces") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nData.add(new ME_Hover_2Type_Image_Big(Images.provinces, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.add(
         new Button_Stats_Flag_Clip(
            CFG.FOG_OF_WAR == 2 ? (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tMostPopulousTotal) ? tMostPopulousTotal : -1) : tMostPopulousTotal,
            CFG.getNumberWthSpaces("" + tempMostPopulation),
            CFG.PADD,
            CFG.PADD * 2 + CFG.BUTTON_W * 4,
            tPosY,
            CFG.BUTTON_W,
            tElemHeight2
         ) {
            @Override
            public int getPosXE() {
               return Menu_InGame_WorldEconomy.this.getElementW() * 5 + CFG.PADD * 2;
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_WorldEconomy.this.getElementW();
            }

            @Override
            public void buildElemHover() {
               try {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  if (CFG.FOG_OF_WAR == 2) {
                     if (this.getCurr() < 0) {
                        nData.add(new ME_Hover_2Type_Flag_Big(-1));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Undiscovered"), CFG.COLOR_HOVER_TITLE));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                     } else {
                        nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                        nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Space());
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                        nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countPop()), CFG.COLOR_POPULATION));
                        nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                        nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countEco()), CFG.COLOR_ECONOMY));
                        nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                     }
                  } else {
                     nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                     nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Space());
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                     nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                     nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countPop()), CFG.COLOR_POPULATION));
                     nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                     nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                     nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countEco()), CFG.COLOR_ECONOMY));
                     nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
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
         new Button_Stats_Flag_Clip_ProvinceID(
            CFG.FOG_OF_WAR == 2 ? (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(tLargestCityTotal) ? tLargestCityTotal : -1) : tLargestCityTotal,
            CFG.FOG_OF_WAR == 2
               ? (
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(tLargestCityTotal)
                     ? (
                        CFG.core.getProv(tLargestCityTotal).getCitiesSize() > 0
                           ? CFG.core.getProv(tLargestCityTotal).getCit(0).getCityName()
                           : (
                              CFG.core.getProv(tLargestCityTotal).getName().length() > 0
                                 ? CFG.core.getProv(tLargestCityTotal).getName()
                                 : CFG.lang.get("NoData")
                           )
                     )
                     : CFG.lang.get("Undiscovered")
               )
               : (
                  CFG.core.getProv(tLargestCityTotal).getCitiesSize() > 0
                     ? CFG.core.getProv(tLargestCityTotal).getCit(0).getCityName()
                     : (CFG.core.getProv(tLargestCityTotal).getName().length() > 0 ? CFG.core.getProv(tLargestCityTotal).getName() : CFG.lang.get("NoData"))
               ),
            CFG.PADD,
            CFG.PADD * 2 + CFG.BUTTON_W * 5,
            tPosY,
            CFG.BUTTON_W,
            tElemHeight2
         ) {
            @Override
            public int getPosXE() {
               return Menu_InGame_WorldEconomy.this.getElementW() * 6 + CFG.PADD * 2;
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_WorldEconomy.this.getW() - Menu_InGame_WorldEconomy.this.getElementW() * 6;
            }

            @Override
            public void buildElemHover() {
               try {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  if (CFG.FOG_OF_WAR == 2) {
                     if (this.getCurr() < 0) {
                        nData.add(new ME_Hover_2Type_Flag_Big(-1));
                        nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                     } else {
                        nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getProv(this.getCurr()).getCivId()));
                        nData.add(
                           new ME_Hover_2Type_Text_Big(
                              CFG.core.getCiv(CFG.core.getProv(this.getCurr()).getCivId()).getCivName() + " - " + this.getTextE(), CFG.COLOR_HOVER_TITLE
                           )
                        );
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Space());
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                        nData.add(
                           new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getProv(this.getCurr()).getPop().getPops()), CFG.COLOR_POPULATION)
                        );
                        nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                        nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getProv(this.getCurr()).getEco()), CFG.COLOR_ECONOMY));
                        nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                     }
                  } else {
                     nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getProv(this.getCurr()).getCivId()));
                     nData.add(
                        new ME_Hover_2Type_Text_Big(
                           CFG.core.getCiv(CFG.core.getProv(this.getCurr()).getCivId()).getCivName() + " - " + this.getTextE(), CFG.COLOR_HOVER_TITLE
                        )
                     );
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Space());
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                     nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getProv(this.getCurr()).getPop().getPops()), CFG.COLOR_POPULATION));
                     nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                     nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getProv(this.getCurr()).getEco()), CFG.COLOR_ECONOMY));
                     nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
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
      List<Integer> tSorted = new ArrayList<>();
      List<Integer> tempIDs = new ArrayList<>();

      for (int i = 0; i < tProvinces.size(); i++) {
         if (tProvinces.get(i) > 0) {
            tempIDs.add(i);
         }
      }

      if (iSort != 0) {
         if (iSort == 1) {
            while (tempIDs.size() > 0) {
               int tAdd = 0;

               for (int i = 1; i < tempIDs.size(); i++) {
                  if (tEconomy.get(tempIDs.get(tAdd)) < tEconomy.get(tempIDs.get(i))) {
                     tAdd = i;
                  }
               }

               tSorted.add(tempIDs.get(tAdd));
               tempIDs.remove(tAdd);
            }
         } else if (iSort == 2) {
            while (tempIDs.size() > 0) {
               int tAdd = 0;

               for (int i = 1; i < tempIDs.size(); i++) {
                  if (tCivilizations.get(tempIDs.get(tAdd)).size() < tCivilizations.get(tempIDs.get(i)).size()) {
                     tAdd = i;
                  }
               }

               tSorted.add(tempIDs.get(tAdd));
               tempIDs.remove(tAdd);
            }
         } else if (iSort == 3) {
            while (tempIDs.size() > 0) {
               int tAdd = 0;

               for (int i = 1; i < tempIDs.size(); i++) {
                  if (tProvinces.get(tempIDs.get(tAdd)) < tProvinces.get(tempIDs.get(i))) {
                     tAdd = i;
                  }
               }

               tSorted.add(tempIDs.get(tAdd));
               tempIDs.remove(tAdd);
            }
         } else if (iSort == 4) {
            while (tempIDs.size() > 0) {
               int tAdd = 0;

               for (int i = 1; i < tempIDs.size(); i++) {
                  try {
                     if (tMostEconomy2.get(tempIDs.get(tAdd)).get(tMostEconomyID.get(tempIDs.get(tAdd)))
                        < tMostEconomy2.get(tempIDs.get(i)).get(tMostEconomyID.get(tempIDs.get(i)))) {
                        tAdd = i;
                     }
                  } catch (IndexOutOfBoundsException ex) {
                     if (tMostEconomy2.get(tempIDs.get(tAdd)).size() == 0) {
                        tAdd = i;
                     }
                  }
               }

               tSorted.add(tempIDs.get(tAdd));
               tempIDs.remove(tAdd);
            }
         } else if (iSort == 5) {
            while (tempIDs.size() > 0) {
               int tAdd = 0;

               for (int i = 1; i < tempIDs.size(); i++) {
                  if (CFG.core.getProv(tLargestCity.get(tempIDs.get(tAdd))).getEco() < CFG.core.getProv(tLargestCity.get(tempIDs.get(i))).getEco()) {
                     tAdd = i;
                  }
               }

               tSorted.add(tempIDs.get(tAdd));
               tempIDs.remove(tAdd);
            }
         }
      } else {
         while (tempIDs.size() > 0) {
            int tAdd = 0;

            for (int i = 1; i < tempIDs.size(); i++) {
               if (CFG.compareAlphabetic_TwoString(CFG.map.getMapContinents().getName(tempIDs.get(tAdd)), CFG.map.getMapContinents().getName(tempIDs.get(i)))) {
                  tAdd = i;
               }
            }

            tSorted.add(tempIDs.get(tAdd));
            tempIDs.remove(tAdd);
         }
      }

      for (int i = 0; i < tSorted.size(); i++) {
         menuElements.add(
            new Button_Stats_Color(
               CFG.map.getMapContinents().getColor(tSorted.get(i)),
               "" + CFG.map.getMapContinents().getName(tSorted.get(i)),
               CFG.PADD,
               CFG.PADD * 2,
               tPosY,
               CFG.BUTTON_W * 2,
               tElemHeight2
            ) {
               @Override
               public int getWidthE() {
                  return Menu_InGame_WorldEconomy.this.getElementW() * 2;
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
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Continent") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            }
         );
         menuElements.add(
            new ButtonStats(
               CFG.getNumberWthSpaces("" + tEconomy.get(tSorted.get(i))), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 2, tPosY, CFG.BUTTON_W, tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGame_WorldEconomy.this.getElementW() * 2 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_WorldEconomy.this.getElementW();
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Economy") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_POPULATION));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.economy, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            }
         );
         menuElements.add(
            new ButtonStats(
               CFG.getNumberWthSpaces("" + tCivilizations.get(tSorted.get(i)).size()),
               CFG.PADD,
               CFG.PADD * 2 + CFG.BUTTON_W * 3,
               tPosY,
               CFG.BUTTON_W,
               tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGame_WorldEconomy.this.getElementW() * 3 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_WorldEconomy.this.getElementW();
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Civilizations") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.diploLord, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            }
         );
         menuElements.add(
            new ButtonStats(
               CFG.getNumberWthSpaces("" + tProvinces.get(tSorted.get(i))), CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 4, tPosY, CFG.BUTTON_W, tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGame_WorldEconomy.this.getElementW() * 4 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_WorldEconomy.this.getElementW();
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Provinces") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.provinces, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            }
         );

         try {
            menuElements.add(
               new Button_Stats_Flag_Clip(
                  CFG.FOG_OF_WAR == 2
                     ? (
                        CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tCivilizations.get(tSorted.get(i)).get(tMostEconomyID.get(tSorted.get(i))))
                           ? tCivilizations.get(tSorted.get(i)).get(tMostEconomyID.get(tSorted.get(i)))
                           : -1
                     )
                     : tCivilizations.get(tSorted.get(i)).get(tMostEconomyID.get(tSorted.get(i))),
                  CFG.getNumberWthSpaces("" + tMostEconomy2.get(tSorted.get(i)).get(tMostEconomyID.get(tSorted.get(i)))),
                  CFG.PADD,
                  CFG.PADD * 2 + CFG.BUTTON_W * 4,
                  tPosY,
                  CFG.BUTTON_W,
                  tElemHeight2
               ) {
                  @Override
                  public int getPosXE() {
                     return Menu_InGame_WorldEconomy.this.getElementW() * 5 + CFG.PADD * 2;
                  }

                  @Override
                  public int getWidthE() {
                     return Menu_InGame_WorldEconomy.this.getElementW();
                  }

                  @Override
                  public void buildElemHover() {
                     try {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        if (CFG.FOG_OF_WAR == 2) {
                           if (this.getCurr() < 0) {
                              nData.add(new ME_Hover_2Type_Flag_Big(-1));
                              nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Undiscovered"), CFG.COLOR_HOVER_TITLE));
                              nElements.add(new MEHover_2E(nData));
                              nData.clear();
                           } else {
                              nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                              nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                              nElements.add(new MEHover_2E(nData));
                              nData.clear();
                              nData.add(new ME_Hover_2Type_Space());
                              nElements.add(new MEHover_2E(nData));
                              nData.clear();
                              nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                              nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                              nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countPop()), CFG.COLOR_POPULATION));
                              nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                              nElements.add(new MEHover_2E(nData));
                              nData.clear();
                              nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                              nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                              nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countEco()), CFG.COLOR_ECONOMY));
                              nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                              nElements.add(new MEHover_2E(nData));
                              nData.clear();
                           }
                        } else {
                           nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                           nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Space());
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                           nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countPop()), CFG.COLOR_POPULATION));
                           nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                           nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countEco()), CFG.COLOR_ECONOMY));
                           nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        }

                        this.menuElemHover = new ME_Hover_v2(nElements);
                     } catch (IndexOutOfBoundsException var3) {
                     }
                  }
               }
            );
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
            menuElements.add(new Button_Stats_Flag_Clip(0, "---", CFG.PADD, CFG.PADD * 2 + CFG.BUTTON_W * 4, tPosY, CFG.BUTTON_W, tElemHeight2) {
               @Override
               public int getPosXE() {
                  return Menu_InGame_WorldEconomy.this.getElementW() * 5 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_WorldEconomy.this.getElementW();
               }

               @Override
               public void buildElemHover() {
                  try {
                     List<MEHover_2E> nElements = new ArrayList<>();
                     List<ME_Hover_2Type> nData = new ArrayList<>();
                     nData.add(new ME_Hover_2Type_Flag_Big(this.getCurr()));
                     nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.getCurr()).getCivName(), CFG.COLOR_HOVER_TITLE));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Space());
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                     nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                     nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countPop()), CFG.COLOR_POPULATION));
                     nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Flag(this.getCurr()));
                     nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                     nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getCiv(this.getCurr()).countEco()), CFG.COLOR_ECONOMY));
                     nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     this.menuElemHover = new ME_Hover_v2(nElements);
                  } catch (IndexOutOfBoundsException var3) {
                  }
               }
            });
         }

         menuElements.add(
            new Button_Stats_Flag_Clip_ProvinceID(
               CFG.FOG_OF_WAR == 2
                  ? (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(tLargestCity.get(tSorted.get(i))) ? tLargestCity.get(tSorted.get(i)) : -1)
                  : tLargestCity.get(tSorted.get(i)),
               CFG.FOG_OF_WAR == 2
                  ? (
                     CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(tLargestCity.get(tSorted.get(i)))
                        ? (
                           CFG.core.getProv(tLargestCity.get(tSorted.get(i))).getCitiesSize() > 0
                              ? CFG.core.getProv(tLargestCity.get(tSorted.get(i))).getCit(0).getCityName()
                              : (
                                 CFG.core.getProv(tLargestCity.get(tSorted.get(i))).getName().length() > 0
                                    ? CFG.core.getProv(tLargestCity.get(tSorted.get(i))).getName()
                                    : CFG.lang.get("NoData")
                              )
                        )
                        : CFG.lang.get("Undiscovered")
                  )
                  : (
                     CFG.core.getProv(tLargestCity.get(tSorted.get(i))).getCitiesSize() > 0
                        ? CFG.core.getProv(tLargestCity.get(tSorted.get(i))).getCit(0).getCityName()
                        : (
                           CFG.core.getProv(tLargestCity.get(tSorted.get(i))).getName().length() > 0
                              ? CFG.core.getProv(tLargestCity.get(tSorted.get(i))).getName()
                              : CFG.lang.get("NoData")
                        )
                  ),
               CFG.PADD,
               CFG.PADD * 2 + CFG.BUTTON_W * 5,
               tPosY,
               CFG.BUTTON_W,
               tElemHeight2
            ) {
               @Override
               public int getPosXE() {
                  return Menu_InGame_WorldEconomy.this.getElementW() * 6 + CFG.PADD * 2;
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_WorldEconomy.this.getW() - Menu_InGame_WorldEconomy.this.getElementW() * 6;
               }

               @Override
               public void buildElemHover() {
                  try {
                     List<MEHover_2E> nElements = new ArrayList<>();
                     List<ME_Hover_2Type> nData = new ArrayList<>();
                     if (CFG.FOG_OF_WAR == 2) {
                        if (this.getCurr() < 0) {
                           nData.add(new ME_Hover_2Type_Flag_Big(-1));
                           nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        } else {
                           nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getProv(this.getCurr()).getCivId()));
                           nData.add(
                              new ME_Hover_2Type_Text_Big(
                                 CFG.core.getCiv(CFG.core.getProv(this.getCurr()).getCivId()).getCivName() + " - " + this.getTextE(), CFG.COLOR_HOVER_TITLE
                              )
                           );
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Space());
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getProv(this.getCurr()).getPop().getPops()), CFG.COLOR_POPULATION)
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                           nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getProv(this.getCurr()).getEco()), CFG.COLOR_ECONOMY));
                           nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        }
                     } else {
                        nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getProv(this.getCurr()).getCivId()));
                        nData.add(
                           new ME_Hover_2Type_Text_Big(
                              CFG.core.getCiv(CFG.core.getProv(this.getCurr()).getCivId()).getCivName() + " - " + this.getTextE(), CFG.COLOR_HOVER_TITLE
                           )
                        );
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Space());
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Population") + ": "));
                        nData.add(
                           new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getProv(this.getCurr()).getPop().getPops()), CFG.COLOR_POPULATION)
                        );
                        nData.add(new ME_Hover_2Type_Image(Images.pop, CFG.PADD, 0));
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Economy") + ": "));
                        nData.add(new ME_Hover_2Type_Text(CFG.getNumberWthSpaces("" + CFG.core.getProv(this.getCurr()).getEco()), CFG.COLOR_ECONOMY));
                        nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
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

      int tempMenuPosY = IMGManager.getIMG(Images.topFlagFrame).getHeight() + CFG.PADD * 4 + CFG.BUTTON_H * 3 / 4 + CFG.PADD * 2;
      this.initMenu(
         new TitleM_TextSmall(CFG.lang.get("Economy"), CFG.BUTTON_H * 3 / 4, true, true) {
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
               oSB.setColor(new Color(CFG.COLOR_ECONOMY.r, CFG.COLOR_ECONOMY.g, CFG.COLOR_ECONOMY.b, 0.165F));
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
               oSB.setColor(new Color(CFG.COLOR_ECONOMY.r, CFG.COLOR_ECONOMY.g, CFG.COLOR_ECONOMY.b, 0.375F));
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
               oSB.setColor(Color.WHITE);
               IMGManager.getIMG(Images.economy)
                  .drawO(
                     oSB,
                     nPosX + (nWidth - this.getTextWidth()) / 2 - CFG.PADD * 2 - IMGManager.getIMG(Images.economy).getWidth() + iTranslateX,
                     2 + nPosY - this.getHeightT() + this.getHeightT() / 2 - IMGManager.getIMG(Images.economy).getHeight() / 2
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
         CFG.GAMEWIDTH / 2 - tempWidth / 2 - CFG.PADD * 2,
         tempMenuPosY,
         tempWidth,
         menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD + tempMenuPosY
               > CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2
            ? Math.max(CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2 - tempMenuPosY, tElemHeight2 * 6)
            : menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD,
         menuElements,
         true,
         true
      );
      this.updateLang();

      for (int i = 0; i < this.getMenuElemsSize(); i++) {
         this.getMenuElem(i).setCurr(i / 6 % 2);
      }
   }

   @Override
   public void updateLang() {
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
            this.getHeightM() + Core.PADDING,
            false,
            true
         );
      IMGManager.getIMG(Images.gameTopEdge)
         .draw2O(
            oSB,
            this.getPosX() + Core.PADDING + this.getWidthM() - IMGManager.getIMG(Images.gameTopEdge).getWidth() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
            IMGManager.getIMG(Images.gameTopEdge).getWidth(),
            this.getHeightM() + Core.PADDING,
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
            if (iSort != iID) {
               iSort = iID;
               CFG.menus.rebuildInGame_WorldEconomy();
            }

            return;
         case 1:
            if (iSort != iID) {
               iSort = iID;
               CFG.menus.rebuildInGame_WorldEconomy();
            }

            return;
         case 2:
            if (iSort != iID) {
               iSort = iID;
               CFG.menus.rebuildInGame_WorldEconomy();
            }

            return;
         case 3:
            if (iSort != iID) {
               iSort = iID;
               CFG.menus.rebuildInGame_WorldEconomy();
            }

            return;
         case 4:
            if (iSort != iID) {
               iSort = iID;
               CFG.menus.rebuildInGame_WorldEconomy();
            }

            return;
         case 5:
            if (iSort != iID) {
               iSort = iID;
               CFG.menus.rebuildInGame_WorldEconomy();
            }

            return;
         default:
            if (iID % 6 == 5) {
               try {
                  if (this.getMenuElem(iID).getCurr() >= 0
                     && (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getMenuElem(iID).getCurr()))) {
                     CFG.core.setActiveProvID(this.getMenuElem(iID).getCurr());
                     CFG.map.getMpC().centerToProvID(CFG.core.getActiveProvID());
                  }
               } catch (IndexOutOfBoundsException var5) {
               }
            } else if (iID % 6 == 4) {
               try {
                  if (this.getMenuElem(iID).getCurr() >= 0
                     && (
                        CFG.FOG_OF_WAR != 2
                           || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(this.getMenuElem(iID).getCurr()).getCapitalProvID())
                     )) {
                     CFG.core.setActiveProvID(CFG.core.getCiv(this.getMenuElem(iID).getCurr()).getCapitalProvID());
                     CFG.map.getMpC().centerToProvID(CFG.core.getActiveProvID());
                  }
               } catch (IndexOutOfBoundsException var4) {
               }
            } else if (iID % 6 == 0) {
               try {
                  if (iID / 6 > 0) {
                     for (int i = 0; i < CFG.map.getMapContinents().getContinentsSize(); i++) {
                        if (CFG.map.getMapContinents().getName(i).equals(this.getMenuElem(iID).getTextE())) {
                           Menu_InGame_WorldEconomyContinent.CONTINENT_ID = i;
                           CFG.menus.rebuildInGame_ContinentEconomy();
                           break;
                        }
                     }
                  }
               } catch (IndexOutOfBoundsException var3) {
               }
            }
      }
   }

   public final int getW() {
      return this.getWidthM() - CFG.PADD * 4;
   }

   public final int getElementW() {
      return this.getW() / 7;
   }
}
