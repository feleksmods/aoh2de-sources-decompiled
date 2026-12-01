package age.of.civilizations2.jakowski.lukasz.Editor;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Z_Other.Undo.UndoContinent;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

public class Editor_MapRegions extends Editor {
   public static int iActiveRegionID = 1;
   public static List<UndoContinent> lUndo;

   public Editor_MapRegions() {
      lUndo = new ArrayList<>();
   }

   private static final void addUndo(int nProvinceID) {
      if (nProvinceID >= 0) {
         if (lUndo.size() > 0) {
            if (lUndo.get(lUndo.size() - 1).iProvinceID != nProvinceID && iActiveRegionID != CFG.core.getProv(nProvinceID).getRegion()) {
               if (lUndo.size() > 50) {
                  lUndo.remove(0);
                  lUndo.add(new UndoContinent(nProvinceID, CFG.core.getProv(nProvinceID).getRegion()));
               } else {
                  lUndo.add(new UndoContinent(nProvinceID, CFG.core.getProv(nProvinceID).getRegion()));
               }
            }
         } else if (iActiveRegionID != CFG.core.getProv(nProvinceID).getRegion()) {
            lUndo.add(new UndoContinent(nProvinceID, CFG.core.getProv(nProvinceID).getRegion()));
         }
      }
   }

   public static void popUndo() {
      if (lUndo.size() > 0) {
         CFG.core.setActiveProvID(lUndo.get(lUndo.size() - 1).iProvinceID);
         iActiveRegionID = lUndo.get(lUndo.size() - 1).iContinentID;
         actionSave(false);
         if (!CFG.core.getProv(CFG.core.getActiveProvID()).getDrawProv()) {
            CFG.map.getMpC().centerToProvID(CFG.core.getActiveProvID());
         }

         lUndo.remove(lUndo.size() - 1);
      }
   }

   public static final void actionSave(boolean addUndo) {
      if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getLvlOfPort() >= -1) {
         if (addUndo) {
            addUndo(CFG.core.getActiveProvID());
         }

         CFG.core.getProv(CFG.core.getActiveProvID()).setRegion(iActiveRegionID);
         CFG.core.saveProvince_Info_GameData(CFG.core.getActiveProvID());
      }
   }

   @Override
   public void keyDown(int keycode) {
      if (Gdx.input.isKeyPressed(21)) {
         iActiveRegionID--;
         if (iActiveRegionID < 0) {
            iActiveRegionID = CFG.map.getMapRegions().getRegionsSize() - 1;
         }
      } else if (Gdx.input.isKeyPressed(22)) {
         iActiveRegionID++;
         if (iActiveRegionID > CFG.map.getMapRegions().getRegionsSize() - 1) {
            iActiveRegionID = 0;
         }
      }

      if (Gdx.input.isKeyPressed(62) && CFG.core.getActiveProvID() >= 0) {
         actionSave(true);
      }
   }

   @Override
   public String toString() {
      return "REGION: " + CFG.map.getMapRegions().getName(iActiveRegionID);
   }
}
