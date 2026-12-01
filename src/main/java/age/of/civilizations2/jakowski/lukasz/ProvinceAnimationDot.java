package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class ProvinceAnimationDot {
   public int iProvinceID;
   public Color dotColor;
   public int posX;
   public int posY;
   public static final float ANIMATION_DURATION = 1250.0F;
   public long animationTime = 0L;
   public float fPerc = 1.0F;

   public ProvinceAnimationDot(int nProvinceID, Color nColor) {
      this.iProvinceID = nProvinceID;
      this.dotColor = nColor;
      this.animationTime = CFG.currentTimeMillis;
      if (CFG.core.getProv(nProvinceID).getCitiesSize() > 0) {
         this.posX = CFG.core.getProv(nProvinceID).getCit(0).getPoX() * CFG.map.getMpB().getMapSc3();
         this.posY = -CFG.core.getProv(nProvinceID).getCit(0).getPosY() * CFG.map.getMpB().getMapSc3();
      } else {
         this.posX = CFG.core.getProv(nProvinceID).getCeX();
         this.posY = -CFG.core.getProv(nProvinceID).getCeY();
      }
   }

   public boolean draw(SpriteBatch oSB, float nScale) {
      boolean out = false;
      this.fPerc = this.fPerc - (float)(CFG.currentTimeMillis - this.animationTime) / 1250.0F;
      this.animationTime = CFG.currentTimeMillis;
      if (this.fPerc <= 0.0F) {
         this.fPerc = 0.0F;
         out = true;
      }

      if (CFG.core.getProv(this.iProvinceID).getDrawProv()) {
         Renderer.shapeDrawer.setColor(new Color(this.dotColor.r, this.dotColor.g, this.dotColor.b, 0.15F * this.fPerc));
         Renderer.shapeDrawer
            .filledCircle(
               (this.posX + CFG.core.getProv(this.iProvinceID).getTranslateProvPosX()) * nScale,
               (this.posY - CFG.map.getMpC().getPY()) * nScale,
               20.0F * nScale * this.fPerc
            );
         Renderer.shapeDrawer.setColor(new Color(this.dotColor.r, this.dotColor.g, this.dotColor.b, 0.45F * this.fPerc));
         Renderer.shapeDrawer
            .filledCircle(
               (this.posX + CFG.core.getProv(this.iProvinceID).getTranslateProvPosX()) * nScale,
               (this.posY - CFG.map.getMpC().getPY()) * nScale,
               14.0F * nScale * this.fPerc
            );
      }

      return out;
   }
}
