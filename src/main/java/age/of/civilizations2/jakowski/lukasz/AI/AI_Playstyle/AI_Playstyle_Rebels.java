package age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle;

import age.of.civilizations2.jakowski.lukasz.CFG;
import java.util.ArrayList;
import java.util.List;

public class AI_Playstyle_Rebels extends AIPlaystyle {
   public AI_Playstyle_Rebels() {
      this.TAG = "REBELS";
      this.PERSONALITY_MIN_MILITARY_SPENDINGS_DEFAULT = 0.3F;
      this.PERSONALITY_MIN_MILITARY_SPENDINGS_RANDOM = 20;
   }

   @Override
   public void turnOrders(int nCivID) {
      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getArmyID(0)
               < CFG.core.getGameScenars().getScenario_StartingPopulation()
                  * 0.15F
                  * CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getGrowthRate_Pop()
            && CFG.oR.nextInt(100) < 24) {
            CFG.core
               .getProv(CFG.core.getCiv(nCivID).getProvID(i))
               .updateArmy4(
                  CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getArmyID(0)
                     + Math.max(
                        CFG.oR.nextInt(18),
                        (int)(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getArmyID(0) * (0.0125F + CFG.oR.nextInt(78) / 1000.0F))
                     )
               );
         }
      }

      this.tryRegroupArmy(nCivID);
   }

   @Override
   public void buildStartingBuildings(int nCivID) {
   }

   public final void tryRegroupArmy(int nCivID) {
      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getDangerLvl() == 0
            && CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getArmyID(0) > 0) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvincesSize(); j++) {
               if (CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId() == nCivID
                  && CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getDangerLvl() > 0) {
                  CFG.gameAction
                     .moveArmyAction(
                        CFG.core.getCiv(nCivID).getProvID(i),
                        CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j),
                        CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getArmyID(0),
                        nCivID,
                        false,
                        true
                     );
                  break;
               }
            }
         }
      }

      if (CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
         && CFG.oR.nextInt(100) < 65) {
         List<Integer> tempProvincesFrom = new ArrayList<>();
         List<Integer> tempProvincesTo = new ArrayList<>();

         for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvincesSize(); j++) {
               if (CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId() > 0
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getArmyID(0) > 0
                  && CFG.core.getCiv(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId()).getNumOfProvs()
                     > 1
                  && CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId())) {
                  int canBeMoved = 0;

                  for (int k = 0;
                     k < CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getNeighProvincesSize();
                     k++
                  ) {
                     if (CFG.core
                              .getProv(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getNeighProvinces(k))
                              .getCivId()
                           == CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId()
                        && CFG.core
                              .getProv(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getNeighProvinces(k))
                              .getCivId()
                           == CFG.core
                              .getProv(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getNeighProvinces(k))
                              .getTrueOwnerOfProv()) {
                        canBeMoved++;
                        break;
                     }
                  }

                  if (canBeMoved <= 1) {
                     tempProvincesFrom.add(CFG.core.getCiv(nCivID).getProvID(i));
                     tempProvincesTo.add(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j));
                  }
               }
            }
         }

         if (!tempProvincesFrom.isEmpty()) {
            for (int tRandMove = 0;
               !tempProvincesFrom.isEmpty()
                  && CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
                  && tRandMove < 35;
               tRandMove = CFG.oR.nextInt(100)
            ) {
               int tBest = -1;
               float fBestScore = 0.0F;

               for (int i = tempProvincesFrom.size() - 1; i >= 0; i--) {
                  if (!CFG.core.getCiv(nCivID).isMovingUnitsToProvID(tempProvincesTo.get(i))) {
                     if (tBest < 0) {
                        tBest = i;
                        fBestScore = this.attackProvince_Score(nCivID, tempProvincesFrom.get(i), tempProvincesTo.get(i));
                     } else {
                        float tCurrScore = this.attackProvince_Score(nCivID, tempProvincesFrom.get(i), tempProvincesTo.get(i));
                        if (fBestScore < this.attackProvince_Score(nCivID, tempProvincesFrom.get(i), tempProvincesTo.get(i))) {
                           tBest = i;
                           fBestScore = tCurrScore;
                        } else if (fBestScore == tCurrScore && CFG.oR.nextInt(100) < 50) {
                           tBest = i;
                           fBestScore = tCurrScore;
                        }
                     }
                  }
               }

               if (tBest < 0) {
                  return;
               }

               if (CFG.core.getProv(tempProvincesFrom.get(tBest)).getArmyID(0) > 0) {
                  CFG.gameAction
                     .moveArmyAction(
                        tempProvincesFrom.get(tBest),
                        tempProvincesTo.get(tBest),
                        CFG.core.getProv(tempProvincesFrom.get(tBest)).getArmyID(0),
                        nCivID,
                        false,
                        true
                     );
               }

               tempProvincesFrom.remove(tBest);
               tempProvincesTo.remove(tBest);
            }
         }
      }
   }

   public final float attackProvince_Score(int nCivID, int nFromProvinceID, int toProvinceID) {
      int ownProvinces = 0;
      int enemyProvinces = 0;

      for (int i = 0; i < CFG.core.getProv(toProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(toProvinceID).getNeighProvinces(i)).getCivId() == nCivID) {
            ownProvinces++;
         } else if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(CFG.core.getProv(toProvinceID).getNeighProvinces(i)).getCivId())) {
            enemyProvinces++;
         }
      }

      try {
         return (float)ownProvinces / (ownProvinces + enemyProvinces) + 0.075F * CFG.core.getProv(toProvinceID).getRevRisk();
      } catch (ArithmeticException ex) {
         return 0.0F;
      }
   }
}
