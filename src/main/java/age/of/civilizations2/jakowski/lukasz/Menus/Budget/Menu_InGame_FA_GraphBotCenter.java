package age.of.civilizations2.jakowski.lukasz.Menus.Budget;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.Button_Transparent;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph;
import age.of.civilizations2.jakowski.lukasz.Graphs.GraphData;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_FA_GraphBotCenter extends Menu {
   public static long lTime = 0L;

   public Menu_InGame_FA_GraphBotCenter() {
      int tempHeight = 0;
      int tempWidth = 0;
      if ((!CFG.isAndroid() || !CFG.LANDSCAPE) && !CFG.isIOS() && AoCGame.LEFT == 0) {
         tempHeight = CFG.GAMEHEIGHT
            - (
               IMGManager.getIMG(Images.topFlagBG).getHeight()
                  + CFG.PADD * 2
                  + IMGManager.getIMG(Images.topFlagFrame).getHeight()
                  + CFG.PADD * 4
                  + CFG.TEXT_HEIGHT_DEFAULT
                  + CFG.PADD * 4
            )
            - CFG.map.getMpB().getMinimapHeight()
            - CFG.PADD * 2
            - CFG.BUTTON_H * 3 / 4;
         tempWidth = (int)(CFG.GAMEWIDTH - CFG.GAMEWIDTH * GameValues.gvInGame.FLAG_BUDGET_WIDTH - CFG.PADD * 2);
      } else {
         tempHeight = CFG.GAMEHEIGHT
            - (
               IMGManager.getIMG(Images.topFlagBG).getHeight()
                  + CFG.PADD * 2
                  + IMGManager.getIMG(Images.topFlagFrame).getHeight()
                  + CFG.PADD * 4
                  + CFG.TEXT_HEIGHT_DEFAULT
                  + CFG.PADD * 4
            )
            - CFG.PADD * 2
            - CFG.BUTTON_H * 3 / 4;
         tempWidth = (int)(Menu_InGame_FA_Top.getWindowWidth() - Menu_InGame_FA_Top.getWindowWidth() * GameValues.gvInGame.FLAG_BUDGET_WIDTH - CFG.PADD * 2);
      }

      List<MenuElemUI> menuElements = new ArrayList<>();
      List<Boolean> tAdded = new ArrayList<>();

      for (int i = 0; i < CFG.core.getCivsSize(); i++) {
         tAdded.add(CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i));
      }

      List<Integer> tempCivs = new ArrayList<>();
      int nLoad = 1;
      tAdded.set(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), true);
      tempCivs.add(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (!tAdded.get(i) && CFG.core.getCivsAtWar(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), i)) {
            tAdded.set(i, true);
            tempCivs.add(i);
            nLoad++;
         }
      }

      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         if (i != CFG.PLAYER_TURN_ID
            && CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs() > 0
            && (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(CFG.core.getPlayer(i).getCivId()))) {
            tAdded.set(CFG.core.getPlayer(i).getCivId(), true);
            tempCivs.add(CFG.core.getPlayer(i).getCivId());
            nLoad++;
         }
      }

      List<Integer> tempNeighboors = new ArrayList<>();

      for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumOfProvs(); i++) {
         for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(i)).getNeighProvincesSize(); j++) {
            if (CFG.core
                     .getProv(CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(i)).getNeighProvinces(j))
                     .getCivId()
                  > 0
               && !tAdded.get(
                  CFG.core
                     .getProv(CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(i)).getNeighProvinces(j))
                     .getCivId()
               )) {
               tempNeighboors.add(
                  CFG.core
                     .getProv(CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(i)).getNeighProvinces(j))
                     .getCivId()
               );
               tAdded.set(
                  CFG.core
                     .getProv(CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getProvID(i)).getNeighProvinces(j))
                     .getCivId(),
                  true
               );
               nLoad++;
            }
         }
      }

      while (!tempNeighboors.isEmpty()) {
         int tBest = 0;

         for (int i = 1; i < tempNeighboors.size(); i++) {
            if (CFG.core.getCiv(tempNeighboors.get(tBest)).getNumOfProvs() < CFG.core.getCiv(tempNeighboors.get(i)).getNumOfProvs()) {
               tBest = i;
            }
         }

         tempCivs.add(tempNeighboors.get(tBest));
         tempNeighboors.remove(tBest);
      }

      tempNeighboors.clear();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (!tAdded.get(i)) {
            tempNeighboors.add(i);
         }
      }

      if (Menu_InGame_FA_RightRank.iViewMode != 0) {
         if (Menu_InGame_FA_RightRank.iViewMode == 1) {
            List<Integer> tempPop = new ArrayList<>();

            for (int i = 0; i < tempNeighboors.size(); i++) {
               tempPop.add((int)Math.max(1L, CFG.core.getCiv(tempNeighboors.get(i)).countPop()));
            }

            while (!tempNeighboors.isEmpty()) {
               int tBest = 0;

               for (int i = 1; i < tempNeighboors.size(); i++) {
                  if (tempPop.get(tBest) < tempPop.get(i)) {
                     tBest = i;
                  }
               }

               tempCivs.add(tempNeighboors.get(tBest));
               tempNeighboors.remove(tBest);
               tempPop.remove(tBest);
            }
         } else if (Menu_InGame_FA_RightRank.iViewMode == 2) {
            while (!tempNeighboors.isEmpty()) {
               int tBest = 0;

               for (int i = 1; i < tempNeighboors.size(); i++) {
                  if (CFG.core.getCiv(tempNeighboors.get(tBest)).getTechLevel() < CFG.core.getCiv(tempNeighboors.get(i)).getTechLevel()) {
                     tBest = i;
                  }
               }

               tempCivs.add(tempNeighboors.get(tBest));
               tempNeighboors.remove(tBest);
            }
         } else if (Menu_InGame_FA_RightRank.iViewMode == 3) {
            while (!tempNeighboors.isEmpty()) {
               int tBest = 0;

               for (int i = 1; i < tempNeighboors.size(); i++) {
                  if (CFG.core.getCiv(tempNeighboors.get(tBest)).getRankScore() < CFG.core.getCiv(tempNeighboors.get(i)).getRankScore()) {
                     tBest = i;
                  }
               }

               tempCivs.add(tempNeighboors.get(tBest));
               tempNeighboors.remove(tBest);
            }
         }
      } else {
         while (!tempNeighboors.isEmpty()) {
            int tBest = 0;

            for (int i = 1; i < tempNeighboors.size(); i++) {
               if (CFG.core.getCiv(tempNeighboors.get(tBest)).getNumOfProvs() < CFG.core.getCiv(tempNeighboors.get(i)).getNumOfProvs()) {
                  tBest = i;
               }
            }

            tempCivs.add(tempNeighboors.get(tBest));
            tempNeighboors.remove(tBest);
         }
      }

      try {
         menuElements.add(
            new Graph(
               CFG.lang.get("Turn"),
               Menu_InGame_FA_RightRank.getViewName(),
               CFG.PADD * 2,
               CFG.PADD * 2,
               tempWidth * 7 / 10 - CFG.PADD * 4,
               tempHeight - tempHeight / 2 - CFG.PADD * 3,
               true,
               tempCivs,
               Math.min(
                  nLoad,
                  CFG.getIsDesktop()
                     ? GameValues.gvInGame.FLAG_MENU_GRAPH_BOT_NUM_OF_CIVS_TO_LOAD
                     : GameValues.gvInGame.FLAG_MENU_GRAPH_BOT_NUM_OF_CIVS_TO_LOAD_MOBILE
               )
            ) {
               @Override
               public void loadData(int i) {
                  if (Menu_InGame_FA_RightRank.iViewMode == 0) {
                     super.loadData(i);
                  } else if (Menu_InGame_FA_RightRank.iViewMode == 1) {
                     int nStartTurnID = -1;
                     int j = 0;

                     for (int jSize = CFG.timelapseManager.timelapseStatsPopulation.lPopulation.size(); j < jSize; j++) {
                        if (CFG.timelapseManager.timelapseStatsPopulation.lPopulation.get(j).size() > this.lData.get(i).getCivID()) {
                           nStartTurnID = j;
                           break;
                        }
                     }

                     List<Integer> tempPoints = new ArrayList<>();
                     if (nStartTurnID >= 0) {
                        int jx = nStartTurnID;

                        for (int jSize = CFG.timelapseManager.timelapseStatsPopulation.lPopulation.size(); jx < jSize; jx++) {
                           tempPoints.add(CFG.timelapseManager.timelapseStatsPopulation.lPopulation.get(jx).get(this.lData.get(i).getCivID()));
                        }
                     }

                     if (!tempPoints.isEmpty()) {
                        this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints, nStartTurnID));
                        this.lData.get(i).setDrawData(true);
                        this.updateMoveable();
                        this.buildGraph();
                     }
                  } else if (Menu_InGame_FA_RightRank.iViewMode == 2) {
                     int nStartTurnID = -1;
                     int j = 0;

                     for (int jSize = CFG.timelapseManager.timelapseStatsTechnology.lTechnologyLevel.size(); j < jSize; j++) {
                        if (CFG.timelapseManager.timelapseStatsTechnology.lTechnologyLevel.get(j).size() > this.lData.get(i).getCivID()) {
                           nStartTurnID = j;
                           break;
                        }
                     }

                     List<Integer> tempPoints = new ArrayList<>();
                     if (nStartTurnID >= 0) {
                        int jx = nStartTurnID;

                        for (int jSize = CFG.timelapseManager.timelapseStatsTechnology.lTechnologyLevel.size(); jx < jSize; jx++) {
                           tempPoints.add(CFG.timelapseManager.timelapseStatsTechnology.lTechnologyLevel.get(jx).get(this.lData.get(i).getCivID()));
                        }
                     }

                     if (!tempPoints.isEmpty()) {
                        this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints, nStartTurnID));
                        this.lData.get(i).setDrawData(true);
                        this.updateMoveable();
                        this.buildGraph();
                     }
                  } else if (Menu_InGame_FA_RightRank.iViewMode == 3) {
                     int nStartTurnID = -1;
                     int j = 0;

                     for (int jSize = CFG.timelapseManager.timelapseStatsRank.lRank.size(); j < jSize; j++) {
                        if (CFG.timelapseManager.timelapseStatsRank.lRank.get(j).size() > this.lData.get(i).getCivID()) {
                           nStartTurnID = j;
                           break;
                        }
                     }

                     List<Integer> tempPoints = new ArrayList<>();
                     if (nStartTurnID >= 0) {
                        int jx = nStartTurnID;

                        for (int jSize = CFG.timelapseManager.timelapseStatsRank.lRank.size(); jx < jSize; jx++) {
                           tempPoints.add(CFG.timelapseManager.timelapseStatsRank.lRank.get(jx).get(this.lData.get(i).getCivID()));
                        }
                     }

                     if (!tempPoints.isEmpty()) {
                        this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints, nStartTurnID));
                        this.lData.get(i).setDrawData(true);
                        this.updateMoveable();
                        this.buildGraph();
                     }
                  }
               }
            }
         );
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      menuElements.add(new Button_Transparent(0, 0, tempWidth * 7 / 10, tempHeight - tempHeight / 2, true));
      this.initMenu(
         null,
         (int)(Menu_InGame_FA_Top.getWindowWidth() - Menu_InGame_FA_Top.getWindowWidth() * (1.0F - GameValues.gvInGame.FLAG_BUDGET_WIDTH) + AoCGame.LEFT),
         tempHeight / 2
            + IMGManager.getIMG(Images.topFlagBG).getHeight()
            + CFG.PADD * 2
            + IMGManager.getIMG(Images.topFlagFrame).getHeight()
            + CFG.PADD * 4
            + CFG.TEXT_HEIGHT_DEFAULT
            + CFG.PADD * 4
            + CFG.BUTTON_H * 3 / 4,
         tempWidth * 7 / 10,
         tempHeight - tempHeight / 2,
         menuElements,
         false,
         false
      );
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (lTime + 225L >= System.currentTimeMillis()) {
         Rectangle clipBounds = new Rectangle(
            this.getPosX(),
            CFG.GAMEHEIGHT - this.getPosY(),
            this.getWidthM(),
            -((int)(this.getHeightM() * ((float)(System.currentTimeMillis() - lTime) / 225.0F)))
         );
         oSB.flush();
         ScissorStack.pushScissors(clipBounds);
         oSB.setColor(Color.WHITE);
         IMGManager.getIMG(Images.gameTopEdgeLineHorizontal)
            .draw2O(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLineHorizontal).getHeight() + iTranslateY,
               this.getWidthM(),
               this.getHeightM() + Core.PADDING,
               true,
               true
            );
         oSB.setColor(new Color(0.025F, 0.025F, 0.025F, 0.25F));
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthM(),
               this.getHeightM()
            );
         oSB.setColor(new Color(0.025F, 0.025F, 0.025F, 0.75F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthM() - 2,
               CFG.BUTTON_H / 4
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               CFG.BUTTON_H / 4,
               this.getHeightM() - 2
            );
         oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE));
         IMGManager.getIMG(Images.pix255)
            .drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, 1, this.getHeightM() - 2);
         oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.375F));
         IMGManager.getIMG(Images.gradient)
            .drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, 1, this.getHeightM() - 2);
         oSB.setColor(Color.WHITE);
         super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
         CFG.setRenderO(true);

         try {
            oSB.flush();
            ScissorStack.popScissors();
         } catch (IllegalStateException var7) {
         }
      } else {
         oSB.setColor(Color.WHITE);
         IMGManager.getIMG(Images.gameTopEdgeLineHorizontal)
            .draw2O(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLineHorizontal).getHeight() + iTranslateY,
               this.getWidthM(),
               this.getHeightM() + Core.PADDING,
               true,
               true
            );
         oSB.setColor(new Color(0.025F, 0.025F, 0.025F, 0.25F));
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               this.getWidthM(),
               this.getHeightM()
            );
         oSB.setColor(new Color(0.025F, 0.025F, 0.025F, 0.75F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthM() - 2,
               CFG.BUTTON_H / 4
            );
         IMGManager.getIMG(Images.sliderGradient)
            .drawO(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.sliderGradient).getHeight() + iTranslateY,
               CFG.BUTTON_H / 4,
               this.getHeightM() - 2
            );
         oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE));
         IMGManager.getIMG(Images.pix255)
            .drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, 1, this.getHeightM() - 2);
         oSB.setColor(Color.WHITE);
         super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void onHovered() {
      CFG.menus.setOrderOfMenu_InGame_FlagAction();
   }

   @Override
   public void actionEL(int iID) {
      switch (iID) {
         case 0:
      }
   }

   @Override
   public void setVisibleM(boolean visible) {
      super.setVisibleM(visible);
      lTime = System.currentTimeMillis();
   }

   @Override
   public boolean getVisibleM() {
      return CFG.isAndroid() && !CFG.LANDSCAPE ? false : super.getVisibleM();
   }
}
