package age.of.civilizations2.jakowski.lukasz.MenuE_HoverP;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public interface ME_Hover {
   void draw(SpriteBatch var1, int var2, int var3);

   void drawAlwaysBelowMEH(SpriteBatch var1, int var2, int var3);

   void drawAlwaysOverM(SpriteBatch var1, int var2, int var3);

   void drawAlwaysOverMobile(SpriteBatch var1, int var2, int var3);

   void drawProvinceInfo(SpriteBatch var1, int var2, int var3);

   void drawHover(SpriteBatch var1, int var2, int var3);

   void drawHoverWithoutAnim(SpriteBatch var1, int var2, int var3);
}
