package age.of.civilizations2.jakowski.lukasz.HistoryLog;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HistoryLog_IsVassal extends HistoryLog {
   private String sMess;
   private int iMessWidth;
   public int iCivAWidth;

   public HistoryLog_IsVassal(int iCivA, int iCivB) {
      this.historyLog_Type = HistoryLog_Types.IS_VASSAL;
      this.iCivA = iCivB;
      this.iCivB = iCivA;
      this.updateLanguage();
   }

   @Override
   public void updateLanguage() {
      try {
         this.sMess = CFG.lang.get("CivBIsNowAPuppetStateOfCivA");
         CFG.glyphLay.setText(CFG.fontMain.get(0), this.sMess);
         this.iMessWidth = (int)(CFG.glyphLay.width * 0.7F);
      } catch (Exception var3) {
      }

      try {
         CFG.glyphLay.setText(CFG.fontMain.get(0), CFG.core.getCiv(this.iCivA).getCivName() + " ");
         this.iCivAWidth = (int)(CFG.glyphLay.width * 0.7F);
      } catch (IndexOutOfBoundsException ex) {
         this.iCivAWidth = 0;
      }
   }

   @Override
   public void draw(SpriteBatch oSB, int nTurnID, int iPosX, int iPosY, int iWidth, int iHeight, boolean isActive) {
      this.drawLeftIconBG(oSB, iPosX, iPosY, iWidth, iHeight, isActive);

      try {
         CFG.ideologiesMgr
            .getIdeologyID(CFG.core.getCiv(this.iCivA).getIdeology())
            .getiCrownVassalImage()
            .drawO(
               oSB,
               iPosX
                  + (int)(
                     (
                           ICON_WIDTH
                              - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(this.iCivA).getIdeology()).getiCrownVassalImage().getWidth()
                                 * getImageScale_CrownVassal(CFG.core.getCiv(this.iCivA).getIdeology())
                        )
                        / 2.0F
                  ),
               iPosY
                  + (int)(
                     (
                           iHeight
                              - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(this.iCivA).getIdeology()).getiCrownVassalImage().getHeight()
                                 * getImageScale_CrownVassal(CFG.core.getCiv(this.iCivA).getIdeology())
                        )
                        / 2.0F
                  )
                  - CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(this.iCivA).getIdeology()).getiCrownVassalImage().getHeight(),
               (int)(
                  CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(this.iCivA).getIdeology()).getiCrownVassalImage().getWidth()
                     * getImageScale_CrownVassal(CFG.core.getCiv(this.iCivA).getIdeology())
               ),
               (int)(
                  CFG.ideologiesMgr.getIdeologyID(CFG.core.getCiv(this.iCivA).getIdeology()).getiCrownVassalImage().getHeight()
                     * getImageScale_CrownVassal(CFG.core.getCiv(this.iCivA).getIdeology())
               )
            );
      } catch (IndexOutOfBoundsException ex) {
         CFG.ideologiesMgr
            .getIdeologyID(0)
            .getiCrownVassalImage()
            .drawO(
               oSB,
               iPosX + (int)((ICON_WIDTH - CFG.ideologiesMgr.getIdeologyID(0).getiCrownVassalImage().getWidth() * getImageScale_CrownVassal(0)) / 2.0F),
               iPosY
                  + (int)((iHeight - CFG.ideologiesMgr.getIdeologyID(0).getiCrownVassalImage().getHeight() * getImageScale_CrownVassal(0)) / 2.0F)
                  - CFG.ideologiesMgr.getIdeologyID(0).getiCrownVassalImage().getHeight(),
               (int)(CFG.ideologiesMgr.getIdeologyID(0).getiCrownVassalImage().getWidth() * getImageScale_CrownVassal(0)),
               (int)(CFG.ideologiesMgr.getIdeologyID(0).getiCrownVassalImage().getHeight() * getImageScale_CrownVassal(0))
            );
      }

      super.draw(oSB, nTurnID, iPosX, iPosY, iWidth, iHeight, isActive);

      try {
         oSB.setColor(
            new Color(
               CFG.core.getCiv(this.iCivA).getR() / 255.0F, CFG.core.getCiv(this.iCivA).getG() / 255.0F, CFG.core.getCiv(this.iCivA).getB() / 255.0F, 0.85F
            )
         );
      } catch (IndexOutOfBoundsException ex) {
         oSB.setColor(new Color(CFG.RANDOM_CIVILIZATION_COLOR.r, CFG.RANDOM_CIVILIZATION_COLOR.g, CFG.RANDOM_CIVILIZATION_COLOR.b, 0.85F));
      }

      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            iPosX + ICON_WIDTH + CFG.PADD + HistoryManager.lHistoryDatesWidth.get(nTurnID),
            iPosY
               + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
               - IMGManager.getIMG(Images.pix255).getHeight(),
            2,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
         );
      oSB.setColor(Color.WHITE);
      CFG.fontMain.get(0).getData().setScale(0.7F);

      try {
         CFG.core
            .getCiv(this.iCivA)
            .getFlagC()
            .drawO(
               oSB,
               iPosX + 2 + ICON_WIDTH + CFG.PADD + HistoryManager.lHistoryDatesWidth.get(nTurnID),
               iPosY
                  + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
                  - CFG.core.getCiv(this.iCivA).getFlagC().getHeight(),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
            );
         IMGManager.getIMG(Images.flagRectSmall)
            .drawO(
               oSB,
               iPosX + 2 + ICON_WIDTH + CFG.PADD + HistoryManager.lHistoryDatesWidth.get(nTurnID),
               iPosY
                  + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
                  - IMGManager.getIMG(Images.flagRectSmall).getHeight(),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
            );
         CFG.drawTextDefault(
            oSB,
            CFG.core.getCiv(this.iCivA).getCivName(),
            iPosX
               + 2
               + ICON_WIDTH
               + CFG.PADD
               + HistoryManager.lHistoryDatesWidth.get(nTurnID)
               + CFG.PADD
               + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
            iPosY + (int)((iHeight - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F),
            CFG.COLOR_TEXT_CIV_NAME
         );
      } catch (IndexOutOfBoundsException ex) {
         IMGManager.getIMG(Images.randomCivilizationFlag)
            .drawO(
               oSB,
               iPosX + 2 + ICON_WIDTH + CFG.PADD + HistoryManager.lHistoryDatesWidth.get(nTurnID),
               iPosY
                  + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
                  - IMGManager.getIMG(Images.randomCivilizationFlag).getHeight(),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
            );
         IMGManager.getIMG(Images.flagRectSmall)
            .drawO(
               oSB,
               iPosX + 2 + ICON_WIDTH + CFG.PADD + HistoryManager.lHistoryDatesWidth.get(nTurnID),
               iPosY
                  + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
                  - IMGManager.getIMG(Images.flagRectSmall).getHeight(),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
            );
      }

      CFG.drawTextDefault(
         oSB,
         this.sMess,
         iPosX
            + 2
            + ICON_WIDTH
            + CFG.PADD
            + HistoryManager.lHistoryDatesWidth.get(nTurnID)
            + CFG.PADD
            + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall))
            + this.iCivAWidth,
         iPosY + (int)((iHeight - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F),
         CFG.COLOR_TEXT_RANK
      );

      try {
         oSB.setColor(
            new Color(
               CFG.core.getCiv(this.iCivB).getR() / 255.0F, CFG.core.getCiv(this.iCivA).getG() / 255.0F, CFG.core.getCiv(this.iCivA).getB() / 255.0F, 0.85F
            )
         );
      } catch (IndexOutOfBoundsException ex) {
         oSB.setColor(new Color(CFG.RANDOM_CIVILIZATION_COLOR.r, CFG.RANDOM_CIVILIZATION_COLOR.g, CFG.RANDOM_CIVILIZATION_COLOR.b, 0.85F));
      }

      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB,
            iPosX
               + 2
               + ICON_WIDTH
               + CFG.PADD * 2
               + HistoryManager.lHistoryDatesWidth.get(nTurnID)
               + CFG.PADD
               + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall))
               + this.iCivAWidth
               + this.iMessWidth,
            iPosY
               + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
               - IMGManager.getIMG(Images.pix255).getHeight(),
            2,
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
         );
      oSB.setColor(Color.WHITE);

      try {
         CFG.core
            .getCiv(this.iCivB)
            .getFlagC()
            .drawO(
               oSB,
               iPosX
                  + 4
                  + ICON_WIDTH
                  + CFG.PADD * 2
                  + HistoryManager.lHistoryDatesWidth.get(nTurnID)
                  + CFG.PADD
                  + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall))
                  + this.iCivAWidth
                  + this.iMessWidth,
               iPosY
                  + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
                  - CFG.core.getCiv(this.iCivA).getFlagC().getHeight(),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
            );
         IMGManager.getIMG(Images.flagRectSmall)
            .drawO(
               oSB,
               iPosX
                  + 4
                  + ICON_WIDTH
                  + CFG.PADD * 2
                  + HistoryManager.lHistoryDatesWidth.get(nTurnID)
                  + CFG.PADD
                  + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall))
                  + this.iCivAWidth
                  + this.iMessWidth,
               iPosY
                  + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
                  - IMGManager.getIMG(Images.flagRectSmall).getHeight(),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
            );
         CFG.drawTextDefault(
            oSB,
            CFG.core.getCiv(this.iCivB).getCivName(),
            iPosX
               + 4
               + ICON_WIDTH
               + CFG.PADD * 2
               + HistoryManager.lHistoryDatesWidth.get(nTurnID)
               + CFG.PADD * 2
               + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)) * 2
               + this.iCivAWidth
               + this.iMessWidth,
            iPosY + (int)((iHeight - CFG.TEXT_HEIGHT_DEFAULT * 0.7F) / 2.0F),
            CFG.COLOR_TEXT_CIV_NAME
         );
      } catch (IndexOutOfBoundsException ex) {
         IMGManager.getIMG(Images.randomCivilizationFlag)
            .drawO(
               oSB,
               iPosX
                  + 4
                  + ICON_WIDTH
                  + CFG.PADD * 2
                  + HistoryManager.lHistoryDatesWidth.get(nTurnID)
                  + CFG.PADD
                  + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall))
                  + this.iCivAWidth
                  + this.iMessWidth,
               iPosY
                  + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
                  - IMGManager.getIMG(Images.randomCivilizationFlag).getHeight(),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
            );
         IMGManager.getIMG(Images.flagRectSmall)
            .drawO(
               oSB,
               iPosX
                  + 4
                  + ICON_WIDTH
                  + CFG.PADD * 2
                  + HistoryManager.lHistoryDatesWidth.get(nTurnID)
                  + CFG.PADD
                  + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall))
                  + this.iCivAWidth
                  + this.iMessWidth,
               iPosY
                  + (int)((iHeight - IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall)) / 2.0F)
                  - IMGManager.getIMG(Images.flagRectSmall).getHeight(),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * getImageScale(Images.flagRectSmall)),
               (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * getImageScale(Images.flagRectSmall))
            );
      }

      CFG.fontMain.get(0).getData().setScale(1.0F);
   }
}
