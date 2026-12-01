package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Menus.RTO.Menu_InGame_RTO2;

public class Actions extends Thread {
   @Override
   public void run() {
      doActions();
   }

   public static void doActions() {
      long time = System.nanoTime();
      time = System.nanoTime();

      try {
         CFG.menus.getInGameProvInfo().getMenuElem(0).setTextE(CFG.lang.get("Next"));

         try {
            CFG.gameAction.battleReports.clear();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         if (CFG.getIsDesktop()) {
            runRevolts();
         }

         time = System.nanoTime();
         time = System.nanoTime();
         time = System.nanoTime();
         time = System.nanoTime();
         time = System.nanoTime();
         CFG.menus.updateBuildProvinceHoverInformation();
         CFG.gameAction.resetCurrentMoveUnits();
         time = System.nanoTime();
         CFG.menus.setVisibleInGame_Messages(false);
         time = System.nanoTime();
         if ((!RTS.isEnabled() || RTS.PAUSE) && CFG.gameAction.showNextPlayerTurnView()) {
            CFG.map.getMpB().updateWorldMap_Shaders();
            Render.updateRenderer();
            if (CFG.FOG_OF_WAR == 2) {
               CFG.core.enableDrawCivlizationsRegions_Player(CFG.PLAYER_TURN_ID);
            } else {
               CFG.core.enableDrawCivlizationsRegions_Players();
            }
         }

         try {
            if (!CFG.SPECTATOR_MODE) {
               for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                  if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getGold() < GameValues.gvInvestEconomy.BUDGET_LOCK_INVESTMENTS_IF_GOLD_BELOW) {
                     CFG.core
                        .getCiv(CFG.core.getPlayer(i).getCivId())
                        .setSpendingInvestmentsB(
                           Math.min(
                              CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getSpendingInvestmentsB(),
                              CFG.ideologiesMgr
                                 .getInvestments(
                                    CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology(),
                                    CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                                 )
                           )
                        );
                     CFG.core
                        .getCiv(CFG.core.getPlayer(i).getCivId())
                        .setSpendingGoodsB(
                           Math.min(
                              CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getSpendingGoodsB(),
                              CFG.ideologiesMgr
                                 .getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getIdeology())
                                 .getMin_Goods(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                           )
                        );
                  }
               }
            }
         } catch (Exception var31) {
         }

         time = System.nanoTime();
         CFG.core.clearMoveUnits_JustDraw_AnotherArmies();
         time = System.nanoTime();
         CFG.map.getTouchMgr().ueExA();
         time = System.nanoTime();
         TechManager.updateCivs_ResearchProgress();
         time = System.nanoTime();
         CFG.oAI.setLoadingTurnActionsOfCivID(0);
         time = System.nanoTime();
         CFG.oAI.buildAI_Data();
         time = System.nanoTime();

         try {
            CFG.oAI.turnOrders_0();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            CFG.oAI.turnOrders_1();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            CFG.oAI.turnOrders_2();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            CFG.oAI.turnOrders();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            CFG.oAI.turnOrders_InvestForeign();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         try {
            CFG.oAI.turnOrders_End();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         time = System.nanoTime();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            try {
               for (int j = 0; j < CFG.core.getCiv(i).moveUnitsSize(); j++) {
                  CFG.core
                     .getProv(CFG.core.getCiv(i).getMoveUnits(j).getFromProviID())
                     .updateArmy4(
                        i,
                        CFG.core.getProv(CFG.core.getCiv(i).getMoveUnits(j).getFromProviID()).getArmyCivID1(i)
                           + CFG.core.getCiv(i).getMoveUnits(j).getNumberOfUnits()
                     );
               }

               for (int j = 0; j < CFG.core.getCiv(i).getMoveUnitsPlunderSize(); j++) {
                  CFG.core
                     .getProv(CFG.core.getCiv(i).getMoveUnitsPlunder(j).getFromProvinceID())
                     .updateArmy4(
                        i,
                        CFG.core.getProv(CFG.core.getCiv(i).getMoveUnitsPlunder(j).getFromProvinceID()).getArmyCivID1(i)
                           + CFG.core.getCiv(i).getMoveUnitsPlunder(j).getNumOfUnits()
                     );
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         time = System.nanoTime();
         time = System.nanoTime();
         time = System.nanoTime();
         CFG.gameAction.setActiveTurnState(GameAction.TurnStates.TURN_ACTIONS);
         time = System.nanoTime();
         CFG.core.disableDrawCivlizationsRegions_Players();
         CFG.map.getTouchMgr().ueExA();
         time = System.nanoTime();
         CFG.map.getMpB().updateWorldMap_Shaders();
         Render.updateRenderer();
         Render.updateDrawMoveUnits();
         CFG.core.updateDrawMoveUnitsArmy();
         time = System.nanoTime();
         CFG.gameAction.SHOW_REPORT = false;

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            CFG.core.getCiv(i).runRecruitArmyNT();
         }

         CFG.menus.updateBuildProvinceHoverInformation();
         time = System.nanoTime();
      } catch (StackOverflowError ex) {
         CFG.exceptionStack(ex);

         try {
            CFG.menus.getInGameProvInfo().getMenuElem(0).setClickable(true);
         } catch (Exception var22) {
         }
      } finally {
         time = System.nanoTime();

         try {
            CFG.menus.getInGameProvInfo().getMenuElem(0).setClickable(true);
         } catch (Exception var21) {
         }
      }

      CFG.setRenderO(true);
      Menu_InGame_RTO2.TIME_CONTINUE = System.currentTimeMillis();
   }

   public static final void runRevolts() {
      long time = System.nanoTime();

      try {
         CFG.core.revoltDeclareIndependence();
         time = System.nanoTime();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError exr) {
         CFG.exceptionStack(exr);
      }

      try {
         CFG.gameAction.beginUprising();
         time = System.nanoTime();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError exr) {
         CFG.exceptionStack(exr);
      }
   }
}
