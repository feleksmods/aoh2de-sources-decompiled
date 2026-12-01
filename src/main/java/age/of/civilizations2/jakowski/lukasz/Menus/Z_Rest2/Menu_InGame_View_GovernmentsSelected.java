package age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest2;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Action.Button_DiplomacyAction;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.ButtonN_Governments;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.Population.ButtonN_Pop2;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_Vertical;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_Vertical_Data;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_Vertical_Data_Type;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph2.Graph2;
import age.of.civilizations2.jakowski.lukasz.Menus.Civilization.Menu_InGame_Civ_Decisions;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScale;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_View_GovernmentsSelected extends Menu {
   public static long lTime = 0L;
   public static boolean hideAnimation = true;

   public Menu_InGame_View_GovernmentsSelected(int governmentID) {
      int tempW = CFG.CIV_INFO_MENU_WIDTH + CFG.BUTTON_W * 3 / 4;
      int tY = 0;
      List<MenuElemUI> menuElements = new ArrayList<>();

      try {
         List<Integer> tCivs = new ArrayList<>();
         List<Long> tPopulation = new ArrayList<>();
         long totalPopulation = 0L;

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getIdeology() == governmentID) {
               tCivs.add(i);
               long countedPop = CFG.core.getCiv(i).countPop();
               tPopulation.add(countedPop);
               totalPopulation += countedPop;
            }
         }

         List<Graph_Vertical_Data> tempData = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i) && CFG.core.getCiv(i).getIdeology() == governmentID) {
               tempData.add(new Graph_Vertical_Data(i));
            }
         }

         int bestCivID = 0;

         for (int o = 1; o < tCivs.size(); o++) {
            if (tPopulation.get(bestCivID) < tPopulation.get(o)) {
               bestCivID = o;
            }
         }

         int taxesGraphW = Math.max(CFG.BUTTON_W + CFG.BUTTON_W / 4, (int)((tempW - CFG.PADD * 4) * 0.125F)) - CFG.PADD;
         menuElements.add(
            new ButtonN_Governments(
               CFG.ideologiesMgr.getIdeologyID(governmentID).getColor(),
               CFG.ideologiesMgr.getIdeologyID(governmentID).getName(),
               governmentID,
               CFG.lang.get("Civilizations") + ": ",
               CFG.getNumberWthSpaces("" + tCivs.size()),
               Images.provinces,
               CFG.COLOR_TEXT_NUM_OF_PROVINCES,
               0,
               tY,
               tempW - taxesGraphW,
               tCivs.get(bestCivID),
               CFG.getNumber_SHORT(totalPopulation)
            ) {
               @Override
               public void actionElem(int iID) {
                  CFG.menus.setVisible_InGame_ViewGovernments(true);
               }
            }
         );
         menuElements.get(menuElements.size() - 1).setCurr(2);
         menuElements.add(
            new Graph2(
               "A", "B", tempW - taxesGraphW, tY, taxesGraphW, CFG.BUTTON_H - 2, true, 1, Graph2.GraphType.GOVERNMENT_POPULATION, false, governmentID, true
            ) {
               @Override
               public void buildElemHover() {
                  this.menuElemHover = null;
               }

               @Override
               public int getGraphWidth() {
                  return this.getWidthE() - getGraphButtonWidth();
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 2).getHeightE();
         menuElements.add(
            new Button_DiplomacyAction(
               Images.pop,
               CFG.lang.get("Population") + ": " + CFG.getNumberWthSpaces("" + totalPopulation),
               0,
               0,
               tY,
               tempW,
               Menu_InGame_Civ_Decisions.getButtonH(),
               true
            ) {
               @Override
               public void actionElem(int iID) {
                  CFG.menus.setVisible_InGame_ViewGovernments(true);
               }
            }
         );
         menuElements.get(menuElements.size() - 1).setCurr(1);
         tY += menuElements.get(menuElements.size() - 1).getHeightE();
         if (!tempData.isEmpty()) {
            menuElements.add(
               new Graph_Vertical(
                  Graph_Vertical_Data_Type.POPULATION_OF_CIVILIZATIONS,
                  CFG.lang.get("Civilizations"),
                  CFG.lang.get("Population"),
                  CFG.PADD,
                  tY,
                  tempW - CFG.PADD * 2,
                  tempW * 2 / 5,
                  true,
                  tempData
               )
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         if (!tCivs.isEmpty()) {
            int rankID = 1;

            while (!tCivs.isEmpty()) {
               int toAddID = 0;

               for (int o = 1; o < tCivs.size(); o++) {
                  if (tPopulation.get(toAddID) < tPopulation.get(o)) {
                     toAddID = o;
                  }
               }

               int civID = tCivs.get(toAddID);
               boolean metCiv = CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(civID);
               menuElements.add(
                  new ButtonN_Pop2(
                     new Color(CFG.core.getCiv(civID).getR() / 255.0F, CFG.core.getCiv(civID).getG() / 255.0F, CFG.core.getCiv(civID).getB() / 255.0F, 1.0F),
                     rankID++ + ". " + (metCiv ? CFG.core.getCiv(civID).getCivName() : CFG.lang.get("Undiscovered")),
                     metCiv ? civID : -1,
                     "" + CFG.getPrecision2((float)tPopulation.get(toAddID).longValue() / (float)totalPopulation * 100.0F, 100) + "%",
                     CFG.getNumberWthSpaces("" + tPopulation.get(toAddID)),
                     Images.pop,
                     CFG.COLOR_POPULATION,
                     0,
                     tY,
                     tempW - taxesGraphW
                  ) {
                     @Override
                     public void buildElemHover() {
                        this.menuElemHover = CFG.core.getHover_PopulationOfCiv(this.iCivID);
                     }

                     @Override
                     public void actionElem(int iID) {
                        if (this.iCivID > 0) {
                           int provinceID = CFG.map.getMpC().getCapital_OrMetProvinceCivID(this.iCivID);
                           CFG.core.setActiveProvID(provinceID);
                        }

                        CFG.menus.setVisible_InGame_View(true);
                     }

                     @Override
                     public void actionElemPPM() {
                        if (this.iCivID > 0) {
                           CFG.map.getMpC().centerToCapital_OrMetProvinceCivID(this.iCivID);
                        }
                     }
                  }
               );
               menuElements.get(menuElements.size() - 1).setCurr(rankID % 2);
               menuElements.add(
                  new Graph2("A", "B", tempW - taxesGraphW, tY, taxesGraphW, CFG.BUTTON_H, true, 1, Graph2.GraphType.CIV_POPULATION, false, civID, true) {
                     @Override
                     public int getGraphWidth() {
                        return this.getWidthE() - getGraphButtonWidth();
                     }

                     @Override
                     public void buildElemHover() {
                        boolean metCiv = CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(this.id);
                        if (metCiv) {
                           this.menuElemHover = CFG.core.getHover_PopulationOfCiv(this.id);
                        } else {
                           this.menuElemHover = CFG.core.getHover_PopulationOfCiv(-1);
                        }
                     }
                  }
               );
               tY += menuElements.get(menuElements.size() - 2).getHeightE();
               tCivs.remove(toAddID);
               tPopulation.remove(toAddID);
            }
         } else {
            menuElements.add(new TextScale(CFG.lang.get("NoData"), -1, 0, tY, tempW, CFG.BUTTON_H * 3 / 4, 0.75F));
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      } catch (Exception ex) {
         menuElements.add(new TextScale(CFG.lang.get("NoData"), -1, 0, tY, tempW, CFG.BUTTON_H * 3 / 4, 0.75F));
         tY += menuElements.get(menuElements.size() - 1).getHeightE();
      }

      this.initMenu(
         new TitleM_TextSmall(CFG.ideologiesMgr.getIdeologyID(governmentID).getName() + ": " + CFG.lang.get("Population"), CFG.BUTTON_H * 3 / 5, false, false) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.gameTopEdgeTitle)
                  .draw2O(
                     oSB,
                     Menu_InGame_View_GovernmentsSelected.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GovernmentsSelected.this.getPosY()
                        - Core.PADDING
                        - IMGManager.getIMG(Images.gameTopEdgeTitle).getHeight()
                        - this.getHeightT(),
                     Menu_InGame_View_GovernmentsSelected.this.getWidthM() + 2 + Core.PADDING,
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(new Color(CFG.COLOR_POPULATION.r, CFG.COLOR_POPULATION.g, CFG.COLOR_POPULATION.b, 0.165F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() + 2 - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     nWidth,
                     this.getHeightT() - 2,
                     false,
                     true
                  );
               oSB.setColor(new Color(CFG.COLOR_POPULATION.r, CFG.COLOR_POPULATION.g, CFG.COLOR_POPULATION.b, 0.375F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() * 2 / 3 - IMGManager.getIMG(Images.gradient).getHeight(),
                     nWidth,
                     this.getHeightT() * 2 / 3,
                     false,
                     true
                  );
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.pix255)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GovernmentsSelected.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GovernmentsSelected.this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight(),
                     Menu_InGame_View_GovernmentsSelected.this.getWidthM()
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GovernmentsSelected.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GovernmentsSelected.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     Menu_InGame_View_GovernmentsSelected.this.getWidthM(),
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GovernmentsSelected.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GovernmentsSelected.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight()
                        - 1,
                     Menu_InGame_View_GovernmentsSelected.this.getWidthM(),
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GovernmentsSelected.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GovernmentsSelected.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Menu_InGame_View_GovernmentsSelected.this.getWidthM() / 4,
                     1
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GovernmentsSelected.this.getPosX()
                        + Menu_InGame_View_GovernmentsSelected.this.getWidthM()
                        - Menu_InGame_View_GovernmentsSelected.this.getWidthM() / 4
                        + iTranslateX,
                     Menu_InGame_View_GovernmentsSelected.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Menu_InGame_View_GovernmentsSelected.this.getWidthM() / 4,
                     1,
                     true,
                     false
                  );
               oSB.setColor(Color.WHITE);
               IMGManager.getIMG(Images.pop)
                  .drawO(
                     oSB,
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     Menu_InGame_View_GovernmentsSelected.this.getPosY() - this.getHeightT() / 2 - IMGManager.getIMG(Images.pop).getHeight() / 2
                  );
               Renderer.drawText(
                  oSB,
                  CFG.FONT_BOLD_SMALL,
                  this.getText(),
                  nPosX + nWidth / 2 - this.getTextWidth() / 2 + iTranslateX,
                  nPosY - this.getHeightT() + this.getHeightT() / 2 + 1 - this.getTextHeight() / 2,
                  Color.WHITE
               );
            }
         },
         AoCGame.LEFT,
         IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 3 + CFG.BUTTON_H * 3 / 5,
         tempW,
         Math.min(
            tY + 1,
            CFG.isAndroid() && !CFG.LANDSCAPE
               ? (CFG.GAMEHEIGHT - (IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 3 + CFG.BUTTON_H * 3 / 4 + (CFG.PADD * 2 + CFG.BUTTON_H) * 2))
                  / 2
               : CFG.GAMEHEIGHT
                  - (
                     IMGManager.getIMG(Images.topFlagBG).getHeight()
                        + CFG.PADD * 3
                        + CFG.BUTTON_H * 3 / 4
                        + (GameValues.gvInGame.MAP_MODES_MENUS_TO_PROVINCE_INFO ? (CFG.PADD * 2 + CFG.BUTTON_H) * 2 : 0)
                  )
         ),
         menuElements,
         false,
         true
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (lTime + GameValues.gvInGame.MENUS_ANIMATION_TIME >= System.currentTimeMillis()) {
         if (hideAnimation) {
            iTranslateX -= (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - lTime) / GameValues.gvInGame.MENUS_ANIMATION_TIME));
         } else {
            iTranslateX += -this.getWidthM()
               + (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - lTime) / GameValues.gvInGame.MENUS_ANIMATION_TIME));
         }

         CFG.setRenderO(true);
      } else if (hideAnimation) {
         super.setVisibleM(false);
         return;
      }

      IMGManager.getIMG(Images.gameTopEdgeLine)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLine).getHeight() + iTranslateY,
            this.getWidthM() + 2 + Core.PADDING,
            this.getHeightM() + CFG.PADD,
            true,
            true
         );
      oSB.setColor(new Color(0.09803922F, 0.05882353F, 0.37254903F, 0.25F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, this.getWidthM(), CFG.PADD * 4
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, this.getWidthM(), CFG.PADD * 2
         );
      oSB.setColor(Color.WHITE);
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + this.getHeightM() + CFG.PADD, this.getWidthM()
         );
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() - IMGManager.getIMG(Images.sliderGradient).getHeight() + this.getHeightM() + CFG.PADD,
            this.getWidthM(),
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
      IMGManager.getIMG(Images.pix255).drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeightM() + CFG.PADD, this.getWidthM() + 2);
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void actionEL(int iID) {
      this.getMenuElem(iID).actionElem(iID);
   }

   @Override
   public void setVisibleM(boolean visible) {
      if (visible) {
         super.setVisibleM(visible);
         this.setHideAnimation(false);
      } else {
         this.setHideAnimation(true);
      }
   }

   public final void setHideAnimation(boolean nHideAnimation) {
      if (nHideAnimation != hideAnimation) {
         if (lTime > System.currentTimeMillis() - GameValues.gvInGame.MENUS_ANIMATION_TIME) {
            lTime = System.currentTimeMillis() - (GameValues.gvInGame.MENUS_ANIMATION_TIME - (System.currentTimeMillis() - lTime));
         } else {
            lTime = System.currentTimeMillis();
         }

         CFG.setRenderO(true);
      }

      hideAnimation = nHideAnimation;
   }
}
