package age.of.civilizations2.jakowski.lukasz.RegroupArmy;

import age.of.civilizations2.jakowski.lukasz.CFG;

public class RegroupArmy_ExpandCheck extends RegroupArmy {
   public RegroupArmy_ExpandCheck(int nCivID, int fromProvinceID, int toProvinceID) {
      super(nCivID, fromProvinceID, toProvinceID);
   }

   @Override
   public boolean continueMovingArmy(int nCivID) {
      return CFG.core.getProv(this.getToProvinceID()).getCivId() != 0 && CFG.core.getProv(this.getToProvinceID()).getCivId() != nCivID
         ? false
         : super.continueMovingArmy(nCivID);
   }
}
