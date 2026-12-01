package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.CitiesManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.Menus.Load.Menu_LoadSave;
import age.of.civilizations2.jakowski.lukasz.Messages.War.Message_War;
import age.of.civilizations2.jakowski.lukasz.Save.SaveGameManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NewGameManager {
   public final void updateDeclareWarAll() {
      if (GameCalendar.AI_AGGRESSIVENESS <= 0.0F) {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            int var10001 = CFG.WAR_CANT_BE_DECLARED_IN_FIRST_X_TURNS + GameCalendar.TURNID;
            CFG.core.getCiv(i).civGD.declareWarCheckNextTurnID = var10001 + 10000;
            CFG.core.getCiv(i).civGD.resumeLookingForRivalAtTurnID = (int)(
               2.0F + (CFG.oR.nextInt(8) + CFG.oR.nextInt(CFG.core.getCivsSize() + 1) / 50.0F) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
            );
            CFG.core.getCiv(i).civGD.resumeLookingForFriendsAtTurnID = (int)(
               2.0F + (CFG.oR.nextInt(8) + CFG.oR.nextInt(CFG.core.getCivsSize() + 1) / 50.0F) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
            );
            CFG.core.getCiv(i).civGD.checkFormCiv_TurnID = 50 + CFG.oR.nextInt(50);
            CFG.core.getCiv(i).civGD.allianceUpdate_TurnID = (int)(26.0F + CFG.oR.nextInt(40) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS));
            CFG.core.getCiv(i).civGD.circledVassals_TurnID = (int)(65.0F + CFG.oR.nextInt(75) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS));
         }
      } else {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            CFG.core.getCiv(i).civGD.declareWarCheckNextTurnID = CFG.WAR_CANT_BE_DECLARED_IN_FIRST_X_TURNS
               + 4
               + (int)((CFG.oR.nextInt(45) + (int)(CFG.oR.nextInt(CFG.core.getCivsSize()) / 30.0F)) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS));
            CFG.core.getCiv(i).civGD.resumeLookingForRivalAtTurnID = (int)(
               2.0F + (CFG.oR.nextInt(8) + CFG.oR.nextInt(CFG.core.getCivsSize() + 1) / 50.0F) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
            );
            CFG.core.getCiv(i).civGD.resumeLookingForFriendsAtTurnID = (int)(
               2.0F + (CFG.oR.nextInt(8) + CFG.oR.nextInt(CFG.core.getCivsSize() + 1) / 50.0F) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
            );
            CFG.core.getCiv(i).civGD.checkFormCiv_TurnID = 50 + CFG.oR.nextInt(50);
            CFG.core.getCiv(i).civGD.allianceUpdate_TurnID = (int)(26.0F + CFG.oR.nextInt(40) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS));
            CFG.core.getCiv(i).civGD.circledVassals_TurnID = (int)(65.0F + CFG.oR.nextInt(75) / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS));
         }
      }
   }

   public final void newGamePrep() {
      GameCalendar.TURNID = 1;
      CFG.PLAYER_TURN_ID = 0;
      GameAction.gameEnded = false;
      CFG.gameAction.battleReports.clear();
      CFG.gameAction.setActiveTurnState(GameAction.TurnStates.INPUT_ORDERS);
      SaveGameManager.saveRequest = false;
      CFG.core.clearMoveUnits_JustDraw_AnotherArmies();
      CFG.menus.setVisibleInGame_Event(false);
      CFG.mapModesManager.disableAllViews();
      CFG.mapModesManager.clearData();
      CFG.mapModesManager = new MapModesManager();
      if (CFG.RANDOM_PLACEMENT || CFG.RANDOM_FILL) {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            CFG.core.getProv(i).resetArmiesAll(0);
         }
      }

      if (!CFG.FILL_THE_MAP) {
         GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = false;
      }

      if (CFG.RANDOM_PLACEMENT) {
         this.randomPlacement();
      }

      if (CFG.RANDOM_FILL) {
         this.randomFill();
      }

      if (!CFG.FILL_THE_MAP) {
         GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = false;
      }

      if (!CFG.RANDOM_FILL && !CFG.RANDOM_PLACEMENT && CFG.FILL_THE_MAP) {
         CFG.core.getGameScenars().loadArmiesData();
      } else {
         CFG.core.getGameScenars().buildProvincePopulationAndEconomy(false, false);
      }

      if (CFG.TOTAL_WARMODE) {
         for (int i = 1; i < CFG.core.getCivsSize() - 1; i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
               for (int a = 0; a < CFG.core.getCiv(i).civNeighbors.civsSize; a++) {
                  if (CFG.core.getCiv(CFG.core.getCiv(i).civNeighbors.civs.get(a).civID).getNumOfProvs() > 0
                     && (
                        CFG.core.getCiv(i).getAlliance() <= 0
                           || CFG.core.getCiv(i).getAlliance() != CFG.core.getCiv(CFG.core.getCiv(i).civNeighbors.civs.get(a).civID).getAlliance()
                     )) {
                     CFG.core.setCivNonAggressionPact(i, CFG.core.getCiv(i).civNeighbors.civs.get(a).civID, 0);
                     CFG.core.setCivRelationOfCivBWar(i, CFG.core.getCiv(i).civNeighbors.civs.get(a).civID, GameValues.gvDiplomacy.RELATION_AT_WAR);
                     CFG.core.setCivRelationOfCivBWar(CFG.core.getCiv(i).civNeighbors.civs.get(a).civID, i, GameValues.gvDiplomacy.RELATION_AT_WAR);
                  }
               }
            }
         }
      }

      CFG.core.sortCivilizationsAZ();
      buildFormableCivilizations();
      if (CFG.SPECTATOR_MODE) {
         newGame_InitPlayers_SpectatorMode();
      } else {
         this.newGame_InitPlayers();
      }

      try {
         if (!CFG.SPECTATOR_MODE) {
            CFG.map.getMpC().centerToProvID(CFG.core.getCiv(CFG.core.getPlayer(0).getCivId()).getCapitalProvID());
         }
      } catch (Exception var3) {
      }

      this.build_StartingBuildings();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).updateNumberOfUnits();
      }

      CFG.map.getMpC().setDisableMovingMap(false);
      if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCapitalProvID() >= 0) {
         CFG.core.setActiveProvID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCapitalProvID());
      }

      CFG.gameAction.updateCivsMovementPoints();
      CFG.gameAction.updateCivsDiploPoints_StartTheGame();

      try {
         CFG.gameAction.updateIsSupplied();
         build_ArmyInAnotherProvince();
         if (CFG.FOG_OF_WAR > 0) {
            if (CFG.FOG_OF_WAR == 2) {
               for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                  CFG.PLAYER_TURN_ID = i;
                  CFG.gameAction.buildFogOfWar(i);
                  CFG.core.getPlayer(i).buildMetProvsAndCivs();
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

         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            CFG.core.getProv(i).updateDrawArmyInProv();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      CFG.gameAction.updateCivsHappiness_AllCivs();
      CFG.gameUpdate.updateProvinceStabilityAllProvinces();
      updateBudgetSpendings();
      CFG.gameUpdate.updateInflationPeakValueAllCivs();
      CFG.gameUpdate.updatePlayableProvinces();
      TechManager.updateAverageTechLevel();
      if (!CFG.TOTAL_WARMODE) {
         this.buildCurrentWars();
      }

      GameManager.sendUncivilizedMessages();
      GameManager.sendTechPointsMessages();
      this.buildAIPersonalities();
      if (CFG.SANDBOX_MODE && !CFG.SPECTATOR_MODE) {
         sandboxMode();
      }

      if (CFG.SANDBOX_MODE_AI) {
         sandboxMode_AI();
      }

      CFG.hreMgr.getHRE().randomNextElections();
      CFG.setActiveCivInfoId(0);
      CFG.map.getMpB().disposeMinimapOfCivilizations();
      CFG.timelapseManager.newGame();
      SaveGameManager.newGame();
      SaveGameManager.gameCanBeContinued = true;
      GameManager.buildFriendlyCivs();
      VictoryManager.checkVictoryConditions();
      CFG.oAI.updateExpand();
      this.updateDeclareWarAll();
      CFG.core.clearPropaganda();
      CFG.core.cleanForeignInvestmentBuild();
      Images.topGoldC = 0;
      Images.updateGold();
   }

   public final void loadGame(int iLoadID) {
      CFG.core.setActiveProvID(-1);
      CFG.core.clearMoveUnits_JustDraw_AnotherArmies();
      CFG.gameAction.setActiveTurnState(GameAction.TurnStates.INPUT_ORDERS);
      GameCalendar.TURNID = 1;
      CFG.PLAYER_TURN_ID = 0;
      GameAction.gameEnded = false;
      CFG.gameAction.battleReports.clear();
      CFG.menus.setVisibleInGame_Event(false);
      CFG.mapModesManager.disableAllViews();
      CFG.mapModesManager.clearData();
      CFG.mapModesManager = new MapModesManager();
      Menu_LoadSave.iLoadID = iLoadID;
      Menu_LoadSave.loadStepID = 0;
      Menu_LoadSave.loadStepID_TEXT = 1;
      Menu_LoadSave.pause = false;
      CFG.menus.setMenuIDWithoutAnim(View.eLOAD_SAVE);
   }

   public static final void build_ArmyInAnotherProvince() {
      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         CFG.core.getProv(i).build_ArmyInAnotherProvince();
      }
   }

   public final void buildAIPersonalities() {
      List<Integer> lUncivilizedCivs = new ArrayList<>();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(i).getIdeology()).CAN_BECOME_CIVILIZED >= 0) {
            lUncivilizedCivs.add(i);
         }
      }

      List<Integer> lUncivilizedSorted = new ArrayList<>();

      while (!lUncivilizedCivs.isEmpty()) {
         int tBestID = 0;

         for (int i = 1; i < lUncivilizedCivs.size(); i++) {
            if (CFG.core.getCiv(lUncivilizedCivs.get(tBestID)).getTechLevel() < CFG.core.getCiv(lUncivilizedCivs.get(i)).getTechLevel()) {
               tBestID = i;
            }
         }

         lUncivilizedSorted.add(lUncivilizedCivs.get(tBestID));
         lUncivilizedCivs.remove(tBestID);
      }

      if (!lUncivilizedSorted.isEmpty()) {
         int top10 = Math.max(1, lUncivilizedSorted.size() / 10);

         for (int i = 0; i < top10 && i < lUncivilizedSorted.size(); i++) {
            CFG.core.getCiv(lUncivilizedSorted.get(i)).UNCIVILIZED_MIGRATE = 55 + CFG.oR.nextInt(45);
            CFG.core.getCiv(lUncivilizedSorted.get(i)).UNCIVILIZED_WILLING_TO_CIVILIZE = 55 + CFG.oR.nextInt(45);
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).setCoreCapitalProvID(CFG.core.getCiv(i).getCapitalProvID());
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).buildCivPersonality_AIAggression();
      }
   }

   public final void buildCurrentWars2() {
      CFG.core.buildWars();
      this.buildCurrentWars();
   }

   public final void buildCurrentWars() {
      for (int i = 1; i < CFG.core.getCivsSize() - 1; i++) {
         for (int j = i + 1; j < CFG.core.getCivsSize(); j++) {
            if ((int)CFG.core.getCivRelationOfCivB(i, j) == GameValues.gvDiplomacy.RELATION_AT_WAR) {
               CFG.core.addWarData(i, j);
               CFG.core.getCiv(i).isAtWarWithCivs.add(j);
               CFG.core.getCiv(j).isAtWarWithCivs.add(i);
               CFG.core.getCiv(i).getCivDiploGD().messageBox.addMessage(new Message_War(j, i));
               CFG.core.getCiv(j).getCivDiploGD().messageBox.addMessage(new Message_War(i, j));
            }
         }
      }
   }

   public final void build_StartingBuildings() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.oAI.getAIStyle(CFG.core.getCiv(i).getAIStyleID()).buildStartingBuildings(i);
      }
   }

   public final void newRandomGamePrep() {
      GameCalendar.TURNID = 1;
      CFG.PLAYER_TURN_ID = 0;
      SaveGameManager.saveRequest = false;
      GameAction.gameEnded = false;
      CFG.gameAction.battleReports.clear();
      CFG.gameAction.setActiveTurnState(GameAction.TurnStates.INPUT_ORDERS);
      CFG.core.clearMoveUnits_JustDraw_AnotherArmies();
      CFG.menus.setVisibleInGame_Event(false);
      CFG.mapModesManager.disableAllViews();
      CFG.mapModesManager.clearData();
      CFG.mapModesManager = new MapModesManager();
      GameCalendar.updateAge();

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         CFG.core.getProv(i).resetArmiesAll(0);
      }

      if (CFG.RANDOM_FILL) {
         this.randomFill();
         CFG.core.getGameScenars().buildProvincePopulationAndEconomy(false, false);
      }

      CFG.core.sortCivilizationsAZ();
      buildFormableCivilizations();

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv()) {
            CFG.core.getProv(i).buildProvinceCore();
         }
      }

      if (CFG.SPECTATOR_MODE) {
         newGame_InitPlayers_SpectatorMode();
      } else {
         this.newGame_InitPlayers();
         CFG.map.getMpC().centerToProvID(CFG.core.getCiv(CFG.core.getPlayer(0).getCivId()).getCapitalProvID());
      }

      this.build_StartingBuildings();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getCapitalProvID() >= 0) {
            CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).updateArmy4(CFG.core.getGameScenars().getScenario_StartingArmyInCapitals());
         }

         CFG.core.getCiv(i).updateNumberOfUnits();
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv() && CFG.core.getProv(i).getWastelandLvl() < 0 && CFG.core.getProv(i).getCivId() == 0) {
            CFG.core.getProv(i).updateArmy4(CFG.randomGameManager.getNeutralArmy());
         }
      }

      CFG.map.getMpC().setDisableMovingMap(false);
      CFG.core.setActiveProvID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCapitalProvID());
      this.buildAIPersonalities();
      GameManager.sendUncivilizedMessages();
      GameManager.sendTechPointsMessages();
      CFG.gameAction.updateCivsMovementPoints();
      CFG.gameAction.updateCivsDiploPoints_StartTheGame();
      CFG.core.buildWastelandLevels();
      CFG.gameAction.updateIsSupplied();
      build_ArmyInAnotherProvince();
      if (CFG.FOG_OF_WAR > 0) {
         if (CFG.FOG_OF_WAR == 2) {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               CFG.PLAYER_TURN_ID = i;
               CFG.gameAction.buildFogOfWar(i);
               CFG.core.getPlayer(i).buildMetProvsAndCivs();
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

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         CFG.core.getProv(i).updateDrawArmyInProv();
      }

      CFG.gameAction.updateCivsHappiness_AllCivs();
      CFG.gameUpdate.updateProvinceStabilityAllProvinces();
      updateBudgetSpendings();
      CFG.gameUpdate.updateInflationPeakValueAllCivs();
      CFG.gameUpdate.updatePlayableProvinces();
      TechManager.updateAverageTechLevel();
      if (CFG.SANDBOX_MODE && !CFG.SPECTATOR_MODE) {
         sandboxMode();
      }

      if (CFG.SANDBOX_MODE_AI) {
         sandboxMode_AI();
      }

      CFG.setActiveCivInfoId(0);
      CitiesManager.buildLevelsOfCities();
      CFG.map.getMpB().disposeMinimapOfCivilizations();
      CFG.timelapseManager.newGame();
      SaveGameManager.newGame();
      SaveGameManager.gameCanBeContinued = true;
      VictoryManager.checkVictoryConditions();
      CFG.oAI.updateExpand();
      this.updateDeclareWarAll();
      CFG.core.clearPropaganda();
      CFG.core.cleanForeignInvestmentBuild();
   }

   public final void updateTrueOwners() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         for (int j = 0; j < CFG.core.getCiv(i).getNumOfProvs(); j++) {
            CFG.core.getProv(CFG.core.getCiv(i).getProvID(j)).setTrueOwnerOfProv(i);
         }
      }
   }

   public static final void updateBudgetSpendings() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.gameUpdate.getBalance_UpdateBudgetPrepare(i);
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.gameUpdate.updateSpendingOfCivID(i, CFG.core.getCiv(i).iBudget);
      }
   }

   public static void sandboxMode() {
      try {
         if (!CFG.SPECTATOR_MODE) {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               if (CFG.core.getPlayer(i).getCivId() > 0 && CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs() > 0 && !CFG.PXSX) {
                  CFG.core
                     .getCiv(CFG.core.getPlayer(i).getCivId())
                     .setGold((long)Math.max(250000 + CFG.BUILD_NUKES_EXTRA_COST, CFG.gameUpdate.getIncome(CFG.core.getPlayer(i).getCivId()) * 50.0F));
                  CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).setMovementPoints(999);
                  CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).setDiploPoints(999);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void sandboxMode_AI() {
      try {
         if (CFG.SPECTATOR_MODE) {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  CFG.core.getCiv(i).setGold((long)Math.max(250000 + CFG.BUILD_NUKES_EXTRA_COST, CFG.gameUpdate.getIncome(i) * 50.0F));
                  CFG.core.getCiv(i).setMovementPoints(999);
                  CFG.core.getCiv(i).setDiploPoints(999);
               }
            }
         } else {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getIsPlayer() && CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  CFG.core.getCiv(i).setGold((long)Math.max(250000 + CFG.BUILD_NUKES_EXTRA_COST, CFG.gameUpdate.getIncome(i) * 50.0F));
                  CFG.core.getCiv(i).setMovementPoints(999);
                  CFG.core.getCiv(i).setDiploPoints(999);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   private final void newGame_InitPlayers() {
      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         if (CFG.core.getPlayer(i).getCivId() <= 0) {
            CFG.core.randomPlayerCivilizations(i);
         }
      }

      for (int i = 0; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).setIsPlayer(false);
      }

      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         if (CFG.core.getPlayer(i).getCivId() > 0) {
            CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).setIsPlayer(true);
         }
      }

      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         CFG.core.getPlayer(i).loadPlayersFlag();
      }
   }

   public static final void newGame_InitPlayers_SpectatorMode() {
      CFG.core.initPlayers();
      CFG.core.getPlayer(0).setCivId(1);
      CFG.FOG_OF_WAR = 0;

      for (int i = 0; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).setIsPlayer(false);
      }

      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         CFG.core.getPlayer(i).loadPlayersFlag();
      }
   }

   public final void randomPlacement() {
      new Random();
      List<Integer> lExistingCivs = new ArrayList<>();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getIsAvailable()) {
            lExistingCivs.add(i);
         }

         CFG.core.getCiv(i).clearProvinces_FillTheMap(false);
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         CFG.core.getProv(i).setCivIdJust(0);
         CFG.core.getProv(i).setIsCapital(false);
         int j = 1;

         while (j < CFG.core.getProv(i).getCivsSize()) {
            CFG.core.getProv(i).removeArmy(j);
         }
      }

      for (int i = 0; i < lExistingCivs.size(); i++) {
         this.findRandomCapital(lExistingCivs.get(i));
      }

      if (!CFG.RANDOM_FILL) {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            for (int j = 0; j < CFG.core.getProv(i).getProvinceBordersLandByLandSize(); j++) {
               CFG.core.getProv(i).getProvBordersLandByLand().get(j).setIsCivilizationBorder(false, i);
            }
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).updateProvinceBorder();
      }

      for (int i = 0; i < lExistingCivs.size(); i++) {
         CFG.core.getCiv(lExistingCivs.get(i)).addProv(CFG.core.getCiv(lExistingCivs.get(i)).getCapitalProvID());
      }
   }

   public final void findRandomCapital(int nCivID) {
      try {
         int tempCapitalID = 0;
         int iNumOfItterations = 0;

         while (true) {
            tempCapitalID = this.getRandomLandProvinceID();
            if (!CFG.core.getProv(tempCapitalID).isCapital()) {
               boolean found = true;

               for (int i = 0; i < CFG.core.getProv(tempCapitalID).getNeighProvincesSize(); i++) {
                  if (CFG.core.getProv(CFG.core.getProv(tempCapitalID).getNeighProvinces(i)).isCapital()) {
                     found = false;
                     break;
                  }
               }

               if (found) {
                  CFG.core.getCiv(nCivID).setCapitalProvID(tempCapitalID);
                  CFG.core.getProv(tempCapitalID).setCivId_LoadScenario(nCivID);
                  CFG.core.getProv(tempCapitalID).setIsCapital(true);
                  break;
               }
            }

            if (++iNumOfItterations > 100) {
               for (int i = 0; i < CFG.core.getProvinSize(); i++) {
                  if (!CFG.core.getProv(i).getSeaProv() && !CFG.core.getProv(i).isCapital() && CFG.core.getProv(i).getWastelandLvl() < 0) {
                     CFG.core.getCiv(nCivID).setCapitalProvID(i);
                     CFG.core.getProv(i).setCivId_LoadScenario(nCivID);
                     CFG.core.getProv(i).setIsCapital(true);
                     break;
                  }
               }

               return;
            }
         }
      } catch (StackOverflowError ex) {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            if (!CFG.core.getProv(i).getSeaProv() && !CFG.core.getProv(i).isCapital() && CFG.core.getProv(i).getWastelandLvl() < 0) {
               CFG.core.getCiv(nCivID).setCapitalProvID(i);
               CFG.core.getProv(i).setCivId_LoadScenario(nCivID);
               CFG.core.getProv(i).setIsCapital(true);
               break;
            }
         }
      }
   }

   private final int getRandomLandProvinceID() {
      int tID = CFG.oR.nextInt(CFG.core.getProvinSize());
      return !CFG.core.getProv(tID).getSeaProv() && CFG.core.getProv(tID).getWastelandLvl() < 0 ? tID : this.getRandomLandProvinceID();
   }

   public final void randomFill() {
      List<Integer> lLandProvinces = new ArrayList<>();
      List<Integer> lWas = new ArrayList<>();

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv() && !CFG.core.getProv(i).isCapital() && CFG.core.getProv(i).getWastelandLvl() < 0) {
            lLandProvinces.add(i);
            lWas.add(0);
            CFG.core.getProv(i).setCivId(0, false, false);
            int j = 1;

            while (j < CFG.core.getProv(i).getCivsSize()) {
               CFG.core.getProv(i).removeArmy(j);
            }
         }
      }

      int tProvinceID = 0;
      int tCivID = 0;
      List<Integer> lExistingCivs = new ArrayList<>();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getIsAvailable()) {
            lExistingCivs.add(i);
         }
      }

      Random oR = new Random();
      List<Integer> lNeighCivs = new ArrayList<>();

      while (!lLandProvinces.isEmpty()) {
         tProvinceID = oR.nextInt(lLandProvinces.size());
         lNeighCivs.clear();

         for (int i = 0; i < CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighProvincesSize(); i++) {
            if (CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighProvinces(i)).getCivId() != 0) {
               lNeighCivs.add(CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighProvinces(i)).getCivId());
               lNeighCivs.add(CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighProvinces(i)).getCivId());
               if (CFG.core.getCiv(CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighProvinces(i)).getCivId()).getCapitalProvID()
                  == lLandProvinces.get(tProvinceID)) {
                  for (int u = 0;
                     u
                        < 5
                           + 30
                              / CFG.core
                                 .getCiv(CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighProvinces(i)).getCivId())
                                 .getNumOfProvs()
                           + (CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighProvinces(i)).isCapital() ? 60 : 0);
                     u++
                  ) {
                     lNeighCivs.add(CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighProvinces(i)).getCivId());
                  }
               }
            }
         }

         for (int i = 0; i < CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighSeaProvincesSize(); i++) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighSeaProvinces(i)).getNeighProvincesSize(); j++) {
               if (CFG.core
                        .getProv(CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighSeaProvinces(i)).getNeighProvinces(j))
                        .getCivId()
                     != 0
                  && !CFG.core
                     .getProv(CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighSeaProvinces(i)).getNeighProvinces(j))
                     .getSeaProv()) {
                  lNeighCivs.add(
                     CFG.core
                        .getProv(CFG.core.getProv(CFG.core.getProv(lLandProvinces.get(tProvinceID)).getNeighSeaProvinces(i)).getNeighProvinces(j))
                        .getCivId()
                  );
               }
            }
         }

         if (lNeighCivs.isEmpty()) {
            if (lWas.get(tProvinceID) <= 4) {
               lWas.set(tProvinceID, lWas.get(tProvinceID) + 1);
               continue;
            }

            tCivID = lExistingCivs.get(oR.nextInt(lExistingCivs.size()));
         } else {
            tCivID = lNeighCivs.get(oR.nextInt(lNeighCivs.size()));
         }

         CFG.core.getProv(lLandProvinces.get(tProvinceID)).setCivId(tCivID, false, false);
         lLandProvinces.remove(tProvinceID);
         lWas.remove(tProvinceID);
      }

      boolean changeOwner = true;

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv()
            && !CFG.core.getProv(i).isCapital()
            && CFG.core.getProv(i).getWastelandLvl() < 0
            && CFG.core.getProv(i).getNeighProvincesSize() > 0) {
            changeOwner = true;

            for (int j = 0; j < CFG.core.getProv(i).getNeighProvincesSize(); j++) {
               if (CFG.core.getProv(i).getCivId() == CFG.core.getProv(CFG.core.getProv(i).getNeighProvinces(j)).getCivId()) {
                  changeOwner = false;
                  break;
               }

               if (CFG.core.getProv(CFG.core.getProv(i).getNeighProvinces(0)).getCivId()
                  != CFG.core.getProv(CFG.core.getProv(i).getNeighProvinces(j)).getCivId()) {
                  changeOwner = false;
                  break;
               }
            }

            if (changeOwner) {
               CFG.core.getProv(i).setCivId(CFG.core.getProv(CFG.core.getProv(i).getNeighProvinces(0)).getCivId(), false, false);
            }
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getCapitalProvID() < 0) {
            CFG.core.getCiv(i).setCapitalProvID(CFG.core.getCiv(i).getProvID(0));
         }
      }

      this.updateTrueOwners();
      CFG.core.buildCivilizationsRegions();
   }

   public static final void buildFormableCivilizations() {
      List<String> tempTags = new ArrayList<>();

      try {
         if (CFG.readLocalFiles()) {
            try {
               FileHandle tempFileT2 = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + "Age_of_Civilizations");
               String tempT2 = tempFileT2.readString();
               String[] tagsSPLITED2 = tempT2.split(";");
               int i = 0;

               for (int iSize = tagsSPLITED2.length; i < iSize; i++) {
                  tempTags.add(tagsSPLITED2[i]);
               }
            } catch (GdxRuntimeException var12) {
            }

            try {
               FileHandle tempFileT2 = Gdx.files.internal("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + "Age_of_Civilizations");
               String tempT2 = tempFileT2.readString();
               String[] tagsSPLITED2 = tempT2.split(";");
               int i = 0;

               for (int iSize = tagsSPLITED2.length; i < iSize; i++) {
                  if (!tempTags.contains(tagsSPLITED2[i])) {
                     tempTags.add(tagsSPLITED2[i]);
                  }
               }
            } catch (GdxRuntimeException var11) {
            }

            try {
               FileHandle tempFileT = Gdx.files.local("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + "Age_of_Civilizations");
               String tempT = tempFileT.readString();
               String[] tagsSPLITED = tempT.split(";");
               int i = 0;

               for (int iSize = tagsSPLITED.length; i < iSize; i++) {
                  boolean add = true;

                  for (int j = 0; j < tempTags.size(); j++) {
                     if (tagsSPLITED[i].equals(tempTags.get(j))) {
                        add = false;
                     }
                  }

                  if (add) {
                     tempTags.add(tagsSPLITED[i]);
                  }
               }
            } catch (GdxRuntimeException var10) {
            }
         } else {
            FileHandle tempFileT = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + "Age_of_Civilizations");
            String tempT = tempFileT.readString();
            String[] tagsSPLITED = tempT.split(";");
            int i = 0;

            for (int iSize = tagsSPLITED.length; i < iSize; i++) {
               tempTags.add(tagsSPLITED[i]);
            }
         }
      } catch (GdxRuntimeException var13) {
      }

      for (int i = tempTags.size() - 1; i >= 0; i--) {
         try {
            try {
               FileHandle file = Gdx.files.local("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + tempTags.get(i));
               CFG.formableCivs_GameData = (FormableCivs_GameData)CFG.deserialize(file.readBytes());
            } catch (GdxRuntimeException ex) {
               FileHandle file = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + tempTags.get(i));
               CFG.formableCivs_GameData = (FormableCivs_GameData)CFG.deserialize(file.readBytes());
            }

            if (CFG.formableCivs_GameData != null) {
               for (int j = CFG.formableCivs_GameData.getClaimantsSize() - 1; j >= 0; j--) {
                  for (int k = 1; k < CFG.core.getCivsSize(); k++) {
                     if (CFG.core.getCiv(k).getCivTag().equals(CFG.formableCivs_GameData.getClaimant(j))
                        || CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(k).getCivTag()).equals(CFG.formableCivs_GameData.getClaimant(j))
                           && !CFG.core.getCiv(k).getCivTag().equals(CFG.formableCivs_GameData.getFormableCivTag())) {
                        CFG.core.getCiv(k).addTagsCanForm(CFG.formableCivs_GameData.getFormableCivTag());
                     }
                  }
               }
            }
         } catch (Exception var9) {
         }

         CFG.formableCivs_GameData.clearProvinces();
         CFG.formableCivs_GameData = null;
      }
   }

   public final void updateFormableCivilizations(int nCivID) {
      List<String> tempTags = new ArrayList<>();

      try {
         if (CFG.readLocalFiles()) {
            try {
               FileHandle tempFileT2 = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + "Age_of_Civilizations");
               String tempT2 = tempFileT2.readString();
               String[] tagsSPLITED2 = tempT2.split(";");
               int i = 0;

               for (int iSize = tagsSPLITED2.length; i < iSize; i++) {
                  tempTags.add(tagsSPLITED2[i]);
               }
            } catch (GdxRuntimeException var14) {
            }

            try {
               FileHandle tempFileT2 = Gdx.files.internal("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + "Age_of_Civilizations");
               String tempT2 = tempFileT2.readString();
               String[] tagsSPLITED2 = tempT2.split(";");
               int i = 0;

               for (int iSize = tagsSPLITED2.length; i < iSize; i++) {
                  if (!tempTags.contains(tagsSPLITED2[i])) {
                     tempTags.add(tagsSPLITED2[i]);
                  }
               }
            } catch (GdxRuntimeException var13) {
            }

            try {
               FileHandle tempFileT = Gdx.files.local("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + "Age_of_Civilizations");
               String tempT = tempFileT.readString();
               String[] tagsSPLITED = tempT.split(";");
               int i = 0;

               for (int iSize = tagsSPLITED.length; i < iSize; i++) {
                  boolean add = true;

                  for (int j = 0; j < tempTags.size(); j++) {
                     if (tagsSPLITED[i].equals(tempTags.get(j))) {
                        add = false;
                     }
                  }

                  if (add) {
                     tempTags.add(tagsSPLITED[i]);
                  }
               }
            } catch (GdxRuntimeException var12) {
            }
         } else {
            FileHandle tempFileT = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + "Age_of_Civilizations");
            String tempT = tempFileT.readString();
            String[] tagsSPLITED = tempT.split(";");
            int i = 0;

            for (int iSize = tagsSPLITED.length; i < iSize; i++) {
               tempTags.add(tagsSPLITED[i]);
            }
         }
      } catch (GdxRuntimeException var15) {
      }

      CFG.core.getCiv(nCivID).clearTagsCanForm();
      int i = 0;

      for (int iSize = tempTags.size(); i < iSize; i++) {
         try {
            try {
               FileHandle file = Gdx.files.local("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + tempTags.get(i));
               CFG.formableCivs_GameData = (FormableCivs_GameData)CFG.deserialize(file.readBytes());
            } catch (GdxRuntimeException ex) {
               FileHandle file = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "formable_civs/" + tempTags.get(i));
               CFG.formableCivs_GameData = (FormableCivs_GameData)CFG.deserialize(file.readBytes());
            }

            if (CFG.formableCivs_GameData != null) {
               for (int j = CFG.formableCivs_GameData.getClaimantsSize() - 1; j >= 0; j--) {
                  if (CFG.core.getCiv(nCivID).getCivTag().equals(CFG.formableCivs_GameData.getClaimant(j))
                     || CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag()).equals(CFG.formableCivs_GameData.getClaimant(j))
                        && !CFG.core.getCiv(nCivID).getCivTag().equals(CFG.formableCivs_GameData.getFormableCivTag())) {
                     CFG.core.getCiv(nCivID).addTagsCanForm(CFG.formableCivs_GameData.getFormableCivTag());
                  }
               }
            }
         } catch (Exception var11) {
         }

         CFG.formableCivs_GameData.clearProvinces();
         CFG.formableCivs_GameData = null;
      }
   }
}
