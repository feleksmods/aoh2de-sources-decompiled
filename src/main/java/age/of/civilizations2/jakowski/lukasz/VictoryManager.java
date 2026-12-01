package age.of.civilizations2.jakowski.lukasz;

public class VictoryManager {
   public static int VICTORY_CONTROL_PROVINCES_PERC = 100;
   public static int VICTORY_LIMIT_OF_TURNS = 0;
   public static float VICTORY_TECHNOLOGY = 0.0F;
   public static int domination_NumOfCivsInGame = 1;
   public static int controlProvinces_NumOfProvinces = 1;

   public static float getDefault_VictoryTechnology() {
      return 0.0F;
   }

   public static final void checkVictoryConditions() {
      updateVictoryConditions();
      if (VICTORY_TECHNOLOGY > 0.0F) {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (VICTORY_TECHNOLOGY <= CFG.core.getCiv(i).getTechLevel()) {
               VICTORY_TECHNOLOGY = CFG.core.getCiv(i).getTechLevel() + 0.01F;
               if (CFG.core.getCiv(i).getTechLevel() >= 1.0F) {
                  VICTORY_TECHNOLOGY = 0.0F;
                  break;
               }
            }
         }
      }

      if (VICTORY_CONTROL_PROVINCES_PERC < 100) {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (controlProvinces_GetCivScore(i) >= VICTORY_CONTROL_PROVINCES_PERC) {
               VICTORY_CONTROL_PROVINCES_PERC = (int)Math.ceil(controlProvinces_GetCivScore(i)) + 1;
            }
         }
      }
   }

   public static final void updateVictoryConditions() {
      domination_UpdateNumOfCivs();
      controlProvinces_UpdateNumOfProvinces();
   }

   public static final void domination_UpdateNumOfCivs() {
      domination_NumOfCivsInGame = 0;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            domination_NumOfCivsInGame++;
         }
      }

      domination_NumOfCivsInGame = Math.max(domination_NumOfCivsInGame, 1);
   }

   public static final int domination_CivScore(int nCivID) {
      if (CFG.core.getCiv(nCivID).getNumOfProvs() <= 0) {
         return CFG.core.getCiv(nCivID).getNumOfProvs();
      }

      int out = 1;

      for (int i = CFG.core.getCiv(nCivID).civGD.vassals.size() - 1; i >= 0; i--) {
         if (CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID).getNumOfProvs() > 0) {
            out++;
         }
      }

      return out;
   }

   public static final void controlProvinces_UpdateNumOfProvinces() {
      controlProvinces_NumOfProvinces = 0;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         controlProvinces_NumOfProvinces = controlProvinces_NumOfProvinces + CFG.core.getCiv(i).getNumOfProvs();
      }

      controlProvinces_NumOfProvinces = Math.max(controlProvinces_NumOfProvinces, 1);
   }

   public static final float controlProvinces_GetCivScore(int nCivID) {
      return (float)CFG.core.getCiv(nCivID).getNumOfProvs() / controlProvinces_NumOfProvinces * 100.0F;
   }

   public static int turnsLimit_TurnsLeft() {
      return VICTORY_LIMIT_OF_TURNS - GameCalendar.TURNID;
   }

   public static int technology_BestCiv() {
      int iBest = 0;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0 && (CFG.core.getCiv(iBest).getTechLevel() < CFG.core.getCiv(i).getTechLevel() || iBest == 0)) {
            iBest = i;
         }
      }

      return iBest;
   }
}
