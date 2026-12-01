package age.of.civilizations2.jakowski.lukasz.Game;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilization;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.Province;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Distance;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_HighInflation;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.codedisaster.steamworks.SteamID;
import com.codedisaster.steamworks.SteamFriends.FriendFlags;
import com.codedisaster.steamworks.SteamFriends.OverlayDialog;
import com.codedisaster.steamworks.SteamFriends.OverlayToUserDialog;
import com.codedisaster.steamworks.SteamFriends.OverlayToWebPageMode;

public class GameUpdate {
   public static final float TAXES_INFLUENCE_POP = 0.3F;
   public int inflationMaxIncomeAllCivs = 100;
   public static float LEAGUE_BUDGET = 1.0F;

   public final float getHappinessChange_ByTaxation(int nCivID) {
      return GameValues.gvTaxation.HAPPINESS_CHANGE_BASE
         + (
               (
                        CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                           + CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                              * CFG.core.getCiv(nCivID).getTechLevel()
                              / 21.73F
                     )
                     * 100.0F
                  - CFG.core.getCiv(nCivID).getTaxationLvl() * 100.0F
            )
            * GameValues.gvTaxation.HAPPINESS_CHANGE_MODIFIER;
   }

   public final float getHappinessChange_ByTaxation_Occupied(int nCivID) {
      return GameValues.gvTaxation.HAPPINESS_CHANGE_BASE_OCCUPIED
         + (
               (
                        CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                           + CFG.ideologiesMgr.getAcceptableTaxation(CFG.core.getCiv(nCivID).getIdeology(), nCivID)
                              * CFG.core.getCiv(nCivID).getTechLevel()
                              / 21.73F
                     )
                     * 100.0F
                  - CFG.core.getCiv(nCivID).getTaxationLvl() * 100.0F
            )
            * GameValues.gvTaxation.HAPPINESS_CHANGE_MODIFIER;
   }

   public final float getIncome_DebuffWarReparations(int nCivID) {
      float tempTotal = 0.0F;

      for (int i = CFG.core.getCiv(nCivID).getWarReparationsPaysSize() - 1; i >= 0; i--) {
         tempTotal -= this.getWarReparations_Money(nCivID);
      }

      return tempTotal;
   }

   public final float getIncome_BuffWarReparations(int nCivID) {
      float tempTotal = 0.0F;

      for (int i = CFG.core.getCiv(nCivID).getWarReparationsGetsSize() - 1; i >= 0; i--) {
         tempTotal += this.getWarReparations_Money(CFG.core.getCiv(nCivID).getWarReparationsGets(i).iFromCivID);
      }

      return tempTotal;
   }

   public final float getWarReparations_Money(int nCivID) {
      return CFG.core.getCiv(nCivID).incomeTaxation * GameValues.gvPeaceTreaty.PERCENTAGE_OF_INCOME_FOR_WAR_REPARATIONS;
   }

   public final float getMilitaryUpkeep_Total(int nCivID) {
      float tempTotal = 0.0F;

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         tempTotal += this.getMilitaryUpkeepP(CFG.core.getCiv(nCivID).getProvID(i), nCivID);
      }

      for (int i = 0; i < CFG.core.getCiv(nCivID).getArmyInAnotherProvinceSize(); i++) {
         tempTotal += this.getMilitaryUpkeepP(CFG.core.getCiv(nCivID).getArmyInAnotherProviP(i), nCivID);
      }

      for (int i = 0; i < CFG.core.getCiv(nCivID).moveUnitsSize(); i++) {
         tempTotal += this.getMilitaryUpkeepP(
            CFG.core.getCiv(nCivID).getMoveUnits(i).getFromProviID(), CFG.core.getCiv(nCivID).getMoveUnits(i).getNumberOfUnits(), nCivID
         );
      }

      for (int i = 0; i < CFG.core.getCiv(nCivID).getMoveUnitsPlunderSize(); i++) {
         tempTotal += this.getMilitaryUpkeepP(
            CFG.core.getCiv(nCivID).getMoveUnitsPlunder(i).getFromProvinceID(), CFG.core.getCiv(nCivID).getMoveUnitsPlunder(i).getNumOfUnits(), nCivID
         );
      }

      return (int)Math.ceil(tempTotal);
   }

   public final float getMilitaryUpkeep_WithAllRecruitmentsInProcess(int nProvinceID, int nArmy, int nCivID) {
      int out = 0;
      Civilization civ = CFG.core.getCiv(nCivID);

      for (int i = 0; i < civ.getRecruitArmySize(); i++) {
         if (civ.getRecruitArmy(i).getProvinceID() != nProvinceID) {
            out = (int)(out + this.getMilitaryUpkeepP(civ.getRecruitArmy(i).getProvinceID(), civ.getRecruitArmy(i).getArmy(), nCivID));
         }
      }

      return out + this.getMilitaryUpkeepP(nProvinceID, nArmy, nCivID);
   }

   public final float getMilitaryUpkeep_WithAllRecruitmentsInProcess_Disband(int nProvinceID, int nArmy, int nCivID) {
      int out = 0;
      Civilization civ = CFG.core.getCiv(nCivID);

      for (int i = 0; i < civ.getRecruitArmySize(); i++) {
         if (civ.getRecruitArmy(i).getProvinceID() != nProvinceID) {
            out = (int)(out + this.getMilitaryUpkeepP(civ.getRecruitArmy(i).getProvinceID(), civ.getRecruitArmy(i).getArmy(), nCivID));
         }
      }

      return out - this.getMilitaryUpkeepP(nProvinceID, nArmy, nCivID);
   }

   public final float getMilitaryUpkeepP(int nProvinceID, int nArmy, int nCivID) {
      Province province = CFG.core.getProv(nProvinceID);
      Civilization civ = CFG.core.getCiv(nCivID);
      return (float)Math.pow(
            nArmy * CFG.gameAges.getAge_MilitaryUpkeep(GameCalendar.CURRENT_AGEID),
            GameValues.gvMilitary.UPKEEP_MIN
               + GameValues.gvMilitary.UPKEEP_DEVELOPMENT * province.getDeveLvl()
               + GameValues.gvMilitary.UPKEEP_TECHNOLOGY_LEVEL * civ.getTechLevel()
         )
         * (1.0F + CFG.terrainTypesManager.getMilitaryUpkeep(province.getTerrainTypeID()))
         * CFG.ideologiesMgr.getMilitaryUpkeep(civ.getIdeology(), nCivID)
         * CFG.gameAges.getAge_TreasuryModifier_MilitaryUpkeep(GameCalendar.CURRENT_AGEID)
         * (
            1.0F
               + (float)civ.getNumOfProvs() / CFG.core.getProvinSize() * GameValues.gvMilitary.UPKEEP_CIV_PROVINCES_SHARE_PERC_OF_ALL
               + civ.getWarWeariness()
               + civ.getModifier_MilitaryUpkeep()
               - BuildingsManager.getSupply_Bonus(province.getLvlOfSupply())
         )
         * (1.0F + Math.min(GameCalendar.TURNID * GameValues.gvMilitary.ARMY_UPKEEP_TIME_GROWTH_PER_TURN, GameValues.gvMilitary.ARMY_UPKEEP_TIME_MAX_MODIFIER))
         * GameCalendar.GAME_SPEED
         * (1.0F - this.getMilitaryUpkeepDefensivePosition(nProvinceID));
   }

   public final float getMilitaryUpkeep_WithoutDefensivePosition(int nProvinceID, int nArmy, int nCivID) {
      Province province = CFG.core.getProv(nProvinceID);
      Civilization civ = CFG.core.getCiv(nCivID);
      return (float)Math.pow(
            nArmy * CFG.gameAges.getAge_MilitaryUpkeep(GameCalendar.CURRENT_AGEID),
            GameValues.gvMilitary.UPKEEP_MIN
               + GameValues.gvMilitary.UPKEEP_DEVELOPMENT * province.getDeveLvl()
               + GameValues.gvMilitary.UPKEEP_TECHNOLOGY_LEVEL * civ.getTechLevel()
         )
         * (1.0F + CFG.terrainTypesManager.getMilitaryUpkeep(province.getTerrainTypeID()))
         * CFG.ideologiesMgr.getMilitaryUpkeep(civ.getIdeology(), nCivID)
         * CFG.gameAges.getAge_TreasuryModifier_MilitaryUpkeep(GameCalendar.CURRENT_AGEID)
         * (
            1.0F
               + (float)civ.getNumOfProvs() / CFG.core.getProvinSize() * GameValues.gvMilitary.UPKEEP_CIV_PROVINCES_SHARE_PERC_OF_ALL
               + civ.getWarWeariness()
               + civ.getModifier_MilitaryUpkeep()
               - BuildingsManager.getSupply_Bonus(province.getLvlOfSupply())
         )
         * (1.0F + Math.min(GameCalendar.TURNID * GameValues.gvMilitary.ARMY_UPKEEP_TIME_GROWTH_PER_TURN, GameValues.gvMilitary.ARMY_UPKEEP_TIME_MAX_MODIFIER))
         * GameCalendar.GAME_SPEED;
   }

   public final float getMilitaryUpkeepDefensivePosition(int nProvinceID) {
      return GameValues.gvDefensivePosition.DEFENSIVE_POSITION_MILITARY_UPKEEP_PER_TUR * CFG.core.getProv(nProvinceID).getDefensivePosition();
   }

   public final float getProvIncomeAndExpenses_Total(int nProvinceID) {
      return this.getProvIncomeTaxation(nProvinceID)
         + this.getProvIncomeProduction(nProvinceID)
         - (
            CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getCapitalProvID() >= 0
               ? this.getProvinceAdministrationCost(nProvinceID, CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getCapitalProvID())
               : 0.0F
         );
   }

   public final float getProvIncomeTaxation(int nProvinceID) {
      return this.getProvIncomeTaxation(
         nProvinceID, CFG.core.getProv(nProvinceID).getCivId(), this.taxIncome_Modifier(CFG.core.getProv(nProvinceID).getCivId())
      );
   }

   public final float getProvIncomeTaxation(int nProvinceID, int nCivID, float incomeModifier) {
      return CFG.core.getProv(nProvinceID).isOccupied()
         ? this.getProvinceAdministrationCost(nProvinceID, CFG.gameUpdate.getAdministration_Capital(nCivID))
         : (CFG.core.getProv(nProvinceID).provGD.wonderBuilt ? GameValues.gvWonder.INCOME_TAXATION : 0.0F)
            + (float)(
                  Math.pow(
                        this.getProvince_EmploymentPopulation(nProvinceID)
                           * (
                              CFG.gameAges.getAge_IncomeTaxationBase(GameCalendar.CURRENT_AGEID)
                                 + CFG.gameAges.getAge_IncomeTaxation_PerTechnology(GameCalendar.CURRENT_AGEID)
                                    * CFG.core.getCiv(nCivID).getTechLevel()
                                    * GameValues.gvIncomeTaxation.TECHNOLOGY_LEVEL_TAX_INCOME_MULTIPLIER
                           ),
                        GameValues.gvIncomeTaxation.EMPLOYED_POPULATION_TAX_EXPONENT
                     )
                     + Math.pow(
                        this.getProvUnemploymentPopulation(nProvinceID)
                           * (
                              CFG.gameAges.getAge_IncomeTaxationBase(GameCalendar.CURRENT_AGEID)
                                 + CFG.gameAges.getAge_IncomeTaxation_PerTechnology(GameCalendar.CURRENT_AGEID)
                                    * CFG.core.getCiv(nCivID).getTechLevel()
                                    * GameValues.gvIncomeTaxation.TECHNOLOGY_LEVEL_TAX_INCOME_MULTIPLIER
                           ),
                        GameValues.gvIncomeTaxation.UNEMPLOYED_TAX_EXPONENT
                     )
               )
               * CFG.gameAges.getAge_TreasuryModifier(GameCalendar.CURRENT_AGEID)
               * (
                  GameValues.gvIncomeTaxation.PROV_STABILITY_TAX_BASE
                     + GameValues.gvIncomeTaxation.PROV_STABILITY_TAX_MODIFIER * CFG.core.getProv(nProvinceID).getProviStability()
               )
               * (
                  CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(nCivID).getIdeology()).INCOME_TAXATION
                     + BuildingsManager.getMarket_IncomeTaxation(CFG.core.getProv(nProvinceID).getLvlOfMarket())
                     + CFG.core.getCiv(nCivID).getModifier_IncomeTaxation()
                     + (CFG.core.getProv(nProvinceID).isCapital() ? GameValues.gvIncomeTaxation.CAPITAL_TAX_BONUS_MODIFIER : 0.0F)
                     + GameValues.gvIncomeTaxation.PROV_HAPPINESS_TAX_BASE_PENALTY
                     + GameValues.gvIncomeTaxation.PROV_HAPPINESS_TAX_MODIFIER_PER_HAPPINESS * CFG.core.getProv(nProvinceID).getHappi()
               )
               * (0.7F + 0.3F * CFG.core.getCiv(nCivID).getTaxationLvl())
               * incomeModifier
               * (1.0F - CFG.core.getCiv(nCivID).sanctionsImpact)
               * GameCalendar.GAME_SPEED;
   }

   public final int getProvince_EmploymentPopulation(int nProvinceID) {
      return (int)Math.min(
         CFG.core.getProv(nProvinceID).getPop().getPops(),
         CFG.core.getProv(nProvinceID).getEco()
            * (
               GameValues.gvIncome.EMPLOYMENT_PER_ECONOMY_POPULATION_TAXATION
                  + GameValues.gvIncome.EMPLOYMENT_DEV_MODIFIER * CFG.core.getProv(nProvinceID).getDeveLvl()
                  + GameValues.gvIncome.EMPLOYMENT_TECH_MODIFIER * CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getTechLevel()
            )
      );
   }

   public final int getMilitarySpending(int nCivID, int iBudget) {
      return Math.max(0, (int)(this.getMilitaryUpkeep_Total(nCivID) / iBudget * 100.0F));
   }

   public final float getMilitarySpending2(int nCivID, int iBudget) {
      return Math.max(0.0F, this.getMilitaryUpkeep_Total(nCivID) / iBudget * 100.0F);
   }

   public final float getIncome(int nCivID) {
      float tempTotal = 0.0F;
      tempTotal += CFG.core.getCiv(nCivID).incomeTaxation;
      tempTotal += CFG.core.getCiv(nCivID).incomeProduction;
      tempTotal += this.getIncome_FromVassalsOfCiv(nCivID);
      tempTotal += this.getIncome_Debuff_IsVassal(nCivID);
      tempTotal += this.getIncome_BuffWarReparations(nCivID);
      tempTotal += this.getIncome_DebuffWarReparations(nCivID);
      return (int)tempTotal;
   }

   public final float getIncome_TaxesLevel(int nCivID) {
      return this.getIncome_TaxesLevel_Taxation(nCivID) + this.getIncome_TaxesLevel_Production(nCivID);
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   public final float getIncome_TaxesLevel_Taxation(int nCivID) {
      float tempTotal = 0.0F;

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         tempTotal += this.getProvIncomeTaxation(CFG.core.getCiv(nCivID).getProvID(i));
      }

      return tempTotal;
   }

   public final float getIncome_TaxesLevel_Production(int nCivID) {
      float tempTotal = 0.0F;

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         tempTotal += this.getProvIncomeProduction(CFG.core.getCiv(nCivID).getProvID(i));
      }

      return tempTotal;
   }

   public final float getIncomeVassals(int nForCivID, int nIsVassal) {
      return CFG.core.getCiv(nIsVassal).getPuppetOfCiv() == nForCivID ? this.getVassalizationMoney(nIsVassal) : 0.0F;
   }

   public final float getVassalizationMoney(int nVassalID) {
      return CFG.core.getCiv(nVassalID).incomeTaxation * (CFG.core.getCiv(CFG.core.getCiv(nVassalID).getPuppetOfCiv()).getVassal_Tribute(nVassalID) / 100.0F);
   }

   public final float getInvestments_Total(int nCivID, int iBudget) {
      return this.getResearchSpending(nCivID, iBudget) + this.getInvestmentsSpending(nCivID, iBudget);
   }

   public String getFriendName(SteamID steamIDFriend) {
      return sUM.uSF.getFriendPersonaName(steamIDFriend);
   }

   public void openFriendsOverlay(OverlayDialog dialog) {
      sUM.uSF.activateGameOverlay(dialog);
   }

   public void openCommunity(OverlayDialog dialog) {
      sUM.uSF.activateGameOverlay(dialog);
   }

   public final float getInvestmentsSpending(int nCivID, int iBudget) {
      return iBudget * CFG.core.getCiv(nCivID).getSpendingInvestmentsB();
   }

   public final void updateSpendingOfCivID(int nCivID, int iBudget) {
      Civilization civ = CFG.core.getCiv(nCivID);
      if (!CFG.SANDBOX_MODE || CFG.PXSX || !civ.getIsPlayer()) {
         if (!CFG.SANDBOX_MODE_AI || civ.getIsPlayer()) {
            if (civ.getCapitalProvID() >= 0 && civ.getNumOfProvs() > 0) {
               if (civ.getGold() < GameValues.gvTechnology.MIN_MONEY_REQUIRED_TO_ENABLE_RESEARCH) {
                  civ.setSpendingResearchB(0.0F);
               }

               if (iBudget <= 0) {
                  civ.setSpendingGoodsB(0.0F);
                  civ.setSpendingResearchB(0.0F);
                  civ.setSpendingInvestmentsB(0.0F);
               }

               int tempMilitary = this.getMilitarySpending(nCivID, iBudget);
               if (tempMilitary + (int)(civ.getSpendingGoodsB() * 100.0F) > GameValues.gvAiBudget.BUDGET_MAX) {
                  civ.setSpendingGoodsB((GameValues.gvAiBudget.BUDGET_MAX - tempMilitary) / 100.0F);
               }

               tempMilitary += (int)(civ.getSpendingGoodsB() * 100.0F);
               if (tempMilitary + (int)(civ.getSpendingResearchB() * 100.0F) + (int)(civ.getSpendingInvestmentsB() * 100.0F) > GameValues.gvAiBudget.BUDGET_MAX
                  )
                {
                  if (tempMilitary > GameValues.gvAiBudget.BUDGET_MAX) {
                     civ.setSpendingResearchB(0.0F);
                     civ.setSpendingInvestmentsB(0.0F);
                     return;
                  }

                  int overBudget = (int)(civ.getSpendingResearchB() * 100.0F)
                     + (int)(civ.getSpendingInvestmentsB() * 100.0F)
                     + tempMilitary
                     - GameValues.gvAiBudget.BUDGET_MAX;
                  int tempBef = (int)(civ.getSpendingResearchB() * 100.0F);
                  civ.setSpendingResearchB(civ.getSpendingResearchB() - overBudget / 2.0F / 100.0F);
                  overBudget -= (int)(tempBef - civ.getSpendingResearchB() * 100.0F);
                  if (overBudget < civ.getSpendingInvestmentsB() * 100.0F) {
                     civ.setSpendingInvestmentsB(civ.getSpendingInvestmentsB() - overBudget / 100.0F);
                  } else {
                     overBudget -= (int)(civ.getSpendingInvestmentsB() * 100.0F);
                     civ.setSpendingInvestmentsB(0.0F);
                     civ.setSpendingResearchB(civ.getSpendingResearchB() - overBudget / 100.0F);
                  }
               }
            }
         }
      }
   }

   public final float getMilitaryUpkeepP(int nProvinceID, int nCivID) {
      return this.getMilitaryUpkeepP(nProvinceID, CFG.core.getProv(nProvinceID).getArmyCivID1(nCivID), nCivID);
   }

   public final float getMilitaryUpkeep_PlusMoveUnits(int nProvinceID, int nCivID) {
      return this.getMilitaryUpkeepP(
         nProvinceID, CFG.core.getProv(nProvinceID).getArmyCivID1(nCivID) + CFG.core.getCiv(nCivID).getMoveUnits_NumFromProvince(nProvinceID), nCivID
      );
   }

   public final int getAdministration_Capital(int nCivID) {
      Civilization civ = CFG.core.getCiv(nCivID);
      return civ.getCapitalProvID() < 0 ? (civ.getNumOfProvs() > 0 ? civ.getProvID(0) : 0) : civ.getCapitalProvID();
   }

   public float taxIncome_Modifier(int nCivID) {
      if (CFG.core.getCiv(nCivID).getIsPlayer()) {
         switch (CFG.DIFFICULTY) {
            case 0:
               return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_PLAYER_BEGINNER;
            case 1:
               return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_PLAYER_NORMAL;
            case 2:
               return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_PLAYER_HARD;
            case 3:
               return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_PLAYER_EXTREME;
            case 4:
               return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_PLAYER_LEGENDARY;
         }
      }

      switch (CFG.DIFFICULTY) {
         case 0:
            return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_NON_PLAYER_BEGINNER;
         case 1:
            return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_NON_PLAYER_NORMAL;
         case 2:
            return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_NON_PLAYER_HARD;
         case 3:
            return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_NON_PLAYER_EXTREME;
         case 4:
            return GameValues.gvDifficulty.TAX_INCOME_MODIFIER_NON_PLAYER_LEGENDARY;
         default:
            return 1.0F;
      }
   }

   public final float getIncome_Debuff_IsVassal(int nCivID) {
      return CFG.core.getCiv(nCivID).getPuppetOfCiv() != nCivID ? -this.getIncomeVassals(CFG.core.getCiv(nCivID).getPuppetOfCiv(), nCivID) : 0.0F;
   }

   public final int getProvUnemploymentPopulation(int nProvinceID) {
      return Math.max(CFG.core.getProv(nProvinceID).getPop().getPops() - this.getProvince_EmploymentPopulation(nProvinceID), 0);
   }

   public final int getEmploymentPopulation(int nCivID) {
      int out = 0;

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         out += this.getProvince_EmploymentPopulation(CFG.core.getCiv(nCivID).getProvID(i));
      }

      return out;
   }

   public final float getProvIncomeProduction(int nProvinceID, int nCivID, float incomeModifer) {
      Civilization civ = CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId());
      Province province = CFG.core.getProv(nProvinceID);
      return province.isOccupied()
         ? (int)Math.min(
               province.getPop().getPops()
                  * (
                     GameValues.gvIncome.EMPLOYMENT_PER_ECONOMY_INCOME_PRODUCTION
                        + GameValues.gvIncomeProduction.DEVELOPMENT_EMPLOYMENT_BONUS_PER_DEV * province.getDeveLvl()
                        + GameValues.gvIncomeProduction.TECH_EMPLOYMENT_BONUS_PER_TECH_LEVEL * civ.getTechLevel()
                  ),
               province.getEco()
            )
            * (
               CFG.gameAges.getAge_IncomeProductionBase(GameCalendar.CURRENT_AGEID)
                  + CFG.gameAges.getAge_IncomeProduction_PerDev(GameCalendar.CURRENT_AGEID) * province.getDeveLvl()
            )
            * (
               GameValues.gvIncomeProduction.BASE_PRODUCTION_EFFICIENCY
                  + GameValues.gvIncomeProduction.PRODUCTION_EFFICIENCY_PER_TECH_LVL * civ.getTechLevel()
                  + GameValues.gvIncomeProduction.PRODUCTION_EFFICIENCY_PER_DEVELOPMENT * province.getDeveLvl()
            )
            * (GameValues.gvIncomeProduction.PROV_STABILITY_BASE + GameValues.gvIncomeProduction.PROV_STABILITY_MODIFIER * province.getProviStability())
            * CFG.gameAges.getAge_TreasuryModifier_Production(GameCalendar.CURRENT_AGEID)
            * (
               CFG.ideologiesMgr.getIncomeProduction(civ.getIdeology(), nCivID)
                  + BuildingsManager.getPort_IncomeProduction(province.getLvlOfPort())
                  + civ.getModifier_IncomeProduction()
                  + (province.isCapital() ? GameValues.gvIncomeProduction.CAPITAL_PRODUCTION_BONUS_MODIFIER : 0.0F)
                  + BuildingsManager.getWorkshop_IncomeProduction(province.getLvlOfWorkshop())
            )
            * (
               1.0F
                  - GameValues.gvIncomeProduction.TAXATION_LEVEL_INFLUENCE_PRODUCTION
                  + GameValues.gvIncomeProduction.TAXATION_LEVEL_INFLUENCE_PRODUCTION * CFG.core.getCiv(nCivID).getTaxationLvl()
            )
            * incomeModifer
            * GameCalendar.GAME_SPEED
            * GameValues.gvIncomeProduction.OCCUPIED_PROVINCE_INCOME_PRODUCTION_MODIFIER
         : (int)Math.min(
               province.getPop().getPops()
                  * (
                     GameValues.gvIncome.EMPLOYMENT_PER_ECONOMY_INCOME_PRODUCTION
                        + GameValues.gvIncomeProduction.DEVELOPMENT_EMPLOYMENT_BONUS_PER_DEV * province.getDeveLvl()
                        + GameValues.gvIncomeProduction.TECH_EMPLOYMENT_BONUS_PER_TECH_LEVEL * civ.getTechLevel()
                  ),
               province.getEco()
            )
            * (
               CFG.gameAges.getAge_IncomeProductionBase(GameCalendar.CURRENT_AGEID)
                  + CFG.gameAges.getAge_IncomeProduction_PerDev(GameCalendar.CURRENT_AGEID) * province.getDeveLvl()
            )
            * (
               GameValues.gvIncomeProduction.BASE_PRODUCTION_EFFICIENCY
                  + GameValues.gvIncomeProduction.PRODUCTION_EFFICIENCY_PER_TECH_LVL * civ.getTechLevel()
                  + GameValues.gvIncomeProduction.PRODUCTION_EFFICIENCY_PER_DEVELOPMENT * province.getDeveLvl()
            )
            * (GameValues.gvIncomeProduction.PROV_STABILITY_BASE + GameValues.gvIncomeProduction.PROV_STABILITY_MODIFIER * province.getProviStability())
            * CFG.gameAges.getAge_TreasuryModifier_Production(GameCalendar.CURRENT_AGEID)
            * (
               CFG.ideologiesMgr.getIncomeProduction(civ.getIdeology(), nCivID)
                  + BuildingsManager.getPort_IncomeProduction(province.getLvlOfPort())
                  + civ.getModifier_IncomeProduction()
                  + (province.isCapital() ? GameValues.gvIncomeProduction.CAPITAL_PRODUCTION_BONUS_MODIFIER : 0.0F)
                  + BuildingsManager.getWorkshop_IncomeProduction(province.getLvlOfWorkshop())
            )
            * (
               1.0F
                  - GameValues.gvIncomeProduction.TAXATION_LEVEL_INFLUENCE_PRODUCTION
                  + GameValues.gvIncomeProduction.TAXATION_LEVEL_INFLUENCE_PRODUCTION * CFG.core.getCiv(nCivID).getTaxationLvl()
            )
            * incomeModifer
            * GameCalendar.GAME_SPEED;
   }

   public float getMaxProvEconomy(int nProvinceID) {
      Civilization civ = CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId());
      Province province = CFG.core.getProv(nProvinceID);
      return province.getPop().getPops()
         * (
            GameValues.gvIncome.EMPLOYMENT_PER_ECONOMY_INCOME_PRODUCTION
               + GameValues.gvIncomeProduction.DEVELOPMENT_EMPLOYMENT_BONUS_PER_DEV * province.getDeveLvl()
               + GameValues.gvIncomeProduction.TECH_EMPLOYMENT_BONUS_PER_TECH_LEVEL * civ.getTechLevel()
         );
   }

   public final float getExpenses(int nCivID) {
      float tempTotal = 0.0F;
      tempTotal += CFG.core.getCiv(nCivID).administrationCosts;
      tempTotal += this.getMilitaryUpkeep_Total(nCivID);
      tempTotal += this.getInvestments_Total(nCivID, CFG.core.getCiv(nCivID).iBudget);
      tempTotal += this.getGoodsSpending(nCivID, CFG.core.getCiv(nCivID).iBudget);
      tempTotal += this.getInflationInterestCost(nCivID);
      tempTotal += this.getInflation(nCivID);
      tempTotal += CFG.core.getCiv(nCivID).getLoans_GoldTotalPerTurn();
      tempTotal += CFG.core.getCiv(nCivID).getLoansFromCiv_GoldTotalPerTurn();
      return (int)Math.ceil(tempTotal);
   }

   public final float getIncome_FromVassalsOfCiv(int nCivID) {
      float tempTotal = 0.0F;

      for (int i = CFG.core.getCiv(nCivID).civGD.vassals.size() - 1; i >= 0; i--) {
         tempTotal += this.getIncomeVassals(nCivID, CFG.core.getCiv(nCivID).civGD.vassals.get(i).iCivID);
      }

      return tempTotal;
   }

   public final float getExpenses_Budget(int nCivID) {
      float tempTotal = 0.0F;
      tempTotal += CFG.core.getCiv(nCivID).administrationCosts;
      return (int)Math.ceil(tempTotal);
   }

   public String getPlayerName() {
      return sUM.uSF.getPersonaName();
   }

   public int getFriends(FriendFlags friendFlag) {
      return sUM.uSF.getFriendCount(friendFlag);
   }

   public void openProfile(OverlayToUserDialog dialog, SteamID steamID) {
      sUM.uSF.activateGameOverlayToUser(dialog, steamID);
   }

   public void openWeb(String url, OverlayToWebPageMode mode) {
      sUM.uSF.activateGameOverlayToWebPage(url, mode);
   }

   public final void updatePlayableProvinces() {
      CFG.oAI.PLAYABLE_PROVINCES = 0;

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv() && CFG.core.getProv(i).getWastelandLvl() < 0) {
            CFG.oAI.PLAYABLE_PROVINCES++;
         }
      }

      CFG.oAI.NUM_OF_CIVS_IN_THE_GAME = 0;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            CFG.oAI.NUM_OF_CIVS_IN_THE_GAME++;
         }
      }

      CFG.oAI.NUM_OF_CIVS_IN_THE_GAME = Math.max(1, CFG.oAI.NUM_OF_CIVS_IN_THE_GAME);
      CFG.oAI.updateMinRivals();
   }

   public final void updateInflationPeakValueAllCivs() {
      this.inflationMaxIncomeAllCivs = 1;

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            this.inflationMaxIncomeAllCivs = Math.max(this.inflationMaxIncomeAllCivs, CFG.core.getCiv(i).incomeTaxation + CFG.core.getCiv(i).incomeProduction);
            LEAGUE_BUDGET = (int)Math.max(
               LEAGUE_BUDGET, CFG.core.getCiv(i).incomeTaxation + CFG.core.getCiv(i).incomeProduction - CFG.core.getCiv(i).administrationCosts
            );
         }
      }

      LEAGUE_BUDGET = (int)(LEAGUE_BUDGET * 0.9F);

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
            CFG.core.getCiv(i).iLeague = Math.min(
               (int)(
                  Math.max(CFG.core.getCiv(i).incomeTaxation + CFG.core.getCiv(i).incomeProduction - CFG.core.getCiv(i).administrationCosts, 0)
                     / LEAGUE_BUDGET
                     * 10.0F
               ),
               10
            );
         }
      }

      if (!CFG.SANDBOX_MODE && !CFG.PXSX) {
         for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
            if (this.getInflationPerc(CFG.core.getPlayer(i).getCivId()) > GameValues.gvInflation.SEND_HIGH_INFLATION_MESS_IF_OVER) {
               CFG.core
                  .getCiv(CFG.core.getPlayer(i).getCivId())
                  .getCivDiploGD()
                  .messageBox
                  .addMessage(new Message_HighInflation(CFG.core.getPlayer(i).getCivId(), 0));
            }
         }
      }
   }

   public final void updateCivs_Money() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         this.getBalance_UpdateBudgetPrepare(i);
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         Civilization civ = CFG.core.getCiv(i);
         if (civ.getNumOfProvs() > 0) {
            civ.setGold(civ.getGold() + this.getBalanceCivId(i));
            civ.updateLoansNextTurn();
            civ.updateLoansFromCivNextTurn();
         }
      }
   }

   public void setStatus(String status) {
      sUM.uSF.setRichPresence("status", status);
   }

   public void updatePresence(String key, String value) {
      sUM.uSF.setRichPresence(key, value);
   }

   public void clearStatus() {
      sUM.uSF.clearRichPresence();
   }

   public final void updatePrvStability() {
      for (int i = 1 + GameCalendar.TURNID % GameValues.gvUpdate.UPDATE_PROVINCE_STABILITY;
         i < CFG.core.getCivsSize();
         i += GameValues.gvUpdate.UPDATE_PROVINCE_STABILITY
      ) {
         Civilization civ = CFG.core.getCiv(i);
         civ.provincesWithLowStability.clear();
         civ.fStability = 0.0F;
      }

      for (int i = 1 + GameCalendar.TURNID % GameValues.gvUpdate.UPDATE_PROVINCE_STABILITY;
         i < CFG.core.getCivsSize();
         i += GameValues.gvUpdate.UPDATE_PROVINCE_STABILITY
      ) {
         for (int j = 0; j < CFG.core.getCiv(i).getNumOfProvs(); j++) {
            Province province = CFG.core.getProv(CFG.core.getCiv(i).getProvID(j));
            if (!province.getSeaProv() && province.getWastelandLvl() < 0) {
               province.updateProvStability();
               Civilization var10000 = CFG.core.getCiv(province.getCivId());
               var10000.fStability = var10000.fStability + province.getProviStability();
            }
         }
      }

      for (int i = 1 + GameCalendar.TURNID % GameValues.gvUpdate.UPDATE_PROVINCE_STABILITY;
         i < CFG.core.getCivsSize();
         i += GameValues.gvUpdate.UPDATE_PROVINCE_STABILITY
      ) {
         Civilization civ = CFG.core.getCiv(i);
         civ.setStabilityCiv(civ.fStability / civ.getNumOfProvs());
      }
   }

   public final int getUnemploymentPop(int nCivID) {
      int out = 0;

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         out += this.getProvUnemploymentPopulation(CFG.core.getCiv(nCivID).getProvID(i));
      }

      return out;
   }

   public final float getResearchSpending(int nCivID, int iBudget) {
      return iBudget * CFG.core.getCiv(nCivID).getSpendingResearchB();
   }

   public final float getGoodsSpending(int nCivID, int iBudget) {
      return iBudget * CFG.core.getCiv(nCivID).getSpendingGoodsB();
   }

   public final float getProvIncomeProduction(int nProvinceID) {
      return this.getProvIncomeProduction(
         nProvinceID, CFG.core.getProv(nProvinceID).getCivId(), this.taxIncome_Modifier(CFG.core.getProv(nProvinceID).getCivId())
      );
   }

   public final void updateProvinceStabilityAllProvinces() {
      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         Civilization civ = CFG.core.getCiv(i);
         civ.provincesWithLowStability.clear();
         civ.fStability = 0.0F;
      }

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         Province province = CFG.core.getProv(i);
         if (!province.getSeaProv() && province.getWastelandLvl() < 0) {
            province.updateProvStability();
            if (province.getCivId() > 0) {
               Civilization var10000 = CFG.core.getCiv(province.getCivId());
               var10000.fStability = var10000.fStability + province.getProviStability();
            }
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         Civilization civ = CFG.core.getCiv(i);

         for (int j = civ.provincesWithLowStability.size() - 1; j >= 0; j--) {
            if (civ.isAssimilateOrganized(civ.provincesWithLowStability.get(j))) {
               civ.provincesWithLowStability.remove(j);
            }
         }

         civ.setStabilityCiv(civ.fStability / civ.getNumOfProvs());
      }
   }

   public final int getBalanceCivId(int nCivID) {
      return (int)(this.getIncome(nCivID) - this.getExpenses(nCivID));
   }

   public final float getInflation(int nCivID) {
      if ((float)CFG.core.getCiv(nCivID).getGold() < GameValues.gvInflation.INFLATION_MIN_GOLD_IN_TREASURY) {
         return 0.0F;
      }

      try {
         return (float)CFG.core.getCiv(nCivID).getGold()
                  / (
                     (
                           this.inflationMaxIncomeAllCivs * GameValues.gvInflation.INFLATION_MAX_TREASURY_MODIFIER
                              + (CFG.core.getCiv(nCivID).incomeTaxation + CFG.core.getCiv(nCivID).incomeProduction)
                                 * GameValues.gvInflation.INFLATION_CIV_INCOME_MODIFIER
                        )
                        * GameValues.gvInflation.INFLATION_GOLD_MODIFIER
                  )
               > GameValues.gvInflation.INFLATION_STARTS_AT
            ? 1.0F
               + (float)CFG.core.getCiv(nCivID).getGold()
                  * (
                     (float)CFG.core.getCiv(nCivID).getGold() / (this.inflationMaxIncomeAllCivs * GameValues.gvInflation.INFLATION_GOLD_MODIFIER)
                        - GameValues.gvInflation.INFLATION_STARTS_AT
                  )
                  * GameValues.gvInflation.INFLATION_VALUE_MODIFIER
            : 0.0F;
      } catch (Exception ex) {
         return 0.0F;
      }
   }

   public final long getInflationStartsWhenTreasuryExceeds(int civID) {
      Civilization civ = CFG.core.getCiv(civID);
      long income = civ.incomeTaxation + civ.incomeProduction;
      double base = this.inflationMaxIncomeAllCivs * GameValues.gvInflation.INFLATION_MAX_TREASURY_MODIFIER
         + (float)income * GameValues.gvInflation.INFLATION_CIV_INCOME_MODIFIER;
      return (long)(base * GameValues.gvInflation.INFLATION_GOLD_MODIFIER * GameValues.gvInflation.INFLATION_STARTS_AT);
   }

   public final float getInflationPerc(int nCivID) {
      return Math.max(this.getInflation(nCivID) / (float)CFG.core.getCiv(nCivID).getGold(), 0.0F);
   }

   public final float getInflationInterestCost(int nCivID) {
      return CFG.core.getCiv(nCivID).getGold() < 0L
         ? Math.min(
            (float)Math.abs(CFG.core.getCiv(nCivID).getGold()) * GameValues.gvInflation.INTEREST_RATE_TREASURY_PERC,
            Math.abs(CFG.core.getCiv(nCivID).iBudget * GameValues.gvInflation.INTEREST_RATE_BUDGET_PERC)
         )
         : 0.0F;
   }

   public final float getAdministrationCost_Update(int nCivID) {
      float tempTotal = 0.0F;

      try {
         for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
            tempTotal += this.getProvinceAdministrationCost(CFG.core.getCiv(nCivID).getProvID(i), CFG.gameUpdate.getAdministration_Capital(nCivID));
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return tempTotal;
   }

   public final float getProvinceAdministrationCost(int nProvinceID, int nCapital) {
      Province province = CFG.core.getProv(nProvinceID);
      return (float)Math.pow(
            Math.min(this.getMaxProvEconomy(nProvinceID), province.getEco())
                  * Math.min(1.0F, (float)province.getEco() / province.getPop().getPops())
                  * GameValues.gvAdministration.ADMIN_COST_PER_ECONOMY
               + province.getPop().getPops()
                  * (
                     GameValues.gvAdministration.ADMIN_COST_PER_POP_DEVELOPMENT_BASE
                        + GameValues.gvAdministration.ADMIN_COST_POP_PER_DEVELOPMENT_MODIFIER * province.getDeveLvl()
                  ),
            GameValues.gvAdministration.ADMIN_COST_GROWTH_EXPONENT
         )
         * (
            1.0F
               + (
                     Distance.getDistanceFromCapital_PercOfMax(nCapital, nProvinceID)
                           / (
                              GameValues.gvAdministration.ADMIN_COST_DISTANCE_DIVISOR_BASE
                                 + province.getProviStability() * GameValues.gvAdministration.ADMIN_COST_DISTANCE_DIVISOR_PER_STABILITY_MODIFIER
                           )
                           * CFG.gameAges.getAge_AdministrationCost_Distance(GameCalendar.CURRENT_AGEID)
                        + GameValues.gvAdministration.ADMIN_COST_HAPPINESS_ADJUSTMENT
                        - GameValues.gvAdministration.ADMIN_COST_HAPPINESS_ADJUSTMENT * province.getHappi()
                  )
                  * CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).ADMINISTRATION_COST_DISTANCE
         )
         * (
            GameValues.gvAdministration.ADMIN_COST_TAXATION_BASE
               + GameValues.gvAdministration.ADMIN_COST_TAXATION_MODIFIER * CFG.core.getCiv(province.getCivId()).getTaxationLvl()
               + GameValues.gvAdministration.ADMIN_COST_TAXATION_STABILITY_MODIFIER * (1.0F - province.getProviStability())
         )
         * CFG.gameAges.getAge_TreasuryModifier_Administration(GameCalendar.CURRENT_AGEID)
         * (
            CFG.ideologiesMgr.getAdministration(CFG.core.getCiv(province.getCivId()).getIdeology(), province.getCivId())
               + CFG.core.getCiv(province.getCivId()).getModifier_Administation()
         )
         * (nProvinceID == nCapital ? CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(province.getCivId()).getIdeology()).ADMINISTRATION_COST_CAPITAL : 1.0F)
         * GameCalendar.GAME_SPEED;
   }

   public final void getBalance_UpdateBudgetPrepare(int nCivID) {
      Civilization civ = CFG.core.getCiv(nCivID);
      civ.incomeTaxation = 0;
      civ.incomeProduction = 0;
      civ.administrationCosts = 0;
      int nCapital = this.getAdministration_Capital(nCivID);
      float incomeModifier = this.taxIncome_Modifier(nCivID);

      for (int i = 0; i < civ.getNumOfProvs(); i++) {
         Province province = CFG.core.getProv(civ.getProvID(i));
         province.incomeTaxation = this.getProvIncomeTaxation(civ.getProvID(i), nCivID, incomeModifier);
         province.incomeProduction = this.getProvIncomeProduction(civ.getProvID(i), nCivID, incomeModifier);
         province.administrationCost = Math.min(
            province.incomeTaxation + province.incomeProduction, this.getProvinceAdministrationCost(civ.getProvID(i), nCapital)
         );
         civ.incomeTaxation = (int)(civ.incomeTaxation + province.incomeTaxation);
         civ.incomeProduction = (int)(civ.incomeProduction + province.incomeProduction);
         civ.administrationCosts = (int)(civ.administrationCosts + province.administrationCost);
      }

      civ.iBudget = (int)(this.getIncome(nCivID) - civ.administrationCosts);
   }
}
