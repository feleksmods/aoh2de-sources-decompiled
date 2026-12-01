package age.of.civilizations2.jakowski.lukasz.Save;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilization;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

public class Save_CivDiplo_GameData implements Serializable {
   private static final long serialVersionUID = 0L;
   public List<Save_CivDiploInfo_GameData> lNonAggressionPacts = new ArrayList<>();
   public List<Save_CivDiploInfo_GameData> lTruce = new ArrayList<>();
   public List<Save_CivDiploInfo_GameData> lDefensivePact = new ArrayList<>();
   public List<Save_CivDiploInfo_GameData> lGuarantee = new ArrayList<>();
   public List<Save_CivDiploInfo_GameData> lMilitaryAccess = new ArrayList<>();

   public Save_CivDiplo_GameData(int nCivID) {
      for (Entry<Integer, Civilization.DiplomacyData> entry : CFG.core.getCiv(nCivID).nonAggressionPact.entrySet()) {
         this.lNonAggressionPacts.add(new Save_CivDiploInfo_GameData(entry.getValue().iCivID, entry.getValue().iTurnID));
      }

      for (Entry<Integer, Civilization.DiplomacyData> entry : CFG.core.getCiv(nCivID).truce.entrySet()) {
         this.lTruce.add(new Save_CivDiploInfo_GameData(entry.getValue().iCivID, entry.getValue().iTurnID));
      }

      for (Entry<Integer, Civilization.DiplomacyData> entry : CFG.core.getCiv(nCivID).defensivePact.entrySet()) {
         this.lDefensivePact.add(new Save_CivDiploInfo_GameData(entry.getValue().iCivID, entry.getValue().iTurnID));
      }

      for (Entry<Integer, Civilization.DiplomacyData> entry : CFG.core.getCiv(nCivID).guarantee.entrySet()) {
         this.lGuarantee.add(new Save_CivDiploInfo_GameData(entry.getValue().iCivID, entry.getValue().iTurnID));
      }

      for (Entry<Integer, Civilization.DiplomacyData> entry : CFG.core.getCiv(nCivID).militaryAccess.entrySet()) {
         this.lMilitaryAccess.add(new Save_CivDiploInfo_GameData(entry.getValue().iCivID, entry.getValue().iTurnID));
      }
   }
}
