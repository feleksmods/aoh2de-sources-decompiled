package age.of.civilizations2.jakowski.lukasz.MenuE_HoverP;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.IMGManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;

public class ME_Hover_v2 implements ME_Hover {
   private List<MEHover_2E> lElements;
   private int iElementsSize = 0;
   public static long ANIMATION_TIME;
   public static float ANIMATION_ALPHA;
   public static float ANIMATION_PADDING;
   public static int ANIMATION_INTERVAL = 2450;
   public int iHeight = 0;
   public int iWidth = 0;
   public int iMaxWidth = 0;
   private int iWidthOver = 0;
   private int iScrollPosX = 0;
   private boolean backAnimation = true;
   private long lTime = 0L;

   public static final void resetAnimation() {
      ANIMATION_TIME = System.currentTimeMillis();
      ANIMATION_ALPHA = 0.01F;
      ANIMATION_PADDING = CFG.PADD;
   }

   public static final void resetAnimation_2() {
      ANIMATION_TIME = System.currentTimeMillis();
      ANIMATION_ALPHA = 0.3F;
      ANIMATION_PADDING = CFG.PADD;
   }

   public ME_Hover_v2(List<MEHover_2E> nElements) {
      this.lElements = nElements;
      this.iElementsSize = this.lElements.size();
      this.iWidth = 0;

      for (int i = 0; i < this.iElementsSize; i++) {
         if (this.lElements.get(i).getWidth() > CFG.GAMEWIDTH - CFG.PADD * 2
            && this.lElements.get(i).getWidth() - CFG.GAMEWIDTH - CFG.PADD * 2 > this.iWidthOver) {
            this.iWidthOver = this.lElements.get(i).getWidth() - CFG.GAMEWIDTH - CFG.PADD * 2;
         }
      }

      if (this.iWidthOver > 0) {
         this.iScrollPosX = this.iWidthOver + CFG.PADD * 10;
         this.lTime = System.currentTimeMillis();
      }

      for (int i = 0; i < this.iElementsSize; i++) {
         if (this.lElements.get(i).getWidth() > this.iWidth) {
            this.iWidth = this.lElements.get(i).getWidth();
         }
      }

      for (int i = 0; i < this.iElementsSize; i++) {
         if (this.lElements.get(i).getWidth() > this.iMaxWidth) {
            this.iMaxWidth = this.lElements.get(i).getWidth();
         }
      }

      this.iWidth = this.iWidth + CFG.PADD * 6;
      this.iHeight = CFG.PADD * 4;

      for (int i = 0; i < this.iElementsSize; i++) {
         this.iHeight = this.iHeight + this.lElements.get(i).getHeight() + CFG.PADD;
      }

      this.iHeight = this.iHeight - CFG.PADD * 2;
   }

   @Override
   public final void draw(SpriteBatch oSB, int nPosX, int nPosY) {
      nPosX = (int)(nPosX + ANIMATION_PADDING);
      if (nPosX + this.iWidth > CFG.GAMEWIDTH - CFG.PADD) {
         nPosX = CFG.GAMEWIDTH - this.iWidth - CFG.PADD;
      }

      if (nPosY < 0) {
         nPosY = CFG.PADD;
      } else if (nPosY + this.iHeight > CFG.GAMEHEIGHT) {
         nPosY = CFG.GAMEHEIGHT - this.iHeight - CFG.PADD;
      }

      this.drawHover(oSB, nPosX, nPosY);
   }

   @Override
   public final void drawAlwaysOverM(SpriteBatch oSB, int nPosX, int nPosY) {
      nPosX = (int)(nPosX + ANIMATION_PADDING);
      nPosX += CFG.PADD;
      nPosY = nPosY - this.iHeight - CFG.PADD;
      if (nPosX + this.iWidth > CFG.GAMEWIDTH - CFG.PADD) {
         nPosX = CFG.GAMEWIDTH - this.iWidth - CFG.PADD;
      }

      if (nPosY < 0) {
         nPosY = CFG.PADD;
      } else if (nPosY + this.iHeight > CFG.GAMEHEIGHT) {
         nPosY = CFG.GAMEHEIGHT - this.iHeight - CFG.PADD;
      }

      this.drawHover(oSB, nPosX, nPosY);
   }

   @Override
   public final void drawAlwaysOverMobile(SpriteBatch oSB, int nPosX, int nPosY) {
      nPosX = (int)(nPosX + ANIMATION_PADDING);
      nPosX -= this.iWidth / 4;
      nPosY = nPosY - this.iHeight - CFG.PADD * 4;
      if (nPosX < CFG.PADD) {
         nPosX = CFG.PADD;
      }

      if (nPosX + this.iWidth > CFG.GAMEWIDTH - CFG.PADD) {
         nPosX = CFG.GAMEWIDTH - this.iWidth - CFG.PADD;
      }

      if (nPosY < 0) {
         nPosY = CFG.PADD;
      } else if (nPosY + this.iHeight > CFG.GAMEHEIGHT) {
         nPosY = CFG.GAMEHEIGHT - this.iHeight - CFG.PADD;
      }

      this.drawHover(oSB, nPosX, nPosY);
   }

   @Override
   public final void drawAlwaysBelowMEH(SpriteBatch oSB, int nPosX, int nPosY) {
      nPosX = (int)(nPosX + ANIMATION_PADDING);
      nPosX += CFG.PADD;
      nPosY += CFG.PADD;
      if (nPosX + this.iWidth > CFG.GAMEWIDTH - CFG.PADD) {
         nPosX = CFG.GAMEWIDTH - this.iWidth - CFG.PADD;
      }

      if (nPosY < 0) {
         nPosY = CFG.PADD;
      } else if (nPosY + this.iHeight > CFG.GAMEHEIGHT) {
         nPosY = CFG.GAMEHEIGHT - this.iHeight - CFG.PADD;
      }

      this.drawHover(oSB, nPosX, nPosY);
   }

   @Override
   public final void drawProvinceInfo(SpriteBatch oSB, int nPosX, int nPosY) {
      nPosX = (int)(nPosX + ANIMATION_PADDING);
      this.drawHover(oSB, nPosX, nPosY);
   }

   public final int getScrollPosX() {
      if (this.iWidthOver > 0) {
         if (this.backAnimation) {
            if (this.lTime + 1500L < System.currentTimeMillis() && this.iScrollPosX-- < -CFG.PADD) {
               this.backAnimation = !this.backAnimation;
               this.lTime = System.currentTimeMillis();
            }
         } else if (this.lTime + 1000L < System.currentTimeMillis() && this.iScrollPosX++ > this.iWidthOver + CFG.PADD * 10) {
            this.backAnimation = !this.backAnimation;
            this.lTime = System.currentTimeMillis();
         }

         CFG.setRenderO(true);
         return this.iScrollPosX;
      } else {
         return 0;
      }
   }

   @Override
   public final void drawHover(SpriteBatch oSB, int nPosX, int nPosY) {
      int tempScrollX = this.getScrollPosX();
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, ANIMATION_ALPHA));
      CFG.drawRect_NewGameBoxDefault(oSB, nPosX + tempScrollX, nPosY, this.iWidth, this.iHeight);
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.15F * ANIMATION_ALPHA));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX + tempScrollX, nPosY + 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), this.iWidth, 1);
      IMGManager.getIMG(Images.line32Off1)
         .drawO(oSB, nPosX + tempScrollX, nPosY + this.iHeight - 2 - IMGManager.getIMG(Images.line32Off1).getHeight(), this.iWidth, 1);
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, ANIMATION_ALPHA));
      nPosY += CFG.PADD;

      for (int i = 0; i < this.iElementsSize; i++) {
         this.lElements.get(i).draw(oSB, nPosX + tempScrollX + CFG.PADD * 3, nPosY, ANIMATION_ALPHA, this.iMaxWidth);
         nPosY += CFG.PADD + this.lElements.get(i).getHeight();
      }

      oSB.setColor(Color.WHITE);
   }

   @Override
   public final void drawHoverWithoutAnim(SpriteBatch oSB, int nPosX, int nPosY) {
      int tempScrollX = this.getScrollPosX();
      if (nPosY + this.iHeight > CFG.GAMEHEIGHT - CFG.PADD * 2) {
         nPosY = CFG.GAMEHEIGHT - CFG.PADD * 2 - this.iHeight;
      }

      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
      CFG.drawRect_NewGameBoxEDGE(oSB, nPosX + tempScrollX, nPosY, this.iWidth, this.iHeight);
      oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.15F));
      IMGManager.getIMG(Images.line32Off1).drawO(oSB, nPosX + tempScrollX, nPosY + 1 - IMGManager.getIMG(Images.line32Off1).getHeight(), this.iWidth, 1);
      IMGManager.getIMG(Images.line32Off1)
         .drawO(oSB, nPosX + tempScrollX, nPosY + this.iHeight - 2 - IMGManager.getIMG(Images.line32Off1).getHeight(), this.iWidth, 1);
      nPosY += CFG.PADD;
      oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));

      for (int i = 0; i < this.iElementsSize; i++) {
         this.lElements.get(i).draw(oSB, nPosX + tempScrollX + CFG.PADD * 3, nPosY, 1.0F, this.iMaxWidth);
         nPosY += CFG.PADD + this.lElements.get(i).getHeight();
      }

      oSB.setColor(Color.WHITE);
   }
}
