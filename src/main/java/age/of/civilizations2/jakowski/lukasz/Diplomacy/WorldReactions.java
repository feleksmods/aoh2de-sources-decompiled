package age.of.civilizations2.jakowski.lukasz.Diplomacy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import age.of.civilizations2.jakowski.lukasz.MapA.Distance;

public class WorldReactions {
   public static final void worldReactions(int iModifier, int iAggressorCivID, int iCivB) {
      if (GameValues.gvDiplomacy.USE_NEW_WORLD_REACTIONS) {
         if (GameValues.gvDiplomacy.WORLD_REACTIONS_VASSALS_REACT) {
            worldReactions_New(iModifier, iAggressorCivID, iCivB);
         } else {
            worldReactions_New_WithoutVassals(iModifier, iAggressorCivID, iCivB);
         }
      } else {
         for (int i = 1; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getNumOfProvs() > 0 && i != iAggressorCivID && i != iCivB && !CFG.core.getCivsAtWar(i, iAggressorCivID)) {
               float tDistance = Distance.getDistanceFromAToB_PercOfMax(CFG.core.getCiv(i).getCapitalProvID(), CFG.core.getCiv(iCivB).getCapitalProvID());
               float out = -(
                     tDistance < GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_LIMIT
                        ? iModifier / GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_BASE_IMPACT_DIVISOR * (1.0F - tDistance)
                        : 0.0F
                  )
                  + iModifier
                     * (
                        -(CFG.core.getCivRelationOfCivB(i, iCivB) + iModifier / GameValues.gvRelationsReactions.WORLD_REACTION_RELATION_SCALING_DIVISOR)
                           / 100.0F
                     )
                     * Math.max(1.0F - tDistance * GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_MULTIPLIER, 0.01F);
               out = Math.max(-GameValues.gvRelationsReactions.WORLD_REACTION_MAX_CHANGE, out);
               out = Math.min(GameValues.gvRelationsReactions.WORLD_REACTION_MAX_CHANGE, out);
               CFG.core
                  .setCivRelationOfCivB(
                     i,
                     iAggressorCivID,
                     CFG.core.getCivRelationOfCivB(i, iAggressorCivID) > GameValues.gvDiplomacy.RELATION_AT_WAR
                           && CFG.core.getCivRelationOfCivB(i, iAggressorCivID) + out <= GameValues.gvDiplomacy.RELATION_AT_WAR
                        ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                        : CFG.core.getCivRelationOfCivB(i, iAggressorCivID) + out
                  );
               CFG.core
                  .setCivRelationOfCivB(
                     iAggressorCivID,
                     i,
                     CFG.core.getCivRelationOfCivB(iAggressorCivID, i) > GameValues.gvDiplomacy.RELATION_AT_WAR
                           && CFG.core.getCivRelationOfCivB(iAggressorCivID, i) + out <= GameValues.gvDiplomacy.RELATION_AT_WAR
                        ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                        : CFG.core.getCivRelationOfCivB(iAggressorCivID, i) + out
                  );
            }
         }
      }
   }

   public static void worldReactions_New(int iModifier, int iAggressorCivID, int iCivB) {
      try {
         for (int a = CFG.core.getCiv(iAggressorCivID).civsInRange.size() - 1; a >= 0; a--) {
            if (CFG.core.getCiv(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID).getNumOfProvs() > 0
               && CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID != iAggressorCivID
               && CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID != iCivB
               && !CFG.core.getCivsAtWar(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iAggressorCivID)) {
               float out = -(
                     CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).fDistance < GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_LIMIT
                        ? iModifier
                           / GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_BASE_IMPACT_DIVISOR
                           * (1.0F - CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).fDistance)
                        : 0.0F
                  )
                  + iModifier
                     * (
                        -(
                              CFG.core.getCivRelationOfCivB(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iCivB)
                                 + iModifier / GameValues.gvRelationsReactions.WORLD_REACTION_RELATION_SCALING_DIVISOR
                           )
                           / 100.0F
                     )
                     * Math.max(
                        1.0F
                           - CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).fDistance * GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_MULTIPLIER,
                        0.01F
                     );
               out = Math.max(-GameValues.gvRelationsReactions.WORLD_REACTION_MAX_CHANGE, out);
               out = Math.min(GameValues.gvRelationsReactions.WORLD_REACTION_MAX_CHANGE, out);
               CFG.core
                  .setCivRelationOfCivB(
                     CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID,
                     iAggressorCivID,
                     CFG.core.getCivRelationOfCivB(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iAggressorCivID)
                              > GameValues.gvDiplomacy.RELATION_AT_WAR
                           && CFG.core.getCivRelationOfCivB(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iAggressorCivID) + out
                              <= GameValues.gvDiplomacy.RELATION_AT_WAR
                        ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                        : CFG.core.getCivRelationOfCivB(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iAggressorCivID) + out
                  );
               CFG.core
                  .setCivRelationOfCivB(
                     iAggressorCivID,
                     CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID,
                     CFG.core.getCivRelationOfCivB(iAggressorCivID, CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID)
                              > GameValues.gvDiplomacy.RELATION_AT_WAR
                           && CFG.core.getCivRelationOfCivB(iAggressorCivID, CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID) + out
                              <= GameValues.gvDiplomacy.RELATION_AT_WAR
                        ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                        : CFG.core.getCivRelationOfCivB(iAggressorCivID, CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID) + out
                  );
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }

   public static void worldReactions_New_WithoutVassals(int iModifier, int iAggressorCivID, int iCivB) {
      try {
         for (int a = CFG.core.getCiv(iAggressorCivID).civsInRange.size() - 1; a >= 0; a--) {
            if (CFG.core.getCiv(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID).getPuppetOfCiv()
                  == CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID
               && CFG.core.getCiv(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID).getNumOfProvs() > 0
               && CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID != iAggressorCivID
               && CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID != iCivB
               && !CFG.core.getCivsAtWar(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iAggressorCivID)) {
               float out = -(
                     CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).fDistance < GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_LIMIT
                        ? iModifier
                           / GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_BASE_IMPACT_DIVISOR
                           * (1.0F - CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).fDistance)
                        : 0.0F
                  )
                  + iModifier
                     * (
                        -(
                              CFG.core.getCivRelationOfCivB(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iCivB)
                                 + iModifier / GameValues.gvRelationsReactions.WORLD_REACTION_RELATION_SCALING_DIVISOR
                           )
                           / 100.0F
                     )
                     * Math.max(
                        1.0F
                           - CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).fDistance * GameValues.gvRelationsReactions.WORLD_REACTION_DISTANCE_MULTIPLIER,
                        0.01F
                     );
               out = Math.max(-GameValues.gvRelationsReactions.WORLD_REACTION_MAX_CHANGE, out);
               out = Math.min(GameValues.gvRelationsReactions.WORLD_REACTION_MAX_CHANGE, out);
               CFG.core
                  .setCivRelationOfCivB(
                     CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID,
                     iAggressorCivID,
                     CFG.core.getCivRelationOfCivB(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iAggressorCivID)
                              > GameValues.gvDiplomacy.RELATION_AT_WAR
                           && CFG.core.getCivRelationOfCivB(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iAggressorCivID) + out
                              <= GameValues.gvDiplomacy.RELATION_AT_WAR
                        ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                        : CFG.core.getCivRelationOfCivB(CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID, iAggressorCivID) + out
                  );
               CFG.core
                  .setCivRelationOfCivB(
                     iAggressorCivID,
                     CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID,
                     CFG.core.getCivRelationOfCivB(iAggressorCivID, CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID)
                              > GameValues.gvDiplomacy.RELATION_AT_WAR
                           && CFG.core.getCivRelationOfCivB(iAggressorCivID, CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID) + out
                              <= GameValues.gvDiplomacy.RELATION_AT_WAR
                        ? GameValues.gvDiplomacy.RELATION_AT_WAR + 1
                        : CFG.core.getCivRelationOfCivB(iAggressorCivID, CFG.core.getCiv(iAggressorCivID).civsInRange.get(a).iCivID) + out
                  );
            }
         }
      } catch (Exception ex) {
         CFG.exceptionStack(ex);
      }
   }
}
