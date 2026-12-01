package age.of.civilizations2.jakowski.lukasz.Menus.Events;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Active;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Classic;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Classic_Search;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import java.util.ArrayList;
import java.util.List;

public class Menu_CreateScenario_Events_SelectCiv_Alphabet extends Menu {
   private List<Character> lCharacters;
   private String nSearch = null;

   public Menu_CreateScenario_Events_SelectCiv_Alphabet() {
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
            return Menu_CreateScenario_Events_SelectCiv_Alphabet.this.nSearch + ": " + super.getTextToDrawElem();
         }
      });
      if (CFG.chosenAlphabetCharachter == null) {
         menuElements.add(new Button_Classic_Active(null, -1, CFG.BUTTON_W * 2, CFG.PADD, CFG.BUTTON_H, CFG.BUTTON_H, true) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AllCivilizations"), CFG.COLOR_HOVER_TITLE));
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
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AllCivilizations"), CFG.COLOR_HOVER_TITLE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         });
      }

      this.lCharacters = new ArrayList<>();

      for (int i = 0; i < CFG.core.getCivsSize(); i++) {
         boolean addChar = true;

         for (int a = 0; a < this.lCharacters.size(); a++) {
            if (this.lCharacters.get(a) == CFG.core.getCiv(i).getCivName().charAt(0)) {
               addChar = false;
               break;
            }
         }

         if (addChar) {
            this.lCharacters.add(CFG.core.getCiv(i).getCivName().charAt(0));
         }
      }

      for (int i = 0; i < this.lCharacters.size() - 1; i++) {
         for (int j = i + 1; j < this.lCharacters.size(); j++) {
            if (this.lCharacters.get(i) > this.lCharacters.get(j)) {
               char temp = this.lCharacters.get(i);
               this.lCharacters.set(i, this.lCharacters.get(j));
               this.lCharacters.set(j, temp);
            }
         }
      }

      for (int i = 0; i < this.lCharacters.size(); i++) {
         if (CFG.chosenAlphabetCharachter != null && this.lCharacters.get(i) == CFG.chosenAlphabetCharachter.charAt(0)) {
            menuElements.add(
               new Button_Classic_Active(
                  "[" + this.lCharacters.get(i) + "]", -1, CFG.BUTTON_H * (i + 1) + CFG.BUTTON_W * 2, CFG.PADD, CFG.BUTTON_H, CFG.BUTTON_H, true
               )
            );
         } else {
            menuElements.add(
               new Button_Classic_Classic(
                  "[" + this.lCharacters.get(i) + "]", -1, CFG.BUTTON_H * (i + 1) + CFG.BUTTON_W * 2, CFG.PADD, CFG.BUTTON_H, CFG.BUTTON_H, true
               )
            );
         }
      }

      if (menuElements.get(menuElements.size() - 1).getPosXE() + menuElements.get(menuElements.size() - 1).getWidthE() < CFG.GAMEWIDTH) {
         int tempElementWidth = (CFG.GAMEWIDTH - CFG.BUTTON_W * 2) / (menuElements.size() - 1);
         int tempPosX = 0;

         for (int i = 0; i < menuElements.size() - 1; i++) {
            if (i == 0) {
               menuElements.get(i).setPosX(tempPosX);
               menuElements.get(i).setWidthE(CFG.BUTTON_W * 2);
               tempPosX += menuElements.get(i).getWidthE();
            } else {
               menuElements.get(i).setPosX(tempPosX);
               menuElements.get(i).setWidthE(tempElementWidth);
               tempPosX += menuElements.get(i).getWidthE();
            }
         }

         menuElements.get(menuElements.size() - 1).setPosX(tempPosX);
         menuElements.get(menuElements.size() - 1).setWidthE(CFG.GAMEWIDTH - tempPosX);
      }

      this.initMenu(null, 0, CFG.BUTTON_H * 3 / 4, CFG.GAMEWIDTH, CFG.BUTTON_H + CFG.PADD * 2, menuElements, true, false);
      this.updateLang();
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
               CFG.menus.setMenuID(View.eCREATE_SCENARIO_EVENTS_SELECT_CIV);
            }

            return;
         default:
            if (CFG.chosenAlphabetCharachter == null || CFG.sSearch != null || CFG.chosenAlphabetCharachter.charAt(0) != this.lCharacters.get(iID - 2)) {
               CFG.chosenAlphabetCharachter = "" + this.lCharacters.get(iID - 2);
               CFG.sSearch = null;
               CFG.menus.setMenuID(View.eCREATE_SCENARIO_EVENTS_SELECT_CIV);
            }
      }
   }
}
