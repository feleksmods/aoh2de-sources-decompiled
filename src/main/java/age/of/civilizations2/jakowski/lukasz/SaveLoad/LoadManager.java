package age.of.civilizations2.jakowski.lukasz.SaveLoad;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.PND;
import age.of.civilizations2.jakowski.lukasz.Z_Other.PNM;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import java.util.ArrayList;

public class LoadManager {
   public static final void loadProvinceNamesPoints() {
      try {
         if (FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "ProvinceNamePoints.json").exists()) {
            FileHandle fileList = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "ProvinceNamePoints.json");
            PNM.pND.clear();
            Json json = new Json();
            ArrayList<JsonValue> tempArrayData = json.fromJson(ArrayList.class, fileList);

            for (JsonValue jValue : tempArrayData) {
               LoadManager.ProvinceNamesPoints tempData = json.readValue(LoadManager.ProvinceNamesPoints.class, jValue);
               PND nData;
               if (tempData.fX == PNM.NULL_INDICATOR) {
                  nData = null;
               } else {
                  nData = new PND();
                  nData.fX = tempData.fX * CFG.map.getMpB().getMapSc3();
                  nData.fX2 = tempData.fX2 * CFG.map.getMpB().getMapSc3();
                  nData.fY = tempData.fY * CFG.map.getMpB().getMapSc3();
                  nData.fY2 = tempData.fY2 * CFG.map.getMpB().getMapSc3();
                  nData.fCenterX = tempData.cx * CFG.map.getMpB().getMapSc3();
                  nData.fCenterY = tempData.cy * CFG.map.getMpB().getMapSc3();
               }

               PNM.pND.add(nData);
               Object var9 = null;
            }

            tempArrayData.clear();
            Object var8 = null;
         }
      } catch (GdxRuntimeException ex) {
         CFG.LOG(ex);
      }
   }

   public static class ConfigJson {
      public String Age_of_History;
      public ArrayList Data;
   }

   protected static class ProvinceNamesPoints {
      int pid;
      float fX;
      float fY;
      float fX2;
      float fY2;
      float cx;
      float cy;
   }
}
