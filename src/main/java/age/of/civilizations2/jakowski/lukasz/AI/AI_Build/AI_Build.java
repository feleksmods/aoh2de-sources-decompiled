package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AIPlaystyle;
import java.util.ArrayList;
import java.util.List;

public class AI_Build {
   public List<List<Integer>> lProvincesToBuild = new ArrayList<>();
   public int iProvincesToBuild_NumOfElements = 0;
   public int iMaxDangerLevel = 0;

   public AI_Build(int nCivID, long nMoney) {
   }

   public boolean build(int nCivID, int iteration, boolean out) {
      return false;
   }

   public int getNumOfAlreadyBuilt(int nCivID) {
      return 0;
   }

   public long getMoney(int nCivID) {
      return CFG.core.getCiv(nCivID).getGold() < AIPlaystyle.getMoney_MinReserve(nCivID)
         ? 0L
         : CFG.core.getCiv(nCivID).getGold() - AIPlaystyle.getMoney_MinReserve(nCivID);
   }
}
