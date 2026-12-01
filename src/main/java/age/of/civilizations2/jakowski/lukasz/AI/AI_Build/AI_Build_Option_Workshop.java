package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;

public class AI_Build_Option_Workshop extends AI_Build_Option {
   @Override
   public float getScore(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.civPers.BUILD_WORKSHOP
         * (
            1.0F
               - (float)CFG.core.getCiv(nCivID).numOf_Workshops
                  / Math.max(CFG.core.getCiv(nCivID).getNumOfProvs() * BuildingsManager.getWorkshop_MaxLevel(), 1)
         );
   }

   @Override
   public AI_Build getData(int nCivID) {
      return new AI_Build_Workshop(nCivID, this.getMoney(nCivID));
   }
}
