package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Button_Diplomacy_Migrate2;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import java.io.OutputStream;

public class UnionsManager {
   public Union_GameData createUnion_Data;
   public Unions_GameData unions;

   public UnionsManager() {
      try {
         try {
            FileHandle file;
            if (FileManager.IS_MAC) {
               file = Gdx.files.external("game/unions/data");
            } else {
               file = Gdx.files.local("game/unions/data");
            }

            try {
               this.unions = (Unions_GameData)CFG.deserialize(file.readBytes());
            } catch (ClassNotFoundException var6) {
            } catch (IOException var7) {
            }
         } catch (GdxRuntimeException er) {
            FileHandle file = FileManager.loadFile("game/unions/data");

            try {
               this.unions = (Unions_GameData)CFG.deserialize(file.readBytes());
            } catch (ClassNotFoundException var4) {
            } catch (IOException var5) {
            }
         }
      } catch (GdxRuntimeException e) {
         this.unions = new Unions_GameData();
      }

      Button_Diplomacy_Migrate2.updateT();
   }

   public final void saveUnions() {
      if (this.unions.lUnions.size() > 0) {
         OutputStream osData = null;

         try {
            FileHandle fileUnions;
            if (FileManager.IS_MAC) {
               fileUnions = Gdx.files.external("game/unions/data");
            } else {
               fileUnions = Gdx.files.local("game/unions/data");
            }

            fileUnions.writeBytes(CFG.serialize(this.unions), false);
         } catch (IOException var11) {
         } finally {
            if (osData != null) {
               try {
                  osData.close();
               } catch (Exception var10) {
               }
            }
         }
      }
   }

   public final String getUnionTag(String nTag) {
      String[] tData = nTag.split(";");

      for (int i = 0; i < tData.length; i++) {
         tData[i] = CFG.ideologiesMgr.getRealTag(tData[i]);
      }

      for (int i = 0; i < this.unions.lUnions.size(); i++) {
         for (int j = 0; j < this.unions.lUnions.get(i).lCivsTags.size(); j++) {
            boolean found = false;

            for (int k = 0; k < tData.length; k++) {
               if (tData[k].equals(this.unions.lUnions.get(i).lCivsTags.get(j))) {
                  found = true;
                  break;
               }
            }

            if (!found) {
               break;
            }

            if (j == this.unions.lUnions.get(i).lCivsTags.size() - 1 && tData.length == this.unions.lUnions.get(i).lCivsTags.size()) {
               for (int k = 0; k < CFG.core.getCivsSize(); k++) {
                  if (this.unions.lUnions.get(i).lCreateCivTag.equals(CFG.core.getCiv(k).getCivTag())) {
                     return "";
                  }
               }

               return this.unions.lUnions.get(i).lCreateCivTag;
            }
         }
      }

      return "";
   }
}
