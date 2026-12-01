package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.PeaceTreaty_Civs;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class War_GameData implements Serializable {
   private static final long serialVersionUID = 0L;
   private List<WarCiv_GameData> lAggressors = new ArrayList<>();
   private List<WarCiv_GameData> lDefenders = new ArrayList<>();
   private int iWarTurnID = 1;
   public int iLastFight_InTurns = 0;
   public int iLastTurn_ConqueredProvince = 0;
   public boolean wasAnyAttack = false;
   public String WAR_TAG;
   public boolean rebelsWar = false;

   public War_GameData(int nAggressor, int nDefender, boolean nRebelsWar) {
      this.addAggressor(nAggressor);
      this.addDefender(nDefender);
      this.rebelsWar = nRebelsWar;
      this.iWarTurnID = GameCalendar.TURNID;
      this.WAR_TAG = CFG.core.getCiv(nAggressor).getCivTag() + CFG.core.getCiv(nDefender).getCivTag() + CFG.extraRandomTag() + this.iWarTurnID;
   }

   public final void addAggressor(int nCivID) {
      try {
         for (int i = 0; i < this.getAggressorsSize(); i++) {
            if (this.lAggressors.get(i).getCivID() == nCivID) {
               return;
            }
         }

         this.lAggressors.add(new WarCiv_GameData(nCivID));

         for (int i = 0; i < this.getDefendersSize(); i++) {
            if (!CFG.core.getCivsAtWar(nCivID, this.getDefenderID(i).getCivID())) {
               CFG.core.setCivRelationOfCivBWar(nCivID, this.getDefenderID(i).getCivID(), GameValues.gvDiplomacy.RELATION_AT_WAR);
               CFG.core.setCivRelationOfCivBWar(this.getDefenderID(i).getCivID(), nCivID, GameValues.gvDiplomacy.RELATION_AT_WAR);
            }
         }

         this.iLastFight_InTurns = 0;
         this.iLastTurn_ConqueredProvince = GameCalendar.TURNID;
         CFG.core.getCiv(nCivID).uFOL = true;
         if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID) {
            CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).uFOL = true;
         }

         for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.iVassalsSize; i++) {
            CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID).uFOL = true;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void removeAggressor(int nCivID) {
      try {
         for (int i = 0; i < this.getAggressorsSize(); i++) {
            if (this.lAggressors.get(i).getCivID() == nCivID) {
               this.lAggressors.remove(i);
               CFG.core.getCiv(nCivID).uFOL = true;
               return;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void addDefender(int nCivID) {
      try {
         for (int i = 0; i < this.getDefendersSize(); i++) {
            if (this.lDefenders.get(i).getCivID() == nCivID) {
               return;
            }
         }

         this.lDefenders.add(new WarCiv_GameData(nCivID));

         for (int i = 0; i < this.getAggressorsSize(); i++) {
            if (!CFG.core.getCivsAtWar(nCivID, this.getAggressorID(i).getCivID())) {
               CFG.core.setCivRelationOfCivBWar(nCivID, this.getAggressorID(i).getCivID(), GameValues.gvDiplomacy.RELATION_AT_WAR);
               CFG.core.setCivRelationOfCivBWar(this.getAggressorID(i).getCivID(), nCivID, GameValues.gvDiplomacy.RELATION_AT_WAR);
            }
         }

         this.iLastFight_InTurns = 0;
         this.iLastTurn_ConqueredProvince = GameCalendar.TURNID;
         CFG.core.getCiv(nCivID).uFOL = true;
         if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID) {
            CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).uFOL = true;
         }

         for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.iVassalsSize; i++) {
            CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID).uFOL = true;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void removeDefender(int nCivID) {
      try {
         for (int i = 0; i < this.getDefendersSize(); i++) {
            if (this.lDefenders.get(i).getCivID() == nCivID) {
               this.lDefenders.remove(i);
               CFG.core.getCiv(nCivID).uFOL = true;
               return;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void updateAfterUnion(int nCivA, int nCivB) {
      try {
         if (this.getIsAggressor(nCivA) && this.getIsAggressor(nCivB)) {
            int nID = this.getAggressorID_ByCivID(nCivA);
            int nID2 = this.getAggressorID_ByCivID(nCivB);
            if (nID >= 0 && nID2 >= 0) {
               this.getAggressorID(nID).addCivilianDeaths(this.getAggressorID(nID2).getCivilianDeaths());
               this.getAggressorID(nID).addCasualties(this.getAggressorID(nID2).getCasualties());
               this.getAggressorID(nID).addEconomicLosses(this.getAggressorID(nID2).getEconomicLosses());
               this.removeAggressor(nCivB);
            }
         } else if (this.getIsDefender(nCivA) && this.getIsDefender(nCivB)) {
            int nID = this.getDefenderID_ByCivID(nCivA);
            int nID2 = this.getDefenderID_ByCivID(nCivB);
            if (nID >= 0 && nID2 >= 0) {
               this.getDefenderID(nID).addCivilianDeaths(this.getDefenderID(nID2).getCivilianDeaths());
               this.getDefenderID(nID).addCasualties(this.getDefenderID(nID2).getCasualties());
               this.getDefenderID(nID).addEconomicLosses(this.getDefenderID(nID2).getEconomicLosses());
               this.removeDefender(nCivB);
            }
         } else if (this.getIsAggressor(nCivB) && !this.getIsDefender(nCivA)) {
            int nID = this.getAggressorID_ByCivID(nCivB);
            if (nID >= 0) {
               this.getAggressorID(nID).setCivID(nCivA);
            }
         } else if (this.getIsDefender(nCivB) && !this.getIsAggressor(nCivA)) {
            int nID = this.getDefenderID_ByCivID(nCivB);
            if (nID >= 0) {
               this.getDefenderID(nID).setCivID(nCivA);
            }
         }

         CFG.core.getCiv(nCivA).uFOL = true;
         CFG.core.getCiv(nCivB).uFOL = true;
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final boolean getIsAggressor(int nCivID) {
      try {
         for (int i = 0; i < this.getAggressorsSize(); i++) {
            if (this.getAggressorID(i).getCivID() == nCivID) {
               return true;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final boolean getIsDefender(int nCivID) {
      try {
         for (int i = 0; i < this.getDefendersSize(); i++) {
            if (this.getDefenderID(i).getCivID() == nCivID) {
               return true;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final int getWarScore() {
      int tempNumOfProvincesInWar_Aggrersors = 0;
      int tempNumOfProvincesInWar_Defenders = 0;
      int tempControledEnemyProvinces_ByAggrersors = 0;
      int tempControledEnemyProvinces_ByDefenders = 0;

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         try {
            for (int j = 0; j < CFG.core.getCiv(this.getAggressorID(i).getCivID()).getNumOfProvs(); j++) {
               if (this.getAggressorID(i).getCivID() == CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                  tempNumOfProvincesInWar_Aggrersors += CFG.core.getProvinceValue(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j));
               } else {
                  for (int k = 0; k < this.getDefendersSize(); k++) {
                     if (this.getDefenderID(k).getCivID()
                        == CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                        tempControledEnemyProvinces_ByAggrersors += CFG.core.getProvinceValue(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j));
                        break;
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < this.getDefendersSize(); i++) {
         try {
            for (int j = 0; j < CFG.core.getCiv(this.getDefenderID(i).getCivID()).getNumOfProvs(); j++) {
               if (this.getDefenderID(i).getCivID() == CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                  tempNumOfProvincesInWar_Defenders += CFG.core.getProvinceValue(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j));
               } else {
                  for (int k = 0; k < this.getAggressorsSize(); k++) {
                     if (this.getAggressorID(k).getCivID()
                        == CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                        tempControledEnemyProvinces_ByDefenders += CFG.core.getProvinceValue(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j));
                        break;
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      int tempAggressorsPerc = 0;
      int tempDefendersPerc = 0;

      try {
         tempAggressorsPerc = (int)(
            (float)tempControledEnemyProvinces_ByAggrersors
               / (tempNumOfProvincesInWar_Defenders + tempControledEnemyProvinces_ByDefenders + tempControledEnemyProvinces_ByAggrersors)
               * 100.0F
         );
      } catch (ArithmeticException ex) {
         tempAggressorsPerc = 0;
      }

      try {
         tempDefendersPerc = (int)(
            (float)tempControledEnemyProvinces_ByDefenders
               / (tempNumOfProvincesInWar_Aggrersors + tempControledEnemyProvinces_ByAggrersors + tempControledEnemyProvinces_ByDefenders)
               * 100.0F
         );
      } catch (ArithmeticException ex) {
         tempDefendersPerc = 0;
      }

      return -tempAggressorsPerc + tempDefendersPerc;
   }

   public final int getWarScore_PeaceTreaty() {
      int tempNumOfProvincesInWar_Aggrersors = 0;
      int tempNumOfProvincesInWar_Defenders = 0;
      int tempControledEnemyProvinces_ByAggrersors = 0;
      int tempControledEnemyProvinces_ByDefenders = 0;

      for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.size(); i++) {
         try {
            for (int j = 0; j < CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).iCivID).getNumOfProvs(); j++) {
               if (CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).iCivID
                  == CFG.core.getProv(CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).iCivID).getProvID(j)).getTrueOwnerOfProv()) {
                  tempNumOfProvincesInWar_Aggrersors += CFG.core
                     .getProvinceValue(CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).iCivID).getProvID(j));
               } else {
                  for (int k = 0; k < CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.size(); k++) {
                     if (CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(k).iCivID
                        == CFG.core
                           .getProv(CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).iCivID).getProvID(j))
                           .getTrueOwnerOfProv()) {
                        tempControledEnemyProvinces_ByAggrersors += CFG.core
                           .getProvinceValue(CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(i).iCivID).getProvID(j));
                        break;
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.size(); i++) {
         try {
            for (int j = 0; j < CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).iCivID).getNumOfProvs(); j++) {
               if (CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).iCivID
                  == CFG.core.getProv(CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).iCivID).getProvID(j)).getTrueOwnerOfProv()) {
                  tempNumOfProvincesInWar_Defenders += CFG.core
                     .getProvinceValue(CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).iCivID).getProvID(j));
               } else {
                  for (int k = 0; k < CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.size(); k++) {
                     if (CFG.peaceTreatyData.peaceTreatyGD.civsDataAggressors.get(k).iCivID
                        == CFG.core
                           .getProv(CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).iCivID).getProvID(j))
                           .getTrueOwnerOfProv()) {
                        tempControledEnemyProvinces_ByDefenders += CFG.core
                           .getProvinceValue(CFG.core.getCiv(CFG.peaceTreatyData.peaceTreatyGD.civsDataDefenders.get(i).iCivID).getProvID(j));
                        break;
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      int tempAggressorsPerc = 0;
      int tempDefendersPerc = 0;

      try {
         tempAggressorsPerc = (int)(
            (float)tempControledEnemyProvinces_ByAggrersors
               / (tempNumOfProvincesInWar_Defenders + tempControledEnemyProvinces_ByDefenders + tempControledEnemyProvinces_ByAggrersors)
               * 100.0F
         );
      } catch (ArithmeticException ex) {
         tempAggressorsPerc = 0;
      }

      try {
         tempDefendersPerc = (int)(
            (float)tempControledEnemyProvinces_ByDefenders
               / (tempNumOfProvincesInWar_Aggrersors + tempControledEnemyProvinces_ByAggrersors + tempControledEnemyProvinces_ByDefenders)
               * 100.0F
         );
      } catch (ArithmeticException ex) {
         tempDefendersPerc = 0;
      }

      return -tempAggressorsPerc + tempDefendersPerc;
   }

   public final int getWarScore_DefendersInProvinceValue() {
      int outScore = 0;

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         try {
            for (int j = 0; j < CFG.core.getCiv(this.getAggressorID(i).getCivID()).getNumOfProvs(); j++) {
               if (this.getAggressorID(i).getCivID() != CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                  for (int k = 0; k < this.getDefendersSize(); k++) {
                     if (this.getDefenderID(k).getCivID()
                        == CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                        outScore += CFG.core.getProvinceValue(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j));
                        break;
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int i = 0; i < this.getDefendersSize(); i++) {
         try {
            for (int j = 0; j < CFG.core.getCiv(this.getDefenderID(i).getCivID()).getNumOfProvs(); j++) {
               if (this.getDefenderID(i).getCivID() != CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                  for (int k = 0; k < this.getAggressorsSize(); k++) {
                     if (this.getAggressorID(k).getCivID()
                        == CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                        outScore -= CFG.core.getProvinceValue(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j));
                        break;
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return outScore;
   }

   public final int getWarScore_DefendersInProvinceValue(int id) {
      int outScore = 0;

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         try {
            for (int j = 0; j < CFG.core.getCiv(this.getAggressorID(i).getCivID()).getNumOfProvs(); j++) {
               if (this.getAggressorID(i).getCivID() != CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()
                  && this.getDefenderID(id).getCivID()
                     == CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                  outScore -= CFG.core.getProvinceValue(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j));
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int j = 0; j < CFG.core.getCiv(this.getDefenderID(id).getCivID()).getNumOfProvs(); j++) {
         try {
            if (this.getDefenderID(id).getCivID() != CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(id).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
               for (int k = 0; k < this.getAggressorsSize(); k++) {
                  if (this.getAggressorID(k).getCivID()
                     == CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(id).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                     outScore += CFG.core.getProvinceValue(CFG.core.getCiv(this.getDefenderID(id).getCivID()).getProvID(j));
                     break;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return outScore;
   }

   public final int getWarScore_DefendersInProvinceValue_OnlyPositive(int id, List<Boolean> addDefender, List<Boolean> addAggressor) {
      int outScore = 0;
      int iMinScore = 0;
      List<War_Points> nPoints = new ArrayList<>();

      try {
         for (int k = 0; k < this.getAggressorsSize(); k++) {
            nPoints.add(new War_Points(this.getAggressorID(k).getCivID()));
         }

         for (int j = 0; j < CFG.core.getCiv(this.getDefenderID(id).getCivID()).getNumOfProvs(); j++) {
            try {
               if (this.getDefenderID(id).getCivID() != CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(id).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                  for (int k = 0; k < this.getAggressorsSize(); k++) {
                     if (addAggressor.get(k)
                        && this.getAggressorID(k).getCivID()
                           == CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(id).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                        int nValue = CFG.core.getProvinceValue(CFG.core.getCiv(this.getDefenderID(id).getCivID()).getProvID(j));
                        if (nValue > iMinScore) {
                           iMinScore = nValue;
                        }

                        nPoints.get(k).addPoints(nValue);
                        break;
                     }
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         int defenderNumOfTrueProvinces = 0;

         for (int i = 0; i < CFG.core.getCiv(this.getDefenderID(id).getCivID()).getNumOfProvs(); i++) {
            if (CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(id).getCivID()).getProvID(i)).getTrueOwnerOfProv() == this.getDefenderID(id).getCivID()) {
               defenderNumOfTrueProvinces++;
            }
         }

         for (int i = nPoints.size() - 1; i >= 0; i--) {
            try {
               if (!(defenderNumOfTrueProvinces >= nPoints.get(i).getNumOfProvincesTotal() * 2.5F)
                  && nPoints.get(i).getNumOfProvincesTotal() > 2
                  && nPoints.get(i).iNumOfLostProvinces > 2) {
                  float fModifer = 1.0F;

                  try {
                     if (nPoints.get(i).getNumOfProvincesTotal() == 3) {
                        fModifer = GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_SMALL_CIV
                           + (1.0F - GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_SMALL_CIV)
                              * (
                                 1.0F
                                    - Math.min(
                                       (float)this.getAggressorID(i).getConqueredProvinces() / Math.max(this.getDefenderID(id).getConqueredProvinces(), 1),
                                       1.0F
                                    )
                              );
                     } else if (defenderNumOfTrueProvinces < nPoints.get(i).getNumOfProvincesTotal()) {
                        fModifer = GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_BIGGER_CIV
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_LOST_PROVINCES_WEIGHT
                              * (nPoints.get(i).iNumOfLostProvinces / nPoints.get(i).getNumOfProvincesTotal())
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_EXTRA_IF_SMALLER_CIV_WON
                              * (1.0F - (float)defenderNumOfTrueProvinces / nPoints.get(i).getNumOfProvincesTotal())
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_CONQUERED_PROVINCES_WEIGHT
                              * (
                                 1.0F
                                    - Math.min(
                                       (float)this.getAggressorID(i).getConqueredProvinces() / Math.max(this.getDefenderID(id).getConqueredProvinces(), 1),
                                       1.0F
                                    )
                              );
                     } else {
                        fModifer = GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_BIGGER_CIV
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_LOST_PROVINCES_WEIGHT
                              * (nPoints.get(i).iNumOfLostProvinces / nPoints.get(i).getNumOfProvincesTotal())
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_CONQUERED_PROVINCES_WEIGHT
                              * (
                                 1.0F
                                    - Math.min(
                                       (float)this.getAggressorID(i).getConqueredProvinces() / Math.max(this.getDefenderID(id).getConqueredProvinces(), 1),
                                       1.0F
                                    )
                              );
                     }
                  } catch (IllegalArgumentException ex) {
                     fModifer = GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_SMALL_CIV;
                     CFG.exceptionStack(ex);
                  }

                  outScore += (int)Math.max(Math.ceil(nPoints.get(i).iPoints * fModifer), nPoints.get(i).iMinScore);
               } else {
                  outScore += nPoints.get(i).iPoints;
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }

      return (int)(Math.max(outScore, iMinScore) * CFG.PEACE_TREATY_VICTORY_POINTS_MODIFIER);
   }

   public final int getWarScore_AggressorsInProvinceValue() {
      int outScore = 0;

      try {
         for (int i = 0; i < this.getAggressorsSize(); i++) {
            try {
               for (int j = 0; j < CFG.core.getCiv(this.getAggressorID(i).getCivID()).getNumOfProvs(); j++) {
                  if (this.getAggressorID(i).getCivID()
                     != CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                     for (int k = 0; k < this.getDefendersSize(); k++) {
                        if (this.getDefenderID(k).getCivID()
                           == CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                           outScore -= CFG.core.getProvinceValue(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j));
                           break;
                        }
                     }
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         for (int i = 0; i < this.getDefendersSize(); i++) {
            try {
               for (int j = 0; j < CFG.core.getCiv(this.getDefenderID(i).getCivID()).getNumOfProvs(); j++) {
                  if (this.getDefenderID(i).getCivID() != CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()
                     )
                   {
                     for (int k = 0; k < this.getAggressorsSize(); k++) {
                        if (this.getAggressorID(k).getCivID()
                           == CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                           outScore += CFG.core.getProvinceValue(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j));
                           break;
                        }
                     }
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }

      return outScore;
   }

   public final int getWarScore_AggressorsInProvinceValue(int id) {
      int outScore = 0;

      try {
         for (int j = 0; j < CFG.core.getCiv(this.getAggressorID(id).getCivID()).getNumOfProvs(); j++) {
            try {
               if (this.getAggressorID(id).getCivID()
                  != CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(id).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                  for (int k = 0; k < this.getDefendersSize(); k++) {
                     if (this.getDefenderID(k).getCivID()
                        == CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(id).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                        outScore += CFG.core.getProvinceValue(CFG.core.getCiv(this.getAggressorID(id).getCivID()).getProvID(j));
                        break;
                     }
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         for (int i = 0; i < this.getDefendersSize(); i++) {
            try {
               for (int j = 0; j < CFG.core.getCiv(this.getDefenderID(i).getCivID()).getNumOfProvs(); j++) {
                  if (this.getDefenderID(i).getCivID() != CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()
                     && this.getAggressorID(id).getCivID()
                        == CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                     outScore -= CFG.core.getProvinceValue(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j));
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }

      return outScore;
   }

   public final int getWarScore_AggressorsInProvinceValue_OnlyPositive(int id, List<Boolean> addDefender, List<Boolean> addAggressor) {
      int outScore = 0;
      int iMinScore = 0;
      List<War_Points> nPoints = new ArrayList<>();

      try {
         for (int k = 0; k < this.getDefendersSize(); k++) {
            try {
               nPoints.add(new War_Points(this.getDefenderID(k).getCivID()));
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         for (int j = 0; j < CFG.core.getCiv(this.getAggressorID(id).getCivID()).getNumOfProvs(); j++) {
            try {
               if (this.getAggressorID(id).getCivID()
                  != CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(id).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                  for (int k = 0; k < this.getDefendersSize(); k++) {
                     if (addDefender.get(k)
                        && this.getDefenderID(k).getCivID()
                           == CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(id).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                        int nValue = CFG.core.getProvinceValue(CFG.core.getCiv(this.getAggressorID(id).getCivID()).getProvID(j));
                        if (nValue > iMinScore) {
                           iMinScore = nValue;
                        }

                        nPoints.get(k).addPoints(nValue);
                        break;
                     }
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         int defenderNumOfTrueProvinces = 0;

         for (int i = 0; i < CFG.core.getCiv(this.getAggressorID(id).getCivID()).getNumOfProvs(); i++) {
            try {
               if (CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(id).getCivID()).getProvID(i)).getTrueOwnerOfProv()
                  == this.getAggressorID(id).getCivID()) {
                  defenderNumOfTrueProvinces++;
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         for (int i = nPoints.size() - 1; i >= 0; i--) {
            try {
               if (!(defenderNumOfTrueProvinces >= nPoints.get(i).getNumOfProvincesTotal() * 2.5F)
                  && nPoints.get(i).getNumOfProvincesTotal() > 2
                  && nPoints.get(i).iNumOfLostProvinces > 2) {
                  float fModifer = 1.0F;

                  try {
                     if (nPoints.get(i).getNumOfProvincesTotal() == 3) {
                        fModifer = GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_SMALL_CIV
                           + (1.0F - GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_SMALL_CIV)
                              * (
                                 1.0F
                                    - Math.min(
                                       (float)this.getDefenderID(i).getConqueredProvinces() / Math.max(this.getAggressorID(id).getConqueredProvinces(), 1),
                                       1.0F
                                    )
                              );
                     } else if (defenderNumOfTrueProvinces < nPoints.get(i).getNumOfProvincesTotal()) {
                        fModifer = GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_BIGGER_CIV
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_LOST_PROVINCES_WEIGHT
                              * (nPoints.get(i).iNumOfLostProvinces / nPoints.get(i).getNumOfProvincesTotal())
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_EXTRA_IF_SMALLER_CIV_WON
                              * (1.0F - (float)defenderNumOfTrueProvinces / nPoints.get(i).getNumOfProvincesTotal())
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_CONQUERED_PROVINCES_WEIGHT
                              * (
                                 1.0F
                                    - Math.min(
                                       (float)this.getDefenderID(i).getConqueredProvinces() / Math.max(this.getAggressorID(id).getConqueredProvinces(), 1),
                                       1.0F
                                    )
                              );
                     } else {
                        fModifer = GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_BIGGER_CIV
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_LOST_PROVINCES_WEIGHT
                              * (nPoints.get(i).iNumOfLostProvinces / nPoints.get(i).getNumOfProvincesTotal())
                           + GameValues.gvWar.WAR_SCORE_MODIFIER_CONQUERED_PROVINCES_WEIGHT
                              * (
                                 1.0F
                                    - Math.min(
                                       (float)this.getDefenderID(i).getConqueredProvinces() / Math.max(this.getAggressorID(id).getConqueredProvinces(), 1),
                                       1.0F
                                    )
                              );
                     }
                  } catch (IllegalArgumentException ex) {
                     fModifer = GameValues.gvWar.WAR_SCORE_MODIFIER_BASE_SMALL_CIV;
                     CFG.exceptionStack(ex);
                  }

                  outScore += (int)Math.max(Math.ceil(nPoints.get(i).iPoints * fModifer), nPoints.get(i).iMinScore);
               } else {
                  outScore += nPoints.get(i).iPoints;
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }

      return (int)(Math.max(outScore, iMinScore) * CFG.PEACE_TREATY_VICTORY_POINTS_MODIFIER);
   }

   public final PeaceTreaty_Civs getDefenders_ProvincesLost(int id, List<Boolean> addDefender, List<Boolean> addAggressor) {
      id = Math.max(0, id);
      PeaceTreaty_Civs outPC = new PeaceTreaty_Civs(this.getDefenderID(id).getCivID());

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         try {
            if (addAggressor.get(i)) {
               for (int j = 0; j < CFG.core.getCiv(this.getAggressorID(i).getCivID()).getNumOfProvs(); j++) {
                  if (this.getAggressorID(i).getCivID()
                        != CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()
                     && this.getDefenderID(id).getCivID()
                        == CFG.core.getProv(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                     outPC.lProvincesLost.add(CFG.core.getCiv(this.getAggressorID(i).getCivID()).getProvID(j));
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return outPC;
   }

   public final PeaceTreaty_Civs getAggressors_ProvincesLost(int id, List<Boolean> addDefender, List<Boolean> addAggressor) {
      id = Math.max(0, id);
      PeaceTreaty_Civs outPC = new PeaceTreaty_Civs(this.getAggressorID(id).getCivID());

      for (int i = 0; i < this.getDefendersSize(); i++) {
         try {
            if (addDefender.get(i)) {
               for (int j = 0; j < CFG.core.getCiv(this.getDefenderID(i).getCivID()).getNumOfProvs(); j++) {
                  if (this.getDefenderID(i).getCivID() != CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()
                     && this.getAggressorID(id).getCivID()
                        == CFG.core.getProv(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j)).getTrueOwnerOfProv()) {
                     outPC.lProvincesLost.add(CFG.core.getCiv(this.getDefenderID(i).getCivID()).getProvID(j));
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return outPC;
   }

   public final int getProvinces_Aggressor_Own(int i) {
      int out = 0;
      Civilization civAgg = CFG.core.getCiv(this.getAggressorID(i).getCivID());

      for (int j = 0; j < civAgg.getNumOfProvs(); j++) {
         try {
            if (this.getAggressorID(i).getCivID() == CFG.core.getProv(civAgg.getProvID(j)).getTrueOwnerOfProv()) {
               out++;
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int k = 0; k < this.getDefendersSize(); k++) {
         try {
            Civilization civDefK = CFG.core.getCiv(this.getDefenderID(k).getCivID());

            for (int j = 0; j < civDefK.getNumOfProvs(); j++) {
               if (this.getAggressorID(i).getCivID() == CFG.core.getProv(civDefK.getProvID(j)).getTrueOwnerOfProv()) {
                  out++;
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return out;
   }

   public final int getProvinces_Aggressor_OwnTotal(int i) {
      int out = 0;
      Civilization civ = CFG.core.getCiv(this.getAggressorID(i).getCivID());

      for (int j = 0; j < civ.getNumOfProvs(); j++) {
         try {
            if (this.getAggressorID(i).getCivID() == CFG.core.getProv(civ.getProvID(j)).getTrueOwnerOfProv()) {
               out++;
            } else {
               for (int k = 0; k < this.getDefendersSize(); k++) {
                  if (this.getDefenderID(k).getCivID() == CFG.core.getProv(civ.getProvID(j)).getTrueOwnerOfProv()) {
                     out++;
                     break;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return out;
   }

   public final int getProvinces_Defender_Own(int i) {
      int out = 0;
      Civilization civDef = CFG.core.getCiv(this.getDefenderID(i).getCivID());

      for (int j = 0; j < civDef.getNumOfProvs(); j++) {
         try {
            if (this.getDefenderID(i).getCivID() == CFG.core.getProv(civDef.getProvID(j)).getTrueOwnerOfProv()) {
               out++;
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int k = 0; k < this.getAggressorsSize(); k++) {
         try {
            Civilization civAggK = CFG.core.getCiv(this.getAggressorID(k).getCivID());

            for (int j = 0; j < civAggK.getNumOfProvs(); j++) {
               if (this.getDefenderID(i).getCivID() == CFG.core.getProv(civAggK.getProvID(j)).getTrueOwnerOfProv()) {
                  out++;
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return out;
   }

   public final int getProvinces_Defender_OwnTotal(int i) {
      int out = 0;
      Civilization civ = CFG.core.getCiv(this.getDefenderID(i).getCivID());

      for (int j = 0; j < civ.getNumOfProvs(); j++) {
         try {
            if (this.getDefenderID(i).getCivID() == CFG.core.getProv(civ.getProvID(j)).getTrueOwnerOfProv()) {
               out++;
            } else {
               for (int k = 0; k < this.getAggressorsSize(); k++) {
                  if (this.getAggressorID(k).getCivID() == CFG.core.getProv(civ.getProvID(j)).getTrueOwnerOfProv()) {
                     out++;
                     break;
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return out;
   }

   public final WarCiv_GameData getAggressorID(int i) {
      return this.lAggressors.get(i);
   }

   public final int getAggressorID_ByCivID(int nCivID) {
      try {
         for (int i = 0; i < this.getAggressorsSize(); i++) {
            if (this.getAggressorID(i).getCivID() == nCivID) {
               return i;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return -1;
   }

   public final boolean getIsInAggressors(int nCivID) {
      try {
         for (int i = 0; i < this.getAggressorsSize(); i++) {
            if (this.getAggressorID(i).getCivID() == nCivID) {
               return true;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final int getAggressorsSize() {
      return this.lAggressors.size();
   }

   public final WarCiv_GameData getDefenderID(int i) {
      return this.lDefenders.get(i);
   }

   public final int getDefenderID_ByCivID(int nCivID) {
      try {
         for (int i = 0; i < this.getDefendersSize(); i++) {
            if (this.getDefenderID(i).getCivID() == nCivID) {
               return i;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return -1;
   }

   public final boolean getIsInDefenders(int nCivID) {
      try {
         for (int i = 0; i < this.getDefendersSize(); i++) {
            if (this.getDefenderID(i).getCivID() == nCivID) {
               return true;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final int getDefendersSize() {
      return this.lDefenders.size();
   }

   public final int getParticipation_DefenderID(int nID) {
      int out = 0;

      for (int i = 0; i < this.getDefendersSize(); i++) {
         out += this.getDefenderID(i).getCasualties();
      }

      return out == 0
         ? 100
         : (int)(
            nID == 0
               ? Math.ceil((float)this.getDefenderID(nID).getCasualties() / out * 100.0F)
               : Math.floor((float)this.getDefenderID(nID).getCasualties() / out * 100.0F)
         );
   }

   public final int getParticipation_AggressorID(int nID) {
      int out = 0;

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         out += this.getAggressorID(i).getCasualties();
      }

      return out == 0
         ? 100
         : (int)(
            nID == 0
               ? Math.ceil((float)this.getAggressorID(nID).getCasualties() / out * 100.0F)
               : Math.floor((float)this.getAggressorID(nID).getCasualties() / out * 100.0F)
         );
   }

   public final void addConqueredProvinces(int iCivID) {
      this.iLastTurn_ConqueredProvince = GameCalendar.TURNID;

      for (int i = 0; i < this.getDefendersSize(); i++) {
         if (this.getDefenderID(i).getCivID() == iCivID) {
            this.getDefenderID(i).addConqueredProvinces();
            return;
         }
      }

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         if (this.getAggressorID(i).getCivID() == iCivID) {
            this.getAggressorID(i).addConqueredProvinces();
            return;
         }
      }
   }

   public final void addCasualties(int iCivID, int iCasualties) {
      this.iLastFight_InTurns = 0;
      this.wasAnyAttack = true;

      for (int i = 0; i < this.getDefendersSize(); i++) {
         if (this.getDefenderID(i).getCivID() == iCivID) {
            this.getDefenderID(i).addCasualties(iCasualties);
            CFG.core.getCiv(iCivID).civGD.ttWC += iCasualties;
            return;
         }
      }

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         if (this.getAggressorID(i).getCivID() == iCivID) {
            this.getAggressorID(i).addCasualties(iCasualties);
            CFG.core.getCiv(iCivID).civGD.ttWC += iCasualties;
            return;
         }
      }
   }

   public final void addCivilianEconomicLosses(int iCivID, int iCivilianDeaths, int iEconomicLosses) {
      this.iLastFight_InTurns = 0;

      for (int i = 0; i < this.getDefendersSize(); i++) {
         if (this.getDefenderID(i).getCivID() == iCivID) {
            this.getDefenderID(i).addCivilianDeaths(iCivilianDeaths);
            this.getDefenderID(i).addEconomicLosses(iEconomicLosses);
            CFG.core.getCiv(iCivID).civGD.ttWC += iCivilianDeaths;
            return;
         }
      }

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         if (this.getAggressorID(i).getCivID() == iCivID) {
            this.getAggressorID(i).addCivilianDeaths(iCivilianDeaths);
            this.getAggressorID(i).addEconomicLosses(iEconomicLosses);
            CFG.core.getCiv(iCivID).civGD.ttWC += iCivilianDeaths;
            return;
         }
      }
   }

   public final int getCasualties_Defenders() {
      int out = 0;

      for (int i = 0; i < this.getDefendersSize(); i++) {
         out += this.getDefenderID(i).getCasualties();
         out += this.getDefenderID(i).getCivilianDeaths();
      }

      return out;
   }

   public final int getCasualties_Aggressors() {
      int out = 0;

      for (int i = 0; i < this.getAggressorsSize(); i++) {
         out += this.getAggressorID(i).getCasualties();
         out += this.getAggressorID(i).getCivilianDeaths();
      }

      return out;
   }

   public final int getWarTurnID() {
      return this.iWarTurnID;
   }

   public final void setWarTurnID(int iWarTurnID) {
      this.iWarTurnID = iWarTurnID;
   }
}
