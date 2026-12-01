package age.of.civilizations2.jakowski.lukasz.Menus.Load;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Image;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.MapScale;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.NewGameManager;
import age.of.civilizations2.jakowski.lukasz.RTS;
import age.of.civilizations2.jakowski.lukasz.Render;
import age.of.civilizations2.jakowski.lukasz.Start_The_Game_Data;
import age.of.civilizations2.jakowski.lukasz.TechManager;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.Menus.Vassal.Menu_InGame_Tribute;
import age.of.civilizations2.jakowski.lukasz.Save.SaveGameManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap.Format;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_LoadSave extends Menu {
   public static int iLoadID;
   public static int loadStepID = 0;
   public static int loadStepID_TEXT = 0;
   public static int tFileID = 0;
   public static int tFileID2 = 0;
   public static boolean pause = false;
   public String[] tSplted;

   public Menu_LoadSave() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.initMenu(null, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT, menuElements);
      loadStepID = 0;
      loadStepID_TEXT = 1;
      pause = false;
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
         loadStepID / 41.0F,
         " #" + loadStepID_TEXT
      );
      CFG.drawJakowskiGames_RIGHT_BOT(oSB, iTranslateX);
      CFG.drawVersionLB(oSB, iTranslateX);
      CFG.setRenderO(true);
      this.loadSave();
   }

   public final void loadSave() {
      try {
         loadStepID_TEXT++;
         if (pause) {
            pause = false;
            return;
         }

         if (loadStepID == 0) {
            CFG.SAVED_GAME_LOADED = true;
            CFG.SAVED_GAME_LOADED_2 = true;
            tFileID = 0;
            tFileID2 = 0;
            FileHandle file2;
            if (CFG.readLocalFiles()) {
               file2 = Gdx.files.local("saves/games/" + CFG.map.getFileActiveMapPath() + "Age_of_Civilizations");
            } else {
               file2 = FileManager.loadFile("saves/games/" + CFG.map.getFileActiveMapPath() + "Age_of_Civilizations");
            }

            String tempTags = file2.readString();
            this.tSplted = tempTags.split(";");
         } else if (loadStepID == 1) {
            CFG.core.loadSavedGame_NEW_1(iLoadID, this.tSplted);
         } else if (loadStepID == 2) {
            if (CFG.core.loadSavedGame_NEW_2(iLoadID, this.tSplted)) {
               pause = true;
               return;
            }
         } else if (loadStepID == 3) {
            CFG.core.loadSavedGame_NEW_3(iLoadID, this.tSplted);
         } else if (loadStepID == 4) {
            CFG.core.loadSavedGame_NEW_4(iLoadID, this.tSplted);
         } else if (loadStepID == 5) {
            CFG.core.loadSavedGame_NEW_5(iLoadID, this.tSplted);
         } else if (loadStepID == 6) {
            if (CFG.core.loadSavedGame_NEW_6(iLoadID, this.tSplted)) {
               pause = true;
               return;
            }
         } else if (loadStepID == 7) {
            CFG.core.loadSavedGame_NEW_7(iLoadID, this.tSplted);
         } else if (loadStepID == 8) {
            CFG.core.loadSavedGame_NEW_8(iLoadID, this.tSplted);
         } else if (loadStepID == 9) {
            CFG.core.loadSavedGame_NEW_9(iLoadID, this.tSplted);
         } else if (loadStepID == 10) {
            CFG.core.loadSavedGame_NEW_10(iLoadID, this.tSplted);
         } else if (loadStepID == 11) {
            CFG.core.loadSavedGame_NEW_11(iLoadID, this.tSplted);
         } else if (loadStepID == 12) {
            CFG.core.loadSavedGame_NEW_12(iLoadID, this.tSplted);
         } else if (loadStepID == 13) {
            CFG.core.loadSavedGame_NEW_13(iLoadID, this.tSplted);
         } else if (loadStepID == 14) {
            CFG.core.loadSavedGame_NEW_14(iLoadID, this.tSplted);
         } else if (loadStepID == 15) {
            CFG.core.loadSavedGame_NEW_15(iLoadID, this.tSplted);
         } else if (loadStepID == 16) {
            CFG.core.loadSavedGame_NEW_16(iLoadID, this.tSplted);
         } else if (loadStepID == 17) {
            CFG.core.loadSavedGame_NEW_16_B(iLoadID, this.tSplted);
         } else if (loadStepID == 18) {
            CFG.core.loadSavedGame_NEW_16_C(iLoadID, this.tSplted);
         } else if (loadStepID == 19) {
            CFG.core.loadSavedGame_NEW_16_D(iLoadID, this.tSplted);
         } else if (loadStepID == 20) {
            CFG.core.loadSavedGame_NEW_17(iLoadID, this.tSplted);
         } else if (loadStepID == 21) {
            CFG.core.loadSavedGame_NEW_18(iLoadID, this.tSplted);
         } else if (loadStepID == 22) {
            CFG.core.loadSavedGame_NEW_19(iLoadID, this.tSplted);
         } else if (loadStepID == 23) {
            CFG.core.loadSavedGame_NEW_20(iLoadID, this.tSplted);
         } else if (loadStepID == 24) {
            CFG.core.loadSavedGame_NEW_20_A(iLoadID, this.tSplted);
         } else if (loadStepID == 25) {
            CFG.core.loadSavedGame_NEW_20_B(iLoadID, this.tSplted);
         } else if (loadStepID == 26) {
            CFG.core.loadSavedGame_NEW_20_C(iLoadID, this.tSplted);
         } else if (loadStepID == 27) {
            CFG.core.loadSavedGame_NEW_20_D(iLoadID, this.tSplted);
         } else if (loadStepID == 28) {
            CFG.core.loadSavedGame_NEW_20_E(iLoadID, this.tSplted);
         } else if (loadStepID == 29) {
            CFG.core.loadSavedGame_NEW_21(iLoadID, this.tSplted);
         } else if (loadStepID == 30) {
            CFG.core.sortCivilizationsAZ();
            NewGameManager.buildFormableCivilizations();
         } else if (loadStepID == 31) {
            if (CFG.SPECTATOR_MODE) {
               NewGameManager.newGame_InitPlayers_SpectatorMode();
            } else {
               for (int i = 0; i < CFG.core.getCivsSize(); i++) {
                  CFG.core.getCiv(i).setIsPlayer(false);
               }

               for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                  CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).setIsPlayer(true);
               }
            }
         } else if (loadStepID == 32) {
            CFG.oAI.updateExpand();
         } else if (loadStepID == 33) {
            try {
               CFG.map.getMpC().centerToProvID(CFG.core.getCiv(CFG.core.getPlayer(0).getCivId()).getCapitalProvID());
            } catch (IndexOutOfBoundsException var6) {
            }

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core.getCiv(i).updateNumberOfUnits();
            }
         } else if (loadStepID == 34) {
            CFG.map.getMpC().setDisableMovingMap(false);
            if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCapitalProvID() >= 0) {
               CFG.core.setActiveProvID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCapitalProvID());
            }
         } else if (loadStepID == 35) {
            CFG.gameAction.updateCivsMovementPoints();
            CFG.gameAction.updateIsSupplied();
         } else if (loadStepID == 36) {
            NewGameManager.build_ArmyInAnotherProvince();

            try {
               for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                  CFG.core.getCiv(i).buildCivPersonality_NonSavable();
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         } else if (loadStepID == 37) {
            if (CFG.FOG_OF_WAR > 0) {
               if (CFG.FOG_OF_WAR == 2) {
                  for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                     CFG.PLAYER_TURN_ID = i;
                     CFG.gameAction.buildFogOfWar(i);
                  }

                  CFG.PLAYER_TURN_ID = 0;

                  for (int i = 0; i < CFG.core.getProvinSize(); i++) {
                     CFG.core.getProv(i).updateProvinceBorder();
                  }

                  Render.updateDrawCivRegionNames_FogOfWar();
               } else {
                  for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                     CFG.PLAYER_TURN_ID = i;
                     CFG.gameAction.buildFogOfWar(i);
                  }

                  CFG.PLAYER_TURN_ID = 0;
               }
            }
         } else if (loadStepID == 38) {
            for (int i = 0; i < CFG.core.getProvinSize(); i++) {
               CFG.core.getProv(i).updateDrawArmyInProv();
            }

            CFG.gameAction.moveRegroupArmy();
         } else if (loadStepID == 39) {
            CFG.gameAction.updateCivsHappiness_AllCivs();
            CFG.gameUpdate.updateProvinceStabilityAllProvinces();
            NewGameManager.updateBudgetSpendings();
            CFG.gameUpdate.updateInflationPeakValueAllCivs();
            CFG.gameUpdate.updatePlayableProvinces();
            TechManager.updateAverageTechLevel();
         } else if (loadStepID == 40) {
            if (CFG.SANDBOX_MODE && !CFG.SPECTATOR_MODE) {
               NewGameManager.sandboxMode();
            }

            if (CFG.SANDBOX_MODE_AI) {
               NewGameManager.sandboxMode_AI();
            }

            try {
               if (!CFG.SPECTATOR_MODE) {
                  Menu_InGame_Tribute.updateVassalsSpendings();
               }
            } catch (Exception var5) {
            }

            CFG.setActiveCivInfoId(0);
            CFG.map.getMpB().disposeMinimapOfCivilizations();
            SaveGameManager.gameCanBeContinued = true;

            try {
               Images.updateGold();
            } catch (Exception var4) {
            }

            try {
               Core.addSimpleTask(
                  new Core.SimpleTask("loadFlagPainterFlags") {
                     @Override
                     public void update() {
                        for (int i = 0; i < CFG.core.getCivsSize(); i++) {
                           if (FileManager.loadFile(
                                 "saves/games/"
                                    + CFG.map.getFileActiveMapPath()
                                    + Menu_LoadSave.this.tSplted[Menu_LoadSave.iLoadID]
                                    + "/flags/"
                                    + CFG.core.getCiv(i).getCivTag()
                                    + ".png"
                              )
                              .exists()) {
                              CFG.core
                                 .getCiv(i)
                                 .setFlag(
                                    new Image(
                                       new Texture(
                                          FileManager.loadFile(
                                             "saves/games/"
                                                + CFG.map.getFileActiveMapPath()
                                                + Menu_LoadSave.this.tSplted[Menu_LoadSave.iLoadID]
                                                + "/flags/"
                                                + CFG.core.getCiv(i).getCivTag()
                                                + ".png"
                                          ),
                                          Format.RGB888,
                                          false
                                       ),
                                       TextureFilter.Linear
                                    )
                                 );
                              CFG.core.getCiv(i).isFlagNearest = false;
                           }
                        }
                     }
                  }
               );
            } catch (Exception var3) {
            }
         } else if (loadStepID == 41) {
            RTS.reset();
            CFG.core.disableDrawCivlizationsRegions_Players();
            CFG.mapModesManager.disableAllViews();
            if (CFG.map.getMpS().getCurrSc() < MapScale.STANDARD_SCALE) {
               CFG.map.getMpS().setCurrScale(MapScale.STANDARD_SCALE);
            }

            CFG.EDITOR_ACTIVE_GAMEDATA_TAG = CFG.lang.get("SavedGame");
            CFG.startTheGameData = new Start_The_Game_Data(false);
            CFG.menus.setMenuIDWithoutAnim(View.eSTART_THE_GAME);
         }
      } catch (Exception ex) {
         ex.printStackTrace();
      }

      loadStepID++;
   }
}
