package age.of.civilizations2.jakowski.lukasz.Graphs;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.List;

public class Graph_Circle extends MenuElemUI {
   public static final int ANIMATION_TIME = 300;
   private long lTime = 0L;
   private List<Graph_CircleData> lData = new ArrayList<>();
   private int iDataSize;
   public boolean isDescriptionActive = true;
   public boolean hideAnimation = false;
   private boolean moveable = false;
   private int iButtonsPosY = 0;
   private int iExtraWidth = 0;
   private static final float TEXT_SCALE = 0.7F;

   public Graph_Circle(int iPosX, int iPosY, List<Integer> nValues, List<Integer> nCivIDs, ME_Hover menuElementHover) {
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setWidthE(CFG.graphCircleDraw.getWidth());
      this.setHeightE(CFG.graphCircleDraw.getWidth());
      this.menuElemHover = menuElementHover;
      this.iDataSize = nValues.size();
      List<Integer> tempSortedValues = new ArrayList<>();
      List<Integer> tempSortedCivs = new ArrayList<>();

      while (!nValues.isEmpty()) {
         int nMinID = 0;

         for (int i = 1; i < nValues.size(); i++) {
            if (nValues.get(nMinID) < nValues.get(i)) {
               nMinID = i;
            }
         }

         tempSortedValues.add(nValues.get(nMinID));
         tempSortedCivs.add(nCivIDs.get(nMinID));
         nValues.remove(nMinID);
         nCivIDs.remove(nMinID);
      }

      int countValues = 0;

      for (int i = 0; i < this.iDataSize; i++) {
         countValues += tempSortedValues.get(i);
      }

      for (int i = 0; i < this.iDataSize; i++) {
         this.lData.add(new Graph_CircleData(tempSortedCivs.get(i), tempSortedValues.get(i).intValue() * 100.0F / countValues));
      }

      this.updateMoveable();
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.GRAPH_CIRCLE;

      try {
         float nMaxWidth = 0.0F;

         for (int i = 0; i < this.iDataSize; i++) {
            CFG.glyphLay.setText(CFG.fontMain.get(0), "" + this.getPercentage(this.lData.get(i).getPercentage(), 4) + "%");
            if (nMaxWidth < CFG.glyphLay.width) {
               nMaxWidth = CFG.glyphLay.width;
            }
         }

         this.iExtraWidth = (int)(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / CFG.CIV_FLAG_HEIGHT) + CFG.PADD * 4 + (int)(nMaxWidth * 0.7F);
      } catch (Exception ex) {
         this.iExtraWidth = super.getWidthE();
      }
   }

   @Override
   public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      this.drawGraph(
         oSB,
         iTranslateX,
         iTranslateY,
         isActive,
         scrollableY,
         this.getPosXE(),
         this.getPosY(),
         this.getWidth_PercStrings(super.getWidthE()),
         this.getHeight_Perc(),
         CFG.graphCircleDraw.getWidth()
      );
   }

   public final void drawGraph(
      SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT
   ) {
      CFG.graphCircleDraw.draw(oSB, nPosX + iTranslateX, nPosY + iTranslateY, this.lData, isActive || this.getIsHovered());
      if (this.isDescriptionActive || this.hideAnimation) {
         try {
            try {
               Rectangle clipBounds = new Rectangle(nPosX + iTranslateX, CFG.GAMEHEIGHT - nPosY - iTranslateY, nWidth, -nHeight);
               oSB.flush();
               ScissorStack.pushScissors(clipBounds);
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }

            CFG.fontMain.get(0).getData().setScale(0.7F);
            iTranslateY += this.iButtonsPosY;

            try {
               float tempFlagScale = CFG.TEXT_HEIGHT_DEFAULT * 0.7F / CFG.CIV_FLAG_HEIGHT;

               for (int i = 0; i < this.iDataSize; i++) {
                  try {
                     oSB.setColor(
                        new Color(
                           CFG.core.getCiv(this.lData.get(i).getDataID()).getR() / 255.0F,
                           CFG.core.getCiv(this.lData.get(i).getDataID()).getG() / 255.0F,
                           CFG.core.getCiv(this.lData.get(i).getDataID()).getB() / 255.0F,
                           0.45F
                        )
                     );
                     IMGManager.getIMG(Images.sliderGradient)
                        .drawO(
                           oSB,
                           nPosX + nWidth_LEFT + CFG.PADD + iTranslateX,
                           -IMGManager.getIMG(Images.sliderGradient).getHeight()
                              + nPosY
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                              + CFG.PADD * i
                              + iTranslateY,
                           CFG.CIV_COLOR_W + nWidth - nWidth_LEFT,
                           (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2)
                        );
                     oSB.setColor(
                        new Color(
                           CFG.core.getCiv(this.lData.get(i).getDataID()).getR() / 255.0F,
                           CFG.core.getCiv(this.lData.get(i).getDataID()).getG() / 255.0F,
                           CFG.core.getCiv(this.lData.get(i).getDataID()).getB() / 255.0F,
                           0.2F
                        )
                     );
                     IMGManager.getIMG(Images.gradient)
                        .drawO(
                           oSB,
                           nPosX + nWidth_LEFT + CFG.PADD + iTranslateX,
                           -IMGManager.getIMG(Images.gradient).getHeight()
                              + nPosY
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                              + CFG.PADD * i
                              + iTranslateY,
                           CFG.CIV_COLOR_W + nWidth - nWidth_LEFT,
                           (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 4
                        );
                     IMGManager.getIMG(Images.gradient)
                        .drawO(
                           oSB,
                           nPosX + nWidth_LEFT + CFG.PADD + iTranslateX,
                           (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2)
                              - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 4
                              - IMGManager.getIMG(Images.gradient).getHeight()
                              + nPosY
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                              + CFG.PADD * i
                              + iTranslateY,
                           CFG.CIV_COLOR_W + nWidth - nWidth_LEFT,
                           (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 4,
                           false,
                           true
                        );
                     oSB.setColor(Color.WHITE);
                     CFG.core
                        .getCiv(this.lData.get(i).getDataID())
                        .getFlagC()
                        .drawO(
                           oSB,
                           nPosX + nWidth_LEFT + CFG.PADD + CFG.PADD + iTranslateX,
                           nPosY
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                              + CFG.PADD * i
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 2
                              - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F / 2.0F)
                              - CFG.core.getCiv(this.lData.get(i).getDataID()).getFlagC().getHeight()
                              + iTranslateY,
                           (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale),
                           (int)(CFG.CIV_FLAG_HEIGHT * tempFlagScale)
                        );
                  } catch (IndexOutOfBoundsException ex) {
                     oSB.setColor(
                        new Color(
                           CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getR(),
                           CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getG(),
                           CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getB(),
                           0.45F
                        )
                     );
                     IMGManager.getIMG(Images.sliderGradient)
                        .drawO(
                           oSB,
                           nPosX + nWidth_LEFT + CFG.PADD + iTranslateX,
                           -IMGManager.getIMG(Images.sliderGradient).getHeight()
                              + nPosY
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                              + CFG.PADD * i
                              + iTranslateY,
                           CFG.CIV_COLOR_W + nWidth - nWidth_LEFT,
                           (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2)
                        );
                     oSB.setColor(
                        new Color(
                           CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getR(),
                           CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getG(),
                           CFG.settingsGD.COLOR_PROVINCE_DISCOVERY.getB(),
                           0.2F
                        )
                     );
                     IMGManager.getIMG(Images.gradient)
                        .drawO(
                           oSB,
                           nPosX + nWidth_LEFT + CFG.PADD + iTranslateX,
                           -IMGManager.getIMG(Images.gradient).getHeight()
                              + nPosY
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                              + CFG.PADD * i
                              + iTranslateY,
                           CFG.CIV_COLOR_W + nWidth - nWidth_LEFT,
                           (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 4
                        );
                     IMGManager.getIMG(Images.gradient)
                        .drawO(
                           oSB,
                           nPosX + nWidth_LEFT + CFG.PADD + iTranslateX,
                           (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2)
                              - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 4
                              - IMGManager.getIMG(Images.gradient).getHeight()
                              + nPosY
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                              + CFG.PADD * i
                              + iTranslateY,
                           CFG.CIV_COLOR_W + nWidth - nWidth_LEFT,
                           (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 4,
                           false,
                           true
                        );
                     oSB.setColor(Color.WHITE);
                     IMGManager.getIMG(Images.randomCivilizationFlag)
                        .drawO(
                           oSB,
                           nPosX + nWidth_LEFT + CFG.PADD + CFG.PADD + iTranslateX,
                           nPosY
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                              + CFG.PADD * i
                              + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 2
                              - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F / 2.0F)
                              - IMGManager.getIMG(Images.randomCivilizationFlag).getHeight()
                              + iTranslateY,
                           (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale),
                           (int)(CFG.CIV_FLAG_HEIGHT * tempFlagScale)
                        );
                  }

                  IMGManager.getIMG(Images.flagRectSmall)
                     .drawO(
                        oSB,
                        nPosX + nWidth_LEFT + CFG.PADD + CFG.PADD + iTranslateX,
                        nPosY
                           + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                           + CFG.PADD * i
                           + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 2
                           - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F / 2.0F)
                           - CFG.CIV_FLAG_HEIGHT
                           + iTranslateY,
                        (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale),
                        (int)(CFG.CIV_FLAG_HEIGHT * tempFlagScale)
                     );
                  CFG.drawTextDefaultWithShadow(
                     oSB,
                     "" + this.getPercentage(this.lData.get(i).getPercentage(), 4) + "%",
                     (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale) + CFG.PADD + nPosX + nWidth_LEFT + CFG.PADD + CFG.PADD + iTranslateX,
                     nPosY
                        + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * i
                        + CFG.PADD * i
                        + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) / 2
                        - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F / 2.0F)
                        + iTranslateY,
                     CFG.COLOR_NEUTRAL
                  );
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         } catch (Exception exr) {
            CFG.exceptionStack(exr);
         } finally {
            CFG.fontMain.get(0).getData().setScale(1.0F);
         }

         try {
            oSB.flush();
            ScissorStack.popScissors();
         } catch (IllegalStateException var21) {
         }
      }
   }

   private final void updateMoveable() {
      if (this.getMaxHeight() > this.getHeight_Perc()) {
         this.moveable = true;
      } else {
         this.moveable = false;
         this.iButtonsPosY = 0;
      }
   }

   public final int getMaxHeight() {
      return (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F + CFG.PADD * 2) * this.iDataSize + CFG.PADD * (this.iDataSize - 1);
   }

   @Override
   public int getCurr() {
      return this.iButtonsPosY;
   }

   @Override
   public void setCurr(int nButtonsPosX) {
      if (nButtonsPosX > 0) {
         nButtonsPosX = 0;
         CFG.menus.setUpdateSliderMenuPosY(true);
      } else if (nButtonsPosX < -this.getMaxHeight() + this.getHeight_Perc()) {
         nButtonsPosX = -this.getMaxHeight() + this.getHeight_Perc();
         CFG.menus.setUpdateSliderMenuPosY(true);
      }

      if (this.iButtonsPosY != nButtonsPosX) {
         this.iButtonsPosY = nButtonsPosX;
         CFG.setRenderO(true);
      }
   }

   public int getHeight_Perc() {
      return CFG.graphCircleDraw.getWidth();
   }

   @Override
   public int getWidthE() {
      return this.getWidth_PercStrings(super.getWidthE());
   }

   public int getWidth_PercStrings(int nWidth) {
      if (this.isDescriptionActive) {
         if (this.lTime + 300L >= System.currentTimeMillis()) {
            CFG.setRenderO(true);
            return nWidth + (int)(this.iExtraWidth * ((float)(System.currentTimeMillis() - this.lTime) / 300.0F));
         } else {
            return nWidth + this.iExtraWidth;
         }
      } else if (this.hideAnimation) {
         if (this.lTime + 300L >= System.currentTimeMillis()) {
            CFG.setRenderO(true);
            return nWidth + this.iExtraWidth - (int)(this.iExtraWidth * ((float)(System.currentTimeMillis() - this.lTime) / 300.0F));
         } else {
            this.hideAnimation = false;
            return nWidth;
         }
      } else {
         return nWidth;
      }
   }

   @Override
   public boolean isMoveable() {
      return this.moveable;
   }

   public void setMoveable(boolean moveable) {
      this.moveable = moveable;
   }

   @Override
   public boolean getAnotherView() {
      return this.isDescriptionActive;
   }

   @Override
   public void setAnotherView(boolean inAnotherView) {
      this.isDescriptionActive = inAnotherView;
      if (this.getVisibleE()) {
         this.hideAnimation = !this.isDescriptionActive;
         this.lTime = System.currentTimeMillis();
      } else {
         this.lTime = 0L;
      }
   }

   @Override
   public void setCheckboxSt(boolean checkboxState) {
      this.lTime = 0L;
   }

   @Override
   public void setVisibleE(boolean isVisible) {
      super.setVisibleE(isVisible);
   }

   private final String getPercentage(float nPerc, int nPrecision) {
      return ("" + nPerc).substring(0, Math.min(nPrecision, ("" + nPerc).length()));
   }

   @Override
   public int getSFXElem() {
      return SFXManager.SFX_CLICK2;
   }
}
