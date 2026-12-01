package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;

public class AI_Build_Option_Invest_Development2 extends AI_Build_Option {
   @Override
   public float getScore(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.civPers.BUILD_INVEST_DEVELOPMENT
         * (1.0F - (float)(CFG.core.getCiv(nCivID).getInvestsSize_Development() * 2) / CFG.core.getCiv(nCivID).getNumOfProvs())
         * (0.65F + 0.45F * (1.0F - CFG.core.getCiv(nCivID).fAverageDevelopment / CFG.core.getCiv(nCivID).getTechLevel()));
   }

   @Override
   public AI_Build getData(int nCivID) {
      return new AI_Build_Invest_Development2(nCivID, this.getMoney(nCivID));
   }
}
