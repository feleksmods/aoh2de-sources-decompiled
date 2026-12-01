package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.util.List;

public class Game_Wonders {
   public final List<age.of.civilizations2.jakowski.lukasz.MapA.Wonders.Wonder> loadWonders() {
      List<age.of.civilizations2.jakowski.lukasz.MapA.Wonders.Wonder> nMountains = new ArrayList<>();
      new Game_Wonders.Config();

      try {
         Game_Wonders.Config mountainsData = this.readWonders();

         for (Object e : mountainsData.wonders) {
            Game_Wonders.Wonder oMountainData = (Game_Wonders.Wonder)e;
            nMountains.add(
               new age.of.civilizations2.jakowski.lukasz.MapA.Wonders.Wonder(
                  oMountainData.Name,
                  oMountainData.Image,
                  oMountainData.x,
                  oMountainData.y,
                  oMountainData.SinceYear,
                  oMountainData.UntilYear,
                  oMountainData.Wiki
               )
            );
         }
      } catch (GdxRuntimeException var6) {
      }

      return nMountains;
   }

   private final Game_Wonders.Config readWonders() {
      FileHandle handle = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "wonders/" + "wonders.json");
      String fileContent = handle.readString();
      Json json = new Json();
      json.setElementType(Game_Wonders.Config.class, "wonders", Game_Wonders.Wonder.class);
      return json.fromJson(Game_Wonders.Config.class, fileContent);
   }

   public static class Config {
      private ArrayList wonders;
      private String name;
   }

   public static class Wonder {
      public String Name;
      public int x;
      public int y;
      public int SinceYear;
      public int UntilYear;
      public String Image;
      public String Wiki;
   }
}
