package age.of.civilizations2.jakowski.lukasz.Ships;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Image;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class ShipManager {
   public static List<ShipLine> shipLines = new ArrayList<>();
   public static int shipLinesSize = 0;
   public static List<Ship2> ships = new ArrayList<>();
   public static List<List<Image>> shipImg = new ArrayList<>();
   public static int limitOfShipsAtSea = 0;
   public static List<Integer> shipsAtSea = new ArrayList<>();
   public static int shipsAtSeaSize = 0;
   public static List<Integer> shipsInPort = new ArrayList<>();
   public static int shipsInPortSize = 0;

   public static final void clearShips() {
      try {
         shipLines.clear();
         shipLinesSize = 0;
         shipsInPort.clear();
         shipsInPortSize = 0;
         shipsAtSea.clear();
         shipsAtSeaSize = 0;
         ships.clear();
      } catch (Exception var1) {
      }
   }

   public static final void update() {
      if (shipsAtSeaSize < limitOfShipsAtSea) {
         addShipAtSea();
      }
   }

   public static final void addShipAtSea() {
      if (shipsInPortSize > 0) {
         int tID = CFG.oR.nextInt(shipsInPortSize);
         ships.get(shipsInPort.get(tID)).remove = false;
         shipsAtSea.add(shipsInPort.get(tID));
         shipsInPort.remove(tID);
         shipsAtSeaSize = shipsAtSea.size();
         shipsInPortSize = shipsInPort.size();
      }
   }

   public static final void drawCurrentScale(SpriteBatch oSB) {
      try {
         if (CFG.settingsGD.SHIPS_ON_MAP > 0) {
            update();
            int ageGroup = CFG.gameAges.ages.get(GameCalendar.CURRENT_AGEID).SHIP_GROUP;
            oSB.setColor(Color.WHITE);

            for (int i = shipsAtSeaSize - 1; i >= 0; i--) {
               ships.get(shipsAtSea.get(i)).update();
               if (ships.get(shipsAtSea.get(i)).remove) {
                  shipsInPort.add(shipsAtSea.get(i));
                  shipsAtSea.remove(i);
                  shipsAtSeaSize = shipsAtSea.size();
                  shipsInPortSize = shipsInPort.size();
               } else {
                  ships.get(shipsAtSea.get(i)).drawCurrentScale(oSB, ageGroup);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final void draw(SpriteBatch oSB) {
      try {
         if (CFG.settingsGD.SHIPS_ON_MAP > 0) {
            update();
            int ageGroup = CFG.gameAges.ages.get(GameCalendar.CURRENT_AGEID).SHIP_GROUP;
            oSB.setColor(Color.WHITE);

            for (int i = shipsAtSeaSize - 1; i >= 0; i--) {
               ships.get(shipsAtSea.get(i)).update();
               if (ships.get(shipsAtSea.get(i)).remove) {
                  shipsInPort.add(shipsAtSea.get(i));
                  shipsAtSea.remove(i);
                  shipsAtSeaSize = shipsAtSea.size();
                  shipsInPortSize = shipsInPort.size();
               } else {
                  ships.get(shipsAtSea.get(i)).draw(oSB, ageGroup);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final void loadShipLines() {
      try {
         if (FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "Lines_Sea.txt").exists()) {
            FileHandle file = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "Lines_Sea.txt");
            String text = file.readString();
            String[] allLines = text.split("\n");

            try {
               if (allLines.length > 0) {
                  for (int i = allLines[0].length() > 0 ? 0 : 1; i < allLines.length; i += 2) {
                     String[] lineX = allLines[i].split(";");
                     String[] lineY = allLines[i + 1].split(";");
                     ShipLine nShipLine = new ShipLine();

                     for (int j = 0; j < lineX.length; j++) {
                        nShipLine.addNewPoint_Just(
                           Integer.parseInt(lineX[j]) * CFG.map.getMpB().getMapSc3(), Integer.parseInt(lineY[j]) * CFG.map.getMpB().getMapSc3()
                        );
                     }

                     nShipLine.buildData();
                     addShipLine(nShipLine);
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int a = 0; a < GameValues.gvShips.SHIP_AGES; a++) {
            List<Image> tImages = new ArrayList<>();

            for (int i = 0; i < GameValues.gvShips.SHIP_IMAGES; i++) {
               tImages.add(new Image(IMGManager.loadTexture("UI/ships/ship_" + a + "_" + i + ".png"), TextureFilter.Linear, TextureWrap.Repeat));
            }

            shipImg.add(tImages);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      for (int i = 0; i < shipLinesSize; i++) {
         ships.add(new Ship2(i));
         shipsInPort.add(i);
      }

      shipsInPortSize = shipsInPort.size();
      updateLimitOfShipsAtSea();
   }

   public static final void loadShipLines_Provinces() {
      int paddingCheck = 2 * CFG.map.getMpB().getMapSc3();

      for (int i = 0; i < shipLinesSize; i++) {
         for (int j = 0; j < CFG.core.getProvinSize(); j++) {
            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(0).getPX()
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(0).getPX()
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(0).getPY()
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(0).getPY()
               && CFG.core.ptCS(j, shipLines.get(i).points.get(0).getPX(), shipLines.get(i).points.get(0).getPY())) {
               shipLines.get(i).fromProvinceID = j;
               break;
            }

            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(0).getPX() + paddingCheck
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(0).getPX() + paddingCheck
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(0).getPY()
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(0).getPY()
               && CFG.core.ptCS(j, shipLines.get(i).points.get(0).getPX() + paddingCheck, shipLines.get(i).points.get(0).getPY())) {
               shipLines.get(i).fromProvinceID = j;
               break;
            }

            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(0).getPX() - paddingCheck
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(0).getPX() - paddingCheck
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(0).getPY()
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(0).getPY()
               && CFG.core.ptCS(j, shipLines.get(i).points.get(0).getPX() - paddingCheck, shipLines.get(i).points.get(0).getPY())) {
               shipLines.get(i).fromProvinceID = j;
               break;
            }

            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(0).getPX()
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(0).getPX()
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(0).getPY() + paddingCheck
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(0).getPY() + paddingCheck
               && CFG.core.ptCS(j, shipLines.get(i).points.get(0).getPX(), shipLines.get(i).points.get(0).getPY() + paddingCheck)) {
               shipLines.get(i).fromProvinceID = j;
               break;
            }

            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(0).getPX()
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(0).getPX()
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(0).getPY() - paddingCheck
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(0).getPY() - paddingCheck
               && CFG.core.ptCS(j, shipLines.get(i).points.get(0).getPX(), shipLines.get(i).points.get(0).getPY() - paddingCheck)) {
               shipLines.get(i).fromProvinceID = j;
               break;
            }
         }
      }

      for (int i = 0; i < shipLinesSize; i++) {
         for (int j = 0; j < CFG.core.getProvinSize(); j++) {
            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX()
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX()
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
               && CFG.core
                  .ptCS(
                     j,
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX(),
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
                  )) {
               shipLines.get(i).toProvinceID = j;
               break;
            }

            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX() + paddingCheck
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX() + paddingCheck
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
               && CFG.core
                  .ptCS(
                     j,
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX() + paddingCheck,
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
                  )) {
               shipLines.get(i).toProvinceID = j;
               break;
            }

            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX() - paddingCheck
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX() - paddingCheck
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
               && CFG.core
                  .ptCS(
                     j,
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX() - paddingCheck,
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY()
                  )) {
               shipLines.get(i).toProvinceID = j;
               break;
            }

            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX()
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX()
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY() + paddingCheck
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY() + paddingCheck
               && CFG.core
                  .ptCS(
                     j,
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX(),
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY() + paddingCheck
                  )) {
               shipLines.get(i).toProvinceID = j;
               break;
            }

            if (CFG.core.getProv(j).getMiX2() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX()
               && CFG.core.getProv(j).getMaX7() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX()
               && CFG.core.getProv(j).getMiY4() <= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY() - paddingCheck
               && CFG.core.getProv(j).getMaY6() >= shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY() - paddingCheck
               && CFG.core
                  .ptCS(
                     j,
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPX(),
                     shipLines.get(i).points.get(shipLines.get(i).pointsSize - 1).getPY() - paddingCheck
                  )) {
               shipLines.get(i).toProvinceID = j;
               break;
            }
         }
      }
   }

   public static final void addShipLine(ShipLine nShipLine) {
      shipLines.add(nShipLine);
      shipLinesSize = shipLines.size();
   }

   public static final void updateLimitOfShipsAtSea() {
      limitOfShipsAtSea = (int)Math.min(shipLinesSize, CFG.settingsGD.SHIPS_ON_MAP / 100.0F * shipLinesSize);
   }
}
