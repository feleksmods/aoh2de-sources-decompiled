package age.of.civilizations2.jakowski.lukasz.Menus.Editors.GameCivs;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilization_GameData3;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Image;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.RenderProvince;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Classic_Wiki;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_LR_Line;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Menu_Editor_GameCivs extends Menu {
   private List<String> lCivsTags = null;
   private List<Image> lFlags = new ArrayList<>();
   private List<Integer> lLoadedFlags_TagsIDs = new ArrayList<>();

   public Menu_Editor_GameCivs() {
      this.lCivsTags = new ArrayList<>();
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(new Button_Classic_LR_Line(null, -1, 0, CFG.PADD, CFG.GAMEWIDTH, CFG.BUTTON_H, true));
      String[] tagsSPLITED = null;
      if (CFG.getIsDesktop() && !FileManager.IS_MAC) {
         List<String> tempFiles = CFG.getFileNames_O("game/civilizations/");
         int i = 0;

         for (int iSize = tempFiles.size(); i < iSize; i++) {
            if (tempFiles.get(i).equals("Age_of_Civilizations")) {
               tempFiles.remove(i);
               break;
            }
         }

         tagsSPLITED = new String[tempFiles.size()];
         i = 0;

         for (int iSize = tempFiles.size(); i < iSize; i++) {
            tagsSPLITED[i] = tempFiles.get(i);
         }
      } else {
         FileHandle tempFileT = FileManager.loadFile("game/civilizations/Age_of_Civilizations");
         String tempT = tempFileT.readString();
         tagsSPLITED = tempT.split(";");
      }

      List<String> lTempNames = new ArrayList<>();
      List<String> lTempTags = new ArrayList<>();
      if (CFG.sSearch != null && CFG.sSearch.length() > 0) {
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            if (CFG.lang.getCiv(tagsSPLITED[i]).toLowerCase().indexOf(CFG.sSearch.toLowerCase()) >= 0) {
               lTempNames.add(CFG.lang.getCiv(tagsSPLITED[i]));
               lTempTags.add(tagsSPLITED[i]);
            }
         }

         for (int nPosY = 0; lTempNames.size() > 0; nPosY++) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)) + " [" + lTempTags.get(toAddID) + "]",
                  50,
                  0,
                  CFG.BUTTON_H * (nPosY + 1) + CFG.PADD * (nPosY + 2),
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H,
                  true
               )
            );
            menuElements.add(
               new Button_Classic_Classic_Wiki(
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H * (nPosY + 1) + CFG.PADD * (nPosY + 2),
                  CFG.BUTTON_W + CFG.BUTTON_W / 2,
                  CFG.BUTTON_H,
                  true
               )
            );
            this.lCivsTags.add(lTempTags.get(toAddID));
            lTempNames.remove(toAddID);
            lTempTags.remove(toAddID);
         }
      } else if (CFG.chosenAlphabetCharachter == null) {
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            lTempNames.add(CFG.lang.getCiv(tagsSPLITED[i]));
            lTempTags.add(tagsSPLITED[i]);
         }

         for (int nPosY = 0; lTempNames.size() > 0; nPosY++) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)) + " [" + lTempTags.get(toAddID) + "]",
                  50,
                  0,
                  CFG.BUTTON_H * (nPosY + 1) + CFG.PADD * (nPosY + 2),
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H,
                  true
               )
            );
            menuElements.add(
               new Button_Classic_Classic_Wiki(
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H * (nPosY + 1) + CFG.PADD * (nPosY + 2),
                  CFG.BUTTON_W + CFG.BUTTON_W / 2,
                  CFG.BUTTON_H,
                  true
               )
            );
            this.lCivsTags.add(lTempTags.get(toAddID));
            lTempNames.remove(toAddID);
            lTempTags.remove(toAddID);
         }
      } else {
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            String name = CFG.lang.getCiv(tagsSPLITED[i]);
            if (!name.isEmpty() && name.charAt(0) == CFG.chosenAlphabetCharachter.charAt(0)) {
               lTempNames.add(name);
               lTempTags.add(tagsSPLITED[i]);
            }
         }

         for (int nPosY = 0; lTempNames.size() > 0; nPosY++) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)) + " [" + lTempTags.get(toAddID) + "]",
                  50,
                  0,
                  CFG.BUTTON_H * (nPosY + 1) + CFG.PADD * (nPosY + 2),
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H,
                  true
               )
            );
            menuElements.add(
               new Button_Classic_Classic_Wiki(
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H * (nPosY + 1) + CFG.PADD * (nPosY + 2),
                  CFG.BUTTON_W + CFG.BUTTON_W / 2,
                  CFG.BUTTON_H,
                  true
               )
            );
            this.lCivsTags.add(lTempTags.get(toAddID));
            lTempNames.remove(toAddID);
            lTempTags.remove(toAddID);
         }
      }

      this.initMenu(
         null,
         0,
         CFG.BUTTON_H * 3 / 4 + CFG.BUTTON_H + CFG.PADD * 2,
         CFG.GAMEWIDTH,
         CFG.GAMEHEIGHT - CFG.BUTTON_H * 3 / 4 - CFG.BUTTON_H - CFG.PADD - (CFG.BUTTON_H + CFG.PADD * 2),
         menuElements
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
      this.getMenuElem(0).setTextE(CFG.lang.get("AddCivilization"));
   }

   @Override
   public void updateMenuElements_IsInView() {
      super.updateMenuElements_IsInView();
      int tempRandomButton = 1;

      for (int i = tempRandomButton; i < this.getMenuElemsSize(); i += 2) {
         int tempTagID = this.getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
         if (this.getMenuElem(i).getIsInView()) {
            if (tempTagID < 0) {
               this.loadFlag((i - tempRandomButton) / 2);
            }
         } else if (tempTagID >= 0) {
            this.lFlags.get(tempTagID).getTexture().dispose();
            this.lFlags.set(tempTagID, null);
            this.lFlags.remove(tempTagID);
            this.lLoadedFlags_TagsIDs.remove(tempTagID);
         }
      }
   }

   private final int getIsLoaded(String nCivTag) {
      for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
         if (this.lCivsTags.get(this.lLoadedFlags_TagsIDs.get(i)).equals(nCivTag)) {
            return i;
         }
      }

      return -1;
   }

   private final int getFlagID(int nCivTagID) {
      for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
         if (this.lLoadedFlags_TagsIDs.get(i) == nCivTagID) {
            return i;
         }
      }

      return 0;
   }

   private final void loadFlag(int nCivTagID) {
      try {
         try {
            this.lFlags.add(new Image(new Texture(FileManager.loadFile("game/flags/" + this.lCivsTags.get(nCivTagID) + ".png")), TextureFilter.Nearest));
         } catch (GdxRuntimeException e) {
            this.lFlags
               .add(
                  new Image(
                     new Texture(FileManager.loadFile("game/flags/" + CFG.ideologiesMgr.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")),
                     TextureFilter.Nearest
                  )
               );
         }
      } catch (GdxRuntimeException e) {
         this.lFlags.add(new Image(new Texture(FileManager.loadFile("game/flagsXH/ran.png")), TextureFilter.Nearest));
      }

      this.lLoadedFlags_TagsIDs.add(nCivTagID);
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      super.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      super.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      int tempRandomButton = 1;

      try {
         for (int i = tempRandomButton; i < this.getMenuElemsSize(); i += 2) {
            if (this.getMenuElem(i).getIsInView()) {
               this.lFlags
                  .get(this.getFlagID((i - tempRandomButton) / 2))
                  .drawO(
                     oSB,
                     this.getMenuElem(i).getPosXE() + this.getMenuElem(i).getTextPosElem() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
                     this.getMenuElem(i).getPosY()
                        + this.getMenuPosY()
                        + this.getMenuElem(i).getHeightE() / 2
                        - CFG.CIV_FLAG_HEIGHT / 2
                        - this.lFlags.get(this.getFlagID((i - tempRandomButton) / 2)).getHeight()
                        + iTranslateY,
                     CFG.CIV_FLAG_WIDTH,
                     CFG.CIV_FLAG_HEIGHT
                  );
               IMGManager.getIMG(Images.flagRectSmall)
                  .drawO(
                     oSB,
                     this.getMenuElem(i).getPosXE() + this.getMenuElem(i).getTextPosElem() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
                     this.getMenuElem(i).getPosY() + this.getMenuPosY() + this.getMenuElem(i).getHeightE() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY
                  );
            }
         }
      } catch (IndexOutOfBoundsException var7) {
      } catch (NullPointerException var8) {
      }

      super.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public final void actionEL(int iID) {
      switch (iID) {
         case 0:
            CFG.editorCivilization_GameData = new Civilization_GameData3();
            CFG.menus.setMenuID(View.eEDITOR_GAME_CIVS_EDIT);
            RenderProvince.updateDrawProvinces();
            CFG.menus.getColorPicker().setPosX(CFG.PADD * 3);
            CFG.menus.getColorPicker().setPosY(CFG.BUTTON_H * 3 + CFG.BUTTON_H * 3 / 4 + CFG.PADD * 8);
            return;
         default:
            if (iID % 2 == 1) {
               String tempCivTag = this.lCivsTags.get((iID - 1) / 2);
               FileHandle file = FileManager.loadFile("game/civilizations/" + tempCivTag);

               try {
                  CFG.editorCivilization_GameData = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                  CFG.menus.setMenuID(View.eEDITOR_GAME_CIVS_EDIT);
                  RenderProvince.updateDrawProvinces();
                  CFG.menus.getColorPicker().setPosX(CFG.PADD * 3);
                  CFG.menus.getColorPicker().setPosY(CFG.BUTTON_H * 3 + CFG.BUTTON_H * 3 / 4 + CFG.PADD * 8);
               } catch (ClassNotFoundException var6) {
               } catch (IOException var7) {
               }
            } else {
               String tempCivTag = this.lCivsTags.get((iID - 1) / 2);

               try {
                  FileHandle readFile = FileManager.loadFile("game/civilizations_informations/" + tempCivTag);
                  String sLine = readFile.readString();
                  Gdx.net.openURI("https://en.wikipedia.org/wiki/" + sLine);
               } catch (GdxRuntimeException ex) {
                  FileHandle fileSave = FileManager.getSaveType("game/civilizations_informations/" + tempCivTag);
                  fileSave.writeString(
                     ""
                        + this.getMenuElem(iID - 1)
                           .getTextE()
                           .substring(this.getMenuElem(iID - 1).getTextE().indexOf(45) + 2, this.getMenuElem(iID - 1).getTextE().length())
                           .replace(' ', '_'),
                     false
                  );
                  Gdx.net
                     .openURI(
                        "https://en.wikipedia.org/wiki/"
                           + this.getMenuElem(iID - 1)
                              .getTextE()
                              .substring(this.getMenuElem(iID - 1).getTextE().indexOf(45) + 2, this.getMenuElem(iID - 1).getTextE().length())
                              .replace(' ', '_')
                     );
               }
            }
      }
   }

   @Override
   public void onBackPressed() {
      CFG.menus.setMenuID(View.eEDITOR);
      this.disposeData();
   }

   @Override
   public void setVisibleM(boolean visible) {
      super.setVisibleM(visible);
      if (!visible) {
         this.disposeData();
      }
   }

   public void disposeData() {
      for (int i = 0; i < this.lFlags.size(); i++) {
         this.lFlags.get(i).getTexture().dispose();
      }

      this.lFlags.clear();
      this.lLoadedFlags_TagsIDs.clear();
      this.lCivsTags.clear();
   }
}
