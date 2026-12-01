package age.of.civilizations2.jakowski.lukasz.Provinces;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class DiploAnimation {
   public int iProvinceID = 0;
   public int civID = 0;
   public int imageID = 0;
   public int iPosX = 0;
   public int iPosY = 0;
   public long lTime = 0L;
   public int TURN_ID = 0;
   public boolean remove = false;
   public Color colorN = Color.WHITE;

   public DiploAnimation(int civID, int iProvinceID, int imageID) {
      this.iProvinceID = iProvinceID;
      this.civID = civID;
      this.imageID = imageID;
      this.iPosX = CFG.core.getProv(iProvinceID).getCeShX();
      this.iPosY = CFG.core.getProv(iProvinceID).getCeShY();
      this.TURN_ID = GameCalendar.TURNID;
      if (imageID == Images.mapWar) {
         this.colorN = new Color(CFG.COLOR_WAR_DARK.r, CFG.COLOR_WAR_DARK.g, CFG.COLOR_WAR_DARK.b, 0.85F);
      } else {
         this.colorN = new Color(1.0F, 0.9647059F, 0.8666667F, 0.3F);
      }
   }

   public void draw(SpriteBatch oSB) {
      if (GameCalendar.TURNID - this.TURN_ID > 5) {
         this.remove = true;
      } else if (this.iProvinceID >= CFG.core.getProvinSize()) {
         this.remove = true;
      } else if (GameCalendar.TURNID < this.TURN_ID) {
         this.remove = true;
      } else {
         try {
            if (CFG.core.getProv(this.iProvinceID).getDrawProv() && !this.remove) {
               if (this.lTime == 0L) {
                  this.lTime = CFG.currentTimeMillis;
               }

               float fProgress = Math.min(1.0F, (float)(CFG.currentTimeMillis - this.lTime) / GameValues.gvProvinceAnimation.DIPLOMACY_ANIMATION_TIME);
               int currentW = (int)(IMGManager.getIMG(this.imageID).getWidth() * CFG.map.getMpS().getCurrSc());
               int currentH = (int)(IMGManager.getIMG(this.imageID).getHeight() * CFG.map.getMpS().getCurrSc());
               float moveProgress = Math.min(1.0F, fProgress / 0.85F);
               float yOffset = currentH * 0.225F * moveProgress;
               int nPosX = (int)((this.iPosX + CFG.core.getProv(this.iProvinceID).getTranslateProvPosX()) * CFG.map.getMpS().getCurrSc());
               int nPosY = (int)((this.iPosY + CFG.map.getMpC().getPY()) * CFG.map.getMpS().getCurrSc());
               float alpha = 1.0F;
               if (fProgress > 0.85F) {
                  float fadeProgress = (fProgress - 0.85F) / 0.15F;
                  alpha = 1.0F - fadeProgress;
               }

               oSB.setColor(new Color(this.colorN.r, this.colorN.g, this.colorN.b, alpha * this.colorN.a));
               IMGManager.getIMG(Images.gradientXY).draw(oSB, nPosX - currentW, (int)(nPosY - currentH - yOffset), currentW * 2, currentH / 2);
               IMGManager.getIMG(Images.gradientXY).draw(oSB, nPosX - currentW, (int)(nPosY - yOffset - currentH / 2), currentW * 2, currentH / 2, false, true);
               oSB.setColor(1.0F, 1.0F, 1.0F, alpha);
               IMGManager.getIMG(this.imageID).draw(oSB, nPosX - currentW / 2, (int)(nPosY - yOffset - currentH), currentW, currentH);
               oSB.setColor(1.0F, 1.0F, 1.0F, alpha);
               oSB.setShader(Renderer.shaderAlpha);
               CFG.core.getCiv(this.civID).getFlagC().getTexture().bind(1);
               Gdx.gl.glActiveTexture(33984);
               currentW = (int)(IMGManager.getIMG(Images.flagCapitalOver).getWidth() * CFG.map.getMpS().getCurrSc());
               int currentH2 = (int)(IMGManager.getIMG(Images.flagCapitalOver).getHeight() * CFG.map.getMpS().getCurrSc());
               nPosX -= currentW / 2;
               nPosY = nPosY - (int)yOffset - currentH / 2;
               IMGManager.getIMG(Images.flagCapitalMask).draw(oSB, nPosX, nPosY, currentW, currentH2);
               oSB.flush();
               oSB.setShader(AoCGame.shaderDef);
               IMGManager.getIMG(Images.flagCapitalOver).draw(oSB, nPosX, nPosY, currentW, currentH2);
               oSB.setColor(Color.WHITE);
               if (fProgress >= 1.0F) {
                  this.remove = true;
               }

               oSB.setColor(Color.WHITE);
            }
         } catch (Exception ex) {
            this.remove = true;
         }
      }
   }
}
