package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.utils.GdxRuntimeException;

public class RandomGame_Player {
   private String sTag = null;
   private int iCapitalProvinceID;
   private Image flagOfCivilization = null;

   public RandomGame_Player(String sTag, int iCapitalProvinceID) {
      this.sTag = sTag;
      this.iCapitalProvinceID = iCapitalProvinceID;
   }

   public final String getTag() {
      return this.sTag;
   }

   public final void setTag(String sTag) {
      this.sTag = sTag;
      if (sTag == null) {
         this.disposePlayersFlag();
      } else {
         this.loadPlayersFlag();
      }
   }

   public final int getCapitalProvinceID() {
      return this.iCapitalProvinceID;
   }

   public final void setCapitalProvinceID(int iCapitalProvinceID) {
      this.iCapitalProvinceID = iCapitalProvinceID;
   }

   public final void loadPlayersFlag() {
      this.disposePlayersFlag();

      try {
         try {
            this.flagOfCivilization = new Image(new Texture(FileManager.loadFile("game/flags/" + this.sTag + ".png")), TextureFilter.Nearest);
         } catch (GdxRuntimeException e) {
            try {
               this.flagOfCivilization = new Image(
                  new Texture(FileManager.loadFile("game/flags/" + CFG.ideologiesMgr.getRealTag(this.sTag) + ".png")), TextureFilter.Nearest
               );
            } catch (GdxRuntimeException ex) {
               if (CFG.isAndroid()) {
                  try {
                     this.flagOfCivilization = new Image(
                        new Texture(
                           Gdx.files
                              .local(
                                 "game/civilizations_editor/"
                                    + CFG.ideologiesMgr.getRealTag(this.sTag)
                                    + "/"
                                    + CFG.ideologiesMgr.getRealTag(this.sTag)
                                    + "_FL.png"
                              )
                        ),
                        TextureFilter.Nearest
                     );
                  } catch (GdxRuntimeException erq) {
                     this.flagOfCivilization = new Image(
                        new Texture(
                           FileManager.loadFile(
                              "game/civilizations_editor/"
                                 + CFG.ideologiesMgr.getRealTag(this.sTag)
                                 + "/"
                                 + CFG.ideologiesMgr.getRealTag(this.sTag)
                                 + "_FL.png"
                           )
                        ),
                        TextureFilter.Nearest
                     );
                  }
               } else {
                  this.flagOfCivilization = new Image(
                     new Texture(
                        FileManager.loadFile(
                           "game/civilizations_editor/" + CFG.ideologiesMgr.getRealTag(this.sTag) + "/" + CFG.ideologiesMgr.getRealTag(this.sTag) + "_FL.png"
                        )
                     ),
                     TextureFilter.Nearest
                  );
               }
            }
         }
      } catch (GdxRuntimeException ex) {
         this.disposePlayersFlag();
      }
   }

   public final void disposePlayersFlag() {
      if (this.flagOfCivilization != null) {
         this.flagOfCivilization.getTexture().dispose();
         this.flagOfCivilization = null;
      }
   }

   public final Image getFlag() {
      return this.flagOfCivilization == null ? IMGManager.getIMG(Images.randomCivilizationFlag) : this.flagOfCivilization;
   }
}
