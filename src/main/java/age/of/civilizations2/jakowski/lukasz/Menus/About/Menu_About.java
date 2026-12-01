package age.of.civilizations2.jakowski.lukasz.Menus.About;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.Button_Transparent;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Color;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScale;
import age.of.civilizations2.jakowski.lukasz.Z_Other.DialogType;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_About extends Menu {
   public boolean flagsE = false;
   public List<Menu_About.FSF> sF = new ArrayList<>();

   public Menu_About() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tY = CFG.BUTTON_W / 2;
      menuElements.add(
         new TextScale("Age of History 2: Definitive Edition", 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 1.0F) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void actionElem(int iID) {
               Menu_About.this.flagsE = !Menu_About.this.flagsE;
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text("www.AgeofCivilizationsGame.com", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
               if (isActive) {
                  oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.85F));
               } else if (this.getIsHovered()) {
                  oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.925F));
               }

               IMGManager.getIMG(Images.gameLogo).drawO(oSB, this.getPosXE() + iTranslateX, this.getPosY() + iTranslateY);
               oSB.setColor(Color.WHITE);
            }

            @Override
            public int getWidthE() {
               return IMGManager.getIMG(Images.gameLogo).getWidth();
            }

            @Override
            public int getHeightE() {
               return IMGManager.getIMG(Images.gameLogo).getHeight();
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      menuElements.add(
         new TextScale("Age of History 2: Definitive Edition", 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.9F) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void actionElem(int iID) {
               CFG.GO_TO_LINK = "http://www.AgeofCivilizationsGame.com";
               CFG.setDialogType(DialogType.GO_TO_LINK);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text("www.AgeofCivilizationsGame.com", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      tY += CFG.BUTTON_H / 4;
      menuElements.add(
         new TextScale("Programmer and Designer", 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 1.0F) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text("Developer", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void actionElem(int iID) {
               CFG.GO_TO_LINK = "http://www.LukaszJakowski.pl";
               CFG.setDialogType(DialogType.GO_TO_LINK);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      menuElements.add(
         new TextScale(CFG.gLI(), 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.9F) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text(CFG.gLI(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text("One man army"));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text("www.LukaszJakowski.pl", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Contact") + ": jakowskidev@gmail.com", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void actionElem(int iID) {
               CFG.GO_TO_LINK = "http://www.LukaszJakowski.pl";
               CFG.setDialogType(DialogType.GO_TO_LINK);
            }

            @Override
            public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
               super.drawE(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
               float fScale = CFG.TEXT_HEIGHT_DEFAULT * 0.9F / IMGManager.getIMG(Images.flagRectSmall).getHeight();
               oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
               IMGManager.getIMG(Images.pix255)
                  .drawO(
                     oSB,
                     this.getPosXE() + (int)(this.getTextWidthU() * 0.9F) + CFG.PADD + iTranslateX,
                     this.getPosY()
                        + 1
                        + (int)(this.getHeightE() / 2.0F - CFG.TEXT_HEIGHT_DEFAULT * 0.9F / 2.0F)
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        + iTranslateY,
                     (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * fScale),
                     (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * fScale)
                  );
               oSB.setColor(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F));
               IMGManager.getIMG(Images.pix255)
                  .drawO(
                     oSB,
                     this.getPosXE() + (int)(this.getTextWidthU() * 0.9F) + CFG.PADD + iTranslateX,
                     this.getPosY()
                        + 1
                        + (int)(this.getHeightE() / 2.0F - CFG.TEXT_HEIGHT_DEFAULT * 0.9F / 2.0F)
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        + (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * fScale) / 2
                        + iTranslateY,
                     (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * fScale),
                     (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * fScale)
                        - (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * fScale) / 2
                  );
               oSB.setColor(Color.WHITE);
               IMGManager.getIMG(Images.flagRectSmall)
                  .drawO(
                     oSB,
                     this.getPosXE() + (int)(this.getTextWidthU() * 0.9F) + CFG.PADD + iTranslateX,
                     this.getPosY()
                        + 1
                        + (int)(this.getHeightE() / 2.0F - CFG.TEXT_HEIGHT_DEFAULT * 0.9F / 2.0F)
                        - IMGManager.getIMG(Images.flagRectSmall).getHeight()
                        + iTranslateY,
                     (int)(IMGManager.getIMG(Images.flagRectSmall).getWidth() * fScale),
                     (int)(IMGManager.getIMG(Images.flagRectSmall).getHeight() * fScale)
                  );
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      tY += CFG.BUTTON_H / 4;
      menuElements.add(
         new TextScale("Publisher", 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 1.0F) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text(CFG.gLG(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text("Poland"));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text("www.LukaszJakowski.pl", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Contact") + ": jakowskidev@gmail.com", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void actionElem(int iID) {
               CFG.GO_TO_LINK = "http://www.LukaszJakowski.pl";
               CFG.setDialogType(DialogType.GO_TO_LINK);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      menuElements.add(
         new TextScale(CFG.gLG(), 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.9F) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text(CFG.gLG(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text("Poland"));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text("www.LukaszJakowski.pl", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Contact") + ": jakowskidev@gmail.com", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void actionElem(int iID) {
               CFG.GO_TO_LINK = "http://www.LukaszJakowski.pl";
               CFG.setDialogType(DialogType.GO_TO_LINK);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      tY += CFG.BUTTON_H / 4;
      menuElements.add(
         new TextScale(CFG.lang.get("Music"), 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 1.0F) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Music"), CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      menuElements.add(
         new TextScale("Kevin Macleod", 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.9F) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Color(new Color(0.23529412F, 0.23137255F, 0.43137255F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.69803923F, 0.13333334F, 0.20392157F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text("Kevin Macleod", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text("https://www.youtube.com/user/kmmusic", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void actionElem(int iID) {
               CFG.GO_TO_LINK = "https://www.youtube.com/user/kmmusic";
               CFG.setDialogType(DialogType.GO_TO_LINK);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      tY += CFG.BUTTON_H / 4;
      menuElements.add(
         new TextScale(CFG.lang.get("Contact") + ": jakowskidev@gmail.com", 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.9F) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text(CFG.gLI(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Color(new Color(1.0F, 1.0F, 1.0F, 1.0F), 0, 0));
               nData.add(new ME_Hover_2Type_Color(new Color(0.8509804F, 0.11764706F, 0.23921569F, 1.0F), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text("One man army"));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text("www.LukaszJakowski.pl", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Contact") + ": jakowskidev@gmail.com", CFG.COLOR_NEUTRAL));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      tY += CFG.BUTTON_H / 4;
      menuElements.add(
         new TextScale("Special thanks to", 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.8F) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      menuElements.add(
         new TextScale("You!", 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                  : (
                     this.getIsClickable()
                        ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                        : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                  );
            }

            @Override
            public void actionElem(int iID) {
               CFG.showKeyboard(iID);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
      if (GameValues.gvAbout.TITLE != null && GameValues.gvAbout.TITLE.length() > 0) {
         tY += CFG.BUTTON_H / 4;
         menuElements.add(
            new TextScale(GameValues.gvAbout.TITLE, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.8F) {
               @Override
               public Color getColor(boolean isActive) {
                  return isActive
                     ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                     : (
                        this.getIsClickable()
                           ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE)
                           : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                     );
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         if (GameValues.gvAbout.TEXT_1 != null && GameValues.gvAbout.TEXT_1.length() > 0) {
            menuElements.add(
               new TextScale(GameValues.gvAbout.TEXT_1, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
                  @Override
                  public Color getColor(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                              : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                        );
                  }

                  @Override
                  public void actionElem(int iID) {
                     CFG.showKeyboard(iID);
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         }

         if (GameValues.gvAbout.TEXT_2 != null && GameValues.gvAbout.TEXT_2.length() > 0) {
            menuElements.add(
               new TextScale(GameValues.gvAbout.TEXT_2, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
                  @Override
                  public Color getColor(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                              : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                        );
                  }

                  @Override
                  public void actionElem(int iID) {
                     CFG.showKeyboard(iID);
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         }

         if (GameValues.gvAbout.TEXT_3 != null && GameValues.gvAbout.TEXT_3.length() > 0) {
            menuElements.add(
               new TextScale(GameValues.gvAbout.TEXT_3, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
                  @Override
                  public Color getColor(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                              : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                        );
                  }

                  @Override
                  public void actionElem(int iID) {
                     CFG.showKeyboard(iID);
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         }

         if (GameValues.gvAbout.TEXT_4 != null && GameValues.gvAbout.TEXT_4.length() > 0) {
            menuElements.add(
               new TextScale(GameValues.gvAbout.TEXT_4, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
                  @Override
                  public Color getColor(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                              : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                        );
                  }

                  @Override
                  public void actionElem(int iID) {
                     CFG.showKeyboard(iID);
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         }
      }

      if (GameValues.gvAbout.TITLE2 != null && GameValues.gvAbout.TITLE2.length() > 0) {
         tY += CFG.BUTTON_H / 4;
         menuElements.add(
            new TextScale(GameValues.gvAbout.TITLE2, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.8F) {
               @Override
               public Color getColor(boolean isActive) {
                  return isActive
                     ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                     : (
                        this.getIsClickable()
                           ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE)
                           : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                     );
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         if (GameValues.gvAbout.TEXT2_1 != null && GameValues.gvAbout.TEXT2_1.length() > 0) {
            menuElements.add(
               new TextScale(GameValues.gvAbout.TEXT2_1, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
                  @Override
                  public Color getColor(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                              : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                        );
                  }

                  @Override
                  public void actionElem(int iID) {
                     CFG.showKeyboard(iID);
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         }

         if (GameValues.gvAbout.TEXT2_2 != null && GameValues.gvAbout.TEXT2_2.length() > 0) {
            menuElements.add(
               new TextScale(GameValues.gvAbout.TEXT2_2, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
                  @Override
                  public Color getColor(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                              : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                        );
                  }

                  @Override
                  public void actionElem(int iID) {
                     CFG.showKeyboard(iID);
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         }

         if (GameValues.gvAbout.TEXT2_3 != null && GameValues.gvAbout.TEXT2_3.length() > 0) {
            menuElements.add(
               new TextScale(GameValues.gvAbout.TEXT2_3, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
                  @Override
                  public Color getColor(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                              : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                        );
                  }

                  @Override
                  public void actionElem(int iID) {
                     CFG.showKeyboard(iID);
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         }

         if (GameValues.gvAbout.TEXT2_4 != null && GameValues.gvAbout.TEXT2_4.length() > 0) {
            menuElements.add(
               new TextScale(GameValues.gvAbout.TEXT2_4, 0, AoCGame.LEFT + CFG.BUTTON_W / 2, tY, 0.75F) {
                  @Override
                  public Color getColor(boolean isActive) {
                     return isActive
                        ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE
                        : (
                           this.getIsClickable()
                              ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_NEUTRAL)
                              : new Color(0.78F, 0.78F, 0.78F, 0.7F)
                        );
                  }

                  @Override
                  public void actionElem(int iID) {
                     CFG.showKeyboard(iID);
                  }
               }
            );
            tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD * 2;
         }
      }

      menuElements.add(new Button_Transparent(0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD, true) {
         @Override
         public void actionElem(int iID) {
            Menu_About.this.onBackPressed();
         }
      });
      this.initMenu(null, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT - CFG.BUTTON_H, menuElements);
      this.updateLang();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
      IMGManager.getIMG(Images.gradient)
         .drawO(oSB, iTranslateX, iTranslateY - IMGManager.getIMG(Images.gradient).getHeight(), CFG.GAMEWIDTH, CFG.BUTTON_H * 3 / 4);
      oSB.setColor(new Color(0.0123F, 0.0123F, 0.0123F, 0.3F));
      IMGManager.getIMG(Images.patternSquareTiny)
         .drawO(oSB, iTranslateX, iTranslateY - IMGManager.getIMG(Images.patternSquareTiny).getHeight(), CFG.GAMEWIDTH, this.getHeightM(), 0.0F, 0);
      oSB.setColor(Color.WHITE);
      CFG.drawLogo_Square(
         oSB,
         CFG.GAMEWIDTH - (CFG.BUTTON_H * 3 + CFG.PADD * 2) - CFG.BUTTON_W / 2 + iTranslateX,
         CFG.BUTTON_W / 2 + iTranslateY,
         CFG.BUTTON_H * 3 + CFG.PADD * 2
      );
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void endClipM(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      super.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);

      try {
         if (this.flagsE) {
            if (CFG.oR.nextInt(1000) < 347) {
               this.cSF();
            }

            if (!this.sF.isEmpty()) {
               oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.125F));

               for (int i = this.sF.size() - 1; i >= 0; i--) {
                  if (this.sF.get(i).iH > 0) {
                     this.sF.get(i).update(CFG.GAMEWIDTH, CFG.GAMEHEIGHT - CFG.BUTTON_H);
                     CFG.core
                        .getCiv(this.sF.get(i).c)
                        .getFlagC()
                        .draw(oSB, iTranslateX + this.sF.get(i).x, iTranslateY + this.sF.get(i).y, this.sF.get(i).iW, this.sF.get(i).iH);
                     if (this.sF.get(i).iH <= 1) {
                        this.sF.remove(i);
                     }
                  } else {
                     this.sF.remove(i);
                  }
               }
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
         this.sF.clear();
      }

      oSB.setColor(Color.WHITE);
   }

   public void cSF() {
      this.sF.add(new Menu_About.FSF(CFG.oR.nextInt(CFG.GAMEWIDTH - 44), 0, 44, 27));
   }

   @Override
   public final void actionEL(int iID) {
      this.getMenuElem(iID).actionElem(iID);
   }

   @Override
   public final void onBackPressed() {
      CFG.menus.setMenuIDWithoutAnim(View.eMAINMENU);
      CFG.menus.setBackAnimation(true);

      try {
         this.sF.clear();
      } catch (Exception var2) {
      }
   }

   public class FSF {
      int x;
      int y;
      int iW;
      int iH;
      int c = 0;

      public FSF(int x, int y, int iW, int iH) {
         this.x = x;
         this.y = y;
         float s = 0.65F + CFG.oR.nextInt(700) / 1000.0F;
         this.iW = (int)(iW * s);
         this.iH = (int)(iH * s);
         this.c = CFG.oR.nextInt(CFG.core.getCivsSize());
      }

      public void update(int boxWidth, int boxHeight) {
         this.y += 2;
         this.x = this.x + (CFG.oR.nextBoolean() ? 1 : -1);
         if (this.x < 0) {
            this.x = 0;
         }

         if (this.x + this.iW > boxWidth) {
            this.x = boxWidth - this.iW;
         }

         if (this.y + this.iH >= CFG.GAMEHEIGHT - CFG.BUTTON_H) {
            if (this.iH > 0) {
               this.iH -= 2;
            }

            if (this.iW < 80) {
               this.iW++;
            }
         }
      }
   }
}
