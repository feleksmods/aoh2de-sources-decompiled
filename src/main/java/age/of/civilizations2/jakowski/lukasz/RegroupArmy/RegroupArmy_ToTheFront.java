package age.of.civilizations2.jakowski.lukasz.RegroupArmy;

import age.of.civilizations2.jakowski.lukasz.CFG;

public class RegroupArmy_ToTheFront extends RegroupArmy {
   public RegroupArmy_ToTheFront(int nCivID, int fromProvinceID, int toProvinceID) {
      super(nCivID, fromProvinceID, toProvinceID);
   }

   @Override
   public boolean continueMovingArmy(int nCivID) {
      return CFG.core.getProv(this.getFromProvinceID()).getBordersWithEnemy() ? false : super.continueMovingArmy(nCivID);
   }
}
