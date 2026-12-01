package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.Menus.Info.Menu_InGame_ProvInfo;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.List;

public class MapBG {
   private List<Image> lGMI = new ArrayList<>();
   public int iGMIS = 0;
   public boolean gMD = true;
   private int iWidth = 1;
   private int iHeight = 1;
   private int iMaxDistance = 1;
   public int iBSX = 1;
   public int iBSY = 1;
   private int iWOSBG = 1;
   private int iHOSBG = 1;
   private int iWOSBGM = 1;
   private int iHOSBGM = 1;
   public int iMapScaleBG = 1;
   private Image minimapOverlay = null;
   private Image minimapCivs = null;
   public boolean requestToDisposeMinimap = false;
   private int iMinimapHeight;
   private int iMinimapWidth;
   public final int ALPHA_MINIMAPS = 220;
   public final float EXTRA_XY = 0.125F;
   public int iMinimapScaled_PosX = 0;
   public int iMinimapScaled_PosY = 0;
   public int iMinimapScaled_Width = 1;
   public int iMinimapScaled_Height = 1;
   public float fMinimapScaled_Scale = 1.0F;
   public boolean minimapIsBelowZero = false;
   private MapBG.WMP oWMP = null;
   private MapBG.WorldMap_Shaders worldMap_Shaders;

   public final void updateWM() {
      if (this.gMD) {
         if (CFG.map.getIsMapWorldMap(CFG.map.getActiveMapIDN())) {
            this.oWMP = new MapBG.WMP() {
               @Override
               public void dMP(SpriteBatch oSB, int nPosX, int nPosY) {
                  try {
                     if (CFG.map.getMpC().getSecondSideOfMap()) {
                        MapBG.this.lGMI
                           .get(1)
                           .drawO(
                              oSB,
                              nPosX
                                 - MapBG.this.getMapSc3()
                                 + MapBG.this.lGMI.get(0).getWidth()
                                 + MapBG.this.getWidthM()
                                 + MapBG.this.lGMI.get(0).getWidth() * MapBG.this.getMapSc3()
                                 - MapBG.this.lGMI.get(0).getWidth(),
                              nPosY + MapBG.this.lGMI.get(0).getHeight() * MapBG.this.getMapSc3() - MapBG.this.lGMI.get(0).getHeight(),
                              (float)MapBG.this.getMapSc3()
                           );
                        MapBG.this.lGMI
                           .get(0)
                           .drawO(
                              oSB,
                              nPosX + MapBG.this.getWidthM(),
                              nPosY + MapBG.this.lGMI.get(0).getHeight() * MapBG.this.getMapSc3() - MapBG.this.lGMI.get(0).getHeight(),
                              (float)MapBG.this.getMapSc3()
                           );
                     }

                     MapBG.this.lGMI
                        .get(1)
                        .drawO(
                           oSB,
                           nPosX
                              - MapBG.this.getMapSc3()
                              + MapBG.this.lGMI.get(0).getWidth()
                              + MapBG.this.lGMI.get(0).getWidth() * MapBG.this.getMapSc3()
                              - MapBG.this.lGMI.get(0).getWidth(),
                           nPosY + MapBG.this.lGMI.get(0).getHeight() * MapBG.this.getMapSc3() - MapBG.this.lGMI.get(0).getHeight(),
                           (float)MapBG.this.getMapSc3()
                        );
                     MapBG.this.lGMI
                        .get(0)
                        .drawO(
                           oSB,
                           nPosX,
                           nPosY + MapBG.this.lGMI.get(0).getHeight() * MapBG.this.getMapSc3() - MapBG.this.lGMI.get(0).getHeight(),
                           (float)MapBG.this.getMapSc3()
                        );
                     CFG.map.mpOv.dMO(oSB, nPosX, nPosY, 1.0F);
                  } catch (Exception var5) {
                  }
               }

               @Override
               public void dMPB(SpriteBatch oSB, int nPosX, int nPosY) {
                  IMGManager.getIMG(Images.mapBorder)
                     .draw2O(
                        oSB,
                        0,
                        nPosY - IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                        (int)Math.ceil(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc()),
                        IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -nPosX,
                        0
                     );
                  IMGManager.getIMG(Images.mapBorder)
                     .draw2O(
                        oSB,
                        0,
                        nPosY - IMGManager.getIMG(Images.mapBorder).getHeight() + MapBG.this.getHeightM(),
                        (int)Math.ceil(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc()),
                        IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -nPosX,
                        0,
                        0.0F,
                        false,
                        true
                     );
               }
            };
         } else {
            this.oWMP = new MapBG.WMP() {
               @Override
               public void dMP(SpriteBatch oSB, int nPosX, int nPosY) {
                  try {
                     MapBG.this.lGMI
                        .get(1)
                        .drawO(
                           oSB,
                           nPosX
                              - MapBG.this.getMapSc3()
                              + MapBG.this.lGMI.get(0).getWidth()
                              + MapBG.this.lGMI.get(0).getWidth() * MapBG.this.getMapSc3()
                              - MapBG.this.lGMI.get(0).getWidth(),
                           nPosY + MapBG.this.lGMI.get(0).getHeight() * MapBG.this.getMapSc3() - MapBG.this.lGMI.get(0).getHeight(),
                           (float)MapBG.this.getMapSc3()
                        );
                     MapBG.this.lGMI
                        .get(0)
                        .drawO(
                           oSB,
                           nPosX,
                           nPosY + MapBG.this.lGMI.get(0).getHeight() * MapBG.this.getMapSc3() - MapBG.this.lGMI.get(0).getHeight(),
                           (float)MapBG.this.getMapSc3()
                        );
                     CFG.map.mpOv.dMO(oSB, nPosX, nPosY, 1.0F);
                  } catch (Exception var5) {
                  }
               }

               @Override
               public void dMPB(SpriteBatch oSB, int nPosX, int nPosY) {
                  IMGManager.getIMG(Images.mapBorder)
                     .draw2O(
                        oSB,
                        0,
                        nPosY - IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                        (int)Math.ceil(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc()),
                        IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -nPosX,
                        0
                     );
                  IMGManager.getIMG(Images.mapBorder)
                     .draw2O(
                        oSB,
                        0,
                        nPosY - IMGManager.getIMG(Images.mapBorder).getHeight() + MapBG.this.getHeightM(),
                        (int)Math.ceil(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc()),
                        IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -nPosX,
                        0,
                        0.0F,
                        false,
                        true
                     );
                  if (-nPosY + (int)Math.ceil(CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc()) > MapBG.this.getHeightM()) {
                     IMGManager.getIMG(Images.mapBorder)
                        .draw2O(
                           oSB,
                           nPosX - IMGManager.getIMG(Images.mapBorder).getHeight(),
                           -IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                           MapBG.this.getHeightM() + nPosY,
                           IMGManager.getIMG(Images.mapBorder).getHeight(),
                           -nPosY,
                           0,
                           270.0F,
                           false,
                           true
                        );
                     IMGManager.getIMG(Images.mapBorder)
                        .draw2O(
                           oSB,
                           nPosX + MapBG.this.getWidthM(),
                           -IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                           MapBG.this.getHeightM() + nPosY,
                           IMGManager.getIMG(Images.mapBorder).getHeight(),
                           -nPosY,
                           0,
                           270.0F,
                           false,
                           false
                        );
                  } else {
                     IMGManager.getIMG(Images.mapBorder)
                        .draw2O(
                           oSB,
                           nPosX - IMGManager.getIMG(Images.mapBorder).getHeight(),
                           -IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                           (int)Math.ceil(CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc()),
                           IMGManager.getIMG(Images.mapBorder).getHeight(),
                           -nPosY,
                           0,
                           270.0F,
                           false,
                           true
                        );
                     IMGManager.getIMG(Images.mapBorder)
                        .draw2O(
                           oSB,
                           nPosX + MapBG.this.getWidthM(),
                           -IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                           (int)Math.ceil(CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc()),
                           IMGManager.getIMG(Images.mapBorder).getHeight(),
                           -nPosY,
                           0,
                           270.0F,
                           false,
                           false
                        );
                  }
               }
            };
         }
      } else if (CFG.map.getIsMapWorldMap(CFG.map.getActiveMapIDN())) {
         this.oWMP = new MapBG.WMP() {
            @Override
            public void dMP(SpriteBatch oSB, int nPosX, int nPosY) {
               try {
                  if (CFG.map.getMpC().getSecondSideOfMap()) {
                     int j = MapBG.this.iBSY - 1;
                     int currID = MapBG.this.iGMIS - 1;
                     int tempHeight = MapBG.this.getHeightM() - MapBG.this.iHOSBGM;

                     while (j >= 0) {
                        if (!CFG.core.inViewY(tempHeight, tempHeight + MapBG.this.iHOSBGM)) {
                           currID -= MapBG.this.iBSX;
                        } else {
                           int tempWidth = MapBG.this.getWidthM() * 2;

                           for (int i = MapBG.this.iBSX - 1; i >= 0; i--) {
                              if (CFG.core.inViewX(tempWidth - MapBG.this.iWOSBGM, tempWidth) || CFG.core.inViewX2(tempWidth - MapBG.this.iWOSBGM, tempWidth)) {
                                 MapBG.this.lGMI
                                    .get(currID)
                                    .draw(oSB, nPosX + tempWidth - MapBG.this.iWOSBGM, nPosY + tempHeight, (float)MapBG.this.iMapScaleBG);
                              }

                              tempWidth -= MapBG.this.iWOSBGM;
                              currID--;
                           }
                        }

                        tempHeight -= MapBG.this.iHOSBGM;
                        j--;
                     }
                  }

                  int j = MapBG.this.iBSY - 1;
                  int currID = MapBG.this.iGMIS - 1;
                  int tempHeight = MapBG.this.getHeightM() - MapBG.this.iHOSBGM;

                  while (j >= 0) {
                     if (!CFG.core.inViewY(tempHeight, tempHeight + MapBG.this.iHOSBGM)) {
                        currID -= MapBG.this.iBSX;
                     } else {
                        int tempWidth = MapBG.this.getWidthM();

                        for (int i = MapBG.this.iBSX - 1; i >= 0; i--) {
                           if (CFG.core.inViewX(tempWidth - MapBG.this.iWOSBGM, tempWidth) || CFG.core.inViewX2(tempWidth - MapBG.this.iWOSBGM, tempWidth)) {
                              MapBG.this.lGMI.get(currID).draw(oSB, nPosX + tempWidth - MapBG.this.iWOSBGM, nPosY + tempHeight, (float)MapBG.this.iMapScaleBG);
                           }

                           tempWidth -= MapBG.this.iWOSBGM;
                           currID--;
                        }
                     }

                     tempHeight -= MapBG.this.iHOSBGM;
                     j--;
                  }

                  CFG.map.mpOv.dMO(oSB, nPosX, nPosY, 1.0F);
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }

            @Override
            public void dMPB(SpriteBatch oSB, int nPosX, int nPosY) {
               IMGManager.getIMG(Images.mapBorder)
                  .draw2O(
                     oSB,
                     0,
                     nPosY - IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                     (int)Math.ceil(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc()),
                     IMGManager.getIMG(Images.mapBorder).getHeight(),
                     -nPosX,
                     0
                  );
               IMGManager.getIMG(Images.mapBorder)
                  .draw2O(
                     oSB,
                     0,
                     nPosY - IMGManager.getIMG(Images.mapBorder).getHeight() + MapBG.this.getHeightM(),
                     (int)Math.ceil(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc()),
                     IMGManager.getIMG(Images.mapBorder).getHeight(),
                     -nPosX,
                     0,
                     0.0F,
                     false,
                     true
                  );
            }
         };
      } else {
         this.oWMP = new MapBG.WMP() {
            @Override
            public void dMP(SpriteBatch oSB, int nPosX, int nPosY) {
               try {
                  int j = MapBG.this.iBSY - 1;
                  int currID = MapBG.this.iGMIS - 1;
                  int tempHeight = MapBG.this.getHeightM() - MapBG.this.iHOSBGM;

                  while (j >= 0) {
                     if (!CFG.core.inViewY(tempHeight, tempHeight + MapBG.this.iHOSBGM)) {
                        currID -= MapBG.this.iBSX;
                     } else {
                        int tempWidth = MapBG.this.getWidthM();

                        for (int i = MapBG.this.iBSX - 1; i >= 0; i--) {
                           if (CFG.core.inViewX(tempWidth - MapBG.this.iWOSBGM, tempWidth) || CFG.core.inViewX2(tempWidth - MapBG.this.iWOSBGM, tempWidth)) {
                              MapBG.this.lGMI.get(currID).draw(oSB, nPosX + tempWidth - MapBG.this.iWOSBGM, nPosY + tempHeight, (float)MapBG.this.iMapScaleBG);
                           }

                           tempWidth -= MapBG.this.iWOSBGM;
                           currID--;
                        }
                     }

                     tempHeight -= MapBG.this.iHOSBGM;
                     j--;
                  }

                  CFG.map.mpOv.dMO(oSB, nPosX, nPosY, 1.0F);
               } catch (IndexOutOfBoundsException var9) {
               }
            }

            @Override
            public void dMPB(SpriteBatch oSB, int nPosX, int nPosY) {
               IMGManager.getIMG(Images.mapBorder)
                  .draw2O(
                     oSB,
                     0,
                     nPosY - IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                     (int)Math.ceil(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc()),
                     IMGManager.getIMG(Images.mapBorder).getHeight(),
                     -nPosX,
                     0
                  );
               IMGManager.getIMG(Images.mapBorder)
                  .draw2O(
                     oSB,
                     0,
                     nPosY - IMGManager.getIMG(Images.mapBorder).getHeight() + MapBG.this.getHeightM(),
                     (int)Math.ceil(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc()),
                     IMGManager.getIMG(Images.mapBorder).getHeight(),
                     -nPosX,
                     0,
                     0.0F,
                     false,
                     true
                  );
               if (-nPosY + (int)Math.ceil(CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc()) > MapBG.this.getHeightM()) {
                  IMGManager.getIMG(Images.mapBorder)
                     .draw2O(
                        oSB,
                        nPosX - IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                        MapBG.this.getHeightM() + nPosY,
                        IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -nPosY,
                        0,
                        270.0F,
                        false,
                        true
                     );
                  IMGManager.getIMG(Images.mapBorder)
                     .draw2O(
                        oSB,
                        nPosX + MapBG.this.getWidthM(),
                        -IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                        MapBG.this.getHeightM() + nPosY,
                        IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -nPosY,
                        0,
                        270.0F,
                        false,
                        false
                     );
               } else {
                  IMGManager.getIMG(Images.mapBorder)
                     .draw2O(
                        oSB,
                        nPosX - IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                        (int)Math.ceil(CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc()),
                        IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -nPosY,
                        0,
                        270.0F,
                        false,
                        true
                     );
                  IMGManager.getIMG(Images.mapBorder)
                     .draw2O(
                        oSB,
                        nPosX + MapBG.this.getWidthM(),
                        -IMGManager.getIMG(Images.mapBorder).getHeight() * 2,
                        (int)Math.ceil(CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc()),
                        IMGManager.getIMG(Images.mapBorder).getHeight(),
                        -nPosY,
                        0,
                        270.0F,
                        false,
                        false
                     );
               }
            }
         };
      }
   }

   public final void updateWorldMap_Shaders() {
      if (!CFG.menus.getInNextPlayerTurn()
         && !CFG.menus.getInVictory()
         && !CFG.menus.getInGame_Formable_Civ_Provinces()
         && !CFG.menus.getInGame_FormAnimation()
         && (!CFG.menus.getInGame_CreateAVassal() || CFG.VIEW_SHOW_VALUES)
         && (
            !CFG.menus.getInGameView()
               || CFG.gameAction.getActiveTurnStateID() != GameAction.TurnStates.LOAD_AI_RTO
                  && !CFG.menus.getInGameView_Options()
                  && !CFG.menus.getInGameView_EndOfGame()
                  && MapModesManager.VIEW_IMPERIAL_MODE != CFG.mapModesManager.getActiveMapModeID()
                  && MapModesManager.VIEW_DISEASES_MODE != CFG.mapModesManager.getActiveMapModeID()
         )
         && !CFG.menus.getInSelectLanguage()) {
         this.worldMap_Shaders = new MapBG.WorldMap_Shaders() {
            @Override
            public void drawMap(SpriteBatch oSB, int nPosX, int nPosY) {
               MapBG.this.oWMP.dMP(oSB, nPosX, nPosY);
            }
         };
      } else {
         this.worldMap_Shaders = new MapBG.WorldMap_Shaders() {
            @Override
            public void drawMap(SpriteBatch oSB, int nPosX, int nPosY) {
               oSB.setShader(AoCGame.nextPlayerTurnShdr);
               MapBG.this.oWMP.dMP(oSB, nPosX, nPosY);
               oSB.setShader(AoCGame.shaderDef);
            }
         };
      }
   }

   public final void drawMap(SpriteBatch oSB, int nPosX, int nPosY) {
      this.worldMap_Shaders.drawMap(oSB, nPosX, nPosY);
      CFG.updateColorDashed();
   }

   public final void drawMapBorder(SpriteBatch oSB, int nPosX, int nPosY) {
      this.oWMP.dMPB(oSB, nPosX, nPosY);
   }

   public final void drawMap(SpriteBatch oSB, int nPosX, int nPosY, float scale) {
      if (this.lGMI.size() == 2) {
         scale *= this.getMapSc3();
         this.lGMI
            .get(1)
            .drawO(
               oSB,
               nPosX - 1 + this.lGMI.get(0).getWidth() + (int)(this.lGMI.get(0).getWidth() * scale) - this.lGMI.get(0).getWidth(),
               nPosY + (int)(this.lGMI.get(0).getHeight() * scale) - this.lGMI.get(0).getHeight(),
               scale
            );
         this.lGMI.get(0).drawO(oSB, nPosX, nPosY + (int)(this.lGMI.get(0).getHeight() * scale) - this.lGMI.get(0).getHeight(), scale);
      } else {
         scale *= this.getMapExtraScale();
         int tempWidth = 0;
         int j = this.iBSY - 1;
         int currID = this.iGMIS - 1;
         int tempHeight = (int)(
            this.getHeightM() / CFG.map.getMapScale(CFG.map.getActiveMapIDN()) * scale - this.iHOSBGM / CFG.map.getMapScale(CFG.map.getActiveMapIDN()) * scale
         );

         while (j >= 0) {
            tempWidth = (int)(this.getWidthM() / CFG.map.getMapScale(CFG.map.getActiveMapIDN()) * scale);

            for (int i = this.iBSX - 1; i >= 0; i--) {
               this.lGMI
                  .get(currID)
                  .draw(oSB, nPosX + tempWidth - (int)(this.iWOSBGM / CFG.map.getMapScale(CFG.map.getActiveMapIDN()) * scale), nPosY + tempHeight, scale);
               tempWidth = (int)(tempWidth - this.iWOSBGM / CFG.map.getMapScale(CFG.map.getActiveMapIDN()) * scale);
               currID--;
            }

            tempHeight = (int)(tempHeight - this.iHOSBGM / CFG.map.getMapScale(CFG.map.getActiveMapIDN()) * scale);
            j--;
         }
      }
   }

   public final void drawMinimapTexture(SpriteBatch oSB, int nPosX, int nPosY) {
      try {
         oSB.setColor(Color.WHITE);
         this.minimapCivs.drawO(oSB, nPosX, nPosY, false, true);
      } catch (NullPointerException eNull) {
         CFG.setRenderO(true);
      }
   }

   public final void drawMinimapTexture_Generate(SpriteBatch oSB) {
      if (this.minimapCivs == null && !this.lGMI.isEmpty() && !CFG.menus.getIn_InitMenu() && !CFG.menus.getInLoadMap() && !CFG.menus.getInLoadSave()) {
         try {
            try {
               oSB.flush();
               ScissorStack.popScissors();
            } catch (IllegalStateException var22) {
            }

            oSB.end();
            this.minimapIsBelowZero = false;
            int tMinX = this.getWidthM();
            int tMaxX = -this.getWidthM();
            int tMinY = this.getHeightM();
            int tMaxY = 0;
            int numOfProvinces = 0;
            if (CFG.FOG_OF_WAR != 2) {
               for (int i = 0; i < CFG.core.getProvinSize(); i++) {
                  if (!CFG.core.getProv(i).getSeaProv() && CFG.core.getProv(i).getWastelandLvl() < 0) {
                     numOfProvinces++;
                     if (CFG.core.getProv(i).getMiX2() < tMinX) {
                        tMinX = CFG.core.getProv(i).getMiX2();
                     }

                     if (CFG.core.getProv(i).getMaX7() > tMaxX) {
                        tMaxX = CFG.core.getProv(i).getMaX7();
                     }

                     if (CFG.core.getProv(i).getMiY4() < tMinY) {
                        tMinY = CFG.core.getProv(i).getMiY4();
                     }

                     if (CFG.core.getProv(i).getMaY6() > tMaxY) {
                        tMaxY = CFG.core.getProv(i).getMaY6();
                     }
                  }
               }
            } else {
               for (int i = 0; i < CFG.core.getProvinSize(); i++) {
                  try {
                     if (!CFG.core.getProv(i).getSeaProv() && CFG.core.getProv(i).getWastelandLvl() < 0 && CFG.getMetProv(i)) {
                        numOfProvinces++;
                        if (CFG.core.getProv(i).getMiX2() < tMinX) {
                           tMinX = CFG.core.getProv(i).getMiX2();
                        }

                        if (CFG.core.getProv(i).getMaX7() > tMaxX) {
                           tMaxX = CFG.core.getProv(i).getMaX7();
                        }

                        if (CFG.core.getProv(i).getMiY4() < tMinY) {
                           tMinY = CFG.core.getProv(i).getMiY4();
                        }

                        if (CFG.core.getProv(i).getMaY6() > tMaxY) {
                           tMaxY = CFG.core.getProv(i).getMaY6();
                        }
                     }
                  } catch (NullPointerException ex) {
                     if (!CFG.core.getProv(i).getSeaProv() && CFG.core.getProv(i).getWastelandLvl() < 0) {
                        if (CFG.core.getProv(i).getMiX2() < tMinX) {
                           tMinX = CFG.core.getProv(i).getMiX2();
                        }

                        if (CFG.core.getProv(i).getMaX7() > tMaxX) {
                           tMaxX = CFG.core.getProv(i).getMaX7();
                        }

                        if (CFG.core.getProv(i).getMiY4() < tMinY) {
                           tMinY = CFG.core.getProv(i).getMiY4();
                        }

                        if (CFG.core.getProv(i).getMaY6() > tMaxY) {
                           tMaxY = CFG.core.getProv(i).getMaY6();
                        }
                     }
                  }
               }
            }

            if (numOfProvinces == 0) {
               tMinX = 0;
               tMinY = 0;
               tMaxX = this.getWidthM();
               tMaxY = this.getHeightM();
            }

            int tempExtra = (int)((tMaxX - tMinX) * 0.125F);
            tMinX -= tempExtra;
            tMaxX += tempExtra;
            tempExtra = (int)((tMaxY - tMinY) * 0.125F);
            tMinY -= tempExtra;
            tMaxY += tempExtra;
            if (tMinY < 0) {
               tMinY = 0;
            }

            int tPosX = 0;
            int tPosY = 0;
            float tScale = 1.0F;
            tPosX = tMinX;
            tPosY = tMinY;
            tScale = Math.max((float)(tMaxX - tMinX) / this.getWidthM(), (float)(tMaxY - tMinY) / this.getHeightM());
            int tWidth = tMaxX - tMinX;
            int tHeight = tMaxY - tMinY;
            if ((float)(tMaxX - tMinX) / this.getWidthM() >= (float)(tMaxY - tMinY) / this.getHeightM()) {
               tHeight = (int)((float)(tMaxX - tMinX) / this.getWidthM() * this.getHeightM());
               tPosY = tMinY + (tMaxY - tMinY) / 2 - tHeight / 2;
               tScale = this.getHeightM() / ((float)(tMaxX - tMinX) / this.getWidthM() * this.getHeightM());
            } else {
               tWidth = (int)((float)(tMaxY - tMinY) / this.getHeightM() * this.getWidthM());
               tPosX = tMinX + (tMaxX - tMinX) / 2 - tWidth / 2;
               tScale = this.getWidthM() / ((float)(tMaxY - tMinY) / this.getHeightM() * this.getWidthM());
            }

            tPosY = Math.max(0, tPosY);
            if ((float)tWidth / this.getWidthM() >= 0.95F || (float)tHeight / this.getHeightM() >= 0.95F || tMinY < 0 || tMaxY >= this.getHeightM()) {
               tPosX = 0;
               tPosY = 0;
               tScale = 1.0F;
               tWidth = this.getWidthM();
               tHeight = this.getHeightM();
            }

            this.iMinimapScaled_PosX = tPosX;
            this.iMinimapScaled_PosY = tPosY;
            this.iMinimapScaled_Width = tWidth;
            this.iMinimapScaled_Height = tHeight;
            this.fMinimapScaled_Scale = tScale;
            AoCGame.viewport
               .setWorldSize(
                  CFG.GAMEWIDTH * ((float)CFG.map.getMpB().getWidthM() / this.getMinimapWidth()),
                  CFG.GAMEHEIGHT * ((float)CFG.map.getMpB().getHeightM() / this.getMinimapHeight())
               );
            AoCGame.viewport.apply();
            AoCGame.cameraOrt
               .setToOrtho(
                  true,
                  CFG.GAMEWIDTH * ((float)CFG.map.getMpB().getWidthM() / this.getMinimapWidth()),
                  -(CFG.GAMEHEIGHT * ((float)CFG.map.getMpB().getHeightM() / this.getMinimapHeight()))
               );
            oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
            oSB.begin();
            Rectangle clipBounds = new Rectangle(0.0F, CFG.GAMEHEIGHT, this.getMinimapWidth(), -this.getMinimapHeight());
            oSB.flush();
            ScissorStack.pushScissors(clipBounds);
            oSB.setColor(Color.BLACK);
            IMGManager.getIMG(Images.pix255).drawO(oSB, 0, 0, this.getMinimapWidth(), this.getMinimapHeight());
            oSB.setColor(Color.WHITE);
            oSB.setColor(Color.WHITE);
            if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
               CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
            } else {
               CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale);
            }

            float nScale = tScale;
            if (CFG.FOG_OF_WAR == 2) {
               CFG.core.drawProvinces_FogOfWarDiscovery(oSB, -((int)(tPosX * nScale)), -((int)(tPosY * nScale)), nScale, 220);
            } else {
               CFG.core.drawProvinces(oSB, -((int)(tPosX * nScale)), -((int)(tPosY * nScale)), nScale, 220);
            }

            if (tPosX + this.getWidthM() * tScale > this.getWidthM()) {
               if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
                  CFG.map
                     .getMpB()
                     .drawMap(oSB, -((int)(tPosX * tScale)) + (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
               } else {
                  CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)) + (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale);
               }

               if (CFG.FOG_OF_WAR == 2) {
                  CFG.core
                     .drawProvinces_FogOfWarDiscovery(oSB, -((int)(tPosX * nScale)) + (int)(this.getWidthM() * nScale), -((int)(tPosY * nScale)), nScale, 220);
               } else {
                  CFG.core.drawProvinces(oSB, -((int)(tPosX * nScale)) + (int)(this.getWidthM() * nScale), -((int)(tPosY * nScale)), nScale, 220);
               }
            }

            if (tPosX < 0) {
               if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
                  CFG.map
                     .getMpB()
                     .drawMap(oSB, -((int)(tPosX * tScale)) - (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
               } else {
                  CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)) - (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale);
               }

               if (CFG.FOG_OF_WAR == 2) {
                  CFG.core
                     .drawProvinces_FogOfWarDiscovery(oSB, -((int)(tPosX * nScale)) - (int)(this.getWidthM() * nScale), -((int)(tPosY * nScale)), nScale, 220);
               } else {
                  CFG.core.drawProvinces(oSB, -((int)(tPosX * nScale)) - (int)(this.getWidthM() * nScale), -((int)(tPosY * nScale)), nScale, 220);
               }

               this.minimapIsBelowZero = true;
            }

            try {
               oSB.flush();
               ScissorStack.popScissors();
            } catch (IllegalStateException var21) {
            }

            oSB.end();
         } finally {
            AoCGame.viewport.setWorldSize(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc(), CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc());
            AoCGame.viewport.apply();
            AoCGame.cameraOrt.setToOrtho(true, CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc(), -CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc());
            oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
            oSB.begin();
            this.minimapCivs = new Image(
               new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - this.getMinimapHeight(), this.getMinimapWidth(), this.getMinimapHeight()))
            );
            oSB.setColor(Color.BLACK);
            IMGManager.getIMG(Images.pix255).drawO(oSB, 0, 0, this.getMinimapWidth(), this.getMinimapHeight());
            oSB.setColor(Color.WHITE);
            CFG.setRenderO(true);
            oSB.end();
            AoCGame.viewport.setWorldSize(CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc(), CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc());
            AoCGame.viewport.apply();
            AoCGame.cameraOrt.setToOrtho(true, CFG.GAMEWIDTH / CFG.map.getMpS().getCurrSc(), -CFG.GAMEHEIGHT / CFG.map.getMpS().getCurrSc());
            oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
            oSB.begin();
            oSB.setShader(AoCGame.shaderDef);
         }
      }
   }

   public final Image getScenarioMinimapPreviewTexture(SpriteBatch oSB) {
      int tempMinimapHeight = CFG.PREVIEW_HEIGHT;
      float tempScaleY = this.getHeightM() / (tempMinimapHeight - 2.0F);
      int tempMinimapWidth = (int)(this.getWidthM() / tempScaleY);

      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var15) {
      }

      oSB.end();
      int tMinX = this.getWidthM();
      int tMaxX = -this.getWidthM();
      int tMinY = this.getHeightM();
      int tMaxY = 0;

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv() && CFG.core.getProv(i).getWastelandLvl() < 0) {
            if (CFG.core.getProv(i).getMiX2() < tMinX) {
               tMinX = CFG.core.getProv(i).getMiX2();
            }

            if (CFG.core.getProv(i).getMaX7() > tMaxX) {
               tMaxX = CFG.core.getProv(i).getMaX7();
            }

            if (CFG.core.getProv(i).getMiY4() < tMinY) {
               tMinY = CFG.core.getProv(i).getMiY4();
            }

            if (CFG.core.getProv(i).getMaY6() > tMaxY) {
               tMaxY = CFG.core.getProv(i).getMaY6();
            }
         }
      }

      int tempExtra = (int)((tMaxX - tMinX) * 0.125F);
      tMinX -= tempExtra;
      tMaxX += tempExtra;
      tempExtra = (int)((tMaxY - tMinY) * 0.125F);
      tMinY -= tempExtra;
      tMaxY += tempExtra;
      if (tMinY < 0) {
         tMinY = 0;
      }

      int tPosX = 0;
      int tPosY = 0;
      float tScale = 1.0F;
      tPosX = tMinX;
      tPosY = tMinY;
      tScale = Math.max((float)(tMaxX - tMinX) / this.getWidthM(), (float)(tMaxY - tMinY) / this.getHeightM());
      int tWidth = tMaxX - tMinX;
      int tHeight = tMaxY - tMinY;
      if ((float)(tMaxX - tMinX) / this.getWidthM() >= (float)(tMaxY - tMinY) / this.getHeightM()) {
         tHeight = (int)((float)(tMaxX - tMinX) / this.getWidthM() * this.getHeightM());
         tPosY = tMinY + (tMaxY - tMinY) / 2 - tHeight / 2;
         tScale = this.getHeightM() / ((float)(tMaxX - tMinX) / this.getWidthM() * this.getHeightM());
      } else {
         tWidth = (int)((float)(tMaxY - tMinY) / this.getHeightM() * this.getWidthM());
         tPosX = tMinX + (tMaxX - tMinX) / 2 - tWidth / 2;
         tScale = this.getWidthM() / ((float)(tMaxY - tMinY) / this.getHeightM() * this.getWidthM());
      }

      if ((float)tWidth / this.getWidthM() >= 0.95F || (float)tHeight / this.getHeightM() >= 0.95F || tMinY < 0 || tMaxY >= this.getHeightM()) {
         tPosX = 0;
         tPosY = 0;
         tScale = 1.0F;
      }

      AoCGame.viewport
         .setWorldSize(
            CFG.GAMEWIDTH * ((float)CFG.map.getMpB().getWidthM() / tempMinimapWidth),
            CFG.GAMEHEIGHT * ((float)CFG.map.getMpB().getHeightM() / tempMinimapHeight)
         );
      AoCGame.viewport.apply();
      AoCGame.cameraOrt
         .setToOrtho(
            true,
            CFG.GAMEWIDTH * ((float)CFG.map.getMpB().getWidthM() / tempMinimapWidth),
            -(CFG.GAMEHEIGHT * ((float)CFG.map.getMpB().getHeightM() / tempMinimapHeight))
         );
      oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
      oSB.begin();
      oSB.setColor(Color.WHITE);
      if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
         CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
      } else {
         CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale);
      }

      CFG.core.drawProvinces(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale, 220);
      if (tPosX + this.getWidthM() * tScale > this.getWidthM()) {
         if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
            CFG.map
               .getMpB()
               .drawMap(oSB, -((int)(tPosX * tScale)) + (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
         } else {
            CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)) + (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale);
         }

         CFG.core.drawProvinces(oSB, -((int)(tPosX * tScale)) + (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale, 220);
      }

      if (tPosX < 0) {
         if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
            CFG.map
               .getMpB()
               .drawMap(oSB, -((int)(tPosX * tScale)) - (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
         } else {
            CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)) - (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale);
         }

         CFG.core.drawProvinces(oSB, -((int)(tPosX * tScale)) - (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale, 220);
      }

      oSB.end();
      AoCGame.cameraOrt.setToOrtho(false, CFG.GAMEWIDTH, -CFG.GAMEHEIGHT);
      AoCGame.viewport.setWorldSize(CFG.GAMEWIDTH, CFG.GAMEHEIGHT);
      AoCGame.viewport.apply();
      oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
      oSB.begin();
      return new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - tempMinimapHeight, tempMinimapWidth, tempMinimapHeight)));
   }

   public final void saveScenarioMinimapPreviewTexture(SpriteBatch oSB) {
      int tempMinimapHeight = CFG.PREVIEW_HEIGHT;
      float tempScaleY = this.getHeightM() / (tempMinimapHeight - 2.0F);
      int tempMinimapWidth = (int)(this.getWidthM() / tempScaleY);

      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var23) {
      }

      oSB.end();
      int tMinX = this.getWidthM();
      int tMaxX = -this.getWidthM();
      int tMinY = this.getHeightM();
      int tMaxY = 0;

      for (int i = 0; i < CFG.core.getProvinSize(); i++) {
         if (!CFG.core.getProv(i).getSeaProv() && CFG.core.getProv(i).getWastelandLvl() < 0) {
            if (CFG.core.getProv(i).getMiX2() < tMinX) {
               tMinX = CFG.core.getProv(i).getMiX2();
            }

            if (CFG.core.getProv(i).getMaX7() > tMaxX) {
               tMaxX = CFG.core.getProv(i).getMaX7();
            }

            if (CFG.core.getProv(i).getMiY4() < tMinY) {
               tMinY = CFG.core.getProv(i).getMiY4();
            }

            if (CFG.core.getProv(i).getMaY6() > tMaxY) {
               tMaxY = CFG.core.getProv(i).getMaY6();
            }
         }
      }

      int tempExtra = (int)((tMaxX - tMinX) * 0.125F);
      tMinX -= tempExtra;
      tMaxX += tempExtra;
      tempExtra = (int)((tMaxY - tMinY) * 0.125F);
      tMinY -= tempExtra;
      tMaxY += tempExtra;
      if (tMinY < 0) {
         tMinY = 0;
      }

      int tPosX = 0;
      int tPosY = 0;
      float tScale = 1.0F;
      tPosX = tMinX;
      tPosY = tMinY;
      tScale = Math.max((float)(tMaxX - tMinX) / this.getWidthM(), (float)(tMaxY - tMinY) / this.getHeightM());
      int tWidth = tMaxX - tMinX;
      int tHeight = tMaxY - tMinY;
      if ((float)(tMaxX - tMinX) / this.getWidthM() >= (float)(tMaxY - tMinY) / this.getHeightM()) {
         tHeight = (int)((float)(tMaxX - tMinX) / this.getWidthM() * this.getHeightM());
         tPosY = tMinY + (tMaxY - tMinY) / 2 - tHeight / 2;
         tScale = this.getHeightM() / ((float)(tMaxX - tMinX) / this.getWidthM() * this.getHeightM());
      } else {
         tWidth = (int)((float)(tMaxY - tMinY) / this.getHeightM() * this.getWidthM());
         tPosX = tMinX + (tMaxX - tMinX) / 2 - tWidth / 2;
         tScale = this.getWidthM() / ((float)(tMaxY - tMinY) / this.getHeightM() * this.getWidthM());
      }

      if ((float)tWidth / this.getWidthM() >= 0.95F || (float)tHeight / this.getHeightM() >= 0.95F || tMinY < 0 || tMaxY >= this.getHeightM()) {
         tPosX = 0;
         tPosY = 0;
         tScale = 1.0F;
      }

      AoCGame.viewport
         .setWorldSize(
            CFG.GAMEWIDTH * ((float)CFG.map.getMpB().getWidthM() / tempMinimapWidth),
            CFG.GAMEHEIGHT * ((float)CFG.map.getMpB().getHeightM() / tempMinimapHeight)
         );
      AoCGame.viewport.apply();
      AoCGame.cameraOrt
         .setToOrtho(
            true,
            CFG.GAMEWIDTH * ((float)CFG.map.getMpB().getWidthM() / tempMinimapWidth),
            -(CFG.GAMEHEIGHT * ((float)CFG.map.getMpB().getHeightM() / tempMinimapHeight))
         );
      oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
      oSB.begin();
      oSB.setColor(Color.WHITE);
      if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
         CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
      } else {
         CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale);
      }

      CFG.core.drawProvinces(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale, 220);
      if (tPosX + this.getWidthM() * tScale > this.getWidthM()) {
         if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
            CFG.map
               .getMpB()
               .drawMap(oSB, -((int)(tPosX * tScale)) + (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
         } else {
            CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)) + (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale);
         }

         CFG.core.drawProvinces(oSB, -((int)(tPosX * tScale)) + (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale, 220);
      }

      if (tPosX < 0) {
         if (this.lGMI.size() != 2 && this.getMapSc3() != 1 && !GameValues.gvCommands.MINIMAP_FORCE_USE_DEFAULT) {
            CFG.map
               .getMpB()
               .drawMap(oSB, -((int)(tPosX * tScale)) - (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale * this.getMapScale_PreExtra());
         } else {
            CFG.map.getMpB().drawMap(oSB, -((int)(tPosX * tScale)) - (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale);
         }

         CFG.core.drawProvinces(oSB, -((int)(tPosX * tScale)) - (int)(this.getWidthM() * tScale), -((int)(tPosY * tScale)), tScale, 220);
      }

      oSB.end();
      AoCGame.cameraOrt.setToOrtho(false, CFG.GAMEWIDTH, -CFG.GAMEHEIGHT);
      AoCGame.viewport.setWorldSize(CFG.GAMEWIDTH, CFG.GAMEHEIGHT);
      AoCGame.viewport.apply();
      oSB.setProjectionMatrix(AoCGame.cameraOrt.combined);
      oSB.begin();
      Image tempMinimapPrerivew = new Image(
         new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - tempMinimapHeight, tempMinimapWidth, tempMinimapHeight))
      );

      try {
         tempMinimapPrerivew.getTexture().getTextureData().prepare();
      } catch (GdxRuntimeException var22) {
      }

      PixmapIO.writePNG(
         FileManager.getSaveType("map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "preview.png"),
         tempMinimapPrerivew.getTexture().getTextureData().consumePixmap()
      );
      oSB.setColor(Color.BLACK);
      IMGManager.getIMG(Images.pix255).drawO(oSB, 0, 0, tempMinimapWidth, tempMinimapHeight);
      oSB.setColor(Color.WHITE);
      tempMinimapPrerivew.getTexture().dispose();
      Image var34 = null;
      Image tempImage;
      if (CFG.isAndroid()) {
         tempImage = new Image(
            new Texture(Gdx.files.local("map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "preview.png")),
            TextureFilter.Linear
         );
      } else {
         tempImage = new Image(
            new Texture(FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "preview.png")),
            TextureFilter.Linear
         );
      }

      tempImage.drawO(oSB, 0, 0);

      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var21) {
      }

      oSB.end();
      oSB.begin();
      oSB.setColor(Color.WHITE);

      try {
         Image tempFlagImage2 = new Image(
            new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - tempImage.getHeight(), tempImage.getWidth(), tempImage.getHeight()))
         );

         try {
            tempFlagImage2.getTexture().getTextureData().prepare();
         } catch (GdxRuntimeException var19) {
         }

         PixmapIO.writePNG(
            FileManager.getSaveType("map/" + CFG.map.getFileActiveMapPath() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "preview.png"),
            tempFlagImage2.getTexture().getTextureData().consumePixmap()
         );
         tempFlagImage2.getTexture().dispose();
         Object var36 = null;
      } catch (GdxRuntimeException var20) {
      }

      oSB.setColor(Color.BLACK);
      IMGManager.getIMG(Images.pix255).drawO(oSB, 0, 0, tempMinimapWidth, tempMinimapHeight);
      oSB.setColor(Color.WHITE);
      CFG.setRenderO(true);
      tempImage.getTexture().dispose();
      Image var35 = null;
   }

   public final void disposeMinimapOfCivilizations() {
      try {
         if (this.minimapCivs != null) {
            this.requestToDisposeMinimap = true;
         }
      } catch (RuntimeException var2) {
      }
   }

   public final void disposeMinimapOfCivilizations_Real() {
      try {
         if (this.minimapCivs != null) {
            this.minimapCivs.getTexture().dispose();
            this.minimapCivs = null;
            this.requestToDisposeMinimap = false;
         }
      } catch (RuntimeException var2) {
      }
   }

   public final void drawMap_LogoSquare(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
      Rectangle clipBounds = new Rectangle(nPosX, CFG.GAMEHEIGHT - nPosY, nWidth, -nHeight);
      oSB.flush();
      ScissorStack.pushScissors(clipBounds);
      float tempPerc = (float)nHeight / this.iHeight;
      this.lGMI
         .get(0)
         .drawO(oSB, nPosX - (int)(this.iWidth / 2.0F * tempPerc) / 2, nPosY - this.lGMI.get(0).getHeight(), (int)(this.iWidth / 2.0F * tempPerc), nHeight);
      this.lGMI
         .get(1)
         .drawO(oSB, nPosX + (int)(this.iWidth / 2.0F * tempPerc) / 2, nPosY - this.lGMI.get(1).getHeight(), (int)(this.iWidth / 2.0F * tempPerc), nHeight);

      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var9) {
      }
   }

   public final void loadGameMap() {
      if (this.lGMI.size() > 0) {
         this.disposeGameMap();
      }

      Core.MAX_BELOW_ZERO_POINT_X = 0;
      if (FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "bg.txt").exists()) {
         FileHandle file = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "bg.txt");
         String[] split = file.readString().split(";");
         this.iBSX = Integer.parseInt(split[0]);
         this.iBSY = Integer.parseInt(split[1]);
         int loadMapBG_FileID = 0;

         for (int j = loadMapBG_FileID++; j < this.iBSY; j++) {
            for (int i = 0; i < this.iBSX; i++) {
               this.lGMI
                  .add(
                     new Image(
                        IMGManager.loadTexture("map/" + CFG.map.getFileActiveMapPath() + "background/" + j + "_" + i + ".png"),
                        TextureFilter.Linear,
                        TextureWrap.ClampToEdge
                     )
                  );
            }
         }

         this.gMD = false;
         this.iGMIS = this.lGMI.size();
         this.iWidth = 0;

         for (int i = 0; i < this.iBSX; i++) {
            this.iWidth = this.iWidth + this.lGMI.get(i).getWidth();
         }

         this.iHeight = 0;

         for (int i = 0; i < this.iBSY; i++) {
            this.iHeight = this.iHeight + this.lGMI.get(i * this.iBSX).getHeight();
         }

         MapScale.MINSCALE = (float)CFG.GAMEHEIGHT / this.getHeightM();
         this.iWOSBG = this.lGMI.get(this.iGMIS - 1).getWidth();
         this.iHOSBG = this.lGMI.get(this.iGMIS - 1).getHeight();
         this.iWOSBGM = this.iWOSBG * CFG.map.getMapScale(CFG.map.getActiveMapIDN());
         this.iHOSBGM = this.iHOSBG * CFG.map.getMapScale(CFG.map.getActiveMapIDN());
      } else {
         this.gMD = true;
         this.addGameMap(
            new Image(
               new Texture(FileManager.loadFile("map/backgrounds/" + CFG.map.getMapBGName(CFG.map.getActiveMapIDN()) + "_L.png")),
               TextureFilter.Linear,
               TextureWrap.ClampToEdge
            )
         );
         this.addGameMap(
            new Image(
               new Texture(FileManager.loadFile("map/backgrounds/" + CFG.map.getMapBGName(CFG.map.getActiveMapIDN()) + "_R.png")),
               TextureFilter.Linear,
               TextureWrap.ClampToEdge
            )
         );
         this.iWidth = this.lGMI.get(0).getWidth() * 2;
         this.iHeight = this.lGMI.get(0).getHeight();
         MapScale.MINSCALE = (float)CFG.GAMEHEIGHT / this.getHeightM();
      }

      this.iMaxDistance = (int)Math.ceil(
         Math.sqrt(Math.pow(this.getWidthReal() / (CFG.map.getIsMapWorldMap(CFG.map.getActiveMapIDN()) ? 2 : 1), 2.0) + Math.pow(this.getHeightReal(), 2.0))
      );
      if ((float)CFG.GAMEWIDTH / this.getWidthM() > MapScale.MINSCALE) {
         MapScale.MINSCALE = (float)CFG.GAMEWIDTH / this.getWidthM();
      }

      this.iMapScaleBG = CFG.map.getMapScale(CFG.map.getActiveMapIDN());
      this.iMinimapScaled_PosX = 0;
      this.iMinimapScaled_PosY = 0;
      this.iMinimapScaled_Width = this.getWidthM();
      this.iMinimapScaled_Height = this.getHeightM();
      this.fMinimapScaled_Scale = 1.0F;
      this.updateMinimapResolution(1);
      this.updateWM();
   }

   public final void loadMinimap() {
      if (this.minimapOverlay != null) {
         this.minimapOverlay.getTexture().dispose();
         this.minimapOverlay = null;
      }

      this.minimapOverlay = new Image(
         new Texture(FileManager.loadFile("UI/" + CFG.getResPath() + "minimap_aoc2.png")), TextureFilter.Linear, TextureWrap.ClampToEdge
      );
      this.updateMinimapResolution(1);
   }

   public final void updateMinimapResolution(int nScale) {
      CFG.map.getMpS().updateMinimapScaleXY();
      if (Menu_InGame_ProvInfo.getUseSmallProvinceInfo()) {
         this.iMinimapHeight = (CFG.BUTTON_H + CFG.PADD * 2) * nScale;
      } else {
         this.iMinimapHeight = (CFG.BUTTON_H * 2 + CFG.PADD * 2) * nScale;
      }

      this.iMinimapWidth = (int)(this.getWidthM() / CFG.map.getMpS().getMinimapScaleY());
      CFG.map.getMpS().updateMinimapScaleXY();
   }

   public final void addGameMap(Image nGameMap) {
      this.lGMI.add(nGameMap);
   }

   public final void disposeGameMap() {
      for (int i = 0; i < this.lGMI.size(); i++) {
         this.lGMI.get(i).getTexture().dispose();
      }

      this.lGMI.clear();
      this.iWidth = this.iHeight = 0;
   }

   public final int getWidthM() {
      return this.iWidth * CFG.map.getMapScale(CFG.map.getActiveMapIDN());
   }

   public final int getWidthReal() {
      return this.iWidth;
   }

   public final int getHeightM() {
      return this.iHeight * CFG.map.getMapScale(CFG.map.getActiveMapIDN());
   }

   public final int getHeightReal() {
      return this.iHeight;
   }

   public final Image getMinimapOverlay() {
      return this.minimapOverlay;
   }

   public final int getMinimapWidth() {
      return this.iMinimapWidth;
   }

   public final int getMinimapHeight() {
      return this.iMinimapHeight;
   }

   public final int getMapSc3() {
      return CFG.map.getMapScale(CFG.map.getActiveMapIDN());
   }

   public final int getMapScale_PreExtra() {
      return CFG.map.getMapScale_PreExtra(CFG.map.getActiveMapIDN());
   }

   public final float getMapExtraScale() {
      return CFG.map.getMapExtraScale(CFG.map.getActiveMapIDN());
   }

   public final int getMinimapOfCivilizationsWidth() {
      try {
         return this.minimapCivs.getWidth();
      } catch (NullPointerException ex) {
         return 1;
      }
   }

   public final int getMinimapOfCivilizationsHeight() {
      try {
         return this.minimapCivs.getHeight();
      } catch (NullPointerException ex) {
         return 1;
      }
   }

   public final int getMaxDistance() {
      return this.iMaxDistance;
   }

   private interface WMP {
      void dMP(SpriteBatch var1, int var2, int var3);

      void dMPB(SpriteBatch var1, int var2, int var3);
   }

   private interface WorldMap_Shaders {
      void drawMap(SpriteBatch var1, int var2, int var3);
   }
}
