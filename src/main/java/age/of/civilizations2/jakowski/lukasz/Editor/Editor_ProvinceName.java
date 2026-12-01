package age.of.civilizations2.jakowski.lukasz.Editor;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Z_Other.PND;
import age.of.civilizations2.jakowski.lukasz.Z_Other.PNM;

public class Editor_ProvinceName extends Editor {
   public static boolean firstPoint = true;
   public static boolean centerPoint = false;

   @Override
   public void keyDown(int keycode) {
      if (keycode == 62) {
         firstPoint = !firstPoint;
         centerPoint = false;
      } else if (keycode == 31) {
         centerPoint = !centerPoint;
      } else {
         if (CFG.core.getActiveProvID() >= 0) {
            if (PNM.pND.get(CFG.core.getActiveProvID()) != null) {
               if (keycode == 46) {
                  if (CFG.settingsGD.SPROVN == 3) {
                     CFG.settingsGD.SPROVN = 2;
                  } else {
                     CFG.settingsGD.SPROVN = 3;
                  }

                  Core.addSimpleTask(new Core.SimpleTask("updateDrawProvinceNames") {
                     @Override
                     public void update() {
                        PNM.uDPN();
                     }
                  });
               }

               if (centerPoint) {
                  if (keycode == 21) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fCenterX += -1.0F;
                  }

                  if (keycode == 22) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fCenterX++;
                  }

                  if (keycode == 19) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fCenterY += -1.0F;
                  }

                  if (keycode == 20) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fCenterY++;
                  }

                  if (keycode == 29) {
                     PND var8 = PNM.pND.get(CFG.core.getActiveProvID());
                     var8.fCenterX = var8.fCenterX + -3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 32) {
                     PND var9 = PNM.pND.get(CFG.core.getActiveProvID());
                     var9.fCenterX = var9.fCenterX + 3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 51) {
                     PND var10 = PNM.pND.get(CFG.core.getActiveProvID());
                     var10.fCenterY = var10.fCenterY + -3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 47) {
                     PND var11 = PNM.pND.get(CFG.core.getActiveProvID());
                     var11.fCenterY = var11.fCenterY + 3 * CFG.map.getMpB().getMapSc3();
                  }
               } else if (firstPoint) {
                  if (keycode == 21) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fX += -1.0F;
                  }

                  if (keycode == 22) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fX++;
                  }

                  if (keycode == 19) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fY += -1.0F;
                  }

                  if (keycode == 20) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fY++;
                  }

                  if (keycode == 29) {
                     PND var16 = PNM.pND.get(CFG.core.getActiveProvID());
                     var16.fX = var16.fX + -3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 32) {
                     PND var17 = PNM.pND.get(CFG.core.getActiveProvID());
                     var17.fX = var17.fX + 3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 51) {
                     PND var18 = PNM.pND.get(CFG.core.getActiveProvID());
                     var18.fY = var18.fY + -3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 47) {
                     PND var19 = PNM.pND.get(CFG.core.getActiveProvID());
                     var19.fY = var19.fY + 3 * CFG.map.getMpB().getMapSc3();
                  }
               } else {
                  if (keycode == 21) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fX2 += -1.0F;
                  }

                  if (keycode == 22) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fX2++;
                  }

                  if (keycode == 19) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fY2 += -1.0F;
                  }

                  if (keycode == 20) {
                     PNM.pND.get(CFG.core.getActiveProvID()).fY2++;
                  }

                  if (keycode == 29) {
                     PND var24 = PNM.pND.get(CFG.core.getActiveProvID());
                     var24.fX2 = var24.fX2 + -3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 32) {
                     PND var25 = PNM.pND.get(CFG.core.getActiveProvID());
                     var25.fX2 = var25.fX2 + 3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 51) {
                     PND var26 = PNM.pND.get(CFG.core.getActiveProvID());
                     var26.fY2 = var26.fY2 + -3 * CFG.map.getMpB().getMapSc3();
                  }

                  if (keycode == 47) {
                     PND var27 = PNM.pND.get(CFG.core.getActiveProvID());
                     var27.fY2 = var27.fY2 + 3 * CFG.map.getMpB().getMapSc3();
                  }
               }

               if (keycode == 44) {
                  if (PNM.pND.get(CFG.core.getActiveProvID()) == null) {
                     return;
                  }

                  PNM.pND.get(CFG.core.getActiveProvID()).fX = CFG.core.getProv(CFG.core.getActiveProvID()).getCeX();
                  PNM.pND.get(CFG.core.getActiveProvID()).fX2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCeX();
                  PNM.pND.get(CFG.core.getActiveProvID()).fY = CFG.core.getProv(CFG.core.getActiveProvID()).getCeY();
                  PNM.pND.get(CFG.core.getActiveProvID()).fY2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCeY();
                  PNM.pND.get(CFG.core.getActiveProvID()).fCenterX = CFG.core.getProv(CFG.core.getActiveProvID()).getCeX();
                  PNM.pND.get(CFG.core.getActiveProvID()).fCenterY = CFG.core.getProv(CFG.core.getActiveProvID()).getCeY();
               }

               if (PNM.pND.get(CFG.core.getActiveProvID()).fX2 < PNM.pND.get(CFG.core.getActiveProvID()).fX) {
                  float tSw = PNM.pND.get(CFG.core.getActiveProvID()).fX;
                  PNM.pND.get(CFG.core.getActiveProvID()).fX = PNM.pND.get(CFG.core.getActiveProvID()).fX2;
                  PNM.pND.get(CFG.core.getActiveProvID()).fX2 = tSw;
                  tSw = PNM.pND.get(CFG.core.getActiveProvID()).fY;
                  PNM.pND.get(CFG.core.getActiveProvID()).fY = PNM.pND.get(CFG.core.getActiveProvID()).fY2;
                  PNM.pND.get(CFG.core.getActiveProvID()).fY2 = tSw;
                  firstPoint = !firstPoint;
               }

               PNM.cPND(CFG.core.getActiveProvID());
               PNM.bPND(CFG.core.getActiveProvID(), false);
            } else {
               PND newProvinceName = new PND();
               newProvinceName.fCenterX = CFG.core.getProv(CFG.core.getActiveProvID()).getCeX();
               newProvinceName.fCenterY = CFG.core.getProv(CFG.core.getActiveProvID()).getCeY();
               newProvinceName.fX = CFG.core.getProv(CFG.core.getActiveProvID()).getMiX2();
               newProvinceName.fY = CFG.core.getProv(CFG.core.getActiveProvID()).getCeY();
               newProvinceName.fX2 = CFG.core.getProv(CFG.core.getActiveProvID()).getMaX7();
               newProvinceName.fY2 = CFG.core.getProv(CFG.core.getActiveProvID()).getCeY();
               PNM.pND.set(CFG.core.getActiveProvID(), newProvinceName);
               PNM.cPND(CFG.core.getActiveProvID());
               PNM.bPND(CFG.core.getActiveProvID(), false);
            }
         }
      }
   }

   @Override
   public String toString() {
      String name = "";

      try {
         name = CFG.core.getActiveProvID() >= 0 ? CFG.core.getProv(CFG.core.getActiveProvID()).getProvName() : "";
      } catch (Exception var3) {
      }

      return "Province Name: " + name + "\nW A S D x3\nArrows x1\nSpace - Change Point Mode\nC - Center Point On/Off\nP - Reset";
   }
}
