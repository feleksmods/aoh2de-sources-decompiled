package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Festivals.Festival;
import age.of.civilizations2.jakowski.lukasz.Editor.Editor_Continents;
import age.of.civilizations2.jakowski.lukasz.Editor.Editor_GrowthRate;
import age.of.civilizations2.jakowski.lukasz.Editor.Editor_MapRegions;
import age.of.civilizations2.jakowski.lukasz.Editor.Editor_Regions;
import age.of.civilizations2.jakowski.lukasz.Editor.Editor_TerrainType;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.Menus.ArmyS.Menu_MapEditor_ArmySeaBoxes_Add;
import age.of.civilizations2.jakowski.lukasz.Menus.CivN.Menu_CreateNewGame_AddCiv;
import age.of.civilizations2.jakowski.lukasz.Menus.Difficulty.Menu_InGame_FlagPainter;
import age.of.civilizations2.jakowski.lukasz.Menus.Formable.AddCiv.Menu_InGame_AddCiv;
import age.of.civilizations2.jakowski.lukasz.Menus.PeaceTreaty.Response.Menu_PeaceTreaty_Response;
import age.of.civilizations2.jakowski.lukasz.RegroupArmy.RegroupArmy;
import age.of.civilizations2.jakowski.lukasz.Z_Other.DialogType;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class TouchManager {
   private boolean actionMap = false;
   private int stMvPX;
   private int stMvPY;
   private boolean updateStartMovePosX;
   private boolean updateStartMovePosY;
   private long actDTm = 0L;
   private boolean enableScaling = false;
   private boolean actionBrushMove = false;
   private boolean actionBrush = false;
   public boolean enSMD = true;
   public static boolean bSMD = false;
   public int iSBXX;
   public int iSBXY;
   public int iSBXW;
   public int iSBXH;
   private TouchManager.ExtraAction mpAMEAc;
   private TouchManager.ExtraAction mAcUEA;
   private TouchManager.ExtraAction mAxDEA;
   private TouchManager.ExtraAction mAcUSAPEAc;
   private int actDPoX;
   private int actDPoY;
   private TouchManager.ReverseDirection revDirectionX;
   private TouchManager.ReverseDirection revDirectionY;
   private TouchManager.ReverseDirection2 revDirectionX2;
   private TouchManager.ReverseDirection2 revDirectionY2;
   public static boolean actionFlagPaint = false;
   public static List<Integer> lMABX = new ArrayList<>();
   public static int rODS = -1;

   public TouchManager() {
      this.buildReversePosX();
      this.buildReversePosY();
      this.buildReversePosX2();
      this.buildReversePosY2();
      this.ueExA();
   }

   public final void updateEnableScaling() {
      this.enableScaling = !CFG.menus.getIn_MainMenu()
         && !CFG.menus.getInFlagPainter()
         && !CFG.menus.getIn_AboutMenu()
         && !CFG.menus.getIn_SKMenu()
         && !CFG.menus.getIn_MMMenu()
         && !CFG.menus.getIn_FBMenu()
         && !CFG.menus.getIn_NVMenu()
         && !CFG.menus.getIn_InitMenu()
         && !CFG.menus.getInLoadMap()
         && !CFG.menus.getInLoadSave();
   }

   public final void dSMD(SpriteBatch oSB) {
      if (bSMD) {
         try {
            int nX = this.iSBXX;
            if (this.iSBXW == 0) {
               this.iSBXW = 1;
            } else if (this.iSBXW < 0) {
               nX += this.iSBXW;
            }

            int nY = this.iSBXY;
            if (this.iSBXH == 0) {
               this.iSBXH = 1;
            } else if (this.iSBXH < 0) {
               nY += this.iSBXH;
            }

            oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.075F));
            Images.pix.draw(oSB, nX, nY, Math.abs(this.iSBXW), Math.abs(this.iSBXH));
            oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.275F));
            Renderer.drawBox2(oSB, nX, nY, Math.abs(this.iSBXW), Math.abs(this.iSBXH), 1.0F);
            oSB.setColor(Color.WHITE);
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }
      }
   }

   public final void actionDown(int nPosX, int nPosY, int nPointer, int button) {
      if (CFG.menus.getInFlagPainter()) {
         if (nPosX >= Menu_InGame_FlagPainter.flagPosX
            && nPosX <= Menu_InGame_FlagPainter.flagPosX + Menu_InGame_FlagPainter.FLAG_W * Menu_InGame_FlagPainter.SCALE
            && nPosY >= Menu_InGame_FlagPainter.flagPosY
            && nPosY <= Menu_InGame_FlagPainter.flagPosY + Menu_InGame_FlagPainter.FLAG_H * Menu_InGame_FlagPainter.SCALE) {
            if (button == 1) {
               Menu_InGame_FlagPainter.pickColorFromImage(
                  (nPosX - Menu_InGame_FlagPainter.flagPosX) / Menu_InGame_FlagPainter.SCALE,
                  (nPosY - Menu_InGame_FlagPainter.flagPosY) / Menu_InGame_FlagPainter.SCALE
               );
               return;
            }

            actionFlagPaint = true;
            switch (Menu_InGame_FlagPainter.brushType) {
               case FILL_BUCKET:
                  Menu_InGame_FlagPainter.addUndo();
                  Menu_InGame_FlagPainter.fillBucket(
                     (nPosX - Menu_InGame_FlagPainter.flagPosX) / Menu_InGame_FlagPainter.SCALE,
                     (nPosY - Menu_InGame_FlagPainter.flagPosY) / Menu_InGame_FlagPainter.SCALE
                  );
                  return;
               default:
                  switch (Menu_InGame_FlagPainter.brushType) {
                     case LINE_BRUSH:
                     case LINE_BRUSH_HORIZONTAL:
                     case LINE_BRUSH_VERTICAL:
                        Menu_InGame_FlagPainter.addUndo();
                        Menu_InGame_FlagPainter.START_X = (nPosX - Menu_InGame_FlagPainter.flagPosX) / Menu_InGame_FlagPainter.SCALE;
                        Menu_InGame_FlagPainter.START_Y = (nPosY - Menu_InGame_FlagPainter.flagPosY) / Menu_InGame_FlagPainter.SCALE;
                        return;
                     default:
                        Menu_InGame_FlagPainter.addUndo();
                        Menu_InGame_FlagPainter.drawPixel(
                           (nPosX - Menu_InGame_FlagPainter.flagPosX) / Menu_InGame_FlagPainter.SCALE,
                           (nPosY - Menu_InGame_FlagPainter.flagPosY) / Menu_InGame_FlagPainter.SCALE
                        );
                        return;
                  }
            }
         }

         actionFlagPaint = false;
      } else {
         actionFlagPaint = false;
      }

      this.actionMap = true;
      this.actionBrush = false;
      this.actionBrushMove = false;
      if (CFG.map.getMpSl().getScrollingTheMap()) {
         CFG.map.getMpSl().stopScrollingTheMap();
      }

      this.stMvPX = this.revDirectionX.getStartMovePos((int)(nPosX / CFG.map.getMpS().getCurrSc()));
      this.stMvPY = this.revDirectionY.getStartMovePos((int)(nPosY / CFG.map.getMpS().getCurrSc()));
      this.actDPoX = nPosX;
      this.actDPoY = nPosY;
      if (this.enSMD && button == 2) {
         this.iSBXX = nPosX;
         this.iSBXY = nPosY;
         this.iSBXW = 1;
         this.iSBXH = 1;
         CFG.brushMode = false;
         bSMD = true;
      } else {
         bSMD = false;
         this.mAxDEA.extraAction(nPosX, nPosY);
      }
   }

   public final void actionMove(int nPosX, int nPosY) {
      if (actionFlagPaint) {
         switch (Menu_InGame_FlagPainter.brushType) {
            case FILL_BUCKET:
               return;
            default:
               Menu_InGame_FlagPainter.drawPixel(
                  (nPosX - Menu_InGame_FlagPainter.flagPosX) / Menu_InGame_FlagPainter.SCALE,
                  (nPosY - Menu_InGame_FlagPainter.flagPosY) / Menu_InGame_FlagPainter.SCALE
               );
         }
      } else if (CFG.brushMode) {
         this.actDPoX = nPosX;
         this.actDPoY = nPosY;
         this.actionUp_setActiveProvinceID(nPosX, nPosY);
      } else if (bSMD) {
         this.iSBXW = nPosX - this.iSBXX;
         this.iSBXH = nPosY - this.iSBXY;
      } else {
         this.actionMoveMap(nPosX, nPosY);
      }
   }

   public final void actionMoveMap(int nPosX, int nPosY) {
      if (!CFG.map.getMpC().getDisableMovingMap()) {
         if (this.updateStartMovePosX) {
            this.stMvPX = this.revDirectionX.getStartMovePos((int)(nPosX / CFG.map.getMpS().getCurrSc()));
            this.stMvPY = this.revDirectionY.getStartMovePos((int)(nPosY / CFG.map.getMpS().getCurrSc()));
            this.updateStartMovePosX = false;
         }

         if (this.updateStartMovePosY) {
            this.stMvPX = this.revDirectionX.getStartMovePos((int)(nPosX / CFG.map.getMpS().getCurrSc()));
            this.stMvPY = this.revDirectionY.getStartMovePos((int)(nPosY / CFG.map.getMpS().getCurrSc()));
            this.updateStartMovePosY = false;
         }

         CFG.map.getMpC().setNewPosX(this.revDirectionX2.getNewPos(this.stMvPX, (int)(nPosX / CFG.map.getMpS().getCurrSc())));
         CFG.map.getMpC().setNewPosY(this.revDirectionY2.getNewPos(this.stMvPY, (int)(nPosY / CFG.map.getMpS().getCurrSc())));
      } else {
         this.mpAMEAc.extraAction(nPosX, nPosY);
      }
   }

   public final void actionMove(int nPosX, int nPosY, int nPosX2, int nPosY2) {
      if (!CFG.map.getMpC().getDisableMovingMap() && this.enableScaling) {
         if (CFG.map.getMpS().getStartScalePosY() <= 0) {
            CFG.map.getMpS().startScaleTheMap(nPosX, nPosX2, nPosY, nPosY2);
         } else {
            CFG.map.getMpS().scaleTheMap(nPosX, nPosX2, nPosY, nPosY2);
         }
      }
   }

   public final void actionUp(int nPosX, int nPosY, int nPointer, int button) {
      if (actionFlagPaint) {
         actionFlagPaint = false;
      } else if (!bSMD || button != 2 && CFG.getIsDesktop()) {
         if (!CFG.regroupArmyMode && CFG.core.getActiveProvID() != rODS) {
            cMABX();
         }

         this.actionUp_setActiveProvinceID(nPosX, nPosY);
         if (CFG.menus.getActiveMenuElemeID() < 0 && this.enableScaling) {
            CFG.map.getMpS().resetScaleOfMap(System.currentTimeMillis());
         }

         if (!CFG.map.getMpS().getScaleMode() && !CFG.map.getMpC().getDisableMovingMap() && CFG.menus.getActiveMenuElemeID() < 0) {
            CFG.map.getMpSl().startScrollingTheMap();
         }

         this.mAcUEA.extraAction(nPosX, nPosY);
      } else {
         bSMD = false;
         this.aUSM(nPosX, nPosY);
      }
   }

   public static final void adMABX(int provinceID) {
      try {
         if (lMABX.isEmpty()) {
            rODS = CFG.core.getActiveProvID();
         }

         for (int i = 0; i < CFG.core.getProv(provinceID).provGD.civsSize; i++) {
            if (CFG.core.getProv(provinceID).getCivId(i) == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() && CFG.core.getProv(provinceID).getArmyID(i) > 0) {
               lMABX.add(provinceID);
               return;
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final void mABXUP() {
      for (int i = 0; i < lMABX.size(); i++) {
         CFG.core.getProv(lMABX.get(i)).updateDrawArmyInProv();
      }
   }

   public static final void cMABX() {
      try {
         if (!lMABX.isEmpty()) {
            List<Integer> tempList = new ArrayList<>();

            for (int i = 0; i < lMABX.size(); i++) {
               tempList.add(lMABX.get(i));
            }

            lMABX.clear();

            for (int i = 0; i < tempList.size(); i++) {
               CFG.core.getProv(tempList.get(i)).updateDrawArmyInProv();
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public final void mABX() {
      try {
         int toProvinceID = CFG.chosenProvinceID;
         boolean armyMoved = false;

         for (int i = 0; i < lMABX.size(); i++) {
            for (int j = 0; j < CFG.core.getProv(lMABX.get(i)).provGD.civsSize; j++) {
               if (CFG.core.getProv(lMABX.get(i)).getCivId(j) == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                  && CFG.core.getProv(lMABX.get(i)).getArmyID(j) > 0) {
                  RegroupArmy currentRegroupArmy = new RegroupArmy(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), lMABX.get(i), toProvinceID);
                  int numOfUnitsToMove = CFG.core.getProv(lMABX.get(i)).getArmyID(j);
                  if (currentRegroupArmy.getRouteSize() == 1) {
                     CFG.gameAction.moveArmyAction(lMABX.get(i), toProvinceID, numOfUnitsToMove, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), true, true);
                     armyMoved = true;
                  } else if (currentRegroupArmy.getRouteSize() > 0) {
                     if (currentRegroupArmy.getRouteSize() == 1) {
                        CFG.gameAction
                           .moveArmyAction(
                              lMABX.get(i), currentRegroupArmy.getRoute(0), numOfUnitsToMove, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), true, true
                           );
                     } else if (CFG.gameAction
                        .moveArmyAction(
                           lMABX.get(i), currentRegroupArmy.getRoute(0), numOfUnitsToMove, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), true, true
                        )) {
                        currentRegroupArmy.setFromProvinceID(currentRegroupArmy.getRoute(0));
                        currentRegroupArmy.removeRoute(0);
                        currentRegroupArmy.setNumOfUnits(numOfUnitsToMove);
                        CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).addRegroupArmy(currentRegroupArmy);
                        armyMoved = true;
                     }
                  }
                  break;
               }
            }
         }

         if (armyMoved) {
            CFG.SFXManager.playSound(CFG.SFXManager.playMoveArmy());
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      CFG.menus.setVisible_InGame_ActionInfo(false);
      CFG.core.resetRegroupArmy_Data();
      CFG.core.checkProvinceActionMenu();
      CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
      CFG.core.getPlayer(CFG.PLAYER_TURN_ID).setNoOrders(false);
      if (RTS.isEnabled() && !RTS.PAUSE) {
         RTS.updateTimePast_AfterAction(0.75F);
      }

      cMABX();
   }

   public final void aUSM(int nMaxX, int nMaxY) {
      try {
         if (this.iSBXX == nMaxX || this.iSBXY == nMaxY) {
            return;
         }

         if (this.iSBXX > nMaxX) {
            int tX = this.iSBXX;
            this.iSBXX = nMaxX;
            nMaxX = tX;
         }

         if (this.iSBXY > nMaxY) {
            int tY = this.iSBXY;
            this.iSBXY = nMaxY;
            nMaxY = tY;
         }

         if (CFG.menus.getInCrScAs()) {
            for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
               if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY) && CFG.createScenarioAssignProvsCiv >= 0) {
                  boolean cont = false;

                  for (int a = 1; a < CFG.core.getCivsSize(); a++) {
                     if (CFG.core.getCiv(a).getCapitalProvID() == CFG.core.getPIV(i)) {
                        cont = true;
                        break;
                     }
                  }

                  if (!cont
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() != CFG.createScenarioAssignProvsCiv
                     && CFG.core.getProv(CFG.core.getPIV(i)).getWastelandLvl() < 0
                     && (!CFG.SCENARIO_EDITOR_ASSIGN_ONLY_NEUTRAL || CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == 0)) {
                     if (CFG.SCENARIO_EDITOR_OCCUPATION) {
                        CFG.core.getProv(CFG.core.getPIV(i)).setCivId(CFG.createScenarioAssignProvsCiv, false, false);
                        CFG.core.getProv(CFG.core.getPIV(i)).resetArmiesAll(-1);
                        CFG.core.getProv(CFG.core.getPIV(i)).buildProvinceCore();
                        CFG.core.setActiveProvID(CFG.core.getPIV(i));
                     } else {
                        CFG.addUndoAssignProvinces(CFG.core.getPIV(i), CFG.core.getProv(CFG.core.getPIV(i)).getCivId());
                        CFG.core.getProv(CFG.core.getPIV(i)).setCivId(CFG.createScenarioAssignProvsCiv, false, false);
                        CFG.core.getProv(CFG.core.getPIV(i)).setTrueOwnerOfProv(CFG.createScenarioAssignProvsCiv);
                        CFG.core.getProv(CFG.core.getPIV(i)).resetArmiesAll(-1);
                        CFG.core.getProv(CFG.core.getPIV(i)).buildProvinceCore();
                        CFG.core.setActiveProvID(CFG.core.getPIV(i));
                     }
                  }
               }
            }
         }

         if (CFG.menus.getInGameAssign()) {
            for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
               if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY) && CFG.createScenarioAssignProvsCiv >= 0) {
                  boolean cont = false;

                  for (int a = 1; a < CFG.core.getCivsSize(); a++) {
                     if (CFG.core.getCiv(a).getCapitalProvID() == CFG.core.getPIV(i)) {
                        cont = true;
                        break;
                     }
                  }

                  if (!cont
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() != CFG.createScenarioAssignProvsCiv
                     && CFG.core.getProv(CFG.core.getPIV(i)).getWastelandLvl() < 0) {
                     if (CFG.SCENARIO_EDITOR_OCCUPATION) {
                        int provID = CFG.core.getPIV(i);
                        CFG.core.getCiv(CFG.core.getProv(provID).getCivId()).uFOL = true;
                        List<Integer> tempCivs = new ArrayList<>();
                        List<Integer> tempArmies = new ArrayList<>();

                        for (int j = 0; j < CFG.core.getProv(provID).getCivsSize(); j++) {
                           tempCivs.add(CFG.core.getProv(provID).getCivId(j));
                           tempArmies.add(CFG.core.getProv(provID).getArmyID(j));
                        }

                        int iToCivID = CFG.createScenarioAssignProvsCiv;
                        int nArmyNewOwnerArmy = CFG.core.getProv(provID).getArmyCivID1(iToCivID);
                        int nOwnerArmy = CFG.core.getProv(provID).getArmyID(0);
                        int nOwnerCivID = CFG.core.getProv(provID).getCivId();
                        CFG.core.getProv(provID).updateArmy4(0);
                        CFG.core.getProv(provID).updateArmy4(iToCivID, 0);
                        CFG.core.getProv(provID).setCivId(iToCivID, false);
                        CFG.core.getProv(provID).updateArmy4(iToCivID, nArmyNewOwnerArmy);
                        CFG.core.getProv(provID).updateArmy4(nOwnerCivID, nOwnerArmy);

                        for (int j = 0; j < tempCivs.size(); j++) {
                           if (CFG.core.getCiv(tempCivs.get(j)).getPuppetOfCiv() != iToCivID
                              && CFG.core.getCiv(iToCivID).getPuppetOfCiv() != tempCivs.get(j)
                              && (
                                 CFG.core.getCiv(tempCivs.get(j)).getAlliance() <= 0
                                    || CFG.core.getCiv(tempCivs.get(j)).getAlliance() != CFG.core.getCiv(iToCivID).getAlliance()
                              )
                              && CFG.core.getMilitaryAccess(tempCivs.get(j), iToCivID) <= 0) {
                              CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivs.get(j), provID, tempArmies.get(j));
                           }
                        }

                        CFG.core.getCiv(CFG.core.getProv(provID).getCivId()).uFOL = true;
                        CFG.core.setActiveProvID(provID);
                     } else {
                        int provID = CFG.core.getPIV(i);
                        CFG.core.getCiv(CFG.core.getProv(provID).getCivId()).uFOL = true;
                        List<Integer> tempCivs = new ArrayList<>();
                        List<Integer> tempArmies = new ArrayList<>();

                        for (int j = 0; j < CFG.core.getProv(provID).getCivsSize(); j++) {
                           tempCivs.add(CFG.core.getProv(provID).getCivId(j));
                           tempArmies.add(CFG.core.getProv(provID).getArmyID(j));
                        }

                        int iToCivID = CFG.createScenarioAssignProvsCiv;
                        int nArmyNewOwnerArmy = CFG.core.getProv(provID).getArmyCivID1(iToCivID);
                        int nOwnerArmy = CFG.core.getProv(provID).getArmyID(0);
                        int nOwnerCivID = CFG.core.getProv(provID).getCivId();
                        CFG.core.getProv(provID).updateArmy4(0);
                        CFG.core.getProv(provID).updateArmy4(iToCivID, 0);
                        CFG.core.getProv(provID).setTrueOwnerOfProv(iToCivID);
                        CFG.core.getProv(provID).setCivId(iToCivID, false);
                        CFG.core.getProv(provID).updateArmy4(iToCivID, nArmyNewOwnerArmy);
                        CFG.core.getProv(provID).updateArmy4(nOwnerCivID, nOwnerArmy);

                        for (int j = 0; j < tempCivs.size(); j++) {
                           if (CFG.core.getCiv(tempCivs.get(j)).getPuppetOfCiv() != iToCivID
                              && CFG.core.getCiv(iToCivID).getPuppetOfCiv() != tempCivs.get(j)
                              && (
                                 CFG.core.getCiv(tempCivs.get(j)).getAlliance() <= 0
                                    || CFG.core.getCiv(tempCivs.get(j)).getAlliance() != CFG.core.getCiv(iToCivID).getAlliance()
                              )
                              && CFG.core.getMilitaryAccess(tempCivs.get(j), iToCivID) <= 0) {
                              CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivs.get(j), provID, tempArmies.get(j));
                           }
                        }

                        CFG.core.getCiv(CFG.core.getProv(provID).getCivId()).uFOL = true;
                        CFG.core.setActiveProvID(provID);
                     }
                  }
               }
            }
         } else if (CFG.menus.getInMapEditor_FormableCivs_Edit()) {
            for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
               if (!CFG.core.getProv(CFG.core.getPIV(i)).getSeaProv() && aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)) {
                  if (CFG.selectMode) {
                     if (CFG.core.getPIV(i) >= 0 && !CFG.core.getProv(CFG.core.getPIV(i)).getSeaProv()) {
                        CFG.core.getProvSelected().addProv(CFG.core.getPIV(i));
                     }
                  } else {
                     CFG.core.getProvSelected().removeProv(CFG.core.getPIV(i));
                  }
               }
            }
         } else if (CFG.menus.getInCreateNewGame()) {
            int added = 0;
            if (CFG.menus.getVisible_CreateNewGame_AddCiv()) {
               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)) {
                     if (Menu_CreateNewGame_AddCiv.addProvinceMode) {
                        if (CFG.core.getPIV(i) >= 0
                           && CFG.core.getProv(CFG.core.getPIV(i)).getWastelandLvl() < 0
                           && !CFG.core.getProv(CFG.core.getPIV(i)).getSeaProv()
                           && !CFG.core.getProv(CFG.core.getPIV(i)).getIsCapital2()) {
                           Menu_CreateNewGame_AddCiv.addProvince(CFG.core.getPIV(i));
                           added++;
                        }
                     } else {
                        Menu_CreateNewGame_AddCiv.removeProvince(CFG.core.getPIV(i));
                        added++;
                     }
                  }
               }
            }

            if (added > 0) {
               CFG.menus.rebuildCreateNewGame_AddCiv();
            }
         } else if (CFG.menus.getInGameAC()) {
            int added = 0;

            for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
               if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)) {
                  if (Menu_InGame_AddCiv.addProvinceMode) {
                     if (CFG.core.getPIV(i) >= 0
                        && CFG.core.getProv(CFG.core.getPIV(i)).getWastelandLvl() < 0
                        && !CFG.core.getProv(CFG.core.getPIV(i)).getSeaProv()
                        && !CFG.core.getProv(CFG.core.getPIV(i)).getIsCapital2()) {
                        Menu_InGame_AddCiv.addProvince(CFG.core.getPIV(i));
                        added++;
                     }
                  } else {
                     Menu_InGame_AddCiv.removeProvince(CFG.core.getPIV(i));
                     added++;
                  }
               }
            }

            if (added > 0) {
               CFG.menus.rebuildInGame_AddCiv();
            }
         } else if (CFG.menus.getInGame_PeaceTreaty()) {
            for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
               if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                  && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() > 0
                  && Menu_PeaceTreaty_Response.DRAW_TREATY_PROVINCES
                  && CFG.peaceTreatyData.drawProvOwners.get(CFG.core.getPIV(i)).isTaken <= 0) {
                  CFG.peaceTreatyData
                     .takeProvince(
                        CFG.core.getPIV(i),
                        CFG.peaceTreatyData.brushCivID,
                        CFG.core.getCiv(CFG.peaceTreatyData.brushCivID).getIsPlayer()
                           ? CFG.peaceTreatyData.brushCivID
                           : CFG.core.getPlayer(CFG.peaceTreatyData.playerTurnID).getCivId()
                     );
               }
            }
         } else if (CFG.menus.getInGameView()) {
            if (CFG.menus.getInGame_ProvinceRecruit_Visible()) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && !Core.ISIP(CFG.core.getPIV(i))) {
                     Core.MRPRV(CFG.core.getPIV(i));
                     actionDone++;
                  }
               }

               if (actionDone > 0) {
                  CFG.gameAction.IEU();
                  Core.dARA(CFG.menus.getInGame_ProvRecruitSlider().getCurr());
                  CFG.menus.updateInGame_ActionInfo_Recruit();
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == -1 || CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_ARMY_MODE) {
               cMABX();

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && (
                        CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                           || CFG.core.getProv(CFG.core.getPIV(i)).getArmyCivID1(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) > 0
                     )) {
                     adMABX(CFG.core.getPIV(i));
                  }
               }

               for (int i = 0; i < CFG.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPSVI(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && (
                        CFG.core.getProv(CFG.core.getPSVI(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                           || CFG.core.getProv(CFG.core.getPSVI(i)).getArmyCivID1(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) > 0
                     )) {
                     adMABX(CFG.core.getPSVI(i));
                  }
               }

               mABXUP();
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DEVELOPMENT_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()) {
                     int maxValue = GameManager.investMaxDevGold(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                     if (GameManager.investDevelopment(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), maxValue)) {
                        actionDone++;
                        CFG.gameAction.updateInGame_ProvinceInfo();
                        if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DEVELOPMENT_MODE) {
                           CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                        }
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus.rebuildMenu_InGame_Infobox_AllAction(CFG.lang.get("Invest"), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoDev);
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DEVELOPMENT_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewDevelopment(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_ECONOMY_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()) {
                     int maxValue = GameManager.invest_MaxEconomy_Gold(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                     if (GameManager.invest(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), maxValue)) {
                        actionDone++;
                        CFG.gameAction.updateInGame_ProvinceInfo();
                        if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_ECONOMY_MODE) {
                           CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                        }
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus.rebuildMenu_InGame_Infobox_AllAction(CFG.lang.get("Invest"), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoEconomy);
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_ECONOMY_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewEconomy(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_HAPPINESS_MODE) {
               int actionDone = 0;
               if (CFG.core.getActiveProvID() >= 0
                  && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
                  int inCivID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();

                  for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                     if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                        && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == inCivID
                        && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()) {
                        List<Integer> provinces = new ArrayList<>();
                        provinces.add(CFG.core.getPIV(i));
                        if (GameManager.spreadPropaganda(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), inCivID, provinces)) {
                           actionDone++;
                           CFG.gameAction.updateInGame_ProvinceInfo();
                           if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_HAPPINESS_MODE) {
                              CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                           }
                        }
                     }
                  }

                  if (actionDone > 0) {
                     CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                     CFG.menus
                        .rebuildMenu_InGame_Infobox(
                           CFG.lang.get("SpreadPropaganda") + ": " + actionDone, CFG.core.getCiv(inCivID).getCivName(), Images.infoDiplomacy
                        );
                     CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                     CFG.toastM.setTimeInView(3500);
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_HAPPINESS_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                        CFG.menus.setVisible_InGame_ViewHappiness(true);
                     }

                     CFG.SFXManager.playSound(SFXManager.SFX_CLICK);
                  } else {
                     CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                     CFG.toastM.setTimeInView(3500);
                  }
               } else {
                  for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                     if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                        && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                        && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                        && Festival.addFestival(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getPIV(i))) {
                        actionDone++;
                        CFG.gameAction.updateInGame_ProvinceInfo();
                        if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_HAPPINESS_MODE) {
                           CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                        }
                     }
                  }

                  if (actionDone > 0) {
                     CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                     CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                     CFG.toastM.setTimeInView(3500);
                     CFG.menus
                        .rebuildMenu_InGame_Infobox_AllAction(CFG.lang.get("Festival"), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoFestival);
                     CFG.SFXManager.playSound(SFXManager.SFX_CLICK);
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_HAPPINESS_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                        CFG.menus.setVisible_InGame_ViewHappiness(true);
                     }
                  } else {
                     CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                     CFG.toastM.setTimeInView(3500);
                  }
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_PROVINCE_STABILITY_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()) {
                     int nMax = 0;
                     if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold()
                        >= GameManager.assimilateCost(CFG.core.getPIV(i), GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MAX)) {
                        nMax = GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MAX;
                     } else {
                        for (int a = GameValues.gvAssimilate.ASSIMILATE_NUM_OF_TURNS_MAX - 1; a >= 5; a--) {
                           nMax = a;
                           if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold()
                              >= GameManager.assimilateCost(CFG.core.getPIV(i), nMax)) {
                              break;
                           }
                        }
                     }

                     if (GameManager.addAssi(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getPIV(i), nMax)) {
                        CFG.gameAction.updateInGame_ProvinceInfo();
                        if (CFG.menus.getInGame_ProvincemMore_Visible()) {
                           CFG.menus.setVisible_InGame_ProvinceMore(true, true);
                        }

                        if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_PROVINCE_STABILITY_MODE) {
                           CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                        }

                        actionDone++;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(CFG.lang.get("Assimilate"), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoStability);
                  CFG.SFXManager.playSound(SFXManager.SFX_ASSIMILATE);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_PROVINCE_STABILITY_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewProvinceStability(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_FORTIFICATIONS_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructFort(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_FORTIFICATIONS_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getFort_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_FORTIFICATIONS_MODE && CFG.menus.getVisible_InGame_View_Stats()
                     )
                   {
                     CFG.menus.setVisible_InGame_ViewBForts(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_WATCH_TOWER_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructTower(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_WATCH_TOWER_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getTower_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_WATCH_TOWER_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewBTowers(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_PORT_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructPort(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_PORT_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getPort_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_PORT_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewBPorts(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_FARM_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructFarm(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_FARM_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getFarm_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_FARM_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewBFarms(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_WORKSHOP_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructWorkshop(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_WORKSHOP_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getWorkshop_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_WORKSHOP_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewBWorkshop(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_MARKET_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructMarket(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_MARKET_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getMarket_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_MARKET_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewBMarket(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_LIBRARY_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructLibrary(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_LIBRARY_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getLibrary_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_LIBRARY_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewBLibrary(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_ARMOURY_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructArmoury(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_ARMOURY_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getArmoury_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_ARMOURY_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewBArmoury(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_SUPPLY_MODE) {
               int actionDone = 0;

               for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
                  if (aUSMIIBXC(CFG.core.getPIV(i), this.iSBXX, this.iSBXY, nMaxX, nMaxY)
                     && CFG.core.getProv(CFG.core.getPIV(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     && !CFG.core.getProv(CFG.core.getPIV(i)).isOccupied()
                     && BuildingsManager.constructSupply(CFG.core.getPIV(i), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                     actionDone++;
                     CFG.gameAction.updateInGame_ProvinceInfo();
                     if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_SUPPLY_MODE) {
                        CFG.core.getProv(CFG.core.getPIV(i)).viewBool = true;
                     }
                  }
               }

               if (actionDone > 0) {
                  CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                  CFG.toastM.setTimeInView(3500);
                  CFG.menus
                     .rebuildMenu_InGame_Infobox_AllAction(
                        CFG.lang.get(BuildingsManager.getSupply_Name(1)), CFG.lang.get("Provinces") + ": " + actionDone, Images.infoBuild
                     );
                  CFG.SFXManager.playSound(SFXManager.SFX_WORKSHOP);
                  if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_LEVEL_OF_SUPPLY_MODE && CFG.menus.getVisible_InGame_View_Stats()) {
                     CFG.menus.setVisible_InGame_ViewBSupply(true);
                  }
               } else {
                  CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_NEGATIVE_2);
                  CFG.toastM.setTimeInView(3500);
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final boolean aUSMIIBXC(int nProvinceID, int nMinX, int nMinY, int nMaxX, int nMaxY) {
      try {
         int nX = getDetailsPosX2N(nProvinceID);
         int nY = getDetailsPosY2N(nProvinceID);
         int nWidth = 1;
         int nHeight = 1;
         if ((nX < nMaxX && nX > nMinX || nX + nWidth < nMaxX && nX + nWidth > nMinX)
            && (nY > nMinY && nY < nMaxY || nY + nHeight > nMinY && nY + nHeight < nMaxY)) {
            return true;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }

      return false;
   }

   public final void actionUp_setActiveProvinceID(int nPosX, int nPosY) {
      try {
         if (!CFG.map.getMpS().getScaleMode()
            && this.actDPoX + CFG.PADD * CFG.DENSITY > nPosX
            && this.actDPoX - CFG.PADD * CFG.DENSITY < nPosX
            && this.actDPoY + CFG.PADD * CFG.DENSITY > nPosY
            && this.actDPoY - CFG.PADD * CFG.DENSITY < nPosY) {
            CFG.core.setProvinceID((int)(nPosX / CFG.map.getMpS().getCurrSc()), (int)(nPosY / CFG.map.getMpS().getCurrSc()));
            if (!CFG.brushMode) {
               CFG.SFXManager.playSound(SFXManager.SFX_PROVINCE, SFXManager.PERC_VOLUME_SELECT_PROVINCE);
            }

            this.mAcUSAPEAc.extraAction(nPosX, nPosY);
         }
      } catch (Exception var4) {
      }
   }

   public final void buildReversePosX() {
      if (CFG.reverseDirectionX) {
         this.revDirectionX = new TouchManager.ReverseDirection() {
            @Override
            public int getStartMovePos(int nPos) {
               return CFG.map.getMpC().getPX() - nPos;
            }
         };
      } else {
         this.revDirectionX = new TouchManager.ReverseDirection() {
            @Override
            public int getStartMovePos(int nPos) {
               return CFG.map.getMpC().getPX() + nPos;
            }
         };
      }
   }

   public final void buildReversePosY() {
      if (CFG.reverseDirectionY) {
         this.revDirectionY = new TouchManager.ReverseDirection() {
            @Override
            public int getStartMovePos(int nPos) {
               return CFG.map.getMpC().getPY() - nPos;
            }
         };
      } else {
         this.revDirectionY = new TouchManager.ReverseDirection() {
            @Override
            public int getStartMovePos(int nPos) {
               return CFG.map.getMpC().getPY() + nPos;
            }
         };
      }
   }

   public final void buildReversePosX2() {
      if (CFG.reverseDirectionX) {
         this.revDirectionX2 = new TouchManager.ReverseDirection2() {
            @Override
            public int getNewPos(int iStartMovePos, int nPos) {
               return iStartMovePos + nPos;
            }
         };
      } else {
         this.revDirectionX2 = new TouchManager.ReverseDirection2() {
            @Override
            public int getNewPos(int iStartMovePos, int nPos) {
               return iStartMovePos - nPos;
            }
         };
      }
   }

   public final void buildReversePosY2() {
      if (CFG.reverseDirectionY) {
         this.revDirectionY2 = new TouchManager.ReverseDirection2() {
            @Override
            public int getNewPos(int iStartMovePos, int nPos) {
               return iStartMovePos + nPos;
            }
         };
      } else {
         this.revDirectionY2 = new TouchManager.ReverseDirection2() {
            @Override
            public int getNewPos(int iStartMovePos, int nPos) {
               return iStartMovePos - nPos;
            }
         };
      }
   }

   public final void ueExA() {
      this.mAcUSAPEAc = null;
      if (CFG.menus.getInSelectCiv()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                  for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
                     if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() == CFG.core.getPlayer(i).getCivId()) {
                        return;
                     }
                  }

                  CFG.setDialogType(DialogType.SELECT_CIVILIZATION);
               }
            }
         };
      } else if (CFG.menus.getInGameView()) {
         if (CFG.gameAction.getActiveTurnStateID() != GameAction.TurnStates.LOAD_AI_RTO
            && CFG.gameAction.getActiveTurnStateID() != GameAction.TurnStates.LOADING_NEXT_TURN) {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  if (CFG.SPECTATOR_MODE) {
                     if (CFG.core.getActiveProvID() >= 0) {
                        if (CFG.SPECTATOR_MODE_DIPLOMACY_ACTIONS_MODE) {
                           if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                              && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
                              int civID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              CFG.core.disableDrawCivilizationRegions(CFG.getActiveCivInfoId());
                              CFG.setActiveCivInfoId(civID);
                              CFG.updateActiveCivilizationInfoInGame();
                              if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DIPLOMACY_MODE) {
                                 if (CFG.FOG_OF_WAR == 2) {
                                    CFG.core.enableDrawCivilizationRegions_FogOfWar(CFG.getActiveCivInfoId(), 1);
                                 } else {
                                    CFG.core.enableDrawCivilizationRegions(CFG.getActiveCivInfoId(), 1);
                                 }
                              }
                           } else {
                              CFG.toastM.addM(CFG.lang.get("Denied"));
                           }

                           CFG.SPECTATOR_MODE_DIPLOMACY_ACTIONS_MODE = false;
                           return;
                        }

                        if (CFG.SPECTATOR_MODE_DECLARE_WAR_MODE == 0) {
                           if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                              && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
                              CFG.menus.rebuildInGame_DeclareWar(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                           } else {
                              CFG.toastM.addM(CFG.lang.get("Denied"));
                           }

                           CFG.SPECTATOR_MODE_DECLARE_WAR_MODE = -1;
                           return;
                        }

                        if (!CFG.SPECTATOR_MODE_LOCK_CIV) {
                           if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()
                              && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).setCivId(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).loadPlayersFlag();
                              CFG.setActiveCivInfoId(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                              CFG.updateActiveCivilizationInfoInGame();
                              CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                              CFG.menus.setVisible_Menu_InGame_CurrentWars(true);
                              CFG.menus.rebuildInGame_Messages();
                              if (CFG.menus.getVisible_InGame_Budget()) {
                                 CFG.menus.setVisible_InGame_Budget(true);
                              }

                              if (CFG.menus.getVisible_InGame_FlagAction() && !CFG.menus.getVisible_InGame_FlagAction_Console()) {
                                 CFG.menus.setVisible_InGame_FlagAction(true);
                              }

                              if (CFG.menus.getVisibleInGame_VictoryConditions()) {
                                 CFG.menus.rebuildInGame_VictoryConditions();
                              }

                              if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DIPLOMACY_MODE) {
                                 CFG.core.disableDrawCivilizationRegions_Active();
                                 CFG.core.enableDrawCivilizationRegions_ActiveProvince();
                              } else if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_INCOME_MODE
                                 && CFG.menus.getVisible_InGame_View_Stats()) {
                                 CFG.menus.setVisible_InGame_ViewIncome(true);
                              }
                           }
                        } else if (CFG.core.getActiveProvID() >= 0) {
                           CFG.core.autoBuildChooseProvinceMode(false);
                           int nCivID = CFG.getActiveCivInfo_BasedOnActiveProvinceID(CFG.core.getActiveProvID());
                           if (nCivID > 0 && CFG.getActiveCivInfoId() != nCivID) {
                              if (CFG.mapModesManager.getActiveMapModeID() >= 0) {
                                 CFG.mapModesManager.getActiveView().updateActiveCivInfo_ExtraAction(nCivID);
                              }

                              if (CFG.menus.getInGame_CivInfo().getVisibleM()) {
                                 CFG.setActiveCivInfoId(nCivID);
                                 CFG.updateActiveCivilizationInfoInGame();
                                 if (CFG.mapModesManager.getActiveMapModeID() >= 0) {
                                    CFG.mapModesManager.getActiveView().setActiveProvinceAction();
                                 }
                              }
                           }

                           if (RTS.isEnabled() && !RTS.PAUSE) {
                              RTS.updateTimePast_AfterAction(0.5F);
                           }
                        }
                     }
                  } else if (CFG.core.getActiveProvID() >= 0) {
                     if (CFG.OUDH == 0) {
                        if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                           && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
                           for (int c = CFG.LPHE.size() - 1; c >= 0; c--) {
                              CFG.mvTFL(
                                 CFG.LPHE.get(c), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()
                              );
                           }
                        } else {
                           CFG.toastM.addM(CFG.lang.get("Denied"));
                        }

                        CFG.OUDH = -1;
                        return;
                     }

                     CFG.core.autoBuildChooseProvinceMode(false);
                     int nCivID = CFG.getActiveCivInfo_BasedOnActiveProvinceID(CFG.core.getActiveProvID());
                     if (nCivID > 0 && CFG.getActiveCivInfoId() != nCivID) {
                        if (CFG.mapModesManager.getActiveMapModeID() >= 0) {
                           CFG.mapModesManager.getActiveView().updateActiveCivInfo_ExtraAction(nCivID);
                        }

                        if (CFG.menus.getInGame_CivInfo().getVisibleM()) {
                           CFG.setActiveCivInfoId(nCivID);
                           CFG.updateActiveCivilizationInfoInGame();
                           if (CFG.mapModesManager.getActiveMapModeID() >= 0) {
                              CFG.mapModesManager.getActiveView().setActiveProvinceAction();
                           }
                        }
                     }

                     if (RTS.isEnabled() && !RTS.PAUSE) {
                        RTS.updateTimePast_AfterAction(0.5F);
                     }
                  }
               }
            };
         } else {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  CFG.core.setActiveProvID(-1);
                  if (CFG.gameAction.getActiveTurnStateID() != GameAction.TurnStates.LOAD_AI_RTO
                     && CFG.gameAction.getActiveTurnStateID() != GameAction.TurnStates.LOADING_NEXT_TURN) {
                     TouchManager.this.ueExA();
                  }
               }
            };
         }
      } else if (CFG.menus.getInGame_Timeline() || CFG.menus.getInVictory()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     CFG.core.setActiveProvID(-1);
                  } else if (CFG.timelapseManager.timelineOwners.get(CFG.core.getActiveProvID()) > 0) {
                     CFG.toastM
                        .addM(
                           CFG.core.getCiv(CFG.timelapseManager.timelineOwners.get(CFG.core.getActiveProvID())).getCivName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES
                        );
                     CFG.toastM.setTimeInView(1500);
                  }
               }
            }
         };
      } else if (CFG.menus.getInGame_Formable_Civ_Provinces() || CFG.menus.getInGame_FormAnimation()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               CFG.core.setActiveProvID(-1);
            }
         };
      } else if (CFG.menus.getInCreateNewGame()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               try {
                  if (CFG.core.getActiveProvID() >= 0) {
                     try {
                        if (CFG.menus.getVisible_CreateNewGame_AddCiv()) {
                           if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                              if (CFG.brushMode && !TouchManager.this.actionBrush) {
                                 TouchManager.this.actionMoveMap(nPX, nPY);
                                 TouchManager.this.actionBrushMove = true;
                              }

                              return;
                           }

                           if (CFG.brushMode) {
                              if (TouchManager.this.actionBrushMove) {
                                 TouchManager.this.actionMoveMap(nPX, nPY);
                                 return;
                              }

                              TouchManager.this.actionBrush = true;
                           }

                           if (Menu_CreateNewGame_AddCiv.addProvinceMode) {
                              if (CFG.core.getActiveProvID() >= 0
                                 && CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() < 0
                                 && !CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()
                                 && !CFG.core.getProv(CFG.core.getActiveProvID()).getIsCapital2()) {
                                 Menu_CreateNewGame_AddCiv.addProvince(CFG.core.getActiveProvID());
                                 CFG.menus.rebuildCreateNewGame_AddCiv();
                              }
                           } else {
                              Menu_CreateNewGame_AddCiv.removeProvince(CFG.core.getActiveProvID());
                              CFG.menus.rebuildCreateNewGame_AddCiv();
                           }
                        }
                     } catch (Exception ex) {
                        CFG.exceptionStack(ex);
                     }

                     if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                        && CFG.getActiveCivInfoId() != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                        if (!CFG.core.getCiv(CFG.getActiveCivInfoId()).getIsPlayer()) {
                           CFG.core.disableDrawCivilizationRegions(CFG.getActiveCivInfoId());
                        }

                        CFG.setActiveCivInfoId(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                        CFG.updateActiveCivInfo_CreateNewGame();
                        CFG.core.enableDrawCivilizationRegions(CFG.getActiveCivInfoId(), 1);
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }
         };
      } else if (CFG.menus.getInGameAC()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               try {
                  if (CFG.core.getActiveProvID() >= 0) {
                     try {
                        if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                           if (CFG.brushMode && !TouchManager.this.actionBrush) {
                              TouchManager.this.actionMoveMap(nPX, nPY);
                              TouchManager.this.actionBrushMove = true;
                           }

                           return;
                        }

                        if (CFG.brushMode) {
                           if (TouchManager.this.actionBrushMove) {
                              TouchManager.this.actionMoveMap(nPX, nPY);
                              return;
                           }

                           TouchManager.this.actionBrush = true;
                        }

                        if (Menu_InGame_AddCiv.provinceID < 0) {
                           if (CFG.core.getActiveProvID() >= 0
                              && CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() < 0
                              && !CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()
                              && !CFG.core.getProv(CFG.core.getActiveProvID()).getIsCapital2()) {
                              Menu_InGame_AddCiv.provinceID = CFG.core.getActiveProvID();
                              CFG.menus.rebuildInGame_AddCiv();
                           }
                        } else if (Menu_InGame_AddCiv.addProvinceMode) {
                           if (CFG.core.getActiveProvID() >= 0
                              && CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() < 0
                              && !CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()
                              && !CFG.core.getProv(CFG.core.getActiveProvID()).getIsCapital2()) {
                              Menu_InGame_AddCiv.addProvince(CFG.core.getActiveProvID());
                              CFG.menus.rebuildInGame_AddCiv();
                           }
                        } else {
                           Menu_InGame_AddCiv.removeProvince(CFG.core.getActiveProvID());
                           CFG.menus.rebuildInGame_AddCiv();
                        }
                     } catch (Exception ex) {
                        CFG.exceptionStack(ex);
                     }
                  }
               } catch (Exception ex) {
                  CFG.exceptionStack(ex);
               }
            }
         };
      } else if (CFG.menus.getInSelectAvailableCivilizations()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0
                  && !CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()
                  && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                  CFG.menus.getSelectAvailableCivilizations().getMenuElem(3).setVisibleE(true);
                  CFG.menus.getSelectAvailableCivilizations().getMenuElem(3).setClickable(true);
                  CFG.menus
                     .getSelectAvailableCivilizations()
                     .getMenuElem(3)
                     .setCheckboxSt(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getIsAvailable());
                  if (CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getIsAvailable()) {
                     CFG.menus
                        .getSelectAvailableCivilizations()
                        .getMenuElem(3)
                        .setTextE(CFG.lang.get("Disable") + " - " + CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getCivName());
                     if (CFG.core.getAvailableCivilizations() < 3) {
                        CFG.menus.getSelectAvailableCivilizations().getMenuElem(3).setClickable(false);
                     }
                  } else {
                     CFG.menus
                        .getSelectAvailableCivilizations()
                        .getMenuElem(3)
                        .setTextE(CFG.lang.get("Enable") + " - " + CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getCivName());
                  }

                  CFG.menus.getSelectAvailableCivilizations().updateButtonWidth(3, CFG.PADD, CFG.BUTTON_W * 2);
               } else {
                  CFG.menus.getSelectAvailableCivilizations().getMenuElem(3).setVisibleE(false);
                  CFG.menus.getSelectAvailableCivilizations().getMenuElem(3).setClickable(false);
               }
            }
         };
      } else if (CFG.menus.getInGame_PeaceTreaty()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (Menu_PeaceTreaty_Response.DRAW_TREATY_PROVINCES) {
                  CFG.peaceTreatyData
                     .takeProvince(
                        CFG.core.getActiveProvID(),
                        CFG.peaceTreatyData.brushCivID,
                        CFG.core.getCiv(CFG.peaceTreatyData.brushCivID).getIsPlayer()
                           ? CFG.peaceTreatyData.brushCivID
                           : CFG.core.getPlayer(CFG.peaceTreatyData.playerTurnID).getCivId()
                     );
               }
            }
         };
      } else if (CFG.menus.getInGame_PeaceTreaty_Response()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               CFG.core.setActiveProvID(-1);
            }
         };
      } else if (CFG.menus.getInCreateScenario_Civilizations()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               CFG.updateCreateScenario_Civilizations();
            }
         };
      } else if (CFG.menus.getInCreateScenario_Civilizations_Select()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               CFG.core.setActiveProvID(CFG.iCreateScenario_ActiveProvinceID);
            }
         };
      } else if (CFG.menus.getInCreateScenario_TechnologyLevels()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != 0) {
                     if (CFG.createScenarioAssignProvsCiv > 0) {
                        CFG.core.disableDrawCivilizationRegions(CFG.createScenarioAssignProvsCiv);
                     }

                     CFG.createScenarioAssignProvsCiv = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                     CFG.menus.set_CreateScenario_TechnologyLevels_Slider((int)(CFG.core.getCiv(CFG.createScenarioAssignProvsCiv).getTechLevel() * 100.0F));
                     if (CFG.createScenarioAssignProvsCiv > 0) {
                        CFG.core.enableDrawCivilizationRegions(CFG.createScenarioAssignProvsCiv, 0);
                     }
                  } else {
                     CFG.menus.set_CreateScenario_TechnologyLevels_SliderCivs();
                  }
               }
            }
         };
      } else if (CFG.menus.getInCreateScenario_Happiness()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != 0) {
                  if (CFG.createScenarioAssignProvsCiv > 0) {
                     CFG.core.disableDrawCivilizationRegions(CFG.createScenarioAssignProvsCiv);
                  }

                  CFG.createScenarioAssignProvsCiv = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                  CFG.menus.set_CreateScenario_Happiness_Slider(CFG.core.getCiv(CFG.createScenarioAssignProvsCiv).getHappiness());
                  if (CFG.createScenarioAssignProvsCiv > 0) {
                     CFG.core.enableDrawCivilizationRegions(CFG.createScenarioAssignProvsCiv, 0);
                  }
               }
            }
         };
      } else if (CFG.menus.getInCreateScenario_StartingMoney()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != 0) {
                  if (CFG.createScenarioAssignProvsCiv > 0) {
                     CFG.core.disableDrawCivilizationRegions(CFG.createScenarioAssignProvsCiv);
                  }

                  CFG.createScenarioAssignProvsCiv = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                  CFG.menus
                     .set_CreateScenario_StartingMoney_Slider(
                        (int)(
                           CFG.core.getCiv(CFG.createScenarioAssignProvsCiv).getGold() == -999999L
                              ? CFG.core.getGameScenars().getScenario_StartingMoney()
                              : CFG.core.getCiv(CFG.createScenarioAssignProvsCiv).getGold()
                        )
                     );
                  if (CFG.createScenarioAssignProvsCiv > 0) {
                     CFG.core.enableDrawCivilizationRegions(CFG.createScenarioAssignProvsCiv, 0);
                  }
               }
            }
         };
      } else if (CFG.menus.getInCreateScenario_Available_Provinces()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (!TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }
                  } else if (!TouchManager.this.actionBrushMove) {
                     if (!CFG.bSetWasteland_AvailableProvinces || CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() < 0) {
                        CFG.core.setWasteland(CFG.core.getActiveProvID(), CFG.bSetWasteland_AvailableProvinces);
                     }

                     CFG.updateNumOfAvailableProvinces();
                     TouchManager.this.actionBrush = true;
                  } else {
                     TouchManager.this.actionMoveMap(nPX, nPY);
                  }
               }
            }
         };
      } else if (CFG.menus.getInMapEditor_WastelandMaps_Edit()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (!TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }
                  } else if (!TouchManager.this.actionBrushMove) {
                     if (CFG.bSetWasteland_AvailableProvinces) {
                        if (CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() < 0) {
                           CFG.core.setWasteland(CFG.core.getActiveProvID(), CFG.bSetWasteland_AvailableProvinces);
                        }
                     } else {
                        CFG.core.setWasteland(CFG.core.getActiveProvID(), CFG.bSetWasteland_AvailableProvinces);
                     }

                     CFG.updateNumOfAvailableProvinces();
                     TouchManager.this.actionBrush = true;
                  } else {
                     TouchManager.this.actionMoveMap(nPX, nPY);
                  }
               }
            }
         };
      } else if (CFG.menus.getInMapEditor_ArmySeaBoxes_Add()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPY() < 0) {
                     Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.setPX(-CFG.map.getMpC().getPX() + (int)(nPX / CFG.map.getMpS().getCurrSc()));
                     Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.setPY(-CFG.map.getMpC().getPY() + (int)(nPY / CFG.map.getMpS().getCurrSc()));
                  } else if (Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPY() < 0) {
                     Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.setPX(-CFG.map.getMpC().getPX() + (int)(nPX / CFG.map.getMpS().getCurrSc()));
                     Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.setPY(-CFG.map.getMpC().getPY() + (int)(nPY / CFG.map.getMpS().getCurrSc()));
                  } else {
                     int tempPosX = -CFG.map.getMpC().getPX() + (int)(nPX / CFG.map.getMpS().getCurrSc());
                     int tempPosY = -CFG.map.getMpC().getPY() + (int)(nPY / CFG.map.getMpS().getCurrSc());
                     int tempWidthFirst = (int)Math.ceil(
                        Math.sqrt(
                           (Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPX() - tempPosX) * (Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPX() - tempPosX)
                              + (tempPosY - Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPY())
                                 * (tempPosY - Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPY())
                        )
                     );
                     int tempWidthSecond = (int)Math.ceil(
                        Math.sqrt(
                           (Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPX() - tempPosX)
                                 * (Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPX() - tempPosX)
                              + (tempPosY - Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPY())
                                 * (tempPosY - Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPY())
                        )
                     );
                     if (tempWidthFirst < tempWidthSecond) {
                        Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.setPX(-CFG.map.getMpC().getPX() + (int)(nPX / CFG.map.getMpS().getCurrSc()));
                        Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.setPY(-CFG.map.getMpC().getPY() + (int)(nPY / CFG.map.getMpS().getCurrSc()));
                     } else {
                        Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.setPX(-CFG.map.getMpC().getPX() + (int)(nPX / CFG.map.getMpS().getCurrSc()));
                        Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.setPY(-CFG.map.getMpC().getPY() + (int)(nPY / CFG.map.getMpS().getCurrSc()));
                     }
                  }

                  if (CFG.core.getActiveProvID() != CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1) {
                     CFG.core.setActiveProvID(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1);
                  }
               }
            }
         };
      } else if (CFG.menus.getInCrScAs()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (CFG.brushMode && !TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }

                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.createScenarioAssignProvsCiv >= 0) {
                     for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                        if (CFG.core.getCiv(i).getCapitalProvID() == CFG.core.getActiveProvID()) {
                           if (!CFG.brushMode && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.createScenarioAssignProvsCiv) {
                              CFG.setDialogType(DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
                           }

                           return;
                        }
                     }

                     if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.createScenarioAssignProvsCiv
                        && CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() < 0) {
                        if (CFG.SCENARIO_EDITOR_ASSIGN_ONLY_NEUTRAL && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != 0) {
                           return;
                        }

                        if (CFG.SCENARIO_EDITOR_OCCUPATION) {
                           CFG.core.getProv(CFG.core.getActiveProvID()).setCivId(CFG.createScenarioAssignProvsCiv, false, false);
                           CFG.core.getProv(CFG.core.getActiveProvID()).resetArmiesAll(-1);
                           CFG.core.getProv(CFG.core.getActiveProvID()).buildProvinceCore();
                           CFG.core.setActiveProvID(CFG.core.getActiveProvID());
                        } else {
                           CFG.addUndoAssignProvinces(CFG.core.getActiveProvID(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                           CFG.core.getProv(CFG.core.getActiveProvID()).setCivId(CFG.createScenarioAssignProvsCiv, false, false);
                           CFG.core.getProv(CFG.core.getActiveProvID()).setTrueOwnerOfProv(CFG.createScenarioAssignProvsCiv);
                           CFG.core.getProv(CFG.core.getActiveProvID()).resetArmiesAll(-1);
                           CFG.core.getProv(CFG.core.getActiveProvID()).buildProvinceCore();
                           CFG.core.setActiveProvID(CFG.core.getActiveProvID());
                        }
                     }
                  } else {
                     for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                        if (CFG.core.getCiv(i).getCapitalProvID() == CFG.core.getActiveProvID()) {
                           if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.createScenarioAssignProvsCiv) {
                              CFG.setDialogType(DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
                           }

                           return;
                        }
                     }
                  }
               }
            }
         };
      } else if (CFG.menus.getInGameAssign()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (CFG.brushMode && !TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }

                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.createScenarioAssignProvsCiv >= 0) {
                     for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                        if (CFG.core.getCiv(i).getCapitalProvID() == CFG.core.getActiveProvID()) {
                           if (!CFG.brushMode && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.createScenarioAssignProvsCiv) {
                              CFG.setDialogType(DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
                           }

                           return;
                        }
                     }

                     if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.createScenarioAssignProvsCiv
                        && CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() < 0) {
                        int provID = CFG.core.getActiveProvID();
                        if (CFG.SCENARIO_EDITOR_OCCUPATION) {
                           CFG.core.getCiv(CFG.core.getProv(provID).getCivId()).uFOL = true;
                           List<Integer> tempCivs = new ArrayList<>();
                           List<Integer> tempArmies = new ArrayList<>();

                           for (int j = 0; j < CFG.core.getProv(provID).getCivsSize(); j++) {
                              tempCivs.add(CFG.core.getProv(provID).getCivId(j));
                              tempArmies.add(CFG.core.getProv(provID).getArmyID(j));
                           }

                           int iToCivID = CFG.createScenarioAssignProvsCiv;
                           int nArmyNewOwnerArmy = CFG.core.getProv(provID).getArmyCivID1(iToCivID);
                           int nOwnerArmy = CFG.core.getProv(provID).getArmyID(0);
                           int nOwnerCivID = CFG.core.getProv(provID).getCivId();
                           CFG.core.getProv(provID).updateArmy4(0);
                           CFG.core.getProv(provID).updateArmy4(iToCivID, 0);
                           CFG.core.getProv(provID).setCivId(iToCivID, false);
                           CFG.core.getProv(provID).updateArmy4(iToCivID, nArmyNewOwnerArmy);
                           CFG.core.getProv(provID).updateArmy4(nOwnerCivID, nOwnerArmy);

                           for (int j = 0; j < tempCivs.size(); j++) {
                              if (CFG.core.getCiv(tempCivs.get(j)).getPuppetOfCiv() != iToCivID
                                 && CFG.core.getCiv(iToCivID).getPuppetOfCiv() != tempCivs.get(j)
                                 && (
                                    CFG.core.getCiv(tempCivs.get(j)).getAlliance() <= 0
                                       || CFG.core.getCiv(tempCivs.get(j)).getAlliance() != CFG.core.getCiv(iToCivID).getAlliance()
                                 )
                                 && CFG.core.getMilitaryAccess(tempCivs.get(j), iToCivID) <= 0) {
                                 CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivs.get(j), provID, tempArmies.get(j));
                              }
                           }

                           CFG.core.getCiv(CFG.core.getProv(provID).getCivId()).uFOL = true;
                           CFG.core.setActiveProvID(provID);
                        } else {
                           CFG.core.getCiv(CFG.core.getProv(provID).getCivId()).uFOL = true;
                           List<Integer> tempCivs = new ArrayList<>();
                           List<Integer> tempArmies = new ArrayList<>();

                           for (int j = 0; j < CFG.core.getProv(provID).getCivsSize(); j++) {
                              tempCivs.add(CFG.core.getProv(provID).getCivId(j));
                              tempArmies.add(CFG.core.getProv(provID).getArmyID(j));
                           }

                           int iToCivID = CFG.createScenarioAssignProvsCiv;
                           int nArmyNewOwnerArmy = CFG.core.getProv(provID).getArmyCivID1(iToCivID);
                           int nOwnerArmy = CFG.core.getProv(provID).getArmyID(0);
                           int nOwnerCivID = CFG.core.getProv(provID).getCivId();
                           CFG.core.getProv(provID).updateArmy4(0);
                           CFG.core.getProv(provID).updateArmy4(iToCivID, 0);
                           CFG.core.getProv(provID).setTrueOwnerOfProv(iToCivID);
                           CFG.core.getProv(provID).setCivId(iToCivID, false);
                           CFG.core.getProv(provID).updateArmy4(iToCivID, nArmyNewOwnerArmy);
                           CFG.core.getProv(provID).updateArmy4(nOwnerCivID, nOwnerArmy);

                           for (int j = 0; j < tempCivs.size(); j++) {
                              if (CFG.core.getCiv(tempCivs.get(j)).getPuppetOfCiv() != iToCivID
                                 && CFG.core.getCiv(iToCivID).getPuppetOfCiv() != tempCivs.get(j)
                                 && (
                                    CFG.core.getCiv(tempCivs.get(j)).getAlliance() <= 0
                                       || CFG.core.getCiv(tempCivs.get(j)).getAlliance() != CFG.core.getCiv(iToCivID).getAlliance()
                                 )
                                 && CFG.core.getMilitaryAccess(tempCivs.get(j), iToCivID) <= 0) {
                                 CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivs.get(j), provID, tempArmies.get(j));
                              }
                           }

                           CFG.core.getCiv(CFG.core.getProv(provID).getCivId()).uFOL = true;
                           CFG.core.setActiveProvID(provID);
                        }
                     }
                  } else {
                     for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                        if (CFG.core.getCiv(i).getCapitalProvID() == CFG.core.getActiveProvID()) {
                           if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.createScenarioAssignProvsCiv) {
                              CFG.setDialogType(DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
                           }

                           return;
                        }
                     }
                  }
               }
            }
         };
      } else if (CFG.menus.getInCreateScenario_SetUpArmy()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv() || CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() >= 0) {
                     if (CFG.brushMode) {
                        if (!TouchManager.this.actionBrush) {
                           TouchManager.this.actionMoveMap(nPX, nPY);
                           TouchManager.this.actionBrushMove = true;
                        }
                     } else if (CFG.selectMode && CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                        CFG.core.getProvSelected().clearSelectedProvinces();
                        CFG.menus.rebuildCreateScenario_SetUpArmies_Sliders();
                        if (CFG.menus.getVisible_CreateScenario_SetUpArmies_Civs()) {
                           CFG.menus.rebuildCreateScenario_SetUpArmies_Civs();
                        }
                     }

                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.selectMode) {
                     if (CFG.brushMode) {
                        CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                     } else {
                        CFG.core.getProvSelected().clearSelectedProvinces();
                        CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                     }
                  } else {
                     CFG.core.getProvSelected().removeProv(CFG.core.getActiveProvID());
                  }

                  CFG.menus.rebuildCreateScenario_SetUpArmies_Sliders();
                  if (CFG.menus.getVisible_CreateScenario_SetUpArmies_Civs()) {
                     CFG.menus.rebuildCreateScenario_SetUpArmies_Civs();
                  }
               }
            }
         };
      } else if (CFG.menus.getInCreateScenario_Events_SelectProvinces()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (CFG.brushMode) {
                        if (!TouchManager.this.actionBrush) {
                           TouchManager.this.actionMoveMap(nPX, nPY);
                           TouchManager.this.actionBrushMove = true;
                        }
                     } else if (CFG.selectMode && CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                        CFG.core.getProvSelected().clearSelectedProvinces();
                     }

                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.selectMode) {
                     if (CFG.brushMode) {
                        CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                     } else {
                        CFG.core.getProvSelected().clearSelectedProvinces();
                        CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                     }
                  } else {
                     CFG.core.getProvSelected().removeProv(CFG.core.getActiveProvID());
                  }
               }
            }
         };
      } else if (CFG.menus.getInCreateScenario_Cores()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv() || CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() >= 0) {
                     if (CFG.brushMode) {
                        if (!TouchManager.this.actionBrush) {
                           TouchManager.this.actionMoveMap(nPX, nPY);
                           TouchManager.this.actionBrushMove = true;
                        }
                     } else if (CFG.selectMode && CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                        CFG.core.getProvSelected().clearSelectedProvinces();
                     }

                     CFG.menus.rebuildCreateScenario_Cores_SetUp();
                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.selectMode) {
                     if (CFG.brushMode) {
                        CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                     } else {
                        CFG.core.getProvSelected().clearSelectedProvinces();
                        CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                     }
                  } else {
                     CFG.core.getProvSelected().removeProv(CFG.core.getActiveProvID());
                  }

                  CFG.menus.rebuildCreateScenario_Cores_SetUp();
               }
            }
         };
      } else if (CFG.menus.getInMapEditor_FormableCivs_Edit()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (CFG.brushMode && !TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }

                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.selectMode) {
                     if (CFG.brushMode) {
                        CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                     } else {
                        CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                     }
                  } else {
                     CFG.core.getProvSelected().removeProv(CFG.core.getActiveProvID());
                  }
               }
            }
         };
      } else if (CFG.menus.getInCreateScenario_HolyRomanEmpire()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (CFG.brushMode && !TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }

                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.selectMode) {
                     if (CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID()) && CFG.hreMgr.addProvince(CFG.core.getActiveProvID())) {
                        CFG.menus.rebuildCreateScenario_HolyRomanEmpire_Princes();
                     }
                  } else if (CFG.core.getProvSelected().removeProv(CFG.core.getActiveProvID()) && CFG.hreMgr.removeProvince(CFG.core.getActiveProvID())) {
                     CFG.menus.rebuildCreateScenario_HolyRomanEmpire_Princes();
                  }
               }
            }
         };
      } else if (CFG.menus.getInGame_CreateAVassal()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()
                     || !CFG.core.getProvSelected().canBeReleasedAsVassal(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getActiveProvID())) {
                     if (CFG.brushMode && !TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }

                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.selectMode) {
                     if (CFG.core.getProvSelected().canBeReleasedAsVassal(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getActiveProvID())) {
                        if (CFG.brushMode) {
                           CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                           CFG.updateCreateAVassalCivInfo();
                        } else {
                           CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                           CFG.updateCreateAVassalCivInfo();
                        }
                     }
                  } else {
                     CFG.core.getProvSelected().removeProv(CFG.core.getActiveProvID());
                     boolean resetCapital = true;

                     for (int i = 0; i < CFG.core.getProvSelected().getProvSize(); i++) {
                        if (CFG.createVassalData.iCapitalProvinceID == CFG.core.getProvSelected().getProv(i)) {
                           resetCapital = false;
                           break;
                        }
                     }

                     if (resetCapital) {
                        CFG.createVassalData.iCapitalProvinceID = -1;
                     }

                     CFG.updateCreateAVassalCivInfo();
                  }
               }
            }
         };
      } else if (CFG.menus.getInGame_SelectProvinces()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()
                     || CFG.FOG_OF_WAR == 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getActiveProvID())
                     || CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID
                     || CFG.core.getProv(CFG.core.getActiveProvID()).getTrueOwnerOfProv() != CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID) {
                     if (CFG.brushMode && !TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }

                     return;
                  }

                  if (CFG.brushMode) {
                     if (TouchManager.this.actionBrushMove) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        return;
                     }

                     TouchManager.this.actionBrush = true;
                  }

                  if (CFG.selectMode) {
                     if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() == CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID
                        && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() == CFG.core.getProv(CFG.core.getActiveProvID()).getTrueOwnerOfProv()) {
                        if (CFG.brushMode) {
                           CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                        } else {
                           CFG.core.getProvSelected().addProv(CFG.core.getActiveProvID());
                        }
                     }
                  } else {
                     CFG.core.getProvSelected().removeProv(CFG.core.getActiveProvID());
                  }
               }
            }
         };
      } else if (CFG.menus.getInGame_TradeSelectCiv()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0
                  && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.tradeRequest.iCivLEFT
                  && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.tradeRequest.iCivRIGHT
                  && !CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()
                  && CFG.core.getProv(CFG.core.getActiveProvID()).getWastelandLvl() < 0
                  && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                  && (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getActiveProvID()))) {
                  CFG.setDialogType(DialogType.TRADE_REQUEST_SELECT_CIV);
               }
            }
         };
      } else if (CFG.menus.getInManageDiplomacy()) {
         if (CFG.menus.getInManageDiplomacy_Relations_Interactive()) {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                     if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID) {
                        CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(1).setClickable(true);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(2).setClickable(true);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(3).setClickable(true);
                        CFG.menus
                           .getManageDiplomacy_Relations_Interactive()
                           .getMenuElem(2)
                           .setCurr(
                              (int)CFG.core
                                 .getCivRelationOfCivB(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID, CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2)
                           );
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(4).setClickable(true);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(5).setClickable(true);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(6).setClickable(true);
                        CFG.menus
                           .getManageDiplomacy_Relations_Interactive()
                           .getMenuElem(5)
                           .setCurr(
                              (int)CFG.core
                                 .getCivRelationOfCivB(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2, CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID)
                           );
                     } else {
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(1).setClickable(false);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(2).setClickable(false);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(3).setClickable(false);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(2).setCurr(0);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(4).setClickable(false);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(5).setClickable(false);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(6).setClickable(false);
                        CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(5).setCurr(0);
                        CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2 = 0;
                     }
                  }
               }
            };
         } else if (CFG.menus.getInManageDiplomacy_Pacts3()) {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                     && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                     CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                     CFG.menus.rebuildManageDiplomacy_Pacts_List();
                  }
               }
            };
         } else if (CFG.menus.getInManageDiplomacy_Truces()) {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                     && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                     CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                     CFG.menus.rebuildManageDiplomacy_Trcues_List();
                  }
               }
            };
         } else if (CFG.menus.getInManageDiplomacy_Guarantee()) {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                     && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                     CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                     CFG.menus.rebuildManageDiplomacy_Guarantee_List();
                  }
               }
            };
         } else if (CFG.menus.getInManageDiplomacy_DefensivePact()) {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                     && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                     CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                     CFG.menus.rebuildManageDiplomacy_DefensivePacts_List();
                  }
               }
            };
         } else if (CFG.menus.getInManageDiplomacy_MilitaryAccess()) {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                     && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                     CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                     CFG.menus.rebuildManageDiplomacy_MilitaryAccess_List();
                  }
               }
            };
         } else if (CFG.menus.getInManageDiplomacy_Vassals()) {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                     && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                     CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                     CFG.menus.rebuildManageDiplomacy_Vassals_List();
                  }
               }
            };
         } else {
            this.mAcUSAPEAc = new TouchManager.ExtraAction() {
               @Override
               public void extraAction(int nPX, int nPY) {
               }
            };
         }
      } else if (CFG.menus.getInCreateCity()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  CFG.editorCity.setPosX(((int)(nPX / CFG.map.getMpS().getCurrSc()) - CFG.map.getMpC().getPX()) / CFG.map.getMpB().getMapSc3());
                  CFG.editorCity.setPosY(((int)(nPY / CFG.map.getMpS().getCurrSc()) - CFG.map.getMpC().getPY()) / CFG.map.getMpB().getMapSc3());
                  if (CFG.editorCity.getPoX() > CFG.map.getMpB().getWidthM() / CFG.map.getMpB().getMapSc3()) {
                     CFG.editorCity.setPosX(CFG.editorCity.getPoX() % (CFG.map.getMpB().getWidthM() / CFG.map.getMpB().getMapSc3()));
                  }

                  CFG.menus.getCreateCity_UpdateSaveButton();
               }
            }
         };
      } else if (CFG.menus.getInMapEditor_Terrain()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (!TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }
                  } else if (!TouchManager.this.actionBrushMove) {
                     Editor_TerrainType.actionSave(true);
                     TouchManager.this.actionBrush = true;
                  } else {
                     TouchManager.this.actionMoveMap(nPX, nPY);
                  }
               }
            }
         };
      } else if (CFG.menus.getInMapEditor_GrowthRate()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (!TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }
                  } else if (!TouchManager.this.actionBrushMove) {
                     Editor_GrowthRate.actionSave(true);
                     TouchManager.this.actionBrush = true;
                  } else {
                     TouchManager.this.actionMoveMap(nPX, nPY);
                  }
               }
            }
         };
      } else if (CFG.menus.getInMapEditor_Continents()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (!TouchManager.this.actionBrushMove) {
                     Editor_Continents.actionSave(true);
                     TouchManager.this.actionBrush = true;
                  } else {
                     TouchManager.this.actionMoveMap(nPX, nPY);
                  }
               }
            }
         };
      } else if (CFG.menus.getInMapEditor_Regions()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (CFG.core.getProv(CFG.core.getActiveProvID()).getSeaProv()) {
                     if (!TouchManager.this.actionBrush) {
                        TouchManager.this.actionMoveMap(nPX, nPY);
                        TouchManager.this.actionBrushMove = true;
                     }
                  } else if (!TouchManager.this.actionBrushMove) {
                     Editor_MapRegions.actionSave(true);
                     TouchManager.this.actionBrush = true;
                  } else {
                     TouchManager.this.actionMoveMap(nPX, nPY);
                  }
               }
            }
         };
      } else if (CFG.menus.getInGameEditor_Regions()) {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.core.getActiveProvID() >= 0) {
                  if (!TouchManager.this.actionBrushMove) {
                     Editor_Regions.actionUpdateRegionID(true);
                     TouchManager.this.actionBrush = true;
                  } else {
                     TouchManager.this.actionMoveMap(nPX, nPY);
                  }
               }
            }
         };
      } else {
         this.mAcUSAPEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
            }
         };
      }

      this.mAxDEA = null;
      if (CFG.menus.getInManageDiplomacy()) {
         this.mAxDEA = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if ((
                     CFG.menus.getManageDiplomacy_Alliances().getVisibleM()
                        || CFG.menus.getInManageDiplomacy_Relations_Interactive()
                        || CFG.menus.getInManageDiplomacy_Pacts3()
                        || CFG.menus.getInManageDiplomacy_Truces()
                        || CFG.menus.getInManageDiplomacy_MilitaryAccess()
                        || CFG.menus.getInManageDiplomacy_DefensivePact()
                        || CFG.menus.getInManageDiplomacy_Guarantee()
                        || CFG.menus.getInManageDiplomacy_Vassals()
                  )
                  && CFG.core.getActiveProvID() >= 0
                  && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != 0) {
                  int tempOldActiveProvinceID = CFG.core.getActiveProvID();
                  CFG.core.setProvinceID((int)(nPX / CFG.map.getMpS().getCurrSc()), (int)(nPY / CFG.map.getMpS().getCurrSc()));
                  if (CFG.core.getActiveProvID() == tempOldActiveProvinceID) {
                     CFG.map.getMpC().setDisableMovingMap(true);
                     CFG.menus.getDrawCivilization().setVisible(true);
                     CFG.menus.getDrawCivilization().setCivID(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                     CFG.menus.getDrawCivilization().setPosX(nPX);
                     CFG.menus.getDrawCivilization().setPosY(nPY);
                  } else {
                     CFG.core.setActiveProvID(tempOldActiveProvinceID);
                  }
               }
            }
         };
      } else {
         this.mAxDEA = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
            }
         };
      }

      this.mpAMEAc = null;
      if (CFG.menus.getInManageDiplomacy()) {
         this.mpAMEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               CFG.menus.getDrawCivilization().setPosX(nPX);
               CFG.menus.getDrawCivilization().setPosY(nPY);
            }
         };
      } else {
         this.mpAMEAc = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
            }
         };
      }

      this.mAcUEA = null;
      if (CFG.menus.getInManageDiplomacy_Vassals()) {
         this.mAcUEA = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.map.getMpC().getDisableMovingMap()) {
                  if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                     for (int i = 0; i < CFG.menus.getManageDiplomacy_Vassals().getMenuElemsSize() - 1; i++) {
                        if (nPX >= CFG.menus.getManageDiplomacy_Vassals().getMenuElem(i).getPosXE() + CFG.menus.getManageDiplomacy_Vassals().getMenuPosX()
                           && nPX
                              <= CFG.menus.getManageDiplomacy_Vassals().getMenuElem(i).getPosXE()
                                 + CFG.menus.getManageDiplomacy_Vassals().getMenuPosX()
                                 + CFG.menus.getManageDiplomacy_Vassals().getMenuElem(i).getWidthE()
                           && nPY >= CFG.menus.getManageDiplomacy_Vassals().getMenuElem(i).getPosY() + CFG.menus.getManageDiplomacy_Vassals().getMenuPosY()
                           && nPY
                              <= CFG.menus.getManageDiplomacy_Vassals().getMenuElem(i).getPosY()
                                 + CFG.menus.getManageDiplomacy_Vassals().getMenuElem(i).getHeightE()
                                 + CFG.menus.getManageDiplomacy_Vassals().getMenuPosY()) {
                           if (i == 0) {
                              if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              } else {
                                 int tempID = CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1;
                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2;
                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = tempID;
                              }
                           } else if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                           } else {
                              int tempID = CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1;
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2;
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = tempID;
                           }

                           if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0 && CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 > 0) {
                              CFG.menus
                                 .getManageDiplomacy_Vassals()
                                 .getMenuElem(CFG.menus.getManageDiplomacy_Vassals().getMenuElemsSize() - 1)
                                 .setClickable(true);
                           }

                           if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0) {
                              CFG.menus
                                 .getManageDiplomacy_Vassals()
                                 .getMenuElem(0)
                                 .setTextE(CFG.core.getCiv(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getCivName());
                           } else {
                              CFG.menus.getManageDiplomacy_Vassals().getMenuElem(0).setTextE("");
                           }

                           if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 > 0) {
                              CFG.menus
                                 .getManageDiplomacy_Vassals()
                                 .getMenuElem(1)
                                 .setTextE(CFG.core.getCiv(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2).getCivName());
                           } else {
                              CFG.menus.getManageDiplomacy_Vassals().getMenuElem(1).setTextE("");
                           }
                           break;
                        }
                     }
                  }

                  CFG.core.setActiveProvID(-1);
                  CFG.menus.getDrawCivilization().setVisible(false);
                  CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
               }

               CFG.map.getMpC().setDisableMovingMap(false);
            }
         };
      } else if (CFG.menus.getInManageDiplomacy()) {
         this.mAcUEA = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               int i;
               label521: {
                  if (CFG.menus.getManageDiplomacy_Alliances().getVisibleM() && CFG.map.getMpC().getDisableMovingMap()) {
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        i = 0;

                        while (true) {
                           if (i < CFG.menus.getManageDiplomacy_Alliances().getMenuElemsSize()) {
                              if (nPX
                                    < CFG.menus.getManageDiplomacy_Alliances().getMenuElem(i).getPosXE()
                                       + CFG.menus.getManageDiplomacy_Alliances().getMenuPosX()
                                 || nPX
                                    > CFG.menus.getManageDiplomacy_Alliances().getMenuElem(i).getPosXE()
                                       + CFG.menus.getManageDiplomacy_Alliances().getMenuPosX()
                                       + CFG.menus.getManageDiplomacy_Alliances().getMenuElem(i).getWidthE()
                                 || nPY
                                    < CFG.menus.getManageDiplomacy_Alliances().getMenuElem(i).getPosY()
                                       + CFG.menus.getManageDiplomacy_Alliances().getMenuPosY()
                                 || nPY
                                    > CFG.menus.getManageDiplomacy_Alliances().getMenuElem(i).getPosY()
                                       + CFG.menus.getManageDiplomacy_Alliances().getMenuElem(i).getHeightE()
                                       + CFG.menus.getManageDiplomacy_Alliances().getMenuPosY()) {
                                 i++;
                                 continue;
                              }

                              if (i == 0) {
                                 CFG.core.addAlliance("");
                                 CFG.core.getAlliance(CFG.core.getAlliancesSize() - 1).addCivilization(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                                 if (CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance() != 0) {
                                    CFG.core
                                       .getAlliance(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance())
                                       .removeCivilization(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                                 }

                                 CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).setAlliance(CFG.core.getAlliancesSize() - 1);
                                 CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getAlliancesSize() - 1;
                                 CFG.menus.setMenuID(View.eCUSTOMIZE_ALLIANCE);
                                 CFG.core.disableDrawCivilizationRegions_ActiveProvince();
                                 CFG.menus.getDrawCivilization().setVisible(false);
                                 CFG.core.setActiveProvID(-1);
                                 CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
                                 return;
                              }

                              if (CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance() == 0) {
                                 break label521;
                              }

                              if (i != CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance()) {
                                 CFG.core
                                    .getAlliance(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance())
                                    .removeCivilization(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                                 break label521;
                              }
                           }

                           i = CFG.core.getActiveProvID();
                           CFG.core.setProvinceID((int)(nPX / CFG.map.getMpS().getCurrSc()), (int)(nPY / CFG.map.getMpS().getCurrSc()));
                           if (CFG.core.getActiveProvID() >= 0
                              && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0
                              && CFG.core.getProv(i).getCivId() != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                              if (CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance() > 0) {
                                 if (CFG.core.getCiv(CFG.core.getProv(i).getCivId()).getAlliance() != 0) {
                                    CFG.core
                                       .getAlliance(CFG.core.getCiv(CFG.core.getProv(i).getCivId()).getAlliance())
                                       .removeCivilization(CFG.core.getProv(i).getCivId());
                                 }

                                 CFG.core
                                    .getCiv(CFG.core.getProv(i).getCivId())
                                    .setAlliance(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance());
                                 CFG.core
                                    .getAlliance(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance())
                                    .addCivilization(CFG.core.getProv(i).getCivId());
                                 CFG.core.checkAlliances();
                                 CFG.menus.rebuildManageDiplomacy_Alliances();
                              } else {
                                 CFG.core.addAlliance("");
                                 CFG.core.getAlliance(CFG.core.getAlliancesSize() - 1).addCivilization(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                                 CFG.core.getAlliance(CFG.core.getAlliancesSize() - 1).addCivilization(CFG.core.getProv(i).getCivId());
                                 if (CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance() != 0) {
                                    CFG.core
                                       .getAlliance(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getAlliance())
                                       .removeCivilization(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                                 }

                                 if (CFG.core.getCiv(CFG.core.getProv(i).getCivId()).getAlliance() != 0) {
                                    CFG.core
                                       .getAlliance(CFG.core.getCiv(CFG.core.getProv(i).getCivId()).getAlliance())
                                       .removeCivilization(CFG.core.getProv(i).getCivId());
                                 }

                                 CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).setAlliance(CFG.core.getAlliancesSize() - 1);
                                 CFG.core.getCiv(CFG.core.getProv(i).getCivId()).setAlliance(CFG.core.getAlliancesSize() - 1);
                                 CFG.core.checkAlliances();
                                 CFG.menus.rebuildManageDiplomacy_Alliances();
                                 CFG.core.disableDrawCivilizationRegions_ActiveProvince();
                              }
                           }

                           CFG.menus.getDrawCivilization().setVisible(false);
                           CFG.core.setActiveProvID(-1);
                           CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
                           break;
                        }
                     }
                  } else if (CFG.menus.getInManageDiplomacy_Pacts3() && CFG.map.getMpC().getDisableMovingMap()) {
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        for (int ix = 0; ix < CFG.menus.getManageDiplomacy_Pacts3().getMenuElemsSize() - 1; ix++) {
                           if (nPX >= CFG.menus.getManageDiplomacy_Pacts3().getMenuElem(ix).getPosXE() + CFG.menus.getManageDiplomacy_Pacts3().getMenuPosX()
                              && nPX
                                 <= CFG.menus.getManageDiplomacy_Pacts3().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_Pacts3().getMenuPosX()
                                    + CFG.menus.getManageDiplomacy_Pacts3().getMenuElem(ix).getWidthE()
                              && nPY >= CFG.menus.getManageDiplomacy_Pacts3().getMenuElem(ix).getPosY() + CFG.menus.getManageDiplomacy_Pacts3().getMenuPosY()
                              && nPY
                                 <= CFG.menus.getManageDiplomacy_Pacts3().getMenuElem(ix).getPosY()
                                    + CFG.menus.getManageDiplomacy_Pacts3().getMenuElem(ix).getHeightE()
                                    + CFG.menus.getManageDiplomacy_Pacts3().getMenuPosY()) {
                              if (ix == 0) {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              } else {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0 && CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 > 0) {
                                 CFG.menus
                                    .getManageDiplomacy_Pacts3()
                                    .getMenuElem(CFG.menus.getManageDiplomacy_Pacts3().getMenuElemsSize() - 1)
                                    .setClickable(true);
                              }

                              CFG.menus
                                 .getManageDiplomacy_Pacts3()
                                 .getMenuElem(ix)
                                 .setTextE(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getCivName());
                              CFG.core.setActiveProvID(-1);
                              CFG.menus.getDrawCivilization().setVisible(false);
                              CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
                              CFG.map.getMpC().setDisableMovingMap(false);
                              return;
                           }
                        }
                     }

                     i = CFG.core.getActiveProvID();
                     CFG.core.setProvinceID((int)(nPX / CFG.map.getMpS().getCurrSc()), (int)(nPY / CFG.map.getMpS().getCurrSc()));
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        if (CFG.core.getProv(i).getCivId() != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                           if (CFG.core.getCivNonAggressionPact(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) == 0) {
                              CFG.core.setCivNonAggressionPact(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 5);
                              CFG.core.setActiveProvID(i);
                              if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                                 CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              CFG.menus.rebuildManageDiplomacy_Pacts3();
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
                           } else {
                              CFG.core.setActiveProvID(i);
                           }
                        } else {
                           CFG.core.setActiveProvID(i);
                        }
                     } else {
                        CFG.core.setActiveProvID(i);
                     }
                  } else if (CFG.menus.getInManageDiplomacy_Truces() && CFG.map.getMpC().getDisableMovingMap()) {
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        for (int ix = 0; ix < CFG.menus.getManageDiplomacy_Truces().getMenuElemsSize() - 1; ix++) {
                           if (nPX >= CFG.menus.getManageDiplomacy_Truces().getMenuElem(ix).getPosXE() + CFG.menus.getManageDiplomacy_Truces().getMenuPosX()
                              && nPX
                                 <= CFG.menus.getManageDiplomacy_Truces().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_Truces().getMenuPosX()
                                    + CFG.menus.getManageDiplomacy_Truces().getMenuElem(ix).getWidthE()
                              && nPY >= CFG.menus.getManageDiplomacy_Truces().getMenuElem(ix).getPosY() + CFG.menus.getManageDiplomacy_Truces().getMenuPosY()
                              && nPY
                                 <= CFG.menus.getManageDiplomacy_Truces().getMenuElem(ix).getPosY()
                                    + CFG.menus.getManageDiplomacy_Truces().getMenuElem(ix).getHeightE()
                                    + CFG.menus.getManageDiplomacy_Truces().getMenuPosY()) {
                              if (ix == 0) {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              } else {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0 && CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 > 0) {
                                 CFG.menus
                                    .getManageDiplomacy_Truces()
                                    .getMenuElem(CFG.menus.getManageDiplomacy_Truces().getMenuElemsSize() - 1)
                                    .setClickable(true);
                              }

                              CFG.menus
                                 .getManageDiplomacy_Truces()
                                 .getMenuElem(ix)
                                 .setTextE(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getCivName());
                              CFG.core.setActiveProvID(-1);
                              CFG.menus.getDrawCivilization().setVisible(false);
                              CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
                              CFG.map.getMpC().setDisableMovingMap(false);
                              return;
                           }
                        }
                     }

                     i = CFG.core.getActiveProvID();
                     CFG.core.setProvinceID((int)(nPX / CFG.map.getMpS().getCurrSc()), (int)(nPY / CFG.map.getMpS().getCurrSc()));
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        if (CFG.core.getProv(i).getCivId() != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                           if (CFG.core.getCivTruce(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) == 0) {
                              CFG.core.setCivTruce(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 5);
                              CFG.core.setActiveProvID(i);
                              if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                                 CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              CFG.menus.rebuildManageDiplomacy_Truces();
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
                           } else {
                              CFG.core.setActiveProvID(i);
                           }
                        } else {
                           CFG.core.setActiveProvID(i);
                        }
                     } else {
                        CFG.core.setActiveProvID(i);
                     }
                  } else if (CFG.menus.getInManageDiplomacy_MilitaryAccess() && CFG.map.getMpC().getDisableMovingMap()) {
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        for (int ix = 0; ix < CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuElemsSize() - 1; ix++) {
                           if (nPX
                                 >= CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuPosX()
                              && nPX
                                 <= CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuPosX()
                                    + CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuElem(ix).getWidthE()
                              && nPY
                                 >= CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuElem(ix).getPosY()
                                    + CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuPosY()
                              && nPY
                                 <= CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuElem(ix).getPosY()
                                    + CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuElem(ix).getHeightE()
                                    + CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuPosY()) {
                              if (ix == 0) {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              } else {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0 && CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 > 0) {
                                 CFG.menus
                                    .getManageDiplomacy_MilitaryAccess()
                                    .getMenuElem(CFG.menus.getManageDiplomacy_MilitaryAccess().getMenuElemsSize() - 1)
                                    .setClickable(true);
                              }

                              CFG.menus
                                 .getManageDiplomacy_MilitaryAccess()
                                 .getMenuElem(ix)
                                 .setTextE(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getCivName());
                              CFG.core.setActiveProvID(-1);
                              CFG.menus.getDrawCivilization().setVisible(false);
                              CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
                              CFG.map.getMpC().setDisableMovingMap(false);
                              return;
                           }
                        }
                     }

                     i = CFG.core.getActiveProvID();
                     CFG.core.setProvinceID((int)(nPX / CFG.map.getMpS().getCurrSc()), (int)(nPY / CFG.map.getMpS().getCurrSc()));
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        if (CFG.core.getProv(i).getCivId() != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                           if (CFG.core.getMilitaryAccess(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) == 0) {
                              CFG.core.setMilitaryAccess(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 5);
                              CFG.core.setActiveProvID(i);
                              if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                                 CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              CFG.menus.rebuildManageDiplomacy_MilitaryAccess();
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
                           } else {
                              CFG.core.setActiveProvID(i);
                           }
                        } else {
                           CFG.core.setActiveProvID(i);
                        }
                     } else {
                        CFG.core.setActiveProvID(i);
                     }
                  } else if (CFG.menus.getInManageDiplomacy_Guarantee() && CFG.map.getMpC().getDisableMovingMap()) {
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        for (int ix = 0; ix < CFG.menus.getManageDiplomacy_Guarantee().getMenuElemsSize() - 1; ix++) {
                           if (nPX
                                 >= CFG.menus.getManageDiplomacy_Guarantee().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_Guarantee().getMenuPosX()
                              && nPX
                                 <= CFG.menus.getManageDiplomacy_Guarantee().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_Guarantee().getMenuPosX()
                                    + CFG.menus.getManageDiplomacy_Guarantee().getMenuElem(ix).getWidthE()
                              && nPY
                                 >= CFG.menus.getManageDiplomacy_Guarantee().getMenuElem(ix).getPosY() + CFG.menus.getManageDiplomacy_Guarantee().getMenuPosY()
                              && nPY
                                 <= CFG.menus.getManageDiplomacy_Guarantee().getMenuElem(ix).getPosY()
                                    + CFG.menus.getManageDiplomacy_Guarantee().getMenuElem(ix).getHeightE()
                                    + CFG.menus.getManageDiplomacy_Guarantee().getMenuPosY()) {
                              if (ix == 0) {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              } else {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0 && CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 > 0) {
                                 CFG.menus
                                    .getManageDiplomacy_Guarantee()
                                    .getMenuElem(CFG.menus.getManageDiplomacy_Guarantee().getMenuElemsSize() - 1)
                                    .setClickable(true);
                              }

                              CFG.menus
                                 .getManageDiplomacy_Guarantee()
                                 .getMenuElem(ix)
                                 .setTextE(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getCivName());
                              CFG.core.setActiveProvID(-1);
                              CFG.menus.getDrawCivilization().setVisible(false);
                              CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
                              CFG.map.getMpC().setDisableMovingMap(false);
                              return;
                           }
                        }
                     }

                     i = CFG.core.getActiveProvID();
                     CFG.core.setProvinceID((int)(nPX / CFG.map.getMpS().getCurrSc()), (int)(nPY / CFG.map.getMpS().getCurrSc()));
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        if (CFG.core.getProv(i).getCivId() != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                           if (CFG.core.getGuarantee(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) == 0) {
                              CFG.core.setGuarantee(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 5);
                              CFG.core.setActiveProvID(i);
                              if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                                 CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              CFG.menus.rebuildManageDiplomacy_Guarantee();
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
                           } else {
                              CFG.core.setActiveProvID(i);
                           }
                        } else {
                           CFG.core.setActiveProvID(i);
                        }
                     } else {
                        CFG.core.setActiveProvID(i);
                     }
                  } else if (CFG.menus.getInManageDiplomacy_DefensivePact() && CFG.map.getMpC().getDisableMovingMap()) {
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        for (int ix = 0; ix < CFG.menus.getManageDiplomacy_Defensive().getMenuElemsSize() - 1; ix++) {
                           if (nPX
                                 >= CFG.menus.getManageDiplomacy_Defensive().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_Defensive().getMenuPosX()
                              && nPX
                                 <= CFG.menus.getManageDiplomacy_Defensive().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_Defensive().getMenuPosX()
                                    + CFG.menus.getManageDiplomacy_Defensive().getMenuElem(ix).getWidthE()
                              && nPY
                                 >= CFG.menus.getManageDiplomacy_Defensive().getMenuElem(ix).getPosY() + CFG.menus.getManageDiplomacy_Defensive().getMenuPosY()
                              && nPY
                                 <= CFG.menus.getManageDiplomacy_Defensive().getMenuElem(ix).getPosY()
                                    + CFG.menus.getManageDiplomacy_Defensive().getMenuElem(ix).getHeightE()
                                    + CFG.menus.getManageDiplomacy_Defensive().getMenuPosY()) {
                              if (ix == 0) {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              } else {
                                 if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 == CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                    return;
                                 }

                                 CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0 && CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 > 0) {
                                 CFG.menus
                                    .getManageDiplomacy_Defensive()
                                    .getMenuElem(CFG.menus.getManageDiplomacy_Defensive().getMenuElemsSize() - 1)
                                    .setClickable(true);
                              }

                              CFG.menus
                                 .getManageDiplomacy_Defensive()
                                 .getMenuElem(ix)
                                 .setTextE(CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getCivName());
                              CFG.core.setActiveProvID(-1);
                              CFG.menus.getDrawCivilization().setVisible(false);
                              CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
                              CFG.map.getMpC().setDisableMovingMap(false);
                              return;
                           }
                        }
                     }

                     i = CFG.core.getActiveProvID();
                     CFG.core.setProvinceID((int)(nPX / CFG.map.getMpS().getCurrSc()), (int)(nPY / CFG.map.getMpS().getCurrSc()));
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        if (CFG.core.getProv(i).getCivId() != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                           if (CFG.core.getDefensivePact(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) == 0) {
                              CFG.core.setDefensivePact(CFG.core.getProv(i).getCivId(), CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 5);
                              CFG.core.setActiveProvID(i);
                              if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                                 CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                              }

                              CFG.menus.rebuildManageDiplomacy_Defensive();
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
                              CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
                           } else {
                              CFG.core.setActiveProvID(i);
                           }
                        } else {
                           CFG.core.setActiveProvID(i);
                        }
                     } else {
                        CFG.core.setActiveProvID(i);
                     }
                  } else if (CFG.menus.getInManageDiplomacy_Relations_Interactive() && CFG.map.getMpC().getDisableMovingMap()) {
                     if (CFG.core.getActiveProvID() >= 0 && CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() > 0) {
                        for (int ix = 0; ix < 1; ix++) {
                           if (nPX
                                 >= CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuPosX()
                              && nPX
                                 <= CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(ix).getPosXE()
                                    + CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuPosX()
                                    + CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(ix).getWidthE()
                              && nPY
                                 >= CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(ix).getPosY()
                                    + CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuPosY()
                              && nPY
                                 <= CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(ix).getPosY()
                                    + CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(ix).getHeightE()
                                    + CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuPosY()) {
                              if (CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID != CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()) {
                                 CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID = CFG.core.getProv(CFG.core.getActiveProvID()).getCivId();
                                 CFG.toastM
                                    .addM(
                                       CFG.lang.get("CustomizeRelations")
                                          + ": "
                                          + CFG.core.getCiv(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID).getCivName()
                                    );
                                 CFG.toastM.setTimeInView(2500);
                                 if (CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID == CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2) {
                                    CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(1).setClickable(false);
                                    CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(2).setClickable(false);
                                    CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(3).setClickable(false);
                                    CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(2).setCurr(0);
                                    CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(4).setClickable(false);
                                    CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(5).setClickable(false);
                                    CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(6).setClickable(false);
                                    CFG.menus.getManageDiplomacy_Relations_Interactive().getMenuElem(5).setCurr(0);
                                    CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2 = 0;
                                 }
                              }

                              CFG.menus
                                 .getManageDiplomacy_Relations_Interactive()
                                 .getMenuElem(ix)
                                 .setTextE(
                                    CFG.lang.get("CustomizeRelations")
                                       + " ["
                                       + CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).getCivName()
                                       + "]"
                                 );
                              break;
                           }
                        }
                     }

                     CFG.menus.getDrawCivilization().setVisible(false);
                     CFG.core.setActiveProvID(-1);
                  }

                  CFG.menus.getDrawCivilization().setVisible(false);
                  CFG.map.getMpC().setDisableMovingMap(false);
                  return;
               }

               CFG.core.getCiv(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()).setAlliance(i);
               CFG.core.getAlliance(i).addCivilization(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
               CFG.core.checkAlliances();
               CFG.menus.rebuildManageDiplomacy_Alliances();
               CFG.menus.getDrawCivilization().setVisible(false);
               CFG.core.setActiveProvID(-1);
               CFG.map.getMpC().setDisableMovingMap(false);
               CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = false;
            }
         };
      } else if (CFG.menus.getInCrScAs()) {
         this.mAcUEA = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.brushMode) {
                  for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                     if (CFG.core.getCiv(i).getCapitalProvID() == CFG.core.getActiveProvID()) {
                        if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.createScenarioAssignProvsCiv) {
                           CFG.setDialogType(DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
                        }

                        return;
                     }
                  }
               }
            }
         };
      } else if (CFG.menus.getInGameAssign()) {
         this.mAcUEA = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
               if (CFG.brushMode) {
                  for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                     if (CFG.core.getCiv(i).getCapitalProvID() == CFG.core.getActiveProvID()) {
                        if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId() != CFG.createScenarioAssignProvsCiv) {
                           CFG.setDialogType(DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
                        }

                        return;
                     }
                  }
               }
            }
         };
      } else {
         this.mAcUEA = new TouchManager.ExtraAction() {
            @Override
            public void extraAction(int nPX, int nPY) {
            }
         };
      }
   }

   public static final int getDetailsPosX(int nProvinceID) {
      return (int)((CFG.core.getProv(nProvinceID).getCeShX() + CFG.core.getProv(nProvinceID).getTranslateProvPosX()) * CFG.map.getMpS().getCurrSc());
   }

   public static final int getDetailsPosX2N(int nProvinceID) {
      return (int)((CFG.core.getProv(nProvinceID).getCeShX() + CFG.core.getProv(nProvinceID).getTranslateProvPosX()) * CFG.map.getMpS().getCurrSc());
   }

   public static final int getDetailsPosY(int nProvinceID) {
      return (int)((CFG.core.getProv(nProvinceID).getCeShY() + CFG.map.getMpC().getPY()) * CFG.map.getMpS().getCurrSc());
   }

   public static final int getDetailsPosY2N(int nProvinceID) {
      return (int)((CFG.core.getProv(nProvinceID).getCeShY() + CFG.map.getMpC().getPY()) * CFG.map.getMpS().getCurrSc());
   }

   public final void setUpdateStartMovePosX(boolean updateStartMovePosX) {
      this.updateStartMovePosX = updateStartMovePosX;
   }

   public final void setUpdateStartMovePosY(boolean updateStartMovePosY) {
      this.updateStartMovePosY = updateStartMovePosY;
   }

   public final boolean getActionMap() {
      return this.actionMap;
   }

   public final void setActionMap(boolean actionMap) {
      this.actionMap = actionMap;
   }

   public final long getActionDownTime() {
      return this.actDTm;
   }

   public final void setActionDownTime(long lActionDownTime) {
      this.actDTm = lActionDownTime;
   }

   public interface ExtraAction {
      void extraAction(int var1, int var2);
   }

   private interface ReverseDirection {
      int getStartMovePos(int var1);
   }

   private interface ReverseDirection2 {
      int getNewPos(int var1, int var2);
   }
}
