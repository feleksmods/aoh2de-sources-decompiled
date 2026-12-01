package age.of.civilizations2.jakowski.lukasz.Menus.NewGame;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.Button_ShowMenu;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Menus.CivInfo.Menu_Civilization_Info;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_CreateNewGame_ShowCivInfo extends Menu {
   public Menu_CreateNewGame_ShowCivInfo() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(new Button_ShowMenu(0, 0, CFG.BUTTON_W * 3 / 5, CFG.BUTTON_W * 3 / 5, true));
      this.initMenu(
         null,
         CFG.GAMEWIDTH - CFG.BUTTON_W * 3 / 5,
         IMGManager.getIMG(Images.gameTop).getHeight() + CFG.PADD * 4 + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.6F),
         CFG.BUTTON_W * 3 / 5,
         CFG.BUTTON_W * 3 / 5 + 1,
         menuElements,
         false,
         false
      );
      this.updateLang();
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (Menu_Civilization_Info.lTime + 250L >= System.currentTimeMillis()) {
         iTranslateX += this.getWidthM() - (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - Menu_Civilization_Info.lTime) / 250.0F));
         CFG.setRenderO(true);
      }

      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public void actionEL(int iID) {
      switch (iID) {
         case 0:
            CFG.menus.setVisible_CreateNewGame_CivInfo(true);
      }
   }

   @Override
   public void setVisibleM(boolean visible) {
      if (visible && !this.getVisibleM()) {
         Menu_Civilization_Info.lTime = System.currentTimeMillis();
      }

      super.setVisibleM(visible);
   }
}
