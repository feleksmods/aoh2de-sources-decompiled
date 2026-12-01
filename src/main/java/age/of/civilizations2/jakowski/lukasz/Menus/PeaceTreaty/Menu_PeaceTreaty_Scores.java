package age.of.civilizations2.jakowski.lukasz.Menus.PeaceTreaty;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextPeaceTreaty_Scores;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_PeaceTreaty_Scores extends Menu {
   public final float FONT_SCALE = 0.8F;

   public Menu_PeaceTreaty_Scores() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tMenuWidth = CFG.CIV_INFO_MENU_WIDTH * 2 / 5;
      int tElementH = Math.max(CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4, CFG.CIV_FLAG_HEIGHT + CFG.PADD * 4);
      int tPosY = 0;
      boolean playerIsDefender = false;

      for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         if (CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(i).iCivID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
            playerIsDefender = true;
            break;
         }
      }

      List<Integer> lSortedDefenders = new ArrayList<>();
      List<Integer> tempDefenders = new ArrayList<>();
      List<Integer> lSortedAggressors = new ArrayList<>();
      List<Integer> tempAggressors = new ArrayList<>();

      for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.size(); i++) {
         tempDefenders.add(i);
      }

      while (tempDefenders.size() > 0) {
         int iBest = 0;

         for (int i = 1; i < tempDefenders.size(); i++) {
            if (CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(tempDefenders.get(iBest)).iVictoryPointsLeft
               < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(tempDefenders.get(i)).iVictoryPointsLeft) {
               iBest = i;
            }
         }

         lSortedDefenders.add(tempDefenders.get(iBest));
         tempDefenders.remove(iBest);
      }

      for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.size(); i++) {
         tempAggressors.add(i);
      }

      while (tempAggressors.size() > 0) {
         int iBest = 0;

         for (int i = 1; i < tempAggressors.size(); i++) {
            if (CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(tempAggressors.get(iBest)).iVictoryPointsLeft
               < CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(tempAggressors.get(i)).iVictoryPointsLeft) {
               iBest = i;
            }
         }

         lSortedAggressors.add(tempAggressors.get(iBest));
         tempAggressors.remove(iBest);
      }

      if (playerIsDefender) {
         for (int i = 0; i < lSortedDefenders.size(); i++) {
            menuElements.add(
               new TextPeaceTreaty_Scores(
                  CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(lSortedDefenders.get(i)).iCivID,
                  CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(lSortedDefenders.get(i)).iVictoryPointsLeft,
                  0,
                  tPosY,
                  tMenuWidth - 2
               )
            );
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         for (int i = 0; i < lSortedAggressors.size(); i++) {
            menuElements.add(
               new TextPeaceTreaty_Scores(
                  CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(lSortedAggressors.get(i)).iCivID,
                  CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(lSortedAggressors.get(i)).iVictoryPointsLeft,
                  0,
                  tPosY,
                  tMenuWidth - 2
               )
            );
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      } else {
         for (int i = 0; i < lSortedAggressors.size(); i++) {
            menuElements.add(
               new TextPeaceTreaty_Scores(
                  CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(lSortedAggressors.get(i)).iCivID,
                  CFG.peaceTreatyData.peaceTreatyGD.civsDemandsAggressors.get(lSortedAggressors.get(i)).iVictoryPointsLeft,
                  0,
                  tPosY,
                  tMenuWidth - 2
               )
            );
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         for (int i = 0; i < lSortedDefenders.size(); i++) {
            menuElements.add(
               new TextPeaceTreaty_Scores(
                  CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(lSortedDefenders.get(i)).iCivID,
                  CFG.peaceTreatyData.peaceTreatyGD.civsDemandsDefenders.get(lSortedDefenders.get(i)).iVictoryPointsLeft,
                  0,
                  tPosY,
                  tMenuWidth - 2
               )
            );
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      }

      int tempPosY = Math.max(
         Math.max(
               Math.max(CFG.BUTTON_H, IMGManager.getIMG(Images.flagDiplomacyOver).getHeight() + CFG.PADD * 2),
               Math.max(CFG.CIV_FLAG_HEIGHT + CFG.PADD * 4, (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * 2 + CFG.PADD)
            )
            + CFG.PADD * 2,
         CFG.BUTTON_H + CFG.PADD
      );
      this.initMenu(
         new TitleM_TextSmall(null, CFG.BUTTON_H / 2, false, false) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 1.0F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     nWidth,
                     this.getHeightT(),
                     false,
                     false
                  );
               oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.4F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     nWidth,
                     this.getHeightT(),
                     false,
                     false
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     nWidth / 2,
                     this.getHeightT(),
                     false,
                     false
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB, nPosX + iTranslateX, nPosY + 1 - this.getHeightT() - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth, 1, false, false
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.7F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB, nPosX + iTranslateX, nPosY + 1 - this.getHeightT() - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth, 1, false, false
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB, nPosX + iTranslateX, nPosY + 2 - this.getHeightT() - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth, 1, false, false
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(oSB, nPosX + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth, 1, false, false);
               oSB.setColor(Color.WHITE);
               Renderer.drawText(
                  oSB,
                  CFG.FONT_BOLD_SMALL,
                  this.getText(),
                  nPosX + CFG.PADD * 2 + iTranslateX,
                  2 + nPosY - this.getHeightT() + (this.getHeightT() - this.getTextHeight()) / 2,
                  Color.WHITE
               );
            }
         },
         0,
         tempPosY + CFG.BUTTON_H / 2,
         tMenuWidth,
         Math.min(tElementH * 6, menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE()),
         menuElements,
         true,
         false
      );

      for (int i = 0; i < this.getMenuElemsSize(); i++) {
         this.getMenuElem(i).setCurr(i % 2);
      }

      this.updateLang();
   }

   @Override
   public void updateLang() {
      this.getTitleM().setText(CFG.lang.get("Score"));
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      super.draw(oSB, iTranslateX, 1 + iTranslateY, sliderMenuIsActive);
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX + CFG.PADD, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void drawCloseButton(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      this.getCloseButtonImage(sliderMenuIsActive)
         .drawO(
            oSB,
            this.getPosX() + this.getWidthM() - IMGManager.getIMG(Images.btnClose).getWidth() * 3 / 5 + iTranslateX,
            this.getPosY() - this.getTitleM().getHeightT() - IMGManager.getIMG(Images.btnClose).getHeight() + iTranslateY,
            IMGManager.getIMG(Images.btnClose).getWidth() * 3 / 5,
            IMGManager.getIMG(Images.btnClose).getHeight() * 3 / 5
         );
   }

   @Override
   public void actionEL(int iID) {
      this.getMenuElem(iID).actionElem(iID);
   }
}
