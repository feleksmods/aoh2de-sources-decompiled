package age.of.civilizations2.jakowski.lukasz.Menus.ZRest.Graph;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph;
import age.of.civilizations2.jakowski.lukasz.Graphs.GraphData;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_Vertical;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_Vertical_Data;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_Vertical_Data_Type;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_GraphManager {
   public static int iActiveGraphID = 0;

   public static final void setActiveGraphID(int nID) {
      if (iActiveGraphID != nID) {
         iActiveGraphID = nID;
      }

      if (iActiveGraphID == 0) {
         List<Graph_Vertical_Data> tempData = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
               tempData.add(new Graph_Vertical_Data(i));
            }
         }

         updateGraph(
            new Graph_Vertical(
               Graph_Vertical_Data_Type.NUM_OF_PROVINCES_BY_CONTINENT,
               CFG.lang.get("Civilizations"),
               CFG.lang.get("Provinces"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempData
            )
         );
      } else if (iActiveGraphID == 1) {
         List<Graph_Vertical_Data> tempL = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
               tempL.add(new Graph_Vertical_Data(i));
            }
         }

         updateGraph(
            new Graph_Vertical(
               Graph_Vertical_Data_Type.POPULATION_OF_CIVILIZATIONS,
               CFG.lang.get("Civilizations"),
               CFG.lang.get("Population"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempL
            )
         );
      } else if (iActiveGraphID == 10) {
         List<Graph_Vertical_Data> tempL = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
               tempL.add(new Graph_Vertical_Data(i));
            }
         }

         updateGraph(
            new Graph_Vertical(
               Graph_Vertical_Data_Type.CONQUERED_PROVINCES,
               CFG.lang.get("Civilizations"),
               CFG.lang.get("ConqueredProvinces"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempL
            )
         );
      } else if (iActiveGraphID == 11) {
         List<Graph_Vertical_Data> tempL = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
               tempL.add(new Graph_Vertical_Data(i));
            }
         }

         updateGraph(
            new Graph_Vertical(
               Graph_Vertical_Data_Type.CONSTRUCTED_BUILDINGS,
               CFG.lang.get("Civilizations"),
               CFG.lang.get("ConstructedBuildings"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempL
            )
         );
      } else if (iActiveGraphID == 13) {
         List<Graph_Vertical_Data> tempL = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
               tempL.add(new Graph_Vertical_Data(i));
            }
         }

         updateGraph(
            new Graph_Vertical(
               Graph_Vertical_Data_Type.ECONOMY_OF_CIVILIZATIONS,
               CFG.lang.get("Civilizations"),
               CFG.lang.get("Economy"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempL
            )
         );
      } else if (iActiveGraphID == 2) {
         List<Graph_Vertical_Data> tempL = new ArrayList<>();

         for (int i = 0; i < CFG.core.getCivsSize(); i++) {
            if (CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
               tempL.add(new Graph_Vertical_Data(i));
            }
         }

         updateGraph(
            new Graph_Vertical(
               Graph_Vertical_Data_Type.POPULATION_OF_CIVILIZATION_BY_NATIONALITIES,
               CFG.lang.get("EthnicGroups"),
               CFG.lang.get("EthnicGroups"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempL
            )
         );
      } else if (iActiveGraphID == 3) {
         List<Graph_Vertical_Data> tempL = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.FOG_OF_WAR < 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
               tempL.add(new Graph_Vertical_Data(i));
            }
         }

         updateGraph(
            new Graph_Vertical(
               Graph_Vertical_Data_Type.TECHNOLOGY_LEVELS,
               CFG.lang.get("Technology"),
               CFG.lang.get("Technology"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempL
            )
         );
      } else if (iActiveGraphID == 100) {
         List<Integer> tempCivs = new ArrayList<>();
         tempCivs.add(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         updateGraph(
            new Graph(
               CFG.lang.get("Turn"),
               CFG.lang.get("Income"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempCivs,
               1
            ) {
               @Override
               public void loadData(int i) {
                  try {
                     if (Menu_InGame_GraphManager.iActiveGraphID == 100) {
                        int nStartTurnID = -1;
                        int j = 0;

                        for (int jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_Income.size(); j < jSize; j++) {
                           if (CFG.timelapseManager.timelapseStatsGD.lPlayers_Income.get(j).size() > CFG.PLAYER_TURN_ID) {
                              nStartTurnID = j;
                              break;
                           }
                        }

                        List<Integer> tempPoints = new ArrayList<>();
                        if (nStartTurnID >= 0) {
                           int jx = nStartTurnID;

                           for (int jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_Income.size(); jx < jSize; jx++) {
                              tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lPlayers_Income.get(jx).get(CFG.PLAYER_TURN_ID));
                           }
                        }

                        if (tempPoints.size() > 0) {
                           this.lData.set(i, new GraphData(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), tempPoints, nStartTurnID));
                           this.lData.get(i).setDrawData(true);
                           this.updateMoveable();
                           this.buildGraph();
                        }
                     }
                  } catch (IndexOutOfBoundsException ex) {
                     if (CFG.LOGs) {
                        CFG.exceptionStack(ex);
                     }
                  }
               }
            }
         );
      } else if (iActiveGraphID == 111) {
         List<Integer> tempCivs = new ArrayList<>();
         tempCivs.add(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         updateGraph(
            new Graph(
               CFG.lang.get("Turn"),
               CFG.lang.get("Balance"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempCivs,
               1
            ) {
               @Override
               public void loadData(int i) {
                  try {
                     if (Menu_InGame_GraphManager.iActiveGraphID == 111) {
                        int nStartTurnID = -1;
                        int j = 0;

                        for (int jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_Balance.size(); j < jSize; j++) {
                           if (CFG.timelapseManager.timelapseStatsGD.lPlayers_Balance.get(j).size() > CFG.PLAYER_TURN_ID) {
                              nStartTurnID = j;
                              break;
                           }
                        }

                        List<Integer> tempPoints = new ArrayList<>();
                        if (nStartTurnID >= 0) {
                           int jx = nStartTurnID;

                           for (int jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_Balance.size(); jx < jSize; jx++) {
                              tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lPlayers_Balance.get(jx).get(CFG.PLAYER_TURN_ID));
                           }
                        }

                        if (tempPoints.size() > 0) {
                           this.lData.set(i, new GraphData(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), tempPoints, nStartTurnID));
                           this.lData.get(i).setDrawData(true);
                           this.updateMoveable();
                           this.buildGraph();
                        }
                     }
                  } catch (IndexOutOfBoundsException ex) {
                     if (CFG.LOGs) {
                        CFG.exceptionStack(ex);
                     }
                  }
               }
            }
         );
      } else if (iActiveGraphID == 102) {
         List<Integer> tempCivs = new ArrayList<>();
         tempCivs.add(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         updateGraph(
            new Graph(
               CFG.lang.get("Turn"),
               CFG.lang.get("MilitaryUpkeep"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempCivs,
               1
            ) {
               @Override
               public void loadData(int i) {
                  try {
                     if (Menu_InGame_GraphManager.iActiveGraphID == 102) {
                        int nStartTurnID = -1;
                        int j = 0;

                        for (int jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_MilitarySpendings.size(); j < jSize; j++) {
                           if (CFG.timelapseManager.timelapseStatsGD.lPlayers_MilitarySpendings.get(j).size() > CFG.PLAYER_TURN_ID) {
                              nStartTurnID = j;
                              break;
                           }
                        }

                        List<Integer> tempPoints = new ArrayList<>();
                        if (nStartTurnID >= 0) {
                           int jx = nStartTurnID;

                           for (int jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_MilitarySpendings.size(); jx < jSize; jx++) {
                              tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lPlayers_MilitarySpendings.get(jx).get(CFG.PLAYER_TURN_ID));
                           }
                        }

                        if (tempPoints.size() > 0) {
                           this.lData.set(i, new GraphData(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), tempPoints, nStartTurnID));
                           this.lData.get(i).setDrawData(true);
                           this.updateMoveable();
                           this.buildGraph();
                        }
                     }
                  } catch (IndexOutOfBoundsException var6) {
                  }
               }
            }
         );
      } else if (iActiveGraphID == 106) {
         List<Integer> tempCivs = new ArrayList<>();
         tempCivs.add(0);
         tempCivs.add(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         updateGraph(
            new Graph(
               CFG.lang.get("Turn"),
               CFG.lang.get("WorldsPopulation"),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosXE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getPosY(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getWidthE(),
               CFG.menus.getInGame_FlagActionGraph().getMenuElem(0).getHeightE(),
               true,
               tempCivs,
               2
            ) {
               @Override
               public void loadData(int i) {
                  try {
                     if (Menu_InGame_GraphManager.iActiveGraphID == 106) {
                        if (i == 0) {
                           List<Integer> tempPoints = new ArrayList<>();
                           int j = 0;

                           for (int jSize = CFG.timelapseManager.timelapseStatsPopulation.lPopulation.size(); j < jSize; j++) {
                              int tempTurnPop = 0;

                              for (int k = 0; k < CFG.timelapseManager.timelapseStatsPopulation.lPopulation.get(j).size(); k++) {
                                 tempTurnPop += CFG.timelapseManager.timelapseStatsPopulation.lPopulation.get(j).get(k);
                              }

                              tempPoints.add(tempTurnPop);
                           }

                           if (tempPoints.size() > 0) {
                              this.lData.set(i, new GraphData(0, tempPoints, 0));
                              this.lData.get(i).setDrawData(true);
                              this.updateMoveable();
                              this.buildGraph();
                           }
                        } else {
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
                        }
                     }
                  } catch (IndexOutOfBoundsException var7) {
                  }
               }
            }
         );
      }
   }

   private static final void updateGraph(MenuElemUI tElem) {
      CFG.menus.getInGame_FlagActionGraph().setMenuElem(0, tElem);
      CFG.menus.getInGame_FlagActionGraph().updateMenuElements_IsInView();
   }
}
