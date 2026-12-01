package age.of.civilizations2.jakowski.lukasz.Menus.Slider;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.RTS;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Game.Button_Game_Accept;
import age.of.civilizations2.jakowski.lukasz.Button.Game.Button_Game_Decline;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy;
import age.of.civilizations2.jakowski.lukasz.Sliders.LR.Slider_LR_PercOver_Regroup;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Slider_Regroup extends Menu {
   public Menu_InGame_Slider_Regroup() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(new Button_Game_Decline(CFG.PADD, CFG.PADD, true));
      menuElements.add(new Button_Game_Accept(CFG.GAMEWIDTH - CFG.PADD - CFG.BUTTON_W, CFG.PADD, true) {
         @Override
         public int getSFXElem() {
            return SFXManager.SFX_MOVE_REGROUP;
         }
      });
      menuElements.add(
         new Slider_LR_PercOver_Regroup(CFG.BUTTON_W + CFG.PADD * 2, CFG.PADD, CFG.GAMEWIDTH - CFG.BUTTON_W * 2 - CFG.PADD * 4, CFG.BUTTON_H, 0, 200, 100)
      );
      this.initMenu(
         null,
         0,
         CFG.GAMEHEIGHT - CFG.map.getMpB().getMinimapHeight() - CFG.BUTTON_H - CFG.PADD * 2,
         CFG.GAMEWIDTH,
         CFG.BUTTON_H + CFG.PADD * 2,
         menuElements,
         false,
         false
      );
      this.updateLang();
      CFG.fMOVE_MENU_PERCENTAGE = 5.0F;
      CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      CFG.fMOVE_MENU_PERCENTAGE = CFG.fMOVE_MENU_PERCENTAGE + (float)(System.currentTimeMillis() - CFG.lMOVE_MENU_TIME) / 250.0F * 95.0F;
      if (CFG.fMOVE_MENU_PERCENTAGE > 100.0F) {
         CFG.fMOVE_MENU_PERCENTAGE = 100.0F;
      } else {
         CFG.setRenderO(true);
      }

      CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
      Rectangle clipBounds = new Rectangle(this.getPosX() + iTranslateX, CFG.GAMEHEIGHT - this.getPosY() - iTranslateY, this.getWidthM(), -this.getHeightM());
      oSB.flush();
      ScissorStack.pushScissors(clipBounds);
      IMGManager.getIMG(Images.bgGameMenu)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY()
               - IMGManager.getIMG(Images.bgGameMenu).getHeight()
               + (int)(this.getHeightM() * (100.0F - CFG.fMOVE_MENU_PERCENTAGE) / 100.0F)
               + iTranslateY,
            this.getWidthM(),
            this.getHeightM()
         );
      oSB.setColor(CFG.COLOR_BG_GAME_MENU_SHADOW);
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() + this.getHeightM() - 1 - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            this.getWidthM(),
            1
         );
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() + this.getHeightM() - 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthM(),
            1
         );
      oSB.setColor(Color.WHITE);
      super.draw(oSB, iTranslateX, (int)(this.getHeightM() * (100.0F - CFG.fMOVE_MENU_PERCENTAGE) / 100.0F) + iTranslateY, sliderMenuIsActive);
   }

   @Override
   public void beginClipM(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
   }

   @Override
   public void extraAction() {
      try {
         boolean armyMoved = false;
         if (CFG.chosenProvinces_Regroup.size() > 1) {
            List<RegroupArmy> regroupData = new ArrayList<>();
            int moveFromProvinceID = CFG.core.getActiveProvID();

            for (int a = 0; a < CFG.chosenProvinces_Regroup.size(); a++) {
               RegroupArmy nRegroup = new RegroupArmy(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), moveFromProvinceID, CFG.chosenProvinces_Regroup.get(a));
               if (nRegroup.getRouteSize() > 0) {
                  regroupData.add(nRegroup);
               }
            }

            if (!regroupData.isEmpty()) {
               int armyPerMove = (int)Math.ceil((float)this.getMenuElem(2).getCurr() / regroupData.size());
               if (armyPerMove > 1) {
                  for (int a = 0; a < regroupData.size(); a++) {
                     if (regroupData.get(a).getRouteSize() == 1) {
                        CFG.gameAction
                           .moveArmyAction(
                              moveFromProvinceID,
                              regroupData.get(a).getToProvinceID(),
                              armyPerMove,
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                              true,
                              true
                           );
                        armyMoved = true;
                     } else if (CFG.gameAction
                        .moveArmyAction(
                           moveFromProvinceID, regroupData.get(a).getRoute(0), armyPerMove, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), true, true
                        )) {
                        regroupData.get(a).setFromProvinceID(regroupData.get(a).getRoute(0));
                        regroupData.get(a).removeRoute(0);
                        regroupData.get(a).setNumOfUnits(armyPerMove);
                        CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).addRegroupArmy(regroupData.get(a));
                        armyMoved = true;
                     }
                  }
               }
            }
         }

         CFG.clearChosenProvinceRegroup();
         if (!armyMoved) {
            if (CFG.core.currentRegroupArmy.getRouteSize() == 1) {
               CFG.gameAction
                  .moveArmyAction(
                     CFG.core.getActiveProvID(),
                     CFG.chosenProvinceID,
                     this.getMenuElem(2).getCurr(),
                     CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                     true,
                     true
                  );
            } else if (CFG.gameAction
               .moveArmyAction(
                  CFG.core.getActiveProvID(),
                  CFG.core.currentRegroupArmy.getRoute(0),
                  this.getMenuElem(2).getCurr(),
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                  true,
                  true
               )) {
               CFG.core.currentRegroupArmy.setFromProvinceID(CFG.core.currentRegroupArmy.getRoute(0));
               CFG.core.currentRegroupArmy.removeRoute(0);
               CFG.core.currentRegroupArmy.setNumOfUnits(this.getMenuElem(2).getCurr());
               CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).addRegroupArmy(CFG.core.currentRegroupArmy);
            }

            try {
               if (this.getMenuElem(2).getCurr() < CFG.MIN_ARMY_REQUIRED_TO_ATTACK
                  && CFG.core.getProv(CFG.chosenProvinceID).getCivId() > 0
                  && CFG.core.getCivsAtWar(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getProv(CFG.chosenProvinceID).getCivId())) {
                  CFG.toastM
                     .addM(CFG.lang.get("MinArmyRequiredToAttack") + ": " + CFG.MIN_ARMY_REQUIRED_TO_ATTACK + " " + CFG.lang.get("Units"), CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } catch (Exception var6) {
            }
         }

         CFG.core.resetRegroupArmy_Data();
         CFG.core.checkProvinceActionMenu();
         CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         CFG.core.getPlayer(CFG.PLAYER_TURN_ID).setNoOrders(false);
         if (RTS.isEnabled() && !RTS.PAUSE) {
            RTS.updateTimePast_AfterAction(0.75F);
         }
      } catch (IndexOutOfBoundsException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }
      }
   }

   @Override
   public final void actionEL(int iID) {
      switch (iID) {
         case 0:
            CFG.core.resetRegroupArmy_Data();
            CFG.core.checkProvinceActionMenu();
            if (RTS.isEnabled() && !RTS.PAUSE) {
               RTS.updateTimePast_AfterAction(0.5F);
            }
            break;
         case 1:
            this.extraAction();
            break;
         case 2:
            CFG.menus.updateInGame_ActionInfo_Regroup();
      }
   }

   @Override
   public void setVisibleM(boolean visible) {
      super.setVisibleM(visible);
      if (visible) {
         CFG.fMOVE_MENU_PERCENTAGE = 5.0F;
         CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
      }
   }

   @Override
   public void onHovered() {
      CFG.menus.setOrderOfMenu_InGame_Recruit();
   }
}
