package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Construction.ConstructionType;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import java.util.ArrayList;
import java.util.List;

public class AI_Build_Workshop extends AI_Build {
   private List<Integer> lBuildCost = new ArrayList<>();

   public AI_Build_Workshop(int nCivID, long nMoney) {
      super(nCivID, nMoney);

      try {
         for (int i = 0; i < BuildingsManager.getWorkshop_MaxLevel(); i++) {
            this.lBuildCost.add(BuildingsManager.getWorkshop_BuildCost(i + 1, CFG.core.getCiv(nCivID).getProvID(0)));
            this.lProvincesToBuild.add(new ArrayList<>());
         }

         if (nMoney >= this.lBuildCost.get(0).intValue()) {
            for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
               if (!CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).isOccupied()
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getProviStability() > GameValues.gvAiProvince.BUILD_MIN_STABILITY
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getRevRisk() <= GameValues.gvAiProvince.BUILD_MAX_REV_RISK
                  && BuildingsManager.canBuildWorkshop(CFG.core.getCiv(nCivID).getProvID(i))
                  && CFG.core.getCiv(nCivID).isInConstruction(CFG.core.getCiv(nCivID).getProvID(i), ConstructionType.WORKSHOP) == 0) {
                  try {
                     if (nMoney >= this.lBuildCost.get(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getLvlOfWorkshop()).intValue()) {
                        this.lProvincesToBuild
                           .get(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getLvlOfWorkshop())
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
      return CFG.core.getCiv(nCivID).numOf_Workshops;
   }

   @Override
   public boolean build(int nCivID, int iteration, boolean out) {
      int iBestProvinceID = -1;
      float iBestProvinceID_Score = 0.0F;

      for (int i = this.lProvincesToBuild.size() - 1; i >= 0; i--) {
         for (int j = this.lProvincesToBuild.get(i).size() - 1; j >= 0; j--) {
            if (iBestProvinceID < 0) {
               iBestProvinceID = this.lProvincesToBuild.get(i).get(j);
               iBestProvinceID_Score = this.getProvinceBuildScore(nCivID, iBestProvinceID);
            } else if (this.getProvinceBuildScore(nCivID, this.lProvincesToBuild.get(i).get(j)) > iBestProvinceID_Score) {
               iBestProvinceID = this.lProvincesToBuild.get(i).get(j);
               iBestProvinceID_Score = this.getProvinceBuildScore(nCivID, iBestProvinceID);
            }
         }
      }

      if (iBestProvinceID >= 0 && BuildingsManager.constructWorkshop(iBestProvinceID, nCivID)) {
         out = true;
         if (this.getMoney(nCivID) > this.lBuildCost.get(0).intValue()
            && BuildingsManager.getWorkshop_BuildMovementCost(1) <= CFG.core.getCiv(nCivID).getMovemPoints()) {
            int tSize = 0;

            for (int i = this.lProvincesToBuild.size() - 1; i >= 0; i--) {
               for (int j = this.lProvincesToBuild.get(i).size() - 1; j >= 0; j--) {
                  if (this.lProvincesToBuild.get(i).get(j) == iBestProvinceID) {
                     this.lProvincesToBuild.get(i).remove(j);
                  } else {
                     tSize++;
                  }
               }
            }

            if (tSize > 0 && iteration < 4) {
               return this.build(nCivID, ++iteration, out);
            }
         }
      }

      return out;
   }

   public float getProvinceBuildScore(int nCivID, int nProvinceID) {
      return (
            CFG.core.getProv(nProvinceID).getPop().getPops() * CFG.core.getCiv(nCivID).civGD.civPers.BUILD_WORKSHOP_POP_SCORE
               + CFG.core.getProv(nProvinceID).getEco() * CFG.core.getCiv(nCivID).civGD.civPers.BUILD_WORKSHOP_ECO_SCORE
         )
         * (
            1.0F
               - CFG.core.getCiv(nCivID).civGD.civPers.BUILD_STABILITY_SCORE
               + CFG.core.getCiv(nCivID).civGD.civPers.BUILD_STABILITY_SCORE * CFG.core.getProv(nProvinceID).getProviStability()
         )
         * (1.0F - CFG.core.getCiv(nCivID).civGD.civPers.BUILD_DANGER_SCORE * CFG.core.getProv(nProvinceID).getDangerLvl() / this.iMaxDangerLevel)
         * (1.0F - CFG.core.getProv(nProvinceID).getRevRisk());
   }
}
