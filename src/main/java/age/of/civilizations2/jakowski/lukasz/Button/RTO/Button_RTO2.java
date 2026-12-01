package age.of.civilizations2.jakowski.lukasz.Button.RTO;

import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_RTO2 extends Button_RTO {
   public Button_RTO2(int nID, int nCivID, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable) {
      super(nID, nCivID, iPosX, iPosY, iWidth, iHeight, isClickable);
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      if (!isActive && !this.getIsHovered()) {
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.05F));
      } else {
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
      }

      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE()
         );
      oSB.setColor(new Color(0.20392157F, 0.23921569F, 0.26666668F, 0.1F));
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.pix255).getHeight() * 2 + iTranslateY,
            this.getWidthE(),
            1
         );
      oSB.setColor(new Color(0.20392157F, 0.23921569F, 0.26666668F, 0.45F));
      IMGManager.getIMG(Images.line32)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.line32).getHeight() * 2 + iTranslateY,
            this.getWidthE(),
            1
         );
      oSB.setColor(Color.WHITE);
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }
}
