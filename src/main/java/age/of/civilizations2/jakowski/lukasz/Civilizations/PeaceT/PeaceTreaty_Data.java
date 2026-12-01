package age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.Vassal.PeaceTreaty_ReleaseableVassals;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.Distance;
import java.util.ArrayList;
import java.util.List;

public class PeaceTreaty_Data {
   public PeaceTreaty_GameData peaceTreatyGD = new PeaceTreaty_GameData();
   public List<PeaceTreaty_DrawData> drawProvOwners = new ArrayList<>();
   public List<Integer> provsLeftToTake = new ArrayList<>();
   public int iProvsLeftToTakeSize = 0;
   public boolean scoreCountDefenders = false;
   public int brushCivID = -1;
   public int playerTurnID = 0;
   public int iLastTakenID = -1;
   public static final float VASSALIZE_COST = 0.4F;
   public static final float WAR_REPARATIONS_COST = 0.1F;

   public PeaceTreaty_Data() {
   }

   public PeaceTreaty_Data(PeaceTreaty_GameData nPeaceTreaty) {
      this.peaceTreatyGD = nPeaceTreaty;
      this.brushCivID = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();
      this.playerTurnID = CFG.PLAYER_TURN_ID;
      this.prepareProvinceData(false);
      this.prepareDemansVassalsData();
   }

   public PeaceTreaty_Data(int iWarID, boolean scoreCountDefenders) {
      List<Boolean> addDefender = new ArrayList<>();
      List<Boolean> addAggressor = new ArrayList<>();

      for (int i = 0; i < CFG.core.getWar(iWarID).getDefendersSize(); i++) {
         addDefender.add(true);
      }

      for (int i = 0; i < CFG.core.getWar(iWarID).getAggressorsSize(); i++) {
         addAggressor.add(true);
      }

      this.initPeaceTreatyData(iWarID, addDefender, addAggressor, scoreCountDefenders);
   }

   public PeaceTreaty_Data(int iWarID, List<Boolean> addDefender, List<Boolean> addAggressor, boolean scoreCountDefenders) {
      this.initPeaceTreatyData(iWarID, addDefender, addAggressor, scoreCountDefenders);
   }

   public final void AIUseVictoryPoints() {
      try {
         if (this.iProvsLeftToTakeSize > 0) {
            int iBestCivID = -1;
            int tBestPoints = -1;

            for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
               try {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft > tBestPoints) {
                     iBestCivID = this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID;
                     tBestPoints = this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft;
                  } else if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft == tBestPoints && CFG.oR.nextInt(100) < 50) {
                     iBestCivID = this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID;
                     tBestPoints = this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft;
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
               try {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft > tBestPoints) {
                     iBestCivID = this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID;
                     tBestPoints = this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft;
                  } else if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft == tBestPoints && CFG.oR.nextInt(100) < 50) {
                     iBestCivID = this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID;
                     tBestPoints = this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft;
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            if (iBestCivID > 0 && tBestPoints > 0 && !CFG.core.getCiv(iBestCivID).getIsPlayer()) {
               this.AI_UseVictoryPoints_CivID(iBestCivID, tBestPoints);
            }
         }
      } catch (StackOverflowError var7) {
      } catch (Exception var8) {
      }
   }

   public final void AI_UseVictoryPoints_CivID_TakeVassal(int nCivID, int pointsLeft, boolean clearPoints) {
      try {
         List<Integer> canVassalizeCivs = new ArrayList<>();
         boolean doneCheck = false;

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
            try {
               if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
                  for (int o = 0; o < this.peaceTreatyGD.civsDemandsAggressors.size(); o++) {
                     if (this.peaceTreatyGD.civsDemandsAggressors.get(o).iWillBecomeVassalOfCivID < 0
                        && this.getVassalization_Cost(this.peaceTreatyGD.civsDemandsAggressors.get(o).iCivID) <= pointsLeft) {
                        canVassalizeCivs.add(this.peaceTreatyGD.civsDemandsAggressors.get(o).iCivID);
                     }
                  }

                  doneCheck = true;
                  break;
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         if (!doneCheck) {
            try {
               for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
                     for (int o = 0; o < this.peaceTreatyGD.civsDemandsDefenders.size(); o++) {
                        if (this.peaceTreatyGD.civsDemandsDefenders.get(o).iWillBecomeVassalOfCivID < 0
                           && this.getVassalization_Cost(this.peaceTreatyGD.civsDemandsDefenders.get(o).iCivID) <= pointsLeft) {
                           canVassalizeCivs.add(this.peaceTreatyGD.civsDemandsDefenders.get(o).iCivID);
                        }
                     }

                     doneCheck = true;
                     break;
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         if (!canVassalizeCivs.isEmpty()) {
            this.takeVassalize(canVassalizeCivs.get(CFG.oR.nextInt(canVassalizeCivs.size())), nCivID, nCivID);
            this.AIUseVictoryPoints();
            return;
         }

         if (clearPoints) {
            for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
               try {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
                     this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft = 0;
                     this.AIUseVictoryPoints();
                     return;
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
               try {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
                     this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft = 0;
                     this.AIUseVictoryPoints();
                     return;
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void AI_UseVictoryPoints_CivID(int nCivID, int pointsLeft) {
      try {
         List<Float> lScores = new ArrayList<>();
         List<Boolean> lNeigh = new ArrayList<>();
         List<Integer> toTake = new ArrayList<>();
         boolean canTakeNieghProvince = false;
         float maxDistance = 1.0E-4F;

         for (int i = 0; i < this.iProvsLeftToTakeSize; i++) {
            if (pointsLeft >= this.drawProvOwners.get(this.provsLeftToTake.get(i)).iProvinceValue) {
               maxDistance = Math.max(maxDistance, Distance.getDistanceFromCapital(CFG.core.getCiv(nCivID).getCapitalProvID(), this.provsLeftToTake.get(i)));
               if (CFG.core.getProv(this.provsLeftToTake.get(i)).getTrueOwnerOfProv() == nCivID) {
                  lScores.add(this.AI_UseVictoryPoints_CivID_Score(nCivID, this.provsLeftToTake.get(i), 10.0F));
                  lNeigh.add(true);
                  toTake.add(this.provsLeftToTake.get(i));
                  canTakeNieghProvince = true;
               } else {
                  boolean tempProvinceAdded = false;

                  for (int j = 0; j < CFG.core.getProv(this.provsLeftToTake.get(i)).getNeighProvincesSize(); j++) {
                     if (this.drawProvOwners.get(CFG.core.getProv(this.provsLeftToTake.get(i)).getNeighProvinces(j)).iCivID == nCivID) {
                        if (CFG.core.getProv(this.provsLeftToTake.get(i)).getCores().getHaveACore(nCivID)) {
                           tempProvinceAdded = true;
                           lScores.add(this.AI_UseVictoryPoints_CivID_Score(nCivID, this.provsLeftToTake.get(i), 5.0F));
                           lNeigh.add(true);
                           toTake.add(this.provsLeftToTake.get(i));
                           canTakeNieghProvince = true;
                        } else {
                           lScores.add(this.AI_UseVictoryPoints_CivID_Score(nCivID, this.provsLeftToTake.get(i), 4.25F));
                           lNeigh.add(true);
                           toTake.add(this.provsLeftToTake.get(i));
                           tempProvinceAdded = true;
                           canTakeNieghProvince = true;
                        }
                        break;
                     }
                  }

                  if (!tempProvinceAdded) {
                     if (CFG.core.getProv(this.provsLeftToTake.get(i)).getCores().getHaveACore(nCivID)) {
                        lScores.add(this.AI_UseVictoryPoints_CivID_Score(nCivID, this.provsLeftToTake.get(i), 1.75F));
                        lNeigh.add(true);
                        toTake.add(this.provsLeftToTake.get(i));
                        canTakeNieghProvince = true;
                     } else if (CFG.core.getProv(this.provsLeftToTake.get(i)).getNeighSeaProvincesSize() > 0) {
                        lScores.add(this.AI_UseVictoryPoints_CivID_Score(nCivID, this.provsLeftToTake.get(i), 0.325F));
                        lNeigh.add(true);
                        toTake.add(this.provsLeftToTake.get(i));
                        canTakeNieghProvince = true;
                     } else {
                        lScores.add(this.AI_UseVictoryPoints_CivID_Score(nCivID, this.provsLeftToTake.get(i), 0.025F));
                        lNeigh.add(false);
                        toTake.add(this.provsLeftToTake.get(i));
                     }
                  }
               }
            }
         }

         if (lNeigh.isEmpty() || toTake.isEmpty()) {
            this.AI_UseVictoryPoints_CivID_TakeVassal(nCivID, pointsLeft, true);
            return;
         }

         if (!canTakeNieghProvince) {
            this.AI_UseVictoryPoints_CivID_TakeVassal(nCivID, pointsLeft, true);
            return;
         }

         int tBest = 0;

         for (int i = lScores.size() - 1; i > 0; i--) {
            lScores.set(
               i,
               lScores.get(i)
                  * (0.8F + 0.2F * (1.0F - Distance.getDistanceFromCapital(CFG.core.getCiv(nCivID).getCapitalProvID(), toTake.get(i)) / maxDistance))
                  * (this.iLastTakenID == toTake.get(i) ? 0.05F : 1.0F)
            );
         }

         for (int i = lScores.size() - 1; i > 0; i--) {
            if (lScores.get(tBest) < lScores.get(i)) {
               tBest = i;
            }
         }

         if (lNeigh.get(tBest)) {
            if (!this.takeProvince(toTake.get(tBest), nCivID, nCivID)) {
               for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
                     this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft = 0;
                     this.AIUseVictoryPoints();
                     return;
                  }
               }

               for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
                     this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft = 0;
                     this.AIUseVictoryPoints();
                     return;
                  }
               }
            }
         } else if (toTake.size() == 1) {
            if (!this.takeProvince(toTake.get(tBest), nCivID, nCivID)) {
               for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
                     this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft = 0;
                     this.AIUseVictoryPoints();
                     return;
                  }
               }

               for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
                     this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft = 0;
                     this.AIUseVictoryPoints();
                     return;
                  }
               }
            }
         } else {
            for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
               if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
                  this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft = 0;
                  this.AIUseVictoryPoints();
                  return;
               }
            }

            for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
               if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
                  this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft = 0;
                  this.AIUseVictoryPoints();
                  return;
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final float AI_UseVictoryPoints_CivID_Score(int nCivID, int nProvinceID, float modifier) {
      int neigh_OwnProvinces = 0;
      int neigh_OtherCivsProvinces = 0;

      try {
         for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
            if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getWastelandLvl() < 0
               && CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() > 0) {
               if (this.drawProvOwners.get(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).iCivID == nCivID) {
                  neigh_OwnProvinces++;
               } else {
                  neigh_OtherCivsProvinces++;
               }
            }
         }

         if (CFG.core.getProv(nProvinceID).getNeighSeaProvincesSize() > 0) {
            neigh_OwnProvinces++;
         }

         neigh_OtherCivsProvinces = Math.max(1, neigh_OtherCivsProvinces);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return modifier
         + (
            neigh_OwnProvinces * (modifier * 0.125F)
               + modifier * (neigh_OwnProvinces / (neigh_OwnProvinces + neigh_OtherCivsProvinces))
               + 0.125F * CFG.core.getProv(nProvinceID).getPop().getPops() / CFG.core.getGameScenars().getScenario_StartingPopulation()
               + 0.05F * CFG.core.getProv(nProvinceID).getEco() / CFG.core.getGameScenars().getScenario_StartingEconomy()
               + 0.0075F * CFG.core.getProv(nProvinceID).getDeveLvl()
         );
   }

   public final void addProvincesLeftToTake(int nProvinceID) {
      for (int i = 0; i < this.iProvsLeftToTakeSize; i++) {
         if (this.provsLeftToTake.get(i) == nProvinceID) {
            return;
         }
      }

      this.provsLeftToTake.add(nProvinceID);
      this.iProvsLeftToTakeSize = this.provsLeftToTake.size();
   }

   public final void removeProvincesLeftToTake(int nProvinceID) {
      for (int i = 0; i < this.iProvsLeftToTakeSize; i++) {
         if (this.provsLeftToTake.get(i) == nProvinceID) {
            this.provsLeftToTake.remove(i);
            this.iProvsLeftToTakeSize = this.provsLeftToTake.size();
            return;
         }
      }
   }

   private final void initPeaceTreatyData(int iWarID, List<Boolean> addDefender, List<Boolean> addAggressor, boolean scoreCountDefenders) {
      try {
         this.peaceTreatyGD.iWarID = iWarID;
         this.peaceTreatyGD.WAR_TAG = CFG.core.getWar(iWarID).WAR_TAG;
         this.scoreCountDefenders = scoreCountDefenders;
         if (CFG.core.getWar(iWarID).rebelsWar) {
            for (int i = 0; i < CFG.core.getWar(iWarID).getDefendersSize(); i++) {
               try {
                  if (addDefender.get(i)) {
                     this.peaceTreatyGD.civsDataDefenders.add(CFG.core.getWar(iWarID).getDefenders_ProvincesLost(i, addDefender, addAggressor));
                     if (CFG.core.getWar(iWarID).getWarScore_DefendersInProvinceValue_OnlyPositive(i, addDefender, addAggressor) > 0 && i == 0) {
                        this.peaceTreatyGD.civsDemandsDefenders.add(new PeaceTreaty_Demands(CFG.core.getWar(iWarID).getDefenderID(i).getCivID(), 99999));
                     } else {
                        this.peaceTreatyGD.civsDemandsDefenders.add(new PeaceTreaty_Demands(CFG.core.getWar(iWarID).getDefenderID(i).getCivID(), 0));
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            for (int i = 0; i < CFG.core.getWar(iWarID).getAggressorsSize(); i++) {
               try {
                  if (addAggressor.get(i)) {
                     this.peaceTreatyGD.civsDataAggressors.add(CFG.core.getWar(iWarID).getAggressors_ProvincesLost(i, addDefender, addAggressor));
                     if (CFG.core.getWar(iWarID).getWarScore_AggressorsInProvinceValue_OnlyPositive(i, addDefender, addAggressor) > 0 && i == 0) {
                        this.peaceTreatyGD.civsDemandsAggressors.add(new PeaceTreaty_Demands(CFG.core.getWar(iWarID).getAggressorID(i).getCivID(), 99999));
                     } else {
                        this.peaceTreatyGD.civsDemandsAggressors.add(new PeaceTreaty_Demands(CFG.core.getWar(iWarID).getAggressorID(i).getCivID(), 0));
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }
         } else {
            for (int i = 0; i < CFG.core.getWar(iWarID).getDefendersSize(); i++) {
               try {
                  if (addDefender.get(i)) {
                     this.peaceTreatyGD.civsDataDefenders.add(CFG.core.getWar(iWarID).getDefenders_ProvincesLost(i, addDefender, addAggressor));
                     this.peaceTreatyGD
                        .civsDemandsDefenders
                        .add(
                           new PeaceTreaty_Demands(
                              CFG.core.getWar(iWarID).getDefenderID(i).getCivID(),
                              CFG.core.getWar(iWarID).getWarScore_DefendersInProvinceValue_OnlyPositive(i, addDefender, addAggressor)
                           )
                        );
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            for (int i = 0; i < CFG.core.getWar(iWarID).getAggressorsSize(); i++) {
               try {
                  if (addAggressor.get(i)) {
                     this.peaceTreatyGD.civsDataAggressors.add(CFG.core.getWar(iWarID).getAggressors_ProvincesLost(i, addDefender, addAggressor));
                     this.peaceTreatyGD
                        .civsDemandsAggressors
                        .add(
                           new PeaceTreaty_Demands(
                              CFG.core.getWar(iWarID).getAggressorID(i).getCivID(),
                              CFG.core.getWar(iWarID).getWarScore_AggressorsInProvinceValue_OnlyPositive(i, addDefender, addAggressor)
                           )
                        );
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }
         }

         this.redistributePointsToLords();
         this.brushCivID = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();
         this.playerTurnID = CFG.PLAYER_TURN_ID;
         this.prepareProvinceData(true);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void redistributePointsToLords() {
      if (GameValues.gvPeaceTreaty.REDISTRIBUTE_VASSAL_POINTS_TO_LORD) {
         for (int i = GameValues.gvPeaceTreaty.REDISTRIBUTE_VASSAL_POINTS_TO_LORD_WHEN_ARE_WAR_LEADERS ? 0 : 1;
            i < this.peaceTreatyGD.civsDemandsDefenders.size();
            i++
         ) {
            if (!CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getIsPlayer()
               && CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getPuppetOfCiv()
                  != this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsDefenders.size(); j++) {
                  if (i != j
                     && CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getPuppetOfCiv()
                        == this.peaceTreatyGD.civsDemandsDefenders.get(j).iCivID) {
                     PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                     var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft + this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft;
                     this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft = 0;
                     break;
                  }
               }
            }
         }

         for (int i = GameValues.gvPeaceTreaty.REDISTRIBUTE_VASSAL_POINTS_TO_LORD_WHEN_ARE_WAR_LEADERS ? 0 : 1;
            i < this.peaceTreatyGD.civsDemandsAggressors.size();
            i++
         ) {
            if (!CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getIsPlayer()
               && CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getPuppetOfCiv()
                  != this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsAggressors.size(); j++) {
                  if (i != j
                     && CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getPuppetOfCiv()
                        == this.peaceTreatyGD.civsDemandsAggressors.get(j).iCivID) {
                     PeaceTreaty_Demands var5 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                     var5.iVictoryPointsLeft = var5.iVictoryPointsLeft + this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft;
                     this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft = 0;
                     break;
                  }
               }
            }
         }
      }
   }

   public final void prepareProvinceData(boolean buildProvincesLost) {
      try {
         this.drawProvOwners.clear();
         this.drawProvOwners = new ArrayList<>();
         List<Boolean> tempParticipants = new ArrayList<>();

         for (int i = 0; i < CFG.core.getCivsSize(); i++) {
            tempParticipants.add(false);
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDataDefenders.size(); i++) {
            if (this.peaceTreatyGD.civsDataDefenders.get(i).iCivID > 0) {
               tempParticipants.set(this.peaceTreatyGD.civsDataDefenders.get(i).iCivID, true);
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDataAggressors.size(); i++) {
            if (this.peaceTreatyGD.civsDataAggressors.get(i).iCivID > 0) {
               tempParticipants.set(this.peaceTreatyGD.civsDataAggressors.get(i).iCivID, true);
            }
         }

         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            int provID = CFG.core.getProv(i).getCivId();
            if (provID >= 0) {
               if (tempParticipants.get(CFG.core.getProv(i).getCivId())) {
                  this.drawProvOwners.add(new PeaceTreaty_DrawData(CFG.core.getProv(i).getCivId(), CFG.core.getProvinceValue(i), false));
               } else {
                  this.drawProvOwners.add(new PeaceTreaty_DrawData(CFG.core.getProv(i).getCivId() * -1, CFG.core.getProvinceValue(i), false));
               }
            } else {
               this.drawProvOwners.add(new PeaceTreaty_DrawData(CFG.core.getProv(i).getCivId() * -1, CFG.core.getProvinceValue(i), false));
            }
         }

         if (buildProvincesLost) {
            try {
               for (int i = this.peaceTreatyGD.civsDataDefenders.size() - 1; i >= 0; i--) {
                  try {
                     for (int j = this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.size() - 1; j >= 0; j--) {
                        this.drawProvOwners.get(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).isToTake = true;
                        this.drawProvOwners.get(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).iCivID = CFG.core
                           .getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j))
                           .getTrueOwnerOfProv();
                        PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsDefenders.get(i);
                        var10000.iTotalNumOfVicotryPoints = var10000.iTotalNumOfVicotryPoints
                           + CFG.core.getProvinceValue(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j));
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }

                  try {
                     for (int j = 0; j < CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getNumOfProvs(); j++) {
                        PeaceTreaty_Demands var107 = this.peaceTreatyGD.civsDemandsDefenders.get(i);
                        var107.iTotalNumOfVicotryPoints = var107.iTotalNumOfVicotryPoints
                           + CFG.core.getProvinceValue(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j));
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            try {
               for (int i = this.peaceTreatyGD.civsDataAggressors.size() - 1; i >= 0; i--) {
                  try {
                     for (int j = this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.size() - 1; j >= 0; j--) {
                        this.drawProvOwners.get(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).isToTake = true;
                        this.drawProvOwners.get(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).iCivID = CFG.core
                           .getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j))
                           .getTrueOwnerOfProv();
                        PeaceTreaty_Demands var108 = this.peaceTreatyGD.civsDemandsAggressors.get(i);
                        var108.iTotalNumOfVicotryPoints = var108.iTotalNumOfVicotryPoints
                           + CFG.core.getProvinceValue(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j));
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }

                  try {
                     for (int j = 0; j < CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getNumOfProvs(); j++) {
                        PeaceTreaty_Demands var109 = this.peaceTreatyGD.civsDemandsAggressors.get(i);
                        var109.iTotalNumOfVicotryPoints = var109.iTotalNumOfVicotryPoints
                           + CFG.core.getProvinceValue(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j));
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            for (int i = this.peaceTreatyGD.civsDemandsAggressors.size() - 1; i >= 0; i--) {
               this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs = new ArrayList<>();

               try {
                  for (int j = 0; j < CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getNumOfProvs(); j++) {
                     if (!CFG.core.getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j)).isOccupied()) {
                        for (int u = 0;
                           u < CFG.core.getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j)).getCores().getCivsSize();
                           u++
                        ) {
                           if (CFG.core.getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j)).getCores().getCivID(u)
                                 != CFG.core.getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j)).getCivId()
                              && CFG.core
                                    .getCiv(
                                       CFG.core
                                          .getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j))
                                          .getCores()
                                          .getCivID(u)
                                    )
                                    .getNumOfProvs()
                                 == 0) {
                              boolean tAdd = true;

                              for (int k = this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.size() - 1; k >= 0; k--) {
                                 if (this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(k).iCivID
                                    == CFG.core
                                       .getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j))
                                       .getCores()
                                       .getCivID(u)) {
                                    tAdd = false;
                                    this.peaceTreatyGD.civsDemandsAggressors.get(i)
                                       .lReleasableCivs
                                       .get(k)
                                       .addProvince(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j));
                                    break;
                                 }
                              }

                              if (tAdd) {
                                 this.peaceTreatyGD.civsDemandsAggressors.get(i)
                                    .lReleasableCivs
                                    .add(
                                       new PeaceTreaty_ReleaseableVassals(
                                          CFG.core
                                             .getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j))
                                             .getCores()
                                             .getCivID(u),
                                          CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getProvID(j)
                                       )
                                    );
                              }
                           }
                        }
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }

               try {
                  for (int o = this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.size() - 1; o >= 0; o--) {
                     for (int j = 0; j < CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(o)).getCores().getCivsSize(); j++) {
                        if (CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(o)).getCores().getCivID(j)
                              != CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(o)).getCivId()
                           && CFG.core
                                 .getCiv(CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(o)).getCores().getCivID(j))
                                 .getNumOfProvs()
                              == 0) {
                           boolean tAdd = true;

                           for (int k = this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.size() - 1; k >= 0; k--) {
                              if (this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(k).iCivID
                                 == CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(o)).getCores().getCivID(j)) {
                                 tAdd = false;
                                 this.peaceTreatyGD.civsDemandsAggressors.get(i)
                                    .lReleasableCivs
                                    .get(k)
                                    .addProvince(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(o));
                                 break;
                              }
                           }

                           if (tAdd) {
                              this.peaceTreatyGD.civsDemandsAggressors.get(i)
                                 .lReleasableCivs
                                 .add(
                                    new PeaceTreaty_ReleaseableVassals(
                                       CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(o)).getCores().getCivID(j),
                                       this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(o)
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

            for (int i = this.peaceTreatyGD.civsDemandsDefenders.size() - 1; i >= 0; i--) {
               this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs = new ArrayList<>();

               try {
                  for (int j = 0; j < CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getNumOfProvs(); j++) {
                     if (!CFG.core.getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j)).isOccupied()) {
                        for (int u = 0;
                           u < CFG.core.getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j)).getCores().getCivsSize();
                           u++
                        ) {
                           if (CFG.core.getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j)).getCores().getCivID(u)
                                 != CFG.core.getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j)).getCivId()
                              && CFG.core
                                    .getCiv(
                                       CFG.core
                                          .getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j))
                                          .getCores()
                                          .getCivID(u)
                                    )
                                    .getNumOfProvs()
                                 == 0) {
                              boolean tAdd = true;

                              for (int k = this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.size() - 1; k >= 0; k--) {
                                 if (this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(k).iCivID
                                    == CFG.core
                                       .getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j))
                                       .getCores()
                                       .getCivID(u)) {
                                    tAdd = false;
                                    this.peaceTreatyGD.civsDemandsDefenders.get(i)
                                       .lReleasableCivs
                                       .get(k)
                                       .addProvince(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j));
                                    break;
                                 }
                              }

                              if (tAdd) {
                                 this.peaceTreatyGD.civsDemandsDefenders.get(i)
                                    .lReleasableCivs
                                    .add(
                                       new PeaceTreaty_ReleaseableVassals(
                                          CFG.core
                                             .getProv(CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j))
                                             .getCores()
                                             .getCivID(u),
                                          CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getProvID(j)
                                       )
                                    );
                              }
                           }
                        }
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }

               try {
                  for (int o = this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.size() - 1; o >= 0; o--) {
                     for (int j = 0; j < CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(o)).getCores().getCivsSize(); j++) {
                        if (CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(o)).getCores().getCivID(j)
                              != CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(o)).getCivId()
                           && CFG.core
                                 .getCiv(CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(o)).getCores().getCivID(j))
                                 .getNumOfProvs()
                              == 0) {
                           boolean tAdd = true;

                           for (int k = this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.size() - 1; k >= 0; k--) {
                              if (this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(k).iCivID
                                 == CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(o)).getCores().getCivID(j)) {
                                 tAdd = false;
                                 this.peaceTreatyGD.civsDemandsDefenders.get(i)
                                    .lReleasableCivs
                                    .get(k)
                                    .addProvince(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(o));
                                 break;
                              }
                           }

                           if (tAdd) {
                              this.peaceTreatyGD.civsDemandsDefenders.get(i)
                                 .lReleasableCivs
                                 .add(
                                    new PeaceTreaty_ReleaseableVassals(
                                       CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(o)).getCores().getCivID(j),
                                       this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(o)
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

            try {
               for (int i = this.drawProvOwners.size() - 1; i >= 0; i--) {
                  if (this.drawProvOwners.get(i).isToTake) {
                     this.provsLeftToTake.add(i);
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            this.iProvsLeftToTakeSize = this.provsLeftToTake.size();
         } else {
            try {
               List<Boolean> addDefender = new ArrayList<>();
               List<Boolean> addAggressor = new ArrayList<>();

               for (int i = 0; i < CFG.core.getWarsSize(); i++) {
                  if (CFG.core.getWar(i).WAR_TAG.equals(this.peaceTreatyGD.WAR_TAG)) {
                     this.peaceTreatyGD.iWarID = i;
                     break;
                  }
               }

               for (int i = 0; i < CFG.core.getWar(this.peaceTreatyGD.iWarID).getDefendersSize(); i++) {
                  boolean addCiv = false;

                  try {
                     for (int j = this.peaceTreatyGD.civsDataDefenders.size() - 1; j >= 0; j--) {
                        if (CFG.core.getWar(this.peaceTreatyGD.iWarID).getDefenderID(i).getCivID() == this.peaceTreatyGD.civsDataDefenders.get(j).iCivID) {
                           addCiv = true;
                           break;
                        }
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }

                  addDefender.add(addCiv);
               }

               for (int i = 0; i < CFG.core.getWar(this.peaceTreatyGD.iWarID).getAggressorsSize(); i++) {
                  boolean addCiv = false;

                  try {
                     for (int j = this.peaceTreatyGD.civsDataAggressors.size() - 1; j >= 0; j--) {
                        if (CFG.core.getWar(this.peaceTreatyGD.iWarID).getAggressorID(i).getCivID() == this.peaceTreatyGD.civsDataAggressors.get(j).iCivID) {
                           addCiv = true;
                           break;
                        }
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }

                  addAggressor.add(addCiv);
               }

               try {
                  for (int i = this.peaceTreatyGD.civsDataDefenders.size() - 1; i >= 0; i--) {
                     try {
                        PeaceTreaty_Civs tempLost = CFG.core
                           .getWar(this.peaceTreatyGD.iWarID)
                           .getDefenders_ProvincesLost(
                              CFG.core.getWar(this.peaceTreatyGD.iWarID).getDefenderID_ByCivID(this.peaceTreatyGD.civsDataDefenders.get(i).iCivID),
                              addDefender,
                              addAggressor
                           );

                        for (int j = tempLost.lProvincesLost.size() - 1; j >= 0; j--) {
                           boolean isAdded = false;

                           for (int k = this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.size() - 1; k >= 0; k--) {
                              if (tempLost.lProvincesLost.get(j).equals(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(k))) {
                                 isAdded = true;
                                 break;
                              }
                           }

                           if (!isAdded) {
                              this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.add(tempLost.lProvincesLost.get(j));
                              this.makeDemand_Province(
                                 tempLost.lProvincesLost.get(j),
                                 this.peaceTreatyGD.civsDataDefenders.get(i).iCivID,
                                 this.peaceTreatyGD.civsDataDefenders.get(i).iCivID,
                                 true
                              );
                           }

                           tempLost.lProvincesLost.remove(j);
                        }
                     } catch (Exception exr) {
                        CFG.exceptionStack(exr);
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }

               try {
                  for (int i = this.peaceTreatyGD.civsDataAggressors.size() - 1; i >= 0; i--) {
                     try {
                        PeaceTreaty_Civs tempLost = CFG.core
                           .getWar(this.peaceTreatyGD.iWarID)
                           .getAggressors_ProvincesLost(
                              CFG.core.getWar(this.peaceTreatyGD.iWarID).getAggressorID_ByCivID(this.peaceTreatyGD.civsDataAggressors.get(i).iCivID),
                              addDefender,
                              addAggressor
                           );

                        for (int j = tempLost.lProvincesLost.size() - 1; j >= 0; j--) {
                           boolean isAdded = false;

                           for (int k = this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.size() - 1; k >= 0; k--) {
                              if (tempLost.lProvincesLost.get(j).equals(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(k))) {
                                 isAdded = true;
                                 break;
                              }
                           }

                           if (!isAdded) {
                              this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.add(tempLost.lProvincesLost.get(j));
                              this.makeDemand_Province(
                                 tempLost.lProvincesLost.get(j),
                                 this.peaceTreatyGD.civsDataAggressors.get(i).iCivID,
                                 this.peaceTreatyGD.civsDataAggressors.get(i).iCivID,
                                 true
                              );
                           }

                           tempLost.lProvincesLost.remove(j);
                        }
                     } catch (Exception exr) {
                        CFG.exceptionStack(exr);
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }

               for (int i = this.peaceTreatyGD.civsDataDefenders.size() - 1; i >= 0; i--) {
                  try {
                     if (!CFG.core.getWar(this.peaceTreatyGD.iWarID).getIsAggressor(this.peaceTreatyGD.civsDataDefenders.get(i).iCivID)
                        && !CFG.core.getWar(this.peaceTreatyGD.iWarID).getIsDefender(this.peaceTreatyGD.civsDataDefenders.get(i).iCivID)) {
                        this.peaceTreatyGD.civsDataDefenders.remove(i);
                        this.peaceTreatyGD.civsDemandsDefenders.remove(i);
                     } else {
                        for (int j = this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.size() - 1; j >= 0; j--) {
                           if (CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).isOccupied()) {
                              if (!CFG.core
                                    .getWar(this.peaceTreatyGD.iWarID)
                                    .getIsDefender(CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).getCivId())
                                 && !CFG.core
                                    .getWar(this.peaceTreatyGD.iWarID)
                                    .getIsAggressor(CFG.core.getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).getCivId())) {
                                 boolean removed = false;

                                 for (int k = this.peaceTreatyGD.civsDemandsAggressors.size() - 1; k >= 0; k--) {
                                    for (int o = this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.size() - 1; o >= 0; o--) {
                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.get(o)
                                          == this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)) {
                                          this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.remove(o);
                                          k = -1;
                                          removed = true;
                                          break;
                                       }
                                    }
                                 }

                                 if (!removed) {
                                    for (int k = this.peaceTreatyGD.civsDemandsDefenders.size() - 1; k >= 0; k--) {
                                       for (int o = this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.size() - 1; o >= 0; o--) {
                                          if (this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.get(o)
                                             == this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)) {
                                             this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.remove(o);
                                             k = -1;
                                             removed = true;
                                             break;
                                          }
                                       }
                                    }
                                 }

                                 this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.remove(j);
                              } else {
                                 this.drawProvOwners.get(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).isToTake = true;
                                 this.drawProvOwners.get(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).iCivID = CFG.core
                                    .getProv(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j))
                                    .getTrueOwnerOfProv();
                              }
                           } else {
                              boolean removed = false;

                              for (int k = this.peaceTreatyGD.civsDemandsAggressors.size() - 1; k >= 0; k--) {
                                 for (int o = this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.size() - 1; o >= 0; o--) {
                                    if (this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.get(o)
                                       == this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)) {
                                       this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.remove(o);
                                       k = -1;
                                       removed = true;
                                       break;
                                    }
                                 }
                              }

                              if (!removed) {
                                 for (int k = this.peaceTreatyGD.civsDemandsDefenders.size() - 1; k >= 0; k--) {
                                    for (int o = this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.size() - 1; o >= 0; o--) {
                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.get(o)
                                          == this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)) {
                                          this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.remove(o);
                                          k = -1;
                                          removed = true;
                                          break;
                                       }
                                    }
                                 }
                              }

                              this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.remove(j);
                           }
                        }
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }
               }

               for (int i = this.peaceTreatyGD.civsDataAggressors.size() - 1; i >= 0; i--) {
                  try {
                     if (!CFG.core.getWar(this.peaceTreatyGD.iWarID).getIsAggressor(this.peaceTreatyGD.civsDataAggressors.get(i).iCivID)
                        && !CFG.core.getWar(this.peaceTreatyGD.iWarID).getIsDefender(this.peaceTreatyGD.civsDataAggressors.get(i).iCivID)) {
                        this.peaceTreatyGD.civsDataAggressors.remove(i);
                        this.peaceTreatyGD.civsDemandsAggressors.remove(i);
                     } else {
                        for (int j = this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.size() - 1; j >= 0; j--) {
                           if (CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).isOccupied()) {
                              if (!CFG.core
                                    .getWar(this.peaceTreatyGD.iWarID)
                                    .getIsDefender(CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).getCivId())
                                 && !CFG.core
                                    .getWar(this.peaceTreatyGD.iWarID)
                                    .getIsAggressor(CFG.core.getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).getCivId())) {
                                 boolean removed = false;

                                 for (int k = this.peaceTreatyGD.civsDemandsDefenders.size() - 1; k >= 0; k--) {
                                    for (int o = this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.size() - 1; o >= 0; o--) {
                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.get(o)
                                          == this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)) {
                                          this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.remove(o);
                                          k = -1;
                                          removed = true;
                                          break;
                                       }
                                    }
                                 }

                                 if (!removed) {
                                    for (int k = this.peaceTreatyGD.civsDemandsAggressors.size() - 1; k >= 0; k--) {
                                       for (int o = this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.size() - 1; o >= 0; o--) {
                                          if (this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.get(o)
                                             == this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)) {
                                             this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.remove(o);
                                             k = -1;
                                             removed = true;
                                             break;
                                          }
                                       }
                                    }
                                 }

                                 this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.remove(j);
                              } else {
                                 this.drawProvOwners.get(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).isToTake = true;
                                 this.drawProvOwners.get(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).iCivID = CFG.core
                                    .getProv(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j))
                                    .getTrueOwnerOfProv();
                              }
                           } else {
                              boolean removed = false;

                              for (int k = this.peaceTreatyGD.civsDemandsDefenders.size() - 1; k >= 0; k--) {
                                 for (int o = this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.size() - 1; o >= 0; o--) {
                                    if (this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.get(o)
                                       == this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)) {
                                       this.peaceTreatyGD.civsDemandsDefenders.get(k).lDemands.remove(o);
                                       k = -1;
                                       removed = true;
                                       break;
                                    }
                                 }
                              }

                              if (!removed) {
                                 for (int k = this.peaceTreatyGD.civsDemandsAggressors.size() - 1; k >= 0; k--) {
                                    for (int o = this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.size() - 1; o >= 0; o--) {
                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.get(o)
                                          == this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)) {
                                          this.peaceTreatyGD.civsDemandsAggressors.get(k).lDemands.remove(o);
                                          k = -1;
                                          removed = true;
                                          break;
                                       }
                                    }
                                 }
                              }

                              this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.remove(j);
                           }
                        }
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }
               }

               try {
                  for (int i = this.peaceTreatyGD.civsDemandsDefenders.size() - 1; i >= 0; i--) {
                     for (int j = this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.size() - 1; j >= 0; j--) {
                        this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).isTaken = this.peaceTreatyGD
                              .civsDemandsDefenders
                              .get(i)
                           .iCivID;
                        this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).iCivID = this.peaceTreatyGD
                              .civsDemandsDefenders
                              .get(i)
                           .iCivID;
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }

               try {
                  for (int i = this.peaceTreatyGD.civsDemandsAggressors.size() - 1; i >= 0; i--) {
                     for (int j = this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.size() - 1; j >= 0; j--) {
                        this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).isTaken = this.peaceTreatyGD
                              .civsDemandsAggressors
                              .get(i)
                           .iCivID;
                        this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).iCivID = this.peaceTreatyGD
                              .civsDemandsAggressors
                              .get(i)
                           .iCivID;
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }
   }

   public final void prepareDemansVassalsData() {
      for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         try {
            for (int j = 0; j < this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.size(); j++) {
               for (int k = 0; k < this.peaceTreatyGD.civsDemandsAggressors.size(); k++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iFromCivID
                     == this.peaceTreatyGD.civsDemandsAggressors.get(k).iCivID) {
                     for (int o = 0; o < this.peaceTreatyGD.civsDemandsAggressors.get(k).lReleasableCivs.size(); o++) {
                        if (this.peaceTreatyGD.civsDemandsAggressors.get(k).lReleasableCivs.get(o).iCivID
                           == this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID) {
                           for (int u = 0; u < this.peaceTreatyGD.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.size(); u++) {
                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u)).iCivID = this.peaceTreatyGD
                                       .civsDemandsDefenders
                                       .get(i)
                                    .lReleasableCivs_TakeControl
                                    .get(j)
                                 .iVassalCivID;
                           }
                        }
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
         try {
            for (int j = 0; j < this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.size(); j++) {
               for (int k = 0; k < this.peaceTreatyGD.civsDemandsDefenders.size(); k++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iFromCivID
                     == this.peaceTreatyGD.civsDemandsDefenders.get(k).iCivID) {
                     for (int o = 0; o < this.peaceTreatyGD.civsDemandsDefenders.get(k).lReleasableCivs.size(); o++) {
                        if (this.peaceTreatyGD.civsDemandsDefenders.get(k).lReleasableCivs.get(o).iCivID
                           == this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID) {
                           for (int u = 0; u < this.peaceTreatyGD.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.size(); u++) {
                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u)).iCivID = this.peaceTreatyGD
                                       .civsDemandsAggressors
                                       .get(i)
                                    .lReleasableCivs_TakeControl
                                    .get(j)
                                 .iVassalCivID;
                           }
                        }
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public final int takeReleaseVassal(int iFromCivID, int nReleaseCivID, int nCivID, int pointsUsedByCivID) {
      for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == iFromCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsAggressors.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iCivID == nCivID) {
                     int nID = -1;

                     for (int o = 0; o < this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.size(); o++) {
                        if (this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(o).iCivID == nReleaseCivID) {
                           nID = o;
                           break;
                        }
                     }

                     if (nID >= 0) {
                        if (this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).iReleasesToCivID <= 0) {
                           if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft
                              < this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).getScoreValue()) {
                              return 0;
                           }

                           this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).iReleasesToCivID = nCivID;
                           PeaceTreaty_Demands var31 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                           var31.iVictoryPointsLeft = var31.iVictoryPointsLeft
                              - this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).getScoreValue();
                           this.peaceTreatyGD.civsDemandsAggressors.get(j).addReleaseVassal_TakeControl(iFromCivID, nReleaseCivID);

                           for (int k = 0; k < this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.size(); k++) {
                              if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isToTake) {
                                 if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                    > 0) {
                                    for (int u = 0; u < this.peaceTreatyGD.civsDemandsAggressors.size(); u++) {
                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID
                                          == this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID
                                          )
                                        {
                                          this.peaceTreatyGD
                                             .civsDemandsAggressors
                                             .get(i)
                                             .removeDemandOnProvince(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k));
                                       }

                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID
                                          == this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                          )
                                        {
                                          var31 = this.peaceTreatyGD.civsDemandsAggressors.get(i);
                                          var31.iVictoryPointsLeft = var31.iVictoryPointsLeft
                                             + this.drawProvOwners
                                                   .get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                                .iProvinceValue;
                                       }
                                    }

                                    for (int u = 0; u < this.peaceTreatyGD.civsDemandsDefenders.size(); u++) {
                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID
                                          == this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID
                                          )
                                        {
                                          this.peaceTreatyGD
                                             .civsDemandsDefenders
                                             .get(i)
                                             .removeDemandOnProvince(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k));
                                       }

                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID
                                          == this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                          )
                                        {
                                          var31 = this.peaceTreatyGD.civsDemandsDefenders.get(i);
                                          var31.iVictoryPointsLeft = var31.iVictoryPointsLeft
                                             + this.drawProvOwners
                                                   .get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                                .iProvinceValue;
                                       }
                                    }

                                    this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken = -1;
                                    this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID = CFG.core
                                       .getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                       .getTrueOwnerOfProv();
                                 }

                                 this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken = nCivID;
                              }

                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID = nReleaseCivID;
                           }

                           return nCivID;
                        }

                        if (this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).iReleasesToCivID != nCivID) {
                           return this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).iReleasesToCivID;
                        }

                        this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).iReleasesToCivID = -1;
                        PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                        var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft
                           + this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).getScoreValue();
                        this.peaceTreatyGD.civsDemandsAggressors.get(j).removeReleaseVassal_TakeControl(iFromCivID, nReleaseCivID);

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.size(); k++) {
                           if (!this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isToTake) {
                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID = CFG.core
                                 .getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                 .getCivId();
                           } else {
                              if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                 > 0) {
                                 if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                    != this.peaceTreatyGD.civsDemandsAggressors.get(j).iCivID) {
                                    for (int u = 0; u < this.peaceTreatyGD.civsDemandsAggressors.size(); u++) {
                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(u).iCivID
                                          == this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID
                                          )
                                        {
                                          this.peaceTreatyGD
                                             .civsDemandsAggressors
                                             .get(u)
                                             .removeDemandOnProvince(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k));
                                       }

                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(u).iCivID
                                          == this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                          )
                                        {
                                          var10000 = this.peaceTreatyGD.civsDemandsAggressors.get(u);
                                          var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft
                                             + this.drawProvOwners
                                                   .get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                                .iProvinceValue;
                                       }
                                    }

                                    for (int u = 0; u < this.peaceTreatyGD.civsDemandsDefenders.size(); u++) {
                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(u).iCivID
                                          == this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID
                                          )
                                        {
                                          this.peaceTreatyGD
                                             .civsDemandsDefenders
                                             .get(u)
                                             .removeDemandOnProvince(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k));
                                       }

                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(u).iCivID
                                          == this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                          )
                                        {
                                          var10000 = this.peaceTreatyGD.civsDemandsDefenders.get(u);
                                          var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft
                                             + this.drawProvOwners
                                                   .get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                                .iProvinceValue;
                                       }
                                    }

                                    var10000 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                                    var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft
                                       - this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iProvinceValue;
                                 }
                              } else {
                                 var10000 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                                 var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft
                                    - this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iProvinceValue;
                              }

                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken = -1;
                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID = CFG.core
                                 .getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                 .getCivId();
                           }
                        }

                        return 0;
                     }

                     i = this.peaceTreatyGD.civsDemandsDefenders.size();
                     break;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == iFromCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsDefenders.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iCivID == nCivID) {
                     int nID = -1;

                     for (int o = 0; o < this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.size(); o++) {
                        if (this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(o).iCivID == nReleaseCivID) {
                           nID = o;
                           break;
                        }
                     }

                     if (nID >= 0) {
                        if (this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).iReleasesToCivID <= 0) {
                           if (this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).getScoreValue()
                              > this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft) {
                              return 0;
                           }

                           this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).iReleasesToCivID = nCivID;
                           PeaceTreaty_Demands var39 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                           var39.iVictoryPointsLeft = var39.iVictoryPointsLeft
                              - this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).getScoreValue();
                           this.peaceTreatyGD.civsDemandsDefenders.get(j).addReleaseVassal_TakeControl(iFromCivID, nReleaseCivID);

                           for (int k = 0; k < this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.size(); k++) {
                              if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isToTake) {
                                 if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                    > 0) {
                                    for (int u = 0; u < this.peaceTreatyGD.civsDemandsDefenders.size(); u++) {
                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID
                                          == this.drawProvOwners
                                                .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                             .iCivID) {
                                          this.peaceTreatyGD
                                             .civsDemandsDefenders
                                             .get(i)
                                             .removeDemandOnProvince(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k));
                                       }

                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID
                                          == this.drawProvOwners
                                                .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                             .isTaken) {
                                          var39 = this.peaceTreatyGD.civsDemandsDefenders.get(i);
                                          var39.iVictoryPointsLeft = var39.iVictoryPointsLeft
                                             + this.drawProvOwners
                                                   .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                                .iProvinceValue;
                                       }
                                    }

                                    for (int u = 0; u < this.peaceTreatyGD.civsDemandsAggressors.size(); u++) {
                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID
                                          == this.drawProvOwners
                                                .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                             .iCivID) {
                                          this.peaceTreatyGD
                                             .civsDemandsAggressors
                                             .get(i)
                                             .removeDemandOnProvince(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k));
                                       }

                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID
                                          == this.drawProvOwners
                                                .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                             .isTaken) {
                                          var39 = this.peaceTreatyGD.civsDemandsAggressors.get(i);
                                          var39.iVictoryPointsLeft = var39.iVictoryPointsLeft
                                             + this.drawProvOwners
                                                   .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                                .iProvinceValue;
                                       }
                                    }

                                    this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken = -1;
                                    this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID = CFG.core
                                       .getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                       .getTrueOwnerOfProv();
                                 }

                                 this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken = nCivID;
                              }

                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID = nReleaseCivID;
                           }

                           return nCivID;
                        }

                        if (this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).iReleasesToCivID != nCivID) {
                           return this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).iReleasesToCivID;
                        }

                        this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).iReleasesToCivID = -1;
                        PeaceTreaty_Demands var34 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                        var34.iVictoryPointsLeft = var34.iVictoryPointsLeft
                           + this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).getScoreValue();
                        this.peaceTreatyGD.civsDemandsDefenders.get(j).removeReleaseVassal_TakeControl(iFromCivID, nReleaseCivID);

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.size(); k++) {
                           if (!this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isToTake) {
                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID = CFG.core
                                 .getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                 .getCivId();
                           } else {
                              if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                 > 0) {
                                 if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken
                                    != this.peaceTreatyGD.civsDemandsDefenders.get(j).iCivID) {
                                    for (int u = 0; u < this.peaceTreatyGD.civsDemandsDefenders.size(); u++) {
                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(u).iCivID
                                          == this.drawProvOwners
                                                .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                             .iCivID) {
                                          this.peaceTreatyGD
                                             .civsDemandsDefenders
                                             .get(u)
                                             .removeDemandOnProvince(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k));
                                       }

                                       if (this.peaceTreatyGD.civsDemandsDefenders.get(u).iCivID
                                          == this.drawProvOwners
                                                .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                             .isTaken) {
                                          var34 = this.peaceTreatyGD.civsDemandsDefenders.get(u);
                                          var34.iVictoryPointsLeft = var34.iVictoryPointsLeft
                                             + this.drawProvOwners
                                                   .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                                .iProvinceValue;
                                       }
                                    }

                                    for (int u = 0; u < this.peaceTreatyGD.civsDemandsAggressors.size(); u++) {
                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(u).iCivID
                                          == this.drawProvOwners
                                                .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                             .iCivID) {
                                          this.peaceTreatyGD
                                             .civsDemandsAggressors
                                             .get(u)
                                             .removeDemandOnProvince(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k));
                                       }

                                       if (this.peaceTreatyGD.civsDemandsAggressors.get(u).iCivID
                                          == this.drawProvOwners
                                                .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                             .isTaken) {
                                          var34 = this.peaceTreatyGD.civsDemandsAggressors.get(u);
                                          var34.iVictoryPointsLeft = var34.iVictoryPointsLeft
                                             + this.drawProvOwners
                                                   .get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                                .iProvinceValue;
                                       }
                                    }

                                    var34 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                                    var34.iVictoryPointsLeft = var34.iVictoryPointsLeft
                                       - this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iProvinceValue;
                                 }
                              } else {
                                 var34 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                                 var34.iVictoryPointsLeft = var34.iVictoryPointsLeft
                                    - this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iProvinceValue;
                              }

                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).isTaken = -1;
                              this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k)).iCivID = CFG.core
                                 .getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(nID).lProvinces.get(k))
                                 .getCivId();
                           }
                        }

                        return 0;
                     }

                     i = this.peaceTreatyGD.civsDemandsAggressors.size();
                     break;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return pointsUsedByCivID;
   }

   public final int getGovernment_Cost(int nCivID) {
      try {
         for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
               return (int)Math.max(this.peaceTreatyGD.civsDemandsDefenders.get(i).iTotalNumOfVicotryPoints * GameValues.gvPeaceTreaty.GOVERNMENT_COST, 1.0F);
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
               return (int)Math.max(this.peaceTreatyGD.civsDemandsAggressors.get(i).iTotalNumOfVicotryPoints * GameValues.gvPeaceTreaty.GOVERNMENT_COST, 1.0F);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return 1;
   }

   public final int takeGovernment(int nTakeGovernmentFromCivID, int nCivID, int pointsUsedByCivID) {
      for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nTakeGovernmentFromCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsAggressors.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iCivID == nCivID) {
                     if (this.peaceTreatyGD.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID > 0) {
                        if (this.peaceTreatyGD.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID == nCivID) {
                           this.peaceTreatyGD.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID = 0;
                           PeaceTreaty_Demands var13 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                           var13.iVictoryPointsLeft = var13.iVictoryPointsLeft + this.getGovernment_Cost(nTakeGovernmentFromCivID);
                           this.peaceTreatyGD.civsDemandsAggressors.get(j).removeTakeGovernmentFromCivID(nTakeGovernmentFromCivID);
                           return 0;
                        }

                        if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft < this.getGovernment_Cost(nTakeGovernmentFromCivID)) {
                           return 0;
                        }

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsAggressors.size(); k++) {
                           if (this.peaceTreatyGD.civsDemandsAggressors.get(k).iCivID
                              == this.peaceTreatyGD.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID) {
                              this.peaceTreatyGD.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID = 0;
                              PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsAggressors.get(k);
                              var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft + this.getGovernment_Cost(nTakeGovernmentFromCivID);
                              this.peaceTreatyGD.civsDemandsAggressors.get(k).removeTakeGovernmentFromCivID(nTakeGovernmentFromCivID);
                              break;
                           }
                        }
                     }

                     if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft < this.getGovernment_Cost(nTakeGovernmentFromCivID)) {
                        return 0;
                     }

                     this.peaceTreatyGD.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID = nCivID;
                     PeaceTreaty_Demands var12 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                     var12.iVictoryPointsLeft = var12.iVictoryPointsLeft - this.getGovernment_Cost(nTakeGovernmentFromCivID);
                     this.peaceTreatyGD.civsDemandsAggressors.get(j).addTakeGovernmentFromCivID(nTakeGovernmentFromCivID);
                     return nCivID;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nTakeGovernmentFromCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsDefenders.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iCivID == nCivID) {
                     if (this.peaceTreatyGD.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID > 0) {
                        if (this.peaceTreatyGD.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID == nCivID) {
                           this.peaceTreatyGD.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID = 0;
                           PeaceTreaty_Demands var16 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                           var16.iVictoryPointsLeft = var16.iVictoryPointsLeft + this.getGovernment_Cost(nTakeGovernmentFromCivID);
                           this.peaceTreatyGD.civsDemandsDefenders.get(j).removeTakeGovernmentFromCivID(nTakeGovernmentFromCivID);
                           return 0;
                        }

                        if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft < this.getGovernment_Cost(nTakeGovernmentFromCivID)) {
                           return 0;
                        }

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsDefenders.size(); k++) {
                           if (this.peaceTreatyGD.civsDemandsDefenders.get(k).iCivID
                              == this.peaceTreatyGD.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID) {
                              this.peaceTreatyGD.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID = 0;
                              PeaceTreaty_Demands var14 = this.peaceTreatyGD.civsDemandsDefenders.get(k);
                              var14.iVictoryPointsLeft = var14.iVictoryPointsLeft + this.getGovernment_Cost(nTakeGovernmentFromCivID);
                              this.peaceTreatyGD.civsDemandsDefenders.get(k).removeTakeGovernmentFromCivID(nTakeGovernmentFromCivID);
                              break;
                           }
                        }
                     }

                     if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft < this.getGovernment_Cost(nTakeGovernmentFromCivID)) {
                        return 0;
                     }

                     this.peaceTreatyGD.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID = nCivID;
                     PeaceTreaty_Demands var15 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                     var15.iVictoryPointsLeft = var15.iVictoryPointsLeft - this.getGovernment_Cost(nTakeGovernmentFromCivID);
                     this.peaceTreatyGD.civsDemandsDefenders.get(j).addTakeGovernmentFromCivID(nTakeGovernmentFromCivID);
                     return nCivID;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return pointsUsedByCivID;
   }

   public final int getReligion_Cost(int nCivID) {
      try {
         for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
               return (int)Math.max(this.peaceTreatyGD.civsDemandsDefenders.get(i).iTotalNumOfVicotryPoints * GameValues.gvPeaceTreaty.RELIGION_COST, 1.0F);
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
               return (int)Math.max(this.peaceTreatyGD.civsDemandsAggressors.get(i).iTotalNumOfVicotryPoints * GameValues.gvPeaceTreaty.RELIGION_COST, 1.0F);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return 1;
   }

   public final int takeReligion(int nTakeReligionFromCivID, int nCivID, int pointsUsedByCivID) {
      for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nTakeReligionFromCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsAggressors.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iCivID == nCivID) {
                     if (this.peaceTreatyGD.civsDemandsDefenders.get(i).changeReligionToCivID > 0) {
                        if (this.peaceTreatyGD.civsDemandsDefenders.get(i).changeReligionToCivID == nCivID) {
                           this.peaceTreatyGD.civsDemandsDefenders.get(i).changeReligionToCivID = 0;
                           PeaceTreaty_Demands var13 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                           var13.iVictoryPointsLeft = var13.iVictoryPointsLeft + this.getReligion_Cost(nTakeReligionFromCivID);
                           this.peaceTreatyGD.civsDemandsAggressors.get(j).removeTakeReligionFromCivID(nTakeReligionFromCivID);
                           return 0;
                        }

                        if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft < this.getReligion_Cost(nTakeReligionFromCivID)) {
                           return 0;
                        }

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsAggressors.size(); k++) {
                           if (this.peaceTreatyGD.civsDemandsAggressors.get(k).iCivID == this.peaceTreatyGD.civsDemandsDefenders.get(i).changeReligionToCivID) {
                              this.peaceTreatyGD.civsDemandsDefenders.get(i).changeReligionToCivID = 0;
                              PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsAggressors.get(k);
                              var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft + this.getReligion_Cost(nTakeReligionFromCivID);
                              this.peaceTreatyGD.civsDemandsAggressors.get(k).removeTakeReligionFromCivID(nTakeReligionFromCivID);
                              break;
                           }
                        }
                     }

                     if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft < this.getReligion_Cost(nTakeReligionFromCivID)) {
                        return 0;
                     }

                     this.peaceTreatyGD.civsDemandsDefenders.get(i).changeReligionToCivID = nCivID;
                     PeaceTreaty_Demands var12 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                     var12.iVictoryPointsLeft = var12.iVictoryPointsLeft - this.getReligion_Cost(nTakeReligionFromCivID);
                     this.peaceTreatyGD.civsDemandsAggressors.get(j).addTakeReligionFromCivID(nTakeReligionFromCivID);
                     return nCivID;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nTakeReligionFromCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsDefenders.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iCivID == nCivID) {
                     if (this.peaceTreatyGD.civsDemandsAggressors.get(i).changeReligionToCivID > 0) {
                        if (this.peaceTreatyGD.civsDemandsAggressors.get(i).changeReligionToCivID == nCivID) {
                           this.peaceTreatyGD.civsDemandsAggressors.get(i).changeReligionToCivID = 0;
                           PeaceTreaty_Demands var16 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                           var16.iVictoryPointsLeft = var16.iVictoryPointsLeft + this.getReligion_Cost(nTakeReligionFromCivID);
                           this.peaceTreatyGD.civsDemandsDefenders.get(j).removeTakeReligionFromCivID(nTakeReligionFromCivID);
                           return 0;
                        }

                        if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft < this.getReligion_Cost(nTakeReligionFromCivID)) {
                           return 0;
                        }

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsDefenders.size(); k++) {
                           if (this.peaceTreatyGD.civsDemandsDefenders.get(k).iCivID == this.peaceTreatyGD.civsDemandsAggressors.get(i).changeReligionToCivID) {
                              this.peaceTreatyGD.civsDemandsAggressors.get(i).changeReligionToCivID = 0;
                              PeaceTreaty_Demands var14 = this.peaceTreatyGD.civsDemandsDefenders.get(k);
                              var14.iVictoryPointsLeft = var14.iVictoryPointsLeft + this.getReligion_Cost(nTakeReligionFromCivID);
                              this.peaceTreatyGD.civsDemandsDefenders.get(k).removeTakeReligionFromCivID(nTakeReligionFromCivID);
                              break;
                           }
                        }
                     }

                     if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft < this.getReligion_Cost(nTakeReligionFromCivID)) {
                        return 0;
                     }

                     this.peaceTreatyGD.civsDemandsAggressors.get(i).changeReligionToCivID = nCivID;
                     PeaceTreaty_Demands var15 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                     var15.iVictoryPointsLeft = var15.iVictoryPointsLeft - this.getReligion_Cost(nTakeReligionFromCivID);
                     this.peaceTreatyGD.civsDemandsDefenders.get(j).addTakeReligionFromCivID(nTakeReligionFromCivID);
                     return nCivID;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return pointsUsedByCivID;
   }

   public final int getVassalization_Cost(int nCivID) {
      try {
         for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
               return (int)Math.max(this.peaceTreatyGD.civsDemandsDefenders.get(i).iTotalNumOfVicotryPoints * 0.4F, 1.0F);
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
               return (int)Math.max(this.peaceTreatyGD.civsDemandsAggressors.get(i).iTotalNumOfVicotryPoints * 0.4F, 1.0F);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return 1;
   }

   public final int takeVassalize(int nVasslizeCivID, int nCivID, int pointsUsedByCivID) {
      for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nVasslizeCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsAggressors.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iCivID == nCivID) {
                     if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iWillBecomeVassalOfCivID > 0) {
                        if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iWillBecomeVassalOfCivID == nCivID) {
                           this.peaceTreatyGD.civsDemandsDefenders.get(i).iWillBecomeVassalOfCivID = 0;
                           PeaceTreaty_Demands var13 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                           var13.iVictoryPointsLeft = var13.iVictoryPointsLeft + this.getVassalization_Cost(nVasslizeCivID);
                           this.peaceTreatyGD.civsDemandsAggressors.get(j).removeWillVassalizeCivID(nVasslizeCivID);
                           if (CFG.menus.getInGame_PeaceTreaty()) {
                              if (!CFG.core.getCiv(nCivID).getIsPlayer()) {
                                 CFG.menus.rebuildInGame_PeaceTreaty_Provinces();
                              }

                              CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                           }

                           return 0;
                        }

                        if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft < this.getVassalization_Cost(nVasslizeCivID)) {
                           if (CFG.menus.getInGame_PeaceTreaty()) {
                              if (!CFG.core.getCiv(nCivID).getIsPlayer()) {
                                 CFG.menus.rebuildInGame_PeaceTreaty_Provinces();
                              }

                              CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                           }

                           return 0;
                        }

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsAggressors.size(); k++) {
                           if (this.peaceTreatyGD.civsDemandsAggressors.get(k).iCivID
                              == this.peaceTreatyGD.civsDemandsDefenders.get(i).iWillBecomeVassalOfCivID) {
                              this.peaceTreatyGD.civsDemandsDefenders.get(i).iWillBecomeVassalOfCivID = 0;
                              PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsAggressors.get(k);
                              var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft + this.getVassalization_Cost(nVasslizeCivID);
                              this.peaceTreatyGD.civsDemandsAggressors.get(k).removeWillVassalizeCivID(nVasslizeCivID);
                              break;
                           }
                        }
                     }

                     if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft < this.getVassalization_Cost(nVasslizeCivID)) {
                        if (CFG.menus.getInGame_PeaceTreaty()) {
                           if (!CFG.core.getCiv(nCivID).getIsPlayer()) {
                              CFG.menus.rebuildInGame_PeaceTreaty_Provinces();
                           }

                           CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                        }

                        return 0;
                     }

                     this.peaceTreatyGD.civsDemandsDefenders.get(i).iWillBecomeVassalOfCivID = nCivID;
                     PeaceTreaty_Demands var12 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                     var12.iVictoryPointsLeft = var12.iVictoryPointsLeft - this.getVassalization_Cost(nVasslizeCivID);
                     this.peaceTreatyGD.civsDemandsAggressors.get(j).addWillVassalizeCivID(nVasslizeCivID);
                     if (CFG.menus.getInGame_PeaceTreaty()) {
                        if (!CFG.core.getCiv(nCivID).getIsPlayer()) {
                           CFG.menus.rebuildInGame_PeaceTreaty_Provinces();
                        }

                        CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                     }

                     return nCivID;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nVasslizeCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsDefenders.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iCivID == nCivID) {
                     if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iWillBecomeVassalOfCivID > 0) {
                        if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iWillBecomeVassalOfCivID == nCivID) {
                           this.peaceTreatyGD.civsDemandsAggressors.get(i).iWillBecomeVassalOfCivID = 0;
                           PeaceTreaty_Demands var16 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                           var16.iVictoryPointsLeft = var16.iVictoryPointsLeft + this.getVassalization_Cost(nVasslizeCivID);
                           this.peaceTreatyGD.civsDemandsDefenders.get(j).removeWillVassalizeCivID(nVasslizeCivID);
                           if (CFG.menus.getInGame_PeaceTreaty()) {
                              if (!CFG.core.getCiv(nCivID).getIsPlayer()) {
                                 CFG.menus.rebuildInGame_PeaceTreaty_Provinces();
                              }

                              CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                           }

                           return 0;
                        }

                        if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft < this.getVassalization_Cost(nVasslizeCivID)) {
                           if (CFG.menus.getInGame_PeaceTreaty()) {
                              if (!CFG.core.getCiv(nCivID).getIsPlayer()) {
                                 CFG.menus.rebuildInGame_PeaceTreaty_Provinces();
                              }

                              CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                           }

                           return 0;
                        }

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsDefenders.size(); k++) {
                           if (this.peaceTreatyGD.civsDemandsDefenders.get(k).iCivID
                              == this.peaceTreatyGD.civsDemandsAggressors.get(i).iWillBecomeVassalOfCivID) {
                              this.peaceTreatyGD.civsDemandsAggressors.get(i).iWillBecomeVassalOfCivID = 0;
                              PeaceTreaty_Demands var14 = this.peaceTreatyGD.civsDemandsDefenders.get(k);
                              var14.iVictoryPointsLeft = var14.iVictoryPointsLeft + this.getVassalization_Cost(nVasslizeCivID);
                              this.peaceTreatyGD.civsDemandsDefenders.get(k).removeWillVassalizeCivID(nVasslizeCivID);
                              break;
                           }
                        }
                     }

                     if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft >= this.getVassalization_Cost(nVasslizeCivID)) {
                        this.peaceTreatyGD.civsDemandsAggressors.get(i).iWillBecomeVassalOfCivID = nCivID;
                        PeaceTreaty_Demands var15 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                        var15.iVictoryPointsLeft = var15.iVictoryPointsLeft - this.getVassalization_Cost(nVasslizeCivID);
                        this.peaceTreatyGD.civsDemandsDefenders.get(j).addWillVassalizeCivID(nVasslizeCivID);
                        if (CFG.menus.getInGame_PeaceTreaty()) {
                           if (!CFG.core.getCiv(nCivID).getIsPlayer()) {
                              CFG.menus.rebuildInGame_PeaceTreaty_Provinces();
                           }

                           CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                        }

                        return nCivID;
                     }

                     if (CFG.menus.getInGame_PeaceTreaty()) {
                        if (!CFG.core.getCiv(nCivID).getIsPlayer()) {
                           CFG.menus.rebuildInGame_PeaceTreaty_Provinces();
                        }

                        CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                     }

                     return 0;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return pointsUsedByCivID;
   }

   public final int getWarReparation_Cost(int nCivID) {
      try {
         for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
               return (int)Math.max(this.peaceTreatyGD.civsDemandsDefenders.get(i).iTotalNumOfVicotryPoints * 0.1F, 1.0F);
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
               return (int)Math.max(this.peaceTreatyGD.civsDemandsAggressors.get(i).iTotalNumOfVicotryPoints * 0.1F, 1.0F);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return 1;
   }

   public final int takeWarReparations(int nWarRepartionsFromCivID, int nCivID, int pointsUsedByCivID) {
      for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nWarRepartionsFromCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsAggressors.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iCivID == nCivID) {
                     if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iPaysWarReparationsToCivID > 0) {
                        if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iPaysWarReparationsToCivID == nCivID) {
                           this.peaceTreatyGD.civsDemandsDefenders.get(i).iPaysWarReparationsToCivID = 0;
                           PeaceTreaty_Demands var13 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                           var13.iVictoryPointsLeft = var13.iVictoryPointsLeft + this.getWarReparation_Cost(nWarRepartionsFromCivID);
                           this.peaceTreatyGD.civsDemandsAggressors.get(j).removeWarReparationsFromCivID(nWarRepartionsFromCivID);
                           return 0;
                        }

                        if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft < this.getWarReparation_Cost(nWarRepartionsFromCivID)) {
                           return 0;
                        }

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsAggressors.size(); k++) {
                           if (this.peaceTreatyGD.civsDemandsAggressors.get(k).iCivID
                              == this.peaceTreatyGD.civsDemandsDefenders.get(i).iPaysWarReparationsToCivID) {
                              this.peaceTreatyGD.civsDemandsDefenders.get(i).iPaysWarReparationsToCivID = 0;
                              PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsAggressors.get(k);
                              var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft + this.getWarReparation_Cost(nWarRepartionsFromCivID);
                              this.peaceTreatyGD.civsDemandsAggressors.get(k).removeWarReparationsFromCivID(nWarRepartionsFromCivID);
                              break;
                           }
                        }
                     }

                     if (this.peaceTreatyGD.civsDemandsAggressors.get(j).iVictoryPointsLeft < this.getWarReparation_Cost(nWarRepartionsFromCivID)) {
                        return 0;
                     }

                     this.peaceTreatyGD.civsDemandsDefenders.get(i).iPaysWarReparationsToCivID = nCivID;
                     PeaceTreaty_Demands var12 = this.peaceTreatyGD.civsDemandsAggressors.get(j);
                     var12.iVictoryPointsLeft = var12.iVictoryPointsLeft - this.getWarReparation_Cost(nWarRepartionsFromCivID);
                     this.peaceTreatyGD.civsDemandsAggressors.get(j).addWarReparationsFromCivID(nWarRepartionsFromCivID);
                     return nCivID;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
         try {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nWarRepartionsFromCivID) {
               for (int j = 0; j < this.peaceTreatyGD.civsDemandsDefenders.size(); j++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iCivID == nCivID) {
                     if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iPaysWarReparationsToCivID > 0) {
                        if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iPaysWarReparationsToCivID == nCivID) {
                           this.peaceTreatyGD.civsDemandsAggressors.get(i).iPaysWarReparationsToCivID = 0;
                           PeaceTreaty_Demands var16 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                           var16.iVictoryPointsLeft = var16.iVictoryPointsLeft + this.getWarReparation_Cost(nWarRepartionsFromCivID);
                           this.peaceTreatyGD.civsDemandsDefenders.get(j).removeWarReparationsFromCivID(nWarRepartionsFromCivID);
                           return 0;
                        }

                        if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft < this.getWarReparation_Cost(nWarRepartionsFromCivID)) {
                           return 0;
                        }

                        for (int k = 0; k < this.peaceTreatyGD.civsDemandsDefenders.size(); k++) {
                           if (this.peaceTreatyGD.civsDemandsDefenders.get(k).iCivID
                              == this.peaceTreatyGD.civsDemandsAggressors.get(i).iPaysWarReparationsToCivID) {
                              this.peaceTreatyGD.civsDemandsAggressors.get(i).iPaysWarReparationsToCivID = 0;
                              PeaceTreaty_Demands var14 = this.peaceTreatyGD.civsDemandsDefenders.get(k);
                              var14.iVictoryPointsLeft = var14.iVictoryPointsLeft + this.getWarReparation_Cost(nWarRepartionsFromCivID);
                              this.peaceTreatyGD.civsDemandsDefenders.get(k).removeWarReparationsFromCivID(nWarRepartionsFromCivID);
                              break;
                           }
                        }
                     }

                     if (this.peaceTreatyGD.civsDemandsDefenders.get(j).iVictoryPointsLeft < this.getWarReparation_Cost(nWarRepartionsFromCivID)) {
                        return 0;
                     }

                     this.peaceTreatyGD.civsDemandsAggressors.get(i).iPaysWarReparationsToCivID = nCivID;
                     PeaceTreaty_Demands var15 = this.peaceTreatyGD.civsDemandsDefenders.get(j);
                     var15.iVictoryPointsLeft = var15.iVictoryPointsLeft - this.getWarReparation_Cost(nWarRepartionsFromCivID);
                     this.peaceTreatyGD.civsDemandsDefenders.get(j).addWarReparationsFromCivID(nWarRepartionsFromCivID);
                     return nCivID;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return pointsUsedByCivID;
   }

   public final boolean takeProvince(int nProvinceID, int nCivID, int pointsUsedByCivID) {
      try {
         if (nProvinceID >= 0 && !CFG.core.getProv(nProvinceID).getSeaProv() && this.drawProvOwners.get(nProvinceID).isToTake) {
            this.iLastTakenID = nProvinceID;
            if (this.drawProvOwners.get(nProvinceID).isTaken <= 0) {
               if (this.makeDemand_Province(nProvinceID, nCivID, pointsUsedByCivID)) {
                  this.removeProvincesLeftToTake(nProvinceID);

                  try {
                     CFG.core.setActiveProvID(-1);
                  } catch (Exception var6) {
                  }

                  this.AIUseVictoryPoints();
                  return true;
               }

               try {
                  CFG.core.setActiveProvID(-1);
               } catch (Exception var5) {
               }

               this.AIUseVictoryPoints();
               return false;
            }

            if (this.drawProvOwners.get(nProvinceID).iCivID != nCivID) {
               for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == this.drawProvOwners.get(nProvinceID).iCivID) {
                     this.peaceTreatyGD.civsDemandsDefenders.get(i).removeDemandOnProvince(nProvinceID);
                     this.addProvincesLeftToTake(nProvinceID);
                  }

                  PeaceTreaty_Demands var12 = this.peaceTreatyGD.civsDemandsDefenders.get(i);
                  var12.iVictoryPointsLeft = var12.iVictoryPointsLeft + this.drawProvOwners.get(nProvinceID).iProvinceValue;
               }

               for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == this.drawProvOwners.get(nProvinceID).iCivID) {
                     this.peaceTreatyGD.civsDemandsAggressors.get(i).removeDemandOnProvince(nProvinceID);
                     this.addProvincesLeftToTake(nProvinceID);
                  }

                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == this.drawProvOwners.get(nProvinceID).isTaken) {
                     PeaceTreaty_Demands var13 = this.peaceTreatyGD.civsDemandsAggressors.get(i);
                     var13.iVictoryPointsLeft = var13.iVictoryPointsLeft + this.drawProvOwners.get(nProvinceID).iProvinceValue;
                  }
               }

               this.drawProvOwners.get(nProvinceID).isTaken = -1;
               if (this.makeDemand_Province(nProvinceID, nCivID, pointsUsedByCivID)) {
                  this.removeProvincesLeftToTake(nProvinceID);
                  CFG.core.setActiveProvID(-1);
                  this.AIUseVictoryPoints();
                  return true;
               }

               CFG.core.setActiveProvID(-1);
               this.AIUseVictoryPoints();
               return false;
            }

            for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
               if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == this.drawProvOwners.get(nProvinceID).iCivID) {
                  this.peaceTreatyGD.civsDemandsDefenders.get(i).removeDemandOnProvince(nProvinceID);
                  this.addProvincesLeftToTake(nProvinceID);
               }

               if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == this.drawProvOwners.get(nProvinceID).isTaken) {
                  PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsDefenders.get(i);
                  var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft + this.drawProvOwners.get(nProvinceID).iProvinceValue;
                  if (CFG.menus.getInGame_PeaceTreaty()) {
                     CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                  }
               }
            }

            for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
               if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == this.drawProvOwners.get(nProvinceID).iCivID) {
                  this.peaceTreatyGD.civsDemandsAggressors.get(i).removeDemandOnProvince(nProvinceID);
                  this.addProvincesLeftToTake(nProvinceID);
               }

               if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == this.drawProvOwners.get(nProvinceID).isTaken) {
                  PeaceTreaty_Demands var11 = this.peaceTreatyGD.civsDemandsAggressors.get(i);
                  var11.iVictoryPointsLeft = var11.iVictoryPointsLeft + this.drawProvOwners.get(nProvinceID).iProvinceValue;
                  if (CFG.menus.getInGame_PeaceTreaty()) {
                     CFG.menus.rebuildInGame_PeaceTreaty_Scores();
                  }
               }
            }

            this.drawProvOwners.get(nProvinceID).isTaken = -1;
            this.drawProvOwners.get(nProvinceID).iCivID = CFG.core.getProv(nProvinceID).getTrueOwnerOfProv();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final boolean makeDemand_Province(int nProvinceID, int nCivID, int pointsUsedByCivID) {
      return this.makeDemand_Province(nProvinceID, nCivID, pointsUsedByCivID, false);
   }

   public final boolean makeDemand_Province(int nProvinceID, int nCivID, int pointsUsedByCivID, boolean free_ToTrueOwner) {
      try {
         if (nCivID != pointsUsedByCivID && CFG.core.getProv(nProvinceID).getTrueOwnerOfProv() == nCivID) {
            pointsUsedByCivID = nCivID;
         }

         if (!free_ToTrueOwner) {
            for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
               if (this.drawProvOwners.get(nProvinceID).isTaken > 0) {
                  if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == pointsUsedByCivID) {
                     if (this.drawProvOwners.get(nProvinceID).isTaken == pointsUsedByCivID) {
                        break;
                     }

                     if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft < this.drawProvOwners.get(nProvinceID).iProvinceValue) {
                        return false;
                     }
                  }
               } else if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == pointsUsedByCivID
                  && this.peaceTreatyGD.civsDemandsDefenders.get(i).iVictoryPointsLeft < this.drawProvOwners.get(nProvinceID).iProvinceValue) {
                  return false;
               }
            }

            for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
               if (this.drawProvOwners.get(nProvinceID).isTaken > 0) {
                  if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == pointsUsedByCivID) {
                     if (this.drawProvOwners.get(nProvinceID).isTaken == pointsUsedByCivID) {
                        break;
                     }

                     if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft < this.drawProvOwners.get(nProvinceID).iProvinceValue) {
                        return false;
                     }
                  }
               } else if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == pointsUsedByCivID
                  && this.peaceTreatyGD.civsDemandsAggressors.get(i).iVictoryPointsLeft < this.drawProvOwners.get(nProvinceID).iProvinceValue) {
                  return false;
               }
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == nCivID) {
               this.peaceTreatyGD.civsDemandsDefenders.get(i).addDemandOnProvince(nProvinceID);
            }

            if (this.drawProvOwners.get(nProvinceID).isTaken > 0) {
               if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == this.drawProvOwners.get(nProvinceID).iCivID) {
                  this.peaceTreatyGD.civsDemandsDefenders.get(i).removeDemandOnProvince(nProvinceID);
               }
            } else if (this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == pointsUsedByCivID) {
               PeaceTreaty_Demands var10000 = this.peaceTreatyGD.civsDemandsDefenders.get(i);
               var10000.iVictoryPointsLeft = var10000.iVictoryPointsLeft - this.drawProvOwners.get(nProvinceID).iProvinceValue;
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
            if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == nCivID) {
               this.peaceTreatyGD.civsDemandsAggressors.get(i).addDemandOnProvince(nProvinceID);
            }

            if (this.drawProvOwners.get(nProvinceID).isTaken > 0) {
               if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == this.drawProvOwners.get(nProvinceID).iCivID) {
                  this.peaceTreatyGD.civsDemandsAggressors.get(i).removeDemandOnProvince(nProvinceID);
               }
            } else if (this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID == pointsUsedByCivID) {
               PeaceTreaty_Demands var10 = this.peaceTreatyGD.civsDemandsAggressors.get(i);
               var10.iVictoryPointsLeft = var10.iVictoryPointsLeft - this.drawProvOwners.get(nProvinceID).iProvinceValue;
            }
         }

         this.drawProvOwners.get(nProvinceID).isTaken = pointsUsedByCivID;
         this.drawProvOwners.get(nProvinceID).iCivID = nCivID;
         if (CFG.menus.getInGame_PeaceTreaty()) {
            CFG.menus.rebuildInGame_PeaceTreaty_Scores();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return true;
   }

   public final void preparePeaceTreatyToSend(int iFromCivID) {
      try {
         for (int i = 0; i < this.peaceTreatyGD.civsDataDefenders.size(); i++) {
            for (int j = 0; j < this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.size(); j++) {
               if (this.drawProvOwners.get(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).isTaken < 0) {
                  this.makeDemand_Province(
                     this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j),
                     this.peaceTreatyGD.civsDataDefenders.get(i).iCivID,
                     this.peaceTreatyGD.civsDataDefenders.get(i).iCivID,
                     true
                  );
               }
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDataAggressors.size(); i++) {
            for (int j = 0; j < this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.size(); j++) {
               if (this.drawProvOwners.get(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).isTaken < 0) {
                  this.makeDemand_Province(
                     this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j),
                     this.peaceTreatyGD.civsDataAggressors.get(i).iCivID,
                     this.peaceTreatyGD.civsDataAggressors.get(i).iCivID,
                     true
                  );
               }
            }
         }

         boolean updateData = false;

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
            if (!CFG.core.getCiv(this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID).getIsPlayer()) {
               for (int j = this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.size() - 1; j >= 0; j--) {
                  int numOfConnections_Own = 0;
                  int numOfConnections_Enemies = 0;

                  for (int k = 0; k < CFG.core.getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).getNeighProvincesSize(); k++) {
                     if (this.drawProvOwners.get(CFG.core.getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).getNeighProvinces(k)).iCivID
                        == this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID) {
                        numOfConnections_Own++;
                     } else if (this.drawProvOwners.get(CFG.core.getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).getNeighProvinces(k)).iCivID
                           < 0
                        || CFG.core
                           .getCivsAtWar(
                              this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID,
                              this.drawProvOwners.get(CFG.core.getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).getNeighProvinces(k)).iCivID
                           )) {
                        numOfConnections_Enemies++;
                     }
                  }

                  if (numOfConnections_Own <= 0
                     && numOfConnections_Enemies > 0
                     && (
                        CFG.core.getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).getNeighProvincesSize() > 2
                           || CFG.core.getProv(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).getNeighSeaProvincesSize() <= 0
                     )) {
                     this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).isTaken = -1;
                     this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j)).iCivID = CFG.core.getProv(i).getCivId() * -1;
                     this.peaceTreatyGD.civsDemandsDefenders.get(i).removeDemandOnProvince(this.peaceTreatyGD.civsDemandsDefenders.get(i).lDemands.get(j));
                     updateData = true;
                  }
               }
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
            if (!CFG.core.getCiv(this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID).getIsPlayer()) {
               for (int j = this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.size() - 1; j >= 0; j--) {
                  int numOfConnections_Own = 0;
                  int numOfConnections_Enemies = 0;

                  for (int k = 0; k < CFG.core.getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).getNeighProvincesSize(); k++) {
                     if (this.drawProvOwners.get(CFG.core.getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).getNeighProvinces(k)).iCivID
                        == this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID) {
                        numOfConnections_Own++;
                     } else if (this.drawProvOwners.get(CFG.core.getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).getNeighProvinces(k)).iCivID
                           < 0
                        || CFG.core
                           .getCivsAtWar(
                              this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID,
                              this.drawProvOwners.get(CFG.core.getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).getNeighProvinces(k)).iCivID
                           )) {
                        numOfConnections_Enemies++;
                     }
                  }

                  if (numOfConnections_Own <= 0
                     && numOfConnections_Enemies > 0
                     && (
                        CFG.core.getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).getNeighProvincesSize() > 2
                           || CFG.core.getProv(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).getNeighSeaProvincesSize() <= 0
                     )) {
                     this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).isTaken = -1;
                     this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j)).iCivID = CFG.core.getProv(i).getCivId() * -1;
                     this.peaceTreatyGD.civsDemandsAggressors.get(i).removeDemandOnProvince(this.peaceTreatyGD.civsDemandsAggressors.get(i).lDemands.get(j));
                     updateData = true;
                  }
               }
            }
         }

         if (updateData) {
            for (int i = 0; i < this.peaceTreatyGD.civsDataDefenders.size(); i++) {
               for (int j = 0; j < this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.size(); j++) {
                  if (this.drawProvOwners.get(this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j)).isTaken < 0) {
                     this.makeDemand_Province(
                        this.peaceTreatyGD.civsDataDefenders.get(i).lProvincesLost.get(j),
                        this.peaceTreatyGD.civsDataDefenders.get(i).iCivID,
                        this.peaceTreatyGD.civsDataDefenders.get(i).iCivID,
                        true
                     );
                  }
               }
            }

            for (int i = 0; i < this.peaceTreatyGD.civsDataAggressors.size(); i++) {
               for (int j = 0; j < this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.size(); j++) {
                  if (this.drawProvOwners.get(this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j)).isTaken < 0) {
                     this.makeDemand_Province(
                        this.peaceTreatyGD.civsDataAggressors.get(i).lProvincesLost.get(j),
                        this.peaceTreatyGD.civsDataAggressors.get(i).iCivID,
                        this.peaceTreatyGD.civsDataAggressors.get(i).iCivID,
                        true
                     );
                  }
               }
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
            for (int j = 0; j < this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.size(); j++) {
               for (int k = this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(j).lProvinces.size() - 1; k >= 0; k--) {
                  if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(j).lProvinces.get(k)).iCivID
                     != this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(j).iCivID) {
                     this.peaceTreatyGD.civsDemandsDefenders.get(i).lReleasableCivs.get(j).lProvinces.remove(k);
                  }
               }
            }

            if (iFromCivID == this.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID) {
               this.peaceTreatyGD.civsDemandsDefenders.get(i).peaceTreatyAccepted = true;
            }
         }

         for (int i = 0; i < this.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
            for (int j = 0; j < this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.size(); j++) {
               for (int k = this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(j).lProvinces.size() - 1; k >= 0; k--) {
                  if (this.drawProvOwners.get(this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(j).lProvinces.get(k)).iCivID
                     != this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(j).iCivID) {
                     this.peaceTreatyGD.civsDemandsAggressors.get(i).lReleasableCivs.get(j).lProvinces.remove(k);
                  }
               }
            }

            if (iFromCivID == this.peaceTreatyGD.civsDemandsAggressors.get(i).iCivID) {
               this.peaceTreatyGD.civsDemandsAggressors.get(i).peaceTreatyAccepted = true;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static int getProposal_Positive(boolean scoreCountDefenders) {
      return 0;
   }

   public static int getProposal_Negative(boolean scoreCountDefenders) {
      return 0;
   }
}
