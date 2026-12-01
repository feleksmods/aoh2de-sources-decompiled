package age.of.civilizations2.jakowski.lukasz.Menus.RandomGame.Civilization;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Image;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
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
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import java.util.List;

public class Menu_RandomGame_Civilizations_Select_List extends Menu {
   private List<String> lCivsTags = null;
   private List<Image> lFlags = new ArrayList<>();
   private List<Integer> lLoadedFlags_TagsIDs = new ArrayList<>();

   public Menu_RandomGame_Civilizations_Select_List() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      FileHandle tempFileT = FileManager.loadFile("game/civilizations/Age_of_Civilizations");
      String tempT = tempFileT.readString();
      String[] tagsSPLITED = tempT.split(";");
      String[] tagsSPLITED_ED = new String[0];

      try {
         FileHandle tempFileT_ED = null;
         if (CFG.isAndroid()) {
            tempFileT_ED = Gdx.files.local("game/civilizations_editor/Age_of_Civilizations");
         } else {
            tempFileT_ED = FileManager.loadFile("game/civilizations_editor/Age_of_Civilizations");
         }

         String tempT_ED = tempFileT_ED.readString();
         tagsSPLITED_ED = tempT_ED.split(";");
      } catch (GdxRuntimeException var12) {
      }

      this.lCivsTags = new ArrayList<>();
      List<String> lTempNames = new ArrayList<>();
      List<String> lTempTags = new ArrayList<>();
      if (CFG.sSearch != null && CFG.sSearch.length() > 0) {
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            if (CFG.lang.getCiv(tagsSPLITED[i]).toLowerCase().indexOf(CFG.sSearch.toLowerCase()) >= 0 && !CFG.randomGameManager.isTagTaken(tagsSPLITED[i])) {
               lTempNames.add(CFG.lang.getCiv(tagsSPLITED[i]));
               lTempTags.add(tagsSPLITED[i]);
            }
         }

         i = 0;

         for (int iSize = tagsSPLITED_ED.length; i < iSize; i++) {
            if (CFG.lang.getCiv(tagsSPLITED_ED[i]).toLowerCase().indexOf(CFG.sSearch.toLowerCase()) >= 0
               && !CFG.randomGameManager.isTagTaken(tagsSPLITED_ED[i])) {
               lTempNames.add(CFG.lang.getCiv(tagsSPLITED_ED[i]));
               lTempTags.add(tagsSPLITED_ED[i]);
            }
         }

         i = 0;
         int tID = 0;

         while (lTempNames.size() > 0) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)),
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
                        nData.add(
                           new ME_Hover_2Type_Text(
                              CFG.getWikiInforLinkClear(Menu_RandomGame_Civilizations_Select_List.this.lCivsTags.get(this.getTextPosElem())),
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
            this.lCivsTags.add(lTempTags.get(toAddID));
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
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Wiki") + ": "));
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("EverySingleTimeRandomCiv")));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         });
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            if (!CFG.randomGameManager.isTagTaken(tagsSPLITED[i])) {
               lTempNames.add(CFG.lang.getCiv(tagsSPLITED[i]));
               lTempTags.add(tagsSPLITED[i]);
            }
         }

         i = 0;

         for (int iSize = tagsSPLITED_ED.length; i < iSize; i++) {
            if (!CFG.randomGameManager.isTagTaken(tagsSPLITED_ED[i])) {
               lTempNames.add(CFG.lang.getCiv(tagsSPLITED_ED[i]));
               lTempTags.add(tagsSPLITED_ED[i]);
            }
         }

         i = 0;
         int tID = 0;

         while (lTempNames.size() > 0) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)),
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
                              CFG.getWikiInforLinkClear(Menu_RandomGame_Civilizations_Select_List.this.lCivsTags.get(this.getTextPosElem())),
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
            this.lCivsTags.add(lTempTags.get(toAddID));
            lTempNames.remove(toAddID);
            lTempTags.remove(toAddID);
            i++;
         }
      } else {
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            String name = CFG.lang.getCiv(tagsSPLITED[i]);
            if (!name.isEmpty() && name.charAt(0) == CFG.chosenAlphabetCharachter.charAt(0) && !CFG.randomGameManager.isTagTaken(tagsSPLITED[i])) {
               lTempNames.add(name);
               lTempTags.add(tagsSPLITED[i]);
            }
         }

         i = 0;

         for (int iSize = tagsSPLITED_ED.length; i < iSize; i++) {
            String name = CFG.lang.getCiv(tagsSPLITED_ED[i]);
            if (!name.isEmpty() && name.charAt(0) == CFG.chosenAlphabetCharachter.charAt(0) && !CFG.randomGameManager.isTagTaken(tagsSPLITED_ED[i])) {
               lTempNames.add(name);
               lTempTags.add(tagsSPLITED_ED[i]);
            }
         }

         i = 0;
         int tID = 0;

         while (lTempNames.size() > 0) {
            int toAddID = 0;

            for (int ix = 1; ix < lTempNames.size(); ix++) {
               if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(ix))) {
                  toAddID = ix;
               }
            }

            menuElements.add(
               new Button_Classic(
                  CFG.lang.getCiv(lTempTags.get(toAddID)),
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
                              CFG.getWikiInforLinkClear(Menu_RandomGame_Civilizations_Select_List.this.lCivsTags.get(this.getTextPosElem())),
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
            this.lCivsTags.add(lTempTags.get(toAddID));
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
            try {
               this.lFlags
                  .add(
                     new Image(
                        new Texture(FileManager.loadFile("game/flags/" + CFG.ideologiesMgr.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")),
                        TextureFilter.Nearest
                     )
                  );
            } catch (GdxRuntimeException ex) {
               if (CFG.isAndroid()) {
                  try {
                     this.lFlags
                        .add(
                           new Image(
                              new Texture(
                                 Gdx.files
                                    .local("game/civilizations_editor/" + this.lCivsTags.get(nCivTagID) + "/" + this.lCivsTags.get(nCivTagID) + "_FL.png")
                              ),
                              TextureFilter.Nearest
                           )
                        );
                  } catch (GdxRuntimeException erq) {
                     this.lFlags
                        .add(
                           new Image(
                              new Texture(
                                 FileManager.loadFile(
                                    "game/civilizations_editor/" + this.lCivsTags.get(nCivTagID) + "/" + this.lCivsTags.get(nCivTagID) + "_FL.png"
                                 )
                              ),
                              TextureFilter.Nearest
                           )
                        );
                  }
               } else {
                  this.lFlags
                     .add(
                        new Image(
                           new Texture(
                              FileManager.loadFile(
                                 "game/civilizations_editor/" + this.lCivsTags.get(nCivTagID) + "/" + this.lCivsTags.get(nCivTagID) + "_FL.png"
                              )
                           ),
                           TextureFilter.Nearest
                        )
                     );
               }
            }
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
      int tempRandomButton = CFG.chosenAlphabetCharachter == null && CFG.sSearch == null ? 1 : 0;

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
            if (CFG.chosenAlphabetCharachter == null && CFG.sSearch == null) {
               CFG.randomGameManager.getPlayer(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID).setTag(null);
               this.onBack();
               this.onBackPressed();
               return;
            }
      }

      iID -= CFG.chosenAlphabetCharachter == null && CFG.sSearch == null ? 1 : 0;
      if (iID % 2 == 0) {
         CFG.randomGameManager.getPlayer(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID).setTag(this.lCivsTags.get(iID / 2));
         this.onBack();
         CFG.chosenAlphabetCharachter = null;
         CFG.sSearch = null;
         this.onBackPressed();
      } else {
         CFG.EDITOR_ACTIVE_GAMEDATA_TAG = this.lCivsTags.get(iID / 2);
         CFG.setDialogType(DialogType.GO_TO_WIKI);
      }
   }

   private final void onBack() {
      CFG.menus.setMenuID(View.eCREATE_RANDOM_GAME);
   }

   @Override
   public void onBackPressed() {
      for (int i = 0; i < this.lFlags.size(); i++) {
         this.lFlags.get(i).getTexture().dispose();
      }

      this.lFlags.clear();
      this.lLoadedFlags_TagsIDs.clear();
      this.lCivsTags.clear();
   }
}
