package age.of.civilizations2.jakowski.lukasz.Menus.Civilization;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Button.Button_Transparent;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button2.ButtonFlagBig;
import age.of.civilizations2.jakowski.lukasz.Button2.TextIcon;
import age.of.civilizations2.jakowski.lukasz.Button2.TextIcon_Horizontal;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.Graphs.Graph_Circle;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Population.Menu_InGame_View_PopulationCiv;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextCivInfo;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextLeftSide;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextLeftSide_Happiness;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextLeftSide_Icon;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextLeftSide_Ideology;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextLeftSide_Nukes;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextLeftSide_Religion;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextLeftSide_Stability;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_Civ_Stats extends Menu {
   public Menu_InGame_Civ_Stats() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      int menuW = Menu_InGame_Civ.getMenuCivInfoWidth();
      int circlePosY = CFG.PADD * 2 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * 3 + CFG.PADD;
      menuElements.add(new TextCivInfo(null, CFG.PADD * 2, CFG.PADD * 2) {
         @Override
         public void buildElemHover() {
            this.menuElemHover = CFG.core.getHover_PopulationOfCiv(CFG.getActiveCivInfoId());
         }
      });
      menuElements.add(
         new TextIcon(
            "",
            Images.pop,
            IMGManager.getIMG(Images.noLeader).getWidth() + CFG.PADD * 3,
            CFG.PADD * 2,
            CFG.BUTTON_W,
            circlePosY - CFG.PADD * 3,
            CFG.FONT_BOLD_SMALL
         ) {
            @Override
            public void buildElemHover() {
               this.menuElemHover = CFG.core.getHover_PopulationOfCiv(CFG.getActiveCivInfoId());
            }

            @Override
            public Color getColorE(boolean isActive) {
               return isActive
                  ? CFG.COLOR_POPULATION_ACTIVE
                  : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_POPULATION_HOVER : CFG.COLOR_POPULATION) : new Color(0.78F, 0.78F, 0.78F, 0.7F));
            }
         }
      );
      menuElements.add(new TextCivInfo(null, CFG.PADD * 2, CFG.PADD * 2 + CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) {
         @Override
         public void buildElemHover() {
            try {
               if (CFG.FOG_OF_WAR == 2) {
                  if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID())) {
                     this.menuElemHover = CFG.core.getHover_CapitalCity(CFG.getActiveCivInfoId());
                  } else {
                     this.menuElemHover = null;
                  }
               } else {
                  this.menuElemHover = CFG.core.getHover_CapitalCity(CFG.getActiveCivInfoId());
               }
            } catch (IndexOutOfBoundsException ex) {
               this.menuElemHover = null;
            }
         }
      });
      menuElements.add(
         new TextLeftSide_Icon("3", menuW - CFG.PADD * 2 - 2, CFG.PADD * 2, Images.city) {
            @Override
            public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
               try {
                  if (CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.nationalBankBuilt) {
                     IMGManager.getIMG(Images.bank)
                        .draw(
                           oSB,
                           this.getPosXE()
                              - CFG.PADD
                              - CFG.PADD / 2
                              - (int)(IMGManager.getIMG(Images.bank).getWidth() * this.getImageScale(IMGManager.getIMG(Images.bank).getHeight()))
                              - (int)(IMGManager.getIMG(Images.bank).getWidth() * this.getImageScale(IMGManager.getIMG(Images.bank).getHeight()))
                              + iTranslateX,
                           this.getPosY()
                              + (
                                    this.getHeightE()
                                       - (int)(IMGManager.getIMG(Images.bank).getHeight() * this.getImageScale(IMGManager.getIMG(Images.bank).getHeight()))
                                 )
                                 / 2
                              + iTranslateY,
                           (int)(IMGManager.getIMG(Images.bank).getWidth() * this.getImageScale(IMGManager.getIMG(Images.bank).getHeight())),
                           (int)(IMGManager.getIMG(Images.bank).getHeight() * this.getImageScale(IMGManager.getIMG(Images.bank).getHeight()))
                        );
                  }
               } catch (Exception var7) {
               }

               super.drawE(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
            }

            @Override
            public void buildElemHover() {
               try {
                  if (CFG.FOG_OF_WAR == 2) {
                     if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID())) {
                        this.menuElemHover = CFG.core.getHover_CapitalCity(CFG.getActiveCivInfoId());
                     } else {
                        this.menuElemHover = null;
                     }
                  } else {
                     this.menuElemHover = CFG.core.getHover_CapitalCity(CFG.getActiveCivInfoId());
                  }
               } catch (IndexOutOfBoundsException ex) {
                  this.menuElemHover = null;
               }
            }
         }
      );
      menuElements.add(new TextCivInfo(null, CFG.PADD * 2, CFG.PADD * 2 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * 2) {
         @Override
         public void buildElemHover() {
            try {
               if (CFG.FOG_OF_WAR == 2) {
                  if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(Menu_InGame_Civ_Stats.this.getMenuElem(5).getCurr())) {
                     this.menuElemHover = CFG.core.getHover_LargestCity(Menu_InGame_Civ_Stats.this.getMenuElem(5).getCurr());
                  } else {
                     this.menuElemHover = null;
                  }
               } else {
                  this.menuElemHover = CFG.core.getHover_LargestCity(Menu_InGame_Civ_Stats.this.getMenuElem(5).getCurr());
               }
            } catch (IndexOutOfBoundsException ex) {
               this.menuElemHover = null;
            }
         }
      });
      menuElements.add(new TextLeftSide("3", menuW - CFG.PADD * 2 - 2, CFG.PADD * 2 + CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) {
         int iCurrent;

         @Override
         public int getCurr() {
            return this.iCurrent;
         }

         @Override
         public void setCurr(int nCurrent) {
            this.iCurrent = nCurrent;
         }

         @Override
         public void buildElemHover() {
            try {
               if (CFG.FOG_OF_WAR == 2) {
                  if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(Menu_InGame_Civ_Stats.this.getMenuElem(5).getCurr())) {
                     this.menuElemHover = CFG.core.getHover_LargestCity(Menu_InGame_Civ_Stats.this.getMenuElem(5).getCurr());
                  } else {
                     this.menuElemHover = null;
                  }
               } else {
                  this.menuElemHover = CFG.core.getHover_LargestCity(Menu_InGame_Civ_Stats.this.getMenuElem(5).getCurr());
               }
            } catch (IndexOutOfBoundsException ex) {
               this.menuElemHover = null;
            }
         }
      });
      List<Integer> lData = new ArrayList<>();
      List<Integer> lCivs = new ArrayList<>();
      lData.add(18);
      lCivs.add(1);
      lData.add(7);
      lCivs.add(2);
      menuElements.add(new Graph_Circle(IMGManager.getIMG(Images.noLeader).getWidth() + CFG.PADD * 3, circlePosY, lData, lCivs, null) {
         @Override
         public void buildElemHover() {
            this.menuElemHover = CFG.core.getHover_PopulationOfCiv(CFG.getActiveCivInfoId());
         }
      });
      int tier2_H = CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4;
      int tier2_W = (menuW - CFG.PADD * 4 - 2 - CFG.PADD * 2) / 3;
      menuElements.add(
         new TextIcon_Horizontal(
            "3.2",
            CFG.FONT_BOLD_SMALL,
            Images.topMovementPoints,
            CFG.PADD * 2 + tier2_W * 2 + CFG.PADD * 2,
            CFG.PADD * 3 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * 3 + CFG.PADD + CFG.graphCircleDraw.getWidth() + CFG.PADD * 2,
            tier2_W,
            tier2_H,
            CFG.PADD * 4
         ) {
            @Override
            public Color getColorE(boolean isActive) {
               return isActive ? CFG.COLOR_MOVEMENT_ACTIVE : (this.getIsHovered() ? CFG.COLOR_MOVEMENT_HOVER : CFG.COLOR_MOVEMENT);
            }

            @Override
            public void buildElemHover() {
               try {
                  List<MEHover_2E> nElements = new ArrayList<>();
                  List<ME_Hover_2Type> nData = new ArrayList<>();
                  nData.add(new ME_Hover_2Type_Flag_Big(CFG.getActiveCivInfoId(), 0, CFG.PADD));
                  nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("MovementPoints") + ": ", CFG.COLOR_HOVER_TITLE));
                  nData.add(new ME_Hover_2Type_Text_Big("" + CFG.core.getCiv(CFG.getActiveCivInfoId()).getMovemPoints() / 10.0F, CFG.COLOR_MOVEMENT));
                  nData.add(new ME_Hover_2Type_Image_Big(Images.topMovementPoints, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Space());
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("BaseValue") + ": "));
                  nData.add(new ME_Hover_2Type_Text("+" + CFG.gameAction.getMovementPoints_BaseValue(CFG.getActiveCivInfoId()) / 10.0F, CFG.COLOR_POSITIVE));
                  nData.add(new ME_Hover_2Type_Image(Images.topMovementPoints, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("CivilizationSize") + ": "));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        ""
                           + (CFG.gameAction.getMovementPoints_FromCivSize(CFG.getActiveCivInfoId()) == 0 ? "" : "+")
                           + CFG.gameAction.getMovementPoints_FromCivSize(CFG.getActiveCivInfoId()) / 10.0F,
                        CFG.gameAction.getMovementPoints_FromCivSize(CFG.getActiveCivInfoId()) == 0 ? CFG.COLOR_NEUTRAL : CFG.COLOR_POSITIVE
                     )
                  );
                  nData.add(new ME_Hover_2Type_Flag(CFG.getActiveCivInfoId(), CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("Technology") + ": "));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        ""
                           + (CFG.gameAction.getMovementPoints_FromTechnology(CFG.getActiveCivInfoId()) == 0 ? "" : "+")
                           + CFG.gameAction.getMovementPoints_FromTechnology(CFG.getActiveCivInfoId()) / 10.0F,
                        CFG.gameAction.getMovementPoints_FromTechnology(CFG.getActiveCivInfoId()) == 0 ? CFG.COLOR_NEUTRAL : CFG.COLOR_POSITIVE
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  nData.add(new ME_Hover_2Type_Text(CFG.lang.get("TechnologyPoints") + ": "));
                  nData.add(
                     new ME_Hover_2Type_Text(
                        ""
                           + (CFG.gameAction.getMovementPoints_TechnologyPoints(CFG.getActiveCivInfoId()) == 0 ? "" : "+")
                           + CFG.gameAction.getMovementPoints_TechnologyPoints(CFG.getActiveCivInfoId()) / 10.0F,
                        CFG.gameAction.getMovementPoints_TechnologyPoints(CFG.getActiveCivInfoId()) == 0 ? CFG.COLOR_NEUTRAL : CFG.COLOR_POSITIVE
                     )
                  );
                  nData.add(new ME_Hover_2Type_Image(Images.technology, CFG.PADD, 0));
                  nElements.add(new MEHover_2E(nData));
                  nData.clear();
                  this.menuElemHover = new ME_Hover_v2(nElements);
               } catch (IndexOutOfBoundsException var3) {
               }
            }
         }
      );
      menuElements.add(
         new TextIcon_Horizontal(
            "0.84",
            CFG.FONT_BOLD_SMALL,
            Images.technology,
            CFG.PADD * 2 + tier2_W + CFG.PADD,
            CFG.PADD * 3 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * 3 + CFG.PADD + CFG.graphCircleDraw.getWidth() + CFG.PADD * 2,
            tier2_W,
            tier2_H,
            CFG.PADD * 4
         ) {
            @Override
            public void buildElemHover() {
               this.menuElemHover = CFG.core.getHover_TechnologyLevel(CFG.getActiveCivInfoId());
            }

            @Override
            public void actionElemPPM() {
               CFG.menus.rebuildInGame_Technology(CFG.getActiveCivInfoId());
            }

            @Override
            public Color getColorE(boolean isActive) {
               return isActive ? CFG.COLOR_TEXT_GRAY_NS_ACTIVE : (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS_HOVER : CFG.COLOR_TECHNOLOGY);
            }
         }
      );
      menuElements.add(
         new TextCivInfo("", CFG.PADD * 2, CFG.PADD * 3 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * 4 + CFG.PADD + CFG.graphCircleDraw.getWidth() + CFG.PADD * 2) {
            @Override
            public boolean getVisibleE() {
               return false;
            }
         }
      );
      menuElements.add(
         new TextIcon_Horizontal(
            "11k",
            CFG.FONT_BOLD_SMALL,
            Images.economy,
            CFG.PADD * 2,
            CFG.PADD * 3 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * 3 + CFG.PADD + CFG.graphCircleDraw.getWidth() + CFG.PADD * 2,
            tier2_W,
            tier2_H,
            CFG.PADD * 4
         ) {
            @Override
            public Color getColorE(boolean isActive) {
               return isActive ? CFG.COLOR_ECONOMY_ACTIVE : (this.getIsHovered() ? CFG.COLOR_ECONOMY_HOVER : CFG.COLOR_ECONOMY);
            }

            @Override
            public void buildElemHover() {
               this.menuElemHover = CFG.core.getHover_EcoOfCiv(CFG.getActiveCivInfoId());
            }
         }
      );
      menuElements.add(
         new TextLeftSide_Happiness(
            "", menuW - CFG.PADD * 2 - 2, menuElements.get(6).getPosY() + menuElements.get(6).getHeightE() - CFG.TEXT_HEIGHT_DEFAULT * 3 - CFG.PADD * 2
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.getActiveCivInfoId()));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Happiness") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Image_Big(CFG.getHappinessImage(CFG.core.getCiv(CFG.getActiveCivInfoId()).getHappiness()), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      int ideologyW = Math.max(
         CFG.BUTTON_W / 2,
         menuW - (IMGManager.getIMG(Images.noLeader).getWidth() + CFG.PADD * 7 + CFG.graphCircleDraw.getWidth() * 2 + CFG.graphCircleDraw.getWidth() / 2)
      );
      menuElements.add(
         new TextLeftSide_Ideology(
            "", menuW - CFG.PADD * 2 - 2, menuElements.get(6).getPosY() + menuElements.get(6).getHeightE() - CFG.TEXT_HEIGHT_DEFAULT * 2 - CFG.PADD, ideologyW
         ) {
            @Override
            public void buildElemHover() {
               this.menuElemHover = CFG.ideologiesMgr.getIdeologyHover(CFG.getActiveCivInfoId());
            }
         }
      );
      menuElements.add(
         new TextLeftSide_Stability(
            "", menuW - CFG.PADD * 2 - 2, menuElements.get(6).getPosY() + menuElements.get(6).getHeightE() - CFG.TEXT_HEIGHT_DEFAULT * 4 - CFG.PADD * 3
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.getActiveCivInfoId()));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("Stability") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Image_Big(Images.diploStability, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Space());
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("TotalAssimilationCount") + ": "));
               nData.add(
                  new ME_Hover_2Type_Text(
                     "" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.aACS), CFG.COLOR_TEXT_NUM_OF_PROVINCES
                  )
               );
               nData.add(new ME_Hover_2Type_Image(Images.diploStability, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               nData.add(new ME_Hover_2Type_Text(CFG.lang.get("TotalAssimilationCost") + ": "));
               nData.add(new ME_Hover_2Type_Text("" + CFG.getNumberWthSpaces("" + CFG.core.getCiv(CFG.getActiveCivInfoId()).civGD.aACSG), CFG.COLOR_GOLD));
               nData.add(new ME_Hover_2Type_Image(Images.topGold(), CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.add(
         new TextLeftSide_Religion(
            "", menuW - CFG.PADD * 2 - 2, menuElements.get(6).getPosY() + menuElements.get(6).getHeightE() - CFG.TEXT_HEIGHT_DEFAULT, ideologyW
         ) {
            @Override
            public void buildElemHover() {
               this.menuElemHover = CFG.religionManager.getReligionHover(this.getCurr(), CFG.getActiveCivInfoId());
            }
         }
      );
      menuElements.add(
         new TextLeftSide_Nukes(
            "", menuW - CFG.PADD * 2 - 2, menuElements.get(6).getPosY() + menuElements.get(6).getHeightE() - CFG.TEXT_HEIGHT_DEFAULT * 3 - CFG.PADD * 2
         ) {
            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Flag_Big(CFG.getActiveCivInfoId()));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("AtomicBombs") + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(this.getTextE(), CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Image_Big(Images.nuke, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.add(
         new Button_Transparent(
            0, 0, menuW, menuElements.get(menuElements.size() - 6).getPosY() + menuElements.get(menuElements.size() - 6).getHeightE() + CFG.PADD, true
         )
      );
      int tempPosY = ButtonFlagBig.getButtonH() + CFG.PADD * 4 + IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 3;
      this.initMenu(
         null,
         AoCGame.LEFT,
         tempPosY,
         menuW,
         Math.min(
            CFG.GAMEHEIGHT - tempPosY - CFG.map.getMpB().getMinimapHeight() - CFG.PADD * 2 - CFG.BUTTON_H - CFG.PADD,
            menuElements.get(menuElements.size() - 1).getHeightE() + CFG.PADD
         ),
         menuElements,
         false,
         false
      );
      this.updateLang();

      try {
         float fScale = (this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2.0F)
            / IMGManager.getIMG(Images.noLeader).getHeight();
         this.getMenuElem(1).setPosX((int)(IMGManager.getIMG(Images.noLeader).getWidth() * fScale + CFG.PADD * 2));
         this.getMenuElem(6).setPosX((int)(IMGManager.getIMG(Images.noLeader).getWidth() * fScale + CFG.PADD * 2));
      } catch (Exception var11) {
      }
   }

   @Override
   public void updateLang() {
      this.getMenuElem(0).setTextE(CFG.lang.get("Population"));
      this.getMenuElem(2).setTextE(CFG.lang.get("Capital"));
      this.getMenuElem(4).setTextE(CFG.lang.get("LargestCity"));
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
            true
         );
      this.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(Color.WHITE);
      CFG.drawRect_InfoBox_Left(
         oSB,
         this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + iTranslateX,
         this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD + iTranslateY,
         this.getWidthM() - CFG.PADD * 2,
         this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2
      );

      try {
         float fScale = 1.0F;
         if (!CFG.activeCivLeader.isEmpty()) {
            if (CFG.leaderTime + CFG.leaderFrame < CFG.currentTimeMillis) {
               CFG.leaderFrameID++;
               CFG.leaderTime = CFG.currentTimeMillis;
               if (CFG.leaderFrameID >= CFG.leaderFrameSize) {
                  CFG.leaderFrameID = 0;
               }
            }

            try {
               fScale = (this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2.0F)
                  / CFG.activeCivLeader.get(CFG.leaderFrameID).getHeight();
               CFG.activeCivLeader
                  .get(CFG.leaderFrameID)
                  .draw(
                     oSB,
                     this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                     this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD + 1 + iTranslateY,
                     (int)(CFG.activeCivLeader.get(CFG.leaderFrameID).getWidth() * fScale),
                     this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.575F));
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                     this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD - IMGManager.getIMG(Images.gradient).getHeight() + 1 + iTranslateY,
                     (int)(CFG.activeCivLeader.get(CFG.leaderFrameID).getWidth() * fScale),
                     CFG.PADD
                  );
               IMGManager.getIMG(Images.gradient)
                  .drawO(
                     oSB,
                     this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                     this.getMenuPosY()
                        + this.getMenuElem(0).getPosY()
                        - CFG.PADD
                        - IMGManager.getIMG(Images.gradient).getHeight()
                        + 1
                        + (this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2)
                        - CFG.PADD
                        + iTranslateY,
                     (int)(CFG.activeCivLeader.get(CFG.leaderFrameID).getWidth() * fScale),
                     CFG.PADD,
                     false,
                     true
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                     this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD - IMGManager.getIMG(Images.sliderGradient).getHeight() + 1 + iTranslateY,
                     CFG.PADD,
                     this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     this.getPosX()
                        + this.getMenuElem(0).getPosXE()
                        - CFG.PADD
                        + 1
                        + (int)(CFG.activeCivLeader.get(CFG.leaderFrameID).getWidth() * fScale)
                        - CFG.PADD
                        + iTranslateX,
                     this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD - IMGManager.getIMG(Images.sliderGradient).getHeight() + 1 + iTranslateY,
                     CFG.PADD,
                     this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2,
                     true,
                     false
                  );
               oSB.setColor(new Color(CFG.COLOR_TEXT_NUM_OF_PROVINCES.r, CFG.COLOR_TEXT_NUM_OF_PROVINCES.g, CFG.COLOR_TEXT_NUM_OF_PROVINCES.b, 0.175F));
               CFG.drawRect(
                  oSB,
                  this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                  this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD + iTranslateY,
                  (int)(CFG.activeCivLeader.get(CFG.leaderFrameID).getWidth() * fScale) - 1,
                  this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2
               );
               oSB.setColor(Color.WHITE);
            } catch (Exception var7) {
            }
         } else {
            fScale = (this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2.0F)
               / IMGManager.getIMG(Images.noLeader).getHeight();
            IMGManager.getIMG(Images.noLeader)
               .draw(
                  oSB,
                  this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                  this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD + 1 + iTranslateY,
                  (int)(IMGManager.getIMG(Images.noLeader).getWidth() * fScale),
                  this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2
               );
            oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.575F));
            IMGManager.getIMG(Images.gradient)
               .drawO(
                  oSB,
                  this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                  this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD - IMGManager.getIMG(Images.gradient).getHeight() + 1 + iTranslateY,
                  (int)(IMGManager.getIMG(Images.noLeader).getWidth() * fScale),
                  CFG.PADD
               );
            IMGManager.getIMG(Images.gradient)
               .drawO(
                  oSB,
                  this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                  this.getMenuPosY()
                     + this.getMenuElem(0).getPosY()
                     - CFG.PADD
                     - IMGManager.getIMG(Images.gradient).getHeight()
                     + 1
                     + (this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2)
                     - CFG.PADD
                     + iTranslateY,
                  (int)(IMGManager.getIMG(Images.noLeader).getWidth() * fScale),
                  CFG.PADD,
                  false,
                  true
               );
            IMGManager.getIMG(Images.sliderGradient)
               .drawO(
                  oSB,
                  this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
                  this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD - IMGManager.getIMG(Images.sliderGradient).getHeight() + 1 + iTranslateY,
                  CFG.PADD,
                  this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2
               );
            IMGManager.getIMG(Images.sliderGradient)
               .drawO(
                  oSB,
                  this.getPosX()
                     + this.getMenuElem(0).getPosXE()
                     - CFG.PADD
                     + 1
                     + (int)(IMGManager.getIMG(Images.noLeader).getWidth() * fScale)
                     - CFG.PADD
                     + iTranslateX,
                  this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD - IMGManager.getIMG(Images.sliderGradient).getHeight() + 1 + iTranslateY,
                  CFG.PADD,
                  this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2,
                  true,
                  false
               );
            oSB.setColor(new Color(CFG.COLOR_TEXT_NUM_OF_PROVINCES.r, CFG.COLOR_TEXT_NUM_OF_PROVINCES.g, CFG.COLOR_TEXT_NUM_OF_PROVINCES.b, 0.175F));
            CFG.drawRect(
               oSB,
               this.getPosX() + this.getMenuElem(0).getPosXE() - CFG.PADD + 1 + iTranslateX,
               this.getMenuPosY() + this.getMenuElem(0).getPosY() - CFG.PADD + iTranslateY,
               (int)(IMGManager.getIMG(Images.noLeader).getWidth() * fScale) - 1,
               this.getMenuElem(6).getPosY() + this.getMenuElem(6).getHeightE() - this.getMenuElem(0).getPosY() + CFG.PADD * 2 - 2
            );
            oSB.setColor(Color.WHITE);
         }
      } catch (Exception var8) {
      }

      CFG.drawRect_InfoBox_Left(
         oSB,
         this.getPosX() + this.getMenuElem(10).getPosXE() - CFG.PADD + iTranslateX,
         this.getMenuPosY() + this.getMenuElem(10).getPosY() - CFG.PADD + iTranslateY,
         this.getMenuElem(7).getPosXE() + this.getMenuElem(7).getWidthE() - this.getMenuElem(10).getPosXE() + CFG.PADD * 2,
         this.getMenuElem(10).getHeightE() + CFG.PADD * 2
      );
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
               true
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
      switch (iID) {
         case 0:
         case 1:
            Menu_InGame_View_PopulationCiv.civID = CFG.getActiveCivInfoId();
            CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_POPULATION_OF_CIV_MODE);
            if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_POPULATION_OF_CIV_MODE) {
               CFG.toastM.addM(CFG.lang.get("Population"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            }
            break;
         case 2:
         case 3:
            try {
               if (CFG.FOG_OF_WAR == 2) {
                  if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID())) {
                     CFG.map.getMpC().centerToProvID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID());
                     CFG.core.setActiveProvID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID());
                  }
               } else {
                  CFG.map.getMpC().centerToProvID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID());
                  CFG.core.setActiveProvID(CFG.core.getCiv(CFG.getActiveCivInfoId()).getCapitalProvID());
               }
            } catch (IndexOutOfBoundsException var4) {
            }
            break;
         case 4:
         case 5:
            try {
               int nLargestCity = CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(0);

               for (int i = 1; i < CFG.core.getCiv(CFG.getActiveCivInfoId()).getNumOfProvs(); i++) {
                  if (CFG.core.getProv(nLargestCity).getPop().getPops()
                     < CFG.core.getProv(CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(i)).getPop().getPops()) {
                     nLargestCity = CFG.core.getCiv(CFG.getActiveCivInfoId()).getProvID(i);
                  }
               }

               if (CFG.FOG_OF_WAR == 2) {
                  if (CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(nLargestCity)) {
                     CFG.map.getMpC().centerToProvID(nLargestCity);
                     CFG.core.setActiveProvID(nLargestCity);
                  }
               } else {
                  CFG.map.getMpC().centerToProvID(nLargestCity);
                  CFG.core.setActiveProvID(nLargestCity);
               }
            } catch (IndexOutOfBoundsException var5) {
            }
         case 6:
         case 7:
         default:
            break;
         case 8:
            CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_TECHNOLOGY_MODE, false);
            if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_TECHNOLOGY_MODE) {
               CFG.toastM.addM(CFG.lang.get("TechnologyLevel"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            }
            break;
         case 9:
         case 10:
            CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_ECONOMY_MODE);
            if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_ECONOMY_MODE) {
               CFG.toastM.addM(CFG.lang.get("Economy"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            }
            break;
         case 11:
            CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_HAPPINESS_MODE);
            if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_HAPPINESS_MODE) {
               CFG.toastM.addM(CFG.lang.get("Happiness"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            }
            break;
         case 12:
            CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_IDEOLOGIES_MODE);
            if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_IDEOLOGIES_MODE) {
               CFG.toastM.addM(CFG.lang.get("Governments"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            }
            break;
         case 13:
            CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_PROVINCE_STABILITY_MODE);
            if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_PROVINCE_STABILITY_MODE) {
               CFG.toastM.addM(CFG.lang.get("ProvinceStability"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            }
            break;
         case 14:
            CFG.mapModesManager.setActiveMapModeID(MapModesManager.VIEW_RELIGION_MODE);
            if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_RELIGION_MODE) {
               CFG.toastM.addM(CFG.lang.get("Religion"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            }
      }
   }

   @Override
   public void setVisibleM(boolean visible) {
      if (visible) {
         super.setVisibleM(visible);
      }
   }
}
