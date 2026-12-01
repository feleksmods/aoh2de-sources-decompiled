package age.of.civilizations2.jakowski.lukasz.Z_Other;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Render;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Editor.Editor_ProvinceName;
import age.of.civilizations2.jakowski.lukasz.Provinces.Point_XY;
import age.of.civilizations2.jakowski.lukasz.SaveLoad.SPNM;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.CatmullRomSpline;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import java.util.ArrayList;
import java.util.List;

public class PNM {
   public static int NULL_INDICATOR = 666;
   public static List<PND> pND = new ArrayList<>();
   public static PNM.DPNAM dPN = new PNM.DPNAM() {
      @Override
      public void dPNA(SpriteBatch oSB) {
      }
   };

   public static void bPNP(int i) {
      PND nameData = new PND();
      float wMU = 0.0F;
      List<Boolean> nS = new ArrayList<>();

      for (int j = 0; j < CFG.core.getProv(i).getPointsSize(); j++) {
         nS.add(false);
      }

      int checkedWidthNum = 0;

      while (checkedWidthNum < CFG.core.getProv(i).getPointsSize() - 2 && checkedWidthNum < 299) {
         int iID = 0;
         int jID = 1;
         checkedWidthNum += 2;
         wMU = 0.0F;

         for (int j = 0; j < CFG.core.getProv(i).getPointsSize() - 1; j++) {
            if (!nS.get(j)) {
               for (int k = j + 1; k < CFG.core.getProv(i).getPointsSize(); k++) {
                  if (!nS.get(k)) {
                     float tWidth = (float)Math.ceil(
                        Math.sqrt(
                           (CFG.core.getProv(i).getPoX9(k) - CFG.core.getProv(i).getPoX9(j))
                                 * (CFG.core.getProv(i).getPoX9(k) - CFG.core.getProv(i).getPoX9(j))
                              + (CFG.core.getProv(i).getPoY2(j) - CFG.core.getProv(i).getPoY2(k))
                                 * (CFG.core.getProv(i).getPoY2(j) - CFG.core.getProv(i).getPoY2(k))
                        )
                     );
                     if (tWidth > wMU) {
                        wMU = tWidth;
                        nameData.fX = CFG.core.getProv(i).getPoX9(j);
                        nameData.fX2 = CFG.core.getProv(i).getPoX9(k);
                        nameData.fY = CFG.core.getProv(i).getPoY2(j);
                        nameData.fY2 = CFG.core.getProv(i).getPoY2(k);
                        nameData.fCenterX = CFG.core.getProv(i).getCeX();
                        nameData.fCenterY = CFG.core.getProv(i).getCeY();
                        iID = j;
                        jID = k;
                     }
                  }
               }
            }
         }

         nS.set(iID, true);
         nS.set(jID, true);
         if (nameData.fX2 < nameData.fX) {
            float tSw = nameData.fX;
            nameData.fX = nameData.fX2;
            nameData.fX2 = tSw;
            tSw = nameData.fY;
            nameData.fY = nameData.fY2;
            nameData.fY2 = tSw;
         }

         float tfX = nameData.fX + (CFG.core.getProv(i).getCeX() - nameData.fX) * 0.4F;
         float tfY = nameData.fY + (CFG.core.getProv(i).getCeY() - nameData.fY) * 0.4F;
         float tfX2 = nameData.fX2 + (CFG.core.getProv(i).getCeX() - nameData.fX2) * 0.4F;
         float tfY2 = nameData.fY2 + (CFG.core.getProv(i).getCeY() - nameData.fY2) * 0.4F;
         int iPrecision = CFG.core.getProv(i).getProvName().length() * 4;
         Vector2[] vPoints = new Vector2[iPrecision];
         Vector2[] dataSet = new Vector2[]{
            new Vector2(tfX, tfY),
            new Vector2(tfX, tfY),
            new Vector2(CFG.core.getProv(i).getCeX(), CFG.core.getProv(i).getCeY()),
            new Vector2(tfX2, tfY2),
            new Vector2(tfX2, tfY2)
         };
         boolean isInProvince = true;
         CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline<>(dataSet, false);

         for (int j = 0; j < iPrecision; j++) {
            vPoints[j] = new Vector2();
            oCatmull.valueAt(vPoints[j], j / (iPrecision - 1.0F));
         }

         for (int j = vPoints.length - 1; j >= 0; j--) {
            if (CFG.core.setProviPoint((int)vPoints[j].x, (int)vPoints[j].y) != i
               || CFG.core.setProviPoint((int)vPoints[j].x + CFG.PADD, (int)vPoints[j].y) != i
               || CFG.core.setProviPoint((int)vPoints[j].x - CFG.PADD, (int)vPoints[j].y) != i
               || CFG.core.setProviPoint((int)vPoints[j].x, (int)vPoints[j].y + CFG.PADD) != i
               || CFG.core.setProviPoint((int)vPoints[j].x, (int)vPoints[j].y - CFG.PADD) != i) {
               isInProvince = false;
               break;
            }
         }

         if (isInProvince) {
            checkedWidthNum = -1;
            break;
         }
      }

      if (checkedWidthNum > 0) {
         pND.add(null);
      } else {
         pND.add(nameData);
      }
   }

   public static final void bPND() {
      boolean saveData = false;
      int i = 0;
      int iPNamesSize = pND.size();

      while (i < CFG.core.getProvinSize()) {
         if (iPNamesSize <= i) {
            bPNP(i);
            iPNamesSize = pND.size();
            saveData = true;
         }

         bPND(i, false);
         i++;
      }

      if (saveData) {
         SPNM.saveProvinceNamesPoints();
      }
   }

   public static void cPND(int i) {
      if (pND.get(i) != null) {
         pND.get(i).drawPoints.clear();
         pND.get(i).drawMatrix4.clear();
         pND.get(i).fontScale = 1.0F;
         pND.get(i).drawAngleLow = 0.0F;
      }
   }

   public static final void bPND(int i, boolean rebuild) {
      if (pND.get(i) != null) {
         try {
            if (rebuild) {
               pND.get(i).drawPoints.clear();
               pND.get(i).drawMatrix4.clear();
               pND.get(i).fontScale = 1.0F;
               pND.get(0).drawAngleLow = 0.0F;
            }

            float maxWidth = Core.getLineWidth3(pND.get(i).fX, pND.get(i).fY, pND.get(i).fX2, pND.get(i).fY2);
            float tfX = pND.get(i).fX + (pND.get(i).fCenterX - pND.get(i).fX) * 0.4F;
            float tfY = pND.get(i).fY + (pND.get(i).fCenterY - pND.get(i).fY) * 0.4F;
            float tfX2 = pND.get(i).fX2 + (pND.get(i).fCenterX - pND.get(i).fX2) * 0.4F;
            float tfY2 = pND.get(i).fY2 + (pND.get(i).fCenterY - pND.get(i).fY2) * 0.4F;
            int iPrecision = CFG.core.getProv(i).getProvName().length() * 8;
            Vector2[] vPoints = new Vector2[iPrecision];
            Vector2[] dataSet = new Vector2[]{
               new Vector2(tfX, tfY),
               new Vector2(tfX, tfY),
               new Vector2(pND.get(i).fCenterX, pND.get(i).fCenterY),
               new Vector2(tfX2, tfY2),
               new Vector2(tfX2, tfY2)
            };
            CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline<>(dataSet, false);

            for (int j = 0; j < iPrecision; j++) {
               vPoints[j] = new Vector2();
               oCatmull.valueAt(vPoints[j], j / (iPrecision - 1.0F));
            }

            float tempPrecisionWidth = 0.0F;

            for (int j = 0; j < iPrecision - 1; j++) {
               tempPrecisionWidth += Core.getLineWidth3(vPoints[j].x, vPoints[j].y, vPoints[j + 1].x, vPoints[j + 1].y);
            }

            float acceptableWidth = 0.0F;

            try {
               acceptableWidth = tempPrecisionWidth / (CFG.core.getProv(i).getProvName().length() - 1);
            } catch (ArithmeticException ex) {
               CFG.exceptionStack(ex);
            }

            List<Vector2> tempPoints = new ArrayList<>();
            tempPoints.add(new Vector2(vPoints[0].x, vPoints[0].y));
            float currentPointsWidth = 0.0F;
            int j = 1;
            int startPrecision = 0;

            while (j < CFG.core.getProv(i).getProvName().length()) {
               while (startPrecision < iPrecision - 1) {
                  float tempPrecisionWidth2 = Core.getLineWidth3(
                     vPoints[startPrecision].x, vPoints[startPrecision].y, vPoints[startPrecision + 1].x, vPoints[startPrecision + 1].y
                  );
                  if (currentPointsWidth + tempPrecisionWidth2 >= acceptableWidth) {
                     tempPoints.add(new Vector2(vPoints[startPrecision].x, vPoints[startPrecision].y));
                     currentPointsWidth = acceptableWidth - (currentPointsWidth + tempPrecisionWidth2);
                     break;
                  }

                  currentPointsWidth += tempPrecisionWidth2;
                  startPrecision++;
               }

               j++;
            }

            tempPoints.add(new Vector2(vPoints[vPoints.length - 1].x, vPoints[vPoints.length - 1].y));
            List<Float> lPointsAngle = new ArrayList<>();
            float fAngle = (float)(Math.atan2(tempPoints.get(0).y - tempPoints.get(1).y, -tempPoints.get(0).x + tempPoints.get(1).y) * 180.0 / Math.PI);
            int jx = 0;

            for (int jSize = Math.min(tempPoints.size(), CFG.core.getProv(i).getProvName().length()); jx < jSize; jx++) {
               try {
                  float tempPointsAngle;
                  if (jx < CFG.core.getProv(i).getProvName().length() - 1) {
                     tempPointsAngle = Core.getLinesAngle2(tempPoints.get(jx).x, tempPoints.get(jx).y, tempPoints.get(jx + 1).x, tempPoints.get(jx + 1).y);
                  } else {
                     tempPointsAngle = Core.getLinesAngle2(tempPoints.get(jx - 1).x, tempPoints.get(jx - 1).y, tempPoints.get(jx).x, tempPoints.get(jx).y);
                  }

                  lPointsAngle.add(tempPointsAngle);
               } catch (Exception ex) {
                  if (jx == 0) {
                     try {
                        lPointsAngle.add(Core.getLinesAngle2(tempPoints.get(jx).x, tempPoints.get(jx).y, tempPoints.get(jx + 1).x, tempPoints.get(jx + 1).y));
                     } catch (IndexOutOfBoundsException e) {
                        lPointsAngle.add(fAngle);
                     }
                  } else {
                     try {
                        lPointsAngle.add(Core.getLinesAngle2(tempPoints.get(jx - 1).x, tempPoints.get(jx - 1).y, tempPoints.get(jx).x, tempPoints.get(jx).y));
                     } catch (IndexOutOfBoundsException e) {
                        lPointsAngle.add(fAngle);
                     }
                  }
               }
            }

            float iDistance = maxWidth * 0.8F;
            GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
            synchronized (PNM.class) {
               CFG.fontBorder2.getData().setScale(1.0F);
               glyphLayout.setText(CFG.fontBorder2, CFG.core.getProv(i).getProvNameUpperCase());
               int tempNumOfIterations = 0;
               float tempScale = Math.max(0.1F, iDistance / glyphLayout.width);
               if (glyphLayout.width > 0.1F) {
                  CFG.fontBorder2.getData().setScale(tempScale);
               }

               try {
                  if (iDistance > 0.0F) {
                     while (true) {
                        if (iDistance > glyphLayout.width) {
                           tempScale += 0.025F;
                           CFG.fontBorder2.getData().setScale(Math.max(0.001F, tempScale));
                           glyphLayout.setText(CFG.fontBorder2, CFG.core.getProv(i).getProvNameUpperCase());
                           if (iDistance < glyphLayout.width) {
                              pND.get(i).fontScale = Math.max(1.0E-4F, tempScale - 0.0125F);
                              break;
                           }
                        } else {
                           tempScale -= 0.025F;
                           CFG.fontBorder2.getData().setScale(Math.max(0.001F, tempScale));
                           glyphLayout.setText(CFG.fontBorder2, CFG.core.getProv(i).getProvNameUpperCase());
                           if (iDistance > glyphLayout.width) {
                              pND.get(i).fontScale = Math.max(1.0E-4F, tempScale + 0.0125F);
                              break;
                           }
                        }

                        if (tempNumOfIterations++ > 999) {
                           pND.get(i).fontScale = 1.0E-4F;
                           break;
                        }
                     }
                  }
               } catch (Exception ex) {
                  pND.get(i).fontScale = 1.0E-4F;
               }
            }

            int jxx = 0;

            for (int jSize = tempPoints.size(); jxx < jSize; jxx++) {
               pND.get(i).drawPoints.add(new Point_XY((int)tempPoints.get(jxx).x, (int)tempPoints.get(jxx).y));
            }

            jxx = 0;

            for (int jSize = lPointsAngle.size(); jxx < jSize; jxx++) {
               pND.get(i).drawMatrix4.add(new Matrix4().rotate(Renderer.textRotatedVector3, lPointsAngle.get(jxx)));
            }

            pND.get(i).drawAngleLow = Core.getLinesAngle2(
               tempPoints.get(0).x, tempPoints.get(0).y, tempPoints.get(tempPoints.size() - 1).x, tempPoints.get(tempPoints.size() - 1).y
            );

            for (int a = pND.get(i).drawMatrix4.size(); a < CFG.core.getProv(i).getProvNameUpperCase().length(); a++) {
               pND.get(i).drawMatrix4.add(new Matrix4().rotate(Renderer.textRotatedVector3, 0.0F));
            }

            pND.get(i).drawMatrix4.add(new Matrix4().rotate(Renderer.textRotatedVector3, pND.get(i).drawAngleLow));
         } catch (Exception var31) {
         }
      }
   }

   public static final void uDPN() {
      if (CFG.menus.getIn_InitMenu()
         || CFG.menus.getInFlagPainter()
         || CFG.menus.getInGamesMenu()
         || CFG.menus.getInEditorMenu()
         || CFG.menus.getIn_SKMenu()
         || CFG.menus.getIn_MMMenu()
         || CFG.menus.getIn_FBMenu()
         || CFG.menus.getIn_NVMenu()
         || CFG.menus.getInNextPlayerTurn()
         || CFG.menus.getIn_Game_CivilizationView()
         || CFG.menus.getInLoadMap()
         || CFG.menus.getInLoadSave()
         || CFG.menus.getIn_SaveTheGame()) {
         dPN = new PNM.DPNAM() {
            @Override
            public void dPNA(SpriteBatch oSB) {
            }
         };
      } else if (CFG.settingsGD.SPROVN == 0) {
         dPN = new PNM.DPNAM() {
            @Override
            public void dPNA(SpriteBatch oSB) {
               PNM.uDPNA();
            }
         };
      } else if (CFG.settingsGD.SPROVN == 1 || !CFG.map.getMapProvinceNames(CFG.map.getActiveMapIDN())) {
         dPN = new PNM.DPNAM() {
            @Override
            public void dPNA(SpriteBatch oSB) {
               PNM.uDPNA();
            }
         };
      } else if (CFG.settingsGD.SPROVN == 2) {
         dPN = new PNM.DPNAM() {
            @Override
            public void dPNA(SpriteBatch oSB) {
               PNM.uDPNA();
               if (CFG.map.getMpS().getCurrSc() >= Core.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
                  PNM.dPNJMD(oSB);
               } else if (Core.DRAW_PROVINCE_NAMES_ALPHA > 0.05F) {
                  PNM.dPNJMD(oSB);
               }
            }
         };
      } else {
         dPN = new PNM.DPNAM() {
            @Override
            public void dPNA(SpriteBatch oSB) {
               PNM.uDPNA();
               if (CFG.map.getMpS().getCurrSc() >= Render.CIV_NAMES_START_DRAWING_NAMES_MAP_SCALE) {
                  PNM.dPNJD(oSB);
               } else if (Core.DRAW_PROVINCE_NAMES_ALPHA > 0.05F) {
                  PNM.dPNJD(oSB);
               }
            }
         };
      }
   }

   public static void uDPNA() {
      try {
         long now = CFG.currentTimeMillis;
         if (CFG.map.getMpS().getCurrSc() >= Render.CIV_NAMES_START_DRAWING_NAMES_MAP_SCALE) {
            if (Core.DRAW_PROVINCE_NAMES_ALPHA < 1.0F) {
               if (Core.DRAW_PROVINCE_NAMES_TIME == 0L) {
                  Core.DRAW_PROVINCE_NAMES_TIME = now;
               }

               float progress = (float)(now - Core.DRAW_PROVINCE_NAMES_TIME) / Core.CIVILIZATIONS_NAMES_INTERVAL;
               Core.DRAW_PROVINCE_NAMES_ALPHA = Math.min(1.0F, progress);
               if (Core.DRAW_PROVINCE_NAMES_ALPHA >= 1.0F) {
                  Core.DRAW_PROVINCE_NAMES_ALPHA = 1.0F;
                  Core.DRAW_PROVINCE_NAMES_TIME = 0L;
               }
            } else {
               Core.DRAW_PROVINCE_NAMES_TIME = 0L;
            }
         } else if (Core.DRAW_PROVINCE_NAMES_ALPHA > 0.0F) {
            if (Core.DRAW_PROVINCE_NAMES_TIME == 0L) {
               Core.DRAW_PROVINCE_NAMES_TIME = now;
            }

            float progress = (float)(now - Core.DRAW_PROVINCE_NAMES_TIME) / Core.CIVILIZATIONS_NAMES_INTERVAL;
            Core.DRAW_PROVINCE_NAMES_ALPHA = Math.max(0.0F, 1.0F - progress);
            if (Core.DRAW_PROVINCE_NAMES_ALPHA <= 0.0F) {
               Core.DRAW_PROVINCE_NAMES_ALPHA = 0.0F;
               Core.DRAW_PROVINCE_NAMES_TIME = 0L;
            }
         } else {
            Core.DRAW_PROVINCE_NAMES_TIME = 0L;
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final synchronized void dPNJD(SpriteBatch oSB) {
      Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
      CFG.fontBorder.setColor(new Color(1.0F, 1.0F, 1.0F, CFG.settingsGD.PROVINCE_NAMES_ALPHA * Core.DRAW_PROVINCE_NAMES_ALPHA));
      dPNJDI(oSB);
      oSB.setTransformMatrix(oldTransformMatrix);
   }

   public static final void dPNJDI(SpriteBatch oSB) {
      try {
         for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
            dPRNA(oSB, CFG.core.getPIV(i), 0);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final synchronized void dPNJMD(SpriteBatch oSB) {
      try {
         Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
         CFG.fontBorder.setColor(new Color(1.0F, 1.0F, 1.0F, CFG.settingsGD.PROVINCE_NAMES_ALPHA * Core.DRAW_PROVINCE_NAMES_ALPHA));
         dPNJMDI(oSB);
         oSB.setTransformMatrix(oldTransformMatrix);
      } catch (Exception var2) {
      }
   }

   public static final void dPNJMDI(SpriteBatch oSB) {
      try {
         for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; i++) {
            dPNM(oSB, CFG.core.getPIV(i), 0);
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static final synchronized void dPRNA(SpriteBatch oSB, int i, int extraX) {
      if (pND.get(i) != null) {
         try {
            PND tPN = pND.get(i);
            float fontScale = tPN.fontScale * CFG.map.getMpS().getCurrSc();
            if (fontScale > CFG.settingsGD.PROVINCE_NAMES_SCALE) {
               CFG.fontBorder.getData().setScale(fontScale);
               extraX = CFG.core.getProv(i).getTranslateProvPosX() + extraX;

               for (int j = CFG.core.getProv(i).iProvinceNameLength_Minus1; j >= 0; j--) {
                  Renderer.drawTextRotatedBorder(
                     oSB,
                     String.valueOf(CFG.core.getProv(i).getProvNameUpperCase().charAt(j)),
                     (int)((extraX + tPN.drawPoints.get(j).getPosX()) * CFG.map.getMpS().getCurrSc()),
                     (int)((CFG.map.getMpC().getPY() + tPN.drawPoints.get(j).getPosY()) * CFG.map.getMpS().getCurrSc()),
                     tPN.drawMatrix4.get(j)
                  );
               }
            }
         } catch (Exception var6) {
         }
      }
   }

   public static final synchronized void dPNM(SpriteBatch oSB, int i, int extraX) {
      if (pND.get(i) != null) {
         if (!pND.get(i).drawPoints.isEmpty()) {
            float fontScale = pND.get(i).fontScale * CFG.map.getMpS().getCurrSc();
            if (fontScale > CFG.settingsGD.PROVINCE_NAMES_SCALE) {
               CFG.fontBorder.getData().setScale(fontScale);
               Renderer.drawTextRotatedBorder_2(
                  oSB,
                  "" + CFG.core.getProv(i).getProvNameUpperCase(),
                  (int)((CFG.core.getProv(i).getTranslateProvPosX() + extraX + pND.get(i).drawPoints.get(0).getPosX()) * CFG.map.getMpS().getCurrSc()),
                  (int)((CFG.map.getMpC().getPY() + pND.get(i).drawPoints.get(0).getPosY()) * CFG.map.getMpS().getCurrSc()),
                  pND.get(i).drawAngleLow
               );
            }
         }
      }
   }

   public static final void dPNP(SpriteBatch oSB, int i) {
      if (pND.get(i) != null) {
         if (Editor_ProvinceName.firstPoint && !Editor_ProvinceName.centerPoint) {
            oSB.setColor(Color.RED);
         }

         Images.pix.draw(oSB, (int)(CFG.map.getMpC().getPX() + pND.get(i).fX) - 1, (int)(CFG.map.getMpC().getPY() + pND.get(i).fY) - 1, 3, 3);
         oSB.setColor(Color.WHITE);
         if (Editor_ProvinceName.centerPoint) {
            oSB.setColor(Color.RED);
         }

         Images.pix.draw(oSB, (int)(CFG.map.getMpC().getPX() + pND.get(i).fCenterX) - 1, (int)(CFG.map.getMpC().getPY() + pND.get(i).fCenterY) - 1, 3, 3);
         oSB.setColor(Color.WHITE);
         if (!Editor_ProvinceName.firstPoint && !Editor_ProvinceName.centerPoint) {
            oSB.setColor(Color.RED);
         }

         Images.pix.draw(oSB, (int)(CFG.map.getMpC().getPX() + pND.get(i).fX2) - 1, (int)(CFG.map.getMpC().getPY() + pND.get(i).fY2) - 1, 3, 3);
         oSB.setColor(Color.WHITE);
      }
   }

   public interface DPNAM {
      void dPNA(SpriteBatch var1);
   }
}
