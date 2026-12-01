package age.of.civilizations2.jakowski.lukasz.Graphs;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Graph_Vertical_Data {
   private int iCivID;
   private List<Graph_Vertical_Data_Value> lValues = new ArrayList<>();
   private boolean inView = true;
   private long lTime = 0L;
   private static final int ANIMATION_TIME = 725;

   public Graph_Vertical_Data(int iCivID) {
      this.iCivID = iCivID;
   }

   public final void drawData(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight, List<Color> nColors) {
      if (this.lTime == 0L) {
         this.lTime = System.currentTimeMillis();
      }

      int tempValuesHeight = 0;
      if (this.lTime + 725L > System.currentTimeMillis()) {
         int tempHeight = 0;

         for (int i = 0; i < this.lValues.size(); i++) {
            tempHeight += this.lValues.get(i).getHeight();
         }

         tempHeight = (int)(tempHeight * ((float)(System.currentTimeMillis() - this.lTime) / 725.0F));
         tempValuesHeight = tempHeight;
         int i = 0;
         int tempAnimationHeight = 0;

         while (i < this.lValues.size()) {
            try {
               this.lValues
                  .get(i)
                  .draw(
                     oSB,
                     iPosX,
                     iPosY + iHeight,
                     iWidth,
                     tempAnimationHeight,
                     tempHeight >= this.lValues.get(i).getHeight() ? this.lValues.get(i).getHeight() : tempHeight,
                     nColors.get(this.lValues.get(i).getDataTypeID())
                  );
            } catch (IndexOutOfBoundsException ex) {
               this.lValues
                  .get(i)
                  .draw(
                     oSB,
                     iPosX,
                     iPosY + iHeight,
                     iWidth,
                     tempAnimationHeight,
                     tempHeight >= this.lValues.get(i).getHeight() ? this.lValues.get(i).getHeight() : tempHeight,
                     Color.WHITE
                  );
            }

            tempAnimationHeight += this.lValues.get(i).getHeight();
            tempHeight -= this.lValues.get(i).getHeight();
            if (tempHeight <= 0) {
               break;
            }

            i++;
         }

         CFG.setRenderO(true);
      } else {
         for (int i = 0; i < this.lValues.size(); i++) {
            try {
               this.lValues.get(i).draw(oSB, iPosX, iPosY + iHeight, iWidth, tempValuesHeight, nColors.get(this.lValues.get(i).getDataTypeID()));
            } catch (IndexOutOfBoundsException ex) {
               this.lValues.get(i).draw(oSB, iPosX, iPosY + iHeight, iWidth, tempValuesHeight, Color.WHITE);
            }

            tempValuesHeight += this.lValues.get(i).getHeight();
         }
      }

      CFG.fontMain.get(0).getData().setScale(0.8F);
      CFG.drawTextRotated(
         oSB,
         "" + this.getValue(),
         iPosX + iWidth / 2 - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.8F / 2.0F),
         iPosY + iHeight - CFG.PADD,
         new Color(1.0F, 1.0F, 1.0F, 0.45F),
         90.0F
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
      oSB.setColor(Color.WHITE);

      try {
         CFG.core
            .getCiv(this.iCivID)
            .getFlagC()
            .drawO(
               oSB,
               iPosX,
               iPosY + iHeight - tempValuesHeight - CFG.PADD - CFG.CIV_FLAG_HEIGHT - CFG.core.getCiv(this.iCivID).getFlagC().getHeight(),
               CFG.CIV_FLAG_WIDTH,
               CFG.CIV_FLAG_HEIGHT
            );
      } catch (IndexOutOfBoundsException ex) {
         IMGManager.getIMG(Images.randomCivilizationFlag)
            .drawO(
               oSB,
               iPosX,
               iPosY + iHeight - tempValuesHeight - CFG.PADD - IMGManager.getIMG(Images.randomCivilizationFlag).getHeight() - CFG.CIV_FLAG_HEIGHT,
               CFG.CIV_FLAG_WIDTH,
               CFG.CIV_FLAG_HEIGHT
            );
      }

      IMGManager.getIMG(Images.flagRectSmall).drawO(oSB, iPosX, iPosY + iHeight - tempValuesHeight - CFG.PADD - CFG.CIV_FLAG_HEIGHT);
   }

   public final void drawData_ONLY_SPLTTED(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight, List<Color> nColors) {
      if (this.lTime == 0L) {
         this.lTime = System.currentTimeMillis();
      }

      int tempValuesHeight = 0;
      if (this.lTime + 725L > System.currentTimeMillis()) {
         int tempHeight = 0;

         for (int i = 0; i < this.lValues.size(); i++) {
            tempHeight += this.lValues.get(i).getHeight();
         }

         tempHeight = (int)(tempHeight * ((float)(System.currentTimeMillis() - this.lTime) / 725.0F));
         tempValuesHeight = tempHeight;
         int i = 0;
         int tempAnimationHeight = 0;

         while (i < this.lValues.size()) {
            try {
               this.lValues
                  .get(i)
                  .draw(
                     oSB,
                     iPosX,
                     iPosY + iHeight,
                     iWidth,
                     tempAnimationHeight,
                     tempHeight >= this.lValues.get(i).getHeight() ? this.lValues.get(i).getHeight() : tempHeight,
                     nColors.get(this.lValues.get(i).getDataTypeID())
                  );
            } catch (IndexOutOfBoundsException ex) {
               this.lValues
                  .get(i)
                  .draw(
                     oSB,
                     iPosX,
                     iPosY + iHeight,
                     iWidth,
                     tempAnimationHeight,
                     tempHeight >= this.lValues.get(i).getHeight() ? this.lValues.get(i).getHeight() : tempHeight,
                     Color.WHITE
                  );
            }

            tempAnimationHeight += this.lValues.get(i).getHeight();
            tempHeight -= this.lValues.get(i).getHeight();
            if (tempHeight <= 0) {
               break;
            }

            i++;
         }

         CFG.setRenderO(true);
      } else {
         for (int i = 0; i < this.lValues.size(); i++) {
            try {
               this.lValues.get(i).draw(oSB, iPosX, iPosY + iHeight, iWidth, tempValuesHeight, nColors.get(this.lValues.get(i).getDataTypeID()));
            } catch (IndexOutOfBoundsException ex) {
               this.lValues.get(i).draw(oSB, iPosX, iPosY + iHeight, iWidth, tempValuesHeight, Color.WHITE);
            }

            tempValuesHeight += this.lValues.get(i).getHeight();
         }
      }

      CFG.fontMain.get(0).getData().setScale(0.8F);
      CFG.drawTextRotated(
         oSB,
         "" + (float)this.getValue() / 100.0F,
         iPosX + iWidth / 2 - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.8F / 2.0F),
         iPosY + iHeight - CFG.PADD,
         new Color(1.0F, 1.0F, 1.0F, 0.45F),
         90.0F
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
      oSB.setColor(Color.WHITE);
      CFG.core
         .getCiv(this.iCivID)
         .getFlagC()
         .drawO(
            oSB,
            iPosX,
            iPosY + iHeight - tempValuesHeight - CFG.PADD - CFG.CIV_FLAG_HEIGHT - CFG.core.getCiv(this.iCivID).getFlagC().getHeight(),
            CFG.CIV_FLAG_WIDTH,
            CFG.CIV_FLAG_HEIGHT
         );
      IMGManager.getIMG(Images.flagRectSmall).drawO(oSB, iPosX, iPosY + iHeight - tempValuesHeight - CFG.PADD - CFG.CIV_FLAG_HEIGHT);
   }

   public final void buildHeights(int nGraphHeight, long nMaxValue) {
      for (int i = 0; i < this.lValues.size(); i++) {
         this.lValues.get(i).setHeight((int)((float)this.lValues.get(i).getValue() / (float)nMaxValue * nGraphHeight));
      }
   }

   public final void buildContintentData() {
      this.lValues.clear();
      List<Integer> numOfProvincesByContinents = new ArrayList<>();

      for (int i = 0; i < CFG.map.getMapContinents().getContinentsSize(); i++) {
         numOfProvincesByContinents.add(0);
      }

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
         numOfProvincesByContinents.set(
            CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getContinent(),
            numOfProvincesByContinents.get(CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getContinent()) + 1
         );
      }

      List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();

      for (int i = 0; i < CFG.map.getMapContinents().getContinentsSize(); i++) {
         if (numOfProvincesByContinents.get(i) > 0) {
            tempValues.add(new Graph_Vertical_Data_Value_Continent(numOfProvincesByContinents.get(i), i));
         }
      }

      while (tempValues.size() > 0) {
         int tempMaxID = 0;

         for (int i = 1; i < tempValues.size(); i++) {
            if (tempValues.get(tempMaxID).getValue() < tempValues.get(i).getValue()) {
               tempMaxID = i;
            }
         }

         this.lValues.add(tempValues.get(tempMaxID));
         tempValues.remove(tempMaxID);
      }
   }

   public final void buildPopulationData() {
      this.lValues.clear();
      List<Long> numOfPopulation = new ArrayList<>();

      for (int i = 0; i < CFG.core.getCivsSize(); i++) {
         numOfPopulation.add(0L);
      }

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
         for (int j = 0; j < CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getPop().getNatsSize(); j++) {
            numOfPopulation.set(
               CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getPop().getCivID(j),
               numOfPopulation.get(CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getPop().getCivID(j))
                  + CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getPop().getPopulationID(j)
            );
         }
      }

      int nSecondBiggestPopulationID = 0;
      long nRestOfPopulation = 0L;

      for (int i = nSecondBiggestPopulationID + 1; i < CFG.core.getCivsSize(); i++) {
         if (numOfPopulation.get(nSecondBiggestPopulationID) < numOfPopulation.get(i) && i != this.iCivID) {
            nSecondBiggestPopulationID = i;
         }
      }

      for (int i = 0; i < CFG.core.getCivsSize(); i++) {
         if (i != nSecondBiggestPopulationID && i != this.iCivID) {
            nRestOfPopulation += numOfPopulation.get(i);
         }
      }

      this.lValues.add(new Graph_Vertical_Data_Value_Population(numOfPopulation.get(this.iCivID), this.iCivID));
      this.lValues.add(new Graph_Vertical_Data_Value_Population(numOfPopulation.get(nSecondBiggestPopulationID), nSecondBiggestPopulationID));
      this.lValues.add(new Graph_Vertical_Data_Value_Population(nRestOfPopulation, 0));
   }

   public final void buildPopulationOfCivilizationAllAroundTheWorldData(int nOfCivID) {
      this.lValues.clear();
      long nPopulation = 0L;

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
         nPopulation += CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getPop().getPopulationOfCivID(nOfCivID);
      }

      this.lValues.add(new Graph_Vertical_Data_Value_PopulationAllAroundTheWorld(nPopulation, nOfCivID));
   }

   public final void buildArmiesData() {
      this.lValues.clear();
      int nNumOfUnits = CFG.core.getCiv(this.iCivID).getNumberOfUnits();

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getArmyInAnotherProvinceSize(); i++) {
         nNumOfUnits += CFG.core.getProv(CFG.core.getCiv(this.iCivID).getArmyInAnotherProviP(i)).getArmyCivID1(this.iCivID);
      }

      this.lValues.add(new Graph_Vertical_Data_Value_PopulationAllAroundTheWorld(nNumOfUnits, this.iCivID));
   }

   public final void buildArmyPerCapitaData() {
      this.lValues.clear();
      int nPopulation = 0;
      int nNumOfUnits = CFG.core.getCiv(this.iCivID).getNumberOfUnits();

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
         nPopulation += CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getPop().getPopulationOfCivID(this.iCivID);
      }

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getArmyInAnotherProvinceSize(); i++) {
         nNumOfUnits += CFG.core.getProv(CFG.core.getCiv(this.iCivID).getArmyInAnotherProviP(i)).getArmyCivID1(this.iCivID);
      }

      nPopulation += nNumOfUnits;
      this.lValues.add(new Graph_Vertical_Data_Value_ArmyPerCapita((int)(nNumOfUnits * 100.0F / nPopulation * 100.0F), this.iCivID));
   }

   public final void buildTechnologyLevelsData() {
      this.lValues.clear();
      this.lValues.add(new Graph_Vertical_Data_Value_TechnologyLevels((int)(CFG.core.getCiv(this.iCivID).getTechLevel() * 100.0F), this.iCivID));
   }

   public final void buildPopulationByProvincesData() {
      this.lValues.clear();
      this.lValues.add(new Graph_Vertical_Data_Value_PopulationByProvinces(CFG.core.getProv(this.iCivID).getPop().getPops(), this.iCivID));
      this.iCivID = CFG.core.getProv(this.iCivID).getCivId();
   }

   public final void buildEconomyByProvincesData() {
      this.lValues.clear();
      this.lValues.add(new Graph_Vertical_Data_Value_PopulationByProvinces(CFG.core.getProv(this.iCivID).getEco(), this.iCivID));
      this.iCivID = CFG.core.getProv(this.iCivID).getCivId();
   }

   public final void buildConqueredProvincesData() {
      this.lValues.clear();
      this.lValues.add(new Graph_Vertical_Data_Value_PopulationByProvinces(CFG.core.getCiv(this.iCivID).civGD.numOfConqueredProvinces, this.iCivID));
   }

   public final void buildConstructedBuildingsData() {
      this.lValues.clear();
      this.lValues.add(new Graph_Vertical_Data_Value_PopulationByProvinces(CFG.core.getCiv(this.iCivID).civGD.numOfBuildingsConstructed, this.iCivID));
   }

   public final void buildArmyByProvincesData() {
      this.lValues.clear();
      long nArmySize = 0L;

      for (int i = 0; i < CFG.core.getProv(this.iCivID).getCivsSize(); i++) {
         nArmySize += CFG.core.getProv(this.iCivID).getArmyID(i);
      }

      this.lValues.add(new Graph_Vertical_Data_Value_PopulationByProvinces(nArmySize, this.iCivID));
      this.iCivID = CFG.core.getProv(this.iCivID).getCivId();
   }

   public final void buildTechnologyLevelsByProvincesData() {
      this.lValues.clear();
      this.lValues.add(new Graph_Vertical_Data_Value_PopulationByProvinces((int)(CFG.core.getProv(this.iCivID).getDeveLvl() * 100.0F), this.iCivID));
      this.iCivID = CFG.core.getProv(this.iCivID).getCivId();
   }

   public final void buildEconomyData() {
      this.lValues.clear();
      long nEconomy = 0L;

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
         nEconomy += CFG.core.getProv(CFG.core.getCiv(this.iCivID).getProvID(i)).getEco();
      }

      this.lValues.add(new Graph_Vertical_Data_Value_Population(nEconomy, this.iCivID));
   }

   public final void buildPopulationOfCivByNationalitiesData(int nCivID) {
      this.lValues.clear();
      long nPopulation = 0L;

      for (int i = 0; i < CFG.core.getCiv(nCivID).getNumOfProvs(); i++) {
         nPopulation += CFG.core.getProv(CFG.core.getCiv(nCivID).getProvID(i)).getPop().getPopulationOfCivID(this.iCivID);
      }

      this.lValues.add(new Graph_Vertical_Data_Value_Population(nPopulation, this.iCivID));
   }

   public final int getCivID() {
      return this.iCivID;
   }

   public final long getValue() {
      long tOut = 0L;

      for (int i = 0; i < this.lValues.size(); i++) {
         tOut += this.lValues.get(i).getValue();
      }

      return tOut;
   }

   public final boolean getInView() {
      return this.inView;
   }

   public final void setInView(boolean inView) {
      this.inView = inView;
   }

   public final void resetAnimation() {
      this.lTime = 0L;
   }

   public final int getValuesSize() {
      return this.lValues.size();
   }

   public final long getValue(int i) {
      return this.lValues.get(i).getValue();
   }

   public final int getValueDataTypeID(int i) {
      return this.lValues.get(i).getDataTypeID();
   }
}
