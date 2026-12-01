package age.of.civilizations2.jakowski.lukasz.RegroupArmy;

import age.of.civilizations2.jakowski.lukasz.CFG;

public class RegroupArmy_AtWar extends RegroupArmy {
   public RegroupArmy_AtWar(int nCivID, int fromProvinceID, int toProvinceID) {
      super(nCivID, fromProvinceID, toProvinceID);
   }

   @Override
   public boolean continueMovingArmy(int nCivID) {
      if (!CFG.core.getCiv(nCivID).isAtWarC()) {
         return false;
      } else {
         return CFG.core.getProv(this.getFromProvinceID()).getBordersWithEnemy() ? false : super.continueMovingArmy(nCivID);
      }
   }
}
