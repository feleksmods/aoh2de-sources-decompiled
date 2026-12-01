package age.of.civilizations2.jakowski.lukasz.MapA;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilization;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.Province;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import java.util.ArrayList;
import java.util.List;

public class CitiesManager {
   public static void updateCities() {
      for (int i = 1 + GameCalendar.TURNID % GameValues.gvUpdate.GAME_UPDATE_CITIES_LEVELS_ON_MAP;
         i < CFG.core.getCivsSize();
         i += GameValues.gvUpdate.GAME_UPDATE_CITIES_LEVELS_ON_MAP
      ) {
         updateCities(i);
      }
   }

   public static void updateCitiesAll() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         updateCities(i);
      }
   }

   public static void updateCities(int nCivID) {
      Civilization civ = CFG.core.getCiv(nCivID);
      int tempNumOfCities = (int)Math.ceil(civ.getNumOfProvs() * CFG.settingsGD.PERCENTAGE_OF_CITIES_ON_MAP / 100.0F);
      int tMaxPopulation = 1;
      List<Integer> tempProvinces = new ArrayList<>();

      for (int i = 0; i < civ.getNumOfProvs(); i++) {
         tempProvinces.add(civ.getProvID(i));
         Province provinceI = CFG.core.getProv(civ.getProvID(i));
         provinceI.setDrawCitiesInProv(provinceI.getLvlOfPort() > 0 || provinceI.getLvlOfArmoury() > 0);
         if (!provinceI.isOccupied() && tMaxPopulation < provinceI.getPop().getPops()) {
            tMaxPopulation = provinceI.getPop().getPops();
         }
      }

      for (int i = 0; i < civ.getNumOfProvs(); i++) {
         Province provinceI = CFG.core.getProv(civ.getProvID(i));

         for (int j = 0; j < provinceI.getCitiesSize(); j++) {
            if (provinceI.getCit(j).getCityLevel() != CFG.getEditorCityLevel(0)) {
               provinceI.getCit(j).setCityLevel(getLevelOfCity(tMaxPopulation, provinceI.getPop().getPops(), j));
            }
         }
      }

      for (int j = 0; j < tempNumOfCities; j++) {
         int largestProvinceID = 0;
         int largestPopulation = CFG.core.getProv(tempProvinces.get(largestProvinceID)).getPop().getPops();
         int i = 1;

         for (int iSize = tempProvinces.size(); i < iSize; i++) {
            if (largestPopulation < CFG.core.getProv(tempProvinces.get(i)).getPop().getPops()) {
               largestProvinceID = i;
               largestPopulation = CFG.core.getProv(tempProvinces.get(i)).getPop().getPops();
            }
         }

         CFG.core.getProv(tempProvinces.get(largestProvinceID)).setDrawCitiesInProv(true);
         tempProvinces.remove(largestProvinceID);
      }

      if (civ.getCapitalProvID() >= 0) {
         CFG.core.getProv(civ.getCapitalProvID()).setDrawCitiesInProv(true);
      }

      tempProvinces.clear();
   }

   public static int getLevelOfCity(int nMaxPopulation, int nPopulation, int nCityID) {
      float nScore = (float)nPopulation / nMaxPopulation;
      int out = 4;
      byte var5;
      if (nScore >= 0.765F) {
         var5 = 1;
      } else if (nScore >= 0.575F) {
         var5 = 2;
      } else if (nScore >= 0.325F) {
         var5 = 3;
      } else {
         var5 = 4;
      }

      return CFG.getEditorCityLevel(var5);
   }

   public static void buildLevelsOfCities() {
      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         for (int j = 0; j < CFG.core.getProv(i).getCitiesSize(); j++) {
            CFG.core.getProv(i).getCit(j).setCityLevel(CFG.getEditorCityLevel(4));
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         buildLevelsOfCities(i);
      }
   }

   public static void buildLevelsOfCities(int nCivID) {
      int tMaxPop = 0;

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         if (tMaxPop < CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getPop().getPops()) {
            tMaxPop = CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getPop().getPops();
         }
      }

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCitiesSize(); j++) {
            CFG.core
               .getProv(CFG.core.getCiv(nCivID).getProvID(i))
               .getCit(j)
               .setCityLevel(CFG.getCityLevel_Population(tMaxPop, CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getPop().getPops(), j));
         }
      }

      try {
         if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0 && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCitiesSize() > 0) {
            CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCit(0).setCityLevel(CFG.getEditorCityLevel(0));
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }
}
