package age.of.civilizations2.jakowski.lukasz.Menus.Civilization;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.Button_Transparent;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.ButtonDiplomacy;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.ButtonDiplomacy_InGame;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Button_Diplomacy_InGameWar;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Button_Diplomacy_LiberityDesire;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Button_Diplomacy_Wiki;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Button_Diplomacy_Wiki_Civ;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Opinion.Button_Diplomacy_OpinionText;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Relations.Button_Diplomacy_ImprovingRelations;
import age.of.civilizations2.jakowski.lukasz.Button2.ButtonFlagBig;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Managers.RivalsManager;
import age.of.civilizations2.jakowski.lukasz.Menus.Alliance.Menu_InGame_Alliance;
import age.of.civilizations2.jakowski.lukasz.Menus.Wars.Details.Menu_InGame_WarDetails;
import age.of.civilizations2.jakowski.lukasz.Messages.Relations.Message_Relations_Increase_Ended;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmallOpinion;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Civ_Diplomacy extends Menu {
   public int relationTitleIMG = 0;

   public static int getButtonHeight() {
      return Math.max(CFG.TEXT_HEIGHT_DEFAULT, IMGManager.getIMG(Images.flagRect2Mask).getHeight()) + CFG.PADD * 4;
   }

   public Menu_InGame_Civ_Diplomacy() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int menuW = Menu_InGame_Civ.getMenuCivInfoWidth();
      int tPosY = 0;
      List<Integer> tData = new ArrayList<>();
      int buttonH = getButtonHeight();
      boolean wikiBtn = false;
      if (CFG.getActiveCivInfoId() > 0) {
         if (!getOpinionInTitle2()) {
            if (CFG.getActiveCivInfoId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
               menuElements.add(
                  new Button_Diplomacy_OpinionText(
                     CFG.getActiveCivInfoId(),
                     (int)CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
                     0,
                     0,
                     tPosY,
                     menuW - 2 - (ButtonDiplomacy.iDiploWidth + CFG.PADD * 2),
                     buttonH,
                     true
                  ) {
                     @Override
                     public void actionElem(int iID) {
                        if ((int)CFG.core.getCivRelationOfCivB(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.getActiveCivInfoId())
                           == GameValues.gvDiplomacy.RELATION_AT_WAR) {
                           int nWarID = CFG.core.getWarID(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.getActiveCivInfoId());
                           if (nWarID >= 0 && nWarID < CFG.core.getWarsSize()) {
                              Menu_InGame_WarDetails.WAR_ID = nWarID;
                              CFG.menus.rebuildInGame_WarDetails();
                           }
                        }
                     }
                  }
               );
               menuElements.add(
                  new Button_Diplomacy_Wiki(
                     CFG.getActiveCivInfoId(),
                     menuW - 2 - (ButtonDiplomacy.iDiploWidth + CFG.PADD * 2),
                     tPosY,
                     ButtonDiplomacy.iDiploWidth + CFG.PADD * 2,
                     buttonH,
                     true
                  ) {}
               );
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
               wikiBtn = true;
            } else {
               menuElements.add(
                  new Button_Diplomacy_Wiki_Civ(
                     CFG.getActiveCivInfoId(),
                     (int)CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
                     0,
                     0,
                     tPosY,
                     menuW - 2,
                     buttonH,
                     true
                  ) {}
               );
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         if (CFG.getActiveCivInfoId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() && !CFG.SPECTATOR_MODE) {
            for (int i = 0; i < CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().getImproveRelationsSize(); i++) {
               menuElements.add(
                  new Button_Diplomacy_ImprovingRelations(
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().getImproveRelation(i).iWithCivID,
                     CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().getImproveRelation(i).iNumOfTurns,
                     0,
                     0,
                     tPosY,
                     menuW - 2,
                     buttonH,
                     true
                  ) {
                     @Override
                     public void actionElem(int iID) {
                        if (!CFG.SPECTATOR_MODE) {
                           CFG.core
                              .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                              .getCivDiploGD()
                              .messageBox
                              .addMessage(
                                 new Message_Relations_Increase_Ended(
                                    CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).getCivDiploGD().getImproveRelation(iID - 1).iWithCivID
                                 )
                              );
                           CFG.core
                              .getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
                              .getCivDiploGD()
                              .removeImproveRelations(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), iID - 1);
                           CFG.updateActiveCivilizationInfoInGame();
                           CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                           CFG.toastM.addM(CFG.lang.get("Removed"), CFG.COLOR_HOVER_TITLE);
                           CFG.menus.rebuildInGame_Messages();
                        }
                     }
                  }
               );
               menuElements.get(menuElements.size() - 1).setCurr((i + (wikiBtn ? 0 : 1)) % 2);
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         if (!CFG.core.getCiv(CFG.getActiveCivInfoId()).getIsPlayer() && CFG.core.getCiv(CFG.getActiveCivInfoId()).getPuppetOfCiv() != CFG.getActiveCivInfoId()
            )
          {
            menuElements.add(
               new Button_Diplomacy_LiberityDesire(
                  CFG.core.getCiv(CFG.getActiveCivInfoId()).getPuppetOfCiv(),
                  (int)CFG.core.getCiv(CFG.getActiveCivInfoId()).getVassalLibertyDesire(),
                  0,
                  0,
                  tPosY,
                  menuW - 2,
                  buttonH,
                  true
               ) {
                  @Override
                  public void actionElem(int iID) {
                     if (CFG.core.getCiv(this.getCurr()).getPuppetOfCiv() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
                        if (CFG.menus.getVisibleInGame_Tribute()) {
                           CFG.menus.setVisibleInGame_Tribute(false);
                        } else {
                           CFG.menus.rebuildInGame_Tribute();
                        }
                     } else {
                        CFG.toastM
                           .addM(
                              CFG.lang.get("Lord") + ": " + CFG.core.getCiv(CFG.core.getCiv(this.getCurr()).getPuppetOfCiv()).getCivName(),
                              CFG.COLOR_TEXT_NUM_OF_PROVINCES
                           );
                     }
                  }
               }
            );
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (i != CFG.getActiveCivInfoId()
               && (int)CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), i) == GameValues.gvDiplomacy.RELATION_AT_WAR
               && CFG.core.getCiv(i).getNumOfProvs() > 0) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
                  tData.add(-1);
               } else {
                  tData.add(i);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(
               new Button_Diplomacy_InGameWar(Images.diploWar, tData, 0, tPosY, menuW - 2) {
                  @Override
                  public void actionElem(int iID) {
                     List<Integer> tWars = new ArrayList<>();

                     for (int i = 1; i < CFG.core.getCivsSize(); i++) {
                        if (i != CFG.getActiveCivInfoId()
                           && (int)CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), i) == GameValues.gvDiplomacy.RELATION_AT_WAR
                           && CFG.core.getCiv(i).getNumOfProvs() > 0) {
                           int tWarID = CFG.core.getWarID(i, CFG.getActiveCivInfoId());
                           boolean added = false;

                           for (int j = 0; j < tWars.size(); j++) {
                              if (tWars.get(j) == tWarID) {
                                 added = true;
                                 break;
                              }
                           }

                           if (!added) {
                              tWars.add(tWarID);
                           }
                        }
                     }

                     if (tWars.size() > 0) {
                        if (CFG.menus.getVisibleInGame_WarDetails()) {
                           int nWarID = 0;

                           for (int i = 0; i < tWars.size(); i++) {
                              if (Menu_InGame_WarDetails.WAR_ID == tWars.get(i)) {
                                 nWarID = i + 1;
                                 break;
                              }
                           }

                           if (nWarID >= tWars.size()) {
                              CFG.menus.setVisibleInGame_WarDetails(false);
                           } else {
                              Menu_InGame_WarDetails.WAR_ID = tWars.get(nWarID);
                              CFG.menus.rebuildInGame_WarDetails();
                           }
                        } else {
                           Menu_InGame_WarDetails.WAR_ID = tWars.get(0);
                           CFG.menus.rebuildInGame_WarDetails();
                        }
                     } else {
                        CFG.menus.setVisibleInGame_WarDetails(false);
                     }
                  }
               }
            );
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         if (CFG.core.getCiv(CFG.getActiveCivInfoId()).getAlliance() > 0) {
            tData.clear();

            for (int i = 0; i < CFG.core.getAlliance(CFG.core.getCiv(CFG.getActiveCivInfoId()).getAlliance()).getCivilizationsSize(); i++) {
               if (CFG.core.getAlliance(CFG.core.getCiv(CFG.getActiveCivInfoId()).getAlliance()).getCivilization(i) != CFG.getActiveCivInfoId()) {
                  if (CFG.FOG_OF_WAR >= 2
                     && !CFG.core
                        .getPlayer(CFG.PLAYER_TURN_ID)
                        .getMetCiv(CFG.core.getAlliance(CFG.core.getCiv(CFG.getActiveCivInfoId()).getAlliance()).getCivilization(i))) {
                     tData.add(-1);
                  } else {
                     tData.add(CFG.core.getAlliance(CFG.core.getCiv(CFG.getActiveCivInfoId()).getAlliance()).getCivilization(i));
                  }
               }
            }

            if (tData.size() > 0) {
               menuElements.add(
                  new ButtonDiplomacy_InGame(Images.diploAlliance, tData, 0, tPosY, menuW - 2) {
                     @Override
                     public void actionElem(int iID) {
                        try {
                           if (CFG.menus.getVisible_InGame_Alliance()
                              && Menu_InGame_Alliance.ALLIANCE_ID == CFG.core.getCiv(CFG.getActiveCivInfoId()).getAlliance()) {
                              CFG.menus.setVisible_InGame_Alliance(false);
                           } else {
                              CFG.menus.rebuildInGame_Alliance(CFG.core.getCiv(CFG.getActiveCivInfoId()).getAlliance());
                           }
                        } catch (IndexOutOfBoundsException var3) {
                        }
                     }
                  }
               );
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         tData.clear();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (i != CFG.getActiveCivInfoId() && CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCiv(i).getPuppetOfCiv() == CFG.getActiveCivInfoId()) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
                  tData.add(-1);
               } else {
                  tData.add(i);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploVassal, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (i != CFG.getActiveCivInfoId() && CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.core.getCivTruce(i, CFG.getActiveCivInfoId()) > 0) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(i)) {
                  tData.add(-1);
               } else {
                  tData.add(i);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploTruce, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         if (!CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lSanctions.isEmpty()) {
            tData.clear();

            for (int i = 0; i < CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lSanctions.size(); i++) {
               if (CFG.getActiveCivInfoId() != CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lSanctions.get(i).byCivID) {
                  if (CFG.FOG_OF_WAR >= 2
                     && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lSanctions.get(i).byCivID)) {
                     tData.add(-1);
                  } else {
                     tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lSanctions.get(i).byCivID);
                  }
               }

               if (CFG.getActiveCivInfoId() != CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lSanctions.get(i).onCivID) {
                  if (CFG.FOG_OF_WAR >= 2
                     && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lSanctions.get(i).onCivID)) {
                     tData.add(-1);
                  } else {
                     tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lSanctions.get(i).onCivID);
                  }
               }
            }

            if (!tData.isEmpty()) {
               menuElements.add(new ButtonDiplomacy_InGame(Images.sanctions, tData, 0, tPosY, menuW - 2));
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         if (CFG.core.getCiv(CFG.getActiveCivInfoId()).getLoansFromCivSize() > 0) {
            tData.clear();

            for (int i = 0; i < CFG.core.getCiv(CFG.getActiveCivInfoId()).getLoansFromCivSize(); i++) {
               if (CFG.getActiveCivInfoId() != CFG.core.getCiv(CFG.getActiveCivInfoId()).getLoanFromCiv(i).fromCivID) {
                  if (CFG.FOG_OF_WAR >= 2
                     && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getLoanFromCiv(i).fromCivID)) {
                     tData.add(-1);
                  } else {
                     tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).getLoanFromCiv(i).fromCivID);
                  }
               }
            }

            if (!tData.isEmpty()) {
               menuElements.add(new ButtonDiplomacy_InGame(Images.loanRe, tData, 0, tPosY, menuW - 2));
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         tData.clear();

         for (int a = 0; a < CFG.core.investForeignGold.size(); a++) {
            if (CFG.core.investForeignGold.get(a).civID == CFG.getActiveCivInfoId() && !tData.contains(CFG.core.investForeignGold.get(a).inCivID)) {
               tData.add(CFG.core.investForeignGold.get(a).inCivID);
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.investF1, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int a = 0; a < CFG.core.investForeignGold.size(); a++) {
            if (CFG.core.investForeignGold.get(a).inCivID == CFG.getActiveCivInfoId() && !tData.contains(CFG.core.investForeignGold.get(a).civID)) {
               tData.add(CFG.core.investForeignGold.get(a).civID);
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.investF, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int a = 0; a < CFG.core.buildForeignGold.size(); a++) {
            if (CFG.core.buildForeignGold.get(a).civID == CFG.getActiveCivInfoId() && !tData.contains(CFG.core.buildForeignGold.get(a).inCivID)) {
               tData.add(CFG.core.buildForeignGold.get(a).inCivID);
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.investB1, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int a = 0; a < CFG.core.buildForeignGold.size(); a++) {
            if (CFG.core.buildForeignGold.get(a).inCivID == CFG.getActiveCivInfoId() && !tData.contains(CFG.core.buildForeignGold.get(a).civID)) {
               tData.add(CFG.core.buildForeignGold.get(a).civID);
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.investB, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         try {
            for (int a = 0; a < CFG.core.propaganda.size(); a++) {
               if (CFG.core.propaganda.get(a).byCivID == CFG.getActiveCivInfoId()
                  && !tData.contains(CFG.core.getProv(CFG.core.propaganda.get(a).provinceID).getCivId())) {
                  tData.add(CFG.core.getProv(CFG.core.propaganda.get(a).provinceID).getCivId());
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.propaganda1, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         try {
            for (int a = 0; a < CFG.core.propaganda.size(); a++) {
               if (CFG.core.getProv(CFG.core.propaganda.get(a).provinceID).getCivId() == CFG.getActiveCivInfoId()
                  && !tData.contains(CFG.core.propaganda.get(a).byCivID)) {
                  tData.add(CFG.core.propaganda.get(a).byCivID);
               }
            }
         } catch (Exception ex) {
            CFG.exceptionStack(ex);
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.propaganda, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int a = 0; a < CFG.core.diplomaticSummits.size(); a++) {
            if (CFG.core.diplomaticSummits.get(a).isInvited(CFG.getActiveCivInfoId())) {
               for (int b = CFG.core.diplomaticSummits.get(a).invitedCivs.size() - 1; b >= 0; b--) {
                  if (CFG.core.diplomaticSummits.get(a).invitedCivs.get(b) != CFG.getActiveCivInfoId()
                     && !tData.contains(CFG.core.diplomaticSummits.get(a).invitedCivs.get(b))) {
                     tData.add(CFG.core.diplomaticSummits.get(a).invitedCivs.get(b));
                  }
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.summit, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int a = 0; a < CFG.core.getCiv(CFG.getActiveCivInfoId()).civNeighbors.civsSize; a++) {
            tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).civNeighbors.civs.get(a).civID);
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.frontline, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         if (GameValues.gvInGame.CIV_DIPLOMACY_SHOW_NEIGH_AT_WAR) {
            tData.clear();

            for (int a = 0; a < CFG.core.getCiv(CFG.getActiveCivInfoId()).civNeighbors.civsSize; a++) {
               if (CFG.core.getCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).civNeighbors.civs.get(a).civID).isAtWarC()) {
                  tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).civNeighbors.civs.get(a).civID);
               }
            }

            if (!tData.isEmpty()) {
               menuElements.add(new ButtonDiplomacy_InGame(Images.neighWar, tData, 0, tPosY, menuW - 2));
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         if (GameValues.gvInGame.CIV_DIPLOMACY_SHOW_CONQUERED_CIVS) {
            try {
               tData.clear();

               for (int j = 0; j < CFG.core.getCiv(CFG.getActiveCivInfoId()).getNumOfProvs(); j++) {
                  for (int k = 0; k < CFG.core.getProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(j)).getCores().getCivsSize(); k++) {
                     if (CFG.core.getCiv(CFG.core.getProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(j)).getCores().getCivID(k)).getNumOfProvs() == 0
                        && !tData.contains(CFG.core.getProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(j)).getCores().getCivID(k))) {
                        tData.add(CFG.core.getProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(j)).getCores().getCivID(k));
                     }
                  }
               }

               if (!tData.isEmpty()) {
                  menuElements.add(new ButtonDiplomacy_InGame(Images.conquered, tData, 0, tPosY, menuW - 2));
                  tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
               }
            } catch (Exception ex) {
               CFG.exceptionStack(ex);
            }
         }

         List<Integer> tempOpinions = new ArrayList<>();
         List<Integer> tempSortedIDs = new ArrayList<>();

         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0 && CFG.getActiveCivInfoId() != i) {
               tempOpinions.add(i);
            }
         }

         while (!tempOpinions.isEmpty()) {
            int highestID = 0;

            for (int i = 1; i < tempOpinions.size(); i++) {
               if (CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), tempOpinions.get(highestID))
                  > CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), tempOpinions.get(i))) {
                  highestID = i;
               }
            }

            tempSortedIDs.add(tempOpinions.get(highestID));
            tempOpinions.remove(highestID);
         }

         tData.clear();
         int i = tempSortedIDs.size() - 1;

         for (int j = 0; i >= 0 && j < 6 && !(CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), tempSortedIDs.get(i)) < 25.0F); j++) {
            if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tempSortedIDs.get(i))) {
               tData.add(-1);
            } else {
               tData.add(tempSortedIDs.get(i));
            }

            i--;
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploHeart, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int ix = 0; ix < CFG.core.getCiv(CFG.getActiveCivInfoId()).getHatedCivsSize(); ix++) {
            tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).getHatedCiv(ix).iCivID);
         }

         for (int ix = 0;
            ix < 10
               && ix < tempSortedIDs.size()
               && !(CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), tempSortedIDs.get(ix)) > GameValues.gvRelations.HATED_MIN_RELATION);
            ix++
         ) {
            boolean addCiv = true;

            for (int z = tData.size() - 1; z >= 0; z--) {
               if (tData.get(z).equals(tempSortedIDs.get(ix))) {
                  addCiv = false;
                  break;
               }
            }

            if (addCiv) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(tempSortedIDs.get(ix))) {
                  tData.add(-1);
               } else {
                  tData.add(tempSortedIDs.get(ix));
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploRivals, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         try {
            tData.clear();
            if (CFG.core.getCiv(CFG.getActiveCivInfoId()).getNumOfProvs() > 0) {
               for (int j = 0; j < CFG.core.getCiv(CFG.getActiveCivInfoId()).getWarReparationsPaysSize(); j++) {
                  if (CFG.FOG_OF_WAR >= 2
                     && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getWarReparationsPays(j).iFromCivID)) {
                     tData.add(-1);
                  } else {
                     tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).getWarReparationsPays(j).iFromCivID);
                  }
               }
            }

            if (!tData.isEmpty()) {
               menuElements.add(new ButtonDiplomacy_InGame(Images.topGold2, tData, 0, tPosY, menuW - 2));
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         } catch (IndexOutOfBoundsException var12) {
         }

         tData.clear();

         for (int ix = 1; ix < CFG.core.getCivsSize(); ix++) {
            if (ix != CFG.getActiveCivInfoId() && CFG.core.getCiv(ix).getNumOfProvs() > 0 && CFG.core.getDefensivePact(ix, CFG.getActiveCivInfoId()) > 0) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(ix)) {
                  tData.add(-1);
               } else {
                  tData.add(ix);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploDefensivePact, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int ix = 1; ix < CFG.core.getCivsSize(); ix++) {
            if (ix != CFG.getActiveCivInfoId() && CFG.core.getCiv(ix).getNumOfProvs() > 0 && CFG.core.getCivNonAggressionPact(ix, CFG.getActiveCivInfoId()) > 0
               )
             {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(ix)) {
                  tData.add(-1);
               } else {
                  tData.add(ix);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploNonAggression, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int ix = 1; ix < CFG.core.getCivsSize(); ix++) {
            if (ix != CFG.getActiveCivInfoId() && CFG.core.getCiv(ix).getNumOfProvs() > 0 && CFG.core.getGuarantee(ix, CFG.getActiveCivInfoId()) > 0) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(ix)) {
                  tData.add(-1);
               } else {
                  tData.add(ix);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploGuaranteeHas, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int ix = 1; ix < CFG.core.getCivsSize(); ix++) {
            if (ix != CFG.getActiveCivInfoId() && CFG.core.getCiv(ix).getNumOfProvs() > 0 && CFG.core.getGuarantee(CFG.getActiveCivInfoId(), ix) > 0) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(ix)) {
                  tData.add(-1);
               } else {
                  tData.add(ix);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploGuaranteeGives, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int ix = 1; ix < CFG.core.getCivsSize(); ix++) {
            if (ix != CFG.getActiveCivInfoId() && CFG.core.getCiv(ix).getNumOfProvs() > 0 && CFG.core.getMilitaryAccess(ix, CFG.getActiveCivInfoId()) > 0) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(ix)) {
                  tData.add(-1);
               } else {
                  tData.add(ix);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploAccessHas, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int ix = 1; ix < CFG.core.getCivsSize(); ix++) {
            if (ix != CFG.getActiveCivInfoId() && CFG.core.getCiv(ix).getNumOfProvs() > 0 && CFG.core.getMilitaryAccess(CFG.getActiveCivInfoId(), ix) > 0) {
               if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(ix)) {
                  tData.add(-1);
               } else {
                  tData.add(ix);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploAccessGives, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int ix = 0; ix < CFG.core.getCiv(CFG.getActiveCivInfoId()).getCivDiploGD().getEmbassyClosedSize(); ix++) {
            if (ix != CFG.getActiveCivInfoId()
               && CFG.core.getCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCivDiploGD().getEmbassyClosed(ix).iCivID).getNumOfProvs() > 0
               && CFG.core.getCiv(CFG.getActiveCivInfoId()).getCivDiploGD().getEmbassyClosed(ix).iNumOfTurns > 0) {
               if (CFG.FOG_OF_WAR >= 2
                  && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCivDiploGD().getEmbassyClosed(ix).iCivID)) {
                  tData.add(-1);
               } else {
                  tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCivDiploGD().getEmbassyClosed(ix).iCivID);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploRelationsDec, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         if (CFG.getActiveCivInfoId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId() || CFG.SPECTATOR_MODE) {
            tData.clear();

            for (int ix = 0; ix < CFG.core.getCiv(CFG.getActiveCivInfoId()).getCivDiploGD().getImproveRelationsSize(); ix++) {
               if (CFG.FOG_OF_WAR >= 2
                  && !CFG.core
                     .getPlayer(CFG.PLAYER_TURN_ID)
                     .getMetCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCivDiploGD().getImproveRelation(ix).iWithCivID)) {
                  tData.add(-1);
               } else {
                  tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCivDiploGD().getImproveRelation(ix).iWithCivID);
               }
            }

            if (!tData.isEmpty()) {
               menuElements.add(new ButtonDiplomacy_InGame(Images.diploRelationsInc, tData, 0, tPosY, menuW - 2));
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         tData.clear();

         for (int k = 1; k < CFG.core.getCivsSize(); k++) {
            if (CFG.core.getCiv(k).getNumOfProvs() > 0) {
               for (int ix = 0; ix < CFG.core.getCiv(k).getCivDiploGD().getImproveRelationsSize(); ix++) {
                  if (CFG.getActiveCivInfoId() == CFG.core.getCiv(k).getCivDiploGD().getImproveRelation(ix).iWithCivID) {
                     if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(k)) {
                        tData.add(-1);
                        break;
                     }

                     tData.add(k);
                     break;
                  }
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploRelations, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         if (CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.civRivalsSize > 0) {
            tData.clear();

            for (int ix = 0; ix < CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.civRivalsSize; ix++) {
               if (CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.civRivals.get(ix).iCivID != CFG.getActiveCivInfoId()
                  && CFG.core.getCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.civRivals.get(ix).iCivID).getNumOfProvs() > 0) {
                  if (CFG.FOG_OF_WAR >= 2
                     && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.civRivals.get(ix).iCivID)) {
                     tData.add(-1);
                  } else {
                     tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.civRivals.get(ix).iCivID);
                  }
               }
            }

            if (!tData.isEmpty()) {
               menuElements.add(new ButtonDiplomacy_InGame(Images.diploRivals2, tData, 0, tPosY, menuW - 2));
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         List<Integer> rivaledBy = RivalsManager.getRivaledBy(CFG.getActiveCivInfoId());
         if (!rivaledBy.isEmpty()) {
            tData.clear();

            for (int ix = 0; ix < rivaledBy.size(); ix++) {
               if (rivaledBy.get(ix) != CFG.getActiveCivInfoId() && CFG.core.getCiv(rivaledBy.get(ix)).getNumOfProvs() > 0) {
                  if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(rivaledBy.get(ix))) {
                     tData.add(-1);
                  } else {
                     tData.add(rivaledBy.get(ix));
                  }
               }
            }

            if (!tData.isEmpty()) {
               menuElements.add(new ButtonDiplomacy_InGame(Images.diploRivaledBy, tData, 0, tPosY, menuW - 2));
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         if (CFG.core.getCiv(CFG.getActiveCivInfoId()).getIsPartOfHolyRomanEmpire()) {
            tData.clear();

            for (int ix = 0; ix < CFG.core.getCivsSize(); ix++) {
               if (CFG.core.getCiv(ix).getNumOfProvs() > 0 && ix != CFG.getActiveCivInfoId() && CFG.core.getCiv(ix).getIsPartOfHolyRomanEmpire()) {
                  if (CFG.FOG_OF_WAR >= 2 && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(ix)) {
                     tData.add(-1);
                  } else {
                     tData.add(ix);
                  }
               }
            }

            if (!tData.isEmpty()) {
               menuElements.add(new ButtonDiplomacy_InGame(Images.hreIcon, tData, 0, tPosY, menuW - 2) {
                  @Override
                  public void actionElem(int iID) {
                     if (CFG.menus.getVisibleInGameHRE()) {
                        CFG.menus.setVisible_InGame_HRE(false);
                     } else {
                        CFG.menus.rebuildInGameHRE();
                     }
                  }
               });
               tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
            }
         }

         tData.clear();

         for (int ix = CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lGifts_Received.size() - 1; ix >= 0; ix--) {
            if (ix != CFG.getActiveCivInfoId()) {
               if (CFG.FOG_OF_WAR >= 2
                  && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetCiv(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lGifts_Received.get(ix).iFromCivID)) {
                  tData.add(-1);
               } else {
                  tData.add(CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.lGifts_Received.get(ix).iFromCivID);
               }
            }
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploGift, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }

         tData.clear();

         for (int ix = CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.loansTaken.size() - 1; ix >= 0; ix--) {
            tData.add(CFG.getActiveCivInfoId());
         }

         if (!tData.isEmpty()) {
            menuElements.add(new ButtonDiplomacy_InGame(Images.diploLoan, tData, 0, tPosY, menuW - 2));
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      }

      if (getOpinionInTitle2()) {
         if (CFG.getActiveCivInfoId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
            menuElements.add(
               new Button_Diplomacy_OpinionText(
                  CFG.getActiveCivInfoId(),
                  (int)CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
                  0,
                  0,
                  tPosY,
                  menuW - 2 - (ButtonDiplomacy.iDiploWidth + CFG.PADD * 2),
                  buttonH,
                  true
               ) {
                  @Override
                  public void actionElem(int iID) {
                     if ((int)CFG.core.getCivRelationOfCivB(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.getActiveCivInfoId())
                        == GameValues.gvDiplomacy.RELATION_AT_WAR) {
                        int nWarID = CFG.core.getWarID(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), CFG.getActiveCivInfoId());
                        if (nWarID >= 0 && nWarID < CFG.core.getWarsSize()) {
                           Menu_InGame_WarDetails.WAR_ID = nWarID;
                           CFG.menus.rebuildInGame_WarDetails();
                        }
                     }
                  }
               }
            );
            menuElements.add(
               new Button_Diplomacy_Wiki(
                  CFG.getActiveCivInfoId(),
                  menuW - 2 - (ButtonDiplomacy.iDiploWidth + CFG.PADD * 2),
                  tPosY,
                  ButtonDiplomacy.iDiploWidth + CFG.PADD * 2,
                  buttonH,
                  true
               ) {}
            );
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         } else {
            menuElements.add(
               new Button_Diplomacy_Wiki_Civ(
                  CFG.getActiveCivInfoId(),
                  (int)CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
                  0,
                  0,
                  tPosY,
                  menuW - 2,
                  buttonH,
                  true
               ) {}
            );
            tPosY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      }

      menuElements.add(new Button_Transparent(0, 0, menuW, (CFG.CIV_FLAG_HEIGHT + CFG.PADD * 2) * 3, true));
      int buttonH2 = Menu_InGame_Civ_DiplomacyORActions.getButtonHeight();
      if (CFG.getActiveCivInfoId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
         this.relationTitleIMG = CFG.core.getCivsAtWar(CFG.getActiveCivInfoId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())
            ? Images.diploWar
            : Images.diploRelations;
      } else {
         this.relationTitleIMG = Images.diploRelations;
      }

      this.initMenu(
         getOpinionInTitle()
            ? new TitleM_TextSmallOpinion(
               CFG.lang.get("Opinion") + ": ",
               buttonH2,
               false,
               false,
               (int)CFG.core.getCivRelationOfCivB(CFG.getActiveCivInfoId(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()),
               CFG.lang.get("Diplomacy")
            ) {
               @Override
               public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
                  IMGManager.getIMG(Images.gameTopEdgeLine)
                     .draw2O(
                        oSB,
                        Menu_InGame_Civ_Diplomacy.this.getPosX() + iTranslateX,
                        Menu_InGame_Civ_Diplomacy.this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLine).getHeight() - this.getHeightT(),
                        Menu_InGame_Civ_Diplomacy.this.getWidthM() + Core.PADDING,
                        this.getHeightT(),
                        true,
                        false
                     );
                  CFG.drawRectInfoBox_Left_Title(
                     oSB,
                     Menu_InGame_Civ_Diplomacy.this.getPosX() + iTranslateX,
                     Menu_InGame_Civ_Diplomacy.this.getPosY() - this.getHeightT(),
                     Menu_InGame_Civ_Diplomacy.this.getWidthM() - 2,
                     this.getHeightT()
                  );
                  Renderer.drawTextWithShadow(
                     oSB,
                     CFG.FONT_BOLD_SMALL,
                     this.sDiplomacy,
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     nPosY - this.getHeightT() + this.getHeightT() / 2 - this.getTextHeight() / 2,
                     CFG.COLOR_TEXT_CIV_INFO_TITLE
                  );
                  IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG)
                     .draw(
                        oSB,
                        nPosX
                           + nWidth
                           - CFG.PADD * 2
                           - (int)(
                              IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getWidth()
                                 * Menu_InGame_Civ_Diplomacy.this.getImageScale(IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getHeight())
                           )
                           + iTranslateX,
                        nPosY
                           - this.getHeightT()
                           + this.getHeightT() / 2
                           - (int)(
                                 IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getHeight()
                                    * Menu_InGame_Civ_Diplomacy.this.getImageScale(
                                       IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getHeight()
                                    )
                              )
                              / 2,
                        (int)(
                           IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getWidth()
                              * Menu_InGame_Civ_Diplomacy.this.getImageScale(IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getHeight())
                        ),
                        (int)(
                           IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getHeight()
                              * Menu_InGame_Civ_Diplomacy.this.getImageScale(IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getHeight())
                        )
                     );
                  Renderer.drawText(
                     oSB,
                     CFG.FONT_BOLD_SMALL,
                     this.sText,
                     nPosX
                        + nWidth
                        - CFG.PADD * 3
                        - this.getTextWidth()
                        - this.iOpinionWidth
                        - (int)(
                           IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getWidth()
                              * Menu_InGame_Civ_Diplomacy.this.getImageScale(IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getHeight())
                        )
                        + iTranslateX,
                     nPosY - this.getHeightT() + this.getHeightT() / 2 - this.getTextHeight() / 2,
                     CFG.COLOR_TEXT_CIV_INFO_TITLE
                  );
                  Renderer.drawText(
                     oSB,
                     CFG.FONT_BOLD_SMALL,
                     this.sOpinion,
                     nPosX
                        + nWidth
                        - CFG.PADD * 3
                        - this.iOpinionWidth
                        - (int)(
                           IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getWidth()
                              * Menu_InGame_Civ_Diplomacy.this.getImageScale(IMGManager.getIMG(Menu_InGame_Civ_Diplomacy.this.relationTitleIMG).getHeight())
                        )
                        + iTranslateX,
                     nPosY - this.getHeightT() + this.getHeightT() / 2 - this.getTextHeight() / 2,
                     this.opinionColor
                  );
               }
            }
            : new TitleM_TextSmall(CFG.lang.get("Diplomacy"), buttonH2, false, false) {
               @Override
               public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
                  IMGManager.getIMG(Images.gameTopEdgeLine)
                     .draw2O(
                        oSB,
                        Menu_InGame_Civ_Diplomacy.this.getPosX() + iTranslateX,
                        Menu_InGame_Civ_Diplomacy.this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLine).getHeight() - this.getHeightT(),
                        Menu_InGame_Civ_Diplomacy.this.getWidthM() + Core.PADDING,
                        this.getHeightT(),
                        true,
                        false
                     );
                  CFG.drawRectInfoBox_Left_Title(
                     oSB,
                     Menu_InGame_Civ_Diplomacy.this.getPosX() + iTranslateX,
                     Menu_InGame_Civ_Diplomacy.this.getPosY() - this.getHeightT(),
                     Menu_InGame_Civ_Diplomacy.this.getWidthM() - 2,
                     this.getHeightT()
                  );
                  Renderer.drawTextWithShadow(
                     oSB,
                     CFG.FONT_BOLD_SMALL,
                     this.getText(),
                     nPosX + nWidth / 2 - this.getTextWidth() / 2 + iTranslateX,
                     nPosY - this.getHeightT() + this.getHeightT() / 2 - this.getTextHeight() / 2,
                     CFG.COLOR_TEXT_CIV_INFO_TITLE
                  );
               }
            },
         AoCGame.LEFT,
         IMGManager.getIMG(Images.gameTop).getHeight() + CFG.PADD * 4 + (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.6F) + ButtonFlagBig.getButtonH() + CFG.PADD * 4,
         menuW,
         (int)(
            buttonH * (CFG.getIsDesktop() ? GameValues.gvInGame.CIV_VIEW_DIPLOMACY_BUTTONS_LIMIT : GameValues.gvInGame.CIV_VIEW_DIPLOMACY_BUTTONS_LIMIT_MOBILE)
         ),
         menuElements,
         false,
         false
      );
      this.updateLang();
      if (wikiBtn) {
         this.getMenuElem(0).setCurr(1);
         this.getMenuElem(1).setCurr(1);
      } else {
         this.getMenuElem(0).setCurr(0);
      }

      for (int i = wikiBtn ? 2 : 1; i < this.getMenuElemsSize(); i++) {
         this.getMenuElem(i).setMax(i % 2);
      }
   }

   public final float getImageScale(int nHeight) {
      return (float)CFG.TEXT_HEIGHT_DEFAULT / nHeight;
   }

   public static boolean getOpinionInTitle() {
      return Menu_InGame_Civ.getUseMenu_UI2() && CFG.getActiveCivInfoId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();
   }

   public static boolean getOpinionInTitle2() {
      return Menu_InGame_Civ.getUseMenu_UI2();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (Menu_InGame_Civ.lTime + GameValues.gvInGame.MENUS_ANIMATION_TIME >= System.currentTimeMillis()) {
         if (Menu_InGame_Civ.hideAnimation) {
            iTranslateX -= (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - Menu_InGame_Civ.lTime) / GameValues.gvInGame.MENUS_ANIMATION_TIME));
         } else {
            iTranslateX += -this.getWidthM()
               + (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - Menu_InGame_Civ.lTime) / GameValues.gvInGame.MENUS_ANIMATION_TIME));
         }

         CFG.setRenderO(true);
      } else if (Menu_InGame_Civ.hideAnimation) {
         super.setVisibleM(false);
         return;
      }

      IMGManager.getIMG(Images.gameTopEdgeLine)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLine).getHeight() + iTranslateY,
            this.getWidthM() + Core.PADDING,
            this.getHeightM() + 2,
            true,
            false
         );
      this.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(Color.WHITE);
      this.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      this.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      if (AoCGame.LEFT != 0) {
         oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
         IMGManager.getIMG(Images.pix255)
            .draw2O(
               oSB,
               this.getPosX() + iTranslateX,
               this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + iTranslateY,
               1,
               this.getHeightM() + 2,
               true,
               false
            );
         oSB.setColor(Color.WHITE);
      }
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void onHovered() {
      CFG.menus.setOrderOfMenu_InGame_CivInfo();
   }

   @Override
   public void actionEL(int iID) {
      this.getMenuElem(iID).actionElem(iID);
   }

   @Override
   public void setVisibleM(boolean visible) {
      if (visible) {
         super.setVisibleM(visible);
      }
   }
}
