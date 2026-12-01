package age.of.civilizations2.jakowski.lukasz.MapA.Plagues;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.Messages.Info.Message_Disease;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Plague_GD implements Serializable {
   private static final long serialVersionUID = 0L;
   private String sName;
   private int iPlagueID_InGame = 0;
   public List<Integer> provinces = new ArrayList<>();
   public int iProvincesSize = 0;
   public List<Integer> lProvinces_Active = new ArrayList<>();
   public float deathRate = 0.0F;
   public int iDurationTurnsLeft = 0;
   private int deaths = 0;
   public int iDurationTurnsLeft_BEGINNING = 0;
   public float fR;
   public float fG;
   public float fB;
   public float EXPANSION_MODIFIER;
   public float EXPANSION_SCORE;

   public Plague_GD(
      int outbreakProvince, String sName, float fR, float fG, float fB, int nPlagueID_InGame, float deathRate, int iDurationTurnsLeft, float EXPANSION_MODIFIER
   ) {
      this.sName = sName;
      this.iPlagueID_InGame = nPlagueID_InGame;
      this.fR = fR;
      this.fG = fG;
      this.fB = fB;
      this.deathRate = deathRate;
      this.iDurationTurnsLeft = iDurationTurnsLeft;
      this.iDurationTurnsLeft_BEGINNING = iDurationTurnsLeft;
      this.EXPANSION_MODIFIER = EXPANSION_MODIFIER;
      this.addProvince(outbreakProvince);
   }

   public final void runDisease() {
      for (int i = this.lProvinces_Active.size() - 1; i >= 0; i--) {
         if (CFG.core.getProv(this.lProvinces_Active.get(i)).provGD.provincePlague != null
            && CFG.core.getProv(this.lProvinces_Active.get(i)).provGD.provincePlague.iPlagueID_InGame == this.getPlagueID_InGame()) {
            int nPopBefore = CFG.core.getProv(this.lProvinces_Active.get(i)).getPop().getPops();
            int nDeaths = (int)Math.ceil(
               nPopBefore
                  * (
                     this.deathRate
                        * (1.0F + CFG.core.getGameScenars().getScenario_DiseasesDeathRate_Modifier())
                        * (0.225F + 0.325F * this.getDurationPercLEFT() + 0.55F * CFG.oR.nextInt(100) / 100.0F)
                  )
            );

            for (int k = CFG.core.getProv(this.lProvinces_Active.get(i)).getPop().getNatsSize() - 1; k >= 0; k--) {
               CFG.core
                  .getProv(this.lProvinces_Active.get(i))
                  .getPop()
                  .setPopulationOfCivID(
                     CFG.core.getProv(this.lProvinces_Active.get(i)).getPop().getCivID(k),
                     (int)(
                        CFG.core.getProv(this.lProvinces_Active.get(i)).getPop().getPopulationID(k)
                           - Math.floor(nDeaths * ((float)CFG.core.getProv(this.lProvinces_Active.get(i)).getPop().getPopulationID(k) / nPopBefore))
                     )
                  );
            }

            nPopBefore -= CFG.core.getProv(this.lProvinces_Active.get(i)).getPop().getPops();
            CFG.core.getProv(this.lProvinces_Active.get(i)).provGD.provincePlague.iDeaths += nPopBefore;
            CFG.core.getProv(this.lProvinces_Active.get(i)).provGD.iPlaguesDeaths += nPopBefore;
            this.deaths += nPopBefore;
            PlagueProvince_GameData var7 = CFG.core.getProv(this.lProvinces_Active.get(i)).provGD.provincePlague;
            var7.iDurationTurnsLeft = var7.iDurationTurnsLeft
               - (0.875F - 0.065F * CFG.core.getProv(this.lProvinces_Active.get(i)).getGrowthRate_Pop_WithFarm() + CFG.oR.nextInt(825) / 1000.0F);
            if (CFG.core.getProv(this.lProvinces_Active.get(i)).provGD.provincePlague.iDurationTurnsLeft <= 0.0F) {
               CFG.core.getProv(this.lProvinces_Active.get(i)).provGD.iLastPlagueTurnID = GameCalendar.TURNID;
               CFG.core.getProv(this.lProvinces_Active.get(i)).provGD.provincePlague = null;
               this.lProvinces_Active.remove(i);
            }
         }
      }

      this.deathRate = this.deathRate * (1.0F + CFG.core.getGameScenars().getScenario_DiseasesDeathRate_Modifier()) * (0.965F - CFG.oR.nextInt(875) / 10000.0F);
   }

   public final void spreadDisease() {
      if (this.iDurationTurnsLeft > 0 && !this.lProvinces_Active.isEmpty()) {
         if ((float)this.provinces.size() / CFG.core.getProvinSize() > 0.35F) {
            return;
         }

         this.EXPANSION_SCORE = this.EXPANSION_SCORE
            + this.lProvinces_Active.size() * 0.425F * this.EXPANSION_MODIFIER * (0.1F + 0.9F * this.getDurationPercLEFT());
         this.EXPANSION_MODIFIER = this.EXPANSION_MODIFIER * (0.925F - CFG.oR.nextInt(17850) / 100000.0F);
         if (this.EXPANSION_SCORE >= 1.0F) {
            int nRand = CFG.oR.nextInt((int)this.EXPANSION_SCORE);
            if (nRand > 0) {
               this.EXPANSION_SCORE -= nRand;
               this.spreadDisease(nRand);
            }
         }
      }
   }

   public final void spreadDisease(int nNumOfProvinces) {
      try {
         nNumOfProvinces = (int)Math.min(nNumOfProvinces, Math.max(CFG.core.getProvinSize() * 0.01425F, 16.0F));
         List<Integer> tPossibleSpreadProvinces = new ArrayList<>();
         List<Integer> tPossibleSpreadProvinces_Scores = new ArrayList<>();

         for (int i = 0; i < this.lProvinces_Active.size(); i++) {
            if (CFG.core.getProv(this.lProvinces_Active.get(i)).getSeaProv()) {
               for (int k = 0; k < CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvincesSize(); k++) {
                  if (CFG.core.getProv(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvinces(k)).provGD.provincePlague == null
                     && GameCalendar.TURNID - CFG.core.getProv(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvinces(k)).provGD.iLastPlagueTurnID
                        > 38) {
                     tPossibleSpreadProvinces.add(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvinces(k));
                  }
               }
            } else {
               for (int k = 0; k < CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvincesSize(); k++) {
                  if (CFG.core.getProv(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvinces(k)).getWastelandLvl() < 0
                     && CFG.core.getProv(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvinces(k)).provGD.provincePlague == null
                     && GameCalendar.TURNID - CFG.core.getProv(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvinces(k)).provGD.iLastPlagueTurnID
                        > 38) {
                     tPossibleSpreadProvinces.add(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvinces(k));
                  }
               }

               if (CFG.core.getProv(this.lProvinces_Active.get(i)).getLvlOfPort() > 0
                  || CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighProvincesSize() < 2) {
                  for (int k = 0; k < CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighSeaProvincesSize(); k++) {
                     if (CFG.core.getProv(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighSeaProvinces(k)).getWastelandLvl() < 0
                        && CFG.core.getProv(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighSeaProvinces(k)).provGD.provincePlague == null
                        && GameCalendar.TURNID
                              - CFG.core.getProv(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighSeaProvinces(k)).provGD.iLastPlagueTurnID
                           > 38) {
                        tPossibleSpreadProvinces.add(CFG.core.getProv(this.lProvinces_Active.get(i)).getNeighSeaProvinces(k));
                     }
                  }
               }
            }
         }

         if (!tPossibleSpreadProvinces.isEmpty()) {
            int tTotalScore = 0;

            for (int i = tPossibleSpreadProvinces.size() - 1; i >= 0; i--) {
               int tempScore = this.getSpreadScore(tPossibleSpreadProvinces.get(i)) * 3 + 1;
               tPossibleSpreadProvinces_Scores.add(tempScore);
               tTotalScore += tempScore;
            }

            if (tTotalScore > 0) {
               while (!tPossibleSpreadProvinces_Scores.isEmpty() && nNumOfProvinces > 0) {
                  int tRandScore = CFG.oR.nextInt(tTotalScore);
                  int i = 0;
                  int tCurrentScore = 0;

                  while (i < tPossibleSpreadProvinces_Scores.size()) {
                     tCurrentScore += tPossibleSpreadProvinces_Scores.get(i);
                     if (tCurrentScore > tRandScore) {
                        this.addProvince(tPossibleSpreadProvinces.get(i));
                        tTotalScore -= tPossibleSpreadProvinces_Scores.get(i);
                        tPossibleSpreadProvinces_Scores.remove(i);
                        tPossibleSpreadProvinces.remove(i);
                        nNumOfProvinces--;
                        break;
                     }

                     i++;
                  }
               }

               if (nNumOfProvinces > 0) {
                  this.spreadDisease(nNumOfProvinces);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final int getSpreadScore(int nProvinceID) {
      int tempScore = 0;

      for (int k = 0; k < CFG.core.getProv(nProvinceID).getNeighProvincesSize(); k++) {
         if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(k)).provGD.provincePlague == null) {
            tempScore += CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighProvinces(k)).getSeaProv() ? 1 : 2;
         }
      }

      for (int k = 0; k < CFG.core.getProv(nProvinceID).getNeighSeaProvincesSize(); k++) {
         if (CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighSeaProvinces(k)).provGD.provincePlague == null) {
            tempScore += CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighSeaProvinces(k)).getSeaProv() ? 1 : 2;
         }
      }

      return tempScore;
   }

   public final void addProvince(int nProvinceID) {
      for (int i = 0; i < this.iProvincesSize; i++) {
         if (this.provinces.get(i) == nProvinceID) {
            return;
         }
      }

      CFG.core.getProv(nProvinceID).provGD.iLastPlagueTurnID = GameCalendar.TURNID;
      if (CFG.core.getProv(nProvinceID).provGD.provincePlague == null) {
         CFG.core.getProv(nProvinceID).provGD.provincePlague = new PlagueProvince_GameData(
            this.iPlagueID_InGame, GameCalendar.TURNID, this.iDurationTurnsLeft * (0.625F + CFG.oR.nextInt(6000) / 10000.0F), 0
         );
         if (CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getIsPlayer()) {
            CFG.core
               .getCiv(CFG.core.getProv(nProvinceID).getCivId())
               .getCivDiploGD()
               .messageBox
               .addMessage(new Message_Disease(CFG.core.getProv(nProvinceID).getCivId(), nProvinceID));
         }

         this.provinces.add(nProvinceID);
         this.lProvinces_Active.add(nProvinceID);
         this.iProvincesSize = this.provinces.size();
      }
   }

   public final String getPlagueName() {
      try {
         return this.sName;
      } catch (IndexOutOfBoundsException ex) {
         return CFG.lang.get("Plague");
      }
   }

   public final void setPlagueID_InGame(int iPlagueID_InGame) {
      this.iPlagueID_InGame = iPlagueID_InGame;
   }

   public final int getPlagueID_InGame() {
      return this.iPlagueID_InGame;
   }

   public final float getDurationPercLEFT() {
      return (float)this.iDurationTurnsLeft / this.iDurationTurnsLeft_BEGINNING;
   }

   public final float getDurationPercLEFT(int nNumOfTurns) {
      return (float)nNumOfTurns / this.iDurationTurnsLeft_BEGINNING;
   }

   public final int getOutbreakProvinceID() {
      try {
         return this.provinces.get(0);
      } catch (IndexOutOfBoundsException ex) {
         return -1;
      }
   }

   public final int getDeaths() {
      return this.deaths;
   }

   public final int getNumOfProvinces_Total() {
      return this.provinces.size();
   }

   public final int getNumOfProvinces_Active() {
      return this.lProvinces_Active.size();
   }
}
