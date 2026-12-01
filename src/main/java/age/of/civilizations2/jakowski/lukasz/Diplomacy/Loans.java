package age.of.civilizations2.jakowski.lukasz.Diplomacy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;

public class Loans {
   public static final boolean canTakeMoreLoans(int nCivID) {
      return CFG.core.getCiv(nCivID).getLoansSize() < GameValues.gvLoan.LOAN_MAX_NUM_OF_LOANS;
   }

   public static final void takeLoan(int iCivID, int iGold, int iDuration) {
      if (canTakeMoreLoans(iCivID) && iGold > 0 && iDuration >= GameValues.gvLoan.LOAN_MIN_DURATION && iDuration <= GameValues.gvLoan.LOAN_MAX_DURATION) {
         if (!canTakeMoreLoans(iCivID)) {
            return;
         }

         if (iGold > takeLoan_MaxValue(iCivID)) {
            iGold = takeLoan_MaxValue(iCivID);
         }

         CFG.core.getCiv(iCivID).setGold(CFG.core.getCiv(iCivID).getGold() + iGold);
         CFG.core
            .getCiv(iCivID)
            .addLoanNew((int)Math.max(Math.ceil((iGold + iGold * takeLoan_InterestRate(iCivID, iGold, iDuration) / 100.0F) / iDuration), 1.0), iDuration);
         CFG.core.getCiv(iCivID).setMovementPoints(CFG.core.getCiv(iCivID).getMovemPoints() - GameValues.gvLoan.COST_TAKE_LOAN);
      }
   }

   public static final int takeLoan_MinValue() {
      return GameValues.gvLoan.LOAN_MAX_DURATION;
   }

   public static final int takeLoan_MaxValue(int iCivID) {
      return (int)Math.max(
         (CFG.core.getCiv(iCivID).incomeTaxation + CFG.core.getCiv(iCivID).incomeProduction) * GameValues.gvLoan.LOAN_MAX_VALUE_BASED_ON_INCOME_MODIFIER,
         GameValues.gvLoan.LOAN_MIN_DURATION + GameValues.gvLoan.LOAN_MAX_DURATION
      );
   }

   public static final float takeLoan_InterestRate(int iCivID, int iGold, int iDuration) {
      return iGold == 0
         ? 0.0F
         : GameValues.gvLoan.LOAN_INTEREST_BASE_VALUE
            + CFG.core.getCiv(iCivID).getLoansSize() * GameValues.gvLoan.LOAN_INTEREST_EXTRA_PER_LOAN
            + (
                  GameValues.gvLoan.LOAN_INTEREST_BASE_PER_DURATION
                     + CFG.core.getCiv(iCivID).getLoansSize() * GameValues.gvLoan.LOAN_INTEREST_BASE_PER_DURATION_PER_LOAN
               )
               * (iDuration - GameValues.gvLoan.LOAN_MIN_DURATION)
               / (GameValues.gvLoan.LOAN_MAX_DURATION - GameValues.gvLoan.LOAN_MIN_DURATION);
   }

   public static final void repayLoan(int iCivID, int iLoanID) {
      try {
         CFG.core
            .getCiv(iCivID)
            .setGold(
               CFG.core.getCiv(iCivID).getGold() - CFG.core.getCiv(iCivID).getLoan(iLoanID).iTurnsLeft * CFG.core.getCiv(iCivID).getLoan(iLoanID).iGoldPerTurn
            );
         CFG.core.getCiv(iCivID).removeLoan(iLoanID);
      } catch (Exception var3) {
      }
   }

   public static final void repayLoan(int iCivID, int iLoanID, int byCivID) {
      try {
         CFG.core
            .getCiv(byCivID)
            .setGold(
               CFG.core.getCiv(byCivID).getGold() - CFG.core.getCiv(iCivID).getLoan(iLoanID).iTurnsLeft * CFG.core.getCiv(iCivID).getLoan(iLoanID).iGoldPerTurn
            );
         CFG.core.getCiv(iCivID).removeLoan(iLoanID);
         CFG.core.getCiv(iCivID).setRelationD(byCivID, CFG.core.getCiv(iCivID).getRelationD(byCivID) + GameValues.gvLoan.DEBT_RELIEF_RELATIONS_INCREASE);
         CFG.core.getCiv(byCivID).setRelationD(iCivID, CFG.core.getCiv(byCivID).getRelationD(iCivID) + GameValues.gvLoan.DEBT_RELIEF_RELATIONS_INCREASE);
      } catch (Exception var4) {
      }
   }
}
