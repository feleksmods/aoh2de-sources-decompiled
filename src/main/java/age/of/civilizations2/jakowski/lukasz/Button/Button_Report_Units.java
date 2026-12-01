package age.of.civilizations2.jakowski.lukasz.Button;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Button_Report_Units extends ButtonM {
   private List<Integer> lCivID = new ArrayList<>();
   private List<Float> lCivWidth = new ArrayList<>();
   private int iAttackersSize = 0;
   private int iCivsSize = 0;
   private int iAttackersEND_ID;
   private float fSplitPosX = 0.0F;
   private int iAttackers = 0;
   private int iDefenders = 0;
   private int iDefendersWidth = 0;

   public Button_Report_Units(int iPosX, int iPosY, int iWidth, int iHeight) {
      this.fontID = CFG.FONT_BOLD_SMALL;
      int tempArmies_Total = CFG.reportData.getTotalArmy();
      this.iAttackers = CFG.reportData.getAttackersArmy();
      this.iDefenders = CFG.reportData.getDefendersArmy();
      CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), "" + this.iDefenders);
      this.iDefendersWidth = (int)CFG.glyphLay.width;

      for (int i = 0; i < CFG.reportData.lAttackers_Armies.size(); i++) {
         this.lCivID.add(CFG.reportData.lAttackers_IDs.get(i));
         this.lCivWidth.add((float)CFG.reportData.lAttackers_Armies.get(i).intValue() / tempArmies_Total);
      }

      this.iAttackersEND_ID = CFG.reportData.lAttackers_Armies.size();

      for (int i = 0; i < CFG.reportData.lDefenders_Armies.size(); i++) {
         this.lCivID.add(CFG.reportData.lDefenders_IDs.get(i));
         this.lCivWidth.add((float)CFG.reportData.lDefenders_Armies.get(i).intValue() / tempArmies_Total);
      }

      int tempTotalWidth = 0;

      for (int i = 0; i < this.lCivWidth.size(); i++) {
         tempTotalWidth = (int)(tempTotalWidth + this.lCivWidth.get(i));
      }

      for (int i = 0; i < this.iAttackersEND_ID; i++) {
         this.fSplitPosX = this.fSplitPosX + this.lCivWidth.get(i);
      }

      this.iCivsSize = this.lCivID.size();
      super.init("" + tempArmies_Total, -1, iPosX, iPosY, iWidth, iHeight, true, true, false, false, null);
   }

   @Override
   public void drawButtonBGE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      int i = 0;
      int tPosX = 0;

      while (i < this.iCivsSize) {
         oSB.setColor(
            new Color(
               CFG.core.getCiv(this.lCivID.get(i)).getR() / 255.0F,
               CFG.core.getCiv(this.lCivID.get(i)).getG() / 255.0F,
               CFG.core.getCiv(this.lCivID.get(i)).getB() / 255.0F,
               0.6F
            )
         );
         IMGManager.getIMG(Images.pix255)
            .draw2O(
               oSB,
               this.getPosXE() + tPosX + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
               (int)(this.lCivWidth.get(i) * this.getWidthE()),
               this.getHeightE()
            );
         oSB.setColor(
            new Color(
               CFG.core.getCiv(this.lCivID.get(i)).getR() / 255.0F,
               CFG.core.getCiv(this.lCivID.get(i)).getG() / 255.0F,
               CFG.core.getCiv(this.lCivID.get(i)).getB() / 255.0F,
               0.3F
            )
         );
         IMGManager.getIMG(Images.line32Off1)
            .drawO(
               oSB,
               this.getPosXE() + tPosX + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
               (int)(this.lCivWidth.get(i) * this.getWidthE()),
               this.getHeightE()
            );
         oSB.setColor(
            new Color(
               CFG.core.getCiv(this.lCivID.get(i)).getR() / 255.0F,
               CFG.core.getCiv(this.lCivID.get(i)).getG() / 255.0F,
               CFG.core.getCiv(this.lCivID.get(i)).getB() / 255.0F,
               0.65F
            )
         );
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosXE() + tPosX + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               (int)(this.lCivWidth.get(i) * this.getWidthE()),
               this.getHeightE() * 3 / 5
            );
         tPosX += (int)(this.lCivWidth.get(i) * this.getWidthE());
         i++;
      }

      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
      IMGManager.getIMG(Images.pattern)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pattern).getHeight() + iTranslateY,
            (int)(this.fSplitPosX * this.getWidthE()),
            this.getHeightE(),
            false,
            true
         );
      IMGManager.getIMG(Images.pattern)
         .draw2O(
            oSB,
            this.getPosXE() + this.getWidthE() - (this.getWidthE() - (int)(this.fSplitPosX * this.getWidthE())) + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pattern).getHeight() + iTranslateY,
            this.getWidthE() - (int)(this.fSplitPosX * this.getWidthE()),
            this.getHeightE(),
            true,
            true
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.225F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY, this.getWidthE(), 1);
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.785F));
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            this.getPosXE() + (int)(this.fSplitPosX * this.getWidthE()) + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            1,
            this.getHeightE()
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.85F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE() / 4
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - this.getHeightE() / 4 - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE() / 4,
            false,
            true
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() + 1 - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
            this.getWidthE(),
            this.getHeightE() / 4
         );
      oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
      IMGManager.getIMG(Images.pix255)
         .draw2O(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
            this.getWidthE(),
            IMGManager.getIMG(Images.pix255).getHeight()
         );
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.3F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosXE() + iTranslateX,
            this.getPosY() + this.getHeightE() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthE(),
            IMGManager.getIMG(Images.line32Off1).getHeight()
         );
      oSB.setColor(Color.WHITE);
   }

   @Override
   public Color getColorE(boolean isActive) {
      return isActive
         ? new Color(0.0F, 0.0F, 0.0F, 1.0F)
         : (
            this.getIsClickable()
               ? (this.getIsHovered() ? new Color(1.0F, 1.0F, 1.0F, 0.5F) : new Color(1.0F, 1.0F, 1.0F, 0.425F))
               : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE
         );
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      Renderer.drawText(
         oSB,
         this.fontID,
         "" + this.iAttackers,
         this.getPosXE() + CFG.PADD + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         this.getColorE(isActive)
      );
      Renderer.drawText(
         oSB,
         this.fontID,
         "" + this.iDefenders,
         this.getPosXE() + this.getWidthE() - CFG.PADD - this.iDefendersWidth + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
         this.getColorE(isActive)
      );
   }

   @Override
   public void buildElemHover() {
      List<MEHover_2E> nElements = new ArrayList<>();
      List<ME_Hover_2Type> nData = new ArrayList<>();

      try {
         List<Integer> added = new ArrayList<>();

         for (int i = 0; i < CFG.reportData.lAttackers_IDs.size(); i++) {
            if (!added.contains(CFG.reportData.lAttackers_IDs.get(i))) {
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.reportData.lAttackers_IDs.get(i), 0, CFG.PADD));
               added.add(CFG.reportData.lAttackers_IDs.get(i));
            }
         }
      } catch (Exception var6) {
      }

      nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Attackers") + ""));
      nData.add(new ME_Hover_2Type_Image_Big(Images.diploArmy, CFG.PADD, CFG.PADD));
      nData.add(new ME_Hover_2Type_Text_Big("" + this.iAttackers + " - " + this.iDefenders, CFG.COLOR_HOVER_TITLE));
      nData.add(new ME_Hover_2Type_Image_Big(Images.diploArmy, CFG.PADD, CFG.PADD));
      nData.add(new ME_Hover_2Type_Text_Big("" + CFG.lang.get("Defenders")));

      try {
         List<Integer> added = new ArrayList<>();

         for (int i = 0; i < CFG.reportData.lDefenders_IDs.size(); i++) {
            if (!added.contains(CFG.reportData.lDefenders_IDs.get(i))) {
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.reportData.lDefenders_IDs.get(i), CFG.PADD, 0));
               added.add(CFG.reportData.lDefenders_IDs.get(i));
            }
         }
      } catch (Exception var5) {
      }

      nElements.add(new MEHover_2E(nData));
      nData.clear();
      this.menuElemHover = new ME_Hover_v2(nElements);
   }
}
