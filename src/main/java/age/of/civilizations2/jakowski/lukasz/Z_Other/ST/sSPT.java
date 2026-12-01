package age.of.civilizations2.jakowski.lukasz.Z_Other.ST;

public class sSPT extends Thread {
   public static String key;

   @Override
   public void run() {
      sUM.createItem(key);
   }
}
