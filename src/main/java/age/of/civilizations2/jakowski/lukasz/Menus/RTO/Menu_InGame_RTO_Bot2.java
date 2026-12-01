package age.of.civilizations2.jakowski.lukasz.Menus.RTO;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScrollable;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_RTO_Bot2 extends Menu {
   public Menu_InGame_RTO_Bot2() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tempW = CFG.CIV_INFO_MENU_WIDTH;
      String tempText = "";
      List<Integer> lSortedPos = new ArrayList<>();
      List<Integer> lPos = new ArrayList<>();

      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs() > 0) {
            lSortedPos.add(CFG.core.getRTO().getPositionInRTOOfCiv(CFG.core.getPlayer(i).getCivId()));
            lPos.add(i);
         } else {
            lSortedPos.add(-1);
            lPos.add(i);
         }
      }

      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         for (int j = i; j < CFG.core.getPlayersSize(); j++) {
            if (lSortedPos.get(lPos.get(i)) > lSortedPos.get(lPos.get(j))) {
               int tempA = lPos.get(i);
               lPos.set(i, lPos.get(j));
               lPos.set(j, tempA);
            }
         }
      }

      for (int i = 0; i < lPos.size(); i++) {
         if (CFG.core.getCiv(CFG.core.getPlayer(lPos.get(i)).getCivId()).getNumOfProvs() > 0) {
            tempText = tempText
               + CFG.core.getCiv(CFG.core.getPlayer(lPos.get(i)).getCivId()).getCivName()
               + ": "
               + CFG.core.getRTO().getPositionInRTOOfCiv(CFG.core.getPlayer(lPos.get(i)).getCivId())
               + " - ";
         }
      }

      menuElements.add(
         new TextScrollable(
            CFG.lang.get("Position") + ": [" + tempText.substring(0, tempText.length() - 3 > 0 ? tempText.length() - 3 : tempText.length()) + "]",
            CFG.PADD * 2,
            CFG.PADD * 2,
            tempW - CFG.PADD * 2,
            CFG.COLOR_TEXT_CIV_INFO_TITLE,
            0.8F
         )
      );
      this.initMenu(null, CFG.GAMEWIDTH - tempW, 0, tempW, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4, menuElements, false, false);
      this.updateLang();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (Menu_InGame_RTO2.lTime + 250L >= System.currentTimeMillis()) {
         iTranslateX += this.getWidthM() - (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - Menu_InGame_RTO2.lTime) / 250.0F));
      }

      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameBox).getHeight() + iTranslateY,
            this.getWidthM(),
            this.getHeightM(),
            false,
            true
         );
      oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
      IMGManager.getIMG(Images.pix255)
         .drawO(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight(), this.getWidthM() - 4);
      oSB.setColor(Color.WHITE);
      super.draw(oSB, iTranslateX, 1 + iTranslateY, sliderMenuIsActive);
   }

   @Override
   public void actionEL(int iID) {
      switch (iID) {
         case 0:
      }
   }
}
