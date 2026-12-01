package age.of.civilizations2.jakowski.lukasz.Timelapse;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Timelapse_Stats_GameData implements Serializable {
   private static final long serialVersionUID = 0L;
   public List<List<Integer>> lPlayers_Treasury = new ArrayList<>();
   public List<List<Integer>> lPlayers_Income = new ArrayList<>();
   public List<List<Integer>> lPlayers_Expenses = new ArrayList<>();
   public List<List<Integer>> lPlayers_MilitarySpendings = new ArrayList<>();
   public List<List<Integer>> lPlayers_ArmySize = new ArrayList<>();
   public List<List<Integer>> lPlayers_Balance = new ArrayList<>();
   public List<List<Integer>> lPlayers_Happiness = new ArrayList<>();
   public List<List<Integer>> lPlayers_Stability = new ArrayList<>();
}
