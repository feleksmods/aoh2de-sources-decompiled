package age.of.civilizations2.jakowski.lukasz.Clouds;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Image;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.util.List;

public class CloudsManager {
   public List<Image> iCL = new ArrayList<>();
   public List<Integer> iCLMD = new ArrayList<>();
   private List<Cloud> lC = new ArrayList<>();
   private int iCS = 0;
   private long lTDOA = 0L;
   private long lTDINA = 0L;
   private float fDA = 1.0F;
   public CloudsManager.CloudsSettings cloudsSettings = new CloudsManager.CloudsSettings();
   public static int updateInViewID = 0;
   public CloudsManager.CloudsInterface cloudsInterface = new CloudsManager.CloudsInterface() {
      @Override
      public void drawCloudsInterface(SpriteBatch oSB) {
      }
   };

   public boolean bLCL() {
      return CFG.getIsDesktop();
   }

   public final void loCI() {
      if (this.bLCL()) {
         for (int i = 0; i < this.cloudsSettings.numOfCloudImages; i++) {
            this.iCL.add(IMGManager.loadImage("game/clouds/" + i + ".png"));
         }

         for (int i = 0; i < this.cloudsSettings.numOfCloudImages; i++) {
            this.iCLMD.add(Math.max(this.iCL.get(i).getWidth(), this.iCL.get(i).getHeight()));
         }

         for (int i = 0; i < 25; i++) {
            this.aCLO();
         }
      }
   }

   public final void readSettings() {
      Json json = new Json();
      FileHandle file = FileManager.loadFile("game/clouds/Config.json");
      this.cloudsSettings = json.fromJson(CloudsManager.CloudsSettings.class, file);
      this.cloudsSettings.moveSpeedY = Math.max(0.1F, this.cloudsSettings.moveSpeedY);
      this.cloudsSettings.randomAlpha = Math.min(1.0F, this.cloudsSettings.randomAlpha);
      if (!this.bLCL()) {
         this.cloudsSettings.numOfCloudImages = 0;
      }
   }

   public final void aCLO() {
      this.aCLO(CFG.oR.nextInt(CFG.map.getMpB().getWidthM()), CFG.oR.nextInt(CFG.map.getMpB().getHeightM()));
   }

   public final void aCLO(int nPosX, int nPosY) {
      if (this.iCS < this.cloudsSettings.maxNumOfCloudsInTheGame && this.cloudsSettings.numOfCloudImages > 0) {
         int tempID = CFG.oR.nextInt(this.iCL.size());
         this.lC
            .add(
               new Cloud(
                  tempID, nPosX, nPosY, (10 + CFG.oR.nextInt(20) + CFG.oR.nextInt(25) + CFG.oR.nextInt(25) + CFG.oR.nextInt(46)) / 100.0F, CFG.oR.nextInt(360)
               )
            );
         this.iCS = this.lC.size();
      }
   }

   public final void uCLO() {
      for (int i = this.lC.size() - 1; i >= 0; i--) {
         if (this.lC.get(i).removeCloud()) {
            this.lC.remove(i);
            this.iCS = this.lC.size();
         }
      }

      this.rSCL();
      Core.updateInView_CordsXY();

      for (int i = 0; i < this.iCS; i++) {
         this.lC.get(i).update();
      }

      updateInViewID = (updateInViewID + 1) % 8;

      for (int i = updateInViewID; i < this.iCS; i += 8) {
         this.lC.get(i).updateIsInView();
      }
   }

   public final void rSCL() {
      if (CFG.oR.nextFloat() < this.cloudsSettings.spawnCloudChance) {
         this.aCLO();
      }
   }

   public final void updateCloudsInterface() {
      if (!CFG.settingsGD.CLOUDS) {
         this.cloudsInterface = new CloudsManager.CloudsInterface() {
            @Override
            public void drawCloudsInterface(SpriteBatch oSB) {
            }
         };
         this.lC.clear();
         this.iCS = 0;
      } else {
         this.cloudsInterface = new CloudsManager.CloudsInterface() {
            @Override
            public void drawCloudsInterface(SpriteBatch oSB) {
               CloudsManager.this.drC(oSB);
            }
         };
      }
   }

   public final void drC(SpriteBatch oSB) {
      if (CFG.map.getMpS().getCurrSc() > this.cloudsSettings.drawCloudsMinScale && CFG.map.getMpS().getCurrSc() < this.cloudsSettings.drawCloudsMaxScale) {
         this.lTDOA = CFG.currentTimeMillis;
         if (this.fDA < 1.0F) {
            this.fDA = Math.max(1.0F * ((float)(CFG.currentTimeMillis - this.lTDINA) / CFG.cloudsAnimation.cloudsSettings.spawnAnimationTime), 0.0F);
            this.fDA = Math.min(this.fDA, 1.0F);
         }

         this.drC(oSB, this.fDA);
      } else {
         this.fDA = Math.max(1.0F - 1.0F * ((float)(CFG.currentTimeMillis - this.lTDOA) / CFG.cloudsAnimation.cloudsSettings.spawnAnimationTime), 0.0F);
         this.lTDINA = CFG.currentTimeMillis - (long)(CFG.cloudsAnimation.cloudsSettings.spawnAnimationTime * this.fDA);
         if (this.fDA > 0.01F) {
            this.drC(oSB, this.fDA);
         }
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drC(SpriteBatch oSB, float modAlpha) {
      this.uCLO();

      for (int i = 0; i < this.iCS; i++) {
         if (this.lC.get(i).isInView) {
            oSB.setColor(new Color(0.0F, 0.0F, 0.0F, this.lC.get(i).fAlpha * modAlpha));
            this.iCL
               .get(this.lC.get(i).iCloudImageID)
               .draw(
                  oSB,
                  (int)this.lC.get(i).iPosX + this.lC.get(i).iPosX_SecondSideOfMap + CFG.map.getMpC().getPX() + this.lC.get(i).iShadowX,
                  (int)this.lC.get(i).iPosY + CFG.map.getMpC().getPY() + this.lC.get(i).iShadowY,
                  this.lC.get(i).fScale * 0.75F,
                  this.lC.get(i).iRotate
               );
         }
      }

      if (CFG.map.getMpS().getCurrSc() < 1.0F) {
         modAlpha *= 1.0F + (1.0F - CFG.map.getMpS().getCurrSc()) / 2.0F;
      }

      for (int i = 0; i < this.iCS; i++) {
         if (this.lC.get(i).isInView) {
            oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.lC.get(i).fAlpha * modAlpha));
            this.iCL
               .get(this.lC.get(i).iCloudImageID)
               .draw(
                  oSB,
                  (int)this.lC.get(i).iPosX + this.lC.get(i).iPosX_SecondSideOfMap + CFG.map.getMpC().getPX(),
                  (int)this.lC.get(i).iPosY + CFG.map.getMpC().getPY(),
                  this.lC.get(i).fScale,
                  this.lC.get(i).iRotate
               );
         }
      }

      oSB.setColor(Color.WHITE);
   }

   public interface CloudsInterface {
      void drawCloudsInterface(SpriteBatch var1);
   }

   public static class CloudsSettings {
      public int numOfCloudImages;
      public int maxNumOfCloudsInTheGame;
      public float spawnCloudChance;
      public int spawnAnimationTime;
      public float moveSpeedX;
      public float moveSpeedY;
      public int shadowX;
      public int shadowY;
      public float minAlpha;
      public float randomAlpha;
      public float drawCloudsMinScale;
      public float drawCloudsMaxScale;
   }
}
