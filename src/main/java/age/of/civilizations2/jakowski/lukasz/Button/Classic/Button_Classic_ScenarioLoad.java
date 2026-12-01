package age.of.civilizations2.jakowski.lukasz.Button.Classic;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Classic_ScenarioLoad extends Button_Classic {
   private int iLoadID;
   private String sScenarioName;
   private String sScenarioDate;

   public Button_Classic_ScenarioLoad(
      int iLoadID, String sText, int iNumOfCivs, String sDate, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable
   ) {
      super(CFG.lang.getCiv(sText), (int)(50.0F * CFG.GUI_SCALE), iPosX, iPosY, iWidth, iHeight, isClickable);
      this.iLoadID = iLoadID;
      this.sScenarioName = CFG.lang.get("Civilizations") + ": " + iNumOfCivs;
      this.sScenarioDate = sDate;
   }

   @Override
   public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
      IMGManager.getIMG(Images.time)
         .drawO(
            oSB,
            this.getPosXE() + this.getTextPosElem() / 2 - IMGManager.getIMG(Images.time).getWidth() / 2 + iTranslateX,
            this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.time).getHeight() / 2 + iTranslateY
         );
      CFG.fontMain.get(0).getData().setScale(0.9F);
      CFG.drawTextDefault(
         oSB,
         this.getTextE(),
         this.getPosXE() + this.getTextPosElem() + iTranslateX,
         this.getPosY() + this.getHeightE() / 2 - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.9F + CFG.PADD + CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2 + iTranslateY,
         this.getIsHovered() ? CFG.COLOR_TEXT_CNG_TOP_SCENARIO_NAME_HOVER : CFG.COLOR_TEXT_CNG_TOP_SCENARIO_NAME
      );
      CFG.fontMain.get(0).getData().setScale(0.7F);
      CFG.drawTextDefault(
         oSB,
         this.sScenarioName,
         this.getPosXE() + this.getTextPosElem() + CFG.PADD + (int)(this.getTextWidthU() * 0.9F) + iTranslateX,
         this.getPosY()
            + this.getHeightE() / 2
            - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.9F + CFG.PADD + CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2
            + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.9F - CFG.TEXT_HEIGHT_DEFAULT * 0.7F)
            + iTranslateY,
         new Color(0.67F, 0.67F, 0.67F, 1.0F)
      );
      CFG.drawTextDefault(
         oSB,
         this.sScenarioDate,
         this.getPosXE() + this.getTextPosElem() + iTranslateX,
         this.getPosY()
            + this.getHeightE() / 2
            - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.9F + CFG.PADD + CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2
            + CFG.PADD
            + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.9F)
            + iTranslateY,
         new Color(0.58F, 0.58F, 0.58F, 1.0F)
      );
      CFG.fontMain.get(0).getData().setScale(1.0F);
   }

   @Override
   public int getCurr() {
      return this.iLoadID;
   }
}
