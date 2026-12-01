package age.of.civilizations2.jakowski.lukasz.MenuE_HoverP;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class ME_Hover_2Type_Religion_Big implements ME_Hover_2Type {
   private int religionID;
   private int offsetLeft = 0;
   private int offsetRight = 0;

   public ME_Hover_2Type_Religion_Big(int religionID) {
      this.religionID = religionID;
      this.offsetLeft = 0;
      this.offsetRight = CFG.PADD;
   }

   public ME_Hover_2Type_Religion_Big(int religionID, int offsetLeft) {
      this.religionID = religionID;
      this.offsetLeft = offsetLeft;
      this.offsetRight = CFG.PADD;
   }

   public ME_Hover_2Type_Religion_Big(int religionID, int offsetLeft, int offsetRight) {
      this.religionID = religionID;
      this.offsetLeft = offsetLeft;
      this.offsetRight = offsetRight;
   }

   @Override
   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha) {
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
      CFG.religionManager
         .religionImages
         .get(this.religionID)
         .draw(
            oSB,
            nPosX + this.offsetLeft,
            nPosY
               + CFG.PADD
               + IMGManager.getIMG(Images.flagRect2Mask).getHeight() / 2
               - (int)(CFG.religionManager.religionImages.get(this.religionID).getHeight() * this.getImageScale() / 2.0F),
            (int)(CFG.religionManager.religionImages.get(this.religionID).getWidth() * this.getImageScale()),
            (int)(CFG.religionManager.religionImages.get(this.religionID).getHeight() * this.getImageScale())
         );
   }

   @Override
   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
      CFG.religionManager
         .religionImages
         .get(this.religionID)
         .draw(
            oSB,
            nPosX + this.offsetLeft,
            nPosY
               + CFG.PADD
               + IMGManager.getIMG(Images.flagRect2Mask).getHeight() / 2
               - (int)(CFG.religionManager.religionImages.get(this.religionID).getHeight() * this.getImageScale() / 2.0F),
            (int)(CFG.religionManager.religionImages.get(this.religionID).getWidth() * this.getImageScale()),
            (int)(CFG.religionManager.religionImages.get(this.religionID).getHeight() * this.getImageScale())
         );
   }

   @Override
   public int getWidth() {
      return this.offsetRight + this.offsetLeft + (int)(CFG.religionManager.religionImages.get(this.religionID).getWidth() * this.getImageScale());
   }

   @Override
   public int getHeight() {
      return IMGManager.getIMG(Images.flagRect2Mask).getHeight() + CFG.PADD;
   }

   private final float getImageScale() {
      return (float)Math.max(IMGManager.getIMG(Images.flagRect2Mask).getHeight(), CFG.TEXT_HEIGHT_DEFAULT)
         / CFG.religionManager.religionImages.get(this.religionID).getHeight();
   }
}
