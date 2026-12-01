package age.of.civilizations2.jakowski.lukasz.Editor;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Z_Other.Undo.UndoTerrain;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

public class Editor_TerrainType extends Editor {
   public static int currentTerrainTypeID = 1;
   public static List<UndoTerrain> lUndo;

   private static final void addUndo(int nProvinceID) {
      if (nProvinceID >= 0) {
         if (lUndo.size() > 0) {
            if (lUndo.get(lUndo.size() - 1).iProvinceID != nProvinceID && currentTerrainTypeID != CFG.core.getProv(nProvinceID).getTerrainTypeID()) {
               if (lUndo.size() > 50) {
                  lUndo.remove(0);
                  lUndo.add(new UndoTerrain(nProvinceID, CFG.core.getProv(nProvinceID).getTerrainTypeID()));
               } else {
                  lUndo.add(new UndoTerrain(nProvinceID, CFG.core.getProv(nProvinceID).getTerrainTypeID()));
               }
            }
         } else if (currentTerrainTypeID != CFG.core.getProv(nProvinceID).getTerrainTypeID()) {
            lUndo.add(new UndoTerrain(nProvinceID, CFG.core.getProv(nProvinceID).getTerrainTypeID()));
         }
      }
   }

   public static void popUndo() {
      if (lUndo.size() > 0) {
         CFG.core.setActiveProvID(lUndo.get(lUndo.size() - 1).iProvinceID);
         currentTerrainTypeID = lUndo.get(lUndo.size() - 1).iTerrainID;
         actionSave(false);
         if (!CFG.core.getProv(CFG.core.getActiveProvID()).getDrawProv()) {
            CFG.map.getMpC().centerToProvID(CFG.core.getActiveProvID());
         }

         lUndo.remove(lUndo.size() - 1);
      }
   }

   public Editor_TerrainType() {
      lUndo = new ArrayList<>();
   }

   @Override
   public void keyDown(int keycode) {
      if (Gdx.input.isKeyPressed(21)) {
         currentTerrainTypeID--;
         if (currentTerrainTypeID < 1) {
            currentTerrainTypeID = CFG.terrainTypesManager.getTerrainsSize() - 1;
         }
      }

      if (Gdx.input.isKeyPressed(22)) {
         currentTerrainTypeID++;
         if (currentTerrainTypeID > CFG.terrainTypesManager.getTerrainsSize() - 1) {
            currentTerrainTypeID = 1;
         }
      }

      if (Gdx.input.isKeyPressed(62)) {
         actionSave(true);
      }
   }

   public static final void actionSave(boolean addUndo) {
      if (CFG.core.getActiveProvID() >= 0 && !CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
         if (addUndo) {
            addUndo(CFG.core.getActiveProvID());
         }

         CFG.core.getProv(CFG.core.getActiveProvID()).setTerrainTypeID(currentTerrainTypeID);
         CFG.core.saveProvince_Info_GameData(CFG.core.getActiveProvID());
      }
   }

   @Override
   public String toString() {
      return "TERRAIN: " + CFG.terrainTypesManager.getName(currentTerrainTypeID);
   }
}
