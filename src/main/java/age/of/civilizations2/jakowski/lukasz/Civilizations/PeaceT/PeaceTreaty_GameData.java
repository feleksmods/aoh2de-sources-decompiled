package age.of.civilizations2.jakowski.lukasz.Civilizations.PeaceT;

import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PeaceTreaty_GameData implements Serializable {
   private static final long serialVersionUID = 0L;
   public int iWarID;
   public String WAR_TAG;
   public int TRUCE_LENGTH = GameValues.gvPeaceTreaty.PEACE_TREATY_DEFAULT_DURATION;
   public List<PeaceTreaty_Civs> civsDataDefenders = new ArrayList<>();
   public List<PeaceTreaty_Civs> civsDataAggressors = new ArrayList<>();
   public List<PeaceTreaty_Demands> civsDemandsDefenders = new ArrayList<>();
   public List<PeaceTreaty_Demands> civsDemandsAggressors = new ArrayList<>();
}
