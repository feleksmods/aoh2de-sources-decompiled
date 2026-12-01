package age.of.civilizations2.jakowski.lukasz.MapA.Wonders;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Image;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Wonder {
   public String sName = null;
   public int iPosX;
   public int iPosY;
   public int iSinceYear;
   public int iUntilYear;
   public Image nImage;
   public String sWiki;
   public boolean isAvailable = true;

   public Wonder(String sName, String sImage, int nPosX, int nPosY, int iSinceYear, int iUntilYear, String sWiki) {
      this.sName = sName;
      this.iSinceYear = iSinceYear;
      this.iUntilYear = iUntilYear;
      this.iPosX = nPosX;
      this.iPosY = nPosY;
      this.sWiki = sWiki;

      try {
         this.nImage = new Image(
            new Texture(FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "wonders/" + "images/" + sImage)), TextureFilter.Linear
         );
      } catch (Exception ex) {
         this.nImage = new Image(new Texture(FileManager.loadFile("UI/pix")), TextureFilter.Linear);
      }
   }

   public final void draw(SpriteBatch oSB, int nProvinceID, float nScale) {
      this.draw(oSB, nProvinceID, nScale, new Color(1.0F, 1.0F, 1.0F, 0.85F), Images.mount);
   }

   public final void draw(SpriteBatch oSB, int nProvinceID, float nScale, int nImageID) {
      this.draw(oSB, nProvinceID, nScale, new Color(1.0F, 1.0F, 1.0F, 0.85F), nImageID);
   }

   public final void draw(SpriteBatch oSB, int nProvinceID, float nScale, Color nColor) {
      this.draw(oSB, nProvinceID, nScale, nColor, Images.mount);
   }

   public final void draw(SpriteBatch oSB, int nProvinceID, float nScale, Color nColor, int nImageID) {
      this.nImage
         .drawO(
            oSB,
            (int)((this.iPosX * CFG.map.getMpB().getMapSc3() + CFG.core.getProv(nProvinceID).getTranslateProvPosX()) * nScale - this.nImage.getWidth() / 2),
            (int)((this.iPosY * CFG.map.getMpB().getMapSc3() + CFG.map.getMpC().getPY()) * nScale) - this.nImage.getHeight() / 2
         );
   }

   public final void dispose() {
      try {
         this.nImage.dispose();
         this.nImage = null;
      } catch (Exception var2) {
      }
   }
}
