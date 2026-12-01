package age.of.civilizations2.jakowski.lukasz.Menus.Build;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilization;
import age.of.civilizations2.jakowski.lukasz.Colors;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.NationalBank;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Flag.Button_InGameAction;
import age.of.civilizations2.jakowski.lukasz.Button2.Button_NationalBank;
import age.of.civilizations2.jakowski.lukasz.Button2.Text_Desc;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_TextDesc;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Messages.Diplomacy.Menu_InGame_Message_Alliance;
import age.of.civilizations2.jakowski.lukasz.Menus.Relations.Actions.Menu_InGameOfferAlliance;
import age.of.civilizations2.jakowski.lukasz.Sliders.InGame.Slider_InGame_Gold;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextBuildTitle;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScale;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_NationalBank extends Menu {
   public final int getElementW2() {
      return this.getWidthM();
   }

   public Menu_InGame_NationalBank(int civID) {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
      int tY = 0;
      menuElements.add(new Button_NationalBank(0, tY, tempWidth, CFG.BUTTON_H, 0, civID) {});
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      menuElements.add(new Text_Desc(CFG.lang.get("ReservesAreProtectedFromInflation"), CFG.PADD, tY, tempWidth - CFG.PADD * 2) {
         @Override
         protected Color getColor(boolean isActive) {
            return Colors.getColorButtonHover2(isActive, this.getIsHovered());
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_NationalBank.this.getElementW2() - CFG.PADD * 2;
         }
      });
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      menuElements.add(
         new TextBuildTitle(CFG.lang.get("DepositFundsIntoTheNationalBank"), -1, 0, tY, tempWidth, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_TEXT_GRAY_NS_HOVER
                  : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS : Color.WHITE) : new Color(0.78F, 0.78F, 0.78F, 0.7F));
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_NationalBank.this.getWidthM();
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      if (CFG.core.getCiv(civID).getGold() > 0L) {
         menuElements.add(
            new Slider_InGame_Gold(
               CFG.lang.get("DepositAmount"),
               CFG.PADD * 2,
               menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD,
               tempWidth - CFG.PADD * 3 - CFG.BUTTON_W,
               CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2 + CFG.PADD * 4,
               0,
               CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold() > 2147483647L
                  ? Integer.MAX_VALUE
                  : (int)CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getGold(),
               0,
               0.65F
            ) {
               @Override
               public int getWidthE() {
                  return Menu_InGame_NationalBank.this.getElementW() * 2 - CFG.PADD * 4;
               }

               @Override
               public int getSliderHeight() {
                  return CFG.PADD * 2;
               }

               @Override
               public Color getColorLEFT() {
                  return new Color(CFG.COLOR_GOLD.r, CFG.COLOR_GOLD.g, CFG.COLOR_GOLD.b, 0.65F);
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
         menuElements.add(
            new Button_InGameAction(CFG.lang.get("DepositToReserves"), -1, 2 + CFG.PADD, tY, CFG.BUTTON_W, true) {
               @Override
               public int getWidthE() {
                  return Menu_InGame_NationalBank.this.getElementW() * 2 - CFG.PADD * 2;
               }

               @Override
               public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
                  IMGManager.getIMG(Images.bank)
                     .drawO(
                        oSB,
                        this.getPosXE()
                           + this.getWidthE() / 2
                           - (this.getTextWidthU() + IMGManager.getIMG(Images.bank).getWidth() + CFG.PADD) / 2
                           + iTranslateX,
                        this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.bank).getHeight() / 2 + iTranslateY
                     );
                  Renderer.drawText(
                     oSB,
                     this.fontID,
                     this.getTextE(),
                     this.getPosXE()
                        + (
                           this.getTextPosElem() < 0
                              ? this.getWidthE() / 2
                                 - (this.getTextWidthU() + IMGManager.getIMG(Images.bank).getWidth() + CFG.PADD) / 2
                                 + IMGManager.getIMG(Images.bank).getWidth()
                                 + CFG.PADD
                              : this.getTextPosElem()
                        )
                        + iTranslateX,
                     this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
                     this.getColorE(isActive)
                  );
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("DepositFundsIntoTheNationalBank")));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.bank));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Space());
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("NationalBankReserves") + ": "));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nationalBankReserves),
                        CFG.COLOR_GOLD
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Space());
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_TextDesc(CFG.lang.get("DepositDesc")));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }

               @Override
               public void actionElem(int iID) {
                  int amount = Math.max(0, Menu_InGame_NationalBank.this.getMenuElem(iID - 1).getCurr());
                  if (amount > 0) {
                     Civilization civ = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                     int limit = NationalBank.getReserveLimit(civ.getCivId());
                     long current = civ.civGD.nationalBankReserves;
                     long spaceLeft = Math.max(0L, limit - current);
                     long toDeposit = Math.min(amount, spaceLeft);
                     if (toDeposit > 0L) {
                        civ.setGold(civ.getGold() - toDeposit);
                        civ.civGD.nationalBankReserves += toDeposit;
                        CFG.menus
                           .rebuildMenu_InGame_Infobox(
                              CFG.lang.get("FundsDeposited") + ": " + CFG.getNumberWthSpaces("" + toDeposit),
                              GameCalendar.getCurrDate(),
                              Images.infoDiplomacy,
                              CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                           );
                        CFG.toastM.addM(CFG.lang.get("FundsDeposited") + ": " + CFG.getNumberWthSpaces("" + toDeposit), CFG.COLOR_POSITIVE);
                        CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                        CFG.menus.rebuildInGame_NationalBank(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                        Menu_InGameOfferAlliance.lTime = 0L;
                     }
                  } else {
                     CFG.toastM
                        .addM(
                           CFG.lang.get("NationalBankReserves")
                              + ": "
                              + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nationalBankReserves)
                              + " / "
                              + CFG.getNumberWthSpaces("" + NationalBank.getReserveLimit(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())),
                           CFG.COLOR_NEGATIVE_2
                        );
                  }
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      } else {
         menuElements.add(new TextScale(CFG.lang.get("NoGoldInTheTreasury"), -1, 2, tY, tempWidth - 4, CFG.BUTTON_H * 3 / 4, 0.75F) {
            @Override
            public int getWidthE() {
               return Menu_InGame_NationalBank.this.getElementW() * 2;
            }
         });
         tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      }

      menuElements.add(
         new TextBuildTitle(
            CFG.lang.get("WithdrawFundsBackToTheTreasury")
               + " ["
               + CFG.lang.get("Available")
               + ": "
               + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nationalBankReserves)
               + "]",
            -1,
            0,
            tY,
            tempWidth,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4
         ) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_TEXT_GRAY_NS_HOVER
                  : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS : Color.WHITE) : new Color(0.78F, 0.78F, 0.78F, 0.7F));
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_NationalBank.this.getWidthM();
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      menuElements.add(
         new Slider_InGame_Gold(
            CFG.lang.get("WithdrawalAmount"),
            CFG.PADD * 2,
            menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD,
            tempWidth - CFG.PADD * 3 - CFG.BUTTON_W,
            CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2 + CFG.PADD * 4,
            0,
            CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nationalBankReserves > 2147483647L
               ? Integer.MAX_VALUE
               : (int)CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nationalBankReserves,
            0,
            0.65F
         ) {
            @Override
            public int getWidthE() {
               return Menu_InGame_NationalBank.this.getElementW() * 2 - CFG.PADD * 4;
            }

            @Override
            public int getSliderHeight() {
               return CFG.PADD * 2;
            }

            @Override
            public Color getColorLEFT() {
               return new Color(CFG.COLOR_POSITIVE.r, CFG.COLOR_POSITIVE.g, CFG.COLOR_POSITIVE.b, 0.65F);
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      menuElements.add(
         new Button_InGameAction(CFG.lang.get("WithdrawFromReserves"), -1, 2 + CFG.PADD, tY, CFG.BUTTON_W, true) {
            @Override
            public int getWidthE() {
               return Menu_InGame_NationalBank.this.getElementW() * 2 - CFG.PADD * 2;
            }

            @Override
            public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
               IMGManager.getIMG(Images.bank)
                  .drawO(
                     oSB,
                     this.getPosXE() + this.getWidthE() / 2 - (this.getTextWidthU() + IMGManager.getIMG(Images.bank).getWidth() + CFG.PADD) / 2 + iTranslateX,
                     this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.bank).getHeight() / 2 + iTranslateY
                  );
               Renderer.drawText(
                  oSB,
                  this.fontID,
                  this.getTextE(),
                  this.getPosXE()
                     + (
                        this.getTextPosElem() < 0
                           ? this.getWidthE() / 2
                              - (this.getTextWidthU() + IMGManager.getIMG(Images.bank).getWidth() + CFG.PADD) / 2
                              + IMGManager.getIMG(Images.bank).getWidth()
                              + CFG.PADD
                           : this.getTextPosElem()
                     )
                     + iTranslateX,
                  this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
                  this.getColorE(isActive)
               );
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 0, CFG.PADD));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("WithdrawFundsBackToTheTreasury")));
               nData.add(new ME_Hover_2Type_Image_Big(Images.bank));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("NationalBankReserves") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).civGD.nationalBankReserves),
                     CFG.COLOR_GOLD
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_TextDesc(CFG.lang.get("WithdrawDesc")));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void actionElem(int iID) {
               int amount = Math.max(0, Menu_InGame_NationalBank.this.getMenuElem(iID - 1).getCurr());
               if (amount > 0) {
                  Civilization civ = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                  long current = civ.civGD.nationalBankReserves;
                  long toWithdraw = Math.min(amount, current);
                  if (toWithdraw > 0L) {
                     civ.civGD.nationalBankReserves -= toWithdraw;
                     civ.setGold(civ.getGold() + toWithdraw);
                     CFG.menus
                        .rebuildMenu_InGame_Infobox(
                           CFG.lang.get("FundsWithdrawn") + ": " + CFG.getNumberWthSpaces("" + toWithdraw),
                           GameCalendar.getCurrDate(),
                           Images.infoDiplomacy,
                           CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                        );
                     CFG.toastM.addM(CFG.lang.get("FundsWithdrawn") + ": " + CFG.getNumberWthSpaces("" + toWithdraw), CFG.COLOR_POSITIVE);
                     CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                     CFG.menus.rebuildInGame_NationalBank(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                     Menu_InGameOfferAlliance.lTime = 0L;
                  }
               }
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      menuElements.add(new Text_Desc(CFG.lang.get("NationalBankDesc4"), CFG.PADD, tY, tempWidth - CFG.PADD * 2) {
         @Override
         protected Color getColor(boolean isActive) {
            return Colors.getColorButtonHover2(isActive, this.getIsHovered());
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_NationalBank.this.getElementW2() - CFG.PADD * 2;
         }
      });
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      int tempMenuPosY = IMGManager.getIMG(Images.topBar).getHeight() + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 4;
      this.initMenu(
         new TitleM_TextSmall(
            CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivName() + ": " + CFG.lang.get("NationalBank"),
            CFG.BUTTON_H * 3 / 4,
            true,
            true
         ) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.dialog_title)
                  .draw2O(
                     oSB,
                     nPosX - 2 - Core.PADDING + iTranslateX,
                     nPosY - this.getHeightT() - IMGManager.getIMG(Images.dialog_title).getHeight() - Core.PADDING,
                     nWidth + Core.PADDING * 2 + 4 - IMGManager.getIMG(Images.dialog_title).getWidth(),
                     this.getHeightT() + Core.PADDING
                  );
               IMGManager.getIMG(Images.dialog_title)
                  .draw2O(
                     oSB,
                     nPosX + nWidth + Core.PADDING + 2 - IMGManager.getIMG(Images.dialog_title).getWidth() + iTranslateX,
                     nPosY - this.getHeightT() - Core.PADDING - IMGManager.getIMG(Images.dialog_title).getHeight(),
                     IMGManager.getIMG(Images.dialog_title).getWidth(),
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(new Color(0.87058824F, 0.7647059F, 0.33333334F, 0.165F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() + 2 - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     nWidth,
                     this.getHeightT() - 2,
                     false,
                     true
                  );
               oSB.setColor(new Color(0.87058824F, 0.7647059F, 0.33333334F, 0.375F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     nPosX + iTranslateX,
                     nPosY - this.getHeightT() * 2 / 3 - IMGManager.getIMG(Images.gradient).getHeight(),
                     nWidth,
                     this.getHeightT() * 2 / 3,
                     false,
                     true
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(oSB, nPosX + iTranslateX, nPosY - CFG.PADD - IMGManager.getIMG(Images.gradient).getHeight(), nWidth, CFG.PADD, false, true);
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.pix255).drawO(oSB, nPosX + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.pix255).getHeight(), nWidth, 1);
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
               IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX + iTranslateX, nPosY - 2 - IMGManager.getIMG(Images.line32Off1).getHeight(), nWidth, 1);
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F));
               IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), nWidth, 1);
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.45F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(oSB, nPosX + iTranslateX, nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(), nWidth / 2, 1);
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     nPosX + nWidth - nWidth / 2 + iTranslateX,
                     nPosY - 1 - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     nWidth / 2,
                     1,
                     true,
                     false
                  );
               oSB.setColor(Color.WHITE);
               Core.drawFlagRect(
                  oSB,
                  Menu_InGame_NationalBank.this.getPosX() + CFG.PADD * 2 + iTranslateX,
                  Menu_InGame_NationalBank.this.getPosY() - this.getHeightT() / 2 - IMGManager.getIMG(Images.flagRect2).getHeight() / 2,
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
               );
               int imgID = Images.bank;
               IMGManager.getIMG(imgID)
                  .drawO(
                     oSB,
                     nPosX + (nWidth - (this.getTextWidth() + IMGManager.getIMG(imgID).getWidth() + CFG.PADD)) / 2 + iTranslateX,
                     Menu_InGame_NationalBank.this.getPosY() - this.getHeightT() / 2 - IMGManager.getIMG(imgID).getHeight() / 2
                  );
               Renderer.drawText(
                  oSB,
                  CFG.FONT_BOLD_SMALL,
                  this.getText(),
                  nPosX
                     + (nWidth - (this.getTextWidth() + IMGManager.getIMG(imgID).getWidth() + CFG.PADD)) / 2
                     + IMGManager.getIMG(imgID).getWidth()
                     + CFG.PADD
                     + iTranslateX,
                  2 + nPosY - this.getHeightT() + (this.getHeightT() - this.getTextHeight()) / 2,
                  Color.WHITE
               );
            }
         },
         CFG.GAMEWIDTH / 2 - tempWidth / 2,
         tempMenuPosY,
         tempWidth,
         menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD + tempMenuPosY
               > CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2
            ? Math.max(CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2 - tempMenuPosY, (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2) * 6)
            : menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD,
         menuElements,
         true,
         true
      );
      this.updateLang();
      Menu_InGameOfferAlliance.lTime = System.currentTimeMillis();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (Menu_InGameOfferAlliance.lTime + Menu_InGame_Message_Alliance.ANIMATION_TIME >= System.currentTimeMillis()) {
         Rectangle clipBounds = new Rectangle(
            this.getPosX() - 2 - Core.PADDING,
            CFG.GAMEHEIGHT - this.getPosY(),
            this.getWidthM() + 4 + Core.PADDING * 2,
            -(
               (int)(
                  (this.getHeightM() + CFG.PADD)
                     * ((float)(System.currentTimeMillis() - Menu_InGameOfferAlliance.lTime) / Menu_InGame_Message_Alliance.ANIMATION_TIME)
               )
            )
         );
         oSB.flush();
         ScissorStack.pushScissors(clipBounds);
         oSB.setColor(Color.WHITE);
         IMGManager.getIMG(Images.gameTopEdge)
            .draw2O(
               oSB,
               this.getPosX() - 2 - Core.PADDING + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
               this.getWidthM() + Core.PADDING * 2 - IMGManager.getIMG(Images.gameTopEdge).getWidth() + 4,
               this.getHeightM() + CFG.PADD + Core.PADDING,
               false,
               true
            );
         IMGManager.getIMG(Images.gameTopEdge)
            .draw2O(
               oSB,
               this.getPosX() + 2 + Core.PADDING + this.getWidthM() - IMGManager.getIMG(Images.gameTopEdge).getWidth() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
               IMGManager.getIMG(Images.gameTopEdge).getWidth(),
               this.getHeightM() + CFG.PADD + Core.PADDING,
               true,
               true
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosX() + 2 + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthM() - 4,
               this.getHeightM() / 4
            );
         IMGManager.getIMG(Images.pix255)
            .drawO(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, this.getWidthM() - 4, 1);
         oSB.setColor(Color.WHITE);
         this.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
         oSB.setColor(Color.WHITE);
         CFG.setRenderO(true);
         this.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      } else {
         oSB.setColor(Color.WHITE);
         IMGManager.getIMG(Images.gameTopEdge)
            .draw2O(
               oSB,
               this.getPosX() - 2 - Core.PADDING + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
               this.getWidthM() + Core.PADDING * 2 - IMGManager.getIMG(Images.gameTopEdge).getWidth() + 4,
               this.getHeightM() + CFG.PADD + Core.PADDING,
               false,
               true
            );
         IMGManager.getIMG(Images.gameTopEdge)
            .draw2O(
               oSB,
               this.getPosX() + 2 + Core.PADDING + this.getWidthM() - IMGManager.getIMG(Images.gameTopEdge).getWidth() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gameTopEdge).getHeight() + iTranslateY,
               IMGManager.getIMG(Images.gameTopEdge).getWidth(),
               this.getHeightM() + CFG.PADD + Core.PADDING,
               true,
               true
            );
         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
         IMGManager.getIMG(Images.gradient)
            .drawO(
               oSB,
               this.getPosX() + 2 + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY,
               this.getWidthM() - 4,
               this.getHeightM() / 4
            );
         IMGManager.getIMG(Images.pix255)
            .drawO(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY, this.getWidthM() - 4, 1);
         oSB.setColor(Color.WHITE);
         this.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
         this.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
         oSB.setColor(Color.WHITE);
         this.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   public final int getW() {
      return this.getWidthM() - 4;
   }

   public final int getElementW() {
      return this.getW() / 2;
   }
}
