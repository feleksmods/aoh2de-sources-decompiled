package age.of.civilizations2.jakowski.lukasz.Managers;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.Distance;
import java.util.ArrayList;
import java.util.List;

public class RivalsManager {
   public static List<Integer> buildRivals(int civID, int rivalsLimit) {
      List<Integer> rivals = new ArrayList<>();
      List<Float> distance = new ArrayList<>();

      for (int i = CFG.core.getCiv(civID).civsInRange.size() - 1; i >= 0; i--) {
         if (CFG.core.getCiv(CFG.core.getCiv(civID).civsInRange.get(i).iCivID).getNumOfProvs() > 0) {
            rivals.add(CFG.core.getCiv(civID).civsInRange.get(i).iCivID);
            distance.add(CFG.core.getCiv(civID).civsInRange.get(i).fDistance);
         }
      }

      if (rivals.size() <= rivalsLimit) {
         return rivals;
      }

      List<Integer> out = new ArrayList<>();
      int i = 0;

      for (int iSize = distance.size(); i < iSize; i++) {
         float tDistance = Math.abs(CFG.core.getCiv(civID).getRankScore() - CFG.core.getCiv(rivals.get(i)).getRankScore());
         distance.set(
            i,
            tDistance * GameValues.gvAiRivals.RIVALS_SCORE_MIN
               + tDistance
                  * GameValues.gvAiRivals.RIVALS_SCORE_DISTANCE
                  * (distance.get(i) / CFG.gameAges.ages.get(GameCalendar.CURRENT_AGEID).RIVALS_DISTANCE)
         );
      }

      while (out.size() <= rivalsLimit && !rivals.isEmpty()) {
         i = 0;
         int ix = 1;

         for (int iSize = rivals.size(); ix < iSize; ix++) {
            if (distance.get(ix) < distance.get(i)) {
               i = ix;
            }
         }

         out.add(rivals.get(i));
         rivals.remove(i);
         distance.remove(i);
      }

      return out;
   }

   public static boolean buildRivals_IsInDistance(int civID, int rivalID) {
      if (CFG.core.getCiv(rivalID).getNumOfProvs() <= 0) {
         return false;
      }

      try {
         return !(
            Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(civID).getCapitalProvID(), CFG.core.getCiv(rivalID).getCapitalProvID())
               > CFG.gameAges.ages.get(GameCalendar.CURRENT_AGEID).RIVALS_DISTANCE
         );
      } catch (Exception ex) {
         return false;
      }
   }

   public static float buildRivals_IsInDistance_Perc(int civID, int rivalID) {
      if (CFG.core.getCiv(rivalID).getNumOfProvs() <= 0) {
         return -1.0F;
      }

      try {
         float distancePerc = Distance.getManhattanDistance_PercOfMax(CFG.core.getCiv(civID).getCapitalProvID(), CFG.core.getCiv(rivalID).getCapitalProvID());
         return distancePerc > CFG.gameAges.ages.get(GameCalendar.CURRENT_AGEID).RIVALS_DISTANCE ? -1.0F : distancePerc;
      } catch (Exception ex) {
         return -1.0F;
      }
   }

   public static List<Integer> getRivaledBy(int civID) {
      List<Integer> out = new ArrayList<>();

      for (int i = 1; i < civID; i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).isRival(civID)) {
            out.add(i);
         }
      }

      for (int i = civID + 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).isRival(civID)) {
            out.add(i);
         }
      }

      return out;
   }

   public static List<Float> chooseRivals_BuildScore(int civID, List<Integer> rivals) {
      List<Float> out = new ArrayList<>();
      int i = 0;

      for (int iSize = rivals.size(); i < iSize; i++) {
         if (CFG.core.isAlly(civID, rivals.get(i))) {
            out.add(999333.0F + CFG.core.getCiv(civID).getRelationD(rivals.get(i)));
         } else if (CFG.core.getDefensivePact(civID, rivals.get(i)) > 0) {
            out.add(899999.0F + CFG.core.getCiv(civID).getRelationD(rivals.get(i)));
         } else {
            float tScore = Math.abs(CFG.core.getCiv(civID).getRankScore() - CFG.core.getCiv(rivals.get(i)).getRankScore());
            out.add(
               (
                     tScore * GameValues.gvAiRivals.RIVALS_SCORE_MIN
                        + tScore
                           * GameValues.gvAiRivals.RIVALS_SCORE_DISTANCE
                           * (
                              Distance.getDistanceFromAToB_PercOfMax(
                                    CFG.core.getCiv(civID).getCapitalProvID(), CFG.core.getCiv(rivals.get(i)).getCapitalProvID()
                                 )
                                 / CFG.gameAges.ages.get(GameCalendar.CURRENT_AGEID).RIVALS_DISTANCE
                           )
                  )
                  * (
                     Math.max(0.0F, 1.0F - GameValues.gvAiRivals.AI_RIVALS_SCORE_RELATION)
                        + GameValues.gvAiRivals.AI_RIVALS_SCORE_RELATION * calculateScore(CFG.core.getCiv(civID).getRelationD(rivals.get(i)))
                  )
            );
         }
      }

      return out;
   }

   public static float calculateScore(float value) {
      return (-0.5F * value + 50.0F) / 100.0F;
   }
}
