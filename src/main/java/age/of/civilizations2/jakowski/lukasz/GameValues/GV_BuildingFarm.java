package age.of.civilizations2.jakowski.lukasz.GameValues;

public class GV_BuildingFarm {
   public String[] FARM_NAMES = new String[]{"", "Farm", "VillageFarm", "LargeFarm", "AdvancedFarm", "MechanizedFarm"};
   public float[] FARM_BUILD_COST = new float[]{0.0F, 0.03125F, 0.03825F, 0.05575F, 0.0825F, 0.1075F};
   public int[] FARM_BUILD_MOVEMENT_COST = new int[]{0, 6, 7, 8, 9, 10};
   public float[] FARM_GROWTH_RATE_BONUS = new float[]{0.0F, 0.08F, 0.16F, 0.24F, 0.32F, 0.4F};
   public float[] FARM_TECHNOLOGY_LEVEL = new float[]{0.0F, 0.15F, 0.3F, 0.4F, 0.55F, 0.7F};
   public int[] FARM_CONSTRUCTION = new int[]{0, 1, 2, 3, 4, 5};
   public float FARM_EXTRA_COST_PER_FARM = 0.00215F;
   public float FARM_COST_DEVELOPMENT_MODIFIER = 0.015F;
}
