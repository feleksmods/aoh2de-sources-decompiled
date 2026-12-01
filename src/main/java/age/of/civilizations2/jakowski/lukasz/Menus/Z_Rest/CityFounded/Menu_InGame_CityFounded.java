package age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest.CityFounded;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.Button_Transparent;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_CityFounded extends Menu {
   private int iCivA;
   private String sWar;
   private int iWarWidth;
   private String sDate;
   private int iDateWidth;
   private long lTime;
   private int TIME_IN_VIEW = 5250;
   private int TIME_IN_VIEW_HIDE_ANIMATION = 500;

   public Menu_InGame_CityFounded() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(new Button_Transparent(0, 0, 1, 1, false));
      this.initMenu(null, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT, menuElements);
      this.setVisibleM(false);
   }

   public Menu_InGame_CityFounded(int nProvinceID, int nCivID) {
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(new Button_Transparent(0, 0, 1, 1, false));
      this.initMenu(null, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT, menuElements);
      this.iCivA = nCivID;
      if (CFG.core.getProv(nProvinceID).getCitiesSize() > 0) {
         this.sWar = CFG.lang.get("CityHasBeenFounded", CFG.core.getProv(nProvinceID).getCit(0).getCityName());
      } else {
         this.sWar = CFG.lang.get("CityHasBeenFounded", CFG.core.getProv(nProvinceID).getName());
      }

      CFG.glyphLay.setText(CFG.fontMain.get(CFG.FONT_BOLD_SMALL), this.sWar);
      this.iWarWidth = (int)CFG.glyphLay.width;
      this.sDate = GameCalendar.getCurrDate();
      CFG.glyphLay.setText(CFG.fontMain.get(CFG.FONT_BOLD_SMALL), this.sDate);
      this.iDateWidth = (int)CFG.glyphLay.width;
      this.lTime = System.currentTimeMillis();
   }

   private final int getPosX2() {
      return CFG.GAMEWIDTH / 2 - this.getWidth2() / 2;
   }

   private final int getPosY2() {
      return CFG.BUTTON_H * 3 / 4;
   }

   private final int getWidth2() {
      return (int)(
         Math.max(
               this.iWarWidth + CFG.PADD * 2 + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)) + CFG.PADD,
               this.iDateWidth + CFG.PADD * 2
            )
            * 1.3F
      );
   }

   private final int getHeight2() {
      return (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2) * 2 + CFG.PADD * 2;
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      float tAlpha = this.getAlpha();
      oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.85F * tAlpha));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX2() + iTranslateX,
            this.getPosY2() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidth2(),
            this.getHeight2()
         );
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 1.0F * tAlpha));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(oSB, this.getPosX2() + iTranslateX, this.getPosY2() + 1 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY, this.getWidth2(), 1);
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX2() + iTranslateX,
            this.getPosY2() - 2 + this.getHeight2() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidth2(),
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F * tAlpha));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(oSB, this.getPosX2() + iTranslateX, this.getPosY2() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY, this.getWidth2(), 1);
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX2() + iTranslateX,
            this.getPosY2() - 1 + this.getHeight2() - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidth2(),
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F * tAlpha));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX2() + iTranslateX,
            this.getPosY2() + CFG.PADD * 2 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidth2(),
            CFG.TEXT_HEIGHT_DEFAULT
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F * tAlpha));
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX2() + iTranslateX,
            this.getPosY2() - 1 + CFG.PADD * 2 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidth2(),
            1
         );
      IMGManager.getIMG(Images.line32Off1)
         .drawO(
            oSB,
            this.getPosX2() + iTranslateX,
            this.getPosY2() + CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2 - IMGManager.getIMG(Images.line32Off1).getHeight() + iTranslateY,
            this.getWidth2(),
            1
         );
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, tAlpha));
      CFG.core
         .getCiv(this.iCivA)
         .getFlagC()
         .drawO(
            oSB,
            this.getPosX2()
               + this.getWidth2() / 2
               - (this.iWarWidth + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)) + CFG.PADD) / 2
               + iTranslateX,
            this.getPosY2()
               + CFG.PADD * 2
               + (CFG.TEXT_HEIGHT_DEFAULT - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))) / 2
               + iTranslateY
               - CFG.core.getCiv(this.iCivA).getFlagC().getHeight(),
            (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)),
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      IMGManager.getIMG(Images.flagRectSmall)
         .drawO(
            oSB,
            this.getPosX2()
               + this.getWidth2() / 2
               - (this.iWarWidth + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)) + CFG.PADD) / 2
               + iTranslateX,
            this.getPosY2()
               + CFG.PADD * 2
               + (CFG.TEXT_HEIGHT_DEFAULT - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))) / 2
               + iTranslateY
               - IMGManager.getIMG(Images.flagRectSmall).getHeight(),
            (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)),
            (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * this.getImageScale(Images.flagRectSmall))
         );
      oSB.setColor(Color.WHITE);
      Renderer.drawText(
         oSB,
         CFG.FONT_BOLD_SMALL,
         this.sWar,
         this.getPosX2()
            + this.getWidth2() / 2
            - (this.iWarWidth + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall)) + CFG.PADD) / 2
            + (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * this.getImageScale(Images.flagRectSmall))
            + CFG.PADD
            + iTranslateX,
         this.getPosY2() + CFG.PADD * 2 + (CFG.TEXT_HEIGHT_DEFAULT - CFG.TEXT_HEIGHT_DEFAULT) / 2 + iTranslateY,
         new Color(CFG.COLOR_NEUTRAL2.r, CFG.COLOR_NEUTRAL2.g, CFG.COLOR_NEUTRAL2.b, 1.0F * tAlpha)
      );
      Renderer.drawText(
         oSB,
         CFG.FONT_BOLD_SMALL,
         this.sDate,
         this.getPosX2() + this.getWidth2() / 2 - this.iDateWidth / 2 + iTranslateX,
         this.getPosY2() + this.getHeight2() / 2 + CFG.PADD + (CFG.TEXT_HEIGHT_DEFAULT - CFG.TEXT_HEIGHT_DEFAULT) / 2 + iTranslateY,
         new Color(CFG.COLOR_NEUTRAL.r, CFG.COLOR_NEUTRAL.g, CFG.COLOR_NEUTRAL.b, CFG.COLOR_TEXT_NUM_OF_PROVINCES.a * tAlpha)
      );
      CFG.setRenderO(true);
      if (System.currentTimeMillis() > this.lTime + this.TIME_IN_VIEW) {
         this.setVisibleM(false);
      }
   }

   private final float getImageScale(int nImageID) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight() < 1.0F
         ? (float)CFG.TEXT_HEIGHT_DEFAULT / IMGManager.getIMG(nImageID).getHeight()
         : 1.0F;
   }

   private final float getAlpha() {
      return System.currentTimeMillis() > this.lTime + this.TIME_IN_VIEW - this.TIME_IN_VIEW_HIDE_ANIMATION
         ? Math.max(
            0.0F,
            1.0F - (float)(System.currentTimeMillis() - (this.lTime + this.TIME_IN_VIEW - this.TIME_IN_VIEW_HIDE_ANIMATION)) / this.TIME_IN_VIEW_HIDE_ANIMATION
         )
         : 1.0F;
   }
}
