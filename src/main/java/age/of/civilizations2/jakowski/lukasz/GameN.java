package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;

public class GameN {
   public static boolean FUEVG = false;
   public static boolean GLDRCA = false;

   public static void updateLeaderDeath() {
      if (CFG.LEADERS_CAN_DIE) {
         if (CFG.getIsDesktop()) {
            for (int i = (CFG.core.getCivsSize() - 1) % GameValues.gvLeader.LEADER_DEATH_UPDATE_CIVS_X; i < CFG.core.getCivsSize(); i++) {
               updateLeaderDeath(i);
            }
         } else {
            for (int i = (CFG.core.getCivsSize() - 1) % GameValues.gvLeader.LEADER_DEATH_UPDATE_CIVS_X; i < CFG.core.getCivsSize(); i++) {
               updateLeaderDeath2(i);
            }
         }
      }
   }

   public static void updateLeaderDeath(int c) {
      if (CFG.core.getCiv(c).civGD.leaderData != null && hiDc(c, CFG.core.getCiv(c).civGD.leaderData.getYear())) {
         if (CFG.core.getCiv(c).getIsPlayer()) {
            CFG.menus
               .rebuildMenu_InGame_Infobox_AllAction(
                  CFG.lang.get("DeathOfALeader") + ": " + CFG.core.getCiv(c).civGD.leaderData.getName(),
                  CFG.core.getCiv(c).getCivName() + " - " + GameCalendar.getCurrDate(),
                  Images.infoDiplomacy
               );
         }

         CFG.core.getCiv(c).setLeaderN(null);
         if (GameValues.gvLeader.ADD_RANDOM_LEADER_AFTER_DEATH) {
            CFG.core.bLR(c);
         }
      }
   }

   public static void updateLeaderDeath2(int c) {
      if (CFG.core.getCiv(c).civGD.leaderData != null && hiDc(c, CFG.core.getCiv(c).civGD.leaderData.getYear())) {
         if (CFG.core.getCiv(c).getIsPlayer()) {
            CFG.menus
               .rebuildMenu_InGame_Infobox_AllAction(
                  CFG.lang.get("DeathOfALeader") + ": " + CFG.core.getCiv(c).civGD.leaderData.getName(),
                  CFG.core.getCiv(c).getCivName() + " - " + GameCalendar.getCurrDate(),
                  Images.infoDiplomacy
               );
         }

         CFG.core.getCiv(c).setLeaderN(null);
      }
   }

   public static final boolean hiDc(int iCivID, int iBornYear) {
      int chanceID = Math.max(0, Math.min(10, (GameCalendar.currYear - iBornYear - GameValues.gvLeader.LIFE_EXPECTANCY) / 10));
      return GameCalendar.currYear - iBornYear > 100
         ? true
         : CFG.oR.nextInt(10000)
            < GameValues.gvLeader.CHANCE_OF_DEATH[chanceID]
               + (GameValues.gvLeader.CHANCE_OF_DEATH[chanceID + 1] - GameValues.gvLeader.CHANCE_OF_DEATH[chanceID])
                  * ((GameCalendar.currYear - iBornYear) % 10 / 10.0F);
   }
}
