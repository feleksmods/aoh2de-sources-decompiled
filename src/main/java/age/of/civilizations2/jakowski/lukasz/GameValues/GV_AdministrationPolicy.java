package age.of.civilizations2.jakowski.lukasz.GameValues;

public class GV_AdministrationPolicy {
   public String[] POLICY_NAME = new String[]{
      "DecentralizedAdministration", "LimitedAdministration", "StandardAdministration", "CentralizedAdministration", "TotalStateControl"
   };
   public int DEFAULT_POLICY_ID = 2;
   public float[] POLICY_ICON_SCALE = new float[]{0.6F, 0.8F, 1.0F, 1.1F, 1.2F};
   public float[] POLICY_ACCEPTABLE_TAXATION = new float[]{-0.08F, -0.03F, 0.0F, 0.06F, 0.1F};
   public float[] POLICY_MIN_GOODS = new float[]{-0.06F, -0.04F, 0.0F, 0.02F, 0.05F};
   public float[] POLICY_MIN_INVESTMENTS = new float[]{-0.05F, -0.03F, 0.0F, 0.04F, 0.05F};
   public float[] POLICY_RESEARCH_COST = new float[]{-0.07F, -0.025F, 0.0F, 0.025F, 0.08F};
   public float[] POLICY_ADMINISTRATION_COST = new float[]{-0.05F, -0.02F, 0.0F, 0.02F, 0.04F};
   public float[] POLICY_INCOME_PRODUCTION = new float[]{-0.08F, -0.035F, 0.0F, 0.035F, 0.08F};
   public float[] POLICY_MILITARY_UPKEEP = new float[]{0.1F, 0.06F, 0.0F, -0.07F, -0.12F};
   public float CHANGE_COST_INCOME_TAXATION_PERC = 3.0F;
   public float CHANGE_COST_INCOME_PRODUCTION_PERC = 4.5F;
}
