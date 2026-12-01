package age.of.civilizations2.jakowski.lukasz.Menus.NewGame;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.Game_Scenarios;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.CNG.Button_CNG_Options;
import age.of.civilizations2.jakowski.lukasz.Button.CNG.Button_CNG_Scenario;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Load.Scenario.Menu_LoadScenario;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_CreateNewGame_Scenarios extends Menu {
   public static final int ANIMATION_TIME = 250;
   public static long lTime = 0L;

   public Menu_CreateNewGame_Scenarios() {
      int tempW = CFG.CIV_INFO_MENU_WIDTH;
      int tempMaxH = CFG.GAMEHEIGHT
         - (IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 4)
         - (CFG.BUTTON_H + CFG.PADD * 2)
         - CFG.PADD;
      int tempElemH = CFG.BUTTON_H * 3 / 4;
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(new Button_CNG_Options(null, -1, 0, 0, tempW, tempElemH, true));
      int i = 0;
      int tH = tempElemH;

      while (i < Game_Scenarios.SCENARIOS_SIZE) {
         menuElements.add(
            new Button_CNG_Scenario(i, CFG.PADD * 2, 0, tH, tempW, true) {
               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get(CFG.core.getGameScenars().getScenarioNameID(this.getCurr())), CFG.COLOR_HOVER_TITLE));
                  nData.add(new ME_Hover_2Type_Image(Images.time, CFG.PADD, CFG.PADD));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        CFG.core.getGameScenars().getScenarioDay(this.getCurr())
                           + " "
                           + GameCalendar.getMonthName(CFG.core.getGameScenars().getScenarioMonth(this.getCurr()))
                           + " "
                           + CFG.gameAges.getYear(CFG.core.getGameScenars().getScenarioYearID(this.getCurr())),
                        CFG.COLOR_HOVER_TITLE
                     )
                  );
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Space());
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.gameAges.getAge(CFG.core.getGameScenars().getScenarioAgeID(this.getCurr())).getName()));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Civilizations") + ": "));
                  nData.add(new ME_Hover_2Type_Text("" + CFG.core.getGameScenars().getScenarioNumOfCivs(this.getCurr()), CFG.COLOR_HOVER_TITLE));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Author") + ": "));
                  nData.add(new ME_Hover_2Type_Text("" + CFG.core.getGameScenars().getScenarioAuthorID(this.getCurr()), CFG.COLOR_HOVER_TITLE));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            }
         );
         tH += menuElements.get(menuElements.size() - 1).getHeightE();
         i++;
      }

      menuElements.add(
         new Button_CNG_Options(
            null, -1, 0, menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE(), tempW, tempElemH, true
         )
      );
      this.initMenu(
         new TitleM(null, CFG.BUTTON_H * 3 / 4, false, false) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.gameTopEdgeTitle)
                  .draw2O(
                     oSB,
                     Menu_CreateNewGame_Scenarios.this.getPosX() + iTranslateX,
                     Menu_CreateNewGame_Scenarios.this.getPosY() - Core.PADDING - IMGManager.getIMG(Images.gameTopEdgeTitle).getHeight() - this.getHeightT(),
                     Menu_CreateNewGame_Scenarios.this.getWidthM() + 2 + Core.PADDING,
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(new Color(0.011F, 0.014F, 0.019F, 0.25F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     Menu_CreateNewGame_Scenarios.this.getPosX() + iTranslateX,
                     Menu_CreateNewGame_Scenarios.this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() - this.getHeightT() * 3 / 4,
                     Menu_CreateNewGame_Scenarios.this.getWidthM(),
                     this.getHeightT() * 3 / 4,
                     false,
                     true
                  );
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.pix255)
                  .drawO(
                     oSB,
                     Menu_CreateNewGame_Scenarios.this.getPosX() + iTranslateX,
                     Menu_CreateNewGame_Scenarios.this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight(),
                     Menu_CreateNewGame_Scenarios.this.getWidthM()
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_CreateNewGame_Scenarios.this.getPosX() + iTranslateX,
                     Menu_CreateNewGame_Scenarios.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     Menu_CreateNewGame_Scenarios.this.getWidthM(),
                     1
                  );
               if (AoCGame.LEFT != 0) {
                  oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
                  IMGManager.getIMG(Images.pix255)
                     .draw2O(
                        oSB,
                        Menu_CreateNewGame_Scenarios.this.getPosX() + iTranslateX,
                        Menu_CreateNewGame_Scenarios.this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() - this.getHeightT(),
                        1,
                        this.getHeightT(),
                        true,
                        false
                     );
                  oSB.setColor(Color.WHITE);
               }

               oSB.setColor(Color.WHITE);
               CFG.fontMain.get(0).getData().setScale(0.8F);
               CFG.drawTextDefault(
                  oSB,
                  this.getText(),
                  nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.8F / 2.0F) + iTranslateX,
                  nPosY - this.getHeightT() + this.getHeightT() / 2 + 1 - (int)(this.getTextHeight() * 0.8F / 2.0F),
                  CFG.COLOR_TEXT_GRAY_LEFT_NS
               );
               CFG.fontMain.get(0).getData().setScale(1.0F);
            }
         },
         0 + AoCGame.LEFT,
         IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 4,
         tempW,
         tempMaxH < menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE()
            ? tempMaxH
            : menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE(),
         menuElements
      );
      this.setVisibleM(false);
      this.updateLang();
   }

   @Override
   public void updateLang() {
      this.getMenuElem(0).setTextE(CFG.lang.get("DownloadMore"));
      this.getMenuElem(this.getMenuElemsSize() - 1).setTextE(CFG.lang.get("Back"));
      this.getTitleM().setText(CFG.lang.get("Scenarios"));
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (lTime + 250L >= System.currentTimeMillis()) {
         iTranslateX += -this.getWidthM() + (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - lTime) / 250.0F));
         CFG.setRenderO(true);
      }

      IMGManager.getIMG(Images.gameTopEdgeLine)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLine).getHeight() + iTranslateY,
            this.getWidthM() + 2 + Core.PADDING,
            this.getHeightM(),
            true,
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
      IMGManager.getIMG(Images.pix255).drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeightM(), this.getWidthM() + 2);
      oSB.setColor(Color.WHITE);
      if (AoCGame.LEFT != 0) {
         oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
         IMGManager.getIMG(Images.pix255)
            .draw2O(
               oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, 1, this.getHeightM(), true, true
            );
         oSB.setColor(Color.WHITE);
      }
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if ((sliderMenuIsActive || this.getScrollModeY()) && !CFG.menus.getSliderMode()) {
         super.drawScrollPos(oSB, iTranslateX - 2, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void actionEL(int iID) {
      if (iID == this.getMenuElemsSize() - 1) {
         CFG.menus.setVisible_CreateNewGame_Options(true);
      } else if (iID != 0 && CFG.core.getScenarioID() != iID - 1) {
         CFG.core.disableDrawCivlizationsRegions_Players();
         CFG.mapModesManager.disableAllViews();
         CFG.core.setScenarioID(iID - 1);
         Menu_LoadScenario.editor = false;
         Menu_LoadScenario.goToView = null;
         Menu_LoadScenario.loadActionEND = 5;
         CFG.menus.setMenuIDWithoutAnim(View.eLOAD_SCENARIO);
      }
   }

   @Override
   public void setVisibleM(boolean visible) {
      super.setVisibleM(visible);
      lTime = System.currentTimeMillis();
   }
}
