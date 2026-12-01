package age.of.civilizations2.jakowski.lukasz.Menus.Buildings;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Colors;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Build.Button_Build2;
import age.of.civilizations2.jakowski.lukasz.Button.Build.Button_Build_Text;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.ButtonN_ActionAll;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.Options.Button_Opt_MapModesNormal;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.Population.ButtonN_Pop;
import age.of.civilizations2.jakowski.lukasz.Button2.Button_Icon;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Construction.ConstructionType;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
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
import age.of.civilizations2.jakowski.lukasz.Menus.Build.Menu_InGame_Build_Port;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScale;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import age.of.civilizations2.jakowski.lukasz.Z_Other.DialogType;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_View_BPort extends Menu {
   public static long lTime = 0L;
   public static boolean hideAnimation = true;
   private int iCivID = 0;

   public Menu_InGame_View_BPort() {
      int tempW = CFG.CIV_INFO_MENU_WIDTH;
      int tY = 0;
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.iCivID = CFG.getActiveCivInfo_BasedOnActiveProvinceID(CFG.core.getActiveProvID());
      int extraW = CFG.BUTTON_W * 3 / 4;
      if (this.iCivID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
         tempW += extraW;
      }

      int worldTotal = 0;
      if (this.iCivID != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
         List<Integer> tCivs = new ArrayList<>();
         List<Integer> tNum = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
               int tTotal = 0;

               for (int a = 0; a < CFG.core.getCiv(i).getNumOfProvs(); a++) {
                  if (CFG.core.getProv(CFG.core.getCiv(i).getProvID(a)).getLvlOfPort() > 0) {
                     tTotal += CFG.core.getProv(CFG.core.getCiv(i).getProvID(a)).getLvlOfPort();
                  }
               }

               worldTotal += tTotal;
               tCivs.add(i);
               tNum.add(tTotal);
            }
         }

         int tRow = 0;

         while (!tCivs.isEmpty()) {
            int tBestID = 0;
            int a = 1;

            for (int aSize = tCivs.size(); a < aSize; a++) {
               if (tNum.get(tBestID) < tNum.get(a)) {
                  tBestID = a;
               }
            }

            if (tNum.get(tBestID) == 0) {
               break;
            }

            boolean met = CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tCivs.get(tBestID));
            menuElements.add(
               new ButtonN_Pop(
                  new Color(
                     CFG.core.getCiv(tCivs.get(tBestID)).getR() / 255.0F,
                     CFG.core.getCiv(tCivs.get(tBestID)).getG() / 255.0F,
                     CFG.core.getCiv(tCivs.get(tBestID)).getB() / 255.0F,
                     1.0F
                  ),
                  tRow + 1 + ". " + (met ? CFG.core.getCiv(tCivs.get(tBestID)).getCivName() : CFG.lang.get("Undiscovered")),
                  met ? tCivs.get(tBestID) : -1,
                  CFG.lang.get("Buildings") + ": ",
                  CFG.getNumberWthSpaces("" + tNum.get(tBestID)),
                  Images.bPort,
                  CFG.COLOR_TEXT_NUM_OF_PROVINCES,
                  0,
                  tY,
                  tempW
               ) {
                  @Override
                  public void actionElem(int iID) {
                     if (this.iCivID > 0) {
                        CFG.map.getMpC().centerToCapital_OrMetProvinceCivID(this.iCivID);
                     }
                  }

                  @Override
                  public void actionElemPPM() {
                     if (this.iCivID > 0) {
                        CFG.map.getMpC().centerToCapital_OrMetProvinceCivID(this.iCivID);
                     }
                  }

                  @Override
                  public void buildElemHover() {
                     List<MEHover_2E> nElements = new ArrayList<>();
                     List<ME_Hover_2Type> nData = new ArrayList<>();
                     nData.add(new ME_Hover_2Type_Flag_Big(this.iCivID, 0, CFG.PADD));
                     nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Space());
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     nData.add(new ME_Hover_2Type_Text_Big(this.sDeathsTEXT));
                     nData.add(new ME_Hover_2Type_Text_Big(this.sDeaths, CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                     nData.add(new ME_Hover_2Type_Image_Big(Images.bPort, CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                     this.menuElemHover = new ME_Hover_v2(nElements);
                  }
               }
            );
            menuElements.get(menuElements.size() - 1).setCurr(tRow++ % 2);
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
            tCivs.remove(tBestID);
            tNum.remove(tBestID);
         }

         if (menuElements.size() == 0) {
            menuElements.add(new TextScale(CFG.lang.get("NoData"), -1, 0, tY, tempW, CFG.BUTTON_H * 3 / 4, 0.75F));
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      } else {
         List<Integer> tempProvincesSorted = new ArrayList<>();
         List<Integer> tempProvs = new ArrayList<>();
         int buildingsTotal = 0;

         for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
            if (CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getLvlOfPort() >= 0
               && (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(this.iCivID).getProvID(i)))) {
               tempProvs.add(CFG.core.getCiv(this.iCivID).getProvID(i));
               if (CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getLvlOfPort() > 0) {
                  buildingsTotal += CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getLvlOfPort();
               }
            }
         }

         while (!tempProvs.isEmpty()) {
            int tBest = 0;

            for (int i = 1; i < tempProvs.size(); i++) {
               if (CFG.core.getProv(tempProvs.get(tBest)).getPop().getPops() > CFG.core.getProv(tempProvs.get(i)).getPop().getPops()) {
                  tBest = i;
               }
            }

            tempProvincesSorted.add(tempProvs.get(tBest));
            tempProvs.remove(tBest);
         }

         int buttonH = Math.max(CFG.BUTTON_H * 3 / 4, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4);
         int row = 0;
         if (!tempProvincesSorted.isEmpty()) {
            menuElements.add(
               new ButtonN_Pop(
                  new Color(
                     CFG.core.getCiv(this.iCivID).getR() / 255.0F,
                     CFG.core.getCiv(this.iCivID).getG() / 255.0F,
                     CFG.core.getCiv(this.iCivID).getB() / 255.0F,
                     1.0F
                  ),
                  CFG.core.getCiv(this.iCivID).getCivName(),
                  this.iCivID,
                  CFG.lang.get("Buildings") + ": " + CFG.lang.get("Port") + " - ",
                  CFG.getNumberWthSpaces("" + buildingsTotal),
                  Images.bPort,
                  CFG.COLOR_TEXT_NUM_OF_PROVINCES,
                  0,
                  tY,
                  tempW
               ) {
                  @Override
                  public void actionElemPPM() {
                     if (this.iCivID > 0) {
                        CFG.map.getMpC().centerToCapital_OrMetProvinceCivID(this.iCivID);
                     }
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
            menuElements.add(
               new ButtonN_ActionAll(
                  Colors.COLOR_TEXT_MODIFIER_POSITIVE,
                  CFG.lang.get("Build") + ": " + CFG.lang.get(BuildingsManager.getPort_Name(1)) + ": " + CFG.lang.get("AllProvinces"),
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                  CFG.lang.get("Provinces") + ": ",
                  CFG.getNumberWthSpaces("" + CFG.core.portAllProvinces_Number(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())),
                  CFG.getNumber_SHORT(CFG.core.portAllProvinces_Cost(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())),
                  CFG.getPrecision2(CFG.core.portAllProvinces_CostMovement(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()), 10),
                  Images.topMovementPoints,
                  CFG.COLOR_MOVEMENT,
                  Images.bPort,
                  CFG.COLOR_TEXT_NUM_OF_PROVINCES,
                  0,
                  tY,
                  tempW,
                  CFG.BUTTON_H
               ) {
                  @Override
                  public void actionElem(int iID) {
                     CFG.setDialogType(DialogType.ALL_PORT);
                  }

                  @Override
                  public void actionElemPPM() {
                     CFG.core.pALPR(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
            int nX = 0;
            int nW = tempW / 8;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bFort) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_FORTIFICATIONS_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Fort"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bFort, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bTower) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_WATCH_TOWER_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("WatchTower"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bTower, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bFarm) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_FARM_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Farm"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bFarm, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bWorkshop) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_WORKSHOP_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Workshop"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bWorkshop, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bMarket) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_MARKET_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Market"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bMarket, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bLibrary) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_LIBRARY_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Library"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bLibrary, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bArmoury) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_ARMOURY_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Armoury"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bArmoury, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, tempW - nX, buttonH, Images.bSupply) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_SUPPLY_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("SupplyCamp"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bSupply, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
            menuElements.add(new Button_Opt_MapModesNormal(0, CFG.lang.get("BuildBySelectingAProvinceOnTheMap"), -1, 0, tY, tempW, buttonH, true, true) {
               @Override
               public void actionElem(int iID) {
                  BuildingsManager.buildBySelectingProvinceOnMap = !BuildingsManager.buildBySelectingProvinceOnMap;
               }

               @Override
               public boolean getCheckboxSt() {
                  return BuildingsManager.buildBySelectingProvinceOnMap;
               }
            });
            tY += menuElements.get(menuElements.size() - 1).getHeightE();

            for (int i = tempProvincesSorted.size() - 1; i >= 0; i--) {
               boolean investButton = CFG.core.getProv(tempProvincesSorted.get(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();
               menuElements.add(
                  new Button_Build2(
                     CFG.core.getProv(tempProvincesSorted.get(i)).getProvName(),
                     Images.bPort,
                     BuildingsManager.getPort_BuildCost(CFG.core.getProv(tempProvincesSorted.get(i)).getLvlOfPort() + 1, tempProvincesSorted.get(i)),
                     BuildingsManager.getPort_BuildMovementCost(CFG.core.getProv(tempProvincesSorted.get(i)).getLvlOfPort() + 1),
                     0,
                     tY,
                     tempW + (investButton ? -extraW : 0),
                     true,
                     CFG.core.getProv(tempProvincesSorted.get(i)).getLvlOfPort() == BuildingsManager.getPort_MaxLevel(),
                     CFG.core
                        .getCiv(CFG.core.getProv(tempProvincesSorted.get(i)).getCivId())
                        .isInConstruction(tempProvincesSorted.get(i), ConstructionType.PORT),
                     BuildingsManager.getPort_TechLevel(CFG.core.getProv(tempProvincesSorted.get(i)).getLvlOfPort() + 1),
                     tempProvincesSorted.get(i)
                  ) {
                     @Override
                     public void actionElem(int iID) {
                        if (CFG.core.getProv(this.getCurr()).getLvlOfPort() == BuildingsManager.getPort_MaxLevel()) {
                           CFG.toastM.addM(CFG.lang.get("Built"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                        } else if (CFG.core.getCiv(CFG.core.getProv(this.getCurr()).getCivId()).isInConstruction(this.getCurr(), ConstructionType.PORT) > 0) {
                           CFG.toastM.addM(CFG.lang.get("InConstruction"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                        } else {
                           CFG.menus.rebuildInGame_BuildPort(this.getCurr());
                        }
                     }

                     @Override
                     public void actionElemPPM() {
                        Menu_InGame_View_BPort.build(this.getCurr());
                     }

                     @Override
                     public void buildElemHover() {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        if (CFG.core.getProv(this.getCurr()).getLvlOfPort() == BuildingsManager.getPort_MaxLevel()) {
                           nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Port") + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                           nData.add(
                              new ME_Hover_2Type_Text_Big(
                                 CFG.core.getProv(this.getCurr()).getName().length() > 0
                                    ? CFG.core.getProv(this.getCurr()).getName()
                                    : CFG.lang.get("Province")
                              )
                           );
                           nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getProv(this.getCurr()).getCivId(), CFG.PADD, 0));
                           nData.add(new ME_Hover_2Type_Image_Big(Images.iconTrue, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(" - "));
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AllowsYourArmyGoToTheSea"), CFG.COLOR_HOVER_TITLE));
                           nData.add(new ME_Hover_2Type_Image(Images.icon_move_sea, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(" - "));
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("IncomeProduction") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 "+" + (int)(BuildingsManager.getPort_IncomeProduction(CFG.core.getProv(this.getCurr()).getLvlOfPort()) * 100.0F) + "%",
                                 CFG.COLOR_POSITIVE
                              )
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        } else if (CFG.core.getCiv(CFG.core.getProv(this.getCurr()).getCivId()).isInConstruction(this.getCurr(), ConstructionType.PORT) > 0) {
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("InConstruction"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 GameCalendar.getDate_ByTurnID(
                                    GameCalendar.TURNID
                                       + CFG.core.getCiv(CFG.core.getProv(this.getCurr()).getCivId()).isInConstruction(this.getCurr(), ConstructionType.PORT)
                                 )
                              )
                           );
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 " ["
                                    + CFG.lang
                                       .get(
                                          "TurnsX",
                                          CFG.core.getCiv(CFG.core.getProv(this.getCurr()).getCivId()).isInConstruction(this.getCurr(), ConstructionType.PORT)
                                       )
                                    + "]",
                                 CFG.COLOR_NEUTRAL
                              )
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.time, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Space());
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Port") + ": ", CFG.COLOR_HOVER_TITLE));
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 CFG.core.getProv(this.getCurr()).getName().length() > 0
                                    ? CFG.core.getProv(this.getCurr()).getName()
                                    : CFG.lang.get("Province")
                              )
                           );
                           nData.add(new ME_Hover_2Type_Flag(CFG.core.getProv(this.getCurr()).getCivId(), CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        } else {
                           nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("BuildPortIn") + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                           nData.add(
                              new ME_Hover_2Type_Text_Big(
                                 CFG.core.getProv(this.getCurr()).getName().length() > 0
                                    ? CFG.core.getProv(this.getCurr()).getName()
                                    : CFG.lang.get("Province")
                              )
                           );
                           nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getProv(this.getCurr()).getCivId(), CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(" - "));
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AllowsYourArmyGoToTheSea"), CFG.COLOR_HOVER_TITLE));
                           nData.add(new ME_Hover_2Type_Image(Images.icon_move_sea, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(" - "));
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("IncomeProduction") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 "+" + (int)(BuildingsManager.getPort_IncomeProduction(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1) * 100.0F) + "%",
                                 CFG.COLOR_POSITIVE
                              )
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.economy, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Space());
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Cost") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 "" + BuildingsManager.getPort_BuildCost(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1, this.getCurr()),
                                 CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold()
                                       >= BuildingsManager.getPort_BuildCost(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1, this.getCurr())
                                    ? CFG.COLOR_GOLD
                                    : CFG.COLOR_NEGATIVE_2
                              )
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("MovementPoints") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 "" + BuildingsManager.getPort_BuildMovementCost(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1) / 10.0F,
                                 CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getMovemPoints()
                                       >= BuildingsManager.getPort_BuildMovementCost(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1)
                                    ? CFG.COLOR_MOVEMENT
                                    : CFG.COLOR_NEGATIVE_2
                              )
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.topMovementPoints, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 CFG.lang
                                    .get(
                                       "ConstructionWillTakeXurns", BuildingsManager.getPort_Construction(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1)
                                    )
                              )
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.time, CFG.PADD, 0));
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                           nData.add(new ME_Hover_2Type_Text(CFG.lang.get("RequiredTechnologyLevel") + ": "));
                           nData.add(
                              new ME_Hover_2Type_Text(
                                 "" + (int)(BuildingsManager.getPort_TechLevel(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1) * 100.0F) / 100.0F,
                                 CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel()
                                       >= BuildingsManager.getPort_TechLevel(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1)
                                    ? CFG.COLOR_TECHNOLOGY
                                    : CFG.COLOR_NEGATIVE_2
                              )
                           );
                           nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
                           nData.add(
                              new ME_Hover_2Type_Image(
                                 CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getTechLevel()
                                       >= BuildingsManager.getPort_TechLevel(CFG.core.getProv(this.getCurr()).getLvlOfPort() + 1)
                                    ? Images.iconTrue
                                    : Images.iconFalse,
                                 CFG.PADD,
                                 0
                              )
                           );
                           nElements.add(new MEHover_2E(nData));
                           nData.clear();
                        }

                        this.menuElemHover = new ME_Hover_v2(nElements);
                     }
                  }
               );
               menuElements.get(menuElements.size() - 1).setHeightE(buttonH);
               menuElements.get(menuElements.size() - 1).setCurr((i + 1) % 2);
               if (investButton) {
                  menuElements.add(
                     new Button_Build_Text(">>", tempW - extraW, tY, extraW, buttonH, true, tempProvincesSorted.get(i)) {
                        @Override
                        public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
                           if (this.getIsHovered()) {
                              IMGManager.getIMG(Images.bPort)
                                 .draw(
                                    oSB,
                                    this.getPosXE() + this.getWidthE() / 2 - IMGManager.getIMG(Images.bPort).getWidth() / 2 + iTranslateX,
                                    this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.bPort).getHeight() / 2 + iTranslateY
                                 );
                           } else {
                              super.drawTextE(oSB, iTranslateX, iTranslateY, isActive);
                           }
                        }

                        @Override
                        public void actionElem(int iID) {
                           Menu_InGame_View_BPort.build(this.getCurr());
                        }

                        @Override
                        public void buildElemHover() {
                           this.menuElemHover = Menu_InGame_Build_Port.getHoverPort(this.getCurr());
                        }
                     }
                  );
                  menuElements.get(menuElements.size() - 1).setCurr((i + 1) % 2);
               }

               tY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         } else {
            int nX = 0;
            int nW = tempW / 8;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bFort) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_FORTIFICATIONS_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Fort"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bFort, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bTower) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_WATCH_TOWER_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("WatchTower"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bTower, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bFarm) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_FARM_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Farm"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bFarm, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bWorkshop) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_WORKSHOP_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Workshop"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bWorkshop, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bMarket) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_MARKET_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Market"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bMarket, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bLibrary) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_LIBRARY_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Library"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bLibrary, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, nW, buttonH, Images.bArmoury) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_ARMOURY_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Armoury"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bArmoury, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            menuElements.add(new Button_Icon(nX, tY, tempW - nX, buttonH, Images.bSupply) {
               @Override
               public void actionElem(int iID) {
                  CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_LEVEL_OF_SUPPLY_MODE, false);
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MapMode") + ": "));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("SupplyCamp"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bSupply, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            nX += nW;
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
            menuElements.add(new TextScale(CFG.lang.get("NoData"), -1, 0, tY, tempW, CFG.BUTTON_H * 3 / 4, 0.75F));
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      }

      this.initMenu(
         new TitleM_TextSmall(
            CFG.lang.get("Ports") + (worldTotal > 0 ? " [" + CFG.getNumberWthSpaces("" + worldTotal) + "]" : ""), CFG.BUTTON_H * 3 / 5, false, false
         ) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.gameTopEdgeTitle)
                  .draw2O(
                     oSB,
                     Menu_InGame_View_BPort.this.getPosX() + iTranslateX,
                     Menu_InGame_View_BPort.this.getPosY() - Core.PADDING - IMGManager.getIMG(Images.gameTopEdgeTitle).getHeight() - this.getHeightT(),
                     Menu_InGame_View_BPort.this.getWidthM() + 2 + Core.PADDING,
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(new Color(0.0F, 0.4117647F, 0.5803922F, 0.165F));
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
               oSB.setColor(new Color(0.0F, 0.4117647F, 0.5803922F, 0.375F));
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
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.pix255)
                  .drawO(
                     oSB,
                     Menu_InGame_View_BPort.this.getPosX() + iTranslateX,
                     Menu_InGame_View_BPort.this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight(),
                     Menu_InGame_View_BPort.this.getWidthM()
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_InGame_View_BPort.this.getPosX() + iTranslateX,
                     Menu_InGame_View_BPort.this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     Menu_InGame_View_BPort.this.getWidthM(),
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_InGame_View_BPort.this.getPosX() + iTranslateX,
                     Menu_InGame_View_BPort.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight()
                        - 1,
                     Menu_InGame_View_BPort.this.getWidthM(),
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Menu_InGame_View_BPort.this.getPosX() + iTranslateX,
                     Menu_InGame_View_BPort.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Menu_InGame_View_BPort.this.getWidthM() / 4,
                     1
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Menu_InGame_View_BPort.this.getPosX()
                        + Menu_InGame_View_BPort.this.getWidthM()
                        - Menu_InGame_View_BPort.this.getWidthM() / 4
                        + iTranslateX,
                     Menu_InGame_View_BPort.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Menu_InGame_View_BPort.this.getWidthM() / 4,
                     1,
                     true,
                     false
                  );
               oSB.setColor(Color.WHITE);
               IMGManager.getIMG(Images.bPort)
                  .drawO(
                     oSB,
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     Menu_InGame_View_BPort.this.getPosY() - this.getHeightT() / 2 - IMGManager.getIMG(Images.bPort).getHeight() / 2
                  );
               Renderer.drawText(
                  oSB,
                  CFG.FONT_BOLD_SMALL,
                  this.getText(),
                  nPosX + nWidth / 2 - this.getTextWidth() / 2 + iTranslateX,
                  nPosY - this.getHeightT() + this.getHeightT() / 2 + 1 - this.getTextHeight() / 2,
                  Color.WHITE
               );
            }
         },
         AoCGame.LEFT,
         IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 3 + CFG.BUTTON_H * 3 / 5,
         tempW,
         Math.min(
            tY + 1,
            CFG.isAndroid() && !CFG.LANDSCAPE
               ? (CFG.GAMEHEIGHT - (IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 3 + CFG.BUTTON_H * 3 / 4 + (CFG.PADD * 2 + CFG.BUTTON_H) * 2))
                  / 2
               : CFG.GAMEHEIGHT
                  - (
                     IMGManager.getIMG(Images.topFlagBG).getHeight()
                        + CFG.PADD * 3
                        + CFG.BUTTON_H * 3 / 4
                        + (GameValues.gvInGame.MAP_MODES_MENUS_TO_PROVINCE_INFO ? (CFG.PADD * 2 + CFG.BUTTON_H) * 2 : 0)
                  )
         ),
         menuElements,
         false,
         true
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (lTime + GameValues.gvInGame.MENUS_ANIMATION_TIME >= System.currentTimeMillis()) {
         if (hideAnimation) {
            iTranslateX -= (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - lTime) / GameValues.gvInGame.MENUS_ANIMATION_TIME));
         } else {
            iTranslateX += -this.getWidthM()
               + (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - lTime) / GameValues.gvInGame.MENUS_ANIMATION_TIME));
         }

         CFG.setRenderO(true);
      } else if (hideAnimation) {
         super.setVisibleM(false);
         return;
      }

      IMGManager.getIMG(Images.gameTopEdgeLine)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLine).getHeight() + iTranslateY,
            this.getWidthM() + 2 + Core.PADDING,
            this.getHeightM() + CFG.PADD,
            true,
            true
         );
      oSB.setColor(new Color(0.09803922F, 0.05882353F, 0.37254903F, 0.25F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, this.getWidthM(), CFG.PADD * 4
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, this.getWidthM(), CFG.PADD * 2
         );
      oSB.setColor(Color.WHITE);
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + this.getHeightM() + CFG.PADD, this.getWidthM()
         );
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() - IMGManager.getIMG(Images.sliderGradient).getHeight() + this.getHeightM() + CFG.PADD,
            this.getWidthM(),
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
      IMGManager.getIMG(Images.pix255).drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeightM() + CFG.PADD, this.getWidthM() + 2);
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void actionEL(int iID) {
      this.getMenuElem(iID).actionElem(iID);
   }

   @Override
   public void setVisibleM(boolean visible) {
      if (visible) {
         super.setVisibleM(visible);
         this.setHideAnimation(false);
      } else {
         this.setHideAnimation(true);
      }
   }

   public final void setHideAnimation(boolean nHideAnimation) {
      if (nHideAnimation != hideAnimation) {
         if (lTime > System.currentTimeMillis() - GameValues.gvInGame.MENUS_ANIMATION_TIME) {
            lTime = System.currentTimeMillis() - (GameValues.gvInGame.MENUS_ANIMATION_TIME - (System.currentTimeMillis() - lTime));
         } else {
            lTime = System.currentTimeMillis();
         }

         CFG.setRenderO(true);
      }

      hideAnimation = nHideAnimation;
   }

   public static void build(int provinceID) {
      if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold()
         < BuildingsManager.getPort_BuildCost(CFG.core.getProv(provinceID).getLvlOfPort() + 1, provinceID)) {
         CFG.toastM
            .addM(
               CFG.lang.get("InsufficientGold")
                  + ": "
                  + CFG.getNumberWthSpaces("" + BuildingsManager.getPort_BuildCost(CFG.core.getProv(provinceID).getLvlOfPort() + 1, provinceID)),
               CFG.COLOR_NEGATIVE_2
            );
         CFG.toastM.setTimeInView(3500);
      } else if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getMovemPoints()
         < BuildingsManager.getPort_BuildMovementCost(CFG.core.getProv(provinceID).getLvlOfPort() + 1)) {
         CFG.toastM
            .addM(
               CFG.lang.get("MovementPoints") + ": " + BuildingsManager.getPort_BuildMovementCost(CFG.core.getProv(provinceID).getLvlOfPort() + 1) / 10.0F,
               CFG.COLOR_NEGATIVE_2
            );
         CFG.toastM.setTimeInView(3500);
      }

      if (BuildingsManager.constructPort(provinceID, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
         CFG.toastM.addM(CFG.lang.get("Ok") + "!", CFG.COLOR_POSITIVE);
         CFG.toastM.setTimeInView(3500);
         CFG.gameAction.updateInGame_ProvinceInfo();
         if (CFG.menus.getInGame_ProvincemMore_Visible()) {
            CFG.menus.setVisible_InGame_ProvinceMore(true, true);
         }

         if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_PORT_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
            CFG.menus.setVisible_InGame_ViewBPorts(true);
         }
      }

      CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      CFG.SFXManager.playSound(SFXManager.SFX_PORT);
   }
}
