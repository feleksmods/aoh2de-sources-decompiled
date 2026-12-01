package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;

public class MapScale {
   public static float MINSCALE = 0.01F;
   private static final float MAXSCALE = 500.0F;
   public static float STANDARD_SCALE = 1.0F;
   private float fCurrScale = 1.0F;
   private float newScale = -1.0F;
   private float startScale = -1.0F;
   private boolean scaleByYAxis = true;
   private int iStartScalePosY;
   private int iStartScalePosY2;
   private int iStartScalePosX;
   private int iStartScalePosX2;
   private int iStartScaleMapPosX = -1;
   private int iStartScaleMapPosY = -1;
   private boolean scaleMode = false;
   private float fMinimapScaleX;
   private float fMinimapScaleY;
   private static final short REQUIRED_TIME_TO_RESET_SCALE = 175;
   private float fScaleBeforeReset = 1.5F;
   private float fDifferenceScale;
   private boolean scaleChangeByTouch = true;
   public int definedScale = 1;
   private int definedScaleBeforeReset = 1;
   public int definedScalesLength = 1;
   public static MapScale.DefinedScales defScales = new MapScale.DefinedScales();
   protected static int animation_TIME_TO_END = 100;
   protected long animation_TIME_STARTED = 0L;
   protected float animation_StartingScale = 1.0F;
   private float changeCurrentScaleByX;
   public static int SCALE_ANIMATION_TIME = 125;
   private long iScaleAnimationTime = 0L;
   private float fStartScaling_Scale = 1.0F;
   private float fScaleAnimation_PercX = 1.0F;
   private float fScaleAnimation_PercY = 1.0F;

   public final void initDefinedScales() {
      try {
         Json json = new Json();
         FileHandle file = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "DefinedScales.json");
         defScales = json.fromJson(MapScale.DefinedScales.class, file);
         this.definedScale = defScales.definedScale_Default;
         this.definedScaleBeforeReset = defScales.definedScale_Default;
         this.definedScalesLength = defScales.definedScale_Default;
         int i = 0;

         for (int iSize = defScales.definedScales.length; i < iSize; i++) {
            if (defScales.definedScales[i] < MINSCALE) {
               defScales.definedScales[i] = MINSCALE;
            }
         }

         if (defScales.definedScales[defScales.definedScales.length - 1] > MINSCALE) {
            defScales.definedScales[defScales.definedScales.length - 1] = MINSCALE;
         }

         this.definedScalesLength = defScales.definedScales.length;
      } catch (Exception ex) {
         try {
            this.definedScale = defScales.definedScale_Default;
            this.definedScaleBeforeReset = defScales.definedScale_Default;
            this.definedScalesLength = defScales.definedScale_Default;
         } catch (Exception var5) {
         }
      }
   }

   private float getDefinedScale() {
      try {
         return defScales.definedScales[this.definedScale];
      } catch (IndexOutOfBoundsException ex) {
         return 1.0F;
      }
   }

   public final void startScaleTheMap2(int nX, int nX2, int nY, int nY2) {
      this.scaleMode = true;
      this.iStartScalePosX = nX;
      this.iStartScalePosX2 = nX2;
      this.iStartScalePosY = nY;
      this.iStartScalePosY2 = nY2;
   }

   public final void scaleTheMap2(int nX, int nX2, int nY, int nY2) {
      if (this.iStartScalePosX != nX || this.iStartScalePosY != nY) {
         float fScaleDifference = 0.0F;
         if (this.iStartScalePosX != nX) {
            fScaleDifference += (this.iStartScalePosX - nX) / 150.0F / CFG.GUI_SCALE;
         } else if (this.iStartScalePosY != nY) {
            fScaleDifference += (this.iStartScalePosY - nY) / 150.0F / CFG.GUI_SCALE;
         }

         this.setNewScale_ByTouch2(fScaleDifference, nX2, nY2);
      } else if (this.iStartScalePosX2 != nX2 || this.iStartScalePosY2 != nY2) {
         float fScaleDifference = 0.0F;
         if (this.iStartScalePosX2 != nX2) {
            this.iStartScalePosX2 = (int)(this.iStartScalePosX2 + (this.iStartScalePosX2 - nX) / 150.0F / CFG.GUI_SCALE);
         } else if (this.iStartScalePosY2 != nY) {
            fScaleDifference += (this.iStartScalePosY2 - nY) / 150.0F / CFG.GUI_SCALE;
         }

         this.setNewScale_ByTouch2(fScaleDifference, nX2, nY2);
      }

      this.iStartScalePosX = nX;
      this.iStartScalePosX2 = nX2;
      this.iStartScalePosY = nY;
      this.iStartScalePosY2 = nY2;
      CFG.map.getTouchMgr().setUpdateStartMovePosX(true);
      CFG.map.getTouchMgr().setUpdateStartMovePosY(true);
      this.resetScaleAnimation();
   }

   public final void setNewScale_ByTouch2(float nDifference, int nXCenter, int nYCenter) {
      if (nDifference != 0.0F) {
         this.newScale = this.fCurrScale + nDifference;
         if (this.newScale > 500.0F) {
            this.newScale = 500.0F;
         } else if (this.newScale < MINSCALE) {
            this.newScale = MINSCALE;
         }

         this.scaleChangeByTouch = true;
         if (this.newScale > 0.0F) {
            if (this.fCurrScale != this.newScale) {
               this.fCurrScale = this.newScale;
               this.newScale = 0.0F;
            }

            CFG.map.getMpC().checkPositionOfMapY();
            CFG.map.getMpC().checkPositionOfMapX();
            CFG.map.getMpC().updateSecondSideOfMap();
         }
      }
   }

   public final void startScaleTheMap(int nX, int nX2, int nY, int nY2) {
      this.scaleMode = true;
      if (Math.max(nX, nX2) - Math.min(nX, nX2) > Math.max(nY, nY2) - Math.min(nY, nY2)) {
         this.scaleByYAxis = false;
         this.iStartScalePosY = nX;
         this.iStartScalePosY2 = nX2;
      } else {
         this.scaleByYAxis = true;
         this.iStartScalePosY = nY;
         this.iStartScalePosY2 = nY2;
      }
   }

   public final void scaleTheMap(int nX, int nX2, int nY, int nY2) {
      if (this.scaleByYAxis) {
         this.scaleTheMap(nY, nY2, Math.abs((nX + nX2) / 2.0F), Math.abs((nY + nY2) / 2.0F));
      } else {
         this.scaleTheMap(nX, nX2, Math.abs((nX + nX2) / 2.0F), Math.abs((nY + nY2) / 2.0F));
      }
   }

   private final void scaleTheMap(int nY, int nY2, float fCenterX, float fCenterY) {
      if (this.startScale < 0.0F) {
         this.iStartScaleMapPosX = CFG.map.getMpC().getPX();
         this.iStartScaleMapPosY = CFG.map.getMpC().getPY();
         this.startScale = this.fCurrScale;
      }

      if (this.iStartScalePosY != nY) {
         this.setNewCurrentScaleByTouch(
            this.fCurrScale + (nY < nY2 ? this.iStartScalePosY - nY : nY - this.iStartScalePosY) / 150.0F / CFG.GUI_SCALE, fCenterX, fCenterY
         );
         this.iStartScalePosY = nY;
         CFG.map.getTouchMgr().setUpdateStartMovePosX(true);
         CFG.map.getTouchMgr().setUpdateStartMovePosY(true);
         this.resetScaleAnimation();
      }

      if (this.iStartScalePosY2 != nY2) {
         this.setNewCurrentScaleByTouch(
            this.fCurrScale + (nY > nY2 ? this.iStartScalePosY2 - nY2 : nY2 - this.iStartScalePosY2) / 150.0F / CFG.GUI_SCALE, fCenterX, fCenterY
         );
         this.iStartScalePosY2 = nY2;
         CFG.map.getTouchMgr().setUpdateStartMovePosX(true);
         CFG.map.getTouchMgr().setUpdateStartMovePosY(true);
         this.resetScaleAnimation();
      }
   }

   protected final void resetScaleOfMap(long nActionDownTime) {
      if (nActionDownTime > 0L
         && this.changeCurrentScaleByX == 0.0F
         && CFG.currentTimeMillis < CFG.map.getTouchMgr().getActionDownTime() + 175L
         && !CFG.map.getMpC().getDisableMovingMap()) {
         this.resetScaleAnimation();
         this.scaleChangeByTouch = true;
         this.animation_StartingScale = this.fCurrScale;
         if (this.fCurrScale != STANDARD_SCALE) {
            this.fScaleBeforeReset = this.fCurrScale;
            this.changeCurrentScaleByX = STANDARD_SCALE - this.fCurrScale;
            this.definedScale = this.definedScaleBeforeReset;
         } else {
            this.changeCurrentScaleByX = this.fScaleBeforeReset - this.fCurrScale;
            this.fScaleBeforeReset = STANDARD_SCALE;
            this.definedScaleBeforeReset = this.definedScale;
            this.definedScale = defScales.definedScale_Default;
         }

         this.animation_TIME_STARTED = CFG.currentTimeMillis;
         this.updateAnimationScale_CenterToXY(Touch.getMousePosX(), Touch.getMousePosY());
         animation_TIME_TO_END = 100;
         CFG.map.getTouchMgr().setUpdateStartMovePosX(true);
         CFG.map.getTouchMgr().setUpdateStartMovePosY(true);
         CFG.map.getMpSl().resetScrollInfo();
      }

      CFG.map.getTouchMgr().setActionDownTime(nActionDownTime);
   }

   public final void resetStartScalePosition() {
      this.iStartScalePosY = this.iStartScalePosY2 = -1;
   }

   public final void resetScaleInfo() {
      this.resetStartScalePosition();
      this.scaleMode = false;
      this.startScale = -1.0F;
   }

   public final void setNewCurrentScaleByTouch(float nCurrentScale, float fCenterX, float fCenterY) {
      if (nCurrentScale > 500.0F) {
         this.newScale = 500.0F;
      } else if (nCurrentScale < MINSCALE) {
         this.newScale = MINSCALE;
      } else {
         this.newScale = nCurrentScale;
      }

      this.scaleChangeByTouch = true;
      if (this.newScale > 0.0F) {
         if (this.fCurrScale != this.newScale) {
            this.fScaleAnimation_PercX = fCenterX / CFG.GAMEWIDTH;
            this.fScaleAnimation_PercY = fCenterY / CFG.GAMEHEIGHT;
            if (this.startScale < this.fCurrScale) {
               CFG.map
                  .getMpC()
                  .setNewPosX(this.iStartScaleMapPosX - (int)((CFG.GAMEWIDTH / this.startScale - CFG.GAMEWIDTH / this.newScale) * this.fScaleAnimation_PercX));
               CFG.map
                  .getMpC()
                  .setNewPosY(this.iStartScaleMapPosY - (int)((CFG.GAMEHEIGHT / this.startScale - CFG.GAMEHEIGHT / this.newScale) * this.fScaleAnimation_PercY));
            } else {
               CFG.map.getMpC().setNewPosX(this.iStartScaleMapPosX - (int)((CFG.GAMEWIDTH / this.startScale - CFG.GAMEWIDTH / this.newScale) / 2.0F));
               CFG.map.getMpC().setNewPosY(this.iStartScaleMapPosY - (int)((CFG.GAMEHEIGHT / this.startScale - CFG.GAMEHEIGHT / this.newScale) / 2.0F));
            }

            this.fCurrScale = this.newScale;
            this.newScale = 0.0F;
         }

         CFG.map.getMpC().checkPositionOfMapY();
         CFG.map.getMpC().checkPositionOfMapX();
         CFG.map.getMpC().updateSecondSideOfMap();
      }
   }

   protected final void updateAnimationScale_CenterToXY(int nPosX, int nPosY) {
      this.fScaleAnimation_PercX = (float)nPosX / CFG.GAMEWIDTH;
      this.fScaleAnimation_PercY = (float)nPosY / CFG.GAMEHEIGHT;
   }

   public final void scrollScale(int changeScaleByX) {
      this.definedScale += changeScaleByX;
      if (this.definedScale < 0) {
         this.definedScale = 0;
      } else if (this.definedScale >= defScales.definedScales.length) {
         this.definedScale = defScales.definedScales.length - 1;

         try {
            if (GameValues.gvMapScroll.USE_MAP_SCALE_SCROLL_FIX_FOR_SMALL_MAPS) {
               for (int i = defScales.definedScales.length - 2; i >= 0; i--) {
                  if (defScales.definedScales[this.definedScale] == defScales.definedScales[i]) {
                     this.definedScale = i;
                  }
               }
            }
         } catch (Exception var5) {
         }
      }

      float newMapScale = this.getDefinedScale();
      if (GameValues.gvMapScroll.USE_MAP_SCALE_SCROLL_FIX_FOR_SMALL_MAPS && newMapScale >= 0.995F && newMapScale <= 1.005F) {
         newMapScale = STANDARD_SCALE;
      }

      try {
         if (newMapScale < MINSCALE) {
            for (int i = defScales.definedScales.length - 1; i >= 0; i--) {
               if (defScales.definedScales[i] >= MINSCALE) {
                  this.definedScale = i;
                  break;
               }
            }
         }
      } catch (Exception var4) {
      }

      if (newMapScale != this.fCurrScale && newMapScale >= MINSCALE - 0.05F) {
         this.resetScaleAnimation();
         this.scaleChangeByTouch = false;
         animation_TIME_TO_END = 125;
         this.animation_StartingScale = this.fCurrScale;
         this.changeCurrentScaleByX = newMapScale - this.fCurrScale;
         this.fScaleBeforeReset = newMapScale;
         this.animation_TIME_STARTED = CFG.currentTimeMillis;
         this.updateAnimationScale_CenterToXY(Touch.getMousePosX(), Touch.getMousePosY());
      }
   }

   public final void setNewCurrentScaleByButton2(float newScale) {
      if (this.fDifferenceScale != 0.0F) {
         newScale += this.fDifferenceScale;
      }

      newScale = this.fCurrScale + newScale;
      if (newScale >= 0.995F && newScale <= 1.005F) {
         newScale = 1.0F;
      }

      if (newScale != this.fCurrScale && newScale >= MINSCALE) {
         if (System.currentTimeMillis() - this.iScaleAnimationTime > SCALE_ANIMATION_TIME) {
            this.resetScaleAnimation();
            this.scaleChangeByTouch = false;
            SCALE_ANIMATION_TIME = 50;
            this.fStartScaling_Scale = this.fCurrScale;
            this.fDifferenceScale = newScale - this.fCurrScale;
            this.fScaleBeforeReset = newScale;
            this.iScaleAnimationTime = System.currentTimeMillis();
            this.updateScaleAnimation_PercXY(Touch.getMousePosX(), Touch.getMousePosY());
         }

         CFG.map.getMpSl().resetScrollInfo();
      }
   }

   public final void updateScaleAnimation_PercXY(int nPosX, int nPosY) {
      this.fScaleAnimation_PercX = (float)nPosX / CFG.GAMEWIDTH;
      this.fScaleAnimation_PercY = (float)nPosY / CFG.GAMEHEIGHT;
   }

   public final void update() {
      if (this.changeCurrentScaleByX != 0.0F) {
         this.updateScale();
      }
   }

   private final void updateScale() {
      float oldCurrentScale = this.fCurrScale;
      this.setCurrScale(
         this.animation_StartingScale
            + this.changeCurrentScaleByX * (float)Math.min(CFG.currentTimeMillis - this.animation_TIME_STARTED, animation_TIME_TO_END) / animation_TIME_TO_END
      );
      if (CFG.currentTimeMillis - this.animation_TIME_STARTED > animation_TIME_TO_END) {
         if (this.fScaleBeforeReset != STANDARD_SCALE && this.scaleChangeByTouch || this.fCurrScale > 0.9925F && this.fCurrScale < 1.0075F) {
            this.setCurrScale(STANDARD_SCALE);
         }

         this.resetScaleAnimation();
      }

      CFG.map
         .getMpC()
         .setNewPosX((int)(CFG.map.getMpC().getPX() - (CFG.GAMEWIDTH / oldCurrentScale - CFG.GAMEWIDTH / this.fCurrScale) * this.fScaleAnimation_PercX));
      CFG.map
         .getMpC()
         .setNewPosY((int)(CFG.map.getMpC().getPY() - (CFG.GAMEHEIGHT / oldCurrentScale - CFG.GAMEHEIGHT / this.fCurrScale) * this.fScaleAnimation_PercY));
   }

   private final void resetScaleAnimation() {
      this.fDifferenceScale = 0.0F;
      this.iScaleAnimationTime = 0L;
      this.changeCurrentScaleByX = 0.0F;
      this.animation_TIME_STARTED = 0L;
   }

   public final void setCurrScale(float currentScale) {
      if (500.0F < currentScale) {
         currentScale = 500.0F;
      } else if (MINSCALE > currentScale) {
         currentScale = MINSCALE;
      }

      this.fCurrScale = currentScale;
      CFG.core.setuPRV(true);
   }

   public final float getCurrSc() {
      return this.fCurrScale;
   }

   public final float getMinimapScaleX() {
      return this.fMinimapScaleX;
   }

   public final float getMinimapScaled_ScaleX() {
      return CFG.map.getMpB().iMinimapScaled_Width / (CFG.map.getMpB().getMinimapWidth() - 2.0F);
   }

   public final float getMinimapScaled_ScaleY() {
      return CFG.map.getMpB().iMinimapScaled_Height / (CFG.map.getMpB().getMinimapHeight() - 2.0F);
   }

   public final void updateMinimapScaleXY() {
      this.fMinimapScaleX = CFG.map.getMpB().getWidthM() / (CFG.map.getMpB().getMinimapWidth() - 2.0F);
      this.fMinimapScaleY = CFG.map.getMpB().getHeightM() / (CFG.map.getMpB().getMinimapHeight() - 2.0F);
   }

   public final float getMinimapScaleY() {
      return this.fMinimapScaleY;
   }

   public final boolean getScaleMode() {
      return this.scaleMode;
   }

   public final void setScaleMode(boolean scaleMode) {
      this.scaleMode = scaleMode;
   }

   public final int getStartScalePosY() {
      return this.iStartScalePosY;
   }

   public final void setScaleBeforeReset(float fScaleBeforeReset) {
      this.fScaleBeforeReset = fScaleBeforeReset;
   }

   public static class DefinedScales {
      public int definedScale_Default = 15;
      public float[] definedScales = new float[]{
         10.0F,
         9.0F,
         8.0F,
         7.0F,
         6.0F,
         5.0F,
         4.0F,
         3.52F,
         3.0F,
         2.52F,
         2.0F,
         1.76F,
         1.52F,
         1.24F,
         1.0F,
         0.92F,
         0.8F,
         0.68F,
         0.6F,
         0.52F,
         0.44F,
         0.4F,
         0.32F,
         0.24F,
         0.16F,
         0.12F,
         0.092F,
         0.08F,
         0.06F,
         0.06F
      };
   }
}
