package age.of.civilizations2.jakowski.lukasz.TextB.Texts;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Button.MenuElemUI;
import age.of.civilizations2.jakowski.lukasz.TextB.Text;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

public class TextScrollable extends Text {
   private Color textColor;
   private int iScrollPosX = 0;
   private boolean scrollRight = true;
   private long lTime;
   private float fTextScale = 1.0F;
   private boolean center = false;
   private TextScrollable.DrawText drawText;

   public TextScrollable(String sText, int iPosX, int iPosY, int iWidth, Color textColor) {
      this.init(sText, iPosX, iPosY, iWidth, 0, textColor, 1.0F, 0);
   }

   public TextScrollable(String sText, int iPosX, int iPosY, int iWidth, Color textColor, float nTextScale) {
      this.init(sText, iPosX, iPosY, iWidth, 0, textColor, nTextScale, 0);
   }

   public TextScrollable(String sText, int iPosX, int iPosY, int iWidth, int iHeight, Color textColor, float nTextScale) {
      this.init(sText, iPosX, iPosY, iWidth, iHeight, textColor, nTextScale, 0);
   }

   public TextScrollable(String sText, int iPosX, int iPosY, int iWidth, int iHeight, Color textColor, float nTextScale, int iTextPos) {
      this.init(sText, iPosX, iPosY, iWidth, iHeight, textColor, nTextScale, iTextPos);
   }

   private final void init(String sText, int iPosX, int iPosY, int iWidth, int iHeight, Color textColor, float nTextScale, int iTextPos) {
      this.typeOfMenuElemUI = MenuElemUI.TypeOfMenuElemUI.TEXT;
      this.iScrollPosX = iTextPos;
      this.fTextScale = nTextScale;
      this.center = iTextPos < 0;
      this.setPosX(iPosX);
      this.setPosY(iPosY);
      this.setWidthE(iWidth);
      if (iHeight > 0) {
         this.setHeightE(iHeight);
      }

      this.setTextE(sText);
      this.textColor = textColor;
      this.updateTextPosition();
      if (this.fTextScale != 1.0F) {
         this.drawText = new TextScrollable.DrawText() {
            @Override
            public void draw_Element(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
               CFG.fontMain.get(0).getData().setScale(TextScrollable.this.fTextScale);
               CFG.drawTextDefaultWithShadow(
                  oSB,
                  TextScrollable.this.getTextE(),
                  TextScrollable.this.getPosXE()
                     + (isActive && !TextScrollable.this.center ? TextScrollable.this.iScrollPosX : TextScrollable.this.textPosition.getTextPosition())
                     + iTranslateX,
                  TextScrollable.this.getPosY() + TextScrollable.this.getHeightE() / 2 - TextScrollable.this.iTextHeight / 2 + iTranslateY,
                  TextScrollable.this.getColor(isActive)
               );
               CFG.fontMain.get(0).getData().setScale(1.0F);
            }
         };
      } else {
         this.drawText = new TextScrollable.DrawText() {
            @Override
            public void draw_Element(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
               CFG.drawTextDefaultWithShadow(
                  oSB,
                  TextScrollable.this.getTextE(),
                  TextScrollable.this.getPosXE()
                     + (isActive && !TextScrollable.this.center ? TextScrollable.this.iScrollPosX : TextScrollable.this.textPosition.getTextPosition())
                     + iTranslateX,
                  TextScrollable.this.getPosY() + TextScrollable.this.getHeightE() / 2 - TextScrollable.this.iTextHeight / 2 + iTranslateY,
                  TextScrollable.this.getColor(isActive)
               );
            }
         };
      }
   }

   public void draw_StartClip(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      Rectangle clipBounds = new Rectangle(
         this.getPosXE() + iTranslateX, CFG.GAMEHEIGHT - this.getPosY() - iTranslateY, this.getWidthE(), -this.getHeightE() - CFG.PADD * 2
      );
      oSB.flush();
      ScissorStack.pushScissors(clipBounds);
   }

   public void draw_Element(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      this.drawText.draw_Element(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
   }

   public void draw_EndClip(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      try {
         oSB.flush();
         ScissorStack.popScissors();
      } catch (IllegalStateException var7) {
      }
   }

   @Override
   public void drawE(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
      this.draw_StartClip(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
      this.draw_Element(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
      this.draw_EndClip(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
   }

   @Override
   public Color getColor(boolean isActive) {
      return isActive
         ? CFG.COLOR_HOVER_TITLE
         : (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_HOVERED : (this.getIsClickable() ? this.textColor : new Color(0.78F, 0.78F, 0.78F, 0.7F)));
   }

   @Override
   public void setTextE(String sText) {
      this.sText = sText;

      try {
         CFG.fontMain.get(this.fontID).getData().setScale(this.fTextScale);
         CFG.glyphLay.setText(CFG.fontMain.get(this.fontID), sText);
         this.iTextWidth = (int)CFG.glyphLay.width;
         this.iTextHeight = (int)CFG.glyphLay.height;
         this.updateTextPosition();
         if (this.getHeightE() < this.iTextHeight) {
            this.setHeightE(this.iTextHeight);
         }
      } catch (NullPointerException var4) {
      }

      try {
         CFG.fontMain.get(this.fontID).getData().setScale(1.0F);
      } catch (Exception var3) {
      }
   }

   @Override
   public final void updateTextPosition() {
      if (this.getTextWidthU() > this.getWidthE() + CFG.PADD) {
         this.textPosition = new Text.TextPosition() {
            @Override
            public int getTextPosition() {
               if (TextScrollable.this.lTime + 35L <= System.currentTimeMillis()) {
                  if (TextScrollable.this.scrollRight) {
                     --TextScrollable.this.iScrollPosX;
                     if (TextScrollable.this.getWidthE() - TextScrollable.this.iScrollPosX >= TextScrollable.this.getTextWidthU() + CFG.PADD) {
                        TextScrollable.this.scrollRight = !TextScrollable.this.scrollRight;
                     }
                  } else {
                     ++TextScrollable.this.iScrollPosX;
                     if (TextScrollable.this.iScrollPosX == CFG.PADD) {
                        TextScrollable.this.scrollRight = !TextScrollable.this.scrollRight;
                     }
                  }

                  TextScrollable.this.lTime = System.currentTimeMillis();
                  CFG.setRenderO(true);
               }

               return TextScrollable.this.iScrollPosX;
            }
         };
      } else if (this.center) {
         this.textPosition = new Text.TextPosition() {
            @Override
            public int getTextPosition() {
               return TextScrollable.this.getWidthE() / 2 - TextScrollable.this.getTextWidthU() / 2;
            }
         };
      } else {
         this.textPosition = new Text.TextPosition() {
            @Override
            public int getTextPosition() {
               return 0;
            }
         };
      }

      this.iScrollPosX = 0;
      this.scrollRight = true;
   }

   @Override
   public int getCurr() {
      return this.iScrollPosX;
   }

   private interface DrawText {
      void draw_Element(SpriteBatch var1, int var2, int var3, boolean var4, boolean var5);
   }
}
