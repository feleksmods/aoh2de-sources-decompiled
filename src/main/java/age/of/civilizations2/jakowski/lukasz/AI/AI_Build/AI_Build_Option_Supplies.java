package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;

public class AI_Build_Option_Supplies extends AI_Build_Option {
   @Override
   public float getScore(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.civPers.BUILD_SUPPLYLINE
         * (
            1.0F
               - (float)CFG.core.getCiv(nCivID).numOf_SuppliesCamp
                  / Math.max(CFG.core.getCiv(nCivID).getNumOfProvs() * BuildingsManager.getSupply_MaxLevel(), 1)
         );
   }

   @Override
   public AI_Build getData(int nCivID) {
      return new AI_Build_Supplies(nCivID, this.getMoney(nCivID));
   }
}
