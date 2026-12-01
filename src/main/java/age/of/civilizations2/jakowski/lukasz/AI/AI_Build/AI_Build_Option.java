package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AIPlaystyle;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;

public class AI_Build_Option {
   public float getScore(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.civPers.BUILD_FARM
         * (
            1.0F
               - CFG.core.getCiv(nCivID).numOf_Farms
                  / Math.max(CFG.core.getCiv(nCivID).numOf_Farms_ProvincesPossibleToBuild * BuildingsManager.getFarm_MaxLevel(), 1)
         );
   }

   public AI_Build getData(int nCivID) {
      return new AI_Build_Farm(nCivID, this.getMoney(nCivID));
   }

   public long getMoney(int nCivID) {
      return CFG.core.getCiv(nCivID).getGold() < AIPlaystyle.getMoney_MinReserve(nCivID)
         ? 0L
         : CFG.core.getCiv(nCivID).getGold() - AIPlaystyle.getMoney_MinReserve(nCivID);
   }
}
