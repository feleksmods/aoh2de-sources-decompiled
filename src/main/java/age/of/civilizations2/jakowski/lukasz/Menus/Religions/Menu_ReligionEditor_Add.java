package age.of.civilizations2.jakowski.lukasz.Menus.Religions;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.RenderProvince;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_ReligionEditor_Add extends Menu {
   private String sName;
   private int iNameWidth;
   private String sIconFileName;
   private final String sIconFileNameType = ".png";

   public Menu_ReligionEditor_Add() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.initMenu(null, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT, menuElements);
      this.updateLang();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      CFG.drawEditorTitle_EdgeR(oSB, iTranslateX, iTranslateY, CFG.GAMEWIDTH, CFG.BUTTON_H + CFG.PADD * 2);
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public final void actionEL(int iID) {
   }

   @Override
   public void onBackPressed() {
      CFG.menus.getColorPicker().setVisible(false, null);
      CFG.menus.setMenuID(View.eEDITOR_RELIGION);
      CFG.menus.setBackAnimation(true);
      RenderProvince.updateDrawProvinces();
   }
}
