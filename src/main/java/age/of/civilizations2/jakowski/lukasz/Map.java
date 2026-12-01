package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.Save.SaveActiveMap_GameData;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Map {
   private int activeMapID = 0;
   private List<String> sMAP_TAGS;
   private List<String> sMAP_LANG_KEY;
   private List<Integer> iMAP_NUM_OF_PROVINCES;
   private List<Integer> iMAP_SCALE;
   private List<Integer> iMAP_SCALE_PRE_EXTRA;
   private List<Float> iMAP_EXTRA_SCALE;
   private List<Integer> iMAP_DEFAULT_SCALE;
   private List<String> sMAP_BACKGROUND_NAME;
   private List<String> sMAP_CONTINENTS_PACKAGE_TAG;
   private List<String> sMAP_REGIONS_PACKAGE_TAG;
   private List<String> sMAP_AUTHOR;
   private List<Boolean> MAP_WORLD_MAP;
   private List<String> MAP_SCENARIO;
   private List<String> sMAP_WIKI;
   private List<Boolean> MAP_PROVINCE_BORDER;
   private List<Boolean> MAP_PROVINCE_NAMES;
   private List<Image> iMAP_ICON;
   private MapBG mpB = null;
   private MapCoords mpC = null;
   private MapScroll mpSl = null;
   private MapScale mpS = null;
   private Map_Continents mapContinents = null;
   private Map_Regions mapRegions = null;
   public MapOv mpOv = new MapOv();
   public int numOfBasins = 0;
   private TouchManager touchMgr = null;

   public Map() {
      new Map.Config();
      Json json = new Json();
      json.setElementType(Map.Config.class, "Map", Map.Maps.class);
      Map.Config data;
      if (CFG.getIsDesktop()) {
         data = json.fromJson(Map.Config.class, FileManager.loadFile("map/Age_of_Civilizations.json").reader("UTF8"));
      } else {
         try {
            data = json.fromJson(Map.Config.class, FileManager.loadFile("map/Age_of_Civilizations_Mobile.json").reader("UTF8"));
         } catch (Exception ex) {
            data = json.fromJson(Map.Config.class, FileManager.loadFile("map/Age_of_Civilizations.json").reader("UTF8"));
         }
      }

      this.sMAP_TAGS = new ArrayList<>();

      for (Object e : data.Map) {
         Map.Maps tempMapFolder = (Map.Maps)e;
         this.sMAP_TAGS.add(tempMapFolder.Folder);
      }

      if (CFG.getIsDesktop()) {
         for (int i = 0; i < sUM.sUFS; i++) {
            FileHandle[] files;
            if (FileManager.IS_MAC) {
               files = Gdx.files.external(sUM.sUF.get(i) + "map/").list();
            } else {
               files = Gdx.files.internal(sUM.sUF.get(i) + "map/").list();
            }

            for (FileHandle file : files) {
               boolean addMap = true;
               if (file.name().indexOf("jar") >= 0
                  || file.name().indexOf("txt") >= 0
                  || file.name().indexOf("json") >= 0
                  || file.name().equals("backgrounds")
                  || file.name().equals("data")) {
                  addMap = false;
               }

               if (addMap) {
                  for (int a = 0; a < this.sMAP_TAGS.size(); a++) {
                     if (this.sMAP_TAGS.get(a).equals(file.name())) {
                        addMap = false;
                        break;
                     }
                  }
               }

               if (addMap && FileManager.loadFile("map/" + file.name() + "/config.json").exists()) {
                  this.sMAP_TAGS.add(file.name());
               }
            }
         }

         for (int i = 0; i < sUM.sUIIS; i++) {
            FileHandle[] files = Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + "map/").list();

            for (FileHandle file : files) {
               boolean addMap = true;
               if (file.name().indexOf("jar") >= 0
                  || file.name().indexOf("txt") >= 0
                  || file.name().indexOf("json") >= 0
                  || file.name().equals("backgrounds")
                  || file.name().equals("data")) {
                  addMap = false;
               }

               if (addMap) {
                  for (int a = 0; a < this.sMAP_TAGS.size(); a++) {
                     if (this.sMAP_TAGS.get(a).equals(file.name())) {
                        addMap = false;
                        break;
                     }
                  }
               }

               if (addMap && FileManager.loadFile("map/" + file.name() + "/config.json").exists()) {
                  this.sMAP_TAGS.add(file.name());
               }
            }
         }
      }

      this.sMAP_LANG_KEY = new ArrayList<>();
      this.iMAP_NUM_OF_PROVINCES = new ArrayList<>();
      this.iMAP_SCALE = new ArrayList<>();
      this.iMAP_SCALE_PRE_EXTRA = new ArrayList<>();
      this.iMAP_EXTRA_SCALE = new ArrayList<>();
      this.iMAP_DEFAULT_SCALE = new ArrayList<>();
      this.sMAP_BACKGROUND_NAME = new ArrayList<>();
      this.sMAP_AUTHOR = new ArrayList<>();
      this.sMAP_WIKI = new ArrayList<>();
      this.sMAP_CONTINENTS_PACKAGE_TAG = new ArrayList<>();
      this.sMAP_REGIONS_PACKAGE_TAG = new ArrayList<>();
      this.iMAP_ICON = new ArrayList<>();
      this.MAP_WORLD_MAP = new ArrayList<>();
      this.MAP_SCENARIO = new ArrayList<>();
      this.MAP_PROVINCE_BORDER = new ArrayList<>();
      this.MAP_PROVINCE_NAMES = new ArrayList<>();

      for (int i = 0; i < this.sMAP_TAGS.size(); i++) {
         try {
            new Map.Config();
            json.setElementType(Map.Config.class, "Map", Map.MapInformations.class);
            if (CFG.getIsDesktop()) {
               data = json.fromJson(Map.Config.class, FileManager.loadFile("map/" + this.sMAP_TAGS.get(i) + "/" + "config" + ".json").reader("UTF8"));
            } else {
               try {
                  data = json.fromJson(Map.Config.class, FileManager.loadFile("map/" + this.sMAP_TAGS.get(i) + "/" + "config_Mobile" + ".json").reader("UTF8"));
               } catch (Exception ex) {
                  data = json.fromJson(Map.Config.class, FileManager.loadFile("map/" + this.sMAP_TAGS.get(i) + "/" + "config" + ".json").reader("UTF8"));
               }
            }

            Iterator var23 = data.Map.iterator();
            if (var23.hasNext()) {
               Object e = var23.next();
               Map.MapInformations tempMapFolder = (Map.MapInformations)e;
               this.sMAP_LANG_KEY.add(tempMapFolder.MapName);
               this.sMAP_AUTHOR.add(tempMapFolder.Author);
               this.sMAP_BACKGROUND_NAME.add(tempMapFolder.BackgroundName);
               this.sMAP_CONTINENTS_PACKAGE_TAG.add(tempMapFolder.ContinentsPackage);
               this.sMAP_REGIONS_PACKAGE_TAG.add(tempMapFolder.RegionsPackage);
               this.iMAP_NUM_OF_PROVINCES.add(tempMapFolder.NumberOfProvinces);
               this.iMAP_EXTRA_SCALE.add(Math.max(1.0F, tempMapFolder.MapScaleExtra));
               this.iMAP_SCALE.add((int)(tempMapFolder.MapScale * tempMapFolder.MapScaleExtra));
               this.iMAP_SCALE_PRE_EXTRA.add(tempMapFolder.MapScale);
               this.iMAP_DEFAULT_SCALE.add(tempMapFolder.MapScale);
               this.MAP_WORLD_MAP.add(tempMapFolder.WorldMap);
               this.MAP_SCENARIO.add(tempMapFolder.Scenario);
               this.sMAP_WIKI.add(tempMapFolder.Wiki);
               this.MAP_PROVINCE_BORDER.add(tempMapFolder.ProvinceBorderNew);
               this.MAP_PROVINCE_NAMES.add(tempMapFolder.ProvinceNames);
            }

            try {
               this.iMAP_ICON.add(new Image(new Texture(FileManager.loadFile("map/" + this.sMAP_TAGS.get(i) + "/" + "ico.png"))));
            } catch (Exception ex) {
               this.iMAP_ICON.add(new Image(new Texture(FileManager.loadFile("UI/imageNotFound.png"))));
            }
         } catch (Exception ex) {
            this.sMAP_TAGS.remove(i);
         }
      }

      this.mpB = new MapBG();
      this.mpC = new MapCoords();
      this.touchMgr = new TouchManager();
      this.mpSl = new MapScroll();
      this.mpS = new MapScale();
   }

   public final void loadSettings_ActiveMap() {
      try {
         try {
            FileHandle file;
            if (FileManager.IS_MAC) {
               file = Gdx.files.external("settings/settings_mapAoH2DE");
            } else {
               file = Gdx.files.local("settings/settings_mapAoH2DE");
            }

            SaveActiveMap_GameData tempActiveMapData = (SaveActiveMap_GameData)CFG.deserialize(file.readBytes());
            if (tempActiveMapData.iActiveMapID >= 0 && tempActiveMapData.iActiveMapID < this.getNumOfMaps()) {
               int activeMapScale = tempActiveMapData.iActiveMapScale;

               try {
                  FileHandle tempFileT = FileManager.loadFile(
                     "map/" + CFG.map.getFileMapPath(tempActiveMapData.iActiveMapID) + "data/" + "scales/" + "provinces/" + "Age_of_Civilizations"
                  );
                  String tempT = tempFileT.readString();
                  String[] tagsSPLITED = tempT.split(";");
                  List<Integer> tempScales = new ArrayList<>();

                  for (int i = 0; i < tagsSPLITED.length; i++) {
                     tempScales.add(Integer.parseInt(tagsSPLITED[i]));
                  }

                  boolean scaleExists = false;

                  for (int i = 0; i < tempScales.size(); i++) {
                     if (tempScales.get(i) == activeMapScale) {
                        scaleExists = true;
                        break;
                     }
                  }

                  if (!scaleExists) {
                     activeMapScale = tempScales.get(tempScales.size() - 1);
                  }
               } catch (Exception var12) {
               }

               CFG.map.setMapScale(tempActiveMapData.iActiveMapID, activeMapScale);
               CFG.map.setActiveMapIDN(tempActiveMapData.iActiveMapID);
            }
         } catch (GdxRuntimeException ex) {
            FileHandle file = FileManager.loadFile("settings/settings_mapAoH2DE");
            SaveActiveMap_GameData tempActiveMapData = (SaveActiveMap_GameData)CFG.deserialize(file.readBytes());
            if (tempActiveMapData.iActiveMapID >= 0 && tempActiveMapData.iActiveMapID < this.getNumOfMaps()) {
               int activeMapScale = tempActiveMapData.iActiveMapScale;

               try {
                  FileHandle tempFileT = FileManager.loadFile(
                     "map/" + CFG.map.getFileMapPath(tempActiveMapData.iActiveMapScale) + "data/" + "scales/" + "provinces/" + "Age_of_Civilizations"
                  );
                  String tempT = tempFileT.readString();
                  String[] tagsSPLITED = tempT.split(";");
                  List<Integer> tempScales = new ArrayList<>();

                  for (int i = 0; i < tagsSPLITED.length; i++) {
                     tempScales.add(Integer.parseInt(tagsSPLITED[i]));
                  }

                  boolean scaleExists = false;

                  for (int i = 0; i < tempScales.size(); i++) {
                     if (tempScales.get(i) == activeMapScale) {
                        scaleExists = true;
                        break;
                     }
                  }

                  if (!scaleExists) {
                     activeMapScale = tempScales.get(tempScales.size() - 1);
                  }
               } catch (Exception var11) {
               }

               CFG.map.setMapScale(tempActiveMapData.iActiveMapID, activeMapScale);
               CFG.map.setActiveMapIDN(tempActiveMapData.iActiveMapID);
            }
         }
      } catch (Exception var14) {
      }
   }

   public final void load_DeleteStatusFile() {
   }

   public final void initMapContinents() {
      this.mapContinents = new Map_Continents(this.sMAP_CONTINENTS_PACKAGE_TAG.get(this.getActiveMapIDN()));
   }

   public final void initMapRegions() {
      this.mapRegions = new Map_Regions(this.sMAP_REGIONS_PACKAGE_TAG.get(this.getActiveMapIDN()));
   }

   public final void update() {
      this.mpS.update();
      this.mpSl.update();
      this.mpC.update();
   }

   public final void drawMap(SpriteBatch oSB) {
      if (this.mpB.requestToDisposeMinimap) {
         this.mpB.disposeMinimapOfCivilizations_Real();
      }

      this.mpB.drawMinimapTexture_Generate(oSB);
      this.mpB.drawMap(oSB, this.mpC.getPX(), this.mpC.getPY());
      this.mpB.drawMapBorder(oSB, this.mpC.getPX(), this.mpC.getPY());
   }

   public final String getFileActiveMapPath() {
      return this.sMAP_TAGS.get(this.activeMapID) + "/";
   }

   public final String getFile_ActiveMap_Path2() {
      return this.sMAP_TAGS.get(this.activeMapID);
   }

   public final String getFileMapPath(int nMapID) {
      return this.sMAP_TAGS.get(nMapID) + "/";
   }

   public final String getMapName_Just(int i) {
      return CFG.lang.get(this.getMapLangKey(i));
   }

   public final String getMapName(int i) {
      return CFG.lang.get(this.getMapLangKey(i)) + " | " + this.getMapNumOfProvinces(i) + " " + CFG.lang.get("Provinces");
   }

   public final void updateWorldMap() {
      this.mpB.updateWM();
      this.mpC.updateWorldMap();
   }

   public final MapBG getMpB() {
      return this.mpB;
   }

   public final MapCoords getMpC() {
      return this.mpC;
   }

   public final TouchManager getTouchMgr() {
      return this.touchMgr;
   }

   public final MapScroll getMpSl() {
      return this.mpSl;
   }

   public final MapScale getMpS() {
      return this.mpS;
   }

   public final Map_Continents getMapContinents() {
      return this.mapContinents;
   }

   public final Map_Regions getMapRegions() {
      return this.mapRegions;
   }

   public final int getActiveMapIDN() {
      return this.activeMapID;
   }

   public final void setActiveMapIDN(int iActiveMapID) {
      if (this.activeMapID != iActiveMapID) {
         this.activeMapID = iActiveMapID;
         this.updateWorldMap();
      }
   }

   public final String getMapLangKey(int i) {
      return this.sMAP_LANG_KEY.get(i);
   }

   public final int getMapNumOfProvinces(int i) {
      return this.iMAP_NUM_OF_PROVINCES.get(i);
   }

   public final int getNumOfMaps() {
      return this.sMAP_TAGS.size();
   }

   public final Image getIcon(int i) {
      return this.iMAP_ICON.get(i);
   }

   public final String getMapBGName(int i) {
      return this.sMAP_BACKGROUND_NAME.get(i);
   }

   public final String getMapAuthor(int i) {
      return this.sMAP_AUTHOR.get(i);
   }

   public final String getMapWiki(int i) {
      return this.sMAP_WIKI.get(i);
   }

   public final int setMapScale(int i, int nMapScale) {
      this.iMAP_SCALE_PRE_EXTRA.set(i, nMapScale);
      return this.iMAP_SCALE.set(i, (int)(nMapScale * this.getMapExtraScale(i)));
   }

   public final int getMapScale(int i) {
      return this.iMAP_SCALE.get(i);
   }

   public final float getMapExtraScale(int i) {
      return this.iMAP_EXTRA_SCALE.get(i);
   }

   public final boolean getMapProvBorder(int i) {
      return this.MAP_PROVINCE_BORDER.get(i) && !CFG.settingsGD.USE_OLD_PROVINCE_BORDER;
   }

   public final boolean getMapProvinceNames(int i) {
      return this.MAP_PROVINCE_NAMES.get(i);
   }

   public final int getMapScale_PreExtra(int i) {
      return this.iMAP_SCALE_PRE_EXTRA.get(i);
   }

   public final int getMapDefaultScale(int i) {
      return this.iMAP_DEFAULT_SCALE.get(i);
   }

   public final String getMapContinentsPackageTag(int i) {
      return this.sMAP_CONTINENTS_PACKAGE_TAG.get(i);
   }

   public final String getMapRegionsPackageTag(int i) {
      return this.sMAP_REGIONS_PACKAGE_TAG.get(i);
   }

   public final boolean getIsMapWorldMap(int i) {
      return this.MAP_WORLD_MAP.get(i);
   }

   public final String getMapDefaultScenario(int i) {
      return this.MAP_SCENARIO.get(i);
   }

   public static class Config {
      private String Age_of_Civilizations;
      private ArrayList Map;

      public void setMapData(ArrayList nMap) {
         this.Map = nMap;
      }
   }

   public static class MapInformations {
      private String MapName;
      private String Author;
      private String BackgroundName;
      private String ContinentsPackage;
      private String RegionsPackage;
      private int NumberOfProvinces;
      private int MapScale;
      private float MapScaleExtra = 1.0F;
      private boolean ProvinceBorderNew = false;
      private boolean ProvinceNames = false;
      private boolean WorldMap;
      private String Scenario;
      private String Wiki;
   }

   public static class Maps {
      private String Folder;
   }

   public static class Mapsrr {
      private String Folder;
   }
}
