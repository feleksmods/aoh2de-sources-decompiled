package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import com.badlogic.gdx.graphics.Pixmap.Format;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class FlagEyesManager {
   public static int RAND = 0;
   public static long RAND_TIME = 0L;
   public static List<Image> neutral = new ArrayList<>();
   public static int neutralSize = 0;
   public static List<Image> friendly = new ArrayList<>();
   public static int friendlySize = 0;
   public static List<Image> negative = new ArrayList<>();
   public static int negativeSize = 0;
   public static List<Image> atWar = new ArrayList<>();
   public static int atWarSize = 0;
   public static List<Image> atWarLosing = new ArrayList<>();
   public static int atWarLosingSize = 0;
   public static List<Image> lordOfPlayer = new ArrayList<>();
   public static int lordOfPlayerSize = 0;
   public static List<Image> vassalOfPlayer = new ArrayList<>();
   public static int vassalOfPlayerSize = 0;
   public static List<Image> dead = new ArrayList<>();
   public static int deadSize = 0;

   public static void drawEyesBig(SpriteBatch oSB, int posX, int posY, int civID) {
      if (CFG.settingsGD.ENABLE_EYES) {
         if (CFG.menus.getInGameView()) {
            if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() == civID) {
               if (CFG.core.getCiv(civID).isAtWarC()) {
                  try {
                     int warID = CFG.core.getWarID(civID, CFG.core.getCiv(civID).isAtWarWithCivs.get(0));
                     if (warID >= 0) {
                        if (CFG.core.getWar(warID).getIsAggressor(civID)) {
                           if (CFG.core.getWar(warID).getWarScore() > 20) {
                              drawAtWarLosing(oSB, posX, posY, civID);
                           } else {
                              drawAtWar(oSB, posX, posY, civID);
                           }
                        } else if (CFG.core.getWar(warID).getWarScore() < -20) {
                           drawAtWarLosing(oSB, posX, posY, civID);
                        } else {
                           drawAtWar(oSB, posX, posY, civID);
                        }
                     } else {
                        drawAtWar(oSB, posX, posY, civID);
                     }
                  } catch (Exception ex) {
                     drawAtWar(oSB, posX, posY, civID);
                  }
               } else {
                  drawNeutral(oSB, posX, posY, civID);
               }
            } else if (CFG.core.getCiv(civID).getNumOfProvs() == 0) {
               drawDead(oSB, posX, posY, civID);
            } else if (CFG.core.getCiv(civID).isAtWarC()) {
               try {
                  int warID = CFG.core.getWarID(civID, CFG.core.getCiv(civID).isAtWarWithCivs.get(0));
                  if (warID < 0 || CFG.core.getWar(warID).getWarScore() >= -25) {
                     drawAtWar(oSB, posX, posY, civID);
                  } else if (CFG.core.getWar(warID).getIsAggressor(civID)) {
                     if (CFG.core.getWar(warID).getWarScore() > 20) {
                        drawAtWarLosing(oSB, posX, posY, civID);
                     } else {
                        drawAtWar(oSB, posX, posY, civID);
                     }
                  } else if (CFG.core.getWar(warID).getWarScore() < -20) {
                     drawAtWarLosing(oSB, posX, posY, civID);
                  } else {
                     drawAtWar(oSB, posX, posY, civID);
                  }
               } catch (Exception ex) {
                  drawAtWar(oSB, posX, posY, civID);
               }
            } else if (CFG.core.getCiv(civID).getPuppetOfCiv() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
               drawVassalOfPlayer(oSB, posX, posY, civID);
            } else if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getPuppetOfCiv() == civID) {
               drawLordOfPlayer(oSB, posX, posY, civID);
            } else if (CFG.core.getCiv(civID).getRelationD(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) > GameValues.gvRelations.FRIENDLY_MIN_RELATION) {
               drawFriendly(oSB, posX, posY, civID);
            } else if (CFG.core.getCiv(civID).getRelationD(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) <= -20.0F) {
               drawNegative(oSB, posX, posY, civID);
            } else {
               drawNeutral(oSB, posX, posY, civID);
            }
         } else {
            drawNeutral(oSB, posX, posY, civID);
         }
      }
   }

   public static void drawNeutral(SpriteBatch oSB, int posX, int posY, int civID) {
      neutral.get((civID + RAND) % neutralSize)
         .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagBigMask).getWidth(), IMGManager.getIMG(Images.flagBigMask).getHeight());
   }

   public static void drawFriendly(SpriteBatch oSB, int posX, int posY, int civID) {
      friendly.get((civID + RAND) % friendlySize)
         .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagBigMask).getWidth(), IMGManager.getIMG(Images.flagBigMask).getHeight());
   }

   public static void drawNegative(SpriteBatch oSB, int posX, int posY, int civID) {
      negative.get((civID + RAND) % negativeSize)
         .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagBigMask).getWidth(), IMGManager.getIMG(Images.flagBigMask).getHeight());
   }

   public static void drawAtWar(SpriteBatch oSB, int posX, int posY, int civID) {
      atWar.get((civID + RAND) % atWarSize)
         .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagBigMask).getWidth(), IMGManager.getIMG(Images.flagBigMask).getHeight());
   }

   public static void drawAtWarLosing(SpriteBatch oSB, int posX, int posY, int civID) {
      atWarLosing.get((civID + RAND) % atWarLosingSize)
         .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagBigMask).getWidth(), IMGManager.getIMG(Images.flagBigMask).getHeight());
   }

   public static void drawLordOfPlayer(SpriteBatch oSB, int posX, int posY, int civID) {
      lordOfPlayer.get((civID + RAND) % lordOfPlayerSize)
         .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagBigMask).getWidth(), IMGManager.getIMG(Images.flagBigMask).getHeight());
   }

   public static void drawVassalOfPlayer(SpriteBatch oSB, int posX, int posY, int civID) {
      vassalOfPlayer.get((civID + RAND) % vassalOfPlayerSize)
         .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagBigMask).getWidth(), IMGManager.getIMG(Images.flagBigMask).getHeight());
   }

   public static void drawDead(SpriteBatch oSB, int posX, int posY, int civID) {
      dead.get((civID + RAND) % deadSize)
         .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagBigMask).getWidth(), IMGManager.getIMG(Images.flagBigMask).getHeight());
   }

   public static void updateRand() {
      RAND = CFG.oR.nextInt(5);
   }

   public static void updateRandTimer() {
      if (CFG.settingsGD.ENABLE_EYES && RAND_TIME < System.currentTimeMillis() - 10000L) {
         RAND = CFG.oR.nextInt(5);
         RAND_TIME = System.currentTimeMillis();
      }
   }

   public static void loadImages() {
      try {
         RAND_TIME = System.currentTimeMillis();
         updateRand();

         for (int i = 0; i < 8; i++) {
            neutral.add(IMGManager.loadImage("UI/eyes/neutral" + i + ".png", Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
         }

         for (int i = 0; i < 5; i++) {
            friendly.add(IMGManager.loadImage("UI/eyes/friendly" + i + ".png", Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
         }

         for (int i = 0; i < 4; i++) {
            negative.add(IMGManager.loadImage("UI/eyes/negative" + i + ".png", Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
         }

         for (int i = 0; i < 4; i++) {
            atWar.add(IMGManager.loadImage("UI/eyes/atWar" + i + ".png", Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
         }

         for (int i = 0; i < 4; i++) {
            atWarLosing.add(IMGManager.loadImage("UI/eyes/atWarLosing" + i + ".png", Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
         }

         for (int i = 0; i < 1; i++) {
            lordOfPlayer.add(IMGManager.loadImage("UI/eyes/lordOfPlayer" + i + ".png", Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
         }

         for (int i = 0; i < 2; i++) {
            vassalOfPlayer.add(IMGManager.loadImage("UI/eyes/vassalOfPlayer" + i + ".png", Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
         }

         for (int i = 0; i < 2; i++) {
            dead.add(IMGManager.loadImage("UI/eyes/dead" + i + ".png", Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
         }

         neutralSize = neutral.size();
         friendlySize = friendly.size();
         negativeSize = negative.size();
         atWarSize = atWar.size();
         atWarLosingSize = atWarLosing.size();
         lordOfPlayerSize = lordOfPlayer.size();
         vassalOfPlayerSize = vassalOfPlayer.size();
         deadSize = dead.size();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }
}
