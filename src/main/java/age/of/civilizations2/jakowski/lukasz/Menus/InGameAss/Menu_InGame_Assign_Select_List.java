package age.of.civilizations2.jakowski.lukasz.Menus.InGameAss;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Classic;
import age.of.civilizations2.jakowski.lukasz.Button.Flag.Button_Flag;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Assign_Select_List extends Menu {
   private List<Integer> lCivs;

   public Menu_InGame_Assign_Select_List() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.lCivs = new ArrayList<>();
      int i = 0;
      int j = 0;

      while (i < CFG.core.getCivsSize()) {
         if (CFG.chosenAlphabetCharachter == null) {
            menuElements.add(
               new Button_Flag(
                  i, 0, CFG.BUTTON_H * i + CFG.PADD * (i + 1), CFG.CIV_FLAG_WIDTH + CFG.PADD * 4, CFG.BUTTON_H, Button_Flag.ButtonFlagType.FLAG_COLOR
               )
            );
            menuElements.add(
               new Button_Classic_Classic(
                  CFG.core.getCiv(i).getCivName()
                     + " ["
                     + CFG.lang.get(CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(i).getIdeology()).getName())
                     + "] ["
                     + CFG.core.getCiv(i).getCivTag()
                     + "]",
                  CFG.PADD,
                  CFG.CIV_FLAG_WIDTH + CFG.PADD * 4,
                  CFG.BUTTON_H * i + CFG.PADD * (i + 1),
                  CFG.GAMEWIDTH - CFG.CIV_FLAG_WIDTH - CFG.PADD * 4,
                  CFG.BUTTON_H,
                  true
               )
            );
         } else if (CFG.core.getCiv(i).getCivName().charAt(0) == CFG.chosenAlphabetCharachter.charAt(0)) {
            this.lCivs.add(i);
            menuElements.add(
               new Button_Flag(
                  i, 0, CFG.BUTTON_H * j + CFG.PADD * (j + 1), CFG.CIV_FLAG_WIDTH + CFG.PADD * 4, CFG.BUTTON_H, Button_Flag.ButtonFlagType.FLAG_COLOR
               )
            );
            menuElements.add(
               new Button_Classic_Classic(
                  CFG.core.getCiv(i).getCivName()
                     + " "
                     + CFG.lang.get(CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(i).getIdeology()).getName())
                     + " ["
                     + CFG.core.getCiv(i).getCivTag()
                     + "]",
                  CFG.PADD,
                  CFG.CIV_FLAG_WIDTH + CFG.PADD * 4,
                  CFG.BUTTON_H * j + CFG.PADD * (j + 1),
                  CFG.GAMEWIDTH - CFG.CIV_FLAG_WIDTH - CFG.PADD * 4,
                  CFG.BUTTON_H,
                  true
               )
            );
            j++;
         }

         i++;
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
   public final void actionEL(int iID) {
      CFG.menus.setMenuID(View.eINGAME_ASSIGN);
      if (CFG.chosenAlphabetCharachter == null) {
         if (CFG.createScenarioAssignProvsCiv != iID / 2) {
            CFG.core.disableDrawCivilizationRegions(CFG.createScenarioAssignProvsCiv);
            CFG.core.enableDrawCivilizationRegions(iID / 2, 0);
         }

         CFG.createScenarioAssignProvsCiv = iID / 2;
      } else {
         if (CFG.createScenarioAssignProvsCiv != this.lCivs.get(iID / 2)) {
            CFG.core.disableDrawCivilizationRegions(CFG.createScenarioAssignProvsCiv);
            CFG.core.enableDrawCivilizationRegions(this.lCivs.get(iID / 2), 0);
         }

         CFG.createScenarioAssignProvsCiv = this.lCivs.get(iID / 2);
      }
   }
}
