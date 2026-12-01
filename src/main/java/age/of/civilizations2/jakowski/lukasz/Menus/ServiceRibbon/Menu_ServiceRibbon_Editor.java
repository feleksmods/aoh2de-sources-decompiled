package age.of.civilizations2.jakowski.lukasz.Menus.ServiceRibbon;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.ServiceRibbon_GameData;
import age.of.civilizations2.jakowski.lukasz.ServiceRibbon_Overlay_GameData;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_LR;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_LR_Line;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Menu_ServiceRibbon_Editor extends Menu {
   public Menu_ServiceRibbon_Editor() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(new Button_Classic_LR_Line(null, -1, 0, CFG.PADD, CFG.GAMEWIDTH, CFG.BUTTON_H, true));

      for (int i = 0; i < CFG.serviceRibbonMgr.getSRSize(); i++) {
         menuElements.add(
            new Button_Classic_LR(
               "ID: " + CFG.serviceRibbonMgr.getTag(i),
               (int)(50.0F * CFG.GUI_SCALE),
               0,
               CFG.BUTTON_H * (i + 1) + CFG.PADD * (i + 2),
               CFG.GAMEWIDTH,
               CFG.BUTTON_H,
               true
            ) {
               @Override
               public void drawTextE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
                  CFG.fontMain.get(0).getData().setScale(0.8F);
                  if (isActive) {
                     CFG.drawTextDefault(
                        oSB,
                        this.getTextToDrawElem(),
                        this.getPosXE() + this.textPosition.getTextPosition() + iTranslateX,
                        this.getPosY() + (int)((this.getHeightE() - this.iTextHeight * 0.8F) / 2.0F) + iTranslateY,
                        this.getColorE(isActive)
                     );
                  } else {
                     CFG.drawTextDefaultWithShadow(
                        oSB,
                        this.getTextToDrawElem(),
                        this.getPosXE() + this.textPosition.getTextPosition() + iTranslateX,
                        this.getPosY() + (int)((this.getHeightE() - this.iTextHeight * 0.8F) / 2.0F) + iTranslateY,
                        this.getColorE(isActive)
                     );
                  }

                  CFG.fontMain.get(0).getData().setScale(1.0F);
               }
            }
         );
      }

      this.initMenu(null, 0, CFG.BUTTON_H * 3 / 4, CFG.GAMEWIDTH, CFG.GAMEHEIGHT - CFG.BUTTON_H * 3 / 4 - CFG.BUTTON_H - CFG.PADD, menuElements);
      this.updateLang();
      CFG.editorServiceRibbon_Colors = new ArrayList<>();
      int tempMax = 1;

      for (int i = 0; i < CFG.serviceRibbonMgr.getSRSize(); i++) {
         if (tempMax < CFG.serviceRibbonMgr.getSR(i).getSize()) {
            tempMax = CFG.serviceRibbonMgr.getSR(i).getSize();
         }
      }

      for (int i = 0; i < tempMax; i++) {
         CFG.editorServiceRibbon_Colors_Add();
      }
   }

   @Override
   public void updateLang() {
      this.getMenuElem(0).setTextE(CFG.lang.get("AddNewServiceRibbon"));
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      super.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      super.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      int i = 1;
      int tempWidth = CFG.SERVICE_RIBBON_WIDTH * 6 + CFG.PADD * 5;

      while (i < CFG.serviceRibbonMgr.getSRSize() + 1) {
         for (int j = 0; j < 6; j++) {
            CFG.serviceRibbonMgr
               .drawSRLevel(
                  oSB,
                  CFG.GAMEWIDTH / 2 - tempWidth / 2 + (CFG.SERVICE_RIBBON_WIDTH + CFG.PADD) * j + iTranslateX,
                  this.getMenuElem(i).getPosY() + this.getMenuElem(i).getHeightE() / 2 - CFG.SERVICE_RIBBON_HEIGHT / 2 + this.getMenuPosY(),
                  j,
                  0,
                  0,
                  i - 1,
                  CFG.editorServiceRibbon_Colors
               );
         }

         i++;
      }

      super.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   @Override
   public final void actionEL(int iID) {
      switch (iID) {
         case 0:
            CFG.EDITOR_ACTIVE_GAMEDATA_TAG = System.currentTimeMillis() + CFG.extraRandomTag();
            CFG.editorServiceRibbon_GameData = new ServiceRibbon_GameData();
            CFG.editorServiceRibbon_GameData.addServiceRibbonOverlay(new ServiceRibbon_Overlay_GameData(0, CFG.SERVICE_RIBBON_WIDTH, false));
            CFG.menus.setMenuID(View.eGAME_EDITOR_SERVICE_RIBBON_EDIT);
            break;
         default:
            CFG.EDITOR_ACTIVE_GAMEDATA_TAG = CFG.serviceRibbonMgr.getTag(iID - 1);
            FileHandle fileData = FileManager.loadFile("game/service_ribbons/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);

            try {
               CFG.editorServiceRibbon_GameData = (ServiceRibbon_GameData)CFG.deserialize(fileData.readBytes());
            } catch (ClassNotFoundException var4) {
            } catch (IOException var5) {
            }

            CFG.toastM.addM(CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            CFG.menus.setMenuID(View.eGAME_EDITOR_SERVICE_RIBBON_EDIT);
      }
   }
}
