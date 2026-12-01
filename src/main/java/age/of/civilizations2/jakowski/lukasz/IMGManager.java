package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap.Format;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import java.util.List;

public class IMGManager {
   public static List<Image> images = new ArrayList<>();

   public static final int addIMG(String imageName) {
      return addIMG(imageName, TextureFilter.Linear);
   }

   public static final int addIMG(String imageName, TextureFilter nTextureFilter) {
      return addIMG(imageName, Format.RGBA8888, nTextureFilter);
   }

   public static final int addIMG(String imageName, Format nFormat, TextureFilter nTextureFilter) {
      images.add(new Image(new Texture(FileManager.loadFile(imageName), nFormat, true), nTextureFilter));
      return images.size() - 1;
   }

   public static final int addIMG2(String imageName) {
      return addIMG2(imageName, TextureFilter.Linear);
   }

   public static final int addIMG2(String imageName, TextureFilter nTextureFilter) {
      return addIMG2(imageName, Format.RGBA8888, nTextureFilter);
   }

   public static final int addIMG2(String imageName, Format nFormat, TextureFilter nTextureFilter) {
      images.add(new Image(new Texture(Gdx.files.internal(imageName), nFormat, true), nTextureFilter));
      return images.size() - 1;
   }

   public static final int addIMG(String imageName, Format nFormat, TextureFilter nTextureFilter, TextureWrap nTextureWrap) {
      try {
         if (CFG.getIsDesktop()) {
            if (FileManager.IS_MAC) {
               for (int i = 0; i < sUM.sUFS; i++) {
                  if (Gdx.files.external(sUM.sUF.get(i) + imageName).exists()) {
                     images.add(new Image(new Texture(Gdx.files.external(sUM.sUF.get(i) + imageName), nFormat, false), nTextureFilter, nTextureWrap));
                     return images.size() - 1;
                  }
               }
            } else {
               for (int i = 0; i < sUM.sUFS; i++) {
                  if (FileManager.loadFile(sUM.sUF.get(i) + imageName).exists()) {
                     images.add(new Image(new Texture(FileManager.loadFile(sUM.sUF.get(i) + imageName), nFormat, false), nTextureFilter, nTextureWrap));
                     return images.size() - 1;
                  }
               }
            }

            for (int i = 0; i < sUM.sUIIS; i++) {
               if (Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + imageName).exists()) {
                  images.add(
                     new Image(new Texture(Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + imageName), nFormat, false), nTextureFilter, nTextureWrap)
                  );
                  return images.size() - 1;
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      if (FileManager.IS_MAC && Gdx.files.external(imageName).exists()) {
         images.add(new Image(new Texture(Gdx.files.external(imageName), nFormat, false), nTextureFilter, nTextureWrap));
         return images.size() - 1;
      } else {
         images.add(new Image(new Texture(FileManager.loadFile(imageName), nFormat, true), nTextureFilter, nTextureWrap));
         return images.size() - 1;
      }
   }

   public static Image getIMG(int ID) {
      return images.get(ID);
   }

   public static int getImagesSize() {
      return images.size();
   }

   public static List<Image> getImages() {
      return images;
   }

   public static final int buildPix() {
      Pixmap nPix = new Pixmap(1, 1, Format.RGBA8888);
      nPix.drawPixel(0, 0, Color.WHITE.toIntBits());
      images.add(new Image(new Texture(nPix)));
      return images.size() - 1;
   }

   public static final Image buildPix_IMG() {
      Pixmap nPix = new Pixmap(1, 1, Format.RGBA8888);
      nPix.drawPixel(0, 0, Color.WHITE.toIntBits());
      return new Image(new Texture(nPix));
   }

   public static final Image buildPix_IMG_Empty() {
      Pixmap nPix = new Pixmap(1, 1, Format.RGBA8888);
      nPix.drawPixel(0, 0, new Color(1.0F, 1.0F, 1.0F, 0.0F).toIntBits());
      return new Image(new Texture(nPix));
   }

   public static final Image loadImage(String imageName) {
      return loadImage(imageName, Format.RGBA8888, TextureFilter.Linear);
   }

   public static final Image loadImage(String imageName, Format pixmapFormat) {
      return loadImage(imageName, pixmapFormat, TextureFilter.Linear);
   }

   public static final Image loadImage(String imageName, TextureFilter textureFilter) {
      return loadImage(imageName, Format.RGBA8888, textureFilter);
   }

   public static final Image loadImage(String imageName, Format pixmapFormat, TextureFilter textureFilter) {
      return new Image(loadTexture(imageName, pixmapFormat), textureFilter);
   }

   public static final Image loadImage(String imageName, Format nFormat, TextureFilter nTextureFilter, TextureWrap nTextureWrap) {
      return new Image(loadTexture(imageName, nFormat), nTextureFilter, nTextureWrap);
   }

   public static final Texture loadTexture(String sFile) {
      return loadTexture(sFile, Format.RGBA8888);
   }

   public static final Texture loadTexture_RGB888(String sFile) {
      return loadTexture(sFile, Format.RGB888);
   }

   public static final Texture loadTexture(String sFile, Format nFormat) {
      try {
         try {
            if (CFG.getIsDesktop()) {
               if (FileManager.IS_MAC) {
                  for (int i = 0; i < sUM.sUFS; i++) {
                     if (Gdx.files.external(sUM.sUF.get(i) + sFile).exists()) {
                        return new Texture(Gdx.files.external(sUM.sUF.get(i) + sFile), nFormat, false);
                     }
                  }
               } else {
                  for (int i = 0; i < sUM.sUFS; i++) {
                     if (FileManager.loadFile(sUM.sUF.get(i) + sFile).exists()) {
                        return new Texture(FileManager.loadFile(sUM.sUF.get(i) + sFile), nFormat, false);
                     }
                  }
               }

               for (int i = 0; i < sUM.sUIIS; i++) {
                  if (Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + sFile).exists()) {
                     return new Texture(Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + sFile), nFormat, false);
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         return FileManager.IS_MAC && Gdx.files.external(sFile).exists()
            ? new Texture(Gdx.files.external(sFile), nFormat, false)
            : new Texture(FileManager.loadFile(sFile), nFormat, false);
      } catch (GdxRuntimeException ex) {
         CFG.exceptionStack(ex);
         return new Texture("UI/imageNotFound.png");
      }
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }
}
