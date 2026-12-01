package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.Menus.Difficulty.Menu_InGame_FlagPainter;
import age.of.civilizations2.jakowski.lukasz.Save.SaveGameManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.ScreenUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FlagManager {
   public List<Flag_Division> lDivisions = null;
   public List<Flag_Overlay> lOverlays = null;
   public static final int FLAG_WIDTH = 68;
   public static final int FLAG_HEIGHT = 44;
   public static final int FLAG_WIDTH_MIN = 27;
   public static final int FLAG_HEIGHT_MIN = 18;
   public static final int FLAG_WIDTH_BIG = 154;
   public static final int FLAG_HEIGHT_BIG = 100;
   public Flag_GameData flagEdit;
   private List<Image> divisionLayers = new ArrayList<>();
   public List<Flag_OverlayImage> lOverlaysImages = new ArrayList<>();
   public List<List<Image>> divisionLayersAll = new ArrayList<>();
   public List<Color> divisionAllColors = new ArrayList<>();
   public List<Flag_OverlayImage> lOverlaysImagesAll = new ArrayList<>();

   public final void drawFlag(SpriteBatch oSB, int nPosX, int nPosY) {
      this.drawDivision(oSB, nPosX, nPosY);

      for (int i = 0; i < this.flagEdit.lOverlays.size(); i++) {
         this.drawOverlay(oSB, nPosX, nPosY, i);
      }
   }

   public final void drawFlag_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY) {
      this.drawDivision_FlagFrameSize(oSB, nPosX, nPosY);

      for (int i = 0; i < this.flagEdit.lOverlays.size(); i++) {
         this.drawOverlay_FlagFrameSize(oSB, nPosX, nPosY, i);
      }
   }

   public final void drawDivision(SpriteBatch oSB, int nPosX, int nPosY) {
      this.beginClip(oSB, nPosX, nPosY);
      oSB.setColor(
         new Color(this.flagEdit.lDivisionColors.get(0).getR(), this.flagEdit.lDivisionColors.get(0).getG(), this.flagEdit.lDivisionColors.get(0).getB(), 1.0F)
      );
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);

      for (int i = 0; i < this.divisionLayers.size(); i++) {
         oSB.setColor(
            new Color(
               this.flagEdit.lDivisionColors.get(i + 1).getR(),
               this.flagEdit.lDivisionColors.get(i + 1).getG(),
               this.flagEdit.lDivisionColors.get(i + 1).getB(),
               1.0F
            )
         );
         this.divisionLayers.get(i).drawO(oSB, nPosX, nPosY - this.divisionLayers.get(i).getHeight(), 154, 100);
      }

      oSB.setColor(Color.WHITE);
      this.endClip(oSB);
   }

   public final void drawDivision_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY) {
      this.beginClip_FlagFrameSize(oSB, nPosX, nPosY);
      oSB.setColor(
         new Color(this.flagEdit.lDivisionColors.get(0).getR(), this.flagEdit.lDivisionColors.get(0).getG(), this.flagEdit.lDivisionColors.get(0).getB(), 1.0F)
      );
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);

      for (int i = 0; i < this.divisionLayers.size(); i++) {
         oSB.setColor(
            new Color(
               this.flagEdit.lDivisionColors.get(i + 1).getR(),
               this.flagEdit.lDivisionColors.get(i + 1).getG(),
               this.flagEdit.lDivisionColors.get(i + 1).getB(),
               1.0F
            )
         );
         this.divisionLayers.get(i).drawO(oSB, nPosX, nPosY - this.divisionLayers.get(i).getHeight(), 154, 100);
      }

      oSB.setColor(Color.WHITE);
      this.endClip(oSB);
   }

   public final void drawDivision_FlagFrameSize2(SpriteBatch oSB, int nPosX, int nPosY, int id) {
      this.beginClip_FlagFrameSize(oSB, nPosX, nPosY);
      oSB.setColor(new Color(this.divisionAllColors.get(0).r, this.divisionAllColors.get(0).g, this.divisionAllColors.get(0).b, 1.0F));
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);

      for (int i = 0; i < this.divisionLayersAll.get(id).size(); i++) {
         oSB.setColor(new Color(this.divisionAllColors.get(i + 1).r, this.divisionAllColors.get(i + 1).g, this.divisionAllColors.get(i + 1).b, 1.0F));
         this.divisionLayersAll.get(id).get(i).drawO(oSB, nPosX, nPosY - this.divisionLayersAll.get(id).get(i).getHeight(), 154, 100);
      }

      oSB.setColor(Color.WHITE);
      this.endClip(oSB);
   }

   public final void drawDivisionBG(SpriteBatch oSB, int nPosX, int nPosY) {
      this.beginClip(oSB, nPosX, nPosY);
      oSB.setColor(
         new Color(this.flagEdit.lDivisionColors.get(0).getR(), this.flagEdit.lDivisionColors.get(0).getG(), this.flagEdit.lDivisionColors.get(0).getB(), 1.0F)
      );
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);
      oSB.setColor(Color.WHITE);
      this.endClip(oSB);
   }

   public final void drawDivision(SpriteBatch oSB, int nPosX, int nPosY, int nID) {
      this.beginClip(oSB, nPosX, nPosY);
      oSB.setColor(
         new Color(this.flagEdit.lDivisionColors.get(0).getR(), this.flagEdit.lDivisionColors.get(0).getG(), this.flagEdit.lDivisionColors.get(0).getB(), 1.0F)
      );
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);
      oSB.setColor(
         new Color(
            this.flagEdit.lDivisionColors.get(nID).getR(), this.flagEdit.lDivisionColors.get(nID).getG(), this.flagEdit.lDivisionColors.get(nID).getB(), 1.0F
         )
      );
      this.divisionLayers.get(nID - 1).drawO(oSB, nPosX, nPosY - this.divisionLayers.get(nID - 1).getHeight(), 154, 100);
      oSB.setColor(Color.WHITE);
      this.endClip(oSB);
   }

   public final void drawDivision_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY, int nID) {
      this.beginClip_FlagFrameSize(oSB, nPosX, nPosY);
      oSB.setColor(
         new Color(this.flagEdit.lDivisionColors.get(0).getR(), this.flagEdit.lDivisionColors.get(0).getG(), this.flagEdit.lDivisionColors.get(0).getB(), 1.0F)
      );
      IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX, nPosY - IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);
      oSB.setColor(
         new Color(
            this.flagEdit.lDivisionColors.get(nID).getR(), this.flagEdit.lDivisionColors.get(nID).getG(), this.flagEdit.lDivisionColors.get(nID).getB(), 1.0F
         )
      );
      this.divisionLayers.get(nID - 1).drawO(oSB, nPosX, nPosY - this.divisionLayers.get(nID - 1).getHeight(), 154, 100);
      oSB.setColor(Color.WHITE);
      this.endClip(oSB);
   }

   public final void drawOverlay(SpriteBatch oSB, int nPosX, int nPosY, int id) {
      this.beginClip(oSB, nPosX, nPosY);
      oSB.setColor(
         new Color(
            this.flagEdit.lOverlays.get(id).oColor.getR(), this.flagEdit.lOverlays.get(id).oColor.getG(), this.flagEdit.lOverlays.get(id).oColor.getB(), 1.0F
         )
      );
      this.getOverlay(this.flagEdit.lOverlays.get(id).iOverlayID)
         .drawO(
            oSB,
            nPosX + this.flagEdit.lOverlays.get(id).iPosX,
            nPosY + this.flagEdit.lOverlays.get(id).iPosY - this.getOverlay(this.flagEdit.lOverlays.get(id).iOverlayID).getHeight(),
            this.flagEdit.lOverlays.get(id).iWidth,
            this.flagEdit.lOverlays.get(id).iHeight
         );
      oSB.setColor(Color.WHITE);
      this.endClip(oSB);
   }

   public final void drawOverlay_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY, int id) {
      this.beginClip_FlagFrameSize(oSB, nPosX, nPosY);
      float tScale = 1.0F;
      oSB.setColor(
         new Color(
            this.flagEdit.lOverlays.get(id).oColor.getR(), this.flagEdit.lOverlays.get(id).oColor.getG(), this.flagEdit.lOverlays.get(id).oColor.getB(), 1.0F
         )
      );
      this.getOverlay(this.flagEdit.lOverlays.get(id).iOverlayID)
         .drawO(
            oSB,
            nPosX + (int)(this.flagEdit.lOverlays.get(id).iPosX * tScale),
            nPosY + (int)(this.flagEdit.lOverlays.get(id).iPosY * tScale) - this.getOverlay(this.flagEdit.lOverlays.get(id).iOverlayID).getHeight(),
            (int)(this.flagEdit.lOverlays.get(id).iWidth * tScale),
            (int)(this.flagEdit.lOverlays.get(id).iHeight * tScale)
         );
      oSB.setColor(Color.WHITE);
      this.endClip(oSB);
   }

   private final void beginClip(SpriteBatch oSB, int nPosX, int nPosY) {
      Rectangle clipBounds = new Rectangle(nPosX, CFG.GAMEHEIGHT - nPosY, 154.0F, -100.0F);
      oSB.flush();
      ScissorStack.pushScissors(clipBounds);
   }

   private final void beginClip_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY) {
      Rectangle clipBounds = new Rectangle(nPosX, CFG.GAMEHEIGHT - nPosY, 154.0F, -100.0F);
      oSB.flush();
      ScissorStack.pushScissors(clipBounds);
   }

   private final void endClip(SpriteBatch oSB) {
      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var3) {
      }
   }

   public final void initFlagEdit() {
      this.flagEdit = new Flag_GameData();
      this.flagEdit.iDivisionID = CFG.oR.nextInt(this.lDivisions.size());
      this.loadDivision();
      this.loadOverlays();
   }

   public final void loadFlagEdit() {
      FileHandle file = null;
      FileHandle fileSR = null;
      FileHandle fileFlag = null;
      if (CFG.readLocalFiles()) {
         try {
            file = Gdx.files.local("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            fileFlag = Gdx.files.local("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "_FD");

            try {
               this.flagEdit = (Flag_GameData)CFG.deserialize(fileFlag.readBytes());
               CFG.editorCivilization_GameData = (Civilization_GameData3)CFG.deserialize(file.readBytes());
               CFG.menus.setMenuID(View.eEDITOR_GAME_CIVS_EDIT);
            } catch (ClassNotFoundException var10) {
            } catch (IOException var11) {
            }
         } catch (GdxRuntimeException ex) {
            file = FileManager.loadFile("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            fileFlag = FileManager.loadFile("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "_FD");

            try {
               this.flagEdit = (Flag_GameData)CFG.deserialize(fileFlag.readBytes());
               CFG.editorCivilization_GameData = (Civilization_GameData3)CFG.deserialize(file.readBytes());
               CFG.menus.setMenuID(View.eEDITOR_GAME_CIVS_EDIT);
            } catch (ClassNotFoundException var8) {
            } catch (IOException var9) {
            }
         }
      } else {
         file = FileManager.loadFile("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
         fileFlag = FileManager.loadFile("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "_FD");

         try {
            this.flagEdit = (Flag_GameData)CFG.deserialize(fileFlag.readBytes());
            CFG.editorCivilization_GameData = (Civilization_GameData3)CFG.deserialize(file.readBytes());
            CFG.menus.setMenuID(View.eEDITOR_GAME_CIVS_EDIT);
         } catch (ClassNotFoundException var6) {
         } catch (IOException var7) {
         }
      }

      this.loadDivision();
      this.loadOverlays();
   }

   public final void updateDivision(boolean add) {
      this.flagEdit.iDivisionID += add ? 1 : -1;
      if (this.flagEdit.iDivisionID < 0) {
         this.flagEdit.iDivisionID = this.lDivisions.size() - 1;
      } else if (this.flagEdit.iDivisionID >= this.lDivisions.size()) {
         this.flagEdit.iDivisionID = 0;
      }

      this.loadDivision();
   }

   public final void updateDivision(int id) {
      this.flagEdit.iDivisionID = id;
      if (this.flagEdit.iDivisionID < 0) {
         this.flagEdit.iDivisionID = this.lDivisions.size() - 1;
      } else if (this.flagEdit.iDivisionID >= this.lDivisions.size()) {
         this.flagEdit.iDivisionID = 0;
      }

      this.loadDivision();
   }

   public final void loadDivision() {
      for (int i = 0; i < this.divisionLayers.size(); i++) {
         this.divisionLayers.get(i).getTexture().dispose();
      }

      this.divisionLayers.clear();

      for (int i = 0; i < this.lDivisions.get(this.flagEdit.iDivisionID).iLayers - 1; i++) {
         this.divisionLayers
            .add(
               new Image(
                  new Texture(FileManager.loadFile("game/flags_editor/divisions/" + this.lDivisions.get(this.flagEdit.iDivisionID).sName + "_" + i + ".png")),
                  TextureFilter.Nearest
               )
            );
      }

      for (int i = this.flagEdit.lDivisionColors.size(); i < this.lDivisions.get(this.flagEdit.iDivisionID).iLayers; i++) {
         if (i == 0) {
            this.flagEdit.lDivisionColors.add(new Color_GameData(1.0F, 1.0F, 1.0F));
         } else if (i == 1) {
            this.flagEdit.lDivisionColors.add(new Color_GameData(0.9843137F, 0.0F, 0.2F));
         } else if (i == 2) {
            this.flagEdit.lDivisionColors.add(new Color_GameData(0.0F, 0.19607843F, 0.39607844F));
         } else if (i == 3) {
            this.flagEdit.lDivisionColors.add(new Color_GameData(1.0F, 0.80784315F, 0.0F));
         } else {
            Color tempColor = CFG.getRandomColor();
            this.flagEdit.lDivisionColors.add(new Color_GameData(tempColor.r, tempColor.g, tempColor.b));
         }
      }
   }

   public final void loadDivisionAll() {
      if (this.divisionLayersAll.isEmpty()) {
         try {
            for (int z = 0; z < this.lDivisions.size(); z++) {
               List<Image> lDI = new ArrayList<>();

               for (int i = 0; i < this.lDivisions.get(z).iLayers - 1; i++) {
                  lDI.add(
                     new Image(
                        new Texture(FileManager.loadFile("game/flags_editor/divisions/" + this.lDivisions.get(z).sName + "_" + i + ".png")),
                        TextureFilter.Nearest
                     )
                  );
               }

               this.divisionLayersAll.add(lDI);

               for (int i = this.divisionAllColors.size(); i < this.lDivisions.get(z).iLayers + 10; i++) {
                  if (i == 0) {
                     this.divisionAllColors.add(new Color(1.0F, 1.0F, 1.0F, 1.0F));
                  } else if (i == 1) {
                     this.divisionAllColors.add(new Color(0.9843137F, 0.0F, 0.2F, 1.0F));
                  } else if (i == 2) {
                     this.divisionAllColors.add(new Color(0.0F, 0.19607843F, 0.39607844F, 1.0F));
                  } else if (i == 3) {
                     this.divisionAllColors.add(new Color(1.0F, 0.80784315F, 0.0F, 1.0F));
                  } else {
                     Color tempColor = CFG.getRandomColor();
                     this.divisionAllColors.add(new Color(tempColor.r, tempColor.g, tempColor.b, 1.0F));
                  }
               }
            }

            for (int z = 0; z < this.lOverlays.size(); z++) {
               this.lOverlaysImagesAll.add(new Flag_OverlayImage(z));
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public final void updateOverlay(int nID, boolean add) {
      int tempOver = this.flagEdit.lOverlays.get(nID).iOverlayID;
      this.flagEdit.lOverlays.get(nID).iOverlayID += add ? 1 : -1;
      if (this.flagEdit.lOverlays.get(nID).iOverlayID < 0) {
         this.flagEdit.lOverlays.get(nID).iOverlayID = this.lOverlays.size() - 1;
      } else if (this.flagEdit.lOverlays.get(nID).iOverlayID >= this.lOverlays.size()) {
         this.flagEdit.lOverlays.get(nID).iOverlayID = 0;
      }

      this.tryRemoveOverlay(tempOver);
      this.loadOverlayImage(this.flagEdit.lOverlays.get(nID).iOverlayID);
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iWidth = (int)Math.abs(
         this.getOverlay(this.flagEdit.lOverlays.get(nID).iOverlayID).getWidth() * this.lOverlays.get(this.flagEdit.lOverlays.get(nID).iOverlayID).Scale
      );
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iHeight = (int)Math.abs(
         this.getOverlay(this.flagEdit.lOverlays.get(nID).iOverlayID).getHeight() * this.lOverlays.get(this.flagEdit.lOverlays.get(nID).iOverlayID).Scale
      );
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iPosX = 77 - this.flagEdit.lOverlays.get(nID).iWidth / 2;
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iPosY = 50 - this.flagEdit.lOverlays.get(nID).iHeight / 2;
   }

   public final void addOverlay() {
      int tempOverlayID = 0;
      this.flagEdit.lOverlays.add(new Flag_Overlay_GameData(tempOverlayID));
      this.loadOverlayImage(tempOverlayID);
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iWidth = (int)Math.abs(
         this.getOverlay(tempOverlayID).getWidth() * this.lOverlays.get(tempOverlayID).Scale
      );
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iHeight = (int)Math.abs(
         this.getOverlay(tempOverlayID).getHeight() * this.lOverlays.get(tempOverlayID).Scale
      );
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iPosX = 77 - this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iWidth / 2;
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iPosY = 50 - this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iHeight / 2;
   }

   public final void addOverlay(int id) {
      int tempOverlayID = id;
      this.flagEdit.lOverlays.add(new Flag_Overlay_GameData(tempOverlayID));
      this.loadOverlayImage(tempOverlayID);
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iWidth = (int)Math.abs(
         this.getOverlay(tempOverlayID).getWidth() * this.lOverlays.get(tempOverlayID).Scale
      );
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iHeight = (int)Math.abs(
         this.getOverlay(tempOverlayID).getHeight() * this.lOverlays.get(tempOverlayID).Scale
      );
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iPosX = 77 - this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iWidth / 2;
      this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iPosY = 50 - this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1).iHeight / 2;
   }

   public final void removeOverlay(int nID) {
      int tempOverlayID = this.flagEdit.lOverlays.get(nID).iOverlayID;
      this.flagEdit.lOverlays.remove(nID);
      this.tryRemoveOverlay(tempOverlayID);
   }

   public final void moveOverlayUp(int nID) {
      if (nID > 0) {
         Flag_Overlay_GameData tempD = this.flagEdit.lOverlays.get(nID);
         this.flagEdit.lOverlays.set(nID, this.flagEdit.lOverlays.get(nID - 1));
         this.flagEdit.lOverlays.set(nID - 1, tempD);
      }
   }

   public final void loadOverlayImage(int iOverlayID) {
      for (int i = 0; i < this.lOverlaysImages.size(); i++) {
         if (iOverlayID == this.lOverlaysImages.get(i).iOverlayID) {
            return;
         }
      }

      this.lOverlaysImages.add(new Flag_OverlayImage(iOverlayID));
   }

   public final void tryRemoveOverlay(int iOverlayID) {
      for (int i = 0; i < this.flagEdit.lOverlays.size(); i++) {
         if (this.flagEdit.lOverlays.get(i).iOverlayID == iOverlayID) {
            return;
         }
      }

      for (int i = 0; i < this.lOverlaysImages.size(); i++) {
         if (iOverlayID == this.lOverlaysImages.get(i).iOverlayID) {
            this.lOverlaysImages.get(i).imageOverlay.getTexture().dispose();
            this.lOverlaysImages.remove(i);
            return;
         }
      }
   }

   public final Image getOverlay(int iOverlayID) {
      for (int i = 0; i < this.lOverlaysImages.size(); i++) {
         if (iOverlayID == this.lOverlaysImages.get(i).iOverlayID) {
            return this.lOverlaysImages.get(i).imageOverlay;
         }
      }

      return IMGManager.getIMG(Images.gameBoxHover);
   }

   public final void loadDivisions() {
      if (this.lDivisions != null) {
         this.lDivisions.clear();
      }

      this.lDivisions = new ArrayList<>();

      try {
         FileHandle fileList = FileManager.loadFile("game/flags_editor/divisions.json");
         String fileContent = fileList.readString();
         Json json = new Json();
         json.setElementType(FlagManager.ConfigDivisionsData.class, "Division", FlagManager.Data_Divisions.class);
         new FlagManager.ConfigDivisionsData();
         FlagManager.ConfigDivisionsData data = json.fromJson(FlagManager.ConfigDivisionsData.class, fileContent);

         for (Object e : data.Division) {
            FlagManager.Data_Divisions tempData = (FlagManager.Data_Divisions)e;
            this.lDivisions.add(new Flag_Division(tempData.Name, tempData.Layers));
         }
      } catch (GdxRuntimeException var8) {
      }
   }

   public final void loadOverlays() {
      if (this.lOverlays != null) {
         this.lOverlays.clear();
      }

      this.lOverlays = new ArrayList<>();

      try {
         FileHandle fileList = FileManager.loadFile("game/flags_editor/overlays.json");
         String fileContent = fileList.readString();
         Json json = new Json();
         json.setElementType(FlagManager.ConfigOverlayData.class, "Overlay", FlagManager.Data_Overlays.class);
         new FlagManager.ConfigOverlayData();
         FlagManager.ConfigOverlayData data = json.fromJson(FlagManager.ConfigOverlayData.class, fileContent);

         for (Object e : data.Overlay) {
            FlagManager.Data_Overlays tempData = (FlagManager.Data_Overlays)e;
            this.lOverlays.add(new Flag_Overlay(tempData.Name, tempData.Scale));
         }

         for (int i = 0; i < this.flagEdit.lOverlays.size(); i++) {
            this.loadOverlayImage(this.flagEdit.lOverlays.get(i).iOverlayID);
         }
      } catch (GdxRuntimeException var8) {
      }
   }

   public final void loadData() {
      this.clearData();
      this.loadDivisions();
   }

   public final void clearData() {
      if (this.lDivisions != null) {
         this.lDivisions.clear();
      }

      if (this.lOverlays != null) {
         this.lOverlays.clear();
      }

      for (int i = 0; i < this.divisionLayers.size(); i++) {
         this.divisionLayers.get(i).getTexture().dispose();
      }

      this.divisionLayers.clear();

      for (int i = 0; i < this.lOverlaysImages.size(); i++) {
         this.lOverlaysImages.get(i).imageOverlay.getTexture().dispose();
      }

      this.lOverlaysImages.clear();
   }

   public final void saveFlagTexture(SpriteBatch oSB) {
      this.drawFlag(oSB, 0, 0);
      Image tempFlagImage = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 100, 154, 100)));

      try {
         tempFlagImage.getTexture().getTextureData().prepare();
      } catch (GdxRuntimeException var12) {
      }

      PixmapIO.writePNG(
         FileManager.getSaveType("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "_FLH.png"),
         tempFlagImage.getTexture().getTextureData().consumePixmap()
      );
      oSB.setColor(Color.BLACK);
      IMGManager.getIMG(Images.pix255).drawO(oSB, 0, -IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);
      oSB.setColor(Color.WHITE);
      tempFlagImage.getTexture().dispose();
      Image var13 = null;
      Image tempImage;
      if (CFG.isAndroid()) {
         tempImage = new Image(
            new Texture(Gdx.files.local("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "_FLH.png")),
            TextureFilter.Linear
         );
      } else {
         tempImage = new Image(
            new Texture(FileManager.loadFile("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "_FLH.png")),
            TextureFilter.Linear
         );
      }

      tempImage.drawO(oSB, 0, 0);

      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var11) {
      }

      oSB.end();
      oSB.begin();
      oSB.setColor(Color.WHITE);

      try {
         Image tempFlagImage2 = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 100, 154, 100)));

         try {
            tempFlagImage2.getTexture().getTextureData().prepare();
         } catch (GdxRuntimeException var9) {
         }

         PixmapIO.writePNG(
            FileManager.getSaveType("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "_FLH.png"),
            tempFlagImage2.getTexture().getTextureData().consumePixmap()
         );
         tempFlagImage2.getTexture().dispose();
         Object var15 = null;
      } catch (GdxRuntimeException var10) {
      }

      tempImage.drawO(oSB, 0, -tempImage.getHeight(), 27, 18);

      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var8) {
      }

      oSB.end();
      oSB.begin();
      oSB.setColor(Color.WHITE);

      try {
         Image tempFlagImage2 = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 18, 27, 18)));

         try {
            tempFlagImage2.getTexture().getTextureData().prepare();
         } catch (GdxRuntimeException var6) {
         }

         PixmapIO.writePNG(
            FileManager.getSaveType("game/civilizations_editor/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "_FL.png"),
            tempFlagImage2.getTexture().getTextureData().consumePixmap()
         );
         tempFlagImage2.getTexture().dispose();
         Object var17 = null;
      } catch (GdxRuntimeException var7) {
      }

      oSB.setColor(Color.BLACK);
      IMGManager.getIMG(Images.pix255).drawO(oSB, 0, -IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);
      oSB.setColor(Color.WHITE);
      tempImage.getTexture().dispose();
      Image var14 = null;
   }

   public final void saveFlagTextureFlagPainter(SpriteBatch oSB) {
      try {
         if (CFG.getIsDesktop()) {
            if (Menu_InGame_FlagPainter.civID >= 0 && Menu_InGame_FlagPainter.civID < CFG.core.getCivsSize()) {
               CFG.core.getCiv(Menu_InGame_FlagPainter.civID).setFlag_FlagPainter();
            }

            if (SaveGameManager.saveTag != null) {
               if (FileManager.IS_MAC) {
                  PixmapIO.writePNG(
                     Gdx.files
                        .external(
                           "saves/games/"
                              + CFG.map.getFileActiveMapPath()
                              + SaveGameManager.saveTag
                              + "/flags/"
                              + CFG.core.getCiv(Menu_InGame_FlagPainter.civID).getCivTag()
                              + ".png"
                        ),
                     Menu_InGame_FlagPainter.pixmap
                  );
               } else {
                  PixmapIO.writePNG(
                     Gdx.files
                        .local(
                           "saves/games/"
                              + CFG.map.getFileActiveMapPath()
                              + SaveGameManager.saveTag
                              + "/flags/"
                              + CFG.core.getCiv(Menu_InGame_FlagPainter.civID).getCivTag()
                              + ".png"
                        ),
                     Menu_InGame_FlagPainter.pixmap
                  );
               }
            }
         }
      } catch (Exception var3) {
      }
   }

   public static class ConfigDivisionsData {
      public String Age_of_Civilizations;
      public ArrayList Division;
   }

   public static class ConfigOverlayData {
      public String Age_of_Civilizations;
      public ArrayList Overlay;
   }

   public static class Data_Divisions {
      public String Name;
      public int Layers;
   }

   public static class Data_Overlays {
      public String Name;
      public float Scale;
   }
}
