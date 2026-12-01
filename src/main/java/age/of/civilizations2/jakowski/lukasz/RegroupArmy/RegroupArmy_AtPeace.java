package age.of.civilizations2.jakowski.lukasz.RegroupArmy;

import age.of.civilizations2.jakowski.lukasz.CFG;

public class RegroupArmy_AtPeace extends RegroupArmy {
   public RegroupArmy_AtPeace(int nCivID, int fromProvinceID, int toProvinceID) {
      super(nCivID, fromProvinceID, toProvinceID);
   }

   @Override
   public boolean continueMovingArmy(int nCivID) {
      return CFG.core.getCiv(nCivID).isAtWarC() ? false : super.continueMovingArmy(nCivID);
   }
}
