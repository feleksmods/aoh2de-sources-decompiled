package age.of.civilizations2.jakowski.lukasz.Menus.Messages;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Colors;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Message.Button_Diplomacy_Message_Pact;
import age.of.civilizations2.jakowski.lukasz.Button.Flag.Button_InGameAction;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.Opinion.ButtonN_Opinion_2;
import age.of.civilizations2.jakowski.lukasz.Button2.Text_Desc;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextBuildTitle;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Message_SummitInvite extends Menu {
   public final int ANIMATION_TIME = 200;
   public long lTime = 0L;
   private int iOnCivID = -1;
   private int iMessageID = 0;

   public Menu_InGame_Message_SummitInvite(int onCivID, int iMessageID, int iValue) {
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.iOnCivID = onCivID;
      this.iMessageID = iMessageID;
      int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
      int tY = 0;
      menuElements.add(
         new Button_Diplomacy_Message_Pact(
            Images.summit,
            CFG.lang.get("OurCivilizationHasBeenInvitedToADiplomaticSummit"),
            this.iOnCivID,
            CFG.lang.get("TurnsX", iValue),
            2,
            tY,
            CFG.BUTTON_W * 2
         ) {
            @Override
            public int getWidthE() {
               return Menu_InGame_Message_SummitInvite.this.getElementW() * 2;
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      int summitID = -1;

      for (int i = 0; i < CFG.core.diplomaticSummits.size(); i++) {
         if (CFG.core.diplomaticSummits.get(i).civHostID == this.iOnCivID
            && CFG.core.diplomaticSummits.get(i).isInvited(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
            summitID = i;
            break;
         }
      }

      if (summitID >= 0) {
         menuElements.add(
            new TextBuildTitle(
               CFG.lang.get("ListOfInvitedCivilizations") + ": " + CFG.core.diplomaticSummits.get(summitID).invitedCivs.size(),
               -1,
               2,
               tY,
               CFG.BUTTON_W,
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
                  return Menu_InGame_Message_SummitInvite.this.getElementW() * 2;
               }

               @Override
               public void buildElemHover() {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("DiplomaticSummitImprovesRelationsBetweenParticipatingCivilizations")));
                  nData.add(new ME_Hover_2Type_Image(Images.diploRelationsInc, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE();

         for (int i = 0; i < CFG.core.diplomaticSummits.get(summitID).invitedCivs.size(); i++) {
            if (CFG.core.diplomaticSummits.get(summitID).invitedCivs.get(i) == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
               menuElements.add(
                  new ButtonN_Opinion_2(
                     CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                     CFG.core.diplomaticSummits.get(summitID).invitedCivs.get(i),
                     Images.diploMessage,
                     0,
                     0,
                     2,
                     tY,
                     CFG.BUTTON_W * 2,
                     ""
                  ) {
                     @Override
                     public int getWidthE() {
                        return Menu_InGame_Message_SummitInvite.this.getElementW() * 2;
                     }
                  }
               );
            } else {
               menuElements.add(
                  new ButtonN_Opinion_2(
                     CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(),
                     CFG.core.diplomaticSummits.get(summitID).invitedCivs.get(i),
                     Images.diploMessage,
                     0,
                     0,
                     2,
                     tY,
                     CFG.BUTTON_W * 2,
                     ""
                  ) {
                     @Override
                     public int getWidthE() {
                        return Menu_InGame_Message_SummitInvite.this.getElementW() * 2;
                     }
                  }
               );
            }

            menuElements.get(menuElements.size() - 1).setCurr(i % 2);
            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      }

      tY += CFG.PADD;
      menuElements.add(
         new Text_Desc(CFG.lang.get("DiplomaticSummitImprovesRelationsBetweenParticipatingCivilizations"), CFG.PADD, tY, tempWidth - CFG.PADD * 2) {
            @Override
            protected Color getColor(boolean isActive) {
               return Colors.getColorButtonHover2(isActive, this.getIsHovered());
            }

            @Override
            public int getWidthE() {
               return Menu_InGame_Message_SummitInvite.this.getElementW() * 2 - CFG.PADD * 2;
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      tY += CFG.PADD;
      menuElements.add(new Button_InGameAction(CFG.lang.get("DeclineInvitation"), -1, 2 + CFG.PADD, tY, CFG.BUTTON_W, true) {
         @Override
         public int getWidthE() {
            return Menu_InGame_Message_SummitInvite.this.getElementW() - CFG.PADD - CFG.PADD / 2;
         }

         @Override
         public void buildElemHover() {
            List<MEHover_2E> nElements = new ArrayList<>();
            List<ME_Hover_2Type> nData = new ArrayList<>();
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("DeclineInvitation"), CFG.COLOR_NEGATIVE_2));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }
      });
      menuElements.add(new Button_InGameAction(CFG.lang.get("AcceptInvitation"), -1, 2, tY, CFG.BUTTON_W, true) {
         @Override
         public int getPosXE() {
            return Menu_InGame_Message_SummitInvite.this.getElementW() + CFG.PADD / 2;
         }

         @Override
         public int getWidthE() {
            return Menu_InGame_Message_SummitInvite.this.getElementW() - CFG.PADD - CFG.PADD / 2;
         }

         @Override
         public void buildElemHover() {
            List<MEHover_2E> nElements = new ArrayList<>();
            List<ME_Hover_2Type> nData = new ArrayList<>();
            nData.add(new ME_Hover_2Type_Text(CFG.lang.get("AcceptInvitation"), CFG.COLOR_HOVER_TITLE));
            nElements.add(new MEHover_2E(nData));
            nData.clear();
            this.menuElemHover = new ME_Hover_v2(nElements);
         }

         @Override
         public int getSFXElem() {
            return SFXManager.getSend();
         }
      });
      int tempMenuPosY = IMGManager.getIMG(Images.topBar).getHeight() + CFG.PADD * 2 + CFG.BUTTON_H * 3 / 4;
      this.initMenu(
         new TitleM_TextSmall(CFG.lang.get("DiplomaticSummit"), CFG.BUTTON_H * 3 / 4, true, true) {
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
               oSB.setColor(new Color(0.4F, 0.2F, 0.6F, 0.165F));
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
               oSB.setColor(new Color(0.4F, 0.2F, 0.6F, 0.375F));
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
               IMGManager.getIMG(Images.diploMessage)
                  .drawO(
                     oSB,
                     Menu_InGame_Message_SummitInvite.this.getPosX() + CFG.PADD * 2 + iTranslateX,
                     Menu_InGame_Message_SummitInvite.this.getPosY() - this.getHeightT() / 2 - IMGManager.getIMG(Images.diploMessage).getHeight() / 2
                  );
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
      this.lTime = System.currentTimeMillis();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (this.lTime + 200L >= System.currentTimeMillis()) {
         Rectangle clipBounds = new Rectangle(
            this.getPosX() - 2,
            CFG.GAMEHEIGHT - this.getPosY(),
            this.getWidthM() + 4,
            -((int)((this.getHeightM() + CFG.PADD) * ((float)(System.currentTimeMillis() - this.lTime) / 200.0F)))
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
      if (iID == this.getMenuElemsSize() - 1) {
         CFG.core
            .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
            .getCivDiploGD()
            .messageBox
            .getMessage(this.iMessageID)
            .onAccept(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.removeMessage(this.iMessageID);
         CFG.menus.rebuildInGame_Messages();
         CFG.toastM.addM(CFG.lang.get("Accepted") + "!", CFG.COLOR_POSITIVE);
         CFG.toastM.setTimeInView(3500);
         if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DIPLOMACY_MODE
            && Menu_InGame_Messages.VIEW_BEFORE != CFG.mapModesManager.getActiveMapModeID()) {
            CFG.mapModesManager.setActiveMapModeID(Menu_InGame_Messages.VIEW_BEFORE);
         }

         this.setVisibleM(false);
      } else if (iID != this.getMenuElemsSize() - 2) {
         this.getMenuElem(iID).setCheckboxSt(!this.getMenuElem(iID).getCheckboxSt());
      } else {
         int summitID = -1;

         for (int i = 0; i < CFG.core.diplomaticSummits.size(); i++) {
            if (CFG.core.diplomaticSummits.get(i).civHostID == this.iOnCivID
               && CFG.core.diplomaticSummits.get(i).isInvited(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
               summitID = i;
               break;
            }
         }

         if (summitID >= 0) {
            for (int i = 0; i < CFG.core.diplomaticSummits.get(summitID).invitedCivs.size(); i++) {
               if (CFG.core.diplomaticSummits.get(summitID).invitedCivs.get(i) == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
                  CFG.core.diplomaticSummits.get(summitID).invitedCivs.remove(i);
                  break;
               }
            }
         }

         CFG.core
            .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
            .getCivDiploGD()
            .messageBox
            .getMessage(this.iMessageID)
            .onDecline(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
         CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.removeMessage(this.iMessageID);
         CFG.menus.rebuildInGame_Messages();
         if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_DIPLOMACY_MODE
            && Menu_InGame_Messages.VIEW_BEFORE != CFG.mapModesManager.getActiveMapModeID()) {
            CFG.mapModesManager.setActiveMapModeID(Menu_InGame_Messages.VIEW_BEFORE);
         }

         CFG.toastM.addM(CFG.lang.get("Refused") + "!", CFG.COLOR_NEGATIVE_2);
         CFG.toastM.setTimeInView(3500);
         this.setVisibleM(false);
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
