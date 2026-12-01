package age.of.civilizations2.jakowski.lukasz.Menus.Load;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.MapScale;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.MapA.Challenge.ChallengesManager;
import age.of.civilizations2.jakowski.lukasz.Menus.NewGame.Choose.Menu_ChooseScenario_Title;
import age.of.civilizations2.jakowski.lukasz.Save.SaveGameManager;
import age.of.civilizations2.jakowski.lukasz.SaveLoad.LoadManager;
import age.of.civilizations2.jakowski.lukasz.Ships.ShipManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.PNM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_LoadMap extends Menu {
   private int iStepID = 0;
   private int iNumOfSteps = 23;
   public static int loadMapBG_FileID = 0;

   public Menu_LoadMap() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.initMenu(null, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT, menuElements);
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
      IMGManager.getIMG(Images.gradient).drawO(oSB, iTranslateX, -IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, CFG.GAMEWIDTH, CFG.PADD * 3);
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            iTranslateX,
            CFG.GAMEHEIGHT - IMGManager.getIMG(Images.gradient).getHeight() - CFG.PADD * 3 + iTranslateY,
            CFG.GAMEWIDTH,
            CFG.PADD * 3,
            false,
            true
         );
      CFG.drLOA(
         oSB,
         (int)(CFG.GAMEWIDTH * CFG.getLOAPAD()) + iTranslateX,
         CFG.GAMEHEIGHT - (int)(CFG.BUTTON_H * 0.8F) * 2 - CFG.PADD + iTranslateY,
         (int)(CFG.GAMEWIDTH * (1.0F - CFG.getLOAPAD() * 2.0F)),
         (int)(CFG.BUTTON_H * 0.8F),
         (float)this.iStepID / (this.iNumOfSteps + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2)
      );
      CFG.drawJakowskiGames_RIGHT_BOT(oSB, iTranslateX);
      new Thread(new Runnable() {
         @Override
         public void run() {
            Gdx.app.postRunnable(new Runnable() {
               @Override
               public void run() {
                  Menu_LoadMap.this.loadMap();
               }
            });
         }
      }).start();
      CFG.drawVersionLB(oSB, iTranslateX);
      CFG.setRenderO(true);
   }

   private final void loadMap() {
      if (this.iStepID == 0) {
         SaveGameManager.gameCanBeContinued = false;
         CFG.map.getMpB().loadGameMap();
         CFG.map.getMpSl().stopScrollingTheMap();
         CFG.map.getMpS().setCurrScale(MapScale.MINSCALE);
         CFG.map.getMpC().setNewPosX(-((int)(CFG.map.getMpB().getWidthM() / 2 - CFG.GAMEWIDTH / MapScale.MINSCALE / 2.0F)));
         CFG.map.getMpC().setNewPosY(-((int)(CFG.map.getMpB().getHeightM() / 2 - CFG.GAMEHEIGHT / MapScale.MINSCALE / 2.0F)));
         CFG.map.getMpC().updateMapPos();
         CFG.sLoading = CFG.lang.get("LoadingGraphics");
         this.iStepID++;
      } else if (this.iStepID == 1) {
         CFG.core.disposeMapData();
         CFG.map.mpOv.dispose();
         CFG.map.initMapContinents();
         CFG.map.initMapRegions();
         CFG.sLoading = CFG.lang.get("LoadingMap");
         this.iStepID++;
         ShipManager.clearShips();
      } else if (this.iStepID >= 2 && this.iStepID < 2 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN())) {
         CFG.sLoading = CFG.lang.get("LoadingMap") + " [#" + (this.iStepID - 2) + "/" + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) + "] - ";

         for (int i = 0; i < 75 && this.iStepID < 2 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()); i++) {
            CFG.core.loadProvince(this.iStepID++ - 2);
         }
      } else if (this.iStepID == 2 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN())) {
         CFG.sLoading = CFG.lang.get("LoadingProvinces");
         this.iStepID++;
      } else if (this.iStepID >= 3 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN())
         && this.iStepID < 3 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.sLoading = CFG.lang.get("LoadingProvinces")
            + " [#"
            + (this.iStepID - (3 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN())))
            + "/"
            + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN())
            + "] - ";

         for (int i = 0; i < 30 && this.iStepID < 3 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2; i++) {
            CFG.core.loadProvinceTexture(this.iStepID++ - 3 - CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()));
         }
      } else if (this.iStepID == 3 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.updateProvincesSize();
         CFG.core.buildBasinsOfSeaProvinces();
         CFG.core.loadRegions();
         CFG.sLoading = CFG.lang.get("LoadingGameData");
         this.iStepID++;
      } else if (this.iStepID == 4 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadProvinceNames_ALL();
         CFG.core.checkLandBySeaProvincesBorders();
         CFG.core.checkSeaBySeaProvincesBorders();
         this.iStepID++;
      } else if (this.iStepID == 5 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.buildProvinceBorder();
         this.iStepID++;
      } else if (this.iStepID == 6 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.sLoading = CFG.lang.get("Loading");
         CFG.core.getGameScenars().loadGame_Scenarios(true);
         this.iStepID++;
      } else if (this.iStepID == 7 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.PLAYER_TURN_ID = 0;
         CFG.core.getPlayer(0).initMetProvince(true);
         this.iStepID++;
      } else if (this.iStepID == 8 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_1(false);
         this.iStepID++;
      } else if (this.iStepID == 9 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_2(false);
         this.iStepID++;
      } else if (this.iStepID == 10 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         this.iStepID++;
      } else if (this.iStepID == 11 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         ChallengesManager.loadChallenges();
         this.iStepID++;
      } else if (this.iStepID == 12 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         this.iStepID++;
      } else if (this.iStepID == 13 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_2_Flags();
         this.iStepID++;
      } else if (this.iStepID == 14 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_3(false);
         this.iStepID++;
      } else if (this.iStepID == 15 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_4(false);
         this.iStepID++;
      } else if (this.iStepID == 16 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_5(false);
         this.iStepID++;
      } else if (this.iStepID == 17 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_6(false);
         this.iStepID++;
      } else if (this.iStepID == 18 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_7(false);
         this.iStepID++;
      } else if (this.iStepID == 19 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_8(false);
         this.iStepID++;
      } else if (this.iStepID == 20 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_9(false);
         this.iStepID++;
      } else if (this.iStepID == 21 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_10(false);
         this.iStepID++;
      } else if (this.iStepID == 22 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_11(false);
         this.iStepID++;
      } else if (this.iStepID == 23 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_12(false);
         this.iStepID++;
      } else if (this.iStepID == 24 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_13(false);
         this.iStepID++;
      } else if (this.iStepID == 25 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadScenario_14(false);
         this.iStepID++;
      } else if (this.iStepID == 26 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.initPlayers();
         CFG.core.buildDrawArmy();
         if (loadMapOverlays()) {
            loadMapBG_FileID = 0;
            CFG.map.mpOv.lO("Overlays.json");
         }

         this.iStepID++;
      } else if (this.iStepID == 27 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         if (loadMapOverlays()) {
            if (CFG.map.mpOv.lOI()) {
               return;
            }

            loadMapBG_FileID = 0;
         }

         this.iStepID++;
      } else if (this.iStepID == 28 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         if (loadMapOverlays()) {
            if (CFG.map.mpOv.lOI2()) {
               return;
            }

            loadMapBG_FileID = 0;
         }

         this.iStepID++;
      } else if (this.iStepID == 29 + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2) {
         CFG.core.loadCities();
         CFG.core.buildProvincesNames();
         CFG.core.loadMountains();
         LoadManager.loadProvinceNamesPoints();
         Core.addSimpleTask(new Core.SimpleTask("buildProvNameData") {
            @Override
            public void update() {
               PNM.bPND();
            }
         });
         CFG.map.getMpSl().stopScrollingTheMap();
         CFG.map.getMpS().setCurrScale(MapScale.STANDARD_SCALE);
         CFG.map.getMpC().centerToRandomMapPos();
         Menu_ChooseScenario_Title.iPreviewScenarioID = 0;
         CFG.menus.setMenuID(CFG.goToMenu);
         CFG.saveSettings_ActiveMap();
         CFG.map.load_DeleteStatusFile();

         try {
            CFG.core.clearPropaganda();
            CFG.core.cleanForeignInvestmentBuild();
         } catch (Exception var2) {
         }
      }
   }

   public static boolean loadMapOverlays() {
      return CFG.getIsDesktop() || CFG.settingsGD.ANDROID_LOAD_MAP_OVERLAYS;
   }
}
