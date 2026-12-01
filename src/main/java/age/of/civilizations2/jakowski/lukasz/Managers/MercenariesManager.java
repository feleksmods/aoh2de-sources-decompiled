package age.of.civilizations2.jakowski.lukasz.Managers;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import java.util.ArrayList;
import java.util.List;

public class MercenariesManager {
   public static List<MercenariesManager.MercenaryArmy> getMercenaryArmies(int civID) {
      List<MercenariesManager.MercenaryArmy> out = new ArrayList<>();
      int goldMax = (int)Math.max(CFG.core.getCiv(civID).getGold(), 1000L);

      for (int i = GameValues.gvArmyRecruit.NUM_OF_MERCENARIES_ARMIES - 1; i >= 0; i--) {
         int fromCivID = CFG.oR.nextInt(CFG.core.getCivsSize() - 1) + 1;

         for (int a = 0;
            a < 15
               && (
                  CFG.core.getCivsAtWar(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), fromCivID)
                     || fromCivID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     || CFG.FOG_OF_WAR == 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(fromCivID)
               );
            a++
         ) {
            fromCivID = CFG.oR.nextInt(CFG.core.getCivsSize() - 1) + 1;
         }

         if (CFG.core.getCivsAtWar(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), fromCivID)
            || fromCivID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
            || CFG.FOG_OF_WAR == 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(fromCivID)) {
            fromCivID = 0;
         }

         int numOfUnits = (int)Math.max(10.0, Math.floor(goldMax / (i + 1.0F) / CFG.getCostOfRecruitArmyMoney_Mercenaries()));
         out.add(new MercenariesManager.MercenaryArmy(fromCivID, numOfUnits, numOfUnits * CFG.getCostOfRecruitArmyMoney_Mercenaries()));
      }

      return out;
   }

   public static class MercenaryArmy {
      public int fromCivID = 0;
      public int numOfUnits = 0;
      public int iCost;

      public MercenaryArmy(int fromCivID, int numOfUnits, int iCost) {
         this.fromCivID = fromCivID;
         this.numOfUnits = numOfUnits;
         this.iCost = iCost;
      }
   }
}
