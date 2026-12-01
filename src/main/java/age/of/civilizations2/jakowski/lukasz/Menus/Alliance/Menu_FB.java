package age.of.civilizations2.jakowski.lukasz.Menus.Alliance;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_LR_Main;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_LR_Main_Games;
import age.of.civilizations2.jakowski.lukasz.Button.NewGame.Button_InGameBox;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_FB extends Menu {
   public static List<Menu_FB.FBData> fbData = new ArrayList<>();
   public static long startTime;
   public static long lastSpawnTime;
   public static int duration = 15000;
   public static int score = 0;
   public static boolean gameOver = true;
   public String[] fakeTexts = new String[]{"Feature", "Not a bug", "As intended", "Trust me"};
   public String[] bugTexts = new String[]{
      "Bug",
      "Error",
      "Crash",
      "Null",
      "Leak",
      "Glitch",
      "Broken",
      "Fail",
      "Missing",
      "Pls fix",
      "Invalid",
      "Bruh",
      "Freeze",
      "Desync",
      "Lag",
      "Fault",
      "Issue",
      "Oops",
      "Fix me"
   };
   public static int snakeW = 68;
   public static int snakeH = 44;
   public static View goBack = View.eMAINMENU;

   public Menu_FB() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(
         new Button_Classic_LR_Main_Games(CFG.lang.get("StartGame"), -1, 0, CFG.GAMEHEIGHT - CFG.BUTTON_H, CFG.GAMEWIDTH / 2, CFG.BUTTON_H, true) {
            @Override
            public void actionElem(int iID) {
               Menu_FB.fbData.clear();
               Menu_FB.this.startGame();
               CFG.menus.rebuildFB();
            }

            @Override
            public Color getColorE(boolean isActive) {
               return Menu_FB.gameOver ? CFG.COLOR_HOVER_TITLE : super.getColorE(isActive);
            }
         }
      );
      menuElements.add(
         new Button_Classic_LR_Main(CFG.lang.get("Back"), -1, CFG.GAMEWIDTH / 2, CFG.GAMEHEIGHT - CFG.BUTTON_H, CFG.GAMEWIDTH / 2, CFG.BUTTON_H, true) {
            @Override
            public void actionElem(int iID) {
               CFG.menus.setMenuIDWithoutAnim(Menu_FB.goBack);
               Menu_FB.fbData.clear();
            }
         }
      );

      for (int i = 0; i < fbData.size(); i++) {
         if (fbData.get(i).isFeature) {
            menuElements.add(
               new Button_InGameBox(fbData.get(i).text, -1, fbData.get(i).posX, fbData.get(i).posY, fbData.get(i).width, fbData.get(i).height, true) {
                  int id;

                  @Override
                  public void actionElem(int iID) {
                     if (Menu_FB.gameOver) {
                        CFG.toastM.addM("No more time. You fixed " + Menu_FB.score + " bugs.", Menu_FB.score > 0 ? CFG.COLOR_POSITIVE : CFG.COLOR_NEGATIVE_2);
                     } else {
                        CFG.toastM.addM("Feature: " + this.getTextE() + " -2", CFG.COLOR_NEGATIVE_2);
                        Menu_FB.fbData.remove(this.id);
                        Menu_FB.score -= 2;
                        Menu_FB.this.spawnNew();
                        CFG.menus.rebuildFB();
                     }
                  }

                  @Override
                  public Color getColorE(boolean isActive) {
                     return Menu_FB.gameOver ? CFG.COLOR_NEUTRAL : CFG.COLOR_POSITIVE;
                  }

                  @Override
                  public void setCurr(int nCurrent) {
                     this.id = nCurrent;
                     super.setCurr(nCurrent);
                  }
               }
            );
            menuElements.get(menuElements.size() - 1).setCurr(i);
         } else {
            menuElements.add(
               new Button_InGameBox(fbData.get(i).text, -1, fbData.get(i).posX, fbData.get(i).posY, fbData.get(i).width, fbData.get(i).height, true) {
                  int id;

                  @Override
                  public void actionElem(int iID) {
                     if (Menu_FB.gameOver) {
                        CFG.toastM.addM("No more time. You fixed " + Menu_FB.score + " bugs.", Menu_FB.score > 0 ? CFG.COLOR_POSITIVE : CFG.COLOR_NEGATIVE_2);
                     } else {
                        CFG.toastM.addM("Fixed: " + this.getTextE() + " +1", CFG.COLOR_POSITIVE);
                        Menu_FB.fbData.remove(this.id);
                        Menu_FB.score++;
                        Menu_FB.this.spawnNew();
                        CFG.menus.rebuildFB();
                     }
                  }

                  @Override
                  public void setIsHovered(boolean isHovered) {
                     if (!Menu_FB.gameOver && CFG.oR.nextInt(1000) < 124) {
                        Menu_FB.fbData.get(this.id).posX = CFG.oR.nextInt(CFG.GAMEWIDTH - CFG.BUTTON_W);
                        Menu_FB.fbData.get(this.id).posY = CFG.oR.nextInt(CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.BUTTON_H);
                        Menu_FB.fbData.get(this.id).width = CFG.BUTTON_W / 2 + CFG.oR.nextInt(CFG.BUTTON_W / 2);
                        Menu_FB.fbData.get(this.id).height = CFG.BUTTON_H / 2 + CFG.oR.nextInt(CFG.BUTTON_H) / 2;
                        CFG.menus.rebuildFB();
                        CFG.toastM.addM("Bugs run away!", CFG.COLOR_HOVER_TITLE);
                     }

                     super.setIsHovered(isHovered);
                  }

                  @Override
                  public Color getColorE(boolean isActive) {
                     return Menu_FB.gameOver ? CFG.COLOR_NEUTRAL : CFG.COLOR_NEGATIVE_2;
                  }

                  @Override
                  public void setCurr(int nCurrent) {
                     this.id = nCurrent;
                     super.setCurr(nCurrent);
                  }
               }
            );
            menuElements.get(menuElements.size() - 1).setCurr(i);
         }
      }

      this.initMenu(null, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT, menuElements);
   }

   public void spawnNew() {
      boolean feature = CFG.oR.nextInt(1000) < 54;
      Menu_FB.FBData data = new Menu_FB.FBData(
         feature ? this.fakeTexts[CFG.oR.nextInt(this.fakeTexts.length)] : this.bugTexts[CFG.oR.nextInt(this.bugTexts.length)],
         CFG.oR.nextInt(CFG.GAMEWIDTH - CFG.BUTTON_W),
         CFG.oR.nextInt(CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.BUTTON_H),
         CFG.BUTTON_W / 2 + CFG.oR.nextInt(CFG.BUTTON_W / 2),
         CFG.BUTTON_H / 2 + CFG.oR.nextInt(CFG.BUTTON_H) / 2,
         feature
      );
      fbData.add(data);
      if (feature) {
         this.spawnNew();
      }
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (!gameOver) {
         float progress = 1.0F - (float)(System.currentTimeMillis() - startTime) / duration;
         progress = Math.max(0.0F, Math.min(1.0F, progress));
         this.drawTime(
            oSB,
            CFG.GAMEWIDTH / 10,
            CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD - CFG.BUTTON_H / 4,
            CFG.GAMEWIDTH - CFG.GAMEWIDTH / 10 * 2,
            CFG.BUTTON_H / 4,
            progress
         );
      }

      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.085F));
      IMGManager.getIMG(Images.pix255).draw(oSB, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT);
      IMGManager.getIMG(Images.gradientVertical).draw(oSB, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT);
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.025F));

      for (int i = 0; i < 500; i++) {
         IMGManager.getIMG(Images.line32Vertical).draw2(oSB, i * snakeW, 0, 1, CFG.GAMEHEIGHT);
         if (i * snakeW > CFG.GAMEWIDTH) {
            break;
         }
      }

      for (int i = 0; i < 500; i++) {
         IMGManager.getIMG(Images.line32).draw2(oSB, 0, i * snakeH, CFG.GAMEWIDTH, 1);
         if (i * snakeH > CFG.GAMEHEIGHT) {
            break;
         }
      }

      Renderer.drawTextWithShadow(
         oSB,
         CFG.FONT_REGULAR_SMALL,
         "Age of History 2: Definitive Edition",
         CFG.PADD,
         CFG.GAMEHEIGHT - CFG.PADD - CFG.TEXT_HEIGHT_DEFAULT - CFG.BUTTON_H,
         new Color(CFG.COLOR_NEUTRAL.r, CFG.COLOR_NEUTRAL.g, CFG.COLOR_NEUTRAL.b, 0.5F)
      );
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.125F));
      IMGManager.getIMG(Images.gameLogo)
         .draw(
            oSB,
            CFG.GAMEWIDTH - CFG.PADD - IMGManager.getIMG(Images.gameLogo).getWidth(),
            CFG.GAMEHEIGHT - CFG.PADD - CFG.BUTTON_H - IMGManager.getIMG(Images.gameLogo).getHeight()
         );
      oSB.setColor(Color.WHITE);
      float timeLeft = Math.max(0.0F, (float)(duration - (System.currentTimeMillis() - startTime)) / 1000.0F);
      Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD, "Fix the Bugs! Time: " + String.format("%.1f", timeLeft), CFG.PADD * 2, CFG.PADD * 2, CFG.COLOR_NEUTRAL);
      Renderer.drawTextWithShadow(
         oSB, CFG.FONT_BOLD, "Fixed bugs: " + score, CFG.PADD * 2, CFG.PADD * 2 + CFG.PADD + CFG.TEXT_HEIGHT_DEFAULT, CFG.COLOR_NEUTRAL
      );
      Renderer.drawTextWithShadow(
         oSB, CFG.FONT_BOLD, "Score: " + score, CFG.PADD * 2, CFG.PADD * 2 + (CFG.PADD + CFG.TEXT_HEIGHT_DEFAULT) * 2, CFG.COLOR_NEUTRAL
      );
      if (!gameOver) {
         long now = System.currentTimeMillis();
         if (now - startTime > duration) {
            gameOver = true;
            CFG.toastM.addM("No more time. You fixed " + score + " bugs.", score > 0 ? CFG.COLOR_POSITIVE : CFG.COLOR_NEGATIVE_2);
         } else {
            if (now - lastSpawnTime > 400L) {
               this.spawnNew();
               lastSpawnTime = now;
               CFG.menus.rebuildFB();
            }

            if (fbData.size() > 250) {
               fbData.remove(0);
               CFG.menus.rebuildFB();
            }
         }
      }
   }

   public void drawTime(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float nProgress) {
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
      IMGManager.getIMG(Images.gradientXY).draw(oSB, nPosX, nPosY - CFG.PADD, nWidth, CFG.PADD);
      IMGManager.getIMG(Images.gradientXY).draw(oSB, nPosX, nPosY + nHeight, nWidth, CFG.PADD, false, true);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
      Renderer.drawBox2(oSB, Images.statsRectBG, nPosX, nPosY, nWidth, nHeight, 1.0F);
      oSB.setColor(new Color(CFG.COLOR_MOVEMENT.r, CFG.COLOR_MOVEMENT.g, CFG.COLOR_MOVEMENT.b, 0.35F));
      Renderer.drawBox2(oSB, Images.statsRectBG, nPosX + 3, nPosY + 3, (int)((nWidth - 6) * nProgress), nHeight - 6, 1.0F);
      oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.85F));
      Renderer.drawBox2(oSB, Images.statsRectBGBorder, nPosX + 1, nPosY + 1, nWidth - 2, nHeight - 2, 1.0F);
   }

   public void startGame() {
      fbData.clear();
      score = 0;
      gameOver = false;
      startTime = System.currentTimeMillis();
      lastSpawnTime = startTime;
      this.spawnNew();
      this.spawnNew();
      this.spawnNew();
      this.spawnNew();
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void endClipM(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      super.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(Color.WHITE);
   }

   @Override
   public final void onBackPressed() {
      CFG.menus.setMenuIDWithoutAnim(goBack);
      CFG.menus.setBackAnimation(true);
   }

   public class FBData {
      public String text;
      public int posX;
      public int posY;
      public int width;
      public int height;
      public boolean isFeature;

      public FBData(String text, int posX, int posY, int width, int height, boolean isFeature) {
         this.text = text;
         this.posX = posX;
         this.posY = posY;
         this.width = width;
         this.height = height;
         this.isFeature = isFeature;
      }
   }
}
