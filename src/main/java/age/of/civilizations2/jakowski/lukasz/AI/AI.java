package age.of.civilizations2.jakowski.lukasz.AI;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilization;
import age.of.civilizations2.jakowski.lukasz.Civilization_Region;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.GameManager;
import age.of.civilizations2.jakowski.lukasz.Province;
import age.of.civilizations2.jakowski.lukasz.War_GameData;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AIPlaystyle;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AI_Playstyle_CityState;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AI_Playstyle_Communism;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AI_Playstyle_Fascism;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AI_Playstyle_Horde;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AI_Playstyle_Rebels;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AI_Playstyle_Tribal;
import age.of.civilizations2.jakowski.lukasz.AI.FrontLine.AI_Frontline;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_ExpandNeutralProvince;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_ExpandNeutral_Check;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_Expand_BuildPort;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_Type;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Construction.ConstructionType;
import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.PeaceTreaty_Data;
import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.PeaceTreaty_GameData_MessageData;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Plagues.Nuke.NukeManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Wonders.Wonders_Manager;
import age.of.civilizations2.jakowski.lukasz.Menus.PeaceTreaty.Menu_PeaceTreaty;
import age.of.civilizations2.jakowski.lukasz.Menus.Vassal.Menu_InGame_Tribute;
import age.of.civilizations2.jakowski.lukasz.Messages.Alliance.Become.Message_BecomeVassal;
import age.of.civilizations2.jakowski.lukasz.Messages.Truce.SignPeace.Message_WeCanSignPeace;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy_PortToBuild;
import java.util.ArrayList;
import java.util.List;

public class AI {
   public boolean doneLoadingOrders = false;
   public int iLoadingTurnActionsOfCivID = 0;
   public List<AIPlaystyle> aiPlaystyles = new ArrayList<>();
   public int NUM_OF_CIVS_IN_THE_GAME = 0;
   public int PLAYABLE_PROVINCES = 1;
   public int MIN_NUM_OF_RIVALS = 1;
   public List<Integer> lNeutralProvincesWithSeaAccess = new ArrayList<>();
   public int iNeutralProvincesWithSeaAccessSize = 0;
   public List<Integer> lWastelandProvincesWithSeaAccess = new ArrayList<>();
   public static int REBUILD_PERSONALITYX = 224;
   public int iNumOfColonizedProvcs = 0;
   public AI.Expand expandNeutral;

   public AI() {
      this.updateExpand();
      this.aiPlaystyles.add(new AIPlaystyle());
      this.aiPlaystyles.add(new AI_Playstyle_Communism());
      this.aiPlaystyles.add(new AI_Playstyle_Horde());
      this.aiPlaystyles.add(new AI_Playstyle_Fascism());
      this.aiPlaystyles.add(new AI_Playstyle_CityState());
      this.aiPlaystyles.add(new AI_Playstyle_Tribal());
      this.aiPlaystyles.add(new AI_Playstyle_Rebels());
      this.rebuildPersonality();
   }

   public final int getAIStyle_ByTag(String nTag) {
      for (int i = 0; i < this.aiPlaystyles.size(); i++) {
         if (this.aiPlaystyles.get(i).TAG.equals(nTag)) {
            return i;
         }
      }

      return 0;
   }

   public final AIPlaystyle getAIStyle(int i) {
      try {
         return this.aiPlaystyles.get(i);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return this.aiPlaystyles.get(0);
      }
   }

   public final void turnOrders_0() {
      this.doneLoadingOrders = false;
      this.buildWonders();
      this.buildNukes();

      try {
         for (int i = 1 + GameCalendar.TURNID % REBUILD_PERSONALITYX; i < CFG.core.getCivsSize(); i += REBUILD_PERSONALITYX) {
            if (!CFG.core.getCiv(i).getIsPlayer() && CFG.oR.nextInt(100) > GameValues.gvAiCivPersonality.REBUILD_AI_PERSONALITY_CHANCE) {
               CFG.core.getCiv(i).buildCivPersonality();
               if (CFG.core.getCiv(i).getCivId() != CFG.core.getCiv(i).getPuppetOfCiv() && CFG.core.getCiv(CFG.core.getCiv(i).getPuppetOfCiv()).getIsPlayer()) {
                  Menu_InGame_Tribute.updateVassalsSpendings(i);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         this.checkWarsLookingForPeace();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void turnOrders_1() {
      if (CFG.SAVED_GAME_LOADED_2) {
         CFG.SAVED_GAME_LOADED_2 = false;

         for (int i = 0; i < CFG.core.getCivsSize(); i++) {
            CFG.core.getCiv(i).civGD.nextBuildCivsInRange_TurnID = 0;
         }
      }

      AIPlaystyle.diplomacyActions_RivalCiv_Update();

      try {
         AIPlaystyle.sendUltimatumToPlayer();
         this.aiBecomesAVassal();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            try {
               if (!CFG.core.getCiv(i).getIsPlayer()) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                     this.iLoadingTurnActionsOfCivID = i;
                     this.aiPlaystyles.get(CFG.core.getCiv(i).getAIStyleID()).turnOrdersEssential(i);
                  } else {
                     this.aiPlaystyles.get(CFG.core.getCiv(i).getAIStyleID()).respondToMessages(i);
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int i = 1 + GameCalendar.TURNID % GameValues.gvAiBudget.EXTRA_RESEARCH_EVERY_X_TURN;
            i < CFG.core.getCivsSize();
            i += GameValues.gvAiBudget.EXTRA_RESEARCH_EVERY_X_TURN
         ) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0
               && !CFG.core.getCiv(i).getIsPlayer()
               && !CFG.core.getCiv(i).isAtWarC()
               && !CFG.core.getCiv(i).civGD.civPlans.isPreparingForTheWar()
               && CFG.core.getCiv(i).getGold() > GameValues.gvAiBudget.EXTRA_RESEARCH_MIN_GOLD) {
               CFG.core
                  .getCiv(i)
                  .setSpendingResearchB(
                     Math.max(
                        CFG.core.getCiv(i).getSpendingResearchB(),
                        GameValues.gvAiBudget.EXTRA_RESEARCH_MIN + CFG.oR.nextInt(GameValues.gvAiBudget.EXTRA_RESEARCH_RAND_100) / 100.0F
                     )
                  );
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void turnOrders_2() {
      try {
         for (int i = 1 + GameCalendar.TURNID % GameValues.gvUpdate.AI_TURN_ESSENTIALS_2;
            i < CFG.core.getCivsSize();
            i += GameValues.gvUpdate.AI_TURN_ESSENTIALS_2
         ) {
            try {
               if (!CFG.core.getCiv(i).getIsPlayer() && CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  this.iLoadingTurnActionsOfCivID = i;
                  this.aiPlaystyles.get(CFG.core.getCiv(i).getAIStyleID()).turnOrdersEssential_2(i);
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void turnOrders() {
      try {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            try {
               if (!CFG.core.getCiv(i).getIsPlayer() && CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  this.iLoadingTurnActionsOfCivID = i;
                  this.aiPlaystyles.get(CFG.core.getCiv(i).getAIStyleID()).turnOrders(i);
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         if (!CFG.SPECTATOR_MODE && CFG.MOVE_AND_RECRUIT_ARMY_AT_WAR_BY_AI) {
            try {
               for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                  try {
                     if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).isAtWarC()) {
                        this.aiPlaystyles.get(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAIStyleID()).moveAtWar(CFG.core.getPlayer(i).getCivId());
                     }
                  } catch (Exception exr) {
                     CFG.exceptionStack(exr);
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void resetNeutralProvsWithSeaAccess() {
      this.lNeutralProvincesWithSeaAccess.clear();
      this.iNeutralProvincesWithSeaAccessSize = 0;
   }

   public final void addNeutralProvsWithSeaAccess(int nProvinceID) {
      this.lNeutralProvincesWithSeaAccess.add(nProvinceID);
   }

   public final void resetWastelandProvsWithSeaAccess() {
      this.lWastelandProvincesWithSeaAccess.clear();
   }

   public final void addWastelandProvsWithSeaAccess(int nProvinceID) {
      this.lWastelandProvincesWithSeaAccess.add(nProvinceID);
   }

   public final void rebuildPersonality() {
      REBUILD_PERSONALITYX = GameValues.gvAiCivPersonality.UPDATE_REBUILD_PERSONALITY_BASE
         + CFG.oR.nextInt(GameValues.gvAiCivPersonality.UPDATE_REBUILD_PERSONALITY_RANDOM);
   }

   public final void checkWarsLookingForPeace() {
      try {
         for (int i = CFG.core.getWarsSize() - 1; i >= 0; i--) {
            War_GameData warData = CFG.core.getWar(i);
            boolean next = false;
            int j = 0;

            while (true) {
               if (j < warData.getDefendersSize()) {
                  if (warData.getDefenderID(j).getCivID() >= 0) {
                     j++;
                     continue;
                  }

                  CFG.core.removeWarData(i);
                  next = true;
               }

               if (!next) {
                  for (int jx = 0; jx < warData.getAggressorsSize(); jx++) {
                     if (warData.getAggressorID(jx).getCivID() < 0) {
                        CFG.core.removeWarData(i);
                        next = true;
                        break;
                     }
                  }
               }

               if (!next) {
                  for (int jx = 0; jx < warData.getDefendersSize(); jx++) {
                     if (CFG.core.getCiv(warData.getDefenderID(jx).getCivID()).getNumOfProvs() == 0
                        && !CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(warData.getDefenderID(jx).getCivID()).getIdeology()).REVOLUTIONARY) {
                        for (int k = 0; k < warData.getAggressorsSize(); k++) {
                           if (!CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(warData.getAggressorID(k).getCivID()).getIdeology()).REVOLUTIONARY) {
                              CFG.core
                                 .getCiv(warData.getAggressorID(k).getCivID())
                                 .getCivDiploGD()
                                 .messageBox
                                 .addMessage(new Message_WeCanSignPeace(warData.getDefenderID(jx).getCivID()));
                           }
                        }
                     }
                  }

                  for (int jx = 0; jx < warData.getAggressorsSize(); jx++) {
                     if (CFG.core.getCiv(warData.getAggressorID(jx).getCivID()).getNumOfProvs() == 0
                        && !CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(warData.getAggressorID(jx).getCivID()).getIdeology()).REVOLUTIONARY) {
                        for (int k = 0; k < warData.getDefendersSize(); k++) {
                           if (!CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(warData.getDefenderID(k).getCivID()).getIdeology()).REVOLUTIONARY) {
                              CFG.core
                                 .getCiv(warData.getDefenderID(k).getCivID())
                                 .getCivDiploGD()
                                 .messageBox
                                 .addMessage(new Message_WeCanSignPeace(warData.getAggressorID(jx).getCivID()));
                           }
                        }
                     }
                  }

                  try {
                     if (warData.getAggressorsSize() > 0
                        && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(warData.getAggressorID(0).getCivID()).getIdeology()).REVOLUTIONARY
                        && CFG.core.getCiv(warData.getAggressorID(0).getCivID()).getNumOfProvs() == 0) {
                        try {
                           List<Boolean> lDefenders = new ArrayList<>();
                           List<Boolean> lAggressors = new ArrayList<>();

                           for (int a = warData.getAggressorsSize() - 1; a >= 0; a--) {
                              lAggressors.add(true);
                           }

                           for (int a = warData.getDefendersSize() - 1; a >= 0; a--) {
                              lDefenders.add(true);
                           }

                           Menu_PeaceTreaty.WAR_ID = i;
                           CFG.peaceTreatyData = new PeaceTreaty_Data(Menu_PeaceTreaty.WAR_ID, lDefenders, lAggressors, true);
                           int toCivID = warData.getAggressorID(0).getCivID();
                           CFG.peaceTreatyData.preparePeaceTreatyToSend(toCivID);
                           CFG.core.lPeaceTreaties.add(new PeaceTreaty_GameData_MessageData(CFG.peaceTreatyData.peaceTreatyGD));
                           String peaceTreatyTag = CFG.core.lPeaceTreaties.get(CFG.core.lPeaceTreaties.size() - 1).PEACE_TREATY_TAG;
                           GameManager.acceptPeaceTreaty(toCivID, peaceTreatyTag, true);
                           break;
                        } catch (Exception ex) {
                           CFG.exceptionStack(ex);
                        }
                     }
                  } catch (Exception exr) {
                     CFG.exceptionStack(exr);
                  }

                  if (warData.getWarTurnID() < GameCalendar.TURNID - GameValues.gvAiWar.STATUS_QUO_WAR_IS_TOO_LONG) {
                     boolean playerInWar = false;

                     for (int a = warData.getAggressorsSize() - 1; a >= 0; a--) {
                        if (CFG.core.getCiv(warData.getAggressorID(a).getCivID()).getIsPlayer()) {
                           playerInWar = true;
                           break;
                        }
                     }

                     for (int a = warData.getDefendersSize() - 1; a >= 0; a--) {
                        if (CFG.core.getCiv(warData.getDefenderID(a).getCivID()).getIsPlayer()) {
                           playerInWar = true;
                           break;
                        }
                     }

                     if (!playerInWar || CFG.SPECTATOR_MODE) {
                        try {
                           List<Boolean> lDefenders = new ArrayList<>();
                           List<Boolean> lAggressors = new ArrayList<>();

                           for (int a = warData.getAggressorsSize() - 1; a >= 0; a--) {
                              lAggressors.add(true);
                           }

                           for (int a = warData.getDefendersSize() - 1; a >= 0; a--) {
                              lDefenders.add(true);
                           }

                           Menu_PeaceTreaty.WAR_ID = i;
                           CFG.peaceTreatyData = new PeaceTreaty_Data(Menu_PeaceTreaty.WAR_ID, lDefenders, lAggressors, true);
                           int toCivID = warData.getAggressorID(0).getCivID();
                           CFG.peaceTreatyData.preparePeaceTreatyToSend(toCivID);
                           CFG.core.lPeaceTreaties.add(new PeaceTreaty_GameData_MessageData(CFG.peaceTreatyData.peaceTreatyGD));
                           String peaceTreatyTag = CFG.core.lPeaceTreaties.get(CFG.core.lPeaceTreaties.size() - 1).PEACE_TREATY_TAG;
                           GameManager.acceptPeaceTreaty(toCivID, peaceTreatyTag, true);
                        } catch (Exception ex) {
                           CFG.exceptionStack(ex);
                        }
                        break;
                     }
                  }

                  if (warData.iLastFight_InTurns
                        > (warData.wasAnyAttack ? GameValues.gvAiWar.STATUS_QUO_SINCE_LAST_ATTACK_TURNS : GameValues.gvAiWar.STATUS_QUO_TURNS_NO_ONE_ATTACKED)
                     || warData.iLastTurn_ConqueredProvince < GameCalendar.TURNID - GameValues.gvAiWar.STATUS_QUO_NO_PROGRESS) {
                     for (int jx = 0; jx < warData.getAggressorsSize(); jx++) {
                        if (!CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(warData.getAggressorID(jx).getCivID()).getIdeology()).REVOLUTIONARY) {
                           for (int k = 0; k < warData.getDefendersSize(); k++) {
                              if (!CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(warData.getDefenderID(k).getCivID()).getIdeology()).REVOLUTIONARY) {
                                 CFG.core
                                    .getCiv(warData.getDefenderID(k).getCivID())
                                    .getCivDiploGD()
                                    .messageBox
                                    .addMessage(new Message_WeCanSignPeace(warData.getAggressorID(jx).getCivID()));
                              }
                           }
                        }
                     }
                  }
               }
               break;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void turnOrders_InvestForeign() {
      try {
         for (int i = GameCalendar.TURNID % GameValues.gvAiInvest.UPDATE_FOREIGN_INVEST;
            i < CFG.core.getCivsSize();
            i += GameValues.gvAiInvest.UPDATE_FOREIGN_INVEST
         ) {
            if (!CFG.core.getCiv(i).getIsPlayer()) {
               this.aiPlaystyles.get(CFG.core.getCiv(i).getAIStyleID()).investForeign(i);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void turnOrders_End() {
      try {
         for (int i = GameCalendar.TURNID % GameValues.gvAiVassals.UPDATE_VASSALS_TRIBUTE;
            i < CFG.core.getCivsSize();
            i += GameValues.gvAiVassals.UPDATE_VASSALS_TRIBUTE
         ) {
            if (!CFG.core.getCiv(i).getIsPlayer()) {
               this.aiPlaystyles.get(CFG.core.getCiv(i).getAIStyleID()).manageVassalsTribute(i);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } finally {
         this.doneLoadingOrders = true;
      }
   }

   public final void updateMinRivals() {
      this.MIN_NUM_OF_RIVALS = (int)Math.min(GameValues.gvAiRivals.RIVALS_LIMIT, Math.ceil((CFG.oAI.NUM_OF_CIVS_IN_THE_GAME - 1) / 2.0F));
   }

   public final void buildAI_Data() {
      this.resetNeutralProvsWithSeaAccess();
      this.resetWastelandProvsWithSeaAccess();
      this.iNumOfColonizedProvcs = 0;
      this.NUM_OF_CIVS_IN_THE_GAME = 0;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         Civilization civ = CFG.core.getCiv(i);
         civ.setSeaAccess(0);
         civ.clearSeaAccess_Provinces();
         civ.clearSeaAccess_PortProvinces();
         civ.setBordersWithEnemy(0);
         civ.setNumOfNeighboringNeutralProvinces(0);
         civ.armiesPosition.clear();
         civ.armiesPositionSize = 0;
         civ.iAveragePopulation = 1L;
         civ.bordersWithNeutralProvcsID.clear();
         civ.bordersWithWastelandProvsID.clear();
         civ.civGD.civPlans.updateObsolateMissions();
         CFG.core.countAverageDevelopmentLevel_Float(i);
         civ.lProvincesWithHighRevRisk.clear();
         civ.isAtWarWithCivs.clear();
         civ.numOf_Forts = 0;
         civ.numOf_Towers = 0;
         civ.numOf_Ports = 0;
         civ.numOf_Farms = 0;
         civ.numOf_Farms_ProvincesPossibleToBuild = 0;
         civ.numOf_Workshops = 0;
         civ.numOf_Libraries = 0;
         civ.numOf_Armories = 0;
         civ.numOf_SuppliesCamp = 0;
         civ.numOf_Markets = 0;
         this.iNumOfColonizedProvcs = this.iNumOfColonizedProvcs + civ.civGD.coloniesFounded.size();
      }

      if (GameCalendar.TURNID <= 1 || CFG.SAVED_GAME_LOADED) {
         CFG.SAVED_GAME_LOADED = false;
         MapModesManager.updateMaxPopulation();
         MapModesManager.updateMaxEconomy();
      } else if (GameCalendar.TURNID % GameValues.gvUpdate.UPDATE_MAX_POPULATION_X_TURNS == 0) {
         MapModesManager.updateMaxPopulation();
      } else if (GameCalendar.TURNID % GameValues.gvUpdate.UPDATE_MAX_ECONOMY_X_TURNS == 0) {
         MapModesManager.updateMaxEconomy();
      }

      try {
         for (int i = 0; i < CFG.core.getWarsSize(); i++) {
            War_GameData warID = CFG.core.getWar(i);

            for (int j = 0; j < warID.getAggressorsSize(); j++) {
               for (int k = 0; k < warID.getDefendersSize(); k++) {
                  CFG.core.getCiv(warID.getAggressorID(j).getCivID()).isAtWarWithCivs.add(warID.getDefenderID(k).getCivID());
                  CFG.core.getCiv(warID.getDefenderID(k).getCivID()).isAtWarWithCivs.add(warID.getAggressorID(j).getCivID());
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      for (int i = 0; i < CFG.core.getCivsSize(); i++) {
         Civilization civ = CFG.core.getCiv(i);
         if (civ.getNumOfProvs() > 0) {
            this.NUM_OF_CIVS_IN_THE_GAME++;
            if (civ.isAtWarC()) {
               civ.civGD.iNumOfTurnsAtWar++;
            } else {
               civ.civGD.iNumOfTurnsAtWar -= 2;
               if (civ.civGD.iNumOfTurnsAtWar < 0) {
                  civ.civGD.iNumOfTurnsAtWar = 0;
               }
            }
         }

         for (int j = 0; j < civ.getCivRegionsSize(); j++) {
            civ.getCivRegion(j).iAveragePotential = 0;
         }
      }

      this.updateMinRivals();
      this.PLAYABLE_PROVINCES = 0;

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv()) {
            if (CFG.core.getProv(i).getWastelandLvl() >= 0) {
               if (GameCalendar.getColonizationOfWastelandIsEnabled()) {
                  for (int j = 0; j < CFG.core.getProv(i).getNeighSeaProvincesSize(); j++) {
                     if (CFG.core.getProv(CFG.core.getProv(i).getNeighSeaProvinces(j)).getLvlOfPort() == -2) {
                        this.addWastelandProvsWithSeaAccess(i);
                        break;
                     }
                  }
               }
            } else {
               this.buildProvinceData(i);
               this.PLAYABLE_PROVINCES++;
            }
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         Civilization civ = CFG.core.getCiv(i);

         try {
            for (int j = 0; j < civ.getCivRegionsSize(); j++) {
               if (civ.getCivRegion(j).getProvincesSize() > 0) {
                  civ.getCivRegion(j).iAveragePotential = civ.getCivRegion(j).iAveragePotential / civ.getCivRegion(j).getProvincesSize();
               }
            }
         } catch (Exception var5) {
         }

         civ.armiesPositionSize = civ.armiesPosition.size();
         if (civ.getNumOfProvs() > 0) {
            civ.iAveragePopulation = civ.iAveragePopulation / civ.getNumOfProvs();
         } else {
            civ.iAveragePopulation = 1L;
         }

         for (int j = 0; j < civ.getConstructionsSize(); j++) {
            if (civ.getConstruction(j).constructionType == ConstructionType.FARM) {
               civ.numOf_Farms++;
            } else if (civ.getConstruction(j).constructionType == ConstructionType.ARMOURY) {
               civ.numOf_Armories++;
            } else if (civ.getConstruction(j).constructionType == ConstructionType.MARKET) {
               civ.numOf_Markets++;
            } else if (civ.getConstruction(j).constructionType == ConstructionType.TOWER) {
               civ.numOf_Towers++;
            } else if (civ.getConstruction(j).constructionType == ConstructionType.LIBRARY) {
               civ.numOf_Libraries++;
            } else if (civ.getConstruction(j).constructionType == ConstructionType.PORT) {
               civ.numOf_Ports++;
            } else if (civ.getConstruction(j).constructionType == ConstructionType.FORT) {
               civ.numOf_Forts++;
            } else if (civ.getConstruction(j).constructionType == ConstructionType.SUPPLY) {
               civ.numOf_SuppliesCamp++;
            }
         }
      }

      this.updateFOL();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            for (int j = 0; j < CFG.core.getCiv(i).civGD.civPlans.iWarPrepsSize; j++) {
               for (int f = 0; f < CFG.core.getCiv(i).lFrontLines.size(); f++) {
                  if (CFG.core.getCiv(i).lFrontLines.get(f).iWithCivID == CFG.core.getCiv(i).civGD.civPlans.warPreps.get(j).onCivID) {
                     for (int e = 0; e < CFG.core.getCiv(i).lFrontLines.get(f).lProvinces.size(); e++) {
                        CFG.core
                           .getProv(CFG.core.getCiv(i).lFrontLines.get(f).lProvinces.get(e))
                           .addDangerLvl(
                              (int)(
                                 GameValues.gvAiProvince.DANGER_EXTRA_AT_WAR
                                    * (
                                       GameValues.gvAiProvince.DANGER_PREPARE_FOR_WAR_BASE
                                          + GameValues.gvAiProvince.DANGER_PREPARE_FOR_WAR_TURNS_LEFT
                                             / CFG.core.getCiv(i).civGD.civPlans.warPreps.get(j).iNumOfTurnsLeft
                                    )
                              )
                           );
                     }
                  }
               }
            }
         }
      }

      this.iNeutralProvincesWithSeaAccessSize = this.lNeutralProvincesWithSeaAccess.size();
   }

   public final void buildProvinceData(int i) {
      Province province = CFG.core.getProv(i);
      Civilization civProvince = CFG.core.getCiv(province.getCivId());
      province.setBordersWithEnemy(false);
      province.setDangerLvl(GameValues.gvAiProvince.DANGER_LEVEL_BASE);
      province.setPotential(GameValues.gvAiProvince.POTENTIAL_BASE);
      province.setNumOfNeighboringNeutralProvinces(0);
      province.wasInProv = false;
      if (province.getRevRisk()
         > GameValues.gvRebels.START_UPRAISE_IGNITE_REV_RISK_VALUE * GameValues.gvRebels.START_UPRAISE_IGNITE_REV_RISK_NOTIFY_CIV_BEFORE_IGNITE_MODIFIER) {
         civProvince.lProvincesWithHighRevRisk.add(i);
      }

      if (province.getCivId() > 0) {
         civProvince.numOf_Forts = civProvince.numOf_Forts + province.getLvlOfFort();
         civProvince.numOf_Towers = civProvince.numOf_Towers + province.getLvlOfWatchTower();
         if (CFG.terrainTypesManager.getPopulationGrowth(province.getTerrainTypeID()) >= 0.0F) {
            civProvince.numOf_Farms = civProvince.numOf_Farms + province.getLvlOfFarm();
            civProvince.numOf_Farms_ProvincesPossibleToBuild++;
         }

         civProvince.numOf_Workshops = civProvince.numOf_Workshops + province.getLvlOfWorkshop();
         civProvince.numOf_Libraries = civProvince.numOf_Libraries + province.getLvlOfLibrary();
         civProvince.numOf_Armories = civProvince.numOf_Armories + province.getLvlOfArmoury();
         civProvince.numOf_Markets = civProvince.numOf_Markets + province.getLvlOfMarket();
         civProvince.numOf_SuppliesCamp = civProvince.numOf_SuppliesCamp + province.getLvlOfSupply();
         if (province.getLvlOfPort() > 0) {
            civProvince.numOf_Ports = civProvince.numOf_Ports + province.getLvlOfPort();
            civProvince.addSeaAccess_PortProvinces(i);
         }

         if (province.getNeighSeaProvincesSize() > 0) {
            civProvince.addSeaAccess_Provinces(i);
         }

         for (int k = 0; k < province.getCivsSize(); k++) {
            if (province.getArmyID(k) > 0) {
               CFG.core.getCiv(province.getCivId(k)).armiesPosition.add(i);
            }
         }

         for (int j = 0; j < province.getNeighProvincesSize(); j++) {
            if (CFG.core.getProv(province.getNeighProvinces(j)).getWastelandLvl() >= 0) {
               civProvince.bordersWithWastelandProvsID.add(province.getNeighProvinces(j));
            } else if (CFG.core.getProv(province.getNeighProvinces(j)).getCivId() == 0) {
               civProvince.bordersWithNeutralProvcsID.add(province.getNeighProvinces(j));
            }
         }
      } else if (province.getSeaProv()) {
         for (int k = 1; k < province.getCivsSize(); k++) {
            if (province.getArmyID(k) > 0) {
               CFG.core.getCiv(province.getCivId(k)).armiesPosition.add(i);
            }
         }
      }

      if (province.getWasAttacked() > 0) {
         province.addDangerLvl(
            (int)(
               province.isCapital()
                  ? GameValues.gvAiProvince.DANGER_PROVINCE_WAS_ATTACKED_CAPITAL
                  : GameValues.gvAiProvince.DANGER_PROVINCE_WAS_ATTACKED
                     * (
                        (
                              100.0F
                                 - (float)(GameValues.gvAiProvince.DANGER_PROVINCE_WAS_ATTACKED_ARMY_IN_PROVINCE_MODIFIER_100 * province.getArmyID(0))
                                    / civProvince.getNumberOfUnits()
                           )
                           / 100.0F
                     )
            )
         );
         province.setArmyWasRecruited(0);
         province.setWasAttacked(province.getWasAttacked() - 1);
      }

      province.addPotentialP(province.getNeighProvincesSize());
      province.addPotentialP(province.getNeighSeaProvincesSize());
      province.addPotentialP((int)((float)(GameValues.gvAiProvince.POTENTIAL_POPULATION * province.getPop().getPops()) / MapModesManager.POPULATION_MAX));
      province.addPotentialP((int)(GameValues.gvAiProvince.POTENTIAL_GROWTH_RATE * province.getGrowthRate_Pop_WithFarm()));
      province.addPotentialP((int)((float)(GameValues.gvAiProvince.POTENTIAL_ECONOMY * province.getEco()) / MapModesManager.ECONOMY_MAX));
      province.addPotentialP((int)(GameValues.gvAiProvince.POTENTIAL_DEVELOPMENT * province.getDeveLvl()));
      province.addDangerLvl((int)(province.getRevRisk() * GameValues.gvAiProvince.DANGER_REV_RISK_MODIFIER));
      if (province.getCivId() == 0) {
         province.addPotentialP(
            GameValues.gvAiProvince.POTENTIAL_NEUTRAL_BASE
               + (int)(
                  (
                        GameValues.gvAiProvince.POTENTIAL_NEUTRAL_GROWTH_RATE_BASE
                           + GameValues.gvAiProvince.POTENTIAL_NEUTRAL_GROWTH_RATE_NEIGH_PROVINCES_BASE
                              * (
                                 GameValues.gvAiProvince.POTENTIAL_NEUTRAL_GROWTH_RATE_NEIGH_PROVINCES_BASE_MODIFIER
                                    + GameValues.gvAiProvince.POTENTIAL_NEUTRAL_GROWTH_RATE_NEIGH_PROVINCES_BASE_PER_PROVINCE
                                       * province.getNeighProvincesSize()
                              )
                     )
                     * province.getGrowthRate_Pop_WithFarm()
               )
         );

         for (int j = 0; j < province.getNeighSeaProvincesSize(); j++) {
            if (CFG.core.getProv(province.getNeighSeaProvinces(j)).getLvlOfPort() == -2) {
               this.addNeutralProvsWithSeaAccess(i);
               break;
            }
         }
      } else {
         civProvince.iAveragePopulation = civProvince.iAveragePopulation + province.getPop().getPops();
         if (province.getLvlOfWatchTower() > 0) {
            province.addPotentialP(GameValues.gvAiProvince.POTENTIAL_LVL_WATCH_TOWER * province.getLvlOfWatchTower() * province.getNeighProvincesSize());
         }

         province.addPotentialP(GameValues.gvAiProvince.POTENTIAL_LVL_PORT * province.getLvlOfPort() * province.getNeighProvincesSize());
         province.addPotentialP(GameValues.gvAiProvince.POTENTIAL_LVL_FORT * province.getLvlOfFort());
         province.addPotentialP(GameValues.gvAiProvince.POTENTIAL_LVL_FARM * province.getLvlOfFarm());
         province.addPotentialP(GameValues.gvAiProvince.POTENTIAL_LVL_WORKSHOP * province.getLvlOfWorkshop());
         if (province.getNeighSeaProvincesSize() > 0) {
            civProvince.setSeaAccess(civProvince.getSeaAccess() + 1);
         }

         int nNeighbooringOwnProvinces = 0;

         for (int j = 0; j < province.getNeighProvincesSize(); j++) {
            Province neighProvince = CFG.core.getProv(province.getNeighProvinces(j));
            if (neighProvince.getCivId() > 0) {
               if (province.getCivId() != neighProvince.getCivId()
                  && civProvince.getPuppetOfCiv() != CFG.core.getCiv(neighProvince.getCivId()).getPuppetOfCiv()) {
                  if (CFG.core.getCivsAtWar(province.getCivId(), neighProvince.getCivId())) {
                     province.setBordersWithEnemy(true);
                     province.addDangerLvl(
                        (int)(
                           (
                                 province.isCapital()
                                    ? GameValues.gvAiProvince.DANGER_NEIGH_PROVINCE_AT_WAR_CAPITAL
                                    : GameValues.gvAiProvince.DANGER_NEIGH_PROVINCE_AT_WAR
                              )
                              * (province.getWasAttacked() > 0 ? GameValues.gvAiProvince.DANGER_NEIGH_PROVINCE_AT_WAR_WAS_ATTACKED_MODIFIER : 1.0F)
                              * (neighProvince.getWasConquered() + 1)
                        )
                     );
                  }

                  if (!CFG.core.getCivsAreAllied(province.getCivId(), neighProvince.getCivId())
                     && civProvince.getPuppetOfCiv() != CFG.core.getCiv(neighProvince.getCivId()).getPuppetOfCiv()
                     && CFG.core.getDefensivePact(province.getCivId(), neighProvince.getCivId()) == 0
                     && CFG.core.getGuarantee(province.getCivId(), neighProvince.getCivId()) == 0
                     && CFG.core.getCivNonAggressionPact(province.getCivId(), neighProvince.getCivId()) == 0
                     && CFG.core.getCivTruce(province.getCivId(), neighProvince.getCivId()) < 4) {
                     province.addDangerLvl(
                        province.isCapital()
                           ? GameValues.gvAiProvince.DANGER_NEIGH_PROVINCE_DIFFERENT_CIV_CAPITAL
                           : GameValues.gvAiProvince.DANGER_NEIGH_PROVINCE_DIFFERENT_CIV
                     );
                     province.addDangerLvl(
                        (int)(
                           (
                                 province.isCapital()
                                    ? GameValues.gvAiProvince.DANGER_DIFFERENT_CIV_BASE_CAPITAL
                                    : GameValues.gvAiProvince.DANGER_DIFFERENT_CIV_BASE
                              )
                              * (
                                 CFG.core.getCivsAtWar(province.getCivId(), neighProvince.getCivId())
                                    ? GameValues.gvAiProvince.DANGER_AT_WAR_RELATION_MULTIPLIER * (neighProvince.getWasConquered() + 1)
                                    : Math.max(
                                       GameValues.gvAiProvince.DANGER_RELATION_MIN,
                                       GameValues.gvAiProvince.DANGER_RELATION_BASE
                                          - CFG.core.getCivRelationOfCivB(province.getCivId(), neighProvince.getCivId())
                                             / GameValues.gvAiProvince.DANGER_RELATION_DIVISOR
                                    )
                              )
                              * (
                                 GameValues.gvAiProvince.DANGER_PROVINCE_COUNT_BASE
                                    + Math.min(
                                       GameValues.gvAiProvince.DANGER_PROVINCE_COUNT_MAX,
                                       (float)CFG.core.getCiv(neighProvince.getCivId()).getNumOfProvs()
                                          / civProvince.getNumOfProvs()
                                          / province.getNeighProvincesSize()
                                    )
                              )
                        )
                     );
                  }

                  province.addPotentialP(
                     -(
                        (int)(
                           civProvince.civGD.civPers.POTENTIAL_POPULATION
                              * GameValues.gvAiProvince.POTENTIAL_NEIGHBOR_DIFFERENT_OWNER_MODIFIER
                              * neighProvince.getPop().getPops()
                              / MapModesManager.POPULATION_MAX
                        )
                     )
                  );
                  province.addPotentialP(
                     -(
                        (int)(
                           civProvince.civGD.civPers.POTENTIAL_ECONOMY
                              * GameValues.gvAiProvince.POTENTIAL_NEIGHBOR_DIFFERENT_OWNER_MODIFIER
                              * neighProvince.getEco()
                              / MapModesManager.ECONOMY_MAX
                        )
                     )
                  );
                  province.addPotentialP(GameValues.gvAiProvince.POTENTIAL_NEIGHBOR_DIFFERENT_OWNER_FLAT_PENALTY);
               } else {
                  province.addPotentialP(GameValues.gvAiProvince.POTENTIAL_NEIGHBOR_SAME_OWNER_BONUS);
                  nNeighbooringOwnProvinces++;
               }
            } else {
               province.setNumOfNeighboringNeutralProvinces(province.getNumOfNeighboringNeutralProvinces() + 1);
               province.addPotentialP(
                  GameValues.gvAiProvince.POTENTIAL_NEUTRAL_NEIGH_BASE
                     + (int)(GameValues.gvAiProvince.POTENTIAL_NEUTRAL_NEIGH_GROWTH_MULTIPLIER * neighProvince.getGrowthRate_Pop())
               );
            }

            province.addPotentialP((int)(civProvince.civGD.civPers.POTENTIAL_POPULATION * neighProvince.getPop().getPops() / MapModesManager.POPULATION_MAX));
            province.addPotentialP((int)(civProvince.civGD.civPers.POTENTIAL_ECONOMY * neighProvince.getEco() / MapModesManager.ECONOMY_MAX));
         }

         if (nNeighbooringOwnProvinces > 0) {
            province.setDangerLvl(
               (int)(province.getDangerLvl() + civProvince.civGD.civPers.DANGER_EXTRA_PER_OWN_PROVINCE * nNeighbooringOwnProvinces * province.getDangerLvl())
            );
         }

         if (province.getBordersWithEnemy()) {
            province.addDangerLvl(GameValues.gvAiProvince.DANGER_EXTRA_AT_WAR);
         }

         if (province.isCapital()) {
            province.addPotentialP(GameValues.gvAiProvince.POTENTIAL_CAPITAL);
            if (province.getNeighSeaProvincesSize() > 0) {
               province.addDangerLvl(
                  GameValues.gvAiProvince.DANGER_CAPITAL_SEA_BASE
                     + GameValues.gvAiProvince.DANGER_CAPITAL_SEA_PER_NEIGHBOR * province.getNeighSeaProvincesSize()
               );
            }
         }
      }

      for (int j = 0; j < province.getNeighSeaProvincesSize(); j++) {
         for (int k = 1; k < CFG.core.getProv(province.getNeighSeaProvinces(j)).getCivsSize(); k++) {
            if (CFG.core.getCivsAtWar(province.getCivId(), CFG.core.getProv(province.getNeighSeaProvinces(j)).getCivId(k))) {
               province.addDangerLvl(
                  (int)(
                     (province.isCapital() ? GameValues.gvAiProvince.DANGER_SEA_AT_WAR_CAPITAL : GameValues.gvAiProvince.DANGER_SEA_AT_WAR)
                        * Math.min(1.0F * CFG.core.getProv(province.getNeighSeaProvinces(j)).getArmyID(k) / Math.max(province.getArmyID(0), 1.0F), 2.0F)
                  )
               );
            } else if (CFG.core.getCivRelationOfCivB(province.getCivId(), CFG.core.getProv(province.getNeighSeaProvinces(j)).getCivId(k))
               < GameValues.gvAiProvince.DANGER_SEA_BAD_RELATIONS_VALUE) {
               province.addDangerLvl(
                  (int)(
                     (province.isCapital() ? GameValues.gvAiProvince.DANGER_SEA_BAD_RELATIONS_CAPITAL : GameValues.gvAiProvince.DANGER_SEA_BAD_RELATIONS)
                        * Math.min(1.0F * CFG.core.getProv(province.getNeighSeaProvinces(j)).getArmyID(k) / Math.max(province.getArmyID(0), 1.0F), 2.0F)
                        * (-CFG.core.getCivRelationOfCivB(province.getCivId(), CFG.core.getProv(province.getNeighSeaProvinces(j)).getCivId(k)) / 100.0F)
                  )
               );
            }
         }
      }

      try {
         if (province.getArmyID(0) > 0) {
            province.setDangerLevel_WithArmy(
               (int)Math.ceil(
                  province.getDangerLvl() * (1.0F - civProvince.civGD.civPers.DANGER_PERC_OF_UNITS * province.getArmyID(0) / civProvince.getNumberOfUnits())
               )
            );
         } else {
            province.setDangerLevel_WithArmy(province.getDangerLvl());
         }
      } catch (Exception ex) {
         province.setDangerLevel_WithArmy(province.getDangerLvl());
         CFG.exceptionStack(ex);
      }

      if (province.getLvlOfFort() > 0) {
         province.setPotential((int)Math.ceil(province.getPotential() * GameValues.gvAiProvince.POTENTIAL_FORT_REDUCTION_MULTIPLIER));
      }

      if (province.getCivId() > 0) {
         try {
            Civilization_Region var10000 = civProvince.getCivRegion(province.getCivRegionID());
            var10000.iAveragePotential = var10000.iAveragePotential + province.getPotential();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      try {
         if (province.getCivId() > 0 && civProvince.getCivRegion(province.getCivRegionID()).isKeyRegion) {
            province.setDangerLvl((int)(province.getDangerLvl() * civProvince.civGD.civPers.DANGER_EXTRA_KEY_REGION));
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      if (province.getNeighProvinceOfCivWasLost() > 0) {
         province.addDangerLvl(
            (int)(province.getDangerLvl() * GameValues.gvAiProvince.DANGER_NEIGHBOR_PROVINCE_LOST_MULTIPLIER * province.getNeighProvinceOfCivWasLost())
         );
      }

      if (province.getArmyWasRecruited() > 0) {
         province.setArmyWasRecruited(province.getArmyWasRecruited() - 1);
      }

      if (province.getBordersWithEnemy()) {
         civProvince.setBordersWithEnemy(civProvince.getBordersWithEnemy() + 1);
      }

      if (province.getNumOfNeighboringNeutralProvinces() > 0) {
         civProvince.setNumOfNeighboringNeutralProvinces(civProvince.getNumOfNeighboringNeutralProvinces() + province.getNumOfNeighboringNeutralProvinces());
      }

      province.setWasConquered((byte)(province.getWasConquered() - 1));
      province.setNeighProvinceOfCivWasLost((byte)(province.getNeighProvinceOfCivWasLost() - 1));
   }

   public final List<AI_NeighProvinces_Army> getAllNeighboringProvcsInRange_WithArmyToRegroup(
      int nProvinceID,
      int nCivID,
      int iRange,
      boolean onlyTrueOwner,
      boolean dontBreakIfNotFoundRecentlyProvince,
      List<AI_NeighProvinces_Army> out,
      List<Integer> was,
      int nRequiredArmy
   ) {
      List<Integer> recentlyAdded = new ArrayList<>();
      recentlyAdded.add(nProvinceID);
      was.add(nProvinceID);
      CFG.core.getProv(nProvinceID).wasInProv = true;
      List<Integer> currProvinces = new ArrayList<>();
      int nIteration_Distance = 0;
      int nArmyCollected = 0;

      while (iRange-- > 0 && (dontBreakIfNotFoundRecentlyProvince || !recentlyAdded.isEmpty())) {
         currProvinces.clear();
         nIteration_Distance++;

         for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
            boolean wasntAdded = true;

            for (int j = currProvinces.size() - 1; j >= 0; j--) {
               if (currProvinces.get(j) == recentlyAdded.get(a)) {
                  wasntAdded = false;
                  break;
               }
            }

            if (wasntAdded) {
               currProvinces.add(recentlyAdded.get(a));
            }
         }

         recentlyAdded.clear();

         for (int a = currProvinces.size() - 1; a >= 0; a--) {
            for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
               if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                  was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                  if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId() == nCivID
                     && (
                        !onlyTrueOwner
                           || CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId()
                              == CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getTrueOwnerOfProv()
                     )) {
                     if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getArmyCivID1(nCivID)
                           - CFG.core.getCiv(nCivID).civGD.civPlans.haveMission_Army(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i))
                        > 0) {
                        int tArmy = CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getArmyCivID1(nCivID)
                           - CFG.core.getCiv(nCivID).civGD.civPlans.haveMission_Army(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                        nArmyCollected += tArmy;
                        out.add(new AI_NeighProvinces_Army(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance, tArmy));
                     }

                     recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  }
               }
            }
         }

         if (nArmyCollected >= nRequiredArmy) {
            break;
         }
      }

      for (int j = was.size() - 1; j >= 0; j--) {
         CFG.core.getProv(was.get(j)).wasInProv = false;
      }

      recentlyAdded.clear();
      List<Integer> var17 = null;
      was.clear();
      List<Integer> var16 = null;
      return out;
   }

   public final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_RecruitAtWAr(
      int nProvinceID,
      int nCivID,
      int iRange,
      boolean onlyTrueOwner,
      boolean dontBreakIfNotFoundRecentlyProvince,
      List<AI_NeighProvinces> out,
      List<Integer> was
   ) {
      List<Integer> recentlyAdded = new ArrayList<>();
      recentlyAdded.add(nProvinceID);
      was.add(nProvinceID);
      CFG.core.getProv(nProvinceID).wasInProv = true;
      List<Integer> currProvinces = new ArrayList<>();
      int nIteration_Distance = 0;
      int iFirstFoundRange = -1;

      while ((nIteration_Distance < iRange || out.size() == 0) && recentlyAdded.size() > 0) {
         currProvinces.clear();
         nIteration_Distance++;

         for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
            boolean wasntAdded = true;

            for (int j = currProvinces.size() - 1; j >= 0; j--) {
               if (currProvinces.get(j) == recentlyAdded.get(a)) {
                  wasntAdded = false;
                  break;
               }
            }

            if (wasntAdded) {
               currProvinces.add(recentlyAdded.get(a));
            }
         }

         recentlyAdded.clear();

         for (int a = currProvinces.size() - 1; a >= 0; a--) {
            for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
               if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                  was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                  if (CFG.core.isAlly(nCivID, CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId())
                     || CFG.core.getMilitaryAccess(nCivID, CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId()) > 0) {
                     if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).isOccupied()
                        && nCivID == CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId()
                        && CFG.core.getCiv(nCivID).isRAIP(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)) < 0) {
                        out.add(new AI_NeighProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance));
                        if (iFirstFoundRange < 0) {
                           iFirstFoundRange = nIteration_Distance;
                           iRange += 4;
                        }
                     }

                     recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  }
               }
            }
         }

         if (iFirstFoundRange > 0 && iFirstFoundRange + 8 < nIteration_Distance) {
            break;
         }
      }

      for (int j = was.size() - 1; j >= 0; j--) {
         CFG.core.getProv(was.get(j)).wasInProv = false;
      }

      recentlyAdded.clear();
      List<Integer> var16 = null;
      was.clear();
      List<Integer> var15 = null;
      return out;
   }

   public final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_Recruit(
      int nProvinceID,
      int nCivID,
      int iRange,
      boolean onlyTrueOwner,
      boolean dontBreakIfNotFoundRecentlyProvince,
      List<AI_NeighProvinces> out,
      List<Integer> was
   ) {
      List<Integer> recentlyAdded = new ArrayList<>();
      recentlyAdded.add(nProvinceID);
      was.add(nProvinceID);
      CFG.core.getProv(nProvinceID).wasInProv = true;
      List<Integer> currProvinces = new ArrayList<>();
      int nIteration_Distance = 0;

      while (iRange-- > 0 && (dontBreakIfNotFoundRecentlyProvince || recentlyAdded.size() > 0)) {
         currProvinces.clear();
         nIteration_Distance++;

         for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
            boolean wasntAdded = true;

            for (int j = currProvinces.size() - 1; j >= 0; j--) {
               if (currProvinces.get(j) == recentlyAdded.get(a)) {
                  wasntAdded = false;
                  break;
               }
            }

            if (wasntAdded) {
               currProvinces.add(recentlyAdded.get(a));
            }
         }

         recentlyAdded.clear();

         for (int a = currProvinces.size() - 1; a >= 0; a--) {
            for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
               if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                  was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                  if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId() == nCivID) {
                     if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).isOccupied()
                        && CFG.core.getCiv(nCivID).isRAIP(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)) < 0) {
                        out.add(new AI_NeighProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance));
                     }

                     recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  }
               }
            }
         }
      }

      for (int j = was.size() - 1; j >= 0; j--) {
         CFG.core.getProv(was.get(j)).wasInProv = false;
      }

      recentlyAdded.clear();
      List<Integer> var15 = null;
      was.clear();
      List<Integer> var14 = null;
      return out;
   }

   public static final void fFBRA(int civID) {
      CFG.core.getCiv(civID).armiesPosition.clear();

      for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
         Province province = CFG.core.getProv(CFG.core.getCiv(civID).getProvID(i));
         if (province.getArmyCivID1(civID) > 0) {
            CFG.core.getCiv(civID).armiesPosition.add(CFG.core.getCiv(civID).getProvID(i));
         }
      }

      CFG.core.getCiv(civID).armiesPositionSize = CFG.core.getCiv(civID).armiesPosition.size();
   }

   public final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_Clear(
      int nProvinceID,
      int nCivID,
      int iRange,
      boolean onlyTrueOwner,
      boolean dontBreakIfNotFoundRecentlyProvince,
      List<AI_NeighProvinces> out,
      List<Integer> was
   ) {
      List<Integer> recentlyAdded = new ArrayList<>();
      recentlyAdded.add(nProvinceID);
      was.add(nProvinceID);
      CFG.core.getProv(nProvinceID).wasInProv = true;
      List<Integer> currProvinces = new ArrayList<>();
      int nIteration_Distance = 0;

      while (iRange-- > 0 && (dontBreakIfNotFoundRecentlyProvince || !recentlyAdded.isEmpty())) {
         currProvinces.clear();
         nIteration_Distance++;

         for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
            boolean wasntAdded = true;

            for (int j = currProvinces.size() - 1; j >= 0; j--) {
               if (currProvinces.get(j) == recentlyAdded.get(a)) {
                  wasntAdded = false;
                  break;
               }
            }

            if (wasntAdded) {
               currProvinces.add(recentlyAdded.get(a));
            }
         }

         recentlyAdded.clear();

         for (int a = currProvinces.size() - 1; a >= 0; a--) {
            for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
               if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                  was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                  if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId() == nCivID
                     && (
                        !onlyTrueOwner
                           || CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId()
                              == CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getTrueOwnerOfProv()
                     )) {
                     out.add(new AI_NeighProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance));
                     recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  }
               }
            }
         }
      }

      for (int j = was.size() - 1; j >= 0; j--) {
         CFG.core.getProv(was.get(j)).wasInProv = false;
      }

      recentlyAdded.clear();
      List<Integer> var15 = null;
      was.clear();
      List<Integer> var14 = null;
      return out;
   }

   public final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_OnlyOwn_Clear(
      int nProvinceID,
      int nCivID,
      int iRange,
      boolean onlyTrueOwner,
      boolean dontBreakIfNotFoundRecentlyProvince,
      List<AI_NeighProvinces> out,
      List<Integer> was
   ) {
      List<Integer> recentlyAdded = new ArrayList<>();
      recentlyAdded.add(nProvinceID);
      was.add(nProvinceID);
      CFG.core.getProv(nProvinceID).wasInProv = true;
      List<Integer> currProvinces = new ArrayList<>();
      int nIteration_Distance = 0;
      int iFirstFoundRange = -1;

      while (iRange-- > 0) {
         currProvinces.clear();
         nIteration_Distance++;

         for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
            boolean wasntAdded = true;

            for (int j = currProvinces.size() - 1; j >= 0; j--) {
               if (currProvinces.get(j) == recentlyAdded.get(a)) {
                  wasntAdded = false;
                  break;
               }
            }

            if (wasntAdded) {
               currProvinces.add(recentlyAdded.get(a));
            }
         }

         recentlyAdded.clear();

         for (int a = currProvinces.size() - 1; a >= 0; a--) {
            for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
               if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                  was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                  if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId() == nCivID) {
                     out.add(new AI_NeighProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance));
                     iFirstFoundRange = nIteration_Distance;
                  }

                  recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
               }
            }
         }

         if (iFirstFoundRange > 0 && iFirstFoundRange + 4 < nIteration_Distance) {
            break;
         }
      }

      for (int j = was.size() - 1; j >= 0; j--) {
         CFG.core.getProv(was.get(j)).wasInProv = false;
      }

      recentlyAdded.clear();
      List<Integer> var16 = null;
      was.clear();
      List<Integer> var15 = null;
      return out;
   }

   public final int getLoadingTurnActionsOfCivID() {
      return this.iLoadingTurnActionsOfCivID;
   }

   public final void setLoadingTurnActionsOfCivID(int iLoadingTurnActionsOfCivID) {
      this.iLoadingTurnActionsOfCivID = iLoadingTurnActionsOfCivID;
   }

   public final void updateExpand() {
      if (!GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES) {
         this.expandNeutral = new AI.Expand() {
            @Override
            public boolean expandToNeutralProvinces(int nCivID) {
               return AI.this.expandToNeutralProvinces_Out(nCivID, true);
            }
         };
      } else {
         this.expandNeutral = new AI.Expand() {
            @Override
            public boolean expandToNeutralProvinces(int nCivID) {
               return false;
            }
         };
      }
   }

   public final void expandToNeutralProvinces_Run(int nCivID) {
      for (int k = CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
         if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.EXPAND_NETURAL_PROVINCE
            && CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).action(nCivID)) {
            CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).onRemove();
            CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.remove(k);
         }
      }
   }

   public final boolean expandToNeutralProvinces_Out(int nCivID, boolean maybeGoToTheSea) {
      try {
         if (CFG.core.getCiv(nCivID).getBordersWithEnemy() == 0) {
            this.expandToNeutralProvinces_Run(nCivID);
            if (CFG.core.getCiv(nCivID).getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE) {
               return false;
            }

            if (!CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.isEmpty()
               && (
                  this.iNeutralProvincesWithSeaAccessSize <= 0
                     || !maybeGoToTheSea
                     || CFG.oR.nextInt(100) >= 5
                     || CFG.core.getCiv(nCivID).getGold() <= BuildingsManager.getPort_BuildCost(1, CFG.core.getCiv(nCivID).getProvID(0))
               )) {
               int recruitableArmyMax = (int)(CFG.core.getCiv(nCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT);
               List<AI.NeutralProvinces> possibleProvinces = new ArrayList<>();

               for (int i = CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.size() - 1; i >= 0; i--) {
                  if (CFG.core.getProv(CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.get(i)).getArmyID(0) + 2
                     < recruitableArmyMax + CFG.core.getCiv(nCivID).getNumberOfUnits()) {
                     possibleProvinces.add(new AI.NeutralProvinces(CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.get(i), nCivID));
                  }
               }

               if (!possibleProvinces.isEmpty()) {
                  List<Integer> sorted = new ArrayList<>();
                  List<Integer> tempIDs = new ArrayList<>();
                  int i = 0;

                  for (int iSize = possibleProvinces.size(); i < iSize; i++) {
                     tempIDs.add(i);
                  }

                  while (!tempIDs.isEmpty()) {
                     i = 0;

                     for (int ix = tempIDs.size() - 1; ix > 0; ix--) {
                        if (possibleProvinces.get(tempIDs.get(i)).iScore < possibleProvinces.get(tempIDs.get(ix)).iScore) {
                           i = ix;
                        }
                     }

                     sorted.add(tempIDs.get(i));
                     tempIDs.remove(i);
                  }

                  i = 0;

                  for (int iSize = sorted.size(); i < iSize; i++) {
                     List<Integer> possibleFrom = new ArrayList<>();

                     for (int k = 0; k < CFG.core.getProv(possibleProvinces.get(sorted.get(i)).iProvinceID).getNeighProvincesSize(); k++) {
                        if (CFG.core.getProv(CFG.core.getProv(possibleProvinces.get(sorted.get(i)).iProvinceID).getNeighProvinces(k)).getCivId() == nCivID) {
                           possibleFrom.add(CFG.core.getProv(possibleProvinces.get(sorted.get(i)).iProvinceID).getNeighProvinces(k));
                        }
                     }

                     List<Integer> canMoveImmediately = new ArrayList<>();

                     for (int k = possibleFrom.size() - 1; k >= 0; k--) {
                        if (CFG.core.getProv(possibleFrom.get(k)).getArmyCivID1(nCivID)
                              - CFG.core.getCiv(nCivID).civGD.civPlans.haveMission_Army(possibleFrom.get(k))
                           > CFG.core.getProv(possibleProvinces.get(sorted.get(i)).iProvinceID).getArmyID(0)) {
                           canMoveImmediately.add(possibleFrom.get(k));
                        }
                     }

                     if (canMoveImmediately.isEmpty()) {
                        if (CFG.core
                           .getCiv(nCivID)
                           .civGD
                           .civPlans
                           .addNewArmyMission(
                              possibleProvinces.get(sorted.get(i)).iProvinceID,
                              new CivArmyMission_ExpandNeutralProvince(nCivID, possibleProvinces.get(sorted.get(i)).iProvinceID)
                           )) {
                        }
                     } else {
                        int randID = CFG.oR.nextInt(canMoveImmediately.size());
                        int numOfNeutral = 0;

                        for (int k = 0; k < CFG.core.getProv(canMoveImmediately.get(randID)).getNeighProvincesSize(); k++) {
                           if (CFG.core.getProv(CFG.core.getProv(canMoveImmediately.get(randID)).getNeighProvinces(k)).getCivId() == 0
                              && !CFG.core.getCiv(nCivID).isMovingUnitsToProvID(CFG.core.getProv(canMoveImmediately.get(randID)).getNeighProvinces(k))) {
                              numOfNeutral++;
                           }
                        }

                        int tArmyToMove = CFG.core.getProv(canMoveImmediately.get(randID)).getArmyCivID1(nCivID);
                        if (numOfNeutral > 1) {
                           tArmyToMove = CFG.core.getProv(possibleProvinces.get(sorted.get(i)).iProvinceID).getArmyID(0) + 5 + CFG.oR.nextInt(5);
                        }

                        if (!CFG.gameAction
                           .moveArmyAction(canMoveImmediately.get(randID), possibleProvinces.get(sorted.get(i)).iProvinceID, tArmyToMove, nCivID, true, false)) {
                           break;
                        }
                     }
                  }
               } else {
                  for (int i = CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.size() - 1; i >= 0; i--) {
                     possibleProvinces.add(new AI.NeutralProvinces(CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.get(i), nCivID));
                  }

                  int tBest = 0;

                  for (int i = possibleProvinces.size() - 1; i > 0; i--) {
                     if (possibleProvinces.get(tBest).iScore < possibleProvinces.get(i).iScore) {
                        tBest = i;
                     }
                  }

                  CFG.core
                     .getCiv(nCivID)
                     .civGD
                     .civPlans
                     .addNewArmyMission(
                        possibleProvinces.get(tBest).iProvinceID, new CivArmyMission_ExpandNeutralProvince(nCivID, possibleProvinces.get(tBest).iProvinceID)
                     );
               }
            } else if (maybeGoToTheSea) {
               maybeGoToTheSea = false;
               if (this.iNeutralProvincesWithSeaAccessSize > 0) {
                  List<AI.NeutralProvinces> possibleTo = new ArrayList<>();
                  List<Integer> possibleTo_MoveFrom = new ArrayList<>();

                  for (int i = 0; i < CFG.core.getCiv(nCivID).getCivRegionsSize(); i++) {
                     if (CFG.core.getCiv(nCivID).getCivRegion(i).getSeaAccess()) {
                        for (int j = 0; j < CFG.core.getCiv(nCivID).getCivRegion(i).getProvincesSize(); j++) {
                           if (CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getLvlOfPort() > 0) {
                              for (int k = 0; k < CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvincesSize(); k++) {
                                 for (int o = 0;
                                    o
                                       < CFG.core
                                          .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k))
                                          .getNeighProvincesSize();
                                    o++
                                 ) {
                                    if (!CFG.core
                                          .getProv(
                                             CFG.core
                                                .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k))
                                                .getNeighProvinces(o)
                                          )
                                          .getSeaProv()
                                       && CFG.core
                                             .getProv(
                                                CFG.core
                                                   .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k))
                                                   .getNeighProvinces(o)
                                             )
                                             .getWastelandLvl()
                                          < 0
                                       && CFG.core
                                             .getProv(
                                                CFG.core
                                                   .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k))
                                                   .getNeighProvinces(o)
                                             )
                                             .getCivId()
                                          == 0) {
                                       possibleTo.add(
                                          new AI.NeutralProvinces(
                                             CFG.core
                                                .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k))
                                                .getNeighProvinces(o),
                                             nCivID
                                          )
                                       );
                                       possibleTo_MoveFrom.add(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j));
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  for (int i = 0; i < CFG.core.getCiv(nCivID).getCivRegionsSize(); i++) {
                     if (CFG.core.getCiv(nCivID).getCivRegion(i).getSeaAccess()) {
                        for (int j = 0; j < CFG.core.getCiv(nCivID).getCivRegion(i).getProvincesSize(); j++) {
                           if (CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getLvlOfPort() > 0) {
                              for (int k = 0; k < CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvincesSize(); k++) {
                                 for (int o = 0;
                                    o
                                       < CFG.core
                                          .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k))
                                          .getNeighProvincesSize();
                                    o++
                                 ) {
                                    if (CFG.core
                                       .getProv(
                                          CFG.core
                                             .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k))
                                             .getNeighProvinces(o)
                                       )
                                       .getSeaProv()) {
                                       for (int z = 0;
                                          z
                                             < CFG.core
                                                .getProv(
                                                   CFG.core
                                                      .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k))
                                                      .getNeighProvinces(o)
                                                )
                                                .getNeighProvincesSize();
                                          z++
                                       ) {
                                          if (!CFG.core
                                                .getProv(
                                                   CFG.core
                                                      .getProv(
                                                         CFG.core
                                                            .getProv(
                                                               CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k)
                                                            )
                                                            .getNeighProvinces(o)
                                                      )
                                                      .getNeighProvinces(z)
                                                )
                                                .getSeaProv()
                                             && CFG.core
                                                   .getProv(
                                                      CFG.core
                                                         .getProv(
                                                            CFG.core
                                                               .getProv(
                                                                  CFG.core
                                                                     .getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j))
                                                                     .getNeighSeaProvinces(k)
                                                               )
                                                               .getNeighProvinces(o)
                                                         )
                                                         .getNeighProvinces(z)
                                                   )
                                                   .getWastelandLvl()
                                                < 0
                                             && CFG.core
                                                   .getProv(
                                                      CFG.core
                                                         .getProv(
                                                            CFG.core
                                                               .getProv(
                                                                  CFG.core
                                                                     .getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j))
                                                                     .getNeighSeaProvinces(k)
                                                               )
                                                               .getNeighProvinces(o)
                                                         )
                                                         .getNeighProvinces(z)
                                                   )
                                                   .getCivId()
                                                == 0) {
                                             possibleTo.add(
                                                new AI.NeutralProvinces(
                                                   CFG.core
                                                      .getProv(
                                                         CFG.core
                                                            .getProv(
                                                               CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighSeaProvinces(k)
                                                            )
                                                            .getNeighProvinces(o)
                                                      )
                                                      .getNeighProvinces(z),
                                                   nCivID
                                                )
                                             );
                                             possibleTo_MoveFrom.add(CFG.core.getCiv(nCivID).getCivRegion(i).getProvince(j));
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (!possibleTo.isEmpty()) {
                     int tBest = 0;

                     for (int i = possibleTo.size() - 1; i > 0; i--) {
                        if (possibleTo.get(tBest).iScore < possibleTo.get(i).iScore) {
                           tBest = i;
                        }
                     }

                     int neutralArmy = CFG.core.getProv(possibleTo.get(tBest).iProvinceID).getArmyID(0)
                        + 6
                        - CFG.core.getCiv(nCivID).isMovingUnitsToProvID_Num(possibleTo.get(tBest).iProvinceID)
                        - CFG.core.getCiv(nCivID).civGD.civPlans.haveMission_Army(possibleTo.get(tBest).iProvinceID);
                     if (neutralArmy >= 0) {
                        if (CFG.core.getProv(possibleTo_MoveFrom.get(tBest)).getArmyCivID1(nCivID) > neutralArmy) {
                           RegroupArmy tryRegroupArmy = new RegroupArmy(nCivID, possibleTo_MoveFrom.get(tBest), possibleTo.get(tBest).iProvinceID);
                           if (tryRegroupArmy.getRouteSize() > 0
                              && CFG.gameAction.moveArmyAction(possibleTo_MoveFrom.get(tBest), tryRegroupArmy.getRoute(0), neutralArmy, nCivID, true, false)) {
                              if (tryRegroupArmy.getRouteSize() > 1) {
                                 CFG.core
                                    .getCiv(nCivID)
                                    .civGD
                                    .civPlans
                                    .armiesMissions
                                    .add(
                                       new CivArmyMission_ExpandNeutral_Check(
                                          nCivID, tryRegroupArmy.getRoute(0), possibleTo.get(tBest).iProvinceID, neutralArmy
                                       )
                                    );
                              }

                              return false;
                           }
                        } else {
                           int tArmyToRecruit = neutralArmy - CFG.core.getProv(possibleTo_MoveFrom.get(tBest)).getArmyCivID1(nCivID);
                           CFG.core.getCiv(nCivID).recruitArmy_AI(possibleTo_MoveFrom.get(tBest), tArmyToRecruit);
                           int tempArmy = CFG.core.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID(possibleTo_MoveFrom.get(tBest))
                              + CFG.core.getProv(possibleTo_MoveFrom.get(tBest)).getArmyCivID1(nCivID);
                           if (tempArmy > 0) {
                              CFG.core
                                 .getCiv(nCivID)
                                 .civGD
                                 .civPlans
                                 .armiesMissions
                                 .add(
                                    new CivArmyMission_ExpandNeutral_Check(nCivID, possibleTo_MoveFrom.get(tBest), possibleTo.get(tBest).iProvinceID, tempArmy)
                                 );
                           }
                        }
                     }
                  } else {
                     possibleTo_MoveFrom.clear();
                     possibleTo.clear();

                     for (int z = 0; z < CFG.core.getCiv(nCivID).getCivRegionsSize(); z++) {
                        if (CFG.core.getCiv(nCivID).getCivRegion(z).getSeaAccess()) {
                           for (int j = 0; j < CFG.core.getCiv(nCivID).getCivRegion(z).getProvincesSize(); j++) {
                              if (CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(z).getProvince(j)).getLvlOfPort() >= 0) {
                                 List<Integer> recentlyAdded = new ArrayList<>();
                                 List<Integer> was = new ArrayList<>();

                                 for (int k = 0; k < CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighSeaProvincesSize(); k++) {
                                    recentlyAdded.add(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighSeaProvinces(k));
                                    was.add(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighSeaProvinces(k));
                                    CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighSeaProvinces(k)).wasInProv = true;
                                 }

                                 List<Integer> currProvinces = new ArrayList<>();
                                 int nIteration_Distance = 0;
                                 boolean foundProvince = false;

                                 while (nIteration_Distance < CFG.core.getCiv(nCivID).civGD.expandNeutralProvinces_RangeCheck && !recentlyAdded.isEmpty()) {
                                    currProvinces.clear();
                                    nIteration_Distance++;

                                    for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
                                       boolean wasntAdded = true;

                                       for (int p = currProvinces.size() - 1; p >= 0; p--) {
                                          if (currProvinces.get(p) == recentlyAdded.get(a)) {
                                             wasntAdded = false;
                                             break;
                                          }
                                       }

                                       if (wasntAdded) {
                                          currProvinces.add(recentlyAdded.get(a));
                                       }
                                    }

                                    recentlyAdded.clear();

                                    for (int a = currProvinces.size() - 1; a >= 0; a--) {
                                       for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
                                          if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                                             was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                                             CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                                             if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getSeaProv()) {
                                                recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                                             } else if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId() == 0
                                                && CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getWastelandLvl() < 0) {
                                                possibleTo.add(new AI.NeutralProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nCivID));
                                                possibleTo_MoveFrom.add(CFG.core.getCiv(nCivID).getCivRegion(z).getProvince(j));
                                                foundProvince = true;
                                                recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                                             }
                                          }
                                       }
                                    }

                                    if (foundProvince) {
                                       break;
                                    }
                                 }

                                 for (int p = was.size() - 1; p >= 0; p--) {
                                    CFG.core.getProv(was.get(p)).wasInProv = false;
                                 }

                                 recentlyAdded.clear();
                                 List<Integer> var39 = null;
                                 was.clear();
                                 Object var48 = null;
                              }
                           }
                        }
                     }

                     if (possibleTo.isEmpty()) {
                        CFG.core.getCiv(nCivID).civGD.expandNeutralProvinces_RangeCheck = Math.max(
                           CFG.core.getCiv(nCivID).civGD.expandNeutralProvinces_RangeCheck + 1, CFG.core.getProvinSize() / 15
                        );
                        this.expandToNeutralProvinces_Out(nCivID, false);
                     } else {
                        int tBest = 0;

                        for (int i = possibleTo.size() - 1; i > 0; i--) {
                           if (possibleTo.get(tBest).iScore < possibleTo.get(i).iScore) {
                              tBest = i;
                           }
                        }

                        int neutralArmy = CFG.core.getProv(possibleTo.get(tBest).iProvinceID).getArmyID(0)
                           + 10
                           - CFG.core.getCiv(nCivID).isMovingUnitsToProvID_Num(possibleTo.get(tBest).iProvinceID)
                           - CFG.core.getCiv(nCivID).civGD.civPlans.haveMission_Army(possibleTo.get(tBest).iProvinceID);
                        if (neutralArmy >= 0) {
                           if (CFG.core.getProv(possibleTo_MoveFrom.get(tBest)).getArmyCivID1(nCivID) > neutralArmy) {
                              RegroupArmy_PortToBuild tryRegroupArmy = new RegroupArmy_PortToBuild(
                                 nCivID, possibleTo_MoveFrom.get(tBest), possibleTo.get(tBest).iProvinceID
                              );
                              if (tryRegroupArmy.getRouteSize() > 0
                                 && CFG.gameAction.moveArmyAction(possibleTo_MoveFrom.get(tBest), tryRegroupArmy.getRoute(0), neutralArmy, nCivID, true, false)
                                 )
                               {
                                 if (tryRegroupArmy.getRouteSize() > 1) {
                                    CFG.core
                                       .getCiv(nCivID)
                                       .civGD
                                       .civPlans
                                       .armiesMissions
                                       .add(
                                          new CivArmyMission_Expand_BuildPort(
                                             nCivID, tryRegroupArmy.getRoute(0), possibleTo.get(tBest).iProvinceID, neutralArmy
                                          )
                                       );
                                 }

                                 return false;
                              }
                           } else {
                              int tArmyToRecruit = neutralArmy - CFG.core.getProv(possibleTo_MoveFrom.get(tBest)).getArmyCivID1(nCivID);
                              CFG.core.getCiv(nCivID).recruitArmy_AI(possibleTo_MoveFrom.get(tBest), tArmyToRecruit);
                              int tempArmy = CFG.core.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID(possibleTo_MoveFrom.get(tBest))
                                 + CFG.core.getProv(possibleTo_MoveFrom.get(tBest)).getArmyCivID1(nCivID);
                              if (tempArmy > 0) {
                                 CFG.core
                                    .getCiv(nCivID)
                                    .civGD
                                    .civPlans
                                    .armiesMissions
                                    .add(
                                       new CivArmyMission_Expand_BuildPort(nCivID, possibleTo_MoveFrom.get(tBest), possibleTo.get(tBest).iProvinceID, tempArmy)
                                    );
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public void updateFOL() {
      try {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            this.updateFOL(i);
         }
      } catch (Exception var2) {
      }
   }

   public void updateFOL(int i) {
      Civilization civ = CFG.core.getCiv(i);
      if (civ.uFOL) {
         civ.lFrontLines.clear();
         civ.uFOL = false;
         if (civ.getNumOfProvs() > 0) {
            int puppetOf = civ.getPuppetOfCiv();

            for (int j = 0; j < civ.getCivRegionsSize(); j++) {
               Civilization_Region region = civ.getCivRegion(j);

               for (int k = 0; k < region.getProvincesSize(); k++) {
                  int provinceId = region.getProvince(k);
                  Province province = CFG.core.getProv(provinceId);
                  if (province.getDangerLvl() > 0) {
                     for (int u = 0; u < province.getNeighProvincesSize(); u++) {
                        int neighborId = province.getNeighProvinces(u);
                        Province neighbor = CFG.core.getProv(neighborId);
                        int neighborCivId = neighbor.getCivId();
                        if (neighborCivId > 0 && neighborCivId != i) {
                           Civilization neighborCiv = CFG.core.getCiv(neighborCivId);
                           if (!CFG.core.getCivsAreAllied(i, neighborCivId)
                              && puppetOf != neighborCivId
                              && neighborCiv.getPuppetOfCiv() != i
                              && neighborCiv.getPuppetOfCiv() != puppetOf) {
                              boolean addNew = true;

                              for (AI_Frontline frontline : civ.lFrontLines) {
                                 if (frontline.iRegionID == j && frontline.iWithCivID == neighborCivId) {
                                    addNew = false;
                                    frontline.lProvinces.add(provinceId);
                                    if (province.getBordersWithEnemy()) {
                                       frontline.bordersWithEnemy = true;
                                    }
                                    break;
                                 }
                              }

                              if (addNew) {
                                 civ.lFrontLines.add(new AI_Frontline(provinceId, j, neighborCivId, province.getBordersWithEnemy()));
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void aiBecomesAVassal() {
      try {
         if (GameCalendar.TURNID < GameValues.gvAiVassals.BECOME_VASSAL_MAX_TURN_ID
            && GameCalendar.TURNID % GameValues.gvAiVassals.BECOME_VASSAL_MODULO_TURN == GameValues.gvAiVassals.BECOME_VASSAL_TURN_CHECK_IF) {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs() > 0
                  && CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.iVassalsSize < GameValues.gvAiVassals.BECOME_VASSAL_VASSALS_LIMIT
                  && CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getPuppetOfCiv() == CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCivId()
                  && CFG.oR.nextInt(1000) <= GameValues.gvAiVassals.BECOME_VASSAL_CHANCE_1000) {
                  List<Integer> possibleCivs = new ArrayList<>();

                  for (int a = 0; a < CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civsSize; a++) {
                     if (!CFG.ideologiesMgr
                        .getIdeologyID(CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getIdeology())
                        .REVOLUTIONARY) {
                        try {
                           if (CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getNumOfProvs() <= 0) {
                              continue;
                           }
                        } catch (Exception var5) {
                        }

                        if (!CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getIsPlayer()
                           && CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getPuppetOfCiv()
                              == CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID
                           && CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getNumOfProvs()
                              < GameValues.gvAiVassals.BECOME_VASSAL_MAX_PROVINCES
                           && CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getNumOfProvs()
                              < CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs()
                                 * GameValues.gvAiVassals.BECOME_VASSAL_LORD_PROVINCES_MODIFIER
                           && CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getRankScore()
                              < CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getRankScore()
                           && CFG.core
                                 .getCivRelationOfCivB(
                                    CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID, CFG.core.getPlayer(i).getCivId()
                                 )
                              >= GameValues.gvAiVassals.BECOME_VASSAL_MIN_RELATION) {
                           possibleCivs.add(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID);
                        }
                     }
                  }

                  if (!possibleCivs.isEmpty()) {
                     int randID = CFG.oR.nextInt(possibleCivs.size());
                     CFG.core
                        .getCiv(CFG.core.getPlayer(i).getCivId())
                        .getCivDiploGD()
                        .messageBox
                        .addMessage(new Message_BecomeVassal(possibleCivs.get(randID), CFG.core.getPlayer(i).getCivId()));
                  }
               }
            }
         }
      } catch (Exception var6) {
      }
   }

   public final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_Regroup_ForNavalInvasion(
      int nProvinceID, int nCivID, int iRange, List<AI_NeighProvinces> out, List<Integer> was
   ) {
      List<Integer> recentlyAdded = new ArrayList<>();
      recentlyAdded.add(nProvinceID);
      was.add(nProvinceID);
      CFG.core.getProv(nProvinceID).wasInProv = true;
      List<Integer> currProvinces = new ArrayList<>();
      int nIteration_Distance = 0;
      int iFirstFoundRange = -1;

      while ((nIteration_Distance < iRange || out.size() == 0) && recentlyAdded.size() > 0) {
         currProvinces.clear();
         nIteration_Distance++;

         for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
            boolean wasntAdded = true;

            for (int j = currProvinces.size() - 1; j >= 0; j--) {
               if (currProvinces.get(j) == recentlyAdded.get(a)) {
                  wasntAdded = false;
                  break;
               }
            }

            if (wasntAdded) {
               currProvinces.add(recentlyAdded.get(a));
            }
         }

         recentlyAdded.clear();

         for (int a = currProvinces.size() - 1; a >= 0; a--) {
            for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
               if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                  was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                  if (CFG.core.isAlly(nCivID, CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId())) {
                     if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getArmyCivID1(nCivID) > 0) {
                        out.add(new AI_NeighProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance));
                        if (iFirstFoundRange < 0) {
                           iFirstFoundRange = nIteration_Distance;
                        }
                     }

                     recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  }
               }
            }
         }

         if (iFirstFoundRange > 0 && iFirstFoundRange + 2 < nIteration_Distance) {
            break;
         }
      }

      for (int j = was.size() - 1; j >= 0; j--) {
         CFG.core.getProv(was.get(j)).wasInProv = false;
      }

      recentlyAdded.clear();
      List<Integer> var14 = null;
      was.clear();
      List<Integer> var13 = null;
      return out;
   }

   public final boolean prepareForWar_BordersWithEnemy(int nCivID, int nProvinceID) {
      Province province = CFG.core.getProv(nProvinceID);
      if (province.getBordersWithEnemy()) {
         for (int z = 0; z < province.getNeighProvincesSize(); z++) {
            if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(province.getNeighProvinces(z)).getCivId())) {
               return true;
            }
         }
      }

      return this.prepareForWar_BordersWithEnemy_Just(nCivID, nProvinceID);
   }

   public final boolean prepareForWar_BordersWithEnemy_Just(int nCivID, int nProvinceID) {
      for (int u = 0; u < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; u++) {
         Province province = CFG.core.getProv(nProvinceID);

         for (int k = 0; k < province.getNeighProvincesSize(); k++) {
            if (CFG.core.getProv(province.getNeighProvinces(k)).getCivId() == CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(u).onCivID) {
               return true;
            }
         }
      }

      return false;
   }

   public void buildNukes() {
      try {
         if (!CFG.ENABLE_NUKES) {
            return;
         }

         if (CFG.NUKES_MIN_YEAR_ENABLED && GameCalendar.currYear < GameValues.gvAtomic.ATOMIC_BOMB_MIN_YEAR) {
            return;
         }

         for (int i = 1 + GameCalendar.TURNID % GameValues.gvAiNuke.BUILD_NUKE_GAME_UPDATE_TURNS;
            i < CFG.core.getCivsSize();
            i += GameValues.gvAiNuke.BUILD_NUKE_GAME_UPDATE_TURNS
         ) {
            if (!CFG.core.getCiv(i).getIsPlayer()
               && CFG.core.getCiv(i).getTechLevel() >= CFG.NUKES_REQUIRED_TECH_LVL
               && CFG.core.getCiv(i).getRankPos() <= CFG.NUKES_TOP_CIVS
               && NukeManager.canBuildMore(i)) {
               int a = 0;

               while (a < GameValues.gvAiNuke.BUILD_NUKE_LIMIT_PER_TURN && NukeManager.buildNuke(i)) {
                  a++;
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public void buildWonders() {
      try {
         if (!CFG.core.wondersMgr.wondersProvinceIDs.isEmpty()) {
            for (int i = GameCalendar.TURNID % CFG.core.wondersMgr.wondersProvinceIDs.size();
               i < CFG.core.wondersMgr.wondersProvinceIDs.size();
               i += CFG.core.wondersMgr.wondersProvinceIDs.size()
            ) {
               if (!CFG.core.getProv(CFG.core.wondersMgr.wondersProvinceIDs.get(i)).provGD.wonderBuilt
                  && !CFG.core.getCiv(CFG.core.getProv(CFG.core.wondersMgr.wondersProvinceIDs.get(i)).getCivId()).getIsPlayer()
                  && !CFG.core.getCiv(CFG.core.getProv(CFG.core.wondersMgr.wondersProvinceIDs.get(i)).getCivId()).isAtWarC()
                  && CFG.core.getCiv(i).getGold() >= Wonders_Manager.getWonderCost(CFG.core.wondersMgr.wondersProvinceIDs.get(i))) {
                  Wonders_Manager.buildWonder(CFG.core.wondersMgr.wondersProvinceIDs.get(i));
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public interface Expand {
      boolean expandToNeutralProvinces(int var1);
   }

   public class NeutralProvinces {
      public int iProvinceID;
      public float iScore;

      public NeutralProvinces(int nProvinceID, int nCivID) {
         this.iProvinceID = nProvinceID;
         this.buildScore(nCivID);
      }

      public final void buildScore(int nCivID) {
         int neighboring_NeutralProvinces = 0;
         int neighboring_CivProvinces = 0;
         int neighboring_OtherCivProvinces = 0;

         for (int i = 0; i < CFG.core.getProv(this.iProvinceID).getNeighProvincesSize(); i++) {
            if (CFG.core.getProv(CFG.core.getProv(this.iProvinceID).getNeighProvinces(i)).getWastelandLvl() < 0) {
               if (CFG.core.getProv(CFG.core.getProv(this.iProvinceID).getNeighProvinces(i)).getCivId() == nCivID) {
                  if (CFG.core.getProv(this.iProvinceID).getNeighProvinces(i) == CFG.core.getCiv(nCivID).getCapitalProvID()) {
                     this.iScore = this.iScore + CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_CAPITAL;
                  } else {
                     this.iScore = this.iScore + CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_OWN_PROVINCE;
                  }

                  neighboring_CivProvinces++;
               } else if (CFG.core.getProv(CFG.core.getProv(this.iProvinceID).getNeighProvinces(i)).getCivId() == 0) {
                  neighboring_NeutralProvinces++;
                  this.iScore = this.iScore + CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_MORE_NEUTRAL;
               } else {
                  neighboring_OtherCivProvinces++;
                  this.iScore = this.iScore + CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_OTHER_CIV;
               }
            }
         }

         this.iScore = this.iScore + CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_GROWTH_RATE * CFG.core.getProv(this.iProvinceID).getGrowthRate_Pop();
         if (CFG.core.getProv(this.iProvinceID).getNeighSeaProvincesSize() > 0) {
            this.iScore = this.iScore
               + (
                  CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_SEA_ACCESS
                     + CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_SEA_ACCESS_EXTRA * CFG.core.getProv(this.iProvinceID).getNeighSeaProvincesSize()
               );
         }

         this.iScore = this.iScore
            + CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_NEIGHBORING_PROVINCES
               * (neighboring_CivProvinces + neighboring_NeutralProvinces + neighboring_OtherCivProvinces);
         this.iScore = this.iScore
            + (int)(
               CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_NEIGHBORING_PROVINCES_POTENTIAL
                  * (neighboring_NeutralProvinces + neighboring_CivProvinces)
                  / (neighboring_CivProvinces + neighboring_NeutralProvinces + neighboring_OtherCivProvinces)
            );
         if (neighboring_NeutralProvinces == 0 && CFG.core.getProv(this.iProvinceID).getNeighProvincesSize() > 0) {
            this.iScore = this.iScore + CFG.core.getCiv(nCivID).NEUTRAL_EXPAND_LAST_PROVINCE;
         } else if (neighboring_CivProvinces <= 1) {
            this.iScore *= 0.725F;
         }
      }
   }
}
