package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter.OutputType;

public class EventsJ {
   public static Json getJson() {
      Json json = new Json();
      json.setTypeName("class");
      json.setUsePrototypes(false);
      json.setIgnoreUnknownFields(true);
      json.setOutputType(OutputType.javascript);
      return json;
   }

   public static boolean loadEventsJ() {
      try {
         FileHandle file;
         if (CFG.core.getGameScenars().isInternal.get(CFG.core.getScenarioID())) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + CFG.core.getGameScenars().lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + "eventsJ/"
                  + "Age_of_History.txt"
            );
         } else {
            try {
               file = Gdx.files
                  .local(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + CFG.core.getGameScenars().lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "/"
                        + "eventsJ/"
                        + "Age_of_History.txt"
                  );
            } catch (Exception ex) {
               file = FileManager.loadFile(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + CFG.core.getGameScenars().lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + "eventsJ/"
                     + "Age_of_History.txt"
               );
            }
         }

         CFG.eventsManager.events.lEvents.clear();
         CFG.eventsManager.events.iEventsSize = 0;
         if (file.exists()) {
            String tempTags = file.readString();
            String[] tagsSPLITED = tempTags.split(";");
            Json json = getJson();
            if (CFG.core.getGameScenars().isInternal.get(CFG.core.getScenarioID())) {
               int i = 0;

               for (int iSize = tagsSPLITED.length; i < iSize; i++) {
                  FileHandle fileE = FileManager.loadFile(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + CFG.core.getGameScenars().lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "/"
                        + "eventsJ/"
                        + tagsSPLITED[i]
                        + ".txt"
                  );
                  if (fileE.exists()) {
                     Event_GameData event = json.fromJson(Event_GameData.class, fileE.readString());
                     CFG.eventsManager.events.lEvents.add(event);
                  }
               }
            } else {
               int i = 0;

               for (int iSize = tagsSPLITED.length; i < iSize; i++) {
                  FileHandle fileE;
                  if (Gdx.files
                     .local(
                        "map/"
                           + CFG.map.getFileActiveMapPath()
                           + "scenarios/"
                           + CFG.core.getGameScenars().lScenarios_TagsList.get(CFG.core.getScenarioID())
                           + "/"
                           + "eventsJ/"
                           + tagsSPLITED[i]
                           + ".txt"
                     )
                     .exists()) {
                     fileE = Gdx.files
                        .local(
                           "map/"
                              + CFG.map.getFileActiveMapPath()
                              + "scenarios/"
                              + CFG.core.getGameScenars().lScenarios_TagsList.get(CFG.core.getScenarioID())
                              + "/"
                              + "eventsJ/"
                              + tagsSPLITED[i]
                              + ".txt"
                        );
                  } else {
                     fileE = FileManager.loadFile(
                        "map/"
                           + CFG.map.getFileActiveMapPath()
                           + "scenarios/"
                           + CFG.core.getGameScenars().lScenarios_TagsList.get(CFG.core.getScenarioID())
                           + "/"
                           + "eventsJ/"
                           + tagsSPLITED[i]
                           + ".txt"
                     );
                  }

                  if (fileE.exists()) {
                     Event_GameData event = json.fromJson(Event_GameData.class, fileE.readString());
                     CFG.eventsManager.events.lEvents.add(event);
                  }
               }
            }

            CFG.eventsManager.events.iEventsSize = CFG.eventsManager.events.lEvents.size();
            return true;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public static void saveEventsJ() {
      try {
         FileHandle fileSave = FileManager.getSaveType(
            "map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "eventsJ/" + "Age_of_History.txt"
         );
         fileSave.writeString("", false);
         FileHandle fileSave2 = FileManager.getSaveType(
            "map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "eventsJ/" + "111_EventTagsAndNames.txt"
         );
         fileSave2.writeString("", false);
         int i = 0;

         for (int iSize = CFG.eventsManager.events.lEvents.size(); i < iSize; i++) {
            saveEventJ(i);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void saveEventJ(int i) {
      try {
         Json json = getJson();
         json.setTypeName("class");
         json.setUsePrototypes(false);
         json.setOutputType(OutputType.javascript);
         FileHandle file = FileManager.getSaveType(
            "map/"
               + CFG.map.getFileActiveMapPath()
               + "scenarios/"
               + CFG.CREATE_SCENARIO_GAME_DATA_TAG
               + "/"
               + "eventsJ/"
               + CFG.eventsManager.events.lEvents.get(i).getEventTag()
               + ".txt"
         );
         file.writeString(json.prettyPrint(CFG.eventsManager.events.lEvents.get(i)), false);
         FileHandle fileSave = FileManager.getSaveType(
            "map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "eventsJ/" + "Age_of_History.txt"
         );
         fileSave.writeString("" + CFG.eventsManager.events.lEvents.get(i).getEventTag() + ";", true);
         FileHandle fileSave2 = FileManager.getSaveType(
            "map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "eventsJ/" + "111_EventTagsAndNames.txt"
         );
         fileSave2.writeString(
            "" + CFG.eventsManager.events.lEvents.get(i).getEventTag() + ".txt -> " + CFG.eventsManager.events.lEvents.get(i).getEventName() + "\n", true
         );
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }
}
