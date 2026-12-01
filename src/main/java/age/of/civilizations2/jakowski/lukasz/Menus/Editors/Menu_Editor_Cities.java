package age.of.civilizations2.jakowski.lukasz.Menus.Editors;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.City;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.Menu;
import age.of.civilizations2.jakowski.lukasz.View;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Description;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_LR_Line;
import age.of.civilizations2.jakowski.lukasz.Button.Classic.Button_Classic_Remove;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.Title.TitleM;
import age.of.civilizations2.jakowski.lukasz.Z_Other.DialogType;
import age.of.civilizations2.jakowski.lukasz.Z_Other.ST.sUM;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Menu_Editor_Cities extends Menu {
   private List<String> lTags;

   public Menu_Editor_Cities() {
      List<MenuElemUI> menuElements = new ArrayList<>();
      menuElements.add(new Button_Classic_LR_Line(null, -1, 0, 0, CFG.GAMEWIDTH, CFG.BUTTON_H, true));
      menuElements.add(
         new Button_Classic_Description(
            CFG.map.getMapAuthor(CFG.map.getActiveMapIDN()),
            CFG.lang.get("MapType") + ": " + CFG.map.getMapName(CFG.map.getActiveMapIDN()),
            (int)(50.0F * CFG.GUI_SCALE),
            0,
            CFG.PADD,
            CFG.GAMEWIDTH,
            CFG.BUTTON_H,
            true
         )
      );
      menuElements.add(new Button_Classic_LR_Line(null, -1, 0, CFG.BUTTON_H + CFG.PADD * 2, CFG.GAMEWIDTH, CFG.BUTTON_H, true));
      this.lTags = new ArrayList<>();

      try {
         FileHandle tempFileT = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "cities/" + "Age_of_Civilizations");
         String tempT = tempFileT.readString();
         String[] tagsSPLITED = tempT.split(";");

         for (int i = 0; i < tagsSPLITED.length; i++) {
            this.lTags.add(tagsSPLITED[i]);
         }
      } catch (GdxRuntimeException var8) {
      }

      for (int i = 0; i < this.lTags.size(); i++) {
         FileHandle fileData = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "cities/" + this.lTags.get(i));

         try {
            City nData = (City)CFG.deserialize(fileData.readBytes());
            menuElements.add(
               new Button_Classic(
                  nData.getCityName(),
                  (int)(50.0F * CFG.GUI_SCALE),
                  0,
                  CFG.BUTTON_H * (i + 2) + CFG.PADD * (i + 3),
                  CFG.GAMEWIDTH - CFG.BUTTON_W,
                  CFG.BUTTON_H,
                  true
               )
            );
            menuElements.add(
               new Button_Classic_Remove(CFG.GAMEWIDTH - CFG.BUTTON_W, CFG.BUTTON_H * (i + 2) + CFG.PADD * (i + 3), CFG.BUTTON_W, CFG.BUTTON_H, true) {
                  @Override
                  public void buildElemHover() {
                     List<MEHover_2E> nElements = new ArrayList<>();
                     List<ME_Hover_2Type> nDatax = new ArrayList<>();
                     nDatax.add(new ME_Hover_2Type_Text(CFG.lang.get("Delete")));
                     nElements.add(new MEHover_2E(nDatax));
                     nDatax.clear();
                     this.menuElemHover = new ME_Hover_v2(nElements);
                  }
               }
            );
         } catch (ClassNotFoundException var6) {
         } catch (IOException var7) {
         }
      }

      this.initMenuWithBackButton(
         new TitleM(null, CFG.BUTTON_H * 3 / 4, false, false), 0, CFG.BUTTON_H * 3 / 4, CFG.GAMEWIDTH, CFG.GAMEHEIGHT - CFG.BUTTON_H * 3 / 4, menuElements
      );
      this.updateLang();
   }

   @Override
   public void updateLang() {
      this.getMenuElem(0).setTextE(CFG.lang.get("Back"));
      this.getMenuElem(2).setTextE(CFG.lang.get("CreateaCity"));
      this.getTitleM().setText(CFG.lang.get("CitiesEditor") + " - Age of History 2: Definitive Edition");
   }

   @Override
   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
      super.beginClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      super.drawMenuM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
      CFG.map
         .getIcon(CFG.map.getActiveMapIDN())
         .drawO(
            oSB,
            this.getMenuElem(1).getTextPosElem() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
            this.getMenuElem(1).getPosY()
               + this.getMenuElem(1).getHeightE() / 2
               - CFG.map.getIcon(CFG.map.getActiveMapIDN()).getHeight()
               - CFG.CIV_FLAG_HEIGHT / 2
               + this.getMenuPosY()
               + iTranslateY,
            CFG.CIV_FLAG_WIDTH,
            CFG.CIV_FLAG_HEIGHT
         );
      int i = 0;

      for (int iSize = this.lTags.size() * 2; i < iSize; i += 2) {
         if (this.getMenuElem(i + 3).getIsInView()) {
            CFG.fontMain.get(0).getData().setScale(0.7F);
            CFG.drawTextDefault(
               oSB,
               this.lTags.get(i / 2),
               this.getMenuElem(i + 3).getTextPosElem() + this.getMenuElem(i + 3).getTextWidthU() + CFG.PADD + iTranslateX,
               this.getMenuElem(i + 3).getPosY()
                  + this.getMenuElem(i + 3).getHeightE() / 2
                  + CFG.TEXT_HEIGHT_DEFAULT / 2
                  - (int)(CFG.TEXT_HEIGHT_DEFAULT * 0.7F)
                  + this.getMenuPosY()
                  + iTranslateY,
               CFG.COLOR_BUTTON_EXTRA_DESCRIPTION
            );
            CFG.fontMain.get(0).getData().setScale(1.0F);
         }
      }

      super.endClipM(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
   }

   public int getImageWidth(int image) {
      return sUM.sUT.getImageWidth(image);
   }

   public int getImageHeight(int image) {
      return sUM.sUT.getImageHeight(image);
   }

   @Override
   public final void actionEL(int iID) {
      switch (iID) {
         case 0:
            this.onBackPressed();
            return;
         case 1:
            CFG.backToMenu = View.eEDITOR_CITIES;
            CFG.menus.setMenuID(View.eSELECT_MAP_TYPE);
            return;
         case 2:
            CFG.backToMenu = View.eEDITOR_CITIES;
            CFG.EDITOR_ACTIVE_GAMEDATA_TAG = System.currentTimeMillis() + CFG.extraRandomTag();
            CFG.editorCity = new City("", -1, -1, Images.city3);
            CFG.core.setActiveProvID(-1);
            CFG.menus.setMenuID(View.eCC);
            CFG.updateKeyboard_Actions();
            return;
         default:
            if ((iID - 3) % 2 == 0) {
               CFG.EDITOR_ACTIVE_GAMEDATA_TAG = this.lTags.get((iID - 3) / 2);
               FileHandle fileData = FileManager.loadFile("map/" + CFG.map.getFileActiveMapPath() + "data/" + "cities/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);

               try {
                  CFG.editorCity = (City)CFG.deserialize(fileData.readBytes());
                  CFG.editorCity.setCityLevel(CFG.getEditorCityLevel(CFG.editorCity.getCityLevel()));
                  CFG.core
                     .setProvinceID(
                        CFG.map.getMpC().getPX() + CFG.editorCity.getPoX() * CFG.map.getMpB().getMapSc3(),
                        CFG.map.getMpC().getPY() + CFG.editorCity.getPosY() * CFG.map.getMpB().getMapSc3()
                     );
                  if (CFG.core.getActiveProvID() >= 0) {
                     CFG.map.getMpC().centerToProvID(CFG.core.getActiveProvID());
                  }
               } catch (ClassNotFoundException var4) {
               } catch (IOException var5) {
               }

               CFG.menus.setMenuID(View.eCC);
               CFG.updateKeyboard_Actions();
               CFG.menus.getCreateCity_UpdateSaveButton();
            } else {
               CFG.EDITOR_ACTIVE_GAMEDATA_TAG = this.lTags.get((iID - 3) / 2);
               CFG.setDialogType(DialogType.REMOVE_CITY);
            }
      }
   }

   @Override
   public void onBackPressed() {
      CFG.menus.setMenuID(View.eEDITOR);
      CFG.menus.setBackAnimation(true);
   }
}
