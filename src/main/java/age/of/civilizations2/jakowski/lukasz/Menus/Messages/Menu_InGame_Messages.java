package age.of.civilizations2.jakowski.lukasz.Menus.Messages;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameAction;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.Button_Message;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.Messages.MessageType;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Messages extends Menu {
   public static int VIEW_BEFORE = -1;
   public static long ANIMATION_TIME = 0L;
   public static long ANIMATION_TIMER = 225L;
   public static boolean START_ANIMATION = false;
   public static boolean IN_ANIMATION = false;
   public float ANIMATION_GROWTH = 1.125F;
   public float ANIMATION_GROWTH_LIMIT = 2.5F;

   public Menu_InGame_Messages() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int tY = 0;
      int tX = 0;

      for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize(); i++) {
         if (CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).messageType
               == MessageType.PEACE_TREATY_LIST_OF_DEMANDS
            && CFG.core
                  .getPeaceTreaty_GameDataID(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).TAG)
               < 0) {
            CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.removeMessage(i);
         }
      }

      for (int i = CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1; i >= 0; i--) {
         menuElements.add(
            new Button_Message(
               tX,
               tY,
               i,
               CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).fromCivID,
               CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).getImageID(),
               CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessage(i).getBGImageID()
            )
         );
         tX += menuElements.get(menuElements.size() - 1).getWidthE() + CFG.PADD;
      }

      this.initMenu(
         null,
         IMGManager.getIMG(Images.topFlagBG).getWidth() + CFG.topBox.topFlagBGPaddingButtons + CFG.PADD,
         IMGManager.getIMG(Images.topBar).getHeight() + CFG.PADD,
         CFG.GAMEWIDTH - (IMGManager.getIMG(Images.topFlagBG).getWidth() + CFG.topBox.topFlagBGPaddingButtons + CFG.PADD),
         (int)(CFG.BUTTON_H * 0.7F) + 1,
         menuElements
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      this.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      if (START_ANIMATION) {
         ANIMATION_TIME = System.currentTimeMillis() - ANIMATION_TIMER * 2L / 5L;
         IN_ANIMATION = true;
         START_ANIMATION = false;
      }

      if (IN_ANIMATION) {
         if (ANIMATION_TIME + ANIMATION_TIMER >= System.currentTimeMillis()) {
            iTranslateY += -this.getHeightM() + (int)(this.getHeightM() * ((float)(System.currentTimeMillis() - ANIMATION_TIME) / (float)ANIMATION_TIMER));
         } else {
            IN_ANIMATION = false;
         }
      }

      this.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      this.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public void drawMenuElements(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      for (int i = 0; i < this.iMenuElemsSize; i++) {
         if (this.menuElem.get(i).getVisibleE() && this.menuElem.get(i).getIsInView()) {
            long elementAnimationTime = (long)(ANIMATION_TIMER * Math.min(this.ANIMATION_GROWTH_LIMIT, Math.pow(this.ANIMATION_GROWTH, i)));
            long elapsed = System.currentTimeMillis() - ANIMATION_TIME;
            int translateY = 0;
            if (elapsed < elementAnimationTime) {
               float progress = (float)elapsed / (float)elementAnimationTime;
               translateY = -this.getHeightM() + (int)(this.getHeightM() * progress);
            }

            try {
               this.menuElem
                  .get(i)
                  .drawE(
                     oSB,
                     this.getMenuPosX() + iTranslateX,
                     this.getMenuPosY() + translateY,
                     this.getMenuElementIsActive(sliderMenuIsActive, i),
                     this.scrollableY
                  );
            } catch (Exception var12) {
            }
         }
      }
   }

   @Override
   public final void actionEL(int iID) {
      if (CFG.gameAction.getActiveTurnStateID() == GameAction.TurnStates.INPUT_ORDERS) {
         MessageType tempMessageType = CFG.core
            .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
            .getCivDiploGD()
            .messageBox
            .getMessage(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID)
            .messageType;
         if (CFG.core
                  .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                  .getCivDiploGD()
                  .messageBox
                  .getMessage(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID)
                  .fromCivID
               != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
            && tempMessageType != MessageType.HIGH_INFLATION
            && tempMessageType != MessageType.RECEIVING_FOREIGN_INVEST
            && tempMessageType != MessageType.RECEIVING_FOREIGN_INVEST_BUILD) {
            try {
               if (CFG.core
                     .getCiv(
                        CFG.core
                           .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                           .getCivDiploGD()
                           .messageBox
                           .getMessage(
                              CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID
                           )
                           .fromCivID
                     )
                     .getNumOfProvs()
                  > 0) {
                  if (CFG.FOG_OF_WAR == 2) {
                     if (CFG.core
                           .getProv(
                              CFG.core
                                 .getCiv(
                                    CFG.core
                                       .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                       .getCivDiploGD()
                                       .messageBox
                                       .getMessage(
                                          CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize()
                                             - 1
                                             - iID
                                       )
                                       .fromCivID
                                 )
                                 .getCapitalProvID()
                           )
                           .getCivId()
                        == CFG.core
                           .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                           .getCivDiploGD()
                           .messageBox
                           .getMessage(
                              CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID
                           )
                           .fromCivID) {
                        CFG.core
                           .getPlayer(CFG.PLAYER_TURN_ID)
                           .setMetProv(
                              CFG.core
                                 .getCiv(
                                    CFG.core
                                       .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                       .getCivDiploGD()
                                       .messageBox
                                       .getMessage(
                                          CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize()
                                             - 1
                                             - iID
                                       )
                                       .fromCivID
                                 )
                                 .getCapitalProvID(),
                              true
                           );
                        CFG.core
                           .getPlayer(CFG.PLAYER_TURN_ID)
                           .setMetCiv(
                              CFG.core
                                 .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                 .getCivDiploGD()
                                 .messageBox
                                 .getMessage(
                                    CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID
                                 )
                                 .fromCivID,
                              true
                           );
                        CFG.core
                           .setActiveProvID(
                              CFG.core
                                 .getCiv(
                                    CFG.core
                                       .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                       .getCivDiploGD()
                                       .messageBox
                                       .getMessage(
                                          CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize()
                                             - 1
                                             - iID
                                       )
                                       .fromCivID
                                 )
                                 .getCapitalProvID()
                           );
                     } else {
                        CFG.core
                           .getPlayer(CFG.PLAYER_TURN_ID)
                           .setMetProv(
                              CFG.core
                                 .getCiv(
                                    CFG.core
                                       .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                       .getCivDiploGD()
                                       .messageBox
                                       .getMessage(
                                          CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize()
                                             - 1
                                             - iID
                                       )
                                       .fromCivID
                                 )
                                 .getProvID(0),
                              true
                           );
                        CFG.core
                           .getPlayer(CFG.PLAYER_TURN_ID)
                           .setMetCiv(
                              CFG.core
                                 .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                 .getCivDiploGD()
                                 .messageBox
                                 .getMessage(
                                    CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID
                                 )
                                 .fromCivID,
                              true
                           );
                        CFG.core
                           .setActiveProvID(
                              CFG.core
                                 .getCiv(
                                    CFG.core
                                       .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                       .getCivDiploGD()
                                       .messageBox
                                       .getMessage(
                                          CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize()
                                             - 1
                                             - iID
                                       )
                                       .fromCivID
                                 )
                                 .getProvID(0)
                           );
                     }
                  } else if (CFG.core
                        .getProv(
                           CFG.core
                              .getCiv(
                                 CFG.core
                                    .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                    .getCivDiploGD()
                                    .messageBox
                                    .getMessage(
                                       CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize()
                                          - 1
                                          - iID
                                    )
                                    .fromCivID
                              )
                              .getCapitalProvID()
                        )
                        .getCivId()
                     == CFG.core
                        .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                        .getCivDiploGD()
                        .messageBox
                        .getMessage(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID)
                        .fromCivID) {
                     CFG.core
                        .setActiveProvID(
                           CFG.core
                              .getCiv(
                                 CFG.core
                                    .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                    .getCivDiploGD()
                                    .messageBox
                                    .getMessage(
                                       CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize()
                                          - 1
                                          - iID
                                    )
                                    .fromCivID
                              )
                              .getCapitalProvID()
                        );
                  } else {
                     CFG.core
                        .setActiveProvID(
                           CFG.core
                              .getCiv(
                                 CFG.core
                                    .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                                    .getCivDiploGD()
                                    .messageBox
                                    .getMessage(
                                       CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize()
                                          - 1
                                          - iID
                                    )
                                    .fromCivID
                              )
                              .getProvID(0)
                        );
                  }

                  VIEW_BEFORE = CFG.mapModesManager.getActiveMapModeID();
                  if (CFG.mapModesManager.getActiveMapModeID() != MapModesManager.VIEW_DIPLOMACY_MODE) {
                     CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_DIPLOMACY_MODE);
                  }
               }
            } catch (Exception var5) {
            }
         }

         if (CFG.core
                  .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                  .getCivDiploGD()
                  .messageBox
                  .getMessage(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID)
                  .fromCivID
               != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
            && tempMessageType != MessageType.HIGH_INFLATION) {
            try {
               if (CFG.core.getProv(CFG.core.getActiveProvID()).getCivId()
                  == CFG.core
                     .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                     .getCivDiploGD()
                     .messageBox
                     .getMessage(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID)
                     .fromCivID) {
                  CFG.setActiveCivInfoId(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId());
                  CFG.updateActiveCivilizationInfoInGame();
                  CFG.core.disableDrawCivilizationRegions_Active();
                  if (CFG.FOG_OF_WAR == 2) {
                     CFG.core.enableDrawCivilizationRegions_FogOfWar(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 0);
                  } else {
                     CFG.core.enableDrawCivilizationRegions(CFG.core.getProv(CFG.core.getActiveProvID()).getCivId(), 0);
                  }
               }
            } catch (Exception var4) {
            }
         }

         CFG.core
            .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
            .getCivDiploGD()
            .messageBox
            .getMessage(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID)
            .onAction(CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().messageBox.getMessagesSize() - 1 - iID);
      }
   }
}
