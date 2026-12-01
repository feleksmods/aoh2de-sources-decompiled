package age.of.civilizations2.jakowski.lukasz.GameValues;

public class GV_BuildingLibrary {
   public String[] LIBRARY_NAMES = new String[]{"", "Library", "University", "ResearchLab"};
   public float[] LIBRARY_BUILD_COST = new float[]{0.0F, 0.03F, 0.061F, 0.11F};
   public int[] LIBRARY_BUILD_MOVEMENT_COST = new int[]{0, 8, 12, 16};
   public int[] LIBRARY_RESEARCH_PER_POPULATION = new int[]{0, 500, 250, 125};
   public float[] LIBRARY_TECH_LEVEL = new float[]{0.0F, 0.25F, 0.5F, 0.85F};
   public int[] LIBRARY_CONSTRUCTION = new int[]{0, 2, 3, 4};
   public float LIBRARY_EXTRA_COST_PER_LIBRARY = 0.00425F;
   public float LIBRARY_COST_DEVELOPMENT_MODIFIER = 0.135F;
}
