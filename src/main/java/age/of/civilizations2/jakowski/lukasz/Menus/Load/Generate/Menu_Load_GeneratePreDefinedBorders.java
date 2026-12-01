package age.of.civilizations2.jakowski.lukasz.Menus.Load.Generate;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Game_Scenarios;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_Load_GeneratePreDefinedBorders extends Menu {
   public Menu_Load_GeneratePreDefinedBorders() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = 0;
      CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = 1;
      CFG.core.setScenarioID(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1);
      CFG.core.loadScenario(true);
      this.initMenu(null, 0, 0, CFG.GAMEWIDTH, CFG.GAMEHEIGHT, menuElements);
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
      IMGManager.getIMG(Images.gradient).drawO(oSB, iTranslateX, -IMGManager.getIMG(Images.gradient).getHeight() + iTranslateY, CFG.GAMEWIDTH, CFG.PADD * 3);
      IMGManager.getIMG(Images.gradient)
         .drawO(
            oSB,
            iTranslateX,
            CFG.GAMEHEIGHT - IMGManager.getIMG(Images.gradient).getHeight() - CFG.PADD * 3 + iTranslateY,
            CFG.GAMEWIDTH,
            CFG.PADD * 3,
            false,
            true
         );
      CFG.drLOA(
         oSB,
         (int)(CFG.GAMEWIDTH * CFG.getLOAPAD()) + iTranslateX,
         CFG.GAMEHEIGHT - (int)(CFG.BUTTON_H * 0.8F) * 2 - CFG.PADD + iTranslateY,
         (int)(CFG.GAMEWIDTH * (1.0F - CFG.getLOAPAD() * 2.0F)),
         (int)(CFG.BUTTON_H * 0.8F),
         (float)CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 / (Game_Scenarios.SCENARIOS_SIZE + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapIDN()) * 2)
      );
      CFG.drawJakowskiGames_RIGHT_BOT(oSB, iTranslateX);
      new Thread(new Runnable() {
         @Override
         public void run() {
            Gdx.app.postRunnable(new Runnable() {
               @Override
               public void run() {
                  Menu_Load_GeneratePreDefinedBorders.this.loadData();
               }
            });
         }
      }).start();
      CFG.drawVersionLB(oSB, iTranslateX);
      CFG.setRenderO(true);
   }

   private final void loadData() {
      if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 < Game_Scenarios.SCENARIOS_SIZE) {
         if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 < CFG.core.getCivsSize()) {
            CFG.core.build_PreDefinedCivsBorders(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2);
            CFG.sLoading = CFG.lang.get("Loading") + " #" + CFG.core.getCiv(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2).getCivName();
            CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2++;
         } else {
            CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1++;
            CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = 1;
            if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 < Game_Scenarios.SCENARIOS_SIZE) {
               CFG.core.setScenarioID(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1);
               CFG.core.loadScenario(true);
            }
         }
      } else {
         CFG.sLoading = CFG.lang.get("Loading");
         CFG.menus.setMenuID(View.eMAP_EDITOR_EDIT);
         CFG.map.getMpC().centerToRandomMapPos();
      }
   }
}
