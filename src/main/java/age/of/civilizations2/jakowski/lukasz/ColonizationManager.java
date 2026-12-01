package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

public class ColonizationManager {
   public static void autoExpand(int fromProvinceID) {
      if (CFG.oR.nextInt(100) < CFG.COLONIZATION_AUTO_EXPAND_CHANCE) {
         try {
            List<Integer> possibleExpand = new ArrayList<>();

            for (int i = 0; i < CFG.core.getProv(fromProvinceID).getNeighProvincesSize(); i++) {
               if (CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getCivId() == 0
                  && CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getWastelandLvl() < 0
                  && !CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getSeaProv()) {
                  possibleExpand.add(CFG.core.getProv(fromProvinceID).getNeighProvinces(i));
               }
            }

            if (!possibleExpand.isEmpty()) {
               List<Integer> possibleScore = new ArrayList<>();
               int bestID = 0;

               for (int i = 0; i < possibleExpand.size(); i++) {
                  int score = 0;
                  boolean isLastNeutral = true;

                  for (int j = 0; j < CFG.core.getProv(possibleExpand.get(i)).getNeighProvincesSize(); j++) {
                     if (CFG.core.getProv(CFG.core.getProv(possibleExpand.get(i)).getNeighProvinces(j)).getCivId()
                        == CFG.core.getProv(fromProvinceID).getCivId()) {
                        score += 10;
                     } else if (CFG.core.getProv(CFG.core.getProv(possibleExpand.get(i)).getNeighProvinces(j)).getCivId() == 0) {
                        isLastNeutral = false;
                     }
                  }

                  if (isLastNeutral) {
                     score += 500;
                  }

                  possibleScore.add(score);
               }

               for (int i = 1; i < possibleExpand.size(); i++) {
                  if (possibleScore.get(bestID) < possibleScore.get(i)) {
                     bestID = i;
                  }
               }

               GameManager.colonizeProvince(possibleExpand.get(bestID), CFG.core.getProv(fromProvinceID).getCivId(), true);
            }

            possibleExpand.clear();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }
}
