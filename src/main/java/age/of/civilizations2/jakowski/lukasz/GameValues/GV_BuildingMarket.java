package age.of.civilizations2.jakowski.lukasz.GameValues;

public class GV_BuildingMarket {
   public String[] MARKET_NAMES = new String[]{"", "LocalMarket", "TownMarket", "TradeCenter"};
   public float[] MARKET_BUILD_COST = new float[]{0.0F, 0.0525F, 0.0925F, 0.1425F};
   public int[] MARKET_BUILD_MOVEMENT_COST = new int[]{0, 16, 20, 26};
   public float[] MARKET_INCOME_TAXATION = new float[]{0.0F, 0.06F, 0.12F, 0.18F};
   public float[] MARKET_TECHNOLOGY_LEVEL = new float[]{0.0F, 0.3F, 0.5F, 0.75F};
   public int[] MARKET_CONSTRUCTION = new int[]{0, 2, 3, 3};
   public float MARKET_EXTRA_COST_PER_MARKET = 0.002475F;
   public float MARKET_COST_DEVELOPMENT_MODIFIER = 0.02125F;
}
