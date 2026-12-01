package age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest2;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.ButtonN_Governments;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph2.Graph2;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScale;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_View_Governments extends Menu {
   public static long lTime = 0L;
   public static boolean hideAnimation = true;

   public Menu_InGame_View_Governments() {
      int tempW = CFG.CIV_INFO_MENU_WIDTH + CFG.BUTTON_W * 3 / 4 + CFG.BUTTON_W;
      int tY = 0;
      List<MenuElemUI> menuElements = new ArrayList<>();
      List<Integer> tempGovernments = new ArrayList<>();
      List<Integer> tempGovernmentsIDs = new ArrayList<>();
      List<Long> tempGovPopulation = new ArrayList<>();
      List<Integer> tempBestCivID = new ArrayList<>();
      List<Long> tempBestPopulation = new ArrayList<>();
      List<Integer> tSorted = new ArrayList<>();

      try {
         for (int i = 0; i < CFG.ideologiesMgr.getIdeologiesSize(); i++) {
            tempGovernments.add(0);
            tempGovernmentsIDs.add(i);
            tempBestCivID.add(0);
            tempBestPopulation.add(0L);
            tempGovPopulation.add(0L);
         }

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
               tempGovernments.set(CFG.core.getCiv(i).getIdeology(), tempGovernments.get(CFG.core.getCiv(i).getIdeology()) + 1);
               long tPop = CFG.core.getCiv(i).countPop();
               tempGovPopulation.set(CFG.core.getCiv(i).getIdeology(), tempGovPopulation.get(CFG.core.getCiv(i).getIdeology()) + tPop);
               if (tPop > tempBestPopulation.get(CFG.core.getCiv(i).getIdeology())) {
                  tempBestCivID.set(CFG.core.getCiv(i).getIdeology(), i);
                  tempBestPopulation.set(CFG.core.getCiv(i).getIdeology(), tPop);
               }
            }
         }

         while (!tempGovernmentsIDs.isEmpty()) {
            int tBest = 0;

            for (int i = 1; i < tempGovernmentsIDs.size(); i++) {
               if (tempGovernments.get(tempGovernmentsIDs.get(i)) > tempGovernments.get(tempGovernmentsIDs.get(tBest))) {
                  tBest = i;
               }
            }

            tSorted.add(tempGovernmentsIDs.get(tBest));
            tempGovernmentsIDs.remove(tBest);
         }

         for (int i = tSorted.size() - 1; i >= 0; i--) {
            if (tempGovernments.get(tSorted.get(i)) == 0) {
               tSorted.remove(i);
            }
         }

         if (!tSorted.isEmpty()) {
            int taxesGraphW = Math.max(CFG.BUTTON_W + CFG.BUTTON_W / 4, (int)((tempW - CFG.PADD * 4) * 0.125F)) - CFG.PADD;

            for (int i = 0; i < tSorted.size(); i++) {
               menuElements.add(
                  new ButtonN_Governments(
                     CFG.ideologiesMgr.getIdeologyID(tSorted.get(i)).getColor(),
                     CFG.ideologiesMgr.getIdeologyID(tSorted.get(i)).getName(),
                     tSorted.get(i),
                     CFG.lang.get("Civilizations") + ": ",
                     CFG.getNumberWthSpaces("" + tempGovernments.get(tSorted.get(i))),
                     Images.provinces,
                     CFG.COLOR_TEXT_NUM_OF_PROVINCES,
                     0,
                     tY,
                     tempW - taxesGraphW,
                     tempBestCivID.get(tSorted.get(i)),
                     CFG.getNumber_SHORT(tempGovPopulation.get(tSorted.get(i)))
                  ) {
                     @Override
                     public void actionElem(int iID) {
                        CFG.menus.setVisible_InGame_ViewGovernmentsSelected(true, this.iGovernmentID);
                     }
                  }
               );
               menuElements.get(menuElements.size() - 1).setCurr(i % 2);
               menuElements.add(
                  new Graph2(
                     "A",
                     "B",
                     tempW - taxesGraphW,
                     tY,
                     taxesGraphW,
                     CFG.BUTTON_H - 2,
                     true,
                     1,
                     Graph2.GraphType.GOVERNMENT_POPULATION,
                     false,
                     tSorted.get(i),
                     true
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
            }
         } else {
            menuElements.add(new TextScale(CFG.lang.get("NoData"), -1, 0, tY, tempW, CFG.BUTTON_H * 3 / 4, 0.75F));
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      } catch (IndexOutOfBoundsException ex) {
         CFG.exceptionStack(ex);
      }

      this.initMenu(
         new TitleM_TextSmall(CFG.lang.get("Governments"), CFG.BUTTON_H * 3 / 5, false, false) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.gameTopEdgeTitle)
                  .draw2O(
                     oSB,
                     Menu_InGame_View_Governments.this.getPosX() + iTranslateX,
                     Menu_InGame_View_Governments.this.getPosY() - Core.PADDING - IMGManager.getIMG(Images.gameTopEdgeTitle).getHeight() - this.getHeightT(),
                     Menu_InGame_View_Governments.this.getWidthM() + 2 + Core.PADDING,
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(new Color(0.28235295F, 0.5294118F, 0.37254903F, 0.165F));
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
               oSB.setColor(new Color(0.28235295F, 0.5294118F, 0.37254903F, 0.375F));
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
                     Menu_InGame_View_Governments.this.getPosX() + iTranslateX,
                     Menu_InGame_View_Governments.this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight(),
                     Menu_InGame_View_Governments.this.getWidthM()
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_InGame_View_Governments.this.getPosX() + iTranslateX,
                     Menu_InGame_View_Governments.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     Menu_InGame_View_Governments.this.getWidthM(),
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_InGame_View_Governments.this.getPosX() + iTranslateX,
                     Menu_InGame_View_Governments.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight()
                        - 1,
                     Menu_InGame_View_Governments.this.getWidthM(),
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Menu_InGame_View_Governments.this.getPosX() + iTranslateX,
                     Menu_InGame_View_Governments.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Menu_InGame_View_Governments.this.getWidthM() / 4,
                     1
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Menu_InGame_View_Governments.this.getPosX()
                        + Menu_InGame_View_Governments.this.getWidthM()
                        - Menu_InGame_View_Governments.this.getWidthM() / 4
                        + iTranslateX,
                     Menu_InGame_View_Governments.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Menu_InGame_View_Governments.this.getWidthM() / 4,
                     1,
                     true,
                     false
                  );
               oSB.setColor(Color.WHITE);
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
