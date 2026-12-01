package age.of.civilizations2.jakowski.lukasz.Menus.Civilization;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Build.Button_Build_TransferControl;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Button_Diplomacy_CallAllies;
import age.of.civilizations2.jakowski.lukasz.Button.Flag.Button_Flag_JustFrame;
import age.of.civilizations2.jakowski.lukasz.Button.Flag.Button_InGameAction;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Decisions.TransferControl;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Messages.Diplomacy.Menu_InGame_Message_Alliance;
import age.of.civilizations2.jakowski.lukasz.Menus.Relations.Actions.Menu_InGameOfferAlliance;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScale;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_TransferControl extends Menu {
   private int iProvinceID = -1;

   public Menu_InGame_TransferControl() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
      int tY = CFG.PADD;
      menuElements.add(new Button_Flag_JustFrame(CFG.PADD, tY, true));
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      int tempMenuPosY = IMGManager.getIMG(Images.topBar).getHeight() + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 5;
      this.initMenu(
         new TitleM(CFG.lang.get("TransferControl"), CFG.BUTTON_H * 3 / 5, true, true),
         CFG.GAMEWIDTH / 2 - tempWidth / 2,
         tempMenuPosY,
         tempWidth,
         menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD + tempMenuPosY
               > CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2
            ? Math.max(CFG.GAMEHEIGHT - CFG.BUTTON_H - CFG.PADD * 2 - tempMenuPosY, (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 2) * 6)
            : menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD,
         menuElements,
         false,
         true
      );
      this.updateLang();
   }

   public Menu_InGame_TransferControl(int nProvinceID) {
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.iProvinceID = nProvinceID;
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
      int tY = 0;
      menuElements.add(
         new Button_Build_TransferControl(
            CFG.lang.get("TransferControlOverProvince"),
            CFG.core.getProv(this.iProvinceID).getName().length() > 0 ? CFG.core.getProv(this.iProvinceID).getName() : CFG.lang.get("Province"),
            Images.transferControl,
            0,
            GameValues.gvDipTransferControl.COST_TRANSFER_CONTROL_DIPLOMACY_POINTS,
            0,
            tY,
            CFG.BUTTON_W * 2
         ) {
            @Override
            public int getWidthE() {
               return Menu_InGame_TransferControl.this.getElementW() * 2;
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      boolean canSend = false;
      List<Integer> alliesToTransfer = new ArrayList<>();
      int tWarID = CFG.core.getWarID(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getProv(this.iProvinceID).getTrueOwnerOfProv());
      if (tWarID >= 0) {
         if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance() > 0) {
            for (int i = 0;
               i < CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance()).getCivilizationsSize();
               i++
            ) {
               if (CFG.core
                        .getCiv(CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance()).getCivilization(i))
                        .getNumOfProvs()
                     > 0
                  && CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance()).getCivilization(i)
                     != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                  && (
                     CFG.core
                           .getWar(tWarID)
                           .getIsInDefenders(
                              CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance()).getCivilization(i)
                           )
                        || CFG.core
                           .getWar(tWarID)
                           .getIsAggressor(
                              CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance()).getCivilization(i)
                           )
                  )) {
                  alliesToTransfer.add(
                     CFG.core.getAlliance(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getAlliance()).getCivilization(i)
                  );
               }
            }
         }

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (i != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
               && (
                  CFG.core.getCiv(i).getPuppetOfCiv() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                     || CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getPuppetOfCiv() == i
               )
               && CFG.core.getCiv(i).getNumOfProvs() > 0
               && (CFG.core.getWar(tWarID).getIsInDefenders(i) || CFG.core.getWar(tWarID).getIsAggressor(i))) {
               boolean wasAdded = false;

               for (int j = 0; j < alliesToTransfer.size(); j++) {
                  if (alliesToTransfer.get(j) == i) {
                     wasAdded = true;
                     break;
                  }
               }

               if (!wasAdded) {
                  alliesToTransfer.add(i);
               }
            }
         }

         if (alliesToTransfer.size() == 0) {
            menuElements.add(new TextScale(CFG.lang.get("NoAllies"), -1, 2, tY, tempWidth - 4, CFG.BUTTON_H * 3 / 4, 0.75F) {
               @Override
               public int getWidthE() {
                  return Menu_InGame_TransferControl.this.getElementW() * 2;
               }
            });
            menuElements.get(menuElements.size() - 1).setClickable(false);
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
            canSend = false;
         } else {
            for (int i = 0; i < alliesToTransfer.size(); i++) {
               menuElements.add(
                  new Button_Diplomacy_CallAllies(i, alliesToTransfer.get(i), CFG.core.getProv(this.iProvinceID).getTrueOwnerOfProv(), 2, tY, CFG.BUTTON_W * 2) {
                     @Override
                     public int getWidthE() {
                        return Menu_InGame_TransferControl.this.getElementW() * 2;
                     }

                     @Override
                     public void buildElemHover() {
                        this.menuElemHover = null;
                     }
                  }
               );
               tY += menuElements.get(menuElements.size() - 1).getHeightE();
            }

            canSend = true;
         }
      } else if (!CFG.core.getCivsAreAllied(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.core.getProv(this.iProvinceID).getTrueOwnerOfProv())) {
         menuElements.add(
            new Button_Diplomacy_CallAllies(
               0, CFG.core.getProv(this.iProvinceID).getTrueOwnerOfProv(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), 2, tY, CFG.BUTTON_W * 2
            ) {
               @Override
               public int getWidthE() {
                  return Menu_InGame_TransferControl.this.getElementW() * 2;
               }

               @Override
               public void buildElemHover() {
                  this.menuElemHover = null;
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE();
         canSend = true;
      } else {
         menuElements.add(new TextScale(CFG.lang.get("NoAllies"), -1, 2, tY, tempWidth - 4, CFG.BUTTON_H * 3 / 4, 0.75F) {
            @Override
            public int getWidthE() {
               return Menu_InGame_TransferControl.this.getElementW() * 2;
            }

            @Override
            public void buildElemHover() {
               this.menuElemHover = null;
            }
         });
         menuElements.get(menuElements.size() - 1).setClickable(false);
         tY += menuElements.get(menuElements.size() - 1).getHeightE();
         canSend = false;
      }

      tY += CFG.PADD;
      menuElements.add(new Button_InGameAction(CFG.lang.get("Cancel"), -1, 2 + CFG.PADD, tY, CFG.BUTTON_W, true) {
         @Override
         public int getWidthE() {
            return Menu_InGame_TransferControl.this.getElementW() - CFG.PADD - CFG.PADD / 2;
         }
      });
      menuElements.add(
         new Button_InGameAction(CFG.lang.get("Confirm"), -1, 2, tY, CFG.BUTTON_W, canSend) {
            @Override
            public int getPosXE() {
               return Menu_InGame_TransferControl.this.getElementW() + CFG.PADD / 2;
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_TransferControl.this.getElementW() - CFG.PADD - CFG.PADD / 2;
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("TransferControlOverProvince"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getProv(Menu_InGame_TransferControl.this.iProvinceID).getCivId(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("DiplomacyPoints") + ": ", CFG.COLOR_HOVER_TITLE));
               nData.add(
                  new ME_Hover_2Type_Text("-" + GameValues.gvDipTransferControl.COST_TRANSFER_CONTROL_DIPLOMACY_POINTS / 10.0F, CFG.COLOR_DIPLOMACY_POINTS)
               );
               nData.add(new ME_Hover_2Type_Image(Images.topDiplomacyPoints, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
               Renderer.drawText(
                  oSB,
                  this.fontID,
                  this.getTextE(),
                  this.getPosXE() + this.getWidthE() / 2 - this.getTextWidthU() / 2 + iTranslateX,
                  this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
                  this.getColorE(isActive)
               );
            }

            @Override
            public boolean getIsClickable() {
               return CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getDiploPoints()
                     >= GameValues.gvDipTransferControl.COST_TRANSFER_CONTROL_DIPLOMACY_POINTS
                  && super.getIsClickable();
            }

            @Override
            public int getSFXElem() {
               return SFXManager.getSend();
            }
         }
      );
      int tempMenuPosY = IMGManager.getIMG(Images.topBar).getHeight() + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 4;
      this.initMenu(
         new TitleM_TextSmall(CFG.lang.get("TransferControl"), CFG.BUTTON_H * 3 / 4, true, true) {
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
               oSB.setColor(new Color(0.09803922F, 0.27450982F, 0.5686275F, 0.165F));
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
               oSB.setColor(new Color(0.09803922F, 0.27450982F, 0.5686275F, 0.375F));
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
               CFG.core
                  .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                  .getFlagC()
                  .drawO(
                     oSB,
                     Menu_InGame_TransferControl.this.getPosX() + CFG.PADD * 2 + iTranslateX,
                     Menu_InGame_TransferControl.this.getPosY()
                        - this.getHeightT() / 2
                        - CFG.CIV_FLAG_HEIGHT / 2
                        - CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getFlagC().getHeight(),
                     CFG.CIV_FLAG_WIDTH,
                     CFG.CIV_FLAG_HEIGHT
                  );
               IMGManager.getIMG(Images.flagRectSmall)
                  .drawO(
                     oSB,
                     Menu_InGame_TransferControl.this.getPosX() + CFG.PADD * 2 + iTranslateX,
                     Menu_InGame_TransferControl.this.getPosY() - this.getHeightT() / 2 - CFG.CIV_FLAG_HEIGHT / 2
                  );
               int imgID = Images.transferControl;
               IMGManager.getIMG(imgID)
                  .drawO(
                     oSB,
                     nPosX + (nWidth - (this.getTextWidth() + IMGManager.getIMG(imgID).getWidth() + CFG.PADD)) / 2 + iTranslateX,
                     Menu_InGame_TransferControl.this.getPosY() - this.getHeightT() / 2 - IMGManager.getIMG(imgID).getHeight() / 2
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

   @Override
   public final void actionEL(int iID) {
      if (iID == 0) {
         CFG.core.setActiveProvID(this.iProvinceID);
         CFG.map.getMpC().centerToProvID(CFG.core.getActiveProvID());
      } else {
         if (iID == this.getMenuElemsSize() - 1) {
            int toCivID = -1;

            for (int i = 1; i < this.getMenuElemsSize() - 2; i++) {
               if (this.getMenuElem(i).getCurr() > 0 && this.getMenuElem(i).getCheckboxSt()) {
                  toCivID = this.getMenuElem(i).getCurr();
                  break;
               }
            }

            if (toCivID > 0) {
               TransferControl.sendTransferControl(toCivID, CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), this.iProvinceID);
               CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               CFG.toastM.addM(CFG.lang.get("Sent") + "!", CFG.COLOR_POSITIVE);
               CFG.toastM.setTimeInView(3500);
               this.setVisibleM(false);
            } else {
               CFG.toastM.addM(CFG.lang.get("SelectCivilization"), CFG.COLOR_NEGATIVE_2);
               CFG.toastM.setTimeInView(3500);
            }

            return;
         }

         if (iID == this.getMenuElemsSize() - 2) {
            this.setVisibleM(false);
            return;
         }

         for (int i = 1; i < this.getMenuElemsSize(); i++) {
            this.getMenuElem(i).setCheckboxSt(false);
         }

         this.getMenuElem(iID).setCheckboxSt(true);
      }
   }

   public final int getW() {
      return this.getWidthM() - 4;
   }

   public final int getElementW() {
      return this.getW() / 2;
   }

   @Override
   public void setVisibleM(boolean visible) {
      super.setVisibleM(visible);
      if (!visible) {
         for (int i = 0; i < this.getMenuElemsSize(); i++) {
            this.getMenuElem(i).setVisibleE(false);
         }
      }
   }
}
