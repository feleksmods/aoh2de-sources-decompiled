package age.of.civilizations2.jakowski.lukasz;

public class CivsInRangeT extends Thread {
   public static int DONE_CIVS = 1;

   @Override
   public void run() {
      try {
         DONE_CIVS = 1;

         for (int i = 1; i < CFG.core.getCivsSize(); DONE_CIVS = i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
               CFG.oAI.getAIStyle(CFG.core.getCiv(i).getAIStyleID()).diplomacyActions_BuildCivsInRange(i);
            }
         }
      } finally {
         DONE_CIVS = CFG.core.getCivsSize();
      }

      CFG.setRenderO(true);
   }
}
