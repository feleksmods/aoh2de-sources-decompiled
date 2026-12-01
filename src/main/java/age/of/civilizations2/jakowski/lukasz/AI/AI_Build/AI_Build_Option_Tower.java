package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;

public class AI_Build_Option_Tower extends AI_Build_Option {
   @Override
   public float getScore(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.civPers.BUILD_TOWER
         * (1.0F - (float)CFG.core.getCiv(nCivID).numOf_Towers / Math.max(CFG.core.getCiv(nCivID).getNumOfProvs() * BuildingsManager.getTower_MaxLevel(), 1));
   }

   @Override
   public AI_Build getData(int nCivID) {
      return new AI_Build_Tower(nCivID, this.getMoney(nCivID));
   }
}
