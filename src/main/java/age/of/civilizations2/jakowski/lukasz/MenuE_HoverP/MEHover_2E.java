package age.of.civilizations2.jakowski.lukasz.MenuE_HoverP;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class MEHover_2E {
   private List<ME_Hover_2Type> lElements;
   private int iMaxHeight = 0;
   public boolean drawElement = true;

   public MEHover_2E(List<ME_Hover_2Type> nElements) {
      this.lElements = new ArrayList<>();

      for (int i = 0; i < nElements.size(); i++) {
         this.lElements.add(nElements.get(i));
         this.iMaxHeight = Math.max(this.iMaxHeight, nElements.get(i).getHeight());
      }
   }

   public MEHover_2E(List<ME_Hover_2Type> nElements, boolean drawElement) {
      this.drawElement = drawElement;
      this.lElements = new ArrayList<>();

      for (int i = 0; i < nElements.size(); i++) {
         this.lElements.add(nElements.get(i));
         this.iMaxHeight = Math.max(this.iMaxHeight, nElements.get(i).getHeight());
      }
   }

   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha) {
      int i = 0;
      int tX = 0;

      while (i < this.lElements.size()) {
         this.lElements.get(i).draw(oSB, nPosX + tX, nPosY, nAlpha);
         tX += this.lElements.get(i).getWidth();
         i++;
      }
   }

   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
      int i = 0;
      int tX = 0;

      while (i < this.lElements.size()) {
         this.lElements.get(i).draw(oSB, nPosX + tX, nPosY, nAlpha, iMaxWidth);
         tX += this.lElements.get(i).getWidth();
         i++;
      }
   }

   public final int getWidth() {
      int out = 0;

      for (int i = 0; i < this.lElements.size(); i++) {
         out += this.lElements.get(i).getWidth();
      }

      return out;
   }

   public int getHeight() {
      return this.iMaxHeight;
   }
}
