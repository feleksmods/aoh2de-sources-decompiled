package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;

public class AI_Build_Option_Fort extends AI_Build_Option {
   @Override
   public float getScore(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.civPers.BUILD_FORT
         * (1.0F - (float)CFG.core.getCiv(nCivID).numOf_Forts / Math.max(CFG.core.getCiv(nCivID).getNumOfProvs() * BuildingsManager.getFort_MaxLevel(), 1));
   }

   @Override
   public AI_Build getData(int nCivID) {
      return new AI_Build_Fort(nCivID, this.getMoney(nCivID));
   }
}
