package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.AI.AI_Playstyle.AIPlaystyle;
import age.of.civilizations2.jakowski.lukasz.Civilizations.DiplomaticSummitA.DiplomaticSummit;
import age.of.civilizations2.jakowski.lukasz.Civilizations.DiplomaticSummitA.DiplomaticSummitCooldown;
import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.PeaceTreaty_Data;
import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.PeaceTreaty_GameData;
import age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT.PeaceTreaty_GameData_MessageData;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Province.ForeignInvest;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Province.Propaganda;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Loans;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.WorldReactions;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Festivals.Festival;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_Annexation;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_Guarantee;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_HaveMilitartyAccess;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_IsNotVassal;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_IsVassal;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_JoinAlliance;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_LeavesAlliance;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_NewColony;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_SignedDefensivePact;
import age.of.civilizations2.jakowski.lukasz.HistoryLog.HistoryLog_SignedNonAggressionPact;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Distance;
import age.of.civilizations2.jakowski.lukasz.Menus.PeaceTreaty.Menu_PeaceTreaty;
import age.of.civilizations2.jakowski.lukasz.Messages.Message;
import age.of.civilizations2.jakowski.lukasz.Messages.MessageType;
import age.of.civilizations2.jakowski.lukasz.Messages.Alliance.Message_Alliance_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.Alliance.Message_Alliance_Denied;
import age.of.civilizations2.jakowski.lukasz.Messages.Alliance.Message_AllyJoinedAWar;
import age.of.civilizations2.jakowski.lukasz.Messages.Alliance.Message_LeftAlliance;
import age.of.civilizations2.jakowski.lukasz.Messages.CallToArms.Message_CallToArms;
import age.of.civilizations2.jakowski.lukasz.Messages.CallToArms.Message_CallToArms_Deny;
import age.of.civilizations2.jakowski.lukasz.Messages.CallToArms.Message_CallToArms_Join;
import age.of.civilizations2.jakowski.lukasz.Messages.DefensivePact.Message_DefensivePact;
import age.of.civilizations2.jakowski.lukasz.Messages.DefensivePact.Message_DefensivePact_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.DefensivePact.Response.Message_DefensivePact_Denied;
import age.of.civilizations2.jakowski.lukasz.Messages.Gift.Message_Gift;
import age.of.civilizations2.jakowski.lukasz.Messages.Gift.Message_Gift_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.Gift.Message_Gift_Refused;
import age.of.civilizations2.jakowski.lukasz.Messages.GoldenAge.Message_GoldenAge;
import age.of.civilizations2.jakowski.lukasz.Messages.GoldenAge.Message_GoldenAgeMilitary;
import age.of.civilizations2.jakowski.lukasz.Messages.GoldenAge.Message_GoldenAgeScience;
import age.of.civilizations2.jakowski.lukasz.Messages.Guarantee.Ask.Message_Independence_Ask;
import age.of.civilizations2.jakowski.lukasz.Messages.Guarantee.Ask.Message_Independence_Ask_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.Guarantee.Ask.Message_Independence_Ask_Denied;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_LowHappiness;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_LowStability;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_OpenBudget;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_TechPoints;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_Uncivilized;
import age.of.civilizations2.jakowski.lukasz.Messages.Invest.Message_InvestForeignBuilding_Receiving;
import age.of.civilizations2.jakowski.lukasz.Messages.Invest.Message_InvestForeign_Receiving;
import age.of.civilizations2.jakowski.lukasz.Messages.Invest.Message_SpyMissionEnd;
import age.of.civilizations2.jakowski.lukasz.Messages.LoanRQ.Message_LoanRequest;
import age.of.civilizations2.jakowski.lukasz.Messages.LoanRQ.Message_LoanRequest_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.LoanRQ.Message_LoanRequest_Refused;
import age.of.civilizations2.jakowski.lukasz.Messages.MilitaryAccess.Message_MilitaryAccess_Ask;
import age.of.civilizations2.jakowski.lukasz.Messages.MilitaryAccess.Message_MilitaryAccess_Ask_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.MilitaryAccess.Message_MilitaryAccess_Ask_Denied;
import age.of.civilizations2.jakowski.lukasz.Messages.MilitaryAccess.Message_MilitaryAccess_Give;
import age.of.civilizations2.jakowski.lukasz.Messages.NonAggression.Message_NonAggressionPact;
import age.of.civilizations2.jakowski.lukasz.Messages.NonAggression.Message_NonAggressionPact_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.NonAggression.Message_NonAggressionPact_Denied;
import age.of.civilizations2.jakowski.lukasz.Messages.PrepForWar.Message_PrepareForWar;
import age.of.civilizations2.jakowski.lukasz.Messages.PrepForWar.Message_PrepareForWar_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.PrepForWar.Message_PrepareForWar_Refused;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.Message_RebelsSupported;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.Message_VolunteerArmy;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.Nuke.Message_NukeSent;
import age.of.civilizations2.jakowski.lukasz.Messages.Relations.Message_Relations_Increase;
import age.of.civilizations2.jakowski.lukasz.Messages.Relations.Message_Relations_Insult;
import age.of.civilizations2.jakowski.lukasz.Messages.Relations.Sanctions.Message_Sanctioned;
import age.of.civilizations2.jakowski.lukasz.Messages.Relations.Summit.Message_SummitInvited;
import age.of.civilizations2.jakowski.lukasz.Messages.Trade.Message_TradeRequest;
import age.of.civilizations2.jakowski.lukasz.Messages.Trade.Message_TradeReuest_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.Trade.Message_TradeReuest_Denied;
import age.of.civilizations2.jakowski.lukasz.Messages.Truce.Message_NTR;
import age.of.civilizations2.jakowski.lukasz.Messages.Truce.Message_PeaceTreaty;
import age.of.civilizations2.jakowski.lukasz.Messages.Truce.Message_PeaceTreaty_Rejected;
import age.of.civilizations2.jakowski.lukasz.Messages.Ultimatum.Message_Ultimatum;
import age.of.civilizations2.jakowski.lukasz.Messages.Ultimatum.Message_UltimatumAccepted;
import age.of.civilizations2.jakowski.lukasz.Messages.Ultimatum.Message_UltimatumRefused;
import age.of.civilizations2.jakowski.lukasz.Messages.Union.Message_Union;
import age.of.civilizations2.jakowski.lukasz.Messages.Union.Message_Union_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.Union.Message_Union_Refused;
import age.of.civilizations2.jakowski.lukasz.Messages.Vassal.Message_Liberation;
import age.of.civilizations2.jakowski.lukasz.Messages.Vassal.Message_OfferVasalization;
import age.of.civilizations2.jakowski.lukasz.Messages.Vassal.Declaration.Message_DeclarationOfIndependence_ByVassal;
import age.of.civilizations2.jakowski.lukasz.Messages.Vassal.Vassalization.Message_Vassalization_Accepted;
import age.of.civilizations2.jakowski.lukasz.Messages.Vassal.Vassalization.Message_Vassalization_Rejected;
import age.of.civilizations2.jakowski.lukasz.Messages.War.Message_NW;
import age.of.civilizations2.jakowski.lukasz.Messages.War.Message_War;
import age.of.civilizations2.jakowski.lukasz.Save.Save_Civ_GameData;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import java.util.ArrayList;
import java.util.List;

public class GameManager {
   public static int DECLINE_CALL_TO_ARMS_REASON = -1;
   public static int WAR_PREPARATIONS_REFUSE_OPINION_CHANGE = -10;

   public static final float getLikelihoodScore(int iScore) {
      return (Math.min(Math.max(iScore, -100), 100) + 100) / 200.0F;
   }

   public static final float invest_DevelopmentByGold(int nProvinceID, int nMoney) {
      return nMoney
         / (
            CFG.core.getGameScenars().getScenario_StartingPopulation()
               * GameValues.gvInvestDevelopment.INVEST_COST_GOLD_STARTING_POPULATION_MODIFIER
               * (1.0F + Core.getOverInvestmentsPenalty(CFG.core.getProv(nProvinceID).getCivId()))
         )
         * (
            GameValues.gvInvestDevelopment.INVEST_COST_GOLD_AGE_ECONOMY_GROWTH_RATE_BASE
               + GameValues.gvInvestDevelopment.INVEST_COST_GOLD_AGE_ECONOMY_GROWTH_RATE_MODIFIER
                  * (CFG.gameAges.getAge_Economy_GrowthRate(GameCalendar.CURRENT_AGEID) * 100.0F)
         );
   }

   public static final int investMaxDevGold(int nProvinceID, int nCivID) {
      return (int)Math.max(
         Math.min(
            Math.min(
                  CFG.core.getCiv(nCivID).getTechLevel() + 0.01F - CFG.core.getProv(nProvinceID).getDeveLvl(),
                  Math.max(CFG.core.getProv(nProvinceID).getDeveLvl(), GameValues.gvInvestDevelopment.INVEST_MAX_GOLD_DEVELOPMENT_MIN)
                     * GameValues.gvInvestDevelopment.INVEST_MAX_GOLD_DEVELOPMENT_MODIFIER
               )
               * (
                  CFG.core.getGameScenars().getScenario_StartingPopulation()
                     * GameValues.gvInvestDevelopment.INVEST_COST_GOLD_STARTING_POPULATION_MODIFIER
                     * (
                        GameValues.gvInvestDevelopment.INVEST_COST_GOLD_AGE_ECONOMY_GROWTH_RATE_BASE
                           + GameValues.gvInvestDevelopment.INVEST_COST_GOLD_AGE_ECONOMY_GROWTH_RATE_MODIFIER
                              * (CFG.gameAges.getAge_Economy_GrowthRate(GameCalendar.CURRENT_AGEID) * 100.0F)
                     )
               ),
            (float)CFG.core.getCiv(nCivID).getGold()
         ),
         0.0F
      );
   }

   public static final boolean investDevelopment(int nProvinceID, int nCivID, int nMoney) {
      if ((CFG.core.getProv(nProvinceID).getCivId() == nCivID || CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getPuppetOfCiv() == nCivID)
         && CFG.core.getCiv(nCivID).getMovemPoints() >= GameValues.gvInvestDevelopment.INVEST_DEVELOPMENT_MOVEMENT_POINTS
         && CFG.core.getCiv(nCivID).getTechLevel() > CFG.core.getProv(nProvinceID).getDeveLvl()) {
         if (CFG.core.getCiv(nCivID).getGold() < nMoney) {
            nMoney = (int)CFG.core.getCiv(nCivID).getGold();
         }

         if (nMoney > 0) {
            float devPoints = invest_DevelopmentByGold(nProvinceID, nMoney);
            if (devPoints > 0.0F) {
               float ecoPointsPerTurn = Math.max(
                  devPoints / GameValues.gvInvestDevelopment.INVEST_DEVELOPMENT_NUM_OF_TURNS,
                  GameValues.gvInvestDevelopment.INVEST_DEVELOPMENT_MIN_INCREASE_PER_TURN
               );
               if (CFG.core
                  .getCiv(nCivID)
                  .addInvest_Development(
                     new CivInvest_Development(nProvinceID, GameValues.gvInvestDevelopment.INVEST_DEVELOPMENT_NUM_OF_TURNS, devPoints, ecoPointsPerTurn)
                  )) {
                  CFG.core
                     .getCiv(nCivID)
                     .setMovementPoints(CFG.core.getCiv(nCivID).getMovemPoints() - GameValues.gvInvestDevelopment.INVEST_DEVELOPMENT_MOVEMENT_POINTS);
                  CFG.core.getCiv(nCivID).setGold(CFG.core.getCiv(nCivID).getGold() - nMoney);
                  Save_Civ_GameData var10000 = CFG.core.getCiv(nCivID).civGD;
                  var10000.numberOfInvestments = var10000.numberOfInvestments + GameValues.gvOverInvestment.INVEST_DEV_VALUE_ADDED;
                  if (CFG.core.getCiv(nCivID).getIsPlayer()) {
                     Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(nCivID), nProvinceID, CFG.COLOR_DEVELOPMENT);
                  }

                  CFG.core.getCiv(nCivID).civGD.iGD += nMoney;
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static int investForeignEconomy_Return(int civID, int provinceID, int nMoney) {
      return nMoney + (int)Math.floor(nMoney * investForeignEconomy_ReturnRate(civID, provinceID));
   }

   public static float investForeignEconomy_ReturnRate(int civID, int provinceID) {
      float distance = 0.0F;
      if (CFG.core.getCiv(civID).getCapitalProvID() >= 0) {
         distance = 1.0F - Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(civID).getCapitalProvID(), provinceID);
      }

      return GameValues.gvInvestForeign.INVEST_ECO_EXTRA_RETURN + GameValues.gvInvestForeign.INVEST_ECO_EXTRA_RETURN_DISTANCE * distance;
   }

   public static boolean investForeignEconomy(int civID, int provinceID, int nMoney) {
      try {
         if (nMoney > 0
            && provinceID >= 0
            && CFG.core.getProv(provinceID).getCivId() > 0
            && !CFG.core.getProv(provinceID).getSeaProv()
            && CFG.core.getProv(provinceID).getWastelandLvl() < 0) {
            if (!CFG.core.getCiv(civID).areSanctionsAdded(civID, CFG.core.getProv(provinceID).getCivId())
               && !CFG.core.getCiv(CFG.core.getProv(provinceID).getCivId()).areSanctionsAdded(CFG.core.getProv(provinceID).getCivId(), civID)) {
               if (CFG.core.getProv(provinceID).isOccupied()) {
                  return false;
               }

               if (CFG.core.getNumOfForeignInvestments(provinceID) >= GameValues.gvInvestForeign.LIMIT_OF_INVESTMENTS_IN_A_PROVINCE) {
                  return false;
               }

               nMoney = (int)Math.min(nMoney, CFG.core.getCiv(civID).getGold());
               if (nMoney <= 0) {
                  return false;
               }

               CFG.core.getCiv(civID).setMovementPoints(CFG.core.getCiv(civID).getMovemPoints() - GameValues.gvInvestForeign.INVEST_ECO_COST_MOVEMENT_POINTS);
               CFG.core.getCiv(civID).setGold(CFG.core.getCiv(civID).getGold() - nMoney);
               int ecoPoints = invest_EconomyByGold(provinceID, nMoney);
               if (ecoPoints > 0) {
                  int ecoPointsPerTurn = Math.max(
                     ecoPoints / GameValues.gvInvestEconomy.INVEST_ECO_NUM_OF_TURNS, GameValues.gvInvestEconomy.INVEST_ECONOMY_MIN_INCREASE_PER_TURN
                  );
                  CFG.core
                     .getCiv(CFG.core.getProv(provinceID).getCivId())
                     .addInvest_2(new CivInvest(provinceID, GameValues.gvInvestEconomy.INVEST_ECO_NUM_OF_TURNS, ecoPoints, ecoPointsPerTurn));
                  Save_Civ_GameData var10000 = CFG.core.getCiv(civID).civGD;
                  var10000.numberOfInvestments = var10000.numberOfInvestments + GameValues.gvOverInvestment.INVEST_ECONOMY_FOREIGN_MAKING_VALUE_ADDED;
                  var10000 = CFG.core.getCiv(CFG.core.getCiv(provinceID).getCivId()).civGD;
                  var10000.numberOfInvestments = var10000.numberOfInvestments + GameValues.gvOverInvestment.INVEST_ECONOMY_FOREIGN_RECEIVING_VALUE_ADDED;
                  ForeignInvest foreignInvest = new ForeignInvest();
                  foreignInvest.civID = civID;
                  foreignInvest.inCivID = CFG.core.getProv(provinceID).getCivId();
                  foreignInvest.provinceID = provinceID;
                  foreignInvest.gold = investForeignEconomy_Return(civID, provinceID, nMoney);
                  foreignInvest.profit = investForeignEconomy_Return(civID, provinceID, nMoney) - nMoney;
                  foreignInvest.returnTurnID = GameCalendar.TURNID + GameValues.gvInvestForeign.INVEST_ECO_RETURN_TURNS;
                  CFG.core.investForeignGold.add(foreignInvest);
                  if (CFG.core.getCiv(CFG.core.getProv(provinceID).getCivId()).getIsPlayer()) {
                     CFG.core
                        .getCiv(CFG.core.getProv(provinceID).getCivId())
                        .getCivDiploGD()
                        .messageBox
                        .addMessage(new Message_InvestForeign_Receiving(civID, provinceID, foreignInvest.gold, foreignInvest.profit));
                  }

                  CFG.core.getCiv(civID).civGD.iGE += nMoney;
                  CFG.core.getCiv(CFG.core.getCiv(provinceID).getCivId()).civGD.iGEG += ecoPoints;
               }

               if (civID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() || CFG.core.getCiv(CFG.core.getProv(provinceID).getCivId()).getIsPlayer()) {
                  Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(civID), provinceID, CFG.COLOR_ECONOMY);
               }

               return true;
            }

            return false;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public static final int invest_EconomyByGold(int nProvinceID, int nMoney) {
      return (int)(
         nMoney
            / (GameValues.gvInvestEconomy.INVEST_ECO_GAIN_PER_GOLD_DIVIDE * (1.0F + Core.getOverInvestmentsPenalty(CFG.core.getProv(nProvinceID).getCivId())))
            * (
               GameValues.gvInvestEconomy.INVEST_ECO_GAIN_PER_GOLD_DEVELOPMENT_BASE
                  + GameValues.gvInvestEconomy.INVEST_ECO_GAIN_PER_GOLD_DEVELOPMENT_MODIFIER
                     * Math.min(1.0F, CFG.core.getProv(nProvinceID).getDeveLvl() * GameValues.gvInvestEconomy.INVEST_ECO_GAIN_PER_GOLD_DEVELOPMENT_MULTIPLY)
            )
            * (
               GameValues.gvInvestEconomy.INVEST_ECO_GAIN_PER_GOLD_ECO_GROWTH_RATE_BASE
                  + GameValues.gvInvestEconomy.INVEST_ECO_GAIN_PER_GOLD_ECO_GROWTH_RATE_MODIFIER
                     * CFG.gameAges.getAge_Economy_GrowthRate(GameCalendar.CURRENT_AGEID)
                     * 10.0F
            )
      );
   }

   public static final int invest_MaxEconomy_Gold(int nProvinceID, int nCivID) {
      return Math.max(
         (int)Math.min(
            Math.min(
                  CFG.core.getProv(nProvinceID).getEco() * GameValues.gvInvestEconomy.INVEST_ECO_MAX_GOLD_ECONOMY_MODIFIER,
                  CFG.core.getProv(nProvinceID).getPop().getPops() * GameValues.gvInvestEconomy.INVEST_ECO_MAX_GOLD_POPULATION_MODIFIER
               )
               * (
                  GameValues.gvInvestEconomy.INVEST_ECO_MAX_GOLD_DEVELOPMENT_BASE
                     + GameValues.gvInvestEconomy.INVEST_ECO_MAX_GOLD_DEVELOPMENT_MODIFIER
                        * Math.min(CFG.core.getProv(nProvinceID).getDeveLvl(), GameValues.gvInvestEconomy.INVEST_ECO_MAX_GOLD_DEVELOPMENT_LIMIT)
               )
               * GameValues.gvInvestEconomy.INVEST_ECO_MAX_GOLD_FINAL_MODIFIER,
            (float)CFG.core.getCiv(nCivID).getGold()
         ),
         0
      );
   }

   public static final boolean invest(int nProvinceID, int nCivID, int nMoney) {
      if ((CFG.core.getProv(nProvinceID).getCivId() == nCivID || CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getPuppetOfCiv() == nCivID)
         && nMoney > 0
         && CFG.core.getCiv(nCivID).getMovemPoints() >= GameValues.gvInvestEconomy.INVEST_ECO_COST_MOVEMENT_POINTS) {
         if (CFG.core.getCiv(nCivID).getGold() < nMoney) {
            nMoney = (int)CFG.core.getCiv(nCivID).getGold();
         }

         if (nMoney > 0) {
            int ecoPoints = invest_EconomyByGold(nProvinceID, nMoney);
            if (ecoPoints > 0) {
               int ecoPointsPerTurn = Math.max(
                  ecoPoints / GameValues.gvInvestEconomy.INVEST_ECO_NUM_OF_TURNS, GameValues.gvInvestEconomy.INVEST_ECONOMY_MIN_INCREASE_PER_TURN
               );
               if (CFG.core
                  .getCiv(nCivID)
                  .addInvest(new CivInvest(nProvinceID, GameValues.gvInvestEconomy.INVEST_ECO_NUM_OF_TURNS, ecoPoints, ecoPointsPerTurn))) {
                  CFG.core
                     .getCiv(nCivID)
                     .setMovementPoints(CFG.core.getCiv(nCivID).getMovemPoints() - GameValues.gvInvestEconomy.INVEST_ECO_COST_MOVEMENT_POINTS);
                  CFG.core.getCiv(nCivID).setGold(CFG.core.getCiv(nCivID).getGold() - nMoney);
                  Save_Civ_GameData var10000 = CFG.core.getCiv(nCivID).civGD;
                  var10000.numberOfInvestments = var10000.numberOfInvestments + GameValues.gvOverInvestment.INVEST_ECONOMY_VALUE_ADDED;
                  if (CFG.core.getCiv(nCivID).getIsPlayer()) {
                     Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(nCivID), nProvinceID, CFG.COLOR_ECONOMY);
                  }

                  CFG.core.getCiv(nCivID).civGD.iGE += nMoney;
                  CFG.core.getCiv(nCivID).civGD.iGEG += ecoPoints;
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static final boolean canMoveToNeighbooringProvince(int nProvinceID, int nCivID) {
      return nProvinceID < 0
         ? false
         : !GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES
            || CFG.core.getProv(nProvinceID).getSeaProv()
            || CFG.core.getProv(nProvinceID).getCivId() > 0
            || CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).CAN_BECOME_CIVILIZED >= 0;
   }

   public static final int getColonizeCost(int nProvinceID, int nCivID) {
      return (int)(
         CFG.core.getGameScenars().getScenario_StartingPopulation()
            * (
               CFG.gameAges.getAge(GameCalendar.CURRENT_AGEID).COLONIZE_COST_GOLD_PERC
                  + GameValues.gvColonize.COLONIZE_COST_GOLD_GROWTH_RATE_MODIFIER * CFG.core.getProv(nProvinceID).getGrowthRate_Pop()
                  + GameValues.gvColonize.COLONIZE_COST_GOLD_DISTANCE_MODIFIER
                     * (
                        CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
                           ? 3.475F * Distance.getDistanceFromCapital_PercOfMax(CFG.core.getCiv(nCivID).getCapitalProvID(), nProvinceID)
                           : 1.0F
                     )
            )
            * getColonizeCost_OwnNeighboringProvincesModifier(nProvinceID, nCivID)
            * getColonizeCost_ContinentAndRegion_Modifier(nProvinceID, nCivID)
            * (1.0F - CFG.core.getCiv(nCivID).civGD.modifier_ColonizationCost)
            * (
               CFG.core.getCiv(nCivID).getTechLevel() < GameCalendar.COLONIZATION_TECH_LEVEL
                  ? GameValues.gvColonize.COLONIZE_COST_PENALTY_LOW_TECH_BASE
                     + (GameCalendar.COLONIZATION_TECH_LEVEL - CFG.core.getCiv(nCivID).getTechLevel())
                        * GameValues.gvColonize.COLONIZE_COST_PENALTY_LOW_TECH_DIFFERENCE_MODIFIER
                  : 1.0F
            )
      );
   }

   public static final int getColonizeCost_AI(int nCivID) {
      return (int)(
         CFG.core.getGameScenars().getScenario_StartingPopulation()
            * (
               CFG.gameAges.getAge(GameCalendar.CURRENT_AGEID).COLONIZE_COST_GOLD_PERC
                  + GameValues.gvColonize.COLONIZE_COST_GOLD_GROWTH_RATE_MODIFIER * 0.35F
                  + GameValues.gvColonize.COLONIZE_COST_GOLD_DISTANCE_MODIFIER * 0.7F
            )
            * (1.0F - CFG.core.getCiv(nCivID).civGD.modifier_ColonizationCost)
            * (
               CFG.core.getCiv(nCivID).getTechLevel() < GameCalendar.COLONIZATION_TECH_LEVEL
                  ? GameValues.gvColonize.COLONIZE_COST_PENALTY_LOW_TECH_BASE
                     + (GameCalendar.COLONIZATION_TECH_LEVEL - CFG.core.getCiv(nCivID).getTechLevel())
                        * GameValues.gvColonize.COLONIZE_COST_PENALTY_LOW_TECH_DIFFERENCE_MODIFIER
                  : 1.0F
            )
      );
   }

   public static final float getColonizeCost_ContinentAndRegion_Modifier(int nProvinceID, int nCivID) {
      if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0) {
         if (CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getContinent() == CFG.core.getProv(nProvinceID).getContinent()) {
            if (CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getRegion() == CFG.core.getProv(nProvinceID).getRegion()) {
               return GameValues.gvColonize.COLONIZE_COST_GOLD_SAME_REGION_AND_CONTINENT_MODIFIER;
            }

            return GameValues.gvColonize.COLONIZE_COST_GOLD_SAME_CONTINENT_MODIFIER;
         }

         if (CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getRegion() == CFG.core.getProv(nProvinceID).getRegion()) {
            return GameValues.gvColonize.COLONIZE_COST_GOLD_SAME_REGION_MODIFIER;
         }
      }

      return GameValues.gvColonize.COLONIZE_COST_GOLD_NONE_MODIFIER;
   }

   public static final float getColonizeCost_OwnNeighboringProvincesModifier(int nProvinceID, int nCivID) {
      int ownsNeighboringProvinces = 0;

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(i)).getCivId() == nCivID) {
            ownsNeighboringProvinces++;
         }
      }

      return 1.0F
         + GameValues.gvColonize.COLONIZE_COST_REDUCTION_SAME_CIV_NEIGHBORING_PROVINCES_PERC
            * ownsNeighboringProvinces
            / Math.max(CFG.core.getProv(nProvinceID).getNeighProvincesSize(), 1);
   }

   public static final int getColonizeCost_Movement(int nProvinceID, int nCivID) {
      return (int)Math.min(
         GameValues.gvColonize.COLONIZE_COST_MOVEMENT_POINTS_MAX,
         CFG.gameAges.getAge(GameCalendar.CURRENT_AGEID).COLONIZE_COST_MOVEMENT_POINTS
            + CFG.gameAges.getAge(GameCalendar.CURRENT_AGEID).COLONIZE_COST_MOVEMENT_POINTS
               * (
                  CFG.core.getCiv(nCivID).getCapitalProvID() >= 0
                     ? GameValues.gvColonize.COLONIZE_COST_MOVEMENT_POINTS_DISTANCE_MODIFIER
                        * Distance.getDistanceFromCapital_PercOfMax(CFG.core.getCiv(nCivID).getCapitalProvID(), nProvinceID)
                     : 2.0F
               )
      );
   }

   public static final boolean colonizeProvince(int nProvinceID, int nCivID, boolean free) {
      if (CFG.core.getProv(nProvinceID).getWastelandLvl() < 0 && CFG.core.getProv(nProvinceID).getCivId() != 0) {
         return false;
      }

      if (!free) {
         if (CFG.core.getCiv(nCivID).getMovemPoints() < getColonizeCost_Movement(nProvinceID, nCivID)) {
            return false;
         }

         if (CFG.core.getCiv(nCivID).getDiploPoints() < CFG.gameAges.getAge(GameCalendar.CURRENT_AGEID).COLONIZE_COST_DIPLOMACY_POINTS) {
            return false;
         }

         if (CFG.core.getCiv(nCivID).getGold() < getColonizeCost(nProvinceID, nCivID)) {
            return false;
         }

         if (!CFG.gameAction.canColonizieWasteland_BorderOrArmy(nProvinceID, nCivID)) {
            return false;
         }
      }

      boolean wasWasteland = CFG.core.getProv(nProvinceID).getWastelandLvl() >= 0;
      if (!free) {
         CFG.core.getCiv(nCivID).setMovementPoints(CFG.core.getCiv(nCivID).getMovemPoints() - getColonizeCost_Movement(nProvinceID, nCivID));
         CFG.core
            .getCiv(nCivID)
            .setDiploPoints(CFG.core.getCiv(nCivID).getDiploPoints() - CFG.gameAges.getAge(GameCalendar.CURRENT_AGEID).COLONIZE_COST_DIPLOMACY_POINTS);
         CFG.core.getCiv(nCivID).setGold(CFG.core.getCiv(nCivID).getGold() - getColonizeCost(nProvinceID, nCivID));
      }

      CFG.core.getProv(nProvinceID).setWastelandLvl(-1);
      CFG.core.getProv(nProvinceID).resetArmiesAll(0);
      CFG.core.getProv(nProvinceID).setCivId(nCivID, false, true);
      if (!free) {
         int ranArmy = GameValues.gvColonize.COLONIZE_ARMY_MIN;
         if (GameValues.gvColonize.COLONIZE_ARMY_RANDOM > 0) {
            ranArmy += CFG.oR.nextInt(GameValues.gvColonize.COLONIZE_ARMY_RANDOM);
         }

         CFG.core.getProv(nProvinceID).updateArmy4(nCivID, ranArmy);
         CFG.core.getCiv(nCivID).setNumberOfUnits(CFG.core.getCiv(nCivID).getNumberOfUnits() + ranArmy);
      }

      CFG.core.getProv(nProvinceID).getCores().addNewCore(nCivID, GameCalendar.TURNID);
      CFG.core
         .getProv(nProvinceID)
         .setHappi(
            Math.max(
               CFG.core.getProv(nProvinceID).getHappi(),
               (GameValues.gvColonize.HAPPINESS_MIN + CFG.oR.nextInt(GameValues.gvColonize.HAPPINESS_RANDOM)) / 100.0F
            )
         );
      CFG.core
         .getProv(nProvinceID)
         .setDevLvl(
            Math.max(
               CFG.core.getProv(nProvinceID).getDeveLvl(),
               CFG.core.getCiv(nCivID).getTechLevel()
                  * (GameValues.gvColonize.DEVELOPMENT_MIN + CFG.oR.nextInt(GameValues.gvColonize.DEVELOPMENT_RANDOM_1000) / 1000.0F)
            )
         );
      CFG.core.getProv(nProvinceID).provGD.iNewColonyBonus = GameValues.gvColonize.NEW_COLONY_BONUS;
      if (wasWasteland) {
         CFG.core
            .getProv(nProvinceID)
            .getPop()
            .setPopulationOfCivID(
               nCivID,
               GameValues.gvColonize.BASE_POPULATION
                  + Math.max(
                     (int)(GameValues.gvProvince.MIN_POPULATION_IN_PROVINCE * GameValues.gvProvince.MIN_POPULATION_IN_PROVINCE_WASTELAND_MODIFIER)
                        + CFG.oR.nextInt(GameValues.gvProvince.MIN_POPULATION_IN_PROVINCE * 5),
                     CFG.core.getProv(nProvinceID).getPop().getPopulationOfCivID(nCivID)
                  )
            );
         CFG.core
            .getProv(nProvinceID)
            .setEco(
               Math.max(
                  CFG.core.getProv(nProvinceID).getEco(),
                  GameValues.gvColonize.BASE_ECONOMY_MIN
                     + (int)(GameValues.gvProvince.MIN_ECONOMY_IN_PROVINCE * GameValues.gvProvince.MIN_ECONOMY_IN_PROVINCE_WASTELAND_MODIFIER)
                     + CFG.oR.nextInt(GameValues.gvProvince.MIN_ECONOMY_IN_PROVINCE * 4)
               )
            );
         CFG.core.buildWastelandLevels();
      }

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getPop().getNatsSize(); i++) {
         if (CFG.core.getProv(nProvinceID).getPop().getCivID(i) == 0) {
            float randPop = GameValues.gvColonize.NEUTRAL_POPULATION_ASSIMILATION_BASE
               + CFG.oR.nextInt(GameValues.gvColonize.NEUTRAL_POPULATION_ASSIMILATION_RANDOM_100) / 100.0F;
            CFG.core
               .getProv(nProvinceID)
               .getPop()
               .setPopulationOfCivID(
                  nCivID,
                  CFG.core.getProv(nProvinceID).getPop().getPopulationOfCivID(nCivID)
                     + (int)(CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) * randPop)
               );
            CFG.core
               .getProv(nProvinceID)
               .getPop()
               .setPopulationOfCivID(
                  CFG.core.getProv(nProvinceID).getPop().getCivID(i),
                  CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) - (int)(CFG.core.getProv(nProvinceID).getPop().getPopulationID(i) * randPop)
               );
            break;
         }
      }

      CFG.core.getCiv(nCivID).civGD.coloniesFounded.add(new Civilization_Colonies(nProvinceID));
      CFG.oAI.buildProvinceData(nProvinceID);
      if (CFG.core.getActiveProvID() == nProvinceID) {
         CFG.core.setActiveProvID(-1);
         CFG.core.setActiveProvID(nProvinceID);
      }

      try {
         CFG.historyManager.addHistoryLog(new HistoryLog_NewColony(nCivID, nProvinceID));
      } catch (Exception var6) {
      }

      return true;
   }

   public static int hostSummitCostGold(int civID, List<Integer> civs) {
      int out = GameValues.gvSummit.SUMMIT_GOLD_COST_BASE;
      int capitalID = CFG.core.getCiv(civID).getCapitalProvID() >= 0 ? CFG.core.getCiv(civID).getCapitalProvID() : 0;

      for (int i = 1; i < civs.size(); i++) {
         out += (int)(
            GameValues.gvSummit.SUMMIT_GOLD_COST_PER_CIVILIZATION
               + GameValues.gvSummit.SUMMIT_GOLD_COST_PER_CIVILIZATION
                  * (
                     GameValues.gvSummit.SUMMIT_GOLD_COST_PER_CIVILIZATION_DISTANCE_MODIFIER
                        * Distance.getDistanceFromCapital_PercOfMax(capitalID, CFG.core.getCiv(civs.get(i)).getCapitalProvID())
                  )
         );
      }

      return out;
   }

   public static int hostSummitCostGold(int civID, int toCivID) {
      int capitalID = CFG.core.getCiv(civID).getCapitalProvID() >= 0 ? CFG.core.getCiv(civID).getCapitalProvID() : 0;
      return (int)(
         GameValues.gvSummit.SUMMIT_GOLD_COST_PER_CIVILIZATION
            + GameValues.gvSummit.SUMMIT_GOLD_COST_PER_CIVILIZATION
               * (
                  GameValues.gvSummit.SUMMIT_GOLD_COST_PER_CIVILIZATION_DISTANCE_MODIFIER
                     * Distance.getDistanceFromCapital_PercOfMax(capitalID, CFG.core.getCiv(toCivID).getCapitalProvID())
               )
      );
   }

   public static int hostSummitCostDiplomacyPoints(int civID, List<Integer> civs) {
      int out = GameValues.gvSummit.SUMMIT_DIPLOMACY_POINTS_COST_BASE;

      for (int i = 1; i < civs.size(); i++) {
         out += GameValues.gvSummit.SUMMIT_DIPLOMACY_POINTS_COST_PER_CIVILIZATION;
      }

      return out;
   }

   public static boolean hostSummit(int civID, List<Integer> civs) {
      for (int i = CFG.core.diplomaticSummitCooldowns.size() - 1; i >= 0; i--) {
         if (CFG.core.diplomaticSummitCooldowns.get(i).civID == civID) {
            return false;
         }
      }

      int costGold = hostSummitCostGold(civID, civs);
      int costDiplo = hostSummitCostDiplomacyPoints(civID, civs);
      if (CFG.core.getCiv(civID).getGold() < costGold) {
         return false;
      }

      if (CFG.core.getCiv(civID).getDiploPoints() < costDiplo) {
         return false;
      }

      CFG.core.getCiv(civID).setGold(CFG.core.getCiv(civID).getGold() - costGold);
      CFG.core.getCiv(civID).setDiploPoints(CFG.core.getCiv(civID).getDiploPoints() - costDiplo);
      DiplomaticSummit diplomaticSummit = new DiplomaticSummit();
      diplomaticSummit.civHostID = civID;
      diplomaticSummit.endTurnID = GameCalendar.TURNID + GameValues.gvSummit.SUMMIT_TURNS;
      int i = 0;

      for (int civsSize = civs.size(); i < civsSize; i++) {
         diplomaticSummit.invitedCivs.add(civs.get(i));
      }

      CFG.core.diplomaticSummits.add(diplomaticSummit);
      DiplomaticSummitCooldown diplomaticSummitCooldown = new DiplomaticSummitCooldown();
      diplomaticSummitCooldown.civID = civID;
      diplomaticSummitCooldown.turnID = GameCalendar.TURNID + GameValues.gvSummit.SUMMIT_COOLDOWN_TURNS;
      CFG.core.diplomaticSummitCooldowns.add(diplomaticSummitCooldown);
      int ix = 1;

      for (int civsSize = civs.size(); ix < civsSize; ix++) {
         Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(civs.get(ix)), CFG.core.getCapitalOrProvince(civID), CFG.COLOR_POSITIVE);
         if (CFG.core.getCiv(civs.get(ix)).getIsPlayer()) {
            CFG.core.getCiv(civs.get(ix)).getCivDiploGD().messageBox.addMessage(new Message_SummitInvited(civID, GameValues.gvSummit.SUMMIT_TURNS));
         }
      }

      return true;
   }

   public static void summitImproveRelations(List<Integer> civs) {
      int i = 0;

      for (int civsSize = civs.size(); i < civsSize; i++) {
         for (int j = i + 1; j < civsSize; j++) {
            if (!CFG.core.getCivsAtWar(civs.get(i), civs.get(j))) {
               float relation = GameValues.gvSummit.IMPROVE_RELATIONS_BASE + CFG.oR.nextInt(GameValues.gvSummit.IMPROVE_RELATIONS_RANDOM_100) / 100.0F;
               CFG.core.getCiv(civs.get(i)).setRelationD(civs.get(j), CFG.core.getCiv(civs.get(i)).getRelationD(civs.get(j)) + relation);
               CFG.core.getCiv(civs.get(j)).setRelationD(civs.get(i), CFG.core.getCiv(civs.get(j)).getRelationD(civs.get(i)) + relation);
            }
         }
      }
   }

   public static int buildForeignEconomy_Return(int civID, int provinceID, int nMoney) {
      return nMoney + (int)Math.floor(nMoney * buildForeignEconomy_ReturnRate(civID, provinceID));
   }

   public static float buildForeignEconomy_ReturnRate(int civID, int provinceID) {
      float distance = 0.0F;
      if (CFG.core.getCiv(civID).getCapitalProvID() >= 0) {
         distance = 1.0F - Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(civID).getCapitalProvID(), provinceID);
      }

      return GameValues.gvInvestForeign.BUILD_EXTRA_RETURN + GameValues.gvInvestForeign.BUILD_EXTRA_RETURN_DISTANCE * distance;
   }

   public static boolean buildForeignProvince(int civID, int provinceID, List<Boolean> build, int buildCost) {
      try {
         if (provinceID >= 0 && CFG.core.getProv(provinceID).getCivId() > 0) {
            if (!CFG.core.getCiv(civID).areSanctionsAdded(civID, CFG.core.getProv(provinceID).getCivId())
               && !CFG.core.getCiv(CFG.core.getProv(provinceID).getCivId()).areSanctionsAdded(CFG.core.getProv(provinceID).getCivId(), civID)) {
               if (CFG.core.getProv(provinceID).isOccupied()) {
                  return false;
               }

               for (int a = 0; a < build.size(); a++) {
                  if (build.get(a)) {
                     switch (a) {
                        case 0:
                           if (!BuildingsManager.constructFort_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getFort_BuildCost(CFG.core.getProv(provinceID).getLvlOfFort() + 1, provinceID);
                           }
                           break;
                        case 1:
                           if (!BuildingsManager.constructTower_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getTower_BuildCost(CFG.core.getProv(provinceID).getLvlOfWatchTower() + 1, provinceID);
                           }
                           break;
                        case 2:
                           if (!BuildingsManager.constructPort_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getPort_BuildCost(CFG.core.getProv(provinceID).getLvlOfPort() + 1, provinceID);
                           }
                           break;
                        case 3:
                           if (!BuildingsManager.constructFarm_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getFarm_BuildCost(CFG.core.getProv(provinceID).getLvlOfFarm() + 1, provinceID);
                           }
                           break;
                        case 4:
                           if (!BuildingsManager.constructWorkshop_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getWorkshop_BuildCost(CFG.core.getProv(provinceID).getLvlOfWorkshop() + 1, provinceID);
                           }
                           break;
                        case 5:
                           if (!BuildingsManager.constructMarket_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getMarket_BuildCost(CFG.core.getProv(provinceID).getLvlOfMarket() + 1, provinceID);
                           }
                           break;
                        case 6:
                           if (!BuildingsManager.constructLibrary_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getLibrary_BuildCost(CFG.core.getProv(provinceID).getLvlOfLibrary() + 1, provinceID);
                           }
                           break;
                        case 7:
                           if (!BuildingsManager.constructArmoury_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getArmoury_BuildCost(CFG.core.getProv(provinceID).getLvlOfArmoury() + 1, provinceID);
                           }
                           break;
                        case 8:
                           if (!BuildingsManager.constructSupply_Foreign(provinceID, civID)) {
                              buildCost -= BuildingsManager.getSupply_BuildCost(CFG.core.getProv(provinceID).getLvlOfSupply() + 1, provinceID);
                           }
                     }
                  }
               }

               if (buildCost > 0) {
                  ForeignInvest foreignInvest = new ForeignInvest();
                  foreignInvest.civID = civID;
                  foreignInvest.inCivID = CFG.core.getProv(provinceID).getCivId();
                  foreignInvest.provinceID = provinceID;
                  foreignInvest.gold = buildForeignEconomy_Return(civID, provinceID, buildCost);
                  foreignInvest.profit = buildForeignEconomy_Return(civID, provinceID, buildCost) - buildCost;
                  foreignInvest.returnTurnID = GameCalendar.TURNID + GameValues.gvInvestForeign.BUILD_RETURN_TURNS;
                  CFG.core.buildForeignGold.add(foreignInvest);
                  if (CFG.core.getCiv(CFG.core.getProv(provinceID).getCivId()).getIsPlayer()) {
                     CFG.core
                        .getCiv(CFG.core.getProv(provinceID).getCivId())
                        .getCivDiploGD()
                        .messageBox
                        .addMessage(new Message_InvestForeignBuilding_Receiving(civID, provinceID, foreignInvest.gold, foreignInvest.profit));
                  }
               }

               if (civID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() || CFG.core.getCiv(CFG.core.getProv(provinceID).getCivId()).getIsPlayer()) {
                  Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(civID), provinceID, CFG.COLOR_ECONOMY);
               }

               return true;
            }

            return false;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   public static final int assimilateCost(int nProvinceID, int numOfTurns) {
      return (int)(
         (float)(
               GameValues.gvAssimilate.BASE_COST_OF_ASSIMILATE
                  + (int)(
                     (
                           CFG.gameUpdate.getProvIncomeTaxation(nProvinceID) * GameValues.gvAssimilate.COST_OF_ASSIMILATE_INCOME_TAXATION
                              + CFG.gameUpdate.getProvIncomeProduction(nProvinceID) * GameValues.gvAssimilate.COST_OF_ASSIMILATE_INCOME_PRODUCTION
                        )
                        * (
                           GameValues.gvAssimilate.COST_OF_ASSIMILATE_BASE_MODIFIER_DEVELOPMENT
                              + GameValues.gvAssimilate.COST_OF_ASSIMILATE_MODIFIER_DEVELOPMENT * CFG.core.getProv(nProvinceID).getDeveLvl()
                              + GameValues.gvAssimilate.COST_OF_ASSIMILATE_MODIFIER_CIV_ASSIMILATION_IN_PROGRESS
                                 * CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getAssimilatesSize()
                        )
                        * (
                           1.0F
                              + GameValues.gvAssimilate.COST_OF_ASSIMILATE_MODIFIER_DISTANCE
                                 * Distance.getDistanceFromAToB_PercOfMax(
                                    CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getCapitalProvID(), nProvinceID
                                 )
                        )
                        * (
                           GameValues.gvAssimilate.COST_OF_ASSIMILATE_BASE_MODIFIER_POPULATION_PERC
                              - (float)CFG.core.getProv(nProvinceID).getPop().getPopulationOfCivID(CFG.core.getProv(nProvinceID).getCivId())
                                 / CFG.core.getProv(nProvinceID).getPop().getPops()
                        )
                  )
            )
            / GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MIN
            * numOfTurns
            * (
               1.0F
                  + GameValues.gvTechnology.PER_POINT_ASSIMILATE * CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).civGD.techPoints.POINTS_ASSIMILATE
            )
            * CFG.ASSIMILATION_COST_MODIFIER
      );
   }

   public static final boolean addAssi(int nCivID, int nProvinceID, int numOfTurns) {
      if (numOfTurns == 0) {
         return false;
      }

      if ((nCivID == CFG.core.getProv(nProvinceID).getCivId() || nCivID == CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getPuppetOfCiv())
         && !CFG.core.getProv(nProvinceID).isOccupied()
         && CFG.core.getCiv(nCivID).getDiploPoints() >= GameValues.gvAssimilate.COST_ASSIMILATE_MOVEMENT
         && CFG.core.getCiv(nCivID).getGold() >= assimilateCost(nProvinceID, numOfTurns)
         && CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).addAssimilate(new CivTask(nProvinceID, numOfTurns))) {
         CFG.core.getCiv(nCivID).setDiploPoints(CFG.core.getCiv(nCivID).getDiploPoints() - GameValues.gvAssimilate.COST_ASSIMILATE_MOVEMENT);
         int assimilateCost = Math.abs(assimilateCost(nProvinceID, numOfTurns));
         CFG.core.getCiv(nCivID).setGold(CFG.core.getCiv(nCivID).getGold() - assimilateCost);
         CFG.core.getCiv(nCivID).civGD.aACSG += assimilateCost;
         CFG.core.getCiv(nCivID).civGD.aACS++;
         if (CFG.core.getCiv(nCivID).getIsPlayer()) {
            Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(nCivID), nProvinceID, CFG.COLOR_PROVINCE_STABILITY_MAX);
         }

         return true;
      } else {
         return false;
      }
   }

   public static final boolean addAssimilateFree(int nCivID, int nProvinceID, int numOfTurns) {
      if (numOfTurns == 0) {
         return false;
      }

      if ((nCivID == CFG.core.getProv(nProvinceID).getCivId() || nCivID == CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getPuppetOfCiv())
         && !CFG.core.getProv(nProvinceID).isOccupied()
         && CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).addAssimilate(new CivTask(nProvinceID, numOfTurns))) {
         CFG.core.getCiv(nCivID).civGD.aACS++;
         if (CFG.core.getCiv(nCivID).getIsPlayer()) {
            Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(nCivID), nProvinceID, CFG.COLOR_PROVINCE_STABILITY_MAX);
         }

         return true;
      } else {
         return false;
      }
   }

   public static final SupportRebels_List supportRebels(int iOnCivID) {
      SupportRebels_List outCivs = new SupportRebels_List();

      for (int i = 0; i < CFG.core.getCiv(iOnCivID).getNumOfProvs(); i++) {
         for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getCivsSize(); j++) {
            if (CFG.core.getCiv(CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getCivID(j)).getNumOfProvs() <= 0) {
               boolean tAdd = true;

               for (int k = 0; k < outCivs.lMovementsCivID.size(); k++) {
                  if (outCivs.lMovementsCivID.get(k) == CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getCivID(j)) {
                     tAdd = false;
                     outCivs.lPopulation
                        .set(
                           k,
                           outCivs.lPopulation.get(k)
                              + CFG.core
                                 .getProv(CFG.core.getCiv(iOnCivID).getProvID(i))
                                 .getPop()
                                 .getPopulationOfCivID(CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getCivID(j))
                        );
                     outCivs.lUnrest.set(k, outCivs.lUnrest.get(k) + (int)(CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getRevRisk() * 100.0F));
                     outCivs.lProvinces.set(k, outCivs.lProvinces.get(k) + 1);
                     break;
                  }
               }

               if (tAdd) {
                  outCivs.lMovementsCivID.add(CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getCivID(j));
                  outCivs.lPopulation
                     .add(
                        CFG.core
                           .getProv(CFG.core.getCiv(iOnCivID).getProvID(i))
                           .getPop()
                           .getPopulationOfCivID(CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getCivID(j))
                     );
                  outCivs.lUnrest.add((int)(CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getRevRisk() * 100.0F));
                  outCivs.lProvinces.add(1);
               }
            }
         }
      }

      return outCivs;
   }

   public static final List<Integer> supportRebels_Provinces(int iOnCivID, int iRebelsID) {
      List<Integer> outProvinces = new ArrayList<>();

      for (int i = 0; i < CFG.core.getCiv(iOnCivID).getNumOfProvs(); i++) {
         for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getCivsSize(); j++) {
            if (CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getCivID(j) == iRebelsID) {
               outProvinces.add(CFG.core.getCiv(iOnCivID).getProvID(i));
               break;
            }
         }
      }

      return outProvinces;
   }

   public static final float getSUPPORT_REBELS_ASSIMILATE_PERC(int iNumOfSupporters) {
      return iNumOfSupporters <= 1
         ? GameValues.gvRebelsSupport.SUPPORT_REBELS_ASSIMILATE_PERC
         : GameValues.gvRebelsSupport.SUPPORT_REBELS_ASSIMILATE_PERC
            + GameValues.gvRebelsSupport.SUPPORT_REBELS_ASSIMILATE_MORE_SUPPORTERS_MODIFIER * Math.min(1.0F, iNumOfSupporters / 4);
   }

   public static final int supportRebels_MaxGold(List<Integer> nProvinces) {
      int out = 1;
      int i = 0;

      for (int iSize = nProvinces.size(); i < iSize; i++) {
         out += (int)(
            assimilateCost(nProvinces.get(i), GameValues.gvRebelsSupport.SUPPORT_REBELS_NUM_OF_TURNS_MAX)
               * GameValues.gvRebelsSupport.SUPPORT_REBELS_ASSIMILATE_COST_MODIFIER
         );
      }

      return (int)(out * GameValues.gvRebelsSupport.SUPPORT_REBELS_MAX_COST_MODIFIER);
   }

   public static final boolean supportRebels(int byCivID, int iOnCivID, int supportCivID, int nMoney) {
      if (CFG.core.getCiv(byCivID).getGold() < nMoney) {
         nMoney = (int)CFG.core.getCiv(byCivID).getGold();
      }

      if (nMoney <= 0) {
         return false;
      }

      if (CFG.core.getCiv(byCivID).getDiploPoints() < GameValues.gvRebelsSupport.COST_SUPPORT_REBELS_DIPLOMACY_POINTS) {
         return false;
      }

      CFG.core.getCiv(byCivID).setDiploPoints(CFG.core.getCiv(byCivID).getDiploPoints() - GameValues.gvRebelsSupport.COST_SUPPORT_REBELS_DIPLOMACY_POINTS);
      CFG.core.getCiv(byCivID).setGold(CFG.core.getCiv(byCivID).getGold() - nMoney);
      List<Integer> supportedProvinces = new ArrayList<>();
      List<Integer> supportedPopulation = new ArrayList<>();
      List<Integer> supportCostPerTurn = new ArrayList<>();
      int supportedPopulationTotal = 0;

      for (int i = 0; i < CFG.core.getCiv(iOnCivID).getNumOfProvs(); i++) {
         if (CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getCores().getHaveACore(supportCivID)) {
            supportedProvinces.add(CFG.core.getCiv(iOnCivID).getProvID(i));
            supportedPopulation.add(CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getPop().getPopulationOfCivID(supportCivID) + 1);
            supportCostPerTurn.add(
               (int)(assimilateCost(CFG.core.getCiv(iOnCivID).getProvID(i), 1) * GameValues.gvRebelsSupport.SUPPORT_REBELS_ASSIMILATE_COST_MODIFIER)
            );
            supportedPopulationTotal += CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getPop().getPopulationOfCivID(supportCivID) + 1;
         }
      }

      try {
         if (CFG.core.getCiv(iOnCivID).getIsPlayer()) {
            CFG.core.getCiv(iOnCivID).getCivDiploGD().messageBox.addMessage(new Message_RebelsSupported(supportCivID, supportedProvinces.get(0)));
         }
      } catch (Exception var13) {
      }

      while (!supportedProvinces.isEmpty() && nMoney > 0) {
         int nRandPop = CFG.oR.nextInt(supportedPopulationTotal);
         int currPop = 0;
         int bestSuppProvID = 0;

         for (int i = 0; i < supportedProvinces.size(); i++) {
            if (nRandPop >= currPop && nRandPop <= currPop + supportedPopulation.get(i)) {
               bestSuppProvID = i;
               break;
            }
         }

         if (!(Math.floor((float)nMoney / supportCostPerTurn.get(bestSuppProvID).intValue()) > 0.0)) {
            break;
         }

         int numOfTunrs = (int)Math.floor((float)nMoney / supportCostPerTurn.get(bestSuppProvID).intValue());
         if (numOfTunrs <= 1) {
            break;
         }

         numOfTunrs = 1 + CFG.oR.nextInt(numOfTunrs);
         if (numOfTunrs > GameValues.gvRebelsSupport.SUPPORT_REBELS_NUM_OF_TURNS_MAX) {
            numOfTunrs = GameValues.gvRebelsSupport.SUPPORT_REBELS_NUM_OF_TURNS_MAX;
         }

         Province_SupportRebels_Help outHelp = CFG.core
            .getProv(supportedProvinces.get(bestSuppProvID))
            .addSupportRebels(new Province_SupportRebels(byCivID, supportCivID, numOfTunrs));
         nMoney -= supportCostPerTurn.get(bestSuppProvID) * outHelp.iTurns;
         if (outHelp.max) {
            supportedPopulationTotal -= supportedPopulation.get(bestSuppProvID);
            supportedProvinces.remove(bestSuppProvID);
            supportedPopulation.remove(bestSuppProvID);
            supportCostPerTurn.remove(bestSuppProvID);
         }
      }

      supportedProvinces.clear();
      supportedPopulation.clear();
      supportedPopulationTotal = 0;

      for (int i = 0; i < CFG.core.getCiv(iOnCivID).getNumOfProvs(); i++) {
         if (CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getPop().getPopulationOfCivID(supportCivID) > 0) {
            supportedProvinces.add(CFG.core.getCiv(iOnCivID).getProvID(i));
            supportedPopulation.add(CFG.core.getProv(CFG.core.getCiv(iOnCivID).getProvID(i)).getPop().getPopulationOfCivID(supportCivID));
            supportedPopulationTotal += supportedPopulation.get(supportedPopulation.size() - 1);
         }
      }

      float efficiency = nMoney
         / (
            supportedPopulationTotal
               * GameValues.gvRebelsSupport.SUPPORT_REBELS_MONEY_TO_POPULATION_RATIO_MODIFIER
               * GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT
         );

      for (int i = 0; i < supportedProvinces.size(); i++) {
         float tempPercOfPopulation = (float)supportedPopulation.get(i).intValue() / CFG.core.getProv(supportedProvinces.get(i)).getPop().getPops();
         CFG.core
            .getProv(supportedProvinces.get(i))
            .setRevRisk(
               CFG.gameAges.getAge_RevolutionaryRiskModifier(GameCalendar.CURRENT_AGEID) * CFG.core.getProv(supportedProvinces.get(i)).getRevRisk()
                  + GameValues.gvRebelsSupport.SUPPORT_REBELS_REV_RISK_CHANGE_BASE_VALUE
                     * efficiency
                     * tempPercOfPopulation
                     * (1.01F - CFG.core.getProv(supportedProvinces.get(i)).getHappi())
            );
      }

      return true;
   }

   public static final boolean civilizeCiv(int nCivID) {
      if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).CAN_BECOME_CIVILIZED >= 0
         && CFG.core.getCiv(nCivID).getDiploPoints() >= GameValues.gvCivilize.COST_CIVILIZE_DIPLOMACY_POINTS
         && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).CIVILIZE_TECH_LEVEL <= CFG.core.getCiv(nCivID).getTechLevel()) {
         CFG.core.getCiv(nCivID).setIdeology(CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).CAN_BECOME_CIVILIZED);
         CFG.core
            .getCiv(nCivID)
            .setCivTag(
               CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag())
                  + CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).getExtraTag()
            );
         CFG.unionFlagsToGenerate_Manager.addFlagToLoad(nCivID);
         CFG.core.getCiv(nCivID).setDiploPoints(CFG.core.getCiv(nCivID).getDiploPoints() - GameValues.gvCivilize.COST_CIVILIZE_DIPLOMACY_POINTS);
         if (CFG.core.getCiv(nCivID).getCapitalProvID() >= 0 && CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getCivId() == nCivID) {
            CFG.core
               .getProv(CFG.core.getCiv(nCivID).getCapitalProvID())
               .setEco(CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getEco() + GameValues.gvTribal.CIVILIZE_ECONOMY_BONUS_CAPITAL);
            CFG.core
               .getProv(CFG.core.getCiv(nCivID).getCapitalProvID())
               .getPop()
               .setPopulationOfCivID(
                  nCivID,
                  CFG.core.getProv(CFG.core.getCiv(nCivID).getCapitalProvID()).getPop().getPopulationOfCivID(nCivID)
                     + GameValues.gvTribal.CIVILIZE_POPULATION_BONUS_CAPITAL
               );
         }

         if (CFG.core.getPlayerIDbyCivID(nCivID) >= 0) {
            Core.addSimpleTask(new Core.SimpleTask("CivilizeLoadFlag" + nCivID) {
               @Override
               public void update() {
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).loadPlayersFlag();
               }
            });
         }

         CFG.mapModesManager.disableAllViews();

         for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
            CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).setFromCivID(0);
         }

         CFG.palletManager.loadCivilizationStandardColor(nCivID);
         if (CFG.core.getCiv(nCivID).getNumOfNeighboringNeutralProvinces() > 0) {
            List<Integer> possibleProvinces = new ArrayList<>();

            for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
               for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvincesSize(); j++) {
                  possibleProvinces.add(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getNeighProvinces(j));
               }
            }

            if (!possibleProvinces.isEmpty()) {
               CFG.core.getProv(possibleProvinces.get(CFG.oR.nextInt(possibleProvinces.size()))).setCivId(nCivID, false);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void sendTechPointsMessages() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            if (CFG.core.getCiv(i).civGD.techPoints.getPointsLeft(i) > 0) {
               CFG.core.getCiv(i).getCivDiploGD().messageBox.addMessage(new Message_TechPoints(i));
            }

            if (CFG.core.getCiv(i).getIsPlayer()) {
               CFG.core.getCiv(i).getCivDiploGD().messageBox.addMessage(new Message_OpenBudget(i));
            }
         }
      }
   }

   public static void sendUncivilizedMessages() {
      for (int a = 0; a < CFG.core.getPlayersSize(); a++) {
         if (CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getNumOfProvs() > 0
            && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getIdeology()).CAN_BECOME_CIVILIZED >= 0) {
            CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getCivDiploGD().messageBox.addMessage(new Message_Uncivilized(CFG.core.getPlayer(a).getCivId()));
         }
      }
   }

   public static void sendLowHappiness() {
      for (int a = 0; a < CFG.core.getPlayersSize(); a++) {
         if (CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getNumOfProvs() > 0) {
            if (CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).getHappiness() < GameValues.gvHappiness.SEND_MESSAGE_LOW_HAPPINESS_IF_BELOW) {
               CFG.core
                  .getCiv(CFG.core.getPlayer(a).getCivId())
                  .getCivDiploGD()
                  .messageBox
                  .addMessage(new Message_LowHappiness(CFG.core.getPlayer(a).getCivId(), 0));
            }

            if (!CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).provincesWithLowStability.isEmpty()) {
               boolean sendLowStability = false;

               for (int j = CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).provincesWithLowStability.size() - 1; j >= 0; j--) {
                  if (CFG.core.getProv(CFG.core.getCiv(CFG.core.getPlayer(a).getCivId()).provincesWithLowStability.get(j)).getProviStability()
                     < GameValues.gvStability.SEND_MESSAGE_LOW_STABILITY_IF_BELOW) {
                     sendLowStability = true;
                     break;
                  }
               }

               if (sendLowStability) {
                  CFG.core
                     .getCiv(CFG.core.getPlayer(a).getCivId())
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(new Message_LowStability(CFG.core.getPlayer(a).getCivId(), 0));
               }
            }
         }
      }
   }

   public static int propagandaCost_AllProvinces(int civID) {
      int out = 0;

      for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
         out += propagandaCost(civID, CFG.core.getCiv(civID).getProvID(i));
      }

      return out;
   }

   public static int propagandaCost(int civID, int provinceID) {
      int festivalCost = Festival.festivalCost(provinceID);
      int capitalID = Math.max(CFG.core.getCiv(civID).getCapitalProvID(), 0);
      return (int)(
         GameValues.gvPropaganda.PROPAGANDA_COST_GOLD_BASE
            + festivalCost * GameValues.gvPropaganda.PROPAGANDA_COST_GOLD_COST_OF_FESTIVAL_MODIFIER
            + festivalCost * Distance.getDistanceFromCapital_PercOfMax(capitalID, provinceID) * GameValues.gvPropaganda.PROPAGANDA_COST_GOLD_DISTANCE_MODIFIER
      );
   }

   public static int propagandaCost(int civID, List<Integer> provinces) {
      int out = 0;
      int capitalID = Math.max(CFG.core.getCiv(civID).getCapitalProvID(), 0);

      for (int i = 0; i < provinces.size(); i++) {
         int festivalCost = Festival.festivalCost(provinces.get(i));
         out += (int)(
            GameValues.gvPropaganda.PROPAGANDA_COST_GOLD_BASE
               + festivalCost * GameValues.gvPropaganda.PROPAGANDA_COST_GOLD_COST_OF_FESTIVAL_MODIFIER
               + festivalCost
                  * Distance.getDistanceFromCapital_PercOfMax(capitalID, provinces.get(i))
                  * GameValues.gvPropaganda.PROPAGANDA_COST_GOLD_DISTANCE_MODIFIER
         );
      }

      return out;
   }

   public static int propagandaCostDiplomacy_AllProvinces(int civID) {
      int out = 0;

      for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
         out += propagandaCostDiplomacy();
      }

      return out;
   }

   public static int propagandaCostDiplomacy() {
      return GameValues.gvPropaganda.PROPAGANDA_COST_DIPLOMACY;
   }

   public static int propagandaCostDiplomacy(List<Integer> provinces) {
      return propagandaCostDiplomacy() * provinces.size();
   }

   public static boolean spreadPropaganda(int byCivID, int civID, List<Integer> provinces) {
      int costGold = propagandaCost(byCivID, provinces);
      int costDiplo = propagandaCostDiplomacy(provinces);
      if (CFG.core.getCiv(byCivID).getGold() < costGold) {
         return false;
      }

      if (CFG.core.getCiv(byCivID).getDiploPoints() < costDiplo) {
         return false;
      }

      CFG.core.getCiv(byCivID).setGold(CFG.core.getCiv(byCivID).getGold() - costGold);
      CFG.core.getCiv(byCivID).setDiploPoints(CFG.core.getCiv(byCivID).getDiploPoints() - costDiplo);

      for (int i = provinces.size() - 1; i >= 0; i--) {
         Propaganda nPropaganda = new Propaganda(byCivID, provinces.get(i), GameCalendar.TURNID + GameValues.gvPropaganda.PROPAGANDA_TURNS);
         CFG.core.addPropaganda(nPropaganda);
      }

      if (CFG.core.getCiv(byCivID).getIsPlayer()) {
         try {
            for (int i = 0; i < provinces.size(); i++) {
               Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(byCivID), provinces.get(i), CFG.COLOR_NEGATIVE_2);
            }
         } catch (Exception var7) {
         }
      }

      return true;
   }

   public static boolean spreadPropaganda_AllProvinces(int byCivID, int civID) {
      if (byCivID == civID) {
         return false;
      }

      int out = 0;
      List<Integer> provinces = new ArrayList<>();

      for (int i = 0; i < CFG.core.getCiv(civID).getNumOfProvs(); i++) {
         if (CFG.core.getProv(CFG.core.getCiv(civID).getProvID(i)).getHappi() > 0.01F) {
            provinces.add(CFG.core.getCiv(civID).getProvID(i));
         }
      }

      while (!provinces.isEmpty()) {
         int bestID = 0;

         for (int a = provinces.size() - 1; a > 0; a--) {
            if (CFG.core.getProv(provinces.get(a)).getHappi() > CFG.core.getProv(provinces.get(bestID)).getHappi()
               && CFG.core.isPropagandaOrganized(provinces.get(a)) < 0) {
               bestID = a;
            }
         }

         if (CFG.core.isPropagandaOrganized(provinces.get(bestID)) > 0 || !spreadPropaganda(byCivID, civID, provinces.get(bestID))) {
            break;
         }

         out++;
         provinces.remove(bestID);
      }

      while (!provinces.isEmpty()) {
         int bestID = 0;

         for (int a = provinces.size() - 1; a > 0; a--) {
            if (CFG.core.isPropagandaOrganized(provinces.get(a)) < CFG.core.isPropagandaOrganized(provinces.get(bestID))) {
               bestID = a;
            }
         }

         if (!spreadPropaganda(byCivID, civID, provinces.get(bestID))) {
            break;
         }

         out++;
         provinces.remove(bestID);
      }

      if (out > 0 && byCivID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
         CFG.menus
            .rebuildMenu_InGame_Infobox(
               CFG.lang.get("SpreadPropaganda") + ": " + CFG.core.getCiv(civID).getCivName(),
               CFG.lang.get("Provinces") + ": " + CFG.getNumberWthSpaces("" + out),
               Images.infoDiplomacy
            );
         CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      }

      return out > 0;
   }

   public static boolean spreadPropaganda(int byCivID, int civID, int provinceID) {
      int costGold = propagandaCost(byCivID, provinceID);
      int costDiplo = propagandaCostDiplomacy();
      if (CFG.core.getCiv(byCivID).getGold() < costGold) {
         return false;
      }

      if (CFG.core.getCiv(byCivID).getDiploPoints() < costDiplo) {
         return false;
      }

      CFG.core.getCiv(byCivID).setGold(CFG.core.getCiv(byCivID).getGold() - costGold);
      CFG.core.getCiv(byCivID).setDiploPoints(CFG.core.getCiv(byCivID).getDiploPoints() - costDiplo);
      Propaganda nPropaganda = new Propaganda(byCivID, provinceID, GameCalendar.TURNID + GameValues.gvPropaganda.PROPAGANDA_TURNS);
      CFG.core.addPropaganda(nPropaganda);
      if (CFG.core.getCiv(byCivID).getIsPlayer()) {
         try {
            Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(byCivID), provinceID, CFG.COLOR_NEGATIVE_2);
         } catch (Exception var7) {
         }
      }

      return true;
   }

   public static final int getCostOfCurrentDiplomaticActions(int nCivID) {
      int out = 0;
      if (CFG.core.getCiv(nCivID).getAlliance() > 0 && CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilizationsSize() > 1) {
         out += GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_ALLIANCE;
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0 && i != nCivID) {
            if (CFG.core.getCivNonAggressionPact(nCivID, i) > 0) {
               out += GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_NONAGGRESSION;
            }

            if (CFG.core.getGuarantee(nCivID, i) > 0) {
               out += GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_GUARANTEE;
            }

            if (CFG.core.getDefensivePact(nCivID, i) > 0) {
               out += GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_DEFENSIVE_PACT;
            }

            if (CFG.core.getMilitaryAccess(nCivID, i) > 0) {
               out += GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_MILITARY_ACCESS;
            }

            out += GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_VASSAL * CFG.core.getCiv(nCivID).civGD.iVassalsSize;
            out += getCostOfFriendlyCivs(nCivID);
         }
      }

      return out;
   }

   public static final int getCostOfFriendlyCivs(int nCivID) {
      return GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_FRIENDLY_CIV * CFG.core.getCiv(nCivID).getFriendlyCivsSize();
   }

   public static final int getCostOfCurrentDiplomaticActionsUpdate(int nCivID) {
      int out = 0;
      if (CFG.core.getCiv(nCivID).getAlliance() > 0 && CFG.core.getAlliance(CFG.core.getCiv(nCivID).getAlliance()).getCivilizationsSize() > 1) {
         out += GameValues.gvDiplomacyPoints.DIPLOMACY_COST_PER_ALLIANCE;
      }

      return out;
   }

   public static final void updateGoldenAge() {
      float militarySpending = 0.0F;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            CFG.core
               .getCiv(i)
               .setGoldenAge_Prosperity(
                  CFG.core.getCiv(i).getGoldenAge_Prosperity()
                     + (int)(
                        (CFG.core.getCiv(i).getSpendingGoodsB() - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(i).getIdeology()).getMin_Goods(i))
                           * 100.0F
                           * GameValues.gvGoldenAge.GOLDEN_AGE_PROSPERITY_PROGRESS_MODIFIER
                     )
                     + (int)(
                        (CFG.core.getCiv(i).getSpendingInvestmentsB() - CFG.ideologiesMgr.getInvestments(CFG.core.getCiv(i).getIdeology(), i))
                           * 100.0F
                           * GameValues.gvGoldenAge.GOLDEN_AGE_PROSPERITY_PROGRESS_MODIFIER
                     )
               );
            CFG.core
               .getCiv(i)
               .setGoldenAge_Science(
                  CFG.core.getCiv(i).getGoldenAge_Science()
                     + (int)(CFG.core.getCiv(i).getSpendingResearchB() * 100.0F * GameValues.gvGoldenAge.GOLDEN_AGE_SCIENCE_PROGRESS_MODIFIER)
               );
            militarySpending = CFG.gameUpdate.getMilitarySpending2(i, CFG.core.getCiv(i).iBudget);
            CFG.core
               .getCiv(i)
               .setGoldenAge_Military(
                  CFG.core.getCiv(i).getGoldenAge_Military()
                     + (int)(CFG.gameUpdate.getMilitarySpending(i, CFG.core.getCiv(i).iBudget) * GameValues.gvGoldenAge.GOLDEN_AGE_MILITARY_PROGRESS_MODIFIER)
               );
            CFG.core
               .addArmyExperience(
                  i,
                  Math.min(GameValues.gvMilitary.ARMY_EXPERIENCE_MILITARY_SPENDING_MAX_VALUE, militarySpending)
                     * GameValues.gvMilitary.ARMY_EXPERIENCE_MILITARY_SPENDING_MODIFIER
               );
         }
      }

      if (GameCalendar.TURNID % GameValues.gvGoldenAge.GOLDEN_AGE_UPDATE_EVERY_X_TURNS == GameValues.gvGoldenAge.GOLDEN_AGE_SCIENCE_UPDATE_TURN) {
         if (getNumOfCivsInTheGame() > GameValues.gvGoldenAge.GOLDEN_AGE_MIN_NUM_OF_CIVS) {
            int nAverageScore = 0;
            int nCivs = 0;

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  nAverageScore += CFG.core.getCiv(i).getGoldenAge_Science();
                  nCivs++;
               }
            }

            float fAverage = (float)Math.ceil((float)nAverageScore / Math.max(nCivs, 1));
            List<Integer> tCivs = new ArrayList<>();
            int toRand = 0;

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getGoldenAge_Science() >= fAverage) {
                  toRand += CFG.core.getCiv(i).getGoldenAge_Science();
                  tCivs.add(i);
               }
            }

            if (toRand > 0) {
               toRand = CFG.oR.nextInt(toRand);
               int i = 0;
               int counted = 0;

               while (i < tCivs.size()) {
                  if (toRand >= counted && toRand < counted + CFG.core.getCiv(tCivs.get(i)).getGoldenAge_Science()) {
                     goldenAge_Science(tCivs.get(i));
                     CFG.core.getCiv(tCivs.get(i)).setGoldenAge_Science(0);
                     break;
                  }

                  counted += CFG.core.getCiv(tCivs.get(i)).getGoldenAge_Science();
                  i++;
               }
            }

            tCivs.clear();

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core
                  .getCiv(i)
                  .setGoldenAge_Science((int)(CFG.core.getCiv(i).getGoldenAge_Science() * GameValues.gvGoldenAge.GOLDEN_AGE_SCIENCE_DECAY_PER_UPDATE));
            }
         } else {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core
                  .getCiv(i)
                  .setGoldenAge_Science((int)(CFG.core.getCiv(i).getGoldenAge_Science() * GameValues.gvGoldenAge.GOLDEN_AGE_SCIENCE_DECAY_PER_UPDATE / 2.0F));
            }
         }
      }

      if (GameCalendar.TURNID % GameValues.gvGoldenAge.GOLDEN_AGE_UPDATE_EVERY_X_TURNS == GameValues.gvGoldenAge.GOLDEN_AGE_MILITARY_UPDATE_TURN) {
         if (getNumOfCivsInTheGame() > GameValues.gvGoldenAge.GOLDEN_AGE_MIN_NUM_OF_CIVS) {
            int nAverageScore = 0;
            int nCivs = 0;

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  nAverageScore += CFG.core.getCiv(i).getGoldenAge_Military();
                  nCivs++;
               }
            }

            float fAverage = (float)Math.ceil((float)nAverageScore / Math.max(nCivs, 1));
            List<Integer> tCivs = new ArrayList<>();
            int toRand = 0;

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getGoldenAge_Military() >= fAverage) {
                  toRand += CFG.core.getCiv(i).getGoldenAge_Military();
                  tCivs.add(i);
               }
            }

            if (toRand > 0) {
               toRand = CFG.oR.nextInt(toRand);
               int i = 0;
               int counted = 0;

               while (i < tCivs.size()) {
                  if (toRand >= counted && toRand < counted + CFG.core.getCiv(tCivs.get(i)).getGoldenAge_Military()) {
                     goldenAge_Military(tCivs.get(i));
                     CFG.core.getCiv(tCivs.get(i)).setGoldenAge_Military(0);
                     break;
                  }

                  counted += CFG.core.getCiv(tCivs.get(i)).getGoldenAge_Military();
                  i++;
               }
            }

            tCivs.clear();

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core
                  .getCiv(i)
                  .setGoldenAge_Military((int)(CFG.core.getCiv(i).getGoldenAge_Military() * GameValues.gvGoldenAge.GOLDEN_AGE_MILITARY_DECAY_PER_UPDATE));
            }
         } else {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core
                  .getCiv(i)
                  .setGoldenAge_Military((int)(CFG.core.getCiv(i).getGoldenAge_Military() * GameValues.gvGoldenAge.GOLDEN_AGE_MILITARY_DECAY_PER_UPDATE / 2.0F));
            }
         }
      }

      if (GameCalendar.TURNID % GameValues.gvGoldenAge.GOLDEN_AGE_UPDATE_EVERY_X_TURNS == GameValues.gvGoldenAge.GOLDEN_AGE_PROSPERITY_UPDATE_TURN) {
         if (getNumOfCivsInTheGame() > GameValues.gvGoldenAge.GOLDEN_AGE_MIN_NUM_OF_CIVS) {
            int nAverageScore = 0;
            int nCivs = 0;

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  nAverageScore += CFG.core.getCiv(i).getGoldenAge_Prosperity();
                  nCivs++;
               }
            }

            float fAverage = (float)Math.ceil((float)nAverageScore / Math.max(nCivs, 1));
            List<Integer> tCivs = new ArrayList<>();
            int toRand = 0;

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getGoldenAge_Prosperity() >= fAverage) {
                  toRand += CFG.core.getCiv(i).getGoldenAge_Prosperity();
                  tCivs.add(i);
               }
            }

            if (toRand > 0) {
               toRand = CFG.oR.nextInt(toRand);
               int i = 0;
               int counted = 0;

               while (i < tCivs.size()) {
                  if (toRand >= counted && toRand < counted + CFG.core.getCiv(tCivs.get(i)).getGoldenAge_Prosperity()) {
                     goldenAge_Prosperity(tCivs.get(i));
                     CFG.core.getCiv(tCivs.get(i)).setGoldenAge_Prosperity(0);
                     break;
                  }

                  counted += CFG.core.getCiv(tCivs.get(i)).getGoldenAge_Prosperity();
                  i++;
               }
            }

            tCivs.clear();

            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core
                  .getCiv(i)
                  .setGoldenAge_Prosperity((int)(CFG.core.getCiv(i).getGoldenAge_Prosperity() * GameValues.gvGoldenAge.GOLDEN_AGE_PROSPERITY_DECAY_PER_UPDATE));
            }
         } else {
            for (int i = 1; i < CFG.core.getCivsSize(); i++) {
               CFG.core
                  .getCiv(i)
                  .setGoldenAge_Prosperity(
                     (int)(CFG.core.getCiv(i).getGoldenAge_Prosperity() * GameValues.gvGoldenAge.GOLDEN_AGE_PROSPERITY_DECAY_PER_UPDATE / 2.0F)
                  );
            }
         }
      }
   }

   public static int getNumOfCivsInTheGame() {
      int nCivs = 0;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            nCivs++;
         }
      }

      return nCivs;
   }

   public static final void goldenAge_Prosperity(int nCivID) {
      CivBonus_GameData nGodlenAge = new CivBonus_GameData();
      nGodlenAge.iTurnsLeft = GameValues.gvGoldenAgeProsperity.NUM_OF_TURNS;
      nGodlenAge.BONUS_TYPE = CivBonus_Type.GOLDEN_AGE_PROSPERITY;
      nGodlenAge.fModifier_PopGrowth = GameValues.gvGoldenAgeProsperity.POP_GROWTH_BASE
         + CFG.oR.nextInt(GameValues.gvGoldenAgeProsperity.POP_GROWTH_RANDOM_100) / 100.0F;
      nGodlenAge.fModifier_EconomyGrowth = GameValues.gvGoldenAgeProsperity.ECO_GROWTH_BASE
         + CFG.oR.nextInt(GameValues.gvGoldenAgeProsperity.ECO_GROWTH_RANDOM_100) / 100.0F;
      nGodlenAge.fModifier_IncomeTaxation = GameValues.gvGoldenAgeProsperity.INCOME_TAXATION_BASE
         + CFG.oR.nextInt(GameValues.gvGoldenAgeProsperity.INCOME_TAXATION_RANDOM_100) / 100.0F;
      if (CFG.core.getCiv(nCivID).addNewBonus(nGodlenAge) && CFG.core.getCiv(nCivID).getIsPlayer()) {
         CFG.core.getCiv(nCivID).getCivDiploGD().messageBox.addMessage(new Message_GoldenAge(nCivID, nGodlenAge.iTurnsLeft));
      }
   }

   public static final void goldenAge_Military(int nCivID) {
      CivBonus_GameData nGodlenAge = new CivBonus_GameData();
      nGodlenAge.iTurnsLeft = GameValues.gvGoldenAgeMilitary.NUM_OF_TURNS;
      nGodlenAge.BONUS_TYPE = CivBonus_Type.GOLDEN_AGE_MILITARY;
      nGodlenAge.fModifier_AttackBonus = GameValues.gvGoldenAgeMilitary.ATTACK_BONUS_BASE
         + CFG.oR.nextInt(GameValues.gvGoldenAgeMilitary.ATTACK_BONUS_RANDOM_100) / 100.0F;
      nGodlenAge.fModifier_MilitaryUpkeep = GameValues.gvGoldenAgeMilitary.MILITARY_UPKEEP_BASE
         - CFG.oR.nextInt(GameValues.gvGoldenAgeMilitary.MILITARY_UPKEEP_RANDOM_100) / 100.0F;
      nGodlenAge.fModifier_MovementPoints = GameValues.gvGoldenAgeMilitary.MOVEMENT_POINTS_BASE
         + CFG.oR.nextInt(GameValues.gvGoldenAgeMilitary.MOVEMENT_POINTS_RANDOM_100) / 100.0F;
      if (CFG.core.getCiv(nCivID).addNewBonus(nGodlenAge) && CFG.core.getCiv(nCivID).getIsPlayer()) {
         CFG.core.getCiv(nCivID).getCivDiploGD().messageBox.addMessage(new Message_GoldenAgeMilitary(nCivID, nGodlenAge.iTurnsLeft));
      }
   }

   public static final void goldenAge_Science(int nCivID) {
      CivBonus_GameData nGodlenAge = new CivBonus_GameData();
      nGodlenAge.iTurnsLeft = GameValues.gvGoldenAgeScience.NUM_OF_TURNS;
      nGodlenAge.BONUS_TYPE = CivBonus_Type.GOLDEN_AGE_SCIENCE;
      nGodlenAge.fModifier_Research = GameValues.gvGoldenAgeScience.RESEARCH_BASE + CFG.oR.nextInt(GameValues.gvGoldenAgeScience.RESEARCH_RANDOM_100) / 100.0F;
      nGodlenAge.fModifier_DefenseBonus = GameValues.gvGoldenAgeScience.DEFENSE_BONUS_BASE
         + CFG.oR.nextInt(GameValues.gvGoldenAgeScience.DEFENSE_BONUS_RANDOM_100) / 100.0F;
      nGodlenAge.fModifier_IncomeProduction = GameValues.gvGoldenAgeScience.INCOME_PRODUCTION_BASE
         + CFG.oR.nextInt(GameValues.gvGoldenAgeScience.INCOME_PRODUCTION_RANDOM_100) / 100.0F;
      if (CFG.core.getCiv(nCivID).addNewBonus(nGodlenAge) && CFG.core.getCiv(nCivID).getIsPlayer()) {
         CFG.core.getCiv(nCivID).getCivDiploGD().messageBox.addMessage(new Message_GoldenAgeScience(nCivID, nGodlenAge.iTurnsLeft));
      }
   }

   public static boolean changeAdministrationPolicy(int civID, int toPolicyID) {
      if (CFG.core.getCiv(civID).getGold() < CFG.ideologiesMgr.getChangeAdministrationPolicyCost(civID)) {
         return false;
      }

      if (toPolicyID < 0) {
         return false;
      }

      CFG.core.getCiv(civID).setGold(CFG.core.getCiv(civID).getGold() - Math.max(1, CFG.ideologiesMgr.getChangeAdministrationPolicyCost(civID)));
      CFG.core.getCiv(civID).civGD.policyID = toPolicyID;
      return true;
   }

   public static final void sendAllianceProposal(int iToCivID, int iFromCivID) {
      if (CFG.core.getCiv(iToCivID).getAlliance() > 0 && CFG.core.getAlliance(CFG.core.getCiv(iToCivID).getAlliance()).getCivilizationsSize() > 0) {
         CFG.core
            .getCiv(CFG.core.getAlliance(CFG.core.getCiv(iToCivID).getAlliance()).getCivilization(0))
            .getCivDiploGD()
            .messageBox
            .addMessage(new Message(iFromCivID, 0));
      } else {
         CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message(iFromCivID, 0));
      }

      CFG.core
         .getCiv(iFromCivID)
         .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvAllianceOffer.COST_OFFER_ALLIANCE_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.JOIN_ALLIANCE));
      }
   }

   public static final void declineAllianceProposal(int iCivID, int iFromCivID) {
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Alliance_Denied(iCivID));
      }
   }

   public static final void acceptAllianceProposal(int iCivID, int iFromCivID) {
      if (CFG.core.getCiv(iCivID).getAlliance() == 0 && CFG.core.getCiv(iFromCivID).getAlliance() == 0) {
         CFG.core.addAlliance(CFG.getRandomAllianceName(0));
         int tempAllianceID = CFG.core.getAlliancesSize() - 1;
         if (CFG.core.getCiv(iCivID).getIsPlayer()) {
            CFG.core.getAlliance(tempAllianceID).addCivilization(iCivID);
            CFG.core.getAlliance(tempAllianceID).addCivilization(iFromCivID);
         } else if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
            CFG.core.getAlliance(tempAllianceID).addCivilization(iFromCivID);
            CFG.core.getAlliance(tempAllianceID).addCivilization(iCivID);
         } else {
            CFG.core.getAlliance(tempAllianceID).addCivilization(iCivID);
            CFG.core.getAlliance(tempAllianceID).addCivilization(iFromCivID);
         }

         CFG.core.getCiv(iCivID).setAlliance(tempAllianceID);
         CFG.core.getCiv(iFromCivID).setAlliance(tempAllianceID);
         CFG.historyManager.addHistoryLog(new HistoryLog_JoinAlliance(iCivID, tempAllianceID));
         CFG.historyManager.addHistoryLog(new HistoryLog_JoinAlliance(iFromCivID, tempAllianceID));
      } else if (CFG.core.getCiv(iFromCivID).getAlliance() > 0 && CFG.core.getCiv(iCivID).getAlliance() == 0) {
         CFG.core.getAlliance(CFG.core.getCiv(iFromCivID).getAlliance()).addCivilization(iCivID);
         CFG.core.getCiv(iCivID).setAlliance(CFG.core.getCiv(iFromCivID).getAlliance());
         CFG.historyManager.addHistoryLog(new HistoryLog_JoinAlliance(iCivID, CFG.core.getCiv(iFromCivID).getAlliance()));
      } else if (CFG.core.getCiv(iCivID).getAlliance() > 0 && CFG.core.getCiv(iFromCivID).getAlliance() == 0) {
         CFG.core.getAlliance(CFG.core.getCiv(iCivID).getAlliance()).addCivilization(iFromCivID);
         CFG.core.getCiv(iFromCivID).setAlliance(CFG.core.getCiv(iCivID).getAlliance());
         CFG.historyManager.addHistoryLog(new HistoryLog_JoinAlliance(iFromCivID, CFG.core.getCiv(iCivID).getAlliance()));
      } else {
         CFG.core.getAlliance(CFG.core.getCiv(iCivID).getAlliance()).removeCivilization(iCivID);
         CFG.core.getAlliance(CFG.core.getCiv(iFromCivID).getAlliance()).addCivilization(iCivID);
         CFG.core.getCiv(iCivID).setAlliance(CFG.core.getCiv(iFromCivID).getAlliance());
         CFG.core.getCiv(iCivID).setAlliance(CFG.core.getCiv(iFromCivID).getAlliance());
      }

      if (CFG.core.getCiv(iCivID).getIsPlayer()) {
         CFG.gameAction.buildFogOfWar(CFG.core.getPlayerIDbyCivID(iCivID));
         CFG.core.getPlayer(CFG.core.getPlayerIDbyCivID(iCivID)).buildMetProvsAndCivs();
      }

      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.gameAction.buildFogOfWar(CFG.core.getPlayerIDbyCivID(iFromCivID));
         CFG.core.getPlayer(CFG.core.getPlayerIDbyCivID(iFromCivID)).buildMetProvsAndCivs();
      }

      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Alliance_Accepted(iCivID));
   }

   public static int getAllianceProposal_Positive(int nCivA, int nCivB) {
      int out = 0;
      out += getAllianceProposal_Positive_Opinion(nCivA, nCivB);
      out += getAllianceProposal_Positive_Government(nCivA, nCivB);
      out += getAllianceProposal_Positive_Religion(nCivA, nCivB);
      if (getAllianceProposal_CivStrength(nCivA, nCivB) > 0) {
         out += getAllianceProposal_CivStrength(nCivA, nCivB);
      }

      return out + getAllianceProposal_Positive_HRE(nCivA, nCivB);
   }

   public static int getAllianceProposal_Negative(int nCivA, int nCivB) {
      int out = 0;
      out += getAllianceProposal_Negative_Opinion(nCivA, nCivB);
      out += getAllianceProposal_Negative_Government(nCivA, nCivB);
      out += getAllianceProposal_Negative_Religion(nCivA, nCivB);
      out += getAllianceProposal_Negative_HRE(nCivA, nCivB);
      out += getAllianceProposal_Negative_PowerfulAllies(nCivA, nCivB);
      out += getAllianceProposal_Negative_PowerfulAllies(nCivB, nCivA);
      out += getAllianceProposal_Negative_CivIsAtWar(nCivA);
      out += getAllianceProposal_Negative_EmbassyClosed(nCivA, nCivB);
      out += getAllianceProposal_Negative_HaveACore(nCivA, nCivB);
      out += getAllianceProposal_Negative_IsAVassal(nCivA, nCivB);
      out += getAllianceProposal_Negative_Distance(nCivA, nCivB);
      if (getAllianceProposal_CivStrength(nCivA, nCivB) < 0) {
         out += getAllianceProposal_CivStrength(nCivA, nCivB);
      }

      return out;
   }

   public static int getAllianceProposal_Positive_HRE(int nCivA, int nCivB) {
      return CFG.core.getCiv(nCivA).getIsPartOfHolyRomanEmpire() && CFG.core.getCiv(nCivB).getIsPartOfHolyRomanEmpire()
         ? GameValues.gvAllianceOffer.SCORE_POSITIVE_HRE
         : 0;
   }

   public static int getAllianceProposal_Positive_Opinion(int nCivA, int nCivB) {
      return CFG.core.getCivRelationOfCivB(nCivB, nCivA) - CFG.core.getCiv(nCivB).RESPONSE_ALLIANCE_OPINION > 0.0F
         ? (int)(
            (CFG.core.getCivRelationOfCivB(nCivB, nCivA) - CFG.core.getCiv(nCivB).RESPONSE_ALLIANCE_OPINION)
               * GameValues.gvAllianceOffer.SCORE_POSITIVE_RELATION_MODIFIER
         )
         : 0;
   }

   public static int getAllianceProposal_Positive_Government(int nCivA, int nCivB) {
      if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivA).getIdeology()).GOV_GROUP_ID
         == CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivB).getIdeology()).GOV_GROUP_ID) {
         return CFG.core.getCiv(nCivA).getIdeology() == CFG.core.getCiv(nCivB).getIdeology()
            ? GameValues.gvAllianceOffer.SCORE_POSITIVE_SAME_GOVERNMENT
            : GameValues.gvAllianceOffer.SCORE_POSITIVE_SAME_GOVERNMENT_GROUP;
      } else {
         return GameValues.gvAllianceOffer.SCORE_POSITIVE_DIFFERENT_GOVERNMENT;
      }
   }

   public static int getAllianceProposal_Positive_Religion(int nCivA, int nCivB) {
      if (CFG.religionManager.getReligion(CFG.core.getCiv(nCivA).getReligionID()).ReligionGroupID
         == CFG.religionManager.getReligion(CFG.core.getCiv(nCivB).getReligionID()).ReligionGroupID) {
         return CFG.core.getCiv(nCivA).getReligionID() == CFG.core.getCiv(nCivB).getReligionID()
            ? GameValues.gvAllianceOffer.SCORE_POSITIVE_SAME_RELIGION
            : GameValues.gvAllianceOffer.SCORE_POSITIVE_SAME_RELIGION_GROUP;
      } else {
         return GameValues.gvAllianceOffer.SCORE_POSITIVE_DIFFERENT_RELIGION;
      }
   }

   public static int getAllianceProposal_CivStrength(int nCivA, int nCivB) {
      return (int)(
         -CFG.core.getCiv(nCivB).RESPONSE_ALLIANCE_STRENGTH / 2.0F
            + CFG.core.getCiv(nCivB).RESPONSE_ALLIANCE_STRENGTH
               / 2.0F
               * Math.min((float)CFG.core.getCiv(nCivA).getRankScore() / CFG.core.getCiv(nCivB).getRankScore(), 2.0F)
      );
   }

   public static int getAllianceProposal_Negative_Opinion(int nCivA, int nCivB) {
      return CFG.core.getCivRelationOfCivB(nCivB, nCivA) - CFG.core.getCiv(nCivB).RESPONSE_ALLIANCE_OPINION < 0.0F
         ? (int)(
            (CFG.core.getCivRelationOfCivB(nCivB, nCivA) - CFG.core.getCiv(nCivB).RESPONSE_ALLIANCE_OPINION)
                  * GameValues.gvAllianceOffer.SCORE_NEGATIVE_RELATION_MODIFIER
               - (
                  CFG.core.getCivRelationOfCivB(nCivB, nCivA) < GameValues.gvAllianceOffer.SCORE_NEGATIVE_RELATION_BELOW_X_VALUE
                     ? GameValues.gvAllianceOffer.SCORE_NEGATIVE_RELATION_BELOW_X_PENALTY
                     : 0
               )
         )
         : 0;
   }

   public static int getAllianceProposal_Negative_HRE(int nCivA, int nCivB) {
      return (!CFG.core.getCiv(nCivA).getIsPartOfHolyRomanEmpire() || CFG.core.getCiv(nCivB).getIsPartOfHolyRomanEmpire())
            && (CFG.core.getCiv(nCivA).getIsPartOfHolyRomanEmpire() || !CFG.core.getCiv(nCivB).getIsPartOfHolyRomanEmpire())
         ? 0
         : GameValues.gvAllianceOffer.SCORE_NEGATIVE_HRE_MEMBERSHIP_DIFFERENCE;
   }

   public static int getAllianceProposal_Negative_Government(int nCivA, int nCivB) {
      if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivA).getIdeology()).GOV_GROUP_ID
         == CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivB).getIdeology()).GOV_GROUP_ID) {
         return CFG.core.getCiv(nCivA).getIdeology() == CFG.core.getCiv(nCivB).getIdeology()
            ? 0
            : GameValues.gvAllianceOffer.SCORE_NEGATIVE_GOVERNMENT_SAME_GROUP;
      } else {
         return CFG.core.getCiv(nCivA).getIdeology() != CFG.core.getCiv(nCivB).getIdeology()
            ? GameValues.gvAllianceOffer.SCORE_NEGATIVE_GOVERNMENT_DIFFERENT_GROUP_AND_GOVERNMENT
            : 0;
      }
   }

   public static int getAllianceProposal_Negative_Religion(int nCivA, int nCivB) {
      if (CFG.religionManager.getReligion(CFG.core.getCiv(nCivA).getReligionID()).ReligionGroupID
         == CFG.religionManager.getReligion(CFG.core.getCiv(nCivB).getReligionID()).ReligionGroupID) {
         return CFG.core.getCiv(nCivA).getReligionID() == CFG.core.getCiv(nCivB).getReligionID()
            ? 0
            : GameValues.gvAllianceOffer.SCORE_NEGATIVE_RELIGION_SAME_GROUP;
      } else {
         return CFG.core.getCiv(nCivA).getReligionID() != CFG.core.getCiv(nCivB).getReligionID()
            ? GameValues.gvAllianceOffer.SCORE_NEGATIVE_RELIGION_DIFFERENT_GROUP_AND_RELIGION
            : 0;
      }
   }

   public static int getAllianceProposal_Negative_PowerfulAllies(int nCivA, int nCivB) {
      int out = 0;

      try {
         if (CFG.core.getCiv(nCivA).getAlliance() > 0) {
            for (int i = 0; i < CFG.core.getAlliance(CFG.core.getCiv(nCivA).getAlliance()).getCivilizationsSize(); i++) {
               if (nCivA != CFG.core.getAlliance(CFG.core.getCiv(nCivA).getAlliance()).getCivilization(i)) {
                  out -= (int)Math.min(
                     GameValues.gvAllianceOffer.SCORE_NEGATIVE_POWERFUL_ALLIES_ALLY_RANK_PENALTY_LIMIT,
                     GameValues.gvAllianceOffer.SCORE_NEGATIVE_POWERFUL_ALLIES_ALLY_RANK_PENALTY_MULTIPLIER
                        * (
                           (float)CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(nCivA).getAlliance()).getCivilization(i)).getRankScore()
                              / CFG.core.getCiv(nCivA).getRankScore()
                        )
                  );
                  out += (int)(
                     getAllianceProposal_Negative_Opinion(nCivB, CFG.core.getAlliance(CFG.core.getCiv(nCivA).getAlliance()).getCivilization(i))
                        * GameValues.gvAllianceOffer.SCORE_NEGATIVE_POWERFUL_ALLIES_OPINION_WEIGHT
                  );
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      for (int i = 0; i < CFG.core.getCivsSize(); i++) {
         if (i != nCivA && CFG.core.getCiv(i).getPuppetOfCiv() == nCivA && CFG.core.getCiv(nCivA).getNumOfProvs() > 0) {
            out--;
         }
      }

      return out;
   }

   public static int getAllianceProposal_Negative_CivIsAtWar(int nCivA) {
      return CFG.core.getCiv(nCivA).isAtWarC() ? GameValues.gvAllianceOffer.SCORE_NEGATIVE_CIV_AT_WAR : 0;
   }

   public static int getAllianceProposal_Negative_EmbassyClosed(int nCivA, int nCivB) {
      return !CFG.core.getCiv(nCivA).getCivDiploGD().getIsEmbassyClosed(nCivB) && !CFG.core.getCiv(nCivB).getCivDiploGD().getIsEmbassyClosed(nCivA)
         ? 0
         : GameValues.gvAllianceOffer.SCORE_NEGATIVE_EMBASSY_CLOSED;
   }

   public static int getAllianceProposal_Negative_HaveACore(int nCivA, int nCivB) {
      int nNumOfCores = 0;

      for (int i = 0; i < CFG.core.getCiv(nCivA).getNumOfProvs(); i++) {
         if (CFG.core.getProv(CFG.core.getCiv(nCivA).getProvID(i)).getCores().getHaveACore(nCivB)) {
            nNumOfCores++;
         }
      }

      return nNumOfCores > 0
         ? -Math.min(
            GameValues.gvAllianceOffer.SCORE_NEGATIVE_CORE_PENALTY_BASE + GameValues.gvAllianceOffer.SCORE_NEGATIVE_PER_EXTRA_CORE * (nNumOfCores - 1),
            GameValues.gvAllianceOffer.SCORE_NEGATIVE_CORE_PENALTY_MAX
         )
         : 0;
   }

   public static int getAllianceProposal_Negative_IsAVassal(int nCivA, int nCivB) {
      return CFG.core.getCiv(nCivA).getPuppetOfCiv() != nCivA && CFG.core.getCiv(nCivA).getPuppetOfCiv() != nCivB
         ? GameValues.gvAllianceOffer.SCORE_NEGATIVE_IS_VASSAL
         : 0;
   }

   public static int getAllianceProposal_Negative_Distance(int nCivA, int nCivB) {
      try {
         return (int)(
            -CFG.gameAges.getAge_DistanceDiplomacy(GameCalendar.CURRENT_AGEID)
               * Distance.getDistanceFromAToB_PercOfMax(
                  CFG.core.getCiv(nCivA).getCapitalProvID() < 0 ? CFG.core.getCiv(nCivA).getProvID(0) : CFG.core.getCiv(nCivA).getCapitalProvID(),
                  CFG.core.getCiv(nCivB).getCapitalProvID() < 0 ? CFG.core.getCiv(nCivB).getProvID(0) : CFG.core.getCiv(nCivB).getCapitalProvID()
               )
               * GameValues.gvAllianceOffer.SCORE_NEGATIVE_DISTANCE_MODIFIER
         );
      } catch (Exception var3) {
         return (int)(-CFG.gameAges.getAge_DistanceDiplomacy(GameCalendar.CURRENT_AGEID) * 1.0F * GameValues.gvAllianceOffer.SCORE_NEGATIVE_DISTANCE_MODIFIER);
      }
   }

   public static final void joinAWar(int iCivID, int iFromCivID, int iValue) {
      int tWarID = CFG.core.getWarID(iFromCivID, iValue);
      CFG.core.joinWar(iCivID, iValue, tWarID);
      if (CFG.core.getCivsAtWar(iCivID, iValue)) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_AllyJoinedAWar(iCivID, iValue, iFromCivID));
         CFG.core
            .setCivRelationOfCivB(
               iCivID, iFromCivID, CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) + GameValues.gvDipCallToArms.CALL_TO_ARMS_ACCEPT_RELATION_CHANGE / 2
            );
         CFG.core
            .setCivRelationOfCivB(
               iFromCivID, iCivID, CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) + GameValues.gvDipCallToArms.CALL_TO_ARMS_ACCEPT_RELATION_CHANGE / 2
            );
      }
   }

   public static final List<Integer> callToArmsListOfCivs(int byCivID, int onCivID) {
      List<Integer> alliesToCall = new ArrayList<>();
      int tWarID = CFG.core.getWarID(byCivID, onCivID);
      if (CFG.core.getCiv(byCivID).getAlliance() > 0) {
         for (int i = 0; i < CFG.core.getAlliance(CFG.core.getCiv(byCivID).getAlliance()).getCivilizationsSize(); i++) {
            if (CFG.core.getCiv(CFG.core.getAlliance(CFG.core.getCiv(byCivID).getAlliance()).getCivilization(i)).getNumOfProvs() > 0
               && CFG.core.getAlliance(CFG.core.getCiv(byCivID).getAlliance()).getCivilization(i) != byCivID
               && !CFG.core.getCivsAtWar(CFG.core.getAlliance(CFG.core.getCiv(byCivID).getAlliance()).getCivilization(i), onCivID)) {
               alliesToCall.add(CFG.core.getAlliance(CFG.core.getCiv(byCivID).getAlliance()).getCivilization(i));
            }
         }
      }

      try {
         for (int i = 0; i < CFG.core.getCiv(byCivID).civGD.iVassalsSize; i++) {
            if ((
                  tWarID < 0
                     || !CFG.core.getWar(tWarID).getIsInDefenders(CFG.core.getCiv(byCivID).civGD.vassals.get(i).iCivID)
                        && !CFG.core.getWar(tWarID).getIsAggressor(CFG.core.getCiv(byCivID).civGD.vassals.get(i).iCivID)
               )
               && CFG.core.getCiv(CFG.core.getCiv(byCivID).civGD.vassals.get(i).iCivID).getNumOfProvs() > 0) {
               boolean wasAdded = false;

               for (int j = 0; j < alliesToCall.size(); j++) {
                  if (alliesToCall.get(j) == CFG.core.getCiv(byCivID).civGD.vassals.get(i).iCivID) {
                     wasAdded = true;
                     break;
                  }
               }

               if (!wasAdded) {
                  alliesToCall.add(CFG.core.getCiv(byCivID).civGD.vassals.get(i).iCivID);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         if (CFG.core.getCiv(byCivID).getCivId() != CFG.core.getCiv(byCivID).getPuppetOfCiv()
            && (
               tWarID < 0
                  || !CFG.core.getWar(tWarID).getIsInDefenders(CFG.core.getCiv(byCivID).getPuppetOfCiv())
                     && !CFG.core.getWar(tWarID).getIsAggressor(CFG.core.getCiv(byCivID).getPuppetOfCiv())
            )
            && CFG.core.getCiv(CFG.core.getCiv(byCivID).getPuppetOfCiv()).getNumOfProvs() > 0) {
            boolean wasAdded = false;

            for (int j = 0; j < alliesToCall.size(); j++) {
               if (alliesToCall.get(j) == CFG.core.getCiv(byCivID).getPuppetOfCiv()) {
                  wasAdded = true;
                  break;
               }
            }

            if (!wasAdded) {
               alliesToCall.add(CFG.core.getCiv(byCivID).getPuppetOfCiv());
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return alliesToCall;
   }

   public static final void sendCallToArms(int iToCivID, int iFromCivID, int warAgainstCivID) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_CallToArms(iFromCivID, warAgainstCivID));
      CFG.core.getCiv(iFromCivID).setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvDipCallToArms.COST_CALL_TO_ARMS_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.WAR_DECLARED_ON_ALLY));
      }
   }

   public static final void acceptCallToArms(int iCivID, int iFromCivID, int iValue) {
      int tWarID = CFG.core.getWarID(iFromCivID, iValue);
      CFG.core.joinWar(iCivID, iValue, tWarID);
      if (CFG.core.getCivsAtWar(iCivID, iValue)) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_CallToArms_Join(iCivID, iValue, iFromCivID));
         CFG.core
            .setCivRelationOfCivB(
               iCivID, iFromCivID, CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) + GameValues.gvDipCallToArms.CALL_TO_ARMS_ACCEPT_RELATION_CHANGE
            );
         CFG.core
            .setCivRelationOfCivB(
               iFromCivID, iCivID, CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) + GameValues.gvDipCallToArms.CALL_TO_ARMS_ACCEPT_RELATION_CHANGE
            );
      }
   }

   public static final void declineCallToArms(int iCivID, int iFromCivID, int iValue) {
      if (!CFG.core.getCivsAtWar(iCivID, iValue)) {
         CFG.core
            .getCiv(iFromCivID)
            .getCivDiploGD()
            .messageBox
            .addMessage(new Message_CallToArms_Deny(iCivID, iValue, iFromCivID, DECLINE_CALL_TO_ARMS_REASON));
         CFG.core
            .setCivRelationOfCivB(
               iCivID,
               iFromCivID,
               CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                     && CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) + GameValues.gvDipCallToArms.CALL_TO_ARMS_DENY_RELATION_CHANGE
                        <= GameValues.gvDiplomacy.RELATION_AT_WAR
                  ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                  : CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) + GameValues.gvDipCallToArms.CALL_TO_ARMS_DENY_RELATION_CHANGE
            );
         CFG.core
            .setCivRelationOfCivB(
               iFromCivID,
               iCivID,
               CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                     && CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) + GameValues.gvDipCallToArms.CALL_TO_ARMS_DENY_RELATION_CHANGE
                        <= GameValues.gvDiplomacy.RELATION_AT_WAR
                  ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                  : CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) + GameValues.gvDipCallToArms.CALL_TO_ARMS_DENY_RELATION_CHANGE
            );
      }
   }

   public static final void callToArms_Denied_SendInsult(int iCivID, int iFromCivID, int iValue) {
      decreaseRelation(iCivID, iFromCivID, GameValues.gvRelationDecrease.SUSPEND_DIPLOMATIC_RELATIONS_MIN);
   }

   public static final void sendPrepareForWar(int iToCivID, int iFromCivID, int warAgainstCivID, int numOfTurns, int iLeaderCivID) {
      CFG.core
         .getCiv(iToCivID)
         .getCivDiploGD()
         .messageBox
         .addMessage(new Message_PrepareForWar(iFromCivID, warAgainstCivID, GameCalendar.TURNID + numOfTurns, iLeaderCivID));
      CFG.core
         .getCiv(iFromCivID)
         .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvWarPreparations.COST_WAR_PREPARATIONS_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.PREPARE_FOR_WAR));
      }
   }

   public static final void acceptPrepareForWar(int iLeaderCivID, int iCivID, int iFromCivID, int warAgainstCivID, int numOfTurns) {
      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_PrepareForWar_Accepted(iCivID, warAgainstCivID));
      CFG.core.getCiv(iFromCivID).civGD.civPlans.addNewWarPreps(iLeaderCivID, iFromCivID, warAgainstCivID, numOfTurns);
      CFG.core.getCiv(iCivID).civGD.civPlans.addNewWarPreps(iLeaderCivID, iCivID, warAgainstCivID, numOfTurns);
   }

   public static final void declinePrepareForWar(int iLeaderCivID, int iCivID, int iFromCivID, int warAgainstCivID, int numOfTurns) {
      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_PrepareForWar_Refused(iCivID, warAgainstCivID));
      CFG.core
         .setCivRelationOfCivB(
            iCivID,
            iFromCivID,
            CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                  && CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) + WAR_PREPARATIONS_REFUSE_OPINION_CHANGE <= GameValues.gvDiplomacy.RELATION_AT_WAR
               ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
               : CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) + WAR_PREPARATIONS_REFUSE_OPINION_CHANGE
         );
      CFG.core
         .setCivRelationOfCivB(
            iFromCivID,
            iCivID,
            CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                  && CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) + WAR_PREPARATIONS_REFUSE_OPINION_CHANGE <= GameValues.gvDiplomacy.RELATION_AT_WAR
               ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
               : CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) + WAR_PREPARATIONS_REFUSE_OPINION_CHANGE
         );
   }

   public static final void sendUnionProposal(int iToCivID, int iFromCivID) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_Union(iFromCivID, 0));
      CFG.core.getCiv(iFromCivID).setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvDipUnion.COST_OFFER_FORM_UNION_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.UNION));
      }
   }

   public static final void sendUnionProposalFree(int iToCivID, int iFromCivID) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_Union(iFromCivID, 0));
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.UNION));
      }
   }

   public static final void acceptUnionProposal(int iCivID, int iFromCivID) {
      if (iCivID != iFromCivID && CFG.core.getCiv(iCivID).getNumOfProvs() > 0 && CFG.core.getCiv(iFromCivID).getNumOfProvs() > 0) {
         CFG.core.getCiv(iCivID).civGD.numOfUnions++;
         CFG.core.getCiv(iFromCivID).civGD.numOfUnions++;
         CFG.createUnionCivs(iCivID, iFromCivID);
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Union_Accepted(iCivID, 0));
         CFG.core.getCiv(iCivID).getCivDiploGD().messageBox.addMessage(new Message_Union_Accepted(iFromCivID, 0));
      }
   }

   public static final void declineUnionProposal(int iCivID, int iFromCivID) {
      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Union_Refused(iCivID, 0));
   }

   public static final void sendNonAggressionProposal(int iToCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_NonAggressionPact(iFromCivID, iValue));
      CFG.core
         .getCiv(iFromCivID)
         .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvDipNonAggression.COST_OFFER_NONAGGRESSION_PACT_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.NONAGGRESSIONPACT));
      }
   }

   public static final void acceptNonAggressionPact(int iCivID, int iFromCivID, int iValue) {
      CFG.core.setCivNonAggressionPact(iCivID, iFromCivID, iValue);
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_NonAggressionPact_Accepted(iCivID));
      }

      CFG.historyManager.addHistoryLog(new HistoryLog_SignedNonAggressionPact(iFromCivID, iCivID));
   }

   public static final void declineNonAggressionPact(int iCivID, int iFromCivID, int iValue) {
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_NonAggressionPact_Denied(iCivID));
      }
   }

   public static final void sendOfferVassalizationProposal(int iToCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_OfferVasalization(iFromCivID, iValue));
      CFG.core
         .getCiv(iFromCivID)
         .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvDipVassalization.COST_OFFER_VASSALIZATION_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.OFFERVASALIZATION));
      }
   }

   public static final void acceptOfferVassalization(int iCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iCivID).setPuppetOfCivId(iFromCivID);
      if (CFG.core.getCiv(iFromCivID).getIsPlayer() && CFG.FOG_OF_WAR > 0) {
         int tPlayerID = CFG.core.getPlayerIDbyCivID(iFromCivID);
         if (tPlayerID >= 0) {
            for (int i = 0; i < CFG.core.getCiv(iCivID).getNumOfProvs(); i++) {
               CFG.core.getProv(CFG.core.getCiv(iCivID).getProvID(i)).updateFogOfWar(tPlayerID);
            }
         }
      }

      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Vassalization_Accepted(iCivID));
      CFG.historyManager.addHistoryLog(new HistoryLog_IsVassal(iFromCivID, iCivID));
   }

   public static final void declineOfferVassalization(int iCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Vassalization_Rejected(iCivID));
   }

   public static final void sendMilitaryAccess_AskProposal(int iToCivID, int iFromCivID, int iValue) {
      if (CFG.core.getCiv(iFromCivID).getDiploPoints() >= GameValues.gvDipMilitaryAccess.COST_OFFER_MILITARY_ACCESS_ASK_DIPLOMACY_POINTS) {
         CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_MilitaryAccess_Ask(iFromCivID, iValue));
         CFG.core
            .getCiv(iFromCivID)
            .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvDipMilitaryAccess.COST_OFFER_MILITARY_ACCESS_ASK_DIPLOMACY_POINTS);
         if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
            CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.MILITARY_ACCESS_ASK));
         }
      }
   }

   public static final void acceptMilitaryAccess_Ask(int iCivID, int iFromCivID, int iValue) {
      CFG.core.setMilitaryAccess(iFromCivID, iCivID, iValue);
      if (CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) > 0.0F) {
         CFG.core
            .setCivRelationOfCivB(
               iCivID,
               iFromCivID,
               CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) - Math.max(CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) / 9.325F, 1.127F)
            );
      }

      if (CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) > 0.0F) {
         CFG.core
            .setCivRelationOfCivB(
               iFromCivID,
               iCivID,
               CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) - Math.max(CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) / 9.325F, 1.127F)
            );
      }

      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_MilitaryAccess_Ask_Accepted(iCivID));
      CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iCivID, iFromCivID));
   }

   public static final void declineMilitaryAccess_Ask(int iCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_MilitaryAccess_Ask_Denied(iCivID));
   }

   public static final void sendMilitaryAccess_GiveProposal(int iToCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_MilitaryAccess_Give(iFromCivID, iValue));
      CFG.core
         .getCiv(iFromCivID)
         .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvDipMilitaryAccess.COST_OFFER_MILITARY_ACCESS_GIVE_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.MILITARY_ACCESS_GIVE));
      }
   }

   public static final void acceptMilitaryAccess_Give(int iCivID, int iFromCivID, int iValue) {
      CFG.core.setMilitaryAccess(iCivID, iFromCivID, iValue);
      CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iFromCivID, iCivID));
   }

   public static final void declineMilitaryAccess_Give(int iCivID, int iFromCivID, int iValue) {
   }

   public static final void sendGuaranteeIndependence_AskProposal(int iToCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_Independence_Ask(iFromCivID, iValue));
      CFG.core
         .getCiv(iFromCivID)
         .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvDipMilitaryAccess.COST_OFFER_MILITARY_ACCESS_ASK_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.GUARANTEE_ASK));
      }
   }

   public static final void acceptGuaranteeIndependence_Ask(int iCivID, int iFromCivID, int iValue) {
      CFG.core.setGuarantee(iFromCivID, iCivID, iValue);
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Independence_Ask_Accepted(iCivID));
      }

      try {
         CFG.historyManager.addHistoryLog(new HistoryLog_Guarantee(iCivID, iFromCivID));
      } catch (Exception var4) {
      }
   }

   public static final void declineGuaranteeIndependence_Ask(int iCivID, int iFromCivID, int iValue) {
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Independence_Ask_Denied(iCivID));
      }
   }

   public static int getGuaranteeTheirIndependenceSize(int civID) {
      int out = 0;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (i != civID && CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getGuarantee(i, civID) > 0) {
            out++;
         }
      }

      return out;
   }

   public static final void sendDefensivePactProposal(int iToCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_DefensivePact(iFromCivID, iValue));
      CFG.core
         .getCiv(iFromCivID)
         .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvDipDefensivePact.COST_OFFER_DEFENSIVE_PACT_DIPLOMACY_POINTS);
      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.DEFENSIVEPACT));
      }
   }

   public static void acceptDefensivePact(int iCivID, int iFromCivID, int iValue) {
      CFG.core.setDefensivePact(iCivID, iFromCivID, iValue);
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_DefensivePact_Accepted(iCivID));
      }

      CFG.historyManager.addHistoryLog(new HistoryLog_SignedDefensivePact(iFromCivID, iCivID));
   }

   public static void declineDefensivePact(int iCivID, int iFromCivID, int iValue) {
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_DefensivePact_Denied(iCivID));
      }
   }

   public static void sendVolunteerArmy(int armyToSend, int civID, int fromProvinceID, int toProvinceID) {
      try {
         int army = Math.min(armyToSend, CFG.core.getProv(fromProvinceID).getArmyCivID1(civID));
         if (army > 0) {
            CFG.core.getProv(fromProvinceID).updateArmy4(civID, CFG.core.getProv(fromProvinceID).getArmyCivID1(civID) - army);
            CFG.core
               .getProv(toProvinceID)
               .updateArmy4(
                  CFG.core.getProv(toProvinceID).getCivId(), CFG.core.getProv(toProvinceID).getArmyCivID1(CFG.core.getProv(toProvinceID).getCivId()) + army
               );
            CFG.core.getCiv(civID).updateNumberOfUnits();
            CFG.core.getCiv(CFG.core.getCiv(toProvinceID).getCivId()).updateNumberOfUnits();
            CFG.core
               .getProv(toProvinceID)
               .provinceVolunteerArmySent
               .add(new Province_VolunteerArmySent(civID, CFG.core.getProv(toProvinceID).getCivId(), army, GameCalendar.TURNID));
            if (CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getIsPlayer()) {
               CFG.core
                  .getCiv(CFG.core.getProv(toProvinceID).getCivId())
                  .getCivDiploGD()
                  .messageBox
                  .addMessage(new Message_VolunteerArmy(civID, army, toProvinceID));
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void sendLoanRequest(int iToCivID, int iFromCivID, int iGold, int iTurns) {
      if (CFG.core.getCiv(iFromCivID).getLoansFromCivSize() < GameValues.gvLoan.REQUEST_LOAN_MAX_NUM_OF_LOANS) {
         if (iGold > 0) {
            CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_LoanRequest(iFromCivID, iGold, iTurns));
            CFG.core.getCiv(iFromCivID).setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvLoan.COST_REQUEST_LOAN);
         }
      }
   }

   public static void acceptLoanRequest(int iCivID, int iFromCivID, int iGold, int iTurns) {
      if (iGold >= 0) {
         CFG.core.getCiv(iCivID).setGold(CFG.core.getCiv(iCivID).getGold() - iGold);
         CFG.core.getCiv(iFromCivID).setGold(CFG.core.getCiv(iFromCivID).getGold() + iGold);
         CFG.core
            .getCiv(iFromCivID)
            .addLoanFromCiv(
               (int)Math.ceil(
                  (float)(iGold + (int)(iGold * Loans.takeLoan_InterestRate(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), iGold, iTurns) / 100.0F))
                     / iTurns
               ),
               iTurns,
               iCivID
            );
         if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
            CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_LoanRequest_Accepted(iCivID, iGold));
         }
      }
   }

   public static void declineLoanRequest(int iCivID, int iFromCivID, int iGold, int iTurns) {
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_LoanRequest_Refused(iCivID, iGold));
      }
   }

   public static void sendGift(int iToCivID, int iFromCivID, int iValue) {
      if ((float)CFG.core.getCiv(iFromCivID).getGold() * GameValues.gvGift.GIFT_MAX_PERC_OF_TREASURY < iValue) {
         iValue = (int)Math.max(0.0F, (float)CFG.core.getCiv(iFromCivID).getGold() * GameValues.gvGift.GIFT_MAX_PERC_OF_TREASURY);
      }

      if (iValue > 0) {
         CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_Gift(iFromCivID, iValue));
         CFG.core.getCiv(iFromCivID).setGold(CFG.core.getCiv(iFromCivID).getGold() - iValue);
         CFG.core.getCiv(iFromCivID).setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvGift.COST_OFFER_GIFT_DIPLOMACY_POINTS);
         if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
            CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.GIFT));
         }
      }
   }

   public static void acceptGift(int iCivID, int iFromCivID, int iValue) {
      if (iValue >= 0) {
         CFG.core.getCiv(iCivID).setGold(CFG.core.getCiv(iCivID).getGold() + iValue);
         if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
            CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Gift_Accepted(iCivID, iValue));
         }

         CFG.core.getCiv(iCivID).addGift_Received(iFromCivID);
      }
   }

   public static void declineGift(int iCivID, int iFromCivID, int iValue) {
      CFG.core.getCiv(iFromCivID).setGold(CFG.core.getCiv(iFromCivID).getGold() + iValue);
      CFG.core
         .setCivRelationOfCivB(
            iCivID,
            iFromCivID,
            CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                  && CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) + GameValues.gvGift.GIFT_REFUSE_OPINION_CHANGE <= GameValues.gvDiplomacy.RELATION_AT_WAR
               ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
               : CFG.core.getCivRelationOfCivB(iCivID, iFromCivID) + GameValues.gvGift.GIFT_REFUSE_OPINION_CHANGE
         );
      CFG.core
         .setCivRelationOfCivB(
            iFromCivID,
            iCivID,
            CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                  && CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) + GameValues.gvGift.GIFT_REFUSE_OPINION_CHANGE <= GameValues.gvDiplomacy.RELATION_AT_WAR
               ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
               : CFG.core.getCivRelationOfCivB(iFromCivID, iCivID) + GameValues.gvGift.GIFT_REFUSE_OPINION_CHANGE
         );
      if (CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_Gift_Refused(iCivID, iValue));
      }
   }

   public static void sendNukes(int nukesToSend, int civID, int toCivID) {
      try {
         int nukes = Math.min(nukesToSend, CFG.core.getCiv(civID).civGD.iNukes);
         if (nukes > 0) {
            CFG.core.getCiv(civID).civGD.iNukes = Math.max(0, CFG.core.getCiv(civID).civGD.iNukes - nukesToSend);
            CFG.core.getCiv(toCivID).civGD.iNukes = Math.max(0, CFG.core.getCiv(toCivID).civGD.iNukes + nukesToSend);
            if (CFG.core.getCiv(toCivID).getIsPlayer()) {
               CFG.core.getCiv(toCivID).getCivDiploGD().messageBox.addMessage(new Message_NukeSent(civID, nukes));
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final boolean sendUltimatum(int iToCivID, int iFromCivID, Ultimatum_GameData nUltimatum, int nUnits) {
      if (CFG.core.getCivRelationOfCivB(iToCivID, iFromCivID) > GameValues.gvUltimatum.ULTIMATUM_REQUIRED_RELATIONS) {
         return false;
      }

      if (CFG.core.getCiv(iToCivID).getPuppetOfCiv() == iToCivID || CFG.core.getCiv(iToCivID).getPuppetOfCiv() == iFromCivID) {
         if (CFG.core.getCiv(iFromCivID).getDiploPoints() < GameValues.gvUltimatum.COST_ULTIMATUM_DIPLOMACY_POINTS) {
            return false;
         }

         CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_Ultimatum(iFromCivID, nUltimatum, nUnits));
         CFG.core.getCiv(iFromCivID).setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvUltimatum.COST_ULTIMATUM_DIPLOMACY_POINTS);
      }

      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.ULTIMATUM));
      }

      return true;
   }

   public static final boolean sendUltimatumFree(int iToCivID, int iFromCivID, Ultimatum_GameData nUltimatum, int nUnits) {
      if (CFG.core.getCiv(iToCivID).getPuppetOfCiv() == iToCivID || CFG.core.getCiv(iToCivID).getPuppetOfCiv() == iFromCivID) {
         CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_Ultimatum(iFromCivID, nUltimatum, nUnits));
         CFG.core.getCiv(iFromCivID).setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvUltimatum.COST_ULTIMATUM_DIPLOMACY_POINTS);
      }

      if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
         CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.ULTIMATUM));
      }

      return true;
   }

   public static final void acceptUltimatum(int iToCivID, int iFromCivID, Ultimatum_GameData ultimatum) {
      if (CFG.core.getCiv(iFromCivID).getPuppetOfCiv() == iFromCivID || CFG.core.getCiv(iFromCivID).getPuppetOfCiv() == iToCivID) {
         CFG.core
            .getCiv(iFromCivID)
            .setVassalLibertyDesire(
               CFG.core.getCiv(iFromCivID).getVassalLibertyDesire() * GameValues.gvUltimatum.ULTIMATUM_VASSAL_LIBERTY_DESIRE_PERC_INCREASE
                  + GameValues.gvUltimatum.ULTIMATUM_VASSAL_LIBERTY_DESIRE_BASE_INCREASE
                  + CFG.oR.nextInt(GameValues.gvUltimatum.ULTIMATUM_VASSAL_LIBERTY_DESIRE_RANDOM_INCREASE)
            );
         if (ultimatum.demandAnexation) {
            List<Integer> tempProvinces = new ArrayList<>();

            for (int i = 0; i < CFG.core.getCiv(iFromCivID).getNumOfProvs(); i++) {
               tempProvinces.add(CFG.core.getCiv(iFromCivID).getProvID(i));
            }

            for (int i = 0; i < tempProvinces.size(); i++) {
               if (CFG.core.getProv(tempProvinces.get(i)).getCivId() == iFromCivID && CFG.core.getProv(tempProvinces.get(i)).getTrueOwnerOfProv() == iFromCivID
                  )
                {
                  int nArmyNewOwnerArmy = CFG.core.getProv(tempProvinces.get(i)).getArmyCivID1(iToCivID);
                  CFG.core.getProv(tempProvinces.get(i)).updateArmy4(0);
                  CFG.core.getProv(tempProvinces.get(i)).updateArmy4(iToCivID, 0);
                  CFG.core.getProv(tempProvinces.get(i)).setTrueOwnerOfProv(iToCivID);
                  CFG.core.getProv(tempProvinces.get(i)).setCivId(iToCivID, false);
                  CFG.core
                     .getProv(tempProvinces.get(i))
                     .setHappi(CFG.core.getProv(tempProvinces.get(i)).getHappi() * GameValues.gvUltimatum.ANNEXATION_HAPPINESS_CHANGE);
                  CFG.core
                     .getProv(tempProvinces.get(i))
                     .setRevRisk(
                        CFG.core.getProv(tempProvinces.get(i)).getRevRisk()
                           + GameValues.gvUltimatum.ANNEXATION_REV_RISK_EXTRA_BASE
                           + CFG.oR.nextInt(GameValues.gvUltimatum.ANNEXATION_REV_RISK_EXTRA_RANDOM_100) / 100.0F
                     );
                  CFG.core.getProv(tempProvinces.get(i)).updateArmy4(iToCivID, nArmyNewOwnerArmy);

                  for (int j = CFG.core.getProv(tempProvinces.get(i)).getCivsSize() - 1; j >= 0; j--) {
                     if (CFG.core.getCiv(CFG.core.getProv(tempProvinces.get(i)).getCivId(j)).getPuppetOfCiv() != iToCivID
                        && CFG.core.getCiv(iToCivID).getPuppetOfCiv() != CFG.core.getProv(tempProvinces.get(i)).getCivId(j)
                        && (
                           CFG.core.getCiv(CFG.core.getProv(tempProvinces.get(i)).getCivId(j)).getAlliance() <= 0
                              || CFG.core.getCiv(CFG.core.getProv(tempProvinces.get(i)).getCivId(j)).getAlliance() != CFG.core.getCiv(iToCivID).getAlliance()
                        )
                        && CFG.core.getMilitaryAccess(CFG.core.getProv(tempProvinces.get(i)).getCivId(j), iToCivID) <= 0) {
                        CFG.gameAction.accessLost_MoveArmyToClosetsProvince(CFG.core.getProv(tempProvinces.get(i)).getCivId(j), tempProvinces.get(i));
                     }
                  }
               }
            }

            if (CFG.core.getCiv(iFromCivID).getCapitalProvID() >= 0) {
               CFG.core.getProv(CFG.core.getCiv(iFromCivID).getCapitalProvID()).setIsCapital(false);

               for (int i = 0; i < CFG.core.getProv(CFG.core.getCiv(iFromCivID).getCapitalProvID()).getCitiesSize(); i++) {
                  if (CFG.core.getProv(CFG.core.getCiv(iFromCivID).getCapitalProvID()).getCit(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
                     CFG.core.getProv(CFG.core.getCiv(iFromCivID).getCapitalProvID()).getCit(i).setCityLevel(CFG.getEditorCityLevel(1));
                  }
               }
            }

            CFG.core.getCiv(iFromCivID).updateNumberOfUnits();
            tempProvinces.clear();
            CFG.core.buildCivilizationsRegions_TextOver(iFromCivID);
            CFG.core.buildCivilizationsRegions_TextOver(iToCivID);
            CFG.core.getCiv(iFromCivID).setPuppetOfCivId(iFromCivID);
            CFG.historyManager.addHistoryLog(new HistoryLog_Annexation(iFromCivID, iToCivID));
         }

         if (ultimatum.demandVasalization) {
            CFG.core.getCiv(iFromCivID).setPuppetOfCivId(iToCivID);
            if (CFG.core.getCiv(iToCivID).getIsPlayer() && CFG.FOG_OF_WAR > 0) {
               int tPlayerID = CFG.core.getPlayerIDbyCivID(iToCivID);
               if (tPlayerID >= 0) {
                  for (int i = 0; i < CFG.core.getCiv(iFromCivID).getNumOfProvs(); i++) {
                     CFG.core.getProv(CFG.core.getCiv(iFromCivID).getProvID(i)).updateFogOfWar(tPlayerID);
                  }
               }
            }

            CFG.historyManager.addHistoryLog(new HistoryLog_IsVassal(iToCivID, iFromCivID));
         }

         if (ultimatum.demandChangeOfGovernment && CFG.core.getCiv(iFromCivID).getIdeology() != CFG.core.getCiv(iToCivID).getIdeology()) {
            CFG.core
               .updateCivilizationIdeology(
                  iFromCivID,
                  CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(iFromCivID).getCivTag())
                     + CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(iToCivID).getIdeology()).getExtraTag()
               );
         }

         if (ultimatum.demandMilitaryAccess) {
            CFG.core
               .setMilitaryAccess(
                  iToCivID,
                  iFromCivID,
                  Math.max(CFG.core.getMilitaryAccess(iToCivID, iFromCivID), GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS)
               );
            CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iFromCivID, iToCivID));
         }

         if (!ultimatum.demandLiberation.isEmpty()) {
            for (int i = 0; i < ultimatum.demandLiberation.size(); i++) {
               liberateAVassal(iFromCivID, ultimatum.demandLiberation.get(i));
               CFG.core.setCivTruce(iFromCivID, ultimatum.demandLiberation.get(i), GameValues.gvUltimatum.ULTIMATUM_TRUCE_TURNS_DEMAND_LIBERATION);
            }
         }

         if (!ultimatum.demandProvinces.isEmpty()) {
            for (int i = 0; i < ultimatum.demandProvinces.size(); i++) {
               if (CFG.core.getProv(ultimatum.demandProvinces.get(i)).getCivId() == iFromCivID
                  && CFG.core.getProv(ultimatum.demandProvinces.get(i)).getTrueOwnerOfProv() == iFromCivID) {
                  List<Integer> tempCivs = new ArrayList<>();
                  List<Integer> tempArmies = new ArrayList<>();

                  for (int j = 0; j < CFG.core.getProv(ultimatum.demandProvinces.get(i)).getCivsSize(); j++) {
                     tempCivs.add(CFG.core.getProv(ultimatum.demandProvinces.get(i)).getCivId(j));
                     tempArmies.add(CFG.core.getProv(ultimatum.demandProvinces.get(i)).getArmyID(j));
                  }

                  int nArmyNewOwnerArmy = CFG.core.getProv(ultimatum.demandProvinces.get(i)).getArmyCivID1(iToCivID);
                  int nOwnerArmy = CFG.core.getProv(ultimatum.demandProvinces.get(i)).getArmyID(0);
                  int nOwnerCivID = CFG.core.getProv(ultimatum.demandProvinces.get(i)).getCivId();
                  CFG.core.getProv(ultimatum.demandProvinces.get(i)).updateArmy4(0);
                  CFG.core.getProv(ultimatum.demandProvinces.get(i)).updateArmy4(iToCivID, 0);
                  CFG.core.getProv(ultimatum.demandProvinces.get(i)).setTrueOwnerOfProv(iToCivID);
                  CFG.core.getProv(ultimatum.demandProvinces.get(i)).setCivId(iToCivID, false);
                  if (!CFG.core.getProv(ultimatum.demandProvinces.get(i)).isCapital()) {
                     CFG.core.getProv(ultimatum.demandProvinces.get(i)).removeCapitalCityIcon();
                  }

                  CFG.core
                     .getProv(ultimatum.demandProvinces.get(i))
                     .setHappi(CFG.core.getProv(ultimatum.demandProvinces.get(i)).getHappi() * GameValues.gvUltimatum.ANNEX_PROVINCE_HAPPINESS_CHANGE);
                  CFG.core
                     .getProv(ultimatum.demandProvinces.get(i))
                     .setRevRisk(
                        CFG.core.getProv(ultimatum.demandProvinces.get(i)).getRevRisk()
                           + GameValues.gvUltimatum.ANNEX_PROVINCE_RISK_EXTRA_BASE
                           + CFG.oR.nextInt(GameValues.gvUltimatum.ANNEX_PROVINCE_RISK_EXTRA_RANDOM_100) / 100.0F
                     );
                  CFG.core.getProv(ultimatum.demandProvinces.get(i)).updateArmy4(iToCivID, nArmyNewOwnerArmy);
                  CFG.core.getProv(ultimatum.demandProvinces.get(i)).updateArmy4(nOwnerCivID, nOwnerArmy);

                  for (int j = 0; j < tempCivs.size(); j++) {
                     if (CFG.core.getCiv(tempCivs.get(j)).getPuppetOfCiv() != iToCivID
                        && CFG.core.getCiv(iToCivID).getPuppetOfCiv() != tempCivs.get(j)
                        && (
                           CFG.core.getCiv(tempCivs.get(j)).getAlliance() <= 0
                              || CFG.core.getCiv(tempCivs.get(j)).getAlliance() != CFG.core.getCiv(iToCivID).getAlliance()
                        )
                        && CFG.core.getMilitaryAccess(tempCivs.get(j), iToCivID) <= 0) {
                        CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivs.get(j), ultimatum.demandProvinces.get(i), tempArmies.get(j));
                     }
                  }
               }
            }

            CFG.core.buildCivilizationsRegions_TextOver(iFromCivID);
            CFG.core.buildCivilizationsRegions_TextOver(iToCivID);
         }

         CFG.core.setCivTruce(iToCivID, iFromCivID, GameValues.gvUltimatum.ULTIMATUM_TRUCE_TURNS);
         CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_UltimatumAccepted(iFromCivID));
      }
   }

   public static final void refuseUltimatum(int iToCivID, int iFromCivID, Ultimatum_GameData ultimatum) {
      CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_UltimatumRefused(iFromCivID));
   }

   public static final void refuseUltimatum_AcceptWar(int iFromCivID, int iToCivID) {
      CFG.core.declareWar(iFromCivID, iToCivID, false);
   }

   public static final void vassalDeclareIndependence_War(int iFromCivID, int iToCivID) {
      CFG.core.declareWar(iFromCivID, iToCivID, true);
   }

   public static final void vassalDeclareIndependence_Fine(int iFromCivID, int iToCivID) {
      CFG.core.acceptPeaceOffer(iFromCivID, iToCivID, GameValues.gvUltimatum.ULTIMATUM_TRUCE_TURNS);
   }

   public static boolean playerAIPeace_WasSent(int fromCivID, int playerCivID) {
      try {
         for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
            for (int a = CFG.core.getPlayer(i).playerGD.playerAIPeace.size() - 1; a >= 0; a--) {
               if (CFG.core.getPlayer(i).playerGD.playerAIPeace.get(a).turnID + GameValues.gvInGame.PLAYER_AI_PEACE_PROPOSITION_RETRY_TURNS
                  <= GameCalendar.TURNID) {
                  CFG.core.getPlayer(i).playerGD.playerAIPeace.remove(a);
               }
            }
         }

         int playerID = CFG.core.getPlayerIDbyCivID(playerCivID);
         if (playerID >= 0) {
            for (int a = CFG.core.getPlayer(playerID).playerGD.playerAIPeace.size() - 1; a >= 0; a--) {
               if (CFG.core.getPlayer(playerID).playerGD.playerAIPeace.get(a).iCivID == fromCivID) {
                  return true;
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public static void playerAIPeace_AddCiv(int fromCivID, int playerCivID) {
      try {
         int playerID = CFG.core.getPlayerIDbyCivID(playerCivID);
         if (playerID >= 0) {
            for (int a = CFG.core.getPlayer(playerID).playerGD.playerAIPeace.size() - 1; a >= 0; a--) {
               if (CFG.core.getPlayer(playerID).playerGD.playerAIPeace.get(a).iCivID == fromCivID) {
                  return;
               }
            }

            CFG.core.getPlayer(playerID).playerGD.playerAIPeace.add(new PlayerAIPeace_GameData(fromCivID, GameCalendar.TURNID));
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final void sendPeaceTreaty(boolean toDefenders, int iFromCivID, PeaceTreaty_GameData peaceTreaty_GameData) {
      try {
         CFG.peaceTreatyData.preparePeaceTreatyToSend(iFromCivID);
         CFG.core.lPeaceTreaties.add(new PeaceTreaty_GameData_MessageData(peaceTreaty_GameData));
         String peaceTreatyTag = CFG.core.lPeaceTreaties.get(CFG.core.lPeaceTreaties.size() - 1).PEACE_TREATY_TAG;

         for (int i = 0; i < peaceTreaty_GameData.civsDemandsDefenders.size(); i++) {
            if (!peaceTreaty_GameData.civsDemandsDefenders.get(i).peaceTreatyAccepted) {
               CFG.core
                  .getCiv(peaceTreaty_GameData.civsDemandsDefenders.get(i).iCivID)
                  .getCivDiploGD()
                  .messageBox
                  .addMessage(new Message_PeaceTreaty(iFromCivID, peaceTreatyTag));
            }
         }

         for (int i = 0; i < peaceTreaty_GameData.civsDemandsAggressors.size(); i++) {
            if (!peaceTreaty_GameData.civsDemandsAggressors.get(i).peaceTreatyAccepted) {
               CFG.core
                  .getCiv(peaceTreaty_GameData.civsDemandsAggressors.get(i).iCivID)
                  .getCivDiploGD()
                  .messageBox
                  .addMessage(new Message_PeaceTreaty(iFromCivID, peaceTreatyTag));
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void acceptPeaceTreaty(int iCivID, String nTag) {
      acceptPeaceTreaty(iCivID, nTag, false);
   }

   public static void acceptPeaceTreaty(int iCivID, String nTag, boolean forcePeace) {
      int peaceID = CFG.core.getPeaceTreaty_GameDataID(nTag);
      boolean everyoneAccepted = true;
      PeaceTreaty_GameData peaceTreaty = CFG.core.lPeaceTreaties.get(peaceID).peaceTreaty_GameData;
      if (!forcePeace) {
         for (int i = 0; i < peaceTreaty.civsDemandsDefenders.size(); i++) {
            if (iCivID == peaceTreaty.civsDemandsDefenders.get(i).iCivID) {
               peaceTreaty.civsDemandsDefenders.get(i).peaceTreatyAccepted = true;
            }

            if (!peaceTreaty.civsDemandsDefenders.get(i).peaceTreatyAccepted) {
               everyoneAccepted = false;
            }
         }

         for (int i = 0; i < peaceTreaty.civsDemandsAggressors.size(); i++) {
            if (iCivID == peaceTreaty.civsDemandsAggressors.get(i).iCivID) {
               peaceTreaty.civsDemandsAggressors.get(i).peaceTreatyAccepted = true;
            }

            if (!peaceTreaty.civsDemandsAggressors.get(i).peaceTreatyAccepted) {
               everyoneAccepted = false;
            }
         }
      }

      if (everyoneAccepted) {
         try {
            for (int i = 0; i < peaceTreaty.civsDemandsDefenders.size(); i++) {
               try {
                  for (int j = 0; j < peaceTreaty.civsDemandsDefenders.get(i).lDemands.size(); j++) {
                     CFG.core
                        .getCiv(CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).getCivId())
                        .removePlunder_ProvinceID(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j));
                     int nArmy0 = CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).getArmyID(0);
                     int nCiv0 = CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).getCivId();
                     int nArmyNewOwner = CFG.core
                        .getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j))
                        .getArmyCivID1(peaceTreaty.civsDemandsDefenders.get(i).iCivID);
                     int nCivNewOwner = peaceTreaty.civsDemandsDefenders.get(i).iCivID;
                     CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).updateArmy4(0);
                     CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).updateArmy4(peaceTreaty.civsDemandsDefenders.get(i).iCivID, 0);
                     if (CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).getCivId() == peaceTreaty.civsDemandsDefenders.get(i).iCivID
                        )
                      {
                        CFG.timelapseManager
                           .addChange(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j), peaceTreaty.civsDemandsDefenders.get(i).iCivID, false);
                     }

                     CFG.core
                        .getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j))
                        .setTrueOwnerOfProv(peaceTreaty.civsDemandsDefenders.get(i).iCivID);
                     CFG.core
                        .getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j))
                        .setCivId(peaceTreaty.civsDemandsDefenders.get(i).iCivID, false, true);
                     if (!CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).isCapital()) {
                        CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).removeCapitalCityIcon();
                     }

                     CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).updateArmy4(nCiv0, nArmy0);
                     CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(i).lDemands.get(j)).updateArmy4(nCivNewOwner, nArmyNewOwner);
                  }

                  for (int j = 0; j < peaceTreaty.civsDemandsDefenders.get(i).lWarReparationsFromCivsID.size(); j++) {
                     CFG.core
                        .getCiv(peaceTreaty.civsDemandsDefenders.get(i).iCivID)
                        .addWarReparationsGets(peaceTreaty.civsDemandsDefenders.get(i).lWarReparationsFromCivsID.get(j));
                     CFG.core
                        .getCiv(peaceTreaty.civsDemandsDefenders.get(i).lWarReparationsFromCivsID.get(j))
                        .addWarReparationsPay(peaceTreaty.civsDemandsDefenders.get(i).iCivID);
                  }

                  if (peaceTreaty.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID > 0) {
                     try {
                        if (CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).iCivID).getIdeology()
                           != CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID).getIdeology()) {
                           CFG.core
                              .updateCivilizationIdeology(
                                 peaceTreaty.civsDemandsDefenders.get(i).iCivID,
                                 CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).iCivID).getCivTag())
                                    + CFG.ideologiesMgr
                                       .getIdeologyID(CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).changeGovernmentTypeToCivID).getIdeology())
                                       .getExtraTag()
                              );
                        }
                     } catch (Exception var18) {
                     }
                  }

                  if (peaceTreaty.civsDemandsDefenders.get(i).changeReligionToCivID > 0
                     && CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).iCivID).getReligionID()
                        != CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).changeReligionToCivID).getReligionID()) {
                     CFG.core
                        .getCiv(peaceTreaty.civsDemandsDefenders.get(i).iCivID)
                        .setReligionID(CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).changeReligionToCivID).getReligionID());
                  }
               } catch (Exception exr) {
                  CFG.exceptionStack(exr);
               }
            }

            for (int i = 0; i < peaceTreaty.civsDemandsAggressors.size(); i++) {
               try {
                  for (int j = 0; j < peaceTreaty.civsDemandsAggressors.get(i).lDemands.size(); j++) {
                     CFG.core
                        .getCiv(CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).getCivId())
                        .removePlunder_ProvinceID(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j));
                     int nArmy0 = CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).getArmyID(0);
                     int nCiv0 = CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).getCivId();
                     int nArmyNewOwner = CFG.core
                        .getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j))
                        .getArmyCivID1(peaceTreaty.civsDemandsAggressors.get(i).iCivID);
                     int nCivNewOwner = peaceTreaty.civsDemandsAggressors.get(i).iCivID;
                     CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).updateArmy4(0);
                     CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).updateArmy4(peaceTreaty.civsDemandsAggressors.get(i).iCivID, 0);
                     if (CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).getCivId()
                        == peaceTreaty.civsDemandsAggressors.get(i).iCivID) {
                        CFG.timelapseManager
                           .addChange(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j), peaceTreaty.civsDemandsAggressors.get(i).iCivID, false);
                     }

                     CFG.core
                        .getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j))
                        .setTrueOwnerOfProv(peaceTreaty.civsDemandsAggressors.get(i).iCivID);
                     CFG.core
                        .getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j))
                        .setCivId(peaceTreaty.civsDemandsAggressors.get(i).iCivID, false, true);
                     if (!CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).isCapital()) {
                        CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).removeCapitalCityIcon();
                     }

                     CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).updateArmy4(nCiv0, nArmy0);
                     CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(i).lDemands.get(j)).updateArmy4(nCivNewOwner, nArmyNewOwner);
                  }

                  for (int j = 0; j < peaceTreaty.civsDemandsAggressors.get(i).lWarReparationsFromCivsID.size(); j++) {
                     CFG.core
                        .getCiv(peaceTreaty.civsDemandsAggressors.get(i).iCivID)
                        .addWarReparationsGets(peaceTreaty.civsDemandsAggressors.get(i).lWarReparationsFromCivsID.get(j));
                     CFG.core
                        .getCiv(peaceTreaty.civsDemandsAggressors.get(i).lWarReparationsFromCivsID.get(j))
                        .addWarReparationsPay(peaceTreaty.civsDemandsAggressors.get(i).iCivID);
                  }

                  if (peaceTreaty.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID > 0) {
                     try {
                        if (CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(i).iCivID).getIdeology()
                           != CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID).getIdeology()) {
                           CFG.core
                              .updateCivilizationIdeology(
                                 peaceTreaty.civsDemandsAggressors.get(i).iCivID,
                                 CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(i).iCivID).getCivTag())
                                    + CFG.ideologiesMgr
                                       .getIdeologyID(CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(i).changeGovernmentTypeToCivID).getIdeology())
                                       .getExtraTag()
                              );
                        }
                     } catch (Exception var17) {
                     }
                  }

                  if (peaceTreaty.civsDemandsAggressors.get(i).changeReligionToCivID > 0
                     && CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(i).iCivID).getReligionID()
                        != CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(i).changeReligionToCivID).getReligionID()) {
                     CFG.core
                        .getCiv(peaceTreaty.civsDemandsAggressors.get(i).iCivID)
                        .setReligionID(CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(i).changeReligionToCivID).getReligionID());
                  }
               } catch (Exception exr) {
                  CFG.exceptionStack(exr);
               }
            }

            try {
               for (int i = 0; i < peaceTreaty.civsDemandsDefenders.size(); i++) {
                  for (int j = 0; j < peaceTreaty.civsDemandsDefenders.get(i).lWillVassalizeCivsID.size(); j++) {
                     CFG.core
                        .getCiv(peaceTreaty.civsDemandsDefenders.get(i).lWillVassalizeCivsID.get(j))
                        .setPuppetOfCivId(peaceTreaty.civsDemandsDefenders.get(i).iCivID);
                     CFG.core
                        .setCivRelationOfCivB(
                           peaceTreaty.civsDemandsDefenders.get(i).lWillVassalizeCivsID.get(j),
                           peaceTreaty.civsDemandsDefenders.get(i).iCivID,
                           Math.max(
                              CFG.core
                                 .getCivRelationOfCivB(
                                    peaceTreaty.civsDemandsDefenders.get(i).lWillVassalizeCivsID.get(j), peaceTreaty.civsDemandsDefenders.get(i).iCivID
                                 ),
                              22.0F
                           )
                        );
                     CFG.core
                        .setCivRelationOfCivB(
                           peaceTreaty.civsDemandsDefenders.get(i).iCivID,
                           peaceTreaty.civsDemandsDefenders.get(i).lWillVassalizeCivsID.get(j),
                           Math.max(
                              CFG.core
                                 .getCivRelationOfCivB(
                                    peaceTreaty.civsDemandsDefenders.get(i).iCivID, peaceTreaty.civsDemandsDefenders.get(i).lWillVassalizeCivsID.get(j)
                                 ),
                              22.0F
                           )
                        );
                     CFG.historyManager
                        .addHistoryLog(
                           new HistoryLog_IsVassal(
                              peaceTreaty.civsDemandsDefenders.get(i).iCivID, peaceTreaty.civsDemandsDefenders.get(i).lWillVassalizeCivsID.get(j)
                           )
                        );
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            try {
               for (int i = 0; i < peaceTreaty.civsDemandsAggressors.size(); i++) {
                  for (int j = 0; j < peaceTreaty.civsDemandsAggressors.get(i).lWillVassalizeCivsID.size(); j++) {
                     CFG.core
                        .getCiv(peaceTreaty.civsDemandsAggressors.get(i).lWillVassalizeCivsID.get(j))
                        .setPuppetOfCivId(peaceTreaty.civsDemandsAggressors.get(i).iCivID);
                     CFG.core
                        .setCivRelationOfCivB(
                           peaceTreaty.civsDemandsAggressors.get(i).lWillVassalizeCivsID.get(j),
                           peaceTreaty.civsDemandsAggressors.get(i).iCivID,
                           Math.max(
                              CFG.core
                                 .getCivRelationOfCivB(
                                    peaceTreaty.civsDemandsAggressors.get(i).lWillVassalizeCivsID.get(j), peaceTreaty.civsDemandsAggressors.get(i).iCivID
                                 ),
                              22.0F
                           )
                        );
                     CFG.core
                        .setCivRelationOfCivB(
                           peaceTreaty.civsDemandsAggressors.get(i).iCivID,
                           peaceTreaty.civsDemandsAggressors.get(i).lWillVassalizeCivsID.get(j),
                           Math.max(
                              CFG.core
                                 .getCivRelationOfCivB(
                                    peaceTreaty.civsDemandsAggressors.get(i).iCivID, peaceTreaty.civsDemandsAggressors.get(i).lWillVassalizeCivsID.get(j)
                                 ),
                              22.0F
                           )
                        );
                     CFG.historyManager
                        .addHistoryLog(
                           new HistoryLog_IsVassal(
                              peaceTreaty.civsDemandsAggressors.get(i).iCivID, peaceTreaty.civsDemandsAggressors.get(i).lWillVassalizeCivsID.get(j)
                           )
                        );
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            for (int i = 0; i < peaceTreaty.civsDemandsDefenders.size(); i++) {
               try {
                  for (int j = 0; j < peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.size(); j++) {
                     for (int k = 0; k < peaceTreaty.civsDemandsAggressors.size(); k++) {
                        if (peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iFromCivID
                           == peaceTreaty.civsDemandsAggressors.get(k).iCivID) {
                           for (int o = 0; o < peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.size(); o++) {
                              if (peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).iCivID
                                 == peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID) {
                                 boolean zeroProvinces = CFG.core
                                       .getCiv(peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID)
                                       .getNumOfProvs()
                                    == 0;

                                 for (int u = 0; u < peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.size(); u++) {
                                    int tempArmy0 = CFG.core
                                       .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .getArmyID(0);
                                    int tempCiv0 = CFG.core
                                       .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .getCivId();
                                    int nArmyNewOwner = CFG.core
                                       .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .getArmyCivID1(peaceTreaty.civsDemandsDefenders.get(i).iCivID);
                                    int nCivNewOwner = peaceTreaty.civsDemandsDefenders.get(i).iCivID;
                                    CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u)).updateArmy4(0);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .updateArmy4(nCivNewOwner, 0);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .setTrueOwnerOfProv(peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .setCivId(peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID, false, true);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .updateArmy4(tempCiv0, tempArmy0);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .updateArmy4(nCivNewOwner, nArmyNewOwner);
                                    if (zeroProvinces) {
                                       CFG.core
                                          .getCiv(peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID)
                                          .setPuppetOfCivId(peaceTreaty.civsDemandsDefenders.get(i).iCivID);
                                       CFG.historyManager
                                          .addHistoryLog(
                                             new HistoryLog_IsVassal(
                                                peaceTreaty.civsDemandsDefenders.get(i).iCivID,
                                                peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID
                                             )
                                          );
                                       if (CFG.core
                                             .getCivRelationOfCivB(
                                                peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID,
                                                peaceTreaty.civsDemandsDefenders.get(i).iCivID
                                             )
                                          < GameValues.gvVassal.RELEASED_VASSAL_MIN_OPINION) {
                                          CFG.core
                                             .setCivRelationOfCivB(
                                                peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID,
                                                peaceTreaty.civsDemandsDefenders.get(i).iCivID,
                                                GameValues.gvVassal.RELEASED_VASSAL_MIN_OPINION
                                             );
                                       }

                                       if (CFG.core
                                             .getCivRelationOfCivB(
                                                peaceTreaty.civsDemandsDefenders.get(i).iCivID,
                                                peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID
                                             )
                                          < GameValues.gvVassal.RELEASED_VASSAL_MIN_OPINION) {
                                          CFG.core
                                             .setCivRelationOfCivB(
                                                peaceTreaty.civsDemandsDefenders.get(i).iCivID,
                                                peaceTreaty.civsDemandsDefenders.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID,
                                                GameValues.gvVassal.RELEASED_VASSAL_MIN_OPINION
                                             );
                                       }

                                       zeroProvinces = false;
                                    }

                                    for (int m = CFG.core
                                             .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                             .getCivsSize()
                                          - 1;
                                       m >= 0;
                                       m--
                                    ) {
                                       if (CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId(m)
                                             != CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId()
                                          && CFG.core
                                                .getCiv(
                                                   CFG.core
                                                      .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                      .getCivId(m)
                                                )
                                                .getPuppetOfCiv()
                                             != CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId()
                                          && CFG.core
                                                .getCiv(
                                                   CFG.core
                                                      .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                      .getCivId()
                                                )
                                                .getPuppetOfCiv()
                                             != CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId(m)
                                          && (
                                             CFG.core
                                                      .getCiv(
                                                         CFG.core
                                                            .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                            .getCivId(m)
                                                      )
                                                      .getAlliance()
                                                   <= 0
                                                || CFG.core
                                                      .getCiv(
                                                         CFG.core
                                                            .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                            .getCivId(m)
                                                      )
                                                      .getAlliance()
                                                   != CFG.core
                                                      .getCiv(
                                                         CFG.core
                                                            .getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                            .getCivId()
                                                      )
                                                      .getAlliance()
                                          )) {
                                          CFG.gameAction
                                             .accessLost_MoveArmyToClosetsProvince(
                                                CFG.core.getProv(peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId(m),
                                                peaceTreaty.civsDemandsAggressors.get(k).lReleasableCivs.get(o).lProvinces.get(u)
                                             );
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } catch (Exception exr) {
                  CFG.exceptionStack(exr);
               }
            }

            for (int i = 0; i < peaceTreaty.civsDemandsAggressors.size(); i++) {
               try {
                  for (int j = 0; j < peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.size(); j++) {
                     for (int k = 0; k < peaceTreaty.civsDemandsDefenders.size(); k++) {
                        if (peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iFromCivID
                           == peaceTreaty.civsDemandsDefenders.get(k).iCivID) {
                           for (int o = 0; o < peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.size(); o++) {
                              if (peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).iCivID
                                 == peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID) {
                                 boolean zeroProvinces = CFG.core
                                       .getCiv(peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID)
                                       .getNumOfProvs()
                                    == 0;

                                 for (int u = 0; u < peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.size(); u++) {
                                    int tempArmy0 = CFG.core
                                       .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .getArmyID(0);
                                    int tempCiv0 = CFG.core
                                       .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .getCivId();
                                    int nArmyNewOwner = CFG.core
                                       .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .getArmyCivID1(peaceTreaty.civsDemandsAggressors.get(i).iCivID);
                                    int nCivNewOwner = peaceTreaty.civsDemandsAggressors.get(i).iCivID;
                                    CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u)).updateArmy4(0);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .updateArmy4(nCivNewOwner, 0);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .setTrueOwnerOfProv(peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .setCivId(peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID, false, true);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .updateArmy4(tempCiv0, tempArmy0);
                                    CFG.core
                                       .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                       .updateArmy4(nCivNewOwner, nArmyNewOwner);
                                    if (zeroProvinces) {
                                       CFG.core
                                          .getCiv(peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID)
                                          .setPuppetOfCivId(peaceTreaty.civsDemandsAggressors.get(i).iCivID);
                                       CFG.historyManager
                                          .addHistoryLog(
                                             new HistoryLog_IsVassal(
                                                peaceTreaty.civsDemandsAggressors.get(i).iCivID,
                                                peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID
                                             )
                                          );
                                       if (CFG.core
                                             .getCivRelationOfCivB(
                                                peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID,
                                                peaceTreaty.civsDemandsAggressors.get(i).iCivID
                                             )
                                          < GameValues.gvVassal.RELEASED_VASSAL_MIN_OPINION) {
                                          CFG.core
                                             .setCivRelationOfCivB(
                                                peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID,
                                                peaceTreaty.civsDemandsAggressors.get(i).iCivID,
                                                GameValues.gvVassal.RELEASED_VASSAL_MIN_OPINION
                                             );
                                       }

                                       if (CFG.core
                                             .getCivRelationOfCivB(
                                                peaceTreaty.civsDemandsAggressors.get(i).iCivID,
                                                peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID
                                             )
                                          < GameValues.gvVassal.RELEASED_VASSAL_MIN_OPINION) {
                                          CFG.core
                                             .setCivRelationOfCivB(
                                                peaceTreaty.civsDemandsAggressors.get(i).iCivID,
                                                peaceTreaty.civsDemandsAggressors.get(i).lReleasableCivs_TakeControl.get(j).iVassalCivID,
                                                GameValues.gvVassal.RELEASED_VASSAL_MIN_OPINION
                                             );
                                       }

                                       zeroProvinces = false;
                                    }

                                    for (int m = CFG.core
                                             .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                             .getCivsSize()
                                          - 1;
                                       m >= 0;
                                       m--
                                    ) {
                                       if (CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId(m)
                                             != CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId()
                                          && CFG.core
                                                .getCiv(
                                                   CFG.core
                                                      .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                      .getCivId(m)
                                                )
                                                .getPuppetOfCiv()
                                             != CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId()
                                          && CFG.core
                                                .getCiv(
                                                   CFG.core
                                                      .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                      .getCivId()
                                                )
                                                .getPuppetOfCiv()
                                             != CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId(m)
                                          && (
                                             CFG.core
                                                      .getCiv(
                                                         CFG.core
                                                            .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                            .getCivId(m)
                                                      )
                                                      .getAlliance()
                                                   <= 0
                                                || CFG.core
                                                      .getCiv(
                                                         CFG.core
                                                            .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                            .getCivId(m)
                                                      )
                                                      .getAlliance()
                                                   != CFG.core
                                                      .getCiv(
                                                         CFG.core
                                                            .getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u))
                                                            .getCivId()
                                                      )
                                                      .getAlliance()
                                          )) {
                                          CFG.gameAction
                                             .accessLost_MoveArmyToClosetsProvince(
                                                CFG.core.getProv(peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u)).getCivId(m),
                                                peaceTreaty.civsDemandsDefenders.get(k).lReleasableCivs.get(o).lProvinces.get(u)
                                             );
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } catch (Exception exr) {
                  CFG.exceptionStack(exr);
               }
            }

            try {
               for (int i = 0; i < peaceTreaty.civsDemandsDefenders.size(); i++) {
                  for (int j = 0; j < peaceTreaty.civsDemandsAggressors.size(); j++) {
                     if (CFG.core.getCivsAtWar(peaceTreaty.civsDemandsDefenders.get(i).iCivID, peaceTreaty.civsDemandsAggressors.get(j).iCivID)) {
                        CFG.core
                           .acceptPeaceOffer(
                              peaceTreaty.civsDemandsDefenders.get(i).iCivID, peaceTreaty.civsDemandsAggressors.get(j).iCivID, peaceTreaty.TRUCE_LENGTH + 1
                           );
                        if (CFG.core.getMilitaryAccess(peaceTreaty.civsDemandsDefenders.get(i).iCivID, peaceTreaty.civsDemandsAggressors.get(j).iCivID) <= 0
                           && CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).iCivID).getPuppetOfCiv()
                              != peaceTreaty.civsDemandsAggressors.get(j).iCivID
                           && CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(j).iCivID).getPuppetOfCiv()
                              != peaceTreaty.civsDemandsDefenders.get(i).iCivID) {
                           CFG.gameAction
                              .accessLost_UpdateArmies(peaceTreaty.civsDemandsDefenders.get(i).iCivID, peaceTreaty.civsDemandsAggressors.get(j).iCivID);
                        }

                        if (CFG.core.getMilitaryAccess(peaceTreaty.civsDemandsAggressors.get(j).iCivID, peaceTreaty.civsDemandsDefenders.get(i).iCivID) <= 0
                           && CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).iCivID).getPuppetOfCiv()
                              != peaceTreaty.civsDemandsAggressors.get(j).iCivID
                           && CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(j).iCivID).getPuppetOfCiv()
                              != peaceTreaty.civsDemandsDefenders.get(i).iCivID) {
                           CFG.gameAction
                              .accessLost_UpdateArmies(peaceTreaty.civsDemandsAggressors.get(j).iCivID, peaceTreaty.civsDemandsDefenders.get(i).iCivID);
                        }
                     } else if (CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(i).iCivID).getPuppetOfCiv()
                           == peaceTreaty.civsDemandsAggressors.get(j).iCivID
                        || CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(j).iCivID).getPuppetOfCiv() == peaceTreaty.civsDemandsDefenders.get(i).iCivID) {
                        CFG.core
                           .acceptPeaceOffer(
                              peaceTreaty.civsDemandsDefenders.get(i).iCivID, peaceTreaty.civsDemandsAggressors.get(j).iCivID, peaceTreaty.TRUCE_LENGTH + 1
                           );
                     }
                  }
               }
            } catch (Exception exr) {
               CFG.exceptionStack(exr);
            }

            try {
               for (int j = 0; j < peaceTreaty.civsDemandsDefenders.size(); j++) {
                  if (CFG.core.getCiv(peaceTreaty.civsDemandsDefenders.get(j).iCivID).getNumOfProvs() == 0) {
                     for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                        if (CFG.core.getCiv(i).getPuppetOfCiv() == peaceTreaty.civsDemandsDefenders.get(j).iCivID) {
                           CFG.core.getCiv(i).setPuppetOfCivId(i);
                        }
                     }

                     if (CFG.hreMgr.getHRE().getIsElector(peaceTreaty.civsDemandsDefenders.get(j).iCivID)) {
                        CFG.hreMgr.getHRE().removeElector(peaceTreaty.civsDemandsDefenders.get(j).iCivID);
                        CFG.hreMgr.getHRE().addStrongestPrinceAsElector();
                     }
                  }
               }
            } catch (Exception exr) {
               CFG.exceptionStack(exr);
            }

            try {
               for (int j = 0; j < peaceTreaty.civsDemandsAggressors.size(); j++) {
                  if (CFG.core.getCiv(peaceTreaty.civsDemandsAggressors.get(j).iCivID).getNumOfProvs() == 0) {
                     for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                        if (CFG.core.getCiv(i).getPuppetOfCiv() == peaceTreaty.civsDemandsAggressors.get(j).iCivID) {
                           CFG.core.getCiv(i).setPuppetOfCivId(i);
                        }

                        if (CFG.hreMgr.getHRE().getIsElector(peaceTreaty.civsDemandsAggressors.get(j).iCivID)) {
                           CFG.hreMgr.getHRE().removeElector(peaceTreaty.civsDemandsAggressors.get(j).iCivID);
                           CFG.hreMgr.getHRE().addStrongestPrinceAsElector();
                        }
                     }
                  }
               }
            } catch (Exception exr) {
               CFG.exceptionStack(exr);
            }

            try {
               for (int i = 0; i < peaceTreaty.civsDataDefenders.size(); i++) {
                  Core.addSimpleTask(
                     new Core.SimpleTask("buildCivilizationRegions" + peaceTreaty.civsDataDefenders.get(i).iCivID, peaceTreaty.civsDataDefenders.get(i).iCivID) {
                        @Override
                        public void update() {
                           try {
                              CFG.core.buildCivilizationRegions(this.id);
                           } catch (Exception var2) {
                           }
                        }
                     }
                  );
               }
            } catch (Exception exr) {
               CFG.exceptionStack(exr);
            }

            try {
               for (int i = 0; i < peaceTreaty.civsDataAggressors.size(); i++) {
                  Core.addSimpleTask(
                     new Core.SimpleTask(
                        "buildCivilizationRegions" + peaceTreaty.civsDataAggressors.get(i).iCivID, peaceTreaty.civsDataAggressors.get(i).iCivID
                     ) {
                        @Override
                        public void update() {
                           try {
                              CFG.core.buildCivilizationRegions(this.id);
                           } catch (Exception var2) {
                           }
                        }
                     }
                  );
               }
            } catch (Exception exr) {
               CFG.exceptionStack(exr);
            }

            try {
               for (int i = 0; i < peaceTreaty.civsDataDefenders.size(); i++) {
                  if (CFG.core.getCiv(peaceTreaty.civsDataDefenders.get(i).iCivID).getNumOfProvs() == 0) {
                     for (int z = CFG.core.getCiv(peaceTreaty.civsDataDefenders.get(i).iCivID).getArmyInAnotherProvinceSize() - 1; z >= 0; z--) {
                        CFG.core
                           .getProv(CFG.core.getCiv(peaceTreaty.civsDataDefenders.get(i).iCivID).getArmyInAnotherProviP(z))
                           .updateArmy4(peaceTreaty.civsDataDefenders.get(i).iCivID, 0);
                     }

                     CFG.core.getCiv(peaceTreaty.civsDataDefenders.get(i).iCivID).setNumberOfUnits(0);
                  }
               }

               for (int i = 0; i < peaceTreaty.civsDataAggressors.size(); i++) {
                  if (CFG.core.getCiv(peaceTreaty.civsDataAggressors.get(i).iCivID).getNumOfProvs() == 0) {
                     for (int z = CFG.core.getCiv(peaceTreaty.civsDataAggressors.get(i).iCivID).getArmyInAnotherProvinceSize() - 1; z >= 0; z--) {
                        CFG.core
                           .getProv(CFG.core.getCiv(peaceTreaty.civsDataAggressors.get(i).iCivID).getArmyInAnotherProviP(z))
                           .updateArmy4(peaceTreaty.civsDataAggressors.get(i).iCivID, 0);
                     }

                     CFG.core.getCiv(peaceTreaty.civsDataAggressors.get(i).iCivID).setNumberOfUnits(0);
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            int tWarID = -1;

            try {
               for (int i = 0; i < CFG.core.getWarsSize(); i++) {
                  if (CFG.core.getWar(i).WAR_TAG.equals(peaceTreaty.WAR_TAG)) {
                     tWarID = i;
                     break;
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            try {
               if (tWarID >= 0) {
                  boolean everyoneAtPeace = true;

                  try {
                     if (CFG.core.getWar(tWarID).rebelsWar
                        && CFG.core.getWar(tWarID).getAggressorID(0).getCivID() > 0
                        && CFG.core.getCiv(CFG.core.getWar(tWarID).getAggressorID(0).getCivID()).getNumOfProvs() > 0) {
                        int aggCivID = CFG.core.getWar(tWarID).getAggressorID(0).getCivID();
                        CFG.core.getCiv(aggCivID).setGold(Math.max(100L, CFG.core.getCiv(aggCivID).getGold()));
                        String nRealTag = CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(aggCivID).getCivTag());

                        for (int a = 0; a < CFG.core.getCiv(aggCivID).getNumOfProvs(); a++) {
                           if (!CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).isOccupied()) {
                              for (int b = CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).getPop().getNatsSize() - 1; b >= 0; b--) {
                                 if (CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).getPop().getCivID(b) != aggCivID
                                    && nRealTag.equals(
                                       CFG.ideologiesMgr
                                          .getRealTag(
                                             CFG.core.getCiv(CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).getPop().getCivID(b)).getCivTag()
                                          )
                                    )) {
                                    CFG.core
                                       .getProv(CFG.core.getCiv(aggCivID).getProvID(a))
                                       .getPop()
                                       .setPopulationOfCivID(
                                          aggCivID,
                                          CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).getPop().getPopulationOfCivID(aggCivID)
                                             + CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).getPop().getPopulationID(b)
                                       );
                                    CFG.core
                                       .getProv(CFG.core.getCiv(aggCivID).getProvID(a))
                                       .getPop()
                                       .setPopulationOfCivID(CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).getPop().getCivID(b), 10);
                                 }
                              }

                              CFG.core
                                 .getProv(CFG.core.getCiv(aggCivID).getProvID(a))
                                 .setRevRisk(
                                    Math.min(CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).getRevRisk(), GameValues.gvRebels.REBELS_WON_MAX_REV_RISK)
                                 );
                              CFG.core
                                 .getProv(CFG.core.getCiv(aggCivID).getProvID(a))
                                 .setHappi(
                                    Math.max(CFG.core.getProv(CFG.core.getCiv(aggCivID).getProvID(a)).getHappi(), GameValues.gvRebels.REBELS_WON_MIN_HAPPINESS)
                                 );
                              addAssimilateFree(aggCivID, CFG.core.getCiv(aggCivID).getProvID(a), GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MAX);
                           }
                        }
                     }
                  } catch (Exception ex) {
                     CFG.exceptionStack(ex);
                  }

                  for (int i = 0; i < CFG.core.getWar(tWarID).getDefendersSize(); i++) {
                     for (int j = 0; j < CFG.core.getWar(tWarID).getAggressorsSize(); j++) {
                        if (CFG.core.getCivsAtWar(CFG.core.getWar(tWarID).getDefenderID(i).getCivID(), CFG.core.getWar(tWarID).getAggressorID(j).getCivID())) {
                           everyoneAtPeace = false;
                           i = CFG.core.getWar(tWarID).getDefendersSize();
                           break;
                        }
                     }
                  }

                  if (everyoneAtPeace) {
                     CFG.core.removeWarData(tWarID);
                  } else {
                     for (int i = CFG.core.getWar(tWarID).getDefendersSize() - 1; i >= 0; i--) {
                        boolean isAtPeace = true;

                        for (int j = 0; j < CFG.core.getWar(tWarID).getAggressorsSize(); j++) {
                           if (CFG.core.getCivsAtWar(CFG.core.getWar(tWarID).getDefenderID(i).getCivID(), CFG.core.getWar(tWarID).getAggressorID(j).getCivID())
                              )
                            {
                              isAtPeace = false;
                              break;
                           }
                        }

                        if (isAtPeace) {
                           CFG.core.getWar(tWarID).removeDefender(CFG.core.getWar(tWarID).getDefenderID(i).getCivID());
                        }
                     }

                     for (int i = CFG.core.getWar(tWarID).getAggressorsSize() - 1; i >= 0; i--) {
                        boolean isAtPeace = true;

                        for (int j = 0; j < CFG.core.getWar(tWarID).getDefendersSize(); j++) {
                           if (CFG.core.getCivsAtWar(CFG.core.getWar(tWarID).getDefenderID(j).getCivID(), CFG.core.getWar(tWarID).getAggressorID(i).getCivID())
                              )
                            {
                              isAtPeace = false;
                              break;
                           }
                        }

                        if (isAtPeace) {
                           CFG.core.getWar(tWarID).removeAggressor(CFG.core.getWar(tWarID).getAggressorID(i).getCivID());
                        }
                     }

                     if (CFG.core.getWar(tWarID).getDefendersSize() == 0 || CFG.core.getWar(tWarID).getAggressorsSize() == 0) {
                        CFG.core.removeWarData(tWarID);
                     }
                  }
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         CFG.core.lPeaceTreaties.remove(peaceID);
      }
   }

   public static final void declinePeaceTreaty(int iCivID, String nTag) {
      int peaceID = CFG.core.getPeaceTreaty_GameDataID(nTag);

      for (int i = 0; i < CFG.core.lPeaceTreaties.get(peaceID).peaceTreaty_GameData.civsDemandsAggressors.size(); i++) {
         if (CFG.core.lPeaceTreaties.get(peaceID).peaceTreaty_GameData.civsDemandsAggressors.get(i).peaceTreatyAccepted) {
            CFG.core
               .getCiv(CFG.core.lPeaceTreaties.get(peaceID).peaceTreaty_GameData.civsDemandsAggressors.get(i).iCivID)
               .getCivDiploGD()
               .messageBox
               .addMessage(new Message_PeaceTreaty_Rejected(iCivID));
         }
      }

      for (int i = 0; i < CFG.core.lPeaceTreaties.get(peaceID).peaceTreaty_GameData.civsDemandsDefenders.size(); i++) {
         if (CFG.core.lPeaceTreaties.get(peaceID).peaceTreaty_GameData.civsDemandsDefenders.get(i).peaceTreatyAccepted) {
            CFG.core
               .getCiv(CFG.core.lPeaceTreaties.get(peaceID).peaceTreaty_GameData.civsDemandsDefenders.get(i).iCivID)
               .getCivDiploGD()
               .messageBox
               .addMessage(new Message_PeaceTreaty_Rejected(iCivID));
         }
      }

      CFG.core.lPeaceTreaties.remove(peaceID);
   }

   public static final boolean sendTradeRequest(int iToCivID, int iFromCivID, TradeRequest_GameData tradeRequest) {
      if (CFG.core.getCiv(iFromCivID).getDiploPoints() >= GameValues.gvTrade.COST_OFFER_TRADE_REQUEST_DIPLOMACY_POINTS) {
         CFG.core.getCiv(iToCivID).getCivDiploGD().messageBox.addMessage(new Message_TradeRequest(iFromCivID, tradeRequest));
         CFG.core
            .getCiv(iFromCivID)
            .setDiploPoints(CFG.core.getCiv(iFromCivID).getDiploPoints() - GameValues.gvTrade.COST_OFFER_TRADE_REQUEST_DIPLOMACY_POINTS);
         if (!CFG.core.getCiv(iFromCivID).getIsPlayer()) {
            CFG.core.getCiv(iFromCivID).addSentMessages(new Civilization_SentMessages(iToCivID, MessageType.TRADE_REQUEST));
         }

         return true;
      } else {
         return false;
      }
   }

   public static final void acceptTradeRequest(int iCivID, int iFromCivID, TradeRequest_GameData tradeRequest) {
      if (tradeRequest.listLEFT.militaryAccess) {
         CFG.core.setMilitaryAccess(iCivID, iFromCivID, GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS);
         CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iFromCivID, iCivID));
      }

      if (tradeRequest.listRight.militaryAccess) {
         CFG.core.setMilitaryAccess(iFromCivID, iCivID, GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS);
         CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iCivID, iFromCivID));
      }

      if (tradeRequest.listLEFT.iGold > 0) {
         CFG.core.getCiv(iFromCivID).setGold(CFG.core.getCiv(iFromCivID).getGold() - tradeRequest.listLEFT.iGold);
         CFG.core.getCiv(iCivID).setGold(CFG.core.getCiv(iCivID).getGold() + tradeRequest.listLEFT.iGold);
      }

      if (tradeRequest.listLEFT.lProvinces.size() > 0) {
         for (int i = 0; i < tradeRequest.listLEFT.lProvinces.size(); i++) {
            if (CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).getCivId() == iFromCivID
               && CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).getTrueOwnerOfProv() == iFromCivID) {
               int tempArmy0 = CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).getArmyID(0);
               int tempCiv0 = CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).getCivId();
               int tempArmyNewOwner = CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).getArmyCivID1(iCivID);
               CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).updateArmy4(0);
               CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).setTrueOwnerOfProv(iCivID);
               CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).setCivId(iCivID, false);
               CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).updateArmy4(tempCiv0, tempArmy0);
               CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).updateArmy4(iCivID, tempArmyNewOwner);
               List<Integer> tempCivsLostAccess = new ArrayList<>();

               for (int j = 0; j < CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).getCivsSize(); j++) {
                  tempCivsLostAccess.add(CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).getCivId(j));
               }

               for (int j = 0; j < tempCivsLostAccess.size(); j++) {
                  if (CFG.core.getCiv(tempCivsLostAccess.get(j)).getPuppetOfCiv() != iCivID
                     && CFG.core.getCiv(iCivID).getPuppetOfCiv() != tempCivsLostAccess.get(j)
                     && (
                        CFG.core.getCiv(tempCivsLostAccess.get(j)).getAlliance() <= 0
                           || CFG.core.getCiv(tempCivsLostAccess.get(j)).getAlliance() != CFG.core.getCiv(iCivID).getAlliance()
                     )
                     && CFG.core.getMilitaryAccess(tempCivsLostAccess.get(j), iCivID) <= 0) {
                     CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivsLostAccess.get(j), tradeRequest.listLEFT.lProvinces.get(i));
                  }
               }

               if (!CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).isCapital()) {
                  CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).removeCapitalCityIcon();
               }

               CFG.core.getProv(tradeRequest.listLEFT.lProvinces.get(i)).getCores().removeCore(tradeRequest.iCivLEFT);
            }
         }

         CFG.core.buildCivilizationsRegions_TextOver(iFromCivID);
         CFG.core.buildCivilizationsRegions_TextOver(iCivID);
      }

      if (tradeRequest.listLEFT.iDeclareWarOnCivID > 0) {
         CFG.core.declareWar(iFromCivID, tradeRequest.listLEFT.iDeclareWarOnCivID, false);
      }

      if (tradeRequest.listLEFT.iFormCoalitionAgainst > 0) {
         CFG.core.declareWar(iFromCivID, tradeRequest.listLEFT.iFormCoalitionAgainst, false);
         CFG.core.declareWar(iCivID, tradeRequest.listLEFT.iFormCoalitionAgainst, false);
         CFG.core.setCivNonAggressionPact(iFromCivID, iCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT);
         CFG.core.setMilitaryAccess(iFromCivID, iCivID, GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS);
         CFG.core.setMilitaryAccess(iCivID, iFromCivID, GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS);
         CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iCivID, iFromCivID));
         CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iFromCivID, iCivID));
      }

      if (tradeRequest.listLEFT.defensivePact) {
         CFG.core.setDefensivePact(iFromCivID, iCivID, GameValues.gvDipDefensivePact.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_DEFENSIVE_PACT);
         CFG.historyManager.addHistoryLog(new HistoryLog_SignedDefensivePact(iCivID, iFromCivID));
      }

      if (tradeRequest.listLEFT.nonAggressionPact) {
         CFG.core.setCivNonAggressionPact(iFromCivID, iCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT);
         CFG.historyManager.addHistoryLog(new HistoryLog_SignedNonAggressionPact(iCivID, iFromCivID));
      }

      if (tradeRequest.listLEFT.proclaimIndependence) {
         CFG.core.setGuarantee(iFromCivID, iCivID, GameValues.gvDipGuarantee.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_GUARANTEE);
         CFG.historyManager.addHistoryLog(new HistoryLog_Guarantee(iFromCivID, iCivID));
      }

      if (tradeRequest.listRight.iGold > 0) {
         CFG.core.getCiv(iCivID).setGold(CFG.core.getCiv(iCivID).getGold() - tradeRequest.listRight.iGold);
         CFG.core.getCiv(iFromCivID).setGold(CFG.core.getCiv(iFromCivID).getGold() + tradeRequest.listRight.iGold);
      }

      if (tradeRequest.listRight.lProvinces.size() > 0) {
         for (int i = 0; i < tradeRequest.listRight.lProvinces.size(); i++) {
            if (CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).getCivId() == iCivID
               && CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).getTrueOwnerOfProv() == iCivID) {
               int tempArmy0 = CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).getArmyID(0);
               int tempCiv0 = CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).getCivId();
               int tempArmyNewOwner = CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).getArmyCivID1(iCivID);
               CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).updateArmy4(0);
               CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).setTrueOwnerOfProv(iFromCivID);
               CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).setCivId(iFromCivID, false);
               CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).updateArmy4(tempCiv0, tempArmy0);
               CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).updateArmy4(iCivID, tempArmyNewOwner);
               List<Integer> tempCivsLostAccess = new ArrayList<>();

               for (int j = 0; j < CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).getCivsSize(); j++) {
                  tempCivsLostAccess.add(CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).getCivId(j));
               }

               for (int j = 0; j < tempCivsLostAccess.size(); j++) {
                  if (CFG.core.getCiv(tempCivsLostAccess.get(j)).getPuppetOfCiv() != iFromCivID
                     && CFG.core.getCiv(iFromCivID).getPuppetOfCiv() != tempCivsLostAccess.get(j)
                     && (
                        CFG.core.getCiv(tempCivsLostAccess.get(j)).getAlliance() <= 0
                           || CFG.core.getCiv(tempCivsLostAccess.get(j)).getAlliance() != CFG.core.getCiv(iFromCivID).getAlliance()
                     )
                     && CFG.core.getMilitaryAccess(tempCivsLostAccess.get(j), iFromCivID) <= 0) {
                     CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivsLostAccess.get(j), tradeRequest.listRight.lProvinces.get(i));
                  }
               }

               if (!CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).isCapital()) {
                  CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).removeCapitalCityIcon();
               }

               CFG.core.getProv(tradeRequest.listRight.lProvinces.get(i)).getCores().removeCore(tradeRequest.iCivRIGHT);
            }
         }

         CFG.core.buildCivilizationsRegions_TextOver(iFromCivID);
         CFG.core.buildCivilizationsRegions_TextOver(iCivID);
      }

      if (tradeRequest.listRight.iDeclareWarOnCivID > 0) {
         CFG.core.declareWar(iCivID, tradeRequest.listRight.iDeclareWarOnCivID, false);
      }

      if (tradeRequest.listRight.iFormCoalitionAgainst > 0) {
         CFG.core.declareWar(iFromCivID, tradeRequest.listRight.iFormCoalitionAgainst, false);
         CFG.core.declareWar(iCivID, tradeRequest.listRight.iFormCoalitionAgainst, false);
         CFG.core.setCivNonAggressionPact(iFromCivID, iCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT);
         CFG.core.setMilitaryAccess(iFromCivID, iCivID, GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS);
         CFG.core.setMilitaryAccess(iCivID, iFromCivID, GameValues.gvDipMilitaryAccess.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS);
         CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iFromCivID, iCivID));
         CFG.historyManager.addHistoryLog(new HistoryLog_HaveMilitartyAccess(iCivID, iFromCivID));
      }

      if (tradeRequest.listRight.defensivePact) {
         CFG.core.setDefensivePact(iFromCivID, iCivID, GameValues.gvDipDefensivePact.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_DEFENSIVE_PACT);
         CFG.historyManager.addHistoryLog(new HistoryLog_SignedDefensivePact(iFromCivID, iCivID));
      }

      if (tradeRequest.listRight.nonAggressionPact) {
         CFG.core.setCivNonAggressionPact(iFromCivID, iCivID, GameValues.gvDipNonAggression.DIPLOMACY_MAX_NUMBER_OF_TURNS_NON_AGGRESSION_PACT);
         CFG.historyManager.addHistoryLog(new HistoryLog_SignedNonAggressionPact(iCivID, iFromCivID));
      }

      if (tradeRequest.listRight.proclaimIndependence) {
         CFG.core.setGuarantee(iCivID, iFromCivID, GameValues.gvDipGuarantee.DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_GUARANTEE);
         CFG.historyManager.addHistoryLog(new HistoryLog_Guarantee(iFromCivID, iCivID));
      }

      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_TradeReuest_Accepted(iCivID));
   }

   public static final void declineTradeRequest(int iCivID, int iFromCivID, TradeRequest_GameData tradeRequest) {
      CFG.core.getCiv(iFromCivID).getCivDiploGD().messageBox.addMessage(new Message_TradeReuest_Denied(iCivID));
   }

   public static String getTradeRequest_LikelihoodOfSuccess_Text() {
      try {
         int tradeOut = AIPlaystyle.tradeDealAI_ResponseInfo(CFG.tradeRequest, CFG.tradeRequest.iCivLEFT, CFG.tradeRequest.iCivRIGHT);
         switch (tradeOut) {
            case -1:
               return CFG.lang.get("Low");
            case 0:
               return CFG.lang.get("Medium");
            case 1:
            default:
               return CFG.lang.get("Medium");
            case 2:
               return CFG.lang.get("High");
         }
      } catch (Exception var1) {
         return !CFG.core.getCiv(CFG.tradeRequest.iCivRIGHT).getIsPlayer() ? CFG.lang.get("Medium") : CFG.lang.get("NoData");
      }
   }

   public static void enforcePeace(int byCivID, int civID, int warID) {
      if (CFG.core.getCiv(byCivID).getDiploPoints() >= GameValues.gvEnforcePeace.COST_ENFORCE_PEACE) {
         boolean truceAccepted = false;
         CFG.core.getCiv(byCivID).setDiploPoints(CFG.core.getCiv(byCivID).getDiploPoints() - GameValues.gvEnforcePeace.COST_ENFORCE_PEACE);
         float score = GameValues.gvEnforcePeace.ENFORCE_PEACE_SCORE_BASE;
         if (CFG.core.getCiv(byCivID).getCapitalProvID() >= 0 && CFG.core.getCiv(civID).getCapitalProvID() >= 0) {
            score += GameValues.gvEnforcePeace.ENFORCE_PEACE_SCORE_DISTANCE
               * Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(byCivID).getCapitalProvID(), CFG.core.getCiv(civID).getCapitalProvID());
         } else {
            score += GameValues.gvEnforcePeace.ENFORCE_PEACE_SCORE_DISTANCE;
         }

         try {
            float aggressorsArmy = 0.0F;
            int defendersArmy = 0;

            for (int i = 0; i < CFG.core.getWar(warID).getAggressorsSize(); i++) {
               aggressorsArmy += CFG.core.getCiv(CFG.core.getWar(warID).getAggressorID(i).getCivID()).getNumberOfUnits();
               if (CFG.core.getCiv(CFG.core.getWar(warID).getAggressorID(i).getCivID()).getGold() > 0L) {
                  aggressorsArmy += (float)CFG.core.getCiv(CFG.core.getWar(warID).getAggressorID(i).getCivID()).getGold()
                     / GameValues.gvArmyRecruit.COST_OF_RECRUIT_ARMY_GOLD_PER_UNIT;
               }
            }

            aggressorsArmy *= GameValues.gvEnforcePeace.ENFORCE_PEACE_SCORE_ARMY_AGGRESSORS_MODIFIER;

            for (int i = 0; i < CFG.core.getWar(warID).getDefendersSize(); i++) {
               defendersArmy += CFG.core.getCiv(CFG.core.getWar(warID).getDefenderID(i).getCivID()).getNumberOfUnits();
            }

            defendersArmy += (int)(CFG.core.getCiv(byCivID).getNumberOfUnits() * GameValues.gvEnforcePeace.ENFORCE_PEACE_SCORE_PLAYERS_ARMY_MODIFIER);
            score += GameValues.gvEnforcePeace.ENFORCE_PEACE_SCORE_ARMY
               * Math.min(GameValues.gvEnforcePeace.ENFORCE_PEACE_SCORE_ARMY_MAX_MODIFIER, Math.max(0.01F, defendersArmy / aggressorsArmy));
            score += GameValues.gvEnforcePeace.ENFORCE_PEACE_SCORE_CURRENT_WAR_SCORE * (CFG.core.getWar(warID).getWarScore() / 100.0F);
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         CFG.core.getCiv(civID).setRelationD(byCivID, CFG.core.getCiv(civID).getRelationD(byCivID) + GameValues.gvEnforcePeace.ENFORCE_PEACE_RELATIONS_CHANGE);
         CFG.core.getCiv(byCivID).setRelationD(civID, CFG.core.getCiv(byCivID).getRelationD(civID) + GameValues.gvEnforcePeace.ENFORCE_PEACE_RELATIONS_CHANGE);

         try {
            CFG.core
               .getCiv(CFG.core.getWar(warID).getDefenderID(0).getCivID())
               .setRelationD(byCivID, CFG.core.getCiv(civID).getRelationD(byCivID) + GameValues.gvEnforcePeace.ENFORCE_PEACE_RELATIONS_DEFENDER);
            CFG.core
               .getCiv(byCivID)
               .setRelationD(
                  CFG.core.getWar(warID).getDefenderID(0).getCivID(),
                  CFG.core.getCiv(byCivID).getRelationD(CFG.core.getWar(warID).getDefenderID(0).getCivID())
                     + GameValues.gvEnforcePeace.ENFORCE_PEACE_RELATIONS_DEFENDER
               );
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         if (GameValues.gvEnforcePeace.ENABLE_REFUSE_IF_HIGHER_RANK && CFG.core.getCiv(civID).getRankPos() < CFG.core.getCiv(byCivID).getRankPos()) {
            score = -1000.0F;
         }

         try {
            if (score >= 0.0F) {
               truceAccepted = true;
               List<Boolean> lDefenders = new ArrayList<>();
               List<Boolean> lAggressors = new ArrayList<>();

               for (int o = 0; o < CFG.core.getWar(warID).getAggressorsSize(); o++) {
                  lAggressors.add(true);
               }

               for (int o = 0; o < CFG.core.getWar(warID).getDefendersSize(); o++) {
                  lDefenders.add(true);
               }

               Menu_PeaceTreaty.WAR_ID = warID;
               CFG.peaceTreatyData = new PeaceTreaty_Data(Menu_PeaceTreaty.WAR_ID, lDefenders, lAggressors, true);
               CFG.peaceTreatyData.preparePeaceTreatyToSend(civID);
               CFG.core.lPeaceTreaties.add(new PeaceTreaty_GameData_MessageData(CFG.peaceTreatyData.peaceTreatyGD));
               String peaceTreatyTag = CFG.core.lPeaceTreaties.get(CFG.core.lPeaceTreaties.size() - 1).PEACE_TREATY_TAG;
               acceptPeaceTreaty(civID, peaceTreatyTag, true);
               if (GameValues.gvEnforcePeace.ENFORCE_PEACE_SIGN_TRUCE_WITH_AGGRESSOR) {
                  CFG.core.setCivTruce(byCivID, civID, GameValues.gvEnforcePeace.ENFORCE_PEACE_SIGN_TRUCE_WITH_AGGRESSOR_TURNS);
               }
            } else {
               truceAccepted = false;
               CFG.core.joinWar(byCivID, civID, warID);
               if (CFG.core.getCivsAtWar(byCivID, civID)) {
                  CFG.core.getCiv(byCivID).getCivDiploGD().messageBox.addMessage(new Message_War(civID, byCivID));
                  sNCIAW(civID, byCivID);
                  CFG.menus.rebuildInGame_Messages();
                  CFG.menus.setVisible_Menu_InGame_CurrentWars(true);
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         if (truceAccepted) {
            CFG.menus.rebuildMenu_InGame_InfoboxSmallFlags(CFG.lang.get("EnforcePeaceAccepted1"), byCivID, civID, Images.infoTruce);
         } else {
            CFG.menus.rebuildMenu_InGame_InfoboxSmallFlags(CFG.lang.get("EnforcePeaceRefused1"), byCivID, civID, Images.infoTruce);
         }
      }
   }

   public static void sNCIAW(int civA, int civB) {
      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         if (civA != CFG.core.getPlayer(i).getCivId() && civB != CFG.core.getPlayer(i).getCivId()) {
            if (CFG.core.getCiv(civA).civNeighbors.isNeighbor(CFG.core.getPlayer(i).getCivId())) {
               CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCivDiploGD().messageBox.addMessage(new Message_NW(civA, civB));
            }

            if (CFG.core.getCiv(civB).civNeighbors.isNeighbor(CFG.core.getPlayer(i).getCivId())) {
               CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCivDiploGD().messageBox.addMessage(new Message_NW(civA, civB));
            }
         }
      }
   }

   public static void sNCST(int civA, int civB) {
      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         if (civA != CFG.core.getPlayer(i).getCivId() && civB != CFG.core.getPlayer(i).getCivId()) {
            if (CFG.core.getCiv(civA).civNeighbors.isNeighbor(CFG.core.getPlayer(i).getCivId())) {
               CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCivDiploGD().messageBox.addMessage(new Message_NTR(civA, civB));
            }

            if (CFG.core.getCiv(civB).civNeighbors.isNeighbor(CFG.core.getPlayer(i).getCivId())) {
               CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCivDiploGD().messageBox.addMessage(new Message_NTR(civA, civB));
            }
         }
      }
   }

   public static final void buildFriendlyCivs() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         CFG.core.getCiv(i).clearFriendlyCivs();
      }

      for (int i = 1; i < CFG.core.getCivsSize() - 1; i++) {
         for (int j = i + 1; j < CFG.core.getCivsSize(); j++) {
            if (CFG.core.getCivRelationOfCivB(i, j) > GameValues.gvRelations.FRIENDLY_MIN_RELATION) {
               CFG.core.getCiv(i).addFriendlyCiv(j);
            } else if (CFG.core.getCivRelationOfCivB(i, j) < GameValues.gvRelations.HATED_MIN_RELATION) {
               CFG.core.getCiv(i).addHatedCiv(j);
            }

            if (CFG.core.getCivRelationOfCivB(j, i) > GameValues.gvRelations.FRIENDLY_MIN_RELATION) {
               CFG.core.getCiv(j).addFriendlyCiv(i);
            } else if (CFG.core.getCivRelationOfCivB(j, i) < GameValues.gvRelations.HATED_MIN_RELATION) {
               CFG.core.getCiv(j).addHatedCiv(i);
            }
         }
      }
   }

   public static final void updatePlayersFriendlyCivs() {
      if (!CFG.SPECTATOR_MODE) {
         try {
            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getNumOfProvs() > 0) {
                  for (int z = CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getFriendlyCivsSize() - 1; z >= 0; z--) {
                     if (CFG.core
                           .getCivRelationOfCivB(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getFriendlyCiv(z).iCivID, CFG.core.getPlayer(i).getCivId())
                        < GameValues.gvRelations.FRIENDLY_MIN_RELATION - 5) {
                        CFG.core
                           .getCiv(CFG.core.getPlayer(i).getCivId())
                           .removeFriendlyCiv(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getFriendlyCiv(z).iCivID);
                     }
                  }
               }
            }
         } catch (Exception var2) {
         }
      }
   }

   public static final void checkCivsHatedCivilizations_IfStillExists() {
      try {
         for (int i = 1 + GameCalendar.TURNID % GameValues.gvUpdate.HATED_CIVS_CHECK_INTERVAL_TURNS;
            i < CFG.core.getCivsSize();
            i += GameValues.gvUpdate.HATED_CIVS_CHECK_INTERVAL_TURNS
         ) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
               for (int z = CFG.core.getCiv(i).getHatedCivsSize() - 1; z >= 0; z--) {
                  if (CFG.core.getCiv(CFG.core.getCiv(i).getHatedCiv(z).iCivID).getNumOfProvs() == 0) {
                     CFG.core.getCiv(i).removeHatedCiv(CFG.core.getCiv(i).getHatedCiv(z).iCivID);
                  }
               }
            }
         }

         for (int i = 1 + GameCalendar.TURNID % GameValues.gvUpdate.HATED_CIVS_CHECK_INTERVAL_TURNS;
            i < CFG.core.getCivsSize();
            i += GameValues.gvUpdate.HATED_CIVS_CHECK_INTERVAL_TURNS
         ) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
               for (int z = CFG.core.getCiv(i).getFriendlyCivsSize() - 1; z >= 0; z--) {
                  if (CFG.core.getCivRelationOfCivB(CFG.core.getCiv(i).getFriendlyCiv(z).iCivID, i) < GameValues.gvRelations.FRIENDLY_MIN_RELATION - 5) {
                     CFG.core.getCiv(i).removeFriendlyCiv(CFG.core.getCiv(i).getFriendlyCiv(z).iCivID);
                  }
               }
            }
         }
      } catch (Exception var2) {
      }
   }

   public static void updateSpies() {
      try {
         for (int a = 0; a < CFG.core.getPlayersSize(); a++) {
            for (int i = CFG.core.getPlayer(a).playerGD.spyInCivID_ExpiresTurnID.size() - 1; i >= 0; i--) {
               if (GameCalendar.TURNID >= CFG.core.getPlayer(a).playerGD.spyInCivID_ExpiresTurnID.get(i)
                  || CFG.core.getCivsAtWar(CFG.core.getPlayer(a).getCivId(), CFG.core.getPlayer(a).playerGD.spyInCivID.get(i))) {
                  CFG.core
                     .getCiv(CFG.core.getPlayer(a).getCivId())
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(new Message_SpyMissionEnd(CFG.core.getPlayer(a).playerGD.spyInCivID.get(i)));
                  CFG.core.getPlayer(a).playerGD.spyInCivID.remove(i);
                  CFG.core.getPlayer(a).playerGD.spyInCivID_ExpiresTurnID.remove(i);
               }
            }
         }
      } catch (Exception var2) {
      }
   }

   public static int sendSpyCost(int byCivID, int toCivID) {
      int costOut = (int)(
         (CFG.core.getCiv(byCivID).incomeTaxation + CFG.core.getCiv(byCivID).incomeProduction) * GameValues.gvRelations.SPY_COST_PLAYER_CIV_INCOME_MODIFIER
            + (CFG.core.getCiv(toCivID).incomeTaxation + CFG.core.getCiv(toCivID).incomeProduction) * GameValues.gvRelations.SPY_COST_TO_CIV_INCOME_MODIFIER
      );
      return Math.max(GameValues.gvRelations.SPY_COST_MIN, costOut);
   }

   public static boolean haveASpy(int civID) {
      try {
         if (civID > 0) {
            for (int i = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).playerGD.spyInCivID.size() - 1; i >= 0; i--) {
               if (civID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).playerGD.spyInCivID.get(i)) {
                  return true;
               }
            }
         }
      } catch (Exception var2) {
      }

      return false;
   }

   public static boolean sendSpy(int byCivID, int toCivID) {
      if (haveASpy(toCivID)) {
         return false;
      }

      CFG.core.getCiv(byCivID).setGold(CFG.core.getCiv(byCivID).getGold() - sendSpyCost(byCivID, toCivID));
      CFG.core.getPlayer(CFG.PLAYER_TURN_ID).playerGD.spyInCivID.add(toCivID);
      CFG.core.getPlayer(CFG.PLAYER_TURN_ID).playerGD.spyInCivID_ExpiresTurnID.add(GameCalendar.TURNID + GameValues.gvRelations.SPY_NUMBER_OF_TURNS);

      for (int i = 0; i < CFG.core.getCiv(toCivID).getNumOfProvs(); i++) {
         CFG.core.getProv(CFG.core.getCiv(toCivID).getProvID(i)).updateDrawArmyInProv();
      }

      return true;
   }

   public static final void updateFriendlyCiv(int nCivA, int nCivB) {
      if (CFG.core.getCivRelationOfCivB(nCivA, nCivB) > GameValues.gvRelations.FRIENDLY_MIN_RELATION) {
         if (CFG.core.getCiv(nCivB).addFriendlyCiv(nCivA)) {
            CFG.core.getCiv(nCivA).removeHatedCiv(nCivB);
         }
      } else if (CFG.core.getCivRelationOfCivB(nCivA, nCivB) < GameValues.gvRelations.HATED_MIN_RELATION && CFG.core.getCiv(nCivA).addHatedCiv(nCivB)) {
         CFG.core.getCiv(nCivB).removeFriendlyCiv(nCivA);
      }

      if (CFG.core.getCivRelationOfCivB(nCivB, nCivA) > GameValues.gvRelations.FRIENDLY_MIN_RELATION) {
         if (CFG.core.getCiv(nCivA).addFriendlyCiv(nCivB)) {
            CFG.core.getCiv(nCivB).removeHatedCiv(nCivA);
         }
      } else if (CFG.core.getCivRelationOfCivB(nCivB, nCivA) < GameValues.gvRelations.HATED_MIN_RELATION && CFG.core.getCiv(nCivB).addHatedCiv(nCivA)) {
         CFG.core.getCiv(nCivA).removeFriendlyCiv(nCivB);
      }
   }

   public static boolean improveRelation(int iCivA, int iCivB) {
      if (CFG.core.getCiv(iCivA).getNumOfProvs() == 0) {
         return false;
      }

      if (CFG.core.getCiv(iCivB).getCivDiploGD().getIsEmbassyClosed(iCivA)) {
         return false;
      }

      if (CFG.core.getCiv(iCivA).getDiploPoints() >= GameValues.gvRelationImprove.COST_OFFER_IMPROVE_RELATIONS_DIPLOMACY_POINTS
         && !CFG.core.getCivsAtWar(iCivA, iCivB)) {
         float out = getImproveRelation(iCivA, iCivB);
         float out2 = getImproveRelation(iCivB, iCivA) * GameValues.gvRelationImprove.IMPROVE_RELATIONS_RECIPROCITY_MODIFIER;
         boolean updateFriendlyRelation = false;
         if (CFG.core.getCivRelationOfCivB(iCivA, iCivB) < GameValues.gvRelations.FRIENDLY_MIN_RELATION) {
            updateFriendlyRelation = true;
         }

         CFG.core.setCivRelationOfCivB(iCivA, iCivB, CFG.core.getCivRelationOfCivB(iCivA, iCivB) + out2);
         CFG.core.setCivRelationOfCivB(iCivB, iCivA, CFG.core.getCivRelationOfCivB(iCivB, iCivA) + out);
         if (updateFriendlyRelation) {
            updateFriendlyCiv(iCivA, iCivB);
         }

         return true;
      } else {
         return false;
      }
   }

   public static void improveRelationAddMessage(int iWithCivID, int byCivID) {
      if (CFG.core.getCiv(iWithCivID).getIsPlayer()) {
         CFG.core.getCiv(iWithCivID).getCivDiploGD().messageBox.addMessage(new Message_Relations_Increase(byCivID));
      }
   }

   public static float getImproveRelation(int iCivA, int iCivB) {
      float out = GameValues.gvRelationImprove.IMPROVE_RELATIONS_BASE + CFG.oR.nextInt(GameValues.gvRelationImprove.IMPROVE_RELATIONS_RANDOM_100) / 100.0F;
      return GameValues.gvRelationImprove.IMPROVE_RELATIONS_MIN_GAIN
         + out
            * (Math.min(CFG.core.getCivRelationOfCivB(iCivB, iCivA) + 100.0F, GameValues.gvRelationImprove.IMPROVE_RELATIONS_RELATION_MAX_EFFECTIVE) / 200.0F)
            * Math.min(
               Math.max(
                  GameValues.gvRelationImprove.IMPROVE_RELATIONS_RANK_SCORE_MIN_RATIO,
                  (float)CFG.core.getCiv(iCivA).getRankScore() / CFG.core.getCiv(iCivB).getRankScore()
               ),
               GameValues.gvRelationImprove.IMPROVE_RELATIONS_RANK_SCORE_MAX_RATIO
            );
   }

   public static boolean decreaseRelation(int iCivA, int iCivB, int nNumOfTurns) {
      return decreaseRelation(iCivA, iCivB, nNumOfTurns, false);
   }

   public static boolean decreaseRelation(int iCivA, int iCivB, int nNumOfTurns, boolean free) {
      if (CFG.core.getCiv(iCivA).getDiploPoints() < GameValues.gvRelationDecrease.COST_OFFER_DECREASE_RELATIONS_DIPLOMACY_POINTS && !free) {
         return false;
      }

      if (!free) {
         CFG.core
            .getCiv(iCivA)
            .setDiploPoints(CFG.core.getCiv(iCivA).getDiploPoints() - GameValues.gvRelationDecrease.COST_OFFER_DECREASE_RELATIONS_DIPLOMACY_POINTS);
      }

      if (CFG.core.getCiv(iCivB).getIsPlayer()) {
         CFG.core.getCiv(iCivB).getCivDiploGD().messageBox.addMessage(new Message_Relations_Insult(iCivA));
      }

      CFG.core.getCiv(iCivA).getCivDiploGD().removeImproveRelations_WithCivID(iCivA, iCivB);
      CFG.core.getCiv(iCivB).getCivDiploGD().removeImproveRelations_WithCivID(iCivB, iCivA);
      CFG.core.getCiv(iCivA).getCivDiploGD().addEmbassyClosed(new Civilization_ClosedEmbassy(iCivB, nNumOfTurns));
      CFG.core.getCiv(iCivB).getCivDiploGD().addEmbassyClosed(new Civilization_ClosedEmbassy(iCivA, nNumOfTurns));
      if (CFG.core.getCiv(iCivA).getIsPlayer()) {
         Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(iCivA), CFG.core.getCapitalOrProvince(iCivB), CFG.COLOR_NEGATIVE_1, CFG.COLOR_NEGATIVE_ACTIVE);
      } else if (CFG.core.getCiv(iCivB).getIsPlayer()) {
         Core.addDiplomacyLines(CFG.core.getCapitalOrProvince(iCivB), CFG.core.getCapitalOrProvince(iCivA), CFG.COLOR_NEGATIVE_1, CFG.COLOR_NEGATIVE_ACTIVE);
      }

      float out = getDecreaseRelation(iCivA, iCivB);
      CFG.core
         .setCivRelationOfCivB(
            iCivA,
            iCivB,
            CFG.core.getCivRelationOfCivB(iCivA, iCivB) > GameValues.gvDiplomacy.RELATION_AT_WAR
                  && CFG.core.getCivRelationOfCivB(iCivA, iCivB) + out <= GameValues.gvDiplomacy.RELATION_AT_WAR
               ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
               : CFG.core.getCivRelationOfCivB(iCivA, iCivB) + out
         );
      CFG.core
         .setCivRelationOfCivB(
            iCivB,
            iCivA,
            CFG.core.getCivRelationOfCivB(iCivB, iCivA) > GameValues.gvDiplomacy.RELATION_AT_WAR
                  && CFG.core.getCivRelationOfCivB(iCivB, iCivA) + out <= GameValues.gvDiplomacy.RELATION_AT_WAR
               ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
               : CFG.core.getCivRelationOfCivB(iCivB, iCivA) + out
         );
      if (GameValues.gvDiplomacy.INSULT_WORLD_REACTIONS) {
         WorldReactions.worldReactions(
            (int)Math.min(GameValues.gvRelationsReactions.INSULT_WORLD_REACTION_MAX, CFG.core.getCivRelationOfCivB(iCivA, iCivB) + 100.0F)
               / GameValues.gvRelationsReactions.INSULT_WORLD_REACTION_RELATION_MODIFIER_DIVISOR,
            iCivA,
            iCivB
         );
      }

      updateFriendlyCiv(iCivA, iCivB);
      return true;
   }

   public static float getDecreaseRelation(int iCivA, int iCivB) {
      float out = -(
         GameValues.gvRelationDecrease.INSULT_DECREASE_RELATIONS
            + CFG.oR.nextInt(GameValues.gvRelationDecrease.INSULT_DECREASE_RELATIONS_RANDOM_VALUE) / 100.0F
      );
      return out * GameValues.gvRelationDecrease.INSULT_DECREASE_RELATIONS_BASE_PENALTY_RATIO
         + out
            * GameValues.gvRelationDecrease.INSULT_DECREASE_RELATIONS_BASED_ON_CURRENT_RELATION_RATIO
            * ((CFG.core.getCivRelationOfCivB(iCivB, iCivA) + 100.0F) / 200.0F);
   }

   public static final void liberateAVassal(int iLord, int iVassal) {
      if (CFG.core.getCiv(iVassal).getPuppetOfCiv() == iLord) {
         CFG.core.getCiv(iVassal).setPuppetOfCivId(iVassal);
         if (CFG.core.getMilitaryAccess(iLord, iVassal) <= 0) {
            CFG.gameAction.accessLost_UpdateArmies(iVassal, iLord);
         }

         if (CFG.core.getMilitaryAccess(iVassal, iLord) <= 0) {
            CFG.gameAction.accessLost_UpdateArmies(iLord, iVassal);
         }

         if (CFG.FOG_OF_WAR > 0) {
            if (CFG.core.getPlayerIDbyCivID(iLord) >= 0) {
               CFG.gameAction.buildFogOfWar(CFG.core.getPlayerIDbyCivID(iLord));
            }

            if (CFG.core.getPlayerIDbyCivID(iVassal) >= 0) {
               CFG.gameAction.buildFogOfWar(CFG.core.getPlayerIDbyCivID(iVassal));
            }
         }

         CFG.historyManager.addHistoryLog(new HistoryLog_IsNotVassal(iLord, iVassal));
         CFG.core.getCiv(iVassal).getCivDiploGD().messageBox.addMessage(new Message_Liberation(iLord));
         if (!CFG.core.getCiv(iLord).getIsPlayer()) {
            CFG.core.getCiv(iLord).addSentMessages(new Civilization_SentMessages(iVassal, MessageType.LIBERATION_OF_VASSAL));
         }
      }
   }

   public static final void declarationOfIndependenceByVassal(int iLord, int iVassal) {
      if (CFG.core.getCivTruce(iLord, iVassal) <= 0) {
         if (CFG.VASSALS_CAN_DECLARE_INDEPENDENCE || CFG.core.getCiv(iVassal).getIsPlayer()) {
            if (CFG.core.getCiv(iVassal).getPuppetOfCiv() == iLord) {
               CFG.core.getCiv(iVassal).setPuppetOfCivId(iVassal);
               CFG.core.getCiv(iVassal).setVassalLibertyDesire(0.0F);
               if (CFG.core.getMilitaryAccess(iLord, iVassal) <= 0) {
                  CFG.gameAction.accessLost_UpdateArmies(iVassal, iLord);
               }

               if (CFG.core.getMilitaryAccess(iVassal, iLord) <= 0) {
                  CFG.gameAction.accessLost_UpdateArmies(iLord, iVassal);
               }

               if (CFG.FOG_OF_WAR > 0) {
                  if (CFG.core.getPlayerIDbyCivID(iLord) >= 0) {
                     CFG.gameAction.buildFogOfWar(CFG.core.getPlayerIDbyCivID(iLord));
                  }

                  if (CFG.core.getPlayerIDbyCivID(iVassal) >= 0) {
                     CFG.gameAction.buildFogOfWar(CFG.core.getPlayerIDbyCivID(iVassal));
                  }
               }

               CFG.historyManager.addHistoryLog(new HistoryLog_IsNotVassal(iLord, iVassal));
               CFG.core.getCiv(iVassal).getCivDiploGD().messageBox.addMessage(new Message_Liberation(iLord));
               CFG.core.getCiv(iLord).getCivDiploGD().messageBox.addMessage(new Message_DeclarationOfIndependence_ByVassal(iVassal));
               if (!CFG.core.getCiv(iLord).getIsPlayer()) {
                  CFG.core.getCiv(iLord).addSentMessages(new Civilization_SentMessages(iVassal, MessageType.LIBERATION_OF_VASSAL));
               }
            }
         }
      }
   }

   public static final void leaveAlliance(int nCivID) {
      if (CFG.core.getCiv(nCivID).getAlliance() > 0 && CFG.core.getCiv(nCivID).getAlliance() < CFG.core.getAlliancesSize()) {
         int allianceID = CFG.core.getCiv(nCivID).getAlliance();
         CFG.core.getAlliance(allianceID).removeCivilization(nCivID);
         CFG.core.getCiv(nCivID).setAlliance(0);
         if (CFG.core.getCiv(nCivID).getIsPlayer()) {
            int tPlayerID = CFG.core.getPlayerIDbyCivID(nCivID);

            for (int i = 0; i < CFG.core.getAlliance(allianceID).getCivilizationsSize(); i++) {
               if (CFG.core.getCiv(CFG.core.getAlliance(allianceID).getCivilization(i)).getIsPlayer()) {
                  int tPlayerID2 = CFG.core.getPlayerIDbyCivID(CFG.core.getAlliance(allianceID).getCivilization(i));
                  if (tPlayerID2 >= 0) {
                     for (int j = 0; j < CFG.core.getCiv(nCivID).getNumOfProvs(); j++) {
                        CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(j)).updateFogOfWar(tPlayerID2);
                     }

                     for (int j = 0; j < CFG.core.getCiv(nCivID).civGD.vassals.size(); j++) {
                        for (int k = 0; k < CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(j).iCivID).getNumOfProvs(); k++) {
                           CFG.core.getProv(CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(j).iCivID).getProvID(j)).updateFogOfWar(tPlayerID2);
                        }
                     }
                  }
               }

               if (tPlayerID >= 0) {
                  for (int j = 0; j < CFG.core.getCiv(CFG.core.getAlliance(allianceID).getCivilization(i)).getNumOfProvs(); j++) {
                     CFG.core.getProv(CFG.core.getCiv(CFG.core.getAlliance(allianceID).getCivilization(i)).getProvID(j)).updateFogOfWar(tPlayerID);
                  }

                  for (int j = 0; j < CFG.core.getCiv(CFG.core.getAlliance(allianceID).getCivilization(i)).civGD.vassals.size(); j++) {
                     for (int k = 0;
                        k < CFG.core.getCiv(CFG.core.getCiv(CFG.core.getAlliance(allianceID).getCivilization(i)).civGD.vassals.get(j).iCivID).getNumOfProvs();
                        k++
                     ) {
                        CFG.core
                           .getProv(
                              CFG.core.getCiv(CFG.core.getCiv(CFG.core.getAlliance(allianceID).getCivilization(i)).civGD.vassals.get(j).iCivID).getProvID(j)
                           )
                           .updateFogOfWar(tPlayerID);
                     }
                  }
               }
            }
         }

         for (int i = 0; i < CFG.core.getAlliance(allianceID).getCivilizationsSize(); i++) {
            int out = -10;
            CFG.core
               .setCivRelationOfCivB(
                  nCivID,
                  CFG.core.getAlliance(allianceID).getCivilization(i),
                  CFG.core.getCivRelationOfCivB(nCivID, CFG.core.getAlliance(allianceID).getCivilization(i)) > GameValues.gvDiplomacy.RELATION_AT_WAR
                        && CFG.core.getCivRelationOfCivB(nCivID, CFG.core.getAlliance(allianceID).getCivilization(i)) + out
                           <= GameValues.gvDiplomacy.RELATION_AT_WAR
                     ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                     : CFG.core.getCivRelationOfCivB(nCivID, CFG.core.getAlliance(allianceID).getCivilization(i)) + out
               );
            CFG.core
               .setCivRelationOfCivB(
                  CFG.core.getAlliance(allianceID).getCivilization(i),
                  nCivID,
                  CFG.core.getCivRelationOfCivB(CFG.core.getAlliance(allianceID).getCivilization(i), nCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                        && CFG.core.getCivRelationOfCivB(CFG.core.getAlliance(allianceID).getCivilization(i), nCivID) + out
                           <= GameValues.gvDiplomacy.RELATION_AT_WAR
                     ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                     : CFG.core.getCivRelationOfCivB(CFG.core.getAlliance(allianceID).getCivilization(i), nCivID) + out
               );
            CFG.core
               .getCiv(CFG.core.getAlliance(allianceID).getCivilization(i))
               .getCivDiploGD()
               .messageBox
               .addMessage(new Message_LeftAlliance(nCivID, allianceID));
         }

         CFG.historyManager.addHistoryLog(new HistoryLog_LeavesAlliance(nCivID, allianceID));
      }
   }

   public static final void kickFromAlliance(int nCivID, int byCivID) {
      if (CFG.core.getCiv(nCivID).getAlliance() > 0
         && CFG.core.getCiv(nCivID).getAlliance() < CFG.core.getAlliancesSize()
         && CFG.core.getCiv(nCivID).getAlliance() == CFG.core.getCiv(byCivID).getAlliance()) {
         int allianceID = CFG.core.getCiv(nCivID).getAlliance();
         CFG.core.getAlliance(allianceID).removeCivilization(nCivID);
         CFG.core.getCiv(nCivID).setAlliance(0);

         for (int i = 0; i < CFG.core.getAlliance(allianceID).getCivilizationsSize(); i++) {
            if (CFG.core.getCiv(CFG.core.getAlliance(allianceID).getCivilization(i)).getIsPlayer()) {
               if (CFG.core.getAlliance(allianceID).getCivilization(i) == nCivID) {
                  int tPlayerID = CFG.core.getPlayerIDbyCivID(nCivID);
                  if (tPlayerID >= 0) {
                     for (int j = 0; j < CFG.core.getCiv(byCivID).getNumOfProvs(); j++) {
                        CFG.core.getProv(CFG.core.getCiv(byCivID).getProvID(j)).updateFogOfWar(tPlayerID);
                     }

                     for (int j = 0; j < CFG.core.getCiv(byCivID).civGD.vassals.size(); j++) {
                        for (int k = 0; k < CFG.core.getCiv(CFG.core.getCiv(byCivID).civGD.vassals.get(j).iCivID).getNumOfProvs(); k++) {
                           CFG.core.getProv(CFG.core.getCiv(CFG.core.getCiv(byCivID).civGD.vassals.get(j).iCivID).getProvID(j)).updateFogOfWar(tPlayerID);
                        }
                     }
                  }
               }

               if (CFG.core.getAlliance(allianceID).getCivilization(i) == nCivID) {
                  int tPlayerID = CFG.core.getPlayerIDbyCivID(nCivID);
                  if (tPlayerID >= 0) {
                     for (int j = 0; j < CFG.core.getCiv(nCivID).getNumOfProvs(); j++) {
                        CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(j)).updateFogOfWar(tPlayerID);
                     }

                     for (int j = 0; j < CFG.core.getCiv(nCivID).civGD.vassals.size(); j++) {
                        for (int k = 0; k < CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(j).iCivID).getNumOfProvs(); k++) {
                           CFG.core.getProv(CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(j).iCivID).getProvID(j)).updateFogOfWar(tPlayerID);
                        }
                     }
                  }
               }
            }
         }

         for (int i = 0; i < CFG.core.getAlliance(allianceID).getCivilizationsSize(); i++) {
            if (CFG.core.getCiv(CFG.core.getAlliance(allianceID).getCivilization(i)).getIsPlayer()) {
               int tPlayerID2 = CFG.core.getPlayerIDbyCivID(CFG.core.getAlliance(allianceID).getCivilization(i));
               if (tPlayerID2 >= 0) {
                  for (int j = 0; j < CFG.core.getCiv(nCivID).getNumOfProvs(); j++) {
                     CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(j)).updateFogOfWar(tPlayerID2);
                  }

                  for (int j = 0; j < CFG.core.getCiv(nCivID).civGD.vassals.size(); j++) {
                     for (int k = 0; k < CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(j).iCivID).getNumOfProvs(); k++) {
                        CFG.core.getProv(CFG.core.getCiv(CFG.core.getCiv(nCivID).civGD.vassals.get(j).iCivID).getProvID(j)).updateFogOfWar(tPlayerID2);
                     }
                  }
               }
            }
         }

         int out = -25;
         CFG.core
            .setCivRelationOfCivB(
               nCivID,
               byCivID,
               CFG.core.getCivRelationOfCivB(nCivID, byCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                     && CFG.core.getCivRelationOfCivB(nCivID, byCivID) + out <= GameValues.gvDiplomacy.RELATION_AT_WAR
                  ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                  : CFG.core.getCivRelationOfCivB(nCivID, byCivID) + out
            );
         CFG.core
            .setCivRelationOfCivB(
               byCivID,
               nCivID,
               CFG.core.getCivRelationOfCivB(byCivID, nCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                     && CFG.core.getCivRelationOfCivB(byCivID, nCivID) + out <= GameValues.gvDiplomacy.RELATION_AT_WAR
                  ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                  : CFG.core.getCivRelationOfCivB(byCivID, nCivID) + out
            );

         for (int i = 0; i < CFG.core.getAlliance(allianceID).getCivilizationsSize(); i++) {
            CFG.core
               .getCiv(CFG.core.getAlliance(allianceID).getCivilization(i))
               .getCivDiploGD()
               .messageBox
               .addMessage(new Message_LeftAlliance(nCivID, allianceID));
         }

         CFG.historyManager.addHistoryLog(new HistoryLog_LeavesAlliance(nCivID, allianceID));
      }
   }

   public static boolean changeGovernmentType(int nCivID, int toGovType) {
      if (CFG.core.getCiv(nCivID).getIdeology() == toGovType) {
         return false;
      }

      if (CFG.core.getCiv(nCivID).getGold() < IdeologiesManager.getChangeGovernmentCost(nCivID)) {
         return false;
      }

      if (CFG.core.getCiv(nCivID).getMovemPoints() < GameValues.gvGovernment.CHANGE_GOV_MOVEMENT_COST) {
         return false;
      }

      CFG.core.getCiv(nCivID).setGold(CFG.core.getCiv(nCivID).getGold() - IdeologiesManager.getChangeGovernmentCost(nCivID));
      CFG.core.getCiv(nCivID).setMovementPoints(CFG.core.getCiv(nCivID).getMovemPoints() - GameValues.gvGovernment.CHANGE_GOV_MOVEMENT_COST);
      CFG.core
         .updateCivilizationIdeology(
            nCivID, CFG.ideologiesMgr.getRealTag(CFG.core.getCiv(nCivID).getCivTag()) + CFG.ideologiesMgr.getIdeologyID(toGovType).getExtraTag()
         );

      for (int i = 0; i < CFG.core.getCiv(nCivID).getCivRegionsSize(); i++) {
         CFG.core.getCiv(nCivID).getCivRegion(i).buildScaleOfText();
      }

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         CFG.core
            .getProv(CFG.core.getCiv(nCivID).getProvID(i))
            .setHappi(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi() - GameValues.gvGovernment.CHANGE_GOV_DECREASE_HAPPINESS / 100.0F);
      }

      return true;
   }

   public static boolean changeReligion(int nCivID, int toReligionID) {
      if (CFG.core.getCiv(nCivID).getReligionID() == toReligionID) {
         return false;
      }

      if (CFG.core.getCiv(nCivID).getGold() < IdeologiesManager.getChangeReligionCost(nCivID)) {
         return false;
      }

      CFG.core.getCiv(nCivID).setGold(CFG.core.getCiv(nCivID).getGold() - IdeologiesManager.getChangeReligionCost(nCivID));
      CFG.core.getCiv(nCivID).setReligionID(toReligionID);

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         CFG.core
            .getProv(CFG.core.getCiv(nCivID).getProvID(i))
            .setHappi(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getHappi() - GameValues.gvGovernment.CHANGE_RELIGION_DECREASE_HAPPINESS / 100.0F);
      }

      return true;
   }

   public static final String getInsult() {
      switch (CFG.oR.nextInt(5)) {
         case 0:
            return CFG.lang.get("WeWillClaimBothYourLivesAndYourFreedom");
         case 1:
            return CFG.lang.get("YourCivilizationWillCrumbleAndWeShallDanceUponTheRuinsOfYourFormerGreatness");
         case 2:
            return CFG.lang.get("WellSnatchAwayYourMightLeavingYourCivilizationInTheShadowsOfItsFormerSelf");
         case 3:
            return CFG.lang.get("PrepareForTheDemiseOfYourSovereigntyForWeWillSeizeIt");
         default:
            return CFG.lang.get("YourStandingWillBeReducedToRuinsAndWeShallRevelInYourDownfall");
      }
   }

   public static final String getInsult(int id) {
      switch (id % 5) {
         case 0:
            return CFG.lang.get("WeWillClaimBothYourLivesAndYourFreedom");
         case 1:
            return CFG.lang.get("YourCivilizationWillCrumbleAndWeShallDanceUponTheRuinsOfYourFormerGreatness");
         case 2:
            return CFG.lang.get("WellSnatchAwayYourMightLeavingYourCivilizationInTheShadowsOfItsFormerSelf");
         case 3:
            return CFG.lang.get("PrepareForTheDemiseOfYourSovereigntyForWeWillSeizeIt");
         default:
            return CFG.lang.get("YourStandingWillBeReducedToRuinsAndWeShallRevelInYourDownfall");
      }
   }

   public static final String getWarMessage() {
      switch (CFG.oR.nextInt(7)) {
         case 0:
            return CFG.lang.get("WitnessTheMightOfMyForcesAsWeDeclareWarUponYouForYourWeaknessCannotWithstandOurStrength");
         case 1:
            return CFG.lang.get("BraceYourselfForIDeclareWarUponYouToAssertMyRightfulAuthorityOverYourTerritories");
         case 2:
            return CFG.lang.get("ThisWarIsTheDestinyYouCannotEscapeAsWeRiseToCrushYourFeebleResistance");
         case 3:
            return CFG.lang.get("YourLandsWillBeReshapedUnderOurBannerAsWarIsDeclaredToSecureOurRightfulDominion");
         case 4:
            return CFG.lang.get("PrepareForTheMarchOfOurArmiesAsWeDeclareWarToAssertOurDominanceOverYourLands");
         case 5:
            return CFG.lang.get("TheDrumsOfWarBeatLoudlyAnnouncingTheBeginningOfYourDemiseUnderOurRule");
         default:
            return CFG.lang.get("TheBannersOfWarUnfurlMarkingTheBeginningOfTheEndForYourInsignificantCivilization");
      }
   }

   public static final String getWarMessage(int id) {
      switch (id % 7) {
         case 0:
            return CFG.lang.get("WitnessTheMightOfMyForcesAsWeDeclareWarUponYouForYourWeaknessCannotWithstandOurStrength");
         case 1:
            return CFG.lang.get("BraceYourselfForIDeclareWarUponYouToAssertMyRightfulAuthorityOverYourTerritories");
         case 2:
            return CFG.lang.get("ThisWarIsTheDestinyYouCannotEscapeAsWeRiseToCrushYourFeebleResistance");
         case 3:
            return CFG.lang.get("YourLandsWillBeReshapedUnderOurBannerAsWarIsDeclaredToSecureOurRightfulDominion");
         case 4:
            return CFG.lang.get("PrepareForTheMarchOfOurArmiesAsWeDeclareWarToAssertOurDominanceOverYourLands");
         case 5:
            return CFG.lang.get("TheDrumsOfWarBeatLoudlyAnnouncingTheBeginningOfYourDemiseUnderOurRule");
         default:
            return CFG.lang.get("TheBannersOfWarUnfurlMarkingTheBeginningOfTheEndForYourInsignificantCivilization");
      }
   }

   public static final String getImproveRelationsMessage() {
      switch (CFG.oR.nextInt(6)) {
         case 0:
            return CFG.lang.get("TogetherWeCanAchieveAStabilityThatNeitherCouldAlone");
         case 1:
            return CFG.lang.get("WeSeekNotDominanceButUnderstandingAndLastingFriendship");
         case 2:
            return CFG.lang.get("LetThisBeTheDawnOfANewEraOfCooperationBetweenUs");
         case 3:
            return CFG.lang.get("OurPeoplesDeservePeaceLetUsGiveItToThemTogether");
         case 4:
            return CFG.lang.get("TheFutureIsBrighterWhenEnemiesBecomeAllies");
         default:
            return CFG.lang.get("LetUsSetAsideOurDifferencesAndBuildANewFutureUnited");
      }
   }

   public static final String getImproveRelationsMessage(int id) {
      switch (id % 6) {
         case 0:
            return CFG.lang.get("TogetherWeCanAchieveAStabilityThatNeitherCouldAlone");
         case 1:
            return CFG.lang.get("WeSeekNotDominanceButUnderstandingAndLastingFriendship");
         case 2:
            return CFG.lang.get("LetThisBeTheDawnOfANewEraOfCooperationBetweenUs");
         case 3:
            return CFG.lang.get("OurPeoplesDeservePeaceLetUsGiveItToThemTogether");
         case 4:
            return CFG.lang.get("TheFutureIsBrighterWhenEnemiesBecomeAllies");
         default:
            return CFG.lang.get("LetUsSetAsideOurDifferencesAndBuildANewFutureUnited");
      }
   }

   public static final String getAllianceMessage() {
      switch (CFG.oR.nextInt(7)) {
         case 0:
            return CFG.lang.get("TogetherWeShallStandStrongerThanEitherCouldAlone");
         case 1:
            return CFG.lang.get("AnAllianceBetweenUsWouldShakeTheWorldAndSecurePeace");
         case 2:
            return CFG.lang.get("YourEnemiesAreOursLetUsFaceThemSideBySide");
         case 3:
            return CFG.lang.get("JoinUsAndLetOurBannersFlyTogetherAcrossTheWorld");
         case 4:
            return CFG.lang.get("LetThisAllianceBeTheFoundationOfANewGoldenAge");
         case 5:
            return CFG.lang.get("AloneWeSurviveTogetherWeThrive");
         default:
            return CFG.lang.get("LetUsSecurePeaceThroughPowerAndAlliance");
      }
   }

   public static final String getAllianceMessage(int id) {
      switch (id % 7) {
         case 0:
            return CFG.lang.get("TogetherWeShallStandStrongerThanEitherCouldAlone");
         case 1:
            return CFG.lang.get("AnAllianceBetweenUsWouldShakeTheWorldAndSecurePeace");
         case 2:
            return CFG.lang.get("YourEnemiesAreOursLetUsFaceThemSideBySide");
         case 3:
            return CFG.lang.get("JoinUsAndLetOurBannersFlyTogetherAcrossTheWorld");
         case 4:
            return CFG.lang.get("LetThisAllianceBeTheFoundationOfANewGoldenAge");
         case 5:
            return CFG.lang.get("AloneWeSurviveTogetherWeThrive");
         default:
            return CFG.lang.get("LetUsSecurePeaceThroughPowerAndAlliance");
      }
   }

   public static final String getUnionMessage() {
      switch (CFG.oR.nextInt(5)) {
         case 0:
            return CFG.lang.get("LetUsUniteAsOnePeopleOneDestinyOneCivilization");
         case 1:
            return CFG.lang.get("OurFuturesAreStrongerTogetherLetUsBecomeOneCivilization");
         case 2:
            return CFG.lang.get("LetUsMergeOurStrengthsOurCulturesOurFatesForever");
         case 3:
            return CFG.lang.get("LetThisBeTheBeginningOfOneGreatAndUndividedEmpire");
         default:
            return CFG.lang.get("OurStrengthsOurValuesOurPeopleShallBeOneFromThisDay");
      }
   }

   public static final String getUnionMessage(int id) {
      switch (id % 5) {
         case 0:
            return CFG.lang.get("LetUsUniteAsOnePeopleOneDestinyOneCivilization");
         case 1:
            return CFG.lang.get("OurFuturesAreStrongerTogetherLetUsBecomeOneCivilization");
         case 2:
            return CFG.lang.get("LetUsMergeOurStrengthsOurCulturesOurFatesForever");
         case 3:
            return CFG.lang.get("LetThisBeTheBeginningOfOneGreatAndUndividedEmpire");
         default:
            return CFG.lang.get("OurStrengthsOurValuesOurPeopleShallBeOneFromThisDay");
      }
   }

   public static String getDefensivePactMessage() {
      switch (CFG.oR.nextInt(5)) {
         case 0:
            return CFG.lang.get("OurEnemiesWillThinkTwiceIfTheyKnowYouDoNotStandAlone");
         case 1:
            return CFG.lang.get("InDangerWeWillNotAbandonYouAndWeAskTheSameInReturn");
         case 2:
            return CFG.lang.get("WhenOneIsAttackedBothWillAnswerThisIsOurOath");
         case 3:
            return CFG.lang.get("TogetherWeCreateABarrierNoEnemyCanBreach");
         default:
            return CFG.lang.get("WeStandReadyToDefendYourBordersAsWeDoOurOwn");
      }
   }

   public static String getDefensivePactMessage(int id) {
      switch (id % 5) {
         case 0:
            return CFG.lang.get("OurEnemiesWillThinkTwiceIfTheyKnowYouDoNotStandAlone");
         case 1:
            return CFG.lang.get("InDangerWeWillNotAbandonYouAndWeAskTheSameInReturn");
         case 2:
            return CFG.lang.get("WhenOneIsAttackedBothWillAnswerThisIsOurOath");
         case 3:
            return CFG.lang.get("TogetherWeCreateABarrierNoEnemyCanBreach");
         default:
            return CFG.lang.get("WeStandReadyToDefendYourBordersAsWeDoOurOwn");
      }
   }

   public static String getNonAggressionPactMessage() {
      switch (CFG.oR.nextInt(6)) {
         case 0:
            return CFG.lang.get("WeSwearToRespectYourBordersAndExpectTheSameInReturn");
         case 1:
            return CFG.lang.get("LetUsAvoidTheFiresOfWarAndKeepPeaceBetweenUs");
         case 2:
            return CFG.lang.get("WeOfferYouThePromiseOfNonAggressionForMutualBenefit");
         case 3:
            return CFG.lang.get("MayOurCivilizationsCoexistWithoutTheShadowOfWar");
         case 4:
            return CFG.lang.get("LetThisPactMarkTheEndOfHostilityBetweenUs");
         default:
            return CFG.lang.get("LetUsPutAsideOurDifferencesAndAvoidNeedlessWar");
      }
   }

   public static final String getNonAggressionPactMessage(int id) {
      switch (id % 6) {
         case 0:
            return CFG.lang.get("WeSwearToRespectYourBordersAndExpectTheSameInReturn");
         case 1:
            return CFG.lang.get("LetUsAvoidTheFiresOfWarAndKeepPeaceBetweenUs");
         case 2:
            return CFG.lang.get("WeOfferYouThePromiseOfNonAggressionForMutualBenefit");
         case 3:
            return CFG.lang.get("MayOurCivilizationsCoexistWithoutTheShadowOfWar");
         case 4:
            return CFG.lang.get("LetThisPactMarkTheEndOfHostilityBetweenUs");
         default:
            return CFG.lang.get("LetUsPutAsideOurDifferencesAndAvoidNeedlessWar");
      }
   }

   public static float getSanctionsImpact(int byCivID, int onCivID) {
      float landProvinces = CFG.core.countLandProvinces_NotWasteland();
      return Math.min(
            GameValues.gvSanctions.MAX_IMPACT_PER_CIV,
            CFG.core.getCiv(byCivID).getNumOfProvs() / landProvinces
               + (
                     GameValues.gvSanctions.IMPACT_BY_DISTANCE
                        + (CFG.core.getCiv(byCivID).civNeighbors.isNeighbor(onCivID) ? GameValues.gvSanctions.IMPACT_EXTRA_IF_NEIGHBORS : 0.0F)
                  )
                  * Math.max(
                     GameValues.gvSanctions.IMPACT_BY_DISTANCE_PROVINCES_DIFF_MIN_MODIFIER,
                     (float)CFG.core.getCiv(byCivID).getNumOfProvs() / (CFG.core.getCiv(byCivID).getNumOfProvs() + CFG.core.getCiv(onCivID).getNumOfProvs())
                  )
                  * (1.0F - Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(byCivID).getCapitalProvID(), CFG.core.getCiv(onCivID).getCapitalProvID()))
         )
         * (
            CFG.core.getCiv(onCivID).getNumOfProvs() > CFG.core.getCiv(byCivID).getNumOfProvs()
               ? Math.max(
                  GameValues.gvSanctions.IMPACT_MODIFIER_MIN_LARGER_CIV,
                  (float)CFG.core.getCiv(byCivID).getNumOfProvs() / CFG.core.getCiv(onCivID).getNumOfProvs()
               )
               : 1.0F
         );
   }

   public static boolean imposeSanctions(int byCivID, int onCivID, int turns) {
      return imposeSanctions(byCivID, onCivID, turns, false);
   }

   public static boolean imposeSanctions(int byCivID, int onCivID, int turns, boolean free) {
      if (!free && CFG.core.getCiv(byCivID).getDiploPoints() < GameValues.gvSanctions.COST_SANCTIONS_DIPLOMACY_POINTS) {
         return false;
      }

      if (!CFG.core.getCiv(byCivID).areSanctionsAdded(byCivID, onCivID) && !CFG.core.getCiv(onCivID).areSanctionsAdded(onCivID, byCivID)) {
         if (!free) {
            CFG.core.getCiv(byCivID).setDiploPoints(CFG.core.getCiv(byCivID).getDiploPoints() - GameValues.gvSanctions.COST_SANCTIONS_DIPLOMACY_POINTS);
         }

         CFG.core
            .getCiv(onCivID)
            .addNewSanctions(
               new Civilization_Sanctions(
                  byCivID, onCivID, getSanctionsImpact(byCivID, onCivID), Math.max(GameValues.gvSanctions.SANCTIONS_MIN_TURNS, GameCalendar.TURNID + turns)
               )
            );
         CFG.core
            .getCiv(byCivID)
            .addNewSanctions(
               new Civilization_Sanctions(
                  onCivID, byCivID, getSanctionsImpact(onCivID, byCivID), Math.max(GameValues.gvSanctions.SANCTIONS_MIN_TURNS, GameCalendar.TURNID + turns)
               )
            );
         if (CFG.core.getCiv(onCivID).getIsPlayer()) {
            CFG.core.getCiv(onCivID).getCivDiploGD().messageBox.addMessage(new Message_Sanctioned(byCivID));
         }

         return true;
      } else {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() == byCivID || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() == onCivID) {
            CFG.toastM.addM(CFG.lang.get("SanctionsBox1"), CFG.COLOR_NEGATIVE_1);
         }

         return false;
      }
   }
}
