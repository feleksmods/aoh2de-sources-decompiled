package age.of.civilizations2.jakowski.lukasz.HistoryLog;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.io.Serializable;

public class HistoryLog implements Serializable {
   private static final long serialVersionUID = 0L;
   public static final float FONT_SCALE = 0.7F;
   public static int ICON_WIDTH = 0;
   public HistoryLog_Types historyLog_Type = HistoryLog_Types.WAR_DECLARAION;
   public int iCivA;
   public int iCivB;

   public void updateLanguage() {
   }

   public void draw(SpriteBatch oSB, int nTurnID, int iPosX, int iPosY, int iWidth, int iHeight, boolean isActive) {
      CFG.fontMain.get(0).getData().setScale(0.7F);
      CFG.drawTextDefaultWithShadow(
         oSB,
         HistoryManager.lHistoryDates.get(nTurnID) + ": ",
         iPosX + ICON_WIDTH + CFG.PADD,
         iPosY + (int)((iHeight - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F),
         CFG.COLOR_TEXT_RANK
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
   }

   public final void drawLeftIconBG(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight, boolean isActive) {
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.375F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(oSB, iPosX + ICON_WIDTH - ICON_WIDTH / 2, iPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), ICON_WIDTH / 2, iHeight, true, false);
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.225F));
      IMGManager.getIMG(Images.sliderGradient).drawO(oSB, iPosX + ICON_WIDTH, iPosY - IMGManager.getIMG(Images.sliderGradient).getHeight(), CFG.PADD, iHeight);
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.7F));
      IMGManager.getIMG(Images.line32Vertical)
         .drawO(oSB, iPosX + ICON_WIDTH - 1, iPosY - IMGManager.getIMG(Images.line32Vertical).getHeight(), 1, iHeight, true, false);
      oSB.setColor(Color.WHITE);
   }

   public final void drawLeftIcon(SpriteBatch oSB, int nImageID, int iPosX, int iPosY, int iWidth, int iHeight, boolean isActive) {
      this.drawLeftIconBG(oSB, iPosX, iPosY, iWidth, iHeight, isActive);
      IMGManager.getIMG(nImageID)
         .drawO(
            oSB,
            iPosX + (int)((ICON_WIDTH - IMGManager.getIMG(nImageID).getWidth() * getImageScale(nImageID)) / 2.0F),
            iPosY + (int)((iHeight - IMGManager.getIMG(nImageID).getHeight() * getImageScale(nImageID)) / 2.0F) - IMGManager.getIMG(nImageID).getHeight(),
            (int)(IMGManager.getIMG(nImageID).getWidth() * getImageScale(nImageID)),
            (int)(IMGManager.getIMG(nImageID).getHeight() * getImageScale(nImageID))
         );
   }

   public static final float getImageScale(int nImageID) {
      return CFG.TEXT_HEIGHT_DEFAULT * 0.7F / IMGManager.getIMG(nImageID).getHeight() < 1.0F
         ? CFG.TEXT_HEIGHT_DEFAULT * 0.7F / IMGManager.getIMG(nImageID).getHeight()
         : 1.0F;
   }

   public static final float getImageScale_CrownVassal(int nIdelogyID) {
      return CFG.TEXT_HEIGHT_DEFAULT * 0.7F / CFG.ideologiesMgr.getIdeologyID(nIdelogyID).getiCrownVassalImage().getHeight() < 1.0F
         ? CFG.TEXT_HEIGHT_DEFAULT * 0.7F / CFG.ideologiesMgr.getIdeologyID(nIdelogyID).getiCrownVassalImage().getHeight()
         : 1.0F;
   }

   public String getName() {
      return "";
   }
}
