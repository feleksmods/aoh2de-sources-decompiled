package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Mountains.Mountain;
import age.of.civilizations2.jakowski.lukasz.MapA.Wonders.Wonder;
import age.of.civilizations2.jakowski.lukasz.Menus.ZRest.Menu_InGame_CivilizationView;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.NotSupplied.Message_ProvincesNotSupplied;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.NotSupplied.Message_ProvincesNotSupplied_LostControl;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.NotSupplied.Message_ProvincesNotSupplied_LostControl_EnemyLost;
import age.of.civilizations2.jakowski.lukasz.Messages.Province.NotSupplied.Message_ProvincesNotSupplied_Straves;
import age.of.civilizations2.jakowski.lukasz.Save.Province_Save_GD;
import age.of.civilizations2.jakowski.lukasz.Save.SaveGameManager;
import age.of.civilizations2.jakowski.lukasz.Z_Other.PNM;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap.Format;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Province {
   private int iProvinceID = 0;
   private int iPotential = 0;
   private int iDangerLevel = 0;
   private int iDangerLevel_WithArmy = 0;
   public int iProviBordersLandByLandSize = 0;
   public int iProviBordersLandBySeaSize = 0;
   public int iProvBordersSeaBySeaSize = 0;
   private int iCivRegionID = -1;
   public boolean wasCities = false;
   private int pointsSize;
   private int miX;
   private int miY;
   private int maX;
   private int maY;
   private int ceX;
   private int ceY;
   private int shiftX;
   private int shiftY;
   private String provinceName = "";
   private String sProvinceNameUpperCase = "";
   public int iProvinceNameLength_Minus1 = 0;
   private int iContinentID;
   private int iRegionID;
   private int iTerrainTypeID;
   private boolean seaProvince = false;
   private List<City> cities;
   private boolean drawCitiesInProv = false;
   private int citiesSize = 0;
   private List<Mountain> mountains;
   private List<Wonder> wonders;
   private int iWondersSize = 0;
   private Image provBG = null;
   private List<Short> pointsX = new ArrayList<>();
   private List<Short> pointsY = new ArrayList<>();
   private List<Province_ArmyBox> lProvince_ArmyBoxes = null;
   private boolean isBelowZeroPosX = false;
   private int iTranslateProvincePosX = 0;
   private boolean drawProvince = false;
   private Province_Port_Center provincePort = new Province_Port_Center(0, 0);
   public float incomeTaxation = 1.0F;
   public float incomeProduction = 1.0F;
   public float administrationCost = 0.0F;
   public float fPopulationGrowthRate;
   public Province_Save_GD provGD;
   private DrawArmyInProvince drawArmyInProv;
   public int freeValue = 0;
   private int fromCivID = -1;
   private long lColorTime = 0L;
   private boolean updateColorTime = false;
   public boolean viewBool = false;
   public boolean wasInProv = false;
   public List<Province_VolunteerArmySent> provinceVolunteerArmySent = new ArrayList<>();
   private byte iArmyWasRecruited = 0;
   private byte iNumOfNeighboringNeutralProvinces = 0;
   private boolean bordersWithEnemy = false;
   private float provinceStability = 1.0F;
   public List<Short> lNeighboringProvinces = new ArrayList<>();
   public List<Short> lNeighboringSeaProvinces = new ArrayList<>();
   private int iBasin = -1;
   public int neighboringProvincesSize;
   public int neighboringSeaProvincesSize;
   public List<ProvinceBorder> provinceBordersLandByLand = new ArrayList<>();
   public List<ProvinceBorder> provinceBordersLandBySea = new ArrayList<>();
   public List<ProvinceBorder> provinceBordersSeaBySea = new ArrayList<>();

   public final void drawProvinceBorder_PrintAMap(SpriteBatch oSB) {
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));

      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      for (int i = 0; i < this.iProviBordersLandBySeaSize; i++) {
         this.provinceBordersLandBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_PrintAMap_Classic(SpriteBatch oSB) {
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));

      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      for (int i = 0; i < this.iProviBordersLandBySeaSize; i++) {
         this.provinceBordersLandBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_CreateRandomGame(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getActiveProvID() != this.getProvID()
            && CFG.core.getActiveProvID() != this.provinceBordersLandByLand.get(i).getWithProvinceID()
            && CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() < 0) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line32, 0, this.iTranslateProvincePosX);
         } else {
            this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_CreateRandomGameWasteland(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
            || CFG.core.getActiveProvID() == this.getProvID()
            || CFG.core.getActiveProvID() == this.provinceBordersLandByLand.get(i).getWithProvinceID()) {
            this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(Color.WHITE);
   }

   public Province(int iProvinceID, Province_GameData2 nProvince_GameData) {
      this.iProvinceID = iProvinceID;
      this.provGD = new Province_Save_GD();
      this.provGD.pops = new Province_Population();

      for (int i = 0; i < nProvince_GameData.getNeighboringProvinces().size(); i++) {
         this.lNeighboringProvinces.add(nProvince_GameData.getNeighboringProvinces().get(i));
      }

      this.neighboringProvincesSize = this.lNeighboringProvinces.size();

      for (int i = 0; i < nProvince_GameData.getNeighboringSeaProvinces().size(); i++) {
         this.lNeighboringSeaProvinces.add(nProvince_GameData.getNeighboringSeaProvinces().get(i));
      }

      this.neighboringSeaProvincesSize = this.lNeighboringSeaProvinces.size();
      this.miX = this.maX = nProvince_GameData.getPointsX().get(0);
      this.miY = this.maY = nProvince_GameData.getPointsY().get(0);
      int i = 0;

      for (int iSize = nProvince_GameData.getPointsX().size(); i < iSize; i++) {
         this.pointsX.add(nProvince_GameData.getPointsX().get(i));
         this.pointsY.add(nProvince_GameData.getPointsY().get(i));
         if (this.miX > nProvince_GameData.getPointsX().get(i)) {
            this.miX = nProvince_GameData.getPointsX().get(i);
         }

         if (this.maX < nProvince_GameData.getPointsX().get(i)) {
            this.maX = nProvince_GameData.getPointsX().get(i);
         }

         if (this.miY > nProvince_GameData.getPointsY().get(i)) {
            this.miY = nProvince_GameData.getPointsY().get(i);
         }

         if (this.maY < nProvince_GameData.getPointsY().get(i)) {
            this.maY = nProvince_GameData.getPointsY().get(i);
         }
      }

      this.pointsX.add(nProvince_GameData.getPointsX().get(nProvince_GameData.getPointsX().size() - 1));
      this.pointsY.add(nProvince_GameData.getPointsY().get(nProvince_GameData.getPointsY().size() - 1));
      this.pointsSize = this.pointsX.size();
      this.ceX = (short)((this.miX + this.maX) / 2);
      this.ceY = (short)((this.miY + this.maY) / 2);
      this.isBelowZeroPosX = this.miX < 0;
      if (Core.MAX_BELOW_ZERO_POINT_X > this.miX) {
         Core.MAX_BELOW_ZERO_POINT_X = this.miX;
      }

      this.setLvlOfPort(nProvince_GameData.getLevelOfPort());
      if (nProvince_GameData.getLevelOfPort() < -1) {
         this.seaProvince = true;
      }

      if (nProvince_GameData.getProvinceBorder() != null) {
         this.provinceBordersLandByLand = new ArrayList<>();
         this.provinceBordersLandBySea = new ArrayList<>();
         this.provinceBordersSeaBySea = new ArrayList<>();

         for (int ix = 0; ix < nProvince_GameData.getProvinceBorder().size(); ix++) {
            if (this.provGD.iPort < -1) {
               this.provinceBordersSeaBySea
                  .add(
                     new ProvinceBorder(
                        nProvince_GameData.getProvinceBorder().get(ix).getWithProvinceID(),
                        nProvince_GameData.getProvinceBorder().get(ix).getPointsX(),
                        nProvince_GameData.getProvinceBorder().get(ix).getPointsY()
                     )
                  );
            } else {
               boolean bContinue = false;

               for (int j = 0; j < this.neighboringProvincesSize; j++) {
                  if (this.lNeighboringProvinces.get(j) == nProvince_GameData.getProvinceBorder().get(ix).getWithProvinceID()) {
                     this.provinceBordersLandByLand
                        .add(
                           new ProvinceBorder(
                              nProvince_GameData.getProvinceBorder().get(ix).getWithProvinceID(),
                              nProvince_GameData.getProvinceBorder().get(ix).getPointsX(),
                              nProvince_GameData.getProvinceBorder().get(ix).getPointsY()
                           )
                        );
                     bContinue = true;
                     break;
                  }
               }

               if (!bContinue) {
                  for (int j = 0; j < this.neighboringSeaProvincesSize; j++) {
                     if (this.lNeighboringSeaProvinces.get(j) == nProvince_GameData.getProvinceBorder().get(ix).getWithProvinceID()) {
                        this.provinceBordersLandBySea
                           .add(
                              new ProvinceBorder(
                                 nProvince_GameData.getProvinceBorder().get(ix).getWithProvinceID(),
                                 nProvince_GameData.getProvinceBorder().get(ix).getPointsX(),
                                 nProvince_GameData.getProvinceBorder().get(ix).getPointsY()
                              )
                           );
                        bContinue = true;
                        break;
                     }
                  }

                  if (bContinue) {
                  }
               }
            }
         }

         if (this.provinceBordersLandByLand.size() == 0) {
            this.provinceBordersLandByLand = null;
         } else {
            this.iProviBordersLandByLandSize = this.provinceBordersLandByLand.size();
         }

         if (this.provinceBordersLandBySea.size() == 0) {
            this.provinceBordersLandBySea = null;
         } else {
            this.iProviBordersLandBySeaSize = this.provinceBordersLandBySea.size();
         }

         if (this.provinceBordersSeaBySea.size() == 0) {
            this.provinceBordersSeaBySea = null;
         } else {
            this.iProvBordersSeaBySeaSize = this.provinceBordersSeaBySea.size();
         }
      }

      this.loadProvinceInfo(nProvince_GameData.provinceInfo);
      this.cities = new ArrayList<>();
      this.mountains = new ArrayList<>();
      this.wonders = new ArrayList<>();
      this.provincePort.iShiftX = (int)(
         (float)nProvince_GameData.iPort_ShiftX * CFG.map.getMpB().getMapSc3() / CFG.map.getMapDefaultScale(CFG.map.getActiveMapIDN())
      );
      this.provincePort.iShiftY = (int)(
         (float)nProvince_GameData.iPort_ShiftY * CFG.map.getMpB().getMapSc3() / CFG.map.getMapDefaultScale(CFG.map.getActiveMapIDN())
      );
      this.addCiv(0, 0);
   }

   public final int getBalance_LastTurn() {
      return (int)(this.incomeTaxation + this.incomeProduction - this.administrationCost);
   }

   public final void loadProvinceInfo() {
      try {
         FileHandle file = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "provinces/" + this.iProvinceID);
         Province_GameData2 nProvinceGameData2 = (Province_GameData2)CFG.deserialize(file.readBytes());
         this.loadProvinceInfo(nProvinceGameData2.provinceInfo);
         return;
      } catch (ClassCastException e) {
         CFG.exceptionStack(e);
      } catch (ClassNotFoundException e) {
         CFG.exceptionStack(e);
      } catch (IOException e) {
         CFG.exceptionStack(e);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      this.iContinentID = 1;
      this.fPopulationGrowthRate = 1.0F;
      if (this.getLvlOfPort() >= -1) {
         this.iTerrainTypeID = 1;
      } else {
         this.iTerrainTypeID = 0;
      }
   }

   public final int getCivRegionID() {
      return this.iCivRegionID;
   }

   public final void setCivRegionID(int iCivRegionID) {
      this.iCivRegionID = iCivRegionID;
   }

   public final void setTerrainTypeID(int iTerrainTypeID) {
      this.iTerrainTypeID = iTerrainTypeID;
   }

   public final int getTerrainTypeID() {
      return this.iTerrainTypeID;
   }

   public final float getGrowthRate_Pop() {
      return this.fPopulationGrowthRate;
   }

   public final float getGrowthRate_Pop_WithFarm() {
      return this.fPopulationGrowthRate
         + BuildingsManager.getFarm_GrowthRateBonus(this.getLvlOfFarm())
         + (this.provGD.wonderBuilt ? GameValues.gvWonder.GROWTH_RATE : 0.0F);
   }

   public final float getGrowthRate_NewColony() {
      return this.provGD.iNewColonyBonus
         * (
            GameValues.gvColonize.NEW_COLONY_GROWTH_RATE_BONUS_BASE
               + GameValues.gvColonize.NEW_COLONY_GROWTH_RATE_BONUS_PERC_OF_PROVINCE_GROWTH * this.getGrowthRate_Pop()
         );
   }

   public final float getGrowthRate_Pop_WithFarm_WithTerrain() {
      return Math.max(
         this.fPopulationGrowthRate
            + BuildingsManager.getFarm_GrowthRateBonus(this.getLvlOfFarm())
            + CFG.terrainTypesManager.getPopulationGrowth(this.getTerrainTypeID())
            + this.getGrowthRate_NewColony()
            + (this.provGD.wonderBuilt ? GameValues.gvWonder.GROWTH_RATE : 0.0F),
         0.02F
      );
   }

   public final void setGrowthRate_Population(float fPopulationGrowthRate) {
      this.fPopulationGrowthRate = fPopulationGrowthRate;
   }

   public final void buildProvinceBG(boolean overwriteExistingFiles) {
      int tempMapScaleBefore = CFG.map.getMapScale(CFG.map.getActiveMapIDN());
      FileHandle tempFileT = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "scales/" + "provinces/" + "Age_of_Civilizations");
      String tempT = tempFileT.readString();
      String[] tagsSPLITED = tempT.split(";");
      List<String> tempL = new ArrayList<>();

      for (int i = 0; i < tagsSPLITED.length; i++) {
         tempL.add(tagsSPLITED[i]);
      }

      boolean addStandardScale = true;
      boolean addScale1 = true;

      for (int i = 0; i < tempL.size(); i++) {
         if (Integer.parseInt(tempL.get(i)) == CFG.map.getMapScale(CFG.map.getActiveMapIDN())) {
            addStandardScale = false;
            break;
         }
      }

      for (int i = 0; i < tempL.size(); i++) {
         if (Integer.parseInt(tempL.get(i)) == 1) {
            addScale1 = false;
            break;
         }
      }

      if (addStandardScale) {
         tempL.add("" + CFG.map.getMapScale(CFG.map.getActiveMapIDN()));
      }

      if (addScale1 && CFG.map.getMapScale(CFG.map.getActiveMapIDN()) != 1) {
         tempL.add("1");
      }

      for (int i = 0; i < tempL.size(); i++) {
         CFG.map.setMapScale(CFG.map.getActiveMapIDN(), Integer.parseInt(tempL.get(i)));
         if (overwriteExistingFiles
            || !FileManager.loadFile(
                  "map/" + CFG.map.getFileActiveMapPath() + "data/" + "scales/" + "provinces/" + CFG.map.getMpB().getMapSc3() + "/" + this.iProvinceID
               )
               .exists()) {
            Pixmap pixmap = new Pixmap(
               this.maX * CFG.map.getMpB().getMapSc3() - this.miX * CFG.map.getMpB().getMapSc3(),
               this.maY * CFG.map.getMpB().getMapSc3() - this.miY * CFG.map.getMpB().getMapSc3(),
               Format.LuminanceAlpha
            );
            pixmap.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));

            for (int y = 0; y < pixmap.getHeight(); y++) {
               for (int x = 0; x < pixmap.getWidth(); x++) {
                  if (CFG.core.ptCS(this.iProvinceID, this.getMiX2() + x, this.getMiY4() + y)) {
                     boolean add = true;

                     for (int a = 0; a < this.getNeighProvincesSize(); a++) {
                        if (this.iProvinceID > this.getNeighProvinces(a) && CFG.core.ptCS(this.getNeighProvinces(a), this.getMiX2() + x, this.getMiY4() + y)) {
                           add = false;
                        }
                     }

                     if (add) {
                        pixmap.drawPixel(x, y);
                     }
                  } else {
                     boolean add = false;
                     boolean check = false;
                     if (CFG.core.ptCS(this.iProvinceID, this.getMiX2() + x + 1, this.getMiY4() + y)) {
                        check = true;
                     }

                     if (CFG.core.ptCS(this.iProvinceID, this.getMiX2() + x, this.getMiY4() + y + 1)) {
                        check = true;
                     }

                     if (CFG.core.ptCS(this.iProvinceID, this.getMiX2() + x - 1, this.getMiY4() + y)) {
                        check = true;
                     }

                     if (CFG.core.ptCS(this.iProvinceID, this.getMiX2() + x, this.getMiY4() + y - 1)) {
                        check = true;
                     }

                     if (check) {
                        boolean edn = false;

                        for (int a = 0; a < this.getNeighProvincesSize(); a++) {
                           if (CFG.core.ptCS(this.getNeighProvinces(a), this.getMiX2() + x, this.getMiY4() + y)) {
                              edn = true;
                              break;
                           }
                        }

                        if (!edn) {
                           for (int a = 0; a < this.getNeighProvincesSize(); a++) {
                              if (this.iProvinceID > this.getNeighProvinces(a)) {
                                 if (CFG.core.ptCS(this.getNeighProvinces(a), this.getMiX2() + x + 1, this.getMiY4() + y)) {
                                    add = true;
                                 } else if (CFG.core.ptCS(this.getNeighProvinces(a), this.getMiX2() + x, this.getMiY4() + y + 1)) {
                                    add = true;
                                 } else if (CFG.core.ptCS(this.getNeighProvinces(a), this.getMiX2() + x - 1, this.getMiY4() + y)) {
                                    add = true;
                                 } else if (CFG.core.ptCS(this.getNeighProvinces(a), this.getMiX2() + x, this.getMiY4() + y - 1)) {
                                    add = true;
                                 }
                              }
                           }

                           if (add) {
                              pixmap.drawPixel(x, y);
                           }
                        }
                     }
                  }
               }
            }

            PixmapIO.writeCIM(
               FileManager.getSaveType(
                  "map/" + CFG.map.getFileActiveMapPath() + "data/" + "scales/" + "provinces/" + Integer.parseInt(tempL.get(i)) + "/" + this.iProvinceID
               ),
               pixmap
            );
            pixmap.dispose();
            CFG.toastM.addM("-- PROVINCE DATA GENERATED " + this.iProvinceID + " --");
         }
      }

      CFG.map.setMapScale(CFG.map.getActiveMapIDN(), tempMapScaleBefore);
   }

   public final void updateProvincePort(int nX, int nY) {
      this.provincePort = new Province_Port_Center(nX, nY);
   }

   public final void setProvColor_FoG_Discovery(SpriteBatch oSB) {
      try {
         if (!CFG.getMetProv(this.getProvID())) {
            oSB.setColor(
               new Color(
                  CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getR(),
                  CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getG(),
                  CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getB(),
                  CFG.settingsGD.COLOR_PROVINCE_DISCOVERY_ALPHA
               )
            );
         } else {
            this.setProvColor(oSB);
         }
      } catch (NullPointerException ex) {
         this.setProvColor(oSB);
      } catch (Exception ex) {
         oSB.setColor(1.0F, 1.0F, 1.0F, 0.0F);
      }
   }

   public final void setProvColor(SpriteBatch oSB) {
      try {
         if (this.fromCivID >= 0 && this.getCivId() > 0) {
            if (this.updateColorTime) {
               this.lColorTime = System.currentTimeMillis();
               this.updateColorTime = false;
            }

            int tempStepID = Math.min(
               (int)(System.currentTimeMillis() - this.lColorTime), GameValues.gvProvinceAnimation.PROVINCE_ANIMATION_OWNER_COLOR_INTERVAL
            );
            if (this.fromCivID == 0) {
               oSB.setColor(
                  CFG.core.getCiv(this.getCivId()).getR() / 255.0F,
                  CFG.core.getCiv(this.getCivId()).getG() / 255.0F,
                  CFG.core.getCiv(this.getCivId()).getB() / 255.0F,
                  CFG.getColorStep(25, CFG.settingsGD.PROV_ALPHA, tempStepID, GameValues.gvProvinceAnimation.PROVINCE_ANIMATION_OWNER_COLOR_INTERVAL)
               );
            } else {
               oSB.setColor(
                  CFG.getColorStep(
                     CFG.core.getCiv(this.fromCivID).getR(),
                     CFG.core.getCiv(this.getCivId()).getR(),
                     tempStepID,
                     GameValues.gvProvinceAnimation.PROVINCE_ANIMATION_OWNER_COLOR_INTERVAL
                  ),
                  CFG.getColorStep(
                     CFG.core.getCiv(this.fromCivID).getG(),
                     CFG.core.getCiv(this.getCivId()).getG(),
                     tempStepID,
                     GameValues.gvProvinceAnimation.PROVINCE_ANIMATION_OWNER_COLOR_INTERVAL
                  ),
                  CFG.getColorStep(
                     CFG.core.getCiv(this.fromCivID).getB(),
                     CFG.core.getCiv(this.getCivId()).getB(),
                     tempStepID,
                     GameValues.gvProvinceAnimation.PROVINCE_ANIMATION_OWNER_COLOR_INTERVAL
                  ),
                  CFG.settingsGD.PROV_ALPHA / 255.0F
               );
            }

            if (this.lColorTime + GameValues.gvProvinceAnimation.PROVINCE_ANIMATION_OWNER_COLOR_INTERVAL <= System.currentTimeMillis()) {
               this.fromCivID = -1;
            }
         } else {
            this.setCivilizationProvinceColor(oSB, this.getCivId());
         }
      } catch (Exception ex) {
         oSB.setColor(1.0F, 1.0F, 1.0F, 0.0F);
      }
   }

   public final void drawProv_ActiveProv(SpriteBatch oSB) {
      if (this.iContinentID == CFG.map.getMapContinents().getOceanContinentID()) {
         this.provBG
            .drawO(
               oSB,
               this.iTranslateProvincePosX + this.miX + this.miX * CFG.map.getMpB().getMapSc3() - this.miX,
               CFG.map.getMpC().getPY()
                  + this.miY
                  + this.miY * CFG.map.getMpB().getMapSc3()
                  - this.miY
                  + this.provBG.getHeight() * CFG.map.getMpB().getMapSc3()
                  - this.provBG.getHeight(),
               (float)CFG.map.getMpB().getMapSc3()
            );
      } else {
         this.drawLandProv(oSB);
      }
   }

   public final void drawLandProv(SpriteBatch oSB) {
      this.provBG
         .draw(
            oSB,
            this.iTranslateProvincePosX + this.miX * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpC().getPY() + this.miY * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpB().getMapExtraScale()
         );
   }

   public final void drawOccupiedProv(SpriteBatch oSB) {
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, CFG.settingsGD.OCCUPIED_PROV_ALPHA / 255.0F));
      AoCGame.shaderAlpha3
         .setUniformf(
            "u_maskScale",
            CFG.settingsGD.OCCUPIED_STRIPES_SIZE
               * Math.max(
                  (float)this.provBG.getWidth() / IMGManager.getIMG(Images.patternReversed).getWidth(),
                  (float)this.provBG.getHeight() / IMGManager.getIMG(Images.patternReversed).getHeight()
               )
         );
      this.provBG.getTexture().bind(1);
      Gdx.gl.glActiveTexture(33984);
      IMGManager.getIMG(Images.patternExtraAlpha)
         .draw3(
            oSB,
            this.iTranslateProvincePosX + this.miX * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpC().getPY() + this.miY * CFG.map.getMpB().getMapSc3() - IMGManager.getIMG(Images.patternExtraAlpha).getHeight(),
            (int)(this.provBG.getWidth() * CFG.map.getMpB().getMapExtraScale()),
            (int)(this.provBG.getHeight() * CFG.map.getMpB().getMapExtraScale())
         );
      oSB.flush();
   }

   public final void drawOccupiedProv2(SpriteBatch oSB) {
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, CFG.settingsGD.OCCUPIED_PROV_ALPHA * 2 / 255.0F));
      AoCGame.shaderAlpha3
         .setUniformf(
            "u_maskScale",
            CFG.settingsGD.OCCUPIED_STRIPES_SIZE
               * Math.max(
                  (float)this.provBG.getWidth() / IMGManager.getIMG(Images.patternReversed).getWidth(),
                  (float)this.provBG.getHeight() / IMGManager.getIMG(Images.patternReversed).getHeight()
               )
         );
      this.provBG.getTexture().bind(1);
      Gdx.gl.glActiveTexture(33984);
      IMGManager.getIMG(Images.patternExtraAlpha)
         .draw3(
            oSB,
            this.iTranslateProvincePosX + this.miX * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpC().getPY() + this.miY * CFG.map.getMpB().getMapSc3() - IMGManager.getIMG(Images.patternExtraAlpha).getHeight(),
            (int)(this.provBG.getWidth() * CFG.map.getMpB().getMapExtraScale()),
            (int)(this.provBG.getHeight() * CFG.map.getMpB().getMapExtraScale())
         );
      oSB.flush();
   }

   public final void drawWastelandProv(SpriteBatch oSB) {
      oSB.setColor(this.getWastelandColor(CFG.settingsGD.PROVINCE_ALPHA_WASTELAND));
      this.provBG
         .draw(
            oSB,
            this.iTranslateProvincePosX + this.miX * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpC().getPY() + this.miY * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpB().getMapExtraScale()
         );
   }

   public final void drawWastelandProv_PeaceTreaty(SpriteBatch oSB) {
      oSB.setColor(this.getWastelandColor(CFG.settingsGD.PROVINCE_ALPHA_WASTELAND * 0.25F));
      this.provBG
         .draw(
            oSB,
            this.iTranslateProvincePosX + this.miX * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpC().getPY() + this.miY * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpB().getMapExtraScale()
         );
   }

   public final void drawWastelandProv(SpriteBatch oSB, float nAlpha) {
      oSB.setColor(this.getWastelandColor(nAlpha));
      this.provBG
         .draw(
            oSB,
            this.iTranslateProvincePosX + this.miX * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpC().getPY() + this.miY * CFG.map.getMpB().getMapSc3(),
            CFG.map.getMpB().getMapExtraScale()
         );
   }

   public final void drawProvFlag(SpriteBatch oSB) {
      if (this.getDrawProv()) {
         oSB.setShader(AoCGame.shaderAlpha4);
         this.provBG.getTexture().bind(2);
         CFG.core.getCiv(this.getCivId()).getFlagC().getTexture().bind(1);
         Gdx.gl.glActiveTexture(33984);
         this.drawLandProv(oSB);
         oSB.setShader(AoCGame.shaderDef);
      }
   }

   public final void drawProvFlag_CreateRandomGame(SpriteBatch oSB, int nPlayerID) {
      if (this.getDrawProv()) {
         oSB.setShader(AoCGame.shaderAlpha4);
         this.provBG.getTexture().bind(2);
         CFG.randomGameManager.getPlayer(nPlayerID).getFlag().getTexture().bind(1);
         Gdx.gl.glActiveTexture(33984);
         this.drawLandProv(oSB);
         oSB.setShader(AoCGame.shaderDef);
      }
   }

   public final void drawProvinceInfo(SpriteBatch oSB, float nScale) {
      this.drawProvincePort(oSB, nScale);
   }

   public final void drawProvincePort(SpriteBatch oSB, float nScale) {
      if (this.getLvlOfPort() > 0) {
         this.provincePort
            .draw(oSB, (int)((this.getCeX() + this.getTranslateProvPosX()) * nScale), (int)((this.getCeY() + CFG.map.getMpC().getPY()) * nScale), nScale);
      }
   }

   public final void drawProvinceBorderTimeline(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.timelapseManager
            .timelineOwners
            .get(this.getProvID())
            .equals(CFG.timelapseManager.timelineOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()))) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, this.provinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorderTimeline_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.timelapseManager
            .timelineOwners
            .get(this.getProvID())
            .equals(CFG.timelapseManager.timelineOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()))) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, this.provinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_Timeline_Only_CivilizationBorder(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (!CFG.timelapseManager
            .timelineOwners
            .get(this.getProvID())
            .equals(CFG.timelapseManager.timelineOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()))) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_Timeline_Only_CivilizationBorder_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (!CFG.timelapseManager
            .timelineOwners
            .get(this.getProvID())
            .equals(CFG.timelapseManager.timelineOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()))) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
            == CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, this.provinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
            == CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, this.provinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_Only_CivilizationBorder(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
            != CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_Only_CivilizationBorder_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
            != CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_FogOfWarDiscovery(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
               == CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
               oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
               this.provinceBordersLandByLand
                  .get(i)
                  .drawDashedBorder(oSB, this.provinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
            } else {
               oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
               this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
         } else if (this.getWastelandLvl() >= 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() >= 0) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         } else if (!CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_FogOfWarDiscovery_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
               == CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
               oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
               this.provinceBordersLandByLand
                  .get(i)
                  .drawDashedBorder(oSB, this.provinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
            } else {
               oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
               this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
            }
         } else if (this.getWastelandLvl() >= 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() >= 0) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         } else if (!CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_FogOfWarDiscovery_Only_CivilizationBorder(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
               != CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
               oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
               this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
         } else if (this.getWastelandLvl() >= 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() >= 0) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         } else if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void updateFogOfWar(int nPlayerID) {
      try {
         boolean bProvinceView = false;
         if (this.getSeaProv()) {
            if (CFG.core.haveArmy_FogOfWarCheck(this.getProvID(), CFG.core.getPlayer(nPlayerID).getCivId())) {
               bProvinceView = true;

               for (int j = 0; j < this.getNeighProvincesSize(); j++) {
                  if (CFG.core.getProv(this.getNeighProvinces(j)).getSeaProv()) {
                     CFG.core.getPlayer(nPlayerID).setFogOfWar(this.getNeighProvinces(j), true);
                  }

                  CFG.core.getPlayer(nPlayerID).setMetProv(this.getNeighProvinces(j), true);
                  CFG.core.getProv(this.getNeighProvinces(j)).updateProvinceBorder();

                  for (int k = 0; k < CFG.core.getProv(this.getNeighProvinces(j)).getNeighProvincesSize(); k++) {
                     CFG.core.getPlayer(nPlayerID).setMetProv(CFG.core.getProv(this.getNeighProvinces(j)).getNeighProvinces(k), true);
                     CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(j)).getNeighProvinces(k)).updateProvinceBorder();

                     for (int o = 0; o < CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(j)).getNeighProvinces(k)).getCivsSize(); o++) {
                        CFG.core
                           .getPlayer(nPlayerID)
                           .setMetCiv(CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(j)).getNeighProvinces(k)).getCivId(o), true);
                     }
                  }
               }
            }

            if (!bProvinceView) {
               for (int i = 0; i < this.getNeighProvincesSize(); i++) {
                  if (CFG.core.getProv(this.getNeighProvinces(i)).getSeaProv()) {
                     boolean nState = CFG.core.haveArmy_FogOfWarCheck(this.getNeighProvinces(i), CFG.core.getPlayer(nPlayerID).getCivId());

                     for (int j = 0; j < CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvincesSize(); j++) {
                        if (CFG.core
                           .haveArmy_FogOfWarCheck(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(j), CFG.core.getPlayer(nPlayerID).getCivId())) {
                           nState = true;
                           break;
                        }
                     }

                     CFG.core.getPlayer(nPlayerID).setFogOfWar_ExtraCheck(this.getNeighProvinces(i), nState);
                  }
               }
            }
         } else {
            for (int i = 0; i < this.getNeighProvincesSize(); i++) {
               boolean nState = false;
               if (CFG.core.getPlayer(nPlayerID).getCivId() != CFG.core.getProv(this.getNeighProvinces(i)).getCivId()
                  && CFG.core.getPlayer(nPlayerID).getCivId() != CFG.core.getCiv(CFG.core.getProv(this.getNeighProvinces(i)).getCivId()).getPuppetOfCiv()
                  && CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getPuppetOfCiv() != CFG.core.getProv(this.getNeighProvinces(i)).getCivId()
                  && (
                     CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() <= 0
                        || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance()
                           != CFG.core.getCiv(CFG.core.getProv(this.getNeighProvinces(i)).getCivId()).getAlliance()
                  )
                  && !CFG.core.haveArmy_FogOfWarCheck(this.getNeighProvinces(i), CFG.core.getPlayer(nPlayerID).getCivId())) {
                  for (int j = 0; j < CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvincesSize(); j++) {
                     if (CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(j)).getLvlOfWatchTower() > 0
                        && CFG.core.getProv(this.getNeighProvinces(i)).getLvlOfFort() < 1
                        && (
                           CFG.core.getPlayer(nPlayerID).getCivId()
                                 == CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(j)).getCivId()
                              || CFG.core.getPlayer(nPlayerID).getCivId()
                                 == CFG.core
                                    .getCiv(CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(j)).getCivId())
                                    .getPuppetOfCiv()
                              || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getPuppetOfCiv()
                                 == CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(j)).getCivId()
                              || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() > 0
                                 && CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance()
                                    == CFG.core
                                       .getCiv(CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(j)).getCivId())
                                       .getAlliance()
                              || CFG.core
                                 .haveArmy_FogOfWarCheck(
                                    CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(j), CFG.core.getPlayer(nPlayerID).getCivId()
                                 )
                        )) {
                        nState = true;
                        break;
                     }
                  }
               } else {
                  if (CFG.core.getProv(this.getNeighProvinces(i)).getLvlOfWatchTower() > 0 && this.getLvlOfFort() < 1) {
                     bProvinceView = true;
                  }

                  nState = true;
               }

               if (CFG.core.getPlayer(nPlayerID).getFog(this.getNeighProvinces(i)) != nState) {
                  CFG.core.getPlayer(nPlayerID).setFogOfWar_ExtraCheck(this.getNeighProvinces(i), nState);
                  if (nPlayerID == CFG.PLAYER_TURN_ID) {
                     CFG.core.getProv(this.getNeighProvinces(i)).updateDrawArmyInProv();
                  }
               }
            }

            for (int i = 0; i < this.getNeighSeaProvincesSize(); i++) {
               boolean nState = false;
               if (CFG.core.getPlayer(nPlayerID).getCivId() != this.getCivId()
                  && CFG.core.getPlayer(nPlayerID).getCivId() != CFG.core.getCiv(this.getCivId()).getPuppetOfCiv()
                  && CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getPuppetOfCiv() != this.getCivId()
                  && (
                     CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() <= 0
                        || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() != CFG.core.getCiv(this.getCivId()).getAlliance()
                  )) {
                  for (int j = 0; j < CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvincesSize(); j++) {
                     if (CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getSeaProv()) {
                        for (int k = 0; k < CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivsSize(); k++) {
                           if (CFG.core.getPlayer(nPlayerID).getCivId()
                                 == CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivId(k)
                              || CFG.core.getPlayer(nPlayerID).getCivId()
                                 == CFG.core
                                    .getCiv(CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivId(k))
                                    .getPuppetOfCiv()
                              || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getPuppetOfCiv()
                                 == CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivId(k)
                              || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() > 0
                                 && CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance()
                                    == CFG.core
                                       .getCiv(CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivId(k))
                                       .getAlliance()) {
                              nState = true;
                              j = CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvincesSize();
                              break;
                           }
                        }
                     } else if (CFG.core.getPlayer(nPlayerID).getCivId()
                           == CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivId()
                        || CFG.core.getPlayer(nPlayerID).getCivId()
                           == CFG.core
                              .getCiv(CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivId())
                              .getPuppetOfCiv()
                        || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getPuppetOfCiv()
                           == CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivId()
                        || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() > 0
                           && CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance()
                              == CFG.core
                                 .getCiv(CFG.core.getProv(CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvinces(j)).getCivId())
                                 .getAlliance()) {
                        nState = true;
                        j = CFG.core.getProv(this.getNeighSeaProvinces(i)).getNeighProvincesSize();
                        break;
                     }
                  }
               } else {
                  nState = true;
               }

               if (CFG.core.getPlayer(nPlayerID).getFog(this.getNeighSeaProvinces(i)) != nState) {
                  CFG.core.getPlayer(nPlayerID).setFogOfWar_ExtraCheck(this.getNeighSeaProvinces(i), nState);
                  if (nPlayerID == CFG.PLAYER_TURN_ID) {
                     CFG.core.getProv(this.getNeighSeaProvinces(i)).updateDrawArmyInProv();
                  }
               }
            }
         }

         bProvinceView = bProvinceView
            || CFG.core.getPlayer(nPlayerID).getCivId() == this.getCivId()
            || CFG.core.getPlayer(nPlayerID).getCivId() == CFG.core.getCiv(this.getCivId()).getPuppetOfCiv()
            || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getPuppetOfCiv() == this.getCivId()
            || CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() > 0
               && CFG.core.getCiv(CFG.core.getPlayer(nPlayerID).getCivId()).getAlliance() == CFG.core.getCiv(this.getCivId()).getAlliance()
            || CFG.core.haveArmy_FogOfWarCheck(this.getProvID(), CFG.core.getPlayer(nPlayerID).getCivId());
         CFG.core.getPlayer(nPlayerID).setFogOfWar_ExtraCheck(this.getProvID(), bProvinceView);
         if (bProvinceView) {
            for (int i = 0; i < this.getNeighProvincesSize(); i++) {
               CFG.core.getPlayer(nPlayerID).setMetProv(this.getNeighProvinces(i), true);
               CFG.core.getProv(this.getNeighProvinces(i)).updateProvinceBorder();

               for (int k = 0; k < CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvincesSize(); k++) {
                  CFG.core.getPlayer(nPlayerID).setMetProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(k), true);
                  CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(k)).updateProvinceBorder();

                  for (int o = 0; o < CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(k)).getCivsSize(); o++) {
                     CFG.core
                        .getPlayer(nPlayerID)
                        .setMetCiv(CFG.core.getProv(CFG.core.getProv(this.getNeighProvinces(i)).getNeighProvinces(k)).getCivId(o), true);
                  }
               }

               for (int k = 0; k < CFG.core.getProv(this.getNeighProvinces(i)).getCivsSize(); k++) {
                  CFG.core.getPlayer(nPlayerID).setMetCiv(CFG.core.getProv(this.getNeighProvinces(i)).getCivId(k), true);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_FogOfWarDiscovery_Only_CivilizationBorder_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
               != CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
               oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
               this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
            }
         } else if (this.getWastelandLvl() >= 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() >= 0) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         } else if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_Wasteland(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.getWastelandLvl() < 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() < 0) {
            if (this.getWastelandLvl() >= 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() >= 0) {
               oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
               this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            } else if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
               == CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
               oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
               this.provinceBordersLandByLand
                  .get(i)
                  .drawDashedBorder(oSB, this.provinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
            } else {
               oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
               this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
         }
      }
   }

   public final void drawProvinceBorder_PeaceTreaty_Wasteland_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.getWastelandLvl() < 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() < 0) {
            if (this.getWastelandLvl() >= 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getWastelandLvl() >= 0) {
               oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
               this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
            } else if (CFG.peaceTreatyData.drawProvOwners.get(this.getProvID()).iCivID
               == CFG.peaceTreatyData.drawProvOwners.get(this.provinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
               oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
               this.provinceBordersLandByLand
                  .get(i)
                  .drawDashedBorder(oSB, this.provinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
            } else {
               oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
               this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
            }
         }
      }
   }

   public final void drawProvinBorder(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
      }
   }

   public final void drawProvinceBorder_OnlyCivilizationBorder(SpriteBatch oSB) {
      if (CFG.getIsDesktop()) {
         if (CFG.map.getMpS().getCurrSc() > GameValues.gvProvinceBorder.PROVINCE_BORDER_STOP_DRAWING) {
            for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
               if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
                  this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
               }
            }
         }
      } else if (CFG.map.getMpS().getCurrSc() > GameValues.gvProvinceBorder.PROVINCE_BORDER_STOP_DRAWING_MOBILE) {
         for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
            if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
               this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
            }
         }
      }
   }

   public final void drawProvinceBorder_OnlyCivilizationBorder_Capitals(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
            || this.isCapital()
            || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).isCapital()
            || CFG.core.getActiveProvID() == this.getProvID()
            || CFG.core.getActiveProvID() == this.provinceBordersLandByLand.get(i).getWithProvinceID()) {
            this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
         } else if (this.getCivId() == 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getCivId() == 0) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_OnlyCivilizationBorder_Capitals_FogOfWarDiscoveryWasteland(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
            || this.isCapital()
            || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).isCapital()
            || CFG.core.getActiveProvID() == this.getProvID()
            || CFG.core.getActiveProvID() == this.provinceBordersLandByLand.get(i).getWithProvinceID()) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
         } else if (this.getCivId() == 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getCivId() == 0) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_OnlyCivilizationBorder_Capitals_FogOfWarDiscovery(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
               || this.isCapital()
               || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).isCapital()
               || CFG.core.getActiveProvID() == this.getProvID()
               || CFG.core.getActiveProvID() == this.provinceBordersLandByLand.get(i).getWithProvinceID()) {
               this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
            } else if (this.getCivId() == 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getCivId() == 0) {
               oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
               this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
            }
         } else if (!CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_OnlyCivilizationBorder_Capitals_FogOfWarDiscovery_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
               || this.isCapital()
               || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).isCapital()
               || CFG.core.getActiveProvID() == this.getProvID()
               || CFG.core.getActiveProvID() == this.provinceBordersLandByLand.get(i).getWithProvinceID()) {
               this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
            } else if (this.getCivId() == 0 || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getCivId() == 0) {
               oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
               this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
            }
         } else if (!CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
            this.provinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line33, 0, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
         }
      }
   }

   public final void drawProvinceBorder_TerrainMode(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.iTerrainTypeID == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getTerrainTypeID()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_TerrainMode_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.iTerrainTypeID == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getTerrainTypeID()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_ContinentMode(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.getContinent() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_ContinentMode_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.getContinent() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_ContinentMode_FogOfWarDiscovery(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())
            && this.getContinent() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else if (!CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_ContinentMode_FogOfWarDiscovery_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())
            && this.getContinent() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else if (!CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_RegionMode(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.getRegion() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_RegionMode_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.getRegion() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_RegionMode_FogOfWarDiscovery(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())
            && this.getRegion() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else if (!CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_RegionMode_FogOfWarDiscovery_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())
            && this.getRegion() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else if (!CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.provinceBordersLandByLand.get(i).getWithProvinceID())) {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
            this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void addProvBorder(int withProvinceID, List<Short> nPointsX, List<Short> nPointsY) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (withProvinceID == this.provinceBordersLandByLand.get(i).getWithProvinceID()) {
            return;
         }
      }

      for (int i = 0; i < this.iProviBordersLandBySeaSize; i++) {
         if (withProvinceID == this.provinceBordersLandBySea.get(i).getWithProvinceID()) {
            return;
         }
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         if (withProvinceID == this.provinceBordersSeaBySea.get(i).getWithProvinceID()) {
            return;
         }
      }

      if (this.provinceBordersLandByLand == null) {
         this.provinceBordersLandByLand = new ArrayList<>();
      }

      this.provinceBordersLandByLand.add(new ProvinceBorder(withProvinceID, nPointsX, nPointsY));
      this.iProviBordersLandByLandSize = this.provinceBordersLandByLand.size();
      this.provinceBordersLandByLand.get(this.iProviBordersLandByLandSize - 1).updateDrawProvinceBorder(this.getProvID());
   }

   public final void removeProvBorder(int withProvinceID) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (withProvinceID == this.provinceBordersLandByLand.get(i).getWithProvinceID()) {
            this.provinceBordersLandByLand.remove(i);
            this.iProviBordersLandByLandSize = this.provinceBordersLandByLand.size();
            return;
         }
      }

      for (int i = 0; i < this.iProviBordersLandBySeaSize; i++) {
         if (withProvinceID == this.provinceBordersLandBySea.get(i).getWithProvinceID()) {
            this.provinceBordersLandBySea.remove(i);
            this.iProviBordersLandBySeaSize = this.provinceBordersLandBySea.size();
            return;
         }
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         if (withProvinceID == this.provinceBordersSeaBySea.get(i).getWithProvinceID()) {
            this.provinceBordersSeaBySea.remove(i);
            this.iProvBordersSeaBySeaSize = this.provinceBordersSeaBySea.size();
            return;
         }
      }
   }

   public final ProvinceBorder getProvBordersLandBySea(int withProvinceID) {
      for (int i = 0; i < this.iProviBordersLandBySeaSize; i++) {
         if (withProvinceID == this.provinceBordersLandBySea.get(i).getWithProvinceID()) {
            return this.provinceBordersLandBySea.get(i);
         }
      }

      return new ProvinceBorder(0, new ArrayList<>(), new ArrayList<>());
   }

   public final int getProvinceBordersLandBySea_ID(int withProvinceID) {
      for (int i = 0; i < this.iProviBordersLandBySeaSize; i++) {
         if (withProvinceID == this.provinceBordersLandBySea.get(i).getWithProvinceID()) {
            return i;
         }
      }

      return -1;
   }

   public final List<ProvinceBorder> getProvBordersSeaBySea() {
      return this.provinceBordersSeaBySea;
   }

   public final void drawProvinceBorder_ContinentModeWasteland(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
            if (this.getContinent() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
               oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
               this.provinceBordersLandByLand
                  .get(i)
                  .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
            } else {
               oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
               this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
            }
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_ContinentModeWasteland_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
            if (this.getContinent() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
               oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
               this.provinceBordersLandByLand
                  .get(i)
                  .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
            } else {
               oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
               this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
            }
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_RegionModeWasteland(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
            if (this.getRegion() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
               oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
               this.provinceBordersLandByLand
                  .get(i)
                  .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
            } else {
               oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
               this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
            }
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_RegionModeWasteland_Classic(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
            if (this.getRegion() == CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
               oSB.setColor(0.04F, 0.04F, 0.04F, 0.39215687F);
               this.provinceBordersLandByLand
                  .get(i)
                  .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
            } else {
               oSB.setColor(0.0F, 0.0F, 0.0F, 0.55F);
               this.provinceBordersLandByLand.get(i).drawStraightBorder_PercWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0F, this.iTranslateProvincePosX);
            }
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_Classic(oSB, this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorderInStartGame(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
            oSB.setColor(0.0F, 0.0F, 0.0F, 1.0F);
            this.provinceBordersLandByLand
               .get(i)
               .drawStraightBorder_PercWidth(oSB, CFG.startTheGameData.getStraightLinePercentage(), this.iTranslateProvincePosX);
         } else {
            oSB.setColor(0.04F, 0.04F, 0.04F, 0.627451F);
            this.provinceBordersLandByLand
               .get(i)
               .drawDashedBorder_PercentageWidth(oSB, Images.line32, 0, CFG.startTheGameData.getDashedLinePercentage(), this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(0.94F, 0.94F, 0.95F, 0.07F);

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawStraightBorder_PercWidth(oSB, CFG.startTheGameData.getStraightLinePercentage(), this.iTranslateProvincePosX);
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorderInStartGame_Wasteland(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
            oSB.setColor(0.0F, 0.0F, 0.0F, 1.0F);
            this.provinceBordersLandByLand
               .get(i)
               .drawStraightBorder_PercWidth(oSB, CFG.startTheGameData.getStraightLinePercentage(), this.iTranslateProvincePosX);
         }
      }

      oSB.setColor(Color.WHITE);
   }

   public final void drawProvinceBorder_NextPlayerTurn(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
            || this.getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
            || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
            this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
         }
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
      }
   }

   public final void drawProvinceBorder_CivilizationView(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
            || this.getCivId() != Menu_InGame_CivilizationView.iCivID
            || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getCivId() != Menu_InGame_CivilizationView.iCivID) {
            this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
         }
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
      }
   }

   public final void drawProvinceBorder_LoadAI_RTO(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
            || !CFG.core.getCiv(this.getCivId()).getIsPlayer()
            || !CFG.core.getCiv(CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getCivId()).getIsPlayer()) {
            this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
         }
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
      }
   }

   public final void drawProvinceBorder_LoadAI_RTO_FogOfWarDiscovery(SpriteBatch oSB) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (this.provinceBordersLandByLand.get(i).getIsCivilizationBorder()
            || this.getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
            || CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
            this.provinceBordersLandByLand.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
         }
      }

      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         this.provinceBordersSeaBySea.get(i).drawProvBorder.drawPB(oSB, this.iTranslateProvincePosX);
      }
   }

   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) {
      this.setCivilizationProvinceColor(oSB, this.provGD.armiesC.get(0).getCivID(), nAlpha / 255.0F);
      this.provBG
         .drawO(
            oSB,
            nPosX + this.miX + (int)Math.floor(this.miX * scale * CFG.map.getMpB().getMapSc3()) - this.miX,
            nPosY
               + this.miY
               + (int)Math.floor(this.miY * scale * CFG.map.getMpB().getMapSc3())
               - this.miY
               + (int)(this.provBG.getHeight() * scale * CFG.map.getMpB().getMapExtraScale())
               - this.provBG.getHeight(),
            scale * CFG.map.getMpB().getMapExtraScale()
         );
   }

   public final void draw_FogOfWarDiscovery(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) {
      try {
         if (CFG.getMetProv(this.getProvID())) {
            this.setCivilizationProvinceColor(oSB, this.provGD.armiesC.get(0).getCivID(), nAlpha / 255.0F);
            this.provBG
               .drawO(
                  oSB,
                  nPosX + this.miX + (int)Math.floor(this.miX * scale * CFG.map.getMpB().getMapSc3()) - this.miX,
                  nPosY
                     + this.miY
                     + (int)Math.floor(this.miY * scale * CFG.map.getMpB().getMapSc3())
                     - this.miY
                     + (int)(this.provBG.getHeight() * scale * CFG.map.getMpB().getMapExtraScale())
                     - this.provBG.getHeight(),
                  scale * CFG.map.getMpB().getMapExtraScale()
               );
         }
      } catch (NullPointerException ex) {
         this.draw(oSB, nPosX, nPosY, scale, nAlpha);
      }
   }

   public final void drawWasteland(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) {
      oSB.setColor(this.getWastelandColor(nAlpha / 255.0F));
      this.provBG
         .drawO(
            oSB,
            nPosX + this.miX + (int)Math.floor(this.miX * scale * CFG.map.getMpB().getMapSc3()) - this.miX,
            nPosY
               + this.miY
               + (int)Math.floor(this.miY * scale * CFG.map.getMpB().getMapSc3())
               - this.miY
               + (int)(this.provBG.getHeight() * scale * CFG.map.getMpB().getMapExtraScale())
               - this.provBG.getHeight(),
            scale * CFG.map.getMpB().getMapExtraScale()
         );
   }

   private final Color getWastelandColor(float fAlpha) {
      return new Color(
         CFG.settingsGD.COLOR_PROVINCE_BG_WASTELAND.getR() - 0.0627F * this.getWastelandLvl(),
         CFG.settingsGD.COLOR_PROVINCE_BG_WASTELAND.getG() - 0.0529F * this.getWastelandLvl(),
         CFG.settingsGD.COLOR_PROVINCE_BG_WASTELAND.getB() - 0.0443F * this.getWastelandLvl(),
         fAlpha
      );
   }

   public final void setCivilizationProvinceColor(SpriteBatch oSB, int nCivID) {
      this.setCivilizationProvinceColor(oSB, nCivID, nCivID == 0 ? 0.039215688F : CFG.settingsGD.PROV_ALPHA / 255.0F);
   }

   public final void setCivilizationProvinceColor(SpriteBatch oSB, int nCivID, float nAlpha) {
      oSB.setColor(new Color(CFG.core.getCiv(nCivID).getR() / 255.0F, CFG.core.getCiv(nCivID).getG() / 255.0F, CFG.core.getCiv(nCivID).getB() / 255.0F, nAlpha));
   }

   public final void updateDrawArmyInProv() {
      try {
         if (CFG.FOG_OF_WAR > 0
            && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getFog(this.getProvID())
            && CFG.core.getCivRelationOfCivB(CFG.core.getProv(this.getProvID()).getCivId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
               < GameValues.gvRelations.MIN_RELATIONS_TO_REVEAL_ARMY
            && !GameManager.haveASpy(CFG.core.getProv(this.getProvID()).getCivId())) {
            if (this.isCapital()) {
               if (CFG.FOG_OF_WAR == 2) {
                  try {
                     if (CFG.getMetProv(this.getProvID())) {
                        if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                           if (this.getLvlOfArmoury() > 0) {
                              this.drawArmyInProv = new DrawArmyInProvince() {
                                 @Override
                                 public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                                    CFG.core
                                       .drawProvinceFlag_Capital_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                                 }
                              };
                           } else {
                              this.drawArmyInProv = new DrawArmyInProvince() {
                                 @Override
                                 public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                                    CFG.core.drawProvinceFlag_Capital_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                                 }
                              };
                           }
                        } else if (this.getLvlOfFort() > 0) {
                           if (this.getLvlOfArmoury() > 0) {
                              this.drawArmyInProv = new DrawArmyInProvince() {
                                 @Override
                                 public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                                    CFG.core
                                       .drawProvinceFlag_Capital_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                                 }
                              };
                           } else {
                              this.drawArmyInProv = new DrawArmyInProvince() {
                                 @Override
                                 public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                                    CFG.core.drawProvinceFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                                 }
                              };
                           }
                        } else if (this.getLvlOfWatchTower() > 0) {
                           if (this.getLvlOfArmoury() > 0) {
                              this.drawArmyInProv = new DrawArmyInProvince() {
                                 @Override
                                 public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                                    CFG.core
                                       .drawProvinceFlag_Capital_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                                 }
                              };
                           } else {
                              this.drawArmyInProv = new DrawArmyInProvince() {
                                 @Override
                                 public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                                    CFG.core.drawProvinceFlag_Capital_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                                 }
                              };
                           }
                        } else if (this.getLvlOfArmoury() > 0) {
                           this.drawArmyInProv = new DrawArmyInProvince() {
                              @Override
                              public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                                 CFG.core.drawProvinceFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                              }
                           };
                        } else {
                           this.drawArmyInProv = new DrawArmyInProvince() {
                              @Override
                              public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                                 CFG.core.drawProvinceFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                              }
                           };
                        }
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           }
                        };
                     }
                  } catch (NullPointerException ex) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceFlag_Capital_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceFlag_Capital_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceFlag_Capital_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceFlag_Capital_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceFlag_Capital_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvinceFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvinceFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               }
            } else if (CFG.FOG_OF_WAR == 2 && !CFG.getMetProv(this.getProvID())) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                  }
               };
            } else if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvinceArmy_TowerFort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               }
            } else if (this.getLvlOfFort() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               }
            } else if (this.getLvlOfWatchTower() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProviArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProviArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               }
            } else if (this.getLvlOfArmoury() > 0) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     CFG.core.drawProvinceArmy_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                  }
               };
            } else {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                  }
               };
            }
         } else if (this.getSeaProv()) {
            if (this.getProvID() == CFG.core.getActiveProvID()) {
               this.updateArmyWi_ALL();
               if (this.getProvinceArmyBoxes() == null) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        int tCenterX = (int)((Province.this.getCeX() + Province.this.getShPX() + Province.this.getTranslateProvPosX()) * nScale);
                        int tCenterY = (int)((Province.this.getCeY() + Province.this.getShPY() + CFG.map.getMpC().getPY()) * nScale);
                        CFG.core.drawProvinceArmy_Sea(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA_ACTIVE, nScale, tCenterX, tCenterY);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        int tCenterX = 0;
                        int tCenterY = 0;
                        Point_XY2 tempCenter = CFG.core.updateSeaProvince_CenterArmyPostion(Province.this.iProvinceID, nScale);
                        tCenterX = tempCenter.getPX();
                        tCenterY = tempCenter.getPY();
                        CFG.core.drawProvinceArmy_Sea(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA_ACTIVE, nScale, tCenterX, tCenterY);
                     }
                  };
               }
            } else if (this.getProvinceArmyBoxes() == null) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     int tCenterX = (int)((Province.this.getCeX() + Province.this.getShPX() + Province.this.getTranslateProvPosX()) * nScale);
                     int tCenterY = (int)((Province.this.getCeY() + Province.this.getShPY() + CFG.map.getMpC().getPY()) * nScale);
                     CFG.core.drawProvinceArmy_Sea(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA, nScale, tCenterX, tCenterY);
                  }
               };
            } else {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     int tCenterX = 0;
                     int tCenterY = 0;
                     Point_XY2 tempCenter = CFG.core.updateSeaProvince_CenterArmyPostion(Province.this.iProvinceID, nScale);
                     tCenterX = tempCenter.getPX();
                     tCenterY = tempCenter.getPY();
                     CFG.core.drawProvinceArmy_Sea(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA, nScale, tCenterX, tCenterY);
                  }
               };
            }
         } else if (this.isCapital()) {
            if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance() > 0
               && this.getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
               && CFG.core.getCiv(this.getCivId()).getAlliance() == CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance()) {
               if (this.iProvinceID != CFG.core.getActiveProvID() && (TouchManager.lMABX.isEmpty() || !TouchManager.lMABX.contains(this.iProvinceID))) {
                  if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_TowerFort_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_TowerFort(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        };
                     }
                  } else if (this.getLvlOfFort() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Fort_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     }
                  } else if (this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Tower_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Tower(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        };
                     }
                  } else if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceArmyWithFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     };
                  }
               } else {
                  this.updateArmyWi_ALL();
                  if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Active_TowerFort_Armoury(
                                    oSB,
                                    Province.this.iProvinceID,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_NEUTRAL2,
                                    nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Active_TowerFort(
                                    oSB,
                                    Province.this.iProvinceID,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_NEUTRAL2,
                                    nScale
                                 );
                           }
                        };
                     }
                  } else if (this.getLvlOfFort() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Active_Fort_Armoury(
                                    oSB,
                                    Province.this.iProvinceID,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_NEUTRAL2,
                                    nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Active_Fort(
                                    oSB,
                                    Province.this.iProvinceID,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_NEUTRAL2,
                                    nScale
                                 );
                           }
                        };
                     }
                  } else if (this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Active_Tower_Armoury(
                                    oSB,
                                    Province.this.iProvinceID,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_NEUTRAL2,
                                    nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Active_Tower(
                                    oSB,
                                    Province.this.iProvinceID,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                    CFG.COLOR_ARMY_CAPITAL_BG,
                                    CFG.COLOR_NEUTRAL2,
                                    nScale
                                 );
                           }
                        };
                     }
                  } else if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Armoury(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  }
               }
            } else if (this.getCivId() > 0
               && (int)CFG.core.getCivRelationOfCivB(this.getCivId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                  == GameValues.gvDiplomacy.RELATION_AT_WAR) {
               this.updateArmyWi_ALL();
               if (this.iProvinceID != CFG.core.getActiveProvID() && (TouchManager.lMABX.isEmpty() || !TouchManager.lMABX.contains(this.iProvinceID))) {
                  if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_TowerFort_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEGATIVE_2, nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_TowerFort(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEGATIVE_2, nScale
                                 );
                           }
                        };
                     }
                  } else if (this.getLvlOfFort() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Fort_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEGATIVE_2, nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEGATIVE_2, nScale);
                           }
                        };
                     }
                  } else if (this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Tower_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEGATIVE_2, nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_Capital_Tower(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEGATIVE_2, nScale
                                 );
                           }
                        };
                     }
                  } else if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEGATIVE_2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceArmyWithFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEGATIVE_2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_TowerFort_Armoury(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_TowerFort(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Fort_Armoury(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Fort(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Tower_Armoury(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Tower(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Capital_Active_Armoury(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_CAPITAL_BG,
                              CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                              CFG.COLOR_ARMY_CAPITAL_BG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Capital_Active(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_CAPITAL_BG,
                              CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                              CFG.COLOR_ARMY_CAPITAL_BG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               }
            } else if (this.iProvinceID != CFG.core.getActiveProvID() && (TouchManager.lMABX.isEmpty() || !TouchManager.lMABX.contains(this.iProvinceID))) {
               if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_TowerFortArmoury(
                                 oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEUTRAL2, nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Fort_Armoury(
                                 oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEUTRAL2, nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Tower_Armoury(
                                 oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEUTRAL2, nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvinceArmyWithFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               }
            } else {
               this.updateArmyWi_ALL();
               if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_TowerFort_Armoury(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_TowerFort(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Fort_Armoury(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Fort(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Tower_Armoury(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_Capital_Active_Tower(
                                 oSB,
                                 Province.this.iProvinceID,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                                 CFG.COLOR_ARMY_CAPITAL_BG,
                                 CFG.COLOR_NEUTRAL2,
                                 nScale
                              );
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Capital_Active_Armoury(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_CAPITAL_BG,
                              CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                              CFG.COLOR_ARMY_CAPITAL_BG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Capital_Active(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_CAPITAL_BG,
                              CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE,
                              CFG.COLOR_ARMY_CAPITAL_BG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               }
            }
         } else if (this.iProvinceID != CFG.core.getActiveProvID() && (TouchManager.lMABX.isEmpty() || !TouchManager.lMABX.contains(this.iProvinceID))) {
            if (this.iProvinceID == CFG.chosenProvinceID) {
               if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_TowerFort_Armoury(
                                 oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale
                              );
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core
                              .drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                     }
                  };
               }
            } else if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() == this.getCivId()) {
               if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               } else if (this.getCivId() == 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               }
            } else if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance() > 0
               && this.getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
               && CFG.core.getCiv(this.getCivId()).getAlliance() == CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance()) {
               if (this.getCivsSize() > 1) {
                  if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_TowerFort_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     }
                  } else if (this.getLvlOfFort() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     }
                  } else if (this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     }
                  } else if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_TowerFort_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           } else {
                              CFG.core
                                 .drawProvinceArmy_TowerFort_NoArmy_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core
                                 .drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core
                                 .drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core
                                 .drawProvArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core.drawProvArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core
                                 .drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core
                                 .drawProviArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core.drawProviArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     }
                  };
               }
            } else if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() != this.getCivId()
               && CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() == CFG.core.getCiv(this.getCivId()).getPuppetOfCiv()) {
               if (this.getCivsSize() > 1) {
                  if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_TowerFort_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     }
                  } else if (this.getLvlOfFort() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     }
                  } else if (this.getLvlOfWatchTower() > 0) {
                     if (this.getLvlOfArmoury() > 0) {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core
                                 .drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     } else {
                        this.drawArmyInProv = new DrawArmyInProvince() {
                           @Override
                           public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                              CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        };
                     }
                  } else if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_TowerFort_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           } else {
                              CFG.core
                                 .drawProvinceArmy_TowerFort_NoArmy_Armoury(
                                    oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale
                                 );
                           }
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core
                                 .drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core
                                 .drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core
                                 .drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core
                                 .drawProvArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core.drawProvArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core
                                 .drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core
                                 .drawProviArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           if (Province.this.getArmyID(0) > 0) {
                              CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           } else {
                              CFG.core.drawProviArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                           }
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                        }
                     }
                  };
               }
            } else if (this.getCivId() > 0
               && (int)CFG.core.getCivRelationOfCivB(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), this.getCivId())
                  == GameValues.gvDiplomacy.RELATION_AT_WAR) {
               if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEGATIVE_2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEGATIVE_2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEGATIVE_2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEGATIVE_2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEGATIVE_2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEGATIVE_2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEGATIVE_2, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEGATIVE_2, nScale);
                     }
                  };
               }
            } else if (this.getCivsSize() > 1) {
               if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfFort() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfWatchTower() > 0) {
                  if (this.getLvlOfArmoury() > 0) {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  } else {
                     this.drawArmyInProv = new DrawArmyInProvince() {
                        @Override
                        public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                           CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     };
                  }
               } else if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  };
               }
            } else if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        } else {
                           CFG.core.drawProvinceArmy_TowerFort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        } else {
                           CFG.core.drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     }
                  };
               }
            } else if (this.getLvlOfFort() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        } else {
                           CFG.core.drawProvArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        } else {
                           CFG.core.drawProvArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     }
                  };
               }
            } else if (this.getLvlOfWatchTower() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        } else {
                           CFG.core.drawProviArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        if (Province.this.getArmyID(0) > 0) {
                           CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        } else {
                           CFG.core.drawProviArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                        }
                     }
                  };
               }
            } else if (this.getLvlOfArmoury() > 0) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            } else if (this.getCivId() == 0) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            } else {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            }
         } else {
            this.updateArmyWi_ALL();
            if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Active_TowerFort_Armoury(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_BG_ACTIVE,
                              CFG.COLOR_ARMY_TEXT_ACTIVE,
                              CFG.COLOR_ARMYBG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Active_TowerFort(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_BG_ACTIVE,
                              CFG.COLOR_ARMY_TEXT_ACTIVE,
                              CFG.COLOR_ARMYBG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               }
            } else if (this.getLvlOfFort() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Active_Fort_Armoury(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_BG_ACTIVE,
                              CFG.COLOR_ARMY_TEXT_ACTIVE,
                              CFG.COLOR_ARMYBG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Active_Fort(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_BG_ACTIVE,
                              CFG.COLOR_ARMY_TEXT_ACTIVE,
                              CFG.COLOR_ARMYBG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               }
            } else if (this.getLvlOfWatchTower() > 0) {
               if (this.getLvlOfArmoury() > 0) {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Active_Tower_Armoury(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_BG_ACTIVE,
                              CFG.COLOR_ARMY_TEXT_ACTIVE,
                              CFG.COLOR_ARMYBG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               } else {
                  this.drawArmyInProv = new DrawArmyInProvince() {
                     @Override
                     public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                        CFG.core
                           .drawProvinceArmyWithFlag_Active_Tower(
                              oSB,
                              Province.this.iProvinceID,
                              CFG.COLOR_ARMY_BG_ACTIVE,
                              CFG.COLOR_ARMY_TEXT_ACTIVE,
                              CFG.COLOR_ARMYBG,
                              CFG.COLOR_NEUTRAL2,
                              nScale
                           );
                     }
                  };
               }
            } else if (this.getLvlOfArmoury() > 0) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     CFG.core
                        .drawProvinceArmyWithFlag_Active_Armoury(
                           oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale
                        );
                  }
               };
            } else {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     CFG.core
                        .drawProvinceArmyWithFlag_Active(
                           oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale
                        );
                  }
               };
            }
         }
      } catch (IndexOutOfBoundsException ex) {
         if (this.getLvlOfFort() > 0 && this.getLvlOfWatchTower() > 0) {
            if (this.getLvlOfArmoury() > 0) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     } else {
                        CFG.core.drawProvinceArmy_TowerFort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            } else {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     } else {
                        CFG.core.drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            }
         } else if (this.getLvlOfFort() > 0) {
            if (this.getLvlOfArmoury() > 0) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProviArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     } else {
                        CFG.core.drawProvArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            } else {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProvArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     } else {
                        CFG.core.drawProvArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            }
         } else if (this.getLvlOfWatchTower() > 0) {
            if (this.getLvlOfArmoury() > 0) {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProviArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     } else {
                        CFG.core.drawProviArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            } else {
               this.drawArmyInProv = new DrawArmyInProvince() {
                  @Override
                  public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                     if (Province.this.getArmyID(0) > 0) {
                        CFG.core.drawProvArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     } else {
                        CFG.core.drawProviArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                     }
                  }
               };
            }
         } else if (this.getLvlOfArmoury() > 0) {
            this.drawArmyInProv = new DrawArmyInProvince() {
               @Override
               public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                  if (Province.this.getArmyID(0) > 0) {
                     CFG.core.drawProviArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                  }
               }
            };
         } else {
            this.drawArmyInProv = new DrawArmyInProvince() {
               @Override
               public void drawArmyProvince(SpriteBatch oSB, float nScale) {
                  if (Province.this.getArmyID(0) > 0) {
                     CFG.core.drawProvArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
                  }
               }
            };
         }
      }
   }

   public final void updateDrawArmy_ShowsIDs() {
      this.drawArmyInProv = new DrawArmyInProvince() {
         @Override
         public void drawArmyProvince(SpriteBatch oSB, float nScale) {
            CFG.core.drawProvinceID(oSB, Province.this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
         }
      };
   }

   public final void drawArmy(SpriteBatch oSB, float nScale) {
      this.drawArmyInProv.drawArmyProvince(oSB, nScale);
   }

   public final void drawDanger(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_Danger(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final void drawHappiness(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_Happiness(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final void drawStartingMoney(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_StartingMoney(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final void drawArmyPosition_Active(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_ArmyPosition(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
   }

   public final void drawArmyPosition(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_ArmyPosition(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final void drawArmyPositionSea(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_ArmyPosition(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG_SEA, CFG.COLOR_ARMY_TEXT_SEA, nScale);
   }

   public final void drawArmyOptimizationRegions(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_OptimizationRegions(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final void drawArmySeaProvincesLevels(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_SeaProvincesLevels(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final int getTrueOwnerOfProv() {
      return this.provGD.trueOwnerOfProvince;
   }

   public final void setTrueOwnerOfProv(int iTrueOwnerOfProvince) {
      this.provGD.trueOwnerOfProvince = iTrueOwnerOfProvince;
   }

   public final boolean isOccupied() {
      return this.getCivId() != this.getTrueOwnerOfProv();
   }

   public final int getCivId() {
      try {
         if (this.provGD.armiesC.get(0).getCivID() < 0) {
            if (this.getTrueOwnerOfProv() > 0) {
               this.setCivIdJust(this.getTrueOwnerOfProv());
               return this.getTrueOwnerOfProv();
            } else {
               this.setCivIdJust(0);
               return 0;
            }
         } else {
            return this.provGD.armiesC.get(0).getCivID();
         }
      } catch (IndexOutOfBoundsException ex) {
         CFG.exceptionStack(ex);
         return 0;
      }
   }

   public final int getCivId(int i) {
      try {
         return this.provGD.armiesC.get(i).getCivID();
      } catch (IndexOutOfBoundsException ex) {
         return 0;
      }
   }

   public final void loadProvinceInfo(Province_Info_GameData3 tempGameData) {
      try {
         this.fPopulationGrowthRate = tempGameData.fGrowthRate;
         this.iContinentID = tempGameData.iContinentID;
         if (this.iContinentID >= CFG.map.getMapContinents().getContinentsSize()) {
            this.iContinentID = 1;
         }

         this.iRegionID = tempGameData.iRegionID;
         this.shiftX = tempGameData.iShiftX * CFG.map.getMapScale(CFG.map.getActiveMapIDN()) / CFG.map.getMapDefaultScale(CFG.map.getActiveMapIDN());
         this.shiftY = tempGameData.iShiftY * CFG.map.getMapScale(CFG.map.getActiveMapIDN()) / CFG.map.getMapDefaultScale(CFG.map.getActiveMapIDN());
         if (this.getSeaProv()) {
            this.iTerrainTypeID = 0;

            try {
               FileHandle fileBoxes = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "army_boxes/" + this.iProvinceID);
               String sFileBoxes = fileBoxes.readString();
               String[] tempData = sFileBoxes.split(";");
               this.lProvince_ArmyBoxes = new ArrayList<>();

               for (int i = tempData.length - 4; i >= 0; i -= 4) {
                  this.lProvince_ArmyBoxes
                     .add(
                        new Province_ArmyBox(
                           Integer.parseInt(tempData[i]) * CFG.map.getMpB().getMapSc3(),
                           Integer.parseInt(tempData[i + 1]) * CFG.map.getMpB().getMapSc3(),
                           Integer.parseInt(tempData[i + 2]) * CFG.map.getMpB().getMapSc3(),
                           Integer.parseInt(tempData[i + 3]) * CFG.map.getMpB().getMapSc3()
                        )
                     );
               }
            } catch (Exception var6) {
            }
         } else {
            this.iTerrainTypeID = CFG.terrainTypesManager.getTerrainTypeID(tempGameData.sTerrainTAG);
         }
      } catch (Exception ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }

         this.iContinentID = 1;
         this.fPopulationGrowthRate = 1.0F;
         if (this.getLvlOfPort() >= -1) {
            this.iTerrainTypeID = 1;
         } else {
            this.iTerrainTypeID = 0;
         }
      }
   }

   public final void checkLandBySeaProvinceBorders() {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (CFG.core.getProv(this.provinceBordersLandByLand.get(i).getWithProvinceID()).getSeaProv()) {
            if (this.provinceBordersLandBySea == null) {
               this.provinceBordersLandBySea = new ArrayList<>();
            }

            this.provinceBordersLandBySea.add(this.provinceBordersLandByLand.get(i));
            this.provinceBordersLandByLand.remove(i);
            i--;
            this.iProviBordersLandBySeaSize = this.provinceBordersLandBySea.size();
            this.iProviBordersLandByLandSize = this.provinceBordersLandByLand.size();
         }
      }
   }

   public final void checkSeaBySeaProvinceBorders() {
      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         if (!CFG.core.getProv(this.provinceBordersSeaBySea.get(i).getWithProvinceID()).getSeaProv()) {
            if (this.provinceBordersLandBySea == null) {
               this.provinceBordersLandBySea = new ArrayList<>();
            }

            this.provinceBordersLandBySea.add(this.provinceBordersSeaBySea.get(i));
            this.provinceBordersSeaBySea.remove(i);
            i--;
            this.iProviBordersLandBySeaSize = this.provinceBordersLandBySea.size();
            this.iProvBordersSeaBySeaSize = this.provinceBordersSeaBySea.size();
         }
      }
   }

   public final void loadProvinceBG() {
      try {
         if ((!GameValues.gvInGame.LOAD_SEA_PROVINCES_IMAGES || !CFG.getIsDesktop()) && this.getSeaProv()) {
            this.provBG = IMGManager.loadImage("UI/pixEmpty.png");
            return;
         }

         Pixmap pixmap = PixmapIO.readCIM(
            FileManager.loadFile(
               "map/"
                  + CFG.map.getFileActiveMapPath()
                  + "data/"
                  + "scales/"
                  + "provinces/"
                  + (this.iContinentID == CFG.map.getMapContinents().getOceanContinentID() ? 1 : CFG.map.getMpB().getMapScale_PreExtra())
                  + "/"
                  + this.iProvinceID
            )
         );
         this.provBG = new Image(new Texture(pixmap), TextureFilter.Nearest, TextureWrap.ClampToEdge);
         pixmap.dispose();
      } catch (GdxRuntimeException ex) {
         this.buildProvinceBG(false);
         this.loadProvinceBG();
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public final Image getProvBG() {
      return this.provBG;
   }

   public final void disposeProvinceBG() {
      if (this.provBG != null) {
         this.provBG.getTexture().dispose();
      }
   }

   public final void setBG(Pixmap pixmap) {
      this.provBG.getTexture().dispose();
      this.provBG = null;
      this.provBG = new Image(new Texture(pixmap), TextureFilter.Nearest, TextureWrap.ClampToEdge);
   }

   public final void setCivIdJust(int nCivID) {
      this.provGD.armiesC.get(0).setCivID(nCivID);
      this.provGD.trueOwnerOfProvince = nCivID;
      this.fromCivID = -1;
   }

   public final void setCivId_LoadScenario(int nCivID) {
      if (nCivID != 0) {
         this.fromCivID = this.provGD.armiesC.get(0).getCivID();
         this.updateColorTime = true;
      }

      this.provGD.armiesC.get(0).setCivID(nCivID);
      this.provGD.trueOwnerOfProvince = nCivID;
   }

   public final void setCivId(int nCivID, boolean conquered) {
      this.setCivId(nCivID, conquered, true);
   }

   private final List<Integer> getUpdateView_SetCivID(int oldOwner) {
      List<Integer> tPlayers = new ArrayList<>();

      for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
         if (CFG.core.getPlayer(i).getCivId() == this.getCivId()
            || CFG.core.getPlayer(i).getCivId() == CFG.core.getCiv(this.getCivId()).getPuppetOfCiv()
            || CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getPuppetOfCiv() == this.getCivId()
            || CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance() > 0
               && CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance() == CFG.core.getCiv(this.getCivId()).getAlliance()
            || CFG.core.getPlayer(i).getCivId() == oldOwner
            || CFG.core.getPlayer(i).getCivId() == CFG.core.getCiv(oldOwner).getPuppetOfCiv()
            || CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getPuppetOfCiv() == oldOwner
            || CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance() > 0
               && CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getAlliance() == CFG.core.getCiv(oldOwner).getAlliance()) {
            tPlayers.add(i);
         }
      }

      return tPlayers;
   }

   public final void updateProvinceBorder() {
      if (CFG.FOG_OF_WAR == 2) {
         for (int i = 0; i < this.getNeighProvincesSize(); i++) {
            try {
               Province provinceNeighI = CFG.core.getProv(this.getNeighProvinces(i));
               if (CFG.getMetProv(this.getProvID()) && CFG.getMetProv(this.getNeighProvinces(i))) {
                  if (this.getWastelandLvl() < 0 && provinceNeighI.getWastelandLvl() < 0) {
                     if (this.getProvID() < this.getNeighProvinces(i)) {
                        this.getProvBordersLandByLand(this.getNeighProvinces(i))
                           .setIsCivilizationBorder(this.getCivId() != provinceNeighI.getCivId(), this.getProvID());
                     } else {
                        provinceNeighI.getProvBordersLandByLand(this.getProvID())
                           .setIsCivilizationBorder(this.getCivId() != provinceNeighI.getCivId(), this.getProvID());
                     }
                  } else {
                     this.setWastelandLvl(this.getWastelandLvl());
                     provinceNeighI.setWastelandLvl(provinceNeighI.getWastelandLvl());
                  }
               } else if (this.getWastelandLvl() >= 0) {
                  this.setWastelandLvl(this.getWastelandLvl());
                  if (provinceNeighI.getWastelandLvl() >= 0) {
                     provinceNeighI.setWastelandLvl(provinceNeighI.getWastelandLvl());
                  }
               } else if (provinceNeighI.getWastelandLvl() < 0) {
                  if (this.getProvID() < this.getNeighProvinces(i)) {
                     this.getProvBordersLandByLand(this.getNeighProvinces(i))
                        .setIsCivilizationBorder(CFG.getMetProv(this.getProvID()) || CFG.getMetProv(this.getNeighProvinces(i)), this.getProvID());
                  } else {
                     provinceNeighI.getProvBordersLandByLand(this.getProvID())
                        .setIsCivilizationBorder(CFG.getMetProv(this.getProvID()) || CFG.getMetProv(this.getNeighProvinces(i)), this.getProvID());
                  }
               } else if (this.getProvID() < this.getNeighProvinces(i)) {
                  this.getProvBordersLandByLand(this.getNeighProvinces(i))
                     .setIsCivilizationBorder(CFG.getMetProv(this.getProvID()) || CFG.getMetProv(this.getNeighProvinces(i)), this.getProvID());
               } else {
                  provinceNeighI.getProvBordersLandByLand(this.getProvID())
                     .setIsCivilizationBorder(CFG.getMetProv(this.getProvID()) || CFG.getMetProv(this.getNeighProvinces(i)), this.getProvID());
               }
            } catch (Exception ex) {
               Province provinceNeighI = CFG.core.getProv(this.getNeighProvinces(i));
               if (this.getProvID() < this.getNeighProvinces(i)) {
                  this.getProvBordersLandByLand(this.getNeighProvinces(i))
                     .setIsCivilizationBorder(this.getCivId() != provinceNeighI.getCivId(), this.getProvID());
               } else {
                  provinceNeighI.getProvBordersLandByLand(this.getProvID())
                     .setIsCivilizationBorder(this.getCivId() != provinceNeighI.getCivId(), this.getProvID());
               }

               CFG.exceptionStack(ex);
            }
         }
      } else {
         for (int i = 0; i < this.getNeighProvincesSize(); i++) {
            if (this.getProvID() < this.getNeighProvinces(i)) {
               this.getProvBordersLandByLand(this.getNeighProvinces(i))
                  .setIsCivilizationBorder(this.getCivId() != CFG.core.getProv(this.getNeighProvinces(i)).getCivId(), this.getProvID());
            } else {
               CFG.core
                  .getProv(this.getNeighProvinces(i))
                  .getProvBordersLandByLand(this.getProvID())
                  .setIsCivilizationBorder(this.getCivId() != CFG.core.getProv(this.getNeighProvinces(i)).getCivId(), this.getProvID());
            }
         }
      }
   }

   public final void updateProviBorder_OwnerAnimation() {
      for (int i = 0; i < this.getNeighProvincesSize(); i++) {
         if (this.getProvID() < this.getNeighProvinces(i)) {
            this.getProvBordersLandByLand(this.getNeighProvinces(i))
               .setIsCivilizationBorder_OwnerAnimation(this.getCivId() != CFG.core.getProv(this.getNeighProvinces(i)).getCivId(), this.getProvID());
         } else {
            CFG.core
               .getProv(this.getNeighProvinces(i))
               .getProvBordersLandByLand(this.getProvID())
               .setIsCivilizationBorder_OwnerAnimation(this.getCivId() != CFG.core.getProv(this.getNeighProvinces(i)).getCivId(), this.getProvID());
         }
      }
   }

   public final void addCiv(int iCivID, int iArmy) {
      this.provGD.armiesC.add(new Province_Army(iCivID, iArmy, this.getProvID()));
      this.provGD.civsSize = this.provGD.armiesC.size();
      if (this.getCivsSize() > 1 && iArmy > 0) {
         CFG.core.getCiv(iCivID).addArmyInAnotherProv(this.getProvID());

         for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
            if (CFG.core.isPlayerAlly_FogOfWarCheck(CFG.core.getPlayer(i).getCivId(), iCivID)) {
               this.updateFogOfWar(i);
            }
         }

         this.updateDrawArmyInProv();
      }
   }

   public final void removeCiv(int i) {
      this.provGD.armiesC.remove(i);
      this.provGD.civsSize = this.provGD.armiesC.size();
      this.updateDrawArmyInProv();
   }

   public final void build_ArmyInAnotherProvince() {
      if (this.getCivsSize() > 1) {
         for (int i = 1; i < this.getCivsSize(); i++) {
            CFG.core.getCiv(this.getCivId(i)).addArmyInAnotherProv(this.getProvID());
         }
      }
   }

   public final void addArmy(int iCivID, int iArmy) {
      this.addCiv(iCivID, iArmy);
   }

   public final void resetArmiesAll(int iArmy) {
      int nCivID = this.getCivId();

      for (int i = 0; i < this.provGD.armiesC.size(); i++) {
         CFG.core
            .getCiv(this.provGD.armiesC.get(i).getCivID())
            .setNumberOfUnits(CFG.core.getCiv(this.provGD.armiesC.get(i).getCivID()).getNumberOfUnits() - this.provGD.armiesC.get(i).getArmy());
      }

      this.provGD.armiesC.clear();
      this.provGD.armiesC.add(new Province_Army(nCivID, iArmy, this.getProvID()));
      this.provGD.civsSize = this.provGD.armiesC.size();
      this.provGD.defPositionTurns = -1;
   }

   public final void resetArmiesNewGame(int iArmy) {
      int nCivID = this.getCivId();
      this.provGD.armiesC.clear();
      this.provGD.armiesC.add(new Province_Army(nCivID, iArmy, this.getProvID()));
      this.provGD.civsSize = this.provGD.armiesC.size();
      this.provGD.defPositionTurns = -1;
   }

   public final void updateArmy4(int iArmy) {
      try {
         try {
            if (iArmy >= this.provGD.armiesC.get(0).getArmy() * GameValues.gvDefensivePosition.DEFENSIVE_POSITION_DONT_RESET_IF_ARMY
               || iArmy <= this.provGD.armiesC.get(0).getArmy() * GameValues.gvDefensivePosition.DEFENSIVE_POSITION_DONT_RESET_IF_ARMY2) {
               this.provGD.defPositionTurns = -1;
            }
         } catch (Exception ex) {
            this.provGD.defPositionTurns = -1;
            CFG.exceptionStack(ex);
         }

         this.provGD.armiesC.get(0).setArmy(iArmy, this.getProvID());
      } catch (Exception ex) {
         this.provGD.defPositionTurns = -1;
         CFG.exceptionStack(ex);
      }
   }

   public final void updateArmy4(int iCivID, int iArmy) {
      try {
         if (iArmy <= 0 && iCivID != this.provGD.armiesC.get(0).getCivID()) {
            this.removeArmy(iCivID);
            return;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         for (int i = 0; i < this.provGD.civsSize; i++) {
            if (this.provGD.armiesC.get(i).getCivID() == iCivID) {
               if (i == 0) {
                  try {
                     if (iArmy >= this.provGD.armiesC.get(0).getArmy() * GameValues.gvDefensivePosition.DEFENSIVE_POSITION_DONT_RESET_IF_ARMY
                        || iArmy <= this.provGD.armiesC.get(0).getArmy() * GameValues.gvDefensivePosition.DEFENSIVE_POSITION_DONT_RESET_IF_ARMY2) {
                        this.provGD.defPositionTurns = -1;
                     }
                  } catch (Exception ex) {
                     this.provGD.defPositionTurns = -1;
                     CFG.exceptionStack(ex);
                  }
               }

               this.provGD.armiesC.get(i).setArmy(iArmy, this.getProvID());
               return;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      try {
         this.addArmy(iCivID, iArmy);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void drawBuildings(SpriteBatch oSB, float nScale) {
      int tCenterX = (int)((this.getCeX() + this.getShPX() + this.getTranslateProvPosX()) * nScale);
      int tCenterY = (int)((this.getCeY() + this.getShPY() + CFG.map.getMpC().getPY()) * nScale);
      CFG.core.drawProvinceBuildings(oSB, tCenterX, tCenterY, this.iProvinceID);
   }

   public final void drawArmy_SetUpArmy_Sea(SpriteBatch oSB, float nScale) {
      int tCenterX = (int)((this.getCeX() + this.getShPX() + this.getTranslateProvPosX()) * nScale);
      int tCenterY = (int)((this.getCeY() + this.getShPY() + CFG.map.getMpC().getPY()) * nScale);
      CFG.core.drawProvinceArmy_Sea(oSB, this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA, nScale, tCenterX, tCenterY);
   }

   public final void drawArmy_SetUpArmy(SpriteBatch oSB, float nScale) {
      if (this.getCivsSize() > 1 || this.isCapital()) {
         CFG.core.drawProvArmyWithFlag(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
      } else if (this.getArmyID(0) > 0) {
         CFG.core.drawProvinceArmy(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
      }
   }

   public final void drawGrowthRate(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_GrowthRate(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final void drawTechnologyLevels(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_TechnologyLevels(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final void drawPotential(SpriteBatch oSB, float nScale) {
      CFG.core.drawProvince_Potential(oSB, this.iProvinceID, CFG.COLOR_ARMYBG, CFG.COLOR_NEUTRAL2, nScale);
   }

   public final void removeArmy(int iCivID) {
      for (int i = 0; i < this.provGD.civsSize; i++) {
         if (this.provGD.armiesC.get(i).getCivID() == iCivID) {
            this.removeCiv(i);
            CFG.core.getCiv(iCivID).removeArmyInAnotherProvinP(this.iProvinceID);

            for (int j = 0; j < CFG.core.getPlayersSize(); j++) {
               if (CFG.core.isPlayerAlly_FogOfWarCheck(CFG.core.getPlayer(j).getCivId(), iCivID)) {
                  this.updateFogOfWar(j);
               }
            }
            break;
         }
      }
   }

   public final void removeArmies() {
      for (int i = this.provGD.civsSize - 1; i > 0; i--) {
         this.provGD.armiesC.remove(i);
         this.provGD.civsSize = this.provGD.armiesC.size();
      }

      this.updateDrawArmyInProv();
   }

   public final void removeArmy_ID(int nID) {
      try {
         CFG.core.getCiv(this.getCivId(nID)).removeArmyInAnotherProvinP(this.iProvinceID);
         this.removeCiv(nID);
      } catch (IndexOutOfBoundsException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public final void addCity(City oCity) {
      this.cities.add(oCity);
      this.citiesSize = this.cities.size();
   }

   public final void addCityRename(City oCity) {
      this.cities.add(oCity);
      this.citiesSize = this.cities.size();
      this.setName2(oCity.getCityName());
   }

   public final City getCit(int i) {
      return this.cities.get(i);
   }

   public final int getCitiesSize() {
      return this.citiesSize;
   }

   public final void clearCities() {
      this.cities = new ArrayList<>();
      this.citiesSize = 0;
   }

   public final boolean getDrawCitiesInProv() {
      return this.drawCitiesInProv;
   }

   public final void setDrawCitiesInProv(boolean drawCitiesInProv) {
      this.drawCitiesInProv = drawCitiesInProv;
   }

   public final void addMountain(Mountain oMountain) {
      this.mountains.add(oMountain);
   }

   public final Mountain getMountain(int i) {
      return this.mountains.get(i);
   }

   public final int getMountainsSize() {
      return this.mountains.size();
   }

   public final void addWonder(Wonder oWonder) {
      this.wonders.add(oWonder);
      this.iWondersSize = this.wonders.size();
   }

   public final Wonder getWonder(int i) {
      return this.wonders.get(i);
   }

   public final void clearWonders() {
      this.wonders.clear();
   }

   public final int getWonderSize() {
      return this.iWondersSize;
   }

   public final int getLvlOfPort() {
      return this.provGD.iPort;
   }

   public final void setLvlOfFort(int iFort) {
      this.provGD.iFort = iFort;
   }

   public final void setLvlOfWatchTower(int iWatchTower) {
      this.provGD.iWatchTower = iWatchTower;
   }

   public final int getLvlOfWatchTower() {
      return this.provGD.iWatchTower;
   }

   public final int getLvlOfFort() {
      return this.provGD.iFort;
   }

   public final boolean isCapital() {
      return this.provGD.isCapital && CFG.core.getCiv(this.getCivId()).getCapitalProvID() == this.getProvID();
   }

   public final boolean getIsCapital2() {
      return CFG.core.getCiv(this.getCivId()).getCapitalProvID() == this.getProvID();
   }

   public final boolean getIsCapital_Just() {
      return this.provGD.isCapital;
   }

   public final void setIsCapital(boolean isCapital) {
      this.provGD.isCapital = isCapital;
   }

   public final void removeCapitalCityIcon() {
      for (int i = 0; i < this.getCitiesSize(); i++) {
         if (this.getCit(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
            this.getCit(i).setCityLevel(CFG.getEditorCityLevel(1));
         }
      }
   }

   public final Province_Population getPop() {
      return this.provGD.pops;
   }

   public final void setPopsData(Province_Population nProvince_Population) {
      this.provGD.pops = nProvince_Population;
   }

   public final void buildProvinceCore() {
      this.provGD.oProvinceCore = null;
      this.provGD.oProvinceCore = new Province_Core();
      if (this.getCivId() > 0) {
         this.provGD.oProvinceCore.addNewCore(this.getCivId(), GameCalendar.TURNID);
         this.provGD.oProvinceCore.increaseOwnership(this.getCivId(), this.getProvID());
      }
   }

   public final void resetCore() {
      this.provGD.oProvinceCore = null;
      this.provGD.oProvinceCore = new Province_Core();
   }

   public final Province_Core getCores() {
      return this.provGD.oProvinceCore;
   }

   public final void updateProvincePopulationLosses(int nLosses, float fLossesModifier) {
      nLosses = (int)Math.ceil(nLosses * fLossesModifier);
      int nStartPopulation = this.getPop().getPops();
      if (this.getPop().getPops() > GameValues.gvProvince.MIN_POPULATION_IN_PROVINCE) {
         for (int i = 0; i < this.getPop().getNatsSize(); i++) {
            this.getPop()
               .setPopulationOfCivID(
                  this.getPop().getCivID(i),
                  (int)Math.ceil(this.getPop().getPopulationID(i) - (float)this.getPop().getPopulationID(i) / nStartPopulation * nLosses)
               );
         }
      }
   }

   public final void updateProvinceEconomyLosses(int nLosses, float fLossesModifier) {
      nLosses = (int)Math.ceil(nLosses * fLossesModifier);
      nLosses = (int)Math.min(this.getEco() * GameValues.gvBattle.BATTLE_PROVINCE_ECONOMY_LOSSES_MAX_PERC, nLosses);
      this.setEco(Math.max(GameValues.gvEconomy.ECONOMY_MIN, this.getEco() - nLosses));
   }

   public final int getEco() {
      return this.provGD.economy;
   }

   public final void setEco(int iEconomy) {
      this.provGD.economy = iEconomy;
      if (this.provGD.economy < GameValues.gvEconomy.ECONOMY_MIN) {
         this.provGD.economy = GameValues.gvEconomy.ECONOMY_MIN;
      }
   }

   public final int getProvID() {
      return this.iProvinceID;
   }

   public final void initProvinceArmyBoxes() {
      if (this.lProvince_ArmyBoxes == null) {
         this.lProvince_ArmyBoxes = new ArrayList<>();
      }
   }

   public final List<Province_ArmyBox> getProvinceArmyBoxes() {
      return this.lProvince_ArmyBoxes;
   }

   public final void setProvinceArmyBoxes(List<Province_ArmyBox> nSet) {
      this.lProvince_ArmyBoxes = nSet;
   }

   public final boolean getIsSupplied() {
      try {
         return CFG.core.getCiv(this.getCivId()).getCivRegion(this.getCivRegionID()).getIsSupplied();
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         return true;
      }
   }

   public final Province_SupportRebels_Help addSupportRebels(Province_SupportRebels nData) {
      for (int i = this.provGD.iSupportRebelsSize - 1; i >= 0; i--) {
         if (this.provGD.lSupportRebels.get(i).iByCivID == nData.iByCivID && this.provGD.lSupportRebels.get(i).iRebelsCivID == nData.iRebelsCivID) {
            if (this.provGD.lSupportRebels.get(i).iTurnsLeft + nData.iTurnsLeft > GameValues.gvRebelsSupport.SUPPORT_REBELS_NUM_OF_TURNS_MAX) {
               int out = GameValues.gvRebelsSupport.SUPPORT_REBELS_NUM_OF_TURNS_MAX - this.provGD.lSupportRebels.get(i).iTurnsLeft;
               this.provGD.lSupportRebels.get(i).iTurnsLeft = GameValues.gvRebelsSupport.SUPPORT_REBELS_NUM_OF_TURNS_MAX;
               return new Province_SupportRebels_Help(out, true);
            }

            Province_SupportRebels var10000 = this.provGD.lSupportRebels.get(i);
            var10000.iTurnsLeft = var10000.iTurnsLeft + nData.iTurnsLeft;
            return new Province_SupportRebels_Help(nData.iTurnsLeft, true);
         }
      }

      this.provGD.lSupportRebels.add(nData);
      this.provGD.iSupportRebelsSize = this.provGD.lSupportRebels.size();
      return new Province_SupportRebels_Help(nData.iTurnsLeft, nData.iTurnsLeft >= GameValues.gvRebelsSupport.SUPPORT_REBELS_NUM_OF_TURNS_MAX);
   }

   public final void runSupportRebels() {
      List<Integer> runCivs = new ArrayList<>();

      for (int i = this.provGD.iSupportRebelsSize - 1; i >= 0; i--) {
         if (CFG.core.getCiv(this.provGD.lSupportRebels.get(i).iRebelsCivID).getNumOfProvs() > 0) {
            this.provGD.lSupportRebels.remove(i);
            this.provGD.iSupportRebelsSize = this.provGD.lSupportRebels.size();
         } else {
            this.provGD.lSupportRebels.get(i).iTurnsLeft--;
            boolean alreadyDone = false;

            for (int k = runCivs.size() - 1; k >= 0; k--) {
               if (this.provGD.lSupportRebels.get(i).iRebelsCivID == runCivs.get(k)) {
                  alreadyDone = true;
                  break;
               }
            }

            if (!alreadyDone) {
               runCivs.add(this.provGD.lSupportRebels.get(i).iRebelsCivID);
               int iNumOfSupporters = 0;

               for (int k = this.provGD.iSupportRebelsSize - 1; k >= 0; k--) {
                  if (this.provGD.lSupportRebels.get(k).iRebelsCivID == this.provGD.lSupportRebels.get(i).iRebelsCivID) {
                     iNumOfSupporters++;
                  }
               }

               int popToAssimilate = 0;
               int ownerPop = 1 + this.getPop().getPopulationOfCivID(this.provGD.lSupportRebels.get(i).iRebelsCivID);

               for (int j = 0; j < this.getPop().getNatsSize(); j++) {
                  if (this.getPop().getCivID(j) != this.provGD.lSupportRebels.get(i).iRebelsCivID) {
                     popToAssimilate += this.getPop().getPopulationID(j);
                  }
               }

               int assimilatedPop = 0;
               int j = this.getPop().getNatsSize() - 1;
               int tCurrentPopChange = 0;

               while (j >= 0) {
                  if (this.getPop().getCivID(j) != this.provGD.lSupportRebels.get(i).iRebelsCivID) {
                     float tPerc = (
                           GameValues.gvRebelsSupport.SUPPORT_REBELS_RUN_BASE_POPULATION
                              + (
                                    GameValues.gvRebelsSupport.SUPPORT_REBELS_RUN_BASE_RANDOM
                                       + CFG.oR.nextInt(GameValues.gvRebelsSupport.SUPPORT_REBELS_RUN_RANDOM_OF_10000) / 10000.0F
                                 )
                                 * ((float)ownerPop / (popToAssimilate + ownerPop))
                                 * Math.max(
                                    GameValues.gvRebelsSupport.SUPPORT_REBELS_RUN_MIN_HAPPINESS_MODIFIER,
                                    1.0F - this.getHappi() * GameValues.gvRebelsSupport.SUPPORT_REBELS_RUN_HAPPINESS_MODIFIER
                                 )
                                 * Math.max(
                                    GameValues.gvRebelsSupport.SUPPORT_REBELS_RUN_MIN_DEVELOPMENT_MODIFIER,
                                    Math.min(1.0F - this.getDeveLvl() * GameValues.gvRebelsSupport.SUPPORT_REBELS_RUN_DEVELOPMENT_MODIFIER, 1.0F)
                                 )
                        )
                        * (1.0F + GameValues.gvRebelsSupport.SUPPORT_REBELS_RUN_PER_REV_RISK_MODIFIER * this.getRevRisk());
                     tPerc *= GameManager.getSUPPORT_REBELS_ASSIMILATE_PERC(iNumOfSupporters);
                     tCurrentPopChange = (int)(this.getPop().getPopulationID(j) * tPerc);
                     if (tCurrentPopChange == 0) {
                        tCurrentPopChange = CFG.oR.nextInt(2);
                     }

                     assimilatedPop += tCurrentPopChange;
                     this.getPop().setPopulationOfCivID(this.getPop().getCivID(j), this.getPop().getPopulationID(j) - tCurrentPopChange);
                  }

                  j--;
               }

               this.getPop()
                  .setPopulationOfCivID(
                     this.provGD.lSupportRebels.get(i).iRebelsCivID,
                     this.getPop().getPopulationOfCivID(this.provGD.lSupportRebels.get(i).iRebelsCivID) + assimilatedPop
                  );
            }

            if (this.provGD.lSupportRebels.get(i).iTurnsLeft <= 0) {
               this.provGD.lSupportRebels.remove(i);
               this.provGD.iSupportRebelsSize = this.provGD.lSupportRebels.size();
            }
         }
      }
   }

   public final float getDeveLvl() {
      return this.provGD.fDevLevel;
   }

   public final void setDevLvl(float nDevelopmentLevel) {
      this.provGD.fDevLevel = nDevelopmentLevel;
      if (this.provGD.fDevLevel > CFG.core.getCiv(this.getCivId()).getTechLevel()) {
         this.provGD.fDevLevel = CFG.core.getCiv(this.getCivId()).getTechLevel();
      } else if (this.provGD.fDevLevel < 0.01F) {
         this.provGD.fDevLevel = 0.01F;
      }
   }

   public final float getHappi() {
      return this.provGD.fHappiness;
   }

   public final void setHappi(float nHappiness) {
      this.provGD.fHappiness = nHappiness;
      if (this.provGD.fHappiness > GameValues.gvHappiness.HAPPINESS_MAX) {
         this.provGD.fHappiness = GameValues.gvHappiness.HAPPINESS_MAX;
      } else if (this.provGD.fHappiness < GameValues.gvHappiness.HAPPINESS_MIN) {
         this.provGD.fHappiness = GameValues.gvHappiness.HAPPINESS_MIN;
      }
   }

   public final float getRevRisk() {
      return this.provGD.fRevolutionaryRisk;
   }

   public final void setRevRisk(float nRevolutionaryRisk) {
      if (nRevolutionaryRisk > GameValues.gvRevolutionaryRisk.REV_RISK_MAX) {
         this.provGD.fRevolutionaryRisk = GameValues.gvRevolutionaryRisk.REV_RISK_MAX;
      } else if (nRevolutionaryRisk < 0.0F) {
         this.provGD.fRevolutionaryRisk = 0.0F;
      } else {
         this.provGD.fRevolutionaryRisk = nRevolutionaryRisk;
      }
   }

   public final int getMiX2() {
      return this.miX * CFG.map.getMpB().getMapSc3();
   }

   public final int getMaX7() {
      return this.maX * CFG.map.getMpB().getMapSc3();
   }

   public final int getMiY4() {
      return this.miY * CFG.map.getMpB().getMapSc3();
   }

   public final int getMaY6() {
      return this.maY * CFG.map.getMpB().getMapSc3();
   }

   public final int getPoX9(int i) {
      return this.pointsX.get(i) * CFG.map.getMpB().getMapSc3();
   }

   public final int getPoY2(int i) {
      return this.pointsY.get(i) * CFG.map.getMpB().getMapSc3();
   }

   public final void setPoints(List<Short> nPointsX, List<Short> nPointsY) {
      this.pointsX.clear();
      this.pointsY.clear();

      for (int i = 0; i < nPointsX.size(); i++) {
         this.pointsX.add(nPointsX.get(i));
         this.pointsY.add(nPointsY.get(i));
      }

      this.pointsSize = this.pointsX.size();
      this.miX = this.maX = this.pointsX.get(0);
      this.miY = this.maY = this.pointsY.get(0);
      int i = 0;

      for (int iSize = this.pointsX.size(); i < iSize; i++) {
         if (this.miX > this.pointsX.get(i)) {
            this.miX = this.pointsX.get(i);
         }

         if (this.maX < this.pointsX.get(i)) {
            this.maX = this.pointsX.get(i);
         }

         if (this.miY > this.pointsY.get(i)) {
            this.miY = this.pointsY.get(i);
         }

         if (this.maY < this.pointsY.get(i)) {
            this.maY = this.pointsY.get(i);
         }
      }
   }

   public final int getCeShX() {
      return (this.ceX + this.shiftX) * CFG.map.getMpB().getMapSc3();
   }

   public final int getCeShY() {
      return (this.ceY + this.shiftY) * CFG.map.getMpB().getMapSc3();
   }

   public final int getCeX() {
      return this.ceX * CFG.map.getMpB().getMapSc3();
   }

   public final int getCeY() {
      return this.ceY * CFG.map.getMpB().getMapSc3();
   }

   public final int getCeXR() {
      return this.ceX;
   }

   public final int getCeYR() {
      return this.ceY;
   }

   public final int getShPX() {
      return this.shiftX;
   }

   public final int getShPY() {
      return this.shiftY;
   }

   public final int getPointsSize() {
      return this.pointsSize;
   }

   public final int getNeighProvincesSize() {
      return this.neighboringProvincesSize;
   }

   public final int getNeighSeaProvincesSize() {
      return this.neighboringSeaProvincesSize;
   }

   public final void addNeighboringProv(int nProvinceID) {
      this.lNeighboringProvinces.add((short)nProvinceID);
      this.neighboringProvincesSize = this.lNeighboringProvinces.size();
   }

   public final void removeNeighboringProv(int nProvinceID) {
      for (int i = 0; i < this.neighboringProvincesSize; i++) {
         if (nProvinceID == this.getNeighProvinces(i)) {
            this.lNeighboringProvinces.remove(i);
            this.neighboringProvincesSize = this.lNeighboringProvinces.size();
            return;
         }
      }
   }

   public final int getBasinID() {
      return this.iBasin;
   }

   public final void setBasin(int iBasin) {
      this.iBasin = iBasin;
   }

   public final void addNeighboringSeaProvince(int nProvinceID) {
      this.lNeighboringSeaProvinces.add((short)nProvinceID);
      this.neighboringSeaProvincesSize = this.lNeighboringSeaProvinces.size();
   }

   public final void removeNeighboringSeaProvince(int nProvinceID) {
      for (int i = 0; i < this.neighboringSeaProvincesSize; i++) {
         if (nProvinceID == this.getNeighSeaProvinces(i)) {
            this.lNeighboringSeaProvinces.remove(i);
            this.neighboringSeaProvincesSize = this.lNeighboringSeaProvinces.size();
            return;
         }
      }
   }

   public final int getNeighProvinces(int i) {
      return this.lNeighboringProvinces.get(i);
   }

   public final int getNeighSeaProvinces(int i) {
      return this.lNeighboringSeaProvinces.get(i);
   }

   public final boolean getIsBelowZero() {
      return this.isBelowZeroPosX;
   }

   public final List<ProvinceBorder> getProvBordersLandByLand() {
      return this.provinceBordersLandByLand;
   }

   public final ProvinceBorder getProvBordersLandByLand(int withProvinceID) {
      for (int i = 0; i < this.iProviBordersLandByLandSize; i++) {
         if (withProvinceID == this.provinceBordersLandByLand.get(i).getWithProvinceID()) {
            return this.provinceBordersLandByLand.get(i);
         }
      }

      return new ProvinceBorder(0, new ArrayList<>(), new ArrayList<>());
   }

   public final List<ProvinceBorder> getProvBordersLandBySea() {
      return this.provinceBordersLandBySea;
   }

   public final int getArmyCivID1(int nCivID) {
      for (int i = 0; i < this.provGD.civsSize; i++) {
         if (this.provGD.armiesC.get(i).getCivID() == nCivID) {
            return this.provGD.armiesC.get(i).getArmy();
         }
      }

      return 0;
   }

   public final String getArmyCivIDS(int nCivID) {
      for (int i = 0; i < this.provGD.civsSize; i++) {
         if (this.provGD.armiesC.get(i).getCivID() == nCivID) {
            return this.provGD.armiesC.get(i).getArmyS();
         }
      }

      return "0";
   }

   public final ProvinceBorder getProvBordersSeaBySea(int withProvinceID) {
      for (int i = 0; i < this.iProvBordersSeaBySeaSize; i++) {
         if (withProvinceID == this.provinceBordersSeaBySea.get(i).getWithProvinceID()) {
            return this.provinceBordersSeaBySea.get(i);
         }
      }

      return new ProvinceBorder(0, new ArrayList<>(), new ArrayList<>());
   }

   public final int getTranslateProvPosX() {
      return this.iTranslateProvincePosX;
   }

   public final void setTranslateProvPosX(int iTranslateProvincePosX) {
      this.iTranslateProvincePosX = iTranslateProvincePosX;
   }

   public final boolean getDrawProv() {
      return this.drawProvince;
   }

   public final void setDrawProv(boolean drawProvince) {
      this.drawProvince = drawProvince;
   }

   public final int getCivsSize() {
      return this.provGD.civsSize;
   }

   public final int getArmyWi(int i) {
      return this.provGD.armiesC.get(i).getArmyWidth();
   }

   public final void updateArmyWi(int i) {
      this.provGD.armiesC.get(i).updateArmyWidth_Just(i);
   }

   public final void updateArmyWi_ALL() {
      try {
         if (CFG.menus.getInGameView()) {
            CFG.core.addLoadArmiesWidth_ErrorIDs(this.getProvID());
         }
      } catch (Exception var2) {
      }
   }

   public final Province_Army getArmyObject(int i) {
      return this.provGD.armiesC.get(i);
   }

   public final int getArmyID(int i) {
      return this.provGD.armiesC.get(i).getArmy();
   }

   public final String getArmyS(int i) {
      return this.provGD.armiesC.get(i).getArmyS();
   }

   public final int getProvinceBordersLandByLandSize() {
      return this.iProviBordersLandByLandSize;
   }

   public final int getProvinceBordersLandBySeaSize() {
      return this.iProviBordersLandBySeaSize;
   }

   public final int getProvinceBordersSeaBySeaSize() {
      return this.iProvBordersSeaBySeaSize;
   }

   public final void setShiftArmyX(int iShiftArmyX) {
      this.shiftX = iShiftArmyX;
   }

   public final void setShiftArmyY(int iShiftArmyY) {
      this.shiftY = iShiftArmyY;
   }

   public final boolean getSeaProv() {
      return this.seaProvince;
   }

   public final void setFromCivID(int iFromCivID) {
      this.fromCivID = iFromCivID;
      this.updateColorTime = true;
   }

   public final int getContinent() {
      return this.iContinentID;
   }

   public final void setContinent(int iContinentID) {
      this.iContinentID = iContinentID;
   }

   public final int getRegion() {
      return this.iRegionID;
   }

   public final void setRegion(int iRegionID) {
      this.iRegionID = iRegionID;
   }

   public final int getWastelandLvl() {
      return this.provGD.wastelandLevel;
   }

   public final void setWastelandLvl(int wastelandLevel) {
      this.provGD.wastelandLevel = wastelandLevel;

      for (int i = 0; i < this.getNeighProvincesSize(); i++) {
         if (this.getProvID() < this.getNeighProvinces(i)) {
            if (CFG.getMetProv(this.getProvID()) && CFG.getMetProv(this.getNeighProvinces(i))) {
               if (wastelandLevel >= 0) {
                  this.getProvBordersLandByLand(this.getNeighProvinces(i))
                     .setIsCivilizationBorder_Just(CFG.core.getProv(this.getNeighProvinces(i)).getWastelandLvl() < 0, this.getNeighProvinces(i));
               } else if (CFG.core.getProv(this.getNeighProvinces(i)).getWastelandLvl() >= 0) {
                  this.getProvBordersLandByLand(this.getNeighProvinces(i)).setIsCivilizationBorder_Just(true, this.getNeighProvinces(i));
               } else {
                  this.getProvBordersLandByLand(this.getNeighProvinces(i))
                     .setIsCivilizationBorder_Just(
                        CFG.core.getProv(this.getNeighProvinces(i)).getCivId() != CFG.core.getProv(this.getProvID()).getCivId(), this.getNeighProvinces(i)
                     );
               }
            } else if (!CFG.getMetProv(this.getProvID()) && !CFG.getMetProv(this.getNeighProvinces(i))) {
               this.getProvBordersLandByLand(this.getNeighProvinces(i)).setIsCivilizationBorder_Just(false, this.getNeighProvinces(i));
            } else {
               this.getProvBordersLandByLand(this.getNeighProvinces(i)).setIsCivilizationBorder_Just(true, this.getNeighProvinces(i));
            }

            if (CFG.getMetProv(this.getProvID()) && CFG.getMetProv(this.getNeighProvinces(i))) {
               this.getProvBordersLandByLand(this.getNeighProvinces(i))
                  .setIsWastelandBorder(wastelandLevel >= 0 || CFG.core.getProv(this.getNeighProvinces(i)).getWastelandLvl() >= 0, this.getProvID());
            } else {
               this.getProvBordersLandByLand(this.getNeighProvinces(i)).setIsWastelandBorder(false, this.getProvID());
            }
         } else {
            if (CFG.getMetProv(this.getProvID()) && CFG.getMetProv(this.getNeighProvinces(i))) {
               if (wastelandLevel >= 0) {
                  CFG.core
                     .getProv(this.getNeighProvinces(i))
                     .getProvBordersLandByLand(this.getProvID())
                     .setIsCivilizationBorder_Just(CFG.core.getProv(this.getNeighProvinces(i)).getWastelandLvl() < 0, this.getNeighProvinces(i));
               } else if (CFG.core.getProv(this.getNeighProvinces(i)).getWastelandLvl() >= 0) {
                  CFG.core
                     .getProv(this.getNeighProvinces(i))
                     .getProvBordersLandByLand(this.getProvID())
                     .setIsCivilizationBorder_Just(true, this.getNeighProvinces(i));
               } else {
                  CFG.core
                     .getProv(this.getNeighProvinces(i))
                     .getProvBordersLandByLand(this.getProvID())
                     .setIsCivilizationBorder_Just(
                        CFG.core.getProv(this.getNeighProvinces(i)).getCivId() != CFG.core.getProv(this.getProvID()).getCivId(), this.getNeighProvinces(i)
                     );
               }
            } else if (!CFG.getMetProv(this.getProvID()) && !CFG.getMetProv(this.getNeighProvinces(i))) {
               CFG.core
                  .getProv(this.getNeighProvinces(i))
                  .getProvBordersLandByLand(this.getProvID())
                  .setIsCivilizationBorder_Just(false, this.getNeighProvinces(i));
            } else {
               CFG.core
                  .getProv(this.getNeighProvinces(i))
                  .getProvBordersLandByLand(this.getProvID())
                  .setIsCivilizationBorder_Just(true, this.getNeighProvinces(i));
            }

            if (CFG.getMetProv(this.getProvID()) && CFG.getMetProv(this.getNeighProvinces(i))) {
               CFG.core
                  .getProv(this.getNeighProvinces(i))
                  .getProvBordersLandByLand(this.getProvID())
                  .setIsWastelandBorder(wastelandLevel >= 0 || CFG.core.getProv(this.getNeighProvinces(i)).getWastelandLvl() >= 0, this.getProvID());
            } else {
               CFG.core.getProv(this.getNeighProvinces(i)).getProvBordersLandByLand(this.getProvID()).setIsWastelandBorder(false, this.getProvID());
            }
         }
      }

      CFG.core.setuPRV(true);
   }

   public final String getName() {
      return this.provinceName.isEmpty() && this.getCitiesSize() > 0 ? this.getCit(0).getCityName() : this.provinceName;
   }

   public final String getProvName() {
      return this.provinceName.isEmpty() && this.getCitiesSize() > 0 ? this.getCit(0).getCityName() : this.provinceName;
   }

   public final String getProvNameUpperCase() {
      return this.sProvinceNameUpperCase;
   }

   public final void buildProvinceName() {
      if (this.provinceName.length() > 0) {
         this.provinceName = this.provinceName;
      } else if (this.getCitiesSize() > 0) {
         this.provinceName = this.getCit(0).getCityName();
      } else {
         try {
            this.provinceName = CFG.randomProvinceNames.get(CFG.oR.nextInt(CFG.randomProvinceNames.size()));
         } catch (Exception ex) {
            this.provinceName = "Province";
         }
      }

      this.sProvinceNameUpperCase = this.provinceName.toUpperCase();
      this.iProvinceNameLength_Minus1 = this.sProvinceNameUpperCase.length() - 1;
   }

   public final void setName(String sProvinceName) {
      this.provinceName = sProvinceName;
   }

   public final void setName2(String sProvinceName) {
      this.provinceName = sProvinceName;
      this.sProvinceNameUpperCase = sProvinceName.toUpperCase();
      this.iProvinceNameLength_Minus1 = this.sProvinceNameUpperCase.length() - 1;

      try {
         PNM.bPND(this.getProvID(), true);
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void setCivId(int nCivID, boolean conquered, boolean isInGame) {
      if (nCivID != this.getCivId()) {
         try {
            if (CFG.FOG_OF_WAR == 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(this.getProvID())) {
               this.fromCivID = -1;
            } else if (nCivID != 0) {
               this.fromCivID = this.provGD.armiesC.get(0).getCivID();
               this.updateColorTime = true;
            }
         } catch (NullPointerException ex) {
            if (nCivID != 0) {
               this.fromCivID = this.provGD.armiesC.get(0).getCivID();
               this.updateColorTime = true;
            }

            if (CFG.LOGs) {
               CFG.exceptionStack(ex);
            }
         }

         int oldCivID = this.provGD.armiesC.get(0).getCivID();
         this.provGD.armiesC.get(0).setCivID(nCivID);
         if (oldCivID != 0) {
            CFG.core.getCiv(oldCivID).removeProv(this.getProvID());
            CFG.core.getCiv(oldCivID).setUpdateRegions(true);
         } else {
            this.setTrueOwnerOfProv(nCivID);
         }

         if (nCivID != 0) {
            CFG.core.getCiv(nCivID).addProv(this.getProvID());
            CFG.core.getCiv(nCivID).setUpdateRegions(true);
         }

         this.updateProviBorder_OwnerAnimation();
         this.updateDrawArmyInProv();
         if (isInGame) {
            try {
               for (int i = 0; i < this.getNeighProvincesSize(); i++) {
                  CFG.core.getCiv(CFG.core.getProv(this.getNeighProvinces(i)).getCivId()).uFOL = true;
               }
            } catch (Exception var8) {
            }

            if (oldCivID != this.getCivId() && CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(oldCivID).getIdeology()).REVOLUTIONARY) {
               if (CFG.core.getCiv(oldCivID).getNumOfProvs() != 0) {
                  CFG.core.getCiv(oldCivID).civGD.iRevolt_LastTurnLostProvince = GameCalendar.TURNID;
               } else {
                  if (CFG.core.getCiv(oldCivID).getCapitalProvID() >= 0
                     && CFG.core.getCiv(oldCivID).getCapitalProvID() >= 0
                     && CFG.core.getProv(CFG.core.getCiv(oldCivID).getCapitalProvID()).getCivId() != oldCivID) {
                     for (int i = 0; i < CFG.core.getProv(CFG.core.getCiv(oldCivID).getCapitalProvID()).getCitiesSize(); i++) {
                        if (CFG.core.getProv(CFG.core.getCiv(oldCivID).getCapitalProvID()).getCit(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
                           CFG.core.getProv(CFG.core.getCiv(oldCivID).getCapitalProvID()).getCit(i).setCityLevel(CFG.getEditorCityLevel(1));
                        }
                     }
                  }

                  for (int i = 0; i < CFG.core.getCivsSize(); i++) {
                     if (CFG.core.getCivsAtWar(oldCivID, i)) {
                        CFG.core.whitePeace(oldCivID, i);
                     }
                  }
               }
            }

            if (CFG.FOG_OF_WAR > 0) {
               List<Integer> updateView = this.getUpdateView_SetCivID(oldCivID);

               for (int i = 0; i < updateView.size(); i++) {
                  this.updateFogOfWar(updateView.get(i));
               }
            }

            CFG.timelapseManager.addChange(this.getProvID(), nCivID, this.isOccupied());
         }

         if (conquered && oldCivID != this.getCivId()) {
            this.provGD.neighProvinceOfCivicWasLost = 0;
            if (CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(oldCivID).getIdeology()).REVOLUTIONARY) {
               this.setHappi(this.getHappi() * (0.96241F - CFG.oR.nextInt(92) / 1000.0F));
            } else {
               this.provGD.wasConquered = (byte)(this.getCivId() == this.getTrueOwnerOfProv() ? 3 : 4);
               CFG.core.getCiv(oldCivID).civGD.moveAtWar_ProvincesLostAndConquered_LastTurn--;
               CFG.core.getCiv(this.getCivId()).civGD.moveAtWar_ProvincesLostAndConquered_LastTurn++;
               if (this.isOccupied()) {
                  CFG.core.getCiv(this.getCivId()).civGD.numOfConqueredProvinces++;
                  CFG.core.addArmyExperience(this.getCivId(), GameValues.gvMilitary.ARMY_EXPERIENCE_PER_CONQUERED_PROVINCE);
                  if (CFG.core.getCiv(this.getCivId()).getIsPlayer()) {
                     for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                        if (CFG.core.getPlayer(i).getCivId() == this.getCivId()) {
                           try {
                              CFG.core.getPlayer(i).statsCiv.setConqueredProvinces(CFG.core.getPlayer(i).statsCiv.getConqueredProvs() + 1);
                           } catch (Exception ex) {
                              CFG.core.getPlayer(i).statsCiv = CFG.serviceRibbonMgr
                                 .loadStatistics_Civ(CFG.core.getCiv(CFG.core.getPlayer(i).getCivId()).getCivTag());
                              if (CFG.LOGs) {
                                 CFG.exceptionStack(ex);
                              }
                           }

                           if (CFG.serviceRibbonMgr.check_Request_ConquredProvinces(CFG.core.getPlayer(i).statsCiv.getConqueredProvs())) {
                              CFG.achievementGD = new Achievement_Data(
                                 CFG.core.getPlayer(i).getCivId(),
                                 CFG.core.getPlayer(i).statsCiv.sTag,
                                 CFG.lang.get("ConqueredProvinces") + ": ",
                                 "" + CFG.core.getPlayer(i).statsCiv.getConqueredProvs(),
                                 CFG.serviceRibbonMgr.getRequestProvinces_Level(CFG.core.getPlayer(i).statsCiv.getConqueredProvs()) - 1
                              );
                              CFG.achievementGD = new Achievement_Data(
                                 CFG.core.getPlayer(i).getCivId(),
                                 CFG.core.getPlayer(i).statsCiv.sTag,
                                 CFG.lang.get("ConqueredProvinces") + ": ",
                                 "" + CFG.core.getPlayer(i).statsCiv.getConqueredProvs(),
                                 CFG.serviceRibbonMgr.getRequestProvinces_Level(CFG.core.getPlayer(i).statsCiv.getConqueredProvs()) - 1
                              );
                              if (GameValues.gvInGame.ACHIEVEMENT_SERVICE_RIBBON_SAVE_GAME) {
                                 SaveGameManager.saveRequest = true;
                              }
                           }
                           break;
                        }
                     }
                  }
               }

               for (int i = 0; i < this.getNeighProvincesSize(); i++) {
                  if (CFG.core.getProv(this.getNeighProvinces(i)).getCivId() == oldCivID) {
                     this.provGD.neighProvinceOfCivicWasLost = 2;
                  }
               }
            }
         }
      }
   }

   public final void setLvlOfPort(int iPort) {
      this.provGD.iPort = iPort;
      if (iPort > 0) {
         this.setDrawCitiesInProv(true);
         if (this.getCivRegionID() >= 0 && this.getCivId() > 0) {
            try {
               CFG.core.getCiv(this.getCivId()).getCivRegion(this.getCivRegionID()).setSeaAccess_HavePort(true);
            } catch (IndexOutOfBoundsException var3) {
            }
         }
      }
   }

   public final int getLvlOfFarm() {
      return this.provGD.iFarm;
   }

   public final void setLvlOfFarm(int iFarm) {
      this.provGD.iFarm = iFarm;
   }

   public final int getLvlOfWorkshop() {
      return this.provGD.iWorkshop;
   }

   public final void setLvlOfWorkshop(int iWorkshop) {
      this.provGD.iWorkshop = iWorkshop;
   }

   public final int getLvlOfMarket() {
      return this.provGD.iMarket;
   }

   public final void setLvlOfMarket(int iMarket) {
      this.provGD.iMarket = iMarket;
   }

   public final int getLvlOfLibrary() {
      return this.provGD.iLibrary;
   }

   public final void setLvlOfLibrary(int iLibrary) {
      this.provGD.iLibrary = iLibrary;
   }

   public final int getLvlOfArmoury() {
      return this.provGD.iArmoury;
   }

   public final void setLvlOfArmoury(int iArmoury) {
      this.provGD.iArmoury = iArmoury;
      if (this.provGD.iArmoury > 0) {
         this.setDrawCitiesInProv(true);
      }
   }

   public final int getLvlOfSupply() {
      return this.provGD.iSupply;
   }

   public final void setLvlOfSupply(int iSupply) {
      this.provGD.iSupply = iSupply;
   }

   public final int getPortShiftPX() {
      try {
         return this.provincePort.getShiftX();
      } catch (NullPointerException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }

         return 0;
      }
   }

   public final int getPortShiftPY() {
      try {
         return this.provincePort.getShiftY();
      } catch (NullPointerException ex) {
         if (CFG.LOGs) {
            CFG.exceptionStack(ex);
         }

         return 0;
      }
   }

   public final int getPotential() {
      return this.iPotential;
   }

   public final int getPotentialRegion() {
      try {
         return CFG.core.getCiv(this.getCivId()).getCivRegion(this.getCivRegionID()).iAveragePotential;
      } catch (Exception ex) {
         return this.getPotential();
      }
   }

   public final int getRegion_NumOfProvinces() {
      try {
         return CFG.core.getCiv(this.getCivId()).getCivRegion(this.getCivRegionID()).getProvincesSize();
      } catch (Exception ex) {
         return 1;
      }
   }

   public final int getPotentialModified(int nCivID) {
      return (int)(
         this.iPotential * (this.getTrueOwnerOfProv() == nCivID ? CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_POTENTIAL_MODIFIED_OWN_LOST_PROVINCE : 1.0F)
      );
   }

   public final int getPotentialModified_WAR_MoveFrom(int nCivID) {
      int nProvinces = 0;
      int nPotential = 0;
      boolean rebels = false;

      try {
         for (int i = 0; i < this.getNeighProvincesSize(); i++) {
            if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(this.getNeighProvinces(i)).getCivId())) {
               if (CFG.core
                     .getCiv(CFG.core.getProv(this.getNeighProvinces(i)).getCivId())
                     .getCivRegion(CFG.core.getProv(this.getNeighProvinces(i)).getCivRegionID())
                     .getProvincesSize()
                  < CFG.core.getCiv(nCivID).civGD.civPers.WAR_CLOSE_REGION_PROVINCES) {
                  nPotential = (int)(
                     nPotential
                        + CFG.core.getProv(this.getNeighProvinces(i)).getPotential()
                           * CFG.core.getCiv(nCivID).civGD.civPers.WAR_CLOSE_REGION_EXTRA_SCORE
                           * (
                              CFG.core.getProv(this.getNeighProvinces(i)).getTrueOwnerOfProv() == nCivID
                                 ? CFG.core.getCiv(nCivID).civGD.civPers.VALUABLE_POTENTIAL_MODIFIED_OWN_LOST_PROVINCE
                                 : 1.0F
                           )
                  );
                  nProvinces++;
               }

               if (CFG.core.getProv(this.getNeighProvinces(i)).isOccupied()
                  && CFG.core.getCiv(CFG.core.getProv(this.getNeighProvinces(i)).getCivId()).getIdeology() == CFG.ideologiesMgr.REBELS_ID) {
                  rebels = true;
               }
            }
         }
      } catch (Exception ex) {
         return this.iPotential * (rebels ? 10 : 1);
      }

      return nProvinces > 0 ? (this.iPotential + nPotential / nProvinces) * (rebels ? 10 : 1) : this.iPotential * (rebels ? 10 : 1);
   }

   public final int getPotentialModified_WAR_MoveTo(int nCivID) {
      try {
         if (CFG.core.getCiv(this.getCivId()).getCivRegion(this.getCivRegionID()).getProvincesSize()
            < CFG.core.getCiv(nCivID).civGD.civPers.WAR_CLOSE_REGION_PROVINCES) {
            return (int)(
               this.getPotential()
                  * CFG.core.getCiv(nCivID).civGD.civPers.WAR_CLOSE_REGION_EXTRA_SCORE
                  * (CFG.core.getCiv(this.getCivId()).getIdeology() == CFG.ideologiesMgr.REBELS_ID ? 10 : 1)
            );
         }

         int ownProvinces = 0;
         int enemyProvinces = 0;

         for (int i = 0; i < this.getNeighProvincesSize(); i++) {
            if (CFG.core.isAlly(nCivID, CFG.core.getProv(this.getNeighProvinces(i)).getCivId())) {
               ownProvinces++;
            } else if (CFG.core.getCivsAtWar(nCivID, CFG.core.getProv(this.getNeighProvinces(i)).getCivId())) {
               enemyProvinces++;
            }
         }

         return enemyProvinces > 1 && ownProvinces == 1
            ? (int)(this.iPotential * 0.25F) * (CFG.core.getCiv(this.getCivId()).getIdeology() == CFG.ideologiesMgr.REBELS_ID ? 10 : 1)
            : this.iPotential * (CFG.core.getCiv(this.getCivId()).getIdeology() == CFG.ideologiesMgr.REBELS_ID ? 10 : 1);
      } catch (Exception ex) {
         return this.iPotential * (CFG.core.getCiv(this.getCivId()).getIdeology() == CFG.ideologiesMgr.REBELS_ID ? 10 : 1);
      }
   }

   public final void setPotential(int iPotential) {
      this.iPotential = iPotential;
   }

   public final void addPotentialP(int iPotential) {
      this.iPotential += iPotential;
   }

   public final int getDangerLvl() {
      return this.iDangerLevel;
   }

   public final void setDangerLvl(int iDangerLevel) {
      this.iDangerLevel = iDangerLevel;
   }

   public final int getDangerLevel_WithArmy() {
      return this.iDangerLevel_WithArmy;
   }

   public final void setDangerLevel_WithArmy(int iDangerLevel_WithArmy) {
      this.iDangerLevel_WithArmy = iDangerLevel_WithArmy;
   }

   public final void addDangerLvl(int iDangerLevel) {
      this.iDangerLevel += iDangerLevel;
   }

   public final int getArmyWasRecruited() {
      return this.iArmyWasRecruited;
   }

   public final void setArmyWasRecruited(int iArmyWasRecruited) {
      this.iArmyWasRecruited = (byte)iArmyWasRecruited;
   }

   public final int getNumOfNeighboringNeutralProvinces() {
      return this.iNumOfNeighboringNeutralProvinces;
   }

   public final void setNumOfNeighboringNeutralProvinces(int iNumOfNeighboringNeutralProvinces) {
      this.iNumOfNeighboringNeutralProvinces = (byte)iNumOfNeighboringNeutralProvinces;
   }

   public final void incNumOfNeighboringNeutralProvinces() {
      this.iNumOfNeighboringNeutralProvinces++;
   }

   public final boolean getBordersWithEnemy() {
      return this.bordersWithEnemy;
   }

   public final void setBordersWithEnemy(boolean bordersWithEnemy) {
      this.bordersWithEnemy = bordersWithEnemy;
   }

   public final int getWasAttacked() {
      return this.provGD.wasAttacked;
   }

   public final void setWasAttacked(int wasAttacked) {
      this.provGD.wasAttacked = (byte)Math.max(0, wasAttacked);
   }

   public final int getWasConquered() {
      return this.provGD.wasConquered;
   }

   public final void setWasConquered(byte wasConquered) {
      if (wasConquered < 0) {
         this.provGD.wasConquered = 0;
      } else {
         this.provGD.wasConquered = wasConquered;
      }
   }

   public final int getNeighProvinceOfCivWasLost() {
      return this.provGD.neighProvinceOfCivicWasLost;
   }

   public final void setNeighProvinceOfCivWasLost(byte neighProvinceOfCivWasLost) {
      if (neighProvinceOfCivWasLost < 0) {
         this.provGD.neighProvinceOfCivicWasLost = 0;
      } else {
         this.provGD.neighProvinceOfCivicWasLost = neighProvinceOfCivWasLost;
      }
   }

   public final boolean getIsPartOfHolyRomanEmpire() {
      return this.provGD.isPartOfHolyRomaEmpire;
   }

   public final void setIsPartOfHolyRomanEmpire(boolean isPartOfHolyRomaEmpire) {
      this.provGD.isPartOfHolyRomaEmpire = isPartOfHolyRomaEmpire;
   }

   public final float getProviStability() {
      return this.provinceStability;
   }

   public final void setProvinceStability(float nProvinceStability) {
      this.provinceStability = nProvinceStability;
   }

   public final void updateProvStability() {
      if (this.getCivId() == 0) {
         this.provinceStability = 1.0F;
      } else {
         this.provinceStability = 0.0F;
         this.provinceStability = this.provinceStability + this.updateStability_Score_Population();
         this.provinceStability = this.provinceStability - this.updateStability_Score_RevRisk();
         this.provinceStability = this.provinceStability + this.updateStability_Score_Core();
         this.provinceStability = this.provinceStability + this.updateStability_Score_Occupied();
         if (this.provinceStability < 1.0F) {
            this.provinceStability = this.provinceStability + this.updateStability_Score_Army();
         }

         this.provinceStability = Math.min(this.provinceStability, 1.0F);
         this.provinceStability = this.provinceStability - this.updateStability_Score_Disease();
         this.provinceStability = Math.max(this.provinceStability, 0.01F);
         if (!this.isOccupied()
            && CFG.core.getCiv(this.getCivId()).civGD.civPers.MIN_PROVINCE_STABILITY > this.provinceStability
            && GameValues.gvAiProvince.MIN_HAPPINESS_TO_ASSIMILATE_PROVINCE < this.getHappi()
            && !CFG.core.getCiv(this.getCivId()).isAssimilateOrganized(this.getProvID())) {
            CFG.core.getCiv(this.getCivId()).provincesWithLowStability.add(this.getProvID());
         }
      }
   }

   public final float updateStability_Score_Core() {
      return this.getCores().getHaveACore(this.getCivId()) ? GameValues.gvStability.STABILITY_CORE : 0.0F;
   }

   public final float updateStability_Score_Occupied() {
      return this.isOccupied() ? GameValues.gvStability.STABILITY_OCCUPIED * (0.85F + 0.2F * CFG.core.getCiv(this.getCivId()).getTechLevel()) : 0.0F;
   }

   public final float updateStability_Score_Disease() {
      return this.provGD.provincePlague != null ? GameValues.gvStability.STABILITY_DISEASE : 0.0F;
   }

   public final float updateStability_Score_RevRisk() {
      return GameValues.gvStability.STABILITY_REV_RISK * this.getRevRisk() + (this.provGD.iSupportRebelsSize > 0 ? 0.05F : 0.0F);
   }

   public final float updateStability_Score_Happiness() {
      if (this.getHappi() < GameValues.gvStability.STABILITY_HAPPINESS_MIN) {
         return this.isOccupied()
            ? 0.0F
            : GameValues.gvStability.STABILITY_HAPPINESS_MIN_LOWER_STABILITY * (GameValues.gvStability.STABILITY_HAPPINESS_MIN - this.getHappi());
      } else {
         return this.isOccupied()
            ? GameValues.gvStability.STABILITY_HAPPINESS * this.getHappi() / 2.0F
            : GameValues.gvStability.STABILITY_HAPPINESS * this.getHappi();
      }
   }

   public final float updateStability_Score_Army() {
      int tempNeighbooringArmy = 0;

      for (int i = 0; i < this.getNeighProvincesSize(); i++) {
         if (CFG.core.getProv(this.getNeighProvinces(i)).getCivId() == this.getCivId()) {
            tempNeighbooringArmy += CFG.core.getProvinceArmy(this.getNeighProvinces(i));
         }
      }

      return GameValues.gvStability.STABILITY_ARMY
         * Math.min(
            (CFG.core.getProvinceArmy(this.getProvID()) + tempNeighbooringArmy * GameValues.gvStability.STABILITY_ARMY_NEIGH_ARMY)
               / (this.getPop().getPops() / 15.97254F),
            1.0F
         );
   }

   public final float updateStability_Score_Population() {
      float out = 0.0F;
      int nOurPeople = 0;
      int largestGroup = 0;
      int totalPop = 0;

      for (int j = 0; j < this.getPop().getNatsSize(); j++) {
         if (this.getPop().getCivID(j) == this.getCivId()) {
            nOurPeople += this.getPop().getPopulationID(j);
         } else if (this.getPop().getCivID(j) == 0) {
            nOurPeople += (int)(this.getPop().getPopulationID(j) * 0.75F);
         } else if (largestGroup < this.getPop().getPopulationID(j)) {
            largestGroup = this.getPop().getPopulationID(j);
         }

         totalPop += this.getPop().getPopulationID(j);
      }

      if (nOurPeople < largestGroup) {
         out += GameValues.gvStability.STABILITY_LARGEST_GROUP * ((float)nOurPeople / largestGroup);
      } else {
         out += GameValues.gvStability.STABILITY_LARGEST_GROUP * ((float)largestGroup / nOurPeople);
      }

      return out + GameValues.gvStability.STABILITY_PERC_OF_TOTAL * ((float)nOurPeople / totalPop) * (0.725F + 0.275F * this.getHappi());
   }

   public final int getIsNotSuppliedForXTurns() {
      return this.provGD.isNotSuppliedForYTurns;
   }

   public final void setIsNotSuppliedForXTurns(int isNotSuppliedForXTurns) {
      this.provGD.isNotSuppliedForYTurns = isNotSuppliedForXTurns;
   }

   public final void updateIsNotSuppliedForXTurns() {
      if (!this.getIsSupplied() && !CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(this.getCivId()).getIdeology()).REVOLUTIONARY) {
         this.provGD.isNotSuppliedForYTurns++;
         if (CFG.core.getCiv(this.getCivId()).getIsPlayer()) {
            CFG.core.getCiv(this.getCivId()).getCivDiploGD().messageBox.addMessage(new Message_ProvincesNotSupplied(this.getCivId(), this.getProvID()));
         }

         if (this.provGD.isNotSuppliedForYTurns > GameValues.gvProvinceNotSupplied.NOT_SUPPLIED_PROVINCE_STARVATION_START_TURN_THRESHOLD) {
            for (int i = this.getCivsSize() - 1; i >= 0; i--) {
               if (this.getArmyID(i) > 0) {
                  int armyStrave = (int)Math.max(
                     Math.ceil(
                        this.getArmyID(i)
                           * GameValues.gvProvinceNotSupplied.NOT_SUPPLIED_PROVINCE_STARVATION_PENALTY_PER_TURN
                           * (this.provGD.isNotSuppliedForYTurns - GameValues.gvProvinceNotSupplied.NOT_SUPPLIED_PROVINCE_STARVATION_START_TURN_THRESHOLD)
                     ),
                     10.0
                  );
                  armyStrave = Math.min(armyStrave, this.getArmyID(i));
                  if (armyStrave > 0) {
                     CFG.core.getCiv(this.getCivId(i)).setNumberOfUnits(CFG.core.getCiv(this.getCivId(i)).getNumberOfUnits() - armyStrave);
                     this.updateArmy4(this.getCivId(i), this.getArmyID(i) - armyStrave);
                     if (CFG.core.getCiv(this.getCivId()).getIsPlayer()) {
                        CFG.core
                           .getCiv(this.getCivId())
                           .getCivDiploGD()
                           .messageBox
                           .addMessage(new Message_ProvincesNotSupplied_Straves(this.getCivId(), this.getProvID(), armyStrave));
                     }
                  }
               }
            }
         }

         if (this.provGD.isNotSuppliedForYTurns >= GameValues.gvProvinceNotSupplied.NOT_SUPPLIED_PROVINCE_LOSE_CONTROL_AFTER_TURNS
            && this.isOccupied()
            && CFG.core.getProvinceArmy(this.getProvID()) <= 0) {
            try {
               if (CFG.core.getCiv(this.getCivId()).getIsPlayer()) {
                  CFG.core
                     .getCiv(this.getCivId())
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(new Message_ProvincesNotSupplied_LostControl(this.getCivId(), this.getProvID()));
               }

               if (CFG.core.getCiv(this.getTrueOwnerOfProv()).getIsPlayer()) {
                  CFG.core
                     .getCiv(this.getTrueOwnerOfProv())
                     .getCivDiploGD()
                     .messageBox
                     .addMessage(new Message_ProvincesNotSupplied_LostControl_EnemyLost(this.getCivId(), this.getProvID()));
               }
            } catch (Exception var3) {
            }

            this.resetArmiesAll(0);
            this.setCivId(this.getTrueOwnerOfProv(), false, true);
            this.provGD.isNotSuppliedForYTurns = -1;
         }
      } else {
         this.provGD.isNotSuppliedForYTurns = -1;
      }
   }

   public final void updateDefensivePosition() {
      if (this.isOccupied() || !this.getIsSupplied()) {
         this.provGD.defPositionTurns = 0;
      } else if (this.getArmyID(0) > 0) {
         this.provGD.defPositionTurns++;
         if (this.provGD.defPositionTurns > GameValues.gvDefensivePosition.MAX_DEFENSIVE_POSITION) {
            this.provGD.defPositionTurns = GameValues.gvDefensivePosition.MAX_DEFENSIVE_POSITION;
         }
      } else {
         this.provGD.defPositionTurns = 0;
      }
   }

   public final int getDefensivePosition() {
      return Math.max(this.provGD.defPositionTurns, 0);
   }

   public final void updateNewColony() {
      if (this.provGD.iNewColonyBonus > 0) {
         this.provGD.iNewColonyBonus--;
         if (this.provGD.iNewColonyBonus == 5) {
            ColonizationManager.autoExpand(this.getProvID());
         }
      }
   }

   public final boolean civSupportsRebels(int nCivID) {
      for (int i = this.provGD.iSupportRebelsSize - 1; i >= 0; i--) {
         if (this.provGD.lSupportRebels.get(i).iByCivID == nCivID) {
            return true;
         }
      }

      return false;
   }
}
