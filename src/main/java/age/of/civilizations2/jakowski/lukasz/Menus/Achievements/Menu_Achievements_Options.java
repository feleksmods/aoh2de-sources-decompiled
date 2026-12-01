package age.of.civilizations2.jakowski.lukasz.Menus.Achievements;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.StatsCivGD;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextAchievementCiv;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextLogo;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScale;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextServiceRibbon;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import java.util.List;

public class Menu_Achievements_Options extends Menu {
   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   public Menu_Achievements_Options() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tY = CFG.PADD;
      int tempMenuWidth = CFG.GAMEWIDTH - CFG.PADD * 4;
      menuElements.add(new TextLogo("", 0, 0, tY, tempMenuWidth, IMGManager.getIMG(Images.gameLogo).getHeight() + CFG.PADD * 4));
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;

      try {
         FileHandle file = FileManager.loadFile("saves/stats/civ/Age_of_Civilizations");
         String tempTags = file.readString();
         String[] tData = tempTags.split(";");
         List<Integer> sortedIDs = new ArrayList<>();
         List<Integer> sortedStatsDataIDs = new ArrayList<>();
         List<Integer> sortedStatsData = new ArrayList<>();

         for (int i = 0; i < tData.length; i++) {
            try {
               StatsCivGD tempData = (StatsCivGD)CFG.deserialize(FileManager.loadFile("saves/stats/civ/" + tData[i]).readBytes());
               sortedStatsData.add(tempData.getTurns());
               sortedStatsDataIDs.add(i);
            } catch (Exception var14) {
            }
         }

         while (!sortedStatsDataIDs.isEmpty()) {
            int tBest = 0;

            for (int i = tBest + 1; i < sortedStatsDataIDs.size(); i++) {
               if (sortedStatsData.get(tBest) < sortedStatsData.get(i)) {
                  tBest = i;
               }
            }

            sortedIDs.add(sortedStatsDataIDs.get(tBest));
            sortedStatsData.remove(tBest);
            sortedStatsDataIDs.remove(tBest);
         }

         for (int i = 0; i < sortedIDs.size(); i++) {
            try {
               StatsCivGD tempData = (StatsCivGD)CFG.deserialize(FileManager.loadFile("saves/stats/civ/" + tData[sortedIDs.get(i)]).readBytes());
               if (CFG.serviceRibbonMgr.getRequestProvinces_Level(tempData.getConqueredProvs()) - 1 >= 0
                  || CFG.serviceRibbonMgr.getRequestTurns_Level(tempData.getTurns()) - 1 >= 0
                  || CFG.serviceRibbonMgr.getRequestRecruitedArmy_Level(tempData.getRecruitedArmy()) - 1 >= 0) {
                  menuElements.add(new TextAchievementCiv(tempData.sTag, 0, tY, tempMenuWidth, tempData.sTag, tempData.getGamesWon() > 0));
                  tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
                  int tempLevel = CFG.serviceRibbonMgr.getRequestProvinces_Level(tempData.getConqueredProvs()) - 1;

                  for (int j = tempLevel; j >= 0; j--) {
                     menuElements.add(
                        new TextServiceRibbon(
                           CFG.lang.get("ConqueredProvinces") + ": ",
                           0,
                           tY,
                           tempMenuWidth,
                           tempData.sTag,
                           j,
                           j == tempLevel ? tempData.getConqueredProvs() : CFG.serviceRibbonMgr.getRequestProvinces(j),
                           0
                        )
                     );
                     tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
                  }

                  tempLevel = CFG.serviceRibbonMgr.getRequestRecruitedArmy_Level(tempData.getRecruitedArmy()) - 1;

                  for (int j = tempLevel; j >= 0; j--) {
                     menuElements.add(
                        new TextServiceRibbon(
                           CFG.lang.get("RecruitedArmy") + ": ",
                           0,
                           tY,
                           tempMenuWidth,
                           tempData.sTag,
                           j,
                           j == tempLevel ? tempData.getRecruitedArmy() : CFG.serviceRibbonMgr.getRequestRecruitedArmy(j),
                           1
                        )
                     );
                     tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
                  }

                  tempLevel = CFG.serviceRibbonMgr.getRequestTurns_Level(tempData.getTurns()) - 1;

                  for (int j = tempLevel; j >= 0; j--) {
                     menuElements.add(
                        new TextServiceRibbon(
                           CFG.lang.get("Turns") + ": ",
                           0,
                           tY,
                           tempMenuWidth,
                           tempData.sTag,
                           j,
                           j == tempLevel ? tempData.getTurns() : CFG.serviceRibbonMgr.getRequestTurns(j),
                           2
                        )
                     );
                     tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
                  }
               }
            } catch (Exception var15) {
            }
         }
      } catch (GdxRuntimeException ex) {
         menuElements.add(new TextScale(CFG.lang.get("-----"), -1, 0, tY, tempMenuWidth, CFG.BUTTON_H, 0.75F));
         menuElements.get(menuElements.size() - 1).setClickable(false);
      }

      this.initMenu(
         null,
         CFG.PADD * 2,
         CFG.BUTTON_H * 3 / 4 + CFG.PADD * 2,
         tempMenuWidth,
         CFG.GAMEHEIGHT - CFG.BUTTON_H * 3 / 4 - CFG.BUTTON_H - CFG.PADD * 4,
         menuElements
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
      this.getMenuElem(0).setTextE(CFG.lang.get("MapType"));
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      CFG.drawRect_NewGameBoxEDGE(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - 2 + iTranslateY, this.getWidthM() + 4, this.getHeightM() + 4);
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_BLUE.r, CFG.COLOR_GRADIENT_BLUE.g, CFG.COLOR_GRADIENT_BLUE.b, 0.075F));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidthM(),
            this.getHeightM()
         );
      oSB.setColor(Color.WHITE);
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public final void actionEL(int iID) {
      this.getMenuElem(iID).actionElem(iID);
   }
}
