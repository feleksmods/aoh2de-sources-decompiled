package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Scenario_GameData_Diplomacy2 implements Serializable {
   private static final long serialVersionUID = 0L;
   private List<Scenario_GameData_Diplomacy_AlliancesData> lAlliances;
   private List<Scenario_GameData_Diplomacy_Data> lRelations;
   private List<Scenario_GameData_Diplomacy_Data> lPacts;
   private List<Scenario_GameData_Diplomacy_VassalsData> lVassals;
   private List<Scenario_GameData_Diplomacy_Data> lMilitaryAccess;
   private List<Scenario_GameData_Diplomacy_Data> lDefensivePacts;
   private List<Scenario_GameData_Diplomacy_Data> lGuarantee;
   private List<Scenario_GameData_Diplomacy_Data> lTruces;

   public final void buildData() {
      this.lAlliances = new ArrayList<>();
      this.lRelations = new ArrayList<>();
      this.lPacts = new ArrayList<>();
      this.lVassals = new ArrayList<>();
      this.lMilitaryAccess = new ArrayList<>();
      this.lDefensivePacts = new ArrayList<>();
      this.lGuarantee = new ArrayList<>();
      this.lTruces = new ArrayList<>();

      for (int i = 1; i < CFG.core.getAlliancesSize(); i++) {
         this.lAlliances
            .add(
               new Scenario_GameData_Diplomacy_AlliancesData(
                  CFG.core.getAlliance(i).getAllianceName(),
                  new Color_GameData(
                     CFG.core.getAlliance(i).getColorOfAlliance().getR(),
                     CFG.core.getAlliance(i).getColorOfAlliance().getG(),
                     CFG.core.getAlliance(i).getColorOfAlliance().getB()
                  )
               )
            );

         for (int j = 0; j < CFG.core.getAlliance(i).getCivilizationsSize(); j++) {
            this.lAlliances.get(i - 1).addCiv(CFG.core.getAlliance(i).getCivilization(j));
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize(); i++) {
         for (int j = 1; j < CFG.core.getCivsSize(); j++) {
            if (i != j) {
               if (CFG.core.getCivRelationOfCivB(i, j) != 0.0F) {
                  this.lRelations.add(new Scenario_GameData_Diplomacy_Data(i, j, (int)CFG.core.getCivRelationOfCivB(i, j)));
               }

               if (CFG.core.getGuarantee(i, j) > 0) {
                  this.lGuarantee.add(new Scenario_GameData_Diplomacy_Data(i, j, CFG.core.getGuarantee(i, j)));
               }

               if (CFG.core.getMilitaryAccess(i, j) > 0) {
                  this.lMilitaryAccess.add(new Scenario_GameData_Diplomacy_Data(i, j, CFG.core.getMilitaryAccess(i, j)));
               }
            }
         }

         if (CFG.core.getCiv(i).getCivId() != CFG.core.getCiv(i).getPuppetOfCiv()) {
            this.lVassals.add(new Scenario_GameData_Diplomacy_VassalsData(CFG.core.getCiv(i).getCivId(), CFG.core.getCiv(i).getPuppetOfCiv()));
         }
      }

      for (int i = 1; i < CFG.core.getCivsSize() - 1; i++) {
         for (int j = i + 1; j < CFG.core.getCivsSize(); j++) {
            if (CFG.core.getCivNonAggressionPact(i, j) > 0) {
               this.lPacts.add(new Scenario_GameData_Diplomacy_Data(i, j, CFG.core.getCivNonAggressionPact(i, j)));
            }

            if (CFG.core.getDefensivePact(i, j) > 0) {
               this.lDefensivePacts.add(new Scenario_GameData_Diplomacy_Data(i, j, CFG.core.getDefensivePact(i, j)));
            }

            if (CFG.core.getCivTruce(i, j) > 0) {
               this.lTruces.add(new Scenario_GameData_Diplomacy_Data(i, j, CFG.core.getCivTruce(i, j)));
            }
         }
      }
   }

   public final List<Scenario_GameData_Diplomacy_AlliancesData> getAlliances() {
      return this.lAlliances;
   }

   public final List<Scenario_GameData_Diplomacy_Data> getRelations() {
      return this.lRelations;
   }

   public final List<Scenario_GameData_Diplomacy_Data> getPacts() {
      return this.lPacts;
   }

   public final List<Scenario_GameData_Diplomacy_Data> getTruces() {
      return this.lTruces;
   }

   public final List<Scenario_GameData_Diplomacy_VassalsData> getVassals() {
      return this.lVassals;
   }

   public final List<Scenario_GameData_Diplomacy_Data> getGuarantee() {
      return this.lGuarantee;
   }

   public final List<Scenario_GameData_Diplomacy_Data> getMilitaryAccess() {
      return this.lMilitaryAccess;
   }

   public final List<Scenario_GameData_Diplomacy_Data> getDefensivePacts() {
      return this.lDefensivePacts;
   }
}
