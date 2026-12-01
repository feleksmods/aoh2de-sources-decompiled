package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Menus.Load.Menu_LoadMap;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.util.List;

public class MapOv {
   public List<MapOv.Overlay> lOv = new ArrayList<>();
   public int iOSi = 0;
   public List<Image> oT = new ArrayList<>();
   public List<Image> oM = new ArrayList<>();

   public final void lO(String sFile) {
      try {
         if (FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "overlays/" + sFile).exists()) {
            new MapOv.Config();
            Json json = new Json();
            json.setElementType(MapOv.Config.class, "Overlay", MapOv.Overlay.class);
            MapOv.Config ex = json.fromJson(
               MapOv.Config.class, FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "overlays/" + sFile).reader("UTF8")
            );
            this.lOv = new ArrayList<>();

            for (Object obj : ex.Overlay) {
               this.lOv.add((MapOv.Overlay)obj);
            }

            this.iOSi = this.lOv.size();
         } else {
            this.lOv.clear();
            this.iOSi = 0;

            try {
               this.dispose();
            } catch (Exception var7) {
            }
         }
      } catch (Exception ex) {
         this.lOv.clear();
         this.iOSi = 0;

         try {
            this.dispose();
         } catch (Exception var6) {
         }
      }
   }

   public final boolean lOI() {
      int i = Menu_LoadMap.loadMapBG_FileID++;
      if (i < this.iOSi) {
         this.oT
            .add(
               new Image(
                  IMGManager.loadTexture_RGB888("map/" + CFG.map.getFileActiveMapPath() + "overlays/" + this.lOv.get(i).Tile),
                  TextureFilter.Linear,
                  TextureWrap.Repeat
               )
            );
         return true;
      } else {
         return false;
      }
   }

   public final boolean lOI2() {
      int i = Menu_LoadMap.loadMapBG_FileID++;
      if (i < this.iOSi) {
         this.oM
            .add(
               new Image(
                  IMGManager.loadTexture(
                     "map/" + CFG.map.getFileActiveMapPath() + "overlays/" + (CFG.getLoadHighTextureMapOverlay() ? "high/" : "low/") + this.lOv.get(i).Mask
                  ),
                  TextureFilter.Linear,
                  TextureWrap.Repeat
               )
            );
         this.lOv.get(i).u_maskScale = this.oM.get(i).getWidth() / (this.oT.get(i).getWidth() * this.lOv.get(i).Scale);
         this.lOv.get(i).u_maskScaleY = this.oM.get(i).getHeight() / (this.oT.get(i).getHeight() * this.lOv.get(i).Scale);
         return true;
      } else {
         return false;
      }
   }

   public void dMO(SpriteBatch oSB, int nPosX, int nPosY, float fAlpha) {
      try {
         if (this.oM.isEmpty()) {
            return;
         }

         if (CFG.map.getMpS().getCurrSc() < GameValues.gvInGame.DRAW_OV_STOP_SCALE) {
            return;
         }

         oSB.setShader(Renderer.shaderAlpha_Map);

         for (int i = 0; i < this.iOSi; i++) {
            oSB.setColor(
               new Color(
                  1.0F,
                  1.0F,
                  1.0F,
                  (
                        this.lOv.get(i).Alpha
                           + (
                              CFG.map.getMpS().getCurrSc() < 1.0F
                                 ? this.lOv.get(i).AlphaScaleZoomOut * CFG.map.getMpS().getCurrSc()
                                 : this.lOv.get(i).AlphaScaleZoomOut
                           )
                           + CFG.map.getMpS().getCurrSc() * this.lOv.get(i).AlphaScale
                     )
                     * fAlpha
               )
            );
            Renderer.shaderAlpha_Map.setUniformf("u_maskScale", this.lOv.get(i).u_maskScale);
            Renderer.shaderAlpha_Map.setUniformf("u_maskScaleY", this.lOv.get(i).u_maskScaleY);
            Renderer.shaderAlpha_Map.setUniformf("u_extraColor", this.lOv.get(i).ExtraColor);
            this.oM.get(i).getTexture().bind(1);
            Gdx.gl.glActiveTexture(33984);
            this.oT.get(i).draw(oSB, nPosX, nPosY, CFG.map.getMpB().getWidthM(), CFG.map.getMpB().getHeightM());
            oSB.flush();
         }

         if (CFG.map.getMpC().getSecondSideOfMap()) {
            for (int i = 0; i < this.iOSi; i++) {
               oSB.setColor(
                  new Color(
                     1.0F,
                     1.0F,
                     1.0F,
                     (
                           this.lOv.get(i).Alpha
                              + (
                                 CFG.map.getMpS().getCurrSc() < 1.0F
                                    ? this.lOv.get(i).AlphaScaleZoomOut * CFG.map.getMpS().getCurrSc()
                                    : this.lOv.get(i).AlphaScaleZoomOut
                              )
                              + CFG.map.getMpS().getCurrSc() * this.lOv.get(i).AlphaScale
                        )
                        * fAlpha
                  )
               );
               Renderer.shaderAlpha_Map.setUniformf("u_maskScale", this.lOv.get(i).u_maskScale);
               Renderer.shaderAlpha_Map.setUniformf("u_maskScaleY", this.lOv.get(i).u_maskScaleY);
               Renderer.shaderAlpha_Map.setUniformf("u_extraColor", this.lOv.get(i).ExtraColor);
               this.oM.get(i).getTexture().bind(1);
               Gdx.gl.glActiveTexture(33984);
               this.oT.get(i).draw(oSB, nPosX + CFG.map.getMpB().getWidthM(), nPosY, CFG.map.getMpB().getWidthM(), CFG.map.getMpB().getHeightM());
               oSB.flush();
            }
         }
      } catch (Exception var6) {
      }

      oSB.setShader(AoCGame.shaderDef);
      oSB.setColor(Color.WHITE);
   }

   public void dispose() {
      try {
         for (int i = this.oT.size() - 1; i >= 0; i--) {
            this.oT.get(i).dispose();
         }

         this.oT.clear();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int i = this.oM.size() - 1; i >= 0; i--) {
            this.oM.get(i).dispose();
         }

         this.oM.clear();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static class Config {
      public String Age_of_History;
      public ArrayList Overlay;
   }

   public static class Overlay {
      public String Tile;
      public String Mask;
      public float Scale;
      public float Alpha;
      public float AlphaScale;
      public float AlphaScaleZoomOut;
      public float ExtraColor;
      public float u_maskScale;
      public float u_maskScaleY;
   }
}
