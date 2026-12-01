package age.of.civilizations2.jakowski.lukasz.Menus.Technology;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Sliders.InGame.Clear.Slider_InGame_Clear;
import age.of.civilizations2.jakowski.lukasz.TextB.Text;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_CreateScenario_TechnologyLevels_Civs extends Menu {
   private List<Integer> lCivs;

   public Menu_CreateScenario_TechnologyLevels_Civs() {
      int tempW = CFG.CIV_INFO_MENU_WIDTH;
      int tempElemH = CFG.BUTTON_H * 3 / 4;
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.lCivs = new ArrayList<>();
      List<Integer> tempCivs = new ArrayList<>();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         tempCivs.add(i);
      }

      while (tempCivs.size() > 0) {
         int tBest = 0;

         for (int i = 1; i < tempCivs.size(); i++) {
            if (CFG.core.getCiv(tempCivs.get(i)).getTechLevel() > CFG.core.getCiv(tempCivs.get(tBest)).getTechLevel()) {
               tBest = i;
            }
         }

         this.lCivs.add(tempCivs.get(tBest));
         tempCivs.remove(tBest);
      }

      int tY = CFG.PADD;

      for (int i = 0; i < this.lCivs.size(); i++) {
         menuElements.add(
            new Text(CFG.core.getCiv(this.lCivs.get(i)).getCivName(), -1, 0, tY, tempW, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2) {
               @Override
               public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
                  CFG.drawRect_InfoBox_Right_Title(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY, this.getWidthE(), this.getHeightE());
                  CFG.fontMain.get(0).getData().setScale(0.6F);
                  CFG.drawTextDefaultWithShadow(
                     oSB,
                     this.getTextE(),
                     this.getPosXE() + this.getWidthE() / 2 - (int)(this.getTextWidthU() * 0.6F) / 2 + iTranslateX,
                     this.getPosY() + this.getHeightE() / 2 - (int)(this.getTextHeight() * 0.6F) / 2 + iTranslateY,
                     CFG.COLOR_TEXT_CIV_INFO_TITLE
                  );
                  CFG.fontMain.get(0).getData().setScale(1.0F);
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
         menuElements.add(
            new Slider_InGame_Clear(
               CFG.core.getCiv(this.lCivs.get(i)).getCivName(),
               CFG.PADD * 2,
               tY,
               tempW - CFG.PADD * 4,
               tempElemH - CFG.PADD * 2,
               5,
               100,
               (int)(CFG.core.getCiv(this.lCivs.get(i)).getTechLevel() * 100.0F)
            ) {
               @Override
               public String getDrawText() {
                  return "" + this.getCurr() / 100.0F;
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      }

      this.initMenu(
         new TitleM(null, CFG.BUTTON_H * 3 / 4, false, false) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.gameTopEdgeTitle)
                  .draw2O(
                     oSB,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getPosX() - 2 + iTranslateX,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeTitle).getHeight() - this.getHeightT(),
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getWidthM() + 2,
                     this.getHeightT(),
                     false,
                     false
                  );
               oSB.setColor(new Color(0.011F, 0.014F, 0.019F, 0.25F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getPosX() + iTranslateX,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() - this.getHeightT() * 3 / 4,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getWidthM(),
                     this.getHeightT() * 3 / 4,
                     false,
                     true
                  );
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.pix255)
                  .drawO(
                     oSB,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getPosX() + iTranslateX,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight(),
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getWidthM()
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getPosX() + iTranslateX,
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     Menu_CreateScenario_TechnologyLevels_Civs.this.getWidthM(),
                     1
                  );
               oSB.setColor(Color.WHITE);
               CFG.fontMain.get(0).getData().setScale(0.75F);
               CFG.drawTextDefault(
                  oSB,
                  this.getText(),
                  nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.75F / 2.0F) + iTranslateX,
                  nPosY - this.getHeightT() + this.getHeightT() / 2 + 1 - (int)(this.getTextHeight() * 0.75F / 2.0F),
                  CFG.COLOR_NEUTRAL
               );
               CFG.fontMain.get(0).getData().setScale(1.0F);
            }
         },
         CFG.GAMEWIDTH - tempW,
         CFG.BUTTON_H * 2 + CFG.PADD * 4 + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 4,
         tempW,
         Math.min(
            tempElemH * menuElements.size(),
            CFG.GAMEHEIGHT - (CFG.BUTTON_H * 2 + CFG.PADD * 4 + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 4) - CFG.BUTTON_H - CFG.PADD * 2
         ),
         menuElements
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
      this.getTitleM().setText(CFG.lang.get("TechnologyLevel"));
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      IMGManager.getIMG(Images.gameTopEdgeLine)
         .draw2O(
            oSB,
            this.getPosX() - 2 + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLine).getHeight() + iTranslateY,
            this.getWidthM() + 2,
            this.getHeightM(),
            false,
            true
         );
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
      IMGManager.getIMG(Images.pix255)
         .drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + this.getHeightM(), this.getWidthM());
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() - IMGManager.getIMG(Images.line32Off1).getHeight() + this.getHeightM(),
            this.getWidthM(),
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
      IMGManager.getIMG(Images.pix255).drawO(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() + this.getHeightM(), this.getWidthM() + 2);
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void actionEL(int iID) {
      if (iID % 2 == 1) {
         CFG.core.getCiv(this.lCivs.get(iID / 2)).setTechLevel(this.getMenuElem(iID).getCurr() / 100.0F);
      } else if (CFG.core.getCiv(this.lCivs.get(iID / 2)).getCapitalProvID() >= 0) {
         CFG.map.getMpC().centerToProvID(CFG.core.getCiv(this.lCivs.get(iID / 2)).getCapitalProvID());
      }
   }
}
