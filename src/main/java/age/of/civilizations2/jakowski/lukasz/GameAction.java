package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AIPlaystyle;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Plunder;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Distance;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Terrain;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.Menus.Alliance.Menu_InGame_Alliance;
import age.of.civilizations2.jakowski.lukasz.Menus.Info.Menu_InGame_ProvInfo;
import age.of.civilizations2.jakowski.lukasz.Menus.Info.Menu_InGame_ProvInfoSmall;
import age.of.civilizations2.jakowski.lukasz.Menus.Messages.Menu_InGame_Messages;
import age.of.civilizations2.jakowski.lukasz.Menus.Stats.Menu_InGame_CensusOfProvince;
import age.of.civilizations2.jakowski.lukasz.Menus.Turn.Menu_NextPlayerTurn;
import age.of.civilizations2.jakowski.lukasz.Menus.Wars.Details.Menu_InGame_WarDetails;
import age.of.civilizations2.jakowski.lukasz.Menus.ZRest.Menu_InGame_2;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.HRE.Message_HRE_ElectionsInNextTurn;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.HRE.Message_HRE_Elections_NewEmperor;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.Message_Revolt;
import age.of.civilizations2.jakowski.lukasz.MoveUnitsB.MoveUnits;
import age.of.civilizations2.jakowski.lukasz.MoveUnitsB.MoveUnits_TurnData;
import age.of.civilizations2.jakowski.lukasz.Save.Province_Save_GD;
import age.of.civilizations2.jakowski.lukasz.Save.SaveGameManager;
import age.of.civilizations2.jakowski.lukasz.TurnThreads.Turn_ThreadActions;
import age.of.civilizations2.jakowski.lukasz.TurnThreads.Turn_ThreadNewTurn;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;
import java.util.List;

public class GameAction {
   private NewTurn newTurnT;
   private Actions actions;
   public int eRTO_START = 0;
   public int eRTO_START2 = 0;
   public int eRTO_START3 = 0;
   public static boolean ELF = true;
   public int diceAggressors;
   public int diceDefenders;
   public int diceAggressorsCivID;
   public int diceDefendersCivID;
   public boolean SHOW_REPORT = false;
   public boolean SAVE_REPORT = false;
   public List<Report_Data> battleReports = new ArrayList<>();
   public Report_Data battleReportSave = new Report_Data();
   public GameAction.TurnStates activeTurnAction = GameAction.TurnStates.INPUT_ORDERS;
   private MoveUnits_TurnData currentMoveUnits = null;
   private int iPlayerAttack_ShowArmyInProvinceID = -1;
   public static boolean SKIP_ALL_COMBAT_MOVEMENT_ONCE = false;
   public boolean updatePosOfMap_NewTurn = false;
   public static boolean gameEnded = false;
   public Turn_ThreadNewTurn turnThreadNewTurn;
   public Turn_ThreadActions turnThreadActions;

   private final void updatePlayerData() {
      Player player = CFG.core.getPlayer(CFG.PLAYER_TURN_ID);
      player.iBefore_PosX = CFG.map.getMpC().getPX();
      player.iBefore_PosY = CFG.map.getMpC().getPY();
      player.fBefore_Scale = CFG.map.getMpS().getCurrSc();
      player.iACTIVE_VIEW_MODE = CFG.mapModesManager.getActiveMapModeID();
      player.visible_CivInfo = CFG.menus.getVisible_InGame_CivInfo() ? CFG.getActiveCivInfoId() : -1;
      player.visible_Outliner = CFG.menus.getVisible_Menu_InGame_Outliner();
      player.visible_CensusOfProvince = CFG.menus.getVisibleInGame_CensusOfProvince() ? Menu_InGame_CensusOfProvince.PROVINCE_ID : -1;
      player.visible_Wars = CFG.menus.getVisibleInGame_Wars();
      player.visible_WarStats = CFG.menus.getVisibleInGame_WarDetails() ? Menu_InGame_WarDetails.WAR_ID : -1;
      player.visible_Alliances = CFG.menus.getVisibleInGame_MilitaryAlliances();
      player.visible_Alliance = CFG.menus.getVisible_InGame_Alliance() ? Menu_InGame_Alliance.ALLIANCE_ID : -1;
      player.visible_Rank = CFG.menus.getVisibleInGame_Rank();
      player.visible_ConqueredProvinces = CFG.menus.getVisibleInGame_ConquredProvinces();
      player.visible_VictoryConditions = CFG.menus.getVisibleInGame_VictoryConditions();
      player.visible_BuildingsConstructed = CFG.menus.getVisibleInGame_BuildingsConstructed();
      player.visible_Stats = CFG.menus.getVisibleInGame_Stats();
      player.visible_RecruitedArmy = CFG.menus.getVisibleInGame_RecruitedArmy();
      player.visible_Tribute = CFG.menus.getVisibleInGame_Tribute();
      player.visible_Technology = CFG.menus.getVisibleInGame_Technology();
      player.visible_Army = CFG.menus.getVisibleInGame_Army();
      player.visible_WorldPop = CFG.menus.getVisibleInGame_WorldPopulation();
      player.visible_MapModes = CFG.menus.getVisible_InGame_MapModes();
      player.visible_History = CFG.menus.getVisibleInGame_History();
      player.visible_BuildingsMore = CFG.menus.getInGame_ProvincemMore_Visible();
      player.visible_HRE = CFG.menus.getVisibleInGameHRE();
      player.visible_Budget = CFG.menus.getVisible_InGame_Budget();
      this.hideExtraViews();
   }

   public final void hideExtraViews() {
      try {
         CFG.menus.setVisible_InGame_CivInfo(false);
         CFG.menus.setVisible_InGame_FlagAction(false);
         CFG.menus.setVisibleInGame_WarDetails(false);
         CFG.menus.setVisibleInGame_Wars(false);
         CFG.menus.setVisibleInGame_CensusOfProvince(false);
         CFG.menus.setVisibleInGame_Rank(false);
         CFG.menus.setVisibleInGame_MilitaryAlliances(false);
         CFG.menus.setVisible_InGame_Alliance(false);
         CFG.menus.setVisible_Menu_InGame_Outliner(false);
         CFG.menus.setVisibleInGame_WorldPopulation(false);
         CFG.menus.setVisible_InGame_MapModes(false);
         CFG.menus.setVisibleInGame_Playlist(false);
         CFG.menus.setVisibleInGame_WarPreparations(false);
         CFG.menus.setVisibleInGame_ConquredProvinces(false);
         CFG.menus.setVisibleInGame_VictoryConditions(false);
         CFG.menus.setVisibleInGame_BuildingsConstructed(false);
         CFG.menus.setVisibleInGame_Stats(false);
         CFG.menus.setVisibleInGame_RecruitedArmy(false);
         CFG.menus.setVisibleInGame_Tribute(false);
         CFG.menus.setVisibleInGame_Technology(false);
         CFG.menus.setVisibleInGame_Wonders(false);
         CFG.menus.setVisibleInGame_SendMessage(false);
         CFG.menus.setVisibleInGame_Plunder(false);
         CFG.menus.setVisibleInGame_MessageView(false);
         CFG.menus.setVisible_Menu_InGame_War(false);
         CFG.menus.setVisible_Menu_InGame_CapitalMoved(false);
         CFG.menus.setVisible_Menu_InGame_VassalReleased(false);
         CFG.menus.setVisible_Menu_InGame_CityHaveBeenFounded(false);
         CFG.menus.setVisible_Menu_InGame_AllianceInfo(false);
         CFG.menus.setVisible_InGame_Budget(false);
         CFG.menus.setVisible_Menu_InGame_CurrentWars(false);
         CFG.menus.setVisible_InGame_HRE(false);
         CFG.menus.setVisible_InGame_HRE_VoteFor(false);
         CFG.menus.setVisible_Menu_InGame_Graph(false);
         CFG.menus.setVisibleInGame_History(false);
      } catch (Exception var2) {
      }
   }

   private final void inputOrders() {
      this.updatePlayerData();

      try {
         if (CFG.PLAYER_TURN_ID == CFG.core.getPlayersSize() - 1) {
            this.endOfInputOrders();
         } else {
            CFG.PLAYER_TURN_ID++;
            if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumOfProvs() == 0 && this.showDefeatView(CFG.PLAYER_TURN_ID)) {
               this.inputOrders();
            } else {
               this.updatePosOfMap_NewTurn = true;
               this.loadActivePlayerData();
               if (CFG.FOG_OF_WAR == 2) {
                  CFG.map.getMpB().disposeMinimapOfCivilizations();
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         this.endOfInputOrders();
      }
   }

   public final String getSpawnRebels_CivRebelsTag(int nCivID) {
      return CFG.core.getCiv(nCivID).getCivTag().lastIndexOf(95) > 0
         ? CFG.core.getCiv(nCivID).getCivTag().substring(0, CFG.core.getCiv(nCivID).getCivTag().lastIndexOf(95) + 2)
         : CFG.core.getCiv(nCivID).getCivTag();
   }

   public final int getSpawnRebels_CivRebelsTag_GetID(int nCivID) {
      if (CFG.core.getCiv(nCivID).getCivTag().lastIndexOf(95) > 0) {
         try {
            return Integer.parseInt(
               CFG.core
                  .getCiv(nCivID)
                  .getCivTag()
                  .substring(CFG.core.getCiv(nCivID).getCivTag().lastIndexOf(95) + 2, CFG.core.getCiv(nCivID).getCivTag().length())
            );
         } catch (Exception var3) {
         }
      }

      return 0;
   }

   public final void updateMetCivilization(int nProvinceID) {
      try {
         if (CFG.FOG_OF_WAR == 2) {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               if (CFG.core.getPlayer(i).getMetProv(nProvinceID)) {
                  CFG.core.getPlayer(i).setMetCiv(CFG.core.getProv(nProvinceID).getCivId(), true);
               }
            }
         }
      } catch (Exception var3) {
      }
   }

   protected final void updateInGame_ProvinceInfoSmallClassic() {
      try {
         CFG.ACTIVE_PROVINCE_INFO = CFG.chosenProvinceID >= 0 ? CFG.chosenProvinceID : CFG.core.getActiveProvID();
         if (CFG.ACTIVE_PROVINCE_INFO < 0) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = 0;
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            return;
         }

         if (CFG.FOG_OF_WAR == 2 && !CFG.getMetProv(CFG.ACTIVE_PROVINCE_INFO)) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.lang.get("Undiscovered"));
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-3);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
         } else if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getWastelandLvl() >= 0) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.lang.get("Wasteland"));
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-2);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
         } else if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getSeaProv()) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(2)
               .setTextE(
                  CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName().length() > 0
                     ? CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName()
                     : CFG.lang.get("Sea")
               );
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-1);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
         } else {
            if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName().length() > 0) {
               CFG.core.updateProvNameWidth(CFG.ACTIVE_PROVINCE_INFO);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(true);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setTextE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName());
            } else {
               CFG.core.updateProvNameWidth("Fokus");
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(true);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setTextE(CFG.lang.get("Fokus"));
            }

            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).getCivName());
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId());
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setTextE("" + CFG.core.getProvinceValue(CFG.ACTIVE_PROVINCE_INFO));
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getPop().getPops());
            CFG.menus.updateInGame_ProvinceInfoGraph(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(9)
               .setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getGrowthRate_Pop_WithFarm_WithTerrain() * 100.0F));
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(9)
               .setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getGrowthRate_Pop_WithFarm_WithTerrain() * 100.0F) + "%");
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getEco());
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDeveLvl() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(10).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDeveLvl() * 100.0F) / 100.0F);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getHappi() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(11).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getHappi() * 100.0F) + "%");
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(12)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isFestivalOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(12)
                  .setTextE("" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isFestivalOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO));
            }

            if (CFG.menus.getVisibleInGame_CensusOfProvince()) {
               CFG.menus.rebuildInGame_CensusOfProvince(CFG.ACTIVE_PROVINCE_INFO);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getProviStability() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(13).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getProviStability() * 100.0F) + "%");
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(true);
            Menu_InGame_ProvInfoSmall.updateBuildingsList(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getRevRisk() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(15).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getRevRisk() * 100.0F) + "%");
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(16)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isAssimilateOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(16)
                  .setTextE(
                     "" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isAssimilateOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO)
                  );
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(17)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(17)
                  .setTextE("" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO));
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(18)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_Devel(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(18)
                  .setTextE(
                     "" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_TurnsLeft_Devel(CFG.ACTIVE_PROVINCE_INFO)
                  );
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(19)
               .setVisibleE(
                  !CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsSupplied() && CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsNotSuppliedForXTurns() > 0
               );
            if (CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(19).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsNotSuppliedForXTurns());
            }

            if (!CFG.SPECTATOR_MODE && CFG.FOG_OF_WAR != 0 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getFog(CFG.ACTIVE_PROVINCE_INFO)) {
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            } else {
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDefensivePosition() > 0);
               if (CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()) {
                  CFG.menus.getInGameProvInfo().getMenuElem(20).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDefensivePosition());
               }
            }

            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.provincePlague != null);
            if (CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(21).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.provincePlague.iDeaths);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iNewColonyBonus > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(22).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iNewColonyBonus);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iSupportRebelsSize > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(23).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(23).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );

            try {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(8)
                  .setTextE(CFG.religionManager.getReligion(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).getReligionID()).getName());
               CFG.menus.getInGameProvInfo().getMenuElem(8).setCurr(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).getReligionID());
               CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(true);
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            if (!CFG.SPECTATOR_MODE && GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES && CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId() == 0) {
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      this.updateInGame_ProvinceInfo_PosXSmallClassic();
   }

   public final void updateIsSupplied() {
      try {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            Civilization civI = CFG.core.getCiv(i);
            if (civI.getNumOfProvs() > 0) {
               for (int j = 0; j < civI.getCivRegionsSize(); j++) {
                  Civilization_Region civRegionJ = civI.getCivRegion(j);
                  if (!civRegionJ.setIsSupplied(civRegionJ.getSeaAccess() || civRegionJ.getHaveNotOccupiedProvince())) {
                     try {
                        for (int k = 0; k < civRegionJ.getProvincesSize(); k++) {
                           Province provinceK = CFG.core.getProv(civRegionJ.getProvince(k));

                           for (int o = 0; o < provinceK.getNeighProvincesSize(); o++) {
                              Province provinceO = CFG.core.getProv(provinceK.getNeighProvinces(o));
                              if (provinceO.getWastelandLvl() < 0) {
                                 if (provinceO.getCivId() == 0) {
                                    civRegionJ.setIsSupplied(true);
                                    k = civRegionJ.getProvincesSize();
                                    break;
                                 }

                                 if (provinceO.getCivId() != i
                                    && (
                                       CFG.core.getCiv(provinceO.getCivId()).getCivRegion(provinceO.getCivRegionID()).getSeaAccess()
                                          || CFG.core.getCiv(provinceO.getCivId()).getCivRegion(provinceO.getCivRegionID()).getHaveNotOccupiedProvince()
                                    )
                                    && (
                                       CFG.core.getCiv(provinceO.getCivId()).getPuppetOfCiv() == i
                                          || CFG.core.getCiv(i).getPuppetOfCiv() == provinceO.getCivId()
                                          || CFG.core.getCiv(i).getAlliance() > 0
                                             && CFG.core.getCiv(i).getAlliance() == CFG.core.getCiv(provinceO.getCivId()).getAlliance()
                                          || CFG.core.getMilitaryAccess(i, provinceO.getCivId()) > 0
                                    )) {
                                    civRegionJ.setIsSupplied(true);
                                    k = civRegionJ.getProvincesSize();
                                    break;
                                 }
                              }
                           }
                        }
                     } catch (Exception ex) {
                        CFG.exceptionStack(ex);
                     }
                  }
               }
            }
         }
      } catch (Exception var10) {
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         Province province = CFG.core.getProv(i);
         if (!province.getSeaProv() && province.getWastelandLvl() < 0 && province.getCivId() > 0) {
            province.updateIsNotSuppliedForXTurns();
            province.updateDefensivePosition();
         }
      }
   }

   public final void buildFogOfWar(int nPlayerID) {
      try {
         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            CFG.core.getPlayer(nPlayerID).setFogOfWar(i, false);
         }

         this.buildFogOfWar_CivID(nPlayerID, CFG.core.getPlayer(nPlayerID).getCivId());
         if (CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() > 0) {
            for (int i = 0; i < CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance()).getCivilizationsSize(); i++) {
               if (CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance()).getCivilization(i)
                  != CFG.core.getPlayer(nPlayerID).getCivId()) {
                  this.buildFogOfWar_CivID(
                     nPlayerID, CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance()).getCivilization(i)
                  );
               }
            }
         }

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (i != CFG.core.getPlayer(nPlayerID).getCivId() && CFG.core.getCiv(i).getPuppetOfCiv() == CFG.core.getPlayer(nPlayerID).getCivId()) {
               this.buildFogOfWar_CivID(nPlayerID, i);
            }
         }

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (i != CFG.core.getPlayer(nPlayerID).getCivId() && CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getPuppetOfCiv() == i) {
               this.buildFogOfWar_CivID(nPlayerID, i);
            }
         }
      } catch (IndexOutOfBoundsException ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void IEU() {
      try {
         int ORM = 0;
         int EOPX = 0;
         int CORX = 0;

         for (int i = 0; i < Core.AMRCT.size(); i++) {
            ORM += Core.AMRCT.get(i).ILM;
            CORX += Core.AMRCT.get(i).ILM * CFG.gCARR(Core.AMRCT.get(i).OBC);
         }

         EOPX = ORM;
         float IPXCR = (float)CORX / ORM;
         ORM = (int)((float)CFG.core.getCiv(CFG.core.getProv(Core.AMRCT.get(0).OBC).getCivId()).getGold() / IPXCR);
         if (ORM < 0) {
            ORM = 0;
         } else if (ORM > EOPX) {
            ORM = EOPX;
         }

         if (Core.AMRCT.size() == 1) {
            int iGRR = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).isRAIP(Core.AMRCT.get(0).OBC);
            if (iGRR >= 0) {
               ORM += CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getRecruitArmy(iGRR).getArmy();
               if (ORM > this.gMARY(Core.AMRCT.get(0).OBC)) {
                  ORM = this.gMARY(Core.AMRCT.get(0).OBC);
               }

               CFG.menus.getInGame_ProvRecruitSlider().setMax(ORM);
               CFG.menus
                  .getInGame_ProvRecruitSlider()
                  .setCurr(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getRecruitArmy(iGRR).getArmy());
               return;
            }
         }

         CFG.menus.getInGame_ProvRecruitSlider().setMax(ORM);
         CFG.menus.getInGame_ProvRecruitSlider().setCurr((int)(ORM * GameValues.gvArmyRecruit.RECRUIT_ARMY_DEFAULT_SLIDER_PERC_OF_MAX));
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         CFG.menus.getInGame_ProvRecruitSlider().setMax(0);
         CFG.menus.getInGame_ProvRecruitSlider().setCurr(0);
      }
   }

   public final boolean moveCapital(int nCivID, int toProvinceID) {
      if (nCivID < 1 || toProvinceID < 0) {
         return false;
      }

      if (!this.moveCapital_CanMove(nCivID)) {
         return false;
      }

      if ((
            CFG.core.getCiv(nCivID).getCapitalProvID() < 0
               || CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID
               || !CFG.core.getCiv(nCivID).isAtWarC()
               || !CFG.core.getCivsAtWar(CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId(), nCivID)
         )
         && CFG.core.getProv(toProvinceID).getTrueOwnerOfProv() == nCivID
         && CFG.core.getProv(toProvinceID).getCivId() == nCivID
         && CFG.core.getCiv(nCivID).getCapitalProvID() != toProvinceID
         && CFG.core.getCiv(nCivID).getGold() >= this.moveCapital_Cost(nCivID)) {
         CFG.core.getCiv(nCivID).setGold(CFG.core.getCiv(nCivID).getGold() - this.moveCapital_Cost(nCivID));
         CFG.core.getCiv(nCivID).setCapitalMoved_LastTurnID(GameCalendar.TURNID);
         int tempOld = CFG.core.getCiv(nCivID).getCapitalProvID();
         CFG.core.getCiv(nCivID).setCapitalProvID(toProvinceID);
         CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setIsCapital(false);
         if (tempOld >= 0) {
            CFG.core.getProv(tempOld).setIsCapital(false);
            CFG.core.getProv(tempOld).updateDrawArmyInProv();
            CFG.core
               .getProv(tempOld)
               .setHappi(
                  CFG.core.getProv(tempOld).getHappi()
                     - CFG.core.getProv(tempOld).getHappi() * GameValues.gvMoveCapital.MOVE_CAPITAL_HAPPINESS_CHANGE_OLD
                     - GameValues.gvMoveCapital.MOVE_CAPITAL_HAPPINESS_CHANGE_OLD
               );

            try {
               CFG.core.getProv(tempOld).getCit(0).setCityLevel(CFG.getEditorCityLevel(1));
            } catch (Exception var6) {
            }
         }

         CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setIsCapital(true);
         CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).updateDrawArmyInProv();
         CFG.core
            .getProv(CFG.core.getCiv(nCivID).getCapitalProvID())
            .setHappi(CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getHappi() + GameValues.gvMoveCapital.MOVE_CAPITAL_HAPPINESS_CHANGE_NEW);

         try {
            CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCit(0).setCityLevel(CFG.getEditorCityLevel(0));
         } catch (Exception var5) {
         }

         CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setDrawCitiesInProv(true);
         return true;
      } else {
         return false;
      }
   }

   public final boolean moveCapital_CanMove(int nCivID) {
      return CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
            && (
               CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID
                  || CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).isOccupied()
                     && CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId())
            )
         ? CFG.core.getCiv(nCivID).getCapitalMoved_LastTurnID() <= GameCalendar.TURNID - GameValues.gvMoveCapital.MOVE_CAPITAL_LOCK_MOVING_FOR_X_TURNS
         : true;
   }

   public final int moveCapital_Cost(int nCivID) {
      return CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
            && (
               CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID
                  || CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).isOccupied()
                     && CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId())
            )
         ? (int)(
            GameValues.gvMoveCapital.MOVE_CAPITAL_COST_GOLD_BASE_VALUE
               + (int)(
                  CFG.core.getGameScenars().getScenario_StartingPopulation() * GameValues.gvMoveCapital.MOVE_CAPITAL_COST_GOLD_STARTING_POPULATION_PERC
                     + CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getPop().getPops()
                        * GameValues.gvMoveCapital.MOVE_CAPITAL_COST_GOLD_PROVINCE_POPULATION_PERC
                     + (
                           CFG.gameUpdate.getProvIncomeTaxation(CFG.core.getCiv(nCivID).getCapitalProvID())
                              + CFG.gameUpdate.getProvIncomeProduction(CFG.core.getCiv(nCivID).getCapitalProvID())
                        )
                        * (
                           GameValues.gvMoveCapital.MOVE_CAPITAL_INCOME_MULTIPLIER_BASE
                              + GameValues.gvMoveCapital.MOVE_CAPITAL_INCOME_MULTIPLIER_TECH_FACTOR * CFG.core.getCiv(nCivID).getTechLevel()
                        )
               )
         )
         : GameValues.gvMoveCapital.MOVE_CAPITAL_COST_WHEN_NO_CAPITAL;
   }

   public final boolean abandonProvince(int nProvinceID, int nCivID) {
      if (CFG.core.getProv(nProvinceID).getCivId() == nCivID
         && CFG.core.getCiv(nCivID).getCapitalProvID() != nProvinceID
         && !CFG.core.getProv(nProvinceID).isOccupied()
         && CFG.core.getCiv(nCivID).getNumOfProvs() > 1) {
         for (int i = 0; i < CFG.core.getCiv(nCivID).moveUnitsSize(); i++) {
            if (CFG.core.getCiv(nCivID).getMoveUnits(i).getFromProviID() == nProvinceID) {
               CFG.core.getCiv(nCivID).removeMove(i--);
            }
         }

         for (int i = 0; i < CFG.core.getCiv(nCivID).getMoveUnitsPlunderSize(); i++) {
            if (CFG.core.getCiv(nCivID).getMoveUnitsPlunder(i).getFromProvinceID() == nProvinceID) {
               CFG.core.getCiv(nCivID).removePlunder(i--);
            }
         }

         for (int i = 0; i < CFG.core.getCiv(nCivID).getMigrateSize(); i++) {
            if (CFG.core.getCiv(nCivID).getMigrateMU(i).getFromProviID() == nProvinceID) {
               CFG.core.getCiv(nCivID).removeMigrate(i--);
            }
         }

         for (int i = 0; i < CFG.core.getCiv(nCivID).getRecruitArmySize(); i++) {
            if (CFG.core.getCiv(nCivID).getRecruitArmy(i).getProvinceID() == nProvinceID) {
               CFG.core.getCiv(nCivID).removeRecruitArmy(i--);
            }
         }

         for (int i = CFG.core.getProv(nProvinceID).getPop().getNatsSize() - 1; i >= 0; i--) {
            CFG.core
               .getProv(nProvinceID)
               .getPop()
               .setPopulationOfCivID(
                  CFG.core.getProv(nProvinceID).getPop().getCivID(i),
                  (int)(
                     CFG.core.getProv(nProvinceID).getPop().getPopulationOfCivID(CFG.core.getProv(nProvinceID).getPop().getCivID(i))
                        * (0.05F + CFG.oR.nextInt(20) / 100.0F)
                  )
               );
         }

         CFG.core.getProv(nProvinceID).setEco((int)(CFG.core.getProv(nProvinceID).getEco() * (0.025F + CFG.oR.nextInt(15) / 100.0F)));
         CFG.core.getProv(nProvinceID).setDevLvl((int)(CFG.core.getProv(nProvinceID).getDeveLvl() * (0.045F + CFG.oR.nextInt(20) / 100.0F)));
         CFG.core.getProv(nProvinceID).setTrueOwnerOfProv(0);
         CFG.core.getProv(nProvinceID).setCivId(0, false);

         try {
            CFG.core
               .getProv(nProvinceID)
               .resetArmiesAll(
                  CFG.oR.nextInt(CFG.core.getGameScenars().getScenario_NeutralArmy() / 2) + CFG.core.getGameScenars().getScenario_NeutralArmy() / 2
               );
            CFG.core.getProv(nProvinceID).updateDrawArmyInProv();
         } catch (Exception var4) {
         }

         return true;
      } else {
         return false;
      }
   }

   public final void accessLost_UpdateArmies(int inCivID, int nCivID) {
      try {
         List<Integer> tempProvincesToMove = new ArrayList<>();

         for (int i = 0; i < CFG.core.getCiv(nCivID).getArmyInAnotherProvinceSize(); i++) {
            if (CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getCivId() == inCivID) {
               tempProvincesToMove.add(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i));
            }
         }

         for (int i = CFG.core.getCiv(nCivID).moveUnitsSize() - 1; i >= 0; i--) {
            if (CFG.core.getProv(CFG.core.getCiv(nCivID).getMoveUnits(i).getFromProviID()).getCivId() == inCivID) {
               tempProvincesToMove.add(CFG.core.getCiv(nCivID).getMoveUnits(i).getFromProviID());
               this.moveArmyAction(
                  CFG.core.getCiv(nCivID).getMoveUnits(i).getFromProviID(), CFG.core.getCiv(nCivID).getMoveUnits(i).getToProvID(), 0, nCivID, false, false
               );
            }
         }

         for (int i = 0; i < tempProvincesToMove.size(); i++) {
            this.accessLost_MoveArmyToClosetsProvince(nCivID, tempProvincesToMove.get(i));
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void accessLost_MoveArmyToClosetsProvince(int nCivID, int nProvinceID) {
      this.accessLost_MoveArmyToClosetsProvince(nCivID, nProvinceID, CFG.core.getProv(nProvinceID).getArmyCivID1(nCivID));
   }

   public final void accessLost_MoveArmyToClosetsProvince(int nCivID, int nProvinceID, int nArmy) {
      try {
         if (nArmy > 0) {
            if (CFG.core.getCiv(nCivID).getNumOfProvs() > 0) {
               try {
                  int toProvinceID = CFG.core.getCiv(nCivID).getProvID(0);
                  float fMinDistance = Distance.getDistanceFromAToB_PercOfMax(nProvinceID, toProvinceID);
                  float tempDistance = 0.0F;

                  for (int i = 1; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                     tempDistance = Distance.getDistanceFromAToB_PercOfMax(nProvinceID, CFG.core.getCiv(nCivID).getProvID(i));
                     if (fMinDistance > tempDistance) {
                        toProvinceID = CFG.core.getCiv(nCivID).getProvID(i);
                        fMinDistance = tempDistance;
                     }
                  }

                  CFG.core.getProv(nProvinceID).updateArmy4(nCivID, 0);
                  CFG.core.getProv(toProvinceID).updateArmy4(nCivID, CFG.core.getProv(toProvinceID).getArmyCivID1(nCivID) + nArmy);
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
                  CFG.core.getCiv(nCivID).setNumberOfUnits(CFG.core.getCiv(nCivID).getNumberOfUnits() - nArmy);
                  CFG.core.getProv(nProvinceID).updateArmy4(nCivID, 0);
               }
            } else {
               CFG.core.getCiv(nCivID).setNumberOfUnits(CFG.core.getCiv(nCivID).getNumberOfUnits() - nArmy);
               CFG.core.getProv(nProvinceID).updateArmy4(nCivID, 0);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError exr) {
         CFG.exceptionStack(exr);
      }
   }

   public int armyRetreat(int fromProvinceID, int civID, int armyLost) {
      try {
         if (armyLost < GameValues.gvMove.MIN_ARMY_TO_RETREAT) {
            return 0;
         }

         List<Integer> possibleProvinces = new ArrayList<>();

         for (int i = 0; i < CFG.core.getProv(fromProvinceID).getNeighProvincesSize(); i++) {
            if (CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getCivId() == civID) {
               possibleProvinces.add(CFG.core.getProv(fromProvinceID).getNeighProvinces(i));
            }
         }

         if (possibleProvinces.isEmpty()) {
            for (int i = 0; i < CFG.core.getProv(fromProvinceID).getNeighProvincesSize(); i++) {
               if (CFG.core.isAlly(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getCivId(), civID)
                  || CFG.core.getMilitaryAccess(civID, CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getCivId()) > 0) {
                  possibleProvinces.add(CFG.core.getProv(fromProvinceID).getNeighProvinces(i));
               }
            }
         }

         if (!possibleProvinces.isEmpty()) {
            int retreatToProvID = possibleProvinces.get(CFG.oR.nextInt(possibleProvinces.size()));
            armyLost = (int)Math.floor(armyLost * CFG.ARMY_RETREAT);
            if (armyLost > 0) {
               CFG.core.getProv(retreatToProvID).updateArmy4(civID, CFG.core.getProv(retreatToProvID).getArmyCivID1(civID) + armyLost);
               CFG.core.getCiv(civID).setNumberOfUnits(CFG.core.getCiv(civID).getNumberOfUnits() + armyLost);
            }

            return armyLost;
         }

         return 0;
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError exr) {
         CFG.exceptionStack(exr);
      }

      return 0;
   }

   public int armyRetreat_Defended(int fromProvinceID, int civID, int armyLost) {
      if (armyLost < GameValues.gvMove.MIN_ARMY_TO_RETREAT) {
         return 0;
      }

      armyLost = (int)Math.floor(armyLost * CFG.ARMY_RETREAT);
      if (armyLost > 0) {
         CFG.core.getProv(fromProvinceID).updateArmy4(civID, CFG.core.getProv(fromProvinceID).getArmyCivID1(civID) + armyLost);
         CFG.core.getCiv(civID).setNumberOfUnits(CFG.core.getCiv(civID).getNumberOfUnits() + armyLost);
      }

      return armyLost;
   }

   public final GameAction.TurnStates getActiveTurnStateID() {
      return this.activeTurnAction;
   }

   public final void setActiveTurnState(GameAction.TurnStates nState) {
      this.activeTurnAction = nState;
   }

   public final MoveUnits_TurnData getCurrentMoveunits() {
      return this.currentMoveUnits;
   }

   public final void resetCurrentMoveUnits() {
      this.currentMoveUnits = null;
   }

   public final void buildFogOfWar_CivID(int nPlayerID, int nCivID) {
      try {
         Civilization civ = CFG.core.getCiv(nCivID);

         for (int i = 0; i < civ.getNumOfProvs(); i++) {
            CFG.core.getPlayer(nPlayerID).setFogOfWar(civ.getProvID(i), true);

            for (int j = 0; j < CFG.core.getProv(civ.getProvID(i)).getNeighSeaProvincesSize(); j++) {
               CFG.core.getPlayer(nPlayerID).setFogOfWar(CFG.core.getProv(civ.getProvID(i)).getNeighSeaProvinces(j), true);
            }

            this.buildFogOfWar_WatchTower(nPlayerID, civ.getProvID(i));
         }

         for (int i = 0; i < civ.getArmyInAnotherProvinceSize(); i++) {
            CFG.core.getPlayer(nPlayerID).setFogOfWar(civ.getArmyInAnotherProviP(i), true);
            if (CFG.core.getProv(civ.getArmyInAnotherProviP(i)).getSeaProv()) {
               for (int j = 0; j < CFG.core.getProv(civ.getArmyInAnotherProviP(i)).getNeighProvincesSize(); j++) {
                  if (CFG.core.getProv(CFG.core.getProv(civ.getArmyInAnotherProviP(i)).getNeighProvinces(j)).getSeaProv()) {
                     CFG.core.getPlayer(nPlayerID).setFogOfWar(CFG.core.getProv(civ.getArmyInAnotherProviP(i)).getNeighProvinces(j), true);
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void buildFogOfWar_WatchTower(int nPlayerID, int nProvinceID) {
      try {
         Province province = CFG.core.getProv(nProvinceID);
         if (province.getLvlOfWatchTower() > 0) {
            if (province.getLvlOfWatchTower() == 1) {
               for (int j = 0; j < province.getNeighProvincesSize(); j++) {
                  if (CFG.core.getProv(province.getNeighProvinces(j)).getLvlOfFort() < 1) {
                     CFG.core.getPlayer(nPlayerID).setFogOfWar(province.getNeighProvinces(j), true);
                  }
               }
            } else {
               for (int j = 0; j < province.getNeighProvincesSize(); j++) {
                  if (CFG.core.getProv(province.getNeighProvinces(j)).getLvlOfFort() < 1) {
                     CFG.core.getPlayer(nPlayerID).setFogOfWar(province.getNeighProvinces(j), true);

                     for (int k = 0; k < CFG.core.getProv(province.getNeighProvinces(j)).getNeighProvincesSize(); k++) {
                        if (CFG.core.getProv(CFG.core.getProv(province.getNeighProvinces(j)).getNeighProvinces(k)).getLvlOfFort() < 1) {
                           CFG.core.getPlayer(nPlayerID).setFogOfWar(CFG.core.getProv(province.getNeighProvinces(j)).getNeighProvinces(k), true);
                        }
                     }
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final boolean hasArmyInProvince(int nProvinceID, int nCivID) {
      for (int i = 0; i < CFG.core.getProv(nProvinceID).getCivsSize(); i++) {
         if (CFG.core.getProv(nProvinceID).getCivId(i) == nCivID) {
            if (CFG.core.getProv(nProvinceID).getArmyID(i) > 0) {
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public final void updateCivsMovementPoints() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         this.updateCivsMovementPoints(i);
      }
   }

   public final void updateCivsMovementPoints(int nCivID) {
      int movePointsPerTurn = this.getCivMovementPoints(nCivID);
      CFG.core
         .getCiv(nCivID)
         .setMovementPoints(Math.min((int)(CFG.MOVEMENT_POINTS_MAX_MODIFIER * movePointsPerTurn), CFG.core.getCiv(nCivID).getMovemPoints() + movePointsPerTurn));
   }

   public final int getCivMaxMovementPoints(int nCivID) {
      int movePointsPerTurn = this.getCivMovementPoints(nCivID);
      return (int)(CFG.MOVEMENT_POINTS_MAX_MODIFIER * movePointsPerTurn);
   }

   public final int getCivMovementPoints(int nCivID) {
      return this.getMovementPoints_BaseValue(nCivID)
         + this.getMovementPoints_FromCivSize(nCivID)
         + this.getMovementPoints_FromTechnology(nCivID)
         + this.getMovementPoints_TechnologyPoints(nCivID);
   }

   public final int getMovementPoints_TechnologyPoints(int nCivID) {
      return (int)Math.ceil(
         (this.getMovementPoints_BaseValue(nCivID) + this.getMovementPoints_FromCivSize(nCivID) + this.getMovementPoints_FromTechnology(nCivID))
            * (GameValues.gvTechnology.PER_POINT_MOVEMENT * CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_MOVEMENT)
      );
   }

   public final int getMovementPoints_BaseValue(int nCivID) {
      return CFG.MOVEMENT_POINTS_EXTRA
         + GameValues.gvMovementPoints.MOVEMENT_POINTS_BASE_VALUE
         + (int)(
            CFG.gameAges.getAge_StartingMovementPoints(GameCalendar.CURRENT_AGEID)
               * this.modifierMovePoints_CivID(nCivID)
               * (1.0F + CFG.core.getCiv(nCivID).getModifier_MovementPoints())
         );
   }

   public final int getMovementPoints_FromCivSize(int nCivID) {
      return (int)(
         CFG.core.getCiv(nCivID).getNumOfProvs()
            * CFG.gameAges.getAge_MovementPointsModifier(GameCalendar.CURRENT_AGEID)
            * Math.min(
               CFG.core.getCiv(nCivID).getTechLevel() * GameValues.gvMovementPoints.MOVEMENT_POINTS_CIV_SIZE_TECHNOLOGY_LEVEL_MODIFIER,
               GameValues.gvMovementPoints.MOVEMENT_POINTS_CIV_SIZE_TECHNOLOGY_LEVEL_MODIFIER_LIMIT
            )
            * this.modifierMovePoints_CivID(nCivID)
            * (1.0F + CFG.core.getCiv(nCivID).getModifier_MovementPoints())
      );
   }

   public final int getMovementPoints_FromTechnology(int nCivID) {
      return (int)(
         CFG.gameAges.getAge_StartingMovementPoints(GameCalendar.CURRENT_AGEID)
            * CFG.core.getCiv(nCivID).getTechLevel()
            * GameValues.gvMovementPoints.MOVEMENT_POINTS_TECHNOLOGY_LEVEL_MODIFIER
            * (1.0F + CFG.core.getCiv(nCivID).getModifier_MovementPoints())
      );
   }

   public final void updateCivsDiploPoints_StartTheGame() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         this.updateCivsDiploPoints(i);
         CFG.core
            .getCiv(i)
            .setDiploPoints(
               (int)Math.max(
                  CFG.core.getCiv(i).getDiploPoints() * GameValues.gvDiplomacyPoints.DIPLOMACY_POINTS_START_GAME_MODIFIER,
                  GameValues.gvDiplomacyPoints.DIPLOMACY_POINTS_START_GAME_MAX
               )
            );
      }
   }

   public final void updateCivsDiploPoints() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         this.updateCivsDiploPoints(i);
      }
   }

   public final void updateCivsDiploPoints(int nCivID) {
      CFG.core.getCiv(nCivID).setDiploPoints(CFG.core.getCiv(nCivID).getDiploPoints() + this.getUpdateCivsDiploPoints(nCivID));
   }

   public final int getUpdateCivsDiploPoints_INFO_ONLY(int nCivID) {
      return Math.max(
            this.getDiplomacyPoints_BaseValue(nCivID)
               + this.getDiplomacyPoints_FromEnemies(nCivID)
               + this.getDiplomacyPoints_FromRank(nCivID)
               + this.getDiplomacyPoints_FromTechnology(nCivID)
               - GameManager.getCostOfCurrentDiplomaticActionsUpdate(nCivID),
            0
         )
         - CFG.core.getCiv(nCivID).civGD.civDiploGD.getImproveRelationsSize() * GameValues.gvRelationImprove.COST_OFFER_IMPROVE_RELATIONS_DIPLOMACY_POINTS
         - CFG.core.getCiv(nCivID).defensivePact.size() * GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_DEFENSIVE_PACT
         - CFG.core.getCiv(nCivID).nonAggressionPact.size() * GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_NONAGGRESSION
         - CFG.core.getCiv(nCivID).guarantee.size() * GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_GUARANTEE
         - CFG.core.getCiv(nCivID).militaryAccess.size() * GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_MILITARY_ACCESS;
   }

   public final int getUpdateCivsDiploPoints(int nCivID) {
      return Math.max(
         this.getDiplomacyPoints_BaseValue(nCivID)
            + this.getDiplomacyPoints_FromEnemies(nCivID)
            + this.getDiplomacyPoints_FromRank(nCivID)
            + this.getDiplomacyPoints_FromTechnology(nCivID)
            - GameManager.getCostOfCurrentDiplomaticActionsUpdate(nCivID),
         0
      );
   }

   public final int getDiplomacyPoints_BaseValue(int nCivID) {
      return CFG.DIPLOMACY_POINTS_EXTRA
         + GameValues.gvDiplomacyPoints.DIPLOMACY_POINTS_BASE_VALUE
         + (int)(
            CFG.gameAges.getAge_StartingDiplomacyPoints(GameCalendar.CURRENT_AGEID)
               * this.modifierMovePoints_CivID(nCivID)
               * GameValues.gvDiplomacyPoints.DIPLOMACY_POINTS_BASE_MODIFIER
         );
   }

   public final int getDiplomacyPoints_FromTechnology(int nCivID) {
      return (int)(
         CFG.gameAges.getAge_StartingDiplomacyPoints(GameCalendar.CURRENT_AGEID)
            * CFG.core.getCiv(nCivID).getTechLevel()
            * GameValues.gvDiplomacyPoints.DIPLOMACY_POINTS_FROM_TECHNOLOGY_MODIFIER
      );
   }

   public final int getDiplomacyPoints_FromRank(int nCivID) {
      return (int)(
         CFG.gameAges.getAge_StartingDiplomacyPoints(GameCalendar.CURRENT_AGEID)
            * (1.0F - (float)CFG.core.getCiv(nCivID).getRankPos() / CFG.core.getCivsSize())
            * GameValues.gvDiplomacyPoints.DIPLOMACY_POINTS_FROM_RANK_MODIFIER
      );
   }

   public final int getDiplomacyPoints_FromEnemies(int nCivID) {
      return (int)(
         GameValues.gvDiplomacyPoints.DIPLOMACY_POINTS_FROM_ENEMIES_BASE_VALUE
            + Math.min(CFG.oAI.MIN_NUM_OF_RIVALS, CFG.core.getCiv(nCivID).getHatedCivsSize()) * GameValues.gvDiplomacyPoints.DIPLOMACY_POINTS_PER_ENEMY
      );
   }

   public float modifierMovePoints_CivID(int nCivID) {
      if (CFG.core.getCiv(nCivID).getIsPlayer()) {
         switch (CFG.DIFFICULTY) {
            case 0:
               return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_PLAYER_BEGINNER;
            case 1:
               return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_PLAYER_NORMAL;
            case 2:
               return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_PLAYER_HARD;
            case 3:
               return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_PLAYER_EXTREME;
            case 4:
               return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_PLAYER_LEGENDARY;
         }
      }

      switch (CFG.DIFFICULTY) {
         case 0:
            return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_NON_PLAYER_BEGINNER;
         case 1:
            return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_NON_PLAYER_NORMAL;
         case 2:
            return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_NON_PLAYER_HARD;
         case 3:
            return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_NON_PLAYER_EXTREME;
         case 4:
            return GameValues.gvDifficulty.MOVEMENT_POINTS_MODIFIER_NON_PLAYER_LEGENDARY;
         default:
            return 1.0F;
      }
   }

   public float modifierAcceptableTaxation_CivID(int nCivID) {
      if (CFG.core.getCiv(nCivID).getIsPlayer()) {
         return 0.0F;
      }

      switch (CFG.DIFFICULTY) {
         case 0:
            return GameValues.gvDifficulty.ACCEPTABLE_TAXATION_NON_PLAYER_BEGINNER;
         case 1:
            return GameValues.gvDifficulty.ACCEPTABLE_TAXATION_NON_PLAYER_NORMAL;
         case 2:
            return GameValues.gvDifficulty.ACCEPTABLE_TAXATION_NON_PLAYER_HARD;
         case 3:
            return GameValues.gvDifficulty.ACCEPTABLE_TAXATION_NON_PLAYER_EXTREME;
         case 4:
            return GameValues.gvDifficulty.ACCEPTABLE_TAXATION_NON_PLAYER_LEGENDARY;
         default:
            return 1.0F;
      }
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   public final void turnMoves() {
      try {
         if (this.currentMoveUnits != null && this.currentMoveUnits.getMoveUnitsSize() > 0) {
            this.turnMoves_MoveCurrentArmy();
            return;
         }

         if (CFG.menus.getInGame_Report_Visible()) {
            CFG.menus.setInGame_Report_Visible(false);
         }

         for (int e = this.eRTO_START2; e < CFG.core.getRTO().getRTOSize(); this.eRTO_START2++) {
            int civRTO = CFG.core.getRTO().getRTO(e);
            this.turnMoves_UpdatePlayersFogOfWar(civRTO);
            Civilization civE = CFG.core.getCiv(civRTO);

            for (int i = 0; i < civE.moveUnitsSize(); i++) {
               MoveUnits moveUnitsI = civE.getMoveUnits(i);
               if (moveUnitsI.getNumberOfUnits() > CFG.MIN_ARMY_REQUIRED_TO_ATTACK
                  && CFG.core.getProv(moveUnitsI.getToProvID()).getCivId() > 0
                  && !CFG.core.getProv(moveUnitsI.getFromProviID()).isOccupied()
                  && CFG.core.getProv(moveUnitsI.getToProvID()).isOccupied()
                  && CFG.core.getCivsAtWar(civRTO, CFG.core.getProv(moveUnitsI.getToProvID()).getCivId())) {
                  if (moveUnitsI.getNumberOfUnits() > CFG.core.getProv(moveUnitsI.getFromProviID()).getArmyCivID1(civRTO)) {
                     moveUnitsI.setNumberOfUnits(CFG.core.getProv(moveUnitsI.getFromProviID()).getArmyCivID1(civRTO));
                  }

                  if (moveUnitsI.getNumberOfUnits() <= 0) {
                     civE.removeMove(i--);
                  } else {
                     this.currentMoveUnits = new MoveUnits_TurnData(civRTO);
                     this.currentMoveUnits.addMoveUnits(moveUnitsI, civRTO);
                     civE.removeMove(i--);
                     if (!CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()) {
                        for (int k = i + 1; k < civE.moveUnitsSize(); k++) {
                           if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == civE.getMoveUnits(k).getToProvID()) {
                              if (civE.getMoveUnits(k).getNumberOfUnits() > CFG.core.getProv(civE.getMoveUnits(k).getFromProviID()).getArmyCivID1(civRTO)) {
                                 civE.getMoveUnits(k).setNumberOfUnits(CFG.core.getProv(civE.getMoveUnits(k).getFromProviID()).getArmyCivID1(civRTO));
                              }

                              if (civE.getMoveUnits(k).getNumberOfUnits() > 0) {
                                 this.currentMoveUnits.addMoveUnits(civE.getMoveUnits(k), civRTO);
                                 civE.removeMove(k--);
                              }
                           }
                        }
                     }

                     int attackingArmy = 0;

                     for (int o = 0; o < this.currentMoveUnits.getMoveUnitsSize(); o++) {
                        attackingArmy += this.currentMoveUnits.getMoveUnits(o).getNumberOfUnits();
                     }

                     if (attackingArmy < CFG.MIN_ARMY_REQUIRED_TO_ATTACK
                        && CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId() > 0
                        && CFG.core.getCivsAtWar(civRTO, CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId())) {
                        this.currentMoveUnits = null;
                     } else {
                        for (int o = 0; o < this.currentMoveUnits.getMoveUnitsSize(); o++) {
                           this.currentMoveUnits.getMoveUnits(o).getMoveUnits_Line().updateMoveTime();
                        }

                        this.rollDices();
                        if (!CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getIsPlayer()
                           && !CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()).getIsPlayer()) {
                           this.SAVE_REPORT = false;
                        } else if ((
                              !CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
                                 || !CFG.core.getSeaProvinceAttack(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           )
                           && (
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
                                 || !this.turnMoves_IsACombatMove(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           )) {
                           this.SAVE_REPORT = false;
                        } else {
                           this.SAVE_REPORT = true;
                        }

                        if ((
                              CFG.SHOW_ALL_MOVES
                                 || CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getIsPlayer()
                                 || CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()).getIsPlayer()
                           )
                           && CFG.settingsGD.SHOW_COMBAT_MOVEMENT
                           && !SKIP_ALL_COMBAT_MOVEMENT_ONCE) {
                           if (!CFG.SHOW_ONLY_COMBAT_MOVES) {
                              CFG.map.getMpC().centerToProvID(this.currentMoveUnits.getMoveUnits(0).getToProvID());
                              if (CFG.mapModesManager.getActiveMapModeID() >= 0) {
                                 CFG.mapModesManager.disableAllViews();
                              }

                              return;
                           }

                           if ((
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
                                       && CFG.core.getSeaProvinceAttack(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                    || !CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
                                       && this.turnMoves_IsACombatMove(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())
                              )
                              && (!RTS.isEnabled() || !RTS.PAUSE && RTS.showReport() || RTS.PAUSE)) {
                              this.SHOW_REPORT = CFG.settingsGD.SHOW_BATTLE_REPORT;
                              this.iPlayerAttack_ShowArmyInProvinceID = this.currentMoveUnits.getMoveUnits(0).getToProvID();
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).setFogOfWar(this.currentMoveUnits.getMoveUnits(0).getToProvID(), true);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateDrawArmyInProv();
                              this.diceDefendersCivID = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId();
                              this.diceAggressorsCivID = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getFromProviID()).getCivId();
                              CFG.menus.setVisible_InGame_Dices(!CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv());
                              CFG.map.getMpC().centerToProvID(this.currentMoveUnits.getMoveUnits(0).getToProvID());
                              if (CFG.mapModesManager.getActiveMapModeID() >= 0) {
                                 CFG.mapModesManager.disableAllViews();
                              }

                              return;
                           }

                           this.turnMoves_MoveCurrentArmy();
                        } else {
                           this.turnMoves_MoveCurrentArmy();
                        }
                     }
                  }
               }
            }

            e++;
         }

         for (int e = this.eRTO_START; e < CFG.core.getRTO().getRTOSize(); this.eRTO_START++) {
            int civRTO = CFG.core.getRTO().getRTO(e);
            this.turnMoves_UpdatePlayersFogOfWar(civRTO);

            for (int i = 0; i < CFG.core.getCiv(civRTO).moveUnitsSize(); i++) {
               MoveUnits moveUnitsI = CFG.core.getCiv(civRTO).getMoveUnits(i);
               if (CFG.core.getProv(moveUnitsI.getToProvID()).getCivId() == 0
                  || CFG.core.getCivsAtWar(civRTO, CFG.core.getProv(moveUnitsI.getToProvID()).getCivId())
                  || CFG.core.getMilitaryAccess(civRTO, CFG.core.getProv(moveUnitsI.getToProvID()).getCivId()) > 0
                  || CFG.core.getProv(moveUnitsI.getToProvID()).getCivId() == civRTO
                  || CFG.core.getCiv(CFG.core.getProv(moveUnitsI.getToProvID()).getCivId()).getPuppetOfCiv() == civRTO
                  || CFG.core.getCiv(civRTO).getPuppetOfCiv() == CFG.core.getProv(moveUnitsI.getToProvID()).getCivId()
                  || CFG.core.getCiv(civRTO).getAlliance() > 0
                     && CFG.core.getCiv(civRTO).getAlliance() == CFG.core.getCiv(CFG.core.getProv(moveUnitsI.getToProvID()).getCivId()).getAlliance()) {
                  if (moveUnitsI.getNumberOfUnits() > CFG.core.getProv(moveUnitsI.getFromProviID()).getArmyCivID1(civRTO)) {
                     moveUnitsI.setNumberOfUnits(CFG.core.getProv(moveUnitsI.getFromProviID()).getArmyCivID1(civRTO));
                  }

                  if (moveUnitsI.getNumberOfUnits() <= 0) {
                     CFG.core.getCiv(civRTO).removeMove(i--);
                  } else {
                     this.currentMoveUnits = new MoveUnits_TurnData(civRTO);
                     this.currentMoveUnits.addMoveUnits(moveUnitsI, civRTO);
                     CFG.core.getCiv(civRTO).removeMove(i--);
                     if (!CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()) {
                        for (int k = i + 1; k < CFG.core.getCiv(civRTO).moveUnitsSize(); k++) {
                           if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getCiv(civRTO).getMoveUnits(k).getToProvID()) {
                              if (CFG.core.getCiv(civRTO).getMoveUnits(k).getNumberOfUnits()
                                 > CFG.core.getProv(CFG.core.getCiv(civRTO).getMoveUnits(k).getFromProviID()).getArmyCivID1(civRTO)) {
                                 CFG.core
                                    .getCiv(civRTO)
                                    .getMoveUnits(k)
                                    .setNumberOfUnits(CFG.core.getProv(CFG.core.getCiv(civRTO).getMoveUnits(k).getFromProviID()).getArmyCivID1(civRTO));
                              }

                              if (CFG.core.getCiv(civRTO).getMoveUnits(k).getNumberOfUnits() > 0) {
                                 this.currentMoveUnits.addMoveUnits(CFG.core.getCiv(civRTO).getMoveUnits(k), civRTO);
                                 CFG.core.getCiv(civRTO).removeMove(k--);
                              }
                           }
                        }
                     }

                     int attackingArmy = 0;

                     for (int o = 0; o < this.currentMoveUnits.getMoveUnitsSize(); o++) {
                        attackingArmy += this.currentMoveUnits.getMoveUnits(o).getNumberOfUnits();
                     }

                     if (attackingArmy < CFG.MIN_ARMY_REQUIRED_TO_ATTACK
                        && CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId() > 0
                        && CFG.core.getCivsAtWar(civRTO, CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId())) {
                        this.currentMoveUnits = null;
                     } else {
                        for (int o = 0; o < this.currentMoveUnits.getMoveUnitsSize(); o++) {
                           this.currentMoveUnits.getMoveUnits(o).getMoveUnits_Line().updateMoveTime();
                        }

                        this.rollDices();
                        if (!this.currentMoveUnits.isPlayerMoving()
                           && !CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()).getIsPlayer()) {
                           this.SAVE_REPORT = false;
                        } else if ((
                              !CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
                                 || !CFG.core.getSeaProvinceAttack(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           )
                           && (
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
                                 || !this.turnMoves_IsACombatMove(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           )) {
                           this.SAVE_REPORT = false;
                        } else {
                           this.SAVE_REPORT = true;
                        }

                        if ((
                              CFG.SHOW_ALL_MOVES
                                 || this.currentMoveUnits.isPlayerMoving()
                                 || CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()).getIsPlayer()
                           )
                           && CFG.settingsGD.SHOW_COMBAT_MOVEMENT
                           && !SKIP_ALL_COMBAT_MOVEMENT_ONCE) {
                           if (!CFG.SHOW_ONLY_COMBAT_MOVES) {
                              CFG.map.getMpC().centerToProvID(this.currentMoveUnits.getMoveUnits(0).getToProvID());
                              if (CFG.mapModesManager.getActiveMapModeID() >= 0) {
                                 CFG.mapModesManager.disableAllViews();
                              }

                              return;
                           }

                           if ((
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
                                       && CFG.core.getSeaProvinceAttack(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                    || !CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
                                       && this.turnMoves_IsACombatMove(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())
                              )
                              && (!RTS.isEnabled() || !RTS.PAUSE && RTS.showReport() || RTS.PAUSE)) {
                              this.SHOW_REPORT = CFG.settingsGD.SHOW_BATTLE_REPORT;
                              this.iPlayerAttack_ShowArmyInProvinceID = this.currentMoveUnits.getMoveUnits(0).getToProvID();
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).setFogOfWar(this.currentMoveUnits.getMoveUnits(0).getToProvID(), true);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateDrawArmyInProv();
                              this.diceDefendersCivID = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId();
                              this.diceAggressorsCivID = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getFromProviID()).getCivId();
                              CFG.menus.setVisible_InGame_Dices(!CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv());
                              CFG.map.getMpC().centerToProvID(this.currentMoveUnits.getMoveUnits(0).getToProvID());
                              if (CFG.mapModesManager.getActiveMapModeID() >= 0) {
                                 CFG.mapModesManager.disableAllViews();
                              }

                              return;
                           }

                           this.turnMoves_MoveCurrentArmy();
                        } else {
                           this.turnMoves_MoveCurrentArmy();
                        }
                     }
                  }
               } else {
                  CFG.core.getCiv(civRTO).removeMove(i--);
               }
            }

            for (int i = 0; i < CFG.core.getCiv(civRTO).getMoveUnitsPlunderSize(); i++) {
               if (CFG.core.getCiv(civRTO).getMoveUnitsPlunder(i).getNumOfUnits()
                  > CFG.core.getProv(CFG.core.getCiv(civRTO).getMoveUnitsPlunder(i).getFromProvinceID()).getArmyCivID1(civRTO)) {
                  CFG.core
                     .getCiv(civRTO)
                     .getMoveUnitsPlunder(i)
                     .setNumOfUnits(CFG.core.getProv(CFG.core.getCiv(civRTO).getMoveUnitsPlunder(i).getFromProvinceID()).getArmyCivID1(civRTO));
               }

               if (CFG.core.getCiv(civRTO).getMoveUnitsPlunder(i).getNumOfUnits() > 0) {
                  Plunder.plunder(
                     civRTO, CFG.core.getCiv(civRTO).getMoveUnitsPlunder(i).getFromProvinceID(), CFG.core.getCiv(civRTO).getMoveUnitsPlunder(i).getNumOfUnits()
                  );
               }

               CFG.core.getCiv(civRTO).removePlunder(i--);
            }

            for (int i = 0; i < CFG.core.getCiv(civRTO).getMigrateSize(); i++) {
               this.migrateFromTo(civRTO, CFG.core.getCiv(civRTO).getMigrateMU(i).getFromProviID(), CFG.core.getCiv(civRTO).getMigrateMU(i).getToProvID());
               CFG.core.getCiv(civRTO).removeMigrate(i--);
            }

            e++;
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      } catch (StackOverflowError exrz) {
         CFG.exceptionStack(exrz);
      }

      CFG.PROVINCE_BORDER_ANIMATION_TIME.clear();
      this.currentMoveUnits = null;
      this.diceDefenders = 1;
      this.diceAggressors = 1;
      GameCalendar.TURNID++;
      CFG.gameAction.updateInGame_Date();

      try {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            CFG.core.getCiv(i).clearMoveUnits();
            CFG.core.getCiv(i).clearMoveUnits_Plunder();
         }
      } catch (Exception var8) {
      }

      this.startNewTurn();
   }

   public final void updateDisbandSlider() {
      CFG.menus
         .getInGame_ProvinceDisband_Slider()
         .setMax(CFG.core.getProv(CFG.core.getActiveProvID()).getArmyCivID1(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
      CFG.menus
         .getInGame_ProvinceDisband_Slider()
         .setCurr(CFG.core.getProv(CFG.core.getActiveProvID()).getArmyCivID1(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) / 2);
   }

   public final void updateHRE_Elections() {
      try {
         CFG.hreMgr.getHRE().setNextElectionsIn(CFG.hreMgr.getHRE().getNextElectionsIn() - 1);
         if (CFG.hreMgr.getHRE().getNextElectionsIn() > 0 && this.isEmperorInTheGame()) {
            if (CFG.hreMgr.getHRE().getNextElectionsIn() == 1) {
               for (int i = 0; i < CFG.hreMgr.getHRE().getElectorsSize(); i++) {
                  if (CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i))).getIsPlayer()) {
                     CFG.core
                        .getCiv(CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i)))
                        .getCivDiploGD()
                        .messageBox
                        .addMessage(new Message_HRE_ElectionsInNextTurn(CFG.hreMgr.getHRE().getEmperor()));
                  }
               }

               this.updateHRE_VotesFor();
            } else if (GameCalendar.TURNID % 6 == 0) {
               this.updateHRE_VotesFor();
            }
         } else {
            List<Integer> lNumOfVotes = new ArrayList<>();

            for (int i = 0; i < CFG.hreMgr.getHRE().getPrincesSize(); i++) {
               lNumOfVotes.add(0);
            }

            for (int i = 0; i < CFG.hreMgr.getHRE().getElectorsSize(); i++) {
               for (int j = 0; j < CFG.hreMgr.getHRE().getPrincesSize(); j++) {
                  if (CFG.hreMgr.getHRE().getPrince(j) == CFG.hreMgr.getHRE().lVotesFor.get(i)) {
                     lNumOfVotes.set(j, lNumOfVotes.get(j) + 1);
                     break;
                  }
               }
            }

            int maxVotes = 0;

            for (int i = 0; i < lNumOfVotes.size(); i++) {
               if (lNumOfVotes.get(i) > maxVotes) {
                  maxVotes = lNumOfVotes.get(i);
               }
            }

            List<Integer> nCivsWithMaxVotes = new ArrayList<>();

            for (int i = 0; i < lNumOfVotes.size(); i++) {
               if (lNumOfVotes.get(i) == maxVotes) {
                  nCivsWithMaxVotes.add(i);
               }
            }

            if (nCivsWithMaxVotes.size() > 0) {
               int newEmperorID = 0;
               int oldEmperorID = CFG.hreMgr.getHRE().getEmperor();
               boolean wasElector = false;
               if (nCivsWithMaxVotes.size() == 1) {
                  wasElector = CFG.hreMgr.getHRE().getIsElector(CFG.hreMgr.getHRE().getPrince(nCivsWithMaxVotes.get(0)));
                  CFG.hreMgr.getHRE().setEmperor(CFG.hreMgr.getHRE().getPrince(nCivsWithMaxVotes.get(0)));
               } else {
                  boolean emperorVoted = false;

                  for (int i = 0; i < nCivsWithMaxVotes.size(); i++) {
                     if (CFG.hreMgr.getHRE().getEmperor() == CFG.hreMgr.getHRE().getPrince(nCivsWithMaxVotes.get(i))) {
                        emperorVoted = true;
                        break;
                     }
                  }

                  if (!emperorVoted) {
                     int tBest = 0;

                     for (int i = tBest + 1; i < nCivsWithMaxVotes.size(); i++) {
                        if (CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(nCivsWithMaxVotes.get(tBest))).countPop()
                           < CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(nCivsWithMaxVotes.get(i))).countPop()) {
                           tBest = i;
                        }
                     }

                     wasElector = CFG.hreMgr.getHRE().getIsElector(CFG.hreMgr.getHRE().getPrince(nCivsWithMaxVotes.get(tBest)));
                     CFG.hreMgr.getHRE().setEmperor(CFG.hreMgr.getHRE().getPrince(nCivsWithMaxVotes.get(tBest)));
                  }
               }

               if (CFG.hreMgr.getHRE().getEmperor() != oldEmperorID && wasElector) {
                  CFG.hreMgr.getHRE().addElector(oldEmperorID);
               }
            }

            for (int i = 0; i < CFG.hreMgr.getHRE().getPrincesSize(); i++) {
               if (CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(i)).getIsPlayer()) {
                  CFG.core
                     .getCiv(CFG.hreMgr.getHRE().getPrince(i))
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(new Message_HRE_Elections_NewEmperor(CFG.hreMgr.getHRE().getEmperor()));
               }
            }

            CFG.hreMgr.getHRE().randomNextElections();
            this.updateHRE_VotesFor();
         }
      } catch (IndexOutOfBoundsException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public final void updateHRE_VotesFor() {
      boolean rebuildVotes = false;
      if (CFG.hreMgr.getHRE().lVotesFor == null || CFG.hreMgr.getHRE().lVotesFor.size() != CFG.hreMgr.getHRE().getElectorsSize()) {
         rebuildVotes = true;
      }

      for (int i = CFG.hreMgr.getHRE().getElectorsSize() - 1; i >= 0; i--) {
         if (CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i))).getNumOfProvs() == 0) {
            CFG.hreMgr.getHRE().removeElector(CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i)));
            CFG.hreMgr.getHRE().addStrongestPrinceAsElector();
            rebuildVotes = true;
         }
      }

      if (rebuildVotes) {
         CFG.hreMgr.getHRE().buildVotesFor();
      }

      int nMaxProvinces = 1;
      int nMaxScore = 1;

      for (int j = 0; j < CFG.hreMgr.getHRE().getPrincesSize(); j++) {
         if (nMaxProvinces < CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).getNumOfProvs()) {
            nMaxProvinces = CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).getNumOfProvs();
         }

         if (nMaxScore < CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).getRankScore()) {
            nMaxScore = CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).getRankScore();
         }
      }

      try {
         for (int i = 0; i < CFG.hreMgr.getHRE().getElectorsSize(); i++) {
            if (!CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i))).getIsPlayer()) {
               List<Float> tempScores = new ArrayList<>();

               for (int j = 0; j < CFG.hreMgr.getHRE().getPrincesSize(); j++) {
                  float nScore = 0.0F;
                  if (CFG.hreMgr.getHRE().getPrince(j) == CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i))) {
                     nScore += GameValues.gvHre.VOTE_SCORE_ELECTOR_ON_YOURSELF;
                  } else {
                     nScore += GameValues.gvHre.VOTE_SCORE_RELATIONS
                        * CFG.core.getCivRelationOfCivB(CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i)), CFG.hreMgr.getHRE().getPrince(j))
                        / 100.0F;
                  }

                  nScore += CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).HRE_VOTE_FOR_PROVINCES
                     * CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).getNumOfProvs()
                     / nMaxProvinces
                     * (
                        GameValues.gvHre.VOTE_SCORE_PROVINCES_BASE
                           + GameValues.gvHre.VOTE_SCORE_PROVINCES_RELATION
                              * CFG.core
                                 .getCivRelationOfCivB(CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i)), CFG.hreMgr.getHRE().getPrince(j))
                              / 100.0F
                     );
                  nScore += CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).HRE_VOTE_FOR_RANK
                     * CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).getRankScore()
                     / nMaxScore
                     * (
                        GameValues.gvHre.VOTE_SCORE_RANK_BASE
                           + GameValues.gvHre.VOTE_SCORE_RANK_RELATION
                              * CFG.core
                                 .getCivRelationOfCivB(CFG.hreMgr.getHRE().getPrince(CFG.hreMgr.getHRE().getElector(i)), CFG.hreMgr.getHRE().getPrince(j))
                              / 100.0F
                     );
                  if (CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).getPuppetOfCiv() != CFG.hreMgr.getHRE().getPrince(j)) {
                     nScore = GameValues.gvHre.VOTE_SCORE_IS_VASSAL;
                  }

                  if (CFG.core.getCiv(CFG.hreMgr.getHRE().getPrince(j)).getNumOfProvs() <= 0) {
                     nScore = -10000.0F;
                  }

                  tempScores.add(nScore);
               }

               if (tempScores.size() > 0) {
                  int tBestID = 0;

                  for (int j = tBestID + 1; j < tempScores.size(); j++) {
                     if (tempScores.get(tBestID) < tempScores.get(j)) {
                        tBestID = j;
                     }
                  }

                  CFG.hreMgr.getHRE().lVotesFor.set(i, CFG.hreMgr.getHRE().getPrince(tBestID));
               }

               tempScores.clear();
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final boolean canAnyCivUpraise(int nProvinceID) {
      for (int i = 0; i < CFG.core.getProv(nProvinceID).getCores().getCivsSize(); i++) {
         if (CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCores().getCivID(i)).getNumOfProvs() == 0
            && CFG.core.getProv(nProvinceID).getCores().getCivID(i) != CFG.core.getProv(nProvinceID).getTrueOwnerOfProv()) {
            return true;
         }
      }

      return false;
   }

   public final void startUprising() {
      if (!ELF) {
         List<Integer> tempPossibleUprising = new ArrayList<>();
         List<Integer> tempPossibleUprising_CheckSuggest = new ArrayList<>();
         List<Integer> overMin = new ArrayList<>();
         int numOfTrueOwnerProvinces = 0;

         for (int i = 1 + GameCalendar.TURNID % GameValues.gvRebels.UPDATE_IGNITE_EVERY_X_TURNS;
            i < CFG.core.getCivsSize();
            i += GameValues.gvRebels.UPDATE_IGNITE_EVERY_X_TURNS
         ) {
            Civilization civI = CFG.core.getCiv(i);
            if (civI.getNumOfProvs() > 0
               && CFG.ideologiesMgr.getIdeologyID(civI.getIdeology()).CAN_BECOME_CIVILIZED < 0
               && !CFG.ideologiesMgr.getIdeologyID(civI.getIdeology()).REVOLUTIONARY) {
               tempPossibleUprising.clear();
               tempPossibleUprising_CheckSuggest.clear();
               overMin.clear();
               numOfTrueOwnerProvinces = 0;

               for (int j = 0; j < civI.getNumOfProvs(); j++) {
                  Province provinceJ = CFG.core.getProv(civI.getProvID(j));
                  if (provinceJ.getCivId() == provinceJ.getTrueOwnerOfProv()) {
                     numOfTrueOwnerProvinces++;
                     if (provinceJ.getRevRisk() > GameValues.gvRebels.START_UPRAISE_MIN_REV_RISK_IN_PROVINCE_TO_JOIN && !provinceJ.isCapital()) {
                        if (this.getModifiedRevolutionsRisk(civI.getProvID(j))
                              > GameValues.gvRebels.START_UPRAISE_IGNITE_REV_RISK_VALUE
                                 * (
                                    GameValues.gvRebels.START_UPRAISE_IGNITE_REV_RISK_PROVINCE_STABILITY_BASE
                                       + GameValues.gvRebels.START_UPRAISE_IGNITE_REV_RISK_PROVINCE_STABILITY_MODIFIER * civI.getStabilityCiv()
                                 )
                           && CFG.oR.nextInt((int)(this.getModifiedRevolutionsRisk(civI.getProvID(j)) * 100.0F))
                              > GameValues.gvRebels.START_UPRAISE_IGNITE_RANDOM_CHANCE_100) {
                           if (this.canAnyCivUpraise(civI.getProvID(j))) {
                              tempPossibleUprising.add(civI.getProvID(j));
                           } else {
                              tempPossibleUprising_CheckSuggest.add(civI.getProvID(j));
                           }
                        }

                        overMin.add(civI.getProvID(j));
                     }
                  }
               }

               if (tempPossibleUprising.isEmpty() && !tempPossibleUprising_CheckSuggest.isEmpty()) {
                  for (int j = tempPossibleUprising_CheckSuggest.size() - 1; j >= 0; j--) {
                     try {
                        if (FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "suggested_owners/" + tempPossibleUprising_CheckSuggest.get(j))
                           .exists()) {
                           FileHandle file = FileManager.loadFile(
                              "map/" + CFG.map.getFileActiveMapPath() + "suggested_owners/" + tempPossibleUprising_CheckSuggest.get(j)
                           );
                           String sOwners = file.readString();
                           String[] sRes = sOwners.split(";");

                           for (int k = 0; k < sRes.length; k += 2) {
                              boolean canBeAdded = true;
                              int tempIdeologyID = CFG.ideologiesMgr.getIdeologyID(sRes[k]);
                              if (!CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).REVOLUTIONARY
                                 && CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).AVAILABLE_SINCE_AGE_ID <= GameCalendar.CURRENT_AGEID) {
                                 String realTag = CFG.ideologiesMgr.getRealTag(sRes[k]);

                                 for (int o = 0; o < CFG.core.getCivsSize(); o++) {
                                    if (CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(o).getCivTag()).equals(realTag)) {
                                       canBeAdded = false;
                                       break;
                                    }
                                 }

                                 if (canBeAdded) {
                                    tempPossibleUprising.add(tempPossibleUprising_CheckSuggest.get(j));
                                    break;
                                 }
                              }
                           }
                        }
                     } catch (Exception ex) {
                        CFG.exceptionStack(ex);
                     }
                  }
               }

               if (!tempPossibleUprising.isEmpty() || !overMin.isEmpty()) {
                  this.spawnRevolution(i, tempPossibleUprising, overMin, numOfTrueOwnerProvinces);
               }
            }
         }

         tempPossibleUprising.clear();
         List<Integer> var17 = null;
         tempPossibleUprising_CheckSuggest.clear();
         List<Integer> var18 = null;
         overMin.clear();
         List<Integer> var19 = null;
      }
   }

   public final float getModifiedRevolutionsRisk(int nProvinceID) {
      return CFG.core.getProv(nProvinceID).getRevRisk()
            * (1.0F + CFG.core.getProv(nProvinceID).getCores().getCivsSize() * GameValues.gvRebels.PROVINCE_REVOLT_RISK_PER_CORE_MODIFIER)
         - (float)CFG.core.getProvinceArmy(nProvinceID)
            / CFG.core.getProv(nProvinceID).getPop().getPops()
            * GameValues.gvRebels.PROVINCE_REVOLT_RISK_ARMY_PER_POP_REDUCTION;
   }

   public final void spawnRevolution(int nCivID, List<Integer> nProvinces, List<Integer> nOverMin, int numOfTrueOwnerProvinces) {
      try {
         List<Integer> tempSorted = new ArrayList<>();

         while (nProvinces.size() > 0) {
            int tBest = 0;

            for (int i = nProvinces.size() - 1; i > 0; i--) {
               if (CFG.core.getProv(nProvinces.get(i)).getRevRisk() > CFG.core.getProv(nProvinces.get(tBest)).getRevRisk()) {
                  tBest = i;
               }
            }

            tempSorted.add(nProvinces.get(tBest));
            nProvinces.remove(tBest);
         }

         if (numOfTrueOwnerProvinces * 0.63F < nOverMin.size() && CFG.oR.nextInt(1000) < 47) {
            List<Integer> possibleIdeologies = new ArrayList<>();
            List<Integer> possibleCivsExisting = new ArrayList<>();

            for (int i = 0; i < CFG.ideologiesMgr.getIdeologiesSize(); i++) {
               if (CFG.ideologiesMgr.getIdeologyID(i).CAN_BECOME_CIVILIZED < 0
                  && !CFG.ideologiesMgr.getIdeologyID(i).REVOLUTIONARY
                  && GameCalendar.CURRENT_AGEID >= CFG.ideologiesMgr.getIdeologyID(i).AVAILABLE_SINCE_AGE_ID) {
                  String tempTag = CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag()) + CFG.ideologiesMgr.getIdeologyID(i).getExtraTag();
                  boolean isInTheGame = CFG.core.getCiv(nCivID).getCivTag().equals(tempTag);
                  if (!isInTheGame) {
                     for (int j = 0; j < CFG.core.getCivsSize(); j++) {
                        if (CFG.core.getCiv(j).getCivTag().equals(tempTag)) {
                           if (CFG.core.getCiv(j).getNumOfProvs() > 0) {
                              isInTheGame = true;
                           } else {
                              possibleCivsExisting.add(j);
                           }
                           break;
                        }
                     }

                     if (!isInTheGame) {
                        possibleIdeologies.add(i);
                     }
                  }
               }
            }

            if (possibleIdeologies.size() > 0 || possibleCivsExisting.size() > 0) {
               List<Integer> allProvincesSorted = new ArrayList<>();

               for (int i = tempSorted.size() - 1; i >= 0; i--) {
                  allProvincesSorted.add(tempSorted.get(i));
               }

               for (int i = nOverMin.size() - 1; i >= 0; i--) {
                  boolean wasAdded = false;

                  for (int j = 0; j < allProvincesSorted.size(); j++) {
                     if (allProvincesSorted.get(j) == nOverMin.get(i)) {
                        wasAdded = true;
                        break;
                     }
                  }

                  if (!wasAdded) {
                     allProvincesSorted.add(nOverMin.get(i));
                  }
               }

               List<Integer> revoltProvinces = new ArrayList<>();
               int numOfTrueProvinces = 0;

               for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                  if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCivId()
                     == CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getTrueOwnerOfProv()) {
                     numOfTrueProvinces++;
                  }
               }

               int numOfRevoltProvincesMax = (int)(
                  numOfTrueProvinces
                     * (
                        GameValues.gvRebels.UPRAISE_PERC_OF_PROVINCES_TO_UPRAISE_BASE
                           + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_PERC_OF_PROVINCES_TO_UPRAISE_RANDOM_100) / 100.0F
                     )
               );
               if (numOfRevoltProvincesMax > 0 && allProvincesSorted.size() > 0) {
                  int igniteProvince = allProvincesSorted.get(CFG.oR.nextInt(allProvincesSorted.size()));
                  revoltProvinces.add(igniteProvince);
                  if (numOfRevoltProvincesMax > revoltProvinces.size()) {
                     for (int j = 0; j < CFG.core.getProv(igniteProvince).getNeighProvincesSize(); j++) {
                        if (CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getCivId() == nCivID
                           && CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getCivId()
                              == CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getTrueOwnerOfProv()
                           && !CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).isCapital()
                           && CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getRevRisk()
                              > GameValues.gvRebels.START_UPRAISE_MIN_REV_RISK_IN_PROVINCE_TO_JOIN) {
                           revoltProvinces.add(CFG.core.getProv(igniteProvince).getNeighProvinces(j));
                           if (numOfRevoltProvincesMax <= revoltProvinces.size()) {
                              break;
                           }
                        }
                     }

                     if (numOfRevoltProvincesMax > revoltProvinces.size()) {
                        for (int i = allProvincesSorted.size() - 1; i >= 0; i--) {
                           for (int j = revoltProvinces.size() - 1; j >= 0; j--) {
                              if (allProvincesSorted.get(i) == revoltProvinces.get(j)) {
                                 allProvincesSorted.remove(i);
                                 break;
                              }
                           }
                        }

                        while (numOfRevoltProvincesMax > revoltProvinces.size() && allProvincesSorted.size() > 0) {
                           int counter = 0;
                           int nRand = 0;

                           while (counter++ < 8) {
                              nRand = CFG.oR.nextInt(allProvincesSorted.size());
                              boolean endRand = false;

                              for (int o = revoltProvinces.size() - 1; o >= 0; o--) {
                                 for (int p = 0; p < CFG.core.getProv(allProvincesSorted.get(nRand)).getNeighProvincesSize(); p++) {
                                    if (CFG.core.getProv(allProvincesSorted.get(nRand)).getNeighProvinces(p) == revoltProvinces.get(o)) {
                                       endRand = true;
                                       o = -1;
                                       break;
                                    }
                                 }
                              }

                              if (endRand) {
                                 break;
                              }
                           }

                           revoltProvinces.add(allProvincesSorted.get(nRand));
                           allProvincesSorted.remove(nRand);
                        }
                     }
                  }

                  boolean spawnedCivWithDifferentGovernment = false;
                  if (!revoltProvinces.isEmpty()) {
                     String nRevTag = "";
                     List<Province_Army> tempArmies = new ArrayList<>();
                     List<Integer> tempArmiesProvinces = new ArrayList<>();
                     if (!possibleCivsExisting.isEmpty() && (CFG.oR.nextInt(10) < 5 || possibleIdeologies.isEmpty())) {
                        int randCiv = CFG.oR.nextInt(possibleCivsExisting.size());
                        nRevTag = CFG.core.getCiv(possibleCivsExisting.get(randCiv)).getCivTag();
                        CFG.core.getCiv(possibleCivsExisting.get(randCiv)).setCapitalProvID(revoltProvinces.get(0));
                        if (CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0) > 0) {
                           tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0), revoltProvinces.get(0)));
                           tempArmiesProvinces.add(revoltProvinces.get(0));
                        }
                     } else if (!possibleIdeologies.isEmpty()) {
                        nRevTag = CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag())
                           + CFG.ideologiesMgr.getIdeologyID(possibleIdeologies.get(CFG.oR.nextInt(possibleIdeologies.size()))).getExtraTag();
                        if (CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0) > 0) {
                           tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0), revoltProvinces.get(0)));
                           tempArmiesProvinces.add(revoltProvinces.get(0));
                        }

                        CFG.core.createScenarioAddCivilization(nRevTag, revoltProvinces.get(0), false, false, true, false);
                        spawnedCivWithDifferentGovernment = true;
                     }

                     int nRebelsCivID = -1;

                     for (int i = CFG.core.getCivsSize() - 1; i > 0; i--) {
                        if (CFG.core.getCiv(i).getCivTag().equals(nRevTag)) {
                           nRebelsCivID = i;
                           break;
                        }
                     }

                     if (nRebelsCivID > 0) {
                        for (int i = 0; i < revoltProvinces.size(); i++) {
                           if (CFG.core.getProv(revoltProvinces.get(i)).getCivId() != nRebelsCivID) {
                              if (CFG.core.getProv(revoltProvinces.get(i)).getArmyID(0) > 0) {
                                 tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(revoltProvinces.get(i)).getArmyID(0), revoltProvinces.get(i)));
                                 tempArmiesProvinces.add(revoltProvinces.get(i));
                              }

                              if (spawnedCivWithDifferentGovernment) {
                                 CFG.core.getProv(revoltProvinces.get(i)).setTrueOwnerOfProv(nRebelsCivID);
                                 CFG.core.getProv(revoltProvinces.get(i)).setCivId(nRebelsCivID, true);
                              } else {
                                 CFG.core.getProv(revoltProvinces.get(i)).setCivId(nRebelsCivID, true);
                                 CFG.core.getProv(revoltProvinces.get(i)).setTrueOwnerOfProv(nRebelsCivID);
                              }

                              this.updateProvinceAfterRevolution(revoltProvinces.get(i));
                              this.spawnRevolutionaryArmy(revoltProvinces.get(i), nCivID, nRebelsCivID);
                           }
                        }

                        for (int i = 0; i < tempArmies.size(); i++) {
                           CFG.core.getProv(tempArmiesProvinces.get(i)).updateArmy4(tempArmies.get(i).getCivID(), tempArmies.get(i).getArmy());
                           CFG.core
                              .getCiv(tempArmies.get(i).getCivID())
                              .newMove(tempArmiesProvinces.get(i), tempArmiesProvinces.get(i), tempArmies.get(i).getArmy(), true);

                           for (int a = CFG.core.getProv(tempArmiesProvinces.get(i)).getCivsSize() - 1; a >= 0; a--) {
                              if (CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nCivID
                                 && CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nRebelsCivID) {
                                 this.accessLost_MoveArmyToClosetsProvince(CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a), tempArmiesProvinces.get(i));
                              }
                           }
                        }

                        CFG.core.getCiv(nCivID).setNumberOfUnits(0);
                        CFG.core.getCiv(nCivID).updateNumberOfUnits();
                        CFG.core.getCiv(nRebelsCivID).setNumberOfUnits(0);
                        CFG.core.getCiv(nRebelsCivID).updateNumberOfUnits();
                        Color nColor = CFG.getRandomColor();
                        CFG.core.getCiv(nRebelsCivID).setR((int)(nColor.r * 255.0F));
                        CFG.core.getCiv(nRebelsCivID).setG((int)(nColor.g * 255.0F));
                        CFG.core.getCiv(nRebelsCivID).setB((int)(nColor.b * 255.0F));
                        CFG.core.getCiv(nRebelsCivID).setGold(Math.max(CFG.core.getCiv(nRebelsCivID).getGold(), GameValues.gvRebels.UPRAISE_GOLD_MIN));
                        CFG.core
                           .getCiv(nRebelsCivID)
                           .setTechLevel(
                              CFG.core.getCiv(nCivID).getTechLevel()
                                 * (GameValues.gvRebels.UPRAISE_TECH_LEVEL_BASE + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_TECH_LEVEL_RANDOM_1000) / 1000.0F)
                           );
                        if (CFG.core.getCiv(nCivID).getCivId() != CFG.core.getCiv(nCivID).getPuppetOfCiv()) {
                           CFG.core.getCiv(nRebelsCivID).setPuppetOfCivId(CFG.core.getCiv(nCivID).getPuppetOfCiv());
                        }

                        try {
                           for (int p = 0; p < CFG.core.getPlayersSize(); p++) {
                              if (!CFG.core.getPlayer(p).getMetCiv(nRebelsCivID)) {
                                 for (int o = 0; o < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); o++) {
                                    if (CFG.core.getPlayer(p).getMetProv(CFG.core.getCiv(nRebelsCivID).getProvID(o))) {
                                       CFG.core.getPlayer(p).setMetCiv(nRebelsCivID, true);
                                       break;
                                    }
                                 }
                              }
                           }
                        } catch (Exception ex) {
                           CFG.exceptionStack(ex);
                        }

                        if (CFG.core.getCiv(nCivID).getIsPlayer()) {
                           CFG.core.getCiv(nCivID).civGD.civDiploGD.messageBox.addMessage(new Message_Revolt(nRebelsCivID, revoltProvinces.get(0)));
                        }

                        CFG.core.declareWar(nRebelsCivID, nCivID, true);
                        CFG.core.getCiv(nCivID).civGD.iNumOfRevolutions++;
                     }

                     for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                        CFG.core
                           .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                           .setRevRisk(
                              CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getRevRisk()
                                 * (
                                    GameValues.gvRebels.CIV_PROVINCES_REST_REV_RISK_CHANGE_BASE
                                       + CFG.oR.nextInt(GameValues.gvRebels.CIV_PROVINCES_REST_REV_RISK_CHANGE_RANDOM_1000) / 1000.0F
                                 )
                           );
                     }

                     if (nRebelsCivID > 0) {
                        for (int i = 0; i < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); i++) {
                           CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).setRevRisk(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_REV_RISK);
                           CFG.core
                              .getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i))
                              .setHappi(
                                 Math.max(
                                    GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_HAPPINESS_MIN
                                       + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_HAPPINESS_RANDOM_1O0) / 100.0F,
                                    CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).getHappi()
                                 )
                              );
                        }

                        for (int i = 0; i < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); i++) {
                           CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).updateDrawArmyInProv();
                        }
                     }

                     for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                        if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCivId()
                           == CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getTrueOwnerOfProv()) {
                           CFG.core
                              .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                              .setHappi(
                                 (
                                       CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi()
                                          + GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_INCREASE_BASE
                                    )
                                    * GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_INCREASE_MODIFIER
                              );
                           if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi() < GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN) {
                              CFG.core
                                 .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                                 .setHappi(
                                    GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN
                                       + CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi()
                                          * GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN_IN_PROVINCE_MODIFIER
                                 );
                           }
                        }
                     }

                     if (nRebelsCivID > 0) {
                        if (CFG.core.getCiv(nRebelsCivID).getCapitalProvID() >= 0) {
                           CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).setIsCapital(true);
                           boolean updateCapitalLevel = true;

                           for (int i = 0; i < CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize(); i++) {
                              if (CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
                                 updateCapitalLevel = false;
                                 break;
                              }
                           }

                           if (updateCapitalLevel && CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize() > 0) {
                              CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(0).setCityLevel(CFG.getEditorCityLevel(0));
                           }
                        }

                        if (CFG.FOG_OF_WAR == 2) {
                           for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                              for (int j = 0; j < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); j++) {
                                 if (CFG.core.getPlayer(i).getMetProv(CFG.core.getCiv(nRebelsCivID).getProvID(j))) {
                                    CFG.core.getPlayer(i).setMetCiv(nRebelsCivID, true);
                                    break;
                                 }
                              }
                           }
                        }
                     }

                     return;
                  }
               }
            }
         }

         String nRevTag = CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag())
            + CFG.ideologiesMgr.getIdeologyID(CFG.ideologiesMgr.REBELS_ID).getExtraTag();
         int revoltCivID = -1;

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getIdeology() == CFG.ideologiesMgr.REBELS_ID && this.getSpawnRebels_CivRebelsTag(i).equals(nRevTag)) {
               if (CFG.core.getCiv(i).getNumOfProvs() == 0) {
                  revoltCivID = i;
               } else {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 1
                     && CFG.oR.nextInt(1500) % 100 < Math.min(50, 20 + 10 * (GameCalendar.TURNID - CFG.core.getCiv(i).civGD.iRevolt_LastTurnLostProvince))
                     && CFG.core.getCiv(i).getNumOfProvs() < CFG.core.getCiv(nCivID).getNumOfProvs() - 1) {
                     int theBestProvinceID = -1;
                     int theBestConnections = 0;

                     for (int j = 0; j < tempSorted.size(); j++) {
                        int currentConnections = 0;
                        int ownProvincesConnection = 0;

                        for (int k = 0; k < CFG.core.getProv(tempSorted.get(j)).getNeighProvincesSize(); k++) {
                           if (CFG.core.getProv(CFG.core.getProv(tempSorted.get(j)).getNeighProvinces(k)).getCivId() == i) {
                              currentConnections++;
                           } else if (CFG.core.getProv(CFG.core.getProv(tempSorted.get(j)).getNeighProvinces(k)).getCivId()
                              == CFG.core.getProv(tempSorted.get(j)).getCivId()) {
                              ownProvincesConnection++;
                           }
                        }

                        if (currentConnections > 0) {
                           if (ownProvincesConnection == 0) {
                              currentConnections += 2;
                           } else if (ownProvincesConnection == 1) {
                              currentConnections++;
                           }
                        }

                        if (currentConnections > theBestConnections
                           || currentConnections > 0 && currentConnections == theBestConnections && CFG.oR.nextInt(150) % 2 == 1) {
                           theBestProvinceID = tempSorted.get(j);
                           theBestConnections = currentConnections;
                        }
                     }

                     if (theBestProvinceID < 0) {
                        for (int j = 0; j < nOverMin.size(); j++) {
                           int currentConnections = 0;
                           int ownProvincesConnection = 0;

                           for (int k = 0; k < CFG.core.getProv(nOverMin.get(j)).getNeighProvincesSize(); k++) {
                              if (CFG.core.getProv(CFG.core.getProv(nOverMin.get(j)).getNeighProvinces(k)).getCivId() == i) {
                                 currentConnections++;
                              } else if (CFG.core.getProv(CFG.core.getProv(nOverMin.get(j)).getNeighProvinces(k)).getCivId()
                                 == CFG.core.getProv(nOverMin.get(j)).getCivId()) {
                                 ownProvincesConnection++;
                              }
                           }

                           if (currentConnections > 0) {
                              if (ownProvincesConnection == 0) {
                                 currentConnections += 2;
                              } else if (ownProvincesConnection == 1) {
                                 currentConnections++;
                              }
                           }

                           if (currentConnections > theBestConnections
                              || currentConnections > 0 && currentConnections == theBestConnections && CFG.oR.nextInt(150) % 2 == 1) {
                              theBestProvinceID = nOverMin.get(j);
                              theBestConnections = currentConnections;
                           }
                        }
                     }

                     if (theBestProvinceID >= 0) {
                        for (int z = tempSorted.size() - 1; z >= 0; z--) {
                           if (tempSorted.get(z) == theBestProvinceID) {
                              tempSorted.remove(z);
                              break;
                           }
                        }

                        int nArmy0 = CFG.core.getProv(theBestProvinceID).getArmyID(0);
                        CFG.core.getProv(theBestProvinceID).setCivId(i, false, true);
                        this.updateProvinceAfterRevolution(theBestProvinceID);
                        this.spawnRevolutionaryArmy(theBestProvinceID, nCivID, i);
                        if (nArmy0 > 0) {
                           CFG.core.getProv(theBestProvinceID).updateArmy4(nCivID, nArmy0);
                           CFG.core.getCiv(nCivID).newMove(theBestProvinceID, theBestProvinceID, nArmy0, true);

                           for (int a = CFG.core.getProv(theBestProvinceID).getCivsSize() - 1; a >= 0; a--) {
                              if (CFG.core.getProv(theBestProvinceID).getCivId(a) != nCivID && CFG.core.getProv(theBestProvinceID).getCivId(a) != i) {
                                 this.accessLost_MoveArmyToClosetsProvince(CFG.core.getProv(theBestProvinceID).getCivId(a), theBestProvinceID);
                              }
                           }
                        }

                        if (CFG.core.getCiv(nCivID).getIsPlayer()) {
                           CFG.core.getCiv(nCivID).civGD.civDiploGD.messageBox.addMessage(new Message_Revolt(i, theBestProvinceID));
                        }
                     }
                  }

                  if (tempSorted.size() == 0) {
                     return;
                  }
               }
            }
         }

         if (tempSorted.size() == 0) {
            return;
         }

         if (revoltCivID <= 0) {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getIdeology() == CFG.ideologiesMgr.REBELS_ID && CFG.core.getCiv(i).getNumOfProvs() == 0) {
                  revoltCivID = i;
               }
            }
         }

         try {
            this.spawnRevolutionInProvinceID(nCivID, revoltCivID, tempSorted.get(0), tempSorted, nOverMin);
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         } catch (StackOverflowError ex) {
            CFG.exceptionStack(ex);
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }
   }

   public final boolean hasArmyInProvince_AllianceID(int nProvinceID, int nAllianceID) {
      if (nAllianceID == 0) {
         return false;
      }

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getCivsSize(); i++) {
         if (CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId(i)).getAlliance() == nAllianceID) {
            return true;
         }
      }

      return false;
   }

   public final boolean isMovingArmyFromProvince(int nProvinceID) {
      return this.isMovingArmyFromProvince(nProvinceID, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
   }

   public final void spawnRevolution_UpdateCivData(int nCivID, int nRebelsCivID, String nRevTag) {
      if (nRebelsCivID >= 0) {
         CFG.core.getCiv(nRebelsCivID).setCivTag(nRevTag);
         Color nColor = CFG.getRandomColor();
         CFG.core.getCiv(nRebelsCivID).setR((int)(nColor.r * 255.0F));
         CFG.core.getCiv(nRebelsCivID).setG((int)(nColor.g * 255.0F));
         CFG.core.getCiv(nRebelsCivID).setB((int)(nColor.b * 255.0F));
         if (CFG.core.getCiv(nRebelsCivID).getGold() < GameValues.gvRebels.UPRAISE_GOLD_MIN) {
            CFG.core.getCiv(nRebelsCivID).setGold(GameValues.gvRebels.UPRAISE_GOLD_MIN);
         }

         CFG.core.getCiv(nRebelsCivID).setCivName(CFG.lang.get("Rebels"));
         CFG.core
            .getCiv(nRebelsCivID)
            .setTechLevel(
               CFG.core.getCiv(nCivID).getTechLevel()
                  * (GameValues.gvRebels.UPRAISE_TECH_LEVEL_BASE + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_TECH_LEVEL_RANDOM_1000) / 1000.0F)
            );
         CFG.core.declareWar(nRebelsCivID, nCivID, true);
      }
   }

   public final void spawnRevolutionaryArmy(int nProvinceID, int nCivID, int nRebelsCivID) {
      if (nRebelsCivID > 0) {
         int revolutionaryPop = GameValues.gvRebels.SPAWN_REVOLUTIONARY_ARMY_BASE + CFG.oR.nextInt(GameValues.gvRebels.SPAWN_REVOLUTIONARY_ARMY_RANDOM);

         for (int i = 0; i < CFG.core.getProv(nProvinceID).getPop().getNatsSize(); i++) {
            if (CFG.core.getProv(nProvinceID).getPop().getCivID(i) == nCivID) {
               revolutionaryPop += (int)(
                  CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) * GameValues.gvRebels.SPAWN_REVOLUTIONARY_ARMY_POP_SUPPORT_FROM_CIV_ID
               );
            } else if (CFG.core.getProv(nProvinceID).getPop().getCivID(i) == nRebelsCivID) {
               revolutionaryPop += (int)(
                  CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) * GameValues.gvRebels.SPAWN_REVOLUTIONARY_ARMY_POP_SUPPORT_REBELS_CIV_ID
               );
            } else if (CFG.core.getCiv(CFG.core.getProv(nProvinceID).getPop().getCivID(i)).getNumOfProvs() == 0) {
               revolutionaryPop += (int)(
                  CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) * GameValues.gvRebels.SPAWN_REVOLUTIONARY_ARMY_POP_SUPPORT_CIV_0_PROVINCES
               );
            } else if (CFG.core.getCivsAtWar(CFG.core.getProv(nProvinceID).getPop().getCivID(i), nCivID)) {
               revolutionaryPop += (int)(
                  CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) * GameValues.gvRebels.SPAWN_REVOLUTIONARY_ARMY_POP_SUPPORT_AT_WAR_WITH_CIV_ID
               );
            } else {
               revolutionaryPop += (int)(
                  CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) * GameValues.gvRebels.SPAWN_REVOLUTIONARY_ARMY_POP_SUPPORT_ELSE
               );
            }
         }

         int nArmy = revolutionaryPop;
         nArmy = (int)Math.max(10.0F, nArmy * CFG.REBELS_POWER);
         CFG.core.getProv(nProvinceID).updateArmy4(nRebelsCivID, nArmy);
         CFG.core.getCiv(nRebelsCivID).setNumberOfUnits(CFG.core.getCiv(nRebelsCivID).getNumberOfUnits() + nArmy);
      }
   }

   public final void updateProvinceAfterRevolution(int nProvinceID) {
      CFG.core.getProv(nProvinceID).setRevRisk(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_REV_RISK);
      CFG.core
         .getProv(nProvinceID)
         .setHappi(
            CFG.core.getProv(nProvinceID).getHappi()
               * (
                  GameValues.gvRebels.UPRAISE_REBELS_PROVINCE_HAPPINESS_BASE
                     + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_REBELS_PROVINCE_HAPPINESS_RANDOM_1000) / 1000.0F
               )
         );
      CFG.core
         .getProv(nProvinceID)
         .setEco(
            (int)(
               CFG.core.getProv(nProvinceID).getEco()
                  * (
                     GameValues.gvRebels.UPRAISE_REBELS_PROVINCE_ECONOMY_BASE
                        - CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_REBELS_PROVINCE_ECONOMY_RANDOM_1000_MINUS) / 1000.0F
                  )
            )
         );
      CFG.core
         .getProv(nProvinceID)
         .setDevLvl(
            CFG.core.getProv(nProvinceID).getDeveLvl()
               * (
                  GameValues.gvRebels.UPRAISE_REBELS_PROVINCE_DEVELOPMENT_BASE
                     - CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_REBELS_PROVINCE_DEVELOPMENT_RANDOM_1000_MINUS) / 1000.0F
               )
         );
      if (CFG.core.getProv(nProvinceID).getLvlOfLibrary() > 0 && CFG.oR.nextInt(100) < GameValues.gvRebels.UPRAISE_DESTROY_LIBRARY_IN_PROVINCE_CHANCE) {
         CFG.core.getProv(nProvinceID).setLvlOfLibrary(0);
      }

      this.updateMetCivilization(nProvinceID);
   }

   public final void moveRegroupArmy() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         try {
            CFG.core.getCiv(i).moveRegroupArmy();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   private final void migrateFromTo(int nCivID, int fromProvinceID, int toProvinceID) {
      try {
         Civilization civ = CFG.core.getCiv(nCivID);
         Province provinceFrom = CFG.core.getProv(fromProvinceID);
         Province provinceTo = CFG.core.getProv(toProvinceID);
         if (provinceFrom.getCivId() == nCivID && Core.uncivilizedCanMigrate(toProvinceID, nCivID)) {
            List<Integer> tCivs = new ArrayList<>();
            List<Integer> tArmies = new ArrayList<>();

            for (int j = 0; j < provinceFrom.getCivsSize(); j++) {
               tCivs.add(provinceFrom.getCivId(j));
               tArmies.add(provinceFrom.getArmyID(j));
            }

            CivTask tFestival = civ.isFestivalOrganized_GET(fromProvinceID);
            if (tFestival != null) {
               civ.removeFestival_ProvinceID(fromProvinceID);
            }

            CivTask tAssimilate = civ.isAssimilateOrganized_GET(fromProvinceID);
            if (tAssimilate != null) {
               civ.removeAssimilate_ProvinceID(fromProvinceID);
            }

            CivInvest tInvest = civ.isInvestOrganized_GET(fromProvinceID);
            if (tInvest != null) {
               civ.removeInvest_ProvinceID(fromProvinceID);
            }

            int tNeutral = provinceTo.getArmyID(0);

            for (int j = provinceFrom.getCivsSize() - 1; j >= 0; j--) {
               provinceFrom.updateArmy4(provinceFrom.getCivId(j), 0);
            }

            for (int j = provinceTo.getCivsSize() - 1; j >= 0; j--) {
               provinceTo.updateArmy4(provinceTo.getCivId(j), 0);
            }

            provinceFrom.setTrueOwnerOfProv(nCivID);
            provinceTo.setCivId(nCivID, false);
            provinceFrom.setTrueOwnerOfProv(0);
            provinceFrom.setCivId(0, false);
            if (civ.getCapitalProvID() == fromProvinceID) {
               provinceTo.setIsCapital(true);
               provinceFrom.setIsCapital(false);
               civ.setCapitalProvID(toProvinceID);

               try {
                  provinceFrom.getCit(0).setCityLevel(CFG.getEditorCityLevel(3));
               } catch (Exception var18) {
               }

               try {
                  provinceTo.getCit(0).setCityLevel(CFG.getEditorCityLevel(0));
               } catch (Exception var17) {
               }
            }

            provinceFrom.setDrawCitiesInProv(false);
            provinceTo.setDrawCitiesInProv(true);
            Province_Population tempD = provinceTo.getPop();
            provinceTo.setPopsData(provinceFrom.getPop());
            provinceFrom.setPopsData(tempD);
            int tData = provinceTo.getEco();
            provinceTo.setEco(provinceFrom.getEco());
            provinceFrom.setEco(tData);
            float fData = provinceTo.getHappi();
            provinceTo.setHappi(provinceFrom.getHappi());
            provinceFrom.setHappi(fData);
            tData = provinceTo.provGD.startingPopulation;
            provinceTo.provGD.startingPopulation = provinceFrom.provGD.startingPopulation;
            provinceFrom.provGD.startingPopulation = tData;
            tData = provinceTo.provGD.startingEconomy;
            provinceTo.provGD.startingEconomy = provinceFrom.provGD.startingEconomy;
            provinceFrom.provGD.startingEconomy = tData;
            fData = provinceTo.getDeveLvl();
            provinceTo.setDevLvl(provinceFrom.getDeveLvl());
            provinceFrom.setDevLvl(fData);
            if (tFestival != null) {
               tFestival.iProvinceID = toProvinceID;
               civ.addFestival(tFestival);
            }

            if (tAssimilate != null) {
               tAssimilate.iProvinceID = toProvinceID;
               civ.addAssimilate(tAssimilate);
            }

            if (tInvest != null) {
               tInvest.provinceID = toProvinceID;
               civ.addInvest(tInvest);
            }

            for (int j = 0; j < tCivs.size(); j++) {
               provinceTo.updateArmy4(tCivs.get(j), tArmies.get(j));
            }

            provinceFrom.updateArmy4(0, tNeutral);
            provinceTo.incomeTaxation = provinceFrom.incomeTaxation;
            provinceTo.incomeProduction = provinceFrom.incomeProduction;
            provinceTo.administrationCost = provinceFrom.administrationCost;
            provinceFrom.getCores().resetOwnership(nCivID);
            provinceTo.getCores().resetOwnership(nCivID);
            provinceFrom.updateDrawArmyInProv();
            provinceTo.updateDrawArmyInProv();
            TechManager.updateCivs_ResearchProgress_Migrate(nCivID, toProvinceID);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   private final boolean turnMoves_IsACombatMove(int nCivID, int toProvinceID) {
      if (nCivID == CFG.core.getProv(toProvinceID).getCivId()
         || nCivID == CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getPuppetOfCiv()
         || CFG.core.getProv(toProvinceID).getCivId() == CFG.core.getCiv(nCivID).getPuppetOfCiv()
         || CFG.core.getMilitaryAccess(nCivID, CFG.core.getProv(toProvinceID).getCivId()) != 0
         || CFG.core.getCiv(nCivID).getAlliance() > 0
            && CFG.core.getCiv(nCivID).getAlliance() == CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getAlliance()) {
         for (int i = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize() - 1; i > 0; i--) {
            if (CFG.core.getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private final void turnMoves_UpdatePlayersFogOfWar(int nCivID) {
      if (CFG.core.getCiv(nCivID).getIsPlayer() && CFG.PLAYER_TURN_ID != CFG.core.getPlayerIDbyCivID(nCivID)) {
         CFG.PLAYER_TURN_ID = CFG.core.getPlayerIDbyCivID(nCivID);
         if (CFG.FOG_OF_WAR > 0) {
            for (int i = 0; i < CFG.core.getProvinSize(); i++) {
               CFG.core.getProv(i).updateDrawArmyInProv();
            }
         }

         if (this.getNumOfPlayersInGame() > 1) {
            CFG.menus.updateInGame_Top_All_NextTurnActions(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         }
      }
   }

   private final void turnMoves_MoveCurrentArmy() {
      try {
         CFG.menus.setVisible_InGame_Dices(false);
         if (this.currentMoveUnits.getCivID(0) != CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()
            && this.currentMoveUnits.getCivID(0)
               != CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()).getPuppetOfCiv()
            && CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()
               != CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getPuppetOfCiv()
            && !CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()) {
            if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId() <= 0
               || !CFG.core
                     .getCivsInAlliance(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId())
                  && CFG.core
                        .getMilitaryAccess(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId())
                     <= 0) {
               try {
                  if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId() != 0
                     && !CFG.core
                        .getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId())) {
                     int tNumOfCivs = 1;

                     for (int c = 1; c < this.currentMoveUnits.getMoveUnitsSize(); c++) {
                        if (this.currentMoveUnits.getCivID(0) != this.currentMoveUnits.getCivID(c)) {
                           tNumOfCivs++;
                           break;
                        }
                     }

                     if (tNumOfCivs == 1) {
                        this.turnMoves_MoveCurrentArmy_JustMove();
                        this.currentMoveUnits = null;
                        return;
                     }

                     if (!CFG.core.isAlly(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId())) {
                        CFG.core
                           .declareWar(
                              this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(), false
                           );
                     }
                  }

                  if (this.SHOW_REPORT) {
                     CFG.reportData = new Report_Data();
                     CFG.reportData.iBattleOfProvinceID = this.currentMoveUnits.getMoveUnits(0).getToProvID();
                  }

                  if (this.SAVE_REPORT) {
                     this.battleReportSave = new Report_Data();
                     this.battleReportSave.iBattleOfProvinceID = this.currentMoveUnits.getMoveUnits(0).getToProvID();
                  }

                  int tempNumOfUnits = 0;

                  for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
                     tempNumOfUnits += this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits();
                  }

                  int tempPopulationBefore = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getPop().getPops();
                  int tempEconomyBefore = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getEco();
                  if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId() == 0) {
                     this.updatePopulationLosses(
                        this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                        (int)Math.min(
                           tempNumOfUnits * GameValues.gvBattle.BATTLE_PROVINCE_POPULATION_LOSSES_BASE,
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getPop().getPops()
                              * GameValues.gvBattle.BATTLE_PROVINCE_POPULATION_LOSSES_OR_BASED_ON_POPULATION_PERC
                        )
                     );
                     CFG.core
                        .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                        .updateProvinceEconomyLosses(tempNumOfUnits, GameValues.gvBattle.BATTLE_PROVINCE_ECONOMY_LOSSES_UNITS);
                  } else {
                     this.updatePopulationLosses(
                        this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                        (int)Math.min(
                           tempNumOfUnits
                              * (
                                 GameValues.gvBattle.BATTLE_PROVINCE_POPULATION_LOSSES_BASE
                                    + GameValues.gvBattle.BATTLE_PROVINCE_POPULATION_LOSSES_TECH_LEVEL_MODIFIER
                                       * CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getTechLevel()
                              ),
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getPop().getPops()
                              * GameValues.gvBattle.BATTLE_PROVINCE_POPULATION_LOSSES_OR_BASED_ON_POPULATION_PERC
                        )
                     );
                     CFG.core
                        .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                        .updateProvinceEconomyLosses(tempNumOfUnits, GameValues.gvBattle.BATTLE_PROVINCE_ECONOMY_LOSSES_UNITS);
                  }

                  if (this.SHOW_REPORT) {
                     CFG.reportData.iPopulationLosses = tempPopulationBefore
                        - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getPop().getPops();
                     CFG.reportData.iEconomyLosses = tempEconomyBefore - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getEco();
                  }

                  if (this.SAVE_REPORT) {
                     this.battleReportSave.iPopulationLosses = tempPopulationBefore
                        - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getPop().getPops();
                     this.battleReportSave.iEconomyLosses = tempEconomyBefore - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getEco();
                  }

                  int tempWarID = CFG.core
                     .getWarID(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId());
                  CFG.core
                     .updateWarStatistics(
                        tempWarID,
                        this.currentMoveUnits.getCivID(0),
                        CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(),
                        tempPopulationBefore - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getPop().getPops(),
                        tempEconomyBefore - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getEco()
                     );
                  if (this.turnMoves_MoveCurrentArmy_AttackResult(this.currentMoveUnits.getMoveUnits(0).getToProvID(), tempNumOfUnits)) {
                     int attackersArmy = tempNumOfUnits;
                     int defendersArmy = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits(this.currentMoveUnits.getMoveUnits(0).getToProvID());
                     CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setWasAttacked(GameValues.gvAiProvince.PROVINCE_WAS_ATTACKED_TURNS);
                     attackersArmy = (int)Math.ceil(attackersArmy);
                     defendersArmy = (int)Math.ceil(
                        defendersArmy
                           * (
                              1.0F
                                 - this.turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 + this.turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           )
                     );
                     CFG.core
                        .updateWarStatistics_Casualties(
                           tempWarID,
                           this.currentMoveUnits.getCivID(0),
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0),
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0)
                        );

                     try {
                        Province_Save_GD var117 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                        var117.totalCasualtiesInProvince = var117.totalCasualtiesInProvince
                           + CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0);
                     } catch (Exception var28) {
                     }

                     if (this.SHOW_REPORT) {
                        CFG.reportData.attackersWon = true;
                        CFG.reportData.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0));
                        CFG.reportData.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0));
                        CFG.reportData.lDefenders_ArmiesLost.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0));
                        CFG.SFXManager.playSound(CFG.SFXManager.playMoveArmy());
                     }

                     if (this.SAVE_REPORT) {
                        this.battleReportSave.attackersWon = true;
                        this.battleReportSave.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0));
                        this.battleReportSave.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0));
                        this.battleReportSave.lDefenders_ArmiesLost.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0));
                     }

                     this.armyRetreat(
                        this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                        CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(),
                        CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0)
                     );
                     CFG.core
                        .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0))
                        .setNumberOfUnits(
                           CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)).getNumberOfUnits()
                              - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0)
                        );
                     CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(0);
                     int i = 1;

                     for (int iBreak = 0; i < CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize() && iBreak < 50; iBreak++) {
                        if ((int)CFG.core
                                 .getCivRelationOfCivB(
                                    this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)
                                 )
                              != GameValues.gvDiplomacy.RELATION_AT_WAR
                           && !CFG.core
                              .isAlly(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))) {
                           CFG.core
                              .declareWar(
                                 this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i), false
                              );
                        }

                        CFG.core
                           .updateWarStatistics_Casualties(
                              tempWarID,
                              this.currentMoveUnits.getCivID(0),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                           );

                        try {
                           Province_Save_GD var118 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                           var118.totalCasualtiesInProvince = var118.totalCasualtiesInProvince
                              + CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i);
                        } catch (Exception var27) {
                        }

                        if (this.SHOW_REPORT
                           && (
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i) > 0
                                 || CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize() == 1
                           )) {
                           CFG.reportData.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                           CFG.reportData.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                           CFG.reportData.lDefenders_ArmiesLost.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                        }

                        if (this.SAVE_REPORT
                           && (
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i) > 0
                                 || CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize() == 1
                           )) {
                           this.battleReportSave.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                           this.battleReportSave.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                           this.battleReportSave.lDefenders_ArmiesLost.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                        }

                        this.armyRetreat(
                           this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                        );
                        CFG.core
                           .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))
                           .setNumberOfUnits(
                              CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)).getNumberOfUnits()
                                 - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                           );
                        CFG.core
                           .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           .updateArmy4(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i), 0);
                     }

                     List<Integer> tempAttackersCivID = new ArrayList<>();
                     List<Integer> tempAttackersArmy = new ArrayList<>();

                     for (int ix = 0; ix < this.currentMoveUnits.getMoveUnitsSize(); ix++) {
                        boolean tempAdd = true;

                        for (int j = 0; j < tempAttackersCivID.size(); j++) {
                           if (tempAttackersCivID.get(j) == this.currentMoveUnits.getCivID(ix)) {
                              tempAdd = false;
                              tempAttackersArmy.set(j, tempAttackersArmy.get(j) + this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits());
                              break;
                           }
                        }

                        if (tempAdd) {
                           tempAttackersCivID.add(this.currentMoveUnits.getCivID(ix));
                           tempAttackersArmy.add(this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits());
                        }

                        CFG.core
                           .getProv(this.currentMoveUnits.getMoveUnits(ix).getFromProviID())
                           .updateArmy4(
                              this.currentMoveUnits.getCivID(ix),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(ix).getFromProviID()).getArmyCivID1(this.currentMoveUnits.getCivID(ix))
                                 - this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits()
                           );
                     }

                     if (tempAttackersCivID.size() > 1) {
                        int ix = 0;

                        for (int iSize = tempAttackersCivID.size(); ix < iSize - 1; ix++) {
                           int tempBiggestArmyID = ix;

                           for (int j = ix + 1; j < iSize; j++) {
                              if (tempAttackersArmy.get(tempBiggestArmyID) < tempAttackersArmy.get(j)) {
                                 tempBiggestArmyID = j;
                              }
                           }

                           if (tempBiggestArmyID != ix) {
                              int tempC = tempAttackersCivID.get(ix);
                              int tempA = tempAttackersArmy.get(ix);
                              tempAttackersCivID.set(ix, tempAttackersCivID.get(tempBiggestArmyID));
                              tempAttackersArmy.set(ix, tempAttackersArmy.get(tempBiggestArmyID));
                              tempAttackersCivID.set(tempBiggestArmyID, tempC);
                              tempAttackersArmy.set(tempBiggestArmyID, tempA);
                           }
                        }

                        CFG.core
                           .updateWarStatistics_Casualties(
                              tempWarID,
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0),
                              tempAttackersCivID.get(0),
                              Math.max(
                                 0,
                                 tempAttackersArmy.get(0)
                                    - (int)Math.ceil((float)tempAttackersArmy.get(0).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                              )
                           );

                        try {
                           Province_Save_GD var119 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                           var119.totalCasualtiesInProvince = var119.totalCasualtiesInProvince
                              + Math.max(
                                 0,
                                 tempAttackersArmy.get(0)
                                    - (int)Math.ceil((float)tempAttackersArmy.get(0).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                              );
                        } catch (Exception var26) {
                        }

                        if (this.SHOW_REPORT) {
                           CFG.reportData.lAttackers_IDs.add(tempAttackersCivID.get(0));
                           CFG.reportData.lAttackers_Armies.add(tempAttackersArmy.get(0));
                           CFG.reportData
                              .lAttackers_Armies_Lost
                              .add(
                                 tempAttackersArmy.get(0)
                                    - (int)Math.ceil((float)tempAttackersArmy.get(0).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                              );
                        }

                        if (this.SAVE_REPORT) {
                           this.battleReportSave.lAttackers_IDs.add(tempAttackersCivID.get(0));
                           this.battleReportSave.lAttackers_Armies.add(tempAttackersArmy.get(0));
                           this.battleReportSave
                              .lAttackers_Armies_Lost
                              .add(
                                 tempAttackersArmy.get(0)
                                    - (int)Math.ceil((float)tempAttackersArmy.get(0).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                              );
                        }

                        this.armyRetreat(
                           this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                           tempAttackersCivID.get(0),
                           tempAttackersArmy.get(0)
                              - (int)Math.ceil((float)tempAttackersArmy.get(0).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                        );
                        CFG.core
                           .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           .updateArmy4((int)Math.ceil((float)tempAttackersArmy.get(0).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy)));
                        CFG.core
                           .getCiv(tempAttackersCivID.get(0))
                           .setNumberOfUnits(
                              CFG.core.getCiv(tempAttackersCivID.get(0)).getNumberOfUnits()
                                 - Math.min(
                                    tempAttackersArmy.get(0),
                                    tempAttackersArmy.get(0)
                                       - (int)Math.ceil((float)tempAttackersArmy.get(0).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                                 )
                           );

                        for (int ixx = 1; ixx < tempAttackersCivID.size(); ixx++) {
                           if ((int)CFG.core
                                    .getCivRelationOfCivB(
                                       tempAttackersCivID.get(ixx), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                    )
                                 != GameValues.gvDiplomacy.RELATION_AT_WAR
                              && !CFG.core
                                 .isAlly(tempAttackersCivID.get(ixx), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0))) {
                              CFG.core
                                 .declareWar(
                                    tempAttackersCivID.get(ixx), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0), false
                                 );
                           }

                           CFG.core
                              .updateWarStatistics_Casualties(
                                 tempWarID,
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0),
                                 tempAttackersCivID.get(ixx),
                                 Math.max(
                                    0,
                                    tempAttackersArmy.get(ixx)
                                       - (int)Math.floor((float)tempAttackersArmy.get(ixx).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                                 )
                              );

                           try {
                              Province_Save_GD var120 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                              var120.totalCasualtiesInProvince = var120.totalCasualtiesInProvince
                                 + Math.max(
                                    0,
                                    tempAttackersArmy.get(ixx)
                                       - (int)Math.floor((float)tempAttackersArmy.get(ixx).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                                 );
                           } catch (Exception var25) {
                           }

                           if (this.SHOW_REPORT) {
                              CFG.reportData.lAttackers_IDs.add(tempAttackersCivID.get(ixx));
                              CFG.reportData.lAttackers_Armies.add(tempAttackersArmy.get(ixx));
                              CFG.reportData
                                 .lAttackers_Armies_Lost
                                 .add(
                                    tempAttackersArmy.get(ixx)
                                       - (int)Math.floor((float)tempAttackersArmy.get(ixx).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                                 );
                           }

                           if (this.SAVE_REPORT) {
                              this.battleReportSave.lAttackers_IDs.add(tempAttackersCivID.get(ixx));
                              this.battleReportSave.lAttackers_Armies.add(tempAttackersArmy.get(ixx));
                              this.battleReportSave
                                 .lAttackers_Armies_Lost
                                 .add(
                                    tempAttackersArmy.get(ixx)
                                       - (int)Math.floor((float)tempAttackersArmy.get(ixx).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                                 );
                           }

                           this.armyRetreat(
                              this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                              tempAttackersCivID.get(ixx),
                              tempAttackersArmy.get(ixx)
                                 - (int)Math.floor((float)tempAttackersArmy.get(ixx).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                           );
                           CFG.core
                              .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                              .updateArmy4(
                                 tempAttackersCivID.get(ixx),
                                 (int)Math.floor((float)tempAttackersArmy.get(ixx).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                              );
                           CFG.core
                              .getCiv(tempAttackersCivID.get(ixx))
                              .setNumberOfUnits(
                                 CFG.core.getCiv(tempAttackersCivID.get(ixx)).getNumberOfUnits()
                                    - Math.min(
                                       tempAttackersArmy.get(ixx),
                                       tempAttackersArmy.get(ixx)
                                          - (int)Math.floor((float)tempAttackersArmy.get(ixx).intValue() / tempNumOfUnits * (attackersArmy - defendersArmy))
                                    )
                              );
                        }

                        if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv() > 0
                           && CFG.ideologiesMgr
                              .getIdeologyID(CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()).getIdeology())
                              .REVOLUTIONARY) {
                           if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv() != this.currentMoveUnits.getCivID(0)
                              && !CFG.core
                                 .getCivsAtWar(
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    this.currentMoveUnits.getCivID(0)
                                 )) {
                              ix = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0);
                              int tArmyTrueOwner = CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .getArmyCivID1(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv());
                              int tTrueOwner = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv();
                              CFG.core
                                 .updateWarStatistics_ConqueredProvinces(
                                    tempWarID,
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                 );
                              CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .setCivId(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(), true);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(0);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(tTrueOwner, tArmyTrueOwner);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(this.currentMoveUnits.getCivID(0), ix);
                              if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                 this.updateInGame_ProvinceInfo();
                              }
                           } else {
                              CFG.core
                                 .updateWarStatistics_ConqueredProvinces(
                                    tempWarID,
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                 );
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setCivId(this.currentMoveUnits.getCivID(0), true);
                              if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                 this.updateInGame_ProvinceInfo();
                              }
                           }
                        } else if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv() >= 1
                           && CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv() != tempAttackersCivID.get(0)) {
                           if (!CFG.core
                                 .getCivsAtWar(
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()
                                 )
                              || !CFG.core
                                    .getCivsAreAllied(
                                       tempAttackersCivID.get(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv()
                                    )
                                 && CFG.core
                                       .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv())
                                       .getPuppetOfCiv()
                                    != tempAttackersCivID.get(0)
                                 && !CFG.core
                                    .getCivsAreAllied(
                                       CFG.core
                                          .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv())
                                          .getPuppetOfCiv(),
                                       tempAttackersCivID.get(0)
                                    )
                                 && CFG.core.getCiv(tempAttackersCivID.get(0)).getPuppetOfCiv()
                                    != CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv()
                                 && !CFG.core
                                    .getCivsAreAllied(
                                       CFG.core.getCiv(tempAttackersCivID.get(0)).getPuppetOfCiv(),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv()
                                    )) {
                              boolean ownerChanged = false;

                              for (int ixx = 0; ixx < CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivsSize(); ixx++) {
                                 if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx)
                                    == tempAttackersCivID.get(0)) {
                                    CFG.core
                                       .updateWarStatistics_ConqueredProvinces(
                                          tempWarID,
                                          tempAttackersCivID.get(0),
                                          CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                       );
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setCivId(tempAttackersCivID.get(0), true);
                                    ownerChanged = true;
                                    if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                       this.updateInGame_ProvinceInfo();
                                    }
                                    break;
                                 }
                              }

                              if (!ownerChanged) {
                                 for (int ixx = 0; ixx < CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivsSize(); ixx++) {
                                    if (CFG.core
                                          .getCivsAtWar(
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx),
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()
                                          )
                                       && (
                                          CFG.core
                                                .getCivsAreAllied(
                                                   tempAttackersCivID.get(0),
                                                   CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx)
                                                )
                                             || CFG.core
                                                   .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx))
                                                   .getPuppetOfCiv()
                                                == tempAttackersCivID.get(0)
                                             || CFG.core
                                                .getCivsAreAllied(
                                                   CFG.core
                                                      .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx))
                                                      .getPuppetOfCiv(),
                                                   tempAttackersCivID.get(0)
                                                )
                                             || CFG.core.getCiv(tempAttackersCivID.get(0)).getPuppetOfCiv()
                                                == CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx)
                                             || CFG.core
                                                .getCivsAreAllied(
                                                   CFG.core.getCiv(tempAttackersCivID.get(0)).getPuppetOfCiv(),
                                                   CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx)
                                                )
                                       )) {
                                       int tArmy = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0);
                                       int tArmyTrue = CFG.core
                                          .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                          .getArmyCivID1(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv());
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(0);
                                       CFG.core
                                          .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                          .updateArmy4(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(), 0);
                                       CFG.core
                                          .updateWarStatistics_ConqueredProvinces(
                                             tempWarID,
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx),
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                          );
                                       CFG.core
                                          .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                          .setCivId(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ixx), true);
                                       CFG.core
                                          .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                          .updateArmy4(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(), tArmyTrue);
                                       CFG.core
                                          .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                          .updateArmy4(this.currentMoveUnits.getCivID(0), tArmy);
                                       ownerChanged = true;
                                       if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                          this.updateInGame_ProvinceInfo();
                                       }
                                       break;
                                    }
                                 }
                              }

                              if (!ownerChanged) {
                                 CFG.core
                                    .updateWarStatistics_ConqueredProvinces(
                                       tempWarID, tempAttackersCivID.get(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                    );
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setCivId(tempAttackersCivID.get(0), true);
                                 if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                    this.updateInGame_ProvinceInfo();
                                 }
                              }
                           } else {
                              ix = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0);
                              int tArmyTrue = CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .getArmyCivID1(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv());
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(0);
                              CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .updateArmy4(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(), 0);
                              CFG.core
                                 .updateWarStatistics_ConqueredProvinces(
                                    tempWarID,
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                 );
                              CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .setCivId(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(), true);
                              CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .updateArmy4(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(), tArmyTrue);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(this.currentMoveUnits.getCivID(0), ix);
                              if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                 this.updateInGame_ProvinceInfo();
                              }
                           }
                        } else {
                           CFG.core
                              .updateWarStatistics_ConqueredProvinces(
                                 tempWarID, tempAttackersCivID.get(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                              );
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setCivId(tempAttackersCivID.get(0), true);
                           if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                              this.updateInGame_ProvinceInfo();
                           }
                        }
                     } else {
                        int tempDefendersArmyLeft = defendersArmy;

                        for (int ix = 0; ix < this.currentMoveUnits.getMoveUnitsSize(); ix++) {
                           CFG.core
                              .updateWarStatistics_Casualties(
                                 tempWarID,
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0),
                                 this.currentMoveUnits.getCivID(ix),
                                 this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits() > tempDefendersArmyLeft
                                    ? tempDefendersArmyLeft
                                    : this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits()
                              );

                           try {
                              Province_Save_GD var121 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                              var121.totalCasualtiesInProvince = var121.totalCasualtiesInProvince
                                 + Math.max(
                                    0,
                                    this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits() > tempDefendersArmyLeft
                                       ? tempDefendersArmyLeft
                                       : this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits()
                                 );
                           } catch (Exception var24) {
                           }

                           tempDefendersArmyLeft -= this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits();
                           if (tempDefendersArmyLeft < 0) {
                              tempDefendersArmyLeft = 0;
                           }
                        }

                        if (this.SHOW_REPORT) {
                           tempDefendersArmyLeft = defendersArmy;

                           for (int ix = 0; ix < this.currentMoveUnits.getMoveUnitsSize(); ix++) {
                              CFG.reportData.lAttackers_IDs.add(this.currentMoveUnits.getCivID(ix));
                              CFG.reportData.lAttackers_Armies.add(this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits());
                              CFG.reportData
                                 .lAttackers_Armies_Lost
                                 .add(
                                    this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits() > tempDefendersArmyLeft
                                       ? tempDefendersArmyLeft
                                       : this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits()
                                 );
                              tempDefendersArmyLeft -= this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits();
                              if (tempDefendersArmyLeft < 0) {
                                 tempDefendersArmyLeft = 0;
                              }
                           }
                        }

                        if (this.SAVE_REPORT) {
                           tempDefendersArmyLeft = defendersArmy;

                           for (int ix = 0; ix < this.currentMoveUnits.getMoveUnitsSize(); ix++) {
                              this.battleReportSave.lAttackers_IDs.add(this.currentMoveUnits.getCivID(ix));
                              this.battleReportSave.lAttackers_Armies.add(this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits());
                              this.battleReportSave
                                 .lAttackers_Armies_Lost
                                 .add(
                                    this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits() > tempDefendersArmyLeft
                                       ? tempDefendersArmyLeft
                                       : this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits()
                                 );
                              tempDefendersArmyLeft -= this.currentMoveUnits.getMoveUnits(ix).getNumberOfUnits();
                              if (tempDefendersArmyLeft < 0) {
                                 tempDefendersArmyLeft = 0;
                              }
                           }
                        }

                        this.armyRetreat(this.currentMoveUnits.getMoveUnits(0).getToProvID(), this.currentMoveUnits.getCivID(0), defendersArmy);
                        CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(attackersArmy - defendersArmy);
                        CFG.core
                           .getCiv(this.currentMoveUnits.getCivID(0))
                           .setNumberOfUnits(CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getNumberOfUnits() - defendersArmy);
                        if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv() > 0
                           && CFG.ideologiesMgr
                              .getIdeologyID(CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()).getIdeology())
                              .REVOLUTIONARY) {
                           if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv() != this.currentMoveUnits.getCivID(0)
                              && !CFG.core
                                 .getCivsAtWar(
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    this.currentMoveUnits.getCivID(0)
                                 )) {
                              int tArmy = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0);
                              int tArmyTrueOwner = CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .getArmyCivID1(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv());
                              CFG.core
                                 .updateWarStatistics_ConqueredProvinces(
                                    tempWarID,
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                 );
                              CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .setCivId(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(), true);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(tArmyTrueOwner);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(this.currentMoveUnits.getCivID(0), tArmy);
                              if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                 this.updateInGame_ProvinceInfo();
                              }
                           } else {
                              CFG.core
                                 .updateWarStatistics_ConqueredProvinces(
                                    tempWarID,
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                 );
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setCivId(this.currentMoveUnits.getCivID(0), true);
                              if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                 this.updateInGame_ProvinceInfo();
                              }
                           }
                        } else if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv() >= 1
                           && CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv() != this.currentMoveUnits.getCivID(0)) {
                           if (!CFG.core
                                 .getCivsAtWar(
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()
                                 )
                              || !CFG.core
                                    .getCivsAreAllied(
                                       this.currentMoveUnits.getCivID(0),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv()
                                    )
                                 && CFG.core
                                       .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv())
                                       .getPuppetOfCiv()
                                    != this.currentMoveUnits.getCivID(0)
                                 && !CFG.core
                                    .getCivsAreAllied(
                                       CFG.core
                                          .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv())
                                          .getPuppetOfCiv(),
                                       this.currentMoveUnits.getCivID(0)
                                    )
                                 && CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getPuppetOfCiv()
                                    != CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv()
                                 && !CFG.core
                                    .getCivsAreAllied(
                                       CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getPuppetOfCiv(),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv()
                                    )) {
                              boolean ownerChanged = false;

                              for (int ix = 0; ix < CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivsSize(); ix++) {
                                 if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix)
                                    == this.currentMoveUnits.getCivID(0)) {
                                    CFG.core
                                       .updateWarStatistics_ConqueredProvinces(
                                          tempWarID,
                                          this.currentMoveUnits.getCivID(0),
                                          CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                       );
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setCivId(this.currentMoveUnits.getCivID(0), true);
                                    ownerChanged = true;
                                    if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                       this.updateInGame_ProvinceInfo();
                                    }
                                    break;
                                 }
                              }

                              if (!ownerChanged) {
                                 for (int ix = 0; ix < CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivsSize(); ix++) {
                                    if (CFG.core
                                          .getCivsAtWar(
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix),
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()
                                          )
                                       && (
                                          CFG.core
                                                .getCivsAreAllied(
                                                   this.currentMoveUnits.getCivID(0),
                                                   CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix)
                                                )
                                             || CFG.core
                                                   .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix))
                                                   .getPuppetOfCiv()
                                                == this.currentMoveUnits.getCivID(0)
                                             || CFG.core
                                                .getCivsAreAllied(
                                                   CFG.core
                                                      .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix))
                                                      .getPuppetOfCiv(),
                                                   this.currentMoveUnits.getCivID(0)
                                                )
                                             || CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getPuppetOfCiv()
                                                == CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix)
                                             || CFG.core
                                                .getCivsAreAllied(
                                                   CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getPuppetOfCiv(),
                                                   CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix)
                                                )
                                       )) {
                                       int tArmy = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0);
                                       CFG.core
                                          .updateWarStatistics_ConqueredProvinces(
                                             tempWarID,
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix),
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                          );
                                       CFG.core
                                          .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                          .setCivId(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCores().getCivID(ix), true);
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(0);
                                       CFG.core
                                          .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                          .updateArmy4(this.currentMoveUnits.getCivID(0), tArmy);
                                       ownerChanged = true;
                                       if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                          this.updateInGame_ProvinceInfo();
                                       }
                                       break;
                                    }
                                 }
                              }

                              if (!ownerChanged) {
                                 CFG.core
                                    .updateWarStatistics_ConqueredProvinces(
                                       tempWarID,
                                       this.currentMoveUnits.getCivID(0),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                    );
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setCivId(this.currentMoveUnits.getCivID(0), true);
                                 if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                    this.updateInGame_ProvinceInfo();
                                 }
                              }
                           } else {
                              int tArmy = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0);
                              CFG.core
                                 .updateWarStatistics_ConqueredProvinces(
                                    tempWarID,
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                                 );
                              CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 .setCivId(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getTrueOwnerOfProv(), true);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(0);
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(this.currentMoveUnits.getCivID(0), tArmy);
                              if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                                 this.updateInGame_ProvinceInfo();
                              }
                           }
                        } else {
                           CFG.core
                              .updateWarStatistics_ConqueredProvinces(
                                 tempWarID,
                                 this.currentMoveUnits.getCivID(0),
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)
                              );
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setCivId(this.currentMoveUnits.getCivID(0), true);
                           if (this.currentMoveUnits.getMoveUnits(0).getToProvID() == CFG.core.getActiveProvID()) {
                              this.updateInGame_ProvinceInfo();
                           }
                        }
                     }
                  } else {
                     if (this.SHOW_REPORT) {
                        CFG.reportData.attackersWon = false;
                     }

                     if (this.SAVE_REPORT) {
                        this.battleReportSave.attackersWon = false;
                     }

                     CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).setWasAttacked(GameValues.gvAiProvince.PROVINCE_WAS_ATTACKED_TURNS);
                     int attackersArmy = tempNumOfUnits;
                     int defendersArmy = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits(this.currentMoveUnits.getMoveUnits(0).getToProvID());
                     int numOfDefenders = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefenders(this.currentMoveUnits.getMoveUnits(0).getToProvID());
                     attackersArmy = (int)Math.ceil(
                        attackersArmy
                           * (
                              1.0F
                                 - this.turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                 + this.turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           )
                     );

                     for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
                        CFG.core
                           .updateWarStatistics_Casualties(
                              tempWarID,
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0),
                              this.currentMoveUnits.getCivID(i),
                              this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits()
                           );

                        try {
                           Province_Save_GD var122 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                           var122.totalCasualtiesInProvince = var122.totalCasualtiesInProvince + this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits();
                        } catch (Exception var23) {
                        }

                        if (this.SHOW_REPORT) {
                           CFG.reportData.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                           CFG.reportData.lAttackers_Armies.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                           CFG.reportData.lAttackers_Armies_Lost.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                        }

                        if (this.SAVE_REPORT) {
                           this.battleReportSave.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                           this.battleReportSave.lAttackers_Armies.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                           this.battleReportSave.lAttackers_Armies_Lost.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                        }

                        this.armyRetreat(
                           this.currentMoveUnits.getMoveUnits(i).getToProvID(),
                           this.currentMoveUnits.getCivID(i),
                           this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits()
                        );
                        CFG.core
                           .getProv(this.currentMoveUnits.getMoveUnits(i).getFromProviID())
                           .updateArmy4(
                              this.currentMoveUnits.getCivID(i),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(i).getFromProviID()).getArmyCivID1(this.currentMoveUnits.getCivID(i))
                                 - this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits()
                           );
                        CFG.core
                           .getCiv(this.currentMoveUnits.getCivID(i))
                           .setNumberOfUnits(
                              CFG.core.getCiv(this.currentMoveUnits.getCivID(i)).getNumberOfUnits() - this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits()
                           );
                     }

                     if (numOfDefenders > 1) {
                        CFG.core
                           .updateWarStatistics_Casualties(
                              tempWarID,
                              this.currentMoveUnits.getCivID(0),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0),
                              (int)Math.ceil(
                                 (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0) / defendersArmy * attackersArmy
                              )
                           );

                        try {
                           Province_Save_GD var123 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                           var123.totalCasualtiesInProvince = var123.totalCasualtiesInProvince
                              + (int)Math.ceil(
                                 (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0) / defendersArmy * attackersArmy
                              );
                        } catch (Exception var22) {
                        }

                        if (this.SHOW_REPORT) {
                           CFG.reportData.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0));
                           CFG.reportData.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0));
                           CFG.reportData
                              .lDefenders_ArmiesLost
                              .add(
                                 (int)Math.ceil(
                                    (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0) / defendersArmy * attackersArmy
                                 )
                              );
                        }

                        if (this.SAVE_REPORT) {
                           this.battleReportSave.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0));
                           this.battleReportSave.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0));
                           this.battleReportSave
                              .lDefenders_ArmiesLost
                              .add(
                                 (int)Math.ceil(
                                    (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0) / defendersArmy * attackersArmy
                                 )
                              );
                        }

                        this.armyRetreat(
                           this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0),
                           (int)Math.ceil(
                              (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0) / defendersArmy * attackersArmy
                           )
                        );
                        CFG.core
                           .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           .updateArmy4(
                              (int)(
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0)
                                    - Math.ceil(
                                       (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0)
                                          / defendersArmy
                                          * attackersArmy
                                    )
                              )
                           );
                        CFG.core
                           .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0))
                           .setNumberOfUnits(
                              CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(0)).getNumberOfUnits()
                                 - (int)Math.ceil(
                                    (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0) / defendersArmy * attackersArmy
                                 )
                           );
                        List<Integer> tempIDs = new ArrayList<>();
                        List<Integer> tempArmies = new ArrayList<>();
                        List<Integer> tempArmies_Lost = new ArrayList<>();

                        for (int i = 1; i < CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize(); i++) {
                           if (this.turnMoves_MoveCurrentArmy_Attack_NumOfDefendingUnits_IsDefender(
                              this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)
                           )) {
                              if ((int)CFG.core
                                       .getCivRelationOfCivB(
                                          this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)
                                       )
                                    != GameValues.gvDiplomacy.RELATION_AT_WAR
                                 && !CFG.core
                                    .isAlly(
                                       this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)
                                    )) {
                                 CFG.core
                                    .declareWar(
                                       this.currentMoveUnits.getCivID(0),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                       false
                                    );
                              }

                              CFG.core
                                 .updateWarStatistics_Casualties(
                                    tempWarID,
                                    this.currentMoveUnits.getCivID(0),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                    (int)Math.floor(
                                       (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                          / defendersArmy
                                          * attackersArmy
                                    )
                                 );

                              try {
                                 Province_Save_GD var124 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                                 var124.totalCasualtiesInProvince = var124.totalCasualtiesInProvince
                                    + (int)Math.floor(
                                       (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                          / defendersArmy
                                          * attackersArmy
                                    );
                              } catch (Exception var21) {
                              }

                              if (this.SHOW_REPORT) {
                                 CFG.reportData.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                                 CFG.reportData.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                                 CFG.reportData
                                    .lDefenders_ArmiesLost
                                    .add(
                                       (int)Math.floor(
                                          (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                             / defendersArmy
                                             * attackersArmy
                                       )
                                    );
                              }

                              if (this.SAVE_REPORT) {
                                 this.battleReportSave.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                                 this.battleReportSave
                                    .lDefenders_Armies
                                    .add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                                 this.battleReportSave
                                    .lDefenders_ArmiesLost
                                    .add(
                                       (int)Math.floor(
                                          (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                             / defendersArmy
                                             * attackersArmy
                                       )
                                    );
                              }

                              tempIDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                              tempArmies.add(
                                 (int)(
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                       - Math.floor(
                                          (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                             / defendersArmy
                                             * attackersArmy
                                       )
                                 )
                              );
                              tempArmies_Lost.add(
                                 (int)Math.floor(
                                    (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i) / defendersArmy * attackersArmy
                                 )
                              );
                           }
                        }

                        for (int i = 0; i < tempIDs.size(); i++) {
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).updateArmy4(tempIDs.get(i), tempArmies.get(i));
                           CFG.core.getCiv(tempIDs.get(i)).setNumberOfUnits(CFG.core.getCiv(tempIDs.get(i)).getNumberOfUnits() - tempArmies_Lost.get(i));
                        }

                        try {
                           for (int i = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize() - 1; i >= 1; i--) {
                              if (this.turnMoves_MoveCurrentArmy_Attack_NumOfDefendingUnits_IsDefender(
                                 this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)
                              )) {
                                 if ((int)CFG.core
                                          .getCivRelationOfCivB(
                                             this.currentMoveUnits.getCivID(0),
                                             CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)
                                          )
                                       != GameValues.gvDiplomacy.RELATION_AT_WAR
                                    && !CFG.core
                                       .isAlly(
                                          this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)
                                       )) {
                                    CFG.core
                                       .declareWar(
                                          this.currentMoveUnits.getCivID(0),
                                          CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                          false
                                       );
                                 }

                                 CFG.core
                                    .updateWarStatistics_Casualties(
                                       tempWarID,
                                       this.currentMoveUnits.getCivID(0),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                       (int)Math.floor(
                                          (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                             / defendersArmy
                                             * attackersArmy
                                       )
                                    );

                                 try {
                                    Province_Save_GD var125 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                                    var125.totalCasualtiesInProvince = var125.totalCasualtiesInProvince
                                       + (int)Math.floor(
                                          (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                             / defendersArmy
                                             * attackersArmy
                                       );
                                 } catch (Exception var20) {
                                 }

                                 if (this.SHOW_REPORT) {
                                    CFG.reportData.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                                    CFG.reportData.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                                    CFG.reportData
                                       .lDefenders_ArmiesLost
                                       .add(
                                          (int)Math.floor(
                                             (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                                / defendersArmy
                                                * attackersArmy
                                          )
                                       );
                                 }

                                 if (this.SAVE_REPORT) {
                                    this.battleReportSave.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                                    this.battleReportSave
                                       .lDefenders_Armies
                                       .add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                                    this.battleReportSave
                                       .lDefenders_ArmiesLost
                                       .add(
                                          (int)Math.floor(
                                             (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                                / defendersArmy
                                                * attackersArmy
                                          )
                                       );
                                 }

                                 this.armyRetreat(
                                    this.currentMoveUnits.getMoveUnits(0).getToProvID(),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                    (int)Math.floor(
                                       (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                          / defendersArmy
                                          * attackersArmy
                                    )
                                 );
                                 CFG.core
                                    .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                                    .updateArmy4(
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                       (int)(
                                          CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                             - Math.floor(
                                                (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                                   / defendersArmy
                                                   * attackersArmy
                                             )
                                       )
                                    );
                                 CFG.core
                                    .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))
                                    .setNumberOfUnits(
                                       CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)).getNumberOfUnits()
                                          - (int)Math.floor(
                                             (float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                                / defendersArmy
                                                * attackersArmy
                                          )
                                    );
                              }
                           }
                        } catch (Exception exr) {
                           CFG.exceptionStack(exr);
                        }
                     } else {
                        CFG.core
                           .updateWarStatistics_Casualties(
                              tempWarID,
                              this.currentMoveUnits.getCivID(0),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(),
                              attackersArmy
                           );

                        try {
                           CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD.totalCasualtiesInProvince += attackersArmy;
                        } catch (Exception var19) {
                        }

                        if (this.SHOW_REPORT) {
                           CFG.reportData.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId());
                           CFG.reportData.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0));
                           CFG.reportData.lDefenders_ArmiesLost.add(attackersArmy);
                        }

                        if (this.SAVE_REPORT) {
                           this.battleReportSave.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId());
                           this.battleReportSave.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0));
                           this.battleReportSave.lDefenders_ArmiesLost.add(attackersArmy);
                        }

                        CFG.core
                           .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           .updateArmy4(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(0) - attackersArmy);
                        CFG.core
                           .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId())
                           .setNumberOfUnits(
                              CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId()).getNumberOfUnits()
                                 - attackersArmy
                           );
                     }
                  }

                  if (this.SHOW_REPORT) {
                     if (CFG.reportData.getAttackersArmy() > 0 && CFG.reportData.getDefendersArmy() > 0) {
                        CFG.menus.rebuildInGame_Report();
                     }

                     this.SHOW_REPORT = false;
                  }

                  if (this.SAVE_REPORT) {
                     this.battleReports.add(this.battleReportSave);
                     this.battleReportSave = new Report_Data();
                     this.SAVE_REPORT = false;
                  }

                  if (this.iPlayerAttack_ShowArmyInProvinceID >= 0 && this.iPlayerAttack_ShowArmyInProvinceID < CFG.core.getProvinSize()) {
                     CFG.core.getProv(this.iPlayerAttack_ShowArmyInProvinceID).updateFogOfWar(CFG.PLAYER_TURN_ID);
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            } else {
               for (int i = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize() - 1; i > 0; i--) {
                  if (CFG.core
                     .getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))) {
                     int losses = Math.min(
                        CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i),
                        this.currentMoveUnits.getMoveUnits_TotalNumOfUnits()
                     );
                     if (losses > 0) {
                        int tWarID = CFG.core
                           .getWarID(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                        int tempArmy = Math.min(losses, CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                        if (tWarID >= 0) {
                           try {
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD.totalCasualtiesInProvince += tempArmy;
                              CFG.core
                                 .getWar(tWarID)
                                 .addCasualties(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i), tempArmy);
                           } catch (Exception var29) {
                           }
                        }

                        CFG.core
                           .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           .updateArmy4(
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i) - losses
                           );

                        for (int j = 0; j < this.currentMoveUnits.getMoveUnitsSize(); j++) {
                           if (this.currentMoveUnits.getMoveUnits(j).getNumberOfUnits() > 0) {
                              tempArmy = Math.min(this.currentMoveUnits.getMoveUnits(j).getNumberOfUnits(), losses);
                              if (tWarID >= 0) {
                                 CFG.core.getWar(tWarID).addCasualties(this.currentMoveUnits.getCivID(j), tempArmy);
                              }

                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(j).getToProvID()).provGD.totalCasualtiesInProvince += tempArmy;
                              this.currentMoveUnits
                                 .getMoveUnits(j)
                                 .setNumberOfUnits(Math.max(this.currentMoveUnits.getMoveUnits(j).getNumberOfUnits() - losses, 0));
                              CFG.core
                                 .getProv(this.currentMoveUnits.getMoveUnits(j).getFromProviID())
                                 .updateArmy4(
                                    this.currentMoveUnits.getCivID(j),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(j).getFromProviID()).getArmyCivID1(this.currentMoveUnits.getCivID(j))
                                       - losses
                                 );
                              losses -= tempArmy;
                              if (losses <= 0) {
                                 break;
                              }
                           }
                        }
                     }
                  }
               }

               this.turnMoves_MoveCurrentArmy_JustMove();
            }
         } else if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getSeaProv()
            && CFG.core.getSeaProvinceAttack(this.currentMoveUnits.getCivID(0), this.currentMoveUnits.getMoveUnits(0).getToProvID())) {
            try {
               if (this.SHOW_REPORT) {
                  CFG.reportData = new Report_Data();
                  CFG.reportData.iBattleOfProvinceID = this.currentMoveUnits.getMoveUnits(0).getToProvID();
               }

               if (this.SAVE_REPORT) {
                  this.battleReportSave = new Report_Data();
                  this.battleReportSave.iBattleOfProvinceID = this.currentMoveUnits.getMoveUnits(0).getToProvID();
               }

               int tempNumOfUnits = 0;

               for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
                  tempNumOfUnits += this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits();
               }

               if (this.SHOW_REPORT) {
                  CFG.reportData.iPopulationLosses = 0;
                  CFG.reportData.iEconomyLosses = 0;
               }

               if (this.SAVE_REPORT) {
                  this.battleReportSave.iPopulationLosses = 0;
                  this.battleReportSave.iEconomyLosses = 0;
               }

               int tempWarID = CFG.core
                  .getWarID(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId());
               if (this.turnMoves_MoveCurrentArmy_AttackResult_SEA(
                  this.currentMoveUnits.getMoveUnits(0).getToProvID(), tempNumOfUnits, this.currentMoveUnits.getCivID(0)
               )) {
                  int defendersArmy = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_SEA(
                     this.currentMoveUnits.getMoveUnits(0).getToProvID(), this.currentMoveUnits.getCivID(0)
                  );
                  int attackersArmy = this.currentMoveUnits.getMoveUnits(0).getNumberOfUnits();
                  if (this.SHOW_REPORT) {
                     CFG.reportData.attackersWon = true;
                     CFG.SFXManager.playSound(CFG.SFXManager.playMoveArmy());
                  }

                  if (this.SAVE_REPORT) {
                     this.battleReportSave.attackersWon = true;
                  }

                  for (int i = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize() - 1; i >= 1; i--) {
                     if (CFG.core
                        .getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))) {
                        if (this.SHOW_REPORT) {
                           tempWarID = CFG.core
                              .getWarID(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                           if (tempWarID >= 0) {
                              CFG.core
                                 .updateWarStatistics_Casualties(
                                    tempWarID,
                                    this.currentMoveUnits.getCivID(0),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                 );
                              CFG.core
                                 .updateWarStatistics_Casualties(
                                    tempWarID,
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                    this.currentMoveUnits.getCivID(0),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                 );
                           }

                           try {
                              Province_Save_GD var10000 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                              var10000.totalCasualtiesInProvince = var10000.totalCasualtiesInProvince
                                 + CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i);
                           } catch (Exception var18) {
                           }

                           CFG.reportData.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                           CFG.reportData.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                           CFG.reportData.lDefenders_ArmiesLost.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                        }

                        if (this.SAVE_REPORT) {
                           if (!this.SHOW_REPORT) {
                              tempWarID = CFG.core
                                 .getWarID(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                              if (tempWarID >= 0) {
                                 CFG.core
                                    .updateWarStatistics_Casualties(
                                       tempWarID,
                                       this.currentMoveUnits.getCivID(0),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                    );
                                 CFG.core
                                    .updateWarStatistics_Casualties(
                                       tempWarID,
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                       this.currentMoveUnits.getCivID(0),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                                    );
                              }

                              try {
                                 Province_Save_GD var112 = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD;
                                 var112.totalCasualtiesInProvince = var112.totalCasualtiesInProvince
                                    + CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i);
                              } catch (Exception var17) {
                              }
                           }

                           this.battleReportSave.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                           this.battleReportSave.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                           this.battleReportSave.lDefenders_ArmiesLost.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                        }

                        CFG.core
                           .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))
                           .setNumberOfUnits(
                              CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)).getNumberOfUnits()
                                 - CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i)
                           );
                        CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).removeArmy_ID(i);
                     }
                  }

                  if (this.SHOW_REPORT) {
                     int var54 = defendersArmy;

                     for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
                        CFG.reportData.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                        CFG.reportData.lAttackers_Armies.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                        CFG.reportData
                           .lAttackers_Armies_Lost
                           .add(
                              this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits() > var54
                                 ? var54
                                 : this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits()
                           );
                        var54 -= this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits();
                        if (var54 < 0) {
                           var54 = 0;
                        }
                     }
                  }

                  if (this.SAVE_REPORT) {
                     int var55 = defendersArmy;

                     for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
                        this.battleReportSave.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                        this.battleReportSave.lAttackers_Armies.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                        this.battleReportSave
                           .lAttackers_Armies_Lost
                           .add(
                              this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits() > var55
                                 ? var55
                                 : this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits()
                           );
                        var55 -= this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits();
                        if (var55 < 0) {
                           var55 = 0;
                        }
                     }
                  }

                  CFG.core
                     .getProv(this.currentMoveUnits.getMoveUnits(0).getFromProviID())
                     .updateArmy4(
                        this.currentMoveUnits.getCivID(0),
                        CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getFromProviID()).getArmyCivID1(this.currentMoveUnits.getCivID(0))
                           - this.currentMoveUnits.getMoveUnits(0).getNumberOfUnits()
                     );
                  CFG.core
                     .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                     .updateArmy4(this.currentMoveUnits.getCivID(0), attackersArmy - defendersArmy);
                  CFG.core
                     .getCiv(this.currentMoveUnits.getCivID(0))
                     .setNumberOfUnits(CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getNumberOfUnits() - defendersArmy);
               } else {
                  int defendersArmy = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_SEA(
                     this.currentMoveUnits.getMoveUnits(0).getToProvID(), this.currentMoveUnits.getCivID(0)
                  );
                  int attackersArmy = this.currentMoveUnits.getMoveUnits(0).getNumberOfUnits();
                  if (this.SHOW_REPORT) {
                     CFG.reportData.attackersWon = false;
                     CFG.SFXManager.playSound(CFG.SFXManager.playMoveArmy());
                  }

                  if (this.SAVE_REPORT) {
                     this.battleReportSave.attackersWon = false;
                  }

                  int tempDefendersArmyLeft = attackersArmy;
                  boolean firstCeil = true;

                  for (int i = CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivsSize() - 1; i >= 1; i--) {
                     if (CFG.core
                        .getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))) {
                        float tempCurrentLosses = attackersArmy
                           * ((float)CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i) / defendersArmy);
                        int currentLosses = (int)(firstCeil ? Math.ceil(tempCurrentLosses) : Math.floor(tempCurrentLosses));
                        firstCeil = false;
                        if (this.SHOW_REPORT) {
                           tempWarID = CFG.core
                              .getWarID(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                           if (tempWarID >= 0) {
                              CFG.core
                                 .updateWarStatistics_Casualties(
                                    tempWarID,
                                    this.currentMoveUnits.getCivID(0),
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                    currentLosses
                                 );
                              CFG.core
                                 .updateWarStatistics_Casualties(
                                    tempWarID,
                                    CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                    this.currentMoveUnits.getCivID(0),
                                    currentLosses
                                 );
                           }

                           try {
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD.totalCasualtiesInProvince += currentLosses;
                           } catch (Exception var16) {
                           }

                           CFG.reportData.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                           CFG.reportData.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                           CFG.reportData.lDefenders_ArmiesLost.add(currentLosses);
                        }

                        if (this.SAVE_REPORT) {
                           if (!this.SHOW_REPORT) {
                              tempWarID = CFG.core
                                 .getWarID(this.currentMoveUnits.getCivID(0), CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                              if (tempWarID >= 0) {
                                 CFG.core
                                    .updateWarStatistics_Casualties(
                                       tempWarID,
                                       this.currentMoveUnits.getCivID(0),
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                       currentLosses
                                    );
                                 CFG.core
                                    .updateWarStatistics_Casualties(
                                       tempWarID,
                                       CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                                       this.currentMoveUnits.getCivID(0),
                                       currentLosses
                                    );
                              }

                              try {
                                 CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).provGD.totalCasualtiesInProvince += currentLosses;
                              } catch (Exception var15) {
                              }
                           }

                           this.battleReportSave.lDefenders_IDs.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i));
                           this.battleReportSave.lDefenders_Armies.add(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i));
                           this.battleReportSave.lDefenders_ArmiesLost.add(currentLosses);
                        }

                        CFG.core
                           .getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i))
                           .setNumberOfUnits(
                              CFG.core.getCiv(CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i)).getNumberOfUnits()
                                 - currentLosses
                           );
                        CFG.core
                           .getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID())
                           .updateArmy4(
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getCivId(i),
                              CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getToProvID()).getArmyID(i) - currentLosses
                           );
                        tempDefendersArmyLeft -= currentLosses;
                        if (tempDefendersArmyLeft < 0) {
                           tempDefendersArmyLeft = 0;
                        }
                     }
                  }

                  if (this.SHOW_REPORT) {
                     tempDefendersArmyLeft = defendersArmy;

                     for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
                        CFG.reportData.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                        CFG.reportData.lAttackers_Armies.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                        CFG.reportData.lAttackers_Armies_Lost.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                        tempDefendersArmyLeft -= this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits();
                        if (tempDefendersArmyLeft < 0) {
                           tempDefendersArmyLeft = 0;
                        }
                     }
                  }

                  if (this.SAVE_REPORT) {
                     tempDefendersArmyLeft = defendersArmy;

                     for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
                        this.battleReportSave.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                        this.battleReportSave.lAttackers_Armies.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                        this.battleReportSave.lAttackers_Armies_Lost.add(this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits());
                        tempDefendersArmyLeft -= this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits();
                        if (tempDefendersArmyLeft < 0) {
                           tempDefendersArmyLeft = 0;
                        }
                     }
                  }

                  CFG.core
                     .getProv(this.currentMoveUnits.getMoveUnits(0).getFromProviID())
                     .updateArmy4(
                        this.currentMoveUnits.getCivID(0),
                        CFG.core.getProv(this.currentMoveUnits.getMoveUnits(0).getFromProviID()).getArmyCivID1(this.currentMoveUnits.getCivID(0))
                           - this.currentMoveUnits.getMoveUnits(0).getNumberOfUnits()
                     );
                  CFG.core
                     .getCiv(this.currentMoveUnits.getCivID(0))
                     .setNumberOfUnits(CFG.core.getCiv(this.currentMoveUnits.getCivID(0)).getNumberOfUnits() - attackersArmy);
               }

               if (this.SHOW_REPORT) {
                  if (CFG.reportData.getAttackersArmy() > 0 && CFG.reportData.getDefendersArmy() > 0) {
                     CFG.menus.rebuildInGame_Report();
                  }

                  this.SHOW_REPORT = false;
               }

               if (this.SAVE_REPORT) {
                  this.battleReports.add(this.battleReportSave);
                  this.battleReportSave = new Report_Data();
                  this.SAVE_REPORT = false;
               }

               if (this.iPlayerAttack_ShowArmyInProvinceID >= 0 && this.iPlayerAttack_ShowArmyInProvinceID < CFG.core.getProvinSize()) {
                  CFG.core.getProv(this.iPlayerAttack_ShowArmyInProvinceID).updateFogOfWar(CFG.PLAYER_TURN_ID);
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         } else {
            try {
               this.turnMoves_MoveCurrentArmy_JustMove();
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         this.currentMoveUnits = null;
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError exr) {
         CFG.exceptionStack(exr);
      }
   }

   private final void rollDices() {
      this.diceAggressors = CFG.oR.nextInt(725) % GameValues.gvDices.DICE_AGGRESSOR_RANDOM + 1 + GameValues.gvDices.DICE_AGGRESSOR_BASE;
      this.diceDefenders = CFG.oR.nextInt(600) % GameValues.gvDices.DICE_DEFENDER_RANDOM + 1 + GameValues.gvDices.DICE_DEFENDER_BASE;
   }

   public final float diceRollBonus(boolean defenders) {
      int tDifference = defenders ? this.diceDefenders - this.diceAggressors : this.diceAggressors - this.diceDefenders;
      return tDifference > 0 ? GameValues.gvDices.DICE_ROLL_BONUS * tDifference : 0.0F;
   }

   public static int getMaxDiplomacyPoints(int civID) {
      return (int)(
         GameValues.gvDiplomacyPoints.MAX_DIPLOMACY_POINTS
            + GameValues.gvDiplomacyPoints.MAX_DIPLOMACY_POINTS
               * CFG.core.getCiv(civID).getTechLevel()
               * GameValues.gvDiplomacy.MAX_DIPLOMACY_POINTS_TECHNOLOGY_MODIFIER_EXTRA
      );
   }

   private final boolean turnMoves_MoveCurrentArmy_AttackResult(int toProvinceID, int numOfAttackers) {
      int numOfDefenders = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits(toProvinceID);
      float fDefensiveArmyModifiers = 1.0F;
      float fOffensiveArmyModifiers = 1.0F;
      fDefensiveArmyModifiers += this.turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(toProvinceID);
      fOffensiveArmyModifiers += this.turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(toProvinceID);
      if (fDefensiveArmyModifiers < 0.01F) {
         fDefensiveArmyModifiers = 0.01F;
      }

      if (fOffensiveArmyModifiers < 0.01F) {
         fOffensiveArmyModifiers = 0.01F;
      }

      return numOfAttackers * fOffensiveArmyModifiers > numOfDefenders * fDefensiveArmyModifiers;
   }

   private final boolean turnMoves_MoveCurrentArmy_AttackResult_SEA(int toProvinceID, int numOfAttackers, int attackersCivID) {
      int numOfDefenders = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_SEA(toProvinceID, attackersCivID);
      return numOfAttackers > numOfDefenders;
   }

   private final int turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits(int toProvinceID) {
      int numOfDefenders = CFG.core.getProv(toProvinceID).getArmyID(0);

      for (int i = 1; i < CFG.core.getProv(toProvinceID).getCivsSize(); i++) {
         if (this.turnMoves_MoveCurrentArmy_Attack_NumOfDefendingUnits_IsDefender(toProvinceID, CFG.core.getProv(toProvinceID).getCivId(i))) {
            numOfDefenders += CFG.core.getProv(toProvinceID).getArmyID(i);
         }
      }

      return numOfDefenders;
   }

   private final int turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_SEA(int toProvinceID, int attackersCivID) {
      int numOfDefenders = 0;

      for (int i = 1; i < CFG.core.getProv(toProvinceID).getCivsSize(); i++) {
         if (CFG.core.getCivsAtWar(CFG.core.getProv(toProvinceID).getCivId(i), attackersCivID)) {
            numOfDefenders += CFG.core.getProv(toProvinceID).getArmyID(i);
         }
      }

      return numOfDefenders;
   }

   private final int turnMoves_MoveCurrentArmy_Attack_NumOfDefenders(int toProvinceID) {
      int numOfDefenders = 1;

      for (int i = 1; i < CFG.core.getProv(toProvinceID).getCivsSize(); i++) {
         if (this.turnMoves_MoveCurrentArmy_Attack_NumOfDefendingUnits_IsDefender(toProvinceID, CFG.core.getProv(toProvinceID).getCivId(i))) {
            numOfDefenders++;
         }
      }

      return numOfDefenders;
   }

   private final boolean turnMoves_MoveCurrentArmy_Attack_NumOfDefendingUnits_IsDefender(int toProvinceID, int nCivID) {
      return CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId(0)).getAlliance() > 0
         && CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId(0)).getAlliance() == CFG.core.getCiv(nCivID).getAlliance();
   }

   public final float getDefenseBonusFromTechnology(int nCivID) {
      return nCivID > 0
         ? Math.min(
               CFG.core.getCiv(nCivID).getTechLevel() * CFG.TECHNOLOGY_LEVEL_BONUS_ARMY_DEFENSE, GameValues.gvBattle.TECHNOLOGY_LEVEL_BONUS_ARMY_DEFENSE_LIMIT
            )
            + this.getDefenseBonusFromMilitaryExpertise(nCivID)
         : 0.0F;
   }

   public final float getDefenseBonusFromMilitaryExpertise(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.armyExpertiseDefense * GameValues.gvMilitary.MILITARY_EXPERTISE_DEFENSE_PER_POINT;
   }

   public final void checkMessagesPauseRTS() {
      if (!CFG.SPECTATOR_MODE) {
         for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize(); i++) {
            if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).willPauseTheGame
               || CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).requestsResponse) {
               CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).willPauseTheGame = false;
               if (!RTS.PAUSE) {
                  RTS.pauseUnpause();
                  return;
               }
            }
         }
      }
   }

   public final void nextTurn() {
      this.resetTurnData();
      this.hideAllViews();
      switch (this.activeTurnAction) {
         case INPUT_ORDERS:
            CFG.core.resetLastActiveProvince();
            if (CFG.core.getPlayersSize() == 1) {
               this.updatePlayerData();
               this.endOfInputOrders();
            } else {
               this.inputOrders();
            }

            return;
         case LOAD_AI_RTO:
            CFG.menus.updateInGameRTO(false);
            this.turnMoves();
            return;
         case TURN_ACTIONS:
            this.turnMoves();
            return;
         case LOADING_NEXT_TURN:
            this.startNewTurn_End();
            return;
      }
   }

   private final void endOfInputOrders() {
      this.aA();
      CFG.menus.getInGameProvInfo().getMenuElem(0).setClickable(false);
      this.activeTurnAction = GameAction.TurnStates.LOAD_AI_RTO;
      if (this.getNumOfPlayersInGame() > 1) {
         CFG.menus.updateInGame_Top_All_NextTurnActions(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      }

      this.eRTO_START = 0;
      this.eRTO_START2 = 0;
      this.eRTO_START3 = 0;
      CFG.core.getRTO().buildRandomOrder();
      CFG.menus.updateInGameRTO(true);
      if (!CFG.getIsDesktop()) {
         Actions.runRevolts();
      }

      if (GameValues.gvInGame.USE_NEW_TREAD_TURN_ACTION) {
         this.turnThreadActions.triggerTurn();
      } else {
         this.actions = new Actions();
         this.actions.start();
      }
   }

   public final void startNewTurn() {
      try {
         Menu_InGame_2.TIME_CONTINUE = -1L;
         CFG.menus.getInGameProvInfo().getMenuElem(0).setClickable(false);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      if (CFG.isAndroid()) {
         try {
            NewTurn.doAction();
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         this.startNewTurn_End();
      } else {
         this.activeTurnAction = GameAction.TurnStates.LOADING_NEXT_TURN;
         if (GameValues.gvInGame.USE_NEW_TREAD_TURN_ACTION) {
            this.turnThreadNewTurn.triggerTurn();
         } else {
            this.newTurnT = new NewTurn();
            this.newTurnT.start();
         }
      }
   }

   public final void startNewTurn_End() {
      try {
         CFG.PLAYER_TURN_ID = 0;
         CFG.gameAction.loadActivePlayerData();
         this.updatePosOfMap_NewTurn = false;
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         if (CFG.getIsDesktop()) {
            if (GameCalendar.TURNID % GameValues.gvInGame.REBUILD_MINIMAP_EVERY_X_TURNS == 0) {
               CFG.map.getMpB().disposeMinimapOfCivilizations();
            }
         } else if (GameCalendar.TURNID % GameValues.gvInGame.REBUILD_MINIMAP_EVERY_X_TURNS_MOBILE == 0) {
            CFG.map.getMpB().disposeMinimapOfCivilizations();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         CFG.menus.getInGameProvInfo().getMenuElem(0).setTextE(CFG.lang.get("NextTurn"));
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      SKIP_ALL_COMBAT_MOVEMENT_ONCE = false;

      try {
         CFG.menus.getInGameProvInfo().getMenuElem(0).setClickable(true);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      CFG.gameAction.setActiveTurnState(GameAction.TurnStates.INPUT_ORDERS);
      Render.updateDrawMoveUnits();
      CFG.core.updateDrawMoveUnitsArmy();
      Menu_InGame_Messages.START_ANIMATION = true;

      try {
         if (GameCalendar.TURNID % 10000 == 1992 && !CFG.SPECTATOR_MODE) {
            CFG.SFXManager.playSound(SFXManager.SFX_CROW);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         Render.updateRenderer();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      CFG.core.checkProvinceActionMenu();
      CFG.core.runAgeOfChaos();
      CFG.map.getTouchMgr().ueExA();
   }

   public final int moveArmyModifiers_Defenders(int fromProvinceID, int toProvinceID) {
      try {
         Province provinceFrom = CFG.core.getProv(fromProvinceID);
         Province provinceTo = CFG.core.getProv(toProvinceID);
         if (provinceFrom.getCivId() != provinceTo.getCivId()
            && provinceFrom.getCivId() != CFG.core.getCiv(provinceTo.getCivId()).getPuppetOfCiv()
            && CFG.core.getCiv(provinceFrom.getCivId()).getPuppetOfCiv() != provinceTo.getCivId()
            && CFG.core.getMilitaryAccess(provinceFrom.getCivId(), provinceTo.getCivId()) <= 0
            && (
               CFG.core.getCiv(provinceFrom.getCivId()).getAlliance() <= 0
                  || CFG.core.getCiv(provinceFrom.getCivId()).getAlliance() != CFG.core.getCiv(provinceTo.getCivId()).getAlliance()
            )) {
            float fOut = CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(provinceTo.getCivId()).getIdeology()).DEFENSE_BONUS / 100.0F;
            fOut += this.getDefenseBonusFromTechnology(provinceTo.getCivId()) / 100.0F;
            if (provinceTo.isCapital()) {
               fOut += GameValues.gvCapital.BONUS_CAPITAL_DEFENSE / 100.0F;
            }

            fOut += BuildingsManager.getFort_DefenseBonus(provinceTo.getLvlOfFort()) / 100.0F;
            fOut += BuildingsManager.getTower_DefenseBonus(provinceTo.getLvlOfWatchTower()) / 100.0F;
            fOut += CFG.terrainTypesManager.getDefense(provinceTo.getTerrainTypeID());
            fOut += CFG.core.getCiv(provinceTo.getCivId()).getModifier_DefenseBonus();
            if (provinceTo.getIsNotSuppliedForXTurns() > 0) {
               fOut -= this.getDefenseBonusLossPerTurnForNotSuppliedProvince(toProvinceID);
            }

            return (int)(fOut * 100.0F);
         } else {
            return 0;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return 0;
      }
   }

   public final List<MEHover_2E> getMoveArmyModifiers_Defenders_Hover(int fromProvinceID, int toProvinceID) {
      List<MEHover_2E> nElements = new ArrayList<>();
      List<ME_Hover_2Type> nData = new ArrayList<>();

      try {
         if (CFG.core.getProv(fromProvinceID).getCivId() != CFG.core.getProv(toProvinceID).getCivId()
            && CFG.core.getProv(fromProvinceID).getCivId() != CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getPuppetOfCiv()
            && CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getPuppetOfCiv() != CFG.core.getProv(toProvinceID).getCivId()
            && CFG.core.getMilitaryAccess(CFG.core.getProv(fromProvinceID).getCivId(), CFG.core.getProv(toProvinceID).getCivId()) <= 0
            && (
               CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getAlliance() <= 0
                  || CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getAlliance()
                     != CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getAlliance()
            )) {
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("BaseValue") + ": "));
            nData.add(
               new ME_Hover_2Type_Text(
                  "+" + CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getIdeology()).DEFENSE_BONUS + "%",
                  CFG.COLOR_POSITIVE
               )
            );
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            if (CFG.core.getProv(toProvinceID).isCapital()) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("DefenseOfTheCapital") + ": "));
               nData.add(new ME_Hover_2Type_Text("+" + GameValues.gvCapital.BONUS_CAPITAL_DEFENSE + "%", CFG.COLOR_POSITIVE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }

            int fTech = (int)this.getDefenseBonusFromTechnology(CFG.core.getProv(toProvinceID).getCivId());
            if (fTech > 0) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Technology") + ": "));
               nData.add(new ME_Hover_2Type_Text("+" + fTech + "%", CFG.COLOR_POSITIVE));
               nData.add(new ME_Hover_2Type_Flag(CFG.core.getProv(toProvinceID).getCivId(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }

            if (BuildingsManager.getFort_DefenseBonus(CFG.core.getProv(toProvinceID).getLvlOfFort()) > 0) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get(BuildingsManager.getFort_Name(CFG.core.getProv(toProvinceID).getLvlOfFort())) + ": "));
               nData.add(
                  new ME_Hover_2Type_Text("+" + BuildingsManager.getFort_DefenseBonus(CFG.core.getProv(toProvinceID).getLvlOfFort()) + "%", CFG.COLOR_POSITIVE)
               );
               nData.add(new ME_Hover_2Type_Image(Images.bFort, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }

            if (BuildingsManager.getTower_DefenseBonus(CFG.core.getProv(toProvinceID).getLvlOfWatchTower()) > 0) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get(BuildingsManager.getTower_Name(CFG.core.getProv(toProvinceID).getLvlOfWatchTower())) + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "+" + BuildingsManager.getTower_DefenseBonus(CFG.core.getProv(toProvinceID).getLvlOfWatchTower()) + "%", CFG.COLOR_POSITIVE
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.bTower, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }

            if (CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getModifier_DefenseBonus() != 0.0F) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Bonus") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     (CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getModifier_DefenseBonus() > 0.0F ? "+" : "")
                        + (int)(CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getModifier_DefenseBonus() * 100.0F)
                        + "%",
                     CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getModifier_DefenseBonus() > 0.0F ? CFG.COLOR_POSITIVE : CFG.COLOR_NEGATIVE_2
                  )
               );
               nData.add(new ME_Hover_2Type_Flag(CFG.core.getProv(toProvinceID).getCivId(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }

            if (CFG.terrainTypesManager.getDefense(CFG.core.getProv(toProvinceID).getTerrainTypeID()) != 0.0F) {
               nData.add(new ME_Hover_2Type_Text(CFG.terrainTypesManager.getName(CFG.core.getProv(toProvinceID).getTerrainTypeID()) + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     (CFG.terrainTypesManager.getDefense(CFG.core.getProv(toProvinceID).getTerrainTypeID()) > 0.0F ? "+" : "")
                        + (int)(CFG.terrainTypesManager.getDefense(CFG.core.getProv(toProvinceID).getTerrainTypeID()) * 100.0F)
                        + "%",
                     CFG.terrainTypesManager.getDefense(CFG.core.getProv(toProvinceID).getTerrainTypeID()) > 0.0F ? CFG.COLOR_POSITIVE : CFG.COLOR_NEGATIVE_2
                  )
               );
               nData.add(new ME_Hover_2Type_Terrain(CFG.core.getProv(toProvinceID).getTerrainTypeID(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }

            if (CFG.core.getProv(toProvinceID).getIsNotSuppliedForXTurns() > 0) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("ProvinceIsNotSupplied") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text("-" + (int)(this.getDefenseBonusLossPerTurnForNotSuppliedProvince(toProvinceID) * 100.0F) + "%", CFG.COLOR_NEGATIVE_2)
               );
               nData.add(new ME_Hover_2Type_Image(Images.skull, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return nElements;
   }

   public final float getAttackersBonusFromTechnology(int nCivID) {
      return Math.min(
            CFG.core.getCiv(nCivID).getTechLevel() * CFG.TECHNOLOGY_LEVEL_BONUS_ARMY_ATTACK, GameValues.gvBattle.TECHNOLOGY_LEVEL_BONUS_ARMY_ATTACK_LIMIT
         )
         + this.getAttackBonusFromMilitaryExpertise(nCivID);
   }

   public final float getAttackBonusFromMilitaryExpertise(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.armyExpertiseAttack * GameValues.gvMilitary.MILITARY_EXPERTISE_ATTACK_PER_POINT;
   }

   public final int moveArmyModifiers_Attackers(int fromProvinceID, int toProvinceID, int iCivID) {
      try {
         if (CFG.core.getProv(fromProvinceID).getCivId() != CFG.core.getProv(toProvinceID).getCivId()
            && CFG.core.getProv(fromProvinceID).getCivId() != CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getPuppetOfCiv()
            && CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getPuppetOfCiv() != CFG.core.getProv(toProvinceID).getCivId()
            && CFG.core.getMilitaryAccess(CFG.core.getProv(fromProvinceID).getCivId(), CFG.core.getProv(toProvinceID).getCivId()) <= 0
            && (
               CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getAlliance() <= 0
                  || CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getAlliance()
                     != CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getAlliance()
            )) {
            float fOut = 0.0F;
            if (CFG.core.getProv(fromProvinceID).isCapital()) {
               fOut += GameValues.gvCapital.BONUS_CAPITAL_ATTACK_FROM_CAPITAL / 100.0F;
            }

            fOut += this.getAttackersBonusFromTechnology(iCivID) / 100.0F;
            fOut += CFG.core.getCiv(iCivID).getModifier_AttackBonus();
            return (int)(fOut * 100.0F);
         } else {
            return 0;
         }
      } catch (IndexOutOfBoundsException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }

         return 0;
      }
   }

   public final List<MEHover_2E> getMoveArmyModifiers_Attackers_Hover(int fromProvinceID, int toProvinceID, int iCivID) {
      List<MEHover_2E> nElements = new ArrayList<>();
      List<ME_Hover_2Type> nData = new ArrayList<>();

      try {
         if (CFG.core.getProv(fromProvinceID).getCivId() != CFG.core.getProv(toProvinceID).getCivId()
            && CFG.core.getProv(fromProvinceID).getCivId() != CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getPuppetOfCiv()
            && CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getPuppetOfCiv() != CFG.core.getProv(toProvinceID).getCivId()
            && CFG.core.getMilitaryAccess(CFG.core.getProv(fromProvinceID).getCivId(), CFG.core.getProv(toProvinceID).getCivId()) <= 0
            && (
               CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getAlliance() <= 0
                  || CFG.core.getCiv(CFG.core.getProv(fromProvinceID).getCivId()).getAlliance()
                     != CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getAlliance()
            )) {
            if (CFG.core.getProv(fromProvinceID).isCapital()) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AttackFromCapital") + ": "));
               nData.add(new ME_Hover_2Type_Text("+" + GameValues.gvCapital.BONUS_CAPITAL_ATTACK_FROM_CAPITAL + "%", CFG.COLOR_POSITIVE));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }

            int fTech = (int)this.getAttackersBonusFromTechnology(iCivID);
            if (fTech > 0) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Technology") + ": "));
               nData.add(new ME_Hover_2Type_Text("+" + fTech + "%", CFG.COLOR_POSITIVE));
               nData.add(new ME_Hover_2Type_Flag(iCivID, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }

            if (CFG.core.getCiv(iCivID).getModifier_AttackBonus() != 0.0F) {
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Bonus") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     (CFG.core.getCiv(iCivID).getModifier_AttackBonus() > 0.0F ? "+" : "")
                        + (int)(CFG.core.getCiv(iCivID).getModifier_AttackBonus() * 100.0F)
                        + "%",
                     CFG.core.getCiv(iCivID).getModifier_AttackBonus() > 0.0F ? CFG.COLOR_POSITIVE : CFG.COLOR_NEGATIVE_2
                  )
               );
               nData.add(new ME_Hover_2Type_Flag(iCivID, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return nElements;
   }

   public final float turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(int toProvinceID) {
      float fOffensiveArmyModifiers = CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getIdeology()).DEFENSE_BONUS
         / 100.0F;
      if (CFG.core.getProv(toProvinceID).isCapital()) {
         fOffensiveArmyModifiers += GameValues.gvCapital.BONUS_CAPITAL_DEFENSE / 100.0F;
      }

      fOffensiveArmyModifiers += BuildingsManager.getFort_DefenseBonus(CFG.core.getProv(toProvinceID).getLvlOfFort()) / 100.0F;
      fOffensiveArmyModifiers += this.diceRollBonus(true) / 100.0F;
      fOffensiveArmyModifiers += BuildingsManager.getTower_DefenseBonus(CFG.core.getProv(toProvinceID).getLvlOfWatchTower()) / 100.0F;
      if (CFG.terrainTypesManager.getDefense(CFG.core.getProv(toProvinceID).getTerrainTypeID()) > 0.0F) {
         fOffensiveArmyModifiers += CFG.terrainTypesManager.getDefense(CFG.core.getProv(toProvinceID).getTerrainTypeID());
      }

      fOffensiveArmyModifiers += this.getDefenseBonusFromTechnology(CFG.core.getProv(toProvinceID).getCivId()) / 100.0F;
      return fOffensiveArmyModifiers + CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getModifier_DefenseBonus();
   }

   public final float getDefenseBonusLossPerTurnForNotSuppliedProvince(int toProvinceID) {
      return Math.min(
         GameValues.gvProvinceNotSupplied.NOT_SUPPLIED_PROVINCE_DEFENSE_BONUS_DECAY_PER_TURN * CFG.core.getProv(toProvinceID).getIsNotSuppliedForXTurns(),
         GameValues.gvProvinceNotSupplied.NOT_SUPPLIED_PROVINCE_DEFENSE_BONUS_DECAY_LIMIT
      );
   }

   public final float turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(int toProvinceID) {
      float fDefensiveArmyModifiers = 0.0F;
      if (CFG.core.getProv(toProvinceID).getIsNotSuppliedForXTurns() > 0) {
         fDefensiveArmyModifiers += this.getDefenseBonusLossPerTurnForNotSuppliedProvince(toProvinceID);
      }

      fDefensiveArmyModifiers += this.diceRollBonus(false) / 100.0F;

      for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
         if (CFG.core.getProv(this.currentMoveUnits.getMoveUnits(i).getFromProviID()).isCapital()) {
            fDefensiveArmyModifiers += GameValues.gvCapital.BONUS_CAPITAL_ATTACK_FROM_CAPITAL / 100.0F;
            break;
         }
      }

      float fBest = 0.0F;

      for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
         if (CFG.core.getCiv(this.currentMoveUnits.getCivID(i)).getModifier_AttackBonus() > fBest) {
            fBest = CFG.core.getCiv(this.currentMoveUnits.getCivID(i)).getModifier_AttackBonus();
         }
      }

      fDefensiveArmyModifiers += fBest;
      fBest = 0.0F;

      for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
         if (this.getAttackersBonusFromTechnology(this.currentMoveUnits.getCivID(i)) / 100.0F > fBest) {
            fBest = this.getAttackersBonusFromTechnology(this.currentMoveUnits.getCivID(i)) / 100.0F;
         }
      }

      return fDefensiveArmyModifiers + fBest;
   }

   private final void turnMoves_MoveCurrentArmy_JustMove() {
      try {
         for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); i++) {
            CFG.core
               .getProv(this.currentMoveUnits.getMoveUnits(i).getFromProviID())
               .updateArmy4(
                  this.currentMoveUnits.getCivID(i),
                  CFG.core.getProv(this.currentMoveUnits.getMoveUnits(i).getFromProviID()).getArmyCivID1(this.currentMoveUnits.getCivID(i))
                     - this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits()
               );
            CFG.core
               .getProv(this.currentMoveUnits.getMoveUnits(i).getToProvID())
               .updateArmy4(
                  this.currentMoveUnits.getCivID(i),
                  CFG.core.getProv(this.currentMoveUnits.getMoveUnits(i).getToProvID()).getArmyCivID1(this.currentMoveUnits.getCivID(i))
                     + this.currentMoveUnits.getMoveUnits(i).getNumberOfUnits()
               );
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError exr) {
         CFG.exceptionStack(exr);
      }
   }

   public final void loadActivePlayerData() {
      if (CFG.FOG_OF_WAR > 0) {
         if (CFG.FOG_OF_WAR == 2) {
            for (int i = 0; i < CFG.core.getProvinSize(); i++) {
               CFG.core.getProv(i).updateProvinceBorder();
            }

            Render.updateDrawCivRegionNames_FogOfWar();
         }

         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            CFG.core.getProv(i).updateDrawArmyInProv();
         }
      }

      CFG.menus.rebuildInGame_Messages();
      CFG.menus.setVisible_Menu_InGame_CurrentWars(true);
      CFG.core.buildMoveUnits_JustDraw_AnotherArmies();

      try {
         if (!CFG.SPECTATOR_MODE
            && CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getNumOfProvs() == 0
            && this.showDefeatView(CFG.PLAYER_TURN_ID)
            && !gameEnded) {
            CFG.menus.setMenuID(View.eDEFEAT);
            CFG.map.getMpB().updateWorldMap_Shaders();
            CFG.toastM.addM(CFG.lang.get("Defeat"), CFG.COLOR_NEGATIVE_2);
            gameEnded = true;
         } else if (CFG.settingsGD.CONFIRM_NEXT_PLAYER_TURN) {
            CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
            if ((!RTS.isEnabled() || RTS.PAUSE) && !CFG.SPECTATOR_MODE && this.showNextPlayerTurnView_NextTurn()) {
               CFG.menus.setMenuIDWithoutAnim(View.eNEXT_PLAYER_TURN);
               CFG.core.enableDrawCivilizationRegions(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0);
               CFG.map.getMpB().updateWorldMap_Shaders();
            } else {
               Menu_NextPlayerTurn.clickEnd();
            }

            Menu_InGame_Messages.START_ANIMATION = true;
         }
      } catch (Exception ex) {
         Menu_NextPlayerTurn.clickEnd();
      }
   }

   public final void checkGameEnd() {
      if (!CFG.SPECTATOR_MODE && !gameEnded) {
         for (int i = CFG.core.getPlayersSize() - 1; i >= 0; i--) {
            int numOfProvinces = CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs();

            for (int z = 0; z < CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.iVassalsSize; z++) {
               numOfProvinces += CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civGD.vassals.get(z).iCivID).getNumOfProvs();
            }

            if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance() > 0) {
               for (int z = 0; z < CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance()).getCivilizationsSize(); z++) {
                  if (CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance()).getCivilization(z)
                        != CFG.core.getPlayer(i).getCivId()
                     && CFG.core
                           .getCiv(CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance()).getCivilization(z))
                           .getPuppetOfCiv()
                        != CFG.core.getPlayer(i).getCivId()) {
                     numOfProvinces += CFG.core
                        .getCiv(CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance()).getCivilization(z))
                        .getNumOfProvs();
                  }
               }
            }

            if (VictoryManager.VICTORY_LIMIT_OF_TURNS != 0 && VictoryManager.VICTORY_LIMIT_OF_TURNS < GameCalendar.TURNID) {
               CFG.menus.setMenuID(View.eVICTORY);
               CFG.map.getMpB().updateWorldMap_Shaders();
               CFG.toastM.addM("TurnsLimit", CFG.COLOR_POSITIVE);
               CFG.toastM.setTimeInView(3500);
               gameEnded = true;
            } else if (CFG.oAI.PLAYABLE_PROVINCES > numOfProvinces
               && !(CFG.oAI.PLAYABLE_PROVINCES <= numOfProvinces * (VictoryManager.VICTORY_CONTROL_PROVINCES_PERC / 100.0F))
               && CFG.oAI.NUM_OF_CIVS_IN_THE_GAME >= 2) {
               if (VictoryManager.VICTORY_TECHNOLOGY > 0.0F) {
                  for (int z = 1; z < CFG.core.getCivsSize(); z++) {
                     if (CFG.core.getCiv(z).getNumOfProvs() > 0 && CFG.core.getCiv(z).getTechLevel() >= VictoryManager.VICTORY_TECHNOLOGY) {
                        if (CFG.core.getCiv(z).getIsPlayer()) {
                           CFG.menus.setMenuID(View.eVICTORY);
                           CFG.map.getMpB().updateWorldMap_Shaders();
                           CFG.toastM.addM("Technology: " + VictoryManager.VICTORY_TECHNOLOGY, CFG.COLOR_POSITIVE);
                           CFG.toastM.setTimeInView(3500);
                           gameEnded = true;
                        } else {
                           CFG.menus.setMenuID(View.eDEFEAT);
                           CFG.map.getMpB().updateWorldMap_Shaders();
                           CFG.toastM.addM("Technology: " + VictoryManager.VICTORY_TECHNOLOGY, CFG.COLOR_NEGATIVE_2);
                           CFG.toastM.setTimeInView(3500);
                           gameEnded = true;
                        }
                     }
                  }
               }
            } else {
               CFG.menus.setMenuID(View.eVICTORY);
               CFG.map.getMpB().updateWorldMap_Shaders();
               gameEnded = true;
            }
         }
      }
   }

   public final boolean showDefeatView(int nPlayerID) {
      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv()
            && CFG.core.getProv(i).getWastelandLvl() < 0
            && CFG.core.getProv(i).getTrueOwnerOfProv() == CFG.core.getPlayer(nPlayerID).getCivId()) {
            return false;
         }
      }

      if (!CFG.core.getPlayer(nPlayerID).playerGD.lostNextTurn) {
         CFG.core.getPlayer(nPlayerID).playerGD.lostNextTurn = true;
         return false;
      } else {
         return true;
      }
   }

   public final boolean showNextPlayerTurnView() {
      return CFG.settingsGD.showNextPlayerView || SaveGameManager.gameWillBeSavedInThisTurn() || this.getNumOfPlayersInGame() > 1;
   }

   public final boolean showNextPlayerTurnView_NextTurn() {
      return CFG.settingsGD.showNextPlayerView || SaveGameManager.forceShowNextPlayerTurnView || this.getNumOfPlayersInGame() > 1;
   }

   public int getNumOfPlayersInGame() {
      int out = 0;

      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs() > 0) {
            out++;
         }
      }

      return out;
   }

   public final int gMARY(int nProvinceID) {
      return this.gMARY(nProvinceID, CFG.core.getProv(nProvinceID).getCivId());
   }

   public final boolean controlsArmyInProvince(int nProvinceID, int nCivID) {
      for (int i = 0; i < CFG.core.getProv(nProvinceID).getCivsSize(); i++) {
         if (CFG.core.getProv(nProvinceID).getCivId(i) == nCivID && CFG.core.getProv(nProvinceID).getArmyID(i) > 0) {
            CFG.activeCivilizationArmyID = i;
            return true;
         }
      }

      CFG.activeCivilizationArmyID = 0;
      return false;
   }

   public final boolean canColonizieWasteland_Tech(int nProvinceID, int nCivID) {
      return !GameCalendar.getColonizationOfWastelandIsEnabled() ? false : GameCalendar.getCanColonize_TechLevel(nCivID);
   }

   public final boolean canColonizieNeutral_Tech(int nProvinceID, int nCivID) {
      return GameCalendar.getCanColonize_TechLevel(nCivID);
   }

   public final boolean canColonizieWasteland_BorderOrArmy(int nProvinceID, int nCivID) {
      Province province = CFG.core.getProv(nProvinceID);

      for (int i = 0; i < province.getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(province.getNeighProvinces(i)).getWastelandLvl() < 0) {
            if (CFG.core.getProv(province.getNeighProvinces(i)).getCivId() == nCivID) {
               return true;
            }

            for (int j = 0; j < CFG.core.getProv(province.getNeighProvinces(i)).getCivsSize(); j++) {
               if (CFG.core.getProv(province.getNeighProvinces(i)).getCivId(j) == nCivID) {
                  return true;
               }
            }
         }
      }

      for (int i = 0; i < province.getNeighSeaProvincesSize(); i++) {
         for (int j = 1; j < CFG.core.getProv(province.getNeighSeaProvinces(i)).getCivsSize(); j++) {
            if (CFG.core.getProv(province.getNeighSeaProvinces(i)).getCivId(j) == nCivID) {
               return true;
            }
         }
      }

      return false;
   }

   public final void resetTurnData() {
      if (GameAction.TurnStates.INPUT_ORDERS == this.activeTurnAction) {
         CFG.core.getPlayer(CFG.PLAYER_TURN_ID).iBefore_ActiveProvince = CFG.core.getActiveProvID();
      }

      if (CFG.chooseProvinceMode) {
         CFG.core.resetChooseProvinceData();
      }

      if (CFG.regroupArmyMode) {
         CFG.core.resetRegroupArmy_Data();
      }
   }

   public final void hideAllProvinceActionViews() {
      try {
         CFG.menus.setVisible_InGame_ProvinceMore(false, false);
         CFG.menus.setVisible_InGame_ActionInfo(false);
         CFG.menus.setVisible_InGame_ProvinceAction(false);
         CFG.menus.setVisible_InGame_ProvinceMoveUnits(false);
         CFG.menus.setVisible_InGame_ProviRecruit(false);
         CFG.menus.setVisible_InGame_ProvinceRecruitInstantly(false);
         CFG.menus.setVisible_InGame_ProvinceRegroupArmy(false);
         CFG.menus.setVisible_InGame_ProvinceDisband(false);
         CFG.menus.setVisible_InGame_ProvinceAction_Colonize(false);
         CFG.menus.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
         CFG.menus.setVisible_InGame_ProvinceAction_Nuke(false);
      } catch (Exception var2) {
      }
   }

   public final void hideAllViews() {
      this.hideAllProvinceActionViews();
      CFG.menus.updateInGameRTO(false);
      if (CFG.menus.getColorPicker().getVisible()) {
         CFG.menus.getColorPicker().setVisible(false, null);
      }
   }

   public final boolean canMigrate_MovementPoints(int iCivID) {
      return CFG.core.getCiv(iCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(iCivID).getIdeology()).COST_OF_MOVE;
   }

   public final boolean migrateToProvince(int fromProvinceID, int toProvinceID, int iCivID, boolean buildLine) {
      if (!this.canMigrate_MovementPoints(iCivID)) {
         return false;
      }

      if (!Core.uncivilizedCanMigrate_FromProv(fromProvinceID, iCivID)) {
         return false;
      }

      if (CFG.core.getCiv(iCivID).migratesFromProvinceID(fromProvinceID)) {
         return false;
      }

      CFG.core.getCiv(iCivID).newMigrate(fromProvinceID, toProvinceID, buildLine);
      CFG.core
         .getCiv(iCivID)
         .setMovementPoints(CFG.core.getCiv(iCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(iCivID).getIdeology()).COST_OF_MOVE);
      return true;
   }

   public final boolean moveArmyAction(int fromProvinceID, int toProvinceID, int nNumOfUnits, int iCivID, boolean regroupMode, boolean buildLine) {
      try {
         Civilization civ = CFG.core.getCiv(iCivID);
         Province fromProvince = CFG.core.getProv(fromProvinceID);
         if (nNumOfUnits == 0) {
            for (int i = 0; i < civ.moveUnitsSize(); i++) {
               if (civ.getMoveUnits(i).getFromProviID() == fromProvinceID && civ.getMoveUnits(i).getToProvID() == toProvinceID) {
                  fromProvince.updateArmy4(iCivID, fromProvince.getArmyCivID1(iCivID) + civ.getMoveUnits(i).getNumberOfUnits());
                  civ.removeMove(i);

                  for (int j = 0; j < civ.getRegroupArmySize(); j++) {
                     if (civ.getRegroupArmy(j).getFromProvinceID() == toProvinceID) {
                        civ.removeRegroupArmy(j--);
                     }
                  }

                  civ.setMovementPoints(civ.getMovemPoints() + this.costOfMoveArmy(fromProvinceID, toProvinceID, iCivID));
                  return false;
               }
            }

            return false;
         } else {
            for (int i = 0; i < civ.moveUnitsSize(); i++) {
               if (civ.getMoveUnits(i).getFromProviID() == fromProvinceID && civ.getMoveUnits(i).getToProvID() == toProvinceID) {
                  if (regroupMode) {
                     if (fromProvince.getArmyCivID1(iCivID) < nNumOfUnits) {
                        nNumOfUnits = fromProvince.getArmyCivID1(iCivID);
                     }

                     fromProvince.updateArmy4(iCivID, fromProvince.getArmyCivID1(iCivID) - nNumOfUnits);
                     civ.getMoveUnits(i).setNumberOfUnits(civ.getMoveUnits(i).getNumberOfUnits() + nNumOfUnits);
                  } else {
                     fromProvince.updateArmy4(iCivID, fromProvince.getArmyCivID1(iCivID) - (nNumOfUnits - civ.getMoveUnits(i).getNumberOfUnits()));
                     civ.getMoveUnits(i).setNumberOfUnits(nNumOfUnits);
                  }

                  return true;
               }
            }

            if (civ.getMovemPoints() < this.costOfMoveArmy(fromProvinceID, toProvinceID, iCivID)) {
               return false;
            }

            if (!fromProvince.getSeaProv() && CFG.core.getProv(toProvinceID).getSeaProv() && fromProvince.getLvlOfPort() < 1) {
               return false;
            }

            if (nNumOfUnits > fromProvince.getArmyCivID1(iCivID)) {
               nNumOfUnits = fromProvince.getArmyCivID1(iCivID);
            }

            if (nNumOfUnits <= 0) {
               return false;
            }

            civ.setMovementPoints(civ.getMovemPoints() - this.costOfMoveArmy(fromProvinceID, toProvinceID, iCivID));
            civ.newMove(fromProvinceID, toProvinceID, nNumOfUnits, buildLine);
            fromProvince.updateArmy4(iCivID, fromProvince.getArmyCivID1(iCivID) - nNumOfUnits);
            return true;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return false;
      }
   }

   public final int costOfMoveArmy(int fromProvinceID, int toProvinceID, int nCivID) {
      try {
         if (CFG.core.getProv(fromProvinceID).getCivId() > 0
            && CFG.core.getProv(toProvinceID).getCivId() > 0
            && CFG.core.getProv(fromProvinceID).getCivId() == CFG.core.getProv(toProvinceID).getCivId()
            && CFG.core.getProv(fromProvinceID).getCivId() == nCivID) {
            return CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE;
         }

         if (CFG.core.getProv(fromProvinceID).getSeaProv()) {
            return CFG.core.getProv(toProvinceID).getSeaProv()
               ? (int)(
                  CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
                     * GameValues.gvMove.COST_OF_MOVE_MOVEMENTS_POINTS_LAND_TO_SEA_MODIFIER
               )
               : (int)(
                  CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
                     * GameValues.gvMove.COST_OF_MOVE_MOVEMENTS_POINTS_SEA_TO_SEA_MODIFIER
               );
         }

         for (int i = 0; i < CFG.core.getCiv(nCivID).moveUnitsSize(); i++) {
            if (CFG.core.getCiv(nCivID).getMoveUnits(i).getToProvID() == toProvinceID) {
               return CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_SAME_PROVINCE;
            }
         }

         return CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE;
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE;
      }
   }

   public final boolean getIsFreeMove(int iCivID, int fromProvinceID, int toProvinceID) {
      for (int i = 0; i < CFG.core.getCiv(iCivID).moveUnitsSize(); i++) {
         if (CFG.core.getCiv(iCivID).getMoveUnits(i).getFromProviID() == fromProvinceID
            && CFG.core.getCiv(iCivID).getMoveUnits(i).getToProvID() == toProvinceID) {
            return true;
         }
      }

      return false;
   }

   public final void updatePopulationLosses(int nProvinceID, int iLosses) {
      int nRecuritedPop = CFG.core.getProv(nProvinceID).getPop().getPops();

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getPop().getNatsSize(); i++) {
         if (CFG.core.getProv(nProvinceID).getPop().getCivID(i) == 0) {
            if (CFG.core
               .getProv(nProvinceID)
               .getPop()
               .setPopulationOfCivID(
                  CFG.core.getProv(nProvinceID).getPop().getCivID(i),
                  (int)(
                     CFG.core.getProv(nProvinceID).getPop().getPopulationID(i)
                        - Math.floor(iLosses * ((float)CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) / nRecuritedPop))
                  )
               )) {
               i--;
            }
         } else if (CFG.core.getProv(nProvinceID).getCivId() == CFG.core.getProv(nProvinceID).getPop().getCivID(i)) {
            if (CFG.core
               .getProv(nProvinceID)
               .getPop()
               .setPopulationOfCivID(
                  CFG.core.getProv(nProvinceID).getPop().getCivID(i),
                  (int)(
                     CFG.core.getProv(nProvinceID).getPop().getPopulationID(i)
                        - Math.ceil(iLosses * ((float)CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) / nRecuritedPop))
                  )
               )) {
               i--;
            }
         } else if ((int)CFG.core.getCivRelationOfCivB(CFG.core.getProv(nProvinceID).getCivId(), CFG.core.getProv(nProvinceID).getPop().getCivID(i))
            == GameValues.gvDiplomacy.RELATION_AT_WAR) {
            if (CFG.core
               .getProv(nProvinceID)
               .getPop()
               .setPopulationOfCivID(
                  CFG.core.getProv(nProvinceID).getPop().getCivID(i),
                  (int)(
                     CFG.core.getProv(nProvinceID).getPop().getPopulationID(i)
                        - Math.floor(iLosses * ((float)CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) / nRecuritedPop))
                  )
               )) {
               i--;
            }
         } else if (CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getAlliance() > 0
            && CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getAlliance()
               == CFG.core.getCiv(CFG.core.getProv(nProvinceID).getPop().getCivID(i)).getAlliance()) {
            if (CFG.core
               .getProv(nProvinceID)
               .getPop()
               .setPopulationOfCivID(
                  CFG.core.getProv(nProvinceID).getPop().getCivID(i),
                  (int)(
                     CFG.core.getProv(nProvinceID).getPop().getPopulationID(i)
                        - Math.floor(iLosses * ((float)CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) / nRecuritedPop))
                  )
               )) {
               i--;
            }
         } else if (CFG.core
            .getProv(nProvinceID)
            .getPop()
            .setPopulationOfCivID(
               CFG.core.getProv(nProvinceID).getPop().getCivID(i),
               (int)(
                  CFG.core.getProv(nProvinceID).getPop().getPopulationID(i)
                     - Math.floor(iLosses * ((float)CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) / nRecuritedPop))
               )
            )) {
            i--;
         }
      }

      nRecuritedPop -= CFG.core.getProv(nProvinceID).getPop().getPops();
      if (nRecuritedPop < iLosses) {
         nRecuritedPop = iLosses - nRecuritedPop;
         int i = 0;
         int tPop = 0;

         while (i < CFG.core.getProv(nProvinceID).getPop().getNatsSize()) {
            tPop = Math.min(nRecuritedPop, CFG.core.getProv(nProvinceID).getPop().getPopulationID(i));
            if (CFG.core
               .getProv(nProvinceID)
               .getPop()
               .setPopulationOfCivID(
                  CFG.core.getProv(nProvinceID).getPop().getCivID(i),
                  CFG.core.getProv(nProvinceID).getPop().getPopulationID(i)
                     - Math.min(nRecuritedPop, CFG.core.getProv(nProvinceID).getPop().getPopulationID(i))
               )) {
               i--;
            }

            nRecuritedPop -= tPop;
            if (nRecuritedPop <= 0) {
               break;
            }

            i++;
         }
      }
   }

   public final void updateRelations() {
      List<Integer> tempCivs = new ArrayList<>();

      for (int i = 1 + GameCalendar.TURNID % GameValues.gvRelations.UPDATE_RELATIONS_DECAY_X_TURNS;
         i < CFG.core.getCivsSize();
         i += GameValues.gvRelations.UPDATE_RELATIONS_DECAY_X_TURNS
      ) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            tempCivs.add(i);
         }
      }

      int i = 0;

      for (int iSize = tempCivs.size(); i < iSize - 1; i++) {
         for (int j = i + 1; j < iSize; j++) {
            if (CFG.core.getCivRelationOfCivB(i, j) > GameValues.gvRelations.RELATIONS_DECAY_MAX) {
               CFG.core.setCivRelationOfCivB(i, j, CFG.core.getCivRelationOfCivB(i, j) + GameValues.gvRelations.RELATIONS_DECAY_IF_POSITIVE);
            } else if (CFG.core.getCivRelationOfCivB(i, j) < GameValues.gvRelations.RELATIONS_DECAY_MIN && !CFG.core.getCivsAtWar(i, j)) {
               CFG.core.setCivRelationOfCivB(i, j, CFG.core.getCivRelationOfCivB(i, j) + GameValues.gvRelations.RELATIONS_DECAY_IF_NEGATIVE);
            }

            if (CFG.core.getCivRelationOfCivB(j, i) > GameValues.gvRelations.RELATIONS_DECAY_MAX) {
               CFG.core.setCivRelationOfCivB(j, i, CFG.core.getCivRelationOfCivB(j, i) + GameValues.gvRelations.RELATIONS_DECAY_IF_POSITIVE);
            } else if (CFG.core.getCivRelationOfCivB(j, i) < GameValues.gvRelations.RELATIONS_DECAY_MIN && !CFG.core.getCivsAtWar(j, i)) {
               CFG.core.setCivRelationOfCivB(j, i, CFG.core.getCivRelationOfCivB(j, i) + GameValues.gvRelations.RELATIONS_DECAY_IF_NEGATIVE);
            }
         }
      }

      tempCivs.clear();
      List<Integer> var5 = null;
   }

   public final boolean isEmperorInTheGame() {
      try {
         return CFG.core.getCiv(CFG.hreMgr.getHRE().getEmperor()).getNumOfProvs() > 0
            && CFG.core.getCiv(CFG.hreMgr.getHRE().getEmperor()).getPuppetOfCiv() == CFG.hreMgr.getHRE().getEmperor();
      } catch (Exception var2) {
         return true;
      }
   }

   public final void recruitArmyInstantly(int nProvinceID, int nNumOfUnits, int nCivID) {
      if (CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getMovemPoints()
         >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT) {
         if (nNumOfUnits >= CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getGold() / CFG.getCostOfRecruitArmyMoney_Instantly(nProvinceID)) {
            nNumOfUnits = (int)CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getGold() / CFG.getCostOfRecruitArmyMoney_Instantly(nProvinceID);
         }

         if (nNumOfUnits >= this.gMARY(nProvinceID)) {
            nNumOfUnits = this.gMARY(nProvinceID);
         }

         if (nNumOfUnits > 0) {
            CFG.core
               .getCiv(nCivID)
               .setMovementPoints(
                  CFG.core.getCiv(nCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT
               );
            CFG.core.getCiv(nCivID).setGold(CFG.core.getCiv(nCivID).getGold() - nNumOfUnits * CFG.getCostOfRecruitArmyMoney_Instantly(nProvinceID));
            this.recruitArmy(nProvinceID, nNumOfUnits, nCivID);
         }
      }
   }

   public final void recruitArmy(int nProvinceID, int nNumOfUnits, int nCivID) {
      if (nNumOfUnits >= this.gMARY(nProvinceID)) {
         nNumOfUnits = this.gMARY(nProvinceID);
      }

      if (nNumOfUnits > 0) {
         Province province = CFG.core.getProv(nProvinceID);
         Civilization civ = CFG.core.getCiv(nCivID);
         int tempProvincePopulation = province.getPop().getPops();
         province.setHappi(province.getHappi() - GameValues.gvArmyRecruit.RECRUIT_HAPPINESS_CHANGE_MODIFIER * ((float)nNumOfUnits / tempProvincePopulation));
         province.setEco(
            (int)(
               province.getEco()
                  - province.getEco()
                     * (
                        province.isCapital()
                           ? GameValues.gvArmyRecruit.RECRUIT_ECONOMY_CHANGE_CAPITAL_MODIFIER
                           : GameValues.gvArmyRecruit.RECRUIT_ECONOMY_CHANGE_MODIFIER
                              + CFG.oR.nextInt(GameValues.gvArmyRecruit.RECRUIT_ECONOMY_CHANGE_RANDOM_1000) / 1000.0F
                     )
                     * ((float)nNumOfUnits / tempProvincePopulation)
            )
         );
         province.setDevLvl(
            province.getDeveLvl()
               - province.getDeveLvl()
                  * (
                     province.isCapital()
                        ? GameValues.gvArmyRecruit.RECRUIT_DEVELOPMENT_CHANGE_CAPITAL_MODIFIER
                        : GameValues.gvArmyRecruit.RECRUIT_DEVELOPMENT_CHANGE_MODIFIER
                           + CFG.oR.nextInt(GameValues.gvArmyRecruit.RECRUIT_DEVELOPMENT_CHANGE_RANDOM_1000) / 1000.0F
                  )
                  * ((float)nNumOfUnits / tempProvincePopulation)
         );
         if (nCivID == province.getTrueOwnerOfProv()) {
            province.updateArmy4(province.getArmyID(0) + nNumOfUnits);
         } else {
            province.updateArmy4(nCivID, province.getArmyID(0) + nNumOfUnits);
         }

         civ.civGD.recruitedArmy += nNumOfUnits;
         province.provGD.iNumOfRecruitedArmyTotal += nNumOfUnits;
         if (civ.getIsPlayer()) {
            int nPlayerID = CFG.core.getPlayerIDbyCivID(nCivID);

            try {
               CFG.core.getPlayer(nPlayerID).statsCiv.setRecruitedArmy(CFG.core.getPlayer(nPlayerID).statsCiv.getRecruitedArmy() + nNumOfUnits);
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         civ.setNumberOfUnits(civ.getNumberOfUnits() + nNumOfUnits);
         int nRecruitedPop = tempProvincePopulation;
         Province_Population provincePopulation = province.getPop();

         try {
            if (nCivID == province.getTrueOwnerOfProv()) {
               for (int i = 0; i < provincePopulation.getNatsSize(); i++) {
                  if (province.getCivId() == provincePopulation.getCivID(i)) {
                     if (provincePopulation.setPopulationOfCivID(
                        provincePopulation.getCivID(i),
                        (int)(provincePopulation.getPopulationID(i) - Math.ceil(nNumOfUnits * ((float)provincePopulation.getPopulationID(i) / nRecruitedPop)))
                     )) {
                        i--;
                     }
                  } else if (provincePopulation.setPopulationOfCivID(
                     provincePopulation.getCivID(i),
                     (int)(provincePopulation.getPopulationID(i) - Math.floor(nNumOfUnits * ((float)provincePopulation.getPopulationID(i) / nRecruitedPop)))
                  )) {
                     i--;
                  }
               }
            } else {
               for (int i = 0; i < provincePopulation.getNatsSize(); i++) {
                  if (nCivID == provincePopulation.getCivID(i)) {
                     if (provincePopulation.setPopulationOfCivID(provincePopulation.getCivID(i), provincePopulation.getPopulationID(i) - nNumOfUnits)) {
                     }
                     break;
                  }
               }
            }
         } catch (Exception var12) {
         }

         nRecruitedPop -= provincePopulation.getPops();
         if (nRecruitedPop < nNumOfUnits) {
            nRecruitedPop = nNumOfUnits - nRecruitedPop;
            int i = 0;
            int tPop = 0;

            while (i < provincePopulation.getNatsSize()) {
               tPop = Math.min(nRecruitedPop, provincePopulation.getPopulationID(i));
               if (provincePopulation.setPopulationOfCivID(
                  provincePopulation.getCivID(i), provincePopulation.getPopulationID(i) - Math.min(nRecruitedPop, provincePopulation.getPopulationID(i))
               )) {
                  i--;
               }

               nRecruitedPop -= tPop;
               if (nRecruitedPop <= 0) {
                  break;
               }

               i++;
            }
         }
      }
   }

   public final void updateRecruitSlider_OLD() {
      try {
         int tMaxRecruit = 0;
         tMaxRecruit = (int)CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getGold() / CFG.gCARR(CFG.core.getActiveProvID());
         if (tMaxRecruit < 0) {
            tMaxRecruit = 0;
         } else if (tMaxRecruit > this.gMARY(CFG.core.getActiveProvID())) {
            tMaxRecruit = this.gMARY(CFG.core.getActiveProvID());
         }

         int isRecruiting = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).isRAIP(CFG.core.getActiveProvID());
         if (isRecruiting >= 0) {
            tMaxRecruit += CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getRecruitArmy(isRecruiting).getArmy();
            if (tMaxRecruit > this.gMARY(CFG.core.getActiveProvID())) {
               tMaxRecruit = this.gMARY(CFG.core.getActiveProvID());
            }

            CFG.menus.getInGame_ProvRecruitSlider().setMax(tMaxRecruit);
            CFG.menus
               .getInGame_ProvRecruitSlider()
               .setCurr(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getRecruitArmy(isRecruiting).getArmy());
         } else {
            CFG.menus.getInGame_ProvRecruitSlider().setMax(tMaxRecruit);
            CFG.menus.getInGame_ProvRecruitSlider().setCurr((int)(tMaxRecruit * GameValues.gvArmyRecruit.RECRUIT_ARMY_DEFAULT_SLIDER_PERC_OF_MAX));
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         CFG.menus.getInGame_ProvRecruitSlider().setMax(0);
         CFG.menus.getInGame_ProvRecruitSlider().setCurr(0);
      }
   }

   public final int getMaxRecruit() {
      try {
         int tMaxRecruit = 0;
         tMaxRecruit = (int)CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getGold() / CFG.gCARR(CFG.core.getActiveProvID());
         if (tMaxRecruit < 0) {
            tMaxRecruit = 0;
         } else if (tMaxRecruit > this.gMARY(CFG.core.getActiveProvID())) {
            tMaxRecruit = this.gMARY(CFG.core.getActiveProvID());
         }

         int isRecruiting = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).isRAIP(CFG.core.getActiveProvID());
         if (isRecruiting >= 0) {
            tMaxRecruit += CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getRecruitArmy(isRecruiting).getArmy();
            if (tMaxRecruit > this.gMARY(CFG.core.getActiveProvID())) {
               tMaxRecruit = this.gMARY(CFG.core.getActiveProvID());
            }
         }

         return tMaxRecruit;
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return 0;
      }
   }

   public final int getMaxRecruit(int provinceID) {
      try {
         int tMaxRecruit = 0;
         tMaxRecruit = (int)CFG.core.getCiv(CFG.core.getProv(provinceID).getCivId()).getGold() / CFG.gCARR(provinceID);
         if (tMaxRecruit < 0) {
            tMaxRecruit = 0;
         } else if (tMaxRecruit > this.gMARY(provinceID)) {
            tMaxRecruit = this.gMARY(provinceID);
         }

         int isRecruiting = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).isRAIP(provinceID);
         if (isRecruiting >= 0) {
            tMaxRecruit += CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getRecruitArmy(isRecruiting).getArmy();
            if (tMaxRecruit > this.gMARY(provinceID)) {
               tMaxRecruit = this.gMARY(provinceID);
            }
         }

         return tMaxRecruit;
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return 0;
      }
   }

   public final void updateRecruitSlider_Instantly() {
      try {
         int tMaxRecruit = 0;
         tMaxRecruit = (int)CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getGold()
            / CFG.getCostOfRecruitArmyMoney_Instantly(CFG.core.getActiveProvID());
         if (tMaxRecruit < 0) {
            tMaxRecruit = 0;
         } else if (tMaxRecruit > this.gMARY(CFG.core.getActiveProvID())) {
            tMaxRecruit = this.gMARY(CFG.core.getActiveProvID());
         }

         CFG.menus.getInGame_ProvinceRecruitInstantly_Slider().setMax(tMaxRecruit);
         CFG.menus.getInGame_ProvinceRecruitInstantly_Slider().setCurr(tMaxRecruit / 2);
      } catch (IndexOutOfBoundsException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }

         CFG.menus.getInGame_ProvinceRecruitInstantly_Slider().setMax(0);
         CFG.menus.getInGame_ProvinceRecruitInstantly_Slider().setCurr(0);
      }
   }

   public final void disbandArmy(int nProvinceID, int nNumOfUnits, int nCivID) {
      if (nNumOfUnits >= 0) {
         Province province = CFG.core.getProv(nProvinceID);
         if (nNumOfUnits > province.getArmyCivID1(nCivID)) {
            nNumOfUnits = province.getArmyCivID1(nCivID);
         }

         if (nNumOfUnits > 0) {
            Civilization civ = CFG.core.getCiv(nCivID);
            if (civ.getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_DISBAND) {
               return;
            }

            civ.setMovementPoints(civ.getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_DISBAND);
            nNumOfUnits = Math.min(province.getArmyCivID1(nCivID), nNumOfUnits);
            if (nNumOfUnits <= 0) {
               return;
            }

            civ.setNumberOfUnits(civ.getNumberOfUnits() - nNumOfUnits);
            province.updateArmy4(nCivID, province.getArmyCivID1(nCivID) - nNumOfUnits);
            int nNeighboring = 1;

            for (int i = 0; i < province.getNeighProvincesSize(); i++) {
               if (CFG.core.getProv(province.getNeighProvinces(i)).getCivId() == nCivID) {
                  nNeighboring++;
               }
            }

            int nPop = (int)Math.ceil(nNumOfUnits * GameValues.gvArmyDisband.DISBAND_ARMY_RETURN_AS_POPULATION_MODIFIER);
            nNumOfUnits -= nPop;
            province.getPop().setPopulationOfCivID(nCivID, province.getPop().getPopulationOfCivID(nCivID) + (int)Math.ceil(nPop / nNeighboring));
            nPop -= (int)Math.ceil(nPop / nNeighboring);
            if (--nNeighboring > 0) {
               for (int i = 0; i < province.getNeighProvincesSize(); i++) {
                  if (CFG.core.getProv(province.getNeighProvinces(i)).getCivId() == nCivID) {
                     province.getPop()
                        .setPopulationOfCivID(
                           CFG.core.getProv(province.getNeighProvinces(i)).getCivId(),
                           province.getPop().getPopulationOfCivID(CFG.core.getProv(province.getNeighProvinces(i)).getCivId()) + nPop / nNeighboring
                        );
                  }
               }

               nNumOfUnits += nPop - nPop / nNeighboring * nNeighboring;
            }

            if (civ.getNumOfProvs() > 0) {
               nPop = (int)Math.floor(nNumOfUnits / civ.getNumOfProvs());
               CFG.core
                  .getProv(civ.getProvID(0))
                  .getPop()
                  .setPopulationOfCivID(
                     nCivID, CFG.core.getProv(civ.getProvID(0)).getPop().getPopulationOfCivID(nCivID) + (int)Math.ceil(nNumOfUnits / civ.getNumOfProvs())
                  );

               for (int i = 1; i < civ.getNumOfProvs(); i++) {
                  CFG.core
                     .getProv(civ.getProvID(i))
                     .getPop()
                     .setPopulationOfCivID(nCivID, CFG.core.getProv(civ.getProvID(i)).getPop().getPopulationOfCivID(nCivID) + nPop);
               }
            } else {
               province.getPop().setPopulationOfCivID(nCivID, province.getPop().getPopulationOfCivID(nCivID) + nNumOfUnits);
            }
         }
      }
   }

   public final int gMARY(int nProvinceID, int nCivID) {
      int nOut = 0;
      Province_Population provincePopulation = CFG.core.getProv(nProvinceID).getPop();
      if (CFG.core.getProv(nProvinceID).getTrueOwnerOfProv() == nCivID) {
         for (int i = 0; i < provincePopulation.getNatsSize(); i++) {
            if (provincePopulation.getCivID(i) == 0) {
               nOut += (int)(provincePopulation.getPopulationID(i) * GameValues.gvArmyRecruitable.RECRUITABLE_ARMY_NEUTRAL_POP);
            } else if (nCivID == provincePopulation.getCivID(i)) {
               nOut += (int)(provincePopulation.getPopulationID(i) * GameValues.gvArmyRecruitable.RECRUITABLE_ARMY_OWN_POP);
            } else if ((int)CFG.core.getCivRelationOfCivB(nCivID, provincePopulation.getCivID(i)) == GameValues.gvDiplomacy.RELATION_AT_WAR) {
               nOut += (int)(provincePopulation.getPopulationID(i) * GameValues.gvArmyRecruitable.RECRUITABLE_ARMY_OTHER_POP_AT_WAR);
            } else if (CFG.core.getCiv(nCivID).getAlliance() > 0
               && CFG.core.getCiv(nCivID).getAlliance() == CFG.core.getCiv(provincePopulation.getCivID(i)).getAlliance()) {
               nOut += (int)(provincePopulation.getPopulationID(i) * GameValues.gvArmyRecruitable.RECRUITABLE_ARMY_OTHER_POP_ALLIANCE);
            } else {
               nOut += (int)(provincePopulation.getPopulationID(i) * GameValues.gvArmyRecruitable.RECRUITABLE_ARMY_OTHER_POP);
            }
         }
      } else {
         for (int i = 0; i < provincePopulation.getNatsSize(); i++) {
            if (nCivID == provincePopulation.getCivID(i)) {
               nOut += (int)(provincePopulation.getPopulationID(i) * GameValues.gvArmyRecruitable.RECRUITABLE_ARMY_OWN_POP_OCCUPIED);
            }
         }
      }

      return (int)Math.min(
         nOut * (1.0F + GameValues.gvTechnology.PER_POINT_RECRUITABLE * CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_RECRUITABLE),
         provincePopulation.getPops()
      );
   }

   public final void updateInGame_Date() {
      CFG.menus.getInGameMenu().getMenuElem(4).setWidthE(1);
      CFG.menus.getInGameMenu().getMenuElem(4).setTextE(GameCalendar.getCurrDate());
      CFG.menus.getInGameMenu().getMenuElem(5).setWidthE(1);
      CFG.menus.getInGameMenu().getMenuElem(5).setTextE(CFG.lang.get("Turn") + ": " + GameCalendar.TURNID);
   }

   public void updateInGame_ProvinceInfo() {
      if (Menu_InGame_ProvInfo.getUseSmallProvinceInfo()) {
         this.updateInGame_ProvinceInfoSmall();
      } else {
         this.updateInGame_ProvinceInfoBig();
      }
   }

   public void updateInGame_ProvinceInfoBig() {
      try {
         CFG.ACTIVE_PROVINCE_INFO = CFG.chosenProvinceID >= 0 ? CFG.chosenProvinceID : CFG.core.getActiveProvID();
         if (CFG.ACTIVE_PROVINCE_INFO < 0) {
            Menu_InGame_ProvInfo.iMaxWidth = 0;
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(27).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(28).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(29).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(30).setVisibleE(false);
            return;
         }

         if (CFG.FOG_OF_WAR == 2 && !CFG.getMetProv(CFG.ACTIVE_PROVINCE_INFO)) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.lang.get("Undiscovered"));
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-3);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(27).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(28).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(29).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(30).setVisibleE(false);
         } else if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getWastelandLvl() >= 0) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.lang.get("Wasteland"));
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-2);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(27).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(28).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(29).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(30).setVisibleE(false);
         } else if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getSeaProv()) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(2)
               .setTextE(
                  CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName().length() > 0
                     ? CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName()
                     : CFG.lang.get("Sea")
               );
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-1);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(27).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(28).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(29).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(30).setVisibleE(false);
         } else {
            if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName().length() > 0) {
               CFG.core.updateProvNameWidth(CFG.ACTIVE_PROVINCE_INFO);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(true);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setTextE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName());
            } else {
               CFG.core.updateProvNameWidth("Fokus");
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(true);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setTextE(CFG.lang.get("Fokus"));
            }

            try {
               CFG.menus.getInGameProvInfo().getMenuElem(1).setCurr(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId());
            } catch (Exception ex) {
               CFG.menus.getInGameProvInfo().getMenuElem(1).setCurr(0);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).getCivName());
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId());
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getRevRisk() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(8).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getRevRisk() * 100.0F) + "%");
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            int nPop = CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getPop().getPops();
            CFG.menus.getInGameProvInfo().getMenuElem(4).setTextE(nPop < 1000000 ? CFG.getNumberWthSpaces("" + nPop) : CFG.getNumber_SHORT(nPop));
            CFG.menus.updateInGame_ProvinceInfoGraph(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(true);
            int religionID = Math.min(
               Math.max(0, CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getTrueOwnerOfProv()).getReligionID()),
               CFG.religionManager.getReligionsSize() - 1
            );
            CFG.menus.getInGameProvInfo().getMenuElem(9).setCurr(religionID);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setTextE(CFG.religionManager.getReligion(religionID).Name);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getHappi() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(10).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getHappi() * 100.0F) + "%");
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(7)
               .setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getGrowthRate_Pop_WithFarm_WithTerrain() * 100.0F));
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(7)
               .setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getGrowthRate_Pop_WithFarm_WithTerrain() * 100.0F) + "%");
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(true);
            int nEco = CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getEco();
            CFG.menus.getInGameProvInfo().getMenuElem(11).setTextE(nEco < 100000 ? CFG.getNumberWthSpaces("" + nEco) : CFG.getNumber_SHORT(nEco));
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(12)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isFestivalOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(12)
                  .setTextE("" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isFestivalOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO));
            }

            if (CFG.menus.getVisibleInGame_CensusOfProvince()) {
               CFG.menus.rebuildInGame_CensusOfProvince(CFG.ACTIVE_PROVINCE_INFO);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getProviStability() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(13).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getProviStability() * 100.0F) + "%");
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(true);
            Menu_InGame_ProvInfo.updateBuildingsList(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setTextE("" + CFG.core.getProvinceValue(CFG.ACTIVE_PROVINCE_INFO));
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(16)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isAssimilateOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(16)
                  .setTextE(
                     "" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isAssimilateOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO)
                  );
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(17)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(17)
                  .setTextE("" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO));
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(18)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_Devel(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(18)
                  .setTextE(
                     "" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_TurnsLeft_Devel(CFG.ACTIVE_PROVINCE_INFO)
                  );
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(19)
               .setVisibleE(
                  !CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsSupplied() && CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsNotSuppliedForXTurns() > 0
               );
            if (CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(19).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsNotSuppliedForXTurns());
            }

            if (!CFG.SPECTATOR_MODE && CFG.FOG_OF_WAR != 0 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getFog(CFG.ACTIVE_PROVINCE_INFO)) {
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            } else {
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDefensivePosition() > 0);
               if (CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()) {
                  CFG.menus.getInGameProvInfo().getMenuElem(20).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDefensivePosition());
               }
            }

            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.provincePlague != null);
            if (CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()) {
               float provinceDeaths = CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.provincePlague.iDeaths;
               String provinceDeathsText = "";
               if (provinceDeaths < 1.0F && provinceDeaths > -1.0F) {
                  provinceDeathsText = CFG.getPrecision2(provinceDeaths, 100);
               } else if (provinceDeaths < 10.0F && provinceDeaths > -10.0F) {
                  provinceDeathsText = CFG.getPrecision2(provinceDeaths, 10);
               } else if (provinceDeaths < 100.0F && provinceDeaths > -100.0F) {
                  provinceDeathsText = CFG.getPrecision2(provinceDeaths, 1);
               } else {
                  provinceDeathsText = CFG.getNumber_SHORT((int)provinceDeaths);
               }

               CFG.menus.getInGameProvInfo().getMenuElem(21).setTextE(provinceDeathsText);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iNewColonyBonus > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(22).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iNewColonyBonus);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iSupportRebelsSize > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(23).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(23).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDeveLvl() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(25).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDeveLvl() * 100.0F) / 100.0F);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(true);
            float provinceIncome = CFG.gameUpdate.getProvIncomeAndExpenses_Total(CFG.ACTIVE_PROVINCE_INFO);
            String provinceIncomeText = "";
            if (provinceIncome < 1.0F && provinceIncome > -1.0F) {
               provinceIncomeText = CFG.getPrecision2(provinceIncome, 100);
            } else if (provinceIncome < 10.0F && provinceIncome > -10.0F) {
               provinceIncomeText = CFG.getPrecision2(provinceIncome, 10);
            } else if (provinceIncome < 100.0F && provinceIncome > -100.0F) {
               provinceIncomeText = CFG.getPrecision2(provinceIncome, 1);
            } else {
               provinceIncomeText = CFG.getNumber_SHORT((int)provinceIncome);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(26).setCurr((int)provinceIncome);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setTextE(provinceIncomeText);
            CFG.menus.getInGameProvInfo().getMenuElem(27).setVisibleE(CFG.core.isInvestForeignGold(CFG.ACTIVE_PROVINCE_INFO) > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(27).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(27).setTextE("" + CFG.core.isInvestForeignGold(CFG.ACTIVE_PROVINCE_INFO));
            }

            CFG.menus.getInGameProvInfo().getMenuElem(28).setVisibleE(CFG.core.isBuildForeignGold(CFG.ACTIVE_PROVINCE_INFO) > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(28).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(28).setTextE("" + CFG.core.isBuildForeignGold(CFG.ACTIVE_PROVINCE_INFO));
            }

            CFG.menus.getInGameProvInfo().getMenuElem(29).setVisibleE(CFG.core.isPropagandaOrganized(CFG.ACTIVE_PROVINCE_INFO) > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(29).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(29).setTextE("" + CFG.core.isPropagandaOrganized(CFG.ACTIVE_PROVINCE_INFO));
            }

            CFG.menus.getInGameProvInfo().getMenuElem(30).setVisibleE(!CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provinceVolunteerArmySent.isEmpty());
            if (CFG.menus.getInGameProvInfo().getMenuElem(30).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(30).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provinceVolunteerArmySent.size());
            }

            if (!CFG.SPECTATOR_MODE && GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES && CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId() == 0) {
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(27).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(28).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(29).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(30).setVisibleE(false);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);

         try {
            Menu_InGame_ProvInfo.iMaxWidth = 0;
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(27).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(28).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(29).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(30).setVisibleE(false);
         } catch (Exception var6) {
         }
      }

      this.updateInGame_ProvinceInfo_PosXBig();
   }

   public final void updateInGame_ProvinceInfo_PosXBig() {
      try {
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(8)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(1).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(1).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(9)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(1).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(1).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(10)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(7).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(7).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(11)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(9).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(13)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(10).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(10).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(15)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(13).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(13).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(25)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE() + CFG.PADD);
         List<Integer> nX = new ArrayList<>();
         List<Integer> nY = new ArrayList<>();
         List<Integer> nH = new ArrayList<>();
         int buttonH = (CFG.menus.getInGameProvInfo().getHeightM() - CFG.PADD * 4) / 3;
         int buttonW = CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE();
         nX.add(CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE() + CFG.PADD);
         nY.add(CFG.PADD);
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nX.add(CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE() + CFG.PADD);
         nY.add(CFG.PADD * 2 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nX.add(CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE() + CFG.PADD);
         nY.add(CFG.PADD * 3 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(10).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 2
               + Menu_InGame_ProvInfo.tier4Width
         );
         nY.add(CFG.PADD);
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 2
               + Menu_InGame_ProvInfo.tier4Width
         );
         nY.add(CFG.PADD * 2 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 2
               + Menu_InGame_ProvInfo.tier4Width
         );
         nY.add(CFG.PADD * 3 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(10).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 3
               + Menu_InGame_ProvInfo.tier4Width * 2
         );
         nY.add(CFG.PADD);
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 3
               + Menu_InGame_ProvInfo.tier4Width * 2
         );
         nY.add(CFG.PADD * 2 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 3
               + Menu_InGame_ProvInfo.tier4Width * 2
         );
         nY.add(CFG.PADD * 3 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(10).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 4
               + Menu_InGame_ProvInfo.tier4Width * 3
         );
         nY.add(CFG.PADD);
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 4
               + Menu_InGame_ProvInfo.tier4Width * 3
         );
         nY.add(CFG.PADD * 2 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 4
               + Menu_InGame_ProvInfo.tier4Width * 3
         );
         nY.add(CFG.PADD * 3 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(10).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 5
               + Menu_InGame_ProvInfo.tier4Width * 4
         );
         nY.add(CFG.PADD);
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 5
               + Menu_InGame_ProvInfo.tier4Width * 4
         );
         nY.add(CFG.PADD * 2 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 5
               + Menu_InGame_ProvInfo.tier4Width * 4
         );
         nY.add(CFG.PADD * 3 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(10).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 6
               + Menu_InGame_ProvInfo.tier4Width * 5
         );
         nY.add(CFG.PADD);
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 6
               + Menu_InGame_ProvInfo.tier4Width * 5
         );
         nY.add(CFG.PADD * 2 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nX.add(
            CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE()
               + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE()
               + CFG.PADD * 6
               + Menu_InGame_ProvInfo.tier4Width * 5
         );
         nY.add(CFG.PADD * 3 + CFG.menus.getInGameProvInfo().getMenuElem(8).getHeightE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getHeightE());
         nH.add(CFG.menus.getInGameProvInfo().getMenuElem(10).getHeightE());
         int buttonsAdded = 0;
         if (CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(20).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(20).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(20).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(20).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(12).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(12).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(12).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(12).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(16).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(16).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(16).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(16).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(17).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(17).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(17).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(17).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(18).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(18).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(18).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(18).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(19).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(19).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(19).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(19).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(22).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(22).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(22).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(22).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(23).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(23).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(23).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(23).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(23).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(21).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(21).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(21).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(21).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(27).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(27).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(27).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(27).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(27).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(28).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(28).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(28).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(28).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(28).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(29).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(29).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(29).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(29).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(29).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(30).getVisibleE()) {
            CFG.menus.getInGameProvInfo().getMenuElem(30).setPosX(nX.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(30).setPosY(nY.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(30).setHeightE(nH.get(buttonsAdded));
            CFG.menus.getInGameProvInfo().getMenuElem(30).setWidthE(Menu_InGame_ProvInfo.tier4Width);
            buttonsAdded++;
         }

         nX.clear();
         nY.clear();
         nH.clear();
         Menu_InGame_ProvInfo.iMaxWidth = 1;
         if (CFG.menus.getInGameProvInfo().getMenuElem(2).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(2).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(2).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(3).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(3).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(3).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(8).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(9).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(9).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(10).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(10).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(10).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(11).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(11).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(11).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(13).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(13).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(13).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(15).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(21).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(21).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(22).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(22).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(23).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(23).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(23).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(25).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(25).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(25).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(27).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(27).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(27).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(28).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(28).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(28).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(29).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(29).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(29).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(30).getVisibleE()) {
            Menu_InGame_ProvInfo.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(30).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(30).getWidthE(),
               Menu_InGame_ProvInfo.iMaxWidth
            );
         }

         Menu_InGame_ProvInfo.iMaxWidth = Menu_InGame_ProvInfo.iMaxWidth + CFG.PADD;
         if (Menu_InGame_ProvInfo.iMaxWidth + CFG.GAMEWIDTH - CFG.menus.getInGameProvInfo().getMenuElem(0).getPosXE() + CFG.PADD * 2 >= CFG.GAMEWIDTH * 0.8F) {
            Menu_InGame_ProvInfo.iMaxWidth = -1;
         }
      } catch (Exception var7) {
      }
   }

   protected final void updateInGame_ProvinceInfoSmall() {
      try {
         CFG.ACTIVE_PROVINCE_INFO = CFG.chosenProvinceID >= 0 ? CFG.chosenProvinceID : CFG.core.getActiveProvID();
         if (CFG.ACTIVE_PROVINCE_INFO < 0) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = 0;
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
            return;
         }

         if (CFG.FOG_OF_WAR == 2 && !CFG.getMetProv(CFG.ACTIVE_PROVINCE_INFO)) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.lang.get("Undiscovered"));
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-3);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
         } else if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getWastelandLvl() >= 0) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.lang.get("Wasteland"));
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-2);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
         } else if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getSeaProv()) {
            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(2)
               .setTextE(
                  CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName().length() > 0
                     ? CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName()
                     : CFG.lang.get("Sea")
               );
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(-1);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(5).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
         } else {
            if (CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName().length() > 0) {
               CFG.core.updateProvNameWidth(CFG.ACTIVE_PROVINCE_INFO);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(true);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setTextE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getName());
            } else {
               CFG.core.updateProvNameWidth("Fokus");
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(true);
               CFG.menus.getInGameProvInfo().getMenuElem(1).setTextE(CFG.lang.get("Fokus"));
            }

            CFG.menus.getInGameProvInfo().getMenuElem(2).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(2).setTextE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).getCivName());
            CFG.menus.getInGameProvInfo().getMenuElem(2).setCurr(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId());
            CFG.menus.getInGameProvInfo().getMenuElem(3).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(3).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(25).setTextE("" + CFG.core.getProvinceValue(CFG.ACTIVE_PROVINCE_INFO));
            CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(4).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            int nPop = CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getPop().getPops();
            CFG.menus.getInGameProvInfo().getMenuElem(4).setTextE(nPop < 1000000 ? CFG.getNumberWthSpaces("" + nPop) : CFG.getNumber_SHORT(nPop));
            CFG.menus.updateInGame_ProvinceInfoGraph(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(6).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(9)
               .setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getGrowthRate_Pop_WithFarm_WithTerrain() * 100.0F));
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(9)
               .setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getGrowthRate_Pop_WithFarm_WithTerrain() * 100.0F) + "%");
            CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(true);
            int nEco = CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getEco();
            CFG.menus.getInGameProvInfo().getMenuElem(7).setTextE(nEco < 100000 ? CFG.getNumberWthSpaces("" + nEco) : CFG.getNumber_SHORT(nEco));
            CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(10).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDeveLvl() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(10).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDeveLvl() * 100.0F) / 100.0F);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(11).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getHappi() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(11).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getHappi() * 100.0F) + "%");
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(12)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isFestivalOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(12)
                  .setTextE("" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isFestivalOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO));
            }

            if (CFG.menus.getVisibleInGame_CensusOfProvince()) {
               CFG.menus.rebuildInGame_CensusOfProvince(CFG.ACTIVE_PROVINCE_INFO);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(13).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getProviStability() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(13).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getProviStability() * 100.0F) + "%");
            CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(true);
            Menu_InGame_ProvInfoSmall.updateBuildingsList(CFG.ACTIVE_PROVINCE_INFO);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(15).setCurr((int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getRevRisk() * 100.0F));
            CFG.menus.getInGameProvInfo().getMenuElem(15).setTextE("" + (int)(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getRevRisk() * 100.0F) + "%");
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(16)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isAssimilateOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(16)
                  .setTextE(
                     "" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isAssimilateOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO)
                  );
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(17)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(17)
                  .setTextE("" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_TurnsLeft(CFG.ACTIVE_PROVINCE_INFO));
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(18)
               .setVisibleE(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_Devel(CFG.ACTIVE_PROVINCE_INFO));
            if (CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()) {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(18)
                  .setTextE(
                     "" + CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).isInvestOrganized_TurnsLeft_Devel(CFG.ACTIVE_PROVINCE_INFO)
                  );
            }

            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(19)
               .setVisibleE(
                  !CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsSupplied() && CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsNotSuppliedForXTurns() > 0
               );
            if (CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(19).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getIsNotSuppliedForXTurns());
            }

            if (!CFG.SPECTATOR_MODE && CFG.FOG_OF_WAR != 0 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getFog(CFG.ACTIVE_PROVINCE_INFO)) {
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
            } else {
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDefensivePosition() > 0);
               if (CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()) {
                  CFG.menus.getInGameProvInfo().getMenuElem(20).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getDefensivePosition());
               }
            }

            CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.provincePlague != null);
            if (CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(21).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.provincePlague.iDeaths);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iNewColonyBonus > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(22).setTextE("" + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iNewColonyBonus);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).provGD.iSupportRebelsSize > 0);
            if (CFG.menus.getInGameProvInfo().getMenuElem(23).getVisibleE()) {
               CFG.menus.getInGameProvInfo().getMenuElem(23).setCurr(CFG.ACTIVE_PROVINCE_INFO);
            }

            CFG.menus.getInGameProvInfo().getMenuElem(24).setVisibleE(true);
            CFG.menus
               .getInGameProvInfo()
               .getMenuElem(24)
               .setTextE(
                  ""
                     + (
                        CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighProvincesSize()
                           + CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getNeighSeaProvincesSize()
                     )
               );
            CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(true);
            CFG.menus.getInGameProvInfo().getMenuElem(26).setCurr(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId());

            try {
               CFG.menus
                  .getInGameProvInfo()
                  .getMenuElem(8)
                  .setTextE(CFG.religionManager.getReligion(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).getReligionID()).getName());
               CFG.menus.getInGameProvInfo().getMenuElem(8).setCurr(CFG.core.getCiv(CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId()).getReligionID());
               CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(true);
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            if (!CFG.SPECTATOR_MODE && GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES && CFG.core.getProv(CFG.ACTIVE_PROVINCE_INFO).getCivId() == 0) {
               CFG.menus.getInGameProvInfo().getMenuElem(1).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(4).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(7).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(8).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(9).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(10).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(11).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(12).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(13).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(14).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(15).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(16).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(17).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(18).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(19).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(20).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(21).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(22).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(23).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(25).setVisibleE(false);
               CFG.menus.getInGameProvInfo().getMenuElem(26).setVisibleE(false);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      this.updateInGame_ProvinceInfo_PosXSmall();
   }

   public final void takeNextTurn() {
      if (CFG.menus.getVisibleInGame_Event()) {
         CFG.menus.centerInGame_Event();
      } else {
         if (!CFG.SPECTATOR_MODE && this.activeTurnAction == GameAction.TurnStates.INPUT_ORDERS) {
            for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).requestsResponse
                  && CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).numOfTurnsLeft <= 1) {
                  this.checkMessagesPauseRTS();
                  CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).onAction(i);
                  CFG.toastM.addM(CFG.lang.get("TheMessageRequiresAResponse"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                  CFG.toastM.setTimeInView(2500);
                  return;
               }
            }

            this.checkMessagesPauseRTS();
         }

         this.nextTurn();
      }
   }

   protected final void updateInGame_ProvinceInfo_PosXSmall() {
      try {
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(3)
            .setPosX(
               CFG.menus.getInGameProvInfo().getMenuElem(2).getPosXE()
                  + CFG.menus.getInGameProvInfo().getMenuElem(2).getWidthE()
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(8)
            .setPosX(
               CFG.menus.getInGameProvInfo().getMenuElem(3).getPosXE()
                  + CFG.menus.getInGameProvInfo().getMenuElem(3).getWidthE()
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(25)
            .setPosX(
               CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                  + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(9)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(7).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(7).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(10)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(7).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(7).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(11)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(9).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(12)
            .setPosX(
               CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                  + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(13)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(10).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(10).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(15)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(13).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(13).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(16)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                        : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(17)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                              : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(18)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                    : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(19)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                          : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(20)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                          : (
                                             CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                                ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                                : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                          )
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(21)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                                          : (
                                             CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                                ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                                : (
                                                   CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                                      ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                                         + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                                      : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                                                         + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                                )
                                          )
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(22)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(21).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(21).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                                          : (
                                             CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                                                ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                                                : (
                                                   CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                                      ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE()
                                                         + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                                      : (
                                                         CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                                            ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                                               + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                                            : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                                                               + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(23)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(22).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(22).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(21).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(21).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE()
                                          : (
                                             CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                                                ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                                                : (
                                                   CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                                                      ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE()
                                                         + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                                                      : (
                                                         CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                                            ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE()
                                                               + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                                            : (
                                                               CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                                                  ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                                                     + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                                                  : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                                                                     + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         Menu_InGame_ProvInfoSmall.iMaxWidth = 1;
         if (CFG.menus.getInGameProvInfo().getMenuElem(2).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(2).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(2).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(3).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(3).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(3).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(8).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(9).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(9).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(10).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(10).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(10).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(11).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(11).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(11).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(13).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(13).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(13).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(15).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(21).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(21).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(22).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(22).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(23).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(23).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(23).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(25).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(25).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(25).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         Menu_InGame_ProvInfoSmall.iMaxWidth = Menu_InGame_ProvInfoSmall.iMaxWidth + CFG.PADD * 2;
         if (Menu_InGame_ProvInfoSmall.iMaxWidth + CFG.GAMEWIDTH - CFG.menus.getInGameProvInfo().getMenuElem(5).getPosXE() + CFG.PADD * 2
            >= CFG.GAMEWIDTH * 0.9F) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = -1;
         }
      } catch (Exception var2) {
      }
   }

   public final void updateCivsHappiness_New() {
      for (int i = 1 + GameCalendar.TURNID % GameValues.gvUpdate.UPDATE_CIV_HAPPINESS;
         i < CFG.core.getCivsSize();
         i += GameValues.gvUpdate.UPDATE_CIV_HAPPINESS
      ) {
         this.updateCivsHappiness(i);
      }
   }

   public final void updateCivsHappiness_AllCivs() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         this.updateCivsHappiness(i);
      }
   }

   public final void updateCivsHappiness(int nCivID) {
      CFG.core.getCiv(nCivID).setHappiness((int)(this.getCivHappiness(nCivID) * 100.0F));
   }

   public final float getCivHappiness(int nCivID) {
      float tHappiness = 0.0F;
      Civilization civ = CFG.core.getCiv(nCivID);
      civ.provincesWithLowHappiness.clear();

      for (int i = 0; i < civ.getNumOfProvs(); i++) {
         tHappiness += CFG.core.getProv(civ.getProvID(i)).getHappi();
         if (civ.civGD.civPers.MIN_PROVINCE_HAPPINESS_RUN_FESTIVAL > CFG.core.getProv(civ.getProvID(i)).getHappi()
            && !civ.isFestivalOrganized(civ.getProvID(i))) {
            civ.provincesWithLowHappiness.add(civ.getProvID(i));
         }
      }

      return tHappiness / civ.getNumOfProvs();
   }

   protected final void updateInGame_ProvinceInfo_PosXSmallClassic() {
      try {
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(3)
            .setPosX(
               CFG.menus.getInGameProvInfo().getMenuElem(2).getPosXE()
                  + CFG.menus.getInGameProvInfo().getMenuElem(2).getWidthE()
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(8)
            .setPosX(
               CFG.menus.getInGameProvInfo().getMenuElem(3).getPosXE()
                  + CFG.menus.getInGameProvInfo().getMenuElem(3).getWidthE()
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(25)
            .setPosX(
               CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                  + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(9)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(4).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(4).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(10)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(7).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(7).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(11)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(9).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(12)
            .setPosX(
               CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                  + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(13)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(10).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(10).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(15)
            .setPosX(CFG.menus.getInGameProvInfo().getMenuElem(13).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(13).getWidthE() + CFG.PADD);
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(16)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                        : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(17)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                              : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(18)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                    : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(19)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                          : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(20)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                          : (
                                             CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                                ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                                : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                          )
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(21)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                                          : (
                                             CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                                ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                                : (
                                                   CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                                      ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                                         + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                                      : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                                                         + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                                )
                                          )
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(22)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(21).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(21).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                                          : (
                                             CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                                                ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                                                : (
                                                   CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                                      ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE()
                                                         + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                                      : (
                                                         CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                                            ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                                               + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                                            : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                                                               + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         CFG.menus
            .getInGameProvInfo()
            .getMenuElem(23)
            .setPosX(
               (
                     CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()
                        ? CFG.menus.getInGameProvInfo().getMenuElem(22).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(22).getWidthE()
                        : (
                           CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()
                              ? CFG.menus.getInGameProvInfo().getMenuElem(21).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(21).getWidthE()
                              : (
                                 CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()
                                    ? CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE()
                                    : (
                                       CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()
                                          ? CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE()
                                             + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE()
                                          : (
                                             CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()
                                                ? CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE()
                                                   + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE()
                                                : (
                                                   CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()
                                                      ? CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE()
                                                         + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE()
                                                      : (
                                                         CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()
                                                            ? CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE()
                                                               + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE()
                                                            : (
                                                               CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()
                                                                  ? CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE()
                                                                     + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE()
                                                                  : CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE()
                                                                     + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE()
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
                  - IMGManager.getIMG(Images.botLeft).getWidth() / 2
            );
         Menu_InGame_ProvInfoSmall.iMaxWidth = 1;
         if (CFG.menus.getInGameProvInfo().getMenuElem(2).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(2).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(2).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(3).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(3).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(3).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(8).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(8).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(8).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(9).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(9).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(9).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(10).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(10).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(10).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(11).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(11).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(11).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(12).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(12).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(12).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(13).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(13).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(13).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(15).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(15).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(15).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(16).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(16).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(16).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(17).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(17).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(17).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(18).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(18).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(18).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(19).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(19).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(19).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(20).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(20).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(20).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(21).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(21).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(21).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(22).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(22).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(22).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(23).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(23).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(23).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         if (CFG.menus.getInGameProvInfo().getMenuElem(25).getVisibleE()) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = Math.max(
               CFG.menus.getInGameProvInfo().getMenuElem(25).getPosXE() + CFG.menus.getInGameProvInfo().getMenuElem(25).getWidthE(),
               Menu_InGame_ProvInfoSmall.iMaxWidth
            );
         }

         Menu_InGame_ProvInfoSmall.iMaxWidth = Menu_InGame_ProvInfoSmall.iMaxWidth + CFG.PADD * 2;
         if (Menu_InGame_ProvInfoSmall.iMaxWidth + CFG.GAMEWIDTH - CFG.menus.getInGameProvInfo().getMenuElem(5).getPosXE() + CFG.PADD * 2
            >= CFG.GAMEWIDTH * 0.8F) {
            Menu_InGame_ProvInfoSmall.iMaxWidth = -1;
         }
      } catch (Exception var2) {
      }
   }

   public final List<Integer> getCoalitionCivs(int civID) {
      List<Integer> civAllies = AIPlaystyle.declareWar_AlliesDefender2(civID);
      Civilization civ = CFG.core.getCiv(civID);
      int civArmyAllies = Math.max(0, civ.getNumberOfUnits())
         + (int)(
            ((float)Math.max(0L, civ.getGold()) + Math.max(0, civ.iBudget) * GameValues.gvWar.COALITION_BUDGET_AGAINST_MODIFIER)
               / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
         );
      int coalitionArmy = 0;

      for (int a = civAllies.size() - 1; a >= 0; a--) {
         civArmyAllies += CFG.core.getCiv(civAllies.get(a)).getNumberOfUnits()
            + (int)(
               (
                     (float)Math.max(0L, CFG.core.getCiv(civAllies.get(a)).getGold())
                        + Math.max(0, CFG.core.getCiv(civAllies.get(a)).iBudget) * GameValues.gvWar.COALITION_BUDGET_AGAINST_MODIFIER
                  )
                  / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
            );
      }

      List<Integer> possibleCivs = new ArrayList<>();

      for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
         if (civ.civNeighbors.civs.get(i).civID != civID
            && !civAllies.contains(civ.civNeighbors.civs.get(i).civID)
            && !possibleCivs.contains(civ.civNeighbors.civs.get(i).civID)) {
            possibleCivs.add(civ.civNeighbors.civs.get(i).civID);
            coalitionArmy += CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).getNumberOfUnits();
         }
      }

      if (possibleCivs.isEmpty() || civArmyAllies > coalitionArmy * GameValues.gvWar.COALITION_ARMY_MODIFIER) {
         for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
            for (int j = 0; j < CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civsSize; j++) {
               if (CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID != civID
                  && !civAllies.contains(CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID)
                  && !possibleCivs.contains(CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID)) {
                  possibleCivs.add(CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID);
                  coalitionArmy += CFG.core.getCiv(CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID).getNumberOfUnits();
                  if (civArmyAllies < coalitionArmy * GameValues.gvWar.COALITION_ARMY_MODIFIER) {
                     break;
                  }
               }
            }
         }
      }

      return possibleCivs;
   }

   public int fightCoalition(int civID) {
      List<Integer> coalition = this.getCoalitionCivs(civID);
      if (coalition.isEmpty()) {
         return -1;
      }

      int bestID = 0;

      for (int i = 1; i < coalition.size(); i++) {
         if (CFG.core.getCiv(coalition.get(i)).getRankPos() < CFG.core.getCiv(coalition.get(bestID)).getRankPos()) {
            bestID = i;
         }
      }

      CFG.core.declareWar(coalition.get(bestID), civID, true);
      int tWarID = CFG.core.getWarID(coalition.get(bestID), civID);
      int out = coalition.get(bestID);
      coalition.remove(bestID);
      if (tWarID >= 0) {
         for (int i = 1; i < coalition.size(); i++) {
            CFG.core.joinWar(coalition.get(i), civID, tWarID);
         }

         if (CFG.core.getCiv(civID).getIsPlayer()) {
            for (int i = 1; i < coalition.size(); i++) {
               for (int a = 0; a < CFG.core.getCiv(coalition.get(i)).getNumOfProvs(); a++) {
                  CFG.core.getProv(CFG.core.getCiv(coalition.get(i)).getProvID(a)).updateDrawArmyInProv();
               }
            }
         }
      }

      return out;
   }

   public final void buildRank_Score() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         this.buildRank_Score(i);
      }

      this.buildRank_Positions();
   }

   public final void buildRank_Score(int nCivID) {
      CFG.core
         .getCiv(nCivID)
         .setRankScore(this.buildRank_Score_Population(nCivID) + this.buildRank_Score_Economy(nCivID) + this.buildRank_Score_Prestige(nCivID));
   }

   public final void buildRank_Positions() {
      List<Integer> tCivIDs = new ArrayList<>();
      int rankingMaxCivs = 0;
      if (CFG.core.getSortedCivsSize() > 0) {
         if (CFG.core.getSortedCivsSize() != CFG.core.getCivsSize() - 1) {
            CFG.core.sortCivilizationsAZ();
         }

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            tCivIDs.add(CFG.core.getSortedCivsAZ(i - 1));
         }
      } else {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            tCivIDs.add(i);
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            rankingMaxCivs++;
         }
      }

      int tRank = 1;
      int tAddID = 0;

      while (!tCivIDs.isEmpty()) {
         tAddID = 0;

         for (int i = tCivIDs.size() - 1; i > 0; i--) {
            if (CFG.core.getCiv(tCivIDs.get(tAddID)).getRankScore() < CFG.core.getCiv(tCivIDs.get(i)).getRankScore()) {
               tAddID = i;
            }
         }

         CFG.core.getCiv(tCivIDs.get(tAddID)).setRankPos(tRank++);
         tCivIDs.remove(tAddID);
      }

      CFG.numGold = (int)Math.min(
         GameValues.gvRankStars.GOLD_RANK_CIVS_MAX,
         Math.max(GameValues.gvRankStars.GOLD_RANK_CIVS_MIN, Math.ceil(rankingMaxCivs * GameValues.gvRankStars.GOLD_RANK_CIVS_PERCENT))
      );
      CFG.numSilver = CFG.numGold
         + (int)Math.min(
            GameValues.gvRankStars.SILVER_RANK_CIVS_MAX,
            Math.max(GameValues.gvRankStars.SILVER_RANK_CIVS_MIN, Math.ceil(rankingMaxCivs * GameValues.gvRankStars.SILVER_RANK_CIVS_PERCENT))
         );
      CFG.numBronze = CFG.numSilver
         + Math.max(GameValues.gvRankStars.BRONZE_RANK_CIVS_MIN, (int)(rankingMaxCivs * GameValues.gvRankStars.BRONZE_RANK_CIVS_PERCENT));
   }

   public final int buildRank_Score_Population(int nCivID) {
      float nScore = 0.0F;
      float nTech = Math.min(1.0F, CFG.core.getCiv(nCivID).getTechLevel());

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         Province province = CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i));

         for (int j = 0; j < province.getPop().getNatsSize(); j++) {
            nScore += province.getPop().getPopulationID(j)
               / (CFG.core.getGameScenars().getScenario_StartingPopulation() / GameValues.gvRankScore.POP_RANK_SCORE_POP_DIVISOR)
               * (
                  province.getPop().getCivID(j) == nCivID
                     ? GameValues.gvRankScore.POP_RANK_SCORE_SAME_CIV_WEIGHT
                     : GameValues.gvRankScore.POP_RANK_SCORE_FOREIGN_CIV_WEIGHT
               )
               * (
                  GameValues.gvRankScore.POP_RANK_SCORE_STABILITY_MODIFIER_BASE
                     + GameValues.gvRankScore.POP_RANK_SCORE_STABILITY_WEIGHT * province.getProviStability()
               )
               * (GameValues.gvRankScore.POP_RANK_SCORE_TECH_MODIFIER_BASE + GameValues.gvRankScore.POP_RANK_SCORE_TECH_WEIGHT * nTech)
               * (province.isOccupied() ? GameValues.gvRankScore.POP_RANK_SCORE_OCCUPIED_PROVINCE_MODIFIER : 1.0F);
         }
      }

      return (int)Math.ceil(nScore);
   }

   public final int buildRank_Score_Economy(int nCivID) {
      float nScore = 0.0F;

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         nScore += CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getEco()
            / (CFG.core.getGameScenars().getScenario_StartingEconomy() / GameValues.gvRankScore.ECON_RANK_SCORE_ECONOMY_DIVISOR)
            * (
               GameValues.gvRankScore.ECON_RANK_SCORE_BASE_DEV_MODIFIER
                  + GameValues.gvRankScore.ECON_RANK_SCORE_DEV_WEIGHT * CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getDeveLvl()
            )
            * (
               GameValues.gvRankScore.ECON_RANK_SCORE_BASE_STABILITY_MODIFIER
                  + GameValues.gvRankScore.ECON_RANK_SCORE_STABILITY_WEIGHT * CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getProviStability()
            );
      }

      return (int)Math.ceil(nScore);
   }

   public final int buildRank_Score_Prestige(int nCivID) {
      Civilization civ = CFG.core.getCiv(nCivID);
      float nScore = 0.0F;
      float nTech = Math.min(1.0F, civ.getTechLevel());
      if (civ.getNumOfProvs() > 0) {
         for (int i = 0; i < civ.getNumOfProvs(); i++) {
            nScore += GameValues.gvRankScore.PRESTIGE_BASE_PROVINCE_SCORE
               * (
                  GameValues.gvRankScore.PRESTIGE_POP_GROWTH_BASE
                     + GameValues.gvRankScore.PRESTIGE_POP_GROWTH_WEIGHT * CFG.core.getProv(civ.getProvID(i)).getGrowthRate_Pop_WithFarm()
               )
               * (GameValues.gvRankScore.PRESTIGE_TECH_BASE + GameValues.gvRankScore.PRESTIGE_TECH_WEIGHT * nTech)
               * (
                  CFG.core.getProv(civ.getProvID(i)).getCores().getHaveACore(nCivID)
                     ? GameValues.gvRankScore.PRESTIGE_CORE_MODIFIER
                     : GameValues.gvRankScore.PRESTIGE_NONCORE_MODIFIER
               )
               * (GameValues.gvRankScore.PRESTIGE_DEV_BASE + GameValues.gvRankScore.PRESTIGE_DEV_WEIGHT * CFG.core.getProv(civ.getProvID(i)).getDeveLvl());
         }

         nScore += GameValues.gvRankScore.PRESTIGE_TECH_BONUS * civ.getTechLevel();
      }

      return (int)Math.ceil(nScore);
   }

   public final boolean isMovingArmyFromProvince(int nProvinceID, int nCivID) {
      for (int i = 0; i < CFG.core.getCiv(nCivID).moveUnitsSize(); i++) {
         if (CFG.core.getCiv(nCivID).getMoveUnits(i).getFromProviID() == nProvinceID) {
            return true;
         }
      }

      return false;
   }

   public final boolean controlsArmyInProvince(int nProvinceID) {
      return this.controlsArmyInProvince(nProvinceID, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
   }

   public final void spawnRevolutionInProvinceID(int nCivID, int nRebelsCivID, int nProvinceID, List<Integer> nProvinces, List<Integer> nOverMin) {
      String nRevTag = CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag())
         + CFG.ideologiesMgr.getIdeologyID(CFG.ideologiesMgr.REBELS_ID).getExtraTag();
      int nLastID = -1;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (this.getSpawnRebels_CivRebelsTag(i).equals(nRevTag)) {
            int tID = this.getSpawnRebels_CivRebelsTag_GetID(i);
            if (tID >= nLastID) {
               nLastID = tID + 1;
            }
         }
      }

      if (nLastID >= 0) {
         nRevTag = CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag())
            + CFG.ideologiesMgr.getIdeologyID(CFG.ideologiesMgr.REBELS_ID).getExtraTag()
            + nLastID;
      }

      List<Province_Army> tempArmies = new ArrayList<>();
      List<Integer> tempArmiesProvinces = new ArrayList<>();
      if (CFG.core.getProv(nProvinceID).getArmyID(0) > 0) {
         tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(nProvinceID).getArmyID(0), nProvinceID));
         tempArmiesProvinces.add(nProvinceID);
         CFG.core.getProv(nProvinceID).updateArmy4(0);
      }

      if (nRebelsCivID <= 0) {
         CFG.core.createScenarioAddCivilization(nRevTag, nProvinceID, false, false, true, false);

         for (int i = CFG.core.getCivsSize() - 1; i > 0; i--) {
            if (CFG.core.getCiv(i).getIdeology() == CFG.ideologiesMgr.REBELS_ID && CFG.core.getCiv(i).getCivTag().equals(nRevTag)) {
               nRebelsCivID = i;
               break;
            }
         }

         if (nRebelsCivID > 0) {
            this.spawnRevolution_UpdateCivData(nCivID, nRebelsCivID, nRevTag);
         }
      } else if (!CFG.core.getCiv(nRebelsCivID).getCivTag().equals(nRevTag)) {
         this.spawnRevolution_UpdateCivData(nCivID, nRebelsCivID, nRevTag);
      } else {
         this.spawnRevolution_UpdateCivData(nCivID, nRebelsCivID, nRevTag);
      }

      if (nRebelsCivID >= 0) {
         CFG.core.getCiv(nRebelsCivID).civGD.iRevolt_SinceTurn = GameCalendar.TURNID;
         CFG.core.getCiv(nRebelsCivID).civGD.iRevolt_LastTurnLostProvince = GameCalendar.TURNID;
         CFG.core.getCiv(nRebelsCivID).setCapitalProvID(nProvinceID);
         CFG.core.getProv(nProvinceID).setIsCapital(true);
         if (CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize() > 0) {
            for (int i = 0; i < CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize(); i++) {
               if (CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
                  CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(i).setCityLevel(CFG.getEditorCityLevel(1));
               }
            }

            CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(0).setCityLevel(CFG.getEditorCityLevel(0));
         }

         CFG.core.getProv(nProvinceID).setCivId(nRebelsCivID, true);
         CFG.core.getProv(nProvinceID).setTrueOwnerOfProv(nCivID);
         this.updateProvinceAfterRevolution(nProvinceID);
         CFG.core.getProv(nProvinceID).updateArmy4(nRebelsCivID, 0);
         CFG.core.getCiv(nRebelsCivID).setNumberOfUnits(0);
         this.spawnRevolutionaryArmy(nProvinceID, nCivID, nRebelsCivID);
         if (CFG.core.getCiv(nCivID).getIsPlayer()) {
            CFG.core.getCiv(nCivID).civGD.civDiploGD.messageBox.addMessage(new Message_Revolt(nRebelsCivID, nProvinceID));
         }

         int mainCivProvinces = 0;

         for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
            if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCivId()
               == CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getTrueOwnerOfProv()) {
               mainCivProvinces++;
            }
         }

         int revelsMaxPercOfProvinces = (int)Math.ceil(mainCivProvinces * (0.12F + CFG.oR.nextInt(15) / 100.0F));
         List<Integer> tempRevCivsIDs = new ArrayList<>();

         for (int i = 0; i < CFG.core.getProv(nProvinceID).getCores().getCivsSize(); i++) {
            if (CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCores().getCivID(i)).getNumOfProvs() == 0) {
               tempRevCivsIDs.add(CFG.core.getProv(nProvinceID).getCores().getCivID(i));
            }
         }

         List<Integer> joinProvinces = new ArrayList<>();

         for (int j = 0; j < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); j++) {
            if (!CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(j)).isCapital()
               && CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(j)).getCivId() == nCivID
               && this.getModifiedRevolutionsRisk(CFG.core.getProv(nProvinceID).getNeighProvinces(j))
                  > GameValues.gvRebels.START_UPRAISE_MIN_REV_RISK_IN_PROVINCE_TO_JOIN) {
               joinProvinces.add(CFG.core.getProv(nProvinceID).getNeighProvinces(j));
            }
         }

         if (revelsMaxPercOfProvinces <= joinProvinces.size() + 1) {
            for (int i = joinProvinces.size() - 1; i >= 0; i--) {
               boolean bRemove = true;

               for (int j = 0; j < tempRevCivsIDs.size(); j++) {
                  if (CFG.core.getProv(joinProvinces.get(i)).getCores().getHaveACore(tempRevCivsIDs.get(j))) {
                     bRemove = false;
                  }
               }

               if (bRemove) {
                  joinProvinces.remove(i);
                  if (revelsMaxPercOfProvinces >= joinProvinces.size() + 1) {
                     break;
                  }
               }
            }

            if (revelsMaxPercOfProvinces <= joinProvinces.size() + 1) {
               while (joinProvinces.size() > 0 && revelsMaxPercOfProvinces <= joinProvinces.size() + 1) {
                  joinProvinces.remove(CFG.oR.nextInt(joinProvinces.size()));
               }
            }
         } else {
            List<Integer> tempPossibleToAdd = new ArrayList<>();

            for (int i = 0; i < joinProvinces.size(); i++) {
               for (int j = 0; j < CFG.core.getProv(joinProvinces.get(i)).getNeighProvincesSize(); j++) {
                  for (int k = 0; k < tempRevCivsIDs.size(); k++) {
                     if (CFG.core.getProv(CFG.core.getProv(joinProvinces.get(i)).getNeighProvinces(j)).getCivId() == nCivID
                        && CFG.core.getProv(CFG.core.getProv(joinProvinces.get(i)).getNeighProvinces(j)).getCores().getHaveACore(tempRevCivsIDs.get(k))) {
                        boolean canBeAdded = CFG.core.getProv(joinProvinces.get(i)).getNeighProvinces(j) != nProvinceID;
                        if (canBeAdded) {
                           for (int o = 0; o < joinProvinces.size(); o++) {
                              if (CFG.core.getProv(joinProvinces.get(i)).getNeighProvinces(j) == joinProvinces.get(o)) {
                                 canBeAdded = false;
                                 break;
                              }
                           }

                           if (canBeAdded) {
                              for (int o = 0; o < tempPossibleToAdd.size(); o++) {
                                 if (tempPossibleToAdd.get(o) == CFG.core.getProv(joinProvinces.get(i)).getNeighProvinces(j)) {
                                    canBeAdded = false;
                                    break;
                                 }
                              }

                              if (canBeAdded) {
                                 tempPossibleToAdd.add(CFG.core.getProv(joinProvinces.get(i)).getNeighProvinces(j));
                              }
                           }
                        }
                     }
                  }
               }
            }

            List<Integer> sortedPossibleToAdd = new ArrayList<>();

            while (tempPossibleToAdd.size() > 0) {
               int tBest = 0;

               for (int i = 1; i < tempPossibleToAdd.size(); i++) {
                  if (CFG.core.getProv(tempPossibleToAdd.get(i)).getPop().getPops() * CFG.core.getProv(tempPossibleToAdd.get(i)).getRevRisk()
                     > CFG.core.getProv(tempPossibleToAdd.get(tBest)).getPop().getPops() * CFG.core.getProv(tempPossibleToAdd.get(tBest)).getRevRisk()) {
                     tBest = i;
                  }
               }

               sortedPossibleToAdd.add(tempPossibleToAdd.get(tBest));
               tempPossibleToAdd.remove(tBest);
            }

            for (int i = 0; i < sortedPossibleToAdd.size() && revelsMaxPercOfProvinces > joinProvinces.size() + 1; i++) {
               joinProvinces.add(sortedPossibleToAdd.get(i));
            }
         }

         for (int i = 0; i < joinProvinces.size(); i++) {
            if (CFG.core.getProv(joinProvinces.get(i)).getCivId() != nRebelsCivID) {
               if (CFG.core.getProv(joinProvinces.get(i)).getArmyID(0) > 0) {
                  tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(joinProvinces.get(i)).getArmyID(0), joinProvinces.get(i)));
                  tempArmiesProvinces.add(joinProvinces.get(i));
                  CFG.core.getProv(joinProvinces.get(i)).updateArmy4(0);
               }

               CFG.core.getProv(joinProvinces.get(i)).setCivId(nRebelsCivID, true);
               this.spawnRevolutionaryArmy(joinProvinces.get(i), nCivID, nRebelsCivID);
               this.updateProvinceAfterRevolution(joinProvinces.get(i));
            }
         }

         CFG.core.getCiv(nRebelsCivID).buildCivPersonality();

         for (int i = 0; i < tempArmies.size(); i++) {
            CFG.core.getProv(tempArmiesProvinces.get(i)).updateArmy4(tempArmies.get(i).getCivID(), tempArmies.get(i).getArmy());
            CFG.core.getCiv(tempArmies.get(i).getCivID()).newMove(tempArmiesProvinces.get(i), tempArmiesProvinces.get(i), tempArmies.get(i).getArmy(), true);

            for (int a = CFG.core.getProv(tempArmiesProvinces.get(i)).getCivsSize() - 1; a >= 0; a--) {
               if (CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nCivID
                  && CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nRebelsCivID) {
                  this.accessLost_MoveArmyToClosetsProvince(CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a), tempArmiesProvinces.get(i));
               }
            }
         }
      }
   }

   public final void aA() {
      try {
         if (!CFG.SPECTATOR_MODE) {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               if (CFG.core.getPlayer(i).playerGD.AUTO_ASSIMILATE) {
                  Civilization civ = CFG.core.getCiv(CFG.core.getPlayer(i).getCivId());
                  if (civ.getNumOfProvs() > 0
                     && civ.getDiploPoints() >= GameValues.gvAssimilate.COST_ASSIMILATE_MOVEMENT
                     && civ.getGold() > GameValues.gvAssimilate.BASE_COST_OF_ASSIMILATE * 2) {
                     CFG.core.assimilateAllProvinces(CFG.core.getPlayer(i).getCivId());
                  }
               }
            }
         }
      } catch (Exception var3) {
      }
   }

   public final void beginUprising() {
      try {
         List<Integer> tempPossibleUprising = new ArrayList<>();
         List<Integer> tempPossibleUprising_CheckSuggest = new ArrayList<>();
         List<Integer> overMin = new ArrayList<>();

         for (int i = 1 + GameCalendar.TURNID % GameValues.gvRebels.UPDATE_IGNITE_EVERY_X_TURNS;
            i < CFG.core.getCivsSize();
            i += GameValues.gvRebels.UPDATE_IGNITE_EVERY_X_TURNS
         ) {
            Civilization civI = CFG.core.getCiv(i);
            if (civI.getNumOfProvs() > 0
               && CFG.ideologiesMgr.getIdeologyID(civI.getIdeology()).CAN_BECOME_CIVILIZED < 0
               && !CFG.ideologiesMgr.getIdeologyID(civI.getIdeology()).REVOLUTIONARY) {
               tempPossibleUprising.clear();
               tempPossibleUprising_CheckSuggest.clear();
               overMin.clear();
               boolean minOneProvWithHighRevRisk = false;

               for (int j = 0; j < civI.getNumOfProvs(); j++) {
                  Province provinceJ = CFG.core.getProv(civI.getProvID(j));
                  if (provinceJ.getCivId() == provinceJ.getTrueOwnerOfProv()
                     && provinceJ.getRevRisk() > GameValues.gvRebels.START_UPRAISE_MIN_REV_RISK_IN_PROVINCE_TO_START
                     && !provinceJ.isCapital()) {
                     minOneProvWithHighRevRisk = true;
                     break;
                  }
               }

               if (minOneProvWithHighRevRisk) {
                  for (int j = 0; j < civI.getNumOfProvs(); j++) {
                     Province provinceJ = CFG.core.getProv(civI.getProvID(j));
                     if (provinceJ.getCivId() == provinceJ.getTrueOwnerOfProv()
                        && provinceJ.getRevRisk() > GameValues.gvRebels.START_UPRAISE_MIN_REV_RISK_IN_PROVINCE_TO_JOIN
                        && !provinceJ.isCapital()) {
                        if (this.getModifiedRevolutionsRisk(civI.getProvID(j))
                              > GameValues.gvRebels.START_UPRAISE_IGNITE_REV_RISK_VALUE
                                 * (
                                    GameValues.gvRebels.START_UPRAISE_IGNITE_REV_RISK_PROVINCE_STABILITY_BASE
                                       + GameValues.gvRebels.START_UPRAISE_IGNITE_REV_RISK_PROVINCE_STABILITY_MODIFIER * civI.getStabilityCiv()
                                 )
                           && CFG.oR.nextInt((int)(this.getModifiedRevolutionsRisk(civI.getProvID(j)) * 100.0F))
                              > GameValues.gvRebels.START_UPRAISE_IGNITE_RANDOM_CHANCE_100) {
                           if (this.canAnyCivUpraise(civI.getProvID(j))) {
                              tempPossibleUprising.add(civI.getProvID(j));
                           } else {
                              tempPossibleUprising_CheckSuggest.add(civI.getProvID(j));
                           }
                        }

                        overMin.add(civI.getProvID(j));
                     }
                  }

                  if (tempPossibleUprising.isEmpty() && !tempPossibleUprising_CheckSuggest.isEmpty()) {
                     for (int j = tempPossibleUprising_CheckSuggest.size() - 1; j >= 0; j--) {
                        try {
                           if (FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "suggested_owners/" + tempPossibleUprising_CheckSuggest.get(j))
                              .exists()) {
                              FileHandle file = FileManager.loadFile(
                                 "map/" + CFG.map.getFileActiveMapPath() + "suggested_owners/" + tempPossibleUprising_CheckSuggest.get(j)
                              );
                              String sOwners = file.readString();
                              String[] sRes = sOwners.split(";");

                              for (int k = 0; k < sRes.length; k += 2) {
                                 boolean canBeAdded = true;
                                 int tempIdeologyID = CFG.ideologiesMgr.getIdeologyID(sRes[k]);
                                 if (!CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).REVOLUTIONARY
                                    && CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).AVAILABLE_SINCE_AGE_ID <= GameCalendar.CURRENT_AGEID) {
                                    String realTag = CFG.ideologiesMgr.getRealTag(sRes[k]);

                                    for (int o = 0; o < CFG.core.getCivsSize(); o++) {
                                       if (CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(o).getCivTag()).equals(realTag)) {
                                          canBeAdded = false;
                                          break;
                                       }
                                    }

                                    if (canBeAdded) {
                                       tempPossibleUprising.add(tempPossibleUprising_CheckSuggest.get(j));
                                       break;
                                    }
                                 }
                              }
                           }
                        } catch (Exception ex) {
                           CFG.exceptionStack(ex);
                        }
                     }
                  }

                  if (!tempPossibleUprising.isEmpty() || !overMin.isEmpty()) {
                     this.spawnRevolution2(i, tempPossibleUprising, overMin);
                  }
               }
            }
         }

         tempPossibleUprising.clear();
         tempPossibleUprising_CheckSuggest.clear();
         overMin.clear();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void spawnRevolution2(int nCivID, List<Integer> nProvinces, List<Integer> nOverMin) {
      try {
         List<Integer> possibleIdeologies = new ArrayList<>();
         List<Integer> possibleCivsExisting = new ArrayList<>();
         List<Integer> possibleCivsCores = new ArrayList<>();
         List<Integer> possibleCivsSuggested = new ArrayList<>();
         List<String> possibleCivsSuggestedTags = new ArrayList<>();

         for (int i = 0; i < CFG.ideologiesMgr.getIdeologiesSize(); i++) {
            if (CFG.ideologiesMgr.getIdeologyID(i).CAN_BECOME_CIVILIZED < 0
               && !CFG.ideologiesMgr.getIdeologyID(i).REVOLUTIONARY
               && GameCalendar.CURRENT_AGEID >= CFG.ideologiesMgr.getIdeologyID(i).AVAILABLE_SINCE_AGE_ID) {
               String tempTag = CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag()) + CFG.ideologiesMgr.getIdeologyID(i).getExtraTag();
               boolean isInTheGame = CFG.core.getCiv(nCivID).getCivTag().equals(tempTag);
               if (!isInTheGame) {
                  for (int j = 1; j < CFG.core.getCivsSize(); j++) {
                     if (CFG.core.getCiv(j).getCivTag().equals(tempTag)) {
                        if (CFG.core.getCiv(j).getNumOfProvs() > 0) {
                           isInTheGame = true;
                        } else {
                           possibleCivsExisting.add(j);
                        }
                        break;
                     }
                  }

                  if (!isInTheGame) {
                     possibleIdeologies.add(i);
                  }
               }
            }
         }

         for (int i = nProvinces.size() - 1; i >= 0; i--) {
            for (int j = 0; j < CFG.core.getProv(nProvinces.get(i)).getCores().getCivsSize(); j++) {
               if (CFG.core.getCiv(CFG.core.getProv(nProvinces.get(i)).getCores().getCivID(j)).getNumOfProvs() == 0
                  && !CFG.core.getCiv(CFG.core.getProv(nProvinces.get(i)).getCores().getCivID(j)).isAtWarC()
                  && CFG.core.getProv(nProvinces.get(i)).getCores().getCivID(j) != nCivID
                  && !possibleCivsCores.contains(CFG.core.getProv(nProvinces.get(i)).getCores().getCivID(j))) {
                  possibleCivsCores.add(CFG.core.getProv(nProvinces.get(i)).getCores().getCivID(j));
               }
            }
         }

         if (CFG.oR.nextInt(100) < GameValues.gvRebels.UPRISING_FROM_SUGGESTED_CIVS_CHANCE_100) {
            for (int i = nProvinces.size() - 1; i >= 0; i--) {
               if (FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "suggested_owners/" + nProvinces.get(i)).exists()) {
                  FileHandle file = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "suggested_owners/" + nProvinces.get(i));
                  String sOwners = file.readString();
                  String[] sRes = sOwners.split(";");

                  for (int k = 0; k < sRes.length; k += 2) {
                     boolean canBeAdded = true;
                     int tempIdeologyID = CFG.ideologiesMgr.getIdeologyID(sRes[k]);
                     if (!CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).REVOLUTIONARY
                        && CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).AVAILABLE_SINCE_AGE_ID <= GameCalendar.CURRENT_AGEID) {
                        String realTag = CFG.ideologiesMgr.getRealTag(sRes[k]);

                        for (int o = 0; o < CFG.core.getCivsSize(); o++) {
                           if (CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(o).getCivTag()).equals(realTag)) {
                              canBeAdded = false;
                              break;
                           }
                        }

                        if (canBeAdded) {
                           possibleCivsSuggested.add(nProvinces.get(i));
                           possibleCivsSuggestedTags.add(sRes[k]);
                        }
                     }
                  }
               }
            }

            if (!possibleCivsSuggested.isEmpty()) {
               int randID = CFG.oR.nextInt(possibleCivsSuggested.size());
               String nRevTag = possibleCivsSuggestedTags.get(randID);
               if (nRevTag == null || nRevTag.length() == 0) {
                  return;
               }

               List<Integer> allProvincesSorted = new ArrayList<>();

               for (int i = nProvinces.size() - 1; i >= 0; i--) {
                  allProvincesSorted.add(nProvinces.get(i));
               }

               for (int i = nOverMin.size() - 1; i >= 0; i--) {
                  boolean wasAdded = false;

                  for (int j = 0; j < allProvincesSorted.size(); j++) {
                     if (allProvincesSorted.get(j) == nOverMin.get(i)) {
                        wasAdded = true;
                        break;
                     }
                  }

                  if (!wasAdded) {
                     allProvincesSorted.add(nOverMin.get(i));
                  }
               }

               List<Integer> revoltProvinces = new ArrayList<>();
               int numOfTrueProvinces = 0;

               for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                  if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCivId()
                     == CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getTrueOwnerOfProv()) {
                     numOfTrueProvinces++;
                  }
               }

               int numOfRevoltProvincesMax = (int)(
                  numOfTrueProvinces
                     * (
                        GameValues.gvRebels.UPRAISE_PERC_OF_PROVINCES_TO_UPRAISE_BASE
                           + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_PERC_OF_PROVINCES_TO_UPRAISE_RANDOM_100) / 100.0F
                     )
               );
               if (numOfRevoltProvincesMax > 0 && !allProvincesSorted.isEmpty()) {
                  int igniteProvince = possibleCivsSuggested.get(randID);
                  revoltProvinces.add(igniteProvince);
                  if (numOfRevoltProvincesMax > revoltProvinces.size()) {
                     for (int j = 0; j < CFG.core.getProv(igniteProvince).getNeighProvincesSize(); j++) {
                        if (CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getCivId() == nCivID
                           && CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getCivId()
                              == CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getTrueOwnerOfProv()
                           && !CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).isCapital()
                           && CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getRevRisk()
                              > GameValues.gvRebels.START_UPRAISE_MIN_REV_RISK_IN_PROVINCE_TO_JOIN) {
                           revoltProvinces.add(CFG.core.getProv(igniteProvince).getNeighProvinces(j));
                           if (numOfRevoltProvincesMax <= revoltProvinces.size()) {
                              break;
                           }
                        }
                     }

                     if (numOfRevoltProvincesMax > revoltProvinces.size()) {
                        List<Integer> frontier = new ArrayList<>();

                        for (int j = 0; j < CFG.core.getProv(igniteProvince).getNeighProvincesSize(); j++) {
                           int neighborID = CFG.core.getProv(igniteProvince).getNeighProvinces(j);
                           if (allProvincesSorted.contains(neighborID) && !frontier.contains(neighborID) && !revoltProvinces.contains(neighborID)) {
                              frontier.add(neighborID);
                           }

                           for (int a = 0; a < CFG.core.getProv(neighborID).getNeighProvincesSize(); a++) {
                              if (allProvincesSorted.contains(CFG.core.getProv(neighborID).getNeighProvinces(a))
                                 && !frontier.contains(CFG.core.getProv(neighborID).getNeighProvinces(a))
                                 && !revoltProvinces.contains(CFG.core.getProv(neighborID).getNeighProvinces(a))) {
                                 frontier.add(CFG.core.getProv(neighborID).getNeighProvinces(a));
                              }
                           }
                        }

                        while (revoltProvinces.size() < numOfRevoltProvincesMax && !frontier.isEmpty()) {
                           int bestIdx = 0;
                           int maxConnections = -1;

                           for (int i = 0; i < frontier.size(); i++) {
                              int currentFrontierID = frontier.get(i);
                              int connectionsCount = 0;

                              for (int k = 0; k < CFG.core.getProv(currentFrontierID).getNeighProvincesSize(); k++) {
                                 if (revoltProvinces.contains(CFG.core.getProv(currentFrontierID).getNeighProvinces(k))) {
                                    connectionsCount++;
                                 }
                              }

                              if (connectionsCount > maxConnections || connectionsCount == maxConnections && CFG.oR.nextInt(100) < 30) {
                                 maxConnections = connectionsCount;
                                 bestIdx = i;
                              }
                           }

                           int currentProvID = frontier.get(bestIdx);
                           frontier.remove(bestIdx);
                           if (CFG.core.getProv(currentProvID).getCivId() == nCivID
                              && CFG.core.getProv(currentProvID).getCivId() == CFG.core.getProv(currentProvID).getTrueOwnerOfProv()) {
                              revoltProvinces.add(currentProvID);

                              for (int k = 0; k < CFG.core.getProv(currentProvID).getNeighProvincesSize(); k++) {
                                 int nextNeighborID = CFG.core.getProv(currentProvID).getNeighProvinces(k);
                                 if (allProvincesSorted.contains(nextNeighborID)
                                    && !revoltProvinces.contains(nextNeighborID)
                                    && !frontier.contains(nextNeighborID)) {
                                    frontier.add(nextNeighborID);
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (!revoltProvinces.isEmpty()) {
                     List<Province_Army> tempArmies = new ArrayList<>();
                     List<Integer> tempArmiesProvinces = new ArrayList<>();
                     if (CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0) > 0) {
                        tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0), revoltProvinces.get(0)));
                        tempArmiesProvinces.add(revoltProvinces.get(0));
                     }

                     CFG.core.createScenarioAddCivilization(nRevTag, revoltProvinces.get(0), false, false, true, false);
                     int nRebelsCivID = -1;
                     if (nRevTag != null && nRevTag.length() != 0) {
                        for (int i = CFG.core.getCivsSize() - 1; i > 0; i--) {
                           if (CFG.core.getCiv(i).getCivTag().equals(nRevTag)) {
                              nRebelsCivID = i;
                              break;
                           }
                        }

                        if (nRebelsCivID > 0) {
                           for (int i = 0; i < revoltProvinces.size(); i++) {
                              if (CFG.core.getProv(revoltProvinces.get(i)).getCivId() != nRebelsCivID) {
                                 if (CFG.core.getProv(revoltProvinces.get(i)).getArmyID(0) > 0) {
                                    tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(revoltProvinces.get(i)).getArmyID(0), revoltProvinces.get(i)));
                                    tempArmiesProvinces.add(revoltProvinces.get(i));
                                 }

                                 CFG.core.getProv(revoltProvinces.get(i)).setCivId(nRebelsCivID, true);
                                 CFG.core.getProv(revoltProvinces.get(i)).setTrueOwnerOfProv(nRebelsCivID);
                                 this.updateProvinceAfterRevolution(revoltProvinces.get(i));
                                 this.spawnRevolutionaryArmy(revoltProvinces.get(i), nCivID, nRebelsCivID);
                              }
                           }

                           for (int i = 0; i < tempArmies.size(); i++) {
                              CFG.core.getProv(tempArmiesProvinces.get(i)).updateArmy4(tempArmies.get(i).getCivID(), tempArmies.get(i).getArmy());
                              CFG.core
                                 .getCiv(tempArmies.get(i).getCivID())
                                 .newMove(tempArmiesProvinces.get(i), tempArmiesProvinces.get(i), tempArmies.get(i).getArmy(), true);

                              for (int a = CFG.core.getProv(tempArmiesProvinces.get(i)).getCivsSize() - 1; a >= 0; a--) {
                                 if (CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nCivID
                                    && CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nRebelsCivID) {
                                    this.accessLost_MoveArmyToClosetsProvince(
                                       CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a), tempArmiesProvinces.get(i)
                                    );
                                 }
                              }
                           }

                           CFG.core.getCiv(nCivID).setNumberOfUnits(0);
                           CFG.core.getCiv(nCivID).updateNumberOfUnits();
                           CFG.core.getCiv(nRebelsCivID).setNumberOfUnits(0);
                           CFG.core.getCiv(nRebelsCivID).updateNumberOfUnits();
                           CFG.core.getCiv(nRebelsCivID).setGold(Math.max(CFG.core.getCiv(nRebelsCivID).getGold(), GameValues.gvRebels.UPRAISE_GOLD_MIN));
                           CFG.core
                              .getCiv(nRebelsCivID)
                              .setTechLevel(
                                 CFG.core.getCiv(nCivID).getTechLevel()
                                    * (
                                       GameValues.gvRebels.UPRAISE_TECH_LEVEL_BASE
                                          + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_TECH_LEVEL_RANDOM_1000) / 1000.0F
                                    )
                              );
                           if (CFG.core.getCiv(nCivID).getCivId() != CFG.core.getCiv(nCivID).getPuppetOfCiv()) {
                              CFG.core.getCiv(nRebelsCivID).setPuppetOfCivId(CFG.core.getCiv(nCivID).getPuppetOfCiv());
                           }

                           if (CFG.core.getCiv(nCivID).getIsPlayer()) {
                              CFG.core.getCiv(nCivID).civGD.civDiploGD.messageBox.addMessage(new Message_Revolt(nRebelsCivID, revoltProvinces.get(0)));
                           }

                           CFG.core.getCiv(nCivID).setTruce3(nRebelsCivID, 0);
                           CFG.core.getCiv(nRebelsCivID).setTruce3(nCivID, 0);
                           CFG.core.declareWar(nRebelsCivID, nCivID, true, true);
                           CFG.core.getCiv(nCivID).civGD.iNumOfRevolutions++;
                        }

                        for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                           CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).setRevRisk(GameValues.gvRebels.CIVIL_WAR_PROVINCES_REV_RISK);
                        }

                        if (nRebelsCivID > 0) {
                           for (int i = 0; i < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); i++) {
                              CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).setRevRisk(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_REV_RISK);
                              CFG.core
                                 .getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i))
                                 .setHappi(
                                    Math.max(
                                       GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_HAPPINESS_MIN
                                          + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_HAPPINESS_RANDOM_1O0) / 100.0F,
                                       CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).getHappi()
                                    )
                                 );
                           }

                           for (int i = 0; i < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); i++) {
                              CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).updateDrawArmyInProv();
                           }
                        }

                        for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                           if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCivId()
                              == CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getTrueOwnerOfProv()) {
                              CFG.core
                                 .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                                 .setHappi(
                                    (
                                          CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi()
                                             + GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_INCREASE_BASE
                                       )
                                       * GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_INCREASE_MODIFIER
                                 );
                              if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi() < GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN) {
                                 CFG.core
                                    .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                                    .setHappi(
                                       GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN
                                          + CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi()
                                             * GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN_IN_PROVINCE_MODIFIER
                                    );
                              }
                           }
                        }

                        if (nRebelsCivID > 0) {
                           if (CFG.core.getCiv(nRebelsCivID).getCapitalProvID() >= 0) {
                              try {
                                 CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).setIsCapital(true);
                                 boolean updateCapitalLevel = true;

                                 for (int i = 0; i < CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize(); i++) {
                                    if (CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(i).getCityLevel()
                                       == CFG.getEditorCityLevel(0)) {
                                       updateCapitalLevel = false;
                                       break;
                                    }
                                 }

                                 if (updateCapitalLevel && CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize() > 0) {
                                    CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(0).setCityLevel(CFG.getEditorCityLevel(0));
                                 }
                              } catch (Exception ex) {
                                 CFG.exceptionStack(ex);
                              }
                           }

                           if (CFG.FOG_OF_WAR == 2) {
                              for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                                 for (int j = 0; j < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); j++) {
                                    if (CFG.core.getPlayer(i).getMetProv(CFG.core.getCiv(nRebelsCivID).getProvID(j))) {
                                       CFG.core.getPlayer(i).setMetCiv(nRebelsCivID, true);
                                       break;
                                    }
                                 }
                              }
                           }
                        }

                        return;
                     }

                     return;
                  }
               }
            }
         }

         if (!possibleCivsCores.isEmpty() && CFG.oR.nextInt(100) < GameValues.gvRebels.UPRISING_FROM_CORES_CHANCE_100) {
            int nRebelsCivID = -1;
            List<Province_Army> tempArmies = new ArrayList<>();
            List<Integer> tempArmiesProvinces = new ArrayList<>();
            nRebelsCivID = possibleCivsCores.get(CFG.oR.nextInt(possibleCivsCores.size()));
            if (nRebelsCivID > 0) {
               List<Integer> possibleProvs = new ArrayList<>();

               for (int a = nProvinces.size() - 1; a >= 0; a--) {
                  if (CFG.core.getProv(nProvinces.get(a)).getCores().getHaveACore(nRebelsCivID)) {
                     possibleProvs.add(nProvinces.get(a));
                  }
               }

               if (!possibleProvs.isEmpty()) {
                  int randProvID = CFG.oR.nextInt(possibleProvs.size());
                  CFG.core.getCiv(nRebelsCivID).setCapitalProvID(possibleProvs.get(randProvID));
                  if (CFG.core.getProv(possibleProvs.get(randProvID)).getArmyID(0) > 0) {
                     tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(possibleProvs.get(randProvID)).getArmyID(0), possibleProvs.get(randProvID)));
                     tempArmiesProvinces.add(possibleProvs.get(randProvID));
                  }
               }

               for (int i = 0; i < possibleProvs.size(); i++) {
                  if (CFG.core.getProv(possibleProvs.get(i)).getCivId() != nRebelsCivID) {
                     if (CFG.core.getProv(possibleProvs.get(i)).getArmyID(0) > 0) {
                        tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(possibleProvs.get(i)).getArmyID(0), possibleProvs.get(i)));
                        tempArmiesProvinces.add(possibleProvs.get(i));
                     }

                     CFG.core.getProv(possibleProvs.get(i)).setCivId(nRebelsCivID, true);
                     CFG.core.getProv(possibleProvs.get(i)).setTrueOwnerOfProv(nRebelsCivID);
                     this.updateProvinceAfterRevolution(possibleProvs.get(i));
                     this.spawnRevolutionaryArmy(possibleProvs.get(i), nCivID, nRebelsCivID);
                  }
               }

               for (int i = 0; i < tempArmies.size(); i++) {
                  CFG.core.getProv(tempArmiesProvinces.get(i)).updateArmy4(tempArmies.get(i).getCivID(), tempArmies.get(i).getArmy());
                  CFG.core
                     .getCiv(tempArmies.get(i).getCivID())
                     .newMove(tempArmiesProvinces.get(i), tempArmiesProvinces.get(i), tempArmies.get(i).getArmy(), true);

                  for (int a = CFG.core.getProv(tempArmiesProvinces.get(i)).getCivsSize() - 1; a >= 0; a--) {
                     if (CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nCivID
                        && CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nRebelsCivID) {
                        this.accessLost_MoveArmyToClosetsProvince(CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a), tempArmiesProvinces.get(i));
                     }
                  }
               }

               CFG.core.getCiv(nCivID).setNumberOfUnits(0);
               CFG.core.getCiv(nCivID).updateNumberOfUnits();
               CFG.core.getCiv(nRebelsCivID).setNumberOfUnits(0);
               CFG.core.getCiv(nRebelsCivID).updateNumberOfUnits();
               CFG.core.getCiv(nRebelsCivID).setGold(Math.max(CFG.core.getCiv(nRebelsCivID).getGold(), GameValues.gvRebels.UPRAISE_GOLD_MIN));
               CFG.core
                  .getCiv(nRebelsCivID)
                  .setTechLevel(
                     CFG.core.getCiv(nCivID).getTechLevel()
                        * (GameValues.gvRebels.UPRAISE_TECH_LEVEL_BASE + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_TECH_LEVEL_RANDOM_1000) / 1000.0F)
                  );
               if (CFG.core.getCiv(nCivID).getCivId() != CFG.core.getCiv(nCivID).getPuppetOfCiv()) {
                  CFG.core.getCiv(nRebelsCivID).setPuppetOfCivId(CFG.core.getCiv(nCivID).getPuppetOfCiv());
               }

               if (CFG.core.getCiv(nCivID).getIsPlayer()) {
                  CFG.core.getCiv(nCivID).civGD.civDiploGD.messageBox.addMessage(new Message_Revolt(nRebelsCivID, possibleProvs.get(0)));
               }

               CFG.core.getCiv(nCivID).setTruce3(nRebelsCivID, 0);
               CFG.core.getCiv(nRebelsCivID).setTruce3(nCivID, 0);
               CFG.core.declareWar(nRebelsCivID, nCivID, true, true);
               CFG.core.getCiv(nCivID).civGD.iNumOfRevolutions++;

               for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                  CFG.core
                     .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                     .setRevRisk(
                        CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getRevRisk()
                           * (
                              GameValues.gvRebels.CIV_PROVINCES_REST_REV_RISK_CHANGE_BASE
                                 + CFG.oR.nextInt(GameValues.gvRebels.CIV_PROVINCES_REST_REV_RISK_CHANGE_RANDOM_1000) / 1000.0F
                           )
                     );
               }

               for (int i = 0; i < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); i++) {
                  CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).setRevRisk(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_REV_RISK);
                  CFG.core
                     .getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i))
                     .setHappi(
                        Math.max(
                           GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_HAPPINESS_MIN
                              + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_HAPPINESS_RANDOM_1O0) / 100.0F,
                           CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).getHappi()
                        )
                     );
               }

               for (int i = 0; i < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); i++) {
                  CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).updateDrawArmyInProv();
               }

               for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                  if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCivId()
                     == CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getTrueOwnerOfProv()) {
                     CFG.core
                        .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                        .setHappi(
                           (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi() + GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_INCREASE_BASE)
                              * GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_INCREASE_MODIFIER
                        );
                     if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi() < GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN) {
                        CFG.core
                           .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                           .setHappi(
                              GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN
                                 + CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi()
                                    * GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN_IN_PROVINCE_MODIFIER
                           );
                     }
                  }
               }

               if (CFG.core.getCiv(nRebelsCivID).getCapitalProvID() >= 0) {
                  try {
                     CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).setIsCapital(true);
                     boolean updateCapitalLevel = true;

                     for (int i = 0; i < CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize(); i++) {
                        if (CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
                           updateCapitalLevel = false;
                           break;
                        }
                     }

                     if (updateCapitalLevel && CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize() > 0) {
                        CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(0).setCityLevel(CFG.getEditorCityLevel(0));
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }
               }

               if (CFG.FOG_OF_WAR == 2) {
                  for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                     for (int j = 0; j < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); j++) {
                        if (CFG.core.getPlayer(i).getMetProv(CFG.core.getCiv(nRebelsCivID).getProvID(j))) {
                           CFG.core.getPlayer(i).setMetCiv(nRebelsCivID, true);
                           break;
                        }
                     }
                  }
               }

               return;
            }
         }

         if (!possibleIdeologies.isEmpty() || !possibleCivsExisting.isEmpty()) {
            List<Integer> allProvincesSorted = new ArrayList<>();

            for (int i = nProvinces.size() - 1; i >= 0; i--) {
               allProvincesSorted.add(nProvinces.get(i));
            }

            for (int i = nOverMin.size() - 1; i >= 0; i--) {
               boolean wasAdded = false;

               for (int j = 0; j < allProvincesSorted.size(); j++) {
                  if (allProvincesSorted.get(j) == nOverMin.get(i)) {
                     wasAdded = true;
                     break;
                  }
               }

               if (!wasAdded) {
                  allProvincesSorted.add(nOverMin.get(i));
               }
            }

            List<Integer> revoltProvinces = new ArrayList<>();
            int numOfTrueProvinces = 0;

            for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
               if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCivId()
                  == CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getTrueOwnerOfProv()) {
                  numOfTrueProvinces++;
               }
            }

            int numOfRevoltProvincesMax = (int)(
               numOfTrueProvinces
                  * (
                     GameValues.gvRebels.UPRAISE_PERC_OF_PROVINCES_TO_UPRAISE_BASE
                        + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_PERC_OF_PROVINCES_TO_UPRAISE_RANDOM_100) / 100.0F
                  )
            );
            if (numOfRevoltProvincesMax > 0 && !allProvincesSorted.isEmpty()) {
               int igniteProvince = allProvincesSorted.get(CFG.oR.nextInt(allProvincesSorted.size()));
               if (!nProvinces.isEmpty()) {
                  igniteProvince = nProvinces.get(CFG.oR.nextInt(nProvinces.size()));
               }

               revoltProvinces.add(igniteProvince);
               if (numOfRevoltProvincesMax > revoltProvinces.size()) {
                  for (int j = 0; j < CFG.core.getProv(igniteProvince).getNeighProvincesSize(); j++) {
                     if (CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getCivId() == nCivID
                        && CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getCivId()
                           == CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getTrueOwnerOfProv()
                        && !CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).isCapital()
                        && CFG.core.getProv(CFG.core.getProv(igniteProvince).getNeighProvinces(j)).getRevRisk()
                           > GameValues.gvRebels.START_UPRAISE_MIN_REV_RISK_IN_PROVINCE_TO_JOIN) {
                        revoltProvinces.add(CFG.core.getProv(igniteProvince).getNeighProvinces(j));
                        if (numOfRevoltProvincesMax <= revoltProvinces.size()) {
                           break;
                        }
                     }
                  }

                  if (numOfRevoltProvincesMax > revoltProvinces.size()) {
                     List<Integer> frontier = new ArrayList<>();

                     for (int j = 0; j < CFG.core.getProv(igniteProvince).getNeighProvincesSize(); j++) {
                        int neighborID = CFG.core.getProv(igniteProvince).getNeighProvinces(j);
                        if (allProvincesSorted.contains(neighborID) && !frontier.contains(neighborID) && !revoltProvinces.contains(neighborID)) {
                           frontier.add(neighborID);
                        }

                        for (int a = 0; a < CFG.core.getProv(neighborID).getNeighProvincesSize(); a++) {
                           if (allProvincesSorted.contains(CFG.core.getProv(neighborID).getNeighProvinces(a))
                              && !frontier.contains(CFG.core.getProv(neighborID).getNeighProvinces(a))
                              && !revoltProvinces.contains(CFG.core.getProv(neighborID).getNeighProvinces(a))) {
                              frontier.add(CFG.core.getProv(neighborID).getNeighProvinces(a));
                           }
                        }
                     }

                     while (revoltProvinces.size() < numOfRevoltProvincesMax && !frontier.isEmpty()) {
                        int bestIdx = 0;
                        int maxConnections = -1;

                        for (int i = 0; i < frontier.size(); i++) {
                           int currentFrontierID = frontier.get(i);
                           int connectionsCount = 0;

                           for (int k = 0; k < CFG.core.getProv(currentFrontierID).getNeighProvincesSize(); k++) {
                              if (revoltProvinces.contains(CFG.core.getProv(currentFrontierID).getNeighProvinces(k))) {
                                 connectionsCount++;
                              }
                           }

                           if (connectionsCount > maxConnections || connectionsCount == maxConnections && CFG.oR.nextInt(100) < 30) {
                              maxConnections = connectionsCount;
                              bestIdx = i;
                           }
                        }

                        int currentProvID = frontier.get(bestIdx);
                        frontier.remove(bestIdx);
                        if (CFG.core.getProv(currentProvID).getCivId() == nCivID
                           && CFG.core.getProv(currentProvID).getCivId() == CFG.core.getProv(currentProvID).getTrueOwnerOfProv()) {
                           revoltProvinces.add(currentProvID);

                           for (int k = 0; k < CFG.core.getProv(currentProvID).getNeighProvincesSize(); k++) {
                              int nextNeighborID = CFG.core.getProv(currentProvID).getNeighProvinces(k);
                              if (allProvincesSorted.contains(nextNeighborID)
                                 && !revoltProvinces.contains(nextNeighborID)
                                 && !frontier.contains(nextNeighborID)) {
                                 frontier.add(nextNeighborID);
                              }
                           }
                        }
                     }
                  }
               }

               boolean spawnedCivWithDifferentGovernment = false;
               if (!revoltProvinces.isEmpty()) {
                  String nRevTag = "";
                  List<Province_Army> tempArmies = new ArrayList<>();
                  List<Integer> tempArmiesProvinces = new ArrayList<>();
                  if (possibleCivsExisting.isEmpty() || CFG.oR.nextInt(100) >= 52 && !possibleIdeologies.isEmpty()) {
                     if (!possibleIdeologies.isEmpty()) {
                        nRevTag = CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag())
                           + CFG.ideologiesMgr.getIdeologyID(possibleIdeologies.get(CFG.oR.nextInt(possibleIdeologies.size()))).getExtraTag();
                        if (nRevTag == null || nRevTag.length() == 0) {
                           return;
                        }

                        if (CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0) > 0) {
                           tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0), revoltProvinces.get(0)));
                           tempArmiesProvinces.add(revoltProvinces.get(0));
                        }

                        CFG.core.createScenarioAddCivilization(nRevTag, revoltProvinces.get(0), false, false, true, false);
                        spawnedCivWithDifferentGovernment = true;
                     }
                  } else {
                     int randCiv = possibleCivsExisting.get(CFG.oR.nextInt(possibleCivsExisting.size()));
                     nRevTag = CFG.core.getCiv(randCiv).getCivTag();
                     if (nRevTag == null || nRevTag.length() == 0) {
                        return;
                     }

                     CFG.core.getCiv(randCiv).setCapitalProvID(revoltProvinces.get(0));
                     if (CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0) > 0) {
                        tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(revoltProvinces.get(0)).getArmyID(0), revoltProvinces.get(0)));
                        tempArmiesProvinces.add(revoltProvinces.get(0));
                     }
                  }

                  int nRebelsCivID = -1;
                  if (nRevTag != null && nRevTag.length() != 0) {
                     for (int i = CFG.core.getCivsSize() - 1; i > 0; i--) {
                        if (CFG.core.getCiv(i).getCivTag().equals(nRevTag)) {
                           nRebelsCivID = i;
                           break;
                        }
                     }

                     if (nRebelsCivID > 0) {
                        for (int i = 0; i < revoltProvinces.size(); i++) {
                           if (CFG.core.getProv(revoltProvinces.get(i)).getCivId() != nRebelsCivID) {
                              if (CFG.core.getProv(revoltProvinces.get(i)).getArmyID(0) > 0) {
                                 tempArmies.add(new Province_Army(nCivID, CFG.core.getProv(revoltProvinces.get(i)).getArmyID(0), revoltProvinces.get(i)));
                                 tempArmiesProvinces.add(revoltProvinces.get(i));
                              }

                              if (spawnedCivWithDifferentGovernment) {
                                 CFG.core.getProv(revoltProvinces.get(i)).setTrueOwnerOfProv(nRebelsCivID);
                                 CFG.core.getProv(revoltProvinces.get(i)).setCivId(nRebelsCivID, true);
                              } else {
                                 CFG.core.getProv(revoltProvinces.get(i)).setCivId(nRebelsCivID, true);
                                 CFG.core.getProv(revoltProvinces.get(i)).setTrueOwnerOfProv(nRebelsCivID);
                              }

                              this.updateProvinceAfterRevolution(revoltProvinces.get(i));
                              this.spawnRevolutionaryArmy(revoltProvinces.get(i), nCivID, nRebelsCivID);
                           }
                        }

                        for (int i = 0; i < tempArmies.size(); i++) {
                           CFG.core.getProv(tempArmiesProvinces.get(i)).updateArmy4(tempArmies.get(i).getCivID(), tempArmies.get(i).getArmy());
                           CFG.core
                              .getCiv(tempArmies.get(i).getCivID())
                              .newMove(tempArmiesProvinces.get(i), tempArmiesProvinces.get(i), tempArmies.get(i).getArmy(), true);

                           for (int a = CFG.core.getProv(tempArmiesProvinces.get(i)).getCivsSize() - 1; a >= 0; a--) {
                              if (CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nCivID
                                 && CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a) != nRebelsCivID) {
                                 this.accessLost_MoveArmyToClosetsProvince(CFG.core.getProv(tempArmiesProvinces.get(i)).getCivId(a), tempArmiesProvinces.get(i));
                              }
                           }
                        }

                        CFG.core.getCiv(nCivID).setNumberOfUnits(0);
                        CFG.core.getCiv(nCivID).updateNumberOfUnits();
                        CFG.core.getCiv(nRebelsCivID).setNumberOfUnits(0);
                        CFG.core.getCiv(nRebelsCivID).updateNumberOfUnits();
                        Color nColor = CFG.getRandomColor();
                        Color nC = CFG.getColorMixed_3(CFG.core.getCiv(nCivID).getColor(1.0F), nColor);
                        CFG.core.getCiv(nRebelsCivID).setR((int)(nC.r * 255.0F));
                        CFG.core.getCiv(nRebelsCivID).setG((int)(nC.g * 255.0F));
                        CFG.core.getCiv(nRebelsCivID).setB((int)(nC.b * 255.0F));
                        CFG.core.getCiv(nRebelsCivID).setGold(Math.max(CFG.core.getCiv(nRebelsCivID).getGold(), GameValues.gvRebels.UPRAISE_GOLD_MIN));
                        CFG.core
                           .getCiv(nRebelsCivID)
                           .setTechLevel(
                              CFG.core.getCiv(nCivID).getTechLevel()
                                 * (GameValues.gvRebels.UPRAISE_TECH_LEVEL_BASE + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_TECH_LEVEL_RANDOM_1000) / 1000.0F)
                           );
                        if (CFG.core.getCiv(nCivID).getCivId() != CFG.core.getCiv(nCivID).getPuppetOfCiv()) {
                           CFG.core.getCiv(nRebelsCivID).setPuppetOfCivId(CFG.core.getCiv(nCivID).getPuppetOfCiv());
                        }

                        if (CFG.core.getCiv(nCivID).getIsPlayer()) {
                           CFG.core.getCiv(nCivID).civGD.civDiploGD.messageBox.addMessage(new Message_Revolt(nRebelsCivID, revoltProvinces.get(0)));
                        }

                        CFG.core.getCiv(nCivID).setTruce3(nRebelsCivID, 0);
                        CFG.core.getCiv(nRebelsCivID).setTruce3(nCivID, 0);
                        CFG.core.declareWar(nRebelsCivID, nCivID, true, true);
                        CFG.core.getCiv(nCivID).civGD.iNumOfRevolutions++;
                     }

                     for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                        CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).setRevRisk(GameValues.gvRebels.CIVIL_WAR_PROVINCES_REV_RISK);
                     }

                     if (nRebelsCivID > 0) {
                        for (int i = 0; i < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); i++) {
                           CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).setRevRisk(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_REV_RISK);
                           CFG.core
                              .getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i))
                              .setHappi(
                                 Math.max(
                                    GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_HAPPINESS_MIN
                                       + CFG.oR.nextInt(GameValues.gvRebels.UPRAISE_REBELS_PROVINCES_HAPPINESS_RANDOM_1O0) / 100.0F,
                                    CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).getHappi()
                                 )
                              );
                        }

                        for (int i = 0; i < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); i++) {
                           CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getProvID(i)).updateDrawArmyInProv();
                        }
                     }

                     for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
                        if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getCivId()
                           == CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getTrueOwnerOfProv()) {
                           CFG.core
                              .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                              .setHappi(
                                 (
                                       CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi()
                                          + GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_INCREASE_BASE
                                    )
                                    * GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_INCREASE_MODIFIER
                              );
                           if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi() < GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN) {
                              CFG.core
                                 .getProv(CFG.core.getCiv(nCivID).getProvID(i))
                                 .setHappi(
                                    GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN
                                       + CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi()
                                          * GameValues.gvRebels.CIV_PROVINCES_REST_HAPPINESS_MIN_IN_PROVINCE_MODIFIER
                                 );
                           }
                        }
                     }

                     if (nRebelsCivID > 0) {
                        if (CFG.core.getCiv(nRebelsCivID).getCapitalProvID() >= 0) {
                           try {
                              CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).setIsCapital(true);
                              boolean updateCapitalLevel = true;

                              for (int i = 0; i < CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize(); i++) {
                                 if (CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
                                    updateCapitalLevel = false;
                                    break;
                                 }
                              }

                              if (updateCapitalLevel && CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCitiesSize() > 0) {
                                 CFG.core.getProv(CFG.core.getCiv(nRebelsCivID).getCapitalProvID()).getCit(0).setCityLevel(CFG.getEditorCityLevel(0));
                              }
                           } catch (Exception ex) {
                              CFG.exceptionStack(ex);
                           }
                        }

                        if (CFG.FOG_OF_WAR == 2) {
                           for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                              for (int j = 0; j < CFG.core.getCiv(nRebelsCivID).getNumOfProvs(); j++) {
                                 if (CFG.core.getPlayer(i).getMetProv(CFG.core.getCiv(nRebelsCivID).getProvID(j))) {
                                    CFG.core.getPlayer(i).setMetCiv(nRebelsCivID, true);
                                    break;
                                 }
                              }
                           }
                        }
                     }

                     return;
                  }

                  return;
               }
            }
         }
      } catch (Exception exr) {
         CFG.exceptionStack(exr);
      }
   }

   public enum TurnStates {
      INPUT_ORDERS,
      LOAD_AI_RTO,
      TURN_ACTIONS,
      LOADING_NEXT_TURN,
      START_NEXT_TURN,
      SAVE_THE_GAME,
      RESULTS_STANDINGS,
      END_OF_THE_GAME;
   }
}
