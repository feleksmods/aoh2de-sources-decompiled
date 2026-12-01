package age.of.civilizations2.jakowski.lukasz.Menus.Leaders;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Leader_GameData;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Active;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Classic;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Classic_Search;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import java.util.List;

public class Menu_CreateScenario_Leaders_Alphabet extends Menu {
   private List<Character> lCharacters;
   private String nSearch = null;

   public Menu_CreateScenario_Leaders_Alphabet() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.nSearch = CFG.lang.get("Search");
      menuElements.add(new Button_Classic_Classic_Search("", CFG.PADD * 2, 0, CFG.PADD, CFG.BUTTON_W * 2, CFG.BUTTON_H, true) {
         @Override
         public void buildElemHover() {
            List<MEHover_2E> nElements = new ArrayList<>();
            List<ME_Hover_2Type> nData = new ArrayList<>();
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Search"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }

         @Override
         public String getTextToDrawElem() {
            return Menu_CreateScenario_Leaders_Alphabet.this.nSearch + ": " + super.getTextToDrawElem();
         }
      });
      if (CFG.chosenAlphabetCharachter == null) {
         menuElements.add(new Button_Classic_Active(null, -1, CFG.BUTTON_W * 2, CFG.PADD, CFG.BUTTON_H, CFG.BUTTON_H, true) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("All"), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         });
      } else {
         menuElements.add(new Button_Classic_Classic(null, -1, CFG.BUTTON_W * 2, CFG.PADD, CFG.BUTTON_H, CFG.BUTTON_H, true) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("All"), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         });
      }

      try {
         String[] tagsSPLITED = null;
         if (!CFG.getIsDesktop()) {
            FileHandle tempFileT = FileManager.loadFile("game/leaders/Age_of_Civilizations");
            String tempT = tempFileT.readString();
            tagsSPLITED = tempT.split(";");
         } else {
            List<String> tempFiles = CFG.getFileNames_O("game/leaders/");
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
         }

         this.lCharacters = new ArrayList<>();
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            boolean addChar = true;

            try {
               try {
                  FileHandle file = Gdx.files.local("game/leaders/" + tagsSPLITED[i]);
                  CFG.leaderGameData = (Leader_GameData)CFG.deserialize(file.readBytes());
               } catch (GdxRuntimeException ex) {
                  FileHandle file = FileManager.loadFile("game/leaders/" + tagsSPLITED[i]);
                  CFG.leaderGameData = (Leader_GameData)CFG.deserialize(file.readBytes());
               }
            } catch (Exception var9) {
            }

            if (CFG.leaderGameData.getLeaderOfCiv().getName().length() > 0) {
               for (int a = 0; a < this.lCharacters.size(); a++) {
                  if (this.lCharacters.get(a) == CFG.leaderGameData.getLeaderOfCiv().getName().charAt(0)) {
                     addChar = false;
                     break;
                  }
               }

               if (addChar) {
                  this.lCharacters.add(CFG.leaderGameData.getLeaderOfCiv().getName().charAt(0));
               }
            }
         }

         for (int ix = 0; ix < this.lCharacters.size() - 1; ix++) {
            for (int j = ix + 1; j < this.lCharacters.size(); j++) {
               if (this.lCharacters.get(ix) > this.lCharacters.get(j)) {
                  char temp = this.lCharacters.get(ix);
                  this.lCharacters.set(ix, this.lCharacters.get(j));
                  this.lCharacters.set(j, temp);
               }
            }
         }

         for (int ix = 0; ix < this.lCharacters.size(); ix++) {
            if (CFG.chosenAlphabetCharachter != null && this.lCharacters.get(ix) == CFG.chosenAlphabetCharachter.charAt(0)) {
               menuElements.add(
                  new Button_Classic_Active(
                     "[" + this.lCharacters.get(ix) + "]", -1, CFG.BUTTON_H * (ix + 1) + CFG.BUTTON_W * 2, CFG.PADD, CFG.BUTTON_H, CFG.BUTTON_H, true
                  )
               );
            } else {
               menuElements.add(
                  new Button_Classic_Classic(
                     "[" + this.lCharacters.get(ix) + "]", -1, CFG.BUTTON_H * (ix + 1) + CFG.BUTTON_W * 2, CFG.PADD, CFG.BUTTON_H, CFG.BUTTON_H, true
                  )
               );
            }
         }

         if (menuElements.get(menuElements.size() - 1).getPosXE() + menuElements.get(menuElements.size() - 1).getWidthE() < CFG.GAMEWIDTH) {
            i = (CFG.GAMEWIDTH - CFG.BUTTON_W * 2) / (menuElements.size() - 1);
            int tempPosX = 0;

            for (int ix = 0; ix < menuElements.size() - 1; ix++) {
               if (ix == 0) {
                  menuElements.get(ix).setPosX(tempPosX);
                  menuElements.get(ix).setWidthE(CFG.BUTTON_W * 2);
                  tempPosX += menuElements.get(ix).getWidthE();
               } else {
                  menuElements.get(ix).setPosX(tempPosX);
                  menuElements.get(ix).setWidthE(i);
                  tempPosX += menuElements.get(ix).getWidthE();
               }
            }

            menuElements.get(menuElements.size() - 1).setPosX(tempPosX);
            menuElements.get(menuElements.size() - 1).setWidthE(CFG.GAMEWIDTH - tempPosX);
         }
      } catch (GdxRuntimeException var10) {
      }

      this.initMenu(null, 0, CFG.BUTTON_H * 3 / 4, CFG.GAMEWIDTH, CFG.BUTTON_H + CFG.PADD * 2, menuElements, true, false);
      this.updateLang();
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   @Override
   public void updateLang() {
      if (CFG.sSearch != null) {
         this.getMenuElem(0).setTextE(CFG.sSearch);
      }

      this.getMenuElem(1).setTextE("[" + CFG.lang.get("ALL") + "]");
   }

   @Override
   public final void actionEL(int iID) {
      switch (iID) {
         case 0:
            CFG.showKeyboard();
            return;
         case 1:
            if (CFG.chosenAlphabetCharachter != null || CFG.sSearch != null) {
               CFG.chosenAlphabetCharachter = null;
               CFG.sSearch = null;
               CFG.menus.setMenuID(View.eCREATE_SCENARIO_LEADERS);
            }

            return;
         default:
            if (CFG.chosenAlphabetCharachter == null || CFG.sSearch != null || CFG.chosenAlphabetCharachter.charAt(0) != this.lCharacters.get(iID - 2)) {
               CFG.chosenAlphabetCharachter = "" + this.lCharacters.get(iID - 2);
               CFG.sSearch = null;
               CFG.menus.setMenuID(View.eCREATE_SCENARIO_LEADERS);
            }
      }
   }
}
