package age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle;

import age.of.civilizations2.jakowski.lukasz.Alliance;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilization;
import age.of.civilizations2.jakowski.lukasz.Civilization_Diplomacy_GameData;
import age.of.civilizations2.jakowski.lukasz.Civilization_SentMessages;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.GameManager;
import age.of.civilizations2.jakowski.lukasz.NationalBank;
import age.of.civilizations2.jakowski.lukasz.Province;
import age.of.civilizations2.jakowski.lukasz.SkillsManager;
import age.of.civilizations2.jakowski.lukasz.TradeRequest_GameData;
import age.of.civilizations2.jakowski.lukasz.Ultimatum_GameData;
import age.of.civilizations2.jakowski.lukasz.AI.AI_ArmyUpkeep;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Assimilate_Data;
import age.of.civilizations2.jakowski.lukasz.AI.AI_CivsInRange;
import age.of.civilizations2.jakowski.lukasz.AI.AI_ImproveRelations;
import age.of.civilizations2.jakowski.lukasz.AI.AI_NeighProvinces;
import age.of.civilizations2.jakowski.lukasz.AI.AI_RegoupArmyData;
import age.of.civilizations2.jakowski.lukasz.AI.AI_ReleaseVassal;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Rival;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Armoury;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Fort;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Invest;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Invest2;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Invest_Development;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Invest_Development2;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Library;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Market;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Port;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Supplies;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Tower;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Build.AI_Build_Option_Workshop;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Administration;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Assimilate;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Eco;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Military;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Movement;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Production;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Recruitable;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Research;
import age.of.civilizations2.jakowski.lukasz.AI.AI_Skills.AI_Skills_Taxation;
import age.of.civilizations2.jakowski.lukasz.AI.FrontLine.AI_Frontline;
import age.of.civilizations2.jakowski.lukasz.AI.Province.AI_ProvinceInfo;
import age.of.civilizations2.jakowski.lukasz.AI.Province.AI_ProvinceInfo_War;
import age.of.civilizations2.jakowski.lukasz.AI.Province.AI_ProvinceValue;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_ColonizeProvince;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_ColonizeProvince_Just;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_NavalInvasion;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_RegroupAfterRecruitment;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_RegroupAfterRecruitment_War;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_RegroupAfterRecruitment_War_Double;
import age.of.civilizations2.jakowski.lukasz.Civilizations.CivArmy_Mission.CivArmyMission_Type;
import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.PeaceTreaty_Data;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Loans;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Plunder;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Festivals.Festival;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Managers.RivalsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Distance;
import age.of.civilizations2.jakowski.lukasz.MapA.Plagues.Nuke.NukeManager;
import age.of.civilizations2.jakowski.lukasz.Menus.PeaceTreaty.Menu_PeaceTreaty;
import age.of.civilizations2.jakowski.lukasz.Messages.Message;
import age.of.civilizations2.jakowski.lukasz.Messages.MessageBox_GameData;
import age.of.civilizations2.jakowski.lukasz.Messages.MessageType;
import age.of.civilizations2.jakowski.lukasz.Messages.Relations.Message_Rivals;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy_AtPeace;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy_AtWar;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy_ToTheFront_Double;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Map.Entry;

public class AIPlaystyle {
   public String TAG;
   public float PERSONALITY_MIN_MILITARY_SPENDINGS_DEFAULT = 0.1F;
   public int PERSONALITY_MIN_MILITARY_SPENDINGS_RANDOM = 13;
   public float PERSONALITY_MIN_DIFFERENCE_IN_DEVELOPMENT_TO_TECHNOLOGY_DEFAULT = 0.6F;
   public int PERSONALITY_MIN_DIFFERENCE_IN_DEVELOPMENT_TO_TECHNOLOGY_RANDOM = 35;
   public int PERSONALITY_MIN_HAPPINESS_DEFAULT = 69;
   public int PERSONALITY_MIN_HAPPINESS_RANDOM = 24;
   public float PERSONALITY_FORGIVENESS_DEFAULT = 1.0F;
   public int PERSONALITY_FORGIVENESS_RANDOM = 50;
   public int USE_OF_BUDGET_FOR_SPENDINGS = 35;
   public int USE_OF_BUDGET_FOR_SPENDINGS_RANDOM = 65;
   public int PERSONALITY_GOODS_RANDOM = 100;
   public int PERSONALITY_INVESTMENTS_RANDOM = 100;
   public int PERSONALITY_RESEARCH_RANDOM = 100;
   public int PERSONALITY_PLUNDER_MIN = 0;
   public int PERSONALITY_PLUNDER_RANDOM = 45;
   public int PERSONALITY_PLUNDER_LOCK = 78;
   public float PERSONALITY_MIN_AGGRESSION_DEFAULT = 0.2475F;
   public int PERSONALITY_MIN_AGGRESSION_RANDOM_100 = 4825;
   public boolean armyOverBudget = false;
   public int MIN_TURNS_TO_ABANDON_USELESS_PROVINCE = 25;

   public AIPlaystyle() {
      this.TAG = "DEFAULT";
   }

   public float getMinMilitarySpending(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.civPers.MIN_MILITARY_SPENDINGS;
   }

   public void turnOrders(int nCivID) {
      Civilization civ = CFG.core.getCiv(nCivID);
      this.armyOverBudget = false;
      this.relocateLostCapital(nCivID);
      this.changeTypeOfIdeology(nCivID);
      if (civ.civGD.civPlans.iWarPrepsSize > 0) {
         civ.civGD.civPlans.checkWarPreparations(nCivID);
      }

      try {
         if (civ.isAtWarC()) {
            this.takeLoanAtWar(nCivID);
            this.nukeDropBomb(nCivID);
            this.defendFromSeaInvasion(nCivID);
            this.moveAtWar(nCivID);
            this.armyOverBudget = true;
         }

         if (civ.civGD.civPlans.isPreparingForTheWar()) {
            this.prepareForWar2(nCivID);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      CFG.oAI.expandNeutral.expandToNeutralProvinces(nCivID);
      if (this.getMinMilitarySpending(nCivID) + 0.025F < civ.iMilitaryUpkeep_PERC) {
         this.armyOverBudget_Disband(nCivID);
         this.armyOverBudget = true;
      }

      if (civ.getHappiness() < GameValues.gvAiProvince.HAPPINESS_CRISIS_BASE + CFG.oR.nextInt(GameValues.gvAiProvince.HAPPINESS_CRISIS_RANDOM)) {
         this.happinessCrisis(nCivID);
      } else if (!civ.isAtWarC()) {
         if (!civ.provincesWithLowHappiness.isEmpty()
            && civ.getTaxationLvl() <= CFG.ideologiesMgr.getAcceptableTaxation(civ.getIdeology(), nCivID)
            && civ.getSpendingGoodsB() >= CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).getMin_Goods(nCivID)) {
            this.hostFestivals(nCivID, civ.getNumOfProvs());
         }
      } else if (!civ.provincesWithLowHappiness.isEmpty()
         && civ.getTaxationLvl() <= CFG.ideologiesMgr.getAcceptableTaxation(civ.getIdeology(), nCivID)
         && civ.getSpendingGoodsB() >= CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).getMin_Goods(nCivID)) {
         this.hostFestivals(nCivID, 1 + CFG.oR.nextInt(3));
      }

      if (!civ.provincesWithLowStability.isEmpty()) {
         this.assimilateProvinces(nCivID);
      }

      if ((!this.armyOverBudget || civ.getBordersWithEnemy() == 0)
         && civ.getGold() > 0L
         && this.getMinMilitarySpending(nCivID) > civ.iMilitaryUpkeep_PERC + 0.0275F) {
         this.recruitMilitary_MinSpending(nCivID);
      }

      if (!this.armyOverBudget) {
         this.colonizeProvinces(nCivID);
      }

      if (!civ.isAtWarC() && !civ.civGD.civPlans.isPreparingForTheWar()) {
         this.regroupArmy_AtPeace(nCivID);
      }

      this.regroupArmyAfterRecruitment(nCivID);
      if (civ.civGD.civPlans.isPreparingForTheWar()) {
         this.prepareForWar_MoveReadyArmies(nCivID);

         for (int i = civ.civGD.civPlans.iWarPrepsSize - 1; i >= 0; i--) {
            if (civ.civGD.civPlans.warPreps.get(i).iNumOfTurnsLeft-- <= 0) {
               int tOnCivID = civ.civGD.civPlans.warPreps.get(i).onCivID;
               CFG.core.declareWar(nCivID, civ.civGD.civPlans.warPreps.get(i).onCivID, false);

               for (int k = civ.civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
                  if (civ.civGD.civPlans.armiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.PREAPARE_FOR_WAR
                     && civ.civGD.civPlans.armiesMissions.get(k).MISSION_ID == tOnCivID) {
                     civ.civGD.civPlans.armiesMissions.remove(k);
                  }
               }

               try {
                  civ.civGD.civPlans.warPreps.remove(i);
                  civ.civGD.civPlans.iWarPrepsSize = civ.civGD.civPlans.warPreps.size();
               } catch (Exception var11) {
               }
            }
         }
      } else if (!civ.isAtWarC()) {
         if (GameCalendar.TURNID > GameValues.gvIncome.AI_BUILD_NATIONAL_BANK_MIN_TURN) {
            if (civ.civGD.nationalBankBuilt) {
               if (civ.getGold() > 100L) {
                  long deposit = (long)(
                     (float)civ.getGold()
                        * (
                           GameValues.gvIncome.AI_NATIONAL_BANK_DEPOSIT_RATIO_MIN
                              + CFG.oR.nextInt(GameValues.gvIncome.AI_NATIONAL_BANK_DEPOSIT_RATIO_RANDOM_100) / 100.0F
                        )
                  );
                  if (deposit > 0L) {
                     long limit = NationalBank.getReserveLimit(nCivID);
                     long current = civ.civGD.nationalBankReserves;
                     long spaceLeft = limit - current;
                     if (spaceLeft > 0L) {
                        deposit = Math.min(deposit, spaceLeft);
                        if (deposit > 0L) {
                           civ.setGold(civ.getGold() - deposit);
                           civ.civGD.nationalBankReserves += deposit;
                        }
                     }
                  }
               }
            } else if (civ.getNumOfProvs() >= GameValues.gvIncome.BANK_REQUIRED_PROVINCES) {
               NationalBank.constructNationalBank(nCivID);
            }
         }

         if (civ.getMovemPoints() > GameValues.gvAiProvince.BUILD_INVEST_MIN_MOVEMENT_POINTS) {
            if (GameCalendar.TURNID % GameValues.gvAiProvince.EXTRA_INVEST_ECO_EVERY_X_TURN == nCivID % GameValues.gvAiProvince.EXTRA_INVEST_ECO_EVERY_X_TURN) {
               if (civ.getMovemPoints() >= GameValues.gvInvestEconomy.INVEST_ECO_COST_MOVEMENT_POINTS
                  && civ.getGold() > GameValues.gvAiProvince.MIN_GOLD_TO_INVEST) {
                  this.buildInvestEco(nCivID);
               }
            } else if (civ.getMovemPoints() > GameValues.gvAiProvince.BUILD_INVEST_MIN_MOVEMENT_POINTS
               && civ.getGold() > GameValues.gvAiProvince.MIN_GOLD_TO_BUILD) {
               this.buildBuildings(nCivID);
            }

            if (GameCalendar.TURNID > GameValues.gvAiProvince.EXTRA_INVEST_DEVELOPMENT_MIN_TURN_ID
               && civ.getMovemPoints() >= GameValues.gvInvestEconomy.INVEST_ECO_COST_MOVEMENT_POINTS
               && civ.getGold() > GameValues.gvAiProvince.MIN_GOLD_TO_INVEST) {
               this.buildInvestDev(nCivID);
            }
         }
      }

      civ.civGD.moveAtWar_ProvincesLostAndConquered_LastTurn = 0;
   }

   public final void turnOrdersEssential(int nCivID) {
      this.respondToEvents(nCivID);
      this.updateSentMessages(nCivID);
      this.respondToMessages(nCivID);
      this.diplomacyActions(nCivID);
      this.manageBudget(nCivID);
   }

   public final void turnOrdersEssential_respondToEvents(int nCivID) {
      this.respondToEvents(nCivID);
   }

   public final void turnOrdersEssential_updateSentMessages(int nCivID) {
      this.updateSentMessages(nCivID);
   }

   public final void turnOrdersEssential_respondToMessages(int nCivID) {
      this.respondToMessages(nCivID);
   }

   public final void turnOrdersEssential_diplomacyActions(int nCivID) {
      this.diplomacyActions(nCivID);
   }

   public final void turnOrdersEssential_diplomacyActions_diplomacyActions_BuildCivsInRange(int nCivID) {
      this.diplomacyActions_diplomacyActions_BuildCivsInRange(nCivID);
   }

   public final void turnOrdersEssential_diplomacyActions_diplomacyActions_RivalCiv(int nCivID) {
      this.diplomacyActions_diplomacyActions_RivalCiv(nCivID);
   }

   public final void turnOrdersEssential_diplomacyActions_diplomacyActions_FindFriendlyCivs(int nCivID) {
      this.diplomacyActions_diplomacyActions_FindFriendlyCivs(nCivID);
   }

   public final void turnOrdersEssential_diplomacyActions_diplomacyActions_DeclareWar(int nCivID) {
      this.diplomacyActions_diplomacyActions_DeclareWar(nCivID);
   }

   public final void turnOrdersEssential_diplomacyActions_diplomacyActions_Ally(int nCivID) {
      this.diplomacyActions_diplomacyActions_Ally(nCivID);
   }

   public final void turnOrdersEssential_manageBudget(int nCivID) {
      this.manageBudget(nCivID);
   }

   public final void turnOrdersEssential_2(int nCivID) {
      this.updateLibertyDesire(nCivID);
   }

   public void diplomacyActions(int nCivID) {
      this.diplomacyActions_BuildCivsInRange(nCivID);
      if (!CFG.core.getCiv(nCivID).isAtWarC() && !CFG.core.getCiv(nCivID).civGD.civPlans.isPreparingForTheWar()) {
         if (GameValues.gvAiRivals.USE_NEW_RIVALS_SYSTEM) {
            this.diplomacyActions_RivalCiv_New(nCivID);
         } else {
            this.diplomacyActions_RivalCiv(nCivID);
         }

         this.diplomacyActions_FormCiv(nCivID);
         this.diplomacyActions_SurroundedVassals(nCivID);
      }

      this.diplomacyActions_FindFriendlyCivs(nCivID);
      if (!CFG.core.getCiv(nCivID).isAtWarC() && !CFG.core.getCiv(nCivID).civGD.civPlans.isPreparingForTheWar()) {
         if (!CFG.USE_NEW_DECLARE_WAR_SYSTEM || CFG.USE_OLD_DECLARE_WAR_CHANGE_100 != 0 && CFG.oR.nextInt(100) < CFG.USE_OLD_DECLARE_WAR_CHANGE_100) {
            this.diplomacyActions_DeclareWar_Old(nCivID);
         } else {
            this.diplomacyActions_DeclareWar(nCivID);
         }
      }

      this.diplomacyActions_Ally(nCivID);
   }

   public void diplomacyActions_diplomacyActions_BuildCivsInRange(int nCivID) {
      this.diplomacyActions_BuildCivsInRange(nCivID);
   }

   public void diplomacyActions_diplomacyActions_RivalCiv(int nCivID) {
      if (!CFG.core.getCiv(nCivID).isAtWarC() && !CFG.core.getCiv(nCivID).civGD.civPlans.isPreparingForTheWar()) {
         if (GameValues.gvAiRivals.USE_NEW_RIVALS_SYSTEM) {
            this.diplomacyActions_RivalCiv_New(nCivID);
         } else {
            this.diplomacyActions_RivalCiv(nCivID);
         }

         this.diplomacyActions_FormCiv(nCivID);
         this.diplomacyActions_SurroundedVassals(nCivID);
      }
   }

   public void diplomacyActions_diplomacyActions_FindFriendlyCivs(int nCivID) {
      this.diplomacyActions_FindFriendlyCivs(nCivID);
   }

   public void diplomacyActions_diplomacyActions_DeclareWar(int nCivID) {
      if (!CFG.core.getCiv(nCivID).isAtWarC() && !CFG.core.getCiv(nCivID).civGD.civPlans.isPreparingForTheWar()) {
         if (!CFG.USE_NEW_DECLARE_WAR_SYSTEM || CFG.USE_OLD_DECLARE_WAR_CHANGE_100 != 0 && CFG.oR.nextInt(100) < CFG.USE_OLD_DECLARE_WAR_CHANGE_100) {
            this.diplomacyActions_DeclareWar_Old(nCivID);
         } else {
            this.diplomacyActions_DeclareWar(nCivID);
         }
      }
   }

   public void diplomacyActions_diplomacyActions_Ally(int nCivID) {
      this.diplomacyActions_Ally(nCivID);
   }

   public final void diplomacyActions_FormCiv(int nCivID) {
      if (GameCalendar.TURNID >= CFG.core.getCiv(nCivID).civGD.checkFormCiv_TurnID) {
         if (CFG.core.getCiv(nCivID).getTagsCanFormCSize() > 0) {
            for (int i = 0; i < CFG.core.getCiv(nCivID).getTagsCanFormCSize(); i++) {
               if (CFG.canFormACiv(nCivID, CFG.core.getCiv(nCivID).getTagsCanFormC(i), true)
                  && !CFG.ideologiesMgr
                     .getRealTag(CFG.core.getCiv(nCivID).getCivTag())
                     .equals(CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getTagsCanFormC(i)))) {
                  CFG.loadFormableCiv_GameData(CFG.core.getCiv(nCivID).getTagsCanFormC(i));
                  CFG.formCiv(nCivID);
                  CFG.core.getCiv(nCivID).civGD.checkFormCiv_TurnID = GameCalendar.TURNID
                     + GameValues.gvAiFormCiv.NEXT_FORM_CIV_CHECK_TURN_ID_AFTER_FORMING
                     + CFG.oR.nextInt(GameValues.gvAiFormCiv.NEXT_FORM_CIV_CHECK_TURN_ID_RANDOM_AFTER_FORMING);
                  return;
               }
            }

            CFG.core.getCiv(nCivID).civGD.checkFormCiv_TurnID = GameCalendar.TURNID
               + GameValues.gvAiFormCiv.NEXT_FORM_CIV_CHECK_TURN_ID
               + CFG.oR.nextInt(GameValues.gvAiFormCiv.NEXT_FORM_CIV_CHECK_TURN_ID_RANDOM);
         } else {
            CFG.core.getCiv(nCivID).civGD.checkFormCiv_TurnID = GameCalendar.TURNID
               + GameValues.gvAiFormCiv.NEXT_FORM_CIV_CHECK_TURN_ID_NONE_TO_FORM
               + CFG.oR.nextInt(GameValues.gvAiFormCiv.NEXT_FORM_CIV_CHECK_TURN_ID_RANDOM_NONE_TO_FORM);
         }
      }
   }

   public final void diplomacyActions_SurroundedVassals(int nCivID) {
      if (CFG.core.getCiv(nCivID).civGD.circledVassals_TurnID <= GameCalendar.TURNID) {
         if (CFG.core.getCiv(nCivID).civGD.iVassalsSize > 0) {
            try {
               for (int z = 0; z < CFG.core.getCiv(nCivID).civGD.iVassalsSize; z++) {
                  if (CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(z).iCivID).lFrontLines.isEmpty()
                     && CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(z).iCivID).getSeaAccess() <= 0) {
                     if (CFG.core.getCivRelationOfCivB(nCivID, CFG.core.getCiv(nCivID).civGD.vassals.get(z).iCivID)
                        > GameValues.gvUltimatum.ULTIMATUM_REQUIRED_RELATIONS) {
                        int randNum = CFG.oR.nextInt(5);

                        for (int a = 0; a < 3 + randNum; a++) {
                           GameManager.decreaseRelation(nCivID, CFG.core.getCiv(nCivID).civGD.vassals.get(z).iCivID, 10);
                        }
                     }

                     Ultimatum_GameData nUltimatum = new Ultimatum_GameData();
                     nUltimatum.demandAnexation = true;
                     GameManager.sendUltimatum(
                        CFG.core.getCiv(nCivID).civGD.vassals.get(z).iCivID, nCivID, nUltimatum, CFG.core.getCiv(nCivID).getNumberOfUnits()
                     );
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         CFG.core.getCiv(nCivID).civGD.circledVassals_TurnID = GameCalendar.TURNID
            + GameValues.gvAiVassals.NEXT_SURROUNDED_VASSALS_CHECK_TURN_ID
            + CFG.oR.nextInt(GameValues.gvAiVassals.NEXT_SURROUNDED_VASSALS_CHECK_TURN_ID_RANDOM);
      }
   }

   public final void diplomacyActions_DeclareWar(int nCivID) {
      if (!(GameCalendar.AI_AGGRESSIVENESS > 0.0F)) {
         CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
            + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
            + (int)(
               (
                     CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                        + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR
                  )
                  / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
            );
      } else {
         Civilization civ = CFG.core.getCiv(nCivID);
         if (civ.civGD.declareWarCheckNextTurnID <= GameCalendar.TURNID) {
            if (CFG.oR.nextInt(GameCalendar.MAX_AI_AGGRESSIVENESS) > civ.civGD.civPers.AI_CIV_AGGRESSION * 100.0F) {
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + (int)(
                     (
                           GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
               return;
            }

            if (civ.getGold() < GameValues.gvAiDeclareWar.AI_DECLARE_WAR_ONLY_IF_GOLD_OVER) {
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
                  + (int)(
                     (
                           1 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
               return;
            }

            if (civ.getStabilityCiv() < GameValues.gvAiDeclareWar.AI_DECLARE_WAR_ONLY_IF_STABILITY_OVER) {
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
                  + (int)(
                     (
                           CFG.core.getCiv(nCivID).provincesWithLowStability.size() * 2
                                 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
               return;
            }

            if (civ.getHappiness() < GameValues.gvAiDeclareWar.AI_DECLARE_WAR_ONLY_IF_HAPPINESS_OVER) {
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
                  + (int)(
                     (
                           CFG.core.getCiv(nCivID).provincesWithLowHappiness.size() * 2
                                 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
               return;
            }

            if (CFG.core.getCiv(civ.getPuppetOfCiv()).getIsPlayer() && CFG.core.getCiv(civ.getPuppetOfCiv()).getNumOfProvs() > 0) {
               int pID = CFG.core.getPlayerIDbyCivID(civ.getPuppetOfCiv());
               if (pID >= 0 && !CFG.core.getPlayer(pID).playerGD.VASSALS_CAN_DECLARE_WARS) {
                  CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                     + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
                     + (int)(
                        (
                              CFG.core.getCiv(nCivID).provincesWithLowHappiness.size() * 2
                                    + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                                 + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                           )
                           / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                     );
                  return;
               }
            } else if (civ.getPuppetOfCiv() != nCivID && CFG.core.getCiv(civ.getPuppetOfCiv()).getNumOfProvs() > 0 && !CFG.AI_VASSALS_CAN_DECLARE_WARS) {
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
                  + (int)(
                     (
                           CFG.core.getCiv(nCivID).provincesWithLowHappiness.size() * 2
                                 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
               return;
            }

            List<Integer> possibleCivs = new ArrayList<>();
            if (GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_PRIORITIZE_TRIBAL
               && CFG.oR.nextInt(100) < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_PRIORITIZE_NEIGHBORS_TRIBAL_CHANCE
               && CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).CAN_BECOME_CIVILIZED < 0) {
               for (int a = 0; a < civ.civNeighbors.civsSize; a++) {
                  if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(civ.civNeighbors.civs.get(a).civID).getIdeology()).CAN_BECOME_CIVILIZED >= 0
                     && CFG.core.getCiv(civ.civNeighbors.civs.get(a).civID).getNumOfProvs() > 0
                     && !CFG.core.isAlly(nCivID, civ.civNeighbors.civs.get(a).civID)) {
                     possibleCivs.add(civ.civNeighbors.civs.get(a).civID);
                  }
               }
            }

            if (possibleCivs.isEmpty()
               && civ.getRankPos() < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_TOP_RANK_CIVS
               && civ.getSeaAccess_PortProvinces_Size() > 0
               && CFG.oR.nextInt(100) < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_TOP_RANK_CIVS_CHANCE) {
               List<AIPlaystyle.CivDistance> distance = new ArrayList<>();

               for (int i = 1; i < nCivID; i++) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0
                     && CFG.core.getCiv(i).getSeaAccess() > 0
                     && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(i).getIdeology()).CAN_BECOME_CIVILIZED >= 0) {
                     distance.add(
                        new AIPlaystyle.CivDistance(i, Distance.getDistanceFromAToB_PercOfMax(civ.getCapitalProvID(), CFG.core.getCiv(i).getCapitalProvID()))
                     );
                  }
               }

               for (int i = nCivID + 1; i < CFG.core.getCivsSize(); i++) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0
                     && CFG.core.getCiv(i).getSeaAccess() > 0
                     && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(i).getIdeology()).CAN_BECOME_CIVILIZED >= 0) {
                     distance.add(
                        new AIPlaystyle.CivDistance(i, Distance.getDistanceFromAToB_PercOfMax(civ.getCapitalProvID(), CFG.core.getCiv(i).getCapitalProvID()))
                     );
                  }
               }

               for (int i = 0; !distance.isEmpty() && i < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_LIMIT; i++) {
                  int bestID = 0;
                  int j = 1;

                  for (int jSize = distance.size(); j < jSize; j++) {
                     if (distance.get(bestID).distance > distance.get(j).distance) {
                        bestID = j;
                     }
                  }

                  if (!CFG.core.isAlly(nCivID, distance.get(bestID).civID)) {
                     possibleCivs.add(distance.get(bestID).civID);
                  } else {
                     i--;
                  }

                  distance.remove(bestID);
               }
            }

            if (possibleCivs.isEmpty() && CFG.AI_CONQUER_VASSALS) {
               boolean conquerVassal = false;
               if (civ.civGD.iVassalsSize > 0
                  && civ.civGD.iVassalsSize > CFG.AI_CONQUER_OWN_VASSALS_IF_OVER
                  && CFG.oR.nextInt(100) < GameValues.gvAiDeclareWar.AI_CONQUER_OWN_VASSALS_CHANCE) {
                  for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
                     if (CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).getPuppetOfCiv() == nCivID
                        && !CFG.core.isAlly(nCivID, civ.civNeighbors.civs.get(i).civID)) {
                        possibleCivs.add(civ.civNeighbors.civs.get(i).civID);
                        conquerVassal = true;
                     }
                  }
               }

               if (!conquerVassal && civ.civNeighbors.civsSize > 0) {
                  for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
                     if (CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).getPuppetOfCiv() == nCivID) {
                        if (CFG.oR.nextInt(100) < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_AGAINST_OWN_VASSAL_CHANCE
                           && !CFG.core.isAlly(nCivID, civ.civNeighbors.civs.get(i).civID)) {
                           possibleCivs.add(civ.civNeighbors.civs.get(i).civID);
                        } else {
                           for (int j = 0; j < CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civsSize; j++) {
                              if (CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID != nCivID
                                 && !CFG.core.isAlly(nCivID, CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID)
                                 && !possibleCivs.contains(CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID)) {
                                 possibleCivs.add(CFG.core.getCiv(civ.civNeighbors.civs.get(i).civID).civNeighbors.civs.get(j).civID);
                              }
                           }
                        }
                     } else if (!CFG.core.isAlly(nCivID, civ.civNeighbors.civs.get(i).civID) && !possibleCivs.contains(civ.civNeighbors.civs.get(i).civID)) {
                        possibleCivs.add(civ.civNeighbors.civs.get(i).civID);
                     }
                  }
               }
            }

            if (possibleCivs.isEmpty() && CFG.oR.nextInt(100) < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CLOSEST_CIV_CHANCE) {
               List<AIPlaystyle.CivDistance> distance = new ArrayList<>();

               for (int i = 1; i < nCivID; i++) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                     distance.add(
                        new AIPlaystyle.CivDistance(i, Distance.getDistanceFromAToB_PercOfMax(civ.getCapitalProvID(), CFG.core.getCiv(i).getCapitalProvID()))
                     );
                  }
               }

               for (int i = nCivID + 1; i < CFG.core.getCivsSize(); i++) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                     distance.add(
                        new AIPlaystyle.CivDistance(i, Distance.getDistanceFromAToB_PercOfMax(civ.getCapitalProvID(), CFG.core.getCiv(i).getCapitalProvID()))
                     );
                  }
               }

               for (int i = 0; !distance.isEmpty() && i < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CLOSEST_CIV_CIVS_LIMIT; i++) {
                  int bestID = 0;
                  int j = 1;

                  for (int jSize = distance.size(); j < jSize; j++) {
                     if (distance.get(bestID).distance > distance.get(j).distance) {
                        bestID = j;
                     }
                  }

                  if (!CFG.core.isAlly(nCivID, distance.get(bestID).civID)) {
                     possibleCivs.add(distance.get(bestID).civID);
                  } else {
                     i--;
                  }

                  distance.remove(bestID);
               }
            }

            if (!possibleCivs.isEmpty()) {
               for (int a = 0;
                  a < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CHECK_LIMIT && !possibleCivs.isEmpty() && !CFG.core.getCiv(nCivID).isAtWarC();
                  a++
               ) {
                  int bestID = 0;
                  int rand = CFG.oR.nextInt(GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_RANDOM_NUMBER);
                  if (rand >= GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CLOSEST_CIV_ALL_PROVINCES_CHANCE) {
                     if (rand < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CLOSEST_CIV_CAPITAL_CHANCE) {
                        float distance = Distance.getDistanceFromAToB_PercOfMax(
                           civ.getCapitalProvID(), CFG.core.getCiv(possibleCivs.get(bestID)).getCapitalProvID()
                        );

                        for (int c = 1; c < possibleCivs.size(); c++) {
                           if (distance
                              > Distance.getDistanceFromAToB_PercOfMax(civ.getCapitalProvID(), CFG.core.getCiv(possibleCivs.get(c)).getCapitalProvID())) {
                              distance = Distance.getDistanceFromAToB_PercOfMax(civ.getCapitalProvID(), CFG.core.getCiv(possibleCivs.get(c)).getCapitalProvID());
                              bestID = c;
                           }
                        }
                     } else if (rand < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CIV_PROVINCES_CHANCE) {
                        for (int c = 1; c < possibleCivs.size(); c++) {
                           if (CFG.core.getCiv(possibleCivs.get(bestID)).getNumOfProvs()
                                 + CFG.core.getCiv(CFG.core.getCiv(possibleCivs.get(bestID)).getPuppetOfCiv()).getNumOfProvs()
                              > CFG.core.getCiv(CFG.core.getCiv(possibleCivs.get(c)).getPuppetOfCiv()).getNumOfProvs()
                                 + CFG.core.getCiv(possibleCivs.get(c)).getNumOfProvs()) {
                              bestID = c;
                           }
                        }
                     } else if (rand < GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CIV_ARMY_MAX_CHANCE) {
                        for (int c = 1; c < possibleCivs.size(); c++) {
                           if (CFG.core.getCiv(possibleCivs.get(bestID)).getNumberOfUnits()
                                 + CFG.core.getCiv(CFG.core.getCiv(possibleCivs.get(bestID)).getPuppetOfCiv()).getNumberOfUnits()
                              > CFG.core.getCiv(CFG.core.getCiv(possibleCivs.get(c)).getPuppetOfCiv()).getNumberOfUnits()
                                 + CFG.core.getCiv(possibleCivs.get(c)).getNumberOfUnits()) {
                              bestID = c;
                           }
                        }
                     } else {
                        bestID = CFG.oR.nextInt(possibleCivs.size());
                     }
                  } else {
                     List<Float> distance = new ArrayList<>();
                     int capitalProvinceID = CFG.core.getCiv(nCivID).getCapitalProvID();

                     for (int c = 0; c < possibleCivs.size(); c++) {
                        float provincesDistance = 0.0F;
                        Civilization civDistance = CFG.core.getCiv(possibleCivs.get(c));

                        for (int j = 0; j < civDistance.getNumOfProvs(); j++) {
                           provincesDistance += Distance.getDistanceFromAToB_PercOfMax(capitalProvinceID, civDistance.getProvID(j));
                        }

                        distance.add(provincesDistance / civDistance.getNumOfProvs());
                     }

                     for (int c = 1; c < possibleCivs.size(); c++) {
                        if (distance.get(bestID) > distance.get(c)) {
                           bestID = c;
                        }
                     }
                  }

                  int onCivID = possibleCivs.get(bestID);
                  if ((
                        !CFG.core.getCiv(onCivID).getIsPlayer()
                           || !(CFG.core.getCiv(nCivID).getRelationD(onCivID) > GameValues.gvAiDeclareWar.AI_MAX_RELATION_TO_DECLARE_WAR_WITH_PLAYER)
                     )
                     && !(CFG.core.getCiv(nCivID).getRelationD(onCivID) > GameValues.gvAiDeclareWar.AI_MAX_RELATION_TO_DECLARE_WAR)) {
                     if (CFG.core.getCiv(nCivID).isFriendlyCiv(onCivID) >= 0) {
                        possibleCivs.remove(bestID);
                     } else if (CFG.core.isAlly(nCivID, onCivID)) {
                        possibleCivs.remove(bestID);
                     } else if (CFG.core.getGuarantee(nCivID, onCivID) > 0 || CFG.core.getGuarantee(onCivID, nCivID) > 0) {
                        possibleCivs.remove(bestID);
                     } else if (CFG.core.getCivNonAggressionPact(nCivID, onCivID) > 0) {
                        possibleCivs.remove(bestID);
                     } else if (CFG.core.getCivTruce(nCivID, onCivID) > 0) {
                        possibleCivs.remove(bestID);
                     } else if (CFG.core.getCivNonAggressionPact(nCivID, onCivID) > 0) {
                        int randNum = CFG.oR.nextInt(2);

                        for (int z = 0; z < 1 + randNum; z++) {
                           GameManager.decreaseRelation(nCivID, onCivID, 10);
                        }

                        possibleCivs.remove(bestID);
                     } else if (!checkArmy_ForWar(nCivID, onCivID)) {
                        possibleCivs.remove(bestID);
                     } else {
                        int ownBudget = this.diplomacyActions_DeclareWar_Budgets(nCivID, false);
                        int theirBudget = this.diplomacyActions_DeclareWar_Budgets(onCivID, true);
                        if (ownBudget > theirBudget * GameValues.gvAiDeclareWar.WAR_PREPARATION_MIN_BUDGET_RATIO) {
                           int turns = GameValues.gvAiDeclareWar.WAR_PREPARATION_MIN_TURNS
                              + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_PREPARATION_RANDOM_TURNS);
                           CFG.core.getCiv(nCivID).civGD.civPlans.addNewWarPreps(nCivID, nCivID, onCivID, turns);
                           List<Integer> toCall = GameManager.callToArmsListOfCivs(nCivID, onCivID);

                           for (int z = 0; z < toCall.size(); z++) {
                              GameManager.sendPrepareForWar(toCall.get(z), nCivID, onCivID, turns, nCivID);
                           }
                        } else {
                           List<Integer> possibleToJoin = new ArrayList<>();

                           for (int z = 0; z < CFG.core.getCiv(onCivID).getHatedCivs_BySize(); z++) {
                              if (!CFG.core.getCiv(nCivID).isHatedCiv(CFG.core.getCiv(onCivID).getHatedCiv_By(z))
                                 && CFG.core.getCiv(CFG.core.getCiv(onCivID).getHatedCiv_By(z)).getNumOfProvs() > 0) {
                                 possibleToJoin.add(CFG.core.getCiv(onCivID).getHatedCiv_By(z));
                              }
                           }

                           for (int z = 0; z < possibleToJoin.size(); z++) {
                              ownBudget += this.diplomacyActions_DeclareWar_Budgets(possibleToJoin.get(z), false);
                           }

                           if (ownBudget > theirBudget * GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_MIN_BUDGET_RATIO) {
                              for (int z = 0; z < possibleToJoin.size(); z++) {
                                 if (!Objects.equals(onCivID, possibleToJoin.get(z))) {
                                    TradeRequest_GameData tradeRequest = new TradeRequest_GameData();
                                    tradeRequest.iCivLEFT = nCivID;
                                    tradeRequest.iCivRIGHT = possibleToJoin.get(z);
                                    tradeRequest.listRight.iFormCoalitionAgainst = onCivID;
                                    tradeRequest.listLEFT.iGold = GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_BRIBE_GOLD_MIN
                                       + CFG.oR.nextInt(GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_BRIBE_GOLD_RANDOM)
                                       + (int)Math.max(
                                          0.0F,
                                          Math.min(
                                             (float)CFG.core.getCiv(nCivID).getGold(),
                                             CFG.core.getCiv(possibleToJoin.get(z)).getNumberOfUnits()
                                                * (
                                                   GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_BRIBE_GOLD_PERC_OF_ARMY_MIN
                                                      + CFG.oR.nextInt(GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_BRIBE_GOLD_PERC_OF_ARMY_RANDOM_100)
                                                         / 100.0F
                                                )
                                          )
                                       );
                                    GameManager.sendTradeRequest(possibleToJoin.get(z), nCivID, tradeRequest);
                                 }
                              }

                              int turns = GameValues.gvAiDeclareWar.WAR_PREPARATION_MIN_TURNS
                                 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_PREPARATION_RANDOM_TURNS);
                              CFG.core.getCiv(nCivID).civGD.civPlans.addNewWarPreps(nCivID, nCivID, onCivID, turns);
                              List<Integer> toCall = GameManager.callToArmsListOfCivs(nCivID, onCivID);

                              for (int z = 0; z < toCall.size(); z++) {
                                 GameManager.sendPrepareForWar(toCall.get(z), nCivID, onCivID, turns, nCivID);
                              }
                           } else {
                              GameManager.sendNonAggressionProposal(
                                 onCivID, nCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT
                              );
                           }
                        }

                        if (civ.civGD.civPlans.iWarPrepsSize >= GameValues.gvAiDeclareWar.AI_PREPARE_FOR_WAR_CIVS_LIMIT) {
                           break;
                        }
                     }
                  } else {
                     int randNum = CFG.oR.nextInt(4);

                     for (int z = 0; z < 2 + randNum; z++) {
                        GameManager.decreaseRelation(nCivID, onCivID, 10);
                     }

                     possibleCivs.remove(bestID);
                  }
               }
            }

            CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
               + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
               + (int)(
                  (
                        CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS_AFTER_PREPARATION)
                           + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                     )
                     / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
               );
            possibleCivs.clear();
         }
      }
   }

   public static final boolean checkArmy_ForWar(int civID, int onCivID) {
      List<Integer> alliesCiv = declareWar_AlliesAttacker(civID, onCivID);
      List<Integer> alliesDefenders = declareWar_AlliesDefender(onCivID, civID);
      int armyA = 0;
      int armyB = 0;

      try {
         for (int i = alliesCiv.size() - 1; i >= 0; i--) {
            armyA += CFG.core.getCiv(alliesCiv.get(i)).getNumberOfUnits();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int i = alliesDefenders.size() - 1; i >= 0; i--) {
            armyB += CFG.core.getCiv(alliesDefenders.get(i)).getNumberOfUnits();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      armyA = (int)(armyA * GameValues.gvAiDeclareWar.AI_DECLARE_WAR_ALLIES_ARMY_MODIFIER);
      armyB = (int)(armyB * GameValues.gvAiDeclareWar.AI_DECLARE_WAR_ALLIES_ARMY_MODIFIER_DEFENDERS);
      armyA += CFG.core.getCiv(civID).getNumberOfUnits();
      armyB += (int)Math.max(0.0F, CFG.core.getCiv(onCivID).getNumberOfUnits() * GameValues.gvAiDeclareWar.AI_DECLARE_WAR_DEFENDER_ARMY_MODIFIER);
      alliesCiv.clear();
      alliesDefenders.clear();
      return armyA >= armyB;
   }

   public static final List<Integer> declareWar_AlliesAttacker(int civAllies, int civEnemy) {
      List<Integer> out = new ArrayList<>();
      if (CFG.core.getCiv(civAllies).getAlliance() > 0) {
         for (int i = 0; i < CFG.core.getAlliance(CFG.core.getCiv(civAllies).getAlliance()).getCivilizationsSize(); i++) {
            if (civAllies != CFG.core.getAlliance(CFG.core.getCiv(civAllies).getAlliance()).getCivilization(i)
               && civAllies != CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(civAllies).getAlliance()).getCivilization(i)).getPuppetOfCiv()
               && CFG.core.getCiv(civAllies).getPuppetOfCiv() != CFG.core.getAlliance(CFG.core.getCiv(civAllies).getAlliance()).getCivilization(i)
               && !out.contains(CFG.core.getAlliance(CFG.core.getCiv(civAllies).getAlliance()).getCivilization(i))) {
               out.add(CFG.core.getAlliance(CFG.core.getCiv(civAllies).getAlliance()).getCivilization(i));
            }
         }
      }

      for (int i = 0; i < CFG.core.getCiv(civAllies).civGD.iVassalsSize; i++) {
         if (CFG.core.getCiv(civAllies).civGD.vassals.get(i).iCivID != civAllies
            && CFG.core.getCiv(civAllies).civGD.vassals.get(i).iCivID != civEnemy
            && !out.contains(CFG.core.getCiv(civAllies).civGD.vassals.get(i).iCivID)) {
            out.add(CFG.core.getCiv(civAllies).civGD.vassals.get(i).iCivID);
         }
      }

      for (int i = out.size() - 1; i >= 0; i--) {
         if (out.get(i) < 1 || CFG.core.getCiv(out.get(i)).getNumOfProvs() <= 0) {
            out.remove(i);
         } else if (out.get(i) == civAllies || out.get(i) == civEnemy) {
            out.remove(i);
         }
      }

      return out;
   }

   public static final List<Integer> declareWar_AlliesDefender(int findCivAllies, int enemyCiv) {
      List<Integer> out = new ArrayList<>();
      Civilization civAllies = CFG.core.getCiv(findCivAllies);
      if (civAllies.getAlliance() > 0) {
         for (int i = 0; i < CFG.core.getAlliance(civAllies.getAlliance()).getCivilizationsSize(); i++) {
            if (findCivAllies != CFG.core.getAlliance(civAllies.getAlliance()).getCivilization(i)
               && !out.contains(CFG.core.getAlliance(civAllies.getAlliance()).getCivilization(i))) {
               out.add(CFG.core.getAlliance(civAllies.getAlliance()).getCivilization(i));
            }
         }
      }

      for (int i = 1; i < findCivAllies; i++) {
         if (CFG.core.getDefensivePact(findCivAllies, i) > 0) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0 && !out.contains(i)) {
               out.add(i);
            }
         } else if (CFG.core.getGuarantee(i, findCivAllies) > 0 && CFG.core.getCiv(i).getNumOfProvs() > 0 && !out.contains(i)) {
            out.add(i);
         }
      }

      for (int i = findCivAllies; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getDefensivePact(findCivAllies, i) > 0) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0 && !out.contains(i)) {
               out.add(i);
            }
         } else if (CFG.core.getGuarantee(findCivAllies, i) > 0 && CFG.core.getCiv(i).getNumOfProvs() > 0 && !out.contains(i)) {
            out.add(i);
         }
      }

      for (int i = 0; i < civAllies.civGD.iVassalsSize; i++) {
         if (civAllies.civGD.vassals.get(i).iCivID != findCivAllies
            && civAllies.civGD.vassals.get(i).iCivID != enemyCiv
            && !out.contains(civAllies.civGD.vassals.get(i).iCivID)) {
            out.add(civAllies.civGD.vassals.get(i).iCivID);
         }
      }

      if (civAllies.getPuppetOfCiv() != findCivAllies
         && CFG.core.getCiv(enemyCiv).getPuppetOfCiv() != civAllies.getPuppetOfCiv()
         && !out.contains(civAllies.getPuppetOfCiv())) {
         out.add(civAllies.getPuppetOfCiv());
      }

      for (int i = out.size() - 1; i >= 0; i--) {
         if (out.get(i) < 1 || CFG.core.getCiv(out.get(i)).getNumOfProvs() <= 0) {
            out.remove(i);
         } else if (out.get(i) == enemyCiv || out.get(i) == findCivAllies) {
            out.remove(i);
         }
      }

      return out;
   }

   public static final List<Integer> declareWar_AlliesDefender2(int findCivAllies) {
      List<Integer> out = new ArrayList<>();
      Civilization civAllies = CFG.core.getCiv(findCivAllies);
      if (civAllies.getAlliance() > 0) {
         for (int i = 0; i < CFG.core.getAlliance(civAllies.getAlliance()).getCivilizationsSize(); i++) {
            if (findCivAllies != CFG.core.getAlliance(civAllies.getAlliance()).getCivilization(i)
               && !out.contains(CFG.core.getAlliance(civAllies.getAlliance()).getCivilization(i))) {
               out.add(CFG.core.getAlliance(civAllies.getAlliance()).getCivilization(i));
            }
         }
      }

      for (int i = 1; i < findCivAllies; i++) {
         if (CFG.core.getDefensivePact(findCivAllies, i) > 0) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0 && !out.contains(i)) {
               out.add(i);
            }
         } else if (CFG.core.getGuarantee(i, findCivAllies) > 0 && CFG.core.getCiv(i).getNumOfProvs() > 0 && !out.contains(i)) {
            out.add(i);
         }
      }

      for (int i = findCivAllies; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getDefensivePact(findCivAllies, i) > 0) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0 && !out.contains(i)) {
               out.add(i);
            }
         } else if (CFG.core.getGuarantee(findCivAllies, i) > 0 && CFG.core.getCiv(i).getNumOfProvs() > 0 && !out.contains(i)) {
            out.add(i);
         }
      }

      for (int i = 0; i < civAllies.civGD.iVassalsSize; i++) {
         if (civAllies.civGD.vassals.get(i).iCivID != findCivAllies && !out.contains(civAllies.civGD.vassals.get(i).iCivID)) {
            out.add(civAllies.civGD.vassals.get(i).iCivID);
         }
      }

      for (int i = out.size() - 1; i >= 0; i--) {
         if (out.get(i) < 1 || CFG.core.getCiv(out.get(i)).getNumOfProvs() <= 0) {
            out.remove(i);
         } else if (out.get(i) == findCivAllies) {
            out.remove(i);
         }
      }

      return out;
   }

   public final void diplomacyActions_DeclareWar_Old(int nCivID) {
      if (CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID <= GameCalendar.TURNID && GameCalendar.AI_AGGRESSIVENESS > 0.0F) {
         if (CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).getIsPlayer()
            && CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).getNumOfProvs() > 0) {
            int pID = CFG.core.getPlayerIDbyCivID(CFG.core.getCiv(nCivID).getPuppetOfCiv());
            if (pID >= 0 && !CFG.core.getPlayer(pID).playerGD.VASSALS_CAN_DECLARE_WARS) {
               return;
            }
         }

         if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID
            && CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).getNumOfProvs() > 0
            && !CFG.AI_VASSALS_CAN_DECLARE_WARS) {
            CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
               + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
               + (int)(
                  (
                        CFG.core.getCiv(nCivID).provincesWithLowHappiness.size() * 2 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                           + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                     )
                     / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
               );
            return;
         }

         if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).CAN_BECOME_CIVILIZED >= 0) {
            CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
               + (int)(
                  (
                        GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS_TRIBAL)
                           + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR
                     )
                     / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
               );
         } else if ((
                  CFG.core.getCiv(nCivID).getPuppetOfCiv() == nCivID
                     ? CFG.oAI.getAIStyle(CFG.core.getCiv(nCivID).getAIStyleID()).PERSONALITY_MIN_AGGRESSION_DEFAULT
                        + CFG.oR.nextInt(CFG.oAI.getAIStyle(CFG.core.getCiv(nCivID).getAIStyleID()).PERSONALITY_MIN_AGGRESSION_RANDOM_100) / 100.0F
                     : (
                           CFG.oAI.getAIStyle(CFG.core.getCiv(nCivID).getAIStyleID()).PERSONALITY_MIN_AGGRESSION_DEFAULT
                              + CFG.oR.nextInt(CFG.oAI.getAIStyle(CFG.core.getCiv(nCivID).getAIStyleID()).PERSONALITY_MIN_AGGRESSION_RANDOM_100) / 100.0F
                        )
                        / 8.0F
               )
               * GameCalendar.AI_AGGRESSIVENESS
            >= CFG.oR.nextInt(10000) / 100.0F) {
            List<Integer> possibleCivs = new ArrayList<>();
            if (!CFG.core.getCiv(nCivID).provincesWithLowStability.isEmpty()) {
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
                  + (int)(
                     (
                           CFG.core.getCiv(nCivID).provincesWithLowStability.size() * 2
                                 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
               return;
            }

            if (!CFG.core.getCiv(nCivID).provincesWithLowHappiness.isEmpty()) {
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
                  + (int)(
                     (
                           CFG.core.getCiv(nCivID).provincesWithLowHappiness.size() * 2
                                 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
               return;
            }

            for (int i = CFG.core.getCiv(nCivID).lFrontLines.size() - 1; i >= 0; i--) {
               boolean wasAdded = false;

               for (int o = possibleCivs.size() - 1; o >= 0; o--) {
                  if (possibleCivs.get(o) == CFG.core.getCiv(nCivID).lFrontLines.get(i).iWithCivID) {
                     wasAdded = true;
                  }
               }

               if (!wasAdded) {
                  possibleCivs.add(CFG.core.getCiv(nCivID).lFrontLines.get(i).iWithCivID);
               }
            }

            for (int i = 0; i < CFG.core.getCiv(nCivID).getSeaAccess_Provinces_Size(); i++) {
               for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
                  for (int k = 0;
                     k
                        < CFG.core
                           .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                           .getNeighProvincesSize();
                     k++
                  ) {
                     if (!CFG.core
                        .getProv(
                           CFG.core
                              .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                              .getNeighProvinces(k)
                        )
                        .getSeaProv()) {
                        if (CFG.core
                              .getProv(
                                 CFG.core
                                    .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                                    .getNeighProvinces(k)
                              )
                              .getCivId()
                           > 0) {
                           boolean wasAdded = false;

                           for (int o = possibleCivs.size() - 1; o >= 0; o--) {
                              if (possibleCivs.get(o)
                                 == CFG.core
                                    .getProv(
                                       CFG.core
                                          .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                                          .getNeighProvinces(k)
                                    )
                                    .getCivId()) {
                                 wasAdded = true;
                              }
                           }

                           if (!wasAdded) {
                              possibleCivs.add(
                                 CFG.core
                                    .getProv(
                                       CFG.core
                                          .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                                          .getNeighProvinces(k)
                                    )
                                    .getCivId()
                              );
                           }
                        }
                     } else {
                        for (int z = 0;
                           z
                              < CFG.core
                                 .getProv(
                                    CFG.core
                                       .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                                       .getNeighProvinces(k)
                                 )
                                 .getNeighProvincesSize();
                           z++
                        ) {
                           if (CFG.core
                                 .getProv(
                                    CFG.core
                                       .getProv(
                                          CFG.core
                                             .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                                             .getNeighProvinces(k)
                                       )
                                       .getNeighProvinces(z)
                                 )
                                 .getCivId()
                              > 0) {
                              boolean wasAdded = false;

                              for (int o = possibleCivs.size() - 1; o >= 0; o--) {
                                 if (possibleCivs.get(o)
                                    == CFG.core
                                       .getProv(
                                          CFG.core
                                             .getProv(
                                                CFG.core
                                                   .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                                                   .getNeighProvinces(k)
                                             )
                                             .getNeighProvinces(z)
                                       )
                                       .getCivId()) {
                                    wasAdded = true;
                                 }
                              }

                              if (!wasAdded) {
                                 possibleCivs.add(
                                    CFG.core
                                       .getProv(
                                          CFG.core
                                             .getProv(
                                                CFG.core
                                                   .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j))
                                                   .getNeighProvinces(k)
                                             )
                                             .getNeighProvinces(z)
                                       )
                                       .getCivId()
                                 );
                              }
                           }
                        }
                     }
                  }
               }
            }

            if ((possibleCivs.isEmpty() || CFG.oR.nextInt(100) < GameValues.gvAiDeclareWar.NAVAL_EXPANSION_RANDOM_CHANCE_100)
               && CFG.core.getCiv(nCivID).getSeaAccess_PortProvinces_Size() > 0
               && CFG.core.getCiv(nCivID).getNumOfProvs() > GameValues.gvAiDeclareWar.MIN_PROVINCES_FOR_NAVAL_ACTIONS) {
               for (int i = CFG.core.getCiv(nCivID).civsInRange.size() - 1; i >= 0; i--) {
                  possibleCivs.add(CFG.core.getCiv(nCivID).civsInRange.get(i).iCivID);
               }
            }

            if (possibleCivs.isEmpty()) {
               for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.civRivalsSize; i++) {
                  boolean wasAdded = false;

                  for (int o = possibleCivs.size() - 1; o >= 0; o--) {
                     if (possibleCivs.get(o) == CFG.core.getCiv(nCivID).civGD.civRivals.get(i).iCivID) {
                        wasAdded = true;
                     }
                  }

                  if (!wasAdded) {
                     possibleCivs.add(CFG.core.getCiv(nCivID).civGD.civRivals.get(i).iCivID);
                  }
               }
            }

            for (int i = possibleCivs.size() - 1; i >= 0; i--) {
               if (CFG.core.getCiv(possibleCivs.get(i)).getPuppetOfCiv() != possibleCivs.get(i)) {
                  possibleCivs.remove(i);
               } else if (CFG.core.getCiv(nCivID).isFriendlyCiv(possibleCivs.get(i)) >= 0) {
                  possibleCivs.remove(i);
               } else if (CFG.core.isAlly(nCivID, possibleCivs.get(i))) {
                  possibleCivs.remove(i);
               } else if (CFG.core.getGuarantee(nCivID, possibleCivs.get(i)) > 0 || CFG.core.getGuarantee(possibleCivs.get(i), nCivID) > 0) {
                  possibleCivs.remove(i);
               } else if (CFG.core.getCivNonAggressionPact(nCivID, possibleCivs.get(i)) > 0) {
                  possibleCivs.remove(i);
               } else if (CFG.core.getCivTruce(nCivID, possibleCivs.get(i)) > 0) {
                  possibleCivs.remove(i);
               } else if (CFG.core.getCivRelationOfCivB(nCivID, possibleCivs.get(i))
                  > (
                     CFG.oAI.NUM_OF_CIVS_IN_THE_GAME < 10
                        ? 10.0F
                        : Math.max(
                           GameValues.gvAiDeclareWar.DECLARE_WAR_TARGET_RELATION,
                           GameValues.gvAiDeclareWar.DECLARE_WAR_TARGET_RELATION / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                        )
                  )) {
                  possibleCivs.remove(i);
               } else if (CFG.core.getCiv(possibleCivs.get(i)).getIsPlayer()
                     && CFG.core.getCiv(nCivID).getRelationD(possibleCivs.get(i)) > GameValues.gvAiDeclareWar.AI_MAX_RELATION_TO_DECLARE_WAR_WITH_PLAYER
                  || CFG.core.getCiv(nCivID).getRelationD(possibleCivs.get(i)) > GameValues.gvAiDeclareWar.AI_MAX_RELATION_TO_DECLARE_WAR) {
                  int randNum = CFG.oR.nextInt(4);

                  for (int z = 0; z < 2 + randNum; z++) {
                     GameManager.decreaseRelation(nCivID, possibleCivs.get(i), 10);
                  }

                  possibleCivs.remove(i);
               }
            }

            if (!possibleCivs.isEmpty()) {
               boolean done = false;
               if (!CFG.core.getCiv(nCivID).civGD.coloniesFounded.isEmpty()
                  && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).CAN_BECOME_CIVILIZED < 0) {
                  List<Integer> tribalPossible = new ArrayList<>();

                  for (int z = 0; z < possibleCivs.size(); z++) {
                     if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(possibleCivs.get(z)).getIdeology()).CAN_BECOME_CIVILIZED >= 0) {
                        tribalPossible.add(possibleCivs.get(z));
                     }
                  }

                  if (!tribalPossible.isEmpty()) {
                     CFG.core.declareWar(nCivID, tribalPossible.get(CFG.oR.nextInt(tribalPossible.size())), false);
                     done = true;
                  }
               }

               if (!done) {
                  List<Float> lScores = new ArrayList<>();
                  float modifier_Relation = GameValues.gvAiDeclareWar.RELATION_MODIFIER_BASE
                     + CFG.oR.nextInt(GameValues.gvAiDeclareWar.RELATION_MODIFIER_RANDOM_1000) / 1000.0F;
                  float modifier_Budget = GameValues.gvAiDeclareWar.BUDGET_MODIFIER_BASE
                     + CFG.oR.nextInt(GameValues.gvAiDeclareWar.BUDGET_MODIFIER_RANDOM_1000) / 1000.0F;
                  float modifier_CivsSize = GameValues.gvAiDeclareWar.CIV_SIZE_MODIFIER;

                  for (int z = 0; z < possibleCivs.size(); z++) {
                     lScores.add(this.diplomacyActions_DeclareWar_Score(nCivID, possibleCivs.get(z), modifier_Budget, modifier_CivsSize, modifier_Relation));
                  }

                  int tBest = 0;

                  for (int z = 1; z < possibleCivs.size(); z++) {
                     if (lScores.get(tBest) < lScores.get(z)) {
                        tBest = z;
                     }
                  }

                  int ownBudget = this.diplomacyActions_DeclareWar_Budgets(nCivID, false);
                  int theirBudget = this.diplomacyActions_DeclareWar_Budgets(possibleCivs.get(tBest), true);
                  if (ownBudget > theirBudget * GameValues.gvAiDeclareWar.WAR_PREPARATION_MIN_BUDGET_RATIO) {
                     int turns = GameValues.gvAiDeclareWar.WAR_PREPARATION_MIN_TURNS + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_PREPARATION_RANDOM_TURNS);
                     CFG.core.getCiv(nCivID).civGD.civPlans.addNewWarPreps(nCivID, nCivID, possibleCivs.get(tBest), turns);
                     List<Integer> toCall = GameManager.callToArmsListOfCivs(nCivID, possibleCivs.get(tBest));

                     for (int z = 0; z < toCall.size(); z++) {
                        GameManager.sendPrepareForWar(toCall.get(z), nCivID, possibleCivs.get(tBest), turns, nCivID);
                     }
                  } else {
                     List<Integer> possibleToJoin = new ArrayList<>();

                     for (int a = 0; a < CFG.core.getCiv(possibleCivs.get(tBest)).getHatedCivs_BySize(); a++) {
                        if (!CFG.core.getCiv(nCivID).isHatedCiv(CFG.core.getCiv(possibleCivs.get(tBest)).getHatedCiv_By(a))
                           && CFG.core.getCiv(CFG.core.getCiv(possibleCivs.get(tBest)).getHatedCiv_By(a)).getNumOfProvs() > 0) {
                           possibleToJoin.add(CFG.core.getCiv(possibleCivs.get(tBest)).getHatedCiv_By(a));
                        }
                     }

                     for (int z = 0; z < possibleToJoin.size(); z++) {
                        ownBudget += this.diplomacyActions_DeclareWar_Budgets(possibleToJoin.get(z), false);
                     }

                     if (!(ownBudget > theirBudget * GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_MIN_BUDGET_RATIO)) {
                        GameManager.sendNonAggressionProposal(
                           possibleCivs.get(tBest), nCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT
                        );
                     } else {
                        for (int z = 0; z < possibleToJoin.size(); z++) {
                           if (!Objects.equals(possibleCivs.get(tBest), possibleToJoin.get(z))) {
                              TradeRequest_GameData tradeRequest = new TradeRequest_GameData();
                              tradeRequest.iCivLEFT = nCivID;
                              tradeRequest.iCivRIGHT = possibleToJoin.get(z);
                              tradeRequest.listRight.iFormCoalitionAgainst = possibleCivs.get(tBest);
                              tradeRequest.listLEFT.iGold = GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_BRIBE_GOLD_MIN
                                 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_BRIBE_GOLD_RANDOM)
                                 + (int)Math.max(
                                    0.0F,
                                    Math.min(
                                       (float)CFG.core.getCiv(nCivID).getGold(),
                                       CFG.core.getCiv(possibleToJoin.get(z)).getNumberOfUnits()
                                          * (
                                             GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_BRIBE_GOLD_PERC_OF_ARMY_MIN
                                                + CFG.oR.nextInt(GameValues.gvAiDeclareWar.TRADE_RQ_COALITION_BRIBE_GOLD_PERC_OF_ARMY_RANDOM_100) / 100.0F
                                          )
                                    )
                                 );
                              GameManager.sendTradeRequest(possibleToJoin.get(z), nCivID, tradeRequest);
                           }
                        }

                        int turns = GameValues.gvAiDeclareWar.WAR_PREPARATION_MIN_TURNS
                           + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_PREPARATION_RANDOM_TURNS);
                        CFG.core.getCiv(nCivID).civGD.civPlans.addNewWarPreps(nCivID, nCivID, possibleCivs.get(tBest), turns);
                        List<Integer> toCall = GameManager.callToArmsListOfCivs(nCivID, possibleCivs.get(tBest));

                        for (int z = 0; z < toCall.size(); z++) {
                           GameManager.sendPrepareForWar(toCall.get(z), nCivID, possibleCivs.get(tBest), turns, nCivID);
                        }
                     }
                  }
               }

               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + (int)(
                     (
                           GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS
                                 + CFG.core.getCiv(possibleCivs.get(CFG.oR.nextInt(possibleCivs.size()))).getNumOfProvs()
                                 + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS_AFTER_PREPARATION)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
            } else {
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
                  + (int)(
                     (
                           GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                              + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR_2
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  );
            }
         } else {
            CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = GameCalendar.TURNID
               + (int)(
                  (
                        GameValues.gvAiDeclareWar.BASE_WAR_CHECK_DELAY_TURNS + CFG.oR.nextInt(GameValues.gvAiDeclareWar.WAR_CHECK_DELAY_RANDOM_TURNS)
                           + CFG.oR.nextInt(CFG.oAI.NUM_OF_CIVS_IN_THE_GAME + 1) / GameValues.gvAiDeclareWar.WAR_CHECK_CIV_COUNT_RANDOM_DIVISOR
                     )
                     / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
               );
         }
      }
   }

   public final float diplomacyActions_DeclareWar_Score(int nCivID, int onCivID, float modifier_Budget, float modifier_CivsSize, float modifier_Relation) {
      return modifier_Budget
            * (1.0F - Math.min((float)CFG.core.getCiv(onCivID).iBudget / CFG.core.getCiv(nCivID).iBudget, GameValues.gvAiDeclareWar.SCORE_MAX_BUDGET_RATIO))
         + modifier_Relation
            * (1.0F + CFG.core.getCiv(onCivID).civGD.civAggressionLevel / GameValues.gvAiDeclareWar.SCORE_CIV_AGGRESSION_DIVISOR)
            * (1.0F - Math.min(CFG.core.getCivRelationOfCivB(nCivID, onCivID) + 100.0F, 200.0F) / 200.0F);
   }

   public final int diplomacyActions_DeclareWar_Budgets(int nCivID, boolean defensivePacts) {
      int out = CFG.core.getCiv(nCivID).iBudget;
      if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID) {
         out += CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).iBudget;
      }

      for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.iVassalsSize; i++) {
         out += CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID).iBudget;
      }

      if (CFG.core.getCiv(nCivID).getAlliance() > 0) {
         for (int i = 0; i < CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilizationsSize(); i++) {
            if (nCivID != CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(i)
               && nCivID != CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(i)).getPuppetOfCiv()
               && CFG.core.getCiv(nCivID).getPuppetOfCiv() != CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(i)) {
               out += CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(i)).iBudget;
            }
         }
      }

      try {
         if (defensivePacts) {
            for (int i = 1; i < nCivID; i++) {
               if (CFG.core.getDefensivePact(nCivID, i) > 0) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                     out += CFG.core.getCiv(i).iBudget;
                  }
               } else if (CFG.core.getGuarantee(i, nCivID) > 0 && CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  out += CFG.core.getCiv(i).iBudget;
               }
            }

            for (int i = nCivID; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getDefensivePact(nCivID, i) > 0) {
                  if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                     out += CFG.core.getCiv(i).iBudget;
                  }
               } else if (CFG.core.getGuarantee(nCivID, i) > 0 && CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  out += CFG.core.getCiv(i).iBudget;
               }
            }
         }
      } catch (Exception var5) {
      }

      return out;
   }

   public final void diplomacyActions_BuildCivsInRange(int nCivID) {
      if (GameCalendar.TURNID >= CFG.core.getCiv(nCivID).civGD.nextBuildCivsInRange_TurnID) {
         if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0) {
            CFG.core.getCiv(nCivID).civsInRange.clear();
            CFG.core.getCiv(nCivID).civsInRange = this.diplomacyActions_CivsInRange(nCivID);
            if (!CFG.core.getCiv(nCivID).civsInRange.isEmpty()) {
               CFG.core.getCiv(nCivID).civGD.nextBuildCivsInRange_TurnID = GameCalendar.TURNID
                  + GameValues.gvAiCivsInRange.REBUILD_CIVS_IN_RANGE_AFTER_X_TURNS_EMPTY
                  + CFG.oR.nextInt(GameValues.gvAiCivsInRange.REBUILD_CIVS_IN_RANGE_AFTER_X_TURNS_RANDOM_EMPTY);
            } else {
               int var10001 = GameCalendar.TURNID + GameValues.gvAiCivsInRange.REBUILD_CIVS_IN_RANGE_AFTER_X_TURNS;
               CFG.core.getCiv(nCivID).civGD.nextBuildCivsInRange_TurnID = var10001
                  + CFG.oR.nextInt(Math.max(GameValues.gvAiCivsInRange.REBUILD_CIVS_IN_RANGE_AFTER_X_TURNS_RANDOM, CFG.core.getCivsSize() / 4));
            }
         } else {
            CFG.core.getCiv(nCivID).civGD.nextBuildCivsInRange_TurnID = GameCalendar.TURNID
               + GameValues.gvAiCivsInRange.REBUILD_CIVS_IN_RANGE_AFTER_X_TURNS_NO_CAPITAL
               + CFG.oR.nextInt(GameValues.gvAiCivsInRange.REBUILD_CIVS_IN_RANGE_AFTER_X_TURNS_NO_CAPITAL_RANDOM);
         }
      }
   }

   public final void diplomacyActions_Ally(int nCivID) {
      if (CFG.core.getCiv(nCivID).civGD.resumeAllianceCheckAtTurnID <= GameCalendar.TURNID) {
         this.diplomacyActions_Union(nCivID);
         if (CFG.core.getCiv(nCivID).getPuppetOfCiv() == nCivID
            && (CFG.MAX_PROVINCES_FOR_ALLIANCE_PROPOSAL == 0 || CFG.core.getCiv(nCivID).getNumOfProvs() < CFG.MAX_PROVINCES_FOR_ALLIANCE_PROPOSAL)
            && CFG.core.getCiv(nCivID).getAlliance() == 0
            && CFG.oR.nextInt(100) < CFG.PROPOSE_ALLIANCE_CHANCE_100
            && CFG.core.getCiv(nCivID).getFriendlyCivsSize() > 0) {
            List<Integer> possibleCivs = new ArrayList<>();

            for (int a = 0; a < CFG.core.getCiv(nCivID).getFriendlyCivsSize(); a++) {
               if (CFG.core.getCiv(CFG.core.getCiv(nCivID).getFriendlyCiv(a).iCivID).getPuppetOfCiv() == CFG.core.getCiv(nCivID).getFriendlyCiv(a).iCivID
                  && !CFG.core.getCiv(CFG.core.getCiv(nCivID).getFriendlyCiv(a).iCivID).isAtWarC()
                  && CFG.core.getCiv(CFG.core.getCiv(nCivID).getFriendlyCiv(a).iCivID).getCapitalProvID() >= 0
                  && CFG.core.getCiv(CFG.core.getCiv(nCivID).getFriendlyCiv(a).iCivID).getAlliance() == 0) {
                  possibleCivs.add(CFG.core.getCiv(nCivID).getFriendlyCiv(a).iCivID);
               }
            }

            if (!possibleCivs.isEmpty()) {
               if (CFG.oR.nextInt(100) < GameValues.gvAiDiplomacy.ALLY_CHOOSE_RANDOM_CHANCE_100) {
                  int tRandCiv = CFG.oR.nextInt(CFG.core.getCiv(nCivID).getFriendlyCivsSize());
                  if (CFG.core.getCiv(CFG.core.getCiv(nCivID).getFriendlyCiv(tRandCiv).iCivID).getPuppetOfCiv()
                        == CFG.core.getCiv(nCivID).getFriendlyCiv(tRandCiv).iCivID
                     && CFG.core.getCiv(CFG.core.getCiv(nCivID).getFriendlyCiv(tRandCiv).iCivID).getAlliance() == 0) {
                     GameManager.sendAllianceProposal(CFG.core.getCiv(nCivID).getFriendlyCiv(tRandCiv).iCivID, nCivID);
                     GameManager.improveRelation(nCivID, CFG.core.getCiv(nCivID).getFriendlyCiv(tRandCiv).iCivID);
                  }
               } else {
                  List<Float> distance = new ArrayList<>();

                  for (int a = 0; a < possibleCivs.size(); a++) {
                     distance.add(
                        Distance.getDistanceFromAToB_PercOfMax(
                           CFG.core.getCiv(nCivID).getCapitalProvID(), CFG.core.getCiv(possibleCivs.get(a)).getCapitalProvID()
                        )
                     );
                  }

                  int bestID = 0;

                  for (int a = 1; a < possibleCivs.size(); a++) {
                     if (distance.get(bestID) > distance.get(a)) {
                        bestID = a;
                     }
                  }

                  int bestCivID = possibleCivs.get(bestID);
                  if (CFG.core.getCiv(bestCivID).getPuppetOfCiv() == bestCivID && CFG.core.getCiv(bestCivID).getAlliance() == 0) {
                     GameManager.sendAllianceProposal(bestCivID, nCivID);
                     GameManager.improveRelation(nCivID, bestCivID);
                  }
               }
            }
         }

         CFG.core.getCiv(nCivID).civGD.resumeAllianceCheckAtTurnID = GameCalendar.TURNID
            + GameValues.gvAiAlliance.NEXT_ALLIANCE_CHECK_TURN_ID
            + CFG.oR.nextInt(GameValues.gvAiAlliance.NEXT_ALLIANCE_CHECK_TURN_ID_RANDOM);
      }
   }

   public final void diplomacyActions_Union(int nCivID) {
      if (CFG.AI_UNIONS_ENABLED
         && CFG.core.getCiv(nCivID).getPuppetOfCiv() == nCivID
         && CFG.core.getCiv(nCivID).getAlliance() > 0
         && CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilizationsSize() == 2) {
         int allyCivID = -1;

         for (int a = 0; a < CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilizationsSize(); a++) {
            if (nCivID != CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(a)) {
               allyCivID = CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(a);
               break;
            }
         }

         if (!GameValues.gvAiDiplomacy.ENABLE_AI_UNIONS_DIFFERENT_RELIGION
            && CFG.core.getCiv(nCivID).getReligionID() != CFG.core.getCiv(allyCivID).getReligionID()) {
            return;
         }

         if (allyCivID > 0 && CFG.core.getCiv(allyCivID).getPuppetOfCiv() == allyCivID) {
            if (CFG.core.getCivRelationOfCivB(nCivID, allyCivID) > GameValues.gvAiDiplomacy.UNION_ALLY_MIN_RELATION) {
               GameManager.sendUnionProposal(allyCivID, nCivID);
            } else {
               GameManager.improveRelation(nCivID, allyCivID);
               CFG.core.getCiv(nCivID).getCivDiploGD().addImproveRelations(nCivID, allyCivID, GameValues.gvRelationImprove.IMPROVE_RELATIONS_MAX_NUM_OF_TURNS);
               if (!CFG.core.getCiv(allyCivID).getIsPlayer()) {
                  CFG.core
                     .getCiv(allyCivID)
                     .getCivDiploGD()
                     .addImproveRelations(allyCivID, nCivID, GameValues.gvRelationImprove.IMPROVE_RELATIONS_MAX_NUM_OF_TURNS);
               }
            }
         }
      }
   }

   public final void diplomacyActions_FindFriendlyCivs(int nCivID) {
      this.diplomacyActions_InfluencedCiv_Update(nCivID);
      if (GameCalendar.TURNID >= CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID) {
         try {
            if (CFG.core.getCiv(nCivID).civGD.iVassalsSize > 0) {
               for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.iVassalsSize; i++) {
                  if (CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID).getRelationD(nCivID) < 0.0F
                     && !CFG.core.getCiv(nCivID).getCivDiploGD().getIsImprovingRelations(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID)) {
                     Civilization_Diplomacy_GameData var10000 = CFG.core.getCiv(nCivID).getCivDiploGD();
                     float var10003 = GameValues.gvRelationImprove.IMPROVE_RELATIONS_MAX_NUM_OF_TURNS;
                     var10000.addImproveRelations(
                        nCivID,
                        CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID,
                        (int)Math.min(
                           var10003,
                           Math.max(
                                 GameValues.gvRelationImprove.IMPROVE_RELATIONS_WITH_VASSAL_TURNS_MIN,
                                 GameValues.gvRelationImprove.IMPROVE_RELATIONS_WITH_VASSAL_TURNSLIMIT
                                    - CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID).getRelationD(nCivID)
                              )
                              / GameValues.gvRelationImprove.IMPROVE_RELATIONS_BASE
                        )
                     );
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         int numOfCivsToAdd = Math.min(CFG.oAI.MIN_NUM_OF_RIVALS, CFG.core.getCiv(nCivID).getNumOfProvs())
            - CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWithSize;
         if (numOfCivsToAdd > 0) {
            if (CFG.gameAction.getUpdateCivsDiploPoints(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
               <= GameValues.gvRelationImprove.COST_OFFER_IMPROVE_RELATIONS_DIPLOMACY_POINTS / 2) {
               CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID = GameCalendar.TURNID
                  + GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS
                  + CFG.oR.nextInt(GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS_RANDOM);
            } else if (!CFG.core.getCiv(nCivID).civsInRange.isEmpty()) {
               List<AI_CivsInRange> possibleCivs = new ArrayList<>();

               for (int i = CFG.core.getCiv(nCivID).civsInRange.size() - 1; i >= 0; i--) {
                  possibleCivs.add(CFG.core.getCiv(nCivID).civsInRange.get(i));
               }

               for (int i = possibleCivs.size() - 1; i >= 0; i--) {
                  if (diplomacyActions_RivalCiv_IsRival(nCivID, possibleCivs.get(i).iCivID)) {
                     possibleCivs.remove(i);
                  } else if (this.diplomacyActions_IsInfluenced(nCivID, possibleCivs.get(i).iCivID)) {
                     possibleCivs.remove(i);
                  } else if (this.diplomacyActions_IsInfluenced(possibleCivs.get(i).iCivID, nCivID)
                     && CFG.oR.nextInt(100) < GameValues.gvAiRelations.IMPROVE_RELATIONS_SKIP_IF_CIV_IMPROVES_RELATIONS_CHANCE_100) {
                     possibleCivs.remove(i);
                  } else if (CFG.core.getCivRelationOfCivB(nCivID, possibleCivs.get(i).iCivID)
                        > GameValues.gvAiRelations.IMPROVE_RELATIONS_SKIP_IF_RELATIONS_OVER
                     || CFG.core.getCivRelationOfCivB(possibleCivs.get(i).iCivID, nCivID) > GameValues.gvAiRelations.IMPROVE_RELATIONS_SKIP_IF_RELATIONS_OVER) {
                     possibleCivs.remove(i);
                  }
               }

               if (possibleCivs.isEmpty()) {
                  CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID = GameCalendar.TURNID
                     + GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS
                     + CFG.oR.nextInt(GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS_RANDOM);
               } else {
                  List<Float> lScores = new ArrayList<>();
                  List<Integer> tempD = new ArrayList<>();
                  float modifier_Budget = GameValues.gvAiRelations.IMPROVE_RELATIONS_BASE_BUDGET_MODIFIER
                     + CFG.oR.nextInt(GameValues.gvAiRelations.IMPROVE_RELATIONS_BUDGET_MODIFIER_RANDOM_RANGE_1000) / 1000.0F;
                  float modifier_CivsSize = GameValues.gvAiRelations.IMPROVE_RELATIONS_BASE_CIV_SIZE_MODIFIER
                     + CFG.oR.nextInt(GameValues.gvAiRelations.IMPROVE_RELATIONS_CIV_SIZE_RANDOM_RANGE_1000) / 1000.0F;
                  float modifier_Range = GameValues.gvAiRelations.IMPROVE_RELATIONS_BASE_RANGE_MODIFIER
                     + GameValues.gvAiRelations.IMPROVE_RELATIONS_RANGE_RANK_SCALING * ((float)CFG.core.getCiv(nCivID).getRankPos() / CFG.core.getCivsSize());
                  int civBudget = (int)(
                     CFG.core.getCiv(nCivID).iBudget
                        * (
                           GameValues.gvAiRelations.IMPROVE_RELATIONS_BASE_BUDGET_SCALE
                              + CFG.oR.nextInt(GameValues.gvAiRelations.IMPROVE_RELATIONS_BUDGET_SCALE_RANDOM_RANGE_100) / 100.0F
                        )
                  );
                  int i = 0;

                  for (int iSize = possibleCivs.size(); i < iSize; i++) {
                     lScores.add(this.diplomacyActions_FriendlyCiv_Score(civBudget, nCivID, possibleCivs.get(i), modifier_Budget, modifier_CivsSize));
                     tempD.add(i);
                  }

                  float tempDis = CFG.gameAges.getAge_FogOfWarDiscovery_MetProvinces(GameCalendar.CURRENT_AGEID);

                  for (int ix = possibleCivs.size() - 1; ix >= 0; ix--) {
                     lScores.set(
                        ix,
                        CFG.oR.nextInt(GameValues.gvAiRelations.IMPROVE_RELATIONS_SCORE_RANDOM_RANGE_100) / 100.0F
                           + lScores.get(ix)
                              * (
                                 1.0F
                                    - modifier_Range
                                       * possibleCivs.get(ix).fDistance
                                       / (
                                          (tempDis + tempDis * GameValues.gvAiRelations.IMPROVE_RELATIONS_DISTANCE_MULTIPLIER)
                                             * CFG.core.getCiv(nCivID).getTechLevel()
                                       )
                                    + GameValues.gvAiRelations.IMPROVE_RELATIONS_RELATIONS_MODIFIER
                                       * (Math.min(CFG.core.getCivRelationOfCivB(nCivID, possibleCivs.get(ix).iCivID), 0.0F) / 100.0F)
                              )
                     );
                  }

                  List<Integer> sortedIDs = new ArrayList<>();

                  while (!tempD.isEmpty() && sortedIDs.size() < numOfCivsToAdd) {
                     int tBest = 0;

                     for (int ix = tempD.size() - 1; ix > 0; ix--) {
                        if (lScores.get(tempD.get(ix)) > lScores.get(tempD.get(tBest))) {
                           tBest = ix;
                        }
                     }

                     sortedIDs.add(tempD.get(tBest));
                     tempD.remove(tBest);
                  }

                  int maxCivsInThisTurn = Math.min(1 + CFG.oR.nextInt(2), numOfCivsToAdd);

                  for (int ix = 0; ix < possibleCivs.size() && ix < maxCivsInThisTurn; ix++) {
                     int improveRelationsToValue = GameValues.gvAiRelations.IMPROVE_RELATIONS_MIN_VALUE
                        + CFG.oR.nextInt(GameValues.gvAiRelations.IMPROVE_RELATIONS_RANDOM);
                     Civilization_Diplomacy_GameData var24 = CFG.core.getCiv(nCivID).getCivDiploGD();
                     float var25 = GameValues.gvRelationImprove.IMPROVE_RELATIONS_MAX_NUM_OF_TURNS;
                     var24.addImproveRelations(
                        nCivID,
                        possibleCivs.get(sortedIDs.get(ix)).iCivID,
                        (int)Math.min(
                           var25,
                           Math.max(10.0F, improveRelationsToValue - CFG.core.getCiv(possibleCivs.get(sortedIDs.get(ix)).iCivID).getRelationD(nCivID))
                              / GameValues.gvRelationImprove.IMPROVE_RELATIONS_BASE
                        )
                     );
                     CFG.core
                        .getCiv(nCivID)
                        .civGD
                        .civsToImproveRelationsWith
                        .add(
                           new AI_ImproveRelations(
                              possibleCivs.get(sortedIDs.get(ix)).iCivID,
                              improveRelationsToValue,
                              GameCalendar.TURNID
                                 + GameValues.gvAiRelations.IMPROVE_RELATIONS_MIN_NUM_OF_TURNS
                                 + CFG.oR.nextInt(GameValues.gvAiRelations.IMPROVE_RELATIONS_MIN_NUM_OF_TURNS_RANDOM)
                           )
                        );
                     numOfCivsToAdd--;
                  }

                  CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWithSize = CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWith.size();
                  if (numOfCivsToAdd <= 0) {
                     CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID = GameCalendar.TURNID
                        + GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS
                        + CFG.oR.nextInt(GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS_RANDOM);
                  } else if (possibleCivs.size() - maxCivsInThisTurn
                     > Math.min(CFG.oAI.MIN_NUM_OF_RIVALS, CFG.core.getCiv(nCivID).getNumOfProvs())
                        - CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWithSize) {
                     CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID = GameCalendar.TURNID
                        + GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS
                        + CFG.oR.nextInt(GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS_RANDOM);
                  }
               }

               CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID = GameCalendar.TURNID
                  + GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS
                  + CFG.oR.nextInt(GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS_RANDOM);
            } else {
               CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID = GameCalendar.TURNID
                  + GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS
                  + CFG.oR.nextInt(GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS_RANDOM);
            }
         } else {
            CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID = GameCalendar.TURNID
               + GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS
               + CFG.oR.nextInt(GameValues.gvAiRelations.RESUME_LOOKING_FOR_FRIENDS_AFTER_X_TURNS_RANDOM);
         }
      }
   }

   public final float diplomacyActions_FriendlyCiv_Score(int civBudget, int nCivID, AI_CivsInRange withCiv, float modifier_Budget, float modifier_CivsSize) {
      return modifier_Budget * Math.min(civBudget, CFG.core.getCiv(withCiv.iCivID).iBudget) / Math.max(civBudget, CFG.core.getCiv(withCiv.iCivID).iBudget)
         + modifier_CivsSize
            * Math.min(CFG.core.getCiv(nCivID).getNumOfProvs(), CFG.core.getCiv(withCiv.iCivID).getNumOfProvs())
            / Math.max(CFG.core.getCiv(nCivID).getNumOfProvs(), CFG.core.getCiv(withCiv.iCivID).getNumOfProvs())
            * (this.isRivalOfMyRival(nCivID, withCiv.iCivID) ? GameValues.gvAiRelations.IMPROVE_RELATIONS_SCORE_RIVAL_OF_RIVAL_BONUS : 1.0F)
            * (
               CFG.core.getCivRelationOfCivB(nCivID, withCiv.iCivID) > GameValues.gvAiRelations.IMPROVE_RELATIONS_SCORE_RELATION_THRESHOLD
                  ? GameValues.gvAiRelations.IMPROVE_RELATIONS_SCORE_HIGH_RELATION_PENALTY
                  : 1.0F
            );
   }

   public final boolean isRivalOfMyRival(int nCivID, int withCiv) {
      for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.civRivalsSize; i++) {
         if (diplomacyActions_RivalCiv_IsRival(CFG.core.getCiv(nCivID).civGD.civRivals.get(i).iCivID, withCiv)) {
            return true;
         }
      }

      return false;
   }

   public final void diplomacyActions_RivalCiv_New(int nCivID) {
      if (GameCalendar.TURNID >= CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID) {
         int numOfCivsToAdd = Math.min(CFG.oAI.MIN_NUM_OF_RIVALS, CFG.core.getCiv(nCivID).getNumOfProvs()) - CFG.core.getCiv(nCivID).civGD.civRivalsSize;
         if (numOfCivsToAdd > 0) {
            try {
               List<Integer> rivals = RivalsManager.buildRivals(nCivID, GameValues.gvAiRivals.NUM_OF_RIVALS_TO_CHOOSE_FROM);
               List<Float> score = RivalsManager.chooseRivals_BuildScore(nCivID, rivals);
               int rivalsSize = rivals.size();

               for (int a = 0; a < numOfCivsToAdd && !rivals.isEmpty(); a++) {
                  int bestID = 0;

                  for (int i = 1; i < rivalsSize; i++) {
                     if (score.get(bestID) > score.get(i)) {
                        bestID = i;
                     }
                  }

                  int turns = GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MIN
                     + CFG.oR
                        .nextInt(
                           GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MAX - GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MIN
                        );
                  GameManager.decreaseRelation(nCivID, rivals.get(bestID), turns);
                  if (CFG.oR.nextInt(1000) < GameValues.gvAiDiplomacy.ADD_RIVAL_IMPOSE_SANCTIONS_CHANCE_1000) {
                     GameManager.imposeSanctions(
                        nCivID,
                        rivals.get(bestID),
                        GameValues.gvSanctions.SANCTIONS_MIN_TURNS
                           + CFG.oR.nextInt(Math.max(1, GameValues.gvSanctions.SANCTIONS_MAX_TURNS - GameValues.gvSanctions.SANCTIONS_MIN_TURNS))
                     );
                  }

                  CFG.core
                     .getCiv(nCivID)
                     .civGD
                     .civRivals
                     .add(
                        new AI_Rival(
                           rivals.get(bestID),
                           GameCalendar.TURNID
                              + GameValues.gvAiRivals.END_OF_RIVALRY_AFTER_EXTRA_TURNS_BASE
                              + CFG.oR.nextInt(GameValues.gvAiRivals.END_OF_RIVALRY_AFTER_EXTRA_TURNS_RANDOM)
                        )
                     );
                  CFG.core.getCiv(nCivID).civGD.civRivalsSize = CFG.core.getCiv(nCivID).civGD.civRivals.size();
                  if (CFG.core.getCiv(rivals.get(bestID)).getIsPlayer()) {
                     CFG.core.getCiv(rivals.get(bestID)).getCivDiploGD().messageBox.addMessage(new Message_Rivals(nCivID));
                  }

                  rivals.remove(bestID);
                  score.remove(bestID);
                  rivalsSize = rivals.size();
               }

               rivals.clear();
               score.clear();
               CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID
                  + GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID
                  + CFG.oR.nextInt(GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID_RANDOM);
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
               CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID
                  + GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID
                  + CFG.oR.nextInt(GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID_RANDOM);
            }
         } else {
            CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID
               + GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID
               + CFG.oR.nextInt(GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID_RANDOM);
         }
      }
   }

   public final void diplomacyActions_RivalCiv(int nCivID) {
      if (GameCalendar.TURNID >= CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID) {
         int numOfCivsToAdd = Math.min(CFG.oAI.MIN_NUM_OF_RIVALS, CFG.core.getCiv(nCivID).getNumOfProvs()) - CFG.core.getCiv(nCivID).civGD.civRivalsSize;
         if (numOfCivsToAdd > 0) {
            if (!CFG.core.getCiv(nCivID).civsInRange.isEmpty()) {
               List<AI_CivsInRange> possibleCivs = new ArrayList<>();

               for (int i = CFG.core.getCiv(nCivID).civsInRange.size() - 1; i >= 0; i--) {
                  possibleCivs.add(CFG.core.getCiv(nCivID).civsInRange.get(i));
               }

               for (int i = possibleCivs.size() - 1; i >= 0; i--) {
                  if (diplomacyActions_RivalCiv_IsRival(nCivID, possibleCivs.get(i).iCivID)) {
                     possibleCivs.remove(i);
                  } else if (this.diplomacyActions_IsInfluenced(nCivID, possibleCivs.get(i).iCivID)) {
                     possibleCivs.remove(i);
                  }
               }

               if (!possibleCivs.isEmpty()) {
                  List<Float> lScores = new ArrayList<>();
                  List<Integer> tempD = new ArrayList<>();
                  float modifier_Budget = GameValues.gvAiRivals.OLD_RIVALS_BUDGET_MODIFIER
                     + CFG.oR.nextInt(GameValues.gvAiRivals.OLD_RIVALS_BUDGET_MODIFIER_RANDOM_1000) / 1000.0F;
                  float modifier_CivsSize = GameValues.gvAiRivals.OLD_RIVALS_CIV_SIZE_MODIFIER
                     + CFG.oR.nextInt(GameValues.gvAiRivals.OLD_RIVALS_CIV_SIZE_MODIFIER_RANDOM_1000) / 1000.0F;
                  float modifier_Range = GameValues.gvAiRivals.OLD_RIVALS_DISTANCE_MODIFIER
                     + GameValues.gvAiRivals.OLD_RIVALS_DISTANCE_RANK_MODIFIER * ((float)CFG.core.getCiv(nCivID).getRankPos() / CFG.core.getCivsSize());
                  int civBudget = 0;
                  if (CFG.core.getCiv(nCivID).getNumOfProvs() >= GameValues.gvAiRivals.OLD_RIVALS_BUDGET_MODIFIER_2_SMALL_CIV_PROVINCES_BELOW
                     && CFG.core.getCiv(nCivID).iLeague <= 6) {
                     civBudget = (int)(
                        CFG.core.getCiv(nCivID).iBudget
                           * (
                              GameValues.gvAiRivals.OLD_RIVALS_BUDGET_MODIFIER_2
                                 + CFG.oR.nextInt(GameValues.gvAiRivals.OLD_RIVALS_BUDGET_MODIFIER_2_RANDOM_100) / 100.0F
                           )
                     );
                  } else {
                     civBudget = (int)(
                        CFG.core.getCiv(nCivID).iBudget
                           * (
                              GameValues.gvAiRivals.OLD_RIVALS_BUDGET_MODIFIER_2_SMALL_CIV
                                 + CFG.oR.nextInt(GameValues.gvAiRivals.OLD_RIVALS_BUDGET_MODIFIER_2_SMALL_CIV_RANDOM_100) / 100.0F
                           )
                     );
                  }

                  int i = 0;

                  for (int iSize = possibleCivs.size(); i < iSize; i++) {
                     lScores.add(this.diplomacyActions_RivalCiv_Score(civBudget, nCivID, possibleCivs.get(i), modifier_Budget, modifier_CivsSize));
                     tempD.add(i);
                  }

                  float tempDis = CFG.gameAges.getAge_FogOfWarDiscovery_MetProvinces(GameCalendar.CURRENT_AGEID);

                  for (int ix = possibleCivs.size() - 1; ix >= 0; ix--) {
                     lScores.set(
                        ix,
                        lScores.get(ix)
                           * (
                              1.0F
                                 + (
                                       -modifier_Range
                                          + (
                                                GameValues.gvAiRivals.OLD_RIVALS_RANGE_AGGRESSION_BASE
                                                   + CFG.oR.nextInt(GameValues.gvAiRivals.OLD_RIVALS_RANGE_AGGRESSION_RANDOM_100) / 100.0F
                                             )
                                             * CFG.core.getCiv(possibleCivs.get(ix).iCivID).civGD.civAggressionLevel
                                    )
                                    * possibleCivs.get(ix).fDistance
                                    / ((tempDis + tempDis * GameValues.gvAiRivals.OLD_RIVALS_DISTANCE_BONUS) * CFG.core.getCiv(nCivID).getTechLevel())
                                 + GameValues.gvAiRivals.OLD_RIVALS_RELATIONS_MODIFIER
                                    * (Math.min(CFG.core.getCivRelationOfCivB(nCivID, possibleCivs.get(ix).iCivID), 0.0F) / 100.0F)
                           )
                     );
                  }

                  List<Integer> sortedIDs = new ArrayList<>();

                  while (!tempD.isEmpty() && sortedIDs.size() < numOfCivsToAdd) {
                     int tBest = 0;

                     for (int ix = tempD.size() - 1; ix > 0; ix--) {
                        if (lScores.get(tempD.get(ix)) > lScores.get(tempD.get(tBest))) {
                           tBest = ix;
                        }
                     }

                     sortedIDs.add(tempD.get(tBest));
                     tempD.remove(tBest);
                  }

                  int maxCivsInThisTurn = Math.min(CFG.oAI.MIN_NUM_OF_RIVALS + CFG.oR.nextInt(3), numOfCivsToAdd);

                  for (int ix = 0; ix < possibleCivs.size() && ix < maxCivsInThisTurn; ix++) {
                     int turns = GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MIN
                        + CFG.oR
                           .nextInt(
                              GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MAX - GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MIN
                           );
                     GameManager.decreaseRelation(nCivID, possibleCivs.get(sortedIDs.get(ix)).iCivID, turns);
                     CFG.core
                        .getCiv(nCivID)
                        .civGD
                        .civRivals
                        .add(
                           new AI_Rival(
                              possibleCivs.get(sortedIDs.get(ix)).iCivID,
                              GameCalendar.TURNID
                                 + GameValues.gvAiRivals.END_OF_RIVALRY_AFTER_EXTRA_TURNS_BASE
                                 + CFG.oR.nextInt(GameValues.gvAiRivals.END_OF_RIVALRY_AFTER_EXTRA_TURNS_RANDOM)
                           )
                        );
                     if (CFG.core.getCiv(possibleCivs.get(sortedIDs.get(ix)).iCivID).getIsPlayer()) {
                        CFG.core.getCiv(possibleCivs.get(sortedIDs.get(ix)).iCivID).getCivDiploGD().messageBox.addMessage(new Message_Rivals(nCivID));
                     }

                     numOfCivsToAdd--;
                  }

                  CFG.core.getCiv(nCivID).civGD.civRivalsSize = CFG.core.getCiv(nCivID).civGD.civRivals.size();
                  if (numOfCivsToAdd <= 0) {
                     CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID
                        + GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID
                        + CFG.oR.nextInt(GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID_RANDOM);
                  } else if (possibleCivs.size() - maxCivsInThisTurn
                     > Math.min(CFG.oAI.MIN_NUM_OF_RIVALS, CFG.core.getCiv(nCivID).getNumOfProvs()) - CFG.core.getCiv(nCivID).civGD.civRivalsSize) {
                     CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID
                        + GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID
                        + CFG.oR.nextInt(GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID_RANDOM);
                  }
               } else {
                  CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID
                     + GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID
                     + CFG.oR.nextInt(GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID_RANDOM);
               }
            } else {
               CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID
                  + GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID
                  + CFG.oR.nextInt(GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID_RANDOM);
            }
         } else {
            CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID
               + GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID
               + CFG.oR.nextInt(GameValues.gvAiRivals.RESUME_LOOKING_FOR_ENEMY_AT_TURN_ID_RANDOM);
         }
      }
   }

   public static final boolean diplomacyActions_RivalCiv_IsRival(int nCivID, int nRivalID) {
      for (int z = 0; z < CFG.core.getCiv(nCivID).civGD.civRivalsSize; z++) {
         if (CFG.core.getCiv(nCivID).civGD.civRivals.get(z).iCivID == nRivalID) {
            return true;
         }
      }

      return false;
   }

   public final boolean diplomacyActions_IsInfluenced(int nCivID, int nInfluenced) {
      for (int z = 0; z < CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWithSize; z++) {
         if (CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWith.get(z).iCivID == nInfluenced) {
            return true;
         }
      }

      return false;
   }

   public static void diplomacyActions_RivalCiv_Update() {
      for (int i = 1 + GameCalendar.TURNID % GameValues.gvAiRivals.UPDATE_RIVALRY_END_EVERY_X_TURNS;
         i < CFG.core.getCivsSize();
         i += GameValues.gvAiRivals.UPDATE_RIVALRY_END_EVERY_X_TURNS
      ) {
         diplomacyActions_RivalCiv_Update(i);
      }
   }

   public static void diplomacyActions_RivalCiv_Update(int nCivID) {
      for (int z = CFG.core.getCiv(nCivID).civGD.civRivalsSize - 1; z >= 0; z--) {
         if (CFG.core.getCiv(nCivID).civGD.civRivals.get(z).iUntilTurnID <= GameCalendar.TURNID) {
            CFG.core.getCiv(nCivID).civGD.civRivals.remove(z);
            CFG.core.getCiv(nCivID).civGD.civRivalsSize = CFG.core.getCiv(nCivID).civGD.civRivals.size();
            CFG.core.getCiv(nCivID).civGD.resumeLookingForRivalAtTurnID = GameCalendar.TURNID;
         }
      }
   }

   public final void diplomacyActions_InfluencedCiv_Update(int nCivID) {
      for (int z = CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWithSize - 1; z >= 0; z--) {
         if (CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWith.get(z).iUntilTurnID <= GameCalendar.TURNID) {
            CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWith.remove(z);
            CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWithSize = CFG.core.getCiv(nCivID).civGD.civsToImproveRelationsWith.size();
            CFG.core.getCiv(nCivID).civGD.resumeLookingForFriendsAtTurnID = GameCalendar.TURNID;
         }
      }
   }

   public final float diplomacyActions_RivalCiv_Score(int civBudget, int nCivID, AI_CivsInRange withCiv, float modifier_Budget, float modifier_CivsSize) {
      return modifier_Budget * Math.min(civBudget, CFG.core.getCiv(withCiv.iCivID).iBudget) / Math.max(civBudget, CFG.core.getCiv(withCiv.iCivID).iBudget)
         + modifier_CivsSize
            * Math.min(CFG.core.getCiv(nCivID).getNumOfProvs(), CFG.core.getCiv(withCiv.iCivID).getNumOfProvs())
            / Math.max(CFG.core.getCiv(nCivID).getNumOfProvs(), CFG.core.getCiv(withCiv.iCivID).getNumOfProvs());
   }

   public final List<AI_CivsInRange> diplomacyActions_CivsInRange(int nCivID) {
      List<AI_CivsInRange> possibleCivs = new ArrayList<>();
      float tDistanceBetweenCivs = 1.0F;
      float tempDis = CFG.gameAges.getAge_FogOfWarDiscovery_MetProvinces(GameCalendar.CURRENT_AGEID);

      for (int i = 1; i < nCivID; i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getCapitalProvID() > 0) {
            tDistanceBetweenCivs = Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(nCivID).getCapitalProvID(), CFG.core.getCiv(i).getCapitalProvID());
            if (tDistanceBetweenCivs * GameValues.gvAiCivsInRange.CIVS_IN_RANGE_DISTANCE_MODIFIER
               < (tempDis + tempDis * GameValues.gvAiCivsInRange.CIVS_IN_RANGE_DISTANCE_EXTRA_MODIFIER) * CFG.core.getCiv(nCivID).getTechLevel()) {
               possibleCivs.add(new AI_CivsInRange(i, tDistanceBetweenCivs));
            }
         }
      }

      for (int i = nCivID + 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getCapitalProvID() > 0) {
            tDistanceBetweenCivs = Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(nCivID).getCapitalProvID(), CFG.core.getCiv(i).getCapitalProvID());
            if (tDistanceBetweenCivs * GameValues.gvAiCivsInRange.CIVS_IN_RANGE_DISTANCE_MODIFIER
               < (tempDis + tempDis * GameValues.gvAiCivsInRange.CIVS_IN_RANGE_DISTANCE_EXTRA_MODIFIER) * CFG.core.getCiv(nCivID).getTechLevel()) {
               possibleCivs.add(new AI_CivsInRange(i, tDistanceBetweenCivs));
            }
         }
      }

      return possibleCivs;
   }

   public final void colonizeProvinces(int nCivID) {
      if (GameCalendar.getColonizationOfWastelandIsEnabled() || GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES) {
         boolean isColonizing = false;

         for (int k = CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
            if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.COLONIZE_PROVINCE) {
               isColonizing = true;
               if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).canMakeAction(nCivID, 0)) {
                  if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).action(nCivID)) {
                     CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.remove(k);
                     CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID = Math.max(
                        GameCalendar.TURNID
                           + GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_IN_PROGRESS
                           + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_IN_PROGRESS_RANDOM),
                        CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID
                     );
                  } else if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).iObsolete <= 0) {
                     CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.remove(k);
                     CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID = Math.max(
                        GameCalendar.TURNID
                           + GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_IN_PROGRESS
                           + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_IN_PROGRESS_RANDOM),
                        CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID
                     );
                  }
               }
            }
         }

         if (isColonizing) {
            return;
         }

         CFG.core.getCiv(nCivID).civGD.iLockTreasury = 1;
         if (CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID > GameCalendar.TURNID) {
            return;
         }

         if (!GameCalendar.getCanColonize_TechLevel(nCivID)
            && CFG.core.getCiv(nCivID).getTechLevel() / GameCalendar.COLONIZATION_TECH_LEVEL
               < 1.0F
                  - GameValues.gvAiColonization.TECH_GAP_REDUCTION_FACTOR
                     * Math.min(
                        CFG.oAI.iNumOfColonizedProvcs
                           / Math.min(
                              GameValues.gvAiColonization.BASE_COLONIZATION_DIVISOR
                                 + Math.min(
                                    (CFG.core.getCiv(nCivID).getRankPos() - 1) * GameValues.gvAiColonization.RANK_COLONIZATION_MULTIPLIER,
                                    GameValues.gvAiColonization.MAX_RANK_COLONIZATION_BONUS
                                 ),
                              CFG.core.getProvinSize() * GameValues.gvAiColonization.PROVINCE_SCALING_FACTOR
                           ),
                        1.0F
                     )) {
            CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID = Math.max(
               GameCalendar.TURNID
                  + GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_INSUFFICIENT_TECH
                  + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_INSUFFICIENT_TECH_RANDOM),
               CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID
            );
            return;
         }

         if (CFG.core.getCiv(nCivID).iBudget < 1) {
            CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID = Math.max(
               GameCalendar.TURNID
                  + GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_INSUFFICIENT_GOLD
                  + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_INSUFFICIENT_GOLD_RANDOM),
               CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID
            );
            return;
         }

         if ((float)GameManager.getColonizeCost_AI(nCivID) / CFG.core.getCiv(nCivID).iBudget
            > GameValues.gvAiColonization.MAX_COLONIZATION_COST_TO_BUDGET_RATIO) {
            CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID = Math.max(
               GameCalendar.TURNID
                  + GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_TURNS_TOO_EXPENSIVE
                  + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_TURNS_TOO_EXPENSIVE_RANDOM),
               CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID
            );
            return;
         }

         if (CFG.core.getCiv(nCivID).getRankPos()
            < Math.max(
               CFG.core.getCivsSize() * GameValues.gvAiColonization.CAN_COLONIZE_TOP_CIVS_PERCENT, GameValues.gvAiColonization.CAN_COLONIZE_TOP_CIVS_LIMIT
            )) {
            try {
               if (CFG.core.getCiv(nCivID).isAtWarC()) {
                  CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID = Math.max(
                     GameCalendar.TURNID
                        + GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AT_WAR
                        + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AT_WAR_RANDOM),
                     CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID
                  );
                  return;
               }

               int numOfProvincesAbleToColonize = 0;
               if (GameCalendar.getColonizationOfWastelandIsEnabled()) {
                  numOfProvincesAbleToColonize += CFG.oAI.lWastelandProvincesWithSeaAccess.size();
                  numOfProvincesAbleToColonize += CFG.core.getCiv(nCivID).bordersWithWastelandProvsID.size();
               }

               if (GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES) {
                  numOfProvincesAbleToColonize += CFG.oAI.lNeutralProvincesWithSeaAccess.size();
                  numOfProvincesAbleToColonize += CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.size();
               }

               if (numOfProvincesAbleToColonize > 0) {
                  boolean tryFoundNewColony = true;
                  if (!CFG.core.getCiv(nCivID).civGD.coloniesFounded.isEmpty()) {
                     tryFoundNewColony = !this.colonizeProvinces_ExtendColony(nCivID);
                  }

                  if (tryFoundNewColony) {
                     this.colonizeProvinces_FoundNewColony(nCivID);
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         } else {
            CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID = Math.max(
               GameCalendar.TURNID
                  + GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_INSUFFICIENT_TECH
                  + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_INSUFFICIENT_TECH_RANDOM),
               CFG.core.getCiv(nCivID).civGD.resumeColonizationCheckAtTurnID
            );
         }
      }
   }

   public final void colonizeProvinces_FoundNewColony(int nCivID) {
      List<AI_ProvinceValue> possibleProvinces = new ArrayList<>();
      List<Boolean> haveAccessToBasins = new ArrayList<>();

      for (int i = 0; i < CFG.map.numOfBasins; i++) {
         haveAccessToBasins.add(false);
      }

      for (int i = CFG.core.getCiv(nCivID).getSeaAccess_Provinces_Size() - 1; i >= 0; i--) {
         if (!CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).isOccupied()) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
               haveAccessToBasins.set(
                  CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID(), true
               );
            }
         }
      }

      for (int i = CFG.oAI.lNeutralProvincesWithSeaAccess.size() - 1; i >= 0; i--) {
         boolean canColonizeThisProvince = false;

         for (int j = 0; j < CFG.core.getProv(CFG.oAI.lNeutralProvincesWithSeaAccess.get(i)).getNeighSeaProvincesSize(); j++) {
            if (haveAccessToBasins.get(CFG.core.getProv(CFG.core.getProv(CFG.oAI.lNeutralProvincesWithSeaAccess.get(i)).getNeighSeaProvinces(j)).getBasinID())) {
               canColonizeThisProvince = true;
               break;
            }
         }

         if (canColonizeThisProvince) {
            possibleProvinces.add(new AI_ProvinceValue(CFG.oAI.lNeutralProvincesWithSeaAccess.get(i)));
         }
      }

      if (possibleProvinces.isEmpty() && GameCalendar.getColonizationOfWastelandIsEnabled()) {
         for (int i = CFG.oAI.lWastelandProvincesWithSeaAccess.size() - 1; i >= 0; i--) {
            boolean canColonizeThisProvince = false;

            for (int j = 0; j < CFG.core.getProv(CFG.oAI.lWastelandProvincesWithSeaAccess.get(i)).getNeighSeaProvincesSize(); j++) {
               if (haveAccessToBasins.get(
                  CFG.core.getProv(CFG.core.getProv(CFG.oAI.lWastelandProvincesWithSeaAccess.get(i)).getNeighSeaProvinces(j)).getBasinID()
               )) {
                  canColonizeThisProvince = true;
                  break;
               }
            }

            if (canColonizeThisProvince) {
               possibleProvinces.add(new AI_ProvinceValue(CFG.oAI.lWastelandProvincesWithSeaAccess.get(i)));
            }
         }
      }

      if (!possibleProvinces.isEmpty()) {
         int colonizeProvinceID = possibleProvinces.get(CFG.oR.nextInt(possibleProvinces.size())).iProvinceID;
         if (CFG.core.getProv(colonizeProvinceID).getCivId() == 0) {
            CFG.core.getCiv(nCivID).civGD.civPlans.addNewArmyMission(colonizeProvinceID, new CivArmyMission_ColonizeProvince(nCivID, colonizeProvinceID));
            CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = Math.max(
               CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID,
               GameCalendar.TURNID
                  + (int)(
                     (
                           GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION
                                 + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION_RANDOM)
                              + CFG.oR.nextInt(CFG.core.getCivsSize() + 1)
                                 / GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION_SIZE_DIVISOR
                        )
                        / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                  )
            );
         }
      }
   }

   public final boolean colonizeProvinces_ExtendColony(int nCivID) {
      try {
         List<AI_ProvinceValue> possibleProvinces = new ArrayList<>();

         for (int i = CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.size() - 1; i >= 0; i--) {
            if (CFG.core.getProv(CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.get(i)).getCivId() == 0) {
               possibleProvinces.add(
                  new AI_ProvinceValue(
                     CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.get(i),
                     this.colonizeProvinces_ExtendColony_Score(nCivID, CFG.core.getCiv(nCivID).bordersWithNeutralProvcsID.get(i))
                  )
               );
            }
         }

         for (int i = CFG.core.getCiv(nCivID).bordersWithWastelandProvsID.size() - 1; i >= 0; i--) {
            if (CFG.core.getProv(CFG.core.getCiv(nCivID).bordersWithWastelandProvsID.get(i)).getCivId() == 0) {
               possibleProvinces.add(
                  new AI_ProvinceValue(
                     CFG.core.getCiv(nCivID).bordersWithWastelandProvsID.get(i),
                     this.colonizeProvinces_ExtendColony_Score(nCivID, CFG.core.getCiv(nCivID).bordersWithWastelandProvsID.get(i))
                  )
               );
            }
         }

         for (int i = CFG.core.getCiv(nCivID).civGD.coloniesFounded.size() - 1; i >= 0; i--) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).civGD.coloniesFounded.get(i).iProvinceID).getNeighProvincesSize(); j++) {
               if (CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).civGD.coloniesFounded.get(i).iProvinceID).getNeighProvinces(j)).getCivId() == 0
                  || CFG.core
                        .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).civGD.coloniesFounded.get(i).iProvinceID).getNeighProvinces(j))
                        .getWastelandLvl()
                     >= 0) {
                  possibleProvinces.add(
                     new AI_ProvinceValue(
                        CFG.core.getProv(CFG.core.getCiv(nCivID).civGD.coloniesFounded.get(i).iProvinceID).getNeighProvinces(j),
                        this.colonizeProvinces_ExtendColony_Score(
                           nCivID, CFG.core.getProv(CFG.core.getCiv(nCivID).civGD.coloniesFounded.get(i).iProvinceID).getNeighProvinces(j)
                        )
                     )
                  );
               }
            }
         }

         for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighSeaProvincesSize(); j++) {
               for (int k = 0;
                  k < CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighSeaProvinces(j)).getNeighProvincesSize();
                  k++
               ) {
                  if (!CFG.core
                        .getProv(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighSeaProvinces(j)).getNeighProvinces(k))
                        .getSeaProv()
                     && CFG.core
                           .getProv(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighSeaProvinces(j)).getNeighProvinces(k))
                           .getCivId()
                        == 0) {
                     possibleProvinces.add(
                        new AI_ProvinceValue(
                           CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighSeaProvinces(j)).getNeighProvinces(k),
                           (int)(
                              this.colonizeProvinces_ExtendColony_Score(
                                    nCivID,
                                    CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighSeaProvinces(j)).getNeighProvinces(k)
                                 )
                                 * (
                                    CFG.core
                                             .getProv(
                                                CFG.core
                                                   .getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighSeaProvinces(j))
                                                   .getNeighProvinces(k)
                                             )
                                             .getNeighProvincesSize()
                                          == 0
                                       ? 1.0F
                                       : 0.625F
                                 )
                           )
                        )
                     );
                  }
               }
            }
         }

         if (!possibleProvinces.isEmpty()) {
            for (int i = possibleProvinces.size() - 1; i >= 0; i--) {
               for (int j = 0; j < CFG.core.getProv(possibleProvinces.get(i).iProvinceID).getNeighSeaProvincesSize(); j++) {
                  for (int k = 0;
                     k < CFG.core.getProv(CFG.core.getProv(possibleProvinces.get(i).iProvinceID).getNeighSeaProvinces(j)).getNeighProvincesSize();
                     k++
                  ) {
                     if (!CFG.core
                           .getProv(CFG.core.getProv(CFG.core.getProv(possibleProvinces.get(i).iProvinceID).getNeighSeaProvinces(j)).getNeighProvinces(k))
                           .getSeaProv()
                        && CFG.core
                              .getProv(CFG.core.getProv(CFG.core.getProv(possibleProvinces.get(i).iProvinceID).getNeighSeaProvinces(j)).getNeighProvinces(k))
                              .getNeighProvincesSize()
                           == 0
                        && CFG.core
                              .getProv(CFG.core.getProv(CFG.core.getProv(possibleProvinces.get(i).iProvinceID).getNeighSeaProvinces(j)).getNeighProvinces(k))
                              .getCivId()
                           == 0) {
                        possibleProvinces.add(
                           new AI_ProvinceValue(
                              CFG.core.getProv(CFG.core.getProv(possibleProvinces.get(i).iProvinceID).getNeighSeaProvinces(j)).getNeighProvinces(k),
                              this.colonizeProvinces_ExtendColony_Score(
                                 nCivID, CFG.core.getProv(CFG.core.getProv(possibleProvinces.get(i).iProvinceID).getNeighSeaProvinces(j)).getNeighProvinces(k)
                              )
                           )
                        );
                     }
                  }
               }
            }

            int colonizeProvinceID = 0;

            for (int i = possibleProvinces.size() - 1; i > 0; i--) {
               if (possibleProvinces.get(colonizeProvinceID).iValue < possibleProvinces.get(i).iValue) {
                  colonizeProvinceID = i;
               } else if (possibleProvinces.get(colonizeProvinceID).iValue == possibleProvinces.get(i).iValue && CFG.oR.nextInt(100) < 50) {
                  colonizeProvinceID = i;
               }
            }

            if (CFG.core.getProv(possibleProvinces.get(colonizeProvinceID).iProvinceID).getCivId() == 0) {
               if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(possibleProvinces.get(colonizeProvinceID).iProvinceID, nCivID)) {
                  CFG.core
                     .getCiv(nCivID)
                     .civGD
                     .civPlans
                     .addNewArmyMission(
                        possibleProvinces.get(colonizeProvinceID).iProvinceID,
                        new CivArmyMission_ColonizeProvince_Just(nCivID, possibleProvinces.get(colonizeProvinceID).iProvinceID)
                     );
                  CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = Math.max(
                     CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID,
                     GameCalendar.TURNID
                        + (int)(
                           (
                                 GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION
                                       + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION_RANDOM)
                                    + CFG.oR.nextInt(CFG.core.getCivsSize() + 1)
                                       / GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION_SIZE_DIVISOR
                              )
                              / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                        )
                  );
               } else {
                  CFG.core
                     .getCiv(nCivID)
                     .civGD
                     .civPlans
                     .addNewArmyMission(
                        possibleProvinces.get(colonizeProvinceID).iProvinceID,
                        new CivArmyMission_ColonizeProvince(nCivID, possibleProvinces.get(colonizeProvinceID).iProvinceID)
                     );
                  CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID = Math.max(
                     CFG.core.getCiv(nCivID).civGD.declareWarCheckNextTurnID,
                     GameCalendar.TURNID
                        + (int)(
                           (
                                 GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION
                                       + CFG.oR.nextInt(GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION_RANDOM)
                                    + CFG.oR.nextInt(CFG.core.getCivsSize() + 1)
                                       / GameValues.gvAiColonization.RESUME_COLONIZATION_AFTER_X_TURNS_AFTER_COLONIZATION_SIZE_DIVISOR
                              )
                              / Math.max(0.01F, GameCalendar.AI_AGGRESSIVENESS)
                        )
                  );
               }

               return true;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final int colonizeProvinces_ExtendColony_Score(int nCivID, int nProvinceID) {
      float out = 1.0F;
      if (CFG.core.getProv(nProvinceID).getNeighProvincesSize() > 0) {
         int ownProvinces = 0;

         for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
            if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() == nCivID) {
               ownProvinces++;
               out += GameValues.gvAiColonization.COLONIZATION_SCORE_PER_OWN_NEIGH_PROVINCE;
            }
         }

         out += CFG.core.getCiv(nCivID).civGD.civPers.COLONIZATION_OWN_PROVINCES
            * ((float)ownProvinces / Math.max(CFG.core.getProv(nProvinceID).getNeighProvincesSize(), 1));
      }

      out += CFG.core.getCiv(nCivID).civGD.civPers.COLONIZATION_DISTANCE
         * (1.0F - Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(nCivID).getCapitalProvID(), nProvinceID));
      if (CFG.core.getProv(nProvinceID).getNeighSeaProvincesSize() > 0) {
         out += CFG.core.getCiv(nCivID).civGD.civPers.COLONIZATION_SEA;
      }

      out += CFG.core.getCiv(nCivID).civGD.civPers.COLONIZATION_GROWTH_RATE * CFG.core.getProv(nProvinceID).getGrowthRate_Pop();
      return (int)out;
   }

   public final void recruitMilitary_MinSpending(int nCivID) {
      try {
         int nUpkeepLeft = (int)(
            CFG.core.getCiv(nCivID).iBudget * this.getMinMilitarySpending(nCivID)
               - CFG.core.getCiv(nCivID).iBudget * CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC
         );
         if (nUpkeepLeft > 0 && !CFG.core.getCiv(nCivID).lFrontLines.isEmpty()) {
            int tMaxDL = 1;
            float tMaxPotential = 1.0F;
            List<AI_ProvinceInfo> tempFrontProvinces = new ArrayList<>();

            for (int i = CFG.core.getCiv(nCivID).lFrontLines.size() - 1; i >= 0; i--) {
               for (int j = CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.size() - 1; j >= 0; j--) {
                  boolean wasAdded = false;

                  for (int k = tempFrontProvinces.size() - 1; k >= 0; k--) {
                     if (tempFrontProvinces.get(k).iProvinceID == CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(j)) {
                        wasAdded = true;
                        break;
                     }
                  }

                  if (!wasAdded) {
                     tempFrontProvinces.add(
                        new AI_ProvinceInfo(
                           CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(j),
                           this.getPotential_BasedOnNeighboringProvs(CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(j), nCivID),
                           CFG.gameAction.gMARY(CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(j))
                        )
                     );
                  }
               }
            }

            if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
               && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getNeighSeaProvincesSize() > 0
               && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID) {
               boolean aldAdded = false;

               for (int k = tempFrontProvinces.size() - 1; k >= 0; k--) {
                  if (tempFrontProvinces.get(k).iProvinceID == CFG.core.getCiv(nCivID).getCapitalProvID()) {
                     aldAdded = true;
                     break;
                  }
               }

               if (!aldAdded) {
                  tempFrontProvinces.add(
                     new AI_ProvinceInfo(
                        CFG.core.getCiv(nCivID).getCapitalProvID(),
                        this.getPotential_BasedOnNeighboringProvs(CFG.core.getCiv(nCivID).getCapitalProvID(), nCivID),
                        CFG.gameAction.gMARY(CFG.core.getCiv(nCivID).getCapitalProvID())
                     )
                  );
               }
            }

            if (!tempFrontProvinces.isEmpty()) {
               int tMaxArmy = 1;
               float tMaxRegion_NumOfProvinces = 1.0F;
               float tMaxRegion_Potential = 1.0F;
               List<Integer> tMovingArmy = new ArrayList<>();
               int i = 0;
               int iSize = tempFrontProvinces.size();
               int tempMovingArmy = 0;

               while (i < iSize) {
                  if (tempFrontProvinces.get(i).iValue > tMaxPotential) {
                     tMaxPotential = tempFrontProvinces.get(i).iValue;
                  }

                  if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy() > tMaxDL) {
                     tMaxDL = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy();
                  }

                  if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getRegion_NumOfProvinces() > tMaxRegion_NumOfProvinces) {
                     tMaxRegion_NumOfProvinces = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getRegion_NumOfProvinces();
                  }

                  if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialRegion() > tMaxRegion_Potential) {
                     tMaxRegion_Potential = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialRegion();
                  }

                  tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, tempFrontProvinces.get(i).iProvinceID);
                  tMovingArmy.add(tempMovingArmy);
                  if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy > tMaxArmy) {
                     tMaxArmy = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy;
                  }

                  i++;
               }

               i = (int)(
                  nUpkeepLeft / (CFG.gameUpdate.getMilitaryUpkeep_WithoutDefensivePosition(tempFrontProvinces.get(0).iProvinceID, 1000, nCivID) / 1000.0F)
               );
               iSize = 0;

               for (int iSizex = tempFrontProvinces.size(); iSize < iSizex; iSize++) {
                  tempFrontProvinces.get(iSize).iValue = this.getValue_PositionOfArmy(
                     nCivID,
                     tempFrontProvinces,
                     iSize,
                     tMovingArmy.get(iSize),
                     tMaxPotential,
                     tMaxRegion_Potential,
                     tMaxDL,
                     tMaxArmy,
                     i,
                     tMaxRegion_NumOfProvinces
                  );
               }

               List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();

               while (!tempFrontProvinces.isEmpty()) {
                  tempMovingArmy = 0;
                  int ix = 1;

                  for (int iSizex = tempFrontProvinces.size(); ix < iSizex; ix++) {
                     if (tempFrontProvinces.get(tempMovingArmy).iValue < tempFrontProvinces.get(ix).iValue) {
                        tempMovingArmy = ix;
                     }
                  }

                  sortedFrontProvinces.add(tempFrontProvinces.get(tempMovingArmy));
                  tempFrontProvinces.remove(tempMovingArmy);
               }

               tempMovingArmy = Math.max(
                  1,
                  Math.min(
                     (
                           CFG.core.getCiv(nCivID).getMovemPoints()
                              - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE
                        )
                        / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT,
                     CFG.core.getCiv(nCivID).getNumOfProvs()
                  )
               );
               List<AI_ProvinceInfo> tRecruitArmiesForProvinces = new ArrayList<>();
               float totalValues = 0.0F;

               for (int ix = 0; ix < tempMovingArmy && ix < sortedFrontProvinces.size(); ix++) {
                  tRecruitArmiesForProvinces.add(sortedFrontProvinces.get(ix));
                  totalValues += sortedFrontProvinces.get(ix).iValue;
               }

               int tempMoneyPre = (int)CFG.core.getCiv(nCivID).getGold();

               for (int ix = 0; ix < tRecruitArmiesForProvinces.size(); ix++) {
                  int tArmyToRecruit_PRE = (int)(
                     Math.min(
                           i,
                           tempMoneyPre
                              / (
                                 CFG.core.getProv(tRecruitArmiesForProvinces.get(ix).iProvinceID).getLvlOfArmoury() > 0
                                    ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                    : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                              )
                        )
                        * tRecruitArmiesForProvinces.get(ix).iValue
                        / totalValues
                  );
                  boolean notEnoughRecruits = false;
                  if (tRecruitArmiesForProvinces.get(ix).iRecruitable < tArmyToRecruit_PRE) {
                     notEnoughRecruits = true;
                  }

                  if (!CFG.core.getProv(tRecruitArmiesForProvinces.get(ix).iProvinceID).isOccupied()
                     && !notEnoughRecruits
                     && CFG.oR.nextInt(100) >= CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_RECRUIT_FROM_FAR_AWAY_CHANCE) {
                     int tArmyToRecruit = (int)(
                        Math.min(
                              i,
                              Math.min(
                                 CFG.gameAction.gMARY(tRecruitArmiesForProvinces.get(ix).iProvinceID),
                                 tempMoneyPre
                                    / (
                                       CFG.core.getProv(tRecruitArmiesForProvinces.get(ix).iProvinceID).getLvlOfArmoury() > 0
                                          ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                          : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                    )
                              )
                           )
                           * tRecruitArmiesForProvinces.get(ix).iValue
                           / totalValues
                     );
                     CFG.core.getCiv(nCivID).recruitArmy_AI(tRecruitArmiesForProvinces.get(ix).iProvinceID, tArmyToRecruit);
                  } else {
                     List<AI_NeighProvinces> listOfPossibleProvincesToRecruit = CFG.oAI
                        .getAllNeighboringProvincesInRange_Recruit(
                           tRecruitArmiesForProvinces.get(ix).iProvinceID, nCivID, 3, true, false, new ArrayList<>(), new ArrayList<>()
                        );
                     if (!listOfPossibleProvincesToRecruit.isEmpty()) {
                        int tempRand = 0;
                        if (notEnoughRecruits) {
                           int tBest = 0;
                           int tBestArmy = CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(tBest).iProvinceID);

                           for (int k = 1; k < listOfPossibleProvincesToRecruit.size(); k++) {
                              if (tBestArmy < CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(k).iProvinceID)) {
                                 tBest = k;
                                 tBestArmy = CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(k).iProvinceID);
                              }
                           }

                           tempRand = tBest;
                        } else {
                           tempRand = CFG.oR.nextInt(listOfPossibleProvincesToRecruit.size());
                        }

                        int tArmyToRecruit = (int)(
                           Math.min(
                                 i,
                                 Math.min(
                                    CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID),
                                    tempMoneyPre
                                       / (
                                          CFG.core.getProv(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID).getLvlOfArmoury() > 0
                                             ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                             : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                       )
                                 )
                              )
                              * tRecruitArmiesForProvinces.get(ix).iValue
                              / totalValues
                        );
                        CFG.core.getCiv(nCivID).recruitArmy_AI(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, tArmyToRecruit);
                        int tempArmy = CFG.core.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID);
                        if (tempArmy > 0) {
                           CFG.core
                              .getCiv(nCivID)
                              .civGD
                              .civPlans
                              .armiesMissions
                              .add(
                                 new CivArmyMission_RegroupAfterRecruitment(
                                    nCivID,
                                    listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID,
                                    tRecruitArmiesForProvinces.get(ix).iProvinceID,
                                    tempArmy
                                 )
                              );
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

   public final void regroupArmy_AtPeace(int nCivID) {
      try {
         if (CFG.core.getCiv(nCivID).civGD.iRegroupArmyAtPeace_CheckTurnID <= GameCalendar.TURNID) {
            List<AI_RegoupArmyData> armiesWithoutDanger = new ArrayList<>();
            List<AI_RegoupArmyData> armiesInAnotherTerritory = new ArrayList<>();
            List<AI_RegoupArmyData> armiesAtSea = new ArrayList<>();
            List<AI_RegoupArmyData> rest = new ArrayList<>();
            int numOfUnitsToRegoup = 0;

            for (int i = 0; i < CFG.core.getCiv(nCivID).armiesPositionSize; i++) {
               int tArmyToRegroup = this.getRegroupArmy_NumOfUnits(nCivID, CFG.core.getCiv(nCivID).armiesPosition.get(i));
               if (tArmyToRegroup > 0) {
                  if (CFG.core.getProv(CFG.core.getCiv(nCivID).armiesPosition.get(i)).getSeaProv()) {
                     armiesAtSea.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
                  } else if (CFG.core.getProv(CFG.core.getCiv(nCivID).armiesPosition.get(i)).getCivId() != nCivID) {
                     armiesInAnotherTerritory.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
                  } else if (CFG.core.getProv(CFG.core.getCiv(nCivID).armiesPosition.get(i)).getDangerLvl() == 0) {
                     armiesWithoutDanger.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
                     numOfUnitsToRegoup += tArmyToRegroup;
                  } else {
                     rest.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
                  }
               }
            }

            for (int i = 0; i < CFG.core.getCiv(nCivID).getArmyInAnotherProvinceSize(); i++) {
               int tArmyToRegroup = this.getRegroupArmy_NumOfUnits(nCivID, CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i));
               if (tArmyToRegroup > 0) {
                  if (CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getSeaProv()) {
                     armiesAtSea.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i), tArmyToRegroup));
                  } else if (CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getCivId() != nCivID) {
                     armiesInAnotherTerritory.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i), tArmyToRegroup));
                  } else if (CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getDangerLvl() == 0) {
                     armiesWithoutDanger.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i), tArmyToRegroup));
                     numOfUnitsToRegoup += tArmyToRegroup;
                  } else {
                     rest.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
                  }
               }
            }

            if (armiesWithoutDanger.size() == CFG.core.getCiv(nCivID).getNumOfProvs()) {
               armiesWithoutDanger.clear();
            }

            while (!armiesWithoutDanger.isEmpty() || !armiesAtSea.isEmpty() || !armiesInAnotherTerritory.isEmpty()) {
               int highestArmyID = -1;
               int highestArmy_Num = 0;
               int highestArmy_ListID = -1;

               for (int i = armiesWithoutDanger.size() - 1; i >= 0; i--) {
                  if (highestArmyID < 0 || highestArmy_Num < armiesWithoutDanger.get(i).iArmy) {
                     highestArmyID = i;
                     highestArmy_Num = armiesWithoutDanger.get(i).iArmy;
                     highestArmy_ListID = 0;
                  }
               }

               for (int i = armiesAtSea.size() - 1; i >= 0; i--) {
                  if (highestArmyID < 0 || highestArmy_Num < armiesAtSea.get(i).iArmy) {
                     highestArmyID = i;
                     highestArmy_Num = armiesAtSea.get(i).iArmy;
                     highestArmy_ListID = 1;
                  }
               }

               for (int i = armiesInAnotherTerritory.size() - 1; i >= 0; i--) {
                  if (highestArmyID < 0 || highestArmy_Num < armiesInAnotherTerritory.get(i).iArmy) {
                     highestArmyID = i;
                     highestArmy_Num = armiesInAnotherTerritory.get(i).iArmy;
                     highestArmy_ListID = 2;
                  }
               }

               if (GameCalendar.TURNID >= CFG.core.getCiv(nCivID).civGD.nextArmyRestRegroupment_TurnID) {
                  for (int i = rest.size() - 1; i >= 0; i--) {
                     if (highestArmyID < 0 || highestArmy_Num < rest.get(i).iArmy) {
                        highestArmyID = i;
                        highestArmy_Num = rest.get(i).iArmy;
                        highestArmy_ListID = 3;
                     }
                  }
               }

               if (highestArmyID >= 0 && highestArmy_ListID >= 0 && highestArmy_Num > 0) {
                  switch (highestArmy_ListID) {
                     case 0:
                        this.regroupArmy_AtPeace_InOwnTerritory_WithoutDanger(nCivID, armiesWithoutDanger.get(highestArmyID), false);
                        armiesWithoutDanger.remove(highestArmyID);
                        break;
                     case 1:
                        this.regroupArmy_AtPeace_AtSea(nCivID, armiesAtSea.get(highestArmyID));
                        armiesAtSea.remove(highestArmyID);
                        break;
                     case 2:
                        this.regroupArmy_AtPeace_InAnotherTerritory(nCivID, armiesInAnotherTerritory.get(highestArmyID));
                        armiesInAnotherTerritory.remove(highestArmyID);
                        break;
                     case 3:
                        this.regroupArmy_AtPeace_InOwnTerritory_WithoutDanger(nCivID, rest.get(highestArmyID), true);
                        rest.remove(highestArmyID);
                        CFG.core.getCiv(nCivID).civGD.nextArmyRestRegroupment_TurnID = Math.max(
                           CFG.core.getCiv(nCivID).civGD.nextArmyRestRegroupment_TurnID, GameCalendar.TURNID + 3 + CFG.oR.nextInt(9)
                        );
                  }
               }

               if (CFG.core.getCiv(nCivID).getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
                  || CFG.core.getCiv(nCivID).getMovemPoints()
                     < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE) {
                  break;
               }
            }

            if (armiesWithoutDanger.size() == CFG.core.getCiv(nCivID).getNumOfProvs() || !armiesAtSea.isEmpty()) {
               CFG.core.getCiv(nCivID).civGD.iRegroupArmyAtPeace_CheckTurnID = GameCalendar.TURNID + 4 + CFG.oR.nextInt(4);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final boolean regroupArmy_AtPeace_AtSea(int nCivID, AI_RegoupArmyData nArmy) {
      List<AI_ProvinceInfo> possibleMoveTo = new ArrayList<>();

      for (int i = 0; i < CFG.core.getProv(nArmy.iProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(nArmy.iProvinceID).getNeighProvinces(i)).getCivId() == nCivID) {
            possibleMoveTo.add(
               new AI_ProvinceInfo(
                  CFG.core.getProv(nArmy.iProvinceID).getNeighProvinces(i),
                  this.getPotential_BasedOnNeighboringProvs(CFG.core.getProv(nArmy.iProvinceID).getNeighProvinces(i), nCivID),
                  1
               )
            );
         }
      }

      if (!possibleMoveTo.isEmpty()) {
         int tMaxArmy = 1;
         float tMaxPotential = 1.0F;
         float tMaxRegion_NumOfProvinces = 1.0F;
         float tMaxRegion_Potential = 1.0F;
         int tMaxDL = 1;
         List<Integer> tMovingArmy = new ArrayList<>();
         int i = 0;
         int iSize = possibleMoveTo.size();
         int tempMovingArmy = 0;

         while (i < iSize) {
            if (possibleMoveTo.get(i).iValue > tMaxPotential) {
               tMaxPotential = possibleMoveTo.get(i).iValue;
            }

            if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getDangerLevel_WithArmy() > tMaxDL) {
               tMaxDL = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getDangerLevel_WithArmy();
            }

            if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getRegion_NumOfProvinces() > tMaxRegion_NumOfProvinces) {
               tMaxRegion_NumOfProvinces = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getRegion_NumOfProvinces();
            }

            if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getPotentialRegion() > tMaxRegion_Potential) {
               tMaxRegion_Potential = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getPotentialRegion();
            }

            tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, possibleMoveTo.get(i).iProvinceID);
            tMovingArmy.add(tempMovingArmy);
            if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getArmyID(0) + tempMovingArmy > tMaxArmy) {
               tMaxArmy = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getArmyID(0) + tempMovingArmy;
            }

            i++;
         }

         i = 0;

         for (int iSizex = possibleMoveTo.size(); i < iSizex; i++) {
            possibleMoveTo.get(i).iValue = this.getValue_PositionOfArmy(
               nCivID, possibleMoveTo, i, tMovingArmy.get(i), tMaxPotential, tMaxRegion_Potential, tMaxDL, tMaxArmy, nArmy.iArmy, nArmy.iArmy
            );
         }

         List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();

         while (!possibleMoveTo.isEmpty()) {
            iSize = 0;
            tempMovingArmy = 1;

            for (int iSizex = possibleMoveTo.size(); tempMovingArmy < iSizex; tempMovingArmy++) {
               if (possibleMoveTo.get(iSize).iValue < possibleMoveTo.get(tempMovingArmy).iValue) {
                  iSize = tempMovingArmy;
               }
            }

            sortedFrontProvinces.add(possibleMoveTo.get(iSize));
            possibleMoveTo.remove(iSize);
         }

         float percOfArmyToRegroup = Math.max((float)nArmy.iArmy / CFG.core.getCiv(nCivID).getNumberOfUnits(), 0.01F);
         tempMovingArmy = 1;
         if (GameValues.gvAiArmy.REGROUP_AT_PEACE_MAX_ONE_MOVE_IF_PERC_OF_ARMY > percOfArmyToRegroup) {
            tempMovingArmy = 1;
         } else {
            tempMovingArmy = Math.max(
               1,
               Math.min(
                  (CFG.core.getCiv(nCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE)
                     / (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE * 2),
                  1 + CFG.oR.nextInt(3)
               )
            );
            if (percOfArmyToRegroup > 0.54F) {
               tempMovingArmy = Math.min(tempMovingArmy, 4);
            } else if (percOfArmyToRegroup > 0.34F) {
               tempMovingArmy = Math.min(tempMovingArmy, 3);
            } else if (percOfArmyToRegroup > 0.14F) {
               tempMovingArmy = Math.min(tempMovingArmy, 2);
            } else {
               tempMovingArmy = Math.min(tempMovingArmy, 1);
            }
         }

         List<AI_ProvinceInfo> tRecruitArmiesForProvinces = new ArrayList<>();
         float totalValues = 0.0F;

         for (int ix = 0; ix < tempMovingArmy && ix < sortedFrontProvinces.size(); ix++) {
            tRecruitArmiesForProvinces.add(sortedFrontProvinces.get(ix));
            totalValues += sortedFrontProvinces.get(ix).iValue;
         }

         for (int ix = 0; ix < tRecruitArmiesForProvinces.size(); ix++) {
            int tArmyToRecruit_PRE = (int)Math.ceil(nArmy.iArmy * tRecruitArmiesForProvinces.get(ix).iValue / totalValues);
            if (tArmyToRecruit_PRE <= 0) {
               break;
            }

            RegroupArmy_AtPeace tryRegroupArmy = new RegroupArmy_AtPeace(nCivID, nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID);
            if (tryRegroupArmy.getRouteSize() > 0) {
               if (tryRegroupArmy.getRouteSize() == 1) {
                  if (!CFG.gameAction
                     .moveArmyAction(nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                  }
               } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false)) {
                  tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                  tryRegroupArmy.removeRoute(0);
                  tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
                  CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
               }
            }
         }

         return true;
      } else {
         for (int i = CFG.core.getCiv(nCivID).getSeaAccess_Provinces_Size() - 1; i >= 0; i--) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
               if (CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID()
                  == CFG.core.getProv(nArmy.iProvinceID).getBasinID()) {
                  possibleMoveTo.add(
                     new AI_ProvinceInfo(
                        CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i),
                        this.getPotential_BasedOnNeighboringProvs(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i), nCivID),
                        1
                     )
                  );
                  break;
               }
            }
         }

         if (!possibleMoveTo.isEmpty()) {
            int tMaxArmy = 1;
            float tMaxPotential = 1.0F;
            float tMaxRegion_NumOfProvinces = 1.0F;
            float tMaxRegion_Potential = 1.0F;
            int tMaxDL = 1;
            List<Integer> tMovingArmy = new ArrayList<>();
            int i = 0;
            int iSize = possibleMoveTo.size();
            int tempMovingArmy = 0;

            while (i < iSize) {
               if (possibleMoveTo.get(i).iValue > tMaxPotential) {
                  tMaxPotential = possibleMoveTo.get(i).iValue;
               }

               if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getDangerLevel_WithArmy() > tMaxDL) {
                  tMaxDL = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getDangerLevel_WithArmy();
               }

               if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getRegion_NumOfProvinces() > tMaxRegion_NumOfProvinces) {
                  tMaxRegion_NumOfProvinces = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getRegion_NumOfProvinces();
               }

               if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getPotentialRegion() > tMaxRegion_Potential) {
                  tMaxRegion_Potential = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getPotentialRegion();
               }

               tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, possibleMoveTo.get(i).iProvinceID);
               tMovingArmy.add(tempMovingArmy);
               if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getArmyID(0) + tempMovingArmy > tMaxArmy) {
                  tMaxArmy = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getArmyID(0) + tempMovingArmy;
               }

               i++;
            }

            i = 0;

            for (int iSizex = possibleMoveTo.size(); i < iSizex; i++) {
               possibleMoveTo.get(i).iValue = this.getValue_PositionOfArmy(
                  nCivID, possibleMoveTo, i, tMovingArmy.get(i), tMaxPotential, tMaxRegion_Potential, tMaxDL, tMaxArmy, nArmy.iArmy, nArmy.iArmy
               );
            }

            List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();
            if (!possibleMoveTo.isEmpty()) {
               iSize = 0;
               tempMovingArmy = 1;

               for (int iSizex = possibleMoveTo.size(); tempMovingArmy < iSizex; tempMovingArmy++) {
                  if (possibleMoveTo.get(iSize).iValue < possibleMoveTo.get(tempMovingArmy).iValue) {
                     iSize = tempMovingArmy;
                  }
               }

               sortedFrontProvinces.add(possibleMoveTo.get(iSize));
               possibleMoveTo.remove(iSize);
            }

            RegroupArmy_AtPeace tryRegroupArmy = new RegroupArmy_AtPeace(nCivID, nArmy.iProvinceID, sortedFrontProvinces.get(0).iProvinceID);
            if (tryRegroupArmy.getRouteSize() > 0) {
               if (tryRegroupArmy.getRouteSize() == 1) {
                  if (!CFG.gameAction.moveArmyAction(nArmy.iProvinceID, sortedFrontProvinces.get(0).iProvinceID, nArmy.iArmy, nCivID, true, false)) {
                  }
               } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                  tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                  tryRegroupArmy.removeRoute(0);
                  tryRegroupArmy.setNumOfUnits(nArmy.iArmy);
                  CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
               }
            }

            return true;
         } else {
            if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0 && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID) {
               RegroupArmy_AtPeace tryRegroupArmy = new RegroupArmy_AtPeace(nCivID, nArmy.iProvinceID, CFG.core.getCiv(nCivID).getCapitalProvID());
               if (tryRegroupArmy.getRouteSize() > 0) {
                  if (tryRegroupArmy.getRouteSize() == 1) {
                     if (!CFG.gameAction.moveArmyAction(nArmy.iProvinceID, CFG.core.getCiv(nCivID).getCapitalProvID(), nArmy.iArmy, nCivID, true, false)) {
                     }
                  } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                     tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                     tryRegroupArmy.removeRoute(0);
                     tryRegroupArmy.setNumOfUnits(nArmy.iArmy);
                     CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                  } else {
                     CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
                  }
               } else {
                  CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
               }
            } else {
               CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
            }

            return true;
         }
      }
   }

   public final boolean regroupArmy_AtPeace_InAnotherTerritory(int nCivID, AI_RegoupArmyData nArmy) {
      try {
         float percOfArmyToRegroup = Math.max((float)nArmy.iArmy / CFG.core.getCiv(nCivID).getNumberOfUnits(), 0.01F);
         List<AI_NeighProvinces> listOfPossibleProvinces = CFG.oAI
            .getAllNeighboringProvincesInRange_OnlyOwn_Clear(
               nArmy.iProvinceID,
               nCivID,
               CFG.core.getCiv(nCivID).civGD.civPers.REGROUP_AT_PEACE_MAX_PROVINCES + CFG.core.getCiv(nCivID).getNumOfProvs() / 15,
               false,
               false,
               new ArrayList<>(),
               new ArrayList<>()
            );
         if (!listOfPossibleProvinces.isEmpty()) {
            int nNumOfPossibleMovements = CFG.core.getCiv(nCivID).getMovemPoints()
               / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE;
            if (percOfArmyToRegroup > 0.275F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 2);
            } else {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 1);
            }

            List<Integer> tSortedIDs = new ArrayList<>();
            List<Integer> tData = new ArrayList<>();

            for (int i = listOfPossibleProvinces.size() - 1; i >= 0; i--) {
               tData.add(i);
            }

            while (!tData.isEmpty()) {
               int tBest = 0;

               for (int i = tData.size() - 1; i > 0; i--) {
                  if (CFG.core.getProv(listOfPossibleProvinces.get(tData.get(tBest)).iProvinceID).getPotential()
                     < CFG.core.getProv(listOfPossibleProvinces.get(tData.get(i)).iProvinceID).getPotential()) {
                     tBest = i;
                  }
               }

               tSortedIDs.add(tData.get(tBest));
               tData.remove(tBest);
            }

            int nDangerTotal = 0;

            for (int i = 0; i < nNumOfPossibleMovements && i < tSortedIDs.size(); i++) {
               nDangerTotal += CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getPotential();
            }

            int tIDOfFisrttSuccesfulMovement = -1;

            for (int i = 0; i < nNumOfPossibleMovements && i < tSortedIDs.size() && nArmy.iArmy > 0; i++) {
               RegroupArmy_AtPeace tryRegroupArmy = new RegroupArmy_AtPeace(
                  nCivID, nArmy.iProvinceID, listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID
               );
               if (tryRegroupArmy.getRouteSize() > 0) {
                  int tArmyToMove = i != nNumOfPossibleMovements && i != tSortedIDs.size() - 1
                     ? (int)Math.ceil(
                        nArmy.iArmy * ((float)CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getPotential() / nDangerTotal)
                     )
                     : nArmy.iArmy;
                  nArmy.iArmy -= tArmyToMove;
                  if (tArmyToMove <= 0) {
                     break;
                  }

                  if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToMove, nCivID, true, false)) {
                     if (tryRegroupArmy.getRouteSize() > 1) {
                        CFG.core
                           .getCiv(nCivID)
                           .civGD
                           .civPlans
                           .armiesMissions
                           .add(
                              new CivArmyMission_RegroupAfterRecruitment(
                                 nCivID, tryRegroupArmy.getRoute(0), listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID, tArmyToMove
                              )
                           );
                     }

                     tIDOfFisrttSuccesfulMovement = i;
                  }
               } else if (tIDOfFisrttSuccesfulMovement >= 0) {
                  tryRegroupArmy = new RegroupArmy_AtPeace(
                     nCivID, nArmy.iProvinceID, listOfPossibleProvinces.get(tSortedIDs.get(tIDOfFisrttSuccesfulMovement)).iProvinceID
                  );
                  if (tryRegroupArmy.getRouteSize() > 0
                     && CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                     if (tryRegroupArmy.getRouteSize() > 1) {
                        CFG.core
                           .getCiv(nCivID)
                           .civGD
                           .civPlans
                           .armiesMissions
                           .add(
                              new CivArmyMission_RegroupAfterRecruitment(
                                 nCivID,
                                 tryRegroupArmy.getRoute(0),
                                 listOfPossibleProvinces.get(tSortedIDs.get(tIDOfFisrttSuccesfulMovement)).iProvinceID,
                                 nArmy.iArmy
                              )
                           );
                     }

                     return true;
                  }
               }
            }

            if (tIDOfFisrttSuccesfulMovement >= 0) {
               return true;
            }
         } else if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0 && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID) {
            RegroupArmy_AtPeace tryRegroupArmy = new RegroupArmy_AtPeace(nCivID, nArmy.iProvinceID, CFG.core.getCiv(nCivID).getCapitalProvID());
            if (tryRegroupArmy.getRouteSize() > 0) {
               if (tryRegroupArmy.getRouteSize() == 1) {
                  if (!CFG.gameAction.moveArmyAction(nArmy.iProvinceID, CFG.core.getCiv(nCivID).getCapitalProvID(), nArmy.iArmy, nCivID, true, false)) {
                  }
               } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                  tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                  tryRegroupArmy.removeRoute(0);
                  tryRegroupArmy.setNumOfUnits(nArmy.iArmy);
                  CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
               }
            } else {
               CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
            }
         } else {
            CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final boolean regroupArmy_AtPeace_InOwnTerritory_WithoutDanger(int nCivID, AI_RegoupArmyData nArmy, boolean rebuildLine) {
      try {
         float percOfArmyToRegroup = Math.max((float)nArmy.iArmy / CFG.core.getCiv(nCivID).getNumberOfUnits(), 0.01F);

         try {
            if (CFG.core.getCiv(nCivID).getCivRegion(CFG.core.getProv(nArmy.iProvinceID).getCivRegionID()).getProvincesSize() > 1) {
               int tMaxDL = 1;
               float tMaxPotential = 1.0F;
               List<AI_ProvinceInfo> tempFrontProvinces = new ArrayList<>();

               for (int i = CFG.core.getCiv(nCivID).lFrontLines.size() - 1; i >= 0; i--) {
                  try {
                     if (CFG.core.getProv(CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(0)).getCivRegionID()
                        == CFG.core.getProv(nArmy.iProvinceID).getCivRegionID()) {
                        for (int j = CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.size() - 1; j >= 0; j--) {
                           boolean wasAdded = false;

                           for (int k = tempFrontProvinces.size() - 1; k >= 0; k--) {
                              if (tempFrontProvinces.get(k).iProvinceID == CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(j)) {
                                 wasAdded = true;
                                 break;
                              }
                           }

                           if (!wasAdded) {
                              tempFrontProvinces.add(
                                 new AI_ProvinceInfo(
                                    CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(j),
                                    this.getPotential_BasedOnNeighboringProvs(CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(j), nCivID),
                                    1
                                 )
                              );
                           }
                        }
                     }
                  } catch (Exception var19) {
                  }
               }

               if (!tempFrontProvinces.isEmpty()) {
                  int tMaxArmy = 1;
                  float tMaxRegion_NumOfProvinces = 1.0F;
                  float tMaxRegion_Potential = 1.0F;
                  List<Integer> tMovingArmy = new ArrayList<>();
                  int i = 0;
                  int iSize = tempFrontProvinces.size();
                  int tempMovingArmy = 0;

                  while (i < iSize) {
                     if (tempFrontProvinces.get(i).iValue > tMaxPotential) {
                        tMaxPotential = tempFrontProvinces.get(i).iValue;
                     }

                     if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy() > tMaxDL) {
                        tMaxDL = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy();
                     }

                     if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getRegion_NumOfProvinces() > tMaxRegion_NumOfProvinces) {
                        tMaxRegion_NumOfProvinces = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getRegion_NumOfProvinces();
                     }

                     if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialRegion() > tMaxRegion_Potential) {
                        tMaxRegion_Potential = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialRegion();
                     }

                     tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, tempFrontProvinces.get(i).iProvinceID);
                     tMovingArmy.add(tempMovingArmy);
                     if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy > tMaxArmy) {
                        tMaxArmy = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy;
                     }

                     i++;
                  }

                  i = 0;

                  for (int iSizex = tempFrontProvinces.size(); i < iSizex; i++) {
                     tempFrontProvinces.get(i).iValue = this.getValue_PositionOfArmy(
                        nCivID,
                        tempFrontProvinces,
                        i,
                        tMovingArmy.get(i),
                        tMaxPotential,
                        tMaxRegion_Potential,
                        tMaxDL,
                        tMaxArmy,
                        nArmy.iArmy,
                        tMaxRegion_NumOfProvinces
                     );
                  }

                  List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();

                  while (!tempFrontProvinces.isEmpty()) {
                     iSize = 0;
                     tempMovingArmy = 1;

                     for (int iSizex = tempFrontProvinces.size(); tempMovingArmy < iSizex; tempMovingArmy++) {
                        if (tempFrontProvinces.get(iSize).iValue < tempFrontProvinces.get(tempMovingArmy).iValue) {
                           iSize = tempMovingArmy;
                        }
                     }

                     sortedFrontProvinces.add(tempFrontProvinces.get(iSize));
                     tempFrontProvinces.remove(iSize);
                  }

                  iSize = 1;
                  if (rebuildLine) {
                     iSize = Math.max(
                        1,
                        Math.min(
                           (CFG.core.getCiv(nCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE)
                              / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE,
                           Math.min(CFG.core.getCiv(nCivID).getNumOfProvs(), 2 + CFG.oR.nextInt(3))
                        )
                     );
                  } else if (GameValues.gvAiArmy.REGROUP_AT_PEACE_MAX_ONE_MOVE_IF_PERC_OF_ARMY > percOfArmyToRegroup) {
                     iSize = 1;
                  } else {
                     iSize = Math.max(
                        1,
                        Math.min(
                           (CFG.core.getCiv(nCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE)
                              / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE,
                           Math.min(CFG.core.getCiv(nCivID).getNumOfProvs(), 2 + CFG.oR.nextInt(3))
                        )
                     );
                  }

                  List<AI_ProvinceInfo> tRecruitArmiesForProvinces = new ArrayList<>();
                  float totalValues = 0.0F;

                  for (int ix = 0; ix < iSize && ix < sortedFrontProvinces.size(); ix++) {
                     tRecruitArmiesForProvinces.add(sortedFrontProvinces.get(ix));
                     totalValues += sortedFrontProvinces.get(ix).iValue;
                  }

                  for (int ix = 0; ix < tRecruitArmiesForProvinces.size(); ix++) {
                     int tArmyToRecruit_PRE = (int)Math.ceil(nArmy.iArmy * tRecruitArmiesForProvinces.get(ix).iValue / totalValues);
                     if (tArmyToRecruit_PRE <= 0) {
                        break;
                     }

                     RegroupArmy_AtPeace tryRegroupArmy = new RegroupArmy_AtPeace(nCivID, nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID);
                     if (tryRegroupArmy.getRouteSize() > 0) {
                        if (tryRegroupArmy.getRouteSize() == 1) {
                           if (!CFG.gameAction
                              .moveArmyAction(nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                           }
                        } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false)) {
                           tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                           tryRegroupArmy.removeRoute(0);
                           tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
                           CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                        }
                     }
                  }

                  return true;
               }
            }
         } catch (NullPointerException var20) {
         }

         List<AI_NeighProvinces> listOfPossibleProvinces = CFG.oAI
            .getAllNeighboringProvincesInRange_OnlyOwn_Clear(
               nArmy.iProvinceID,
               nCivID,
               Math.max(CFG.core.getCiv(nCivID).civGD.civPers.REGROUP_AT_PEACE_MAX_PROVINCES, CFG.core.getCiv(nCivID).getNumOfProvs() / 10),
               false,
               false,
               new ArrayList<>(),
               new ArrayList<>()
            );
         if (!listOfPossibleProvinces.isEmpty()) {
            int nNumOfPossibleMovements = CFG.core.getCiv(nCivID).getMovemPoints()
               / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE;
            if (percOfArmyToRegroup > 0.375F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 4);
            } else if (percOfArmyToRegroup > 0.25F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 3);
            } else if (percOfArmyToRegroup > 0.1F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 2);
            } else {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 1);
            }

            boolean provincesWithDanger = false;

            for (int i = listOfPossibleProvinces.size() - 1; i >= 0; i--) {
               if (CFG.core.getProv(listOfPossibleProvinces.get(i).iProvinceID).getDangerLvl() > 0) {
                  provincesWithDanger = true;
                  break;
               }
            }

            if (provincesWithDanger) {
               List<Integer> tSortedIDs = new ArrayList<>();
               List<Integer> tData = new ArrayList<>();

               for (int i = listOfPossibleProvinces.size() - 1; i >= 0; i--) {
                  tData.add(i);
               }

               while (!tData.isEmpty()) {
                  int tBest = 0;

                  for (int i = tData.size() - 1; i > 0; i--) {
                     if (CFG.core.getProv(listOfPossibleProvinces.get(tData.get(tBest)).iProvinceID).getDangerLevel_WithArmy()
                        < CFG.core.getProv(listOfPossibleProvinces.get(tData.get(i)).iProvinceID).getDangerLevel_WithArmy()) {
                        tBest = i;
                     }
                  }

                  tSortedIDs.add(tData.get(tBest));
                  tData.remove(tBest);
               }

               int nDangerTotal = 0;

               for (int i = 0; i < nNumOfPossibleMovements && i < tSortedIDs.size(); i++) {
                  nDangerTotal += CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getDangerLevel_WithArmy();
               }

               int tIDOfFisrttSuccesfulMovement = -1;

               for (int i = 0; i < nNumOfPossibleMovements && i < tSortedIDs.size() && nArmy.iArmy > 0; i++) {
                  RegroupArmy_AtPeace tryRegroupArmy = new RegroupArmy_AtPeace(
                     nCivID, nArmy.iProvinceID, listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID
                  );
                  if (tryRegroupArmy.getRouteSize() > 0) {
                     int tArmyToMove = i != nNumOfPossibleMovements && i != tSortedIDs.size() - 1
                        ? (int)Math.ceil(
                           nArmy.iArmy
                              * ((float)CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getDangerLevel_WithArmy() / nDangerTotal)
                        )
                        : nArmy.iArmy;
                     nArmy.iArmy -= tArmyToMove;
                     if (tArmyToMove <= 0) {
                        break;
                     }

                     if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToMove, nCivID, true, false)) {
                        if (tryRegroupArmy.getRouteSize() > 1) {
                           CFG.core
                              .getCiv(nCivID)
                              .civGD
                              .civPlans
                              .armiesMissions
                              .add(
                                 new CivArmyMission_RegroupAfterRecruitment(
                                    nCivID, tryRegroupArmy.getRoute(0), listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID, tArmyToMove
                                 )
                              );
                        }

                        tIDOfFisrttSuccesfulMovement = i;
                     }
                  } else if (tIDOfFisrttSuccesfulMovement >= 0) {
                     tryRegroupArmy = new RegroupArmy_AtPeace(
                        nCivID, nArmy.iProvinceID, listOfPossibleProvinces.get(tSortedIDs.get(tIDOfFisrttSuccesfulMovement)).iProvinceID
                     );
                     if (tryRegroupArmy.getRouteSize() > 0
                        && CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                        if (tryRegroupArmy.getRouteSize() > 1) {
                           CFG.core
                              .getCiv(nCivID)
                              .civGD
                              .civPlans
                              .armiesMissions
                              .add(
                                 new CivArmyMission_RegroupAfterRecruitment(
                                    nCivID,
                                    tryRegroupArmy.getRoute(0),
                                    listOfPossibleProvinces.get(tSortedIDs.get(tIDOfFisrttSuccesfulMovement)).iProvinceID,
                                    nArmy.iArmy
                                 )
                              );
                        }

                        return true;
                     }
                  }
               }

               if (tIDOfFisrttSuccesfulMovement >= 0) {
                  return true;
               }
            } else if (CFG.core.getProv(nArmy.iProvinceID).getCivId() != nCivID) {
               CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
            } else if (!CFG.core.getCiv(nCivID).getCivRegion(CFG.core.getProv(nArmy.iProvinceID).getCivRegionID()).isKeyRegion) {
               CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final int getRegroupArmy_NumOfUnits(int nCivID, int nProvinceID) {
      int out = CFG.core.getProv(nProvinceID).getArmyCivID1(nCivID);

      for (int k = CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
         if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).iProvinceID == nProvinceID) {
            out -= CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).iArmy;
         }
      }

      return out;
   }

   public final float getValue_PositionOfArmy(
      int nCivID,
      List<AI_ProvinceInfo> tempFrontProvinces,
      int i,
      int tMovingArmy,
      float tMaxPotential,
      float tMaxRegion_Potential,
      int tMaxDL,
      int tMaxArmy,
      int numOfUnitsToRecruit_MAX,
      float tMaxRegion_NumOfProvinces
   ) {
      return CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_POTENTIAL * (tempFrontProvinces.get(i).iValue / tMaxPotential)
         + CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_DANGER
            * ((float)CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy() / tMaxDL)
            * (
               1.0F
                  - CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_NUM_OF_UNITS
                  + CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_NUM_OF_UNITS
                     * (
                        1.0F
                           - (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tMovingArmy)
                              / (tMaxArmy + numOfUnitsToRecruit_MAX * CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_NUM_OF_UNITS_RECRUITMENT)
                     )
            )
            * (
               1.0F
                  - CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_REGION_NUM_OF_PROVINCES
                  + CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_REGION_NUM_OF_PROVINCES
                     * CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getRegion_NumOfProvinces()
                     / tMaxRegion_NumOfProvinces
                  - CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_REGION_POTENTIAL
                  + CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_REGION_POTENTIAL
                     * CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialRegion()
                     / tMaxRegion_Potential
            );
   }

   public final void nukeDropBomb(int civID) {
      if (CFG.core.getCiv(civID).civGD.iNukes > 0) {
         try {
            List<Integer> provinces = new ArrayList<>();
            List<Float> score = new ArrayList<>();

            for (int i = CFG.core.getCiv(civID).isAtWarWithCivs.size() - 1; i >= 0; i--) {
               Civilization atWarCivID = CFG.core.getCiv(CFG.core.getCiv(civID).isAtWarWithCivs.get(i));
               if (CFG.core.getCiv(civID).getNumOfProvs() < GameValues.gvAiNuke.NUKE_OR_IF_NUM_OF_PROVINCES_BELOW
                  || (float)atWarCivID.getNumOfProvs() / CFG.core.getCiv(civID).getNumOfProvs() > GameValues.gvAiNuke.NUKE_ONLY_IF_PROVINCE_RATIO_OVER) {
                  for (int j = 0; j < atWarCivID.getNumOfProvs(); j++) {
                     Province province = CFG.core.getProv(atWarCivID.getProvID(j));
                     provinces.add(province.getProvID());
                     score.add(
                        province.getPop().getPops() * GameValues.gvAiNuke.NUKE_SCORE_POPULATION_MODIFIER
                           + province.getEco() * GameValues.gvAiNuke.NUKE_SCORE_ECONOMY_MODIFIER
                     );
                  }
               }
            }

            while (!provinces.isEmpty() && CFG.core.getCiv(civID).civGD.iNukes > 0) {
               int bestID = 0;

               for (int a = provinces.size() - 1; a > 0; a--) {
                  if (score.get(bestID) < score.get(a)) {
                     bestID = a;
                  }
               }

               NukeManager.dropNuke(civID, provinces.get(bestID));
               provinces.remove(bestID);
               score.remove(bestID);
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public final void takeLoanAtWar(int civID) {
      try {
         long incomeThresholdCheck = (long)(CFG.core.getCiv(civID).incomeTaxation + CFG.core.getCiv(civID).incomeProduction)
            * GameValues.gvAiWar.WAR_NO_LOANS_TREASURY_INCOME_RATIO;
         long inflationThresholdCheck = (long)(
            (float)CFG.gameUpdate.getInflationStartsWhenTreasuryExceeds(civID) * GameValues.gvAiWar.WAR_NO_LOANS_TREASURY_THRESHOLD_MODIFIER
         );
         long valueCheck = Math.min(incomeThresholdCheck, inflationThresholdCheck);
         if (CFG.core.getCiv(civID).getNumOfProvs() > GameValues.gvAiWar.WAR_NO_LOANS_MIN_PROVINCES && CFG.core.getCiv(civID).getGold() >= valueCheck) {
            return;
         }

         if (CFG.core.getCiv(civID).civGD.nationalBankBuilt && CFG.core.getCiv(civID).civGD.nationalBankReserves > 0L) {
            long inflationThreshold = CFG.gameUpdate.getInflationStartsWhenTreasuryExceeds(civID);
            long safeSpace = Math.max(0L, inflationThreshold - CFG.core.getCiv(civID).getGold());
            long withdrawAmount = 0L;
            if (CFG.core.getCiv(civID).civGD.nationalBankReserves < NationalBank.getReserveLimit(civID) / 2) {
               withdrawAmount = CFG.core.getCiv(civID).civGD.nationalBankReserves;
            } else {
               withdrawAmount = CFG.core.getCiv(civID).civGD.nationalBankReserves / 2L;
            }

            withdrawAmount = Math.min(withdrawAmount, safeSpace);
            if (withdrawAmount > 0L) {
               CFG.core.getCiv(civID).civGD.nationalBankReserves = Math.max(0L, CFG.core.getCiv(civID).civGD.nationalBankReserves - withdrawAmount);
               CFG.core.getCiv(civID).setGold(CFG.core.getCiv(civID).getGold() + withdrawAmount);
               if (CFG.core.getCiv(civID).getNumOfProvs() > GameValues.gvAiWar.WAR_NO_LOANS_MIN_PROVINCES && CFG.core.getCiv(civID).getGold() >= valueCheck) {
                  return;
               }
            }
         }

         if (CFG.core.getCiv(civID).getLoansSize() < GameValues.gvLoan.LOAN_MAX_NUM_OF_LOANS
            && (
               (float)CFG.core.getCiv(civID).getGold() < Loans.takeLoan_MaxValue(civID) * GameValues.gvAiLoan.LOW_MONEY_RELATIVE_TO_LOAN_MULTIPLIER
                  || CFG.core.getCiv(civID).getGold() < GameValues.gvAiLoan.LOW_MONEY_THRESHOLD
            )) {
            for (int i = CFG.core.getCiv(civID).isAtWarWithCivs.size() - 1; i >= 0; i--) {
               if (CFG.core.getCiv(CFG.core.getCiv(civID).isAtWarWithCivs.get(i)).getNumberOfUnits()
                  > CFG.core.getCiv(civID).getNumberOfUnits() * GameValues.gvAiLoan.ENEMY_ARMY_MODIFIER) {
                  Loans.takeLoan(
                     civID,
                     Loans.takeLoan_MaxValue(civID),
                     GameValues.gvLoan.LOAN_MIN_DURATION
                        + CFG.oR.nextInt(Math.max(1, GameValues.gvLoan.LOAN_MAX_DURATION - GameValues.gvLoan.LOAN_MIN_DURATION))
                  );
               }
            }
         }

         if (CFG.core.getCiv(civID).getLoansFromCivSize() < GameValues.gvLoan.REQUEST_LOAN_MAX_NUM_OF_LOANS
            && (
               (float)CFG.core.getCiv(civID).getGold() < Loans.takeLoan_MaxValue(civID) * GameValues.gvAiLoan.LOW_MONEY_RELATIVE_TO_LOAN_MULTIPLIER
                  || CFG.core.getCiv(civID).getGold() < GameValues.gvAiLoan.LOW_MONEY_THRESHOLD
            )) {
            List<Integer> possibleCivs = new ArrayList<>();

            for (int i = CFG.core.getCiv(civID).civsInRange.size() - 1; i >= 0; i--) {
               if (CFG.core.getCiv(CFG.core.getCiv(civID).civsInRange.get(i).iCivID).getRelationD(civID) > GameValues.gvLoan.REQUEST_LOAN_REQUIRED_RELATION) {
                  possibleCivs.add(CFG.core.getCiv(civID).civsInRange.get(i).iCivID);
               }
            }

            if (!possibleCivs.isEmpty()) {
               for (int a = CFG.core.getCiv(civID).getLoansFromCivSize(); a < GameValues.gvLoan.REQUEST_LOAN_MAX_NUM_OF_LOANS; a++) {
                  int randID = CFG.oR.nextInt(possibleCivs.size());
                  GameManager.sendLoanRequest(
                     possibleCivs.get(randID),
                     civID,
                     Loans.takeLoan_MaxValue(civID),
                     GameValues.gvLoan.REQUEST_LOAN_MIN_DURATION
                        + CFG.oR.nextInt(Math.max(1, GameValues.gvLoan.REQUEST_LOAN_MAX_DURATION - GameValues.gvLoan.REQUEST_LOAN_MIN_DURATION))
                  );
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void regroupArmyAfterRecruitment(int nCivID) {
      for (int k = CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
         if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.REGRUOP_AFTER_RECRUIT
            && CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).canMakeAction(nCivID, 0)
            && CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).action(nCivID)) {
            CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.remove(k);
         }
      }
   }

   public final void defendFromSeaInvasion(int nCivID) {
      List<Integer> provincesToDefend = new ArrayList<>();
      List<Integer> toArmies = new ArrayList<>();

      for (int i = CFG.core.getCiv(nCivID).isAtWarWithCivs.size() - 1; i >= 0; i--) {
         for (int j = 0; j < CFG.core.getCiv(CFG.core.getCiv(nCivID).isAtWarWithCivs.get(i)).moveUnitsSize(); j++) {
            if (CFG.core.getProv(CFG.core.getCiv(CFG.core.getCiv(nCivID).isAtWarWithCivs.get(i)).getMoveUnits(j).getToProvID()).getCivId() == nCivID
               && CFG.core.getProv(CFG.core.getCiv(CFG.core.getCiv(nCivID).isAtWarWithCivs.get(i)).getMoveUnits(j).getFromProviID()).getSeaProv()
               && !CFG.core.getProv(CFG.core.getCiv(CFG.core.getCiv(nCivID).isAtWarWithCivs.get(i)).getMoveUnits(j).getToProvID()).isOccupied()) {
               provincesToDefend.add(CFG.core.getCiv(CFG.core.getCiv(nCivID).isAtWarWithCivs.get(i)).getMoveUnits(j).getToProvID());
               toArmies.add(CFG.core.getCiv(CFG.core.getCiv(nCivID).isAtWarWithCivs.get(i)).getMoveUnits(j).getNumberOfUnits());
            }
         }
      }

      while (!provincesToDefend.isEmpty()) {
         int tBest = 0;

         for (int j = 1; j < provincesToDefend.size(); j++) {
            if (CFG.core.getProv(provincesToDefend.get(tBest)).getPotential() < CFG.core.getProv(provincesToDefend.get(j)).getPotential()) {
               tBest = j;
            }
         }

         if (CFG.core.getProv(provincesToDefend.get(tBest)).getArmyCivID1(nCivID) < toArmies.get(tBest)) {
            int requiredArmy = toArmies.get(tBest) - CFG.core.getProv(provincesToDefend.get(tBest)).getArmyCivID1(nCivID);
            requiredArmy = (int)Math.ceil(
               requiredArmy
                  * (
                     GameValues.gvAiArmy.DEFEND_FROM_SEA_INVASION_REQUIRED_ARMY_MODIFIER
                        + CFG.oR.nextInt(GameValues.gvAiArmy.DEFEND_FROM_SEA_INVASION_REQUIRED_ARMY_MODIFIER_RANDOM_1000) / 1000.0F
                  )
            );
            if (CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT) {
               if (CFG.core.getCiv(nCivID).getGold() < GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * requiredArmy
                  && CFG.core.getCiv(nCivID).getMovemPoints()
                     >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT + GameValues.gvLoan.COST_TAKE_LOAN) {
                  int toTake = (int)(GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * requiredArmy - CFG.core.getCiv(nCivID).getGold());
                  if (CFG.core.getCiv(nCivID).getGold() + toTake > GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT) {
                     Loans.takeLoan(nCivID, toTake, GameValues.gvLoan.LOAN_MIN_DURATION);
                  }
               }

               if (CFG.core.getCiv(nCivID).getGold() > GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                  && CFG.core.getCiv(nCivID).recruitArmy_AI(provincesToDefend.get(tBest), requiredArmy)) {
               }
            }
         }

         provincesToDefend.remove(tBest);
         toArmies.remove(tBest);
         if (CFG.core.getCiv(nCivID).getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE) {
            break;
         }
      }
   }

   public final void moveAtWar(int nCivID) {
      Civilization civ = CFG.core.getCiv(nCivID);

      try {
         List<AI_ProvinceInfo_War> tempFrontProvinces = new ArrayList<>();
         int a = 0;

         while (a < civ.isAtWarWithCivs.size()) {
            a++;
         }

         for (int i = civ.lFrontLines.size() - 1; i >= 0; i--) {
            AI_Frontline frontLineI = civ.lFrontLines.get(i);
            if (CFG.core.getCivsAtWar(nCivID, frontLineI.iWithCivID)) {
               for (int k = frontLineI.lProvinces.size() - 1; k >= 0; k--) {
                  boolean add = true;

                  for (int o = tempFrontProvinces.size() - 1; o >= 0; o--) {
                     if (tempFrontProvinces.get(o).iProvinceID == frontLineI.lProvinces.get(k)) {
                        add = false;
                        break;
                     }
                  }

                  if (add) {
                     tempFrontProvinces.add(
                        new AI_ProvinceInfo_War(
                           frontLineI.lProvinces.get(k), this.getPotential_BasedOnNeighboringProvs(frontLineI.lProvinces.get(k), nCivID), true
                        )
                     );
                  }
               }
            }
         }

         for (int o = 0; o < civ.civGD.iVassalsSize; o++) {
            Civilization civVassalO = CFG.core.getCiv(civ.civGD.vassals.get(o).iCivID);

            for (int i = civVassalO.lFrontLines.size() - 1; i >= 0; i--) {
               AI_Frontline frontlineVassalOI = civVassalO.lFrontLines.get(i);
               if (CFG.core.getCivsAtWar(nCivID, frontlineVassalOI.iWithCivID)) {
                  for (int k = frontlineVassalOI.lProvinces.size() - 1; k >= 0; k--) {
                     boolean add = true;

                     for (int u = tempFrontProvinces.size() - 1; u >= 0; u--) {
                        if (tempFrontProvinces.get(u).iProvinceID == frontlineVassalOI.lProvinces.get(k)) {
                           add = false;
                           break;
                        }
                     }

                     if (add) {
                        tempFrontProvinces.add(
                           new AI_ProvinceInfo_War(
                              frontlineVassalOI.lProvinces.get(k),
                              this.getPotential_BasedOnNeighboringProvs(frontlineVassalOI.lProvinces.get(k), civ.civGD.vassals.get(o).iCivID),
                              false
                           )
                        );
                     }
                  }
               }
            }
         }

         if (civ.getPuppetOfCiv() != nCivID) {
            Civilization civLord = CFG.core.getCiv(civ.getPuppetOfCiv());

            for (int i = civLord.lFrontLines.size() - 1; i >= 0; i--) {
               AI_Frontline frontLineLordI = civLord.lFrontLines.get(i);
               if (CFG.core.getCivsAtWar(nCivID, frontLineLordI.iWithCivID)) {
                  for (int k = frontLineLordI.lProvinces.size() - 1; k >= 0; k--) {
                     boolean add = true;

                     for (int o = tempFrontProvinces.size() - 1; o >= 0; o--) {
                        if (tempFrontProvinces.get(o).iProvinceID == frontLineLordI.lProvinces.get(k)) {
                           add = false;
                           break;
                        }
                     }

                     if (add) {
                        tempFrontProvinces.add(
                           new AI_ProvinceInfo_War(
                              frontLineLordI.lProvinces.get(k),
                              this.getPotential_BasedOnNeighboringProvs(frontLineLordI.lProvinces.get(k), civ.getPuppetOfCiv()),
                              false
                           )
                        );
                     }
                  }
               }
            }
         }

         if (civ.getAlliance() > 0) {
            Alliance civAlliance = CFG.core.getAlliance(civ.getAlliance());

            for (int o = 0; o < civAlliance.getCivilizationsSize(); o++) {
               Civilization civAllyO = CFG.core.getCiv(civAlliance.getCivilization(o));
               if (civAlliance.getCivilization(o) != nCivID) {
                  for (int i = civAllyO.lFrontLines.size() - 1; i >= 0; i--) {
                     AI_Frontline frontlineAllyOI = civAllyO.lFrontLines.get(i);
                     if (CFG.core.getCivsAtWar(nCivID, frontlineAllyOI.iWithCivID)) {
                        for (int k = frontlineAllyOI.lProvinces.size() - 1; k >= 0; k--) {
                           boolean add = true;

                           for (int u = tempFrontProvinces.size() - 1; u >= 0; u--) {
                              if (tempFrontProvinces.get(u).iProvinceID == frontlineAllyOI.lProvinces.get(k)) {
                                 add = false;
                                 break;
                              }
                           }

                           if (add) {
                              tempFrontProvinces.add(
                                 new AI_ProvinceInfo_War(
                                    frontlineAllyOI.lProvinces.get(k),
                                    this.getPotential_BasedOnNeighboringProvs(frontlineAllyOI.lProvinces.get(k), civAlliance.getCivilization(o)),
                                    false
                                 )
                              );
                           }
                        }
                     }
                  }
               }
            }
         }

         try {
            for (Entry<Integer, Civilization.DiplomacyData> entry : civ.militaryAccess.entrySet()) {
               for (int i = CFG.core.getCiv(entry.getKey()).lFrontLines.size() - 1; i >= 0; i--) {
                  AI_Frontline frontlineMilitaryAccessI = CFG.core.getCiv(entry.getKey()).lFrontLines.get(i);
                  if (CFG.core.getCivsAtWar(nCivID, frontlineMilitaryAccessI.iWithCivID)) {
                     for (int k = frontlineMilitaryAccessI.lProvinces.size() - 1; k >= 0; k--) {
                        boolean add = true;

                        for (int o = tempFrontProvinces.size() - 1; o >= 0; o--) {
                           if (tempFrontProvinces.get(o).iProvinceID == frontlineMilitaryAccessI.lProvinces.get(k)) {
                              add = false;
                              break;
                           }
                        }

                        if (add) {
                           tempFrontProvinces.add(
                              new AI_ProvinceInfo_War(
                                 frontlineMilitaryAccessI.lProvinces.get(k),
                                 this.getPotential_BasedOnNeighboringProvs(frontlineMilitaryAccessI.lProvinces.get(k), entry.getKey()),
                                 false
                              )
                           );
                        }
                     }
                  }
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         if (!tempFrontProvinces.isEmpty()) {
            a = 1;
            float tMaxPotential = 1.0F;
            List<Integer> tMovingArmy_toFrontProvince = new ArrayList<>();
            int tMaxArmy = 1;
            float tMaxRegion_NumOfProvinces = 1.0F;
            float tMaxRegion_Potential = 1.0F;
            List<Integer> lFrontIDsWithArmies = new ArrayList<>();
            int i = tempFrontProvinces.size() - 1;
            int tempMovingArmy = 0;

            while (i >= 0) {
               Province provinceI = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID);
               if (tempFrontProvinces.get(i).iValue > tMaxPotential) {
                  tMaxPotential = tempFrontProvinces.get(i).iValue;
               }

               if (provinceI.getDangerLevel_WithArmy() > a) {
                  a = provinceI.getDangerLevel_WithArmy();
               }

               if (provinceI.getRegion_NumOfProvinces() > tMaxRegion_NumOfProvinces) {
                  tMaxRegion_NumOfProvinces = provinceI.getRegion_NumOfProvinces();
               }

               if (provinceI.getPotentialRegion() > tMaxRegion_Potential) {
                  tMaxRegion_Potential = provinceI.getPotentialRegion();
               }

               tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, tempFrontProvinces.get(i).iProvinceID);
               tMovingArmy_toFrontProvince.add(tempMovingArmy);
               int provinceArmy = CFG.core.getProvinceArmy(tempFrontProvinces.get(i).iProvinceID);
               if (provinceArmy + tempMovingArmy > tMaxArmy) {
                  tMaxArmy = provinceArmy + tempMovingArmy;
               }

               i--;
            }

            for (int ix = tempFrontProvinces.size() - 1; ix >= 0; ix--) {
               Province provinceI = CFG.core.getProv(tempFrontProvinces.get(ix).iProvinceID);
               tempFrontProvinces.get(ix).iValue = (
                        civ.civGD.civPers.WAR_POTENTIAL * (tempFrontProvinces.get(ix).iValue / tMaxPotential)
                           + civ.civGD.civPers.WAR_DANGER * ((float)provinceI.getDangerLevel_WithArmy() / a)
                           + (
                              1.0F
                                 - civ.civGD.civPers.WAR_REGION_NUM_OF_PROVINCES
                                 + civ.civGD.civPers.WAR_REGION_NUM_OF_PROVINCES * provinceI.getRegion_NumOfProvinces() / tMaxRegion_NumOfProvinces
                                 - civ.civGD.civPers.WAR_REGION_POTENTIAL
                                 + civ.civGD.civPers.WAR_REGION_POTENTIAL * provinceI.getPotentialRegion() / tMaxRegion_Potential
                           )
                     )
                     * (
                        1.0F
                           - civ.civGD.civPers.WAR_ATTACK_DISTANCE
                              * Distance.getDistanceFromAToB_PercOfMax(CFG.gameUpdate.getAdministration_Capital(nCivID), tempFrontProvinces.get(ix).iProvinceID)
                     )
                  + (
                     1.0F
                        - civ.civGD.civPers.WAR_NUM_OF_UNITS
                        + civ.civGD.civPers.WAR_NUM_OF_UNITS
                           * (1.0F - (float)(CFG.core.getProvinceArmy(tempFrontProvinces.get(ix).iProvinceID) + tMovingArmy_toFrontProvince.get(ix)) / tMaxArmy)
                           * (provinceI.getNeighProvinceOfCivWasLost() > 0 ? 0.55F + CFG.oR.nextInt(30) / 100.0F : 1.0F)
                  );
            }

            List<AI_ProvinceInfo_War> sortedFrontProvinces = new ArrayList<>();

            for (int tID = 0; !tempFrontProvinces.isEmpty(); tID++) {
               int tBest = 0;
               int ix = 1;

               for (int iSize = tempFrontProvinces.size(); ix < iSize; ix++) {
                  if (tempFrontProvinces.get(tBest).iValue < tempFrontProvinces.get(ix).iValue) {
                     tBest = ix;
                  } else if (tempFrontProvinces.get(tBest).iValue == tempFrontProvinces.get(ix).iValue && CFG.oR.nextInt(100) < 50) {
                     tBest = ix;
                  }
               }

               if (CFG.core.getProv(tempFrontProvinces.get(tBest).iProvinceID).getArmyCivID1(nCivID) > 0) {
                  lFrontIDsWithArmies.add(tID);
               }

               sortedFrontProvinces.add(tempFrontProvinces.get(tBest));
               tempFrontProvinces.remove(tBest);
            }

            this.moveAtWar_Regroup(nCivID, sortedFrontProvinces, lFrontIDsWithArmies);
            if (civ.getGold() > GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT && civ.iBudget > 0) {
               boolean canRecruitAndMove = lFrontIDsWithArmies.size() * 1.75F * CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE
                  <= civ.getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_RECRUIT;
               if (canRecruitAndMove
                  || (float)(civ.getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT)
                        * (
                           civ.civGD.moveAtWar_ProvincesLostAndConquered_LastTurn < 0
                              ? 0.16F + 0.03F * civ.civGD.moveAtWar_ProvincesLostAndConquered_LastTurn
                              : (civ.civGD.moveAtWar_ArmyFullyRecruitedLastTurn ? 0.6F : 0.75F)
                        )
                     > civ.getNumberOfUnits()
                  || civ.civGD.moveAtWar_ProvincesLostAndConquered_LastTurn < -3
                  || civ.getNumOfProvs() < 3
                  || CFG.oR.nextInt(100) < 6) {
                  this.moveAtWar_Recruit(nCivID, sortedFrontProvinces, lFrontIDsWithArmies, false);
               }

               civ.civGD.moveAtWar_ArmyFullyRecruitedLastTurn = false;
            }

            int numOfPossibleMoves = civ.getMovemPoints() / CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE;
            if (numOfPossibleMoves > 0) {
               List<Float> lScores = new ArrayList<>();
               float score_MaxArmy = 1.0F;
               float score_MaxPotenialProvinces = 1.0F;

               for (int ix = lFrontIDsWithArmies.size() - 1; ix >= 0; ix--) {
                  if (CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(ix)).iProvinceID).getArmyCivID1(nCivID)
                     < CFG.MIN_ARMY_REQUIRED_TO_ATTACK) {
                     lFrontIDsWithArmies.remove(ix);
                  }
               }

               for (int ix = lFrontIDsWithArmies.size() - 1; ix >= 0; ix--) {
                  Province provinceSortedI = CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(ix)).iProvinceID);
                  if (score_MaxArmy < provinceSortedI.getArmyCivID1(nCivID)) {
                     score_MaxArmy = provinceSortedI.getArmyCivID1(nCivID);
                  }

                  if (score_MaxPotenialProvinces < provinceSortedI.getPotentialModified_WAR_MoveFrom(nCivID)) {
                     score_MaxPotenialProvinces = provinceSortedI.getPotentialModified_WAR_MoveFrom(nCivID);
                  }
               }

               for (int ix = 0; ix < lFrontIDsWithArmies.size(); ix++) {
                  Province provinceSortedI = CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(ix)).iProvinceID);
                  lScores.add(
                     civ.civGD.civPers.WAR_ATTACK_SCORE_ARMY * provinceSortedI.getArmyCivID1(nCivID) / score_MaxArmy
                        + civ.civGD.civPers.WAR_ATTACK_SCORE_POTENTIAL * provinceSortedI.getPotentialModified_WAR_MoveFrom(nCivID) / score_MaxPotenialProvinces
                        + (provinceSortedI.getWasConquered() > 0 ? civ.civGD.civPers.WAR_ATTACK_SCORE_WAS_CONQUERED : 0.0F)
                        + (provinceSortedI.getIsNotSuppliedForXTurns() > 0 ? 0.275F + 2.5F * provinceSortedI.getArmyCivID1(nCivID) / score_MaxArmy : 0.0F)
                  );
               }

               List<Integer> tSorted = new ArrayList<>();
               List<Integer> tempIDs = new ArrayList<>();

               for (int ix = lFrontIDsWithArmies.size() - 1; ix >= 0; ix--) {
                  tempIDs.add(ix);
               }

               while (!tempIDs.isEmpty()) {
                  int tBest = 0;

                  for (int ix = tempIDs.size() - 1; ix > 0; ix--) {
                     if (lScores.get(tempIDs.get(tBest)) < lScores.get(tempIDs.get(ix))) {
                        tBest = ix;
                     }
                  }

                  tSorted.add(tempIDs.get(tBest));
                  tempIDs.remove(tBest);
               }

               int ix = 0;

               for (int iSize = tSorted.size(); ix < iSize; ix++) {
                  lScores.clear();
                  tempIDs.clear();
                  if (CFG.oR.nextInt(100) < 65) {
                     Province provinceFrontArmy = CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID);

                     for (int j = 0; j < provinceFrontArmy.getNeighProvincesSize(); j++) {
                        int neighID = provinceFrontArmy.getNeighProvinces(j);
                        if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(neighID).getCivId()) && !civ.isMovingUnitsToProvID(neighID)) {
                           tempIDs.add(neighID);
                           lScores.add(this.moveAtWar_AttackTo_Score(nCivID, neighID));
                        }
                     }
                  }

                  if (tempIDs.isEmpty()) {
                     Province provinceFrontArmy = CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID);

                     for (int j = 0; j < provinceFrontArmy.getNeighProvincesSize(); j++) {
                        int neighID = provinceFrontArmy.getNeighProvinces(j);
                        if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(neighID).getCivId())) {
                           tempIDs.add(neighID);
                           lScores.add(this.moveAtWar_AttackTo_Score(nCivID, neighID) * (civ.isMovingUnitsToProvID(neighID) ? 0.625F : 1.0F));
                        }
                     }
                  }

                  if (CFG.AI_PLUNDER_ENABLED
                     && !CFG.core.getCiv(nCivID).getIsPlayer()
                     && CFG.oR.nextInt(100) < GameValues.gvAiWar.PLUNDER_AT_WAR_CHANCE_100
                     && this.plunderProvince(nCivID, sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID)) {
                     int maxArmy = this.getRegroupArmy_NumOfUnits(nCivID, sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID);
                     maxArmy = (int)Math.max(
                        Plunder.plunderEfficiency_RequiredMAX(nCivID, sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID), maxArmy
                     );
                     Plunder.plunderProvince(nCivID, sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID, maxArmy);
                  }

                  if (!tempIDs.isEmpty()) {
                     if (tempIDs.size() > 1 && civ.getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE * 2) {
                        int tArmyToMove = this.getRegroupArmy_NumOfUnits(nCivID, sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID);
                        if (tArmyToMove > 0) {
                           int numOfMoves = civ.getMovemPoints() / CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE;
                           List<Integer> sortedMoveTo = new ArrayList<>();
                           List<Integer> tData = new ArrayList<>();

                           for (int o = lScores.size() - 1; o >= 0; o--) {
                              tData.add(o);
                           }

                           while (!tData.isEmpty()) {
                              int tBest = 0;

                              for (int o = tData.size() - 1; o > 0; o--) {
                                 if (lScores.get(tData.get(tBest)) < lScores.get(tData.get(o))) {
                                    tBest = o;
                                 }
                              }

                              sortedMoveTo.add(tData.get(tBest));
                              tData.remove(tBest);
                           }

                           numOfMoves = Math.min(numOfMoves, tempIDs.size());
                           float totalScore = 0.0F;

                           for (int o = 0; o < sortedMoveTo.size(); o++) {
                              totalScore += lScores.get(sortedMoveTo.get(o));
                           }

                           List<Boolean> checkJoinProvinces = new ArrayList<>();

                           for (int o = 0; o < numOfMoves; o++) {
                              int armyToMove_PRE = (int)Math.ceil(tArmyToMove * lScores.get(o) / totalScore);
                              if (CFG.core.getProv(tempIDs.get(sortedMoveTo.get(o))).getWasAttacked() > 0
                                 || CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID).getLvlOfWatchTower() > 0
                                    && CFG.core.getProv(tempIDs.get(sortedMoveTo.get(o))).getLvlOfFort() <= 0) {
                                 int enemyArmy = (int)(
                                    (
                                          CFG.core.getProvinceArmy(tempIDs.get(sortedMoveTo.get(o)))
                                             + this.getEnemyArmy_ExtraMovedArmy(tempIDs.get(sortedMoveTo.get(o)))
                                       )
                                       * 1.05F
                                 );
                                 if (armyToMove_PRE < enemyArmy) {
                                    if (CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID).getArmyCivID1(nCivID)
                                       > enemyArmy) {
                                       armyToMove_PRE = (int)Math.min(
                                          CFG.core
                                             .getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID)
                                             .getArmyCivID1(nCivID),
                                          CFG.core.getProvinceArmy(tempIDs.get(sortedMoveTo.get(o))) * (1.04F + CFG.oR.nextInt(20) / 100.0F)
                                       );
                                       tArmyToMove -= armyToMove_PRE;
                                       totalScore = Math.max(1.0F, totalScore - lScores.get(o));
                                    } else if (enemyArmy
                                       >= CFG.core.getProvinceArmy(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID)) {
                                       int armyJoinProvinces = 0;

                                       for (int m = 0; m < CFG.core.getProv(tempIDs.get(sortedMoveTo.get(o))).getNeighProvincesSize(); m++) {
                                          if (CFG.core.getProv(tempIDs.get(sortedMoveTo.get(o))).getNeighProvinces(m)
                                             != sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID) {
                                             armyJoinProvinces += CFG.core
                                                .getProv(CFG.core.getProv(tempIDs.get(sortedMoveTo.get(o))).getNeighProvinces(m))
                                                .getArmyCivID1(nCivID);
                                          }
                                       }

                                       if (enemyArmy >= armyToMove_PRE + armyJoinProvinces) {
                                          checkJoinProvinces.add(false);
                                          continue;
                                       }
                                    }
                                 }
                              }

                              checkJoinProvinces.add(true);
                              if (!CFG.gameAction
                                 .moveArmyAction(
                                    sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID,
                                    tempIDs.get(sortedMoveTo.get(o)),
                                    armyToMove_PRE,
                                    nCivID,
                                    true,
                                    false
                                 )) {
                                 break;
                              }
                           }

                           if (CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE_SAME_PROVINCE <= civ.getMovemPoints()) {
                              for (int k = 0; k < checkJoinProvinces.size(); k++) {
                                 if (checkJoinProvinces.get(k)) {
                                    for (int o = 0; o < numOfMoves; o++) {
                                       Province provinceSortedO = CFG.core.getProv(tempIDs.get(sortedMoveTo.get(o)));

                                       for (int m = 0; m < provinceSortedO.getNeighProvincesSize(); m++) {
                                          Province provinceNeighM = CFG.core.getProv(provinceSortedO.getNeighProvinces(m));
                                          if (provinceNeighM.getArmyCivID1(nCivID) > 0
                                             && (
                                                provinceNeighM.getCivId() != nCivID
                                                   || this.moveAtWar_NumOfNotCoveredNeighEnemyProvinces(nCivID, provinceSortedO.getNeighProvinces(m)) <= 1
                                             )
                                             && !CFG.gameAction
                                                .moveArmyAction(
                                                   provinceSortedO.getNeighProvinces(m),
                                                   tempIDs.get(sortedMoveTo.get(o)),
                                                   provinceNeighM.getArmyCivID1(nCivID),
                                                   nCivID,
                                                   true,
                                                   false
                                                )
                                             && civ.getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE_SAME_PROVINCE) {
                                             break;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int tBestMoveTo = 0;

                        for (int o = lScores.size() - 1; o > 0; o--) {
                           if (lScores.get(tBestMoveTo) < lScores.get(o)) {
                              tBestMoveTo = o;
                           }
                        }

                        float totalScore = 0.0F;

                        for (int k = tempIDs.size() - 1; k >= 0; k--) {
                           if (!civ.isMovingUnitsToProvID(tempIDs.get(k))) {
                              totalScore += lScores.get(k);
                           }
                        }

                        int armyToMove_PRE;
                        if (totalScore > 0.0F && CFG.oR.nextInt(100) < 90) {
                           armyToMove_PRE = (int)Math.ceil(
                              CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID).getArmyCivID1(nCivID)
                                 * lScores.get(tBestMoveTo)
                                 / totalScore
                           );
                        } else {
                           armyToMove_PRE = CFG.core
                              .getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID)
                              .getArmyCivID1(nCivID);
                        }

                        Province provinceTempBestMoveTo = CFG.core.getProv(tempIDs.get(tBestMoveTo));
                        if (provinceTempBestMoveTo.getWasAttacked() > 0
                           || CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID).getLvlOfWatchTower() > 0
                              && provinceTempBestMoveTo.getLvlOfFort() <= 0) {
                           int enemyArmy = (int)(
                              (CFG.core.getProvinceArmy(tempIDs.get(tBestMoveTo)) + this.getEnemyArmy_ExtraMovedArmy(tempIDs.get(tBestMoveTo))) * 1.05F
                           );
                           if (armyToMove_PRE < enemyArmy) {
                              if (CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID).getArmyCivID1(nCivID)
                                 > enemyArmy) {
                                 armyToMove_PRE = (int)Math.min(
                                    CFG.core.getProv(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID).getArmyCivID1(nCivID),
                                    CFG.core.getProvinceArmy(tempIDs.get(tBestMoveTo)) * (1.04F + CFG.oR.nextInt(20) / 100.0F)
                                 );
                              } else if (enemyArmy >= CFG.core.getProvinceArmy(sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID)) {
                                 int armyJoinProvinces = 0;

                                 for (int m = 0; m < provinceTempBestMoveTo.getNeighProvincesSize(); m++) {
                                    if (provinceTempBestMoveTo.getNeighProvinces(m)
                                       != sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID) {
                                       armyJoinProvinces += CFG.core.getProv(provinceTempBestMoveTo.getNeighProvinces(m)).getArmyCivID1(nCivID);
                                    }
                                 }

                                 if (enemyArmy >= armyToMove_PRE + armyJoinProvinces) {
                                    continue;
                                 }
                              }
                           }
                        }

                        if (!CFG.gameAction
                           .moveArmyAction(
                              sortedFrontProvinces.get(lFrontIDsWithArmies.get(tSorted.get(ix))).iProvinceID,
                              tempIDs.get(tBestMoveTo),
                              armyToMove_PRE,
                              nCivID,
                              true,
                              false
                           )) {
                           if (civ.getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE) {
                              break;
                           }
                        } else {
                           Province provinceBestMoveTo = CFG.core.getProv(tempIDs.get(tBestMoveTo));

                           for (int m = 0; m < provinceBestMoveTo.getNeighProvincesSize(); m++) {
                              Province provinceNeighM = CFG.core.getProv(provinceBestMoveTo.getNeighProvinces(m));
                              if (provinceNeighM.getArmyCivID1(nCivID) > 0
                                 && (
                                    provinceNeighM.getCivId() != nCivID
                                       || this.moveAtWar_NumOfNotCoveredNeighEnemyProvinces(nCivID, provinceBestMoveTo.getNeighProvinces(m)) <= 1
                                 )
                                 && !CFG.gameAction
                                    .moveArmyAction(
                                       provinceBestMoveTo.getNeighProvinces(m),
                                       tempIDs.get(tBestMoveTo),
                                       provinceNeighM.getArmyCivID1(nCivID),
                                       nCivID,
                                       true,
                                       false
                                    )
                                 && civ.getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE) {
                                 break;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else if (civ.civGD.iNextCheckMilitaryAccessTurnID <= GameCalendar.TURNID && CFG.oR.nextInt(100) < 72) {
            List<Integer> askForAccess = new ArrayList<>();

            for (int i = civ.lFrontLines.size() - 1; i >= 0; i--) {
               AI_Frontline frontlineAskI = civ.lFrontLines.get(i);
               if (!CFG.core.getCivsAtWar(nCivID, frontlineAskI.iWithCivID)) {
                  for (int j = CFG.core.getCiv(frontlineAskI.iWithCivID).lFrontLines.size() - 1; j >= 0; j--) {
                     if (CFG.core.getCivsAtWar(nCivID, CFG.core.getCiv(frontlineAskI.iWithCivID).lFrontLines.get(j).iWithCivID)
                        && (
                           civ.iBudget > CFG.core.getCiv(CFG.core.getCiv(frontlineAskI.iWithCivID).lFrontLines.get(j).iWithCivID).iBudget
                              || CFG.oR.nextInt(100) < 6
                        )) {
                        boolean wasAdded = false;

                        for (int z = askForAccess.size() - 1; z >= 0; z--) {
                           if (askForAccess.get(z) == frontlineAskI.iWithCivID) {
                              wasAdded = true;
                              break;
                           }
                        }

                        if (!wasAdded) {
                           askForAccess.add(frontlineAskI.iWithCivID);
                        }
                     }
                  }
               }
            }

            if (!askForAccess.isEmpty()) {
               while (!askForAccess.isEmpty() && civ.getDiploPoints() >= GameValues.gvDipMilitaryAccess.COST_OFFER_MILITARY_ACCESS_ASK_DIPLOMACY_POINTS) {
                  int tRand = CFG.oR.nextInt(askForAccess.size());
                  if (CFG.core.getMilitaryAccess(nCivID, askForAccess.get(tRand)) <= 10
                     && !civ.messageWasSent(askForAccess.get(tRand), MessageType.MILITARY_ACCESS_ASK)) {
                     GameManager.sendMilitaryAccess_AskProposal(
                        askForAccess.get(tRand), nCivID, GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS
                     );
                  }

                  askForAccess.remove(tRand);
               }

               civ.civGD.iNextCheckMilitaryAccessTurnID = GameCalendar.TURNID + 6 + CFG.oR.nextInt(20);
            }
         } else if (civ.civGD.iNextCheckMilitaryAccessSeaTurnID <= GameCalendar.TURNID) {
            List<Integer> askForAccess2 = new ArrayList<>();

            for (int i = civ.isAtWarWithCivs.size() - 1; i >= 0; i--) {
               Civilization civAtWarI = CFG.core.getCiv(civ.isAtWarWithCivs.get(i));
               if (civ.iBudget > civAtWarI.iBudget && civAtWarI.getSeaAccess() == 0) {
                  for (int z = civAtWarI.lFrontLines.size() - 1; z >= 0; z--) {
                     if (!CFG.core.getCivsAtWar(nCivID, civAtWarI.lFrontLines.get(z).iWithCivID)
                        && CFG.core.getCiv(civAtWarI.lFrontLines.get(z).iWithCivID).getSeaAccess() > 0) {
                        boolean wasAdded = false;

                        for (int o = askForAccess2.size() - 1; o >= 0; o--) {
                           if (askForAccess2.get(o) == civAtWarI.lFrontLines.get(z).iWithCivID) {
                              wasAdded = true;
                              break;
                           }
                        }

                        if (!wasAdded) {
                           askForAccess2.add(civAtWarI.lFrontLines.get(z).iWithCivID);
                        }
                     }
                  }
               }
            }

            if (!askForAccess2.isEmpty()) {
               while (!askForAccess2.isEmpty() && civ.getDiploPoints() >= GameValues.gvDipMilitaryAccess.COST_OFFER_MILITARY_ACCESS_ASK_DIPLOMACY_POINTS) {
                  int tRand = CFG.oR.nextInt(askForAccess2.size());
                  if (CFG.core.getMilitaryAccess(nCivID, askForAccess2.get(tRand)) <= 10
                     && !civ.messageWasSent(askForAccess2.get(tRand), MessageType.MILITARY_ACCESS_ASK)) {
                     GameManager.sendMilitaryAccess_AskProposal(
                        askForAccess2.get(tRand), nCivID, GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS
                     );
                  }

                  askForAccess2.remove(tRand);
               }
            }

            civ.civGD.iNextCheckMilitaryAccessSeaTurnID = GameCalendar.TURNID + 6 + CFG.oR.nextInt(20);
         }

         if (GameValues.gvAiWar.USE_NEW_NAVAL_INVASION) {
            this.moveAtWar_AtSea_New(nCivID);
         } else {
            this.moveAtWar_AtSea(nCivID);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final boolean plunderProvince(int nCivID, int nProvinceID) {
      if (CFG.core.getProv(nProvinceID).isOccupied()
         && !CFG.core.getProv(nProvinceID).getCores().getHaveACore(nCivID)
         && CFG.core.getProv(nProvinceID).getArmyCivID1(nCivID) < CFG.core.getCiv(nCivID).getNumberOfUnits() * 0.235F
         && CFG.core.getCiv(nCivID).civGD.iPlunder_LastTurnID <= GameCalendar.TURNID) {
         int possibleArmy = this.getRegroupArmy_NumOfUnits(nCivID, nProvinceID);
         if (possibleArmy / Plunder.plunderEfficiency_RequiredMAX(nCivID, nProvinceID) > 0.45F
            && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_PLUNDER <= CFG.core.getCiv(nCivID).getMovemPoints()) {
            if (CFG.oAI.getAIStyle(CFG.core.getCiv(nCivID).getAIStyleID()).PERSONALITY_PLUNDER_MIN
                  + CFG.oR.nextInt(CFG.oAI.getAIStyle(CFG.core.getCiv(nCivID).getAIStyleID()).PERSONALITY_PLUNDER_RANDOM) / 1000.0F
               > CFG.oR.nextInt(1000) / 1000.0F) {
               if (CFG.oR.nextInt(100) < this.PERSONALITY_PLUNDER_LOCK) {
                  CFG.core.getCiv(nCivID).civGD.iPlunder_LastTurnID = GameCalendar.TURNID + 3 + CFG.oR.nextInt(5);
               } else {
                  CFG.core.getCiv(nCivID).civGD.iPlunder_LastTurnID = GameCalendar.TURNID + 3 + CFG.oR.nextInt(5);
               }

               return true;
            }

            return true;
         }
      }

      return false;
   }

   public final int getEnemyArmy_ExtraMovedArmy(int nProvinceID) {
      int out = 0;
      Province province = CFG.core.getProv(nProvinceID);

      for (int i = 0; i < province.getCivsSize(); i++) {
         for (int j = 0; j < CFG.core.getCiv(province.getCivId(i)).moveUnitsSize(); j++) {
            if (CFG.core.getCiv(province.getCivId(i)).getMoveUnits(j).getFromProviID() == nProvinceID) {
               out += CFG.core.getCiv(province.getCivId(i)).getMoveUnits(j).getNumberOfUnits();
            }
         }
      }

      return out;
   }

   public final int moveAtWar_AtSea_RunMissions(int nCivID) {
      int outActiveMissions = 0;
      Civilization civ = CFG.core.getCiv(nCivID);

      for (int k = civ.civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
         if (civ.civGD.civPlans.armiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.NAVAL_INVASION
            && civ.civGD.civPlans.armiesMissions.get(k).canMakeAction(nCivID, 0)) {
            if (civ.civGD.civPlans.armiesMissions.get(k).action(nCivID)) {
               civ.civGD.civPlans.armiesMissions.remove(k);
            } else if (civ.civGD.civPlans.armiesMissions.get(k).iObsolete <= 0) {
               civ.civGD.civPlans.armiesMissions.remove(k);
            } else {
               outActiveMissions++;
            }
         }
      }

      return outActiveMissions;
   }

   public final void moveAtWar_AtSea_New(int nCivID) {
      Civilization civ = CFG.core.getCiv(nCivID);

      for (int k = civ.civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
         if (civ.civGD.civPlans.armiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.NAVAL_INVASION) {
         }
      }

      try {
         if (civ.getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE) {
            int numOfCurrentInvasions = this.moveAtWar_AtSea_RunMissions(nCivID);
            if (GameCalendar.TURNID <= civ.civGD.iNextPossibleNavalInvasionTurnID) {
               return;
            }

            if ((civ.getBordersWithEnemy() == 1 || civ.getBordersWithEnemy() == 2 && CFG.oR.nextInt(100) < 75)
               && numOfCurrentInvasions >= GameValues.gvAiWar.NAVAL_INVASION_LIMIT) {
               return;
            }

            if (numOfCurrentInvasions >= Math.max(1.0F, civ.getNumOfProvs() / 10.0F)) {
               return;
            }

            if (civ.getBordersWithEnemy() == 0) {
               boolean canBuildPort = BuildingsManager.canBuildPort(civ.getProvID(0));
               if (civ.getSeaAccess_PortProvinces_Size() == 0 && !canBuildPort) {
                  return;
               }

               if (civ.getSeaAccess() > 0) {
                  List<Integer> civsAtWarWithSeaAccessToo = new ArrayList<>();

                  for (int i = civ.isAtWarWithCivs.size() - 1; i >= 0; i--) {
                     if (CFG.core.getCiv(civ.isAtWarWithCivs.get(i)).getSeaAccess() > 0) {
                        civsAtWarWithSeaAccessToo.add(civ.isAtWarWithCivs.get(i));
                     }
                  }

                  if (!civsAtWarWithSeaAccessToo.isEmpty()) {
                     List<Boolean> haveAccessToBasins = new ArrayList<>();
                     List<List<Integer>> possibleProvinceMoveTo_OwnProvinces = new ArrayList<>();
                     List<List<Integer>> possibleProvinceMoveTo = new ArrayList<>();

                     for (int i = 0; i < CFG.map.numOfBasins; i++) {
                        haveAccessToBasins.add(false);
                        possibleProvinceMoveTo_OwnProvinces.add(new ArrayList<>());
                        possibleProvinceMoveTo.add(new ArrayList<>());
                     }

                     if (!canBuildPort) {
                        for (int i = civ.getSeaAccess_PortProvinces_Size() - 1; i >= 0; i--) {
                           for (int j = 0; j < CFG.core.getProv(civ.getSeaAccess_PortProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
                              haveAccessToBasins.set(
                                 CFG.core.getProv(CFG.core.getProv(civ.getSeaAccess_PortProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID(), true
                              );
                           }
                        }
                     } else {
                        for (int i = civ.getSeaAccess_Provinces_Size() - 1; i >= 0; i--) {
                           for (int j = 0; j < CFG.core.getProv(civ.getSeaAccessProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
                              haveAccessToBasins.set(
                                 CFG.core.getProv(CFG.core.getProv(civ.getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID(), true
                              );
                           }
                        }
                     }

                     int possibleMoveTo_OwnProvinces = 0;
                     int possibleMoveTo = 0;

                     for (int i = civsAtWarWithSeaAccessToo.size() - 1; i >= 0; i--) {
                        Civilization civAtWarSeaAccessI = CFG.core.getCiv(civsAtWarWithSeaAccessToo.get(i));

                        for (int j = civAtWarSeaAccessI.getSeaAccess_Provinces_Size() - 1; j >= 0; j--) {
                           for (int k = 0; k < CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getNeighSeaProvincesSize(); k++) {
                              if (haveAccessToBasins.get(
                                 CFG.core.getProv(CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getNeighSeaProvinces(k)).getBasinID()
                              )) {
                                 if (CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getTrueOwnerOfProv() == nCivID) {
                                    possibleProvinceMoveTo_OwnProvinces.get(
                                          CFG.core
                                             .getProv(CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getNeighSeaProvinces(k))
                                             .getBasinID()
                                       )
                                       .add(civAtWarSeaAccessI.getSeaAccessProvinces().get(j));
                                    possibleMoveTo_OwnProvinces++;
                                 } else {
                                    possibleProvinceMoveTo.get(
                                          CFG.core
                                             .getProv(CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getNeighSeaProvinces(k))
                                             .getBasinID()
                                       )
                                       .add(civAtWarSeaAccessI.getSeaAccessProvinces().get(j));
                                    possibleMoveTo++;
                                 }
                              }
                           }
                        }
                     }

                     if (possibleMoveTo > 0 || possibleMoveTo_OwnProvinces > 0) {
                        for (int z = 0; z < 5; z++) {
                           int iBestProvinceID_MoveTo = -1;
                           float fBestProvinceID_MoveTo_Score = -1.0F;
                           int best_I = -1;
                           int best_J = -1;
                           boolean best_OwnProvince = true;
                           float tempScore = 0.0F;

                           for (int i = possibleProvinceMoveTo_OwnProvinces.size() - 1; i >= 0; i--) {
                              for (int j = possibleProvinceMoveTo_OwnProvinces.get(i).size() - 1; j >= 0; j--) {
                                 tempScore = this.moveAtWar_AtSea_ToProvinceID_Score_New(nCivID, possibleProvinceMoveTo_OwnProvinces.get(i).get(j), true);
                                 if (tempScore > fBestProvinceID_MoveTo_Score) {
                                    iBestProvinceID_MoveTo = possibleProvinceMoveTo_OwnProvinces.get(i).get(j);
                                    fBestProvinceID_MoveTo_Score = tempScore;
                                    best_I = i;
                                    best_J = j;
                                    best_OwnProvince = true;
                                 }
                              }
                           }

                           for (int i = possibleProvinceMoveTo.size() - 1; i >= 0; i--) {
                              for (int j = possibleProvinceMoveTo.get(i).size() - 1; j >= 0; j--) {
                                 tempScore = this.moveAtWar_AtSea_ToProvinceID_Score_New(nCivID, possibleProvinceMoveTo.get(i).get(j), false);
                                 if (tempScore > fBestProvinceID_MoveTo_Score) {
                                    iBestProvinceID_MoveTo = possibleProvinceMoveTo.get(i).get(j);
                                    fBestProvinceID_MoveTo_Score = tempScore;
                                    best_I = i;
                                    best_J = j;
                                    best_OwnProvince = false;
                                 }
                              }
                           }

                           if (iBestProvinceID_MoveTo < 0) {
                              break;
                           }

                           if (!CFG.core.isAlly(nCivID, CFG.core.getProv(iBestProvinceID_MoveTo).getCivId())
                              && (
                                 CFG.core.getProv(iBestProvinceID_MoveTo).getTrueOwnerOfProv() != nCivID
                                    || !CFG.core.getProv(iBestProvinceID_MoveTo).isOccupied()
                                    || CFG.oR.nextInt(100) >= GameValues.gvAiWar.NAVAL_INVASION_RETAKE_OCCUPIED_PROVINCE_CHANCE_100
                              )
                              && civ.getRankPos() > CFG.core.getCiv(CFG.core.getProv(iBestProvinceID_MoveTo).getCivId()).getRankPos()
                              && CFG.oR.nextInt(100) < GameValues.gvAiWar.NAVAL_INVASION_DELAY_HIGHER_RANK_CHANCE) {
                              civ.civGD.iNextPossibleNavalInvasionTurnID = GameCalendar.TURNID
                                 + GameValues.gvAiWar.NAVAL_INVASION_DELAY_HIGHER_RANK_MIN_TURNS
                                 + CFG.oR.nextInt(GameValues.gvAiWar.NAVAL_INVASION_DELAY_HIGHER_RANK_RANDOM_TURNS);
                              break;
                           }

                           if (!this.moveAtWar_AtSea_ToProvinceID_New(nCivID, iBestProvinceID_MoveTo)) {
                              break;
                           }

                           if (best_OwnProvince) {
                              possibleProvinceMoveTo_OwnProvinces.get(best_I).remove(best_J);
                              if (possibleProvinceMoveTo_OwnProvinces.get(best_I).isEmpty()) {
                                 possibleProvinceMoveTo_OwnProvinces.remove(best_I);
                              }
                           } else {
                              possibleProvinceMoveTo.get(best_I).remove(best_J);
                              if (possibleProvinceMoveTo.get(best_I).isEmpty()) {
                                 possibleProvinceMoveTo.remove(best_I);
                              }
                           }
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

   public final float moveAtWar_AtSea_ToProvinceID_Score_New(int nCivID, int nProvince, boolean ownProvince) {
      return (
            CFG.core.getProv(nProvince).getPotential()
               + (float)(
                     CFG.core.getProv(nProvince).getPotentialRegion()
                        * CFG.core.getCiv(CFG.core.getProv(nProvince).getCivId()).getCivRegion(CFG.core.getProv(nProvince).getCivRegionID()).getProvincesSize()
                  )
                  / CFG.core.getCiv(CFG.core.getProv(nProvince).getCivId()).getNumOfProvs()
         )
         * (ownProvince ? 2.5F : (CFG.core.getProv(nProvince).isOccupied() ? 0.625F : 1.0F))
         * (CFG.core.getProv(nProvince).isCapital() && CFG.core.getProv(nProvince).getCivId() == nCivID ? 1.15F : 1.0F)
         * (CFG.core.getProv(nProvince).getLvlOfPort() > 0 ? 1.5F : 1.0F)
         * (
            1.0F
               - CFG.core.getCiv(nCivID).civGD.civPers.WAR_ATTACK_NAVAL_DISTANCE_NEW
                  * Distance.getDistanceFromAToB_PercOfMax(CFG.gameUpdate.getAdministration_Capital(nCivID), nProvince)
         );
   }

   public final float moveAtWar_AtSea_FromProvinceID_Score_New(int nCivID, int nProvince, int toProvinceID, boolean ownProvince, int tempPossibleToRecruit) {
      return (CFG.core.getProv(nProvince).getPotential() * 0.2F + 500.0F)
         * (0.625F * (CFG.core.getProv(nProvince).getArmyCivID1(nCivID) + Math.min(CFG.gameAction.gMARY(nProvince, nCivID), tempPossibleToRecruit) * 0.1F))
         * (CFG.core.getProv(nProvince).getLvlOfPort() > 0 ? 2.0F : 1.0F)
         * (1.0F - Distance.getDistanceFromAToB_PercOfMax(nProvince, toProvinceID) / 2.0F);
   }

   public final boolean moveAtWar_AtSea_ToProvinceID_New(int nCivID, int iBestProvinceID_MoveTo) {
      try {
         List<Boolean> haveAccessToBasins = new ArrayList<>();

         for (int i = 0; i < CFG.map.numOfBasins; i++) {
            haveAccessToBasins.add(false);
         }

         for (int i = 0; i < CFG.core.getProv(iBestProvinceID_MoveTo).getNeighSeaProvincesSize(); i++) {
            haveAccessToBasins.set(CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveTo).getNeighSeaProvinces(i)).getBasinID(), true);
         }

         int iBestProvinceID_MoveFrom = -1;
         float fBestProvinceID_MoveTo_Score = -1.0F;
         int tempPossibleToRecruit = 0;
         if (CFG.core.getCiv(nCivID).getGold() > GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * CFG.MIN_ARMY_REQUIRED_TO_ATTACK * 2) {
            tempPossibleToRecruit = (int)(CFG.core.getCiv(nCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT);
         }

         for (int i = CFG.core.getCiv(nCivID).getSeaAccess_Provinces_Size() - 1; i >= 0; i--) {
            if (!CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).isOccupied()
               || GameCalendar.TURNID % GameValues.gvAiWar.NAVAL_INVASION_FROM_OCCUPIED_ONLY_EVERY_X_TURNS == 0) {
               for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
                  if (haveAccessToBasins.get(
                     CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID()
                  )) {
                     if (!CFG.core
                        .getCiv(nCivID)
                        .getCivRegion(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getCivRegionID())
                        .checkRegionBordersWithEnemy(nCivID)) {
                        float tempScore = this.moveAtWar_AtSea_FromProvinceID_Score_New(
                           nCivID, CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i), iBestProvinceID_MoveTo, false, tempPossibleToRecruit
                        );
                        if (tempScore > fBestProvinceID_MoveTo_Score) {
                           iBestProvinceID_MoveFrom = CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i);
                           fBestProvinceID_MoveTo_Score = tempScore;
                        }
                     }
                     break;
                  }
               }
            }
         }

         if (iBestProvinceID_MoveFrom < 0) {
            return false;
         }

         if (CFG.core.getProv(iBestProvinceID_MoveFrom).getLvlOfPort() <= 0) {
            boolean newFound = false;

            for (int i = 0; i < CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvincesSize(); i++) {
               if (CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getCivId() == nCivID
                  && CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getLvlOfPort() > 0) {
                  iBestProvinceID_MoveFrom = CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i);
                  newFound = true;
                  break;
               }
            }

            if (!newFound) {
               for (int i = 0; i < CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvincesSize(); i++) {
                  if (CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getCivId() == nCivID
                     && CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getLvlOfPort() > 0) {
                     for (int j = 0; j < CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getNeighProvincesSize(); j++) {
                        if (CFG.core.getProv(CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getNeighProvinces(j)).getCivId()
                              == nCivID
                           && CFG.core
                                 .getProv(CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getNeighProvinces(j))
                                 .getLvlOfPort()
                              > 0) {
                           iBestProvinceID_MoveFrom = CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getNeighProvinces(j);
                           i = CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvincesSize();
                           break;
                        }
                     }
                  }
               }
            }

            if (CFG.core.getProv(iBestProvinceID_MoveFrom).getLvlOfPort() <= 0 && BuildingsManager.constructPort(iBestProvinceID_MoveFrom, nCivID)) {
            }
         }

         for (int a = CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1; a >= 0; a--) {
            if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(a).MISSION_TYPE == CivArmyMission_Type.NAVAL_INVASION
               && CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(a).iProvinceID == iBestProvinceID_MoveFrom) {
               return true;
            }
         }

         CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.add(new CivArmyMission_NavalInvasion(nCivID, iBestProvinceID_MoveFrom, iBestProvinceID_MoveTo));
         CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1).action(nCivID);
         return true;
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return false;
      }
   }

   public final void moveAtWar_AtSea(int nCivID) {
      Civilization civ = CFG.core.getCiv(nCivID);
      if (civ.getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE) {
         int numOfCurrentInvasions = this.moveAtWar_AtSea_RunMissions(nCivID);
         if (GameCalendar.TURNID <= civ.civGD.iNextPossibleNavalInvasionTurnID) {
            return;
         }

         if (civ.getBordersWithEnemy() == 0 && numOfCurrentInvasions > 0) {
            return;
         }

         if (numOfCurrentInvasions >= Math.max(1.0F, civ.getNumOfProvs() / 10.0F)) {
            return;
         }

         if (civ.getBordersWithEnemy() == 0) {
            boolean canBuildPort = BuildingsManager.canBuildPort(civ.getProvID(0));
            if (civ.getSeaAccess_PortProvinces_Size() == 0 && !canBuildPort) {
               return;
            }

            if (civ.getSeaAccess() > 0) {
               List<Integer> civsAtWarWithSeaAccessToo = new ArrayList<>();

               for (int i = civ.isAtWarWithCivs.size() - 1; i >= 0; i--) {
                  if (CFG.core.getCiv(civ.isAtWarWithCivs.get(i)).getSeaAccess() > 0) {
                     civsAtWarWithSeaAccessToo.add(civ.isAtWarWithCivs.get(i));
                  }
               }

               if (!civsAtWarWithSeaAccessToo.isEmpty()) {
                  List<Boolean> haveAccessToBasins = new ArrayList<>();
                  List<List<Integer>> possibleProvinceMoveTo_OwnProvinces = new ArrayList<>();
                  List<List<Integer>> possibleProvinceMoveTo = new ArrayList<>();

                  for (int i = 0; i < CFG.map.numOfBasins; i++) {
                     haveAccessToBasins.add(false);
                     possibleProvinceMoveTo_OwnProvinces.add(new ArrayList<>());
                     possibleProvinceMoveTo.add(new ArrayList<>());
                  }

                  if (!canBuildPort) {
                     for (int i = civ.getSeaAccess_PortProvinces_Size() - 1; i >= 0; i--) {
                        for (int j = 0; j < CFG.core.getProv(civ.getSeaAccess_PortProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
                           haveAccessToBasins.set(
                              CFG.core.getProv(CFG.core.getProv(civ.getSeaAccess_PortProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID(), true
                           );
                        }
                     }
                  } else {
                     for (int i = civ.getSeaAccess_Provinces_Size() - 1; i >= 0; i--) {
                        for (int j = 0; j < CFG.core.getProv(civ.getSeaAccessProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
                           haveAccessToBasins.set(
                              CFG.core.getProv(CFG.core.getProv(civ.getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID(), true
                           );
                        }
                     }
                  }

                  int possibleMoveTo_OwnProvinces = 0;
                  int possibleMoveTo = 0;

                  for (int i = civsAtWarWithSeaAccessToo.size() - 1; i >= 0; i--) {
                     Civilization civAtWarSeaAccessI = CFG.core.getCiv(civsAtWarWithSeaAccessToo.get(i));

                     for (int j = civAtWarSeaAccessI.getSeaAccess_Provinces_Size() - 1; j >= 0; j--) {
                        for (int k = 0; k < CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getNeighSeaProvincesSize(); k++) {
                           if (haveAccessToBasins.get(
                              CFG.core.getProv(CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getNeighSeaProvinces(k)).getBasinID()
                           )) {
                              if (CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getTrueOwnerOfProv() == nCivID) {
                                 possibleProvinceMoveTo_OwnProvinces.get(
                                       CFG.core
                                          .getProv(CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getNeighSeaProvinces(k))
                                          .getBasinID()
                                    )
                                    .add(civAtWarSeaAccessI.getSeaAccessProvinces().get(j));
                                 possibleMoveTo_OwnProvinces++;
                              } else {
                                 possibleProvinceMoveTo.get(
                                       CFG.core
                                          .getProv(CFG.core.getProv(civAtWarSeaAccessI.getSeaAccessProvinces().get(j)).getNeighSeaProvinces(k))
                                          .getBasinID()
                                    )
                                    .add(civAtWarSeaAccessI.getSeaAccessProvinces().get(j));
                                 possibleMoveTo++;
                              }
                           }
                        }
                     }
                  }

                  if (possibleMoveTo + possibleMoveTo_OwnProvinces == 0) {
                     return;
                  }

                  int iBestProvinceID_MoveTo = -1;
                  float fBestProvinceID_MoveTo_Score = -1.0F;
                  if (possibleMoveTo > 0 || possibleMoveTo_OwnProvinces > 0) {
                     float tempScore = 0.0F;

                     for (int i = possibleProvinceMoveTo_OwnProvinces.size() - 1; i >= 0; i--) {
                        for (int j = possibleProvinceMoveTo_OwnProvinces.get(i).size() - 1; j >= 0; j--) {
                           tempScore = this.moveAtWar_AtSea_ToProvinceID_Score(nCivID, possibleProvinceMoveTo_OwnProvinces.get(i).get(j), true);
                           if (tempScore > fBestProvinceID_MoveTo_Score) {
                              iBestProvinceID_MoveTo = possibleProvinceMoveTo_OwnProvinces.get(i).get(j);
                              fBestProvinceID_MoveTo_Score = tempScore;
                           }
                        }
                     }

                     for (int i = possibleProvinceMoveTo.size() - 1; i >= 0; i--) {
                        for (int j = possibleProvinceMoveTo.get(i).size() - 1; j >= 0; j--) {
                           tempScore = this.moveAtWar_AtSea_ToProvinceID_Score(nCivID, possibleProvinceMoveTo.get(i).get(j), false);
                           if (tempScore > fBestProvinceID_MoveTo_Score) {
                              iBestProvinceID_MoveTo = possibleProvinceMoveTo.get(i).get(j);
                              fBestProvinceID_MoveTo_Score = tempScore;
                           }
                        }
                     }

                     if (iBestProvinceID_MoveTo >= 0) {
                        if (!CFG.core.isAlly(nCivID, CFG.core.getProv(iBestProvinceID_MoveTo).getCivId())
                           && civ.getRankPos() > CFG.core.getCiv(CFG.core.getProv(iBestProvinceID_MoveTo).getCivId()).getRankPos()
                           && CFG.oR.nextInt(100) < 62) {
                           civ.civGD.iNextPossibleNavalInvasionTurnID = GameCalendar.TURNID + 3 + CFG.oR.nextInt(4);
                           return;
                        }

                        this.moveAtWar_AtSea_ToProvinceID(nCivID, iBestProvinceID_MoveTo);
                     }
                  }
               }
            }
         }
      }
   }

   public final void moveAtWar_AtSea_ToProvinceID(int nCivID, int iBestProvinceID_MoveTo) {
      List<Boolean> haveAccessToBasins = new ArrayList<>();

      for (int i = 0; i < CFG.map.numOfBasins; i++) {
         haveAccessToBasins.add(false);
      }

      for (int i = 0; i < CFG.core.getProv(iBestProvinceID_MoveTo).getNeighSeaProvincesSize(); i++) {
         haveAccessToBasins.set(CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveTo).getNeighSeaProvinces(i)).getBasinID(), true);
      }

      int iBestProvinceID_MoveFrom = -1;
      float fBestProvinceID_MoveTo_Score = -1.0F;
      int tempPossibleToRecruit = (int)(
         CFG.core.getCiv(nCivID).getGold() > GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT && CFG.core.getCiv(nCivID).iBudget > 0
            ? (float)(CFG.core.getCiv(nCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT) * 0.8F
            : 0.0F
      );

      for (int i = CFG.core.getCiv(nCivID).getSeaAccess_Provinces_Size() - 1; i >= 0; i--) {
         for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
            if (haveAccessToBasins.get(
               CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID()
            )) {
               if (!CFG.core
                  .getCiv(nCivID)
                  .getCivRegion(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getCivRegionID())
                  .checkRegionBordersWithEnemy(nCivID)) {
                  float tempScore = this.moveAtWar_AtSea_FromProvinceID_Score(
                     nCivID, CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i), iBestProvinceID_MoveTo, false, tempPossibleToRecruit
                  );
                  if (tempScore > fBestProvinceID_MoveTo_Score) {
                     iBestProvinceID_MoveFrom = CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i);
                     fBestProvinceID_MoveTo_Score = tempScore;
                  }
               }
               break;
            }
         }
      }

      if (iBestProvinceID_MoveFrom >= 0) {
         if (CFG.core.getProv(iBestProvinceID_MoveFrom).getLvlOfPort() <= 0) {
            boolean newFound = false;

            for (int i = 0; i < CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvincesSize(); i++) {
               if (CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getCivId() == nCivID
                  && CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getLvlOfPort() > 0) {
                  iBestProvinceID_MoveFrom = CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i);
                  newFound = true;
                  break;
               }
            }

            if (!newFound) {
               for (int i = 0; i < CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvincesSize(); i++) {
                  if (CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getCivId() == nCivID
                     && CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getLvlOfPort() > 0) {
                     for (int j = 0; j < CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getNeighProvincesSize(); j++) {
                        if (CFG.core.getProv(CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getNeighProvinces(j)).getCivId()
                              == nCivID
                           && CFG.core
                                 .getProv(CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getNeighProvinces(j))
                                 .getLvlOfPort()
                              > 0) {
                           iBestProvinceID_MoveFrom = CFG.core.getProv(CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvinces(i)).getNeighProvinces(j);
                           i = CFG.core.getProv(iBestProvinceID_MoveFrom).getNeighProvincesSize();
                           break;
                        }
                     }
                  }
               }
            }
         }

         CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.add(new CivArmyMission_NavalInvasion(nCivID, iBestProvinceID_MoveFrom, iBestProvinceID_MoveTo));
         CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1).action(nCivID);
      }
   }

   public final float moveAtWar_AtSea_ToProvinceID_Score(int nCivID, int nProvince, boolean ownProvince) {
      return (
            CFG.core.getProv(nProvince).getPotential()
               + (float)(
                     CFG.core.getProv(nProvince).getPotentialRegion()
                        * CFG.core.getCiv(CFG.core.getProv(nProvince).getCivId()).getCivRegion(CFG.core.getProv(nProvince).getCivRegionID()).getProvincesSize()
                  )
                  / CFG.core.getCiv(CFG.core.getProv(nProvince).getCivId()).getNumOfProvs()
         )
         * (ownProvince ? 1.625F : (CFG.core.getProv(nProvince).isOccupied() ? 0.725F : 1.0F))
         * (CFG.core.getProv(nProvince).isCapital() ? (CFG.core.getProv(nProvince).getCivId() != nCivID ? 0.725F : 1.45F) : 1.0F)
         * (
            1.0F
               - CFG.core.getCiv(nCivID).civGD.civPers.WAR_ATTACK_NAVAL_DISTANCE
                  * Distance.getDistanceFromAToB_PercOfMax(CFG.gameUpdate.getAdministration_Capital(nCivID), nProvince)
         );
   }

   public final float moveAtWar_AtSea_FromProvinceID_Score(int nCivID, int nProvince, int toProvinceID, boolean ownProvince, int tempPossibleToRecruit) {
      return CFG.core.getProv(nProvince).getPotential()
         * (
            0.375F
               + 0.625F
                  * (
                     (CFG.core.getProv(nProvince).getArmyCivID1(nCivID) + (CFG.core.getProv(nProvince).isOccupied() ? 0 : tempPossibleToRecruit))
                        / Math.max(1, CFG.core.getCiv(nCivID).getNumberOfUnits() + tempPossibleToRecruit)
                  )
         )
         * (CFG.core.getProv(nProvince).getLvlOfPort() > 0 ? 1.5F : 1.0F)
         * (1.0F - Distance.getDistanceFromAToB_PercOfMax(nProvince, toProvinceID) / 2.0F);
   }

   public final int moveAtWar_NumOfNotCoveredNeighEnemyProvinces(int nCivID, int nProvinceID) {
      int out = 0;

      for (int j = 0; j < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); j++) {
         if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(j)).getCivId())
            && !CFG.core.getCiv(nCivID).isMovingUnitsToProvID(CFG.core.getProv(nProvinceID).getNeighProvinces(j))) {
            out++;
         }
      }

      return out;
   }

   public final float moveAtWar_AttackTo_Score(int nCivID, int toProvinceID) {
      return CFG.core.getProv(toProvinceID).getPotentialModified_WAR_MoveTo(nCivID);
   }

   public final void prepareForWar_Regroup(int nCivID, List<AI_ProvinceInfo_War> sortedFrontProvinces, List<Integer> lFrontIDsWithArmies) {
      try {
         if (CFG.core.getCiv(nCivID).civGD.iRegroupArmyAtPeace_CheckTurnID <= GameCalendar.TURNID) {
            List<AI_RegoupArmyData> armiesWithoutDanger = new ArrayList<>();
            List<AI_RegoupArmyData> armiesInAnotherTerritory = new ArrayList<>();

            for (int i = 0; i < CFG.core.getCiv(nCivID).armiesPositionSize; i++) {
               int tArmyToRegroup = this.getRegroupArmy_NumOfUnits(nCivID, CFG.core.getCiv(nCivID).armiesPosition.get(i));
               if (tArmyToRegroup > 0 && !CFG.oAI.prepareForWar_BordersWithEnemy(nCivID, CFG.core.getCiv(nCivID).armiesPosition.get(i))) {
                  armiesWithoutDanger.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
               }
            }

            for (int i = 0; i < CFG.core.getCiv(nCivID).getArmyInAnotherProvinceSize(); i++) {
               int tArmyToRegroup = this.getRegroupArmy_NumOfUnits(nCivID, CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i));
               if (tArmyToRegroup > 0 && !CFG.oAI.prepareForWar_BordersWithEnemy(nCivID, CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i))) {
                  boolean addN = true;

                  for (int z = armiesWithoutDanger.size() - 1; z >= 0; z--) {
                     if (armiesWithoutDanger.get(z).iProvinceID == CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)) {
                        addN = false;
                     }
                  }

                  if (addN) {
                     armiesWithoutDanger.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i), tArmyToRegroup));
                  }
               }
            }

            if (armiesWithoutDanger.size() == CFG.core.getCiv(nCivID).getNumOfProvs()) {
               armiesWithoutDanger.clear();
            }

            while (armiesWithoutDanger.size() > 0 || armiesInAnotherTerritory.size() > 0) {
               int highestArmyID = -1;
               int highestArmy_Num = 0;
               int highestArmy_ListID = -1;

               for (int i = armiesWithoutDanger.size() - 1; i >= 0; i--) {
                  if (highestArmyID < 0 || highestArmy_Num < armiesWithoutDanger.get(i).iArmy) {
                     highestArmyID = i;
                     highestArmy_Num = armiesWithoutDanger.get(i).iArmy;
                     highestArmy_ListID = 0;
                  }
               }

               for (int i = armiesInAnotherTerritory.size() - 1; i >= 0; i--) {
                  if (highestArmyID < 0 || highestArmy_Num < armiesInAnotherTerritory.get(i).iArmy) {
                     highestArmyID = i;
                     highestArmy_Num = armiesInAnotherTerritory.get(i).iArmy;
                     highestArmy_ListID = 2;
                  }
               }

               if (highestArmyID >= 0 && highestArmy_ListID >= 0 && highestArmy_Num > 0) {
                  switch (highestArmy_ListID) {
                     case 0:
                        this.regroupArmy_PrepareForWar_WithoutDanger(nCivID, armiesWithoutDanger.get(highestArmyID));
                        armiesWithoutDanger.remove(highestArmyID);
                        break;
                     case 2:
                        this.regroupArmy_PrepareForWar_WithoutDanger(nCivID, armiesInAnotherTerritory.get(highestArmyID));
                        armiesInAnotherTerritory.remove(highestArmyID);
                  }
               }

               if (CFG.core.getCiv(nCivID).getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
                  || CFG.core.getCiv(nCivID).getMovemPoints()
                     < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE) {
                  return;
               }
            }

            CFG.core.getCiv(nCivID).civGD.iRegroupArmyAtPeace_CheckTurnID = 0;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final boolean moveAtWar_BordersWithEnemyCheck(int nCivID, int nProvinceID) {
      Province province = CFG.core.getProv(nProvinceID);

      for (int i = 0; i < province.getNeighProvincesSize(); i++) {
         if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(province.getNeighProvinces(i)).getCivId())) {
            return true;
         }
      }

      return false;
   }

   public final void moveAtWar_Regroup(int nCivID, List<AI_ProvinceInfo_War> sortedFrontProvinces, List<Integer> lFrontIDsWithArmies) {
      try {
         if (CFG.core.getCiv(nCivID).civGD.iRegroupArmyAtPeace_CheckTurnID <= GameCalendar.TURNID) {
            List<AI_RegoupArmyData> armiesWithoutDanger = new ArrayList<>();
            List<AI_RegoupArmyData> armiesInAnotherTerritory = new ArrayList<>();
            List<AI_RegoupArmyData> armiesAtSea = new ArrayList<>();

            for (int i = 0; i < CFG.core.getCiv(nCivID).armiesPositionSize; i++) {
               int tArmyToRegroup = this.getRegroupArmy_NumOfUnits(nCivID, CFG.core.getCiv(nCivID).armiesPosition.get(i));
               if (tArmyToRegroup > 0) {
                  if (CFG.core.getProv(CFG.core.getCiv(nCivID).armiesPosition.get(i)).getSeaProv()) {
                     armiesAtSea.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
                  } else if (CFG.core.getProv(CFG.core.getCiv(nCivID).armiesPosition.get(i)).getCivId() != nCivID
                     && !CFG.core.getProv(CFG.core.getCiv(nCivID).armiesPosition.get(i)).getBordersWithEnemy()
                     && !this.moveAtWar_BordersWithEnemyCheck(nCivID, CFG.core.getCiv(nCivID).armiesPosition.get(i))) {
                     armiesInAnotherTerritory.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
                  } else if (!CFG.core.getProv(CFG.core.getCiv(nCivID).armiesPosition.get(i)).getBordersWithEnemy()
                     && !this.moveAtWar_BordersWithEnemyCheck(nCivID, CFG.core.getCiv(nCivID).armiesPosition.get(i))) {
                     armiesWithoutDanger.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).armiesPosition.get(i), tArmyToRegroup));
                  }
               }
            }

            for (int i = 0; i < CFG.core.getCiv(nCivID).getArmyInAnotherProvinceSize(); i++) {
               int tArmyToRegroup = this.getRegroupArmy_NumOfUnits(nCivID, CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i));
               if (tArmyToRegroup > 0) {
                  if (CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getSeaProv()) {
                     armiesAtSea.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i), tArmyToRegroup));
                  } else if (CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getCivId() != nCivID
                     && !CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getBordersWithEnemy()
                     && !this.moveAtWar_BordersWithEnemyCheck(nCivID, CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i))) {
                     armiesInAnotherTerritory.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i), tArmyToRegroup));
                  } else if (CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getDangerLvl() == 0
                     && !CFG.core.getProv(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i)).getBordersWithEnemy()
                     && !this.moveAtWar_BordersWithEnemyCheck(nCivID, CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i))) {
                     armiesWithoutDanger.add(new AI_RegoupArmyData(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i), tArmyToRegroup));
                  }
               }
            }

            if (armiesWithoutDanger.size() == CFG.core.getCiv(nCivID).getNumOfProvs()) {
               armiesWithoutDanger.clear();
            }

            while (!armiesAtSea.isEmpty()) {
               int highestArmyID = -1;
               int highestArmy_Num = 0;
               int highestArmy_ListID = -1;

               for (int i = armiesAtSea.size() - 1; i >= 0; i--) {
                  if (highestArmyID < 0 || highestArmy_Num < armiesAtSea.get(i).iArmy) {
                     highestArmyID = i;
                     highestArmy_Num = armiesAtSea.get(i).iArmy;
                     highestArmy_ListID = 1;
                  }
               }

               if (highestArmyID >= 0 && highestArmy_ListID >= 0 && highestArmy_Num > 0) {
                  switch (highestArmy_ListID) {
                     case 1:
                        this.regroupArmy_AtWar_AtSea(nCivID, armiesAtSea.get(highestArmyID));
                        armiesAtSea.remove(highestArmyID);
                  }
               }

               if (CFG.core.getCiv(nCivID).getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
                  || CFG.core.getCiv(nCivID).getMovemPoints()
                     < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE) {
                  return;
               }
            }

            while (!armiesWithoutDanger.isEmpty() || !armiesInAnotherTerritory.isEmpty()) {
               int highestArmyID = -1;
               int highestArmy_Num = 0;
               int highestArmy_ListID = -1;

               for (int i = armiesWithoutDanger.size() - 1; i >= 0; i--) {
                  if (highestArmyID < 0 || highestArmy_Num < armiesWithoutDanger.get(i).iArmy) {
                     highestArmyID = i;
                     highestArmy_Num = armiesWithoutDanger.get(i).iArmy;
                     highestArmy_ListID = 0;
                  }
               }

               for (int i = armiesInAnotherTerritory.size() - 1; i >= 0; i--) {
                  if (highestArmyID < 0 || highestArmy_Num < armiesInAnotherTerritory.get(i).iArmy) {
                     highestArmyID = i;
                     highestArmy_Num = armiesInAnotherTerritory.get(i).iArmy;
                     highestArmy_ListID = 2;
                  }
               }

               if (highestArmyID >= 0 && highestArmy_ListID >= 0 && highestArmy_Num > 0) {
                  switch (highestArmy_ListID) {
                     case 0:
                        this.regroupArmy_AtWar_WithoutDanger(nCivID, armiesWithoutDanger.get(highestArmyID));
                        armiesWithoutDanger.remove(highestArmyID);
                        break;
                     case 2:
                        this.regroupArmy_AtWar_WithoutDanger(nCivID, armiesInAnotherTerritory.get(highestArmyID));
                        armiesInAnotherTerritory.remove(highestArmyID);
                  }
               }

               if (CFG.core.getCiv(nCivID).getMovemPoints() < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
                  || CFG.core.getCiv(nCivID).getMovemPoints()
                     < CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE) {
                  return;
               }
            }

            CFG.core.getCiv(nCivID).civGD.iRegroupArmyAtPeace_CheckTurnID = 0;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final boolean regroupArmy_AtWar_AtSea(int nCivID, AI_RegoupArmyData nArmy) {
      List<AI_ProvinceInfo> possibleMoveTo = new ArrayList<>();
      Province provinceArmy = CFG.core.getProv(nArmy.iProvinceID);

      for (int i = 0; i < provinceArmy.getNeighProvincesSize(); i++) {
         Province provinceArmyNeighI = CFG.core.getProv(provinceArmy.getNeighProvinces(i));
         if (provinceArmyNeighI.getCivId() == nCivID || CFG.core.getCivsAtWar(nCivID, provinceArmyNeighI.getCivId())) {
            possibleMoveTo.add(
               new AI_ProvinceInfo(provinceArmy.getNeighProvinces(i), this.getPotential_BasedOnNeighboringProvs(provinceArmy.getNeighProvinces(i), nCivID), 1)
            );
         }
      }

      if (!possibleMoveTo.isEmpty()) {
         int tMaxArmy = 1;
         float tMaxPotential = 1.0F;
         float tMaxRegion_NumOfProvinces = 1.0F;
         float tMaxRegion_Potential = 1.0F;
         int tMaxDL = 1;
         List<Integer> tMovingArmy = new ArrayList<>();
         int i = 0;
         int iSize = possibleMoveTo.size();
         int tempMovingArmy = 0;

         while (i < iSize) {
            if (possibleMoveTo.get(i).iValue > tMaxPotential) {
               tMaxPotential = possibleMoveTo.get(i).iValue;
            }

            if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getDangerLevel_WithArmy() > tMaxDL) {
               tMaxDL = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getDangerLevel_WithArmy();
            }

            if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getRegion_NumOfProvinces() > tMaxRegion_NumOfProvinces) {
               tMaxRegion_NumOfProvinces = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getRegion_NumOfProvinces();
            }

            if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getPotentialRegion() > tMaxRegion_Potential) {
               tMaxRegion_Potential = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getPotentialRegion();
            }

            tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, possibleMoveTo.get(i).iProvinceID);
            tMovingArmy.add(tempMovingArmy);
            if (CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getArmyID(0) + tempMovingArmy > tMaxArmy) {
               tMaxArmy = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID).getArmyID(0) + tempMovingArmy;
            }

            i++;
         }

         i = 0;

         for (int iSizex = possibleMoveTo.size(); i < iSizex; i++) {
            possibleMoveTo.get(i).iValue = this.getValue_PositionOfArmy(
               nCivID, possibleMoveTo, i, tMovingArmy.get(i), tMaxPotential, tMaxRegion_Potential, tMaxDL, tMaxArmy, nArmy.iArmy, nArmy.iArmy
            );
         }

         List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();

         while (!possibleMoveTo.isEmpty()) {
            iSize = 0;
            tempMovingArmy = 1;

            for (int iSizex = possibleMoveTo.size(); tempMovingArmy < iSizex; tempMovingArmy++) {
               if (possibleMoveTo.get(iSize).iValue < possibleMoveTo.get(tempMovingArmy).iValue) {
                  iSize = tempMovingArmy;
               }
            }

            sortedFrontProvinces.add(possibleMoveTo.get(iSize));
            possibleMoveTo.remove(iSize);
         }

         float percOfArmyToRegroup = Math.max((float)nArmy.iArmy / CFG.core.getCiv(nCivID).getNumberOfUnits(), 0.01F);
         tempMovingArmy = 1;
         if (GameValues.gvAiArmy.REGROUP_AT_PEACE_MAX_ONE_MOVE_IF_PERC_OF_ARMY > percOfArmyToRegroup) {
            tempMovingArmy = 1;
         } else {
            tempMovingArmy = Math.max(
               1,
               Math.min(
                  (CFG.core.getCiv(nCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE)
                     / (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE * 2),
                  1 + CFG.oR.nextInt(3)
               )
            );
            if (percOfArmyToRegroup > 0.34F) {
               tempMovingArmy = Math.min(tempMovingArmy, 4);
            } else if (percOfArmyToRegroup > 0.24F) {
               tempMovingArmy = Math.min(tempMovingArmy, 3);
            } else if (percOfArmyToRegroup > 0.1F) {
               tempMovingArmy = Math.min(tempMovingArmy, 2);
            } else {
               tempMovingArmy = Math.min(tempMovingArmy, 1);
            }
         }

         List<AI_ProvinceInfo> tRecruitArmiesForProvinces = new ArrayList<>();
         float totalValues = 0.0F;

         for (int ix = 0; ix < tempMovingArmy && ix < sortedFrontProvinces.size(); ix++) {
            tRecruitArmiesForProvinces.add(sortedFrontProvinces.get(ix));
            totalValues += sortedFrontProvinces.get(ix).iValue;
         }

         for (int ix = 0; ix < tRecruitArmiesForProvinces.size(); ix++) {
            int tArmyToRecruit_PRE = (int)Math.ceil(nArmy.iArmy * tRecruitArmiesForProvinces.get(ix).iValue / totalValues);
            if (tArmyToRecruit_PRE <= 0) {
               break;
            }

            RegroupArmy_AtWar tryRegroupArmy = new RegroupArmy_AtWar(nCivID, nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID);
            if (tryRegroupArmy.getRouteSize() > 0) {
               if (tryRegroupArmy.getRouteSize() == 1) {
                  if (!CFG.gameAction
                     .moveArmyAction(nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                  }
               } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false)) {
                  tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                  tryRegroupArmy.removeRoute(0);
                  tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
                  CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
               }
            }
         }

         return true;
      } else {
         for (int i = CFG.core.getCiv(nCivID).getSeaAccess_Provinces_Size() - 1; i >= 0; i--) {
            Province provinceSeaAccessI = CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i));

            for (int j = 0; j < provinceSeaAccessI.getNeighSeaProvincesSize(); j++) {
               if (CFG.core.getProv(provinceSeaAccessI.getNeighSeaProvinces(j)).getBasinID() == CFG.core.getProv(nArmy.iProvinceID).getBasinID()) {
                  possibleMoveTo.add(
                     new AI_ProvinceInfo(
                        CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i),
                        this.getPotential_BasedOnNeighboringProvs(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i), nCivID),
                        1
                     )
                  );
                  break;
               }
            }
         }

         if (!possibleMoveTo.isEmpty()) {
            int tMaxArmy = 1;
            float tMaxPotential = 1.0F;
            float tMaxRegion_NumOfProvinces = 1.0F;
            float tMaxRegion_Potential = 1.0F;
            int tMaxDL = 1;
            List<Integer> tMovingArmy = new ArrayList<>();
            int i = 0;
            int iSize = possibleMoveTo.size();
            int tempMovingArmy = 0;

            while (i < iSize) {
               if (possibleMoveTo.get(i).iValue > tMaxPotential) {
                  tMaxPotential = possibleMoveTo.get(i).iValue;
               }

               Province provincePossibleMoveToI = CFG.core.getProv(possibleMoveTo.get(i).iProvinceID);
               if (provincePossibleMoveToI.getDangerLevel_WithArmy() > tMaxDL) {
                  tMaxDL = provincePossibleMoveToI.getDangerLevel_WithArmy();
               }

               if (provincePossibleMoveToI.getRegion_NumOfProvinces() > tMaxRegion_NumOfProvinces) {
                  tMaxRegion_NumOfProvinces = provincePossibleMoveToI.getRegion_NumOfProvinces();
               }

               if (provincePossibleMoveToI.getPotentialRegion() > tMaxRegion_Potential) {
                  tMaxRegion_Potential = provincePossibleMoveToI.getPotentialRegion();
               }

               tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, possibleMoveTo.get(i).iProvinceID);
               tMovingArmy.add(tempMovingArmy);
               if (provincePossibleMoveToI.getArmyID(0) + tempMovingArmy > tMaxArmy) {
                  tMaxArmy = provincePossibleMoveToI.getArmyID(0) + tempMovingArmy;
               }

               i++;
            }

            i = 0;

            for (int iSizex = possibleMoveTo.size(); i < iSizex; i++) {
               possibleMoveTo.get(i).iValue = this.getValue_PositionOfArmy(
                  nCivID, possibleMoveTo, i, tMovingArmy.get(i), tMaxPotential, tMaxRegion_Potential, tMaxDL, tMaxArmy, nArmy.iArmy, nArmy.iArmy
               );
            }

            List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();
            if (!possibleMoveTo.isEmpty()) {
               iSize = 0;
               tempMovingArmy = 1;

               for (int iSizex = possibleMoveTo.size(); tempMovingArmy < iSizex; tempMovingArmy++) {
                  if (possibleMoveTo.get(iSize).iValue < possibleMoveTo.get(tempMovingArmy).iValue) {
                     iSize = tempMovingArmy;
                  }
               }

               sortedFrontProvinces.add(possibleMoveTo.get(iSize));
               possibleMoveTo.remove(iSize);
            }

            RegroupArmy_AtWar tryRegroupArmy = new RegroupArmy_AtWar(nCivID, nArmy.iProvinceID, sortedFrontProvinces.get(0).iProvinceID);
            if (tryRegroupArmy.getRouteSize() > 0) {
               if (tryRegroupArmy.getRouteSize() == 1) {
                  if (!CFG.gameAction.moveArmyAction(nArmy.iProvinceID, sortedFrontProvinces.get(0).iProvinceID, nArmy.iArmy, nCivID, true, false)) {
                  }
               } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                  tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                  tryRegroupArmy.removeRoute(0);
                  tryRegroupArmy.setNumOfUnits(nArmy.iArmy);
                  CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
               }
            }

            return true;
         } else {
            if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0 && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID) {
               RegroupArmy_AtWar tryRegroupArmy = new RegroupArmy_AtWar(nCivID, nArmy.iProvinceID, CFG.core.getCiv(nCivID).getCapitalProvID());
               if (tryRegroupArmy.getRouteSize() > 0) {
                  if (tryRegroupArmy.getRouteSize() == 1) {
                     if (!CFG.gameAction.moveArmyAction(nArmy.iProvinceID, CFG.core.getCiv(nCivID).getCapitalProvID(), nArmy.iArmy, nCivID, true, false)) {
                     }
                  } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                     tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                     tryRegroupArmy.removeRoute(0);
                     tryRegroupArmy.setNumOfUnits(nArmy.iArmy);
                     CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                  }
               } else {
                  CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
               }
            } else {
               CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
            }

            return true;
         }
      }
   }

   public final boolean regroupArmy_PrepareForWar_WithoutDanger(int nCivID, AI_RegoupArmyData nArmy) {
      try {
         float percOfArmyToRegroup = Math.max((float)nArmy.iArmy / CFG.core.getCiv(nCivID).getNumberOfUnits(), 0.01F);

         try {
            if (CFG.core.getCiv(nCivID).getCivRegion(CFG.core.getProv(nArmy.iProvinceID).getCivRegionID()).getProvincesSize() > 1) {
               int tMaxDL = 1;
               float tMaxPotential = 1.0F;
               List<AI_ProvinceInfo> tempFrontProvinces = new ArrayList<>();

               for (int i = CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.size() - 1; i >= 0; i--) {
                  for (int u = 0; u < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; u++) {
                     if (CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).iWithCivID
                        == CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(u).onCivID) {
                        try {
                           if (CFG.core
                                 .getProv(CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).lProvinces.get(0))
                                 .getCivRegionID()
                              == CFG.core.getProv(nArmy.iProvinceID).getCivRegionID()) {
                              for (int j = CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).lProvinces.size() - 1;
                                 j >= 0;
                                 j--
                              ) {
                                 boolean wasAdded = false;

                                 for (int k = tempFrontProvinces.size() - 1; k >= 0; k--) {
                                    if (tempFrontProvinces.get(k).iProvinceID
                                       == CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).lProvinces.get(j)) {
                                       wasAdded = true;
                                       break;
                                    }
                                 }

                                 if (!wasAdded) {
                                    tempFrontProvinces.add(
                                       new AI_ProvinceInfo(
                                          CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).lProvinces.get(j), 1, 1
                                       )
                                    );
                                 }
                              }
                           }
                        } catch (IndexOutOfBoundsException var16) {
                        }
                     }
                  }
               }

               if (tempFrontProvinces.size() > 0) {
                  int tMaxArmy = 1;
                  List<Integer> tMovingArmy = new ArrayList<>();
                  int i = 0;
                  int iSize = tempFrontProvinces.size();
                  int tempMovingArmy = 0;

                  while (i < iSize) {
                     if (tempFrontProvinces.get(i).iValue > tMaxPotential) {
                        tMaxPotential = tempFrontProvinces.get(i).iValue;
                     }

                     if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy() > tMaxDL) {
                        tMaxDL = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy();
                     }

                     tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, tempFrontProvinces.get(i).iProvinceID);
                     tMovingArmy.add(tempMovingArmy);
                     if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy > tMaxArmy) {
                        tMaxArmy = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy;
                     }

                     i++;
                  }

                  i = 0;

                  for (int iSizex = tempFrontProvinces.size(); i < iSizex; i++) {
                     tempFrontProvinces.get(i).iValue = (
                                 1.0F
                                    - (float)(CFG.core.getProvinceArmy(tempFrontProvinces.get(i).iProvinceID) + tMovingArmy.get(i)) / tMaxArmy
                                    + 0.2F * ((float)CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLvl() / tMaxDL)
                                    + 0.2F
                                       * (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialModified_WAR_MoveFrom(nCivID) / tMaxPotential)
                                    + 0.2F * CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getNeighProvinceOfCivWasLost()
                              )
                              * tempFrontProvinces.get(i).iRecruitable
                           == 0.0F
                        ? 0.725F
                        : 1.0F;
                  }

                  List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();

                  while (tempFrontProvinces.size() > 0) {
                     iSize = 0;
                     tempMovingArmy = 1;

                     for (int iSizex = tempFrontProvinces.size(); tempMovingArmy < iSizex; tempMovingArmy++) {
                        if (tempFrontProvinces.get(iSize).iValue < tempFrontProvinces.get(tempMovingArmy).iValue) {
                           iSize = tempMovingArmy;
                        }
                     }

                     sortedFrontProvinces.add(tempFrontProvinces.get(iSize));
                     tempFrontProvinces.remove(iSize);
                  }

                  iSize = 1;
                  if (GameValues.gvAiArmy.REGROUP_AT_PEACE_MAX_ONE_MOVE_IF_PERC_OF_ARMY > percOfArmyToRegroup) {
                     iSize = 1;
                  } else {
                     iSize = Math.max(
                        1,
                        Math.min(
                           (CFG.core.getCiv(nCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE)
                              / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE,
                           Math.min(CFG.core.getCiv(nCivID).getNumOfProvs(), 2 + CFG.oR.nextInt(3))
                        )
                     );
                     if (percOfArmyToRegroup > 0.4F) {
                        iSize = Math.min(iSize, 4);
                     } else if (percOfArmyToRegroup > 0.3F) {
                        iSize = Math.min(iSize, 3);
                     } else if (percOfArmyToRegroup > 0.2F) {
                        iSize = Math.min(iSize, 2);
                     } else {
                        iSize = Math.min(iSize, 1);
                     }
                  }

                  List<AI_ProvinceInfo> tRecruitArmiesForProvinces = new ArrayList<>();
                  float totalValues = 0.0F;

                  for (int ix = 0; ix < iSize && ix < sortedFrontProvinces.size(); ix++) {
                     tRecruitArmiesForProvinces.add(sortedFrontProvinces.get(ix));
                     totalValues += sortedFrontProvinces.get(ix).iValue;
                  }

                  for (int ix = 0; ix < tRecruitArmiesForProvinces.size(); ix++) {
                     int tArmyToRecruit_PRE = (int)Math.ceil(nArmy.iArmy * tRecruitArmiesForProvinces.get(ix).iValue / totalValues);
                     if (tArmyToRecruit_PRE <= 0) {
                        break;
                     }

                     RegroupArmy tryRegroupArmy = new RegroupArmy(nCivID, nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID);
                     if (tryRegroupArmy.getRouteSize() > 0) {
                        if (tryRegroupArmy.getRouteSize() == 1) {
                           if (!CFG.gameAction
                              .moveArmyAction(nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                           }
                        } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false)) {
                           tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                           tryRegroupArmy.removeRoute(0);
                           tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
                           CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                        }
                     }
                  }

                  return true;
               }
            }
         } catch (NullPointerException var17) {
         }

         List<AI_NeighProvinces> listOfPossibleProvinces = this.getAllNeighboringProvincesInRange_RegroupPrepareForWAr(
            nArmy.iProvinceID,
            nCivID,
            CFG.core.getCiv(nCivID).civGD.civPers.REGROUP_AT_PEACE_MAX_PROVINCES + CFG.core.getCiv(nCivID).getNumOfProvs() / 15,
            new ArrayList<>(),
            new ArrayList<>()
         );
         if (listOfPossibleProvinces.size() > 0) {
            int nNumOfPossibleMovements = CFG.core.getCiv(nCivID).getMovemPoints()
               / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE;
            if (percOfArmyToRegroup > 0.54F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 4);
            } else if (percOfArmyToRegroup > 0.35F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 3);
            } else if (percOfArmyToRegroup > 0.25F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 2);
            } else {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 1);
            }

            boolean provincesWithDanger = false;

            for (int i = listOfPossibleProvinces.size() - 1; i >= 0; i--) {
               if (CFG.core.getProv(listOfPossibleProvinces.get(i).iProvinceID).getDangerLvl() > 0) {
                  provincesWithDanger = true;
                  break;
               }
            }

            if (provincesWithDanger) {
               List<Integer> tSortedIDs = new ArrayList<>();
               List<Integer> tData = new ArrayList<>();

               for (int i = listOfPossibleProvinces.size() - 1; i >= 0; i--) {
                  tData.add(i);
               }

               while (tData.size() > 0) {
                  int tBest = 0;

                  for (int i = tData.size() - 1; i > 0; i--) {
                     if (CFG.core.getProv(listOfPossibleProvinces.get(tData.get(tBest)).iProvinceID).getDangerLevel_WithArmy()
                        < CFG.core.getProv(listOfPossibleProvinces.get(tData.get(i)).iProvinceID).getDangerLevel_WithArmy()) {
                        tBest = i;
                     }
                  }

                  tSortedIDs.add(tData.get(tBest));
                  tData.remove(tBest);
               }

               int nDangerTotal = 0;

               for (int i = 0; i < nNumOfPossibleMovements && i < tSortedIDs.size(); i++) {
                  nDangerTotal += CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getDangerLevel_WithArmy();
               }

               int tIDOfFisrttSuccesfulMovement = -1;

               for (int i = 0; i < nNumOfPossibleMovements && i < tSortedIDs.size() && nArmy.iArmy > 0; i++) {
                  RegroupArmy tryRegroupArmy = new RegroupArmy(nCivID, nArmy.iProvinceID, listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID);
                  if (tryRegroupArmy.getRouteSize() > 0) {
                     int tArmyToMove = i != nNumOfPossibleMovements && i != tSortedIDs.size() - 1
                        ? (int)Math.ceil(
                           nArmy.iArmy
                              * ((float)CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getDangerLevel_WithArmy() / nDangerTotal)
                        )
                        : nArmy.iArmy;
                     nArmy.iArmy -= tArmyToMove;
                     if (tArmyToMove <= 0) {
                        break;
                     }

                     if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToMove, nCivID, true, false)) {
                        if (tryRegroupArmy.getRouteSize() > 1) {
                           CFG.core
                              .getCiv(nCivID)
                              .civGD
                              .civPlans
                              .armiesMissions
                              .add(
                                 new CivArmyMission_RegroupAfterRecruitment(
                                    nCivID, tryRegroupArmy.getRoute(0), listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID, tArmyToMove
                                 )
                              );
                        }

                        tIDOfFisrttSuccesfulMovement = i;
                     }
                  } else if (tIDOfFisrttSuccesfulMovement >= 0) {
                     tryRegroupArmy = new RegroupArmy(
                        nCivID, nArmy.iProvinceID, listOfPossibleProvinces.get(tSortedIDs.get(tIDOfFisrttSuccesfulMovement)).iProvinceID
                     );
                     if (tryRegroupArmy.getRouteSize() > 0
                        && CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                        if (tryRegroupArmy.getRouteSize() > 1) {
                           CFG.core
                              .getCiv(nCivID)
                              .civGD
                              .civPlans
                              .armiesMissions
                              .add(
                                 new CivArmyMission_RegroupAfterRecruitment(
                                    nCivID,
                                    tryRegroupArmy.getRoute(0),
                                    listOfPossibleProvinces.get(tSortedIDs.get(tIDOfFisrttSuccesfulMovement)).iProvinceID,
                                    nArmy.iArmy
                                 )
                              );
                        }

                        return true;
                     }
                  }
               }

               if (tIDOfFisrttSuccesfulMovement >= 0) {
                  return true;
               }
            }
         }
      } catch (IndexOutOfBoundsException ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final boolean regroupArmy_AtWar_WithoutDanger(int nCivID, AI_RegoupArmyData nArmy) {
      try {
         float percOfArmyToRegroup = Math.max((float)nArmy.iArmy / CFG.core.getCiv(nCivID).getNumberOfUnits(), 0.01F);

         try {
            if (CFG.core.getCiv(nCivID).getCivRegion(CFG.core.getProv(nArmy.iProvinceID).getCivRegionID()).getProvincesSize() > 1) {
               int tMaxDL = 1;
               float tMaxPotential = 1.0F;
               List<AI_ProvinceInfo> tempFrontProvinces = new ArrayList<>();

               for (int i = CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.size() - 1; i >= 0; i--) {
                  if (CFG.core.getCivsAtWar(nCivID, CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).iWithCivID)) {
                     try {
                        if (CFG.core
                              .getProv(CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).lProvinces.get(0))
                              .getCivRegionID()
                           == CFG.core.getProv(nArmy.iProvinceID).getCivRegionID()) {
                           for (int j = CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).lProvinces.size() - 1; j >= 0; j--) {
                              boolean wasAdded = false;

                              for (int k = tempFrontProvinces.size() - 1; k >= 0; k--) {
                                 if (tempFrontProvinces.get(k).iProvinceID
                                    == CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).lProvinces.get(j)) {
                                    wasAdded = true;
                                    break;
                                 }
                              }

                              if (!wasAdded) {
                                 tempFrontProvinces.add(
                                    new AI_ProvinceInfo(
                                       CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).lFrontLines.get(i).lProvinces.get(j), 1, 1
                                    )
                                 );
                              }
                           }
                        }
                     } catch (IndexOutOfBoundsException var17) {
                     }
                  }
               }

               if (tempFrontProvinces.size() > 0) {
                  int tMaxArmy = 1;
                  List<Integer> tMovingArmy = new ArrayList<>();
                  int i = 0;
                  int iSize = tempFrontProvinces.size();
                  int tempMovingArmy = 0;

                  while (i < iSize) {
                     if (tempFrontProvinces.get(i).iValue > tMaxPotential) {
                        tMaxPotential = tempFrontProvinces.get(i).iValue;
                     }

                     if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy() > tMaxDL) {
                        tMaxDL = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy();
                     }

                     tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, tempFrontProvinces.get(i).iProvinceID);
                     tMovingArmy.add(tempMovingArmy);
                     if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy > tMaxArmy) {
                        tMaxArmy = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy;
                     }

                     i++;
                  }

                  i = 0;

                  for (int iSizex = tempFrontProvinces.size(); i < iSizex; i++) {
                     tempFrontProvinces.get(i).iValue = (
                                 1.0F
                                    - (float)(CFG.core.getProvinceArmy(tempFrontProvinces.get(i).iProvinceID) + tMovingArmy.get(i)) / tMaxArmy
                                    + 0.2F * ((float)CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLvl() / tMaxDL)
                                    + 0.2F
                                       * (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialModified_WAR_MoveFrom(nCivID) / tMaxPotential)
                                    + 0.2F * CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getNeighProvinceOfCivWasLost()
                              )
                              * tempFrontProvinces.get(i).iRecruitable
                           == 0.0F
                        ? 0.725F
                        : 1.0F;
                  }

                  List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();

                  while (tempFrontProvinces.size() > 0) {
                     iSize = 0;
                     tempMovingArmy = 1;

                     for (int iSizex = tempFrontProvinces.size(); tempMovingArmy < iSizex; tempMovingArmy++) {
                        if (tempFrontProvinces.get(iSize).iValue < tempFrontProvinces.get(tempMovingArmy).iValue) {
                           iSize = tempMovingArmy;
                        }
                     }

                     sortedFrontProvinces.add(tempFrontProvinces.get(iSize));
                     tempFrontProvinces.remove(iSize);
                  }

                  iSize = 1;
                  if (GameValues.gvAiArmy.REGROUP_AT_PEACE_MAX_ONE_MOVE_IF_PERC_OF_ARMY > percOfArmyToRegroup) {
                     iSize = 1;
                  } else {
                     iSize = Math.max(
                        1,
                        Math.min(
                           (CFG.core.getCiv(nCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE)
                              / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE,
                           Math.min(CFG.core.getCiv(nCivID).getNumOfProvs(), 2 + CFG.oR.nextInt(3))
                        )
                     );
                     if (percOfArmyToRegroup > 0.34F) {
                        iSize = Math.min(iSize, 4);
                     } else if (percOfArmyToRegroup > 0.24F) {
                        iSize = Math.min(iSize, 3);
                     } else if (percOfArmyToRegroup > 0.1F) {
                        iSize = Math.min(iSize, 2);
                     } else {
                        iSize = Math.min(iSize, 1);
                     }
                  }

                  List<AI_ProvinceInfo> tRecruitArmiesForProvinces = new ArrayList<>();
                  float totalValues = 0.0F;

                  for (int ix = 0; ix < iSize && ix < sortedFrontProvinces.size(); ix++) {
                     tRecruitArmiesForProvinces.add(sortedFrontProvinces.get(ix));
                     totalValues += sortedFrontProvinces.get(ix).iValue;
                  }

                  for (int ix = 0; ix < tRecruitArmiesForProvinces.size(); ix++) {
                     int tempArmyInThisMove = nArmy.iArmy;
                     if (CFG.core.getCiv(nCivID).getBordersWithEnemy() == 0
                        && CFG.core.getProv(nArmy.iProvinceID).getCivId() == nCivID
                        && CFG.core.getProv(tRecruitArmiesForProvinces.get(ix).iProvinceID).getCivId() != nCivID) {
                        tempArmyInThisMove = (int)Math.ceil(tempArmyInThisMove * (0.72F + CFG.oR.nextInt(12) / 100.0F));
                     }

                     int tArmyToRecruit_PRE = (int)Math.ceil(tempArmyInThisMove * tRecruitArmiesForProvinces.get(ix).iValue / totalValues);
                     if (tArmyToRecruit_PRE <= 0) {
                        break;
                     }

                     RegroupArmy_ToTheFront_Double tryRegroupArmy = new RegroupArmy_ToTheFront_Double(
                        nCivID, nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID
                     );
                     if (tryRegroupArmy.getRouteSize() > 0) {
                        if (tryRegroupArmy.getRouteSize() == 1) {
                           if (!CFG.gameAction
                              .moveArmyAction(nArmy.iProvinceID, tRecruitArmiesForProvinces.get(ix).iProvinceID, tArmyToRecruit_PRE, nCivID, true, false)) {
                           }
                        } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToRecruit_PRE, nCivID, true, false)) {
                           tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                           tryRegroupArmy.removeRoute(0);
                           tryRegroupArmy.setNumOfUnits(tArmyToRecruit_PRE);
                           CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                        }
                     }
                  }

                  return true;
               }
            }
         } catch (NullPointerException var18) {
         }

         List<AI_NeighProvinces> listOfPossibleProvinces = this.getAllNeighboringProvincesInRange_RegroupAtWar(
            nArmy.iProvinceID,
            nCivID,
            CFG.core.getCiv(nCivID).civGD.civPers.REGROUP_AT_PEACE_MAX_PROVINCES + CFG.core.getCiv(nCivID).getNumOfProvs() / 15,
            new ArrayList<>(),
            new ArrayList<>()
         );
         if (listOfPossibleProvinces.size() > 0) {
            int nNumOfPossibleMovements = CFG.core.getCiv(nCivID).getMovemPoints()
               / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE;
            if (percOfArmyToRegroup > 0.54F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 4);
            } else if (percOfArmyToRegroup > 0.34F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 3);
            } else if (percOfArmyToRegroup > 0.19F) {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 2);
            } else {
               nNumOfPossibleMovements = Math.min(nNumOfPossibleMovements, 1);
            }

            boolean provincesWithDanger = false;

            for (int i = listOfPossibleProvinces.size() - 1; i >= 0; i--) {
               if (CFG.core.getProv(listOfPossibleProvinces.get(i).iProvinceID).getDangerLvl() > 0) {
                  provincesWithDanger = true;
                  break;
               }
            }

            if (provincesWithDanger) {
               List<Integer> tSortedIDs = new ArrayList<>();
               List<Integer> tData = new ArrayList<>();

               for (int i = listOfPossibleProvinces.size() - 1; i >= 0; i--) {
                  tData.add(i);
               }

               while (tData.size() > 0) {
                  int tBest = 0;

                  for (int i = tData.size() - 1; i > 0; i--) {
                     if (CFG.core.getProv(listOfPossibleProvinces.get(tData.get(tBest)).iProvinceID).getDangerLevel_WithArmy()
                        < CFG.core.getProv(listOfPossibleProvinces.get(tData.get(i)).iProvinceID).getDangerLevel_WithArmy()) {
                        tBest = i;
                     }
                  }

                  tSortedIDs.add(tData.get(tBest));
                  tData.remove(tBest);
               }

               int nDangerTotal = 0;

               for (int i = 0; i < nNumOfPossibleMovements && i < tSortedIDs.size(); i++) {
                  nDangerTotal += CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getDangerLevel_WithArmy();
               }

               int tIDOfFisrttSuccesfulMovement = -1;

               for (int i = 0; i < nNumOfPossibleMovements && i < tSortedIDs.size() && nArmy.iArmy > 0; i++) {
                  RegroupArmy_AtWar tryRegroupArmy = new RegroupArmy_AtWar(
                     nCivID, nArmy.iProvinceID, listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID
                  );
                  if (tryRegroupArmy.getRouteSize() > 0) {
                     int tempArmyInThisMove = nArmy.iArmy;
                     if (CFG.core.getCiv(nCivID).getBordersWithEnemy() == 0
                        && CFG.core.getProv(nArmy.iProvinceID).getCivId() == nCivID
                        && CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getCivId() != nCivID) {
                        tempArmyInThisMove = (int)Math.ceil(tempArmyInThisMove * (0.72F + CFG.oR.nextInt(12) / 100.0F));
                     }

                     int tArmyToMove = i != nNumOfPossibleMovements && i != tSortedIDs.size() - 1
                        ? (int)Math.ceil(
                           tempArmyInThisMove
                              * ((float)CFG.core.getProv(listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID).getDangerLevel_WithArmy() / nDangerTotal)
                        )
                        : tempArmyInThisMove;
                     nArmy.iArmy -= tArmyToMove;
                     if (tArmyToMove <= 0) {
                        break;
                     }

                     if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), tArmyToMove, nCivID, true, false)) {
                        if (tryRegroupArmy.getRouteSize() > 1) {
                           CFG.core
                              .getCiv(nCivID)
                              .civGD
                              .civPlans
                              .armiesMissions
                              .add(
                                 new CivArmyMission_RegroupAfterRecruitment_War_Double(
                                    nCivID, tryRegroupArmy.getRoute(0), listOfPossibleProvinces.get(tSortedIDs.get(i)).iProvinceID, tArmyToMove
                                 )
                              );
                        }

                        tIDOfFisrttSuccesfulMovement = i;
                     }
                  }
               }

               if (tIDOfFisrttSuccesfulMovement >= 0) {
                  return true;
               }
            }
         }

         if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
            && CFG.core.getCiv(nCivID).getCapitalProvID() != nArmy.iProvinceID
            && (
               CFG.core.getCiv(nCivID).getBordersWithEnemy() > 0
                  || CFG.core.getProv(nArmy.iProvinceID).getNeighSeaProvincesSize() <= 0
                  || CFG.oR.nextInt(100) >= 80
            )
            && CFG.oR.nextInt(100) < 15) {
            if (percOfArmyToRegroup < 0.01F) {
               CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
            } else {
               RegroupArmy_AtWar tryRegroupArmy = new RegroupArmy_AtWar(nCivID, nArmy.iProvinceID, CFG.core.getCiv(nCivID).getCapitalProvID());
               if (tryRegroupArmy.getRouteSize() > 0) {
                  if (tryRegroupArmy.getRouteSize() == 1) {
                     if (!CFG.gameAction.moveArmyAction(nArmy.iProvinceID, CFG.core.getCiv(nCivID).getCapitalProvID(), nArmy.iArmy, nCivID, true, false)) {
                     }
                  } else if (CFG.gameAction.moveArmyAction(nArmy.iProvinceID, tryRegroupArmy.getRoute(0), nArmy.iArmy, nCivID, true, false)) {
                     tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                     tryRegroupArmy.removeRoute(0);
                     tryRegroupArmy.setNumOfUnits(nArmy.iArmy);
                     CFG.core.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                  }
               } else if (!CFG.core.getCiv(CFG.core.getProv(nArmy.iProvinceID).getCivId()).getCivRegion(CFG.core.getProv(nArmy.iProvinceID).getCivRegionID()).isKeyRegion
                  )
                {
                  CFG.gameAction.disbandArmy(nArmy.iProvinceID, nArmy.iArmy, nCivID);
               }
            }
         }
      } catch (IndexOutOfBoundsException ex) {
         CFG.exceptionStack(ex);
      } catch (StackOverflowError ex) {
         CFG.exceptionStack(ex);
      } catch (NullPointerException ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_RegroupAtWar(
      int nProvinceID, int nCivID, int iRange, List<AI_NeighProvinces> out, List<Integer> was
   ) {
      List<Integer> recentlyAdded = new ArrayList<>();
      recentlyAdded.add(nProvinceID);
      was.add(nProvinceID);
      CFG.core.getProv(nProvinceID).wasInProv = true;
      List<Integer> currProvinces = new ArrayList<>();
      int nIteration_Distance = 0;
      int iFirstFoundRange = -1;

      while ((nIteration_Distance < iRange || out.size() == 0) && recentlyAdded.size() > 0) {
         currProvinces.clear();
         nIteration_Distance++;

         for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
            boolean wasntAdded = true;

            for (int j = currProvinces.size() - 1; j >= 0; j--) {
               if (currProvinces.get(j) == recentlyAdded.get(a)) {
                  wasntAdded = false;
                  break;
               }
            }

            if (wasntAdded) {
               currProvinces.add(recentlyAdded.get(a));
            }
         }

         recentlyAdded.clear();

         for (int a = currProvinces.size() - 1; a >= 0; a--) {
            for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
               if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                  was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                  if (CFG.core.isAlly(nCivID, CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId())
                     || CFG.core.getMilitaryAccess(nCivID, CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId()) > 0) {
                     if (CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getBordersWithEnemy()) {
                        boolean bordersWithOurEnemy = false;

                        for (int z = 0; z < CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getNeighProvincesSize(); z++) {
                           if (CFG.core
                              .getCivsAtWar(
                                 nCivID,
                                 CFG.core
                                    .getProv(CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getNeighProvinces(z))
                                    .getCivId()
                              )) {
                              bordersWithOurEnemy = true;
                              break;
                           }
                        }

                        if (bordersWithOurEnemy) {
                           out.add(new AI_NeighProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance));
                           if (iFirstFoundRange < 0) {
                              iFirstFoundRange = nIteration_Distance;
                           }
                        }
                     } else if (this.moveAtWar_BordersWithEnemyCheck(nCivID, CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i))) {
                        out.add(new AI_NeighProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance));
                        if (iFirstFoundRange < 0) {
                           iFirstFoundRange = nIteration_Distance;
                        }
                     }

                     recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  }
               }
            }
         }

         if (iFirstFoundRange > 0 && iFirstFoundRange + 2 < nIteration_Distance) {
            break;
         }
      }

      for (int j = was.size() - 1; j >= 0; j--) {
         CFG.core.getProv(was.get(j)).wasInProv = false;
      }

      recentlyAdded.clear();
      List<Integer> var15 = null;
      was.clear();
      List<Integer> var14 = null;
      return out;
   }

   public final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_RegroupPrepareForWAr(
      int nProvinceID, int nCivID, int iRange, List<AI_NeighProvinces> out, List<Integer> was
   ) {
      List<Integer> recentlyAdded = new ArrayList<>();
      recentlyAdded.add(nProvinceID);
      was.add(nProvinceID);
      CFG.core.getProv(nProvinceID).wasInProv = true;
      List<Integer> currProvinces = new ArrayList<>();
      int nIteration_Distance = 0;
      int iFirstFoundRange = -1;

      while ((nIteration_Distance < iRange || out.size() == 0) && recentlyAdded.size() > 0) {
         currProvinces.clear();
         nIteration_Distance++;

         for (int a = recentlyAdded.size() - 1; a >= 0; a--) {
            boolean wasntAdded = true;

            for (int j = currProvinces.size() - 1; j >= 0; j--) {
               if (currProvinces.get(j) == recentlyAdded.get(a)) {
                  wasntAdded = false;
                  break;
               }
            }

            if (wasntAdded) {
               currProvinces.add(recentlyAdded.get(a));
            }
         }

         recentlyAdded.clear();

         for (int a = currProvinces.size() - 1; a >= 0; a--) {
            for (int i = 0; i < CFG.core.getProv(currProvinces.get(a)).getNeighProvincesSize(); i++) {
               if (!CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv) {
                  was.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).wasInProv = true;
                  if (CFG.core.isAlly(nCivID, CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId())
                     || CFG.core.getMilitaryAccess(nCivID, CFG.core.getProv(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i)).getCivId()) > 0) {
                     if (CFG.oAI.prepareForWar_BordersWithEnemy(nCivID, CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i))) {
                        out.add(new AI_NeighProvinces(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i), nIteration_Distance));
                        if (iFirstFoundRange < 0) {
                           iFirstFoundRange = nIteration_Distance;
                        }
                     }

                     recentlyAdded.add(CFG.core.getProv(currProvinces.get(a)).getNeighProvinces(i));
                  }
               }
            }
         }

         if (iFirstFoundRange > 0 && iFirstFoundRange + 2 < nIteration_Distance) {
            break;
         }
      }

      for (int j = was.size() - 1; j >= 0; j--) {
         CFG.core.getProv(was.get(j)).wasInProv = false;
      }

      recentlyAdded.clear();
      List<Integer> var14 = null;
      was.clear();
      List<Integer> var13 = null;
      return out;
   }

   public final void prepareForWar_Recruit(
      int nCivID, List<AI_ProvinceInfo_War> sortedFrontProvinces, List<Integer> lFrontIDsWithArmies, boolean forSeaInvasion
   ) {
      if (CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT) {
         if (lFrontIDsWithArmies.size() * CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
               <= CFG.core.getCiv(nCivID).getMovemPoints()
            || !(
               Math.max(
                     (float)(CFG.core.getCiv(nCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT)
                        / CFG.core.getCiv(nCivID).getNumberOfUnits(),
                     0.001F
                  )
                  < 0.048F
            )
            || CFG.oR.nextInt(100) >= 85) {
            int nUpkeepLeft = (int)(
               CFG.core.getCiv(nCivID).iBudget
                     * (
                        0.8F
                           - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                           - CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                     )
                  - CFG.core.getCiv(nCivID).iBudget * CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC
            );
            if (nUpkeepLeft >= 0) {
               if (!forSeaInvasion
                  && CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getNeighSeaProvincesSize() > 0) {
                  boolean aldAdded = false;

                  for (int k = sortedFrontProvinces.size() - 1; k >= 0; k--) {
                     if (sortedFrontProvinces.get(k).iProvinceID == CFG.core.getCiv(nCivID).getCapitalProvID()) {
                        aldAdded = true;
                        break;
                     }
                  }

                  if (!aldAdded) {
                     sortedFrontProvinces.add(
                        new AI_ProvinceInfo_War(
                           CFG.core.getCiv(nCivID).getCapitalProvID(),
                           this.getPotential_BasedOnNeighboringProvs(CFG.core.getCiv(nCivID).getCapitalProvID(), nCivID),
                           true
                        )
                     );
                  }
               }

               int numOfUnitsToRecruit_MAX = (int)(
                  nUpkeepLeft / (CFG.gameUpdate.getMilitaryUpkeep_WithoutDefensivePosition(sortedFrontProvinces.get(0).iProvinceID, 1000, nCivID) / 1000.0F)
               );
               int iNumOfMaxRecruitments = Math.max(
                  1,
                  Math.min(
                     (
                           CFG.core.getCiv(nCivID).getMovemPoints()
                              - (
                                 lFrontIDsWithArmies.size() > 0
                                    ? CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE * lFrontIDsWithArmies.size()
                                    : CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE_OWN_PROVINCE
                              )
                        )
                        / CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT,
                     CFG.core.getCiv(nCivID).getNumOfProvs()
                  )
               );
               if (lFrontIDsWithArmies.size() > 1
                  && iNumOfMaxRecruitments > 1
                  && Math.min(CFG.core.getCiv(nCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT, numOfUnitsToRecruit_MAX)
                     <= sortedFrontProvinces.get(0).getRecruitableArmy(nCivID)
                  && (float)Math.min(CFG.core.getCiv(nCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT, numOfUnitsToRecruit_MAX)
                     < CFG.core.getCiv(nCivID).getNumberOfUnits() * 0.35F
                  && CFG.oR.nextInt(100) < 95) {
                  iNumOfMaxRecruitments = 1;
               }

               List<AI_ProvinceInfo_War> tRecruitArmiesForProvinces = new ArrayList<>();
               float totalValues = 0.0F;

               for (int i = 0; i < iNumOfMaxRecruitments && i < sortedFrontProvinces.size(); i++) {
                  tRecruitArmiesForProvinces.add(sortedFrontProvinces.get(i));
                  totalValues += sortedFrontProvinces.get(i).iValue;
               }

               int tempMoneyPre = (int)CFG.core.getCiv(nCivID).getGold();
               boolean armyRecruited = false;

               for (int i = 0; i < tRecruitArmiesForProvinces.size(); i++) {
                  int tArmyToRecruit_PRE = (int)(
                     Math.min(
                           numOfUnitsToRecruit_MAX,
                           tempMoneyPre
                              / (
                                 CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getLvlOfArmoury() > 0
                                    ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                    : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                              )
                        )
                        * tRecruitArmiesForProvinces.get(i).iValue
                        / totalValues
                  );
                  boolean notEnoughRecruits = false;
                  if (tRecruitArmiesForProvinces.get(i).getRecruitableArmy(nCivID) < tArmyToRecruit_PRE) {
                     notEnoughRecruits = true;
                  }

                  if (!CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).isOccupied()
                     && CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getCivId() == nCivID
                     && !notEnoughRecruits) {
                     int tArmyToRecruit = (int)(
                        Math.min(
                              numOfUnitsToRecruit_MAX,
                              Math.min(
                                 numOfUnitsToRecruit_MAX,
                                 tempMoneyPre
                                    / (
                                       CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getLvlOfArmoury() > 0
                                          ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                          : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                    )
                              )
                           )
                           * tRecruitArmiesForProvinces.get(i).iValue
                           / totalValues
                     );
                     if (CFG.core.getCiv(nCivID).recruitArmy_AI(tRecruitArmiesForProvinces.get(i).iProvinceID, tArmyToRecruit)) {
                        armyRecruited = true;
                     }
                  } else {
                     List<AI_NeighProvinces> listOfPossibleProvincesToRecruit = CFG.oAI
                        .getAllNeighboringProvincesInRange_RecruitAtWAr(
                           tRecruitArmiesForProvinces.get(i).iProvinceID,
                           nCivID,
                           Math.max(10, CFG.core.getCiv(nCivID).getNumOfProvs() / 8),
                           true,
                           false,
                           new ArrayList<>(),
                           new ArrayList<>()
                        );
                     if (listOfPossibleProvincesToRecruit.size() > 0) {
                        int tempRand = 0;
                        if (!notEnoughRecruits && CFG.oR.nextInt(100) >= 90) {
                           tempRand = CFG.oR.nextInt(listOfPossibleProvincesToRecruit.size());
                        } else {
                           int tBest = 0;
                           int tBestArmy = CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(tBest).iProvinceID);

                           for (int k = 1; k < listOfPossibleProvincesToRecruit.size(); k++) {
                              if (tBestArmy < CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(k).iProvinceID)) {
                                 tBest = k;
                                 tBestArmy = CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(k).iProvinceID);
                              }
                           }

                           tempRand = tBest;
                        }

                        if (CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, nCivID)
                           < tRecruitArmiesForProvinces.get(i).getRecruitableArmy(nCivID) * 1.2F) {
                           int tArmyToRecruit = (int)(
                              Math.min(
                                    numOfUnitsToRecruit_MAX,
                                    Math.min(
                                       numOfUnitsToRecruit_MAX,
                                       tempMoneyPre
                                          / (
                                             CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getLvlOfArmoury() > 0
                                                ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                                : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                          )
                                    )
                                 )
                                 * tRecruitArmiesForProvinces.get(i).iValue
                                 / totalValues
                           );
                           if (CFG.core.getCiv(nCivID).recruitArmy_AI(tRecruitArmiesForProvinces.get(i).iProvinceID, tArmyToRecruit)) {
                              armyRecruited = true;
                           }
                        } else {
                           int tArmyToRecruit = (int)(
                              Math.min(
                                    numOfUnitsToRecruit_MAX,
                                    Math.min(
                                       numOfUnitsToRecruit_MAX,
                                       tempMoneyPre
                                          / (
                                             CFG.core.getProv(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID).getLvlOfArmoury() > 0
                                                ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                                : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                          )
                                    )
                                 )
                                 * tRecruitArmiesForProvinces.get(i).iValue
                                 / totalValues
                           );
                           if (CFG.core.getCiv(nCivID).recruitArmy_AI(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, tArmyToRecruit)) {
                              armyRecruited = true;
                           }

                           int tempArmy = CFG.core.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID);
                           if (tempArmy > 0) {
                              CFG.core
                                 .getCiv(nCivID)
                                 .civGD
                                 .civPlans
                                 .armiesMissions
                                 .add(
                                    new CivArmyMission_RegroupAfterRecruitment(
                                       nCivID,
                                       listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID,
                                       tRecruitArmiesForProvinces.get(i).iProvinceID,
                                       tempArmy
                                    )
                                 );
                           }
                        }
                     }
                  }
               }

               if (armyRecruited && CFG.core.getCiv(nCivID).getGold() < GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * 5) {
                  CFG.core.getCiv(nCivID).civGD.moveAtWar_ArmyFullyRecruitedLastTurn = true;
               }
            }
         }
      }
   }

   public final void moveAtWar_Recruit(int nCivID, List<AI_ProvinceInfo_War> sortedFrontProvinces, List<Integer> lFrontIDsWithArmies, boolean forSeaInvasion) {
      Civilization civ = CFG.core.getCiv(nCivID);
      if (civ.getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_RECRUIT) {
         if (lFrontIDsWithArmies.size() * CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE <= civ.getMovemPoints()
            || !(Math.max((float)(civ.getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT) / civ.getNumberOfUnits(), 0.001F) < 0.048F)
            || CFG.oR.nextInt(100) >= 85) {
            int nUpkeepLeft = (int)(
               civ.iBudget
                     * (
                        (
                              forSeaInvasion
                                 ? civ.civGD.civPers.MIN_MILITARY_SPENDINGS_NOT_BORDERING_WITH_ENEMY
                                 : (
                                    civ.getBordersWithEnemy() == 0
                                       ? civ.civGD.civPers.MIN_MILITARY_SPENDINGS_NOT_BORDERING_WITH_ENEMY
                                       : civ.civGD.civPers.MIN_MILITARY_SPENDINGS_RECRUIT_AT_WAR
                                 )
                           )
                           - CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).getMin_Goods(nCivID)
                           - CFG.ideologiesMgr.getInvestments(civ.getIdeology(), nCivID)
                     )
                  - civ.iBudget * civ.iMilitaryUpkeep_PERC
            );
            if (nUpkeepLeft >= 0) {
               if (!forSeaInvasion
                  && civ.getCapitalProvID() >= 0
                  && CFG.core.getProv(civ.getCapitalProvID()).getCivId() == nCivID
                  && CFG.core.getProv(civ.getCapitalProvID()).getNeighSeaProvincesSize() > 0) {
                  boolean aldAdded = false;

                  for (int k = sortedFrontProvinces.size() - 1; k >= 0; k--) {
                     if (sortedFrontProvinces.get(k).iProvinceID == civ.getCapitalProvID()) {
                        aldAdded = true;
                        break;
                     }
                  }

                  if (!aldAdded) {
                     sortedFrontProvinces.add(
                        new AI_ProvinceInfo_War(civ.getCapitalProvID(), this.getPotential_BasedOnNeighboringProvs(civ.getCapitalProvID(), nCivID), true)
                     );
                  }
               }

               int numOfUnitsToRecruit_MAX = (int)(
                  nUpkeepLeft / (CFG.gameUpdate.getMilitaryUpkeep_WithoutDefensivePosition(sortedFrontProvinces.get(0).iProvinceID, 1000, nCivID) / 1000.0F)
               );
               int iNumOfMaxRecruitments = Math.max(
                  1,
                  Math.min(
                     (
                           civ.getMovemPoints()
                              - (
                                 lFrontIDsWithArmies.size() > 0
                                    ? CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE * lFrontIDsWithArmies.size()
                                    : CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_MOVE_OWN_PROVINCE
                              )
                        )
                        / CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).COST_OF_RECRUIT,
                     civ.getNumOfProvs()
                  )
               );
               if (lFrontIDsWithArmies.size() > 1
                  && iNumOfMaxRecruitments > 1
                  && Math.min(civ.getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT, numOfUnitsToRecruit_MAX)
                     <= sortedFrontProvinces.get(0).getRecruitableArmy(nCivID)
                  && (float)Math.min(civ.getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT, numOfUnitsToRecruit_MAX)
                     < civ.getNumberOfUnits() * 0.35F
                  && CFG.oR.nextInt(100) < 95) {
                  iNumOfMaxRecruitments = 1;
               }

               List<AI_ProvinceInfo_War> tRecruitArmiesForProvinces = new ArrayList<>();
               float totalValues = 0.0F;

               for (int i = 0; i < iNumOfMaxRecruitments && i < sortedFrontProvinces.size(); i++) {
                  tRecruitArmiesForProvinces.add(sortedFrontProvinces.get(i));
                  totalValues += sortedFrontProvinces.get(i).iValue;
               }

               int tempMoneyPre = (int)civ.getGold();
               boolean armyRecruited = false;

               for (int i = 0; i < tRecruitArmiesForProvinces.size(); i++) {
                  int tArmyToRecruit_PRE = (int)(
                     Math.min(
                           numOfUnitsToRecruit_MAX,
                           tempMoneyPre
                              / (
                                 CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getLvlOfArmoury() > 0
                                    ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                    : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                              )
                        )
                        * tRecruitArmiesForProvinces.get(i).iValue
                        / totalValues
                  );
                  boolean notEnoughRecruits = false;
                  if (tRecruitArmiesForProvinces.get(i).getRecruitableArmy(nCivID) < tArmyToRecruit_PRE) {
                     notEnoughRecruits = true;
                  }

                  if (!CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).isOccupied()
                     && CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getCivId() == nCivID
                     && !notEnoughRecruits) {
                     int tArmyToRecruit = (int)(
                        Math.min(
                              numOfUnitsToRecruit_MAX,
                              Math.min(
                                 numOfUnitsToRecruit_MAX,
                                 tempMoneyPre
                                    / (
                                       CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getLvlOfArmoury() > 0
                                          ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                          : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                    )
                              )
                           )
                           * tRecruitArmiesForProvinces.get(i).iValue
                           / totalValues
                     );
                     if (civ.recruitArmy_AI(tRecruitArmiesForProvinces.get(i).iProvinceID, tArmyToRecruit)) {
                        armyRecruited = true;
                     }
                  } else {
                     List<AI_NeighProvinces> listOfPossibleProvincesToRecruit = CFG.oAI
                        .getAllNeighboringProvincesInRange_RecruitAtWAr(
                           tRecruitArmiesForProvinces.get(i).iProvinceID,
                           nCivID,
                           Math.max(10, civ.getNumOfProvs() / 8),
                           true,
                           false,
                           new ArrayList<>(),
                           new ArrayList<>()
                        );
                     if (!listOfPossibleProvincesToRecruit.isEmpty()) {
                        int tempRand = 0;
                        if (!notEnoughRecruits && CFG.oR.nextInt(100) >= 90) {
                           tempRand = CFG.oR.nextInt(listOfPossibleProvincesToRecruit.size());
                        } else {
                           int tBest = 0;
                           int tBestArmy = CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(tBest).iProvinceID);

                           for (int k = 1; k < listOfPossibleProvincesToRecruit.size(); k++) {
                              if (tBestArmy < CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(k).iProvinceID)) {
                                 tBest = k;
                                 tBestArmy = CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(k).iProvinceID);
                              }
                           }

                           tempRand = tBest;
                        }

                        if (CFG.gameAction.gMARY(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, nCivID)
                           < tRecruitArmiesForProvinces.get(i).getRecruitableArmy(nCivID) * 1.2F) {
                           int tArmyToRecruit = (int)(
                              Math.min(
                                    numOfUnitsToRecruit_MAX,
                                    Math.min(
                                       numOfUnitsToRecruit_MAX,
                                       tempMoneyPre
                                          / (
                                             CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getLvlOfArmoury() > 0
                                                ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                                : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                          )
                                    )
                                 )
                                 * tRecruitArmiesForProvinces.get(i).iValue
                                 / totalValues
                           );
                           if (civ.recruitArmy_AI(tRecruitArmiesForProvinces.get(i).iProvinceID, tArmyToRecruit)) {
                              armyRecruited = true;
                           }
                        } else {
                           int tArmyToRecruit = (int)(
                              Math.min(
                                    numOfUnitsToRecruit_MAX,
                                    Math.min(
                                       numOfUnitsToRecruit_MAX,
                                       tempMoneyPre
                                          / (
                                             CFG.core.getProv(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID).getLvlOfArmoury() > 0
                                                ? GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT - 1
                                                : GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                          )
                                    )
                                 )
                                 * tRecruitArmiesForProvinces.get(i).iValue
                                 / totalValues
                           );
                           if (civ.recruitArmy_AI(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, tArmyToRecruit)) {
                              armyRecruited = true;
                           }

                           int tempArmy = civ.getRecruitArmy_BasedOnProvinceID(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID);
                           if (tempArmy > 0) {
                              civ.civGD
                                 .civPlans
                                 .armiesMissions
                                 .add(
                                    new CivArmyMission_RegroupAfterRecruitment_War(
                                       nCivID,
                                       listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID,
                                       tRecruitArmiesForProvinces.get(i).iProvinceID,
                                       tempArmy
                                    )
                                 );
                           }
                        }
                     } else if (!forSeaInvasion) {
                        boolean addMission = true;

                        for (int k = civ.civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
                           if (civ.civGD.civPlans.armiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.NAVAL_INVASION
                              && civ.civGD.civPlans.armiesMissions.get(k).toProvinceID == tRecruitArmiesForProvinces.get(i).iProvinceID) {
                              addMission = false;
                              break;
                           }
                        }

                        if (addMission) {
                           int tMoveTo = tRecruitArmiesForProvinces.get(i).iProvinceID;
                           if (CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getNeighSeaProvincesSize() == 0) {
                              boolean provinceUpdated = false;

                              for (int z = 0; z < CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getNeighSeaProvincesSize(); z++) {
                                 if (CFG.core.getProv(CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getNeighProvinces(z)).getLvlOfPort() >= 0
                                    && (
                                       CFG.core.getProv(CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getNeighProvinces(z)).getCivId()
                                             == nCivID
                                          || CFG.core
                                             .getCivsAtWar(
                                                nCivID,
                                                CFG.core
                                                   .getProv(CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getNeighProvinces(z))
                                                   .getCivId()
                                             )
                                    )) {
                                    if (provinceUpdated) {
                                       if (CFG.oR.nextInt(100) < 50) {
                                          tMoveTo = CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getNeighProvinces(z);
                                       }
                                    } else {
                                       tMoveTo = CFG.core.getProv(tRecruitArmiesForProvinces.get(i).iProvinceID).getNeighProvinces(z);
                                       provinceUpdated = true;
                                    }
                                 }
                              }
                           }

                           if (GameValues.gvAiWar.USE_NEW_NAVAL_INVASION) {
                              this.moveAtWar_AtSea_ToProvinceID_New(nCivID, tMoveTo);
                           } else {
                              this.moveAtWar_AtSea_ToProvinceID(nCivID, tMoveTo);
                           }
                        }
                     }
                  }
               }

               if (armyRecruited && civ.getGold() < GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT * 5) {
                  civ.civGD.moveAtWar_ArmyFullyRecruitedLastTurn = true;
               }
            }
         }
      }
   }

   public void buildStartingBuildings(int nCivID) {
      try {
         if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0) {
            if (CFG.core.getCiv(nCivID).getTechLevel()
               >= BuildingsManager.getTower_TechLevel(1) * GameValues.gvProvince.STARTING_BUILDING_WATCHTOWER_TECH_REQUIRED) {
               CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setLvlOfWatchTower(1);
            }

            if (CFG.core.getCiv(nCivID).getTechLevel() >= BuildingsManager.getFort_TechLevel(1) * GameValues.gvProvince.STARTING_BUILDING_FORT_TECH_REQUIRED) {
               CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setLvlOfFort(1);
            }

            if (CFG.core.getCiv(nCivID).getTechLevel() >= BuildingsManager.getPort_TechLevel(1) * GameValues.gvProvince.STARTING_BUILDING_PORT_TECH_REQUIRED) {
               this.buildStartingBuildings_Port(nCivID);
            }

            if (CFG.core.getCiv(nCivID).getTechLevel() >= BuildingsManager.getFarm_TechLevel(1)
               && CFG.oR.nextInt(1000) < GameValues.gvProvince.STARTING_BUILDING_FARM_RANDOM_1000) {
               CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setLvlOfFarm(1);
            }

            if (CFG.core.getCiv(nCivID).getTechLevel() >= BuildingsManager.getMarket_TechLevel(1)
               && CFG.oR.nextInt(1000) < GameValues.gvProvince.STARTING_BUILDING_MARKET_RANDOM_1000) {
               CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setLvlOfMarket(1);
            }

            if (CFG.core.getCiv(nCivID).getTechLevel() >= BuildingsManager.getWorkshop_TechLevel(1)
               && CFG.oR.nextInt(1000) < GameValues.gvProvince.STARTING_BUILDING_WORKSHOP_RANDOM_1000) {
               CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setLvlOfWorkshop(1);
            }

            if (CFG.core.getCiv(nCivID).getTechLevel() >= BuildingsManager.getLibrary_TechLevel(1)
               && CFG.oR.nextInt(1000) < GameValues.gvProvince.STARTING_BUILDING_LIBRARY_RANDOM_1000) {
               CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).setLvlOfLibrary(1);
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void buildStartingBuildings_Port(int nCivID) {
      int buildPortInProvinceID = -1;
      if (CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getLvlOfPort() >= 0) {
         buildPortInProvinceID = CFG.core.getCiv(nCivID).getCapitalProvID();
      } else {
         for (int j = 0; j < CFG.core.getCiv(nCivID).getNumOfProvs(); j++) {
            if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(j)).getLvlOfPort() == 0) {
               if (buildPortInProvinceID < 0) {
                  buildPortInProvinceID = CFG.core.getCiv(nCivID).getProvID(j);
               } else if (CFG.core.getProv(buildPortInProvinceID).getPop().getPops()
                  < CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(j)).getPop().getPops()) {
                  buildPortInProvinceID = CFG.core.getCiv(nCivID).getProvID(j);
               }
            }
         }
      }

      if (buildPortInProvinceID >= 0 && CFG.core.getProv(buildPortInProvinceID).getLvlOfPort() >= 0) {
         CFG.core.getProv(buildPortInProvinceID).setLvlOfPort(1);
      }
   }

   public static final long getMoney_MinReserve_LockTreasury(int nCivID) {
      return CFG.core.getCiv(nCivID).civGD.changeTypeOfGovernment != null
         ? Math.max(CFG.core.getCiv(nCivID).civGD.changeTypeOfGovernment.iCost, CFG.core.getCiv(nCivID).civGD.iLockTreasury)
         : CFG.core.getCiv(nCivID).civGD.iLockTreasury;
   }

   public static final long getMoney_MinReserve(int nCivID) {
      return (long)Math.max(
         (float)getMoney_MinReserve_LockTreasury(nCivID), CFG.core.getCiv(nCivID).iBudget * CFG.core.getCiv(nCivID).civGD.civPers.TREASURY_RESERVE
      );
   }

   public void manageBudget(int nCivID) {
      CFG.core
         .getCiv(nCivID)
         .setSpendingGoodsB(
            Math.max(
               CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID) + 0.01F, CFG.core.getCiv(nCivID).getSpendingGoodsB()
            )
         );
      CFG.core
         .getCiv(nCivID)
         .setSpendingInvestmentsB(
            Math.max(CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID) + 0.01F, CFG.core.getCiv(nCivID).getSpendingInvestmentsB())
         );
      if (!CFG.core.getCiv(nCivID).isAtWarC() && !CFG.core.getCiv(nCivID).civGD.civPlans.isPreparingForTheWar()) {
         float reserveModifier = GameValues.gvAiBudget.GOLD_RESERVE_BASE;
         if (CFG.core.getCiv(nCivID).getGold() < getMoney_MinReserve_LockTreasury(nCivID)) {
            reserveModifier = GameValues.gvAiBudget.GOLD_RESERVE_LOCKED;
            if (CFG.core.getCiv(nCivID).getGold() > 0L) {
               reserveModifier += GameValues.gvAiBudget.GOLD_RESERVE_LOCKED_BONUS
                  * ((float)CFG.core.getCiv(nCivID).getGold() / (float)getMoney_MinReserve_LockTreasury(nCivID));
            }
         } else {
            if (CFG.core.getCiv(nCivID).getGold() < getMoney_MinReserve(nCivID)) {
               if (CFG.gameUpdate.getInflationPerc(nCivID) * 100.0F > 0.0F) {
                  reserveModifier = 1.0F + CFG.gameUpdate.getInflationPerc(nCivID) * 100.0F;
                  CFG.core.getCiv(nCivID).civGD.civPers.TREASURY_RESERVE = Math.max(
                     GameValues.gvAiBudget.GOLD_RESERVE_TREASURY_MAX,
                     CFG.core.getCiv(nCivID).civGD.civPers.TREASURY_RESERVE - GameValues.gvAiBudget.GOLD_RESERVE_TREASURY_DECREASE
                  );
               } else {
                  reserveModifier = CFG.core.getCiv(nCivID).civGD.civPers.TREASURY_RESERVE_MODIFIER
                     + (1.0F - CFG.core.getCiv(nCivID).civGD.civPers.TREASURY_RESERVE_MODIFIER)
                        * (float)CFG.core.getCiv(nCivID).getGold()
                        / (CFG.core.getCiv(nCivID).iBudget * CFG.core.getCiv(nCivID).civGD.civPers.TREASURY_RESERVE);
               }
            } else if (CFG.gameUpdate.getInflationPerc(nCivID) * 100.0F > 0.0F) {
               reserveModifier = 1.0F + CFG.gameUpdate.getInflationPerc(nCivID) * 100.0F;
            }

            if (!CFG.core.getCiv(nCivID).provincesWithLowStability.isEmpty()) {
               int tAssimilateCost = GameManager.assimilateCost(
                     CFG.core.getCiv(nCivID).provincesWithLowStability.get(0), GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MAX / 2
                  )
                  * CFG.core.getCiv(nCivID).provincesWithLowStability.size();
               reserveModifier = Math.min(
                  reserveModifier,
                  GameValues.gvAiBudget.GOLD_RESERVE_ASSIMILATION_MIN
                     + GameValues.gvAiBudget.GOLD_RESERVE_ASSIMILATION_SCALE * (float)CFG.core.getCiv(nCivID).getGold() / tAssimilateCost
               );
            }
         }

         float fHappinessLeft = GameValues.gvAiBudget.BASE_HAPPINESS;
         float happinessDiff;
         if (CFG.core.getCiv(nCivID).getHappiness() - CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV < 0) {
            if (CFG.core.getCiv(nCivID).getHappiness() < GameValues.gvAiBudget.HAPPINESS_THRESHOLD_VERY_LOW) {
               fHappinessLeft = CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV / 100.0F / GameValues.gvAiBudget.HAPPINESS_DIVISOR_VERY_LOW;
               happinessDiff = 0.0F;
            } else if (CFG.core.getCiv(nCivID).getHappiness() < GameValues.gvAiBudget.HAPPINESS_THRESHOLD_LOW) {
               fHappinessLeft = CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV / 100.0F / GameValues.gvAiBudget.HAPPINESS_DIVISOR_LOW;
               happinessDiff = 0.0F;
            } else if (CFG.core.getCiv(nCivID).getHappiness() < GameValues.gvAiBudget.HAPPINESS_THRESHOLD_MEDIUM) {
               fHappinessLeft = CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV / 100.0F / GameValues.gvAiBudget.HAPPINESS_DIVISOR_MEDIUM;
               happinessDiff = 0.0F;
            } else {
               happinessDiff = (1.0F - fHappinessLeft)
                  * ((float)CFG.core.getCiv(nCivID).getHappiness() / CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV);
            }
         } else {
            happinessDiff = 1.0F - fHappinessLeft;
            if (CFG.core.getCiv(nCivID).getHappiness() > GameValues.gvAiBudget.HAPPINESS_THRESHOLD_HIGH
               && CFG.core.getCiv(nCivID).getHappiness()
                  > CFG.core.getCiv(nCivID).civGD.civPers.MIN_PROVINCE_HAPPINESS_RUN_FESTIVAL
                     * GameValues.gvAiBudget.MIN_PROVINCE_HAPPINESS_RUN_FESTIVAL_MODIFIER) {
               happinessDiff = 1.0F - fHappinessLeft + CFG.oR.nextInt(GameValues.gvAiBudget.HAPPINESS_HIGH_RANDOM_1000) / 1000.0F;
            }
         }

         CFG.core
            .getCiv(nCivID)
            .setTaxationLvl(
               (
                     CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(nCivID).getIdeology(), nCivID) * fHappinessLeft
                        + CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(nCivID).getIdeology(), nCivID) * happinessDiff
                  )
                  * CFG.core.getCiv(nCivID).civGD.civPers.TAXATION_LEVEL
            );
         this.updateMilitarySpending(nCivID);
         float nSpendingsLeft = GameValues.gvAiBudget.TOTAL_BUDGET_BASE
            - CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC
            - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
            - CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID);
         if (nSpendingsLeft > 0.0F) {
            if (CFG.core.getCiv(nCivID).getGold() < 0L) {
               nSpendingsLeft *= GameValues.gvAiBudget.NO_MONEY_SPENDING_MIN + CFG.oR.nextInt(GameValues.gvAiBudget.NO_MONEY_SPENDING_RAND_100) / 100.0F;
               float tTotal = CFG.core.getCiv(nCivID).civGD.civPers.GOODS_EXTRA_PERC_OF_BUDGET
                  + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                  + CFG.core.getCiv(nCivID).civGD.civPers.RESEARCH_PERC_OF_BUDGET;
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingGoodsB(
                     Math.max(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                           + CFG.core.getCiv(nCivID).civGD.civPers.GOODS_EXTRA_PERC_OF_BUDGET
                              / tTotal
                              * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS),
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                     )
                  );
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingInvestmentsB(
                     Math.max(
                        CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                           + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                              / tTotal
                              * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS),
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).MIN_INVESTMENTS
                     )
                  );
               CFG.core.getCiv(nCivID).setSpendingResearchB(0.0F);
            } else {
               float extraDevelopment = 1.0F;
               if (CFG.core.getCiv(nCivID).fAverageDevelopment / CFG.core.getCiv(nCivID).getTechLevel()
                  < CFG.core.getCiv(nCivID).civGD.civPers.MIN_DIFFERENCE_IN_DEVELOPMENT_TO_TECHNOLOGY) {
                  extraDevelopment = 1.0F
                     + (
                           CFG.core.getCiv(nCivID).civGD.civPers.MIN_DIFFERENCE_IN_DEVELOPMENT_TO_TECHNOLOGY
                              - CFG.core.getCiv(nCivID).fAverageDevelopment / CFG.core.getCiv(nCivID).getTechLevel()
                        )
                        / CFG.core.getCiv(nCivID).getTechLevel();
               }

               float tTotal = CFG.core.getCiv(nCivID).civGD.civPers.GOODS_EXTRA_PERC_OF_BUDGET
                  + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET * extraDevelopment
                  + CFG.core.getCiv(nCivID).civGD.civPers.RESEARCH_PERC_OF_BUDGET;
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingGoodsB(
                     Math.max(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                           + CFG.core.getCiv(nCivID).civGD.civPers.GOODS_EXTRA_PERC_OF_BUDGET
                              / tTotal
                              * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS)
                              * reserveModifier,
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                     )
                  );
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingInvestmentsB(
                     Math.max(
                        CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                           + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                              * extraDevelopment
                              / tTotal
                              * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS)
                              * reserveModifier,
                        CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                     )
                  );
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingResearchB(
                     CFG.core.getCiv(nCivID).civGD.civPers.RESEARCH_PERC_OF_BUDGET
                        / tTotal
                        * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS)
                        * reserveModifier
                  );
            }
         } else {
            CFG.core.getCiv(nCivID).setSpendingResearchB(0.0F);
         }

         if (CFG.core.getCiv(nCivID).getGold() > GameValues.gvAiBudget.MAX_RESEARCH_IF_GOLD_OVER
            && CFG.core.getCiv(nCivID).getTechLevel() < GameValues.gvTechnology.MAX_TECHNOLOGY_LEVEL) {
            CFG.core.getCiv(nCivID).setSpendingResearchB(1.0F);
         }
      } else {
         if (CFG.core.getCiv(nCivID).isAtWarWithCivs.isEmpty()) {
            CFG.core.getCiv(nCivID).civGD.civPers.MIN_MILITARY_SPENDINGS_WAR = CFG.core.getCiv(nCivID).civGD.civPers.MIN_MILITARY_SPENDINGS;
         } else {
            int iBudgetOfEnemies = 0;

            for (int i = CFG.core.getCiv(nCivID).isAtWarWithCivs.size() - 1; i >= 0; i--) {
               iBudgetOfEnemies += (int)Math.max(
                  1.0F,
                  CFG.core.getCiv(CFG.core.getCiv(nCivID).isAtWarWithCivs.get(i)).iBudget
                     * CFG.core.getCiv(nCivID).civGD.civPers.MIN_MILITARY_SPENDINGS_WAR_MODIFIER
               );
            }

            CFG.core.getCiv(nCivID).civGD.civPers.MIN_MILITARY_SPENDINGS_WAR = Math.max(
               Math.min(2.0F, (float)iBudgetOfEnemies / CFG.core.getCiv(nCivID).iBudget), CFG.core.getCiv(nCivID).civGD.civPers.MIN_MILITARY_SPENDINGS
            );
         }

         float fHappinessLeft = GameValues.gvAiBudget.WAR_BASE_HAPPINESS;
         float happinessDiff;
         if (CFG.core.getCiv(nCivID).getHappiness() - CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV < 0) {
            if (CFG.core.getCiv(nCivID).getHappiness() < GameValues.gvAiBudget.WAR_HAPPINESS_THRESHOLD_VERY_LOW) {
               fHappinessLeft = CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV / 100.0F / GameValues.gvAiBudget.WAR_HAPPINESS_DIVISOR_VERY_LOW;
               happinessDiff = 0.0F;
            } else if (CFG.core.getCiv(nCivID).getHappiness() < GameValues.gvAiBudget.WAR_HAPPINESS_THRESHOLD_LOW) {
               fHappinessLeft = CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV / 100.0F / GameValues.gvAiBudget.WAR_HAPPINESS_DIVISOR_LOW;
               happinessDiff = 0.0F;
            } else if (CFG.core.getCiv(nCivID).getHappiness() < GameValues.gvAiBudget.WAR_HAPPINESS_THRESHOLD_MEDIUM) {
               fHappinessLeft = CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV / 100.0F / GameValues.gvAiBudget.WAR_HAPPINESS_DIVISOR_MEDIUM;
               happinessDiff = 0.0F;
            } else {
               happinessDiff = (1.0F - fHappinessLeft)
                  * ((float)CFG.core.getCiv(nCivID).getHappiness() / CFG.core.getCiv(nCivID).civGD.civPers.MIN_HAPPINESS_FOR_CIV);
            }
         } else {
            happinessDiff = 1.0F - fHappinessLeft;
            if (CFG.core.getCiv(nCivID).getHappiness() > GameValues.gvAiBudget.WAR_HAPPINESS_THRESHOLD_HIGH
               && CFG.core.getCiv(nCivID).getHappiness()
                  > CFG.core.getCiv(nCivID).civGD.civPers.MIN_PROVINCE_HAPPINESS_RUN_FESTIVAL
                     * GameValues.gvAiBudget.WAR_MIN_PROVINCE_HAPPINESS_RUN_FESTIVAL_MODIFIER) {
               happinessDiff = 1.0F - fHappinessLeft + CFG.oR.nextInt(GameValues.gvAiBudget.WAR_HAPPINESS_HIGH_RANDOM_1000) / 1000.0F;
            }
         }

         CFG.core
            .getCiv(nCivID)
            .setTaxationLvl(
               (
                     CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(nCivID).getIdeology(), nCivID) * fHappinessLeft
                        + CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(nCivID).getIdeology(), nCivID) * happinessDiff
                  )
                  * CFG.core.getCiv(nCivID).civGD.civPers.TAXATION_LEVEL
            );
         this.updateMilitarySpending(nCivID);
         float reserveModifier = GameValues.gvAiBudget.WAR_GOLD_RESERVE_BASE;
         float nSpendingsLeft = GameValues.gvAiBudget.WAR_TOTAL_BUDGET_BASE
            - CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC
            - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
            - CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID);
         if (CFG.core.getCiv(nCivID).civGD.civPers.MIN_MILITARY_SPENDINGS_WAR > CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC) {
            reserveModifier = reserveModifier
               - GameValues.gvAiBudget.WAR_GOLD_RESERVE_REDUCTION_BASE
               - GameValues.gvAiBudget.WAR_GOLD_RESERVE_REDUCTION_SCALE
                  * (1.0F - CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC / Math.min(1.0F, CFG.core.getCiv(nCivID).civGD.civPers.MIN_MILITARY_SPENDINGS_WAR));
         } else {
            reserveModifier = GameValues.gvAiBudget.WAR_GOLD_RESERVE_LOW;
         }

         if (CFG.gameUpdate.getInflationPerc(nCivID) * 100.0F > 0.0F) {
            reserveModifier = 1.0F + CFG.gameUpdate.getInflationPerc(nCivID) * 100.0F;
         }

         if (nSpendingsLeft > 0.0F) {
            if (CFG.core.getCiv(nCivID).getGold() < 0L) {
               nSpendingsLeft *= GameValues.gvAiBudget.WAR_NO_MONEY_SPENDING_MIN
                  + CFG.oR.nextInt(GameValues.gvAiBudget.WAR_NO_MONEY_SPENDING_RAND_100) / 100.0F;
               float tTotal = CFG.core.getCiv(nCivID).civGD.civPers.GOODS_EXTRA_PERC_OF_BUDGET
                  + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                  + CFG.core.getCiv(nCivID).civGD.civPers.RESEARCH_PERC_OF_BUDGET;
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingGoodsB(
                     Math.max(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                           + CFG.core.getCiv(nCivID).civGD.civPers.GOODS_EXTRA_PERC_OF_BUDGET
                              / tTotal
                              * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS),
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                     )
                  );
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingInvestmentsB(
                     Math.max(
                        CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                           + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                              / tTotal
                              * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS),
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).MIN_INVESTMENTS
                     )
                  );
               CFG.core.getCiv(nCivID).setSpendingResearchB(0.0F);
            } else {
               float extraDevelopment = 1.0F;
               if (CFG.core.getCiv(nCivID).fAverageDevelopment / CFG.core.getCiv(nCivID).getTechLevel()
                  < CFG.core.getCiv(nCivID).civGD.civPers.MIN_DIFFERENCE_IN_DEVELOPMENT_TO_TECHNOLOGY) {
                  extraDevelopment = 1.0F - CFG.core.getCiv(nCivID).fAverageDevelopment / CFG.core.getCiv(nCivID).getTechLevel();
               }

               float tTotal = CFG.core.getCiv(nCivID).civGD.civPers.GOODS_EXTRA_PERC_OF_BUDGET
                  + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                  + (
                        CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                           + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                     )
                     * extraDevelopment
                  + CFG.core.getCiv(nCivID).civGD.civPers.RESEARCH_PERC_OF_BUDGET;
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingGoodsB(
                     Math.max(
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                           + CFG.core.getCiv(nCivID).civGD.civPers.GOODS_EXTRA_PERC_OF_BUDGET
                              / tTotal
                              * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS)
                              * reserveModifier,
                        CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
                     )
                  );
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingInvestmentsB(
                     Math.max(
                        (
                              CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                                 + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                                 + (
                                       CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                                          + CFG.core.getCiv(nCivID).civGD.civPers.INVESTMENTS_EXTRA_PERC_OF_BUDGET
                                    )
                                    * extraDevelopment
                           )
                           / tTotal
                           * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS)
                           * reserveModifier,
                        CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                     )
                  );
               CFG.core
                  .getCiv(nCivID)
                  .setSpendingResearchB(
                     CFG.core.getCiv(nCivID).civGD.civPers.RESEARCH_PERC_OF_BUDGET
                        / tTotal
                        * (nSpendingsLeft * CFG.core.getCiv(nCivID).civGD.civPers.USE_OF_BUDGET_FOR_SPENDINGS)
                        * reserveModifier
                  );
            }
         } else {
            CFG.core.getCiv(nCivID).setSpendingResearchB(0.0F);
         }
      }
   }

   public final void manageVassalsTribute(int nCivID) {
      try {
         for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.vassals.size(); i++) {
            CFG.core
               .getCiv(nCivID)
               .civGD
               .vassals
               .get(i)
               .setTribute(
                  Math.min(
                     (int)(GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX * GameValues.gvAiVassals.PERCENTAGE_OF_INCOME_FOR_LORD_MAX_PERC_MAX),
                     (int)(
                        GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX
                           * (
                              CFG.core.getCiv(nCivID).VASSALS_TRIBUTE_PERC
                                 - (
                                    CFG.core.getCivRelationOfCivB(nCivID, CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID) > 0.0F
                                       ? CFG.core.getCiv(nCivID).VASSALS_TRIBUTE_PERC
                                          * CFG.core.getCiv(nCivID).VASSALS_TRIBUTE_PERC_FRIENDLY
                                          * CFG.core.getCivRelationOfCivB(nCivID, CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID)
                                          / 100.0F
                                       : 0.0F
                                 )
                                 + CFG.oR.nextInt((int)(CFG.core.getCiv(nCivID).VASSALS_TRIBUTE_PERC_RAND * 100.0F)) / 100.0F
                           )
                     )
                  )
               );
            if (CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID).getRelationD(nCivID) < 0.0F) {
               CFG.core
                  .getCiv(nCivID)
                  .getCivDiploGD()
                  .addImproveRelations(
                     nCivID,
                     CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID,
                     Math.min(
                        GameValues.gvAiVassals.UPDATE_VASSALS_TRIBUTE,
                        5 + Math.abs((int)(CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID).getRelationD(nCivID) - 1.0F))
                     )
                  );
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void happinessCrisis(int nCivID) {
      try {
         if (!CFG.core.getCiv(nCivID).provincesWithLowHappiness.isEmpty()
            && CFG.core.getCiv(nCivID).getMovemPoints() >= GameValues.gvFestival.COST_FESTIVAL_MOVEMENT_POINTS
            && (float)CFG.core.getCiv(nCivID).getGold() >= 0.5F * Festival.festivalCost(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(0))) {
            List<AI_Assimilate_Data> tempProvincesScore = new ArrayList<>();

            for (int i = CFG.core.getCiv(nCivID).provincesWithLowHappiness.size() - 1; i >= 0; i--) {
               if (CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i)).getHappi()
                  < GameValues.gvRebels.RISE_REVOLT_RISK_IN_PROVINCE_IF_HAPPINESS_BELOW) {
                  tempProvincesScore.add(
                     new AI_Assimilate_Data(
                        CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i),
                        CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i)).getPop().getPops()
                           * (1.0F - CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i)).getHappi() / 4.0F)
                     )
                  );
               } else {
                  tempProvincesScore.add(
                     new AI_Assimilate_Data(
                        CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i),
                        CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i)).getPop().getPops()
                           * (1.0F - CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i)).getHappi())
                     )
                  );
               }
            }

            List<AI_Assimilate_Data> tempSorted = new ArrayList<>();

            while (!tempProvincesScore.isEmpty()) {
               int tBest = 0;

               for (int i = tBest + 1; i < tempProvincesScore.size(); i++) {
                  if (tempProvincesScore.get(i).fScore > tempProvincesScore.get(tBest).fScore) {
                     tBest = i;
                  }
               }

               tempSorted.add(tempProvincesScore.get(tBest));
               tempProvincesScore.remove(tBest);
            }

            while (
               CFG.core.getCiv(nCivID).getMovemPoints() >= GameValues.gvFestival.COST_FESTIVAL_MOVEMENT_POINTS
                  && !tempSorted.isEmpty()
                  && Festival.addFestival(nCivID, tempSorted.get(0).iProvinceID)
            ) {
               tempSorted.remove(0);
            }

            tempSorted.clear();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public void updateMilitarySpending(int nCivID) {
      CFG.core.getCiv(nCivID).iMilitaryUpkeep_Total = (int)CFG.gameUpdate.getMilitaryUpkeep_Total(nCivID);
      if (CFG.core.getCiv(nCivID).iBudget <= 0 && CFG.core.getCiv(nCivID).getNumberOfUnits() > 0) {
         CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC = 100.0F;
      } else {
         CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC = Math.max(0.0F, (float)CFG.core.getCiv(nCivID).iMilitaryUpkeep_Total / CFG.core.getCiv(nCivID).iBudget);
      }
   }

   public long build_GetMoney(int nCivID) {
      return CFG.core.getCiv(nCivID).getGold() < getMoney_MinReserve(nCivID) ? 0L : CFG.core.getCiv(nCivID).getGold() - getMoney_MinReserve(nCivID);
   }

   public void buildBuildings(int nCivID) {
      if (this.build_GetMoney(nCivID) > 0L) {
         List<AI_Build> buildingsScore = new ArrayList<>();
         List<AI_Build_Option> buildingsOptions = new ArrayList<>();
         Civilization civ = CFG.core.getCiv(nCivID);

         try {
            if (civ.getTechLevel() >= BuildingsManager.getFarm_TechLevel(1)
               && civ.numOf_Farms_ProvincesPossibleToBuild * BuildingsManager.getWorkshop_MaxLevel_CanBuild(nCivID) > civ.numOf_Farms) {
               buildingsOptions.add(new AI_Build_Option());
            }

            if (civ.getTechLevel() >= BuildingsManager.getWorkshop_TechLevel(1)
               && civ.getNumOfProvs() * BuildingsManager.getWorkshop_MaxLevel_CanBuild(nCivID) > civ.numOf_Workshops) {
               buildingsOptions.add(new AI_Build_Option_Workshop());
            }

            if (civ.getTechLevel() >= BuildingsManager.getMarket_TechLevel(1)
               && civ.getNumOfProvs() * BuildingsManager.getMarket_MaxLevel_CanBuild(nCivID) > civ.numOf_Markets) {
               buildingsOptions.add(new AI_Build_Option_Market());
            }

            if (civ.getTechLevel() >= BuildingsManager.getLibrary_TechLevel(1)
               && civ.getNumOfProvs() * BuildingsManager.getLibrary_MaxLevel_CanBuild(nCivID) > civ.numOf_Libraries) {
               buildingsOptions.add(new AI_Build_Option_Library());
            }

            if (civ.getSeaAccess() > 0 && civ.getTechLevel() >= BuildingsManager.getPort_TechLevel(1) && civ.getNumOfProvs() > civ.numOf_Ports) {
               buildingsOptions.add(new AI_Build_Option_Port());
            }

            if (civ.getTechLevel() >= BuildingsManager.getArmoury_TechLevel(1) && civ.getNumOfProvs() > civ.numOf_Armories) {
               buildingsOptions.add(new AI_Build_Option_Armoury());
            }

            if (civ.getTechLevel() >= BuildingsManager.getSupply_TechLevel(1) && civ.getNumOfProvs() > civ.numOf_SuppliesCamp) {
               buildingsOptions.add(new AI_Build_Option_Supplies());
            }

            if (civ.getTechLevel() >= BuildingsManager.getFort_TechLevel(1)
               && civ.getNumOfProvs() * BuildingsManager.getFort_MaxLevel_CanBuild(nCivID) > civ.numOf_Forts) {
               buildingsOptions.add(new AI_Build_Option_Fort());
            }

            if (civ.getTechLevel() >= BuildingsManager.getTower_TechLevel(1)
               && civ.getNumOfProvs() * BuildingsManager.getTower_MaxLevel_CanBuild(nCivID) > civ.numOf_Towers) {
               buildingsOptions.add(new AI_Build_Option_Tower());
            }

            buildingsOptions.add(new AI_Build_Option_Invest());
            if (civ.fAverageDevelopment / civ.getTechLevel() < GameValues.gvAiInvest.INVEST_DEV_DEVELOPMENT_TO_TECH_RATIO) {
               buildingsOptions.add(new AI_Build_Option_Invest_Development());
            }

            buildingsOptions.add(new AI_Build_Option_Invest());
            if (!buildingsOptions.isEmpty()) {
               int tBestScore = 0;

               for (int i = tBestScore + 1; i < buildingsOptions.size(); i++) {
                  if (buildingsOptions.get(i).getScore(nCivID) > buildingsOptions.get(tBestScore).getScore(nCivID)) {
                     tBestScore = i;
                  }
               }

               buildingsScore.add(buildingsOptions.get(tBestScore).getData(nCivID));
               if (buildingsScore.get(0).build(nCivID, 0, false)) {
                  civ.buildCivPersonality_Buildings();
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         buildingsOptions.clear();
         List<AI_Build_Option> var9 = null;
         buildingsScore.clear();
         Object var8 = null;
      }
   }

   public void buildInvestEco(int nCivID) {
      if (this.build_GetMoney(nCivID) > 0L) {
         try {
            AI_Build_Option option = new AI_Build_Option_Invest2();
            AI_Build buildData = option.getData(nCivID);
            if (buildData.build(nCivID, 0, false)) {
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public void buildInvestDev(int nCivID) {
      if (this.build_GetMoney(nCivID) > 0L) {
         try {
            AI_Build_Option option = new AI_Build_Option_Invest_Development2();
            AI_Build buildData = option.getData(nCivID);
            if (buildData.build(nCivID, 0, false)) {
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public final void prepareArmyForRevolution(int nCivID) {
   }

   public final void assimilateProvinces(int nCivID) {
      try {
         if (CFG.core.getCiv(nCivID).getDiploPoints() >= GameValues.gvAssimilate.COST_ASSIMILATE_MOVEMENT
            && (float)CFG.core.getCiv(nCivID).getGold()
               >= GameValues.gvAssimilate.AI_ASSIMILATE_MIN_GOLD_MODIFIER
                  * GameManager.assimilateCost(CFG.core.getCiv(nCivID).provincesWithLowStability.get(0), GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MIN)) {
            List<AI_Assimilate_Data> tempAssimilateProvinces = new ArrayList<>();
            int tempCapital = CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
               ? CFG.core.getCiv(nCivID).getCapitalProvID()
               : CFG.core.getCiv(nCivID).getProvID(0);

            for (int i = CFG.core.getCiv(nCivID).provincesWithLowStability.size() - 1; i >= 0; i--) {
               tempAssimilateProvinces.add(
                  new AI_Assimilate_Data(
                     CFG.core.getCiv(nCivID).provincesWithLowStability.get(i),
                     CFG.core.getCiv(nCivID).civGD.civPers.ASSIMILATE_PERC_POPULATION_SCORE
                           * Math.min(
                              (float)CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowStability.get(i)).getPop().getPops()
                                 / CFG.core.getGameScenars().getScenario_StartingPopulation(),
                              1.0F
                           )
                        + CFG.core.getCiv(nCivID).civGD.civPers.ASSIMILATE_PERC_DISTANCE_SCORE
                           * Distance.getDistanceFromCapital_PercOfMax(tempCapital, CFG.core.getCiv(nCivID).provincesWithLowStability.get(i))
                        + CFG.core.getCiv(nCivID).civGD.civPers.ASSIMILATE_PERC_LOW_STABILITY_SCORE
                           * (1.0F - CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowStability.get(i)).getProviStability())
                  )
               );
            }

            List<AI_Assimilate_Data> tempSortedAssimilate = new ArrayList<>();

            while (!tempAssimilateProvinces.isEmpty()) {
               int tBest = 0;

               for (int i = tBest + 1; i < tempAssimilateProvinces.size(); i++) {
                  if (tempAssimilateProvinces.get(i).fScore > tempAssimilateProvinces.get(tBest).fScore) {
                     tBest = i;
                  }
               }

               tempSortedAssimilate.add(tempAssimilateProvinces.get(tBest));
               tempAssimilateProvinces.remove(tBest);
            }

            while (
               CFG.core.getCiv(nCivID).getDiploPoints() >= GameValues.gvAssimilate.COST_ASSIMILATE_MOVEMENT
                  && !tempSortedAssimilate.isEmpty()
                  && (float)CFG.core.getCiv(nCivID).getGold()
                     >= GameValues.gvAssimilate.AI_ASSIMILATE_MIN_GOLD_MODIFIER
                        * GameManager.assimilateCost(tempSortedAssimilate.get(0).iProvinceID, GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MIN)
                  && GameManager.addAssi(
                     nCivID,
                     tempSortedAssimilate.get(0).iProvinceID,
                     (int)Math.min(
                        Math.min(
                           (100.0F - CFG.core.getProv(tempSortedAssimilate.get(0).iProvinceID).getProviStability() * 100.0F)
                              / GameValues.gvAiProvince.ASSIMILATE_STABILITY_TO_TURNS_DIVISOR,
                           (float)(CFG.core.getCiv(nCivID).getGold() / GameManager.assimilateCost(tempSortedAssimilate.get(0).iProvinceID, 1))
                        ),
                        GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MAX
                     )
                  )
            ) {
               tempSortedAssimilate.remove(0);
            }

            tempSortedAssimilate.clear();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void hostFestivals(int nCivID, int iLimit) {
      try {
         if (CFG.core.getCiv(nCivID).getMovemPoints() >= GameValues.gvFestival.COST_FESTIVAL_MOVEMENT_POINTS
            && (float)CFG.core.getCiv(nCivID).getGold()
               >= GameValues.gvFestival.AI_FESTIVAL_MIN_GOLD_MODIFIER * Festival.festivalCost(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(0))) {
            List<AI_Assimilate_Data> tempProvincesScore = new ArrayList<>();
            int tempCapital = CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
               ? CFG.core.getCiv(nCivID).getCapitalProvID()
               : CFG.core.getCiv(nCivID).getProvID(0);

            for (int i = CFG.core.getCiv(nCivID).provincesWithLowHappiness.size() - 1; i >= 0; i--) {
               tempProvincesScore.add(
                  new AI_Assimilate_Data(
                     CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i),
                     (
                           CFG.core.getCiv(nCivID).civGD.civPers.ASSIMILATE_PERC_POPULATION_SCORE
                                 * Math.min(
                                    (float)CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i)).getPop().getPops()
                                       / CFG.core.getGameScenars().getScenario_StartingPopulation(),
                                    1.0F
                                 )
                              + CFG.core.getCiv(nCivID).civGD.civPers.ASSIMILATE_PERC_DISTANCE_SCORE
                                 * Distance.getDistanceFromCapital_PercOfMax(tempCapital, CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i))
                        )
                        * CFG.core.getProv(CFG.core.getCiv(nCivID).provincesWithLowHappiness.get(i)).getProviStability()
                  )
               );
            }

            List<AI_Assimilate_Data> tempSorted = new ArrayList<>();

            while (!tempProvincesScore.isEmpty()) {
               int tBest = 0;

               for (int i = tBest + 1; i < tempProvincesScore.size(); i++) {
                  if (tempProvincesScore.get(i).fScore > tempProvincesScore.get(tBest).fScore) {
                     tBest = i;
                  }
               }

               tempSorted.add(tempProvincesScore.get(tBest));
               tempProvincesScore.remove(tBest);
            }

            while (
               CFG.core.getCiv(nCivID).getMovemPoints() >= GameValues.gvFestival.COST_FESTIVAL_MOVEMENT_POINTS
                  && !tempSorted.isEmpty()
                  && (float)CFG.core.getCiv(nCivID).getGold()
                     >= GameValues.gvFestival.AI_FESTIVAL_MIN_GOLD_MODIFIER * Festival.festivalCost(tempSorted.get(0).iProvinceID)
                  && Festival.addFestival(nCivID, tempSorted.get(0).iProvinceID)
            ) {
               tempSorted.remove(0);
               if (iLimit-- <= 0) {
                  return;
               }
            }

            tempSorted.clear();
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void changeTypeOfIdeology(int nCivID) {
      if (CFG.core.getCiv(nCivID).civGD.changeTypeOfGovernment != null) {
         if (CFG.core.getCiv(nCivID).isAtWarC()) {
            CFG.core.getCiv(nCivID).civGD.changeTypeOfGovernment = null;
         } else if (CFG.core.getCiv(nCivID).civGD.changeTypeOfGovernment.action(nCivID)) {
            CFG.core.getCiv(nCivID).civGD.changeTypeOfGovernment = null;
         }
      }
   }

   public final void relocateLostCapital(int nCivID) {
      try {
         if (CFG.core.getCiv(nCivID).getCapitalProvID() == CFG.core.getCiv(nCivID).getCoreCapitalProvID()
            || CFG.core.getCiv(nCivID).getCoreCapitalProvID() < 0
            || CFG.core.getProv(CFG.core.getCiv(nCivID).getCoreCapitalProvID()).getCivId() != nCivID
            || CFG.core.getProv(CFG.core.getCiv(nCivID).getCoreCapitalProvID()).isOccupied()
            || CFG.core.getCiv(nCivID).getCapitalProvID() >= 0 && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() != nCivID) {
            if (CFG.core.getCiv(nCivID).getCapitalProvID() < 0
               || CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() != nCivID
                  && (
                     !CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).isOccupied()
                        || !CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId())
                  )) {
               int bestProvinceID = CFG.core.getCiv(nCivID).getProvID(0);
               int bestScore = this.relocateLostCapital_ProvinceScore(nCivID, CFG.core.getCiv(nCivID).getProvID(0));

               for (int j = 1; j < CFG.core.getCiv(nCivID).getNumOfProvs(); j++) {
                  int tempScore = this.relocateLostCapital_ProvinceScore(nCivID, CFG.core.getCiv(nCivID).getProvID(j));
                  if (bestScore < tempScore) {
                     bestScore = tempScore;
                     bestProvinceID = CFG.core.getCiv(nCivID).getProvID(j);
                  }
               }

               if (!CFG.core.getProv(bestProvinceID).isOccupied()) {
                  CFG.gameAction.moveCapital(nCivID, bestProvinceID);
               }
            }
         } else if ((float)CFG.core.getCiv(nCivID).getGold() > CFG.gameAction.moveCapital_Cost(nCivID) * 4.76124F) {
            CFG.gameAction.moveCapital(nCivID, CFG.core.getCiv(nCivID).getCoreCapitalProvID());
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final int relocateLostCapital_ProvinceScore(int nCivID, int nProvinceID) {
      return CFG.core.getProv(nProvinceID).isOccupied()
         ? -1
         : (int)(
            CFG.core.getProv(nCivID).getPop().getPopulationOfCivID(nCivID)
               + CFG.core.getProv(nCivID).getPop().getPops() / GameValues.gvAiProvince.RELOCATE_CAPITAL_TOTAL_POPULATION_DIVISOR
               + CFG.core.getProv(nCivID).getEco() / GameValues.gvAiProvince.RELOCATE_CAPITAL_ECONOMY_DIVISOR
         );
   }

   public final void respondToEvents(int nCivID) {
      CFG.core.getCiv(nCivID).runNextEvent2();
   }

   public final void respondToMessages(int nCivID) {
      try {
         Civilization civ = CFG.core.getCiv(nCivID);
         MessageBox_GameData messageBox = civ.getCivDiploGD().messageBox;
         if (messageBox.lMessages.isEmpty()) {
            return;
         }

         int i = messageBox.getMessagesSize() - 1;

         for (int tLimit = 0; i >= 0 && tLimit < 100; tLimit++) {
            Message message = messageBox.getMessage(i);
            switch (message.messageType) {
               case PEACE_TREATY_LIST_OF_DEMANDS:
                  try {
                     if (!CFG.ideologiesMgr.getIdeologyID(civ.getIdeology()).REVOLUTIONARY) {
                        int peaceID = CFG.core.getPeaceTreaty_GameDataID(message.TAG);
                        if (peaceID >= 0) {
                           PeaceTreaty_Data tempData = new PeaceTreaty_Data(CFG.core.lPeaceTreaties.get(peaceID).peaceTreaty_GameData);
                           if (!tempData.peaceTreatyGD.civsDataDefenders.isEmpty() && !tempData.peaceTreatyGD.civsDataAggressors.isEmpty()) {
                              int warID = CFG.core
                                 .getWarID(tempData.peaceTreatyGD.civsDataDefenders.get(0).iCivID, tempData.peaceTreatyGD.civsDataAggressors.get(0).iCivID);
                              if (warID >= 0) {
                                 boolean canEnd = civ.getNumOfProvs() == 0;
                                 if (!canEnd) {
                                    try {
                                       canEnd = GameCalendar.TURNID
                                          > CFG.core.getWar(warID).getWarTurnID() + GameValues.gvPeaceTreaty.AI_PEACE_TREATY_ACCEPTED_WAR_TURNS;
                                    } catch (Exception ex) {
                                       CFG.exceptionStack(ex);
                                    }
                                 }

                                 if (!canEnd) {
                                    try {
                                       int trueOwnerProvinces = 0;

                                       for (int a = 0; a < CFG.core.getProvinSize(); a++) {
                                          if (CFG.core.getProv(a).getTrueOwnerOfProv() == nCivID) {
                                             trueOwnerProvinces++;
                                          }
                                       }

                                       if (trueOwnerProvinces > 0
                                          && (float)civ.getNumOfProvs() / trueOwnerProvinces
                                             <= 1.0F - GameValues.gvCapitulation.ACCEPT_PEACE_OFFER_IF_WAR_SCORE_OVER) {
                                          canEnd = true;
                                       }
                                    } catch (Exception ex) {
                                       CFG.exceptionStack(ex);
                                    }
                                 }

                                 if (!canEnd) {
                                    try {
                                       int trueOwnerProvinces = 0;
                                       if (CFG.core.getWar(warID).getWarScore() < -25) {
                                          for (int a = 0; a < CFG.core.getProvinSize(); a++) {
                                             if (CFG.core.getProv(a).getTrueOwnerOfProv() == CFG.core.getWar(warID).getDefenderID(0).getCivID()) {
                                                trueOwnerProvinces++;
                                             }
                                          }

                                          if (trueOwnerProvinces > 0
                                             && (float)CFG.core.getCiv(CFG.core.getWar(warID).getDefenderID(0).getCivID()).getNumOfProvs() / trueOwnerProvinces
                                                <= 1.0F - GameValues.gvCapitulation.ACCEPT_PEACE_OFFER_IF_WAR_SCORE_OVER) {
                                             canEnd = true;
                                          }
                                       } else if (CFG.core.getWar(warID).getWarScore() > 25) {
                                          for (int a = 0; a < CFG.core.getProvinSize(); a++) {
                                             if (CFG.core.getProv(a).getTrueOwnerOfProv() == CFG.core.getWar(warID).getAggressorID(0).getCivID()) {
                                                trueOwnerProvinces++;
                                             }
                                          }

                                          if (trueOwnerProvinces > 0
                                             && (float)CFG.core.getCiv(CFG.core.getWar(warID).getAggressorID(0).getCivID()).getNumOfProvs()
                                                   / trueOwnerProvinces
                                                <= 1.0F - GameValues.gvCapitulation.ACCEPT_PEACE_OFFER_IF_WAR_SCORE_OVER) {
                                             canEnd = true;
                                          }
                                       }
                                    } catch (Exception ex) {
                                       CFG.exceptionStack(ex);
                                    }
                                 }

                                 if (!canEnd) {
                                    try {
                                       for (int a = 0; a < CFG.core.getPlayersSize(); a++) {
                                          if (civ.getPuppetOfCiv() == CFG.core.getPlayer(a).getCivId()) {
                                             canEnd = true;
                                             break;
                                          }
                                       }
                                    } catch (Exception ex) {
                                       CFG.exceptionStack(ex);
                                    }
                                 }

                                 if (canEnd) {
                                    GameManager.acceptPeaceTreaty(nCivID, message.TAG);
                                 } else if (!CFG.core.lPeaceTreaties.isEmpty()) {
                                    int powerLeft = 0;
                                    int powerRight = 0;
                                    boolean canEnd_V2 = false;

                                    try {
                                       for (int o = 0; o < tempData.peaceTreatyGD.civsDataDefenders.size(); o++) {
                                          if (CFG.core.getCiv(tempData.peaceTreatyGD.civsDataDefenders.get(o).iCivID).getNumOfProvs() > 0) {
                                             powerLeft = (int)(
                                                powerLeft
                                                   + Math.max(CFG.core.getCiv(tempData.peaceTreatyGD.civsDataDefenders.get(o).iCivID).getGold(), 0L)
                                                      / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                                   + CFG.core.getCiv(tempData.peaceTreatyGD.civsDataDefenders.get(o).iCivID).getNumberOfUnits()
                                                   + CFG.core.getCiv(tempData.peaceTreatyGD.civsDataDefenders.get(o).iCivID).getNumOfProvs()
                                             );
                                          } else {
                                             canEnd_V2 = true;
                                          }
                                       }

                                       for (int o = 0; o < tempData.peaceTreatyGD.civsDataAggressors.size(); o++) {
                                          if (CFG.core.getCiv(tempData.peaceTreatyGD.civsDataAggressors.get(o).iCivID).getNumOfProvs() > 0) {
                                             powerRight = (int)(
                                                powerRight
                                                   + Math.max(CFG.core.getCiv(tempData.peaceTreatyGD.civsDataAggressors.get(o).iCivID).getGold(), 0L)
                                                      / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                                                   + CFG.core.getCiv(tempData.peaceTreatyGD.civsDataAggressors.get(o).iCivID).getNumberOfUnits()
                                                   + CFG.core.getCiv(tempData.peaceTreatyGD.civsDataAggressors.get(o).iCivID).getNumOfProvs()
                                             );
                                          } else {
                                             canEnd_V2 = true;
                                          }
                                       }
                                    } catch (Exception ex) {
                                       canEnd_V2 = true;
                                    }

                                    if (canEnd_V2) {
                                       message.onAccept(nCivID);
                                    } else if (CFG.core.getWar(warID).getIsDefender(nCivID)) {
                                       if (powerLeft > powerRight * GameValues.gvPeaceTreaty.AI_PEACE_TREATY_POWER_RIGHT_MODIFIER) {
                                          message.onDecline(nCivID);
                                       } else {
                                          message.onAccept(nCivID);
                                       }
                                    } else if (powerRight > powerLeft * GameValues.gvPeaceTreaty.AI_PEACE_TREATY_POWER_RIGHT_MODIFIER) {
                                       message.onDecline(nCivID);
                                    } else {
                                       message.onAccept(nCivID);
                                    }
                                 } else {
                                    message.onDecline(nCivID);
                                 }
                              } else {
                                 try {
                                    message.onAccept(nCivID);
                                 } catch (Exception ex) {
                                    CFG.exceptionStack(ex);
                                 }
                              }
                           } else {
                              try {
                                 message.onAccept(nCivID);
                              } catch (Exception ex) {
                                 CFG.exceptionStack(ex);
                              }
                           }
                        }

                        messageBox.removeMessage(i);
                     } else {
                        messageBox.removeMessage(i);
                     }
                  } catch (Exception ex) {
                     GameManager.acceptPeaceTreaty(nCivID, message.TAG);
                     messageBox.removeMessage(i);
                     CFG.exceptionStack(ex);
                  }
                  break;
               case WE_CAN_SIGN_PEACE:
               case WE_CAN_SIGN_PEACE_STATUS_QUO:
                  int nWarID = CFG.core.getWarID(nCivID, message.fromCivID);
                  boolean playerTakesPartInPeaceTreaty = false;
                  int playerID_InPeaceTreaty = -1;
                  if (nWarID >= 0) {
                     if (CFG.core.getPeaceTreaty_GameData_AlreadySent(nCivID, message.fromCivID)) {
                        messageBox.removeMessage(i);
                        break;
                     }

                     List<Boolean> lDefenders = new ArrayList<>();
                     List<Boolean> lAggressors = new ArrayList<>();
                     if (CFG.core.getWar(nWarID).getIsAggressor(nCivID)) {
                        for (int o = 0; o < CFG.core.getWar(nWarID).getAggressorsSize(); o++) {
                           lAggressors.add(true);
                           if (CFG.core.getCiv(CFG.core.getWar(nWarID).getAggressorID(o).getCivID()).getIsPlayer()) {
                              boolean playerOccupiedProvincesInThisPeace = false;

                              for (int z = 0; z < CFG.core.getCiv(CFG.core.getWar(nWarID).getAggressorID(o).getCivID()).getNumOfProvs(); z++) {
                                 if (CFG.core.getProv(CFG.core.getCiv(CFG.core.getWar(nWarID).getAggressorID(o).getCivID()).getProvID(z)).isOccupied()) {
                                    for (int p = 0; p < CFG.core.getWar(nWarID).getDefendersSize(); p++) {
                                       if (CFG.core.getWar(nWarID).getDefenderID(p).getCivID()
                                          == CFG.core
                                             .getProv(CFG.core.getCiv(CFG.core.getWar(nWarID).getAggressorID(o).getCivID()).getProvID(z))
                                             .getTrueOwnerOfProv()) {
                                          playerOccupiedProvincesInThisPeace = true;
                                          z = CFG.core.getCiv(CFG.core.getWar(nWarID).getAggressorID(o).getCivID()).getNumOfProvs();
                                          break;
                                       }
                                    }
                                 }
                              }

                              if (playerOccupiedProvincesInThisPeace) {
                                 playerTakesPartInPeaceTreaty = true;
                              }
                           }
                        }

                        for (int o = 0; o < CFG.core.getWar(nWarID).getDefendersSize(); o++) {
                           lDefenders.add(
                              CFG.core.getWar(nWarID).getDefenderID(o).getCivID() == message.fromCivID
                                 || CFG.core.getCiv(CFG.core.getWar(nWarID).getDefenderID(o).getCivID()).getNumOfProvs() == 0
                           );
                        }
                     } else {
                        for (int o = 0; o < CFG.core.getWar(nWarID).getAggressorsSize(); o++) {
                           lAggressors.add(
                              CFG.core.getWar(nWarID).getAggressorID(o).getCivID() == message.fromCivID
                                 || CFG.core.getCiv(CFG.core.getWar(nWarID).getAggressorID(o).getCivID()).getNumOfProvs() == 0
                           );
                        }

                        for (int o = 0; o < CFG.core.getWar(nWarID).getDefendersSize(); o++) {
                           lDefenders.add(true);
                           if (CFG.core.getCiv(CFG.core.getWar(nWarID).getDefenderID(o).getCivID()).getIsPlayer()) {
                              playerTakesPartInPeaceTreaty = true;
                              boolean playerOccupiedProvincesInThisPeace = false;

                              for (int z = 0; z < CFG.core.getCiv(CFG.core.getWar(nWarID).getDefenderID(o).getCivID()).getNumOfProvs(); z++) {
                                 if (CFG.core.getProv(CFG.core.getCiv(CFG.core.getWar(nWarID).getDefenderID(o).getCivID()).getProvID(z)).isOccupied()) {
                                    for (int p = 0; p < CFG.core.getWar(nWarID).getAggressorsSize(); p++) {
                                       if (CFG.core.getWar(nWarID).getAggressorID(p).getCivID()
                                          == CFG.core
                                             .getProv(CFG.core.getCiv(CFG.core.getWar(nWarID).getDefenderID(o).getCivID()).getProvID(z))
                                             .getTrueOwnerOfProv()) {
                                          playerOccupiedProvincesInThisPeace = true;
                                          z = CFG.core.getCiv(CFG.core.getWar(nWarID).getDefenderID(o).getCivID()).getNumOfProvs();
                                          break;
                                       }
                                    }
                                 }
                              }

                              if (playerOccupiedProvincesInThisPeace) {
                                 playerTakesPartInPeaceTreaty = true;
                              }
                           }
                        }
                     }

                     if (playerTakesPartInPeaceTreaty) {
                        messageBox.removeMessage(i);
                        break;
                     }

                     if (!CFG.SPECTATOR_MODE && GameValues.gvInGame.ENABLE_PLAYER_AI_PEACE_PROPOSITION_RETRY) {
                        try {
                           for (int o = 0; o < CFG.core.getWar(nWarID).getAggressorsSize(); o++) {
                              if (CFG.core.getCiv(CFG.core.getWar(nWarID).getAggressorID(o).getCivID()).getIsPlayer()) {
                                 playerID_InPeaceTreaty = CFG.core.getPlayerIDbyCivID(CFG.core.getWar(nWarID).getAggressorID(o).getCivID());
                              }
                           }

                           for (int o = 0; o < CFG.core.getWar(nWarID).getDefendersSize(); o++) {
                              if (CFG.core.getCiv(CFG.core.getWar(nWarID).getDefenderID(o).getCivID()).getIsPlayer()) {
                                 playerID_InPeaceTreaty = CFG.core.getPlayerIDbyCivID(CFG.core.getWar(nWarID).getDefenderID(o).getCivID());
                              }
                           }

                           if (playerID_InPeaceTreaty >= 0) {
                              if (GameManager.playerAIPeace_WasSent(nCivID, CFG.core.getPlayer(playerID_InPeaceTreaty).getCivId())) {
                                 messageBox.removeMessage(i);
                                 break;
                              }

                              GameManager.playerAIPeace_AddCiv(nCivID, CFG.core.getPlayer(playerID_InPeaceTreaty).getCivId());
                           }
                        } catch (Exception ex) {
                           CFG.exceptionStack(ex);
                        }
                     }

                     Menu_PeaceTreaty.WAR_ID = nWarID;
                     CFG.peaceTreatyData = new PeaceTreaty_Data(
                        Menu_PeaceTreaty.WAR_ID, lDefenders, lAggressors, CFG.core.getWar(nWarID).getIsAggressor(nCivID)
                     );
                     CFG.peaceTreatyData.AIUseVictoryPoints();
                     GameManager.sendPeaceTreaty(
                        CFG.core.getWar(CFG.peaceTreatyData.peaceTreatyGD.iWarID).getIsAggressor(nCivID), nCivID, CFG.peaceTreatyData.peaceTreatyGD
                     );
                  }

                  messageBox.removeMessage(i);
                  break;
               case JOIN_ALLIANCE:
                  if (CFG.core.getCiv(message.fromCivID).getCivDiploGD().getIsEmbassyClosed(nCivID)) {
                     message.onDecline(nCivID);
                  } else if (civ.civGD.civPlans.isPreparingForTheWar(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (GameManager.getAllianceProposal_Positive(message.fromCivID, nCivID)
                           + GameManager.getAllianceProposal_Negative(message.fromCivID, nCivID)
                        <= 0
                     && (
                        !(CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) > 0.0F)
                           || CFG.oR.nextInt(1000) >= GameValues.gvAiDiplomacy.ALLIANCE_RANDOM_ACCEPT_CHANCE_PER_1000
                     )) {
                     message.onDecline(nCivID);
                  } else {
                     message.onAccept(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case NONAGGRESSIONPACT:
                  if (civ.civGD.civPlans.isPreparingForTheWar(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) > GameValues.gvAiDiplomacy.NON_AGGRESSION_PACT_ACCEPT_MIN_RELATION) {
                     message.onAccept(nCivID);
                  } else {
                     message.onDecline(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case PREPARE_FOR_WAR:
                  if (CFG.core.getCiv(message.fromCivID).getCivDiploGD().getIsEmbassyClosed(nCivID)) {
                     message.onDecline(nCivID);
                  } else if (CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) > GameValues.gvAiDiplomacy.PREPARE_FOR_WAR_ACCEPT_MIN_RELATION) {
                     message.onAccept(nCivID);
                  } else {
                     message.onDecline(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case DEFENSIVEPACT:
                  if (civ.civGD.civPlans.isPreparingForTheWar(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (!(CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) > GameValues.gvAiDiplomacy.DEFENSIVE_PACT_ACCEPT_MIN_RELATION)) {
                     message.onDecline(nCivID);
                  } else {
                     boolean sameRivals = false;

                     for (int a = 0; a < civ.getHatedCivsSize(); a++) {
                        for (int b = 0; b < CFG.core.getCiv(message.fromCivID).getHatedCivsSize(); b++) {
                           if (CFG.core.getCiv(message.fromCivID).isHatedCiv(civ.getHatedCiv(a).iCivID)) {
                              sameRivals = true;
                              break;
                           }
                        }

                        if (sameRivals) {
                           break;
                        }
                     }

                     if (!sameRivals && GameValues.gvAiDiplomacy.DEFENSIVE_PACT_ACCEPT_SAME_RIVALS_REQUIRED) {
                        message.onDecline(nCivID);
                     } else {
                        message.onAccept(nCivID);
                     }
                  }

                  messageBox.removeMessage(i);
                  break;
               case DEFENSIVEPACT_EXPIRED:
                  if (!civ.isAtWarC()
                     && !CFG.core.getCiv(message.fromCivID).isAtWarC()
                     && civ.isFriendlyCiv(message.fromCivID) > 0
                     && CFG.oR.nextInt(100) < GameValues.gvAiDiplomacy.DEFENSIVE_PACT_RENEW_CHANCE_100) {
                     GameManager.sendDefensivePactProposal(
                        message.fromCivID, nCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT
                     );
                  }

                  messageBox.removeMessage(i);
                  break;
               case NONAGGRESSIONPACT_EXPIRED:
                  if (!CFG.core.getCivsAtWar(nCivID, message.fromCivID)
                     && civ.isFriendlyCiv(message.fromCivID) > 0
                     && CFG.oR.nextInt(100) < GameValues.gvAiDiplomacy.NONAGGRESSION_PACT_RENEW_CHANCE_100) {
                     GameManager.sendNonAggressionProposal(
                        message.fromCivID, nCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT
                     );
                  }
                  break;
               case GIFT:
                  float nPercOfBudget = (float)message.iValue / civ.iBudget;
                  if (civ.civGD.civPlans.isPreparingForTheWar(message.fromCivID)) {
                     message.onAccept(nCivID);
                     if (civ.getPuppetOfCiv() == message.fromCivID) {
                        civ.setVassalLibertyDesire(
                           civ.getVassalLibertyDesire()
                              - Math.max(
                                 GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MIN,
                                 Math.min(
                                    GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MAX,
                                    GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MAX * ((float)message.iValue / (civ.incomeTaxation + civ.incomeProduction))
                                 )
                              )
                        );
                     }
                  } else if (!civ.isHatedCiv(message.fromCivID) && !CFG.core.getCiv(message.fromCivID).isHatedCiv(nCivID)) {
                     message.onAccept(nCivID);
                     if (civ.getPuppetOfCiv() == message.fromCivID) {
                        civ.setVassalLibertyDesire(
                           civ.getVassalLibertyDesire()
                              - Math.max(
                                 GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MIN,
                                 Math.min(
                                    GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MAX,
                                    GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MAX * ((float)message.iValue / (civ.incomeTaxation + civ.incomeProduction))
                                 )
                              )
                        );
                     }

                     if (nPercOfBudget
                        > GameValues.gvAiDiplomacy.GIFT_RELATION_IMPROVE_THRESHOLD
                           + CFG.oR.nextInt(GameValues.gvAiDiplomacy.GIFT_RELATION_IMPROVE_THRESHOLD_RANDOM_1000) / 1000.0F) {
                        civ.getCivDiploGD()
                           .addImproveRelations(
                              nCivID,
                              message.fromCivID,
                              GameValues.gvAiDiplomacy.GIFT_IMPROVE_RELATIONS_TURNS_MIN
                                 + CFG.oR.nextInt(GameValues.gvAiDiplomacy.GIFT_IMPROVE_RELATIONS_TURNS_RANDOM)
                           );
                     }

                     if ((civ.isFriendlyCiv(message.fromCivID) >= 0 || CFG.core.getCiv(message.fromCivID).isFriendlyCiv(nCivID) >= 0)
                        && civ.getNumOfProvs() > GameValues.gvAiDiplomacy.GIFT_GUARANTEE_MIN_OWN_PROVINCES
                        && civ.getNumOfProvs() > CFG.core.getCiv(message.fromCivID).getNumOfProvs()
                        && CFG.core.getCiv(message.fromCivID).getNumOfProvs() < GameValues.gvAiDiplomacy.GIFT_GUARANTEE_MAX_FROM_CIV_PROVINCES) {
                        boolean alreadyGuaratneed = false;

                        for (int z = 1; z < CFG.core.getCivsSize(); z++) {
                           if (CFG.core.getGuarantee(z, message.fromCivID) > 0) {
                              alreadyGuaratneed = true;
                              break;
                           }
                        }

                        if (!alreadyGuaratneed) {
                           GameManager.sendGuaranteeIndependence_AskProposal(
                              message.fromCivID, nCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT
                           );
                        }
                     }
                  } else if (nPercOfBudget
                     > GameValues.gvAiDiplomacy.GIFT_HATED_CIV_THRESHOLD
                        + CFG.oR.nextInt(GameValues.gvAiDiplomacy.GIFT_HATED_CIV_THRESHOLD_RANDOM_1000) / 1000.0F) {
                     civ.getCivDiploGD()
                        .addImproveRelations(
                           nCivID,
                           message.fromCivID,
                           GameValues.gvAiDiplomacy.GIFT_IMPROVE_RELATIONS_HATED_TURNS_MIN
                              + CFG.oR.nextInt(GameValues.gvAiDiplomacy.GIFT_IMPROVE_RELATIONS_HATED_TURNS_RANDOM)
                        );
                     message.onAccept(nCivID);
                     if (civ.getPuppetOfCiv() == message.fromCivID) {
                        civ.setVassalLibertyDesire(
                           civ.getVassalLibertyDesire()
                              - Math.max(
                                 GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MIN,
                                 Math.min(
                                    GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MAX,
                                    GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MAX * ((float)message.iValue / (civ.incomeTaxation + civ.incomeProduction))
                                 )
                              )
                        );
                     }
                  } else if (nPercOfBudget
                     < GameValues.gvAiDiplomacy.GIFT_LOW_BUDGET_DECLINE_THRESHOLD
                        + CFG.oR.nextInt(GameValues.gvAiDiplomacy.GIFT_LOW_BUDGET_DECLINE_THRESHOLD_RANDOM_1000) / 1000.0F) {
                     message.onDecline(nCivID);
                  } else {
                     message.onAccept(nCivID);
                     if (civ.getPuppetOfCiv() == message.fromCivID) {
                        civ.setVassalLibertyDesire(
                           civ.getVassalLibertyDesire()
                              - Math.max(
                                 GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MIN,
                                 Math.min(
                                    GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MAX,
                                    GameValues.gvGift.GIFT_LIBERTY_DESIRE_DECREASE_MAX * ((float)message.iValue / (civ.incomeTaxation + civ.incomeProduction))
                                 )
                              )
                        );
                     }
                  }

                  messageBox.removeMessage(i);
                  break;
               case GUARANTEE_ASK:
                  if (civ.civGD.civPlans.isPreparingForTheWar(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (civ.isHatedCiv(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (civ.iBudget > CFG.core.getCiv(message.fromCivID).iBudget * GameValues.gvAiDiplomacy.GUARANTEE_DECLINE_BUDGET_MODIFIER_FROM_CIV) {
                     message.onDecline(nCivID);
                  } else {
                     message.onAccept(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case MILITARY_ACCESS_ASK:
                  if (CFG.core.getCiv(message.fromCivID).getCivDiploGD().getIsEmbassyClosed(nCivID)) {
                     message.onDecline(nCivID);
                  } else {
                     float nScore = GameValues.gvAiDiplomacy.MILITARY_ACCESS_BASE_SCORE;
                     if (!civ.civGD.civPlans.isPreparingForTheWar(message.fromCivID)) {
                        float minDistance = 1.0F;

                        for (int k = 0; k < civ.getNumOfProvs(); k++) {
                           for (int j = 0; j < CFG.core.getCiv(message.fromCivID).getNumOfProvs(); j++) {
                              minDistance = Math.min(
                                 minDistance, Distance.getDistanceFromAToB_PercOfMax(civ.getProvID(k), CFG.core.getCiv(message.fromCivID).getProvID(j))
                              );
                           }
                        }

                        nScore -= civ.RESPONSE_MILITARY_ACCESS_DISTANCE_SCORE * minDistance;
                        nScore += civ.RESPONSE_MILITARY_ACCESS_RELATION_SCORE * CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) / 100.0F;
                        nScore += civ.RESPONSE_MILITARY_ACCESS_RANK_SCORE * ((float)CFG.core.getCiv(message.fromCivID).getRankScore() / CFG.core.getCivsSize());
                        nScore -= civ.RESPONSE_MILITARY_ACCESS_RANK_OWN_SCORE * ((float)civ.getRankScore() / CFG.core.getCivsSize());
                        if (CFG.core.getMilitaryAccess(nCivID, message.fromCivID) > 0) {
                           nScore += GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_EXISTING_OUTGOING;
                        }

                        if (CFG.core.getMilitaryAccess(message.fromCivID, nCivID) > 0) {
                           nScore += GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_EXISTING_INCOMING;
                        }

                        if (CFG.core.getGuarantee(message.fromCivID, nCivID) > 0) {
                           nScore += GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_GUARANTEE;
                        }

                        if (civ.getIsPartOfHolyRomanEmpire() || CFG.core.getCiv(message.fromCivID).getIsPartOfHolyRomanEmpire()) {
                           if (civ.getIsPartOfHolyRomanEmpire() && CFG.core.getCiv(message.fromCivID).getIsPartOfHolyRomanEmpire()) {
                              if (CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID)
                                 > GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_HRE_FRIENDLY_MIN_RELATION) {
                                 nScore += GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_HRE_FRIENDLY;
                                 if (CFG.hreMgr.getHRE().getIsEmperor(message.fromCivID)) {
                                    nScore += GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_HRE_EMPEROR;
                                 }
                              }
                           } else if (!CFG.core.getCiv(message.fromCivID).getIsPartOfHolyRomanEmpire()) {
                              nScore += GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_HRE_CIV_FROM_IS_NOT_IN_HRE;
                           }
                        }

                        if (civ.getAlliance() > 0) {
                           for (int j = 0; j < CFG.core.getAlliance(civ.getAlliance()).getCivilizationsSize(); j++) {
                              if (CFG.core.getAlliance(civ.getAlliance()).getCivilization(j) != nCivID
                                 && CFG.core.getCivRelationOfCivB(CFG.core.getAlliance(civ.getAlliance()).getCivilization(j), message.fromCivID) < 0.0F) {
                                 nScore -= GameValues.gvAiDiplomacy.MILITARY_ACCESS_ALLIANCE_PENALTY_MULT
                                    * CFG.core.getCivRelationOfCivB(CFG.core.getAlliance(civ.getAlliance()).getCivilization(j), message.fromCivID)
                                    / 100.0F;
                              }

                              if (CFG.core.getCivsAtWar(CFG.core.getAlliance(civ.getAlliance()).getCivilization(j), message.fromCivID)) {
                                 nScore = GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_ALLY_AT_WAR;
                              }
                           }
                        }

                        if (civ.isAtWarC()) {
                           for (int j = 0; j < CFG.core.getWarsSize(); j++) {
                              if (CFG.core.getWar(j).getIsDefender(nCivID) && CFG.core.getWar(j).getIsDefender(message.fromCivID)) {
                                 nScore += GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_SHARED_WAR;
                                 break;
                              }

                              if (CFG.core.getWar(j).getIsAggressor(nCivID) && CFG.core.getWar(j).getIsAggressor(message.fromCivID)) {
                                 nScore += GameValues.gvAiDiplomacy.MILITARY_ACCESS_SCORE_SHARED_WAR;
                                 break;
                              }
                           }
                        }

                        try {
                           if (civ.getDefensivePact8(message.fromCivID) > GameValues.gvAiDiplomacy.MILITARY_ACCESS_ACCEPT_MIN_SCORE) {
                              nScore += civ.RESPONSE_MILITARY_ACCESS_DEFENSIVE_PACT_SCORE;
                           }
                        } catch (Exception var16) {
                        }

                        if (nScore > 0.0F) {
                           message.onAccept(nCivID);
                        } else {
                           message.onDecline(nCivID);
                        }
                     }
                  }

                  messageBox.removeMessage(i);
                  break;
               case MILITARY_ACCESS_ASK_DENIED:
                  if (CFG.core.getMilitaryAccess(nCivID, message.fromCivID) <= 0 && !civ.messageWasSent(message.fromCivID, MessageType.TRADE_REQUEST)) {
                     TradeRequest_GameData tradeRequest = new TradeRequest_GameData();
                     tradeRequest.iCivLEFT = nCivID;
                     tradeRequest.iCivRIGHT = message.fromCivID;
                     tradeRequest.listRight.militaryAccess = true;
                     tradeRequest.listLEFT.iGold = (int)(
                        Math.min(
                              civ.iBudget, CFG.core.getCiv(message.fromCivID).iBudget * GameValues.gvAiDiplomacy.MILITARY_ACCESS_DENIED_GOLD_OFFER_BUDGET_MULT
                           )
                           * (
                              GameValues.gvAiDiplomacy.MILITARY_ACCESS_DENIED_GOLD_OFFER_BASE
                                 + CFG.oR.nextInt(GameValues.gvAiDiplomacy.MILITARY_ACCESS_DENIED_GOLD_OFFER_RANDOM_1000) / 1000.0F
                           )
                     );
                     GameManager.sendTradeRequest(message.fromCivID, nCivID, tradeRequest);
                  }
                  break;
               case MILITARY_ACCESS_GIVE:
                  message.onAccept(nCivID);
                  messageBox.removeMessage(i);
                  break;
               case WAR_DECLARED_ON_ALLY:
                  if (GameValues.gvAiWar.ALWAYS_JOIN_WAR) {
                     GameManager.DECLINE_CALL_TO_ARMS_REASON = -1;
                     message.onAccept(nCivID);
                     messageBox.removeMessage(i);
                  } else if (CFG.core.getCiv(nCivID).getGold() < GameValues.gvAiWar.DENY_JOIN_WAR_IF_GOLD_BELOW) {
                     GameManager.DECLINE_CALL_TO_ARMS_REASON = 1;
                     message.onDecline(nCivID);
                     messageBox.removeMessage(i);
                  } else if (CFG.core.getCiv(nCivID).getCivPlans().isPreparingForTheWar(nCivID)) {
                     GameManager.DECLINE_CALL_TO_ARMS_REASON = 2;
                     message.onDecline(nCivID);
                     messageBox.removeMessage(i);
                  } else if (GameValues.gvAiWar.DENY_JOIN_WAR_IF_IS_ALREADY_AT_WAR && CFG.core.getCiv(nCivID).isAtWarC()) {
                     GameManager.DECLINE_CALL_TO_ARMS_REASON = 3;
                     message.onDecline(nCivID);
                     messageBox.removeMessage(i);
                  } else if (CFG.core.getCiv(nCivID).getRelationD(message.fromCivID) < GameValues.gvAiWar.DENY_JOIN_WAR_IF_RELATIONS_BELOW) {
                     GameManager.DECLINE_CALL_TO_ARMS_REASON = 4;
                     message.onDecline(nCivID);
                     messageBox.removeMessage(i);
                  } else if (GameValues.gvAiWar.DENY_JOIN_WAR_IF_AGAINST_FRIENDLY_CIV && CFG.core.getCiv(nCivID).isFriendlyCiv(message.iValue) >= 0) {
                     GameManager.DECLINE_CALL_TO_ARMS_REASON = 5;
                     message.onDecline(nCivID);
                     messageBox.removeMessage(i);
                  } else {
                     if (CFG.core.getCiv(message.fromCivID).getIsPlayer()
                        && CFG.core.getCiv(message.fromCivID).getPuppetOfCiv() == nCivID
                        && !CFG.SPECTATOR_MODE
                        && !CFG.SANDBOX_MODE) {
                        int tPlayerID = CFG.core.getPlayerIDbyCivID(message.fromCivID);
                        if (tPlayerID >= 0 && tPlayerID < CFG.core.getPlayersSize()) {
                           CFG.core.getPlayer(tPlayerID).playerGD.WARS_DECLARED_AS_VASSAL_AND_LORD_JOINED_WAR++;
                           if (CFG.core.getPlayer(tPlayerID).playerGD.WARS_DECLARED_AS_VASSAL_AND_LORD_JOINED_WAR
                              > GameValues.gvAiWar.AI_LORD_MAX_WARS_JOINED_WHEN_PLAYER_IS_VASSAL) {
                              GameManager.DECLINE_CALL_TO_ARMS_REASON = 6;
                              message.onDecline(nCivID);
                              messageBox.removeMessage(i);
                              break;
                           }
                        }
                     }

                     GameManager.DECLINE_CALL_TO_ARMS_REASON = -1;
                     message.onAccept(nCivID);
                     messageBox.removeMessage(i);
                  }
                  break;
               case TRADE_REQUEST:
                  if (CFG.SANDBOX_MODE) {
                     message.onAccept(nCivID);
                  } else if (message.tradeRequest.listRight.iDeclareWarOnCivID > 0) {
                     if (message.tradeRequest.listLEFT.iGold == GameValues.gvTrade.DECLARE_WAR_MAGIC_NUM_ALWAYS_ACCEPT) {
                        message.onAccept(nCivID);
                     } else if (civ.isHatedCiv(message.fromCivID)) {
                        message.onDecline(nCivID);
                     } else if (civ.isFriendlyCiv(message.tradeRequest.listRight.iDeclareWarOnCivID) >= 0) {
                        message.onDecline(nCivID);
                     } else if ((float)civ.countPop() * GameValues.gvTrade.DECLARE_WAR_CIV_POP_MODIFIER
                        < (float)CFG.core.getCiv(message.tradeRequest.listRight.iDeclareWarOnCivID).countPop()) {
                        message.onDecline(nCivID);
                     } else if (message.tradeRequest.listLEFT.iGold == GameValues.gvTrade.DECLARE_WAR_MAGIC_NUM_ALWAYS_ACCEPT) {
                        message.onAccept(nCivID);
                     } else if (message.tradeRequest.listRight.iGold > 0) {
                        message.onDecline(nCivID);
                     } else {
                        int civIncome = Math.max(
                           CFG.core.getCiv(nCivID).incomeTaxation + CFG.core.getCiv(nCivID).incomeProduction,
                           CFG.core.getCiv(message.tradeRequest.listRight.iDeclareWarOnCivID).incomeTaxation
                              + CFG.core.getCiv(message.tradeRequest.listRight.iDeclareWarOnCivID).incomeProduction
                        );
                        civIncome += (int)Math.max(
                           1.0F,
                           CFG.core.getCiv(message.tradeRequest.listRight.iDeclareWarOnCivID).getNumberOfUnits()
                              * GameValues.gvTrade.DECLARE_WAR_CIV_GOLD_PER_ENEMY_UNIT
                        );
                        civIncome = (int)(civIncome * GameValues.gvTrade.DECLARE_WAR_CIV_INCOME_MULTIPLIER);
                        if (message.tradeRequest.listLEFT.iGold >= civIncome) {
                           message.onAccept(nCivID);
                        } else if (message.tradeRequest.listLEFT.lProvinces.isEmpty()) {
                           message.onDecline(nCivID);
                        } else {
                           long totalGold = message.tradeRequest.listLEFT.iGold;

                           for (int a = 0; a < message.tradeRequest.listLEFT.lProvinces.size(); a++) {
                              totalGold = (long)(
                                 (float)totalGold
                                    + Math.max(
                                       GameValues.gvTrade.AI_TRADE_PROVINCE_MIN_COST,
                                       CFG.core.getProv(message.tradeRequest.listLEFT.lProvinces.get(a)).incomeTaxation
                                             * GameValues.gvTrade.AI_TRADE_PROVINCE_INCOME_TAXATION_WEIGHT
                                          + CFG.core.getProv(message.tradeRequest.listLEFT.lProvinces.get(a)).incomeProduction
                                             * GameValues.gvTrade.AI_TRADE_PROVINCE_INCOME_PRODUCTION_WEIGHT
                                    )
                              );
                           }

                           if (totalGold >= civIncome) {
                              message.onAccept(nCivID);
                           } else {
                              message.onDecline(nCivID);
                           }
                        }
                     }
                  } else if (message.tradeRequest.listRight.iFormCoalitionAgainst <= 0 && message.tradeRequest.listLEFT.iFormCoalitionAgainst <= 0) {
                     if (message.tradeRequest.listRight.lProvinces.size() > 0) {
                        if ((float)message.tradeRequest.listRight.lProvinces.size() / civ.getNumOfProvs()
                           > GameValues.gvTrade.AI_TRADE_MAX_PROVINCE_SHARE_TO_ACCEPT) {
                           message.onDecline(nCivID);
                        } else {
                           boolean haveACore = false;

                           for (int z = 0; z < message.tradeRequest.listRight.lProvinces.size(); z++) {
                              if (CFG.core.getProv(message.tradeRequest.listRight.lProvinces.get(z)).getCores().getHaveACore(nCivID)) {
                                 haveACore = true;
                                 break;
                              }
                           }

                           if (haveACore) {
                              message.onDecline(nCivID);
                           } else {
                              int totalCost = 0;

                              for (int z = 0; z < message.tradeRequest.listRight.lProvinces.size(); z++) {
                                 totalCost = (int)(
                                    totalCost
                                       + Math.max(
                                          GameValues.gvTrade.AI_TRADE_PROVINCE_MIN_COST,
                                          CFG.core.getProv(message.tradeRequest.listRight.lProvinces.get(z)).incomeTaxation
                                                * GameValues.gvTrade.AI_TRADE_PROVINCE_INCOME_TAXATION_WEIGHT
                                             + CFG.core.getProv(message.tradeRequest.listRight.lProvinces.get(z)).incomeProduction
                                                * GameValues.gvTrade.AI_TRADE_PROVINCE_INCOME_PRODUCTION_WEIGHT
                                       )
                                 );
                              }

                              totalCost = (int)Math.ceil(totalCost * GameValues.gvTrade.AI_TRADE_PROVINCE_COST_MULTIPLIER);
                              if (message.tradeRequest.listLEFT.iGold > totalCost) {
                                 message.onAccept(nCivID);
                              } else {
                                 message.onDecline(nCivID);
                              }
                           }
                        }
                     } else if (!message.tradeRequest.listLEFT.lProvinces.isEmpty() && message.tradeRequest.listRight.iGold > 0) {
                        int maxGold = (int)Math.ceil(
                           message.tradeRequest.listLEFT.lProvinces.size() * GameValues.gvTrade.AI_TRADE_ACCEPT_PROVINCES_MAX_GOLD_PER_PROVINCE
                        );
                        if (maxGold >= message.tradeRequest.listRight.iGold) {
                           if ((float)(civ.getGold() - message.tradeRequest.listRight.iGold)
                              > GameValues.gvTrade.AI_TRADE_ACCEPT_PROVINCES_ONLY_IF_TREASURY_AFTER_PAYING_IS_OVER) {
                              message.onAccept(nCivID);
                           } else {
                              message.onDecline(nCivID);
                           }
                        } else {
                           message.onDecline(nCivID);
                        }
                     } else if (message.tradeRequest.listRight.militaryAccess
                        && !message.tradeRequest.listRight.proclaimIndependence
                        && !message.tradeRequest.listRight.nonAggressionPact
                        && !message.tradeRequest.listRight.defensivePact
                        && message.tradeRequest.listRight.iGold <= 0
                        && message.tradeRequest.listRight.lProvinces.isEmpty()) {
                        boolean warAgainstFriendlyCiv = false;

                        for (int z = 0; z < CFG.core.getCiv(message.fromCivID).isAtWarWithCivs.size(); z++) {
                           if (civ.isFriendlyCiv(CFG.core.getCiv(message.fromCivID).isAtWarWithCivs.get(z)) >= 0) {
                              warAgainstFriendlyCiv = true;
                              break;
                           }
                        }

                        if (warAgainstFriendlyCiv) {
                           if (civ.isHatedCiv(message.fromCivID)) {
                              if (message.tradeRequest.listLEFT.iGold
                                 > civ.iBudget * GameValues.gvTrade.AI_TRADE_MILITARY_ACCESS_BUDGET_MULTIPLIER_AT_WAR_WITH_FRIENDLY) {
                                 message.onAccept(nCivID);
                              } else {
                                 message.onDecline(nCivID);
                              }
                           }
                        } else if (civ.isHatedCiv(message.fromCivID)) {
                           if (message.tradeRequest.listLEFT.iGold > civ.iBudget * GameValues.gvTrade.AI_TRADE_MILITARY_ACCESS_BUDGET_MULTIPLIER_FROM_HATED_CIV
                              )
                            {
                              message.onAccept(nCivID);
                           } else {
                              message.onDecline(nCivID);
                           }
                        } else if (message.tradeRequest.listLEFT.iGold > 0) {
                           if (civ.iBudget > 0) {
                              if (message.tradeRequest.listLEFT.iGold > civ.iBudget * GameValues.gvTrade.AI_TRADE_MILITARY_ACCESS_BUDGET_MULTIPLIER) {
                                 message.onAccept(nCivID);
                              } else {
                                 message.onDecline(nCivID);
                              }
                           } else {
                              message.onAccept(nCivID);
                           }
                        }
                     } else if (!message.tradeRequest.listRight.defensivePact && !message.tradeRequest.listLEFT.defensivePact) {
                        if (!message.tradeRequest.listRight.proclaimIndependence && !message.tradeRequest.listLEFT.proclaimIndependence) {
                           if (!message.tradeRequest.listRight.nonAggressionPact && !message.tradeRequest.listLEFT.nonAggressionPact) {
                              if (!message.tradeRequest.listRight.militaryAccess && !message.tradeRequest.listLEFT.militaryAccess) {
                                 if (message.tradeRequest.listRight.iGold <= 0 && message.tradeRequest.listLEFT.iGold <= 0) {
                                    message.onAccept(nCivID);
                                 } else if (message.tradeRequest.listRight.iGold > message.tradeRequest.listLEFT.iGold) {
                                    message.onDecline(nCivID);
                                 } else {
                                    message.onAccept(nCivID);
                                 }
                              } else if (civ.isHatedCiv(message.fromCivID)) {
                                 message.onDecline(nCivID);
                              } else if (message.tradeRequest.listRight.iGold > 0) {
                                 message.onDecline(nCivID);
                              } else if (CFG.oR.nextInt(100) < CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID)) {
                                 message.onAccept(nCivID);
                              } else {
                                 message.onDecline(nCivID);
                              }
                           } else if (civ.isHatedCiv(message.fromCivID)) {
                              message.onDecline(nCivID);
                           } else if (message.tradeRequest.listRight.iGold > 0) {
                              message.onDecline(nCivID);
                           } else if (CFG.oR.nextInt(100) < CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID)) {
                              message.onAccept(nCivID);
                           } else {
                              message.onDecline(nCivID);
                           }
                        } else if (civ.isHatedCiv(message.fromCivID)) {
                           message.onDecline(nCivID);
                        } else if (message.tradeRequest.listRight.proclaimIndependence
                           && CFG.core.getCiv(nCivID).getNumOfProvs() > CFG.core.getCiv(message.fromCivID).getNumOfProvs()) {
                           if (CFG.core.getCiv(message.fromCivID).getPuppetOfCiv() != message.fromCivID) {
                              message.onDecline(nCivID);
                           } else if (GameManager.getGuaranteeTheirIndependenceSize(message.fromCivID)
                              >= GameValues.gvTrade.PROCLAIM_THEIR_INDEPENDENCE_CIVS_LIMIT) {
                              message.onDecline(nCivID);
                           } else if (CFG.core.getCiv(nCivID).civNeighbors.isNeighbor(message.fromCivID)
                              && CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) > 0.0F
                              && CFG.core.getCiv(message.fromCivID).getNumOfProvs() < GameValues.gvTrade.PROCLAIM_INDEPENDENCE_MAX_PROVINCES) {
                              if (CFG.oR.nextInt(100) < CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) * 2.0F) {
                                 message.onAccept(nCivID);
                              }
                           } else if (CFG.oR.nextInt(100) < CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID)) {
                              message.onAccept(nCivID);
                           } else {
                              message.onDecline(nCivID);
                           }
                        } else if (message.tradeRequest.listLEFT.proclaimIndependence
                           && CFG.core.getCiv(nCivID).getNumOfProvs() < CFG.core.getCiv(message.fromCivID).getNumOfProvs()
                           && CFG.core.getCiv(nCivID).getNumOfProvs() < GameValues.gvTrade.PROCLAIM_INDEPENDENCE_MAX_PROVINCES) {
                           if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID) {
                              message.onDecline(nCivID);
                           } else if (CFG.core.getCiv(nCivID).civNeighbors.isNeighbor(message.fromCivID)
                              && CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) > 0.0F) {
                              if (CFG.oR.nextInt(100) < CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID) * 2.0F) {
                                 message.onAccept(nCivID);
                              }
                           } else if (CFG.oR.nextInt(100) < CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID)) {
                              message.onAccept(nCivID);
                           } else {
                              message.onDecline(nCivID);
                           }
                        } else if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID
                           || CFG.core.getCiv(message.fromCivID).getPuppetOfCiv() != message.fromCivID) {
                           message.onDecline(nCivID);
                        } else if (CFG.oR.nextInt(100) < CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID)) {
                           if (message.tradeRequest.listRight.proclaimIndependence) {
                              if (GameManager.getGuaranteeTheirIndependenceSize(message.fromCivID) >= GameValues.gvTrade.PROCLAIM_THEIR_INDEPENDENCE_CIVS_LIMIT
                                 )
                               {
                                 message.onAccept(nCivID);
                              } else {
                                 message.onDecline(nCivID);
                              }
                           } else {
                              message.onAccept(nCivID);
                           }
                        } else {
                           message.onDecline(nCivID);
                        }
                     } else if (civ.isHatedCiv(message.fromCivID)) {
                        message.onDecline(nCivID);
                     } else {
                        int civIncome = Math.max(
                           CFG.core.getCiv(nCivID).incomeTaxation + CFG.core.getCiv(nCivID).incomeProduction,
                           CFG.core.getCiv(message.tradeRequest.listRight.iDeclareWarOnCivID).incomeTaxation
                              + CFG.core.getCiv(message.tradeRequest.listRight.iDeclareWarOnCivID).incomeProduction
                        );
                        civIncome = (int)(Math.max(1, civIncome) * GameValues.gvTrade.AI_TRADE_DEFENSIVE_INCOME_MULTIPLIER);
                        float relationModifier = (float)message.tradeRequest.listLEFT.iGold / civIncome;
                        if (message.tradeRequest.listRight.iGold > 0) {
                           message.onDecline(nCivID);
                        } else if (CFG.oR.nextInt(100)
                           < GameValues.gvTrade.AI_TRADE_DEFENSIVE_RELATION_GOLD_MAX * Math.min(1.0F, relationModifier)
                              + CFG.core.getCivRelationOfCivB(nCivID, message.fromCivID)) {
                           message.onAccept(nCivID);
                        } else {
                           message.onDecline(nCivID);
                        }
                     }
                  } else if (civ.isHatedCiv(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (!message.tradeRequest.listRight.lProvinces.isEmpty()) {
                     message.onDecline(nCivID);
                  } else if (message.tradeRequest.listRight.iGold > 0) {
                     message.onDecline(nCivID);
                  } else if (civ.isAtWarC()) {
                     message.onDecline(nCivID);
                  } else if (!civ.isHatedCiv(message.tradeRequest.listLEFT.iFormCoalitionAgainst)
                     && !civ.isHatedCiv(message.tradeRequest.listRight.iFormCoalitionAgainst)) {
                     message.onDecline(nCivID);
                  } else if (civ.isFriendlyCiv(message.fromCivID) >= 0) {
                     message.onAccept(nCivID);
                  } else {
                     message.onDecline(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case ULTIMATUM_REFUSED:
                  if (CFG.core.getCiv(message.fromCivID).getNumberOfUnits()
                     < civ.getNumberOfUnits() * GameValues.gvAiDiplomacy.ULTIMATUM_REFUSED_RESPONSE_ARMY_CIV_MODIFIER) {
                     message.onAccept(nCivID);
                  } else {
                     message.onDecline(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case ULTIMATUM:
                  if (message.ultimatum.demandAnexation) {
                     try {
                        if (CFG.core.getCiv(message.fromCivID).getIsPlayer()) {
                           int nPlayerID = CFG.core.getPlayerIDbyCivID(message.fromCivID);
                           if (CFG.core.getPlayer(nPlayerID).playerGD.ULTIMATUMS_SENT
                              > GameValues.gvAiDiplomacy.ULTIMATUM_ANNEXATION_MAX_NUM_OF_ULTIMATUMS_SENT_BY_PLAYER) {
                              message.onDecline(nCivID);
                              messageBox.removeMessage(i);
                              break;
                           }
                        }
                     } catch (Exception exr) {
                        CFG.exceptionStack(exr);
                     }

                     if (message.ultimatum.numOfUntis
                        < civ.getNumberOfUnits()
                           + Math.max(
                              (civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                                 / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT,
                              0L
                           )) {
                        message.onDecline(nCivID);
                        if (CFG.oR.nextInt(1000) < GameValues.gvAiDiplomacy.ULTIMATUM_REFUSE_SANCTIONS_CHANCE_1000) {
                           GameManager.imposeSanctions(
                              nCivID,
                              message.fromCivID,
                              GameValues.gvSanctions.SANCTIONS_MIN_TURNS
                                 + CFG.oR.nextInt(Math.max(1, GameValues.gvSanctions.SANCTIONS_MAX_TURNS - GameValues.gvSanctions.SANCTIONS_MIN_TURNS))
                           );
                        }

                        GameManager.declarationOfIndependenceByVassal(civ.getPuppetOfCiv(), nCivID);
                     } else if (civ.getRelationD(message.fromCivID) > GameValues.gvAiDiplomacy.ULTIMATUM_ANNEXATION_MIN_RELATION_TO_ACCEPT
                        && civ.getRankPos() >= GameValues.gvAiDiplomacy.ULTIMATUM_ANNEXATION_MIN_RANK_TO_ACCEPT
                        && message.ultimatum.numOfUntis * GameValues.gvAiDiplomacy.ULTIMATUM_ANNEXATION_UNITS_FROM_MODIFIER
                           > civ.getNumberOfUnits() * GameValues.gvAiDiplomacy.ULTIMATUM_ANNEXATION_UNITS_TO_MODIFIER
                              + Math.max(
                                 (float)(civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                                    * GameValues.gvAiDiplomacy.ULTIMATUM_ANNEXATION_GOLD_TO_MODIFIER
                                    / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT,
                                 0.0F
                              )) {
                        message.onAccept(nCivID);
                     } else {
                        message.onDecline(nCivID);
                     }
                  } else if (!message.ultimatum.demandProvinces.isEmpty()) {
                     try {
                        if (CFG.core.getCiv(message.fromCivID).getIsPlayer()) {
                           int nPlayerID = CFG.core.getPlayerIDbyCivID(message.fromCivID);
                           if (CFG.core.getPlayer(nPlayerID).playerGD.ULTIMATUMS_SENT
                              > GameValues.gvAiDiplomacy.ULTIMATUM_PROVINCES_MAX_NUM_OF_ULTIMATUMS_SENT_BY_PLAYER) {
                              message.onDecline(nCivID);
                              messageBox.removeMessage(i);
                              break;
                           }
                        }
                     } catch (Exception exr) {
                        CFG.exceptionStack(exr);
                     }

                     if (message.ultimatum.demandProvinces.size()
                        >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.ULTIMATUM_PROVINCES_REFUSE_DEMAND_VS_NUM_OF_PROVINCES_MODIFIER) {
                        GameManager.decreaseRelation(nCivID, message.fromCivID, GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MAX);
                        message.onDecline(nCivID);
                     } else if (civ.getRelationD(message.fromCivID) > GameValues.gvAiDiplomacy.ULTIMATUM_PROVINCES_MIN_RELATION_TO_ACCEPT
                        && civ.getRankPos() >= GameValues.gvAiDiplomacy.ULTIMATUM_PROVINCES_MIN_RANK_TO_ACCEPT
                        && message.ultimatum.numOfUntis * GameValues.gvAiDiplomacy.ULTIMATUM_PROVINCES_UNITS_FROM_MODIFIER
                           > civ.getNumberOfUnits() * GameValues.gvAiDiplomacy.ULTIMATUM_PROVINCES_UNITS_TO_MODIFIER
                              + Math.max(
                                 (float)(civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                                    * GameValues.gvAiDiplomacy.ULTIMATUM_PROVINCES_GOLD_TO_MODIFIER
                                    / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT,
                                 0.0F
                              )) {
                        GameManager.decreaseRelation(nCivID, message.fromCivID, GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MAX);
                        message.onAccept(nCivID);
                     } else {
                        message.onDecline(nCivID);
                        if (CFG.oR.nextInt(1000) < GameValues.gvAiDiplomacy.ULTIMATUM_REFUSE_SANCTIONS_CHANCE_1000) {
                           GameManager.imposeSanctions(
                              nCivID,
                              message.fromCivID,
                              GameValues.gvSanctions.SANCTIONS_MIN_TURNS
                                 + CFG.oR.nextInt(Math.max(1, GameValues.gvSanctions.SANCTIONS_MAX_TURNS - GameValues.gvSanctions.SANCTIONS_MIN_TURNS))
                           );
                        }

                        int totalBudget = CFG.core.getCiv(message.fromCivID).iBudget;
                        if (CFG.core.getCiv(message.fromCivID).getAlliance() > 0) {
                           for (int a = 0; a < CFG.core.getAlliance(CFG.core.getCiv(message.fromCivID).getAlliance()).getCivilizationsSize(); a++) {
                              if (CFG.core.getAlliance(CFG.core.getCiv(message.fromCivID).getAlliance()).getCivilization(a) != message.fromCivID) {
                                 totalBudget += CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(message.fromCivID).getAlliance()).getCivilization(a)).iBudget;
                              }
                           }
                        }

                        if (CFG.core.getCiv(message.fromCivID).civGD.iVassalsSize > 0) {
                           for (int a = 0; a < CFG.core.getCiv(message.fromCivID).civGD.iVassalsSize; a++) {
                              totalBudget += CFG.core.getCiv(CFG.core.getCiv(message.fromCivID).civGD.vassals.get(a).iCivID).iBudget;
                           }
                        }

                        if (CFG.core.getCiv(message.fromCivID).getCivId() != CFG.core.getCiv(message.fromCivID).getPuppetOfCiv()) {
                           totalBudget += CFG.core.getCiv(CFG.core.getCiv(message.fromCivID).getPuppetOfCiv()).iBudget;
                        }

                        if ((float)(civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                              * GameValues.gvAiDiplomacy.ULTIMATUM_PROVINCES_REFUSE_DECLARE_WAR_BUDGET_MODIFIER
                           > totalBudget) {
                           CFG.core.declareWar(nCivID, message.fromCivID, false);
                        }
                     }
                  } else if (message.ultimatum.demandVasalization) {
                     if (civ.getRelationD(message.fromCivID) > GameValues.gvAiDiplomacy.ULTIMATUM_VASSALIZATION_MIN_RELATION_TO_ACCEPT
                        && civ.getRankPos() >= GameValues.gvAiDiplomacy.ULTIMATUM_VASSALIZATION_MIN_RANK_TO_ACCEPT
                        && message.ultimatum.numOfUntis * GameValues.gvAiDiplomacy.ULTIMATUM_VASSALIZATION_UNITS_FROM_MODIFIER
                           > civ.getNumberOfUnits() * GameValues.gvAiDiplomacy.ULTIMATUM_VASSALIZATION_UNITS_TO_MODIFIER
                              + Math.max(
                                 (float)(civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                                    * GameValues.gvAiDiplomacy.ULTIMATUM_VASSALIZATION_GOLD_TO_MODIFIER
                                    / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT,
                                 0.0F
                              )) {
                        message.onAccept(nCivID);
                     } else {
                        message.onDecline(nCivID);
                        if (CFG.oR.nextInt(1000) < GameValues.gvAiDiplomacy.ULTIMATUM_REFUSE_SANCTIONS_CHANCE_1000) {
                           GameManager.imposeSanctions(
                              nCivID,
                              message.fromCivID,
                              GameValues.gvSanctions.SANCTIONS_MIN_TURNS
                                 + CFG.oR.nextInt(Math.max(1, GameValues.gvSanctions.SANCTIONS_MAX_TURNS - GameValues.gvSanctions.SANCTIONS_MIN_TURNS))
                           );
                        }

                        int totalBudget = CFG.core.getCiv(message.fromCivID).iBudget;
                        if (CFG.core.getCiv(message.fromCivID).getAlliance() > 0) {
                           for (int a = 0; a < CFG.core.getAlliance(CFG.core.getCiv(message.fromCivID).getAlliance()).getCivilizationsSize(); a++) {
                              if (CFG.core.getAlliance(CFG.core.getCiv(message.fromCivID).getAlliance()).getCivilization(a) != message.fromCivID) {
                                 totalBudget += CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(message.fromCivID).getAlliance()).getCivilization(a)).iBudget;
                              }
                           }
                        }

                        if (CFG.core.getCiv(message.fromCivID).civGD.iVassalsSize > 0) {
                           for (int a = 0; a < CFG.core.getCiv(message.fromCivID).civGD.iVassalsSize; a++) {
                              totalBudget += CFG.core.getCiv(CFG.core.getCiv(message.fromCivID).civGD.vassals.get(a).iCivID).iBudget;
                           }
                        }

                        if (CFG.core.getCiv(message.fromCivID).getCivId() != CFG.core.getCiv(message.fromCivID).getPuppetOfCiv()) {
                           totalBudget += CFG.core.getCiv(CFG.core.getCiv(message.fromCivID).getPuppetOfCiv()).iBudget;
                        }

                        if ((float)(civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                              * GameValues.gvAiDiplomacy.ULTIMATUM_VASSALIZATION_REFUSE_DECLARE_WAR_BUDGET_MODIFIER
                           > totalBudget) {
                           CFG.core.declareWar(nCivID, message.fromCivID, false);
                        }
                     }
                  } else if (message.ultimatum.demandChangeOfGovernment) {
                     if (message.ultimatum.numOfUntis * GameValues.gvAiDiplomacy.ULTIMATUM_CHANGE_GOV_UNITS_FROM_MODIFIER
                        > civ.getNumberOfUnits() * GameValues.gvAiDiplomacy.ULTIMATUM_CHANGE_GOV_UNITS_TO_MODIFIER
                           + Math.max(
                              (float)(civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                                 * GameValues.gvAiDiplomacy.ULTIMATUM_CHANGE_GOV_GOLD_TO_MODIFIER
                                 / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT,
                              0.0F
                           )) {
                        GameManager.decreaseRelation(nCivID, message.fromCivID, GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MIN);
                        message.onAccept(nCivID);
                     } else {
                        message.onDecline(nCivID);
                        if (CFG.oR.nextInt(1000) < GameValues.gvAiDiplomacy.ULTIMATUM_REFUSE_SANCTIONS_CHANCE_1000) {
                           GameManager.imposeSanctions(
                              nCivID,
                              message.fromCivID,
                              GameValues.gvSanctions.SANCTIONS_MIN_TURNS
                                 + CFG.oR.nextInt(Math.max(1, GameValues.gvSanctions.SANCTIONS_MAX_TURNS - GameValues.gvSanctions.SANCTIONS_MIN_TURNS))
                           );
                        }
                     }
                  } else if (message.ultimatum.demandMilitaryAccess) {
                     if (message.ultimatum.numOfUntis * GameValues.gvAiDiplomacy.ULTIMATUM_MILITARY_ACCESS_UNITS_FROM_MODIFIER
                        > civ.getNumberOfUnits() * GameValues.gvAiDiplomacy.ULTIMATUM_MILITARY_ACCESS_UNITS_TO_MODIFIER
                           + Math.max(
                              (float)(civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                                 * GameValues.gvAiDiplomacy.ULTIMATUM_MILITARY_ACCESS_GOLD_TO_MODIFIER
                                 / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT,
                              0.0F
                           )) {
                        GameManager.decreaseRelation(nCivID, message.fromCivID, GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MIN);
                        message.onAccept(nCivID);
                     } else {
                        message.onDecline(nCivID);
                     }
                  } else if (message.ultimatum.demandLiberation.size() > 0) {
                     if (message.ultimatum.numOfUntis
                           * GameValues.gvAiDiplomacy.ULTIMATUM_LIBERATION_UNITS_FROM_MODIFIER
                           / message.ultimatum.demandLiberation.size()
                        > civ.getNumberOfUnits() * GameValues.gvAiDiplomacy.ULTIMATUM_LIBERATION_UNITS_TO_MODIFIER
                           + Math.max(
                              (float)(civ.incomeTaxation + civ.incomeProduction + Math.max(0L, civ.getGold()))
                                 * GameValues.gvAiDiplomacy.ULTIMATUM_LIBERATION_GOLD_TO_MODIFIER
                                 / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT,
                              0.0F
                           )) {
                        message.onAccept(nCivID);
                     } else {
                        message.onDecline(nCivID);
                     }
                  } else {
                     message.onAccept(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case UNION:
                  if (CFG.core.getCiv(message.fromCivID).civGD.numOfUnions >= GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
                     && CFG.core.getCiv(nCivID).civGD.numOfUnions >= GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS) {
                     message.onDecline(nCivID);
                  } else if (CFG.core.getCiv(message.fromCivID).getCivDiploGD().getIsEmbassyClosed(nCivID)) {
                     message.onDecline(nCivID);
                  } else if (civ.civGD.civPlans.isPreparingForTheWar(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (civ.iLeague < GameValues.gvAiDiplomacy.UNION_MIN_LEAGUE
                     && CFG.core.getCiv(message.fromCivID).iLeague < GameValues.gvAiDiplomacy.UNION_MIN_LEAGUE) {
                     message.onDecline(nCivID);
                  } else if (!CFG.core.isAlly(message.fromCivID, nCivID)) {
                     if (CFG.core.getCiv(message.fromCivID).civGD.numOfUnions == 0 && CFG.core.getCiv(nCivID).civGD.numOfUnions == 0) {
                        if (CFG.core.getCiv(nCivID).getRelationD(message.fromCivID) > GameValues.gvAiDiplomacy.UNION_MIN_RELATION
                           && CFG.core.getCiv(message.fromCivID).getNumOfProvs()
                              >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_NUM_OF_PROVINCES_MODIFIER) {
                           message.onAccept(nCivID);
                        } else {
                           message.onDecline(nCivID);
                        }
                     } else if (CFG.core.getCiv(nCivID).getNumOfProvs() <= GameValues.gvAiDiplomacy.UNION_SECOND_UNION_MAX_PROVINCES) {
                        if (CFG.core.getCiv(message.fromCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
                           && CFG.core.getCiv(nCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS) {
                           if (CFG.core.getCiv(nCivID).getRelationD(message.fromCivID) > GameValues.gvAiDiplomacy.UNION_ALLY_MIN_RELATION
                              && CFG.core.getCiv(message.fromCivID).getNumOfProvs()
                                 >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_ALLY_NUM_OF_PROVINCES_MODIFIER) {
                              message.onAccept(nCivID);
                           } else {
                              message.onDecline(nCivID);
                           }
                        } else {
                           message.onDecline(nCivID);
                        }
                     } else if (!(CFG.core.getCiv(nCivID).getRelationD(message.fromCivID) > GameValues.gvAiDiplomacy.UNION_MIN_RELATION)
                        || !(
                           CFG.core.getCiv(message.fromCivID).getNumOfProvs()
                              >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_NUM_OF_PROVINCES_MODIFIER
                        )) {
                        message.onDecline(nCivID);
                     } else if (CFG.core.getCiv(message.fromCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
                        && CFG.core.getCiv(nCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS) {
                        message.onAccept(nCivID);
                     } else {
                        message.onDecline(nCivID);
                     }
                  } else if (CFG.core.getCiv(message.fromCivID).civGD.numOfUnions == 0 && civ.civGD.numOfUnions == 0) {
                     boolean sameRivals = false;

                     for (int a = 0; a < civ.getHatedCivsSize(); a++) {
                        for (int b = 0; b < CFG.core.getCiv(message.fromCivID).getHatedCivsSize(); b++) {
                           if (CFG.core.getCiv(message.fromCivID).isHatedCiv(civ.getHatedCiv(a).iCivID)) {
                              sameRivals = true;
                              break;
                           }
                        }

                        if (sameRivals) {
                           break;
                        }
                     }

                     if (sameRivals) {
                        message.onAccept(nCivID);
                     } else if (!(CFG.core.getCiv(nCivID).getRelationD(message.fromCivID) > GameValues.gvAiDiplomacy.UNION_ALLY_MIN_RELATION)
                        || !(
                           CFG.core.getCiv(message.fromCivID).getNumOfProvs()
                              >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_ALLY_NUM_OF_PROVINCES_MODIFIER
                        )) {
                        message.onDecline(nCivID);
                     } else if (CFG.core.getCiv(message.fromCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
                        && CFG.core.getCiv(nCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS) {
                        message.onAccept(nCivID);
                     } else {
                        message.onDecline(nCivID);
                     }
                  } else if (civ.getNumOfProvs() <= GameValues.gvAiDiplomacy.UNION_SECOND_UNION_MAX_PROVINCES) {
                     if (CFG.core.getCiv(message.fromCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
                        && civ.civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS) {
                        if (CFG.core.getCiv(nCivID).getRelationD(message.fromCivID) > GameValues.gvAiDiplomacy.UNION_ALLY_MIN_RELATION
                           && CFG.core.getCiv(message.fromCivID).getNumOfProvs()
                              >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_ALLY_NUM_OF_PROVINCES_MODIFIER) {
                           message.onAccept(nCivID);
                        } else {
                           message.onDecline(nCivID);
                        }
                     } else {
                        message.onDecline(nCivID);
                     }
                  } else {
                     message.onDecline(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case OFFERVASALIZATION:
                  if (CFG.core.getCiv(message.fromCivID).getCivDiploGD().getIsEmbassyClosed(nCivID)) {
                     message.onDecline(nCivID);
                  } else if (CFG.core.getCiv(message.fromCivID).getPuppetOfCiv() == nCivID) {
                     message.onDecline(nCivID);
                  } else if (civ.iBudget
                           * (
                              GameValues.gvAiDiplomacy.OFFER_VASSALIZATION_BUDGET_RATIO_TO_ACCEPT
                                 + CFG.core.getCiv(message.fromCivID).civGD.iVassalsSize
                                    * GameValues.gvAiDiplomacy.OFFER_VASSALIZATION_BUDGET_RATIO_TO_ACCEPT_EXTRA_PER_VASSAL
                           )
                        < CFG.core.getCiv(message.fromCivID).iBudget
                     && !civ.isHatedCiv(message.fromCivID)
                     && civ.getRelationD(message.fromCivID) >= GameValues.gvAiDiplomacy.OFFER_VASSALIZATION_MIN_RELATION) {
                     message.onAccept(nCivID);
                  } else {
                     CFG.core
                        .getCiv(message.fromCivID)
                        .setRelationD(
                           nCivID, CFG.core.getCiv(message.fromCivID).getRelationD(nCivID) + GameValues.gvDiplomacy.OFFER_VASSALIZATION_REJECT_RELATION_CHANGE
                        );
                     CFG.core
                        .getCiv(nCivID)
                        .setRelationD(
                           message.fromCivID,
                           CFG.core.getCiv(nCivID).getRelationD(message.fromCivID) + GameValues.gvDiplomacy.OFFER_VASSALIZATION_REJECT_RELATION_CHANGE
                        );
                     message.onDecline(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case TRANSFER_CONTROL:
                  message.onAccept(nCivID);
                  messageBox.removeMessage(i);
                  break;
               case LOAN_REQUEST:
                  if (CFG.core.getCivsAtWar(nCivID, message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (CFG.core.getCiv(message.fromCivID).getLoansFromCivSize() >= GameValues.gvLoan.REQUEST_LOAN_MAX_NUM_OF_LOANS) {
                     message.onDecline(nCivID);
                  } else if (civ.getCivPlans().isPreparingForTheWar(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if (civ.isRival(message.fromCivID)) {
                     message.onDecline(nCivID);
                  } else if ((float)civ.getGold() >= message.iValue * GameValues.gvLoan.AI_RESPONSE_REQUEST_LOAN_ACCEPT_MIN_TREASURY_RATIO) {
                     message.onAccept(nCivID);
                  } else if (civ.getGold() < 0L) {
                     message.onDecline(nCivID);
                  } else {
                     message.iValue = (int)(
                        message.iValue
                           * (
                              GameValues.gvLoan.AI_RESPONSE_REQUEST_LOAN_GOLD_MODIFIER_BASE
                                 + CFG.oR.nextInt(GameValues.gvLoan.AI_RESPONSE_REQUEST_LOAN_GOLD_MODIFIER_RANDOM_100) / 100.0F
                           )
                     );
                     message.onAccept(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case HIGH_INFLATION:
                  CFG.core.getCiv(nCivID).setSpendingInvestmentsB(Math.max(2.0F, CFG.core.getCiv(nCivID).getSpendingInvestmentsB()));
                  messageBox.removeMessage(i);
                  break;
               case DECLARATION_OF_INDEPENDENCE:
                  if (civ.iBudget > CFG.core.getCiv(message.fromCivID).iBudget * GameValues.gvAiDiplomacy.DECLARATION_OF_INDEPENDENCE_BUDGET_MODIFIER) {
                     message.onAccept(nCivID);
                  } else {
                     message.onDecline(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case WAR:
                  if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(message.fromCivID).getIdeology()).REVOLUTIONARY) {
                     messageBox.removeMessage(i);
                  } else {
                     List<Integer> callToArms = GameManager.callToArmsListOfCivs(nCivID, message.fromCivID);

                     for (int j = 0; j < callToArms.size(); j++) {
                        GameManager.sendCallToArms(callToArms.get(j), nCivID, message.fromCivID);
                     }

                     messageBox.removeMessage(i);
                  }
                  break;
               case DECLARATION_OF_INDEPENDENCE_BYVASSAl:
                  if (civ.iBudget > CFG.core.getCiv(message.fromCivID).iBudget * GameValues.gvAiDiplomacy.DECLARATION_OF_INDEPENDENCE_BY_VASSAL_BUDGET_MODIFIER
                     )
                   {
                     message.onAccept(nCivID);
                  } else {
                     message.onDecline(nCivID);
                  }

                  messageBox.removeMessage(i);
                  break;
               case TECHNOLOGY_POINTS:
                  this.useTechnologyPoints(nCivID);
                  messageBox.removeMessage(i);
                  break;
               case RELATIONS_INSULT:
                  messageBox.removeMessage(i);
            }

            i--;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void updateSentMessages(int nCivID) {
      try {
         int i = CFG.core.getCiv(nCivID).getSentMessagesSize() - 1;

         while (i >= 0) {
            switch (CFG.core.getCiv(nCivID).getSentMessage(i).messageType) {
               default:
                  if (GameCalendar.TURNID - CFG.core.getCiv(nCivID).getSentMessage(i).iSentInTurnID > GameValues.gvAiDiplomacy.REMOVE_MESSAGES_TURNS) {
                     CFG.core.getCiv(nCivID).removeSentMessage(i);
                  }
               case GIFT:
                  i--;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final int getPrepareForWar_TurnsLeft(int nCivID, int onCivID) {
      for (int j = 0; j < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; j++) {
         if (CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(j).onCivID == onCivID) {
            return CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(j).iNumOfTurnsLeft;
         }
      }

      return -1;
   }

   public final int getPrepareForWar_TurnsLeft_BasedOnNeighboors(int nCivID, int nProvinceID) {
      int out = 8;

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() > 0
            && CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() != nCivID) {
            for (int j = 0; j < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; j++) {
               if (CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(j).onCivID
                  == CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId()) {
                  out = Math.max(CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(j).iNumOfTurnsLeft, out);
               }
            }
         }
      }

      return out;
   }

   public final void prepareForWar_MoveReadyArmies(int nCivID) {
      for (int i = CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1; i >= 0; i--) {
         if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(i).MISSION_TYPE == CivArmyMission_Type.PREAPARE_FOR_WAR) {
            int tempTurnsLeft;
            if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(i).MISSION_ID < 0) {
               tempTurnsLeft = 0;
            } else {
               tempTurnsLeft = this.getPrepareForWar_TurnsLeft(nCivID, CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(i).MISSION_ID);
            }

            if (tempTurnsLeft < 0) {
               CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.remove(i);
            } else if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(i).canMakeAction(nCivID, tempTurnsLeft)
               && CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(i).action(nCivID)) {
               CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.remove(i);
            }
         }
      }
   }

   public final void prepareForWar2(int nCivID) {
      try {
         if (CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize == 0) {
            return;
         }

         boolean haveOwnFront = false;
         List<AI_ProvinceInfo_War> tempFrontProvinces = new ArrayList<>();
         new ArrayList();

         for (int i = CFG.core.getCiv(nCivID).lFrontLines.size() - 1; i >= 0; i--) {
            for (int u = 0; u < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; u++) {
               if (CFG.core.getCiv(nCivID).lFrontLines.get(i).iWithCivID == CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(u).onCivID) {
                  haveOwnFront = true;

                  for (int k = CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.size() - 1; k >= 0; k--) {
                     boolean add = true;

                     for (int o = tempFrontProvinces.size() - 1; o >= 0; o--) {
                        if (tempFrontProvinces.get(o).iProvinceID == CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(k)) {
                           add = false;
                           break;
                        }
                     }

                     if (add) {
                        tempFrontProvinces.add(
                           new AI_ProvinceInfo_War(
                              CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(k),
                              this.getPotential_BasedOnNeighboringProvs(CFG.core.getCiv(nCivID).lFrontLines.get(i).lProvinces.get(k), nCivID),
                              true
                           )
                        );
                     }
                  }
               }
            }
         }

         for (int o = 0; o < CFG.core.getCiv(nCivID).civGD.iVassalsSize; o++) {
            for (int i = CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(o).iCivID).lFrontLines.size() - 1; i >= 0; i--) {
               for (int u = 0; u < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; u++) {
                  if (CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(o).iCivID).lFrontLines.get(i).iWithCivID
                     == CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(u).onCivID) {
                     for (int k = CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(o).iCivID).lFrontLines.get(i).lProvinces.size() - 1; k >= 0; k--) {
                        boolean add = true;

                        for (int z = tempFrontProvinces.size() - 1; z >= 0; z--) {
                           if (tempFrontProvinces.get(z).iProvinceID
                              == CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(o).iCivID).lFrontLines.get(i).lProvinces.get(k)) {
                              add = false;
                              break;
                           }
                        }

                        if (add) {
                           tempFrontProvinces.add(
                              new AI_ProvinceInfo_War(
                                 CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(o).iCivID).lFrontLines.get(i).lProvinces.get(k),
                                 this.getPotential_BasedOnNeighboringProvs(
                                    CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(o).iCivID).lFrontLines.get(i).lProvinces.get(k),
                                    CFG.core.getCiv(nCivID).civGD.vassals.get(o).iCivID
                                 ),
                                 false
                              )
                           );
                        }
                     }
                  }
               }
            }
         }

         if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID) {
            for (int i = CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).lFrontLines.size() - 1; i >= 0; i--) {
               for (int u = 0; u < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; u++) {
                  if (CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).lFrontLines.get(i).iWithCivID
                     == CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(u).onCivID) {
                     for (int k = CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).lFrontLines.get(i).lProvinces.size() - 1; k >= 0; k--) {
                        boolean add = true;

                        for (int o = tempFrontProvinces.size() - 1; o >= 0; o--) {
                           if (tempFrontProvinces.get(o).iProvinceID
                              == CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).lFrontLines.get(i).lProvinces.get(k)) {
                              add = false;
                              break;
                           }
                        }

                        if (add) {
                           tempFrontProvinces.add(
                              new AI_ProvinceInfo_War(
                                 CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).lFrontLines.get(i).lProvinces.get(k),
                                 this.getPotential_BasedOnNeighboringProvs(
                                    CFG.core.getCiv(CFG.core.getCiv(nCivID).getPuppetOfCiv()).lFrontLines.get(i).lProvinces.get(k),
                                    CFG.core.getCiv(nCivID).getPuppetOfCiv()
                                 ),
                                 false
                              )
                           );
                        }
                     }
                  }
               }
            }
         }

         if (CFG.core.getCiv(nCivID).getAlliance() > 0) {
            for (int o = 0; o < CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilizationsSize(); o++) {
               if (CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(o) != nCivID) {
                  for (int i = CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(o)).lFrontLines.size() - 1;
                     i >= 0;
                     i--
                  ) {
                     for (int u = 0; u < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; u++) {
                        if (CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(o)).lFrontLines.get(i).iWithCivID
                           == CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(u).onCivID) {
                           for (int k = CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(o)).lFrontLines.get(i)
                                    .lProvinces
                                    .size()
                                 - 1;
                              k >= 0;
                              k--
                           ) {
                              boolean add = true;

                              for (int z = tempFrontProvinces.size() - 1; z >= 0; z--) {
                                 if (tempFrontProvinces.get(z).iProvinceID
                                    == CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(o)).lFrontLines.get(i)
                                       .lProvinces
                                       .get(k)) {
                                    add = false;
                                    break;
                                 }
                              }

                              if (add) {
                                 tempFrontProvinces.add(
                                    new AI_ProvinceInfo_War(
                                       CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(o)).lFrontLines.get(i)
                                          .lProvinces
                                          .get(k),
                                       this.getPotential_BasedOnNeighboringProvs(
                                          CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(o)).lFrontLines.get(i)
                                             .lProvinces
                                             .get(k),
                                          CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilization(o)
                                       ),
                                       false
                                    )
                                 );
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (!tempFrontProvinces.isEmpty()) {
            int tMaxDL = 1;
            float tMaxPotential = 1.0F;
            List<Integer> tMovingArmy_toFrontProvince = new ArrayList<>();
            int tMaxArmy = 1;
            float tMaxRegion_NumOfProvinces = 1.0F;
            float tMaxRegion_Potential = 1.0F;
            List<Integer> lFrontIDsWithArmies = new ArrayList<>();
            int i = tempFrontProvinces.size() - 1;
            int tempMovingArmy = 0;

            while (i >= 0) {
               if (tempFrontProvinces.get(i).iValue > tMaxPotential) {
                  tMaxPotential = tempFrontProvinces.get(i).iValue;
               }

               if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy() > tMaxDL) {
                  tMaxDL = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLevel_WithArmy();
               }

               if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getRegion_NumOfProvinces() > tMaxRegion_NumOfProvinces) {
                  tMaxRegion_NumOfProvinces = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getRegion_NumOfProvinces();
               }

               if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialRegion() > tMaxRegion_Potential) {
                  tMaxRegion_Potential = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getPotentialRegion();
               }

               tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, tempFrontProvinces.get(i).iProvinceID);
               tMovingArmy_toFrontProvince.add(tempMovingArmy);
               if (CFG.core.getProvinceArmy(tempFrontProvinces.get(i).iProvinceID) + tempMovingArmy > tMaxArmy) {
                  tMaxArmy = CFG.core.getProvinceArmy(tempFrontProvinces.get(i).iProvinceID) + tempMovingArmy;
               }

               i--;
            }

            for (int ix = tempFrontProvinces.size() - 1; ix >= 0; ix--) {
               tempFrontProvinces.get(ix).iValue = CFG.core.getCiv(nCivID).civGD.civPers.WAR_POTENTIAL * (tempFrontProvinces.get(ix).iValue / tMaxPotential)
                  + CFG.core.getCiv(nCivID).civGD.civPers.WAR_DANGER
                     * ((float)CFG.core.getProv(tempFrontProvinces.get(ix).iProvinceID).getDangerLevel_WithArmy() / tMaxDL)
                  + (
                     1.0F
                        - CFG.core.getCiv(nCivID).civGD.civPers.WAR_NUM_OF_UNITS
                        + CFG.core.getCiv(nCivID).civGD.civPers.WAR_NUM_OF_UNITS
                           * (1.0F - (float)(CFG.core.getProvinceArmy(tempFrontProvinces.get(ix).iProvinceID) + tMovingArmy_toFrontProvince.get(ix)) / tMaxArmy)
                  )
                  + (
                     1.0F
                        - CFG.core.getCiv(nCivID).civGD.civPers.WAR_REGION_NUM_OF_PROVINCES
                        + CFG.core.getCiv(nCivID).civGD.civPers.WAR_REGION_NUM_OF_PROVINCES
                           * CFG.core.getProv(tempFrontProvinces.get(ix).iProvinceID).getRegion_NumOfProvinces()
                           / tMaxRegion_NumOfProvinces
                        - CFG.core.getCiv(nCivID).civGD.civPers.WAR_REGION_POTENTIAL
                        + CFG.core.getCiv(nCivID).civGD.civPers.WAR_REGION_POTENTIAL
                           * CFG.core.getProv(tempFrontProvinces.get(ix).iProvinceID).getPotentialRegion()
                           / tMaxRegion_Potential
                  );
            }

            List<AI_ProvinceInfo_War> sortedFrontProvinces = new ArrayList<>();

            for (int tID = 0; !tempFrontProvinces.isEmpty(); tID++) {
               int tBest = 0;
               int ix = 1;

               for (int iSize = tempFrontProvinces.size(); ix < iSize; ix++) {
                  if (tempFrontProvinces.get(tBest).iValue < tempFrontProvinces.get(ix).iValue) {
                     tBest = ix;
                  } else if (tempFrontProvinces.get(tBest).iValue == tempFrontProvinces.get(ix).iValue && CFG.oR.nextInt(100) < 50) {
                     tBest = ix;
                  }
               }

               if (CFG.core.getProv(tempFrontProvinces.get(tBest).iProvinceID).getArmyCivID1(nCivID) > 0) {
                  lFrontIDsWithArmies.add(tID);
               }

               sortedFrontProvinces.add(tempFrontProvinces.get(tBest));
               tempFrontProvinces.remove(tBest);
            }

            this.prepareForWar_Regroup(nCivID, sortedFrontProvinces, lFrontIDsWithArmies);
            if (CFG.core.getCiv(nCivID).getGold() > GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT && CFG.core.getCiv(nCivID).iBudget > 0) {
               boolean canRecruitAndMove = lFrontIDsWithArmies.size()
                     * 1.75F
                     * CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
                  <= CFG.core.getCiv(nCivID).getMovemPoints() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT;
               if (canRecruitAndMove
                  || (float)(CFG.core.getCiv(nCivID).getGold() / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT)
                        * (
                           CFG.core.getCiv(nCivID).civGD.moveAtWar_ProvincesLostAndConquered_LastTurn < 0
                              ? 0.16F + 0.03F * CFG.core.getCiv(nCivID).civGD.moveAtWar_ProvincesLostAndConquered_LastTurn
                              : (CFG.core.getCiv(nCivID).civGD.moveAtWar_ArmyFullyRecruitedLastTurn ? 0.6F : 0.75F)
                        )
                     > CFG.core.getCiv(nCivID).getNumberOfUnits()
                  || CFG.core.getCiv(nCivID).civGD.moveAtWar_ProvincesLostAndConquered_LastTurn < -3
                  || CFG.core.getCiv(nCivID).getNumOfProvs() < 3) {
                  this.prepareForWar_Recruit(nCivID, sortedFrontProvinces, lFrontIDsWithArmies, false);
               }

               CFG.core.getCiv(nCivID).civGD.moveAtWar_ArmyFullyRecruitedLastTurn = false;
            }
         }

         if (GameValues.gvAiWar.USE_NEW_NAVAL_INVASION) {
            this.moveAtWar_AtSea_New(nCivID);
         } else {
            this.moveAtWar_AtSea(nCivID);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void prepareForWar(int nCivID, float fMovemnetPointsToUse) {
      if (CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize > 0) {
         List<Integer> tempFrontlinesIDs = new ArrayList<>();

         for (int i = 0; i < CFG.core.getCiv(nCivID).lFrontLines.size(); i++) {
            for (int j = 0; j < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; j++) {
               if (CFG.core.getCiv(nCivID).lFrontLines.get(i).iWithCivID == CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(j).onCivID) {
                  tempFrontlinesIDs.add(i);
                  break;
               }
            }
         }

         if (!tempFrontlinesIDs.isEmpty()) {
            List<AI_ProvinceInfo> tempFrontProvinces = new ArrayList<>();
            int tMaxDL = 1;
            float tMaxPotential = 1.0F;
            List<Integer> tempWithCivs = new ArrayList<>();

            for (int j = 0; j < CFG.core.getCiv(nCivID).civGD.civPlans.iWarPrepsSize; j++) {
               tempWithCivs.add(CFG.core.getCiv(nCivID).civGD.civPlans.warPreps.get(j).onCivID);
            }

            for (int i = 0; i < tempFrontlinesIDs.size(); i++) {
               int j = 0;

               for (int jSize = CFG.core.getCiv(nCivID).lFrontLines.get(tempFrontlinesIDs.get(i)).lProvinces.size(); j < jSize; j++) {
                  boolean wasAdded = false;

                  for (int k = 0; k < tempFrontProvinces.size(); k++) {
                     if (tempFrontProvinces.get(k).iProvinceID == CFG.core.getCiv(nCivID).lFrontLines.get(tempFrontlinesIDs.get(i)).lProvinces.get(j)) {
                        wasAdded = true;
                        break;
                     }
                  }

                  if (!wasAdded) {
                     tempFrontProvinces.add(
                        new AI_ProvinceInfo(
                           CFG.core.getCiv(nCivID).lFrontLines.get(tempFrontlinesIDs.get(i)).lProvinces.get(j),
                           this.getPotential_BasedOnNeighboringProvs(
                              CFG.core.getCiv(nCivID).lFrontLines.get(tempFrontlinesIDs.get(i)).lProvinces.get(j), nCivID, tempWithCivs
                           ),
                           CFG.gameAction.gMARY(CFG.core.getCiv(nCivID).lFrontLines.get(tempFrontlinesIDs.get(i)).lProvinces.get(j))
                        )
                     );
                  }
               }
            }

            tempWithCivs.clear();
            List<Integer> var17 = null;
            if (!tempFrontProvinces.isEmpty()) {
               int tMaxArmy = 1;
               List<Integer> tMovingArmy = new ArrayList<>();
               int i = 0;
               int iSize = tempFrontProvinces.size();
               int tempMovingArmy = 0;

               while (i < iSize) {
                  if (tempFrontProvinces.get(i).iValue > tMaxPotential) {
                     tMaxPotential = tempFrontProvinces.get(i).iValue;
                  }

                  if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLvl() > tMaxDL) {
                     tMaxDL = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLvl();
                  }

                  tempMovingArmy += this.getMovingArmyToProvinceID(nCivID, tempFrontProvinces.get(i).iProvinceID);
                  tMovingArmy.add(tempMovingArmy);
                  if (CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy > tMaxArmy) {
                     tMaxArmy = CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tempMovingArmy;
                  }

                  i++;
               }

               i = 0;

               for (int iSizex = tempFrontProvinces.size(); i < iSizex; i++) {
                  tempFrontProvinces.get(i).iValue = CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_POTENTIAL
                        * (tempFrontProvinces.get(i).iValue / tMaxPotential)
                     + CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_DANGER
                        * ((float)CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getDangerLvl() / tMaxDL)
                        * (
                           1.0F
                              - CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_NUM_OF_UNITS
                              + CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_NUM_OF_UNITS
                                 * (1.0F - (float)(CFG.core.getProv(tempFrontProvinces.get(i).iProvinceID).getArmyID(0) + tMovingArmy.get(i)) / tMaxArmy)
                        );
               }

               List<AI_ProvinceInfo> sortedFrontProvinces = new ArrayList<>();

               while (!tempFrontProvinces.isEmpty()) {
                  iSize = 0;
                  tempMovingArmy = 1;

                  for (int iSizex = tempFrontProvinces.size(); tempMovingArmy < iSizex; tempMovingArmy++) {
                     if (tempFrontProvinces.get(iSize).iValue < tempFrontProvinces.get(tempMovingArmy).iValue) {
                        iSize = tempMovingArmy;
                     }
                  }

                  sortedFrontProvinces.add(tempFrontProvinces.get(iSize));
                  tempFrontProvinces.remove(iSize);
               }

               List<Integer> lArmiesToRegoup = new ArrayList<>();

               for (int ix = 0; ix < CFG.core.getCiv(nCivID).armiesPositionSize; ix++) {
                  if (!CFG.core.getCiv(nCivID).civGD.civPlans.haveMission(CFG.core.getCiv(nCivID).armiesPosition.get(ix))) {
                     lArmiesToRegoup.add(CFG.core.getCiv(nCivID).armiesPosition.get(ix));
                  }
               }

               List<AI_NeighProvinces> ab = CFG.oAI
                  .getAllNeighboringProvincesInRange_Recruit(
                     sortedFrontProvinces.get(0).iProvinceID, nCivID, 3, true, false, new ArrayList<>(), new ArrayList<>()
                  );
               if (!ab.isEmpty()) {
                  int tempRand = CFG.oR.nextInt(ab.size());
                  CFG.core.getCiv(nCivID).recruitArmy_AI(ab.get(tempRand).iProvinceID, CFG.gameAction.gMARY(ab.get(tempRand).iProvinceID));
                  int tempArmy = CFG.core.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID(ab.get(tempRand).iProvinceID);
                  if (tempArmy > 0) {
                     CFG.core
                        .getCiv(nCivID)
                        .civGD
                        .civPlans
                        .armiesMissions
                        .add(
                           new CivArmyMission_RegroupAfterRecruitment(nCivID, ab.get(tempRand).iProvinceID, sortedFrontProvinces.get(0).iProvinceID, tempArmy)
                        );
                  }
               }
            }
         }
      }
   }

   public final int getMovingArmyToProvinceID(int nCivID, int nProvinceID) {
      int out = 0;

      for (int i = 0; i < CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size(); i++) {
         if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(i).toProvinceID == nProvinceID) {
            out += CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(i).iArmy;
         }
      }

      for (int i = 0; i < CFG.core.getCiv(nCivID).getRegroupArmySize(); i++) {
         if (CFG.core.getCiv(nCivID).getRegroupArmy(i).getToProvinceID() == nProvinceID) {
            out += CFG.core.getCiv(nCivID).getRegroupArmy(i).getNumOfUnits();
         }
      }

      for (int i = 0; i < CFG.core.getCiv(nCivID).moveUnitsSize(); i++) {
         if (CFG.core.getCiv(nCivID).getMoveUnits(i).getToProvID() == nProvinceID) {
            out += CFG.core.getCiv(nCivID).getMoveUnits(i).getNumberOfUnits();
         }
      }

      return out;
   }

   public final int getPotential_BasedOnNeighboringProvs(int nProvinceID, int nCivID) {
      int out = CFG.core.getProv(nProvinceID).getPotential();
      int tSize = 1;

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() != nCivID) {
            out += CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getPotentialModified(nCivID);
            tSize++;
         }
      }

      return out / tSize;
   }

   public final int getPotential_BasedOnNeighboringProvs(int nProvinceID, int nCivID, int withCivID) {
      int out = CFG.core.getProv(nProvinceID).getPotential();
      int tSize = 1;

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() == withCivID) {
            out += CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getPotentialModified(nCivID);
            tSize++;
         }
      }

      return out / tSize;
   }

   public final int getPotential_BasedOnNeighboringProvs(int nProvinceID, int nCivID, List<Integer> withCivID) {
      int out = CFG.core.getProv(nProvinceID).getPotential();
      int tSize = 1;
      int jSize = withCivID.size();

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
         for (int j = 0; j < jSize; j++) {
            if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() == withCivID.get(j)) {
               out += CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getPotentialModified(nCivID);
               tSize++;
            }
         }
      }

      return out / tSize;
   }

   public boolean canMove(int nCivID) {
      return CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE;
   }

   public boolean canMoveAndRecruit(int nCivID) {
      return CFG.core.getCiv(nCivID).getMovemPoints()
         >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_MOVE
            + CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT;
   }

   public boolean canMoveArmyToProvinceID(int nProvinceID, int nCivID) {
      return CFG.core.getProv(nProvinceID).getCivId() == nCivID
         || CFG.core.getCivsAreAllied(nCivID, CFG.core.getProv(nProvinceID).getCivId())
         || CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getPuppetOfCiv() == nCivID
         || CFG.core.getCiv(nCivID).getPuppetOfCiv() == CFG.core.getProv(nProvinceID).getCivId()
         || CFG.core.getMilitaryAccess(nCivID, CFG.core.getProv(nProvinceID).getCivId()) > 0;
   }

   public boolean alliesAtWar(int nCivID) {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (i != nCivID && CFG.core.isAlly(nCivID, i) && CFG.core.getCiv(i).isAtWarC()) {
            return true;
         }
      }

      return false;
   }

   public boolean canRecruit(int nCivID, int nProvinceID) {
      return CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_RECRUIT
         && CFG.core.getCiv(nCivID).getGold() >= CFG.gCARR(nProvinceID);
   }

   public final int getRecruitableArmy(int nProvinceID, int nCivID) {
      return Math.min(CFG.gameAction.gMARY(nProvinceID, nCivID), (int)(CFG.core.getCiv(nCivID).getGold() / CFG.gCARR(nProvinceID)));
   }

   public final boolean doHaveAVisionInProvince(int nProvinceID, int nCivID) {
      if (CFG.FOG_OF_WAR == 0) {
         return true;
      }

      if (CFG.core.getProv(nProvinceID).getLvlOfFort() == 0) {
         for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
            if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getLvlOfWatchTower() > 0
               && CFG.core.isAlly(CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId(), nCivID)) {
               return true;
            }
         }
      }

      return false;
   }

   public final int getEnemyArmyInNeighbooringProvinces_ArmyOnlyAtWar(int nProvinceID, int nCivID) {
      int nOut = 0;

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() > 0) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivsSize(); j++) {
               if (CFG.core.getCivsAtWar(CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId(j), nCivID)) {
                  nOut += CFG.core
                     .getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i))
                     .getArmyCivID1(CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId(j));
               }
            }
         }
      }

      return nOut;
   }

   public final int getEnemyArmyInNeighbooringProvinces_Total(int nProvinceID, int nCivID) {
      int nOut = 0;

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() > 0) {
            for (int j = 0; j < CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivsSize(); j++) {
               if (CFG.core.getCivsAtWar(CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId(j), nCivID)) {
                  nOut += CFG.core.getProvinceArmy(CFG.core.getProv(nProvinceID).getNeighProvinces(i));
                  break;
               }
            }
         }
      }

      return nOut;
   }

   public final int getEnemyArmyInNeighbooringSeaProvinces_Total(int nProvinceID, int nCivID) {
      int nOut = 0;

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighSeaProvincesSize(); i++) {
         for (int j = 1; j < CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighSeaProvinces(i)).getCivsSize(); j++) {
            if (CFG.core.getCivsAtWar(CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighSeaProvinces(i)).getCivId(j), nCivID)) {
               nOut += CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighSeaProvinces(i)).getArmyID(j);
            }
         }
      }

      return nOut;
   }

   public final boolean isUncivilzed(int nCivID) {
      return CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).CAN_BECOME_CIVILIZED >= 0;
   }

   public final boolean canCivlize(int nCivID) {
      return CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).CIVILIZE_TECH_LEVEL <= CFG.core.getCiv(nCivID).getTechLevel();
   }

   public final boolean civilize(int nCivID) {
      if (this.isUncivilzed(nCivID) && this.canCivlize(nCivID)) {
         if (GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES && this.tryToExpandBeforeCivilize(nCivID) && CFG.oR.nextInt(100) > 2) {
            return false;
         }

         if (GameManager.civilizeCiv(nCivID)) {
            return true;
         }
      }

      return false;
   }

   public final boolean tryToExpandBeforeCivilize(int nCivID) {
      if (CFG.core.getCiv(nCivID).getBordersWithEnemy() > 0) {
         return false;
      }

      if (CFG.core.getCiv(nCivID).getGold() + CFG.core.getCiv(nCivID).iBudget > -1000L && CFG.core.getCiv(nCivID).getNumOfNeighboringNeutralProvinces() > 0) {
         for (int k = CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.size() - 1; k >= 0; k--) {
            if (CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.EXPAND_NETURAL_PROVINCE) {
               if (!CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).action(nCivID)) {
                  return true;
               }

               CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.get(k).onRemove();
               CFG.core.getCiv(nCivID).civGD.civPlans.armiesMissions.remove(k);
            }
         }

         if (CFG.core.getCiv(nCivID).getNumOfProvs() < 6 + nCivID % 2) {
            int minArmy = -1;

            for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
               for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvincesSize(); j++) {
                  if (CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getCivId() == 0) {
                     if (minArmy < 0) {
                        minArmy = CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getArmyID(0);
                     } else {
                        minArmy = Math.min(minArmy, CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j)).getArmyID(0));
                     }
                  }
               }
            }

            if (minArmy < 0) {
               return false;
            }

            minArmy = (int)(
               minArmy
                  - (
                     CFG.core.getCiv(nCivID).getNumberOfUnits()
                        + Math.max(CFG.core.getCiv(nCivID).getGold(), 0L) / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
                  )
            );
            if (minArmy <= 0) {
               CFG.oAI.expandToNeutralProvinces_Out(nCivID, false);
               return true;
            }

            int willTakeNumOfTurns = (int)Math.ceil(
               (float)minArmy / (CFG.core.getCiv(nCivID).iBudget / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT)
            );
            if (willTakeNumOfTurns < 50) {
               CFG.oAI.expandToNeutralProvinces_Out(nCivID, false);
               return true;
            }
         }
      }

      return false;
   }

   public final void checkBalanceOfProvinces_Tribal(int nCivID) {
      try {
         List<Integer> lProvincesWithDeficit_ALL = new ArrayList<>();
         int totalBalanceOnMinus = 0;
         int totalBalancePositive = 0;

         for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
            if (!CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).isOccupied()) {
               if (CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getBalance_LastTurn() < 0) {
                  if (CFG.core.getCiv(nCivID).getProvID(i) != CFG.core.getCiv(nCivID).getCapitalProvID()) {
                     totalBalanceOnMinus += CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getBalance_LastTurn();
                     lProvincesWithDeficit_ALL.add(CFG.core.getCiv(nCivID).getProvID(i));
                  } else {
                     totalBalanceOnMinus += CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getBalance_LastTurn();
                  }
               } else {
                  totalBalancePositive += CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getBalance_LastTurn();
               }
            }
         }

         if (!lProvincesWithDeficit_ALL.isEmpty() && totalBalancePositive * 0.65F < Math.abs(totalBalanceOnMinus)) {
            float fAverage = 0.0F;

            for (int i = lProvincesWithDeficit_ALL.size() - 1; i >= 0; i--) {
               fAverage += CFG.core.getProv(lProvincesWithDeficit_ALL.get(i)).getBalance_LastTurn();
            }

            fAverage /= lProvincesWithDeficit_ALL.size();
            List<Integer> lProvincesToDoSomething = new ArrayList<>();

            for (int i = lProvincesWithDeficit_ALL.size() - 1; i >= 0; i--) {
               if (fAverage * 0.375F > CFG.core.getProv(lProvincesWithDeficit_ALL.get(i)).getBalance_LastTurn()) {
                  lProvincesToDoSomething.add(lProvincesWithDeficit_ALL.get(i));
               }
            }

            this.abandonOrReleaseAsVassalProvinces(nCivID, lProvincesToDoSomething, true);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void sendUltimatumToPlayer() {
      if (GameCalendar.TURNID % GameValues.gvAiDiplomacy.DEMAND_VASSALIZATION_MODULO_TURN == GameValues.gvAiDiplomacy.DEMAND_VASSALIZATION_MODULO_TURN_CHECK_IF
         )
       {
         for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
            if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civsSize > 0
               && CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getPuppetOfCiv() == CFG.core.getPlayer(i).getCivId()
               && CFG.oR.nextInt(100) < GameValues.gvAiDiplomacy.DEMAND_VASSALIZATION_CHECK_CHANCE_100) {
               int bestID = 0;

               for (int a = 0; a < CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civsSize; a++) {
                  if (CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getNumOfProvs() > 0
                     && CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getPuppetOfCiv()
                        == CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID
                     && !CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).isAtWarC()
                     && !CFG.core
                        .getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID)
                        .civGD
                        .civPlans
                        .isPreparingForTheWar()
                     && CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(a).civID).getNumberOfUnits()
                        > CFG.core.getCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(bestID).civID).getNumberOfUnits()) {
                     bestID = a;
                  }
               }

               int fromCivID = CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).civNeighbors.civs.get(bestID).civID;
               if ((
                     CFG.core.getCiv(fromCivID).getAlliance() == 0
                        || CFG.core.getCiv(fromCivID).getAlliance() != CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance()
                  )
                  && fromCivID == CFG.core.getCiv(fromCivID).getPuppetOfCiv()
                  && !CFG.core.getCiv(fromCivID).isAtWarC()
                  && !CFG.core.getCiv(fromCivID).civGD.civPlans.isPreparingForTheWar()
                  && CFG.core.getCiv(fromCivID).getNumberOfUnits() >= CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumberOfUnits()
                  && CFG.core.getCiv(fromCivID).iBudget * GameValues.gvAiDiplomacy.DEMAND_VASSALIZATION_CIV_FROM_BUDGET_MODIFIER
                     > CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).iBudget) {
                  GameManager.decreaseRelation(fromCivID, CFG.core.getPlayer(i).getCivId(), GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MAX);
                  GameManager.decreaseRelation(fromCivID, CFG.core.getPlayer(i).getCivId(), GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MAX);
                  if (CFG.core.getCiv(fromCivID).getNumOfProvs() > 0) {
                     Ultimatum_GameData ultimatumGameData = new Ultimatum_GameData();
                     ultimatumGameData.demandVasalization = true;
                     GameManager.sendUltimatumFree(
                        CFG.core.getPlayer(i).getCivId(), fromCivID, ultimatumGameData, CFG.core.getCiv(fromCivID).getNumberOfUnits()
                     );
                  }
               }
            }
         }
      }
   }

   public final boolean abandonOrReleaseAsVassalProvinces(int nCivID, List<Integer> tProvinces, boolean canAbandon) {
      List<AI_ReleaseVassal> lCivsToRelease = new ArrayList<>();

      for (int i = tProvinces.size() - 1; i >= 0; i--) {
         for (int j = 0; j < CFG.core.getProv(tProvinces.get(i)).getCores().getCivsSize(); j++) {
            if (CFG.core.getCiv(CFG.core.getProv(tProvinces.get(i)).getCores().getCivID(j)).getNumOfProvs() == 0) {
               boolean addCiv = true;

               for (int k = lCivsToRelease.size() - 1; k >= 0; k--) {
                  if (lCivsToRelease.get(k).iCivID == CFG.core.getProv(tProvinces.get(i)).getCores().getCivID(j)) {
                     addCiv = false;
                     lCivsToRelease.get(k).addProvince(tProvinces.get(i));
                     break;
                  }
               }

               if (addCiv) {
                  lCivsToRelease.add(new AI_ReleaseVassal(CFG.core.getProv(tProvinces.get(i)).getCores().getCivID(j), tProvinces.get(i)));
               }
            }
         }
      }

      if (!lCivsToRelease.isEmpty()) {
         int nNewVassalID = this.abandonOrReleaseAsVassalProvinces_ReleaseVassal(lCivsToRelease, tProvinces, nCivID);
         if (nNewVassalID >= 0) {
            for (int i = tProvinces.size() - 1; i >= 0; i--) {
               if (CFG.core.getCiv(nNewVassalID).controlsProvince(tProvinces.get(i))) {
                  tProvinces.remove(i);
               }
            }

            return this.abandonOrReleaseAsVassalProvinces(nCivID, tProvinces, canAbandon);
         }
      }

      lCivsToRelease.clear();

      for (int i = tProvinces.size() - 1; i >= 0; i--) {
         for (int j = 0; j < CFG.core.getProv(tProvinces.get(i)).getNeighProvincesSize(); j++) {
            if (CFG.core.getProv(CFG.core.getProv(tProvinces.get(i)).getNeighProvinces(j)).getCivId() > 0
               && CFG.core.getProv(CFG.core.getProv(tProvinces.get(i)).getNeighProvinces(j)).getCivId() != nCivID) {
               boolean addCiv = true;

               for (int k = lCivsToRelease.size() - 1; k >= 0; k--) {
                  if (lCivsToRelease.get(k).iCivID == CFG.core.getProv(CFG.core.getProv(tProvinces.get(i)).getNeighProvinces(j)).getCivId()) {
                     addCiv = false;
                     lCivsToRelease.get(k).addProvince(tProvinces.get(i));
                     break;
                  }
               }

               if (addCiv) {
                  lCivsToRelease.add(
                     new AI_ReleaseVassal(CFG.core.getProv(CFG.core.getProv(tProvinces.get(i)).getNeighProvinces(j)).getCivId(), tProvinces.get(i))
                  );
               }
            }
         }

         for (int j = 0; j < CFG.core.getProv(tProvinces.get(i)).getCores().getCivsSize(); j++) {
            if (CFG.core.getProv(tProvinces.get(i)).getCores().getCivID(j) != nCivID) {
               boolean addCiv = true;

               for (int k = lCivsToRelease.size() - 1; k >= 0; k--) {
                  if (lCivsToRelease.get(k).iCivID == CFG.core.getProv(tProvinces.get(i)).getCores().getCivID(j)) {
                     addCiv = false;
                     if (!lCivsToRelease.get(k).haveProvince(tProvinces.get(i))) {
                        lCivsToRelease.get(k).addProvince(tProvinces.get(i));
                     }
                     break;
                  }
               }

               if (addCiv) {
                  lCivsToRelease.add(new AI_ReleaseVassal(CFG.core.getProv(tProvinces.get(i)).getCores().getCivID(j), tProvinces.get(i)));
               }
            }
         }
      }

      List<AI_ReleaseVassal> lAllies = new ArrayList<>();

      for (int i = lCivsToRelease.size() - 1; i >= 0; i--) {
         if (CFG.core.isAlly(nCivID, lCivsToRelease.get(i).iCivID)) {
            lAllies.add(lCivsToRelease.get(i));
         }
      }

      for (int j = lAllies.size() - 1; j >= 0; j--) {
         for (int i = CFG.core.getCiv(nCivID).getSentMessagesSize() - 1; i >= 0; i--) {
            if (CFG.core.getCiv(nCivID).getSentMessage(i).messageType == MessageType.TRADE_REQUEST_GIVE_PROVINCES
               && CFG.core.getCiv(nCivID).getSentMessage(i).iToCivID == lAllies.get(j).iCivID) {
               lAllies.remove(j);
            }
         }
      }

      while (!lAllies.isEmpty()) {
         int tBest = 0;

         for (int i = lAllies.size() - 1; i > 0; i--) {
            if (lAllies.get(tBest).lProvinces.size() < lAllies.get(i).lProvinces.size() || CFG.oR.nextInt(100) < 10) {
               tBest = i;
            }
         }

         TradeRequest_GameData nTD = new TradeRequest_GameData();

         for (int i = lAllies.get(tBest).lProvinces.size() - 1; i >= 0; i--) {
            nTD.listLEFT.lProvinces.add(lAllies.get(tBest).lProvinces.get(i));
         }

         boolean messageSent = GameManager.sendTradeRequest(lAllies.get(tBest).iCivID, nCivID, nTD);
         if (!messageSent) {
            break;
         }

         CFG.core.getCiv(nCivID).civGD.sentMessages.add(new Civilization_SentMessages(lAllies.get(tBest).iCivID, MessageType.TRADE_REQUEST_GIVE_PROVINCES));
         CFG.core.getCiv(lAllies.get(tBest).iCivID).civGD.sentMessages.add(new Civilization_SentMessages(nCivID, MessageType.TRADE_REQUEST_GIVE_PROVINCES));

         for (int j = nTD.listLEFT.lProvinces.size() - 1; j >= 0; j--) {
            for (int i = tProvinces.size() - 1; i >= 0; i--) {
               if (tProvinces.get(i).equals(nTD.listLEFT.lProvinces.get(j))) {
                  tProvinces.remove(i);
                  break;
               }
            }
         }

         for (int i = lAllies.size() - 1; i >= 0; i--) {
            if (i != tBest) {
               for (int j = lAllies.get(tBest).lProvinces.size() - 1; j >= 0; j--) {
                  lAllies.get(i).removeProvinceID(lAllies.get(tBest).lProvinces.get(j));
               }
            }
         }

         lAllies.remove(tBest);

         for (int i = lAllies.size() - 1; i >= 0; i--) {
            if (lAllies.get(i).lProvinces.size() == 0) {
               lAllies.remove(i);
            }
         }
      }

      for (int i = tProvinces.size() - 1; i >= 0; i--) {
         CFG.gameAction.abandonProvince(tProvinces.get(i), nCivID);
      }

      return true;
   }

   public final int abandonOrReleaseAsVassalProvinces_ReleaseVassal(List<AI_ReleaseVassal> lCivsToRelease, List<Integer> tProvinces, int nCivID) {
      int tBest = 0;

      for (int i = lCivsToRelease.size() - 1; i > 0; i--) {
         if (lCivsToRelease.get(tBest).lProvinces.size() < lCivsToRelease.get(i).lProvinces.size()) {
            tBest = i;
         } else if (lCivsToRelease.get(tBest).lProvinces.size() == lCivsToRelease.get(i).lProvinces.size() && CFG.oR.nextInt(100) < 50) {
            tBest = i;
         }
      }

      for (int i = tProvinces.size() - 1; i >= 0; i--) {
         CFG.core.getProv(tProvinces.get(i)).wasInProv = true;
      }

      for (int i = lCivsToRelease.get(tBest).lProvinces.size() - 1; i >= 0; i--) {
         CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).wasInProv = false;
      }

      for (int i = 0; i < lCivsToRelease.get(tBest).lProvinces.size(); i++) {
         for (int j = 0; j < CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighProvincesSize(); j++) {
            if (CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighProvinces(j)).wasInProv) {
               boolean canBeAdded = true;

               for (int o = lCivsToRelease.size() - 1; o >= 0; o--) {
                  if (CFG.core
                     .getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighProvinces(j))
                     .getCores()
                     .getHaveACore(lCivsToRelease.get(o).iCivID)) {
                     canBeAdded = false;
                     break;
                  }
               }

               for (int m = 0;
                  m < CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighProvinces(j)).getNeighProvincesSize();
                  m++
               ) {
                  for (int u = lCivsToRelease.size() - 1; u >= 0; u--) {
                     if (u != tBest
                        && lCivsToRelease.get(u)
                           .haveProvince(
                              CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighProvinces(j)).getNeighProvinces(m)
                           )) {
                        canBeAdded = false;
                        break;
                     }
                  }
               }

               if (canBeAdded) {
                  lCivsToRelease.get(tBest).addProvince(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighProvinces(j));
                  CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighProvinces(j)).wasInProv = false;
               }
            }
         }

         for (int j = 0; j < CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvincesSize(); j++) {
            for (int k = 0;
               k < CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvinces(j)).getNeighProvincesSize();
               k++
            ) {
               if (!CFG.core
                     .getProv(CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvinces(j)).getNeighProvinces(k))
                     .getSeaProv()
                  && CFG.core
                     .getProv(CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvinces(j)).getNeighProvinces(k))
                     .wasInProv) {
                  boolean canBeAdded = true;

                  for (int o = lCivsToRelease.size() - 1; o >= 0; o--) {
                     if (CFG.core
                        .getProv(CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvinces(j)).getNeighProvinces(k))
                        .getCores()
                        .getHaveACore(lCivsToRelease.get(o).iCivID)) {
                        canBeAdded = false;
                        break;
                     }
                  }

                  for (int m = 0;
                     m
                        < CFG.core
                           .getProv(
                              CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvinces(j)).getNeighProvinces(k)
                           )
                           .getNeighProvincesSize();
                     m++
                  ) {
                     for (int u = lCivsToRelease.size() - 1; u >= 0; u--) {
                        if (u != tBest
                           && lCivsToRelease.get(u)
                              .haveProvince(
                                 CFG.core
                                    .getProv(
                                       CFG.core
                                          .getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvinces(j))
                                          .getNeighProvinces(k)
                                    )
                                    .getNeighProvinces(m)
                              )) {
                           canBeAdded = false;
                           break;
                        }
                     }
                  }

                  if (canBeAdded) {
                     lCivsToRelease.get(tBest)
                        .addProvince(
                           CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvinces(j)).getNeighProvinces(k)
                        );
                     CFG.core
                        .getProv(CFG.core.getProv(CFG.core.getProv(lCivsToRelease.get(tBest).lProvinces.get(i)).getNeighSeaProvinces(j)).getNeighProvinces(k))
                        .wasInProv = false;
                  }
               }
            }
         }
      }

      this.clearWas(tProvinces);
      return CFG.core.releaseVassal(CFG.core.getCiv(lCivsToRelease.get(tBest).iCivID).getCivTag(), lCivsToRelease.get(tBest).lProvinces, -1, nCivID, true);
   }

   public final void clearWas(List<Integer> was) {
      for (int i = was.size() - 1; i >= 0; i--) {
         CFG.core.getProv(was.get(i)).wasInProv = false;
      }
   }

   public final void clearWas() {
      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         CFG.core.getProv(i).wasInProv = false;
      }
   }

   public final float armyOverBudget_Disband_AtWar(int nCivID) {
      return 0.9F
         - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getMin_Goods(nCivID)
         - CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(nCivID).getIdeology(), nCivID);
   }

   public void armyOverBudget_Disband(int nCivID) {
      if (CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_DISBAND) {
         boolean atWar = false;
         if ((CFG.core.getCiv(nCivID).isAtWarC() || CFG.core.getCiv(nCivID).civGD.civPlans.isPreparingForTheWar())
            && CFG.core.getCiv(nCivID).iBudget > 0
            && CFG.core.getCiv(nCivID).getGold() + CFG.core.getCiv(nCivID).iBudget * 3 > 0L) {
            atWar = true;
            return;
         }

         List<AI_ArmyUpkeep> armyUpkeep = new ArrayList<>();
         int spendingsOnArmy = (int)(
            CFG.core.getCiv(nCivID).iBudget * (atWar ? this.armyOverBudget_Disband_AtWar(nCivID) : this.getMinMilitarySpending(nCivID))
         );
         int budgetForArmyisOver = (int)Math.abs(
            CFG.core.getCiv(nCivID).iBudget * (atWar ? this.armyOverBudget_Disband_AtWar(nCivID) : this.getMinMilitarySpending(nCivID))
               - CFG.core.getCiv(nCivID).iBudget * CFG.core.getCiv(nCivID).iMilitaryUpkeep_PERC
         );
         if (CFG.core.getCiv(nCivID).iMilitaryUpkeep_Total > spendingsOnArmy) {
            for (int i = 0; i < CFG.core.getCiv(nCivID).armiesPositionSize; i++) {
               armyUpkeep.add(new AI_ArmyUpkeep(nCivID, CFG.core.getCiv(nCivID).armiesPosition.get(i)));
            }

            List<AI_ArmyUpkeep> armiesOver = new ArrayList<>();

            for (int i = armyUpkeep.size() - 1; i >= 0; i--) {
               if (armyUpkeep.get(i).iCost >= budgetForArmyisOver) {
                  armiesOver.add(armyUpkeep.get(i));
               }
            }

            if (armiesOver.size() > 0) {
               int tBestID = 0;

               for (int i = tBestID + 1; i < armiesOver.size(); i++) {
                  if (CFG.core.getProv(armiesOver.get(tBestID).iProvinceID).getDangerLvl() > CFG.core.getProv(armiesOver.get(i).iProvinceID).getDangerLvl()) {
                     tBestID = i;
                  }
               }

               float costPerUnit = CFG.gameUpdate.getMilitaryUpkeepP(armiesOver.get(tBestID).iProvinceID, 1000, nCivID) / 1000.0F * 1.05F;
               int maxDisbandArmy = CFG.core.getProv(armiesOver.get(tBestID).iProvinceID).getArmyCivID1(nCivID);
               if (maxDisbandArmy > 0) {
                  CFG.gameAction
                     .disbandArmy(armiesOver.get(tBestID).iProvinceID, (int)Math.min(Math.ceil(budgetForArmyisOver / costPerUnit), maxDisbandArmy), nCivID);
               }
            } else {
               armiesOver.clear();

               for (int i = armyUpkeep.size() - 1; i >= 0; i--) {
                  if (CFG.core.getProv(armyUpkeep.get(i).iProvinceID).getDangerLvl() == 0) {
                     armiesOver.add(armyUpkeep.get(i));
                  }
               }

               if (armiesOver.size() > 0) {
                  int tTotalCost = 0;

                  for (int i = armiesOver.size() - 1; i >= 0; i--) {
                     tTotalCost += armiesOver.get(i).iCost;
                  }

                  if (tTotalCost >= budgetForArmyisOver) {
                     while (
                        CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_DISBAND
                           && armiesOver.size() > 0
                     ) {
                        if (budgetForArmyisOver <= 0) {
                           return;
                        }

                        int tBest = 0;

                        for (int i = armiesOver.size() - 1; i > 0; i--) {
                           if (armiesOver.get(tBest).iCost < armiesOver.get(i).iCost) {
                              tBest = i;
                           }
                        }

                        float costPerUnit = CFG.gameUpdate.getMilitaryUpkeepP(armiesOver.get(tBest).iProvinceID, 1000, nCivID) / 1000.0F * 1.05F;
                        CFG.gameAction.disbandArmy(armiesOver.get(tBest).iProvinceID, (int)Math.ceil(budgetForArmyisOver / costPerUnit), nCivID);
                        budgetForArmyisOver -= armiesOver.get(tBest).iCost;
                        armiesOver.remove(tBest);
                     }
                  }
               }

               while (
                  CFG.core.getCiv(nCivID).getMovemPoints() >= CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).COST_OF_DISBAND
                     && armyUpkeep.size() > 0
               ) {
                  if (budgetForArmyisOver <= 0) {
                     return;
                  }

                  int tBest = 0;

                  for (int i = armyUpkeep.size() - 1; i > 0; i--) {
                     if (armyUpkeep.get(tBest).iCost < armyUpkeep.get(i).iCost) {
                        tBest = i;
                     }
                  }

                  float costPerUnit = CFG.gameUpdate.getMilitaryUpkeepP(armyUpkeep.get(tBest).iProvinceID, 1000, nCivID) / 1000.0F * 1.05F;
                  CFG.gameAction.disbandArmy(armyUpkeep.get(tBest).iProvinceID, (int)Math.ceil(budgetForArmyisOver / costPerUnit), nCivID);
                  budgetForArmyisOver -= armyUpkeep.get(tBest).iCost;
                  armyUpkeep.remove(tBest);
               }
            }
         }
      }
   }

   public final void useTechnologyPoints(int nCivID) {
      if (CFG.core.getCiv(nCivID).civGD.techPoints.getPointsLeft(nCivID) > 0) {
         List<AI_Skills> nSkills = new ArrayList<>();
         nSkills.add(new AI_Skills_Movement(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_MOVEMENT, GameValues.gvTechnology.MAX_POINTS_MOVEMENT));
         nSkills.add(new AI_Skills(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_POP_GROWTH, GameValues.gvTechnology.MAX_POINTS_POP_GROWTH));
         nSkills.add(new AI_Skills_Eco(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_ECONOMY_GROWTH, GameValues.gvTechnology.MAX_POINTS_ECONOMY_GROWTH));
         nSkills.add(
            new AI_Skills_Taxation(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_INCOME_TAXATION, GameValues.gvTechnology.MAX_POINTS_INCOME_TAXATION)
         );
         nSkills.add(
            new AI_Skills_Production(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_INCOME_PRODUCTION, GameValues.gvTechnology.MAX_POINTS_INCOME_PRODUCTION)
         );
         nSkills.add(
            new AI_Skills_Administration(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_ADMINISTRATION, GameValues.gvTechnology.MAX_POINTS_ADMINISTRATION)
         );
         nSkills.add(
            new AI_Skills_Military(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_MILITARY_UPKEEP, GameValues.gvTechnology.MAX_POINTS_MILITARY_UPKEEP)
         );
         nSkills.add(new AI_Skills_Assimilate(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_ASSIMILATE, GameValues.gvTechnology.MAX_POINTS_ASSIMILATE));
         nSkills.add(new AI_Skills_Research(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_RESEARCH, GameValues.gvTechnology.MAX_POINTS_RESEARCH));
         nSkills.add(new AI_Skills_Recruitable(CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_RECRUITABLE, GameValues.gvTechnology.MAX_POINTS_RECRUITABLE));
         int pointsToUse = CFG.core.getCiv(nCivID).civGD.techPoints.getPointsLeft(nCivID);
         int nSkillsSize = nSkills.size();
         if (!CFG.core.getCiv(nCivID).civGD.coloniesFounded.isEmpty()
            && CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_COLONIZATION < GameValues.gvTechnology.MAX_POINTS_COLONIZATION
            && CFG.core.getCiv(nCivID).civGD.techPoints.POINTS_COLONIZATION < CFG.core.getCiv(nCivID).civGD.coloniesFounded.size()) {
            SkillsManager.add_Colonization(nCivID);
            pointsToUse--;
         }

         while (pointsToUse-- > 0) {
            int tBestID = 0;

            for (int i = tBestID + 1; i < nSkillsSize; i++) {
               if (nSkills.get(tBestID).getScore(nCivID) < nSkills.get(i).getScore(nCivID)) {
                  tBestID = i;
               }
            }

            nSkills.get(tBestID).addPoint_CivID(nCivID);
         }
      }
   }

   public final void updateLibertyDesire(int nCivID) {
      if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID) {
         if (!CFG.VASSALS_CAN_DECLARE_INDEPENDENCE) {
            CFG.core.getCiv(nCivID).setVassalLibertyDesire(0.0F);
            return;
         }

         boolean updateLiberity = true;
         Civilization civ = CFG.core.getCiv(nCivID);

         try {
            if (civ.getNumOfProvs() > CFG.core.getCiv(civ.getPuppetOfCiv()).getNumOfProvs() * GameValues.gvVassalLiberty.PROVINCE_RATIO_THRESHOLD) {
               civ.setVassalLibertyDesire(
                  civ.getVassalLibertyDesire()
                     + (
                           GameValues.gvVassalLiberty.BASE_PROVINCE_LIBERTY_INCREASE
                              + CFG.oR.nextInt(GameValues.gvVassalLiberty.RANDOM_PROVINCE_LIBERTY_MAX_1000) / 1000.0F
                        )
                        * (
                           (float)civ.getNumOfProvs()
                              / CFG.core.getCiv(civ.getPuppetOfCiv()).getNumOfProvs()
                              * GameValues.gvVassalLiberty.PROVINCE_RATIO_MULTIPLIER
                        )
                        * GameValues.gvUpdate.AI_TURN_ESSENTIALS_2
               );
               updateLiberity = false;
            }
         } catch (Exception var7) {
         }

         try {
            if (CFG.core.getCiv(civ.getPuppetOfCiv()).getVassal_Tribute(nCivID)
               > GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX * civ.LIBERTY_ACCEPTABLE_TRIBUTE) {
               civ.setVassalLibertyDesire(
                  civ.getVassalLibertyDesire()
                     + (
                           civ.getVassalLibertyDesire() * GameValues.gvVassalLiberty.BASE_LIBERTY_HIGH_MULTIPLIER_PERC
                              + (
                                    GameValues.gvVassalLiberty.BASE_TRIBUTE_HIGH_LIBERTY_INCREASE
                                       + CFG.oR.nextInt(GameValues.gvVassalLiberty.RANDOM_TRIBUTE_HIGH_LIBERTY_100) / 100.0F
                                 )
                                 * (
                                    (float)CFG.core.getCiv(civ.getPuppetOfCiv()).getVassal_Tribute(nCivID)
                                       / GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX
                                 )
                        )
                        * GameValues.gvUpdate.AI_TURN_ESSENTIALS_2
               );
               updateLiberity = false;
            } else if (CFG.core.getCiv(civ.getPuppetOfCiv()).getVassal_Tribute(nCivID)
               < GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX
                  * civ.LIBERTY_ACCEPTABLE_TRIBUTE
                  * GameValues.gvVassalLiberty.TRIBUTE_LOW_THRESHOLD_MULTIPLIER) {
               civ.setVassalLibertyDesire(
                  civ.getVassalLibertyDesire()
                     - (
                           GameValues.gvVassalLiberty.BASE_TRIBUTE_LOW_LIBERTY_DECREASE
                              + CFG.oR.nextInt(GameValues.gvVassalLiberty.RANDOM_TRIBUTE_LOW_LIBERTY_DECREASE_100) / 100.0F
                        )
                        * (
                           1.0F
                              - (float)CFG.core.getCiv(civ.getPuppetOfCiv()).getVassal_Tribute(nCivID) / GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX
                        )
                        * GameValues.gvUpdate.AI_TURN_ESSENTIALS_2
               );
            }
         } catch (Exception var6) {
         }

         try {
            if (CFG.core.getCivRelationOfCivB(nCivID, civ.getPuppetOfCiv()) < GameValues.gvVassalLiberty.RELATION_NEGATIVE_THRESHOLD) {
               civ.setVassalLibertyDesire(
                  civ.getVassalLibertyDesire()
                     + GameValues.gvVassalLiberty.BASE_RELATION_LIBERTY_LOW_INCREASE
                        * Math.abs(CFG.core.getCivRelationOfCivB(nCivID, civ.getPuppetOfCiv()) / 100.0F)
                        * GameValues.gvUpdate.AI_TURN_ESSENTIALS_2
               );
               updateLiberity = false;
            }
         } catch (Exception var5) {
         }

         if (updateLiberity) {
            civ.setVassalLibertyDesire(
               civ.getVassalLibertyDesire()
                  - civ.getVassalLibertyDesire() * GameValues.gvVassalLiberty.PASSIVE_LIBERTY_DECAY_PERC * GameValues.gvUpdate.AI_TURN_ESSENTIALS_2
            );
         }

         if (civ.getVassalLibertyDesire() > civ.LIBERTY_DECLARATION) {
            GameManager.declarationOfIndependenceByVassal(civ.getPuppetOfCiv(), nCivID);
         }
      }
   }

   public static float getLibertyDesireChange_JustInfo(int nCivID) {
      if (CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID) {
         float out = 0.0F;
         boolean updateLiberity = true;
         Civilization civ = CFG.core.getCiv(nCivID);

         try {
            if (civ.getNumOfProvs() > CFG.core.getCiv(civ.getPuppetOfCiv()).getNumOfProvs() * GameValues.gvVassalLiberty.PROVINCE_RATIO_THRESHOLD) {
               out += (
                     GameValues.gvVassalLiberty.BASE_PROVINCE_LIBERTY_INCREASE
                        + GameValues.gvVassalLiberty.RANDOM_PROVINCE_LIBERTY_MAX_1000
                           * GameValues.gvVassalLiberty.LIBERTY_CHANGE_JUST_INFO_RANDOM_MODIFIER
                           / 1000.0F
                  )
                  * ((float)civ.getNumOfProvs() / CFG.core.getCiv(civ.getPuppetOfCiv()).getNumOfProvs() * GameValues.gvVassalLiberty.PROVINCE_RATIO_MULTIPLIER);
               updateLiberity = false;
            }
         } catch (Exception var7) {
         }

         try {
            if (CFG.core.getCiv(civ.getPuppetOfCiv()).getVassal_Tribute(nCivID)
               > GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX * civ.LIBERTY_ACCEPTABLE_TRIBUTE) {
               out += civ.getVassalLibertyDesire() * GameValues.gvVassalLiberty.BASE_LIBERTY_HIGH_MULTIPLIER_PERC
                  + (
                        GameValues.gvVassalLiberty.BASE_TRIBUTE_HIGH_LIBERTY_INCREASE
                           + GameValues.gvVassalLiberty.RANDOM_TRIBUTE_HIGH_LIBERTY_100
                              * GameValues.gvVassalLiberty.LIBERTY_CHANGE_JUST_INFO_RANDOM_MODIFIER
                              / 100.0F
                     )
                     * ((float)CFG.core.getCiv(civ.getPuppetOfCiv()).getVassal_Tribute(nCivID) / GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX);
               updateLiberity = false;
            } else if (CFG.core.getCiv(civ.getPuppetOfCiv()).getVassal_Tribute(nCivID)
               < GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX
                  * civ.LIBERTY_ACCEPTABLE_TRIBUTE
                  * GameValues.gvVassalLiberty.TRIBUTE_LOW_THRESHOLD_MULTIPLIER) {
               out -= (
                     GameValues.gvVassalLiberty.BASE_TRIBUTE_LOW_LIBERTY_DECREASE
                        + GameValues.gvVassalLiberty.RANDOM_TRIBUTE_LOW_LIBERTY_DECREASE_100
                           * GameValues.gvVassalLiberty.LIBERTY_CHANGE_JUST_INFO_RANDOM_MODIFIER
                           / 100.0F
                  )
                  * (1.0F - (float)CFG.core.getCiv(civ.getPuppetOfCiv()).getVassal_Tribute(nCivID) / GameValues.gvVassal.PERCENTAGE_OF_INCOME_FOR_LORD_MAX);
            }
         } catch (Exception var6) {
         }

         try {
            if (CFG.core.getCivRelationOfCivB(nCivID, civ.getPuppetOfCiv()) < GameValues.gvVassalLiberty.RELATION_NEGATIVE_THRESHOLD) {
               out += GameValues.gvVassalLiberty.BASE_RELATION_LIBERTY_LOW_INCREASE
                  * Math.abs(CFG.core.getCivRelationOfCivB(nCivID, civ.getPuppetOfCiv()) / 100.0F);
               updateLiberity = false;
            }
         } catch (Exception var5) {
         }

         if (updateLiberity) {
            out -= civ.getVassalLibertyDesire() * GameValues.gvVassalLiberty.PASSIVE_LIBERTY_DECAY_PERC;
         }

         return out;
      } else {
         return 0.0F;
      }
   }

   public final void investForeign(int civID) {
      try {
         if (!CFG.core.getCiv(civID).isAtWarC()
            && !CFG.core.getCiv(civID).civGD.civPlans.isPreparingForTheWar()
            && CFG.core.getCiv(civID).getGold() > GameValues.gvAiInvest.INVEST_FOREIGN_MIN_GOLD
            && CFG.oR.nextInt(1000) < GameValues.gvAiInvest.INVEST_FOREIGN_RAND_CHANCE_1000) {
            int randValue = CFG.oR.nextInt(100);
            if (randValue < GameValues.gvAiInvest.INVEST_FOREIGN_FRIENDLY_CIV) {
               if (CFG.core.getCiv(civID).getFriendlyCivsSize() > 0) {
                  int randFriendly = CFG.oR.nextInt(CFG.core.getCiv(civID).getFriendlyCivsSize());
                  if (CFG.core.getCiv(CFG.core.getCiv(civID).getFriendlyCiv(randFriendly).iCivID).getNumOfProvs() > 0) {
                     int randProvince = CFG.core
                        .getCiv(CFG.core.getCiv(civID).getFriendlyCiv(randFriendly).iCivID)
                        .getProvID(CFG.oR.nextInt(CFG.core.getCiv(CFG.core.getCiv(civID).getFriendlyCiv(randFriendly).iCivID).getNumOfProvs()));
                     if (!CFG.core.getProv(randProvince).getSeaProv()
                        && CFG.core.getProv(randProvince).getWastelandLvl() < 0
                        && CFG.core.getProv(randProvince).getCivId() != civID
                        && CFG.core.getProv(randProvince).getCivId() > 0) {
                        int maxInvestGold = (int)Math.max(
                           0L, Math.min(CFG.core.getCiv(civID).getGold(), GameManager.invest_MaxEconomy_Gold(randProvince, civID))
                        );
                        if (maxInvestGold > 0) {
                           GameManager.investForeignEconomy(
                              civID,
                              randProvince,
                              (int)(
                                 maxInvestGold * GameValues.gvAiInvest.INVEST_FOREIGN_MAX_GOLD_MIN
                                    + CFG.oR.nextInt((int)Math.max(1.0, Math.ceil(maxInvestGold * GameValues.gvAiInvest.INVEST_FOREIGN_MAX_GOLD_RAND)))
                              )
                           );
                        }
                     }
                  }
               }
            } else if (randValue < GameValues.gvAiInvest.INVEST_FOREIGN_NEIGHBOURING_CIV) {
               if (CFG.core.getCiv(civID).civNeighbors.civsSize > 0) {
                  List<Integer> possibleCivs = new ArrayList<>();

                  for (int i = 0; i < CFG.core.getCiv(civID).civNeighbors.civsSize; i++) {
                     if (CFG.core.getCiv(civID).getRelationD(CFG.core.getCiv(civID).civNeighbors.civs.get(i).civID)
                           >= GameValues.gvAiInvest.INVEST_FOREIGN_MIN_RELATION
                        && !CFG.core.getCiv(civID).areSanctionsAdded(civID, CFG.core.getCiv(civID).civNeighbors.civs.get(i).civID)
                        && !CFG.core
                           .getCiv(CFG.core.getCiv(civID).civNeighbors.civs.get(i).civID)
                           .areSanctionsAdded(CFG.core.getCiv(civID).civNeighbors.civs.get(i).civID, civID)) {
                        possibleCivs.add(CFG.core.getCiv(civID).civNeighbors.civs.get(i).civID);
                     }
                  }

                  if (!possibleCivs.isEmpty()) {
                     int randCiv = CFG.oR.nextInt(possibleCivs.size());
                     if (CFG.core.getCiv(possibleCivs.get(randCiv)).getNumOfProvs() > 0) {
                        int randProvince = CFG.core
                           .getCiv(possibleCivs.get(randCiv))
                           .getProvID(CFG.oR.nextInt(CFG.core.getCiv(possibleCivs.get(randCiv)).getNumOfProvs()));
                        if (!CFG.core.getProv(randProvince).getSeaProv()
                           && CFG.core.getProv(randProvince).getWastelandLvl() < 0
                           && CFG.core.getProv(randProvince).getCivId() != civID
                           && CFG.core.getProv(randProvince).getCivId() > 0) {
                           int maxInvestGold = (int)Math.max(
                              0L, Math.min(CFG.core.getCiv(civID).getGold(), GameManager.invest_MaxEconomy_Gold(randProvince, civID))
                           );
                           if (maxInvestGold > 0) {
                              GameManager.investForeignEconomy(
                                 civID,
                                 randProvince,
                                 (int)(
                                    maxInvestGold * GameValues.gvAiInvest.INVEST_FOREIGN_MAX_GOLD_MIN
                                       + CFG.oR.nextInt((int)Math.max(1.0, Math.ceil(maxInvestGold * GameValues.gvAiInvest.INVEST_FOREIGN_MAX_GOLD_RAND)))
                                 )
                              );
                           }
                        }
                     }
                  }

                  possibleCivs.clear();
               }
            } else {
               int randProvince = CFG.oR.nextInt(CFG.core.getProvinSize());
               if (!CFG.core.getProv(randProvince).getSeaProv()
                  && CFG.core.getProv(randProvince).getWastelandLvl() < 0
                  && CFG.core.getProv(randProvince).getCivId() != civID
                  && CFG.core.getProv(randProvince).getCivId() > 0) {
                  int maxInvestGold = (int)Math.max(0L, Math.min(CFG.core.getCiv(civID).getGold(), GameManager.invest_MaxEconomy_Gold(randProvince, civID)));
                  if (maxInvestGold > 0) {
                     GameManager.investForeignEconomy(
                        civID,
                        randProvince,
                        (int)(
                           maxInvestGold * GameValues.gvAiInvest.INVEST_FOREIGN_MAX_GOLD_MIN
                              + CFG.oR.nextInt((int)Math.max(1.0, Math.ceil(maxInvestGold * GameValues.gvAiInvest.INVEST_FOREIGN_MAX_GOLD_RAND)))
                        )
                     );
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static boolean unionResponseAI(int fromCivID, int nCivID) {
      if (CFG.core.getCiv(fromCivID).civGD.numOfUnions >= GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
         && CFG.core.getCiv(nCivID).civGD.numOfUnions >= GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS) {
         return false;
      }

      if (CFG.core.getCiv(fromCivID).getCivDiploGD().getIsEmbassyClosed(nCivID)) {
         return false;
      }

      if (CFG.core.getCiv(nCivID).civGD.civPlans.isPreparingForTheWar(fromCivID)) {
         return false;
      }

      if (CFG.core.getCiv(nCivID).iLeague < GameValues.gvAiDiplomacy.UNION_MIN_LEAGUE
         && CFG.core.getCiv(fromCivID).iLeague < GameValues.gvAiDiplomacy.UNION_MIN_LEAGUE) {
         return false;
      }

      if (!CFG.core.isAlly(fromCivID, nCivID)) {
         if (CFG.core.getCiv(fromCivID).civGD.numOfUnions == 0 && CFG.core.getCiv(nCivID).civGD.numOfUnions == 0) {
            return CFG.core.getCiv(nCivID).getRelationD(fromCivID) > GameValues.gvAiDiplomacy.UNION_MIN_RELATION
               && CFG.core.getCiv(fromCivID).getNumOfProvs()
                  >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_NUM_OF_PROVINCES_MODIFIER;
         } else if (CFG.core.getCiv(nCivID).getNumOfProvs() <= GameValues.gvAiDiplomacy.UNION_SECOND_UNION_MAX_PROVINCES) {
            return CFG.core.getCiv(fromCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
                  && CFG.core.getCiv(nCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
               ? CFG.core.getCiv(nCivID).getRelationD(fromCivID) > GameValues.gvAiDiplomacy.UNION_ALLY_MIN_RELATION
                  && CFG.core.getCiv(fromCivID).getNumOfProvs()
                     >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_ALLY_NUM_OF_PROVINCES_MODIFIER
               : false;
         } else {
            return !(CFG.core.getCiv(nCivID).getRelationD(fromCivID) > GameValues.gvAiDiplomacy.UNION_MIN_RELATION)
                  || !(
                     CFG.core.getCiv(fromCivID).getNumOfProvs()
                        >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_NUM_OF_PROVINCES_MODIFIER
                  )
               ? false
               : CFG.core.getCiv(fromCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
                  && CFG.core.getCiv(nCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS;
         }
      } else if (CFG.core.getCiv(fromCivID).civGD.numOfUnions == 0 && CFG.core.getCiv(nCivID).civGD.numOfUnions == 0) {
         boolean sameRivals = false;

         for (int a = 0; a < CFG.core.getCiv(nCivID).getHatedCivsSize(); a++) {
            for (int b = 0; b < CFG.core.getCiv(fromCivID).getHatedCivsSize(); b++) {
               if (CFG.core.getCiv(fromCivID).isHatedCiv(CFG.core.getCiv(nCivID).getHatedCiv(a).iCivID)) {
                  sameRivals = true;
                  break;
               }
            }

            if (sameRivals) {
               break;
            }
         }

         if (sameRivals) {
            return true;
         } else {
            return !(CFG.core.getCiv(nCivID).getRelationD(fromCivID) > GameValues.gvAiDiplomacy.UNION_ALLY_MIN_RELATION)
                  || !(
                     CFG.core.getCiv(fromCivID).getNumOfProvs()
                        >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_ALLY_NUM_OF_PROVINCES_MODIFIER
                  )
               ? false
               : CFG.core.getCiv(fromCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
                  && CFG.core.getCiv(nCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS;
         }
      } else if (CFG.core.getCiv(nCivID).getNumOfProvs() <= GameValues.gvAiDiplomacy.UNION_SECOND_UNION_MAX_PROVINCES) {
         return CFG.core.getCiv(fromCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
               && CFG.core.getCiv(nCivID).civGD.numOfUnions < GameValues.gvAiDiplomacy.UNION_MAX_NUM_OF_UNIONS
            ? CFG.core.getCiv(nCivID).getRelationD(fromCivID) > GameValues.gvAiDiplomacy.UNION_ALLY_MIN_RELATION
               && CFG.core.getCiv(fromCivID).getNumOfProvs()
                  >= CFG.core.getCiv(nCivID).getNumOfProvs() * GameValues.gvAiDiplomacy.UNION_ALLY_NUM_OF_PROVINCES_MODIFIER
            : false;
      } else {
         return false;
      }
   }

   public static boolean offerVassalization_AIResponse(int fromCivID, int toCivID) {
      return CFG.core.getCiv(toCivID).iBudget
               * (
                  GameValues.gvAiDiplomacy.OFFER_VASSALIZATION_BUDGET_RATIO_TO_ACCEPT
                     + CFG.core.getCiv(fromCivID).civGD.iVassalsSize * GameValues.gvAiDiplomacy.OFFER_VASSALIZATION_BUDGET_RATIO_TO_ACCEPT_EXTRA_PER_VASSAL
               )
            < CFG.core.getCiv(fromCivID).iBudget
         && !CFG.core.getCiv(toCivID).isHatedCiv(fromCivID)
         && CFG.core.getCiv(toCivID).getRelationD(fromCivID) >= GameValues.gvAiDiplomacy.OFFER_VASSALIZATION_MIN_RELATION;
   }

   public static float offerVassalization_BudgetToAccept(int byCivID) {
      return GameValues.gvAiDiplomacy.OFFER_VASSALIZATION_BUDGET_RATIO_TO_ACCEPT
         + CFG.core.getCiv(byCivID).civGD.iVassalsSize * GameValues.gvAiDiplomacy.OFFER_VASSALIZATION_BUDGET_RATIO_TO_ACCEPT_EXTRA_PER_VASSAL;
   }

   public static int tradeDealAI_ResponseInfo(TradeRequest_GameData tradeRequest, int fromCivID, int nCivID) {
      if (CFG.SANDBOX_MODE) {
         return 2;
      }

      Civilization civ = CFG.core.getCiv(nCivID);
      if (tradeRequest.listRight.iDeclareWarOnCivID > 0) {
         if (tradeRequest.listLEFT.iGold == GameValues.gvTrade.DECLARE_WAR_MAGIC_NUM_ALWAYS_ACCEPT) {
            return 2;
         }

         if (civ.isHatedCiv(fromCivID)) {
            return -1;
         }

         if (civ.isFriendlyCiv(tradeRequest.listRight.iDeclareWarOnCivID) >= 0) {
            return -1;
         }

         if ((float)civ.countPop() * GameValues.gvTrade.DECLARE_WAR_CIV_POP_MODIFIER
            < (float)CFG.core.getCiv(tradeRequest.listRight.iDeclareWarOnCivID).countPop()) {
            return -1;
         }

         if (tradeRequest.listLEFT.iGold == GameValues.gvTrade.DECLARE_WAR_MAGIC_NUM_ALWAYS_ACCEPT) {
            return 2;
         }

         if (tradeRequest.listRight.iGold > 0) {
            return -1;
         }

         int civIncome = Math.max(
            CFG.core.getCiv(nCivID).incomeTaxation + CFG.core.getCiv(nCivID).incomeProduction,
            CFG.core.getCiv(tradeRequest.listRight.iDeclareWarOnCivID).incomeTaxation
               + CFG.core.getCiv(tradeRequest.listRight.iDeclareWarOnCivID).incomeProduction
         );
         civIncome += (int)Math.max(
            1.0F, CFG.core.getCiv(tradeRequest.listRight.iDeclareWarOnCivID).getNumberOfUnits() * GameValues.gvTrade.DECLARE_WAR_CIV_GOLD_PER_ENEMY_UNIT
         );
         civIncome = (int)(civIncome * GameValues.gvTrade.DECLARE_WAR_CIV_INCOME_MULTIPLIER);
         if (tradeRequest.listLEFT.iGold >= civIncome) {
            return 2;
         }

         if (tradeRequest.listLEFT.lProvinces.isEmpty()) {
            return -1;
         }

         long totalGold = tradeRequest.listLEFT.iGold;

         for (int a = 0; a < tradeRequest.listLEFT.lProvinces.size(); a++) {
            totalGold = (long)(
               (float)totalGold
                  + Math.max(
                     GameValues.gvTrade.AI_TRADE_PROVINCE_MIN_COST,
                     CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(a)).incomeTaxation * GameValues.gvTrade.AI_TRADE_PROVINCE_INCOME_TAXATION_WEIGHT
                        + CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(a)).incomeProduction
                           * GameValues.gvTrade.AI_TRADE_PROVINCE_INCOME_PRODUCTION_WEIGHT
                  )
            );
         }

         return totalGold >= civIncome ? 2 : -1;
      } else if (tradeRequest.listRight.iFormCoalitionAgainst <= 0 && tradeRequest.listLEFT.iFormCoalitionAgainst <= 0) {
         if (tradeRequest.listRight.lProvinces.size() > 0) {
            if ((float)tradeRequest.listRight.lProvinces.size() / civ.getNumOfProvs() > GameValues.gvTrade.AI_TRADE_MAX_PROVINCE_SHARE_TO_ACCEPT) {
               return -1;
            }

            boolean haveACore = false;

            for (int z = 0; z < tradeRequest.listRight.lProvinces.size(); z++) {
               if (CFG.core.getProv(tradeRequest.listRight.lProvinces.get(z)).getCores().getHaveACore(nCivID)) {
                  haveACore = true;
                  break;
               }
            }

            if (haveACore) {
               return -1;
            }

            int totalCost = 0;

            for (int z = 0; z < tradeRequest.listRight.lProvinces.size(); z++) {
               totalCost = (int)(
                  totalCost
                     + Math.max(
                        GameValues.gvTrade.AI_TRADE_PROVINCE_MIN_COST,
                        CFG.core.getProv(tradeRequest.listRight.lProvinces.get(z)).incomeTaxation * GameValues.gvTrade.AI_TRADE_PROVINCE_INCOME_TAXATION_WEIGHT
                           + CFG.core.getProv(tradeRequest.listRight.lProvinces.get(z)).incomeProduction
                              * GameValues.gvTrade.AI_TRADE_PROVINCE_INCOME_PRODUCTION_WEIGHT
                     )
               );
            }

            totalCost = (int)Math.ceil(totalCost * GameValues.gvTrade.AI_TRADE_PROVINCE_COST_MULTIPLIER);
            return tradeRequest.listLEFT.iGold > totalCost ? 2 : -1;
         } else if (!tradeRequest.listLEFT.lProvinces.isEmpty() && tradeRequest.listRight.iGold > 0) {
            int maxGold = (int)Math.ceil(tradeRequest.listLEFT.lProvinces.size() * GameValues.gvTrade.AI_TRADE_ACCEPT_PROVINCES_MAX_GOLD_PER_PROVINCE);
            if (maxGold >= tradeRequest.listRight.iGold) {
               return (float)(civ.getGold() - tradeRequest.listRight.iGold)
                     > GameValues.gvTrade.AI_TRADE_ACCEPT_PROVINCES_ONLY_IF_TREASURY_AFTER_PAYING_IS_OVER
                  ? 2
                  : -1;
            } else {
               return -1;
            }
         } else if (tradeRequest.listRight.militaryAccess
            && !tradeRequest.listRight.proclaimIndependence
            && !tradeRequest.listRight.nonAggressionPact
            && !tradeRequest.listRight.defensivePact
            && tradeRequest.listRight.iGold <= 0
            && tradeRequest.listRight.lProvinces.isEmpty()) {
            boolean warAgainstFriendlyCiv = false;

            for (int z = 0; z < CFG.core.getCiv(fromCivID).isAtWarWithCivs.size(); z++) {
               if (civ.isFriendlyCiv(CFG.core.getCiv(fromCivID).isAtWarWithCivs.get(z)) >= 0) {
                  warAgainstFriendlyCiv = true;
                  break;
               }
            }

            if (warAgainstFriendlyCiv) {
               if (civ.isHatedCiv(fromCivID)) {
                  if (tradeRequest.listLEFT.iGold > civ.iBudget * GameValues.gvTrade.AI_TRADE_MILITARY_ACCESS_BUDGET_MULTIPLIER_AT_WAR_WITH_FRIENDLY) {
                     return 2;
                  }

                  return -1;
               }
            } else {
               if (civ.isHatedCiv(fromCivID)) {
                  if (tradeRequest.listLEFT.iGold > civ.iBudget * GameValues.gvTrade.AI_TRADE_MILITARY_ACCESS_BUDGET_MULTIPLIER_FROM_HATED_CIV) {
                     return 2;
                  }

                  return -1;
               }

               if (tradeRequest.listLEFT.iGold > 0) {
                  if (civ.iBudget > 0) {
                     if (tradeRequest.listLEFT.iGold > civ.iBudget * GameValues.gvTrade.AI_TRADE_MILITARY_ACCESS_BUDGET_MULTIPLIER) {
                        return 2;
                     }

                     return -1;
                  }

                  return 2;
               }
            }

            return -1;
         } else if (!tradeRequest.listRight.defensivePact && !tradeRequest.listLEFT.defensivePact) {
            if (!tradeRequest.listRight.proclaimIndependence && !tradeRequest.listLEFT.proclaimIndependence) {
               if (!tradeRequest.listRight.nonAggressionPact && !tradeRequest.listLEFT.nonAggressionPact) {
                  if (!tradeRequest.listRight.militaryAccess && !tradeRequest.listLEFT.militaryAccess) {
                     if (tradeRequest.listRight.iGold <= 0 && tradeRequest.listLEFT.iGold <= 0) {
                        return 2;
                     } else {
                        return tradeRequest.listRight.iGold > tradeRequest.listLEFT.iGold ? -1 : 2;
                     }
                  } else if (civ.isHatedCiv(fromCivID)) {
                     return -1;
                  } else {
                     return tradeRequest.listRight.iGold > 0 ? -1 : 0;
                  }
               } else if (civ.isHatedCiv(fromCivID)) {
                  return -1;
               } else {
                  return tradeRequest.listRight.iGold > 0 ? -1 : 0;
               }
            } else {
               if (civ.isHatedCiv(fromCivID)) {
                  return -1;
               }

               if (tradeRequest.listRight.proclaimIndependence && CFG.core.getCiv(nCivID).getNumOfProvs() > CFG.core.getCiv(fromCivID).getNumOfProvs()) {
                  if (CFG.core.getCiv(fromCivID).getPuppetOfCiv() != fromCivID) {
                     return -1;
                  } else {
                     return GameManager.getGuaranteeTheirIndependenceSize(fromCivID) >= GameValues.gvTrade.PROCLAIM_THEIR_INDEPENDENCE_CIVS_LIMIT ? -1 : 0;
                  }
               } else if (tradeRequest.listLEFT.proclaimIndependence
                  && CFG.core.getCiv(nCivID).getNumOfProvs() < CFG.core.getCiv(fromCivID).getNumOfProvs()
                  && CFG.core.getCiv(nCivID).getNumOfProvs() < GameValues.gvTrade.PROCLAIM_INDEPENDENCE_MAX_PROVINCES) {
                  return CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID ? -1 : 0;
               } else {
                  return CFG.core.getCiv(nCivID).getPuppetOfCiv() == nCivID && CFG.core.getCiv(fromCivID).getPuppetOfCiv() == fromCivID ? 0 : -1;
               }
            }
         } else if (civ.isHatedCiv(fromCivID)) {
            return -1;
         } else {
            return tradeRequest.listRight.iGold > 0 ? -1 : 0;
         }
      } else if (civ.isHatedCiv(fromCivID)) {
         return -1;
      } else if (!tradeRequest.listRight.lProvinces.isEmpty()) {
         return -1;
      } else if (tradeRequest.listRight.iGold > 0) {
         return -1;
      } else if (civ.isAtWarC()) {
         return -1;
      } else if (!civ.isHatedCiv(tradeRequest.listLEFT.iFormCoalitionAgainst) && !civ.isHatedCiv(tradeRequest.listRight.iFormCoalitionAgainst)) {
         return -1;
      } else {
         return civ.isFriendlyCiv(fromCivID) >= 0 ? 2 : -1;
      }
   }

   public static class CivDistance {
      public int civID;
      public float distance;

      public CivDistance(int civID, float distance) {
         this.civID = civID;
         this.distance = distance;
      }
   }
}
