package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap.Format;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.util.List;

public class EventTemplatesMGR {
   public static List<EventTemplatesMGR.Data_Templates> eventTemplates = new ArrayList<>();
   public static List<Image> bgTemplates = new ArrayList<>();
   public static List<Image> btnTemplates = new ArrayList<>();

   public static void loadEventTemplates() {
      try {
         FileHandle fileList = null;
         fileList = Gdx.files.internal("UI/events/templates/EventTemplates.json");
         if (fileList.exists()) {
            String fileContent = fileList.readString();
            Json json = new Json();
            json.setElementType(EventTemplatesMGR.ConfigTemplatesData.class, "Template", EventTemplatesMGR.Data_Templates.class);
            new EventTemplatesMGR.ConfigTemplatesData();
            EventTemplatesMGR.ConfigTemplatesData jsonx = json.fromJson(EventTemplatesMGR.ConfigTemplatesData.class, fileContent);

            for (Object e : jsonx.Template) {
               EventTemplatesMGR.Data_Templates tempData = (EventTemplatesMGR.Data_Templates)e;
               eventTemplates.add(tempData);
               bgTemplates.add(IMGManager.loadImage("UI/events/templates/" + tempData.BG_IMG, Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge));
               btnTemplates.add(
                  IMGManager.loadImage("UI/events/templates/" + tempData.BUTTON_IMG, Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge)
               );
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int i = 0; i < sUM.sUFS; i++) {
            if (FileManager.IS_MAC) {
               if (Gdx.files.external(sUM.sUF.get(i) + "UI/" + "events/" + "templates/" + "EventTemplates.json").exists()) {
                  FileHandle fileList = null;
                  fileList = Gdx.files.external(sUM.sUF.get(i) + "UI/" + "events/" + "templates/" + "EventTemplates.json");
                  String fileContent = fileList.readString();
                  Json json = new Json();
                  json.setElementType(EventTemplatesMGR.ConfigTemplatesData.class, "Template", EventTemplatesMGR.Data_Templates.class);
                  new EventTemplatesMGR.ConfigTemplatesData();
                  EventTemplatesMGR.ConfigTemplatesData var27 = json.fromJson(EventTemplatesMGR.ConfigTemplatesData.class, fileContent);

                  for (Object e : var27.Template) {
                     EventTemplatesMGR.Data_Templates tempData = (EventTemplatesMGR.Data_Templates)e;
                     eventTemplates.add(tempData);
                     bgTemplates.add(
                        IMGManager.loadImage("UI/events/templates/" + tempData.BG_IMG, Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge)
                     );
                     btnTemplates.add(
                        IMGManager.loadImage("UI/events/templates/" + tempData.BUTTON_IMG, Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge)
                     );
                  }
               }
            } else if (Gdx.files.internal(sUM.sUF.get(i) + "UI/" + "events/" + "templates/" + "EventTemplates.json").exists()) {
               FileHandle fileList = null;
               fileList = Gdx.files.internal(sUM.sUF.get(i) + "UI/" + "events/" + "templates/" + "EventTemplates.json");
               String fileContent = fileList.readString();
               Json json = new Json();
               json.setElementType(EventTemplatesMGR.ConfigTemplatesData.class, "Template", EventTemplatesMGR.Data_Templates.class);
               new EventTemplatesMGR.ConfigTemplatesData();
               EventTemplatesMGR.ConfigTemplatesData var26 = json.fromJson(EventTemplatesMGR.ConfigTemplatesData.class, fileContent);

               for (Object e : var26.Template) {
                  EventTemplatesMGR.Data_Templates tempData = (EventTemplatesMGR.Data_Templates)e;
                  eventTemplates.add(tempData);
                  bgTemplates.add(
                     IMGManager.loadImage("UI/events/templates/" + tempData.BG_IMG, Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge)
                  );
                  btnTemplates.add(
                     IMGManager.loadImage("UI/events/templates/" + tempData.BUTTON_IMG, Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge)
                  );
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int i = 0; i < sUM.sUII.size(); i++) {
            if (Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + "UI/" + "events/" + "templates/" + "EventTemplates.json").exists()) {
               FileHandle fileList = null;
               fileList = Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + "UI/" + "events/" + "templates/" + "EventTemplates.json");
               String fileContent = fileList.readString();
               Json json = new Json();
               json.setElementType(EventTemplatesMGR.ConfigTemplatesData.class, "Template", EventTemplatesMGR.Data_Templates.class);
               new EventTemplatesMGR.ConfigTemplatesData();
               EventTemplatesMGR.ConfigTemplatesData var28 = json.fromJson(EventTemplatesMGR.ConfigTemplatesData.class, fileContent);

               for (Object e : var28.Template) {
                  EventTemplatesMGR.Data_Templates tempData = (EventTemplatesMGR.Data_Templates)e;
                  eventTemplates.add(tempData);
                  bgTemplates.add(
                     IMGManager.loadImage("UI/events/templates/" + tempData.BG_IMG, Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge)
                  );
                  btnTemplates.add(
                     IMGManager.loadImage("UI/events/templates/" + tempData.BUTTON_IMG, Format.RGBA8888, TextureFilter.Linear, TextureWrap.ClampToEdge)
                  );
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static class ConfigTemplatesData {
      public String Age_of_History_Definitive_Edition;
      public ArrayList Template;
   }

   public static class Data_Templates {
      public String TAG;
      public String BG_IMG;
      public String DEFAULT_IMG;
      public int imgPosX = 0;
      public int imgPosY = 0;
      public int imgWidth = 10;
      public int imgHeight = 10;
      public int titlePosX = 0;
      public int titlePosY = 0;
      public int titleWidth = 10;
      public int titleHeight = 10;
      public int[] titleColor;
      public int descPosX = 0;
      public int descPosY = 0;
      public int descWidth = 10;
      public int[] descColor;
      public String BUTTON_IMG;
      public int btnPosX = 0;
      public int btnPosY = 0;
      public int btnWidth = 0;
      public int btnHeight = 0;
      public boolean nextButtonBelow = true;
      public int[] btnColor;
   }
}
