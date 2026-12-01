package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Toast {
   public static final int TIME_INVIEW_SHORT = 1500;
   public static final int TIME_INVIEW_STANDARD = 2000;
   public static final int TIME_INVIEW_LONG = 2500;
   public static final int TIME_INVIEW_VERY_LONG = 3500;
   public static final int TIME_INVIEW_VERY_VERY_LONG = 4500;
   private static final float TIME_START_OPACITY_PERCENTAGE = 0.4F;
   private boolean inView = false;
   private List<String> lMessage = new ArrayList<>();
   private List<Integer> lMessageWidth = new ArrayList<>();
   private List<Color> lMessageColor = new ArrayList<>();
   private int iMessagesSize = 0;
   private int iMaxWidth = 0;
   private int iTimeInView = 2000;
   private long lTime = 0L;
   private float fAlpha = 1.0F;

   public final void draw(SpriteBatch oSB) {
      if (this.lTime + this.iTimeInView < System.currentTimeMillis()) {
         this.inView = false;
      } else if (this.lTime + (int)(this.iTimeInView * 0.4F) < System.currentTimeMillis()) {
         this.fAlpha = CFG.getColorStep(
            255, 0, (int)(System.currentTimeMillis() - this.lTime - (int)(this.iTimeInView * 0.4F)), this.iTimeInView - (int)(this.iTimeInView * 0.4F)
         );
         if (this.fAlpha < 0.0F) {
            this.fAlpha = 0.0F;
         }
      }

      oSB.setColor(1.0F, 1.0F, 1.0F, this.fAlpha);
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            this.getPosXT() - CFG.PADD * 3,
            this.getPosYT() - (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1) - CFG.PADD * 2 - IMGManager.getIMG(Images.gameBox).getHeight(),
            this.getWidthT() + CFG.PADD * 6 - IMGManager.getIMG(Images.gameBox).getWidth(),
            (int)Math.ceil((this.getHeightT() + CFG.PADD * 4 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1)) / 2.0F)
         );
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            this.getPosXT() + this.getWidthT() + CFG.PADD * 3 - IMGManager.getIMG(Images.gameBox).getWidth(),
            this.getPosYT() - (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1) - CFG.PADD * 2 - IMGManager.getIMG(Images.gameBox).getHeight(),
            IMGManager.getIMG(Images.gameBox).getWidth(),
            (int)Math.ceil((this.getHeightT() + CFG.PADD * 4 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1)) / 2.0F),
            true,
            false
         );
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            this.getPosXT() - CFG.PADD * 3,
            this.getPosYT()
               + this.getHeightT()
               + CFG.PADD * 2
               - (int)Math.floor((this.getHeightT() + CFG.PADD * 4 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1)) / 2.0F)
               - IMGManager.getIMG(Images.gameBox).getHeight(),
            this.getWidthT() + CFG.PADD * 6 - IMGManager.getIMG(Images.gameBox).getWidth(),
            (int)Math.floor((this.getHeightT() + CFG.PADD * 4 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1)) / 2.0F),
            false,
            true
         );
      IMGManager.getIMG(Images.gameBox)
         .draw2O(
            oSB,
            this.getPosXT() + this.getWidthT() + CFG.PADD * 3 - IMGManager.getIMG(Images.gameBox).getWidth(),
            this.getPosYT()
               + this.getHeightT()
               + CFG.PADD * 2
               - (int)Math.floor((this.getHeightT() + CFG.PADD * 4 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1)) / 2.0F)
               - IMGManager.getIMG(Images.gameBox).getHeight(),
            IMGManager.getIMG(Images.gameBox).getWidth(),
            (int)Math.floor((this.getHeightT() + CFG.PADD * 4 + (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1)) / 2.0F),
            true,
            true
         );

      try {
         for (int i = 0; i < this.iMessagesSize; i++) {
            try {
               CFG.drawTextDefault(
                  oSB,
                  this.lMessage.get(i),
                  CFG.GAMEWIDTH / 2 - this.lMessageWidth.get(i) / 2,
                  this.getPosYT() - (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1 - i),
                  new Color(this.lMessageColor.get(i).r, this.lMessageColor.get(i).g, this.lMessageColor.get(i).b, this.fAlpha)
               );
            } catch (Exception ex) {
               CFG.drawTextDefault(
                  oSB,
                  this.lMessage.get(i),
                  CFG.GAMEWIDTH / 2 - this.lMessageWidth.get(i) / 2,
                  this.getPosYT()
                     - (CFG.TEXT_HEIGHT_DEFAULT + CFG.PADD) * (this.iMessagesSize - 1 - i)
                     + (int)((CFG.TEXT_HEIGHT_DEFAULT - CFG.TEXT_HEIGHT_DEFAULT) / 2.0F),
                  new Color(0.925F, 0.925F, 0.925F, this.fAlpha)
               );
            }
         }
      } catch (Exception var5) {
      }

      oSB.setColor(Color.WHITE);
   }

   private final int getPosXT() {
      return CFG.GAMEWIDTH / 2 - this.iMaxWidth / 2;
   }

   private final int getPosYT() {
      return CFG.GAMEHEIGHT - CFG.PADD * 4 - CFG.TEXT_HEIGHT_DEFAULT;
   }

   private final int getWidthT() {
      return this.iMaxWidth;
   }

   private final int getHeightT() {
      return CFG.TEXT_HEIGHT_DEFAULT;
   }

   public final boolean getInView() {
      return this.inView;
   }

   public final void addM(boolean inView) {
      this.inView = inView;
   }

   public final void addM(String sMessage) {
      this.lMessage.clear();
      this.lMessageWidth.clear();
      this.lMessageColor.clear();
      this.lMessage.add(sMessage);
      CFG.glyphLay.setText(CFG.fontMain.get(0), sMessage);
      this.lMessageWidth.add((int)CFG.glyphLay.width);
      this.iMaxWidth = this.lMessageWidth.get(0);
      this.iMessagesSize = this.lMessage.size();
      this.addM();
   }

   public final void addM(String sMessage, Color tColor) {
      try {
         MenuManager.TOAST_TIME = CFG.currentTimeMillis;
         this.lMessage.clear();
         this.lMessageWidth.clear();
         this.lMessageColor.clear();
         this.lMessage.add(sMessage);
         this.lMessageColor.add(tColor);

         try {
            CFG.glyphLay.setText(CFG.fontMain.get(0), sMessage);
            this.lMessageWidth.add((int)CFG.glyphLay.width);
         } catch (Exception ex) {
            try {
               CFG.glyphLay.setText(CFG.fontMain.get(0), sMessage);
               this.lMessageWidth.add((int)CFG.glyphLay.width);
            } catch (Exception var5) {
            }
         }

         this.iMaxWidth = this.lMessageWidth.get(0);
         this.iMessagesSize = this.lMessage.size();
         this.addM();
      } catch (Exception var7) {
      }
   }

   public final void addM(List<String> nMessages) {
      MenuManager.TOAST_TIME = CFG.currentTimeMillis;
      this.lMessage.clear();
      this.lMessageWidth.clear();
      this.lMessageColor.clear();

      for (int i = 0; i < nMessages.size(); i++) {
         this.lMessage.add(nMessages.get(i));

         try {
            CFG.glyphLay.setText(CFG.fontMain.get(0), nMessages.get(i));
            this.lMessageWidth.add((int)CFG.glyphLay.width);
         } catch (Exception ex) {
            try {
               CFG.glyphLay.setText(CFG.fontMain.get(0), nMessages.get(i));
               this.lMessageWidth.add((int)CFG.glyphLay.width);
            } catch (Exception var5) {
            }
         }
      }

      this.iMaxWidth = 0;
      this.iMessagesSize = this.lMessage.size();

      for (int i = 0; i < this.iMessagesSize; i++) {
         if (this.iMaxWidth < this.lMessageWidth.get(i)) {
            this.iMaxWidth = this.lMessageWidth.get(i);
         }
      }

      this.addM();
   }

   public final void addM(List<String> nMessages, List<Color> nColor) {
      MenuManager.TOAST_TIME = CFG.currentTimeMillis;
      this.lMessage.clear();
      this.lMessageWidth.clear();
      this.lMessageColor = nColor;

      for (int i = 0; i < nMessages.size(); i++) {
         this.lMessage.add(nMessages.get(i));

         try {
            CFG.glyphLay.setText(CFG.fontMain.get(0), nMessages.get(i));
            this.lMessageWidth.add((int)CFG.glyphLay.width);
         } catch (Exception ex) {
            try {
               CFG.glyphLay.setText(CFG.fontMain.get(0), nMessages.get(i));
               this.lMessageWidth.add((int)CFG.glyphLay.width);
            } catch (Exception var6) {
            }
         }
      }

      this.iMaxWidth = 0;
      this.iMessagesSize = this.lMessage.size();

      for (int i = 0; i < this.iMessagesSize; i++) {
         if (this.iMaxWidth < this.lMessageWidth.get(i)) {
            this.iMaxWidth = this.lMessageWidth.get(i);
         }
      }

      this.addM();
   }

   private final void addM() {
      this.inView = true;
      this.fAlpha = 1.0F;
      this.lTime = System.currentTimeMillis();
      this.iTimeInView = 2000;
   }

   public final void setTimeInView(int iTimeInView) {
      this.iTimeInView = iTimeInView;
   }
}
