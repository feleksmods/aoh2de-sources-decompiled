package age.of.civilizations2.jakowski.lukasz;

public class Civilization_RegionStyle {
   public void updatePB(int nProvinceID, int withProvinceID) {
      CFG.core.getProv(nProvinceID).getProvBordersLandByLand(withProvinceID).updateDrawProvinceBorder_CivRegion();
   }
}
