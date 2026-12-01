package age.of.civilizations2.jakowski.lukasz.MapA.Challenge;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.util.List;

public class ChallengesManager {
   public static int START_CHALLENGE_ID = 0;
   public static int STARTED_CHALLENGE_ID = -1;
   public static List<Challenge> challengeList = new ArrayList<>();
   public static List<String> challengesCompleted = new ArrayList<>();

   public static void loadChallenges() {
      if (!Gdx.files.internal("game/ChallengesD.txt").exists()) {
         try {
            clearChallenges();
            if (Gdx.files.internal("map/" + CFG.map.getFileActiveMapPath() + "Challenges.json").exists()) {
               FileHandle file = Gdx.files.internal("map/" + CFG.map.getFileActiveMapPath() + "Challenges.json");
               String fileContent = file.readString();
               Json json = new Json();
               json.setElementType(ChallengesManager.ConfigChallengesData.class, "Challenge", ChallengesManager.Data_Challenges.class);
               new ChallengesManager.ConfigChallengesData();
               ChallengesManager.ConfigChallengesData jsonx = json.fromJson(ChallengesManager.ConfigChallengesData.class, fileContent);

               for (Object e : jsonx.Challenge) {
                  ChallengesManager.Data_Challenges tempData = (ChallengesManager.Data_Challenges)e;
                  Challenge nChallenge = new Challenge();
                  nChallenge.ID = tempData.ID;
                  nChallenge.PLAY_AS = tempData.PLAY_AS;
                  nChallenge.FORM_TAG = tempData.FORM_TAG;
                  nChallenge.DESC = tempData.DESC;
                  nChallenge.SCENARIO_TAG = tempData.SCENARIO_TAG;
                  nChallenge.PROVINCES = tempData.PROVINCES;
                  nChallenge.PROVINCES_FORM = tempData.PROVINCES_FORM;
                  nChallenge.ADD_CIV_PROVINCES = tempData.ADD_CIV_PROVINCES;
                  if (CFG.core.getGameScenars().getScenarioIDbyTag(nChallenge.SCENARIO_TAG) >= 0) {
                     challengeList.add(nChallenge);
                  } else {
                     CFG.LOG(
                        CFG.lang.get("Challenge")
                           + ": ID: "
                           + nChallenge.ID
                           + ", PLAY_AS: "
                           + nChallenge.PLAY_AS
                           + ", FORM_TAG: "
                           + nChallenge.FORM_TAG
                           + " ### NOT ADDED!"
                     );
                  }
               }
            }
         } catch (Exception exr) {
            CFG.exceptionStack(exr);
         }

         try {
            try {
               for (int i = 0; i < sUM.sUFS; i++) {
                  if (FileManager.IS_MAC) {
                     if (Gdx.files.external(sUM.sUF.get(i) + "map/" + CFG.map.getFileActiveMapPath() + "Challenges.json").exists()) {
                        FileHandle fileList = null;
                        fileList = Gdx.files.external(sUM.sUF.get(i) + "map/" + CFG.map.getFileActiveMapPath() + "Challenges.json");
                        String fileContent = fileList.readString();
                        Json json = new Json();
                        json.setElementType(ChallengesManager.ConfigChallengesData.class, "Challenge", ChallengesManager.Data_Challenges.class);
                        new ChallengesManager.ConfigChallengesData();
                        ChallengesManager.ConfigChallengesData var30 = json.fromJson(ChallengesManager.ConfigChallengesData.class, fileContent);

                        for (Object e : var30.Challenge) {
                           ChallengesManager.Data_Challenges tempData = (ChallengesManager.Data_Challenges)e;
                           Challenge nChallenge = new Challenge();
                           nChallenge.ID = tempData.ID;
                           nChallenge.PLAY_AS = tempData.PLAY_AS;
                           nChallenge.FORM_TAG = tempData.FORM_TAG;
                           nChallenge.DESC = tempData.DESC;
                           nChallenge.SCENARIO_TAG = tempData.SCENARIO_TAG;
                           nChallenge.PROVINCES = tempData.PROVINCES;
                           nChallenge.PROVINCES_FORM = tempData.PROVINCES_FORM;
                           nChallenge.ADD_CIV_PROVINCES = tempData.ADD_CIV_PROVINCES;
                           if (CFG.core.getGameScenars().getScenarioIDbyTag(nChallenge.SCENARIO_TAG) >= 0) {
                              boolean addC = true;

                              for (int z = challengeList.size() - 1; z >= 0; z--) {
                                 if (challengeList.get(z).FORM_TAG.equals(nChallenge.FORM_TAG)) {
                                    addC = false;
                                 }
                              }

                              if (addC) {
                                 challengeList.add(nChallenge);
                              }
                           } else {
                              CFG.LOG(
                                 CFG.lang.get("Challenge")
                                    + ": ID: "
                                    + nChallenge.ID
                                    + ", PLAY_AS: "
                                    + nChallenge.PLAY_AS
                                    + ", FORM_TAG: "
                                    + nChallenge.FORM_TAG
                                    + " ### NOT ADDED!"
                              );
                           }
                        }
                     }
                  } else if (Gdx.files.internal(sUM.sUF.get(i) + "map/" + CFG.map.getFileActiveMapPath() + "Challenges.json").exists()) {
                     FileHandle fileList = null;
                     fileList = Gdx.files.internal(sUM.sUF.get(i) + "map/" + CFG.map.getFileActiveMapPath() + "Challenges.json");
                     String fileContent = fileList.readString();
                     Json json = new Json();
                     json.setElementType(ChallengesManager.ConfigChallengesData.class, "Challenge", ChallengesManager.Data_Challenges.class);
                     new ChallengesManager.ConfigChallengesData();
                     ChallengesManager.ConfigChallengesData var29 = json.fromJson(ChallengesManager.ConfigChallengesData.class, fileContent);

                     for (Object e : var29.Challenge) {
                        ChallengesManager.Data_Challenges tempData = (ChallengesManager.Data_Challenges)e;
                        Challenge nChallenge = new Challenge();
                        nChallenge.ID = tempData.ID;
                        nChallenge.PLAY_AS = tempData.PLAY_AS;
                        nChallenge.FORM_TAG = tempData.FORM_TAG;
                        nChallenge.DESC = tempData.DESC;
                        nChallenge.SCENARIO_TAG = tempData.SCENARIO_TAG;
                        nChallenge.PROVINCES = tempData.PROVINCES;
                        nChallenge.PROVINCES_FORM = tempData.PROVINCES_FORM;
                        nChallenge.ADD_CIV_PROVINCES = tempData.ADD_CIV_PROVINCES;
                        if (CFG.core.getGameScenars().getScenarioIDbyTag(nChallenge.SCENARIO_TAG) >= 0) {
                           boolean addC = true;

                           for (int z = challengeList.size() - 1; z >= 0; z--) {
                              if (challengeList.get(z).FORM_TAG.equals(nChallenge.FORM_TAG)) {
                                 addC = false;
                              }
                           }

                           if (addC) {
                              challengeList.add(nChallenge);
                           }
                        } else {
                           CFG.LOG(
                              CFG.lang.get("Challenge")
                                 + ": ID: "
                                 + nChallenge.ID
                                 + ", PLAY_AS: "
                                 + nChallenge.PLAY_AS
                                 + ", FORM_TAG: "
                                 + nChallenge.FORM_TAG
                                 + " ### NOT ADDED!"
                           );
                        }
                     }
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            try {
               for (int i = 0; i < sUM.sUII.size(); i++) {
                  if (Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + "map/" + CFG.map.getFileActiveMapPath() + "Challenges.json").exists()) {
                     FileHandle fileList = null;
                     fileList = Gdx.files.absolute(sUM.sUII.get(i).getFolder() + "/" + "map/" + CFG.map.getFileActiveMapPath() + "Challenges.json");
                     String fileContent = fileList.readString();
                     Json json = new Json();
                     json.setElementType(ChallengesManager.ConfigChallengesData.class, "Challenge", ChallengesManager.Data_Challenges.class);
                     new ChallengesManager.ConfigChallengesData();
                     ChallengesManager.ConfigChallengesData var31 = json.fromJson(ChallengesManager.ConfigChallengesData.class, fileContent);

                     for (Object e : var31.Challenge) {
                        ChallengesManager.Data_Challenges tempData = (ChallengesManager.Data_Challenges)e;
                        Challenge nChallenge = new Challenge();
                        nChallenge.ID = tempData.ID;
                        nChallenge.PLAY_AS = tempData.PLAY_AS;
                        nChallenge.FORM_TAG = tempData.FORM_TAG;
                        nChallenge.DESC = tempData.DESC;
                        nChallenge.SCENARIO_TAG = tempData.SCENARIO_TAG;
                        nChallenge.PROVINCES = tempData.PROVINCES;
                        nChallenge.PROVINCES_FORM = tempData.PROVINCES_FORM;
                        nChallenge.ADD_CIV_PROVINCES = tempData.ADD_CIV_PROVINCES;
                        if (CFG.core.getGameScenars().getScenarioIDbyTag(nChallenge.SCENARIO_TAG) >= 0) {
                           boolean addC = true;

                           for (int z = challengeList.size() - 1; z >= 0; z--) {
                              if (challengeList.get(z).FORM_TAG.equals(nChallenge.FORM_TAG)) {
                                 addC = false;
                              }
                           }

                           if (addC) {
                              challengeList.add(nChallenge);
                           }
                        } else {
                           CFG.LOG(
                              CFG.lang.get("Challenge")
                                 + ": ID: "
                                 + nChallenge.ID
                                 + ", PLAY_AS: "
                                 + nChallenge.PLAY_AS
                                 + ", FORM_TAG: "
                                 + nChallenge.FORM_TAG
                                 + " ### NOT ADDED!"
                           );
                        }
                     }
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         } catch (Exception var13) {
         }

         readChallengesCompleted();
      }
   }

   public static void readChallengesCompleted() {
      try {
         challengesCompleted.clear();
         FileHandle fileCC = null;
         if (CFG.readLocalFiles()) {
            fileCC = Gdx.files.local("saves/games/" + CFG.map.getFileActiveMapPath() + "ChallengesCompleted.txt");
         } else {
            fileCC = FileManager.loadFile("saves/games/" + CFG.map.getFileActiveMapPath() + "ChallengesCompleted.txt");
         }

         if (fileCC.exists()) {
            String tempT = fileCC.readString();
            String[] tagsSPLITED = tempT.split(";");

            for (int i = tagsSPLITED.length - 1; i >= 0; i--) {
               challengesCompleted.add(tagsSPLITED[i]);
            }

            for (int i = challengesCompleted.size() - 1; i >= 0; i--) {
               for (int j = challengeList.size() - 1; j >= 0; j--) {
                  if (challengesCompleted.get(i).equals(challengeList.get(j).FORM_TAG)) {
                     challengeList.get(j).COMPLETED = true;
                     break;
                  }
               }
            }
         }
      } catch (Exception var5) {
      }
   }

   public static void addChallengeCompleted(String tag) {
      try {
         boolean added = false;
         FileHandle fileCC = null;
         if (CFG.readLocalFiles()) {
            fileCC = Gdx.files.local("saves/games/" + CFG.map.getFileActiveMapPath() + "ChallengesCompleted.txt");
         } else {
            fileCC = FileManager.loadFile("saves/games/" + CFG.map.getFileActiveMapPath() + "ChallengesCompleted.txt");
         }

         if (fileCC.exists()) {
            String tempT = fileCC.readString();
            String[] tagsSPLITED = tempT.split(";");

            for (int i = tagsSPLITED.length - 1; i >= 0; i--) {
               if (tagsSPLITED[i].equals(tag)) {
                  added = true;
               }
            }
         }

         if (!added) {
            FileHandle fileSave = FileManager.getSaveType("saves/games/" + CFG.map.getFileActiveMapPath() + "ChallengesCompleted.txt");
            fileSave.writeString(tag + ";", true);
         }

         readChallengesCompleted();
      } catch (Exception var6) {
      }
   }

   public static void clearChallenges() {
      challengeList.clear();
      challengesCompleted.clear();
   }

   public static int getChallengeCivID() {
      int challengeCivID = 0;

      for (int a = 1; a < CFG.core.getCivsSize(); a++) {
         if (CFG.core.getCiv(a).getCivTag().equals(challengeList.get(START_CHALLENGE_ID).PLAY_AS)) {
            challengeCivID = a;
            break;
         }
      }

      if (challengeCivID == 0) {
         String tReal = CFG.ideologiesMgr.getRealTag(challengeList.get(START_CHALLENGE_ID).PLAY_AS);

         for (int a = 1; a < CFG.core.getCivsSize(); a++) {
            if (CFG.core.getCiv(a).getCivTag().equals(tReal)) {
               challengeCivID = a;
               break;
            }
         }
      }

      return challengeCivID;
   }

   public static void addCivilization() {
      if (challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES != null && challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES.length != 0) {
         try {
            List<Integer> rebuildRegionsCivs = new ArrayList<>();
            String civTag = challengeList.get(START_CHALLENGE_ID).PLAY_AS;
            int provinceID = challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[0];
            if (CFG.core.getProv(provinceID).getCivId() > 0) {
               rebuildRegionsCivs.add(CFG.core.getProv(provinceID).getCivId());
            }

            if (CFG.core.createScenarioAddCivilization(civTag, provinceID, false, true, false)) {
               int civID = -1;

               for (int a = CFG.core.getCivsSize() - 1; a >= 0; a--) {
                  if (CFG.core.getCiv(a).getCivTag().equals(civTag)) {
                     civID = a;
                     break;
                  }
               }

               if (civID >= 0) {
                  float averageTech = 0.0F;

                  for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                     averageTech += CFG.core.getCiv(i).getTechLevel();
                  }

                  averageTech /= CFG.core.getCivsSize() - 1;
                  CFG.core.getCiv(civID).setTechLevel(Math.max(0.1F, averageTech));
                  CFG.core.getCiv(civID).setGold(CFG.core.getGameScenars().getScenario_StartingMoney());
                  CFG.core.getProv(provinceID).removeArmies();

                  for (int a = CFG.core.getProv(provinceID).getPop().getNatsSize() - 1; a >= 0; a--) {
                     CFG.core
                        .getProv(provinceID)
                        .getPop()
                        .setPopulationOfCivID(
                           civID, CFG.core.getProv(provinceID).getPop().getPopulationOfCivID(civID) + CFG.core.getProv(provinceID).getPop().getPopulationID(a)
                        );
                     if (CFG.core.getProv(provinceID).getPop().getCivID(a) != civID) {
                        CFG.core.getProv(provinceID).getPop().setPopulationOfCivID(CFG.core.getProv(provinceID).getPop().getCivID(a), 0);
                     }
                  }

                  try {
                     for (int i = challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES.length - 1; i >= 0; i--) {
                        CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).setTrueOwnerOfProv(civID);
                        CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).setCivId(civID, false, false);
                        CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).getCores().addNewCore(civID, GameCalendar.TURNID);
                        CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).removeArmies();

                        for (int a = CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).getPop().getNatsSize() - 1; a >= 0; a--) {
                           CFG.core
                              .getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i])
                              .getPop()
                              .setPopulationOfCivID(
                                 civID,
                                 CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).getPop().getPopulationOfCivID(civID)
                                    + CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).getPop().getPopulationID(a)
                              );
                           if (CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).getPop().getCivID(a) != civID) {
                              CFG.core
                                 .getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i])
                                 .getPop()
                                 .setPopulationOfCivID(CFG.core.getProv(challengeList.get(START_CHALLENGE_ID).ADD_CIV_PROVINCES[i]).getPop().getCivID(a), 0);
                           }
                        }
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }

                  try {
                     Core.addSimpleTask(new Core.SimpleTask("rebuildRegionsCivs" + civID, civID) {
                        @Override
                        public void update() {
                           CFG.core.buildCivilizationRegions(this.id);
                        }
                     });

                     for (int a = 0; a < rebuildRegionsCivs.size(); a++) {
                        Core.addSimpleTask(new Core.SimpleTask("rebuildRegionsCivs" + a, rebuildRegionsCivs.get(a)) {
                           @Override
                           public void update() {
                              CFG.core.buildCivilizationRegions(this.id);
                           }
                        });
                     }
                  } catch (Exception var7) {
                  }

                  CFG.toastM.addM(CFG.lang.get("Added") + ": " + CFG.core.getCiv(CFG.core.getProv(provinceID).getCivId()).getCivName());
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public static class ConfigChallengesData {
      public String Age_of_Civilizations;
      public ArrayList Challenge;
   }

   public static class Data_Challenges {
      public String ID;
      public String PLAY_AS;
      public String FORM_TAG;
      public String DESC;
      public String SCENARIO_TAG;
      public int PROVINCES;
      public int PROVINCES_FORM;
      public int[] ADD_CIV_PROVINCES;
   }
}
