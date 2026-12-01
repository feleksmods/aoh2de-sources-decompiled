package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Construction.ConstructionType;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import java.util.ArrayList;
import java.util.List;

public class AI_Build_Armoury extends AI_Build {
   private List<Integer> lBuildCost = new ArrayList<>();

   public AI_Build_Armoury(int nCivID, long nMoney) {
      super(nCivID, nMoney);

      try {
         for (int i = 0; i < BuildingsManager.getArmoury_MaxLevel(); i++) {
            this.lBuildCost.add(BuildingsManager.getArmoury_BuildCost(i + 1, CFG.core.getCiv(nCivID).getProvID(0)));
            this.lProvincesToBuild.add(new ArrayList<>());
         }

         if (nMoney >= this.lBuildCost.get(0).intValue()) {
            for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
               if (!CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).isOccupied()
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getProviStability() > GameValues.gvAiProvince.BUILD_MIN_STABILITY
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getRevRisk() <= GameValues.gvAiProvince.BUILD_MAX_REV_RISK
                  && BuildingsManager.canBuildArmoury(CFG.core.getCiv(nCivID).getProvID(i))
                  && CFG.core.getCiv(nCivID).isInConstruction(CFG.core.getCiv(nCivID).getProvID(i), ConstructionType.ARMOURY) == 0) {
                  try {
                     if (nMoney >= this.lBuildCost.get(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getLvlOfArmoury()).intValue()) {
                        this.lProvincesToBuild
                           .get(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getLvlOfArmoury())
                           .add(CFG.core.getCiv(nCivID).getProvID(i));
                        this.iProvincesToBuild_NumOfElements++;
                        this.iMaxDangerLevel = Math.max(this.iMaxDangerLevel, CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getDangerLvl());
                     }
                  } catch (IndexOutOfBoundsException var6) {
                  }
               }
            }
         }
      } catch (IndexOutOfBoundsException ex) {
         CFG.exceptionStack(ex);
      }
   }

   @Override
   public int getNumOfAlreadyBuilt(int nCivID) {
      return CFG.core.getCiv(nCivID).numOf_Libraries;
   }

   @Override
   public boolean build(int nCivID, int iteration, boolean out) {
      int iBestProvinceID = -1;
      float iBestProvinceID_Score = 0.0F;
      int maxRecruitablePopulation = 1;

      for (int i = this.lProvincesToBuild.size() - 1; i >= 0; i--) {
         for (int j = this.lProvincesToBuild.get(i).size() - 1; j >= 0; j--) {
            if (CFG.gameAction.gMARY(this.lProvincesToBuild.get(i).get(j), nCivID) > maxRecruitablePopulation) {
               maxRecruitablePopulation = CFG.gameAction.gMARY(this.lProvincesToBuild.get(i).get(j), nCivID);
            }
         }
      }

      for (int i = this.lProvincesToBuild.size() - 1; i >= 0; i--) {
         for (int j = this.lProvincesToBuild.get(i).size() - 1; j >= 0; j--) {
            if (iBestProvinceID < 0) {
               iBestProvinceID = this.lProvincesToBuild.get(i).get(j);
               iBestProvinceID_Score = this.getProvinceBuildScore(nCivID, iBestProvinceID, maxRecruitablePopulation);
            } else if (this.getProvinceBuildScore(nCivID, this.lProvincesToBuild.get(i).get(j), maxRecruitablePopulation) > iBestProvinceID_Score) {
               iBestProvinceID = this.lProvincesToBuild.get(i).get(j);
               iBestProvinceID_Score = this.getProvinceBuildScore(nCivID, iBestProvinceID, maxRecruitablePopulation);
            }
         }
      }

      if (iBestProvinceID >= 0 && BuildingsManager.constructArmoury(iBestProvinceID, nCivID)) {
         out = true;
      }

      return out;
   }

   public float getProvinceBuildScore(int nCivID, int nProvinceID, int maxRecruitablePopulation) {
      return CFG.core.getProv(nProvinceID).getPop().getPops()
         * (
            1.0F
               - CFG.core.getCiv(nCivID).civGD.civPers.BUILD_STABILITY_SCORE
               + CFG.core.getCiv(nCivID).civGD.civPers.BUILD_STABILITY_SCORE * CFG.core.getProv(nProvinceID).getProviStability()
         )
         * (1.0F - CFG.core.getCiv(nCivID).civGD.civPers.BUILD_DANGER_SCORE * CFG.core.getProv(nProvinceID).getDangerLvl() / this.iMaxDangerLevel)
         * (
            1.0F
               - CFG.core.getCiv(nCivID).civGD.civPers.BUILD_ARMOURY_RECRUITABLE_SCORE
               + CFG.core.getCiv(nCivID).civGD.civPers.BUILD_ARMOURY_RECRUITABLE_SCORE * CFG.gameAction.gMARY(nProvinceID, nCivID) / maxRecruitablePopulation
         )
         * (1.0F - CFG.core.getProv(nProvinceID).getRevRisk());
   }
}
