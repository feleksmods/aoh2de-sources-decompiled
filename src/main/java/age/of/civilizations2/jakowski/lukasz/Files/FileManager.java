package age.of.civilizations2.jakowski.lukasz.Files;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import java.nio.ByteBuffer;

public class FileManager {
   public static FileManager.LoadInterface loadInterface;
   public static boolean IS_MAC = false;

   public static FileHandle getSaveType(String sFile) {
      return loadInterface.getSaveType(sFile);
   }

   public static void initLoadInterface() {
      if (CFG.getIsDesktop()) {
         if (IS_MAC) {
            loadInterface = new FileManager.LoadInterface() {
               @Override
               public FileHandle loadFile(String sFile) {
                  for (int i = 0; i < sUM.sUFS; i++) {
                     if (Gdx.files.external(sUM.sUF.get(i) + sFile).exists()) {
                        return Gdx.files.external(sUM.sUF.get(i) + sFile);
                     }

                     if (Gdx.files.internal(sUM.sUF.get(i) + sFile).exists()) {
                        return Gdx.files.internal(sUM.sUF.get(i) + sFile);
                     }
                  }

                  for (int i = 0; i < sUM.sUIIS; i++) {
                     if (Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + sFile).exists()) {
                        return Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + sFile);
                     }
                  }

                  return Gdx.files.external(sFile).exists() ? Gdx.files.external(sFile) : Gdx.files.internal(sFile);
               }

               @Override
               public FileHandle getSaveType(String sFile) {
                  return Gdx.files.external(sFile);
               }
            };
         } else {
            loadInterface = new FileManager.LoadInterface() {
               @Override
               public FileHandle loadFile(String sFile) {
                  for (int i = 0; i < sUM.sUFS; i++) {
                     if (Gdx.files.internal(sUM.sUF.get(i) + sFile).exists()) {
                        return Gdx.files.internal(sUM.sUF.get(i) + sFile);
                     }
                  }

                  for (int i = 0; i < sUM.sUIIS; i++) {
                     if (Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + sFile).exists()) {
                        return Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + sFile);
                     }
                  }

                  return Gdx.files.internal(sFile);
               }

               @Override
               public FileHandle getSaveType(String sFile) {
                  return Gdx.files.local(sFile);
               }
            };
         }
      } else {
         loadInterface = new FileManager.LoadInterface() {
            @Override
            public FileHandle loadFile(String sFile) {
               return Gdx.files.local(sFile).exists() ? Gdx.files.local(sFile) : Gdx.files.internal(sFile);
            }

            @Override
            public FileHandle getSaveType(String sFile) {
               return Gdx.files.local(sFile);
            }
         };
      }
   }

   public static FileHandle loadFile(String sFile) {
      return loadInterface.loadFile(sFile);
   }

   public boolean saveFile(String name, ByteBuffer data) {
      try {
         return sUM.sUR.fileWrite(name, data);
      } catch (Exception var4) {
         return false;
      }
   }

   public int loadFile(String name, ByteBuffer buffer) {
      try {
         return sUM.sUR.fileRead(name, buffer);
      } catch (Exception var4) {
         return -1;
      }
   }

   public boolean deleteFile(String name) {
      return sUM.sUR.fileDelete(name);
   }

   public boolean fileExists(String name) {
      return sUM.sUR.fileExists(name);
   }

   public int getFileSize(String name) {
      return sUM.sUR.getFileSize(name);
   }

   public int getFileCount() {
      return sUM.sUR.getFileCount();
   }

   public String getFileName(int index) {
      return sUM.sUR.getFileNameAndSize(index, null);
   }

   public boolean forgetFile(String name) {
      return sUM.sUR.fileForget(name);
   }

   public boolean persistFile(String name) {
      return sUM.sUR.filePersisted(name);
   }

   public interface LoadInterface {
      FileHandle loadFile(String var1);

      FileHandle getSaveType(String var1);
   }
}
