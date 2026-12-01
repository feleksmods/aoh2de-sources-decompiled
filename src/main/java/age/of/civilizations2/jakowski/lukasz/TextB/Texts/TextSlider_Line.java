package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class TextSlider_Line {
   private List<String> lText = new ArrayList<>();
   private int iHeight;
   private TextSlider_Line.Align align;
   public int maxTextHeight = 5;

   public TextSlider_Line(String sText, int nWidth, int extraHeight, TextSlider_Line.Align nAlign, float nFONT_SCALE, int fontID) {
      this.align = nAlign;
      String[] tempLine = sText.split(" ");
      if (fontID == 0) {
         this.maxTextHeight = CFG.TEXT_HEIGHT_DEFAULT;
      } else {
         this.maxTextHeight = CFG.TEXT_HEIGHT_DEFAULT_SMALL;
      }

      int i = 0;
      int currentW = 0;
      int iSize = tempLine.length;
      int last = 0;

      while (i < iSize) {
         CFG.glyphLay.setText(CFG.fontMain.get(fontID), tempLine[i] + " ");
         currentW += (int)(CFG.glyphLay.width * nFONT_SCALE);
         if (currentW >= nWidth - CFG.PADD || i == iSize - 1 && currentW < nWidth - CFG.PADD) {
            String addLine = "";

            for (int j = last; j < (i == iSize - 1 && currentW < nWidth - CFG.PADD ? iSize : i); j++) {
               addLine = addLine + tempLine[j] + " ";
            }

            this.lText.add(addLine);
            last = i;
            if (currentW >= nWidth - CFG.PADD && i == iSize - 1) {
               this.lText.add(tempLine[i]);
            }

            currentW = (int)(CFG.glyphLay.width * nFONT_SCALE);
         }

         i++;
      }

      this.iHeight = (int)(this.lText.size() * (this.maxTextHeight * nFONT_SCALE + CFG.PADD) + extraHeight);
   }

   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Color oColor, int fontID) {
      int i = 0;

      for (int iSize = this.lText.size(); i < iSize; i++) {
         Renderer.drawText(oSB, fontID, this.lText.get(i), nPosX, nPosY + (this.maxTextHeight + CFG.PADD) * i, oColor);
      }
   }

   public final void setHeight(int iHeight) {
      this.iHeight = iHeight;
   }

   public final int getHeight() {
      return this.iHeight;
   }

   public enum Align {
      LEFT,
      CENTER,
      RIGHT;
   }
}
