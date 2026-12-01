package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Festivals.Festival;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.CitiesManager;
import age.of.civilizations2.jakowski.lukasz.Menus.ZRest.Menu_InGame_2;
import age.of.civilizations2.jakowski.lukasz.Messages.Message_MigrationComplete;
import age.of.civilizations2.jakowski.lukasz.Messages.Civilization.Message_MilitaryExpPoints;
import age.of.civilizations2.jakowski.lukasz.Messages.DefensivePact.Response.Message_DefensivePact_Expired;
import age.of.civilizations2.jakowski.lukasz.Messages.Guarantee.Message_IndependenceFrom_Expired;
import age.of.civilizations2.jakowski.lukasz.Messages.Guarantee.Message_Independence_Expired;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_GoodsLow;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_InvestmentsLow;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_RelocateCapital;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_TechPoints;
import age.of.civilizations2.jakowski.lukasz.Messages.Invest.Message_InvestBuildDoneForeign;
import age.of.civilizations2.jakowski.lukasz.Messages.Invest.Message_InvestDoneForeign;
import age.of.civilizations2.jakowski.lukasz.Messages.MilitaryAccess.Message_MilitaryAccess_ExpireSoon;
import age.of.civilizations2.jakowski.lukasz.Messages.MilitaryAccess.Message_MilitaryAccess_Expired;
import age.of.civilizations2.jakowski.lukasz.Messages.NonAggression.Message_NonAggressionPact_Expired;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.Message_ProvincesOccupiedNotAtWar_LostControl;
import age.of.civilizations2.jakowski.lukasz.Messages.Relations.Summit.Message_SummitIsOver;
import age.of.civilizations2.jakowski.lukasz.Messages.Relations.Vassal.Message_VassalHighLiberty;
import age.of.civilizations2.jakowski.lukasz.Messages.Truce.Message_Truce_Expired;
import age.of.civilizations2.jakowski.lukasz.Messages.War.Message_War;
import age.of.civilizations2.jakowski.lukasz.Save.SaveGameManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public class NewTurn extends Thread {
   private static long tempTime;
   private static long tempTimeTotal;
   public static float ageRiskModifier = 1.0F;
   public static float ageDevMod = 1.0F;
   public static List<PopulationGrowth> tempCivs = new ArrayList<>();
   public static List<Float> happinessChange_ByTaxation = new ArrayList<>();
   public static List<Float> happinessChange_ByTaxation_Occupied = new ArrayList<>();
   public static List<Float> goodsUpdate = new ArrayList<>();
   public static List<Float> devUpdate = new ArrayList<>();
   public static List<Float> ecoUpdate = new ArrayList<>();

   @Override
   public void run() {
      doAction();
   }

   public static void checkOccupiedProvincesIfAreAtWar() {
      if (GameCalendar.TURNID % GameValues.gvProvince.TURNS_BETWEEN_RETURNING_PEACEFUL_OCCUPIED_PROVINCES == 0) {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            if (!CFG.core.getProv(i).getSeaProv()
               && CFG.core.getProv(i).getWastelandLvl() < 0
               && CFG.core.getProv(i).isOccupied()
               && CFG.core.getCiv(CFG.core.getProv(i).getCivId()).getIdeology() != CFG.ideologiesMgr.REBELS_ID
               && !CFG.core.getCivsAtWar(CFG.core.getProv(i).getCivId(), CFG.core.getProv(i).getTrueOwnerOfProv())
               && !CFG.core.getCiv(CFG.core.getProv(i).getCivId()).civGD.civPlans.isPreparingForTheWar(CFG.core.getProv(i).getTrueOwnerOfProv())
               && !CFG.core.getCiv(CFG.core.getProv(i).getTrueOwnerOfProv()).civGD.civPlans.isPreparingForTheWar(CFG.core.getProv(i).getCivId())) {
               if (CFG.core.getCiv(CFG.core.getProv(i).getCivId()).getIsPlayer()) {
                  CFG.core
                     .getCiv(CFG.core.getProv(i).getCivId())
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(new Message_ProvincesOccupiedNotAtWar_LostControl(CFG.core.getProv(i).getTrueOwnerOfProv(), i));
               }

               int tempArmy0 = CFG.core.getProv(i).getArmyID(0);
               int tempCiv0 = CFG.core.getProv(i).getCivId();
               int tempArmyNewOwner = CFG.core.getProv(i).getArmyCivID1(CFG.core.getProv(i).getTrueOwnerOfProv());
               CFG.core.getProv(i).updateArmy4(0);
               CFG.core.getProv(i).setCivId(CFG.core.getProv(i).getTrueOwnerOfProv(), false);
               CFG.core.getProv(i).updateArmy4(tempCiv0, tempArmy0);
               CFG.core.getProv(i).updateArmy4(CFG.core.getProv(i).getTrueOwnerOfProv(), tempArmyNewOwner);
               List<Integer> tempCivsLostAccess = new ArrayList<>();

               for (int j = 0; j < CFG.core.getProv(i).getCivsSize(); j++) {
                  tempCivsLostAccess.add(CFG.core.getProv(i).getCivId(j));
               }

               for (int j = 0; j < tempCivsLostAccess.size(); j++) {
                  if (CFG.core.getCiv(tempCivsLostAccess.get(j)).getPuppetOfCiv() != CFG.core.getProv(i).getTrueOwnerOfProv()
                     && CFG.core.getCiv(CFG.core.getProv(i).getTrueOwnerOfProv()).getPuppetOfCiv() != tempCivsLostAccess.get(j)
                     && (
                        CFG.core.getCiv(tempCivsLostAccess.get(j)).getAlliance() <= 0
                           || CFG.core.getCiv(tempCivsLostAccess.get(j)).getAlliance()
                              != CFG.core.getCiv(CFG.core.getProv(i).getTrueOwnerOfProv()).getAlliance()
                     )
                     && CFG.core.getMilitaryAccess(tempCivsLostAccess.get(j), CFG.core.getProv(i).getTrueOwnerOfProv()) <= 0) {
                     CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivsLostAccess.get(j), i);
                  }
               }
            }
         }
      }
   }

   public static final void doAction() {
      try {
         CFG.gameUpdate.updateCivs_Money();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            Civilization civI = CFG.core.getCiv(i);
            civI.runFestivals();
            civI.runInvests_Development();
            civI.runInvests();
            civI.runAssimilates();
            civI.runWarReparations();
         }

         CFG.plagueManager.runPlagues();
         updateCapitulation();
         checkOccupiedProvincesIfAreAtWar();
         updateGameData();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            CFG.core.getCiv(i).getCivDiploGD().messageBox.updateNextTurn(i);
         }

         CFG.gameAction.updateCivsMovementPoints();
         CFG.gameAction.updateCivsDiploPoints();
         updateDiplomacy();
         if (GameValues.gvUpdate.USE_OLD_CIV_HAPPINESS_UPDATE) {
            CFG.gameAction.updateCivsHappiness_AllCivs();
         } else {
            CFG.gameAction.updateCivsHappiness_New();
         }

         if (GameValues.gvUpdate.USE_OLD_PROVINCE_STABILITY_UPDATE) {
            CFG.gameUpdate.updateProvinceStabilityAllProvinces();
         } else {
            CFG.gameUpdate.updatePrvStability();
         }

         CFG.gameUpdate.updateInflationPeakValueAllCivs();
         GameCalendar.updateDateNextTurn();
         updateBuildingsConstruction();
         updateWarWeariness();
         updateForeignInvests();
         updateForeignBuildInvests();
         updateDiplomaticSummits();
         updatePropaganda();
         updateSanctions();
         updateLibertyDesireMessages();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
               for (int j = CFG.core.getCiv(i).provincesWithLowStability.size() - 1; j >= 0; j--) {
                  if (CFG.core.getProv(CFG.core.getCiv(i).provincesWithLowStability.get(j)).getProviStability()
                        < GameValues.gvRebels.RISE_REVOLT_RISK_IN_PROVINCE_IF_STABILITY_BELOW
                     && !CFG.core.getProv(CFG.core.getCiv(i).provincesWithLowStability.get(j)).isOccupied()
                     && CFG.core.getProv(CFG.core.getCiv(i).provincesWithLowStability.get(j)).getRevRisk() < 0.55F) {
                     CFG.core
                        .getProv(CFG.core.getCiv(i).provincesWithLowStability.get(j))
                        .setRevRisk(
                           CFG.core.getProv(CFG.core.getCiv(i).provincesWithLowStability.get(j)).getRevRisk()
                              + ageRiskModifier
                                 * (
                                    GameValues.gvRebels.RISE_REVOLT_RISK_IN_PROVINCE_IF_STABILITY_BELOW
                                       - CFG.core.getProv(CFG.core.getCiv(i).provincesWithLowStability.get(j)).getProviStability()
                                 )
                                 * 0.0155F
                        );
                  }
               }
            }
         }

         if (!CFG.SPECTATOR_MODE) {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               try {
                  if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs() > 0) {
                     CFG.core.getPlayer(i).statsCiv.setTurns(CFG.core.getPlayer(i).statsCiv.getTurns() + 1);
                  }
               } catch (NullPointerException ex) {
                  CFG.core.getPlayer(i).tryLoadStats();
               }
            }
         }

         try {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core.getCiv(i).updateBonuses();
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core.getCiv(i).updateGift_Received();
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            GameManager.updateGoldenAge();
            GameManager.sendUncivilizedMessages();
            GameManager.sendLowHappiness();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         if (!CFG.SPECTATOR_MODE) {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs() > 0) {
                  for (int j = CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.civPlans.iWarPrepsSize - 1; j >= 0; j--) {
                     if (--CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.civPlans.warPreps.get(j).iNumOfTurnsLeft <= 0) {
                        int tOnCivID = CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.civPlans.warPreps.get(j).onCivID;
                        CFG.core
                           .declareWar(
                              CFG.core.getPlayer(i).getCivId(), CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.civPlans.warPreps.get(j).onCivID, false
                           );
                        CFG.core
                           .getCiv(CFG.core.getPlayer(i).getCivId())
                           .civGD
                           .civDiploGD
                           .messageBox
                           .addMessage(new Message_War(tOnCivID, CFG.core.getPlayer(i).getCivId()));

                        try {
                           CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.civPlans.warPreps.remove(j);
                           CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.civPlans.iWarPrepsSize = CFG.core
                              .getCiv(CFG.core.getPlayer(i).getCivId())
                              .civGD
                              .civPlans
                              .warPreps
                              .size();
                        } catch (Exception var16) {
                        }
                     }
                  }

                  if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCapitalProvID() < 0
                     || CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCapitalProvID()).getCivId() != CFG.core.getPlayer(i).getCivId()
                        && !CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCapitalProvID()).isOccupied()) {
                     CFG.core
                        .getCiv(CFG.core.getPlayer(i).getCivId())
                        .civGD
                        .civDiploGD
                        .messageBox
                        .addMessage(new Message_RelocateCapital(CFG.core.getPlayer(i).getCivId()));
                  }
               }
            }
         }

         CFG.gameAction.updateHRE_Elections();
         if (CFG.SANDBOX_MODE && !CFG.SPECTATOR_MODE) {
            NewGameManager.sandboxMode();
         }

         if (CFG.SANDBOX_MODE_AI) {
            NewGameManager.sandboxMode_AI();
         }

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            CFG.core.getCiv(i).getCivDiploGD().updateEmbassyClosed();
            CFG.core.getCiv(i).getCivDiploGD().runImproveRelations(i);
         }

         CFG.gameAction.updateRelations();
         Core.updateOverInvestment();
         GameManager.checkCivsHatedCivilizations_IfStillExists();
         GameManager.updatePlayersFriendlyCivs();
         GameManager.updateSpies();

         for (int i = 0; i < CFG.core.getWarsSize(); i++) {
            CFG.core.getWar(i).iLastFight_InTurns++;
         }

         updateProvinceVolunteerArmySent();

         try {
            migr();
            GameN.updateLeaderDeath();
         } catch (Exception var15) {
         }

         try {
            updateAlliances();
            updateVassals();
         } catch (Exception var14) {
         }

         SaveGameManager.iTurnsSinceLastSave++;
         if (SaveGameManager.gameWillBeSavedInThisTurn()) {
            SaveGameManager.trySaveGame();
         } else {
            doAction_End();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } finally {
         CFG.menus.getInGameProvInfo().getMenuElem(0).setClickable(true);
         Menu_InGame_2.TIME_CONTINUE = System.currentTimeMillis();
      }
   }

   public static final void migr() {
      try {
         for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
            if (!CFG.core.getPlayer(i).playerGD.migrationF.isEmpty()) {
               for (int j = CFG.core.getPlayer(i).playerGD.migrationF.size() - 1; j >= 0; j--) {
                  int civ = CFG.core.getPlayer(i).playerGD.migrationF.get(j);
                  boolean remove = true;

                  for (int k = 0; k < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumOfProvs(); k++) {
                     if (!CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k)).isOccupied()) {
                        for (int o = CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k)).getPop().getNatsSize()
                              - 1;
                           o >= 0;
                           o--
                        ) {
                           if (CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k)).getPop().getCivID(o) == civ) {
                              int maxPop = CFG.core
                                 .getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k))
                                 .getPop()
                                 .getPopulationID(o);
                              if (maxPop > 0) {
                                 int popTM = (int)Math.min(
                                    maxPop, Math.max(GameValues.gvPopRelocate.MIGRATE_MIN, maxPop * GameValues.gvPopRelocate.MIGRATE_PERC)
                                 );
                                 float perc = (float)popTM
                                    / CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k)).getPop().getPops();
                                 CFG.core
                                    .getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k))
                                    .setEco(
                                       (int)(
                                          CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k)).getEco()
                                             * (1.0F - perc * GameValues.gvPopRelocate.MIGRATE_ECO_MODIFIER)
                                       )
                                    );
                                 CFG.core
                                    .getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k))
                                    .setRevRisk(
                                       CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k)).getRevRisk()
                                          + perc * GameValues.gvPopRelocate.MIGRATE_REV_RISK_MODIFIER
                                    );
                                 CFG.core
                                    .getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k))
                                    .getPop()
                                    .setPopulationOfCivID(
                                       civ,
                                       CFG.core
                                             .getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(k))
                                             .getPop()
                                             .getPopulationID(o)
                                          - popTM
                                    );
                                 if (CFG.core.getCiv(civ).getNumOfProvs() > 0) {
                                    int toPr = CFG.core.getCiv(civ).getProvID(CFG.oR.nextInt(CFG.core.getCiv(civ).getNumOfProvs()));
                                    CFG.core
                                       .getProv(toPr)
                                       .getPop()
                                       .setPopulationOfCivID(civ, CFG.core.getProv(toPr).getPop().getPopulationOfCivID(civ) + popTM);
                                 } else {
                                    for (int y = 0; y < 25; y++) {
                                       int rand = CFG.oR.nextInt(CFG.core.getProvinSize());
                                       if (!CFG.core.getProv(rand).getSeaProv() && CFG.core.getProv(rand).getWastelandLvl() < 0) {
                                          CFG.core
                                             .getProv(rand)
                                             .getPop()
                                             .setPopulationOfCivID(civ, CFG.core.getProv(rand).getPop().getPopulationOfCivID(civ) + popTM);
                                          break;
                                       }
                                    }
                                 }

                                 remove = false;
                              }
                           }
                        }
                     }
                  }

                  if (remove) {
                     CFG.core
                        .getCiv(CFG.core.getPlayer(i).getCivId())
                        .getCivDiploGD()
                        .messageBox
                        .addMessage(new Message_MigrationComplete(CFG.core.getPlayer(i).playerGD.migrationF.get(j)));
                     CFG.core.getPlayer(i).playerGD.migrationF.remove(j);
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final void doAction_End() {
      try {
         tempTime = System.nanoTime();

         for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
            CFG.core.getPlayer(CFG.PLAYER_TURN_ID).setNoOrders(true);
         }

         CFG.gameAction.moveRegroupArmy();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getUpdateRegions()) {
               Core.addSimpleTask(new Core.SimpleTask("buildCivilizationRegions" + i, i) {
                  @Override
                  public void update() {
                     try {
                        CFG.core.getCiv(this.id).setUpdateRegions(false);
                        CFG.core.buildCivilizationRegions(this.id);
                        CFG.core.getCiv(this.id).uFOL = true;
                     } catch (Exception var2) {
                     }
                  }
               });
               Core.addSimpleTask(new Core.SimpleTask("buildNeighbors" + i, i) {
                  @Override
                  public void update() {
                     try {
                        CFG.core.getCiv(this.id).civNeighbors.buildNeighbors(this.id);
                        CFG.core.getCiv(this.id).uFOL = true;
                     } catch (Exception var2) {
                     }
                  }
               });
            }
         }

         CFG.gameAction.updateIsSupplied();
         CFG.eventsManager.runEvents();
         GameCalendar.TURNS_SINCE_LAST_WAR++;
         if (GameCalendar.TURNID % GameValues.gvUpdate.REBUILD_CIV_RANK_SCORES_EVERY_X_TURNS == 0) {
            CFG.gameAction.buildRank_Score();
         }

         CFG.historyManager.addNewTurn();
         CFG.timelapseManager.newTurn();
         CitiesManager.updateCities();
         CFG.gameAction.checkGameEnd();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } finally {
         CFG.menus.getInGameProvInfo().getMenuElem(0).setClickable(true);
         Menu_InGame_2.TIME_CONTINUE = System.currentTimeMillis();
      }

      try {
         CFG.oAI.updateFOL();
      } catch (Exception var5) {
      }
   }

   public static void updateNukes() {
      try {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (!CFG.core.getCiv(i).civGD.nukesConstruction.isEmpty()) {
               for (int a = CFG.core.getCiv(i).civGD.nukesConstruction.size() - 1; a >= 0; a--) {
                  CFG.core.getCiv(i).civGD.nukesConstruction.set(a, CFG.core.getCiv(i).civGD.nukesConstruction.get(a) - 1);
                  if (CFG.core.getCiv(i).civGD.nukesConstruction.get(a) <= 0) {
                     CFG.core.getCiv(i).civGD.nukesConstruction.remove(a);
                     CFG.core.getCiv(i).civGD.iNukes++;
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static int getUpdateGameData_PopulationGrowth(int civID) {
      int out = 0;

      try {
         float civGoodsUpdate = getGoodsUpdate(civID);
         float modifiedStartingPop = CFG.core.getGameScenars().getScenario_StartingPopulation()
            * GameValues.gvEconomy.POPULATION_GROWTH_STARTING_POPULATION_MODIFIER;

         for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
            Province province = CFG.core.getProv(CFG.core.getCiv(civID).getProvID(i));
            float tempPopGrowth = province.getPop().getPops()
               * (
                  GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE
                     + (
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
                              < CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
                           ? CFG.oR.nextInt(GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE_GOODS_SPENDING_BELOW_RANDOM_100_MAX) / 100.0F
                           : GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE_GOODS_SPENDING_OVER
                     )
               )
               * civGoodsUpdate
               * (
                  (
                        GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_GROWTH_RATE_BASE
                           + province.getGrowthRate_Pop_WithFarm_WithTerrain()
                           + CFG.core.getCiv(province.getCivId()).getModifier_PopGrowth()
                     )
                     * GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_GROWTH_RATE_MODIFIER
               )
               * (
                  1.0F
                     + province.getDeveLvl() * GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_DEVELOPMENT_MODIFIER
                     + CFG.core.getGameScenars().getScenario_PopulationGrowthRate_Modifier()
               )
               * GameCalendar.GAME_SPEED;
            if (tempPopGrowth > 0.0F) {
               if (province.getPop().getPops() < modifiedStartingPop * province.getGrowthRate_Pop()) {
                  tempPopGrowth += CFG.core.getGameScenars().getScenario_StartingPopulation()
                     * (
                        GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_BASE
                           * (1.0F - (float)province.getPop().getPops() / CFG.core.getGameScenars().getScenario_StartingPopulation())
                     )
                     * province.getGrowthRate_Pop()
                     * Math.min(
                        province.getDeveLvl() * GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_DEVELOPMENT_MODIFIER,
                        GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_DEVELOPMENT_MODIFIER_LIMIT
                     );
               }

               tempPopGrowth = 1.0F
                  + tempPopGrowth
                     * Math.max(
                        GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_STARTING_POPULATION_MIN,
                        1.0F
                           - 0.4F
                              * province.getPop().getPops()
                              / (
                                 CFG.core.getGameScenars().getScenario_StartingPopulation()
                                    * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_STARTING_POPULATION_MODIFIER
                              )
                     );
               if (tempPopGrowth > 0.0F) {
                  tempPopGrowth = tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_BASE_PERC
                     + CFG.oR
                           .nextInt(
                              Math.max(
                                 (int)(tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_PERC * 100.0F),
                                 GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_MIN_VALUE
                              )
                           )
                        / 100.0F
                     - CFG.oR
                           .nextInt(Math.max((int)(tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_NEGATIVE_PERC * 100.0F), 1))
                        / 100.0F;
               }
            }

            tempPopGrowth *= CFG.POPULATION_GROWTH_RATE;
            if (tempPopGrowth > GameValues.gvPopulationGrowth.POP_GROWTH_LIMIT_PER_TURN) {
               tempPopGrowth = GameValues.gvPopulationGrowth.POP_GROWTH_LIMIT_PER_TURN;
            }

            out += (int)tempPopGrowth;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return out;
   }

   public static int getUpdateGameData_PopulationGrowth_WithoutRandom(int civID) {
      int out = 0;

      try {
         float civGoodsUpdate = getGoodsUpdate(civID);
         float modifiedStartingPop = CFG.core.getGameScenars().getScenario_StartingPopulation()
            * GameValues.gvEconomy.POPULATION_GROWTH_STARTING_POPULATION_MODIFIER;
         float randomModifier = GameValues.gvPopulationGrowth.POP_GROWTH_BUDGET_TEXT_RANDOM_MODIFIER;

         for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
            Province province = CFG.core.getProv(CFG.core.getCiv(civID).getProvID(i));
            float tempPopGrowth = province.getPop().getPops()
               * (
                  GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE
                     + (
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
                              < CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
                           ? GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE_GOODS_SPENDING_BELOW_RANDOM_100_MAX * randomModifier / 100.0F
                           : GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE_GOODS_SPENDING_OVER
                     )
               )
               * civGoodsUpdate
               * (
                  (
                        GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_GROWTH_RATE_BASE
                           + province.getGrowthRate_Pop_WithFarm_WithTerrain()
                           + CFG.core.getCiv(province.getCivId()).getModifier_PopGrowth()
                     )
                     * GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_GROWTH_RATE_MODIFIER
               )
               * (
                  1.0F
                     + province.getDeveLvl() * GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_DEVELOPMENT_MODIFIER
                     + CFG.core.getGameScenars().getScenario_PopulationGrowthRate_Modifier()
               )
               * GameCalendar.GAME_SPEED;
            if (tempPopGrowth > 0.0F) {
               if (province.getPop().getPops() < modifiedStartingPop * province.getGrowthRate_Pop()) {
                  tempPopGrowth += CFG.core.getGameScenars().getScenario_StartingPopulation()
                     * (
                        GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_BASE
                           * (1.0F - (float)province.getPop().getPops() / CFG.core.getGameScenars().getScenario_StartingPopulation())
                     )
                     * province.getGrowthRate_Pop()
                     * Math.min(
                        province.getDeveLvl() * GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_DEVELOPMENT_MODIFIER,
                        GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_DEVELOPMENT_MODIFIER_LIMIT
                     );
               }

               tempPopGrowth = 1.0F
                  + tempPopGrowth
                     * Math.max(
                        GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_STARTING_POPULATION_MIN,
                        1.0F
                           - 0.4F
                              * province.getPop().getPops()
                              / (
                                 CFG.core.getGameScenars().getScenario_StartingPopulation()
                                    * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_STARTING_POPULATION_MODIFIER
                              )
                     );
               if (tempPopGrowth > 0.0F) {
                  tempPopGrowth = tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_BASE_PERC
                     + Math.max(
                           (int)(tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_PERC * 100.0F),
                           GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_MIN_VALUE
                        )
                        * randomModifier
                        / 100.0F
                     - Math.max((int)(tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_NEGATIVE_PERC * 100.0F), 1)
                        * randomModifier
                        / 100.0F;
               }
            }

            tempPopGrowth *= CFG.POPULATION_GROWTH_RATE;
            if (tempPopGrowth > GameValues.gvPopulationGrowth.POP_GROWTH_LIMIT_PER_TURN) {
               tempPopGrowth = GameValues.gvPopulationGrowth.POP_GROWTH_LIMIT_PER_TURN;
            }

            out += (int)tempPopGrowth;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return out;
   }

   public static int getUpdateGameData_EconomyGrowth_WithoutRandom(int civID) {
      int out = 0;

      try {
         float civInvestsUpdate = getInvestUpdate(civID);
         float modifiedStartingEco = CFG.core.getGameScenars().getScenario_StartingEconomy() * GameValues.gvEconomy.ECONOMY_GROWTH_STARTING_ECONOMY_MODIFIER;
         float randomModifier = GameValues.gvEconomy.ECO_GROWTH_BUDGET_TEXT_RANDOM_MODIFIER;

         for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
            Province province = CFG.core.getProv(CFG.core.getCiv(civID).getProvID(i));
            float tempEcoPop = 0.0F;
            if (CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
               < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())) {
               tempEcoPop = province.getEco()
                  * GameValues.gvGoods.GOODS_BELOW_MIN_ECONOMY_BASE_MODIFIER
                  * (
                     (
                           CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
                              - CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
                        )
                        / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
                  )
                  * (
                     GameValues.gvGoods.GOODS_BELOW_MIN_ECONOMY_BASE_DEV_POP_GROWTH_MODIFIER
                        + province.getDeveLvl() * GameValues.gvGoods.GOODS_BELOW_MIN_ECONOMY_PROVINCE_DEVELOPMENT_MODIFIER
                        + province.getGrowthRate_Pop_WithFarm_WithTerrain() * GameValues.gvGoods.GOODS_BELOW_MIN_ECONOMY_PROVINCE_GROWTH_RATE_MODIFIER
                  );
            }

            float tempEco = Math.max(
                  province.getEco(),
                  CFG.core.getGameScenars().getScenario_StartingPopulation()
                     * GameValues.gvEconomyGrowth.ECO_GROWTH_STARTING_POPULATION_MODIFIER
                     * province.getGrowthRate_Pop()
               )
               * civInvestsUpdate
               * (
                  GameValues.gvEconomyGrowth.ECO_GROWTH_BASE_VALUE
                     + GameValues.gvEconomyGrowth.ECO_GROWTH_PROV_DEVELOPMENT_PERC_OF_TECH_MODIFIER
                        * (province.getDeveLvl() / CFG.core.getCiv(province.getCivId()).getTechLevel())
                     + province.getGrowthRate_Pop_WithFarm_WithTerrain() * GameValues.gvEconomyGrowth.ECO_GROWTH_PROV_GROWTH_RATE_MODIFIER
               )
               * (1.0F + CFG.core.getCiv(province.getCivId()).getModifier_EconomyGrowth() + CFG.core.getGameScenars().getScenario_EconomyGrowthRate_Modifier())
               * GameCalendar.GAME_SPEED;
            if (tempEco > 0.0F) {
               if (province.getEco() < modifiedStartingEco * province.getGrowthRate_Pop()) {
                  tempEco += CFG.core.getGameScenars().getScenario_StartingEconomy()
                     * (
                        GameValues.gvEconomyGrowth.ECO_GROWTH_LOW_ECONOMY_BONUS_BASE
                           * (1.0F - (float)province.getPop().getPops() / CFG.core.getGameScenars().getScenario_StartingEconomy())
                     )
                     * province.getGrowthRate_Pop_WithFarm_WithTerrain()
                     * GameValues.gvEconomyGrowth.ECO_GROWTH_LOW_ECONOMY_BONUS_PROV_GROWTH_RATE_MODIFIER
                     * Math.min(province.getDeveLvl() * GameValues.gvEconomyGrowth.ECO_GROWTH_LOW_ECONOMY_BONUS_PROV_DEVELOPMENT_MODIFIER, 1.0F);
               }

               tempEco *= Math.max(
                  GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_STARTING_ECONOMY_MIN,
                  1.0F
                     - GameValues.gvEconomy.ECO_GROWTH_SATURATION_STRENGTH
                        * province.getEco()
                        / (CFG.core.getGameScenars().getScenario_StartingEconomy() * GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_STARTING_ECONOMY_MODIFIER)
               );
               if (tempEco > 0.0F) {
                  tempEco = tempEco * GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_FINAL_BASE_PERC
                     + randomModifier
                        * Math.max(
                           (int)(tempEco * GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_PERC * 100.0F),
                           GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_MIN_VALUE
                        )
                        / 100.0F
                     - randomModifier
                        * Math.max((int)(tempEco * GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_FINAL_RANDOM_NEGATIVE_PERC * 100.0F), 1)
                        / 100.0F;
               }
            }

            if (CFG.core.getCiv(civID).getSpendingInvestmentsB() < CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(civID).getIdeology(), civID)) {
               tempEco *= CFG.ECONOMY_GROWTH_RATE;
            } else {
               tempEco = Math.max(GameValues.gvEconomy.MIN_ECONOMY_CHANCE, tempEco * CFG.ECONOMY_GROWTH_RATE);
            }

            out += (int)tempEcoPop + (int)tempEco;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return out;
   }

   public static float getGoodsUpdate(int civID) {
      return CFG.core.getCiv(civID).getSpendingGoodsB() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(civID).getIdeology()).getMin_Goods(civID)
         ? GameValues.gvEconomy.GOODS_UNDER_MIN_PENALTY
            * (
               (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(civID).getIdeology()).getMin_Goods(civID) - CFG.core.getCiv(civID).getSpendingGoodsB())
                  / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(civID).getIdeology()).getMin_Goods(civID)
            )
         : (
               -CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(civID).getIdeology()).getMin_Goods(civID)
                  + GameValues.gvEconomy.GOODS_OVER_MIN_BASE
                  + CFG.core.getCiv(civID).getSpendingGoodsB()
            )
            * CFG.gameAges.getAge_Population_GrowthRate(GameCalendar.CURRENT_AGEID);
   }

   public static float getInvestUpdate(int civID) {
      return CFG.core.getCiv(civID).getSpendingInvestmentsB() < CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(civID).getIdeology(), civID)
         ? GameValues.gvEconomy.INVEST_UNDER_MIN_ECO_PENALTY
            * (
               (CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(civID).getIdeology(), civID) - CFG.core.getCiv(civID).getSpendingInvestmentsB())
                  / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(civID).getIdeology()).MIN_INVESTMENTS
            )
         : (
               -CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(civID).getIdeology(), civID)
                  + GameValues.gvEconomy.INVEST_OVER_MIN_ECO_BASE
                  + CFG.core.getCiv(civID).getSpendingInvestmentsB() * GameValues.gvEconomy.INVEST_OVER_INVESTMENTS_MODIFIER
            )
            * CFG.gameAges.getAge_Economy_GrowthRate(GameCalendar.CURRENT_AGEID);
   }

   public static final void updateGameData() {
      tempCivs = new ArrayList<>();
      happinessChange_ByTaxation = new ArrayList<>();
      happinessChange_ByTaxation_Occupied = new ArrayList<>();
      goodsUpdate = new ArrayList<>();
      devUpdate = new ArrayList<>();
      ecoUpdate = new ArrayList<>();
      ageRiskModifier = CFG.gameAges.getAge_RevolutionaryRiskModifier(GameCalendar.CURRENT_AGEID);
      ageDevMod = CFG.gameAges.getAge_DevelopmentLevel_Increase(GameCalendar.CURRENT_AGEID);

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            happinessChange_ByTaxation.add(CFG.gameUpdate.getHappinessChange_ByTaxation(i));
            happinessChange_ByTaxation_Occupied.add(CFG.gameUpdate.getHappinessChange_ByTaxation_Occupied(i));
            goodsUpdate.add(getGoodsUpdate(i));
            devUpdate.add(
               CFG.core.getCiv(i).getSpendingInvestmentsB() < CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(i).getIdeology(), i)
                  ? GameValues.gvEconomy.INVEST_UNDER_MIN_DEV_PENALTY
                     * (
                        (CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(i).getIdeology(), i) - CFG.core.getCiv(i).getSpendingInvestmentsB())
                           / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(i).getIdeology()).MIN_INVESTMENTS
                     )
                  : -CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(i).getIdeology(), i)
                     + GameValues.gvEconomy.INVEST_OVER_MIN_DEV_BASE
                     + CFG.core.getCiv(i).getSpendingInvestmentsB()
            );
            ecoUpdate.add(getInvestUpdate(i));
         } else {
            happinessChange_ByTaxation.add(1.0F);
            happinessChange_ByTaxation_Occupied.add(1.0F);
            goodsUpdate.add(1.0F);
            devUpdate.add(1.0F);
            ecoUpdate.add(1.0F);
         }

         CFG.core.getCiv(i).civGD.civAggressionLevel = Math.max(
            0.0F, CFG.core.getCiv(i).civGD.civAggressionLevel - GameValues.gvDiplomacy.CIV_AGGRESSION_DECAY_PER_TURN
         );
      }

      updateNukes();
      float modifiedStartingPop = CFG.core.getGameScenars().getScenario_StartingPopulation()
         * GameValues.gvEconomy.POPULATION_GROWTH_STARTING_POPULATION_MODIFIER;
      float modifiedStartingEco = CFG.core.getGameScenars().getScenario_StartingEconomy() * GameValues.gvEconomy.ECONOMY_GROWTH_STARTING_ECONOMY_MODIFIER;
      if (!CFG.getIsDesktop() && !GameValues.gvEconomy.POPULATION_GROWTH_USE_SIMPLER_VERSION) {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            Province province = CFG.core.getProv(i);
            if (!province.getSeaProv() && province.getWastelandLvl() < 0 && province.getCivId() > 0) {
               float tempPopGrowth = province.getPop().getPops()
                  * (
                     GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE
                        + (
                           CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
                                 < CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
                              ? CFG.oR.nextInt(GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE_GOODS_SPENDING_BELOW_RANDOM_100_MAX) / 100.0F
                              : GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE_GOODS_SPENDING_OVER
                        )
                  )
                  * goodsUpdate.get(province.getCivId() - 1)
                  * (
                     (
                           GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_GROWTH_RATE_BASE
                              + province.getGrowthRate_Pop_WithFarm_WithTerrain()
                              + CFG.core.getCiv(province.getCivId()).getModifier_PopGrowth()
                        )
                        * GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_GROWTH_RATE_MODIFIER
                  )
                  * (
                     1.0F
                        + province.getDeveLvl() * GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_DEVELOPMENT_MODIFIER
                        + CFG.core.getGameScenars().getScenario_PopulationGrowthRate_Modifier()
                  )
                  * GameCalendar.GAME_SPEED;
               if (tempPopGrowth > 0.0F) {
                  if (province.getPop().getPops() < modifiedStartingPop * province.getGrowthRate_Pop()) {
                     tempPopGrowth += CFG.core.getGameScenars().getScenario_StartingPopulation()
                        * (
                           GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_BASE
                              * (1.0F - (float)province.getPop().getPops() / CFG.core.getGameScenars().getScenario_StartingPopulation())
                        )
                        * province.getGrowthRate_Pop()
                        * Math.min(
                           province.getDeveLvl() * GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_DEVELOPMENT_MODIFIER,
                           GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_DEVELOPMENT_MODIFIER_LIMIT
                        );
                  }

                  tempPopGrowth = 1.0F
                     + tempPopGrowth
                        * Math.max(
                           GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_STARTING_POPULATION_MIN,
                           1.0F
                              - 0.4F
                                 * province.getPop().getPops()
                                 / (
                                    CFG.core.getGameScenars().getScenario_StartingPopulation()
                                       * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_STARTING_POPULATION_MODIFIER
                                 )
                        );
                  if (tempPopGrowth > 0.0F) {
                     tempPopGrowth = tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_BASE_PERC
                        + CFG.oR
                              .nextInt(
                                 Math.max(
                                    (int)(tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_PERC * 100.0F),
                                    GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_MIN_VALUE
                                 )
                              )
                           / 100.0F
                        - CFG.oR
                              .nextInt(
                                 Math.max((int)(tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_NEGATIVE_PERC * 100.0F), 1)
                              )
                           / 100.0F;
                  }
               }

               tempPopGrowth *= CFG.POPULATION_GROWTH_RATE;
               if (tempPopGrowth > GameValues.gvPopulationGrowth.POP_GROWTH_LIMIT_PER_TURN * CFG.POPULATION_GROWTH_RATE) {
                  tempPopGrowth = GameValues.gvPopulationGrowth.POP_GROWTH_LIMIT_PER_TURN * CFG.POPULATION_GROWTH_RATE;
               }

               if ((int)tempPopGrowth != 0) {
                  province.getPop().setPopulationOfCivID(province.getCivId(), province.getPop().getPopulationOfCivID(province.getCivId()) + (int)tempPopGrowth);
               }

               updateGameData_Province(i, modifiedStartingEco);
            }
         }
      } else {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            Province province = CFG.core.getProv(i);
            if (!province.getSeaProv() && province.getWastelandLvl() < 0 && province.getCivId() > 0) {
               float tempPopGrowth = province.getPop().getPops()
                  * (
                     GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE
                        + (
                           CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
                                 < CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
                              ? CFG.oR.nextInt(GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE_GOODS_SPENDING_BELOW_RANDOM_100_MAX) / 100.0F
                              : GameValues.gvPopulationGrowth.POP_GROWTH_BASE_VALUE_GOODS_SPENDING_OVER
                        )
                  )
                  * goodsUpdate.get(province.getCivId() - 1)
                  * (
                     (
                           GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_GROWTH_RATE_BASE
                              + province.getGrowthRate_Pop_WithFarm_WithTerrain()
                              + CFG.core.getCiv(province.getCivId()).getModifier_PopGrowth()
                        )
                        * GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_GROWTH_RATE_MODIFIER
                  )
                  * (
                     1.0F
                        + province.getDeveLvl() * GameValues.gvPopulationGrowth.POP_GROWTH_PROVINCE_DEVELOPMENT_MODIFIER
                        + CFG.core.getGameScenars().getScenario_PopulationGrowthRate_Modifier()
                  )
                  * GameCalendar.GAME_SPEED;
               if (tempPopGrowth > 0.0F) {
                  if (province.getPop().getPops() < modifiedStartingPop * province.getGrowthRate_Pop()) {
                     tempPopGrowth += CFG.core.getGameScenars().getScenario_StartingPopulation()
                        * (
                           GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_BASE
                              * (1.0F - (float)province.getPop().getPops() / CFG.core.getGameScenars().getScenario_StartingPopulation())
                        )
                        * province.getGrowthRate_Pop()
                        * Math.min(
                           province.getDeveLvl() * GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_DEVELOPMENT_MODIFIER,
                           GameValues.gvPopulationGrowth.POP_GROWTH_LOW_POPULATION_BONUS_DEVELOPMENT_MODIFIER_LIMIT
                        );
                  }

                  tempPopGrowth = 1.0F
                     + tempPopGrowth
                        * Math.max(
                           GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_STARTING_POPULATION_MIN,
                           1.0F
                              - 0.4F
                                 * province.getPop().getPops()
                                 / (
                                    CFG.core.getGameScenars().getScenario_StartingPopulation()
                                       * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_STARTING_POPULATION_MODIFIER
                                 )
                        );
                  if (tempPopGrowth > 0.0F) {
                     tempPopGrowth = tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_BASE_PERC
                        + CFG.oR
                              .nextInt(
                                 Math.max(
                                    (int)(tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_PERC * 100.0F),
                                    GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_MIN_VALUE
                                 )
                              )
                           / 100.0F
                        - CFG.oR
                              .nextInt(
                                 Math.max((int)(tempPopGrowth * GameValues.gvPopulationGrowth.POP_GROWTH_MODIFIER_FINAL_RANDOM_NEGATIVE_PERC * 100.0F), 1)
                              )
                           / 100.0F;
                  }
               }

               tempPopGrowth *= CFG.POPULATION_GROWTH_RATE;
               if (tempPopGrowth > GameValues.gvPopulationGrowth.POP_GROWTH_LIMIT_PER_TURN * CFG.POPULATION_GROWTH_RATE) {
                  tempPopGrowth = GameValues.gvPopulationGrowth.POP_GROWTH_LIMIT_PER_TURN * CFG.POPULATION_GROWTH_RATE;
               }

               if ((int)tempPopGrowth != 0) {
                  if (tempPopGrowth > -10.0F && tempPopGrowth < 16.0F) {
                     province.getPop()
                        .setPopulationOfCivID(province.getCivId(), province.getPop().getPopulationOfCivID(province.getCivId()) + (int)tempPopGrowth);
                  } else {
                     tempCivs.clear();
                     tempCivs.add(
                        new PopulationGrowth(
                           province.getCivId(), GameValues.gvPopulationGrowth.POP_GROWTH_NATIONALITY_OWNER_X_STABILITY * province.getProviStability()
                        )
                     );
                     if (province.getCivId() != CFG.core.getCiv(province.getCivId()).getPuppetOfCiv()) {
                        tempCivs.add(
                           new PopulationGrowth(
                              CFG.core.getCiv(province.getCivId()).getPuppetOfCiv(), GameValues.gvPopulationGrowth.POP_GROWTH_NATIONALITY_LORD
                           )
                        );
                     }

                     if (province.isOccupied()) {
                        tempCivs.add(new PopulationGrowth(province.getTrueOwnerOfProv(), GameValues.gvPopulationGrowth.POP_GROWTH_NATIONALITY_TRUE_OWNER));
                     }

                     for (int j = 0; j < province.getCores().getCivsSize(); j++) {
                        tempCivs.add(new PopulationGrowth(province.getCores().getCivID(j), GameValues.gvPopulationGrowth.POP_GROWTH_NATIONALITY_CORE_CIV));
                     }

                     int tempPop = province.getPop().getPops();

                     for (int j = 0; j < province.getPop().getNatsSize(); j++) {
                        tempCivs.add(new PopulationGrowth(province.getPop().getCivID(j), (float)province.getPop().getPopulationID(j) / tempPop * 100.0F));
                     }

                     for (int j = 0; j < province.getNeighProvincesSize(); j++) {
                        if (CFG.core.getProv(province.getNeighProvinces(j)).getCivId() > 0) {
                           tempCivs.add(
                              new PopulationGrowth(
                                 CFG.core.getProv(province.getNeighProvinces(j)).getCivId(),
                                 GameValues.gvPopulationGrowth.POP_GROWTH_NATIONALITY_NEIGHBORING_PROVINCE_CIV
                              )
                           );
                        }
                     }

                     float tempTotalPoints = 0.0F;

                     for (int j = tempCivs.size() - 1; j >= 0; j--) {
                        tempTotalPoints += tempCivs.get(j).fPerc;
                     }

                     for (int j = tempCivs.size() - 1; j >= 0; j--) {
                        tempCivs.get(j).fPerc /= tempTotalPoints;
                        province.getPop()
                           .setPopulationOfCivID(
                              tempCivs.get(j).iCivID,
                              province.getPop().getPopulationOfCivID(tempCivs.get(j).iCivID) + (int)(tempPopGrowth * tempCivs.get(j).fPerc)
                           );
                     }

                     tempCivs.clear();
                  }
               }

               updateGameData_Province(i, modifiedStartingEco);
            }
         }
      }

      if (GameCalendar.TURNID % GameValues.gvUpdate.UPDATE_NEUTRAL_ARMY == 0) {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            if (!CFG.core.getProv(i).getSeaProv()
               && CFG.core.getProv(i).getWastelandLvl() < 0
               && CFG.core.getProv(i).getCivId() == 0
               && CFG.oR.nextInt(100) > GameValues.gvProvince.NEUTRAL_ARMY_UPDATE_CHANCE_100) {
               CFG.core
                  .getProv(i)
                  .updateArmy4(
                     0,
                     CFG.core.getProv(i).getArmyCivID1(0)
                        + (GameValues.gvProvince.NEUTRAL_ARMY_UPDATE_BASE + CFG.oR.nextInt(GameValues.gvProvince.NEUTRAL_ARMY_UPDATE_RANDOM))
                           * GameCalendar.TURNID
                           % GameValues.gvUpdate.UPDATE_NEUTRAL_ARMY
                  );
            }
         }
      }

      tempCivs.clear();
      tempCivs = null;
      happinessChange_ByTaxation.clear();
      happinessChange_ByTaxation_Occupied.clear();
      goodsUpdate.clear();
      devUpdate.clear();
      ecoUpdate.clear();
   }

   public static void updateGameData_Province(int iProvinceID, float modifiedStartingEco) {
      Province province = CFG.core.getProv(iProvinceID);
      if (province.getTrueOwnerOfProv() == province.getCivId()
         && !CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).REVOLUTIONARY) {
         province.getCores().increaseOwnership(province.getCivId(), iProvinceID);
         if (CFG.core.getCiv(province.getCivId()).getPuppetOfCiv() != province.getCivId()) {
            province.getCores().increaseOwnership(CFG.core.getCiv(province.getCivId()).getPuppetOfCiv(), iProvinceID);
         }
      }

      if (province.getDeveLvl() < 1.0F) {
         if (province.getCivId() == province.getTrueOwnerOfProv()) {
            float tempDevelopmentChange = ageDevMod
               * devUpdate.get(province.getCivId() - 1)
               * Math.min(
                  province.getGrowthRate_Pop_WithFarm_WithTerrain() * GameValues.gvDevelopment.DEV_CHANGE_PROVINCE_GROWTH_RATE_MODIFIER,
                  GameValues.gvDevelopment.DEV_CHANGE_MODIFIER_LIMIT
               );
            province.setDevLvl(province.getDeveLvl() + tempDevelopmentChange);
         } else {
            province.setDevLvl(
               province.getDeveLvl()
                  - CFG.oR.nextInt(GameValues.gvDevelopment.DEV_CHANGE_OCCUPIED_RANDOM) / GameValues.gvDevelopment.DEV_CHANGE_OCCUPIED_RANDOM_DIVIDE
            );
         }
      }

      if (CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
         < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())) {
         float tempHapp = GameValues.gvGoods.GOODS_BELOW_MIN_HAPPINESS_BASE_MODIFIER
            * (
               (
                     CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
                        - CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
                  )
                  / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
            )
            * (
               GameValues.gvGoods.GOODS_BELOW_MIN_HAPPINESS_BASE_DEV_POP_GROWTH_MODIFIER
                  + province.getDeveLvl() * GameValues.gvGoods.GOODS_BELOW_MIN_HAPPINESS_PROVINCE_DEVELOPMENT_MODIFIER
                  + province.getGrowthRate_Pop_WithFarm() * GameValues.gvGoods.GOODS_BELOW_MIN_HAPPINESS_PROVINCE_GROWTH_RATE_MODIFIER
            );
         if (tempHapp > 0.0F) {
            tempHapp *= 1.0F + GameValues.gvGoods.GOODS_BELOW_MIN_HAPPINESS_WAR_WEARiNESS_MODIFIER * CFG.core.getCiv(province.getCivId()).civGD.warWeariness;
         }

         province.setHappi(province.getHappi() + tempHapp);
         float tempEcoPop = province.getEco()
            * GameValues.gvGoods.GOODS_BELOW_MIN_ECONOMY_BASE_MODIFIER
            * (
               (
                     CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
                        - CFG.core.getCiv(province.getCivId()).getSpendingGoodsB()
                  )
                  / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).getMin_Goods(province.getCivId())
            )
            * (
               GameValues.gvGoods.GOODS_BELOW_MIN_ECONOMY_BASE_DEV_POP_GROWTH_MODIFIER
                  + province.getDeveLvl() * GameValues.gvGoods.GOODS_BELOW_MIN_ECONOMY_PROVINCE_DEVELOPMENT_MODIFIER
                  + province.getGrowthRate_Pop_WithFarm_WithTerrain() * GameValues.gvGoods.GOODS_BELOW_MIN_ECONOMY_PROVINCE_GROWTH_RATE_MODIFIER
            );
         province.setEco((int)(province.getEco() + tempEcoPop));
      }

      float tempEco = Math.max(
            province.getEco(),
            CFG.core.getGameScenars().getScenario_StartingPopulation()
               * GameValues.gvEconomyGrowth.ECO_GROWTH_STARTING_POPULATION_MODIFIER
               * province.getGrowthRate_Pop()
         )
         * ecoUpdate.get(province.getCivId() - 1)
         * (
            GameValues.gvEconomyGrowth.ECO_GROWTH_BASE_VALUE
               + GameValues.gvEconomyGrowth.ECO_GROWTH_PROV_DEVELOPMENT_PERC_OF_TECH_MODIFIER
                  * (province.getDeveLvl() / CFG.core.getCiv(province.getCivId()).getTechLevel())
               + province.getGrowthRate_Pop_WithFarm_WithTerrain() * GameValues.gvEconomyGrowth.ECO_GROWTH_PROV_GROWTH_RATE_MODIFIER
         )
         * (1.0F + CFG.core.getCiv(province.getCivId()).getModifier_EconomyGrowth() + CFG.core.getGameScenars().getScenario_EconomyGrowthRate_Modifier())
         * GameCalendar.GAME_SPEED;
      if (tempEco > 0.0F) {
         if (province.getEco() < modifiedStartingEco * province.getGrowthRate_Pop()) {
            tempEco += CFG.core.getGameScenars().getScenario_StartingEconomy()
               * (
                  GameValues.gvEconomyGrowth.ECO_GROWTH_LOW_ECONOMY_BONUS_BASE
                     * (1.0F - (float)province.getPop().getPops() / CFG.core.getGameScenars().getScenario_StartingEconomy())
               )
               * province.getGrowthRate_Pop_WithFarm_WithTerrain()
               * GameValues.gvEconomyGrowth.ECO_GROWTH_LOW_ECONOMY_BONUS_PROV_GROWTH_RATE_MODIFIER
               * Math.min(province.getDeveLvl() * GameValues.gvEconomyGrowth.ECO_GROWTH_LOW_ECONOMY_BONUS_PROV_DEVELOPMENT_MODIFIER, 1.0F);
         }

         tempEco *= Math.max(
            GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_STARTING_ECONOMY_MIN,
            1.0F
               - GameValues.gvEconomy.ECO_GROWTH_SATURATION_STRENGTH
                  * province.getEco()
                  / (CFG.core.getGameScenars().getScenario_StartingEconomy() * GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_STARTING_ECONOMY_MODIFIER)
         );
         if (tempEco > 0.0F) {
            tempEco = tempEco * GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_FINAL_BASE_PERC
               + CFG.oR
                     .nextInt(
                        Math.max(
                           (int)(tempEco * GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_PERC * 100.0F),
                           GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_FINAL_RANDOM_POSITIVE_MIN_VALUE
                        )
                     )
                  / 100.0F
               - CFG.oR.nextInt(Math.max((int)(tempEco * GameValues.gvEconomyGrowth.ECO_GROWTH_MODIFIER_FINAL_RANDOM_NEGATIVE_PERC * 100.0F), 1)) / 100.0F;
         }
      }

      if (CFG.core.getCiv(province.getCivId()).getSpendingInvestmentsB()
         < CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(province.getCivId()).getIdeology(), province.getCivId())) {
         tempEco *= CFG.ECONOMY_GROWTH_RATE;
      } else {
         tempEco = Math.max(GameValues.gvEconomy.MIN_ECONOMY_CHANCE, tempEco * CFG.ECONOMY_GROWTH_RATE);
      }

      province.setEco((int)(province.getEco() + tempEco));
      if (province.getCivId() == province.getTrueOwnerOfProv()) {
         if (happinessChange_ByTaxation.get(province.getCivId() - 1) > 0.0F) {
            province.setHappi(
               province.getHappi() + CFG.oR.nextInt((int)(Math.max(happinessChange_ByTaxation.get(province.getCivId() - 1), 0.001F) * 1000.0F)) / 100000.0F
            );
         } else {
            province.setHappi(
               province.getHappi()
                  + (
                        happinessChange_ByTaxation.get(province.getCivId() - 1)
                           + happinessChange_ByTaxation.get(province.getCivId() - 1)
                              * (
                                 GameValues.gvHappiness.HAPPINESS_TAXATION_STABILITY_MODIFIER
                                    - GameValues.gvHappiness.HAPPINESS_TAXATION_STABILITY_MODIFIER * province.getProviStability()
                              )
                     )
                     / 100.0F
            );
         }
      } else if (happinessChange_ByTaxation_Occupied.get(province.getCivId() - 1) > 0.0F) {
         province.setHappi(
            province.getHappi() + CFG.oR.nextInt(Math.max(1, (int)(happinessChange_ByTaxation_Occupied.get(province.getCivId() - 1) * 100.0F))) / 10000.0F
         );
      } else {
         province.setHappi(province.getHappi() + happinessChange_ByTaxation_Occupied.get(province.getCivId() - 1) / 100.0F);
      }

      if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).REVOLUTIONARY) {
         province.setRevRisk(0.0F);
      } else {
         float fRisk = province.getRevRisk();
         if (fRisk > GameValues.gvRevolutionaryRisk.REVOLT_RISK_DECAY_THRESHOLD) {
            fRisk -= Math.min(fRisk / GameValues.gvRevolutionaryRisk.REVOLT_RISK_DECAY_DIVISOR, GameValues.gvRevolutionaryRisk.REVOLT_RISK_DECAY_MAX)
               * (1.0F - CFG.core.getCiv(province.getCivId()).getWarWeariness());
         }

         if (province.getHappi() < GameValues.gvRebels.RISE_REVOLT_RISK_IN_PROVINCE_IF_HAPPINESS_BELOW) {
            float nModifier;
            if (CFG.core.getCiv(province.getCivId()).getGold() < GameValues.gvRevolutionaryRisk.REVOLT_RISK_BANKRUPTCY_THRESHOLD) {
               nModifier = 1.0F;
            } else {
               nModifier = Math.min(
                  GameValues.gvRevolutionaryRisk.REVOLT_RISK_TAXATION_BASE
                     + CFG.core.getCiv(province.getCivId()).getTaxationLvl()
                        / CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(province.getCivId()).getIdeology(), province.getCivId()),
                  1.0F
               );
            }

            fRisk += nModifier
               * ageRiskModifier
               * (GameValues.gvRebels.RISE_REVOLT_RISK_IN_PROVINCE_IF_HAPPINESS_BELOW - province.getHappi())
               / GameValues.gvRevolutionaryRisk.REVOLT_RISK_HAPPINESS_DIVISOR;
         }

         province.setRevRisk(fRisk);
      }

      province.runSupportRebels();
      province.updateNewColony();
   }

   public static void updateDiplomacy() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         Civilization civI = CFG.core.getCiv(i);

         try {
            if (!civI.defensivePact.isEmpty()) {
               Iterator<Entry<Integer, Civilization.DiplomacyData>> it = civI.defensivePact.entrySet().iterator();

               while (it.hasNext()) {
                  Civilization.DiplomacyData tData = it.next().getValue();
                  civI.setDiploPoints(civI.getDiploPoints() - GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_DEFENSIVE_PACT);
                  CFG.core
                     .getCiv(tData.iCivID)
                     .setDiploPoints(CFG.core.getCiv(tData.iCivID).getDiploPoints() - GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_DEFENSIVE_PACT);
                  if (tData.iTurnID == 1 && civI.getNumOfProvs() > 0 && CFG.core.getCiv(tData.iCivID).getNumOfProvs() > 0) {
                     civI.getCivDiploGD().messageBox.addMessage(new Message_DefensivePact_Expired(tData.iCivID));
                     CFG.core.getCiv(tData.iCivID).getCivDiploGD().messageBox.addMessage(new Message_DefensivePact_Expired(i));
                  }

                  if (tData.iTurnID == 1) {
                     civI.setDefensivePact4(tData.iCivID, tData.iTurnID - 1);
                     it.remove();
                  } else {
                     civI.setDefensivePact4(tData.iCivID, tData.iTurnID - 1);
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            if (!civI.nonAggressionPact.isEmpty()) {
               Iterator<Entry<Integer, Civilization.DiplomacyData>> it = civI.nonAggressionPact.entrySet().iterator();

               while (it.hasNext()) {
                  Civilization.DiplomacyData tData = it.next().getValue();
                  civI.setDiploPoints(civI.getDiploPoints() - GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_NONAGGRESSION);
                  CFG.core
                     .getCiv(tData.iCivID)
                     .setDiploPoints(CFG.core.getCiv(tData.iCivID).getDiploPoints() - GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_NONAGGRESSION);
                  if (tData.iTurnID == 1 && civI.getNumOfProvs() > 0 && CFG.core.getCiv(tData.iCivID).getNumOfProvs() > 0) {
                     civI.getCivDiploGD().messageBox.addMessage(new Message_NonAggressionPact_Expired(tData.iCivID));
                     CFG.core.getCiv(tData.iCivID).getCivDiploGD().messageBox.addMessage(new Message_NonAggressionPact_Expired(i));
                  }

                  if (tData.iTurnID == 1) {
                     civI.setNonAggPact(tData.iCivID, tData.iTurnID - 1);
                     it.remove();
                  } else {
                     civI.setNonAggPact(tData.iCivID, tData.iTurnID - 1);
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            if (!civI.guarantee.isEmpty()) {
               Iterator<Entry<Integer, Civilization.DiplomacyData>> it = civI.guarantee.entrySet().iterator();

               while (it.hasNext()) {
                  Civilization.DiplomacyData tData = it.next().getValue();
                  civI.setDiploPoints(civI.getDiploPoints() - GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_GUARANTEE);
                  CFG.core
                     .getCiv(tData.iCivID)
                     .setDiploPoints(CFG.core.getCiv(tData.iCivID).getDiploPoints() - GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_GUARANTEE);
                  if (tData.iTurnID == 1 && civI.getNumOfProvs() > 0 && CFG.core.getCiv(tData.iCivID).getNumOfProvs() > 0) {
                     if (civI.getIsPlayer()) {
                        civI.getCivDiploGD().messageBox.addMessage(new Message_IndependenceFrom_Expired(tData.iCivID));
                     }

                     if (CFG.core.getCiv(tData.iCivID).getIsPlayer()) {
                        CFG.core.getCiv(tData.iCivID).getCivDiploGD().messageBox.addMessage(new Message_Independence_Expired(i));
                     }
                  }

                  if (tData.iTurnID == 1) {
                     civI.setGuarantee2(tData.iCivID, tData.iTurnID - 1);
                     it.remove();
                  } else {
                     civI.setGuarantee2(tData.iCivID, tData.iTurnID - 1);
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            if (!civI.militaryAccess.isEmpty()) {
               Iterator<Entry<Integer, Civilization.DiplomacyData>> it = civI.militaryAccess.entrySet().iterator();

               while (it.hasNext()) {
                  Civilization.DiplomacyData tData = it.next().getValue();
                  civI.setDiploPoints(civI.getDiploPoints() - GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_MILITARY_ACCESS);
                  CFG.core
                     .getCiv(tData.iCivID)
                     .setDiploPoints(CFG.core.getCiv(tData.iCivID).getDiploPoints() - GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_MILITARY_ACCESS);
                  if (tData.iTurnID == 1) {
                     if (civI.getNumOfProvs() > 0 && CFG.core.getCiv(tData.iCivID).getNumOfProvs() > 0) {
                        if (civI.getIsPlayer()) {
                           civI.getCivDiploGD().messageBox.addMessage(new Message_MilitaryAccess_Expired(tData.iCivID));
                        }

                        if (CFG.core.getCiv(tData.iCivID).getIsPlayer()) {
                           CFG.core.getCiv(tData.iCivID).getCivDiploGD().messageBox.addMessage(new Message_MilitaryAccess_Expired(i));
                        }
                     }
                  } else if (tData.iTurnID < 4 && civI.getIsPlayer()) {
                     civI.getCivDiploGD().messageBox.addMessage(new Message_MilitaryAccess_ExpireSoon(tData.iCivID, tData.iTurnID - 1));
                  }

                  if (tData.iTurnID == 1) {
                     civI.setMilitaryAccess7(tData.iCivID, tData.iTurnID - 1);
                     it.remove();
                  } else {
                     civI.setMilitaryAccess7(tData.iCivID, tData.iTurnID - 1);
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            if (!civI.truce.isEmpty()) {
               Iterator<Entry<Integer, Civilization.DiplomacyData>> it = civI.truce.entrySet().iterator();

               while (it.hasNext()) {
                  Civilization.DiplomacyData tData = it.next().getValue();
                  if (tData.iTurnID == 1 && civI.getNumOfProvs() > 0 && CFG.core.getCiv(tData.iCivID).getNumOfProvs() > 0) {
                     if (civI.getIsPlayer()) {
                        civI.getCivDiploGD().messageBox.addMessage(new Message_Truce_Expired(tData.iCivID));
                     }

                     if (CFG.core.getCiv(tData.iCivID).getIsPlayer()) {
                        CFG.core.getCiv(tData.iCivID).getCivDiploGD().messageBox.addMessage(new Message_Truce_Expired(i));
                     }
                  }

                  if (tData.iTurnID == 1) {
                     civI.setTruce3(tData.iCivID, tData.iTurnID - 1);
                     it.remove();
                  } else {
                     civI.setTruce3(tData.iCivID, tData.iTurnID - 1);
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public static void updateBuildingsConstruction() {
      try {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            CFG.core.getCiv(i).runConstructions();
            if (CFG.core.getCiv(i).getGold() < GameValues.gvTechnology.MIN_MONEY_REQUIRED_TO_ENABLE_RESEARCH) {
               CFG.core.getCiv(i).setSpendingResearchB(0.0F);
            }

            if (CFG.core.getCiv(i).civGD.techPoints.getPointsLeft(i) > 0) {
               CFG.core.getCiv(i).getCivDiploGD().messageBox.addMessage(new Message_TechPoints(i));
            }
         }

         for (int a = 0; a < CFG.core.getPlayersSize(); a++) {
            if (CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getNumOfProvs() > 0) {
               if (CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getSpendingGoodsB()
                  < CFG.ideologiesMgr
                     .getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getIdeology())
                     .getMin_Goods(CFG.core.getPlayer(a).getCivId())) {
                  CFG.core
                     .getCiv(CFG.core.getPlayer(a).getCivId())
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(
                        new Message_GoodsLow(
                           CFG.core.getPlayer(a).getCivId(),
                           (int)(
                              CFG.ideologiesMgr
                                    .getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getIdeology())
                                    .getMin_Goods(CFG.core.getPlayer(a).getCivId())
                                 * 100.0F
                           )
                        )
                     );
               }

               if (CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getSpendingInvestmentsB()
                  < CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getIdeology(), CFG.core.getPlayer(a).getCivId())) {
                  CFG.core
                     .getCiv(CFG.core.getPlayer(a).getCivId())
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(
                        new Message_InvestmentsLow(
                           CFG.core.getPlayer(a).getCivId(),
                           (int)(
                              CFG.ideologiesMgr
                                    .getInvestments(CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getIdeology(), CFG.core.getPlayer(a).getCivId())
                                 * 100.0F
                           )
                        )
                     );
               }

               if (CFG.core.armyExpertisePointsLeft(CFG.core.getPlayer(a).getCivId()) > 0) {
                  CFG.core
                     .getCiv(CFG.core.getPlayer(a).getCivId())
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(new Message_MilitaryExpPoints(CFG.core.getPlayer(a).getCivId()));
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updateForeignInvests() {
      try {
         for (int i = CFG.core.investForeignGold.size() - 1; i >= 0; i--) {
            if (GameCalendar.TURNID >= CFG.core.investForeignGold.get(i).returnTurnID) {
               CFG.core
                  .getCiv(CFG.core.investForeignGold.get(i).civID)
                  .setGold(CFG.core.getCiv(CFG.core.investForeignGold.get(i).civID).getGold() + CFG.core.investForeignGold.get(i).gold);
               if (CFG.core.getCiv(CFG.core.investForeignGold.get(i).civID).getIsPlayer()) {
                  CFG.core
                     .getCiv(CFG.core.investForeignGold.get(i).civID)
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(
                        new Message_InvestDoneForeign(
                           CFG.core.investForeignGold.get(i).inCivID,
                           CFG.core.investForeignGold.get(i).provinceID,
                           CFG.core.investForeignGold.get(i).gold,
                           CFG.core.investForeignGold.get(i).profit
                        )
                     );
               }

               CFG.core.investForeignGold.remove(i);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updateForeignBuildInvests() {
      try {
         for (int i = CFG.core.buildForeignGold.size() - 1; i >= 0; i--) {
            if (GameCalendar.TURNID >= CFG.core.buildForeignGold.get(i).returnTurnID) {
               CFG.core
                  .getCiv(CFG.core.buildForeignGold.get(i).civID)
                  .setGold(CFG.core.getCiv(CFG.core.buildForeignGold.get(i).civID).getGold() + CFG.core.buildForeignGold.get(i).gold);
               if (CFG.core.getCiv(CFG.core.buildForeignGold.get(i).civID).getIsPlayer()) {
                  CFG.core
                     .getCiv(CFG.core.buildForeignGold.get(i).civID)
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(
                        new Message_InvestBuildDoneForeign(
                           CFG.core.buildForeignGold.get(i).inCivID,
                           CFG.core.buildForeignGold.get(i).provinceID,
                           CFG.core.buildForeignGold.get(i).gold,
                           CFG.core.buildForeignGold.get(i).profit
                        )
                     );
               }

               CFG.core.buildForeignGold.remove(i);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updatePropaganda() {
      try {
         for (int i = CFG.core.propaganda.size() - 1; i >= 0; i--) {
            if (CFG.core.getProv(CFG.core.propaganda.get(i).provinceID).getCivId() == CFG.core.propaganda.get(i).byCivID) {
               CFG.core.propaganda.remove(i);
            } else {
               CFG.core
                  .getProv(CFG.core.propaganda.get(i).provinceID)
                  .setHappi(
                     CFG.core.getProv(CFG.core.propaganda.get(i).provinceID).getHappi()
                        - Festival.festivalHappinessPerTurn(CFG.core.propaganda.get(i).provinceID)
                           * GameValues.gvPropaganda.PROPAGANDA_PERC_OF_FESTIVAL_HAPPINESS
                  );

               for (int j = 0; j < CFG.core.getProv(CFG.core.propaganda.get(i).provinceID).getNeighProvincesSize(); j++) {
                  CFG.core
                     .getProv(CFG.core.getProv(CFG.core.propaganda.get(i).provinceID).getNeighProvinces(j))
                     .setHappi(
                        CFG.core.getProv(CFG.core.getProv(CFG.core.propaganda.get(i).provinceID).getNeighProvinces(j)).getHappi()
                           - Festival.festivalHappinessPerTurn_NeighboringProvinces()
                              * GameValues.gvPropaganda.PROPAGANDA_PERC_OF_FESTIVAL_HAPPINESS_NEIGH_PROVINCES
                     );
               }

               if (CFG.core.getProv(CFG.core.propaganda.get(i).provinceID).getHappi() < GameValues.gvPropaganda.INCREASE_REV_RISK_IF_HAPPINESS_BELOW) {
                  CFG.core
                     .getProv(CFG.core.propaganda.get(i).provinceID)
                     .setRevRisk(
                        CFG.core.getProv(CFG.core.propaganda.get(i).provinceID).getRevRisk()
                           + CFG.oR.nextInt(GameValues.gvPropaganda.INCREASE_REV_RISK_IF_HAPPINESS_BELOW_BY_VALUE_PER_TURN_RANDOM_1000) / 1000.0F
                     );
               }

               if (GameCalendar.TURNID >= CFG.core.propaganda.get(i).endTurnID) {
                  CFG.core.propaganda.remove(i);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updateSanctions() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).updateSanctionsTurns();
      }
   }

   public static void updateDiplomaticSummits() {
      try {
         for (int i = CFG.core.diplomaticSummits.size() - 1; i >= 0; i--) {
            GameManager.summitImproveRelations(CFG.core.diplomaticSummits.get(i).invitedCivs);
            if (CFG.core.diplomaticSummits.get(i).endTurnID <= GameCalendar.TURNID) {
               try {
                  if (CFG.core.getCiv(CFG.core.diplomaticSummits.get(i).civHostID).getIsPlayer()) {
                     CFG.menus
                        .rebuildMenu_InGame_Infobox(
                           CFG.lang.get("DiplomaticSummitOver"),
                           CFG.core.getCiv(CFG.core.diplomaticSummits.get(i).civHostID).getCivName() + " " + GameCalendar.getCurrDate(),
                           Images.infoDiplomacy
                        );
                  }

                  int a = 1;

                  for (int civsSize = CFG.core.diplomaticSummits.get(i).invitedCivs.size(); a < civsSize; a++) {
                     Core.addDiplomacyLines(
                        CFG.core.getCapitalOrProvince(CFG.core.diplomaticSummits.get(i).invitedCivs.get(0)),
                        CFG.core.getCapitalOrProvince(CFG.core.diplomaticSummits.get(i).invitedCivs.get(a)),
                        CFG.COLOR_POSITIVE
                     );
                  }

                  a = 0;

                  for (int civsSize = CFG.core.diplomaticSummits.get(i).invitedCivs.size(); a < civsSize; a++) {
                     if (CFG.core.getCiv(CFG.core.diplomaticSummits.get(i).invitedCivs.get(a)).getIsPlayer()) {
                        CFG.core
                           .getCiv(CFG.core.diplomaticSummits.get(i).invitedCivs.get(a))
                           .getCivDiploGD()
                           .messageBox
                           .addMessage(new Message_SummitIsOver(CFG.core.diplomaticSummits.get(i).civHostID));
                     }
                  }
               } catch (Exception exr) {
                  CFG.exceptionStack(exr);
               }

               CFG.core.diplomaticSummits.remove(i);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int i = CFG.core.diplomaticSummitCooldowns.size() - 1; i >= 0; i--) {
            if (CFG.core.diplomaticSummitCooldowns.get(i).turnID <= GameCalendar.TURNID) {
               CFG.core.diplomaticSummitCooldowns.remove(i);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updateCapitulation() {
      try {
         for (int i = 0; i < CFG.core.getWarsSize(); i++) {
            if (CFG.core.getWar(i).getWarScore() <= GameValues.gvCapitulation.CAPITULATION_AGGRESSORS_MIN_WAR_SCORE) {
               for (int j = 0; j < CFG.core.getWar(i).getDefendersSize(); j++) {
                  if ((float)CFG.core.getWar(i).getProvinces_Defender_OwnTotal(j) / CFG.core.getWar(i).getProvinces_Defender_Own(j) <= CFG.CAPITULATION) {
                     capitulation(CFG.core.getWar(i).getDefenderID(j).getCivID(), CFG.core.getWar(i).getAggressorID(0).getCivID());
                  }
               }
            } else if (CFG.core.getWar(i).getWarScore() >= GameValues.gvCapitulation.CAPITULATION_DEFENDERS_MIN_WAR_SCORE) {
               for (int j = 0; j < CFG.core.getWar(i).getAggressorsSize(); j++) {
                  if ((float)CFG.core.getWar(i).getProvinces_Aggressor_OwnTotal(j) / CFG.core.getWar(i).getProvinces_Aggressor_Own(j) <= CFG.CAPITULATION) {
                     capitulation(CFG.core.getWar(i).getAggressorID(j).getCivID(), CFG.core.getWar(i).getDefenderID(0).getCivID());
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void capitulation(int civID, int toCivID) {
      try {
         if (CFG.core.getCiv(civID).getIsPlayer() && !GameValues.gvCapitulation.PLAYER_CAN_CAPITULATE) {
            return;
         }

         Civilization civ = CFG.core.getCiv(civID);
         if (civ.getNumOfProvs() > 0) {
            try {
               for (int i = civ.getArmyInAnotherProvinceSize() - 1; i >= 0; i--) {
                  CFG.core.getProv(civ.getArmyInAnotherProviP(i)).updateArmy4(civID, 0);
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            try {
               for (int i = civ.getNumOfProvs() - 1; i >= 0; i--) {
                  CFG.core.getProv(civ.getProvID(i)).updateArmy4(civID, 0);
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            for (int i = civ.getNumOfProvs() - 1; i >= 0; i--) {
               CFG.core.getProv(civ.getProvID(i)).setCivId(toCivID, true);
            }

            if (!CFG.SPECTATOR_MODE && CFG.core.getCiv(toCivID).getIsPlayer()) {
               CFG.menus.rebuildMenu_InGame_Infobox(CFG.lang.get("Capitulation"), civID, toCivID, Images.infoWar);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updateWarWeariness() {
      try {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
               if (!CFG.core.getCiv(i).isAtWarC()) {
                  CFG.core.getCiv(i).setWarWeariness(CFG.core.getCiv(i).getWarWeariness() - GameValues.gvWarWeariness.WAR_WEARINESS_PEACE_DECREASE);
               } else {
                  boolean atWarWithOnlyRebels = true;

                  for (int a = 0; a < CFG.core.getCiv(i).isAtWarWithCivs.size(); a++) {
                     if ((int)CFG.core.getCivRelationOfCivB(i, CFG.core.getCiv(i).isAtWarWithCivs.get(a)) == GameValues.gvDiplomacy.RELATION_AT_WAR
                        && CFG.core.getCiv(CFG.core.getCiv(i).isAtWarWithCivs.get(a)).getNumOfProvs() > 0
                        && !CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.core.getCiv(i).isAtWarWithCivs.get(a)).getIdeology()).REVOLUTIONARY) {
                        atWarWithOnlyRebels = false;
                        break;
                     }
                  }

                  if (atWarWithOnlyRebels) {
                     CFG.core
                        .getCiv(i)
                        .setWarWeariness(
                           CFG.core.getCiv(i).getWarWeariness()
                              + GameValues.gvWarWeariness.WAR_WEARINESS_BASE_INCREASE_AT_WAR
                                 * Math.min(
                                    GameValues.gvWarWeariness.WAR_DURATION_SCALE_LIMIT,
                                    CFG.core.getCiv(i).civGD.iNumOfTurnsAtWar / (GameValues.gvWarWeariness.WAR_DURATION_SCALE_FACTOR * GameCalendar.GAME_SPEED)
                                 )
                                 * GameValues.gvWarWeariness.WAR_WEARINESS_AT_WAR_WITH_ONLY_REBELS_MODIFIER
                        );
                  } else {
                     CFG.core
                        .getCiv(i)
                        .setWarWeariness(
                           CFG.core.getCiv(i).getWarWeariness()
                              + GameValues.gvWarWeariness.WAR_WEARINESS_BASE_INCREASE_AT_WAR
                                 * Math.min(
                                    GameValues.gvWarWeariness.WAR_DURATION_SCALE_LIMIT,
                                    CFG.core.getCiv(i).civGD.iNumOfTurnsAtWar / (GameValues.gvWarWeariness.WAR_DURATION_SCALE_FACTOR * GameCalendar.GAME_SPEED)
                                 )
                        );
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updateLibertyDesireMessages() {
      try {
         if (GameCalendar.TURNID % GameValues.gvVassalLiberty.SEND_VASSALS_HIGH_LIBERTY_MESSAGE_EVERY_X_TURNS == 0) {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               for (int j = 0; j < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.iVassalsSize; j++) {
                  if (CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.vassals.get(j).iCivID).getVassalLibertyDesire()
                     > GameValues.gvVassalLiberty.MESSAGE_THE_PLAYER_IF_LIBERTY_OVER) {
                     CFG.core
                        .getCiv(CFG.core.getPlayer(i).getCivId())
                        .civGD
                        .civDiploGD
                        .messageBox
                        .addMessage(
                           new Message_VassalHighLiberty(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.vassals.get(j).iCivID)
                        );
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updateProvinceVolunteerArmySent() {
      try {
         for (int i = GameCalendar.TURNID % GameValues.gvArmyRecruit.VOLUNTEER_ARMY_SEND_RESET_AFTER_X_TURNS;
            i < CFG.core.getProvinSize();
            i += GameValues.gvArmyRecruit.VOLUNTEER_ARMY_SEND_RESET_AFTER_X_TURNS
         ) {
            if (!CFG.core.getProv(i).provinceVolunteerArmySent.isEmpty()) {
               for (int j = CFG.core.getProv(i).provinceVolunteerArmySent.size() - 1; j >= 0; j--) {
                  if (CFG.core.getProv(i).provinceVolunteerArmySent.get(j).TURN_ID + GameValues.gvArmyRecruit.VOLUNTEER_ARMY_SEND_RESET_AFTER_X_TURNS
                     <= GameCalendar.TURNID) {
                     CFG.core.getProv(i).provinceVolunteerArmySent.remove(j);
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void updateAlliances() {
      try {
         if (GameCalendar.TURNID % 14 == 0) {
            for (int i = CFG.core.getAlliancesSize() - 1; i > 0; i--) {
               if (CFG.core.getAlliance(i).getCivilizationsSize() == 0) {
                  CFG.core.lAlliances.remove(i);
                  CFG.core.iAlliancesSize = CFG.core.lAlliances.size();

                  for (int j = 1; j < CFG.core.getCivsSize(); j++) {
                     if (CFG.core.getCiv(j).getAlliance() >= i) {
                        CFG.core.getCiv(j).setAlliance(CFG.core.getCiv(j).getAlliance() - 1);
                     }
                  }
               } else {
                  int numOfCivsInAlliance = 0;

                  for (int j = CFG.core.getAlliance(i).getCivilizationsSize() - 1; j >= 0; j--) {
                     if (CFG.core.getAlliance(i).getCivilization(j) > 0 && CFG.core.getAlliance(i).getCivilization(j) < CFG.core.getCivsSize()) {
                        if (CFG.core.getCiv(CFG.core.getAlliance(i).getCivilization(j)).isAtWarC()) {
                           numOfCivsInAlliance += 5;
                        } else if (CFG.core.getCiv(CFG.core.getAlliance(i).getCivilization(j)).getNumOfProvs() > 0) {
                           numOfCivsInAlliance++;
                        }
                     }
                  }

                  if (numOfCivsInAlliance <= 1) {
                     for (int j = CFG.core.getAlliance(i).getCivilizationsSize() - 1; j >= 0; j--) {
                        CFG.core.getCiv(CFG.core.getAlliance(i).getCivilization(j)).setAlliance(0);
                     }

                     CFG.core.lAlliances.remove(i);
                     CFG.core.iAlliancesSize = CFG.core.lAlliances.size();

                     for (int j = 1; j < CFG.core.getCivsSize(); j++) {
                        if (CFG.core.getCiv(j).getAlliance() >= i) {
                           CFG.core.getCiv(j).setAlliance(CFG.core.getCiv(j).getAlliance() - 1);
                        }
                     }
                  }
               }
            }
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }
   }

   public static void updateVassals() {
      try {
         for (int i = GameCalendar.TURNID % 16; i < CFG.core.getCivsSize(); i += 16) {
            if (CFG.core.getCiv(i).getNumOfProvs() <= 0 && CFG.core.getCiv(i).getPuppetOfCiv() != i) {
               CFG.core.getCiv(i).setPuppetOfCivId(i);
            }
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }
   }
}
