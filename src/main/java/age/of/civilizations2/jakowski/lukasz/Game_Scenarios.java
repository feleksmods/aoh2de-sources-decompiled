package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.CitiesManager;
import age.of.civilizations2.jakowski.lukasz.Menus.Menu_InitGame;
import age.of.civilizations2.jakowski.lukasz.Save.Save_Civ_GameData;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Game_Scenarios {
   public static int SCENARIOS_SIZE;
   public List<String> lScenarios_TagsList = new ArrayList<>();
   public List<Boolean> isInternal = new ArrayList<>();
   private List<String> lScenarios_Names = new ArrayList<>();
   private List<Integer> lScenarios_CivNum = new ArrayList<>();
   private List<String> lScenarios_Authors = new ArrayList<>();
   private List<Integer> lScenarios_Age = new ArrayList<>();
   private List<Integer> lScenarios_Year = new ArrayList<>();
   private List<Integer> lScenarios_Month = new ArrayList<>();
   private List<Integer> lScenarios_Day = new ArrayList<>();
   private List<String> lScenarios_Wikis = new ArrayList<>();
   private int iScenario_StartingArmyInCapitals = 750;
   private int iScenario_NeutralArmy = 150;
   private int iScenario_StartingPopulation = 65000;
   private int iScenario_StartingEconomy = 32000;
   private int iScenario_StartingMoney = 4500;
   private float iScenario_PopulationGrowthRate_Modifier = 0.0F;
   private float iScenario_EconomyGrowthRate_Modifier = 0.0F;
   private float iScenario_DiseasesDeathRate_Modifier = 0.0F;
   private String sScenario_ActivePallet_TAG = null;
   public String sActiveScenarioTag = "";
   public static final float PERC_OF_POPULATION_REQUIRED_TO_GET_A_CORE = 0.18F;

   public int getScenarioIDbyTag(String tag) {
      for (int i = this.lScenarios_TagsList.size() - 1; i >= 0; i--) {
         if (this.lScenarios_TagsList.get(i).equals(tag)) {
            return i;
         }
      }

      return -1;
   }

   public final void loadGame_Scenarios(boolean initMap) {
      if (SCENARIOS_SIZE > 0 || this.lScenarios_TagsList.size() > 0) {
         this.disposeScenarios();
      }

      String defaultScenario = null;
      List<String> scenarioTags = new ArrayList<>();
      if (CFG.getIsDesktop()) {
         if (FileManager.IS_MAC) {
            FileHandle tempFileT = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + "Age_of_Civilizations");
            String tempT = tempFileT.readString();
            String[] tagsSPLITED = tempT.split(";");

            for (int i = tagsSPLITED.length - 1; i >= 0; i--) {
               scenarioTags.add(tagsSPLITED[i]);
            }
         } else {
            List<String> tempFiles = CFG.getFileNames_O_Classic("map/" + CFG.map.getFileActiveMapPath() + "scenarios/");
            int i = 0;

            for (int iSize = tempFiles.size(); i < iSize; i++) {
               if (tempFiles.get(i).equals("Age_of_Civilizations")) {
                  tempFiles.remove(i);
                  break;
               }
            }

            i = 0;

            for (int iSize = tempFiles.size(); i < iSize; i++) {
               scenarioTags.add(tempFiles.get(i));
            }
         }
      } else {
         FileHandle tempFileT = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + "Age_of_Civilizations");
         String tempT = tempFileT.readString();
         String[] tagsSPLITED = tempT.split(";");

         for (int i = tagsSPLITED.length - 1; i >= 0; i--) {
            if (!scenarioTags.contains(tagsSPLITED[i])) {
               scenarioTags.add(tagsSPLITED[i]);
            }
         }

         try {
            FileHandle tempFileT2 = Gdx.files.internal("map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + "Age_of_Civilizations");
            String tempT2 = tempFileT2.readString();
            String[] tagsSPLITED2 = tempT2.split(";");

            for (int i = tagsSPLITED2.length - 1; i >= 0; i--) {
               if (!scenarioTags.contains(tagsSPLITED2[i])) {
                  scenarioTags.add(tagsSPLITED2[i]);
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      for (int a = 0; a < sUM.sUFS; a++) {
         List<String> tempFiles = CFG.getFileNames_O(sUM.sUF.get(a) + "map/" + CFG.map.getFileActiveMapPath() + "scenarios/");
         int i = 0;

         for (int iSize = tempFiles.size(); i < iSize; i++) {
            if (!scenarioTags.contains(tempFiles.get(i))) {
               scenarioTags.add(tempFiles.get(i));
            }
         }
      }

      for (int i = 0; i < sUM.sUFS; i++) {
         FileHandle[] files;
         if (FileManager.IS_MAC) {
            files = Gdx.files.external(sUM.sUF.get(i) + "map/" + CFG.map.getFileActiveMapPath() + "scenarios/").list();
         } else {
            files = Gdx.files.internal(sUM.sUF.get(i) + "map/" + CFG.map.getFileActiveMapPath() + "scenarios/").list();
         }

         for (FileHandle file : files) {
            if (!scenarioTags.contains(file.name())) {
               scenarioTags.add(file.name());
            }
         }
      }

      for (int a = 0; a < sUM.sUIIS; a++) {
         List<String> tempFiles = CFG.getFileNames_Absolute(sUM.sUII.get(a).getFolder() + "/" + "map/" + CFG.map.getFileActiveMapPath() + "scenarios/");
         int i = 0;

         for (int iSize = tempFiles.size(); i < iSize; i++) {
            if (!scenarioTags.contains(tempFiles.get(i))) {
               scenarioTags.add(tempFiles.get(i));
            }
         }
      }

      for (int i = 0; i < sUM.sUIIS; i++) {
         FileHandle[] files = Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + "map/" + CFG.map.getFileActiveMapPath() + "scenarios/").list();

         for (FileHandle file : files) {
            if (!scenarioTags.contains(file.name())) {
               scenarioTags.add(file.name());
            }
         }
      }

      List<String> tempScenarios_TagsList = new ArrayList<>();
      List<Boolean> tempIsInternal = new ArrayList<>();
      List<String> tempScenarios_Names = new ArrayList<>();
      List<Integer> tempScenarios_CivNum = new ArrayList<>();
      List<String> tempScenarios_Authors = new ArrayList<>();
      List<Integer> tempScenarios_Age = new ArrayList<>();
      List<Integer> tempScenarios_Year = new ArrayList<>();
      List<Integer> tempScenarios_Month = new ArrayList<>();
      List<Integer> tempScenarios_Day = new ArrayList<>();
      List<String> tempScenarios_Wikis = new ArrayList<>();
      int i = 0;

      for (int iSize = scenarioTags.size(); i < iSize; i++) {
         if (!scenarioTags.get(i).equals("Age_of_Civilizations")) {
            tempScenarios_TagsList.add(scenarioTags.get(i));
            tempIsInternal.add(true);
         }
      }

      for (int ix = 0; ix < tempScenarios_TagsList.size(); ix++) {
         try {
            new CFG.ConfigScenarioInfo();
            Json json = new Json();
            json.setElementType(CFG.ConfigScenarioInfo.class, "Data_Scenario_Info", CFG.Data_Scenario_Info.class);
            CFG.ConfigScenarioInfo var70 = json.fromJson(
               CFG.ConfigScenarioInfo.class,
               FileManager.loadFile(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + tempScenarios_TagsList.get(ix)
                        + "/"
                        + tempScenarios_TagsList.get(ix)
                        + "_INFO"
                        + ".json"
                  )
                  .reader("UTF8")
            );
            Iterator nStart = var70.Data_Scenario_Info.iterator();
            if (nStart.hasNext()) {
               Object e = nStart.next();
               CFG.Data_Scenario_Info tempData = (CFG.Data_Scenario_Info)e;
               tempScenarios_CivNum.add(tempData.Civs);
               tempScenarios_Names.add(tempData.Name);
               tempScenarios_Authors.add(tempData.Author);
               tempScenarios_Wikis.add(tempData.Wiki);
               tempScenarios_Age.add(tempData.Age);
               tempScenarios_Year.add(tempData.Year);
               tempScenarios_Month.add(tempData.Month);
               tempScenarios_Day.add(tempData.Day);
            }
         } catch (GdxRuntimeException ex) {
            if (CFG.LOGs) {
               CFG.exceptionStack(ex);
            }

            tempScenarios_CivNum.add(0);
            tempScenarios_Names.add("ERROR");
            tempScenarios_Authors.add("ERROR");
            tempScenarios_Wikis.add("");
            tempScenarios_Age.add(0);
            tempScenarios_Year.add(0);
            tempScenarios_Month.add(0);
            tempScenarios_Day.add(0);
         }
      }

      if (CFG.readLocalFiles()) {
         try {
            FileHandle tempFileT2 = Gdx.files.local("map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + "Age_of_Civilizations");
            String tempT2 = tempFileT2.readString();
            String[] tagsSPLITED2 = tempT2.split(";");
            int nStart = tempScenarios_TagsList.size();
            int ix = 0;

            for (int iSize = tagsSPLITED2.length; ix < iSize; ix++) {
               if (!tempScenarios_TagsList.contains(tagsSPLITED2[ix])) {
                  tempScenarios_TagsList.add(tagsSPLITED2[ix]);
                  tempIsInternal.add(false);
               }
            }

            for (int ixx = nStart; ixx < tempScenarios_TagsList.size(); ixx++) {
               FileHandle file = Gdx.files
                  .local(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + tempScenarios_TagsList.get(ixx)
                        + "/"
                        + tempScenarios_TagsList.get(ixx)
                        + "_INFO"
                        + ".json"
                  );
               String fileContent = file.readString();
               Json json = new Json();
               json.setElementType(CFG.ConfigScenarioInfo.class, "Data_Scenario_Info", CFG.Data_Scenario_Info.class);
               new CFG.ConfigScenarioInfo();
               CFG.ConfigScenarioInfo data = json.fromJson(CFG.ConfigScenarioInfo.class, fileContent);
               Iterator var24 = data.Data_Scenario_Info.iterator();
               if (var24.hasNext()) {
                  Object e = var24.next();
                  CFG.Data_Scenario_Info tempData = (CFG.Data_Scenario_Info)e;
                  tempScenarios_CivNum.add(tempData.Civs);
                  tempScenarios_Names.add(tempData.Name);
                  tempScenarios_Authors.add(tempData.Author);
                  tempScenarios_Wikis.add(tempData.Wiki);
                  tempScenarios_Age.add(tempData.Age);
                  tempScenarios_Year.add(tempData.Year);
                  tempScenarios_Month.add(tempData.Month);
                  tempScenarios_Day.add(tempData.Day);
               }
            }
         } catch (GdxRuntimeException var27) {
         }
      }

      if (CFG.core.getScenarioID() == -1) {
         defaultScenario = tempScenarios_TagsList.get(0);
         CFG.core.setScenarioID(0);
      }

      while (tempScenarios_TagsList.size() > 0) {
         i = 0;

         for (int ix = 1; ix < tempScenarios_TagsList.size(); ix++) {
            if (tempScenarios_Year.get(i) < tempScenarios_Year.get(ix)) {
               i = ix;
            }
         }

         this.lScenarios_TagsList.add(tempScenarios_TagsList.get(i));
         tempScenarios_TagsList.remove(i);
         this.isInternal.add(tempIsInternal.get(i));
         tempIsInternal.remove(i);
         this.lScenarios_CivNum.add(tempScenarios_CivNum.get(i));
         tempScenarios_CivNum.remove(i);
         this.lScenarios_Names.add(tempScenarios_Names.get(i));
         tempScenarios_Names.remove(i);
         this.lScenarios_Authors.add(tempScenarios_Authors.get(i));
         tempScenarios_Authors.remove(i);
         this.lScenarios_Wikis.add(tempScenarios_Wikis.get(i));
         tempScenarios_Wikis.remove(i);
         this.lScenarios_Age.add(tempScenarios_Age.get(i));
         tempScenarios_Age.remove(i);
         this.lScenarios_Year.add(tempScenarios_Year.get(i));
         tempScenarios_Year.remove(i);
         this.lScenarios_Month.add(tempScenarios_Month.get(i));
         tempScenarios_Month.remove(i);
         this.lScenarios_Day.add(tempScenarios_Day.get(i));
         tempScenarios_Day.remove(i);
      }

      if (defaultScenario != null) {
         for (int ix = 0; ix < this.lScenarios_TagsList.size(); ix++) {
            if (defaultScenario.equals(this.lScenarios_TagsList.get(ix))) {
               CFG.core.setScenarioID(ix);
               break;
            }
         }
      }

      SCENARIOS_SIZE = this.lScenarios_TagsList.size();
      if (initMap) {
         CFG.core.updateDaultScenarioID_ForMap();
      }
   }

   public final void disposeScenarios() {
      this.lScenarios_TagsList.clear();
      this.lScenarios_TagsList = new ArrayList<>();
      this.lScenarios_Names.clear();
      this.lScenarios_Names = new ArrayList<>();
      this.lScenarios_CivNum.clear();
      this.lScenarios_CivNum = new ArrayList<>();
      this.lScenarios_Authors.clear();
      this.lScenarios_Authors = new ArrayList<>();
      this.lScenarios_Wikis.clear();
      this.lScenarios_Wikis = new ArrayList<>();
      this.lScenarios_Age.clear();
      this.lScenarios_Age = new ArrayList<>();
      this.lScenarios_Year.clear();
      this.lScenarios_Year = new ArrayList<>();
      this.lScenarios_Month.clear();
      this.lScenarios_Month = new ArrayList<>();
      this.lScenarios_Day.clear();
      this.lScenarios_Day = new ArrayList<>();
      this.isInternal.clear();
      this.isInternal = new ArrayList<>();
      SCENARIOS_SIZE = 0;
   }

   public final List<Civilization> loadCivilizations_RandomGame() {
      Random oR = new Random();
      List<Civilization> lCivs = new ArrayList<>();
      lCivs.add(CFG.core.getNeutralCivilization());
      lCivs.get(0).setCivId(0);
      List<String> lRandomGameCivsTags = new ArrayList<>();
      if (CFG.RANDOM_PLACEMENT) {
         FileHandle tempFileT = FileManager.loadFile("game/civilizations/Age_of_Civilizations");
         String tempT = tempFileT.readString();
         String[] tagsSPLITED = tempT.split(";");
         String[] tagsSPLITED_ED = new String[0];

         try {
            FileHandle tempFileT_ED = null;
            if (CFG.isAndroid()) {
               tempFileT_ED = Gdx.files.local("game/civilizations_editor/Age_of_Civilizations");
            } else {
               tempFileT_ED = FileManager.loadFile("game/civilizations_editor/Age_of_Civilizations");
            }

            String tempT_ED = tempFileT_ED.readString();
            tagsSPLITED_ED = tempT_ED.split(";");
         } catch (GdxRuntimeException var26) {
         }

         List<String> nCivsTags = new ArrayList<>();
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            if (!CFG.randomGameManager.isTagTaken(tagsSPLITED[i])) {
               nCivsTags.add(tagsSPLITED[i]);
            }
         }

         i = 0;

         for (int iSize = tagsSPLITED_ED.length; i < iSize; i++) {
            if (!CFG.randomGameManager.isTagTaken(tagsSPLITED_ED[i])) {
               nCivsTags.add(tagsSPLITED[i]);
            }
         }

         for (int ix = 0; ix < CFG.randomGameManager.getPlayersSize(); ix++) {
            if (CFG.randomGameManager.getPlayer(ix).getTag() != null) {
               lRandomGameCivsTags.add(CFG.randomGameManager.getPlayer(ix).getTag());
            } else {
               int nR = oR.nextInt(nCivsTags.size());
               lRandomGameCivsTags.add(nCivsTags.get(nR));
               nCivsTags.remove(nR);
            }
         }

         try {
            i = 0;
            int nR = 0;

            while (i < CFG.randomGameManager.getCivilizationsSize()) {
               nR = oR.nextInt(nCivsTags.size());
               lRandomGameCivsTags.add(nCivsTags.get(nR));
               nCivsTags.remove(nR);
               i++;
            }
         } catch (Exception var32) {
         }

         try {
            String tempTag = null;
            boolean add = true;
            int ix = 0;

            for (int iSize = lRandomGameCivsTags.size(); ix < iSize; ix++) {
               int nRandIdeology = oR.nextInt(CFG.ideologiesMgr.getIdeologiesSize());
               int nNumOfTries = 0;

               while (
                  (CFG.ideologiesMgr.getIdeologyID(nRandIdeology).REVOLUTIONARY || CFG.ideologiesMgr.getIdeologyID(nRandIdeology).CAN_BECOME_CIVILIZED >= 0)
                     && nNumOfTries++ < 8
               ) {
                  nRandIdeology = oR.nextInt(CFG.ideologiesMgr.getIdeologiesSize());
               }

               add = true;
               String var47 = CFG.ideologiesMgr.getRealTag(lRandomGameCivsTags.get(ix)) + CFG.ideologiesMgr.getIdeologyID(nRandIdeology).getExtraTag();

               for (int j = ix + 1; j < iSize; j++) {
                  if (var47.equals(lRandomGameCivsTags.get(j))) {
                     add = false;
                     break;
                  }
               }

               if (add) {
                  for (int j = ix - 1; j >= 0; j--) {
                     if (var47.equals(lRandomGameCivsTags.get(j))) {
                        add = false;
                        break;
                     }
                  }

                  if (add) {
                     lRandomGameCivsTags.set(ix, var47);
                  }
               }

               Civilization_GameData3 civData = Core.loadCivilization(lRandomGameCivsTags.get(ix));
               int tCapital = 0;
               if (ix < CFG.randomGameManager.getPlayersSize() && CFG.randomGameManager.getPlayer(ix).getCapitalProvinceID() >= 0) {
                  tCapital = CFG.randomGameManager.getPlayer(ix).getCapitalProvinceID();
               } else {
                  tCapital = -1;
               }

               lCivs.add(
                  new Civilization(
                     lRandomGameCivsTags.get(ix), civData.getR(), civData.getG(), civData.getB(), tCapital, ix + 1, civData.iReligionID, civData.iGroupID, true
                  )
               );
               lCivs.get(ix + 1).setCivId(ix + 1);
               lCivs.get(ix + 1)
                  .setTechLevel(
                     (
                           GameValues.gvInGame.RANDOM_GAME_TECHNOLOGY_MIN
                              + Math.min(
                                 GameValues.gvInGame.RANDOM_GAME_TECHNOLOGY_PER_AGE * GameCalendar.CURRENT_AGEID,
                                 GameValues.gvInGame.RANDOM_GAME_TECHNOLOGY_PER_AGE_MAX
                              )
                              + oR.nextInt(GameValues.gvInGame.RANDOM_GAME_TECHNOLOGY_RANDOM)
                        )
                        / 100.0F
                  );
               lCivs.get(ix + 1).setHappiness(68 + oR.nextInt(16));
               if (tCapital >= 0) {
                  CFG.core.getProv(lCivs.get(ix + 1).getCapitalProvID()).setCivId_LoadScenario(ix + 1);
               }

               lCivs.get(ix + 1).setGold(CFG.core.getGameScenars().getScenario_StartingMoney());
            }
         } catch (Exception e) {
            CFG.exceptionStack(e);
         }
      } else {
         FileHandle tempFileT = FileManager.loadFile("game/civilizations/Age_of_Civilizations");
         String tempT = tempFileT.readString();
         String[] tagsSPLITED = tempT.split(";");
         String[] tagsSPLITED_ED = new String[0];

         try {
            FileHandle tempFileT_ED = null;
            if (CFG.isAndroid()) {
               tempFileT_ED = Gdx.files.local("game/civilizations_editor/Age_of_Civilizations");
            } else {
               tempFileT_ED = FileManager.loadFile("game/civilizations_editor/Age_of_Civilizations");
            }

            String tempT_ED = tempFileT_ED.readString();
            tagsSPLITED_ED = tempT_ED.split(";");
         } catch (GdxRuntimeException var25) {
         }

         List<String> nCivsTags = new ArrayList<>();
         List<Game_Scenarios.RandomGame_AoCMode> civsToAdd = new ArrayList<>();
         int i = 0;

         for (int iSize = tagsSPLITED.length; i < iSize; i++) {
            if (!CFG.randomGameManager.isTagTaken(tagsSPLITED[i])) {
               nCivsTags.add(tagsSPLITED[i]);
            }
         }

         i = 0;

         for (int iSize = tagsSPLITED_ED.length; i < iSize; i++) {
            if (!CFG.randomGameManager.isTagTaken(tagsSPLITED_ED[i])) {
               nCivsTags.add(tagsSPLITED[i]);
            }
         }

         for (int ix = 0; ix < CFG.randomGameManager.getPlayersSize(); ix++) {
            if (CFG.randomGameManager.getPlayer(ix).getTag() != null) {
               civsToAdd.add(
                  new Game_Scenarios.RandomGame_AoCMode(
                     CFG.randomGameManager.getPlayer(ix).getTag(), CFG.randomGameManager.getPlayer(ix).getCapitalProvinceID()
                  )
               );
            } else if (CFG.randomGameManager.getPlayer(ix).getCapitalProvinceID() >= 0) {
               int nR = oR.nextInt(nCivsTags.size());
               civsToAdd.add(new Game_Scenarios.RandomGame_AoCMode(nCivsTags.get(nR), CFG.randomGameManager.getPlayer(ix).getCapitalProvinceID()));
               nCivsTags.remove(nR);
            }
         }

         for (int o = 0; o < civsToAdd.size(); o++) {
            try {
               Civilization_GameData3 civData = Core.loadCivilization(civsToAdd.get(o).sTag);
               int tCapital = civsToAdd.get(o).iCapitalID;
               lCivs.add(
                  new Civilization(
                     civsToAdd.get(o).sTag, civData.getR(), civData.getG(), civData.getB(), tCapital, o + 1, civData.iReligionID, civData.iGroupID, true
                  )
               );
               lCivs.get(o + 1).setCivId(o + 1);
               lCivs.get(o + 1).setTechLevel((20 + Math.min(5 * GameCalendar.CURRENT_AGEID, 25) + oR.nextInt(10)) / 100.0F);
               lCivs.get(o + 1).setHappiness(68 + oR.nextInt(16));
               if (tCapital >= 0) {
                  CFG.core.getProv(lCivs.get(o + 1).getCapitalProvID()).setCivId_LoadScenario(o + 1);
               }

               lCivs.get(o + 1).setGold(CFG.core.getGameScenars().getScenario_StartingMoney());
            } catch (Exception var24) {
            }
         }

         List<Integer> lPossibleCapitals = new ArrayList<>();

         for (int ix = 0; ix < CFG.core.getProvinSize(); ix++) {
            if (!CFG.core.getProv(ix).getSeaProv()) {
               CFG.core.getProv(ix).setIsCapital(false);
            }
         }

         for (int ix = 0; ix < CFG.randomGameManager.getPlayersSize(); ix++) {
            if (CFG.randomGameManager.getPlayer(ix).getCapitalProvinceID() >= 0) {
               CFG.core.getProv(CFG.randomGameManager.getPlayer(ix).getCapitalProvinceID()).setIsCapital(true);
            }
         }

         for (int ix = 0; ix < CFG.core.getProvinSize(); ix++) {
            if (!CFG.core.getProv(ix).getSeaProv() && CFG.core.getProv(ix).getWastelandLvl() < 0 && !CFG.core.getProv(ix).isCapital()) {
               try {
                  if (FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "suggested_owners/" + ix).exists()) {
                     lPossibleCapitals.add(ix);
                  }
               } catch (GdxRuntimeException ex) {
               }
            }
         }

         if (lPossibleCapitals.size() < 100) {
            for (int ix = 0; ix < CFG.core.getProvinSize(); ix++) {
               if (!CFG.core.getProv(ix).getSeaProv()
                  && CFG.core.getProv(ix).getWastelandLvl() < 0
                  && !CFG.core.getProv(ix).isCapital()
                  && !lPossibleCapitals.contains(ix)) {
                  lPossibleCapitals.add(ix);
               }
            }
         }

         try {
            int extraToAddForPlayers = civsToAdd.size() - CFG.randomGameManager.getPlayersSize();

            for (int ix = 0; ix < CFG.randomGameManager.getCivilizationsSize() + extraToAddForPlayers && !lPossibleCapitals.isEmpty(); ix++) {
               try {
                  int tempCapitalID = 0;
                  int iNumOfItterations = 0;

                  while (true) {
                     int tRandID = CFG.oR.nextInt(lPossibleCapitals.size());
                     tempCapitalID = lPossibleCapitals.get(tRandID);
                     iNumOfItterations++;
                     if (!CFG.core.getProv(tempCapitalID).isCapital()) {
                        boolean found = true;

                        for (int o = 0; o < CFG.core.getProv(tempCapitalID).getNeighProvincesSize(); o++) {
                           if (CFG.core.getProv(CFG.core.getProv(tempCapitalID).getNeighProvinces(o)).getIsCapital_Just()) {
                              found = false;
                              break;
                           }
                        }

                        if (found || iNumOfItterations > 18) {
                           found = false;
                           List<String> lPossibleCapitals_Tags = new ArrayList<>();

                           try {
                              FileHandle file = FileManager.loadFile(
                                 "map/" + CFG.map.getFileActiveMapPath() + "suggested_owners/" + lPossibleCapitals.get(tRandID)
                              );
                              String sOwners = file.readString();
                              String[] sRes = sOwners.split(";");

                              for (int j = 0; j < sRes.length; j += 2) {
                                 int nIdeology = CFG.ideologiesMgr.getIdeologyID(sRes[j]);
                                 if (CFG.ideologiesMgr.getIdeologyID(nIdeology).CAN_BECOME_CIVILIZED >= 0) {
                                    lPossibleCapitals_Tags.add(CFG.ideologiesMgr.getRealTag(sRes[j]));
                                 } else {
                                    lPossibleCapitals_Tags.add(sRes[j]);
                                 }
                              }

                              for (int j = lPossibleCapitals_Tags.size() - 1; j >= 0; j--) {
                                 for (int k = civsToAdd.size() - 1; k >= 0; k--) {
                                    if (civsToAdd.get(k).sTag.equals(lPossibleCapitals_Tags.get(j))) {
                                       lPossibleCapitals_Tags.remove(j);
                                       break;
                                    }
                                 }
                              }

                              if (lPossibleCapitals_Tags.size() == 0) {
                                 lPossibleCapitals.remove(tRandID);
                                 continue;
                              }

                              found = true;
                           } catch (GdxRuntimeException ex) {
                              lPossibleCapitals.remove(tRandID);
                              continue;
                           }

                           if (!found) {
                              break;
                           }

                           try {
                              int nTagIDToAdd = CFG.oR.nextInt(lPossibleCapitals_Tags.size());
                              Civilization_GameData3 civData = Core.loadCivilization(lPossibleCapitals_Tags.get(nTagIDToAdd));
                              int tCapital = lPossibleCapitals.get(tRandID);
                              civsToAdd.add(new Game_Scenarios.RandomGame_AoCMode(lPossibleCapitals_Tags.get(nTagIDToAdd), tCapital));
                              int tCivID = lCivs.size();
                              lCivs.add(
                                 new Civilization(
                                    lPossibleCapitals_Tags.get(nTagIDToAdd),
                                    civData.getR(),
                                    civData.getG(),
                                    civData.getB(),
                                    tCapital,
                                    tCivID,
                                    civData.iReligionID,
                                    civData.iGroupID,
                                    true
                                 )
                              );
                              lCivs.get(tCivID).setCivId(tCivID);
                              lCivs.get(tCivID)
                                 .setTechLevel(
                                    (
                                          GameValues.gvInGame.RANDOM_GAME_TECHNOLOGY_MIN
                                             + Math.min(
                                                GameValues.gvInGame.RANDOM_GAME_TECHNOLOGY_PER_AGE * GameCalendar.CURRENT_AGEID,
                                                GameValues.gvInGame.RANDOM_GAME_TECHNOLOGY_PER_AGE_MAX
                                             )
                                             + oR.nextInt(GameValues.gvInGame.RANDOM_GAME_TECHNOLOGY_RANDOM)
                                       )
                                       / 100.0F
                                 );
                              lCivs.get(tCivID).setHappiness(68 + oR.nextInt(16));
                              if (tCapital >= 0) {
                                 CFG.core.getProv(lCivs.get(tCivID).getCapitalProvID()).setCivId_LoadScenario(tCivID);
                                 CFG.core.getProv(tCapital).setIsCapital(true);
                              }

                              lCivs.get(tCivID).setGold(CFG.core.getGameScenars().getScenario_StartingMoney());
                              lPossibleCapitals.remove(tRandID);
                              break;
                           } catch (Exception e) {
                              lPossibleCapitals.remove(tRandID);
                           }
                        }
                     } else {
                        lPossibleCapitals.remove(tRandID);
                     }
                  }
               } catch (StackOverflowError ex) {
                  CFG.exceptionStack(ex);
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }

      return lCivs;
   }

   public final List<Civilization> loadCivilizationsLoadGame(List<Save_Civ_GameData> nCivsData, int startCivID) {
      GameCalendar.updateAge(false);
      List<Civilization> lCivs = new ArrayList<>();
      if (startCivID == 0) {
         lCivs.add(CFG.core.getNeutralCivilization());
         lCivs.get(0).setCivId(0);
      }

      for (int i = 0; i < nCivsData.size(); i++) {
         lCivs.add(new Civilization(nCivsData.get(i), startCivID + i + (startCivID == 0 ? 1 : 0)));
      }

      CFG.map.getMpB().disposeMinimapOfCivilizations();
      return lCivs;
   }

   public final List<Civilization> loadCivilizations(boolean nEditor) {
      CFG.FILL_THE_MAP = true;
      GameCalendar.CURRENT_AGEID = this.getScenarioAgeID(CFG.core.getScenarioID());
      List<Civilization> lCivs = new ArrayList<>();
      lCivs.add(CFG.core.getNeutralCivilization());
      lCivs.get(0).setCivId(0);
      FileHandle file;
      FileHandle fileProvince;
      if (this.isInternal.get(CFG.core.getScenarioID())) {
         file = FileManager.loadFile(
            "map/"
               + CFG.map.getFileActiveMapPath()
               + "scenarios/"
               + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
               + "/"
               + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
         );
         fileProvince = FileManager.loadFile(
            "map/"
               + CFG.map.getFileActiveMapPath()
               + "scenarios/"
               + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
               + "/"
               + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
               + "_PD"
         );
      } else {
         try {
            file = Gdx.files
               .local(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
               );
            fileProvince = Gdx.files
               .local(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "_PD"
               );
         } catch (Exception ex) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
            );
            fileProvince = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "_PD"
            );
         }
      }

      try {
         Scenario_GameData tempScenarioGameData = (Scenario_GameData)CFG.deserialize(file.readBytes());
         this.setScenarioStartingArmyInCapitals(tempScenarioGameData.getStartingArmyInCapitals());
         this.setScenario_NeutralArmy(tempScenarioGameData.getNeutralArmy());
         this.setScenarioStartingPopulation(tempScenarioGameData.getStartingPopulation());
         this.setScenarioStartingEconomy(tempScenarioGameData.getStartingEconomy());
         this.setScenarioStartingMoney(tempScenarioGameData.getStartingMoney());
         this.setScenario_PopulationGrowthRate_Modifier(tempScenarioGameData.getPopulationGrowthRate_Modifier());
         this.setScenario_EconomyGrowthRate_Modifier(tempScenarioGameData.getEconomyGrowthRate_Modifier());
         this.setScenario_DiseasesDeathRate_Modifier(tempScenarioGameData.getDiseasesDeathRate_Modifier());
         this.setScenarioActivePallet_TAG(tempScenarioGameData.getActivePalletOfColors_TAG());
         GameCalendar.ENABLE_COLONIZATION = tempScenarioGameData.getColonization();
         GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = tempScenarioGameData.ENABLE_COLONIZATION_NEUTRAL_PROVINCES;
         GameCalendar.COLONIZATION_TECH_LEVEL = tempScenarioGameData.COLONIZATION_TECH_LEVEL;

         for (int i = 0; i < tempScenarioGameData.getCivSize(); i++) {
            Civilization_GameData3 civData = Core.loadCivilization(tempScenarioGameData.getCivTag(i));
            lCivs.add(
               new Civilization(
                  tempScenarioGameData.getCivTag(i),
                  civData.getR(),
                  civData.getG(),
                  civData.getB(),
                  tempScenarioGameData.getCivCapital(i),
                  i + 1,
                  civData.iReligionID,
                  civData.iGroupID,
                  false
               )
            );
            lCivs.get(i + 1).setCivId(i + 1);
            lCivs.get(i + 1).setTechLevel(tempScenarioGameData.getTechnologyLevel(i));
            lCivs.get(i + 1).setHappiness(tempScenarioGameData.getHappiness(i));
            if (nEditor) {
               lCivs.get(i + 1).setGold(-999999 == tempScenarioGameData.getStartingMoneyCiv(i) ? -999999 : tempScenarioGameData.getStartingMoneyCiv(i));
            } else {
               lCivs.get(i + 1)
                  .setGold(
                     -999999 == tempScenarioGameData.getStartingMoneyCiv(i)
                        ? (
                           CFG.ideologiesMgr.getIdeologyID(lCivs.get(i + 1).getIdeology()).CAN_BECOME_CIVILIZED >= 0
                              ? tempScenarioGameData.getStartingMoney() / 10
                              : tempScenarioGameData.getStartingMoney()
                        )
                        : tempScenarioGameData.getStartingMoneyCiv(i)
                  );
            }

            if (lCivs.get(i + 1).getCapitalProvID() >= 0) {
               CFG.core.getProv(lCivs.get(i + 1).getCapitalProvID()).setCivId_LoadScenario(i + 1);
            }
         }

         CFG.initCreateScenario_TechnologyLevelsByContinents_Civ();

         for (int i = 0; i < tempScenarioGameData.getCivSize(); i++) {
            CFG.addCreateScenario_TechnologyLevelsByContinents_Civ(tempScenarioGameData.getTechnologyByContinents(i));
         }

         Scenario_GameData var21 = null;
         Scenario_GameData_Province2 scenario_GameData_Province = (Scenario_GameData_Province2)CFG.deserialize(fileProvince.readBytes());
         if (scenario_GameData_Province.getProvinceOwners() != null) {
            try {
               int i = 0;

               for (int iSize = scenario_GameData_Province.getProvinceOwners().size(); i < iSize; i++) {
                  CFG.core.getProv(i).setCivId_LoadScenario(scenario_GameData_Province.getProvinceOwners().get(i));
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         Object var25 = null;
      } catch (Exception e) {
         CFG.exceptionStack(e);
      }

      if (!nEditor) {
         boolean foundRandomCivilization = false;
         int i = 1;

         for (int iSize = lCivs.size(); i < iSize; i++) {
            if (lCivs.get(i).getCivTag().equals("ran")) {
               foundRandomCivilization = true;
               break;
            }
         }

         if (foundRandomCivilization) {
            FileHandle tempFileT = FileManager.loadFile("game/civilizations/Age_of_Civilizations");
            String tempT = tempFileT.readString();
            String[] tagsSPLITED = tempT.split(";");
            Random oR = new Random();
            int ix = 1;

            for (int iSize = lCivs.size(); ix < iSize; ix++) {
               if (lCivs.get(ix).getCivTag().equals("ran")) {
                  while (true) {
                     int tempTagID = oR.nextInt(tagsSPLITED.length);
                     if (!tagsSPLITED[tempTagID].equals("ran")) {
                        if (!CFG.isInTheCivGameTag(tagsSPLITED[tempTagID])) {
                           FileHandle fileCiv = FileManager.loadFile("game/civilizations/" + tagsSPLITED[tempTagID]);

                           try {
                              Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                              lCivs.get(ix).setCivTag(tempCivData.getCivTag());
                              lCivs.get(ix).setCivName(CFG.lang.getCiv(tempCivData.getCivTag()));
                              lCivs.get(ix).setR(tempCivData.getR());
                              lCivs.get(ix).setG(tempCivData.getG());
                              lCivs.get(ix).setB(tempCivData.getB());
                              lCivs.get(ix).disposeFlag();
                              lCivs.get(ix).loadFlag();
                              Object var32 = null;
                           } catch (ClassNotFoundException var16) {
                           } catch (IOException var17) {
                           }
                           break;
                        }
                        continue;
                     }
                  }
               }
            }
         }
      }

      CFG.map.getMpB().disposeMinimapOfCivilizations();

      try {
         this.sActiveScenarioTag = this.getScenarioTagID(CFG.core.getScenarioID());
      } catch (IndexOutOfBoundsException ex) {
         this.sActiveScenarioTag = "";
      }

      return lCivs;
   }

   public final void loadProvincesData(boolean nEditor) {
      FileHandle file;
      if (this.isInternal.get(CFG.core.getScenarioID())) {
         file = FileManager.loadFile(
            "map/"
               + CFG.map.getFileActiveMapPath()
               + "scenarios/"
               + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
               + "/"
               + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
               + "_W"
         );
      } else {
         try {
            file = Gdx.files
               .local(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "_W"
               );
         } catch (Exception ex) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "_W"
            );
         }
      }

      try {
         Scenario_WastelandProvinces_GameData scenario_WastelandProvinces_GameData = (Scenario_WastelandProvinces_GameData)CFG.deserialize(file.readBytes());
         int i = 0;

         for (int iSize = scenario_WastelandProvinces_GameData.getWastelandProvincesSize(); i < iSize; i++) {
            CFG.core.getProv(scenario_WastelandProvinces_GameData.getWastelandProvinceID(i)).setWastelandLvl(0);
         }

         Object var8 = null;
      } catch (Exception var7) {
      }

      this.buildProvincePopulationAndEconomy(true, nEditor);
   }

   public final void loadEventsData() {
      try {
         CFG.eventsManager.events = new Events_GameData();
         if (!Menu_InitGame.DJE && EventsJ.loadEventsJ()) {
            CFG.eventsManager.FXABF();
         } else {
            try {
               FileHandle file = null;

               try {
                  if (this.isInternal.get(CFG.core.getScenarioID())) {
                     file = FileManager.loadFile(
                        "map/"
                           + CFG.map.getFileActiveMapPath()
                           + "scenarios/"
                           + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                           + "/"
                           + "events/"
                           + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                           + "_E"
                     );
                  } else {
                     try {
                        file = Gdx.files
                           .local(
                              "map/"
                                 + CFG.map.getFileActiveMapPath()
                                 + "scenarios/"
                                 + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                                 + "/"
                                 + "events/"
                                 + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                                 + "_E"
                           );
                     } catch (Exception ex) {
                        file = FileManager.loadFile(
                           "map/"
                              + CFG.map.getFileActiveMapPath()
                              + "scenarios/"
                              + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                              + "/"
                              + "events/"
                              + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                              + "_E"
                        );
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }

               try {
                  CFG.eventsManager.events = (Events_GameData)CFG.deserialize(file.readBytes());
                  CFG.eventsManager.FXABF();
               } catch (Exception e) {
                  CFG.eventsManager.events = new Events_GameData();
                  CFG.eventsManager.FXABF();
                  CFG.exceptionStack(e);
               }
            } catch (Exception ex) {
               CFG.eventsManager.events = new Events_GameData();
               CFG.eventsManager.FXABF();
               CFG.exceptionStack(ex);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void loadCoresData() {
      try {
         FileHandle file;
         if (this.isInternal.get(CFG.core.getScenarioID())) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "_C"
            );
         } else {
            try {
               file = Gdx.files
                  .local(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "_C"
                  );
            } catch (Exception ex) {
               file = FileManager.loadFile(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "_C"
               );
            }
         }

         try {
            CFG.province_CoresGD = (Province_Cores_GameData)CFG.deserialize(file.readBytes());
         } catch (Exception e) {
            CFG.province_CoresGD = new Province_Cores_GameData();
         }
      } catch (GdxRuntimeException ex) {
         CFG.province_CoresGD = new Province_Cores_GameData();
      }

      try {
         FileHandle file;
         if (this.isInternal.get(CFG.core.getScenarioID())) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "_O"
            );
         } else {
            try {
               file = Gdx.files
                  .local(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "_O"
                  );
            } catch (Exception ex) {
               file = FileManager.loadFile(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "_O"
               );
            }
         }

         Province_GameData_Occupied occupied = (Province_GameData_Occupied)CFG.deserialize(file.readBytes());

         for (int i = 0; i < occupied.provinceID.size(); i++) {
            CFG.core.getProv(occupied.provinceID.get(i)).setTrueOwnerOfProv(occupied.civID.get(i));
            CFG.core.getProv(occupied.provinceID.get(i)).getCores().addNewCore(occupied.civID.get(i), 1);
         }
      } catch (Exception var8) {
      }
   }

   public final void loadCoresDataEditor() {
      try {
         FileHandle file;
         if (this.isInternal.get(CFG.core.getScenarioID())) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "_C"
            );
         } else {
            try {
               file = Gdx.files
                  .local(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "_C"
                  );
            } catch (Exception ex) {
               file = FileManager.loadFile(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "_C"
               );
            }
         }

         try {
            CFG.province_CoresGD = (Province_Cores_GameData)CFG.deserialize(file.readBytes());
         } catch (Exception e) {
            CFG.province_CoresGD = new Province_Cores_GameData();
         }

         try {
            for (int i = 0; i < CFG.province_CoresGD.getProvincesSize(); i++) {
               CFG.core.getProv(CFG.province_CoresGD.lProvinces.get(i).iProvinceID).buildProvinceCore();

               for (int j = 0; j < CFG.province_CoresGD.lProvinces.get(i).lCores.size(); j++) {
                  CFG.core
                     .getProv(CFG.province_CoresGD.lProvinces.get(i).iProvinceID)
                     .getCores()
                     .addNewCore(CFG.province_CoresGD.lProvinces.get(i).lCores.get(j).iCivID, GameCalendar.TURNID);
               }
            }
         } catch (Exception var8) {
         }
      } catch (GdxRuntimeException ex) {
         CFG.province_CoresGD = new Province_Cores_GameData();
      }

      try {
         FileHandle file;
         if (this.isInternal.get(CFG.core.getScenarioID())) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "_O"
            );
         } else {
            try {
               file = Gdx.files
                  .local(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "_O"
                  );
            } catch (Exception ex) {
               file = FileManager.loadFile(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "_O"
               );
            }
         }

         Province_GameData_Occupied occupied = (Province_GameData_Occupied)CFG.deserialize(file.readBytes());

         for (int i = 0; i < occupied.provinceID.size(); i++) {
            CFG.core.getProv(occupied.provinceID.get(i)).setTrueOwnerOfProv(occupied.civID.get(i));
         }
      } catch (Exception var7) {
      }
   }

   public final void buildDiplomacy() {
      CFG.core.buildAlliances();
      CFG.core.buildWars();

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).buildDiplomacy(true);
      }
   }

   public final void loadDiplomacyData(boolean editor) {
      this.buildDiplomacy();
      FileHandle file;
      if (this.isInternal.get(CFG.core.getScenarioID())) {
         file = FileManager.loadFile(
            "map/"
               + CFG.map.getFileActiveMapPath()
               + "scenarios/"
               + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
               + "/"
               + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
               + "_D"
         );
      } else {
         try {
            file = Gdx.files
               .local(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "_D"
               );
         } catch (Exception ex) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "_D"
            );
         }
      }

      try {
         Scenario_GameData_Diplomacy2 scenario_GameData_Diplomacy = (Scenario_GameData_Diplomacy2)CFG.deserialize(file.readBytes());

         for (int i = 0; i < scenario_GameData_Diplomacy.getVassals().size(); i++) {
            if (scenario_GameData_Diplomacy.getVassals().get(i).getCivLordID() < CFG.core.getCivsSize()) {
               CFG.core
                  .getCiv(scenario_GameData_Diplomacy.getVassals().get(i).getCivID())
                  .setPuppetOfCivId(scenario_GameData_Diplomacy.getVassals().get(i).getCivLordID());
            }
         }

         for (int i = 0; i < scenario_GameData_Diplomacy.getAlliances().size(); i++) {
            CFG.core.addAlliance(scenario_GameData_Diplomacy.getAlliances().get(i).getName());

            for (int j = 0; j < scenario_GameData_Diplomacy.getAlliances().get(i).getCivs().size(); j++) {
               CFG.core.getAlliance(i + 1).addCivilization(scenario_GameData_Diplomacy.getAlliances().get(i).getCivs().get(j));
               CFG.core.getCiv(scenario_GameData_Diplomacy.getAlliances().get(i).getCivs().get(j)).setAlliance(i + 1);
            }

            CFG.core
               .getAlliance(i + 1)
               .setColorOfAlliance(
                  new Color_GameData(
                     scenario_GameData_Diplomacy.getAlliances().get(i).getColor().getR(),
                     scenario_GameData_Diplomacy.getAlliances().get(i).getColor().getG(),
                     scenario_GameData_Diplomacy.getAlliances().get(i).getColor().getB()
                  )
               );
         }

         if (editor) {
            for (int i = 0; i < scenario_GameData_Diplomacy.getRelations().size(); i++) {
               CFG.core
                  .setCivRelationOfCivB(
                     scenario_GameData_Diplomacy.getRelations().get(i).getCivA(),
                     scenario_GameData_Diplomacy.getRelations().get(i).getCivB(),
                     scenario_GameData_Diplomacy.getRelations().get(i).getValue()
                  );
            }
         } else {
            for (int i = 0; i < scenario_GameData_Diplomacy.getRelations().size(); i++) {
               CFG.core
                  .setCivRelationOfCivB(
                     scenario_GameData_Diplomacy.getRelations().get(i).getCivA(),
                     scenario_GameData_Diplomacy.getRelations().get(i).getCivB(),
                     scenario_GameData_Diplomacy.getRelations().get(i).getValue()
                  );
            }

            if (GameValues.gvDiplomacy.NEW_GAME_SET_RANDOM_RELATIONS) {
               for (int i = 1; i < CFG.core.getCivsSize() - 1; i++) {
                  for (int j = i + 1; j < CFG.core.getCivsSize(); j++) {
                     if ((int)CFG.core.getCivRelationOfCivB(i, j) == 0) {
                        CFG.core
                           .setCivRelationOfCivB(
                              i,
                              j,
                              CFG.oR.nextInt(GameValues.gvDiplomacy.NEW_GAME_RANDOM_RELATIONS_RANDOM)
                                 - GameValues.gvDiplomacy.NEW_GAME_RANDOM_RELATIONS_BASE_MINUS
                           );
                     }

                     if ((int)CFG.core.getCivRelationOfCivB(j, i) == 0) {
                        CFG.core
                           .setCivRelationOfCivB(
                              j,
                              i,
                              CFG.oR.nextInt(GameValues.gvDiplomacy.NEW_GAME_RANDOM_RELATIONS_RANDOM)
                                 - GameValues.gvDiplomacy.NEW_GAME_RANDOM_RELATIONS_BASE_MINUS
                           );
                     }
                  }
               }
            }
         }

         for (int i = 0; i < scenario_GameData_Diplomacy.getMilitaryAccess().size(); i++) {
            CFG.core
               .setMilitaryAccess(
                  scenario_GameData_Diplomacy.getMilitaryAccess().get(i).getCivA(),
                  scenario_GameData_Diplomacy.getMilitaryAccess().get(i).getCivB(),
                  scenario_GameData_Diplomacy.getMilitaryAccess().get(i).getValue()
               );
         }

         for (int i = 0; i < scenario_GameData_Diplomacy.getGuarantee().size(); i++) {
            CFG.core
               .setGuarantee(
                  scenario_GameData_Diplomacy.getGuarantee().get(i).getCivA(),
                  scenario_GameData_Diplomacy.getGuarantee().get(i).getCivB(),
                  scenario_GameData_Diplomacy.getGuarantee().get(i).getValue()
               );
         }

         for (int i = 0; i < scenario_GameData_Diplomacy.getPacts().size(); i++) {
            CFG.core
               .setCivNonAggressionPact(
                  scenario_GameData_Diplomacy.getPacts().get(i).getCivA(),
                  scenario_GameData_Diplomacy.getPacts().get(i).getCivB(),
                  scenario_GameData_Diplomacy.getPacts().get(i).getValue()
               );
         }

         for (int i = 0; i < scenario_GameData_Diplomacy.getDefensivePacts().size(); i++) {
            CFG.core
               .setDefensivePact(
                  scenario_GameData_Diplomacy.getDefensivePacts().get(i).getCivA(),
                  scenario_GameData_Diplomacy.getDefensivePacts().get(i).getCivB(),
                  scenario_GameData_Diplomacy.getDefensivePacts().get(i).getValue()
               );
         }

         for (int i = 0; i < scenario_GameData_Diplomacy.getTruces().size(); i++) {
            CFG.core
               .setCivTruce(
                  scenario_GameData_Diplomacy.getTruces().get(i).getCivA(),
                  scenario_GameData_Diplomacy.getTruces().get(i).getCivB(),
                  scenario_GameData_Diplomacy.getTruces().get(i).getValue()
               );
         }

         Object var10 = null;
      } catch (ClassNotFoundException e) {
         CFG.toastM.addM("Error - Diplomacy Data");
      } catch (IOException var8) {
      } catch (Exception var9) {
      }

      GameManager.buildFriendlyCivs();
   }

   public final void loadArmiesData() {
      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         CFG.core.getProv(i).resetArmiesNewGame(0);
         if (!CFG.core.getProv(i).getSeaProv() && CFG.core.getProv(i).getWastelandLvl() < 0) {
            if (CFG.core.getProv(i).getCivId() == 0) {
               CFG.core.getProv(i).updateArmy4(this.getScenario_NeutralArmy());
            } else if (CFG.core.getProv(i).isCapital()) {
               if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.core.getProv(i).getCivId()).getIdeology()).CAN_BECOME_CIVILIZED >= 0) {
                  CFG.core.getProv(i).updateArmy4(this.getScenario_StartingArmyInCapitals() / 10);
               } else {
                  CFG.core.getProv(i).updateArmy4(this.getScenario_StartingArmyInCapitals());
               }
            }
         }
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         CFG.core.getProv(i).provinceVolunteerArmySent.clear();
      }

      try {
         FileHandle file;
         if (this.isInternal.get(CFG.core.getScenarioID())) {
            file = FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "scenarios/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "/"
                  + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                  + "_A"
            );
         } else {
            try {
               file = Gdx.files
                  .local(
                     "map/"
                        + CFG.map.getFileActiveMapPath()
                        + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "/"
                        + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                        + "_A"
                  );
            } catch (Exception ex) {
               file = FileManager.loadFile(
                  "map/"
                     + CFG.map.getFileActiveMapPath()
                     + "scenarios/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "/"
                     + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
                     + "_A"
               );
            }
         }

         try {
            Scenario_GameData_Armies scenario_GameData_Armies = (Scenario_GameData_Armies)CFG.deserialize(file.readBytes());
            int i = 0;

            for (int iSize = scenario_GameData_Armies.lArmies.size(); i < iSize; i++) {
               try {
                  if (CFG.core.getProv(scenario_GameData_Armies.lArmies.get(i).getProvinceID()).getWastelandLvl() < 0
                     && (
                        CFG.core.getProv(scenario_GameData_Armies.lArmies.get(i).getProvinceID()).getCivId()
                              == scenario_GameData_Armies.lArmies.get(i).getCivID()
                           || CFG.core.getProv(scenario_GameData_Armies.lArmies.get(i).getProvinceID()).getSeaProv()
                           || CFG.core.getCiv(scenario_GameData_Armies.lArmies.get(i).getCivID()).getAlliance() > 0
                              && CFG.core.getCiv(scenario_GameData_Armies.lArmies.get(i).getCivID()).getAlliance() > 0
                                 == CFG.core.getCiv(CFG.core.getProv(scenario_GameData_Armies.lArmies.get(i).getProvinceID()).getCivId()).getAlliance() > 0
                           || CFG.core.getCiv(CFG.core.getProv(scenario_GameData_Armies.lArmies.get(i).getProvinceID()).getCivId()).getPuppetOfCiv()
                              == scenario_GameData_Armies.lArmies.get(i).getCivID()
                           || CFG.core.getProv(scenario_GameData_Armies.lArmies.get(i).getProvinceID()).getCivId()
                              == CFG.core.getCiv(scenario_GameData_Armies.lArmies.get(i).getCivID()).getPuppetOfCiv()
                           || CFG.core
                                 .getMilitaryAccess(
                                    scenario_GameData_Armies.lArmies.get(i).getCivID(),
                                    CFG.core.getProv(scenario_GameData_Armies.lArmies.get(i).getProvinceID()).getCivId()
                                 )
                              > 0
                     )) {
                     CFG.core
                        .getProv(scenario_GameData_Armies.lArmies.get(i).getProvinceID())
                        .updateArmy4(scenario_GameData_Armies.lArmies.get(i).getCivID(), scenario_GameData_Armies.lArmies.get(i).getArmy());
                  }
               } catch (Exception var7) {
               }
            }

            scenario_GameData_Armies = null;
         } catch (Exception var8) {
         }
      } catch (GdxRuntimeException var9) {
      }
   }

   public final void buildProvincePopulationAndEconomy(boolean loadCoresData, boolean nEditor) {
      Random oR = new Random();
      CFG.core.getCiv(0).setTechLevel(0.1F);

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         Province province = CFG.core.getProv(i);
         if (!province.getSeaProv()) {
            province.getPop().clearData();
            province.setEco(0);
            province.incomeTaxation = 1.0F;
            province.incomeProduction = 1.0F;
            province.administrationCost = 0.0F;
         }

         province.setIsPartOfHolyRomanEmpire(false);
         province.provGD.resetData();
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         CFG.core.getProv(i).buildProvinceCore();
      }

      if (loadCoresData) {
         CFG.core.getGameScenars().loadCoresData();

         for (int i = 0; i < CFG.province_CoresGD.getProvincesSize(); i++) {
            try {
               if (!CFG.core.getProv(CFG.province_CoresGD.lProvinces.get(i).iProvinceID).getSeaProv()
                  && CFG.core.getProv(CFG.province_CoresGD.lProvinces.get(i).iProvinceID).getWastelandLvl() < 0
                  && CFG.core.getProv(CFG.province_CoresGD.lProvinces.get(i).iProvinceID).getCivId() > 0) {
                  for (int j = 0; j < CFG.province_CoresGD.lProvinces.get(i).lCores.size(); j++) {
                     CFG.core
                        .getProv(CFG.province_CoresGD.lProvinces.get(i).iProvinceID)
                        .getCores()
                        .addNewCore(CFG.province_CoresGD.lProvinces.get(i).lCores.get(j).iCivID, 1);
                  }
               }
            } catch (Exception var9) {
            }
         }
      }

      if (CFG.province_CoresGD == null) {
         CFG.province_CoresGD = new Province_Cores_GameData();
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         Province province = CFG.core.getProv(i);
         if (!province.getSeaProv()) {
            float tDevelopment = CFG.core.getCiv(province.getCivId()).getTechLevel();
            tDevelopment = tDevelopment
                  * ((1.0F - CFG.gameAges.getAge_StartingDevelopment(GameCalendar.CURRENT_AGEID)) * (province.isCapital() ? 0.7646841F : 0.5746985F))
               + tDevelopment * CFG.gameAges.getAge_StartingDevelopment(GameCalendar.CURRENT_AGEID) * province.getGrowthRate_Pop();
            if (province.getCivId() > 0) {
               tDevelopment = tDevelopment
                  * CFG.getCreateScenario_TechnologyLevelsByContinents_Continent(province.getCivId() - 1, province.getRegion())
                  / 100.0F;
            }

            tDevelopment *= 0.875F + CFG.oR.nextInt(2000) / 10000.0F + CFG.terrainTypesManager.getBaseDevelopmentModifier(province.getTerrainTypeID());
            province.setDevLvl(tDevelopment);
            if (province.getCivId() == 0) {
               province.getPop()
                  .setPopulationOfCivID(
                     province.getCivId(),
                     (int)(
                           this.getScenario_StartingPopulation()
                              * 0.18275F
                              * (province.getGrowthRate_Pop() * (1.0F + CFG.terrainTypesManager.getPopulationGrowth(province.getTerrainTypeID())))
                        )
                        + oR.nextInt(
                              1
                                 + (int)Math.ceil(
                                    this.getScenario_StartingPopulation()
                                       * (oR.nextInt(25) / 100.0F)
                                       * (province.getGrowthRate_Pop() * (1.0F + CFG.terrainTypesManager.getPopulationGrowth(province.getTerrainTypeID())))
                                 )
                           )
                           / 4
                  );
               province.setEco(
                  (int)(
                        this.getScenario_StartingEconomy()
                           * (0.05275F + province.getNeighSeaProvincesSize() * 0.0015F)
                           * (province.getGrowthRate_Pop() * (1.0F + CFG.terrainTypesManager.getEconomyGrowth(province.getTerrainTypeID())))
                     )
                     + oR.nextInt(
                        1
                           + (int)Math.ceil(
                              this.getScenario_StartingEconomy()
                                 * (oR.nextInt(10) / 100.0F)
                                 * (
                                    province.getGrowthRate_Pop()
                                       * (1.0F + CFG.terrainTypesManager.getEconomyGrowth(province.getTerrainTypeID()))
                                       * province.getDeveLvl()
                                 )
                           )
                     )
               );
               province.setHappi(0.48F + oR.nextInt(2400) / 10000.0F);
            } else {
               if (province.getCores().getCivsSize() < 1) {
                  province.getPop()
                     .setPopulationOfCivID(
                        province.getCivId(),
                        (int)(
                           (
                                 (int)(
                                       this.getScenario_StartingPopulation()
                                          * (0.85F + (province.isCapital() ? 0.05F : 0.0F))
                                          * (province.getGrowthRate_Pop() * (1.0F + CFG.terrainTypesManager.getPopulationGrowth(province.getTerrainTypeID())))
                                    )
                                    + oR.nextInt(
                                       1
                                          + (int)Math.ceil(
                                             this.getScenario_StartingPopulation()
                                                * 0.15F
                                                * (
                                                   province.getGrowthRate_Pop()
                                                      * (1.0F + CFG.terrainTypesManager.getPopulationGrowth(province.getTerrainTypeID()))
                                                )
                                          )
                                    )
                              )
                              * (
                                 CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).CAN_BECOME_CIVILIZED >= 0
                                    ? (CFG.core.getCiv(province.getCivId()).getCapitalProvID() == i ? 0.4F : 0.275F)
                                    : 1.0F
                              )
                              * (
                                 0.725F
                                    + 0.275F
                                       * CFG.getCreateScenario_TechnologyLevelsByContinents_Continent(province.getCivId() - 1, province.getRegion())
                                       / 100.0F
                              )
                        )
                     );
               } else {
                  int tempPop = (int)(
                     (
                           (int)(
                                 this.getScenario_StartingPopulation()
                                    * (0.85F + (province.isCapital() ? 0.0725F : 0.0F))
                                    * (
                                       (province.isCapital() ? Math.max(0.2675F, province.getGrowthRate_Pop()) : province.getGrowthRate_Pop())
                                          * (1.0F + CFG.terrainTypesManager.getPopulationGrowth(province.getTerrainTypeID()))
                                    )
                              )
                              + oR.nextInt(
                                 1
                                    + (int)Math.ceil(
                                       this.getScenario_StartingPopulation()
                                          * 0.15F
                                          * (province.getGrowthRate_Pop() * (1.0F + CFG.terrainTypesManager.getPopulationGrowth(province.getTerrainTypeID())))
                                    )
                              )
                        )
                        * (
                           CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).CAN_BECOME_CIVILIZED >= 0
                              ? (CFG.core.getCiv(province.getCivId()).getCapitalProvID() == i ? 0.4F : 0.275F)
                              : 1.0F
                        )
                        * (
                           0.725F
                              + 0.275F * CFG.getCreateScenario_TechnologyLevelsByContinents_Continent(province.getCivId() - 1, province.getRegion()) / 100.0F
                        )
                  );
                  province.getPop().clearData();

                  for (int j = 0; j < province.getCores().getCivsSize(); j++) {
                     province.getPop()
                        .setPopulationOfCivID(
                           province.getCores().getCivID(j), (int)(tempPop * CFG.province_CoresGD.getPercOfPop(i, province.getCores().getCivID(j)))
                        );
                  }

                  for (int j = 0; j < province.getCores().getCivsSize() && j < 1; j++) {
                     if (CFG.province_CoresGD.getPercOfPop(i, province.getCores().getCivID(j)) < 0.18F) {
                        province.getCores().removeCore(province.getCores().getCivID(j));
                     }
                  }
               }

               province.setEco(
                  (int)(
                     (int)(
                           this.getScenario_StartingEconomy()
                              * (province.getDeveLvl() * 1.064498F + province.getNeighSeaProvincesSize() * 0.035F)
                              * (province.getGrowthRate_Pop() * (1.0F + CFG.terrainTypesManager.getEconomyGrowth(province.getTerrainTypeID())))
                        )
                        + oR.nextInt(
                              1
                                 + Math.max(
                                    (int)Math.ceil(
                                       this.getScenario_StartingEconomy()
                                          * (1.0F - province.getDeveLvl())
                                          * (
                                             province.getGrowthRate_Pop()
                                                * (1.0F + CFG.terrainTypesManager.getEconomyGrowth(province.getTerrainTypeID()))
                                                * province.getDeveLvl()
                                          )
                                    ),
                                    0
                                 )
                           )
                           * (
                              CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).CAN_BECOME_CIVILIZED >= 0
                                 ? (CFG.core.getCiv(province.getCivId()).getCapitalProvID() == i ? 0.95F : 0.725F)
                                 : 1.0F
                           )
                  )
               );
               province.setHappi((CFG.core.getCiv(province.getCivId()).getHappiness() + oR.nextInt(12) - 6) / 100.0F);
            }

            for (int j = 0; j < province.getNeighProvincesSize(); j++) {
               if (CFG.core.getProv(province.getNeighProvinces(j)).getCivId() > 0
                  && CFG.core.getProv(province.getNeighProvinces(j)).getCivId() != province.getCivId()) {
                  province.getPop()
                     .setPopulationOfCivID(
                        CFG.core.getProv(province.getNeighProvinces(j)).getCivId(),
                        province.getPop().getPopulationOfCivID(CFG.core.getProv(province.getNeighProvinces(j)).getCivId())
                           + (int)(province.getPop().getPops() * (0.00874F + CFG.oR.nextInt(345) / 10000.0F))
                     );
               }
            }
         }
      }

      if (!nEditor) {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0
               && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(i).getIdeology()).CAN_BECOME_CIVILIZED >= 0
               && CFG.core.getCiv(i).getCapitalProvID() >= 0) {
               for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).getNeighProvincesSize(); j++) {
                  if (CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).getNeighProvinces(j)).getWastelandLvl() < 0
                     && (
                        CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).getNeighProvinces(j)).getCivId() == 0
                           || CFG.ideologiesMgr
                                 .getIdeologyID(
                                    CFG.core
                                       .getCiv(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).getNeighProvinces(j)).getCivId())
                                       .getIdeology()
                                 )
                                 .CAN_BECOME_CIVILIZED
                              >= 0
                     )) {
                     CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).getNeighProvinces(j)).getCores().addNewCore(i, 1);
                  }
               }

               int tRan = CFG.oR.nextInt(GameValues.gvMigrate.CAN_MIGRATE_EVERY_X_TURNS);

               for (int a = 0; a < tRan; a++) {
                  CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).getCores().increaseOwnership(i, CFG.core.getCiv(i).getCapitalProvID());
               }
            }
         }
      }

      CFG.province_CoresGD = null;
      Core.addSimpleTask(new Core.SimpleTask("updateCitiesAll") {
         @Override
         public void update() {
            CitiesManager.updateCitiesAll();
         }
      });
   }

   public final void disableFillTheMap() {
      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).isCapital()) {
            CFG.core.getProv(i).setCivId_LoadScenario(0);
            CFG.core.getProv(i).setCivRegionID(-1);
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).clearProvinces_FillTheMap(CFG.core.getCiv(i).getNumOfProvs() > 0);
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         for (int j = 0; j < CFG.core.getProv(i).getProvinceBordersLandByLandSize(); j++) {
            CFG.core.getProv(i).getProvBordersLandByLand().get(j).setIsCivilizationBorder(false, i);
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getProv(CFG.core.getCiv(i).getCapitalProvID()).updateProvinceBorder();
      }

      CFG.core.buildCivilizationsRegions();
      CFG.map.getMpB().disposeMinimapOfCivilizations();
   }

   public final void enableFillTheMap() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).clearProvinces_FillTheMap(false);
      }

      FileHandle file = FileManager.loadFile(
         "map/"
            + CFG.map.getFileActiveMapPath()
            + "scenarios/"
            + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
            + "/"
            + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
      );
      FileHandle fileProvince = FileManager.loadFile(
         "map/"
            + CFG.map.getFileActiveMapPath()
            + "scenarios/"
            + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
            + "/"
            + this.lScenarios_TagsList.get(CFG.core.getScenarioID())
            + "_PD"
      );

      try {
         Scenario_GameData tempScenarioGameData = (Scenario_GameData)CFG.deserialize(file.readBytes());

         for (int i = 0; i < tempScenarioGameData.getCivSize(); i++) {
            CFG.core.getCiv(i + 1).setCapitalProvID(tempScenarioGameData.getCivCapital(i));
         }

         Scenario_GameData_Province2 scenario_GameData_Province = (Scenario_GameData_Province2)CFG.deserialize(fileProvince.readBytes());
         if (scenario_GameData_Province.getProvinceOwners() != null) {
            int i = 0;

            for (int iSize = scenario_GameData_Province.getProvinceOwners().size(); i < iSize; i++) {
               CFG.core.getProv(i).setCivId_LoadScenario(scenario_GameData_Province.getProvinceOwners().get(i));
               CFG.core.getCiv(scenario_GameData_Province.getProvinceOwners().get(i)).addProv_Just(i);
            }
         }

         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            for (int j = 0; j < CFG.core.getProv(i).getProvinceBordersLandByLandSize(); j++) {
               CFG.core
                  .getProv(i)
                  .getProvBordersLandByLand()
                  .get(j)
                  .setIsCivilizationBorder(
                     CFG.core.getProv(i).getCivId() != CFG.core.getProv(CFG.core.getProv(i).getProvBordersLandByLand().get(j).getWithProvinceID()).getCivId(),
                     i
                  );
            }
         }

         CFG.core.buildCivilizationsRegions();
      } catch (Exception var7) {
      }

      CFG.map.getMpB().disposeMinimapOfCivilizations();
   }

   public final void editScenario(int iID) {
      GameCalendar.TURNID = 1;
      CFG.core.setScenarioID(iID);
      CFG.core.loadScenario(true);
      CFG.core.getGameScenars().loadCoresDataEditor();
      CFG.CREATE_SCENARIO_GAME_DATA_TAG = this.lScenarios_TagsList.get(CFG.core.getScenarioID());
      CFG.CREATE_SCENARIO_NAME = this.getScenarioNameID(CFG.core.getScenarioID());
      CFG.CREATE_SCENARIO_AUTHOR = this.getScenarioAuthorID(CFG.core.getScenarioID());
      CFG.CREATE_SCENARIO_AGE = this.getScenarioAgeID(CFG.core.getScenarioID());
      CFG.CREATE_SCENARIO_WIKI = this.getScenarioWiki(CFG.core.getScenarioID());
      GameCalendar.currYear = this.getScenarioYearID(CFG.core.getScenarioID());
      GameCalendar.currMonth = this.getScenarioMonth(CFG.core.getScenarioID());
      GameCalendar.currDay = this.getScenarioDay(CFG.core.getScenarioID());
   }

   public final int getScenarioNumOfCivs(int i) {
      try {
         return this.lScenarios_CivNum.get(i);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return 0;
      }
   }

   public final void setNumOfCivs(int i, int nNumCivs) {
      try {
         this.lScenarios_CivNum.set(i, nNumCivs);
      } catch (IndexOutOfBoundsException var4) {
      }
   }

   public final String getScenarioNameID(int i) {
      return this.lScenarios_Names.get(i);
   }

   public final void setScenarioName(int i, String nName) {
      try {
         this.lScenarios_Names.set(i, nName);
      } catch (IndexOutOfBoundsException var4) {
      }
   }

   public final String getScenarioWiki(int i) {
      return this.lScenarios_Wikis.get(i);
   }

   public final String getScenarioAuthorID(int i) {
      return this.lScenarios_Authors.get(i);
   }

   public final void setScenarioAuthor(int i, String nAuthor) {
      try {
         this.lScenarios_Authors.set(i, nAuthor);
      } catch (IndexOutOfBoundsException var4) {
      }
   }

   public final String getScenarioTagID(int i) {
      return this.lScenarios_TagsList.get(i);
   }

   public final int getScenarioAgeID(int i) {
      return this.lScenarios_Age.get(i);
   }

   public final void setScenarioAge(int i, int nAge) {
      try {
         this.lScenarios_Age.set(i, nAge);
      } catch (IndexOutOfBoundsException var4) {
      }
   }

   public final int getScenarioYearID(int i) {
      return this.lScenarios_Year.get(i);
   }

   public final int getScenarioMonth(int i) {
      return this.lScenarios_Month.get(i);
   }

   public final int getScenarioDay(int i) {
      return this.lScenarios_Day.get(i);
   }

   public final void setScenarioDay(int i, int nDay) {
      try {
         this.lScenarios_Day.set(i, nDay);
      } catch (IndexOutOfBoundsException var4) {
      }
   }

   public final void setScenarioMonth(int i, int nMonth) {
      try {
         this.lScenarios_Month.set(i, nMonth);
      } catch (IndexOutOfBoundsException var4) {
      }
   }

   public final void setScenarioYear(int i, int nYear) {
      try {
         this.lScenarios_Year.set(i, nYear);
      } catch (IndexOutOfBoundsException var4) {
      }
   }

   public final int getScenario_StartingArmyInCapitals() {
      return this.iScenario_StartingArmyInCapitals;
   }

   public final void setScenarioStartingArmyInCapitals(int iScenario_StartingArmyInCapitals) {
      this.iScenario_StartingArmyInCapitals = iScenario_StartingArmyInCapitals;
   }

   public final float getScenario_PopulationGrowthRate_Modifier() {
      return this.iScenario_PopulationGrowthRate_Modifier;
   }

   public final void setScenario_PopulationGrowthRate_Modifier(float iScenario_PopulationGrowthRate_Modifier) {
      this.iScenario_PopulationGrowthRate_Modifier = iScenario_PopulationGrowthRate_Modifier;
   }

   public final float getScenario_EconomyGrowthRate_Modifier() {
      return this.iScenario_EconomyGrowthRate_Modifier;
   }

   public final void setScenario_EconomyGrowthRate_Modifier(float iScenario_EconomyGrowthRate_Modifier) {
      this.iScenario_EconomyGrowthRate_Modifier = iScenario_EconomyGrowthRate_Modifier;
   }

   public final float getScenario_DiseasesDeathRate_Modifier() {
      return this.iScenario_DiseasesDeathRate_Modifier;
   }

   public final void setScenario_DiseasesDeathRate_Modifier(float iScenario_DiseasesDeathRate_Modifier) {
      this.iScenario_DiseasesDeathRate_Modifier = iScenario_DiseasesDeathRate_Modifier;
   }

   public final int getScenario_NeutralArmy() {
      return this.iScenario_NeutralArmy;
   }

   public final void setScenario_NeutralArmy(int iScenario_NeutralArmy) {
      this.iScenario_NeutralArmy = iScenario_NeutralArmy;
   }

   public final int getScenario_StartingPopulation() {
      return this.iScenario_StartingPopulation;
   }

   public final void setScenarioStartingPopulation(int iScenario_StartingPopulation) {
      this.iScenario_StartingPopulation = iScenario_StartingPopulation;
   }

   public final int getScenario_StartingEconomy() {
      return this.iScenario_StartingEconomy;
   }

   public final void setScenarioStartingEconomy(int iScenario_StartingEconomy) {
      this.iScenario_StartingEconomy = iScenario_StartingEconomy;
   }

   public final int getScenario_StartingMoney() {
      return this.iScenario_StartingMoney;
   }

   public final void setScenarioStartingMoney(int iScenario_StartingMoney) {
      this.iScenario_StartingMoney = iScenario_StartingMoney;
   }

   public final String getScenario_ActivePallet_TAG() {
      return this.sScenario_ActivePallet_TAG;
   }

   public void setScenarioActivePallet_TAG(String sScenario_ActivePallet_TAG) {
      this.sScenario_ActivePallet_TAG = sScenario_ActivePallet_TAG;
   }

   public final boolean getScenarioIsInternal(int i) {
      return this.isInternal.get(i);
   }

   public class RandomGame_AoCMode {
      public String sTag;
      public int iCapitalID = -1;

      public RandomGame_AoCMode(String sTag) {
         this.sTag = sTag;
         this.iCapitalID = -1;
      }

      public RandomGame_AoCMode(String sTag, int iCapitalID) {
         this.sTag = sTag;
         this.iCapitalID = iCapitalID;
      }
   }
}
