package age.of.civilizations2.jakowski.lukasz.Menus.Civs.Select;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Image;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Classic_Wiki;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Z_Other.DialogType;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import java.util.List;

public class Menu_CreateScenario_Civilizations_Select_List extends Menu {
   public static List<String> civsTags = new ArrayList<>();
   public static List<String> civsNames = new ArrayList<>();
   private List<Image> lFlagsLoaded = new ArrayList<>();
   private List<Integer> loadedFlags_TagsIDs = new ArrayList<>();
   public static List<String> allTags = new ArrayList<>();
   public static List<String> allNames = new ArrayList<>();

   public Menu_CreateScenario_Civilizations_Select_List() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      if (allTags.isEmpty()) {
         allTags.clear();
         if (CFG.getIsDesktop() && !FileManager.IS_MAC) {
            List<String> tempFiles = CFG.getFileNames_O_Classic("game/civilizations/");
            int i = 0;

            for (int iSize = tempFiles.size(); i < iSize; i++) {
               if (tempFiles.get(i).equals("Age_of_Civilizations")) {
                  tempFiles.remove(i);
                  break;
               }
            }

            i = 0;

            for (int iSize = tempFiles.size(); i < iSize; i++) {
               allTags.add(tempFiles.get(i));
            }
         } else {
            String[] tagsSPLITED = null;
            FileHandle tempFileT = FileManager.loadFile("game/civilizations/Age_of_Civilizations");
            String tempT = tempFileT.readString();
            tagsSPLITED = tempT.split(";");
            int i = 0;

            for (int iSize = tagsSPLITED.length; i < iSize; i++) {
               allTags.add(tagsSPLITED[i]);
            }
         }

         if (CFG.getIsDesktop()) {
            try {
               for (int i = 0; i < sUM.sUFS; i++) {
                  try {
                     FileHandle[] files;
                     if (FileManager.IS_MAC) {
                        files = Gdx.files.external(sUM.sUF.get(i) + "game/" + "civilizations/").list();
                     } else {
                        files = Gdx.files.internal(sUM.sUF.get(i) + "game/" + "civilizations/").list();
                     }

                     for (FileHandle file : files) {
                        if (file.name().indexOf("Age_of_Civilizations") < 0 && !allTags.contains(file.name())) {
                           allTags.add(file.name());
                        }
                     }
                  } catch (Exception var14) {
                  }
               }

               for (int i = 0; i < sUM.sUIIS; i++) {
                  try {
                     FileHandle[] files = Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + "game/" + "civilizations/").list();

                     for (FileHandle file : files) {
                        if (file.name().indexOf("Age_of_Civilizations") < 0 && !allTags.contains(file.name())) {
                           allTags.add(file.name());
                        }
                     }
                  } catch (Exception var13) {
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            try {
               for (int i = 0; i < sUM.sUFS; i++) {
                  try {
                     FileHandle[] files;
                     if (FileManager.IS_MAC) {
                        files = Gdx.files.external(sUM.sUF.get(i) + "game/" + "civilizations_editor/").list();
                     } else {
                        files = Gdx.files.internal(sUM.sUF.get(i) + "game/" + "civilizations_editor/").list();
                     }

                     for (FileHandle file : files) {
                        if (file.name().indexOf("Age_of_Civilizations") < 0 && !allTags.contains(file.name())) {
                           allTags.add(file.name());
                        }
                     }
                  } catch (Exception var11) {
                  }
               }

               for (int i = 0; i < sUM.sUIIS; i++) {
                  try {
                     FileHandle[] files = Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + "game/" + "civilizations_editor/").list();

                     for (FileHandle file : files) {
                        if (file.name().indexOf("Age_of_Civilizations") < 0 && !allTags.contains(file.name())) {
                           allTags.add(file.name());
                        }
                     }
                  } catch (Exception var10) {
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         try {
            String[] tagsSPLITED_ED = new String[0];
            FileHandle tempFileT_ED = null;
            if (CFG.isAndroid()) {
               tempFileT_ED = Gdx.files.local("game/civilizations_editor/Age_of_Civilizations");
            } else {
               tempFileT_ED = FileManager.loadFile("game/civilizations_editor/Age_of_Civilizations");
            }

            String tempT_ED = tempFileT_ED.readString();
            tagsSPLITED_ED = tempT_ED.split(";");
            int i = 0;

            for (int iSize = tagsSPLITED_ED.length; i < iSize; i++) {
               if (!allTags.contains(tagsSPLITED_ED[i])) {
                  allTags.add(tagsSPLITED_ED[i]);
               }
            }
         } catch (GdxRuntimeException var9) {
         }
      }

      try {
         if (allNames.isEmpty() || allNames.size() != allTags.size()) {
            allNames.clear();
            int i = 0;

            for (int iSize = allTags.size(); i < iSize; i++) {
               String name = CFG.lang.getCiv(allTags.get(i));
               if (name != null && !name.isEmpty()) {
                  allNames.add(name);
               } else {
                  allTags.remove(i--);
                  iSize--;
               }
            }
         }
      } catch (Exception var8) {
      }

      civsTags = new ArrayList<>();
      civsNames = new ArrayList<>();
      List<String> lTempNames = new ArrayList<>();
      List<String> lTempTags = new ArrayList<>();
      if (CFG.sSearch != null && CFG.sSearch.length() > 0) {
         int i = 0;

         for (int iSize = allTags.size(); i < iSize; i++) {
            if (allNames.get(i).toLowerCase().indexOf(CFG.sSearch.toLowerCase()) >= 0 && !CFG.isInTheCivGameTag(allTags.get(i))) {
               lTempNames.add(allNames.get(i));
               lTempTags.add(allTags.get(i));
            }
         }

         CFG.menus.menuCreateScenario_SelectCivilizations_UpdateTitle(lTempNames.size());
         i = 0;
         int tID = 0;

         while (!lTempNames.isEmpty()) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)) + " [" + lTempTags.get(toAddID) + "]",
                  (int)(50.0F * CFG.GUI_SCALE),
                  0,
                  CFG.BUTTON_H * i + CFG.PADD * (i + 1),
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H,
                  true
               )
            );
            menuElements.add(
               new Button_Classic_Classic_Wiki(
                  tID++,
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H * i + CFG.PADD * (i + 1),
                  CFG.BUTTON_W + CFG.BUTTON_W / 2,
                  CFG.BUTTON_H,
                  true
               ) {
                  @Override
                  public void buildElemHover() {
                     try {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Wiki") + ": "));
                        nData.add(
                           new ME_Hover_2Type_Text(
                              CFG.getWikiInforLinkClear(Menu_CreateScenario_Civilizations_Select_List.civsTags.get(this.getTextPosElem())),
                              CFG.COLOR_HOVER_TITLE
                           )
                        );
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        this.menuElemHover = new ME_Hover_v2(nElements);
                     } catch (IndexOutOfBoundsException ex) {
                        super.buildElemHover();
                     }
                  }
               }
            );
            civsTags.add(lTempTags.get(toAddID));
            civsNames.add(lTempNames.get(toAddID));
            lTempNames.remove(toAddID);
            lTempTags.remove(toAddID);
            i++;
         }
      } else if (CFG.chosenAlphabetCharachter == null) {
         menuElements.add(new Button_Classic(null, -1, 0, CFG.PADD, CFG.GAMEWIDTH, CFG.BUTTON_H, true) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("EverySingleTimeRandomCiv")));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         });
         int i = 0;

         for (int iSize = allTags.size(); i < iSize; i++) {
            if (!CFG.isInTheCivGameTag(allTags.get(i))) {
               lTempNames.add(allNames.get(i));
               lTempTags.add(allTags.get(i));
            }
         }

         CFG.menus.menuCreateScenario_SelectCivilizations_UpdateTitle(lTempNames.size());
         i = 0;
         int tID = 0;

         while (!lTempNames.isEmpty()) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)) + " [" + lTempTags.get(toAddID) + "]",
                  (int)(50.0F * CFG.GUI_SCALE),
                  0,
                  CFG.BUTTON_H * (i + 1) + CFG.PADD * (i + 2),
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H,
                  true
               )
            );
            menuElements.add(
               new Button_Classic_Classic_Wiki(
                  tID++,
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H * (i + 1) + CFG.PADD * (i + 2),
                  CFG.BUTTON_W + CFG.BUTTON_W / 2,
                  CFG.BUTTON_H,
                  true
               ) {
                  @Override
                  public void buildElemHover() {
                     try {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Wiki") + ": "));
                        nData.add(
                           new ME_Hover_2Type_Text(
                              CFG.getWikiInforLinkClear(Menu_CreateScenario_Civilizations_Select_List.civsTags.get(this.getTextPosElem())),
                              CFG.COLOR_HOVER_TITLE
                           )
                        );
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        this.menuElemHover = new ME_Hover_v2(nElements);
                     } catch (IndexOutOfBoundsException ex) {
                        super.buildElemHover();
                     }
                  }
               }
            );
            civsTags.add(lTempTags.get(toAddID));
            civsNames.add(lTempNames.get(toAddID));
            lTempNames.remove(toAddID);
            lTempTags.remove(toAddID);
            i++;
         }
      } else {
         int i = 0;

         for (int iSize = allTags.size(); i < iSize; i++) {
            if (allNames.get(i).charAt(0) == CFG.chosenAlphabetCharachter.charAt(0) && !CFG.isInTheCivGameTag(allTags.get(i))) {
               lTempNames.add(allNames.get(i));
               lTempTags.add(allTags.get(i));
            }
         }

         CFG.menus.menuCreateScenario_SelectCivilizations_UpdateTitle(lTempNames.size());
         i = 0;
         int tID = 0;

         while (!lTempNames.isEmpty()) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)) + " [" + lTempTags.get(toAddID) + "]",
                  (int)(50.0F * CFG.GUI_SCALE),
                  0,
                  CFG.BUTTON_H * i + CFG.PADD * (i + 1),
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H,
                  true
               )
            );
            menuElements.add(
               new Button_Classic_Classic_Wiki(
                  tID++,
                  CFG.GAMEWIDTH - (CFG.BUTTON_W + CFG.BUTTON_W / 2),
                  CFG.BUTTON_H * i + CFG.PADD * (i + 1),
                  CFG.BUTTON_W + CFG.BUTTON_W / 2,
                  CFG.BUTTON_H,
                  true
               ) {
                  @Override
                  public void buildElemHover() {
                     try {
                        List<MEHover_2E> nElements = new ArrayList<>();
                        List<ME_Hover_2Type> nData = new ArrayList<>();
                        nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Wiki") + ": "));
                        nData.add(
                           new ME_Hover_2Type_Text(
                              CFG.getWikiInforLinkClear(Menu_CreateScenario_Civilizations_Select_List.civsTags.get(this.getTextPosElem())),
                              CFG.COLOR_HOVER_TITLE
                           )
                        );
                        nElements.add(new MEHover_2E(nData));
                        nData.clear();
                        this.menuElemHover = new ME_Hover_v2(nElements);
                     } catch (IndexOutOfBoundsException ex) {
                        super.buildElemHover();
                     }
                  }
               }
            );
            civsTags.add(lTempTags.get(toAddID));
            civsNames.add(lTempNames.get(toAddID));
            lTempNames.remove(toAddID);
            lTempTags.remove(toAddID);
            i++;
         }
      }

      this.initMenu(
         null,
         0,
         CFG.BUTTON_H * 3 / 4 + CFG.BUTTON_H + CFG.PADD,
         CFG.GAMEWIDTH,
         CFG.GAMEHEIGHT - CFG.BUTTON_H * 3 / 4 - CFG.BUTTON_H - CFG.BUTTON_H - CFG.PADD * 2,
         menuElements,
         true,
         false
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
      if (CFG.chosenAlphabetCharachter == null && CFG.sSearch == null) {
         this.getMenuElem(0).setTextE(CFG.lang.get("RandomCivilization"));
      }
   }

   @Override
   public void updateMenuElements_IsInView() {
      super.updateMenuElements_IsInView();
      int tempRandomButton = CFG.chosenAlphabetCharachter == null && CFG.sSearch == null ? 1 : 0;

      for (int i = tempRandomButton; i < this.getMenuElemsSize(); i += 2) {
         int tempTagID = this.getIsLoaded(civsTags.get((i - tempRandomButton) / 2));
         if (this.getMenuElem(i).getIsInView()) {
            if (tempTagID < 0) {
               this.loadFlag((i - tempRandomButton) / 2);
            }
         } else if (tempTagID >= 0) {
            this.lFlagsLoaded.get(tempTagID).getTexture().dispose();
            this.lFlagsLoaded.set(tempTagID, null);
            this.lFlagsLoaded.remove(tempTagID);
            this.loadedFlags_TagsIDs.remove(tempTagID);
         }
      }
   }

   private final int getIsLoaded(String nCivTag) {
      for (int i = 0; i < this.loadedFlags_TagsIDs.size(); i++) {
         if (civsTags.get(this.loadedFlags_TagsIDs.get(i)).equals(nCivTag)) {
            return i;
         }
      }

      return -1;
   }

   private final int getFlagID(int nCivTagID) {
      for (int i = 0; i < this.loadedFlags_TagsIDs.size(); i++) {
         if (this.loadedFlags_TagsIDs.get(i) == nCivTagID) {
            return i;
         }
      }

      return 0;
   }

   private final void loadFlag(int nCivTagID) {
      try {
         try {
            this.lFlagsLoaded.add(new Image(new Texture(FileManager.loadFile("game/flags/" + civsTags.get(nCivTagID) + ".png")), TextureFilter.Nearest));
         } catch (GdxRuntimeException e) {
            try {
               try {
                  this.lFlagsLoaded
                     .add(
                        new Image(
                           new Texture(FileManager.loadFile("game/flags/" + CFG.ideologiesMgr.getRealTag(civsTags.get(nCivTagID)) + ".png")),
                           TextureFilter.Nearest
                        )
                     );
               } catch (Exception ex) {
                  try {
                     this.lFlagsLoaded
                        .add(new Image(new Texture(FileManager.loadFile("game/flagsXH/" + civsTags.get(nCivTagID) + ".png")), TextureFilter.Nearest));
                  } catch (Exception exr) {
                     this.lFlagsLoaded
                        .add(
                           new Image(
                              new Texture(FileManager.loadFile("game/flagsXH/" + CFG.ideologiesMgr.getRealTag(civsTags.get(nCivTagID)) + ".png")),
                              TextureFilter.Nearest
                           )
                        );
                  }
               }
            } catch (GdxRuntimeException ex) {
               if (CFG.isAndroid()) {
                  try {
                     this.lFlagsLoaded
                        .add(
                           new Image(
                              new Texture(Gdx.files.local("game/civilizations_editor/" + civsTags.get(nCivTagID) + "/" + civsTags.get(nCivTagID) + "_FL.png")),
                              TextureFilter.Nearest
                           )
                        );
                  } catch (GdxRuntimeException erq) {
                     this.lFlagsLoaded
                        .add(
                           new Image(
                              new Texture(
                                 FileManager.loadFile("game/civilizations_editor/" + civsTags.get(nCivTagID) + "/" + civsTags.get(nCivTagID) + "_FL.png")
                              ),
                              TextureFilter.Nearest
                           )
                        );
                  }
               } else {
                  this.lFlagsLoaded
                     .add(
                        new Image(
                           new Texture(FileManager.loadFile("game/civilizations_editor/" + civsTags.get(nCivTagID) + "/" + civsTags.get(nCivTagID) + "_FL.png")),
                           TextureFilter.Nearest
                        )
                     );
               }
            }
         }
      } catch (GdxRuntimeException e) {
         this.lFlagsLoaded.add(new Image(new Texture(FileManager.loadFile("game/flagsXH/ran.png")), TextureFilter.Nearest));
      }

      this.loadedFlags_TagsIDs.add(nCivTagID);
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      super.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      super.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      int tempRandomButton = CFG.chosenAlphabetCharachter == null && CFG.sSearch == null ? 1 : 0;

      try {
         for (int i = tempRandomButton; i < this.getMenuElemsSize(); i += 2) {
            if (this.getMenuElem(i).getIsInView()) {
               int posX = this.getMenuElem(i).getPosXE()
                  + this.getMenuElem(i).getTextPosElem() / 2
                  - IMGManager.getIMG(Images.flagRect2).getWidth() / 2
                  + iTranslateX;
               int posY = this.getMenuElem(i).getPosY()
                  + this.getMenuPosY()
                  + this.getMenuElem(i).getHeightE() / 2
                  - IMGManager.getIMG(Images.flagRect2).getHeight() / 2
                  + iTranslateY;

               try {
                  oSB.setShader(Renderer.shaderAlpha);

                  try {
                     this.lFlagsLoaded.get(this.getFlagID((i - tempRandomButton) / 2)).getTexture().bind(1);
                  } catch (Exception ex) {
                     IMGManager.getIMG(Images.randomCivilizationFlag).getTexture().bind(1);
                  }

                  Gdx.gl.glActiveTexture(33984);
                  IMGManager.getIMG(Images.flagRect2Mask)
                     .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagRect2Mask).getWidth(), IMGManager.getIMG(Images.flagRect2Mask).getHeight());
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               } finally {
                  oSB.flush();
                  oSB.setShader(AoCGame.shaderDef);
                  IMGManager.getIMG(Images.flagRect2)
                     .draw(oSB, posX, posY, IMGManager.getIMG(Images.flagRect2).getWidth(), IMGManager.getIMG(Images.flagRect2).getHeight());
               }
            }
         }
      } catch (Exception var18) {
      }

      super.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public final void actionEL(int iID) {
      switch (iID) {
         case 0:
            if (CFG.chosenAlphabetCharachter == null && CFG.sSearch == null) {
               this.onBack();
               CFG.core.createScenarioAddCivilization("ran", CFG.core.getActiveProvID(), true);
               CFG.core.randomCivilizationColor(CFG.core.getCivsSize() - 1);
               int iRandomCivID = 1;

               for (int i = 1; i < CFG.core.getCivsSize() - 1; i++) {
                  if (CFG.core.getCiv(i).getCivTag().equals("ran")) {
                     iRandomCivID++;
                  }
               }

               CFG.core.getCiv(CFG.core.getCivsSize() - 1).setCivName(CFG.core.getCiv(CFG.core.getCivsSize() - 1).getCivName() + " " + iRandomCivID);
               CFG.updateCreateScenario_Civilizations();
               CFG.core.enableDrawCivilizationRegions(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 0);
               this.onBackPressed();
               return;
            }
      }

      iID -= CFG.chosenAlphabetCharachter == null && CFG.sSearch == null ? 1 : 0;
      if (iID % 2 == 0) {
         this.onBack();
         CFG.core.createScenarioAddCivilization(civsTags.get(iID / 2), CFG.core.getActiveProvID(), true);
         CFG.chosenAlphabetCharachter = null;
         CFG.sSearch = null;
         CFG.updateCreateScenario_Civilizations();
         CFG.core.enableDrawCivilizationRegions(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 0);
         this.onBackPressed();
      } else {
         CFG.EDITOR_ACTIVE_GAMEDATA_TAG = civsTags.get(iID / 2);
         CFG.setDialogType(DialogType.GO_TO_WIKI);
      }
   }

   private final void onBack() {
      CFG.menus.setMenuID(View.eCREATE_SCENARIO_CIVILIZATIONS);
      if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
         CFG.core.disableDrawCivilizationRegions(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
      }
   }

   @Override
   public void onBackPressed() {
      for (int i = 0; i < this.lFlagsLoaded.size(); i++) {
         this.lFlagsLoaded.get(i).getTexture().dispose();
      }

      this.lFlagsLoaded.clear();
      this.loadedFlags_TagsIDs.clear();
      civsTags.clear();
      civsNames.clear();
   }
}
