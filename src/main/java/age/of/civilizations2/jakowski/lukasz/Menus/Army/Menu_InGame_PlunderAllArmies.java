package age.of.civilizations2.jakowski.lukasz.Menus.Army;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.TouchManager;
import age.of.civilizations2.jakowski.lukasz.AI.AI;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Flag.Button_InGameAction;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.Population.ButtonN_Pop;
import age.of.civilizations2.jakowski.lukasz.Button2.Text_Desc;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Diplomacy.Plunder;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Messages.Diplomacy.Menu_InGame_Message_Alliance;
import age.of.civilizations2.jakowski.lukasz.Menus.Relations.Actions.Menu_InGameOfferAlliance;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_PlunderAllArmies extends Menu {
   public final int getElementW2() {
      return this.getWidthM();
   }

   public Menu_InGame_PlunderAllArmies() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
      int tY = 0;
      int iCivID = CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();
      AI.fFBRA(iCivID);
      menuElements.add(
         new ButtonN_Pop(
            new Color(CFG.core.getCiv(iCivID).getR() / 255.0F, CFG.core.getCiv(iCivID).getG() / 255.0F, CFG.core.getCiv(iCivID).getB() / 255.0F, 1.0F),
            CFG.core.getCiv(iCivID).getCivName(),
            iCivID,
            CFG.lang.get("Army") + ": ",
            CFG.getNumberWthSpaces("" + CFG.core.getCiv(iCivID).getNumberOfUnits()),
            Images.diploArmy,
            CFG.COLOR_TEXT_NUM_OF_PROVINCES,
            0,
            tY,
            tempWidth
         ) {
            @Override
            public void buildElemHover() {
               try {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Flag_Big(this.iCivID, 0, CFG.PADD));
                  nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  if (this.sDeathsTEXT.length() > 0) {
                     nData.add(new ME_Hover_2Type_Text(this.sDeathsTEXT));
                     nData.add(new ME_Hover_2Type_Text(this.sDeaths, CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                     nData.add(new ME_Hover_2Type_Image(Images.diploArmy, CFG.PADD, 0));
                     nElements.add(new MEHover_2E(nData));
                     nData.clear();
                  }

                  this.menuElemHover = new ME_Hover_v2(nElements);
               } catch (Exception e) {
                  this.menuElemHover = null;
               }
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_PlunderAllArmies.this.getElementW2();
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      menuElements.add(new Text_Desc(CFG.lang.get("PlunderSelectedArmiesDesc"), CFG.PADD, tY, tempWidth - CFG.PADD * 2) {
         @Override
         public int getWidthE() {
            return Menu_InGame_PlunderAllArmies.this.getElementW2() - CFG.PADD * 2;
         }
      });
      tY += menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD;
      menuElements.add(new Text_Desc(CFG.lang.get("OnlyOccupiedProvinceCanBePlundered"), CFG.PADD, tY, tempWidth - CFG.PADD * 2) {
         @Override
         public int getWidthE() {
            return Menu_InGame_PlunderAllArmies.this.getElementW2() - CFG.PADD * 2;
         }
      });
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tY += CFG.PADD;
      menuElements.add(new Button_InGameAction(CFG.lang.get("Close"), -1, 2 + CFG.PADD, tY, CFG.BUTTON_W, true) {
         @Override
         public int getWidthE() {
            return Menu_InGame_PlunderAllArmies.this.getElementW() - CFG.PADD - CFG.PADD / 2;
         }
      });
      menuElements.add(
         new Button_InGameAction(CFG.lang.get("Confirm"), -1, 2, tY, CFG.BUTTON_W, true) {
            @Override
            public int getPosXE() {
               return Menu_InGame_PlunderAllArmies.this.getElementW() + CFG.PADD / 2;
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_PlunderAllArmies.this.getElementW() - CFG.PADD - CFG.PADD / 2;
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("PlunderSelectedArmies"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
               nData.add(new ME_Hover_2Type_Image_Big(Images.diploPlunder, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }

            @Override
            public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
               IMGManager.getIMG(Images.diploPlunder)
                  .drawO(
                     oSB,
                     this.getPosXE()
                        + this.getWidthE() / 2
                        - (this.getTextWidthU() + IMGManager.getIMG(Images.diploPlunder).getWidth() + CFG.PADD) / 2
                        + iTranslateX,
                     this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.diploPlunder).getHeight() / 2 + iTranslateY
                  );
               Renderer.drawText(
                  oSB,
                  this.fontID,
                  this.getTextE(),
                  this.getPosXE()
                     + (
                        this.getTextPosElem() < 0
                           ? this.getWidthE() / 2
                              - (this.getTextWidthU() + IMGManager.getIMG(Images.diploPlunder).getWidth() + CFG.PADD) / 2
                              + IMGManager.getIMG(Images.diploPlunder).getWidth()
                              + CFG.PADD
                           : this.getTextPosElem()
                     )
                     + iTranslateX,
                  this.getPosY() + this.getHeightE() / 2 - this.getTextHeight() / 2 + iTranslateY,
                  this.getColorE(isActive)
               );
            }

            @Override
            public int getSFXElem() {
               return SFXManager.SFX_MOVE_ARMY2;
            }
         }
      );
      int tempMenuPosY = IMGManager.getIMG(Images.topBar).getHeight() + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 4;
      this.initMenu(
         new TitleM_TextSmall(CFG.lang.get("PlunderSelectedArmies"), CFG.BUTTON_H * 3 / 4, true, true) {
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
               oSB.setColor(new Color(0.65882355F, 0.41960785F, 0.18431373F, 0.165F));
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
               oSB.setColor(new Color(0.65882355F, 0.41960785F, 0.18431373F, 0.375F));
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
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     nPosY
                        - this.getHeightT()
                        + this.getHeightT() / 2
                        + 1
                        - CFG.CIV_FLAG_HEIGHT / 2
                        - CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getFlagC().getHeight(),
                     CFG.CIV_FLAG_WIDTH,
                     CFG.CIV_FLAG_HEIGHT
                  );
               IMGManager.getIMG(Images.flagRectSmall)
                  .drawO(oSB, nPosX + CFG.PADD * 2 + iTranslateX, nPosY - this.getHeightT() + this.getHeightT() / 2 + 1 - CFG.CIV_FLAG_HEIGHT / 2);
               Renderer.drawText(
                  oSB,
                  CFG.FONT_BOLD_SMALL,
                  this.getText(),
                  nPosX + (nWidth - this.getTextWidth()) / 2 + iTranslateX,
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
      if (iID == this.getMenuElemsSize() - 1) {
         try {
            CFG.core.resetChooseProvinceData();
            CFG.core.resetRegroupArmy_Data();
         } catch (Exception var5) {
         }

         int totalArmy = 0;
         if (TouchManager.lMABX.isEmpty()) {
            if (CFG.core.getActiveProvID() >= 0) {
               totalArmy += CFG.core.getProv(CFG.core.getActiveProvID()).getArmyCivID1(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               Plunder.plunderProvince(
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                  CFG.core.getActiveProvID(),
                  CFG.core.getProv(CFG.core.getActiveProvID()).getArmyCivID1(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
               );
            }
         } else {
            for (int i = TouchManager.lMABX.size() - 1; i >= 0; i--) {
               int prID = TouchManager.lMABX.get(i);
               totalArmy += CFG.core.getProv(prID).getArmyCivID1(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
               Plunder.plunderProvince(
                  CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                  prID,
                  CFG.core.getProv(prID).getArmyCivID1(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
               );
            }

            TouchManager.cMABX();
         }

         CFG.toastM
            .addM(CFG.lang.get("Done") + ": " + CFG.lang.get("PlunderSelectedArmies") + ": " + CFG.getNumberWthSpaces("" + totalArmy), CFG.COLOR_HOVER_TITLE);
         CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         this.setVisibleM(false);
      } else if (iID == this.getMenuElemsSize() - 2) {
         this.setVisibleM(false);
      } else {
         this.getMenuElem(iID).actionElem(iID);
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
