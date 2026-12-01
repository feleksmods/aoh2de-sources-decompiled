package age.of.civilizations2.jakowski.lukasz.GameValues;

public class GV_BuildingWorkshop {
   public String[] WORKSHOP_NAMES = new String[]{"", "SmallWorkshop", "Workshop", "ManufacturingHall"};
   public float[] WORKSHOP_BUILD_COST = new float[]{0.0F, 0.0515F, 0.1F, 0.15F};
   public int[] WORKSHOP_BUILD_MOVEMENT_COST = new int[]{0, 18, 24, 30};
   public float[] WORKSHOP_INCOME_PRODUCTION = new float[]{0.0F, 0.06F, 0.1F, 0.15F};
   public float[] WORKSHOP_TECHNOLOGY_LEVEL = new float[]{0.0F, 0.4F, 0.65F, 0.8F};
   public int[] WORKSHOP_CONSTRUCTION = new int[]{0, 2, 3, 3};
   public float WORKSHOP_EXTRA_COST_PER_WORKSHOP = 0.002675F;
   public float WORKSHOP_COST_DEVELOPMENT_MODIFIER = 0.025F;
}
