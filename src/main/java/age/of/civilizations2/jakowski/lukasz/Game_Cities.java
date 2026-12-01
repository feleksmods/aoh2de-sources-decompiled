package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.util.List;

public class Game_Cities {
   public final List<City> loadCities() {
      List<City> nCities = new ArrayList<>();
      new Game_Cities.Config();

      try {
         Game_Cities.Config citiesData = this.readCities("cities.json");

         for (Object e : citiesData.cities) {
            Game_Cities.GameCity oCityData = (Game_Cities.GameCity)e;
            nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city));
         }
      } catch (GdxRuntimeException var10) {
      }

      try {
         Game_Cities.Config var11 = this.readCities("cities_1.json");

         for (Object e : var11.cities) {
            Game_Cities.GameCity oCityData = (Game_Cities.GameCity)e;
            nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city2));
         }
      } catch (GdxRuntimeException var9) {
      }

      try {
         Game_Cities.Config var12 = this.readCities("cities_2.json");

         for (Object e : var12.cities) {
            Game_Cities.GameCity oCityData = (Game_Cities.GameCity)e;
            nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city3));
         }
      } catch (GdxRuntimeException var8) {
      }

      try {
         Game_Cities.Config var13 = this.readCities("cities_3.json");

         for (Object e : var13.cities) {
            Game_Cities.GameCity oCityData = (Game_Cities.GameCity)e;
            nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city4));
         }
      } catch (GdxRuntimeException var7) {
      }

      try {
         Game_Cities.Config var14 = this.readCities("cities_4.json");

         for (Object e : var14.cities) {
            Game_Cities.GameCity oCityData = (Game_Cities.GameCity)e;
            nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city5));
         }
      } catch (GdxRuntimeException var6) {
      }

      return nCities;
   }

   private final Game_Cities.Config readCities(String nFileName) {
      Json json = new Json();
      json.setElementType(Game_Cities.Config.class, "cities", Game_Cities.GameCity.class);
      return json.fromJson(Game_Cities.Config.class, FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "cities/" + nFileName).reader("UTF8"));
   }

   public static class Config {
      private ArrayList cities;
      private String name;
   }

   public static class GameCity {
      public String Name;
      public int x;
      public int y;
      public int p;
   }
}
