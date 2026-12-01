package age.of.civilizations2.jakowski.lukasz.Button.Stats;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Button_Stats_Flag_HREPrince extends Button_Stats_Flag {
   public String sPopulation;
   public int iPopulationWidth;

   public Button_Stats_Flag_HREPrince(int iCivID, String sText, int iTextPosX, int iPosX, int iPosY, int iWidth, int iHeight) {
      super(iCivID, sText, iTextPosX, iPosX, iPosY, iWidth, iHeight);
      if (iCivID >= 0) {
         this.sPopulation = CFG.getNumberWthSpaces("" + CFG.core.getCiv(iCivID).countPop());
      } else {
         this.sPopulation = "---";
      }

      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), "" + this.sPopulation);
      this.iPopulationWidth = (int)CFG.glyphLay.width;
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      super.drawTextE(oSB, iTranslateX, iTranslateY, isActive);
      IMGManager.getIMG(Images.pop)
         .drawO(
            oSB,
            this.getPosXE()
               + this.getWidthE()
               - CFG.PADD * 2
               - (int)(IMGManager.getIMG(Images.pop).getWidth() * this.getImageScale(Images.pop, 1.0F))
               + iTranslateX,
            this.getPosY()
               + this.getHeightE() / 2
               - (int)(IMGManager.getIMG(Images.pop).getHeight() * this.getImageScale(Images.pop, 1.0F)) / 2
               - IMGManager.getIMG(Images.pop).getHeight()
               + iTranslateY,
            (int)(IMGManager.getIMG(Images.pop).getWidth() * this.getImageScale(Images.pop, 1.0F)),
            (int)(IMGManager.getIMG(Images.pop).getHeight() * this.getImageScale(Images.pop, 1.0F))
         );
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sPopulation,
         this.getPosXE()
            + this.getWidthE()
            - CFG.PADD * 3
            - (int)(IMGManager.getIMG(Images.pop).getWidth() * this.getImageScale(Images.pop, 1.0F))
            - this.iPopulationWidth
            + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.iTextHeight / 2 + iTranslateY,
         !isActive && !this.getIsHovered() ? CFG.COLOR_POPULATION : CFG.COLOR_POPULATION_HOVER
      );
   }

   public float getImageScale(int nImageID, float nTextScale) {
      return CFG.TEXT_HEIGHT_DEFAULT * nTextScale / IMGManager.getIMG(nImageID).getHeight();
   }

   @Override
   public void buildElemHover() {
      try {
         List<MEHover_2E> nElements = new ArrayList<>();
         List<ME_Hover_2Type> nData = new ArrayList<>();
         nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Prince") + ":", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
         nData.add(new ME_Hover_2Type_Flag_Big(this.iCivID, CFG.PADD, CFG.PADD));
         nData.add(new ME_Hover_2Type_Text_Big(CFG.core.getCiv(this.iCivID).getCivName()));
         nElements.add(new MEHover_2E(nData));
         nData.clear();
         this.menuElemHover = new ME_Hover_v2(nElements);
      } catch (IndexOutOfBoundsException var3) {
      }
   }
}
