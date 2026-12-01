package age.of.civilizations2.jakowski.lukasz.AI.AI_Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Construction.ConstructionType;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import java.util.ArrayList;
import java.util.List;

public class AI_Build_Port extends AI_Build {
   private List<Integer> lBuildCost = new ArrayList<>();
   private List<Boolean> haveAccessToBasins = new ArrayList<>();

   public AI_Build_Port(int nCivID, long nMoney) {
      super(nCivID, nMoney);

      try {
         for (int i = 0; i < BuildingsManager.getPort_MaxLevel(); i++) {
            this.lBuildCost.add(BuildingsManager.getPort_BuildCost(i + 1, CFG.core.getCiv(nCivID).getProvID(0)));
            this.lProvincesToBuild.add(new ArrayList<>());
         }

         if (nMoney >= this.lBuildCost.get(0).intValue()) {
            for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
               if (!CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).isOccupied()
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getProviStability() > GameValues.gvAiProvince.BUILD_MIN_STABILITY
                  && CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getRevRisk() <= GameValues.gvAiProvince.BUILD_MAX_REV_RISK
                  && BuildingsManager.canBuildPort(CFG.core.getCiv(nCivID).getProvID(i))
                  && CFG.core.getCiv(nCivID).isInConstruction(CFG.core.getCiv(nCivID).getProvID(i), ConstructionType.PORT) == 0) {
                  try {
                     if (nMoney >= this.lBuildCost.get(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getLvlOfPort()).intValue()) {
                        this.lProvincesToBuild
                           .get(CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getLvlOfPort())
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

      for (int i = 0; i < CFG.map.numOfBasins; i++) {
         this.haveAccessToBasins.add(false);
      }

      for (int i = CFG.core.getCiv(nCivID).getSeaAccess_Provinces_Size() - 1; i >= 0; i--) {
         for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvincesSize(); j++) {
            this.haveAccessToBasins
               .set(CFG.core.getProv(CFG.core.getProv(CFG.core.getCiv(nCivID).getSeaAccessProvinces().get(i)).getNeighSeaProvinces(j)).getBasinID(), true);
         }
      }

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

      if (iBestProvinceID >= 0 && BuildingsManager.constructPort(iBestProvinceID, nCivID)) {
         out = true;
      }

      this.haveAccessToBasins.clear();
      return out;
   }

   public float getProvinceBuildScore(int nCivID, int nProvinceID) {
      return this.civRegion_HaveBuiltPort(nCivID, nProvinceID)
         ? (float)CFG.core.getProv(nProvinceID).getPop().getPops()
            / CFG.core.getGameScenars().getScenario_StartingPopulation()
            * (
               1.0F
                  - CFG.core.getCiv(nCivID).civGD.civPers.BUILD_STABILITY_SCORE
                  + CFG.core.getCiv(nCivID).civGD.civPers.BUILD_STABILITY_SCORE * CFG.core.getProv(nProvinceID).getProviStability()
            )
            * (1.0F - CFG.core.getCiv(nCivID).civGD.civPers.BUILD_DANGER_SCORE * CFG.core.getProv(nProvinceID).getDangerLvl() / this.iMaxDangerLevel)
            * (1.0F - CFG.core.getProv(nProvinceID).getRevRisk())
         : CFG.core.getGameScenars().getScenario_StartingPopulation() * (1.0F + CFG.core.getProv(nProvinceID).getGrowthRate_Pop() * 10.0F);
   }

   public boolean civRegion_HaveBuiltPort(int nCivID, int nProvinceID) {
      try {
         return CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getCivRegion(CFG.core.getProv(nProvinceID).getCivRegionID()).getSeaAccess_HavePort();
      } catch (IndexOutOfBoundsException ex) {
         CFG.exceptionStack(ex);
         return true;
      } catch (NullPointerException ex) {
         CFG.exceptionStack(ex);
         return true;
      }
   }

   public boolean haveAccessToBasinWithoutPort(int nProvinceID) {
      boolean out = false;

      for (int i = 0; i < CFG.core.getProv(nProvinceID).getNeighSeaProvincesSize(); i++) {
         if (!this.haveAccessToBasins.get(CFG.core.getProv(CFG.core.getProv(nProvinceID).getNeighSeaProvinces(i)).getBasinID())) {
            out = true;
            break;
         }
      }

      return out;
   }
}
