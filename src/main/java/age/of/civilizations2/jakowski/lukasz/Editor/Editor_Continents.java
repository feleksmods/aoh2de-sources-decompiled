package age.of.civilizations2.jakowski.lukasz.Editor;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Z_Other.Undo.UndoContinent;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

public class Editor_Continents extends Editor {
   public static int iActiveContinentID = 1;
   public static List<UndoContinent> lUndo;

   public Editor_Continents() {
      lUndo = new ArrayList<>();
   }

   private static final void addUndo(int nProvinceID) {
      if (nProvinceID >= 0) {
         if (lUndo.size() > 0) {
            if (lUndo.get(lUndo.size() - 1).iProvinceID != nProvinceID && iActiveContinentID != CFG.core.getProv(nProvinceID).getContinent()) {
               if (lUndo.size() > 50) {
                  lUndo.remove(0);
                  lUndo.add(new UndoContinent(nProvinceID, CFG.core.getProv(nProvinceID).getContinent()));
               } else {
                  lUndo.add(new UndoContinent(nProvinceID, CFG.core.getProv(nProvinceID).getContinent()));
               }
            }
         } else if (iActiveContinentID != CFG.core.getProv(nProvinceID).getContinent()) {
            lUndo.add(new UndoContinent(nProvinceID, CFG.core.getProv(nProvinceID).getContinent()));
         }
      }
   }

   public static void popUndo() {
      if (lUndo.size() > 0) {
         CFG.core.setActiveProvID(lUndo.get(lUndo.size() - 1).iProvinceID);
         iActiveContinentID = lUndo.get(lUndo.size() - 1).iContinentID;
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

         CFG.core.getProv(CFG.core.getActiveProvID()).setContinent(iActiveContinentID);
         CFG.core.saveProvince_Info_GameData(CFG.core.getActiveProvID());
      }
   }

   @Override
   public void keyDown(int keycode) {
      if (Gdx.input.isKeyPressed(21)) {
         iActiveContinentID--;
         if (iActiveContinentID < 0) {
            iActiveContinentID = CFG.map.getMapContinents().getContinentsSize() - 1;
         }
      } else if (Gdx.input.isKeyPressed(22)) {
         iActiveContinentID++;
         if (iActiveContinentID > CFG.map.getMapContinents().getContinentsSize() - 1) {
            iActiveContinentID = 0;
         }
      }

      if (Gdx.input.isKeyPressed(62) && CFG.core.getActiveProvID() >= 0) {
         actionSave(true);
      }
   }

   @Override
   public String toString() {
      return "CONTINENT: " + CFG.map.getMapContinents().getName(iActiveContinentID);
   }
}
