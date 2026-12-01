package age.of.civilizations2.jakowski.lukasz.Menus.GrowthRate;

import age.of.civilizations2.jakowski.lukasz.AoCGame;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameAction;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.SFXManager;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Build.Button_Build_Text;
import age.of.civilizations2.jakowski.lukasz.Button.Diplomacy.Action.Button_DiplomacyAction;
import age.of.civilizations2.jakowski.lukasz.Button.GameN.Population.ButtonN_Pop;
import age.of.civilizations2.jakowski.lukasz.Button.View.Button_View_GrowthRate;
import age.of.civilizations2.jakowski.lukasz.Civilizations.Construction.ConstructionType;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.BuildingsManager;
import age.of.civilizations2.jakowski.lukasz.MapA.Mode.MapModesManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Image_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text_Big;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Menus.Build.Menu_InGame_Build_Farm;
import age.of.civilizations2.jakowski.lukasz.Menus.Civilization.Menu_InGame_Civ_Decisions;
import age.of.civilizations2.jakowski.lukasz.Menus.Z_Rest2.Menu_InGame_View_Army;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextBuildTitle;
import age.of.civilizations2.jakowski.lukasz.TextB.Texts.TextScale;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM_TextSmall;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_InGame_View_GrowthRate extends Menu {
   public static long lTime = 0L;
   public static boolean hideAnimation = true;
   private int iCivID = 0;

   public Menu_InGame_View_GrowthRate() {
      int tempW = CFG.CIV_INFO_MENU_WIDTH;
      int tY = 0;
      List<MenuElemUI> menuElements = new ArrayList<>();
      this.iCivID = CFG.getActiveCivInfo_BasedOnActiveProvinceID(CFG.core.getActiveProvID());
      int extraW = CFG.BUTTON_W * 3 / 4;
      if (this.iCivID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()) {
         tempW += extraW;
      }

      List<Integer> tempProvincesSorted = new ArrayList<>();
      List<Integer> tempProvs = new ArrayList<>();

      for (int i = 0; i < CFG.core.getCiv(this.iCivID).getNumOfProvs(); i++) {
         if (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(CFG.core.getCiv(this.iCivID).getProvID(i))) {
            tempProvs.add(CFG.core.getCiv(this.iCivID).getProvID(i));
         }
      }

      while (!tempProvs.isEmpty()) {
         int tBest = 0;

         for (int i = 1; i < tempProvs.size(); i++) {
            if (CFG.core.getProv(tempProvs.get(tBest)).getGrowthRate_Pop_WithFarm_WithTerrain()
               < CFG.core.getProv(tempProvs.get(i)).getGrowthRate_Pop_WithFarm_WithTerrain()) {
               tBest = i;
            }
         }

         tempProvincesSorted.add(tempProvs.get(tBest));
         tempProvs.remove(tBest);
      }

      menuElements.add(
         new Button_DiplomacyAction(
            Images.popGrowth,
            CFG.map.getMapName_Just(CFG.map.getActiveMapIDN()) + ": " + CFG.lang.get("GrowthRate"),
            0,
            0,
            tY,
            tempW,
            Menu_InGame_Civ_Decisions.getButtonH(),
            true
         ) {
            @Override
            public void actionElem(int iID) {
               CFG.menus.setVisible_InGame_ViewGrowthRateAll(true);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.map.getMapName_Just(CFG.map.getActiveMapIDN()) + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("TopCivilizations"), CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Image_Big(Images.popGrowth, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setCurr(0);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      menuElements.add(
         new Button_DiplomacyAction(
            Images.popGrowth,
            CFG.map.getMapName_Just(CFG.map.getActiveMapIDN()) + ": " + CFG.lang.get("TopProvinces"),
            0,
            0,
            tY,
            tempW,
            Menu_InGame_Civ_Decisions.getButtonH(),
            true
         ) {
            @Override
            public void actionElem(int iID) {
               CFG.menus.setVisible_InGame_ViewGrowthRateProvinces(true);
            }

            @Override
            public void buildElemHover() {
               List<MEHover_2E> nElements = new ArrayList<>();
               List<ME_Hover_2Type> nData = new ArrayList<>();
               nData.add(new ME_Hover_2Type_Text_Big(CFG.map.getMapName_Just(CFG.map.getActiveMapIDN()) + ": "));
               nData.add(new ME_Hover_2Type_Text_Big(CFG.lang.get("TopProvinces"), CFG.COLOR_HOVER_TITLE));
               nData.add(new ME_Hover_2Type_Image_Big(Images.popGrowth, CFG.PADD, 0));
               nElements.add(new MEHover_2E(nData));
               nData.clear();
               this.menuElemHover = new ME_Hover_v2(nElements);
            }
         }
      );
      menuElements.get(menuElements.size() - 1).setCurr(1);
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      menuElements.add(
         new TextBuildTitle(CFG.lang.get("Civilization"), -1, 0, tY, tempW, CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD * 4) {
            @Override
            public Color getColor(boolean isActive) {
               return isActive
                  ? CFG.COLOR_TEXT_GRAY_NS_HOVER
                  : (this.getIsClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_GRAY_NS : Color.WHITE) : new Color(0.78F, 0.78F, 0.78F, 0.7F));
            }
         }
      );
      tY += menuElements.get(menuElements.size() - 1).getHeightE();
      if (!tempProvincesSorted.isEmpty()) {
         menuElements.add(
            new ButtonN_Pop(
               new Color(
                  CFG.core.getCiv(this.iCivID).getR() / 255.0F,
                  CFG.core.getCiv(this.iCivID).getG() / 255.0F,
                  CFG.core.getCiv(this.iCivID).getB() / 255.0F,
                  1.0F
               ),
               CFG.core.getCiv(this.iCivID).getCivName(),
               this.iCivID,
               CFG.lang.get("AverageGrowthRate") + ": ",
               CFG.core.countAvarageGrowthRate(this.iCivID) + "%",
               Images.popGrowth,
               CFG.COLOR_NEUTRAL,
               0,
               tY,
               tempW
            ) {
               @Override
               public void actionElem(int iID) {
                  CFG.menus.setVisible_InGame_ViewGrowthRateAll(true);
               }
            }
         );
         tY += menuElements.get(menuElements.size() - 1).getHeightE();

         for (int i = 0; i < tempProvincesSorted.size(); i++) {
            boolean investButton = CFG.core.getProv(tempProvincesSorted.get(i)).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId();
            menuElements.add(
               new Button_View_GrowthRate(
                  i,
                  i
                     + 1
                     + ". "
                     + (
                        CFG.core.getProv(tempProvincesSorted.get(i)).getName().length() > 0
                           ? CFG.core.getProv(tempProvincesSorted.get(i)).getName()
                           : CFG.core.getCiv(this.iCivID).getCivName()
                     )
                     + ": ",
                  tempProvincesSorted.get(i),
                  0,
                  tY,
                  tempW + (investButton ? -extraW : 0),
                  (CFG.SPECTATOR_MODE || CFG.core.isAlly(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId(), this.iCivID))
                     && CFG.core.getCiv(this.iCivID).isInConstruction(tempProvincesSorted.get(i), ConstructionType.FARM) > 0
               ) {
                  @Override
                  public void actionElem(int iID) {
                     if (CFG.gameAction.getActiveTurnStateID() != GameAction.TurnStates.INPUT_ORDERS
                        || this.getCurr() != CFG.core.getActiveProvID()
                        || !BuildingsManager.canBuildFarm_Terrain(this.getCurr())
                        || CFG.core.getProv(this.getCurr()).getCivId() != CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                        || CFG.core.getCiv(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()).isInConstruction(this.getCurr(), ConstructionType.FARM) > 0) {
                        CFG.core.setActiveProvID(this.getCurr());
                        CFG.map.getMpC().centerToProvID(CFG.core.getActiveProvID());
                        if (CFG.core.getProv(CFG.core.getActiveProvID()).getName().length() > 0) {
                           CFG.toastM.addM(CFG.core.getProv(CFG.core.getActiveProvID()).getName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                        }
                     } else if (this.getCurr() >= 0) {
                        CFG.menus.rebuildInGame_BuildFarm(this.getCurr());
                     }
                  }
               }
            );
            if (investButton) {
               menuElements.add(
                  new Button_Build_Text(">>", tempW - extraW, tY, extraW, Menu_InGame_View_Army.getButtonHeight(), true, tempProvincesSorted.get(i)) {
                     @Override
                     public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
                        if (this.getIsHovered()) {
                           IMGManager.getIMG(Images.bFarm)
                              .draw(
                                 oSB,
                                 this.getPosXE() + this.getWidthE() / 2 - IMGManager.getIMG(Images.bFarm).getWidth() / 2 + iTranslateX,
                                 this.getPosY() + this.getHeightE() / 2 - IMGManager.getIMG(Images.bFarm).getHeight() / 2 + iTranslateY
                              );
                        } else {
                           super.drawTextE(oSB, iTranslateX, iTranslateY, isActive);
                        }
                     }

                     @Override
                     public void actionElem(int iID) {
                        if (CFG.core.getProv(this.getCurr()).getCivId() == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
                           && !CFG.core.getProv(this.getCurr()).isOccupied()) {
                           int actionDone = 0;
                           if (BuildingsManager.constructFarm(this.getCurr(), CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId())) {
                              actionDone++;
                              CFG.gameAction.updateInGame_ProvinceInfo();
                              if (CFG.menus.getInGame_ProvincemMore_Visible()) {
                                 CFG.menus.setVisible_InGame_ProvinceMore(true, true);
                              }

                              if (CFG.mapModesManager.getActiveMapModeID() == MapModesManager.VIEW_GROWTH_RATE_MODE) {
                                 CFG.core.getProv(this.getCurr()).viewBool = true;
                                 if (CFG.menus.getVisible_InGame_View_Stats()) {
                                    CFG.menus.setVisible_InGame_ViewGrowthRate(true);
                                 }
                              }

                              CFG.SFXManager.playSound(SFXManager.SFX_FARM);
                           }

                           if (actionDone > 0) {
                              CFG.menus.updateInGameTopAll(CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId());
                              CFG.toastM.addM(CFG.lang.get("Done") + ": " + actionDone, CFG.COLOR_POSITIVE);
                              CFG.toastM.setTimeInView(3500);
                           }
                        }
                     }

                     @Override
                     public void buildElemHover() {
                        this.menuElemHover = Menu_InGame_Build_Farm.getHoverFarm(this.getCurr());
                     }
                  }
               );
               menuElements.get(menuElements.size() - 1).setCurr((i + 1) % 2);
            }

            tY += menuElements.get(menuElements.size() - 1).getHeightE();
         }
      } else {
         menuElements.add(new TextScale(CFG.lang.get("NoData"), -1, 0, tY, tempW, CFG.BUTTON_H * 3 / 4, 0.75F));
         tY += menuElements.get(menuElements.size() - 1).getHeightE();
      }

      this.initMenu(
         new TitleM_TextSmall(CFG.lang.get("GrowthRate"), CFG.BUTTON_H * 3 / 5, false, false) {
            @Override
            public void drawT(SpriteBatch oSB, int iTranslateX, int nPosX, int nPosY, int nWidth, boolean sliderMenuIsActive) {
               IMGManager.getIMG(Images.gameTopEdgeTitle)
                  .draw2O(
                     oSB,
                     Menu_InGame_View_GrowthRate.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GrowthRate.this.getPosY() - Core.PADDING - IMGManager.getIMG(Images.gameTopEdgeTitle).getHeight() - this.getHeightT(),
                     Menu_InGame_View_GrowthRate.this.getWidthM() + 2 + Core.PADDING,
                     this.getHeightT() + Core.PADDING,
                     true,
                     false
                  );
               oSB.setColor(
                  new Color(
                     CFG.core.getCiv(Menu_InGame_View_GrowthRate.this.iCivID).getR() / 255.0F,
                     CFG.core.getCiv(Menu_InGame_View_GrowthRate.this.iCivID).getG() / 255.0F,
                     CFG.core.getCiv(Menu_InGame_View_GrowthRate.this.iCivID).getB() / 255.0F,
                     0.165F
                  )
               );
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
               oSB.setColor(
                  new Color(
                     CFG.core.getCiv(Menu_InGame_View_GrowthRate.this.iCivID).getR() / 255.0F,
                     CFG.core.getCiv(Menu_InGame_View_GrowthRate.this.iCivID).getG() / 255.0F,
                     CFG.core.getCiv(Menu_InGame_View_GrowthRate.this.iCivID).getB() / 255.0F,
                     0.375F
                  )
               );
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
               oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
               IMGManager.getIMG(Images.pix255)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GrowthRate.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GrowthRate.this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight(),
                     Menu_InGame_View_GrowthRate.this.getWidthM()
                  );
               oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GrowthRate.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GrowthRate.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight(),
                     Menu_InGame_View_GrowthRate.this.getWidthM(),
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
               IMGManager.getIMG(Images.line32Off1)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GrowthRate.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GrowthRate.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.line32Off1).getHeight()
                        - 1,
                     Menu_InGame_View_GrowthRate.this.getWidthM(),
                     1
                  );
               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F));
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GrowthRate.this.getPosX() + iTranslateX,
                     Menu_InGame_View_GrowthRate.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Menu_InGame_View_GrowthRate.this.getWidthM() / 4,
                     1
                  );
               IMGManager.getIMG(Images.sliderGradient)
                  .drawO(
                     oSB,
                     Menu_InGame_View_GrowthRate.this.getPosX()
                        + Menu_InGame_View_GrowthRate.this.getWidthM()
                        - Menu_InGame_View_GrowthRate.this.getWidthM() / 4
                        + iTranslateX,
                     Menu_InGame_View_GrowthRate.this.getPosY()
                        - IMGManager.getIMG(Images.pix255).getHeight()
                        - IMGManager.getIMG(Images.sliderGradient).getHeight(),
                     Menu_InGame_View_GrowthRate.this.getWidthM() / 4,
                     1,
                     true,
                     false
                  );
               oSB.setColor(Color.WHITE);
               IMGManager.getIMG(Images.popGrowth)
                  .drawO(
                     oSB,
                     nPosX + CFG.PADD * 2 + iTranslateX,
                     Menu_InGame_View_GrowthRate.this.getPosY() - this.getHeightT() / 2 - IMGManager.getIMG(Images.popGrowth).getHeight() / 2
                  );
               Renderer.drawText(
                  oSB,
                  CFG.FONT_BOLD_SMALL,
                  this.getText(),
                  nPosX + nWidth / 2 - this.getTextWidth() / 2 + iTranslateX,
                  nPosY - this.getHeightT() + this.getHeightT() / 2 + 1 - this.getTextHeight() / 2,
                  Color.WHITE
               );
            }
         },
         AoCGame.LEFT,
         IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 3 + CFG.BUTTON_H * 3 / 5,
         tempW,
         Math.min(
            tY + 1,
            CFG.isAndroid() && !CFG.LANDSCAPE
               ? (CFG.GAMEHEIGHT - (IMGManager.getIMG(Images.topFlagBG).getHeight() + CFG.PADD * 3 + CFG.BUTTON_H * 3 / 4 + (CFG.PADD * 2 + CFG.BUTTON_H) * 2))
                  / 2
               : CFG.GAMEHEIGHT
                  - (
                     IMGManager.getIMG(Images.topFlagBG).getHeight()
                        + CFG.PADD * 3
                        + CFG.BUTTON_H * 3 / 4
                        + (GameValues.gvInGame.MAP_MODES_MENUS_TO_PROVINCE_INFO ? (CFG.PADD * 2 + CFG.BUTTON_H) * 2 : 0)
                  )
         ),
         menuElements,
         false,
         true
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
   }

   @Override
   public void drawScrollPos(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (sliderMenuIsActive) {
         super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      }
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      if (lTime + GameValues.gvInGame.MENUS_ANIMATION_TIME >= System.currentTimeMillis()) {
         if (hideAnimation) {
            iTranslateX -= (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - lTime) / GameValues.gvInGame.MENUS_ANIMATION_TIME));
         } else {
            iTranslateX += -this.getWidthM()
               + (int)(this.getWidthM() * ((float)(System.currentTimeMillis() - lTime) / GameValues.gvInGame.MENUS_ANIMATION_TIME));
         }

         CFG.setRenderO(true);
      } else if (hideAnimation) {
         super.setVisibleM(false);
         return;
      }

      IMGManager.getIMG(Images.gameTopEdgeLine)
         .draw2O(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.gameTopEdgeLine).getHeight() + iTranslateY,
            this.getWidthM() + 2 + Core.PADDING,
            this.getHeightM() + CFG.PADD,
            true,
            true
         );
      oSB.setColor(new Color(0.09803922F, 0.05882353F, 0.37254903F, 0.25F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, this.getWidthM(), CFG.PADD * 4
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, this.getWidthM(), CFG.PADD * 2
         );
      oSB.setColor(Color.WHITE);
      super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
      IMGManager.getIMG(Images.pix255)
         .drawO(
            oSB, this.getPosX() + iTranslateX, this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() + this.getHeightM() + CFG.PADD, this.getWidthM()
         );
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4F));
      IMGManager.getIMG(Images.sliderGradient)
         .drawO(
            oSB,
            this.getPosX() + iTranslateX,
            this.getPosY() - IMGManager.getIMG(Images.pix255).getHeight() - IMGManager.getIMG(Images.sliderGradient).getHeight() + this.getHeightM() + CFG.PADD,
            this.getWidthM(),
            1
         );
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
      IMGManager.getIMG(Images.pix255).drawO(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeightM() + CFG.PADD, this.getWidthM() + 2);
      oSB.setColor(Color.WHITE);
   }

   @Override
   public void actionEL(int iID) {
      this.getMenuElem(iID).actionElem(iID);
   }

   @Override
   public void setVisibleM(boolean visible) {
      if (visible) {
         super.setVisibleM(visible);
         this.setHideAnimation(false);
      } else {
         this.setHideAnimation(true);
      }
   }

   public final void setHideAnimation(boolean nHideAnimation) {
      if (nHideAnimation != hideAnimation) {
         if (lTime > System.currentTimeMillis() - GameValues.gvInGame.MENUS_ANIMATION_TIME) {
            lTime = System.currentTimeMillis() - (GameValues.gvInGame.MENUS_ANIMATION_TIME - (System.currentTimeMillis() - lTime));
         } else {
            lTime = System.currentTimeMillis();
         }

         CFG.setRenderO(true);
      }

      hideAnimation = nHideAnimation;
   }
}
