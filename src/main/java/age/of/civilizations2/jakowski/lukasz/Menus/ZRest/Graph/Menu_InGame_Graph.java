package age.of.civilizations2.jakowski.lukasz.Menus.ZRest.Graph;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph;
import age.of.civilizations2.jakowski.lukasz.Graphs.GraphData;
import age.of.civilizations2.jakowski.lukasz.Menus.Budget.Menu_InGame_FA_RightRank;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Graph extends Menu {
   public Menu_InGame_Graph() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tMenuWidth = CFG.GAMEWIDTH / 2;
      int tMenuHeight = CFG.GAMEWIDTH / 4;

      try {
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

         while (tempNeighboors.size() > 0) {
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

         if (Menu_InGame_FA_RightRank.iViewMode == 0) {
            while (tempNeighboors.size() > 0) {
               int tBest = 0;

               for (int i = 1; i < tempNeighboors.size(); i++) {
                  if (CFG.core.getCiv(tempNeighboors.get(tBest)).getNumOfProvs() < CFG.core.getCiv(tempNeighboors.get(i)).getNumOfProvs()) {
                     tBest = i;
                  }
               }

               tempCivs.add(tempNeighboors.get(tBest));
               tempNeighboors.remove(tBest);
            }
         } else if (Menu_InGame_FA_RightRank.iViewMode == 1) {
            List<Integer> tempPop = new ArrayList<>();

            for (int i = 0; i < tempNeighboors.size(); i++) {
               tempPop.add((int)Math.max(1L, CFG.core.getCiv(tempNeighboors.get(i)).countPop()));
            }

            while (tempNeighboors.size() > 0) {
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
            while (tempNeighboors.size() > 0) {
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
            while (tempNeighboors.size() > 0) {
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

         menuElements.add(
            new Graph(CFG.lang.get("Turn"), Menu_InGame_FA_RightRank.getViewName(), CFG.PADD, CFG.PADD * 2, 150, 225, true, tempCivs, Math.min(nLoad, 1)) {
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

                     if (tempPoints.size() > 0) {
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

                     if (tempPoints.size() > 0) {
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

                     if (tempPoints.size() > 0) {
                        this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints, nStartTurnID));
                        this.lData.get(i).setDrawData(true);
                        this.updateMoveable();
                        this.buildGraph();
                     }
                  }
               }

               @Override
               public int getWidthE() {
                  return Menu_InGame_Graph.this.getW() - CFG.PADD * 2;
               }

               @Override
               public int getHeightE() {
                  return Menu_InGame_Graph.this.getH() - CFG.PADD * 4;
               }
            }
         );
      } catch (IndexOutOfBoundsException ex) {
         CFG.exceptionStack(ex);
      }

      this.initMenu(
         new TitleM(Menu_InGame_FA_RightRank.getViewName(), CFG.BUTTON_H / 2, true, true) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.gameTopEdge)
                  .draw2O(
                     oSB,
                     nPosX - Core.PADDING + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.gameTopEdge).getHeight() - Core.PADDING,
                     nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth() + Core.PADDING * 2,
                     this.getHeightT() + Core.PADDING
                  );
               IMGManager.getIMG(Images.gameTopEdge)
                  .draw2O(
                     oSB,
                     nPosX + Core.PADDING + nWidth - IMGManager.getIMG(Images.gameTopEdge).getWidth() + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.gameTopEdge).getHeight() - Core.PADDING,
                     IMGManager.getIMG(Images.gameTopEdge).getWidth(),
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(new Color(0.22745098F, 0.4509804F, 0.4509804F, 0.165F));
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
               oSB.setColor(new Color(0.22745098F, 0.4509804F, 0.4509804F, 0.375F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     nPosX + 2 + iTranslateX,
                     nPosY - this.getHeightT() * 2 / 3 - IMGManager.getIMG(Images.gradient).getHeight(),
                     nWidth - 4,
                     this.getHeightT() * 2 / 3,
                     false,
                     true
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(oSB, nPosX + 2 + iTranslateX, nPosY - CFG.PADD - IMGManager.getIMG(Images.gradient).getHeight(), nWidth - 4, CFG.PADD, false, true);
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(), (nWidth - 4) / 2, 1);
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + 2 + (nWidth - 4) - (nWidth - 4) / 2 + iTranslateX,
                     nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (nWidth - 4) / 2,
                     1,
                     true,
                     false
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.425F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     nPosY + 1 - this.getHeightT() / 2 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (int)((nWidth - CFG.PADD * 6 - this.getTextWidth() * 0.8F) / 2.0F),
                     1,
                     true,
                     false
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + nWidth / 2 + CFG.PADD + (int)(this.getTextWidth() * 0.8F / 2.0F) + iTranslateX,
                     nPosY + 1 - this.getHeightT() / 2 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     (int)((nWidth - CFG.PADD * 6 - this.getTextWidth() * 0.8F) / 2.0F),
                     1
                  );
               oSB.setColor(Color.WHITE);
               CFG.fontMain.get(0).getData().setScale(0.8F);
               CFG.drawTextDefault(
                  oSB,
                  this.getText(),
                  nPosX + (int)(nWidth - this.getTextWidth() * 0.8F) / 2 + iTranslateX,
                  2 + nPosY - this.getHeightT() + (int)(this.getHeightT() - this.getTextHeight() * 0.8F) / 2,
                  Color.WHITE
               );
               CFG.fontMain.get(0).getData().setScale(1.0F);
            }
         },
         CFG.GAMEWIDTH / 2 - tMenuWidth / 2,
         IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 4,
         tMenuWidth,
         tMenuHeight,
         menuElements,
         false,
         true
      );
      this.updateLang();
      this.getMenuElem(0).setCheckboxSt(true);
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      oSB.setColor(Color.WHITE);
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            this.getPosX() - Core.PADDING + iTranslateX,
            -IMGManager.getIMG(Images.gameBox).getHeight() + this.getMenuPosY() + iTranslateY,
            this.getW() - IMGManager.getIMG(Images.gameBox).getWidth() + Core.PADDING * 2,
            this.getH() + Core.PADDING,
            false,
            true
         );
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            this.getPosX() + Core.PADDING + this.getW() - IMGManager.getIMG(Images.gameBox).getWidth() + iTranslateX,
            -IMGManager.getIMG(Images.gameBox).getHeight() + this.getMenuPosY() + iTranslateY,
            IMGManager.getIMG(Images.gameBox).getWidth(),
            this.getH() + Core.PADDING,
            true,
            true
         );
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public final void actionEL(int iID) {
      switch (iID) {
         case 0:
      }
   }

   public final int getW() {
      return this.getWidthM();
   }

   public final int getH() {
      return this.getHeightM();
   }

   @Override
   public boolean setWidth(int iWidth) {
      boolean out = super.setWidth(iWidth);
      this.getMenuElem(0).setCheckboxSt(true);
      return out;
   }
}
