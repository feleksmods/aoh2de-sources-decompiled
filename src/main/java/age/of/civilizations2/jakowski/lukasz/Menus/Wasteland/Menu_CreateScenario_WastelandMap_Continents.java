package age.of.civilizations2.jakowski.lukasz.Menus.Wasteland;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Game.Button_Game_Checkbox;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_CreateScenario_WastelandMap_Continents extends Menu {
   public Menu_CreateScenario_WastelandMap_Continents() {
      List<Integer> lSortedIDs = new ArrayList<>();
      List<MenuElemUI> menuElements = new ArrayList<>();
      List<Integer> tempIDs = new ArrayList<>();

      for (int i = 0; i < CFG.map.getMapContinents().getContinentsSize(); i++) {
         if (i != CFG.map.getMapContinents().getOceanContinentID()) {
            menuElements.add(new Button_Game_Checkbox(null, -1, CFG.PADD, CFG.PADD, CFG.BUTTON_W, true, true) {
               int iCurrent = 0;

               @Override
               public int getCurr() {
                  return this.iCurrent;
               }

               @Override
               public void setCurr(int nCurrent) {
                  this.iCurrent = nCurrent;
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text(CFG.map.getMapContinents().getName(this.getCurr()), CFG.COLOR_HOVER_TITLE));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("NumberOfProvinces") + ": "));
                  nData.add(new ME_Hover_2Type_Text("" + CFG.core.countContinentProvinces(this.getCurr()), CFG.COLOR_HOVER_TITLE));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            });
            tempIDs.add(i);
         }
      }

      while (tempIDs.size() > 0) {
         int nMinID = 0;

         for (int i = 1; i < tempIDs.size(); i++) {
            if (CFG.compareAlphabetic_TwoString(CFG.map.getMapContinents().getName(tempIDs.get(nMinID)), CFG.map.getMapContinents().getName(tempIDs.get(i)))) {
               nMinID = i;
            }
         }

         lSortedIDs.add(tempIDs.get(nMinID));
         tempIDs.remove(nMinID);
      }

      for (int i = 0; i < menuElements.size(); i++) {
         menuElements.get(i).setTextE(CFG.map.getMapContinents().getName(lSortedIDs.get(i)));
         menuElements.get(i).setCurr(lSortedIDs.get(i));
      }

      this.initMenu(null, 0, CFG.GAMEHEIGHT - CFG.BUTTON_H * 2 - CFG.PADD * 4, CFG.GAMEWIDTH, CFG.BUTTON_H + CFG.PADD * 2, menuElements, true, false);
      this.updateLang();
   }

   @Override
   public void updateLang() {
      this.updatedButtonsWidth(CFG.PADD, CFG.BUTTON_W);
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      IMGManager.getIMG(Images.bgGameAction)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - 1 - IMGManager.getIMG(Images.bgGameAction).getHeight() + iTranslateY,
            this.getMenuElem(this.getMenuElemsSize() - 1).getPosXE() + this.getMenuElem(this.getMenuElemsSize() - 1).getWidthE() + CFG.PADD + 1,
            this.getHeightM() + 1,
            true,
            false
         );
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   @Override
   public final void actionEL(int iID) {
      int numOfWastelandProvinces = 0;
      int numOfNormalProvinces = 0;
      int chosenContinent = this.getMenuElem(iID).getCurr();

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (CFG.core.getProv(i).getContinent() == chosenContinent) {
            if (CFG.core.getProv(i).getWastelandLvl() >= 0) {
               numOfWastelandProvinces++;
            } else {
               numOfNormalProvinces++;
            }
         }
      }

      this.getMenuElem(iID).setCheckboxSt(numOfWastelandProvinces > numOfNormalProvinces);

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (CFG.core.getProv(i).getContinent() == chosenContinent) {
            CFG.core.getProv(i).setWastelandLvl(numOfWastelandProvinces < numOfNormalProvinces ? 0 : -1);
         }
      }

      CFG.core.buildWastelandLevels();
      CFG.toastM.addM(this.getMenuElem(iID).getTextE());
   }
}
