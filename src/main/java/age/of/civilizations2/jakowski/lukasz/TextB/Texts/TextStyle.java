package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Renderer;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.TextB.Text;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class TextStyle extends MenuElemUI {
   public String sText = null;
   public int iTextWidth = -1;
   public int iTextHeight = -1;
   public int iTextPositionX;
   public Text.TextPosition textPosition;

   public TextStyle() {
   }

   public TextStyle(String sText, int iPosX, int iPosY) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.TEXT;
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setHeightE(CFG.TEXT_HEIGHT_DEFAULT);
      this.setTextE(sText);
      this.textPosition = new Text.TextPosition() {
         @Override
         public int getTextPosition() {
            return 0;
         }
      };
   }

   public TextStyle(String sText, int iPosX, int iPosY, int fontID) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.TEXT;
      this.fontID = fontID;
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setHeightE(CFG.TEXT_HEIGHT_DEFAULT);
      this.setTextE(sText);
      this.textPosition = new Text.TextPosition() {
         @Override
         public int getTextPosition() {
            return 0;
         }
      };
   }

   public TextStyle(String sText, int iTextPositionX, int iPosX, int iPosY, int iHeight) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.TEXT;
      this.iTextPositionX = iTextPositionX;
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setHeightE(iHeight);
      this.setTextE(sText);
      this.updateTextPosition();
   }

   public TextStyle(String sText, int iTextPositionX, int iPosX, int iPosY, int iHeight, float fontID) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.TEXT;
      this.fontID = (int)fontID;
      this.iTextPositionX = iTextPositionX;
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setHeightE(iHeight);
      this.setTextE(sText);
      this.updateTextPosition();
   }

   public TextStyle(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.TEXT;
      this.iTextPositionX = iTextPositionX;
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setWidthE(iWidth);
      this.setHeightE(iHeight);
      this.setTextE(sText);
      this.updateTextPosition();
   }

   public TextStyle(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int fontID) {
      this.fontID = fontID;
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.TEXT;
      this.iTextPositionX = iTextPositionX;
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setWidthE(iWidth);
      this.setHeightE(iHeight);
      this.setTextE(sText);
      this.updateTextPosition();
   }

   public void updateTextPosition() {
      if (this.iTextPositionX < 0) {
         this.textPosition = new Text.TextPosition() {
            @Override
            public int getTextPosition() {
               return TextStyle.this.getWidthE() / 2 - TextStyle.this.iTextWidth / 2;
            }
         };
      } else {
         this.textPosition = new Text.TextPosition() {
            @Override
            public int getTextPosition() {
               return TextStyle.this.iTextPositionX;
            }
         };
      }
   }

   public static void setText(final String s) {
      Core.addSimpleTask(new Core.SimpleTask(s) {
         @Override
         public void update() {
            try {
               if (s != null && s.length() > 0) {
                  CFG.glyphLay.setText(CFG.fontMain.get(0), s);
                  int iTextWidth = (int)CFG.glyphLay.width;
                  int iTextHeight = (int)CFG.glyphLay.height;
                  List<String> i = new ArrayList<>();
                  List<Color> j = new ArrayList<>();
                  i.add(this.taskKey);
                  j.add(new Color(0.7F, 0.21F, 0.13F, 1.0F));
                  CFG.toastM.addM(i, j);
               } else {
                  int iTextWidth = 0;
                  int iTextHeight = CFG.TEXT_HEIGHT_DEFAULT;
               }
            } catch (Exception ex) {
               CFG.LOG(ex);
            }
         }
      });
   }

   @Override
   public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      Renderer.drawTextWithShadow(
         oSB,
         this.fontID,
         this.sText,
         this.getPosXE() + this.textPosition.getTextPosition() + iTranslateX,
         this.getPosY() + (this.getHeightE() - this.getTextHeight()) / 2 + iTranslateY,
         this.getColor(isActive)
      );
   }

   public Color getColor(boolean isActive) {
      return isActive
         ? new Color(0.56F, 0.56F, 0.56F, 1.0F)
         : (
            this.getIsClickable()
               ? (this.getIsHovered() ? new Color(0.68F, 0.68F, 0.68F, 1.0F) : CFG.COLOR_BUTTON_MENU_TEXT)
               : new Color(0.78F, 0.78F, 0.78F, 0.7F)
         );
   }

   @Override
   public final String getTextE() {
      return this.sText;
   }

   @Override
   public void setTextE(String sText) {
      this.sText = sText;

      try {
         if (sText != null && sText.length() > 0) {
            CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), sText);
            this.iTextWidth = (int)CFG.glyphLay.width;
            this.iTextHeight = (int)CFG.glyphLay.height;
            if (super.getWidthE() < this.iTextWidth) {
               this.setWidthE(this.iTextWidth);
            }

            if (this.getHeightE() < this.iTextHeight) {
               this.setHeightE(this.iTextHeight);
            }
         } else {
            this.iTextWidth = 0;
            this.iTextHeight = CFG.TEXT_HEIGHT_DEFAULT;
         }
      } catch (Exception ex) {
         CFG.LOG(ex);
      }
   }

   @Override
   public int getTextWidthU() {
      return this.iTextWidth;
   }

   @Override
   public int getTextHeight() {
      return this.iTextHeight;
   }

   interface TextPosition {
      int getTextPosition();
   }
}
