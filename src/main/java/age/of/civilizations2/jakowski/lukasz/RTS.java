package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;

public class RTS {
   public static final int MAXSPEED = 6;
   public static int SPEED = 1;
   public static boolean PAUSE = true;
   public static boolean PAUSED_BY_NEXT_TURN = false;
   public static int SOURCE = 0;
   public static final int[] TIME_REQUIRED_TO_ACTION = new int[]{1, 6500, 4000, 3000, 2000, 1250, 1};
   public static final int[] TIME_REQUIRED_TO_ACTION_MOVEUNITS = new int[]{1, 1750, 1250, 1000, 1000, 750, 50};
   public static final int[] TIME_REQUIRED_TO_ACTION_REPORT = new int[]{1, 2250, 2000, 1750, 1650, 1500, 50};
   public static final int[] TIME_REQUIRED_TO_ACTION_LOADAI = new int[]{1, 750, 500, 1, 1, 1, 1};
   public static final boolean[] SHOW_REPORT = new boolean[]{true, true, true, true, true, true, false};
   public static long TIME_PAST = 0L;
   public static long TIME_LAST_UPDATE = 0L;

   public static void updateTimePast_AfterAction(float fPerc) {
      TIME_PAST = TIME_PAST - (int)(TIME_REQUIRED_TO_ACTION[SPEED] * fPerc);
      if (TIME_PAST < 0L) {
         TIME_PAST = 0L;
      }
   }

   public static final void updateTime() {
      if (addTime()) {
         TIME_PAST = TIME_PAST + (System.currentTimeMillis() - TIME_LAST_UPDATE);
         TIME_LAST_UPDATE = System.currentTimeMillis();
      } else {
         TIME_LAST_UPDATE = System.currentTimeMillis();
      }

      if (timePasted()) {
         TIME_PAST = 0L;
         if (CFG.gameAction.getActiveTurnStateID() == GameAction.TurnStates.INPUT_ORDERS) {
            CFG.gameAction.takeNextTurn();
         } else if (CFG.gameAction.getActiveTurnStateID() == GameAction.TurnStates.TURN_ACTIONS) {
            CFG.gameAction.takeNextTurn();
         } else if ((
               CFG.gameAction.getActiveTurnStateID() == GameAction.TurnStates.LOAD_AI_RTO
                  || CFG.gameAction.getActiveTurnStateID() == GameAction.TurnStates.LOADING_NEXT_TURN
            )
            && CFG.menus.getInGameProvInfo().getMenuElem(0).getIsClickable()) {
            CFG.gameAction.takeNextTurn();
            resetTime();
         }
      }
   }

   private static final boolean timePasted() {
      return TIME_PAST > getRequiredTime();
   }

   public static final int getRequiredTime() {
      if (CFG.gameAction.getActiveTurnStateID() == GameAction.TurnStates.INPUT_ORDERS) {
         return TIME_REQUIRED_TO_ACTION[SPEED];
      } else if (CFG.gameAction.getActiveTurnStateID() == GameAction.TurnStates.TURN_ACTIONS) {
         return CFG.gameAction.getCurrentMoveunits() != null ? TIME_REQUIRED_TO_ACTION_MOVEUNITS[SPEED] : TIME_REQUIRED_TO_ACTION_REPORT[SPEED];
      } else {
         return CFG.gameAction.getActiveTurnStateID() != GameAction.TurnStates.LOAD_AI_RTO
               && CFG.gameAction.getActiveTurnStateID() != GameAction.TurnStates.LOADING_NEXT_TURN
            ? TIME_REQUIRED_TO_ACTION[SPEED]
            : TIME_REQUIRED_TO_ACTION_LOADAI[SPEED];
      }
   }

   public static final boolean showReport() {
      return SHOW_REPORT[SPEED];
   }

   public static final boolean addTime() {
      if (CFG.gameAction.getActiveTurnStateID() == GameAction.TurnStates.INPUT_ORDERS) {
         if (CFG.menus.getInGameView_Options() || CFG.menus.getInGameView_EndOfGame()) {
            resetTime();
            return false;
         }

         if (runRTS()) {
            return false;
         }
      }

      return true;
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   public static boolean runRTS() {
      return !CFG.SPECTATOR_MODE
         && (
            CFG.mapModesManager.getActiveMapModeID() >= 0
                  && !CFG.mapModesManager.getActiveView().canMoveArmy()
                  && CFG.mapModesManager.getActiveMapModeID() != MapModesManager.VIEW_DISEASES_MODE
               || CFG.chooseProvinceMode
               || CFG.menus.getInGame_ProvinceMoveUnits_Visible()
               || CFG.menus.getInGame_ProvinceRecruit_Visible()
               || CFG.menus.getInGame_ProvinceRegroupArmy_Visible()
               || CFG.menus.getInGame_ProvinceDisband_Visible()
               || CFG.menus.getInGame_ProvincemMore_Visible()
               || CFG.menus.getInGame_ProvinceChooseProvince_Visible()
               || CFG.menus.getVisible_InGame_FlagAction()
               || CFG.menus.getVisible_InGame_Budget()
               || CFG.menus.getVisibleInGame_Event()
         );
   }

   public static final void resetTime() {
      TIME_PAST = 0L;
      TIME_LAST_UPDATE = System.currentTimeMillis();
   }

   public static final float getTimePerc() {
      return Math.min((float)TIME_PAST / getRequiredTime(), 1.0F);
   }

   public static final void reset() {
      PAUSE = true;
      PAUSED_BY_NEXT_TURN = false;
      resetTime();
   }

   public static boolean isEnabled() {
      return CFG.core.getPlayersSize() == 1;
   }

   public static void pauseUnpause() {
      PAUSE = !PAUSE;
      PAUSED_BY_NEXT_TURN = false;
      if (!PAUSE) {
         TIME_LAST_UPDATE = System.currentTimeMillis();
      }

      CFG.toastM.addM(PAUSE ? CFG.lang.get("Paused") : CFG.lang.get("Unpaused"));
   }

   public static void updateSpeed(int nDiff) {
      float tempTimePastPerc = getTimePerc();
      SPEED += nDiff;
      if (SPEED < 1) {
         SPEED = 1;
      } else if (SPEED > 6) {
         SPEED = 6;
      }

      TIME_PAST = (long)(TIME_REQUIRED_TO_ACTION[SPEED] * tempTimePastPerc);
      CFG.toastM.addM(CFG.lang.get("Speed") + ": " + SPEED);
   }
}
