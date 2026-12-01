package age.of.civilizations2.jakowski.lukasz.RegroupArmy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.GameCalendar;
import age.of.civilizations2.jakowski.lukasz.Province;
import age.of.civilizations2.jakowski.lukasz.GameValues.GameValues;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class RegroupArmy implements Serializable {
   private static final long serialVersionUID = 0L;
   public int fromProvinceID;
   public List<Integer> route = new ArrayList<>();
   public int routeSize = 0;
   public int numOfUnits = 0;
   public int iObsolete = 10;

   public RegroupArmy(int nCivID, int fromProvinceID, int toProvinceID) {
      this.buildRoute(nCivID, fromProvinceID, toProvinceID);
   }

   public boolean continueMovingArmy(int nCivID) {
      return true;
   }

   public boolean buildRoute(int nCivID, int fromProvinceID, int toProvinceID) {
      this.route.clear();
      this.fromProvinceID = fromProvinceID;
      if (fromProvinceID < 0 || toProvinceID < 0 || CFG.core.getProv(toProvinceID).getWastelandLvl() >= 0) {
         return false;
      }

      if (!CFG.core.getProv(fromProvinceID).getSeaProv()
         && CFG.core.getProv(fromProvinceID).getNeighProvincesSize() == 0
         && CFG.core.getProv(fromProvinceID).getLvlOfPort() <= 0) {
         return false;
      }

      if (GameValues.gvInGame.USE_REGROUP_BUILD_PATH_2) {
         List<Boolean> wasBool = new ArrayList<>();

         for (int i = 0; i < CFG.core.getProvinSize(); i++) {
            wasBool.add(false);
         }

         wasBool.set(fromProvinceID, true);
         List<Integer> in = new ArrayList<>();
         List<List<Integer>> inPath = new ArrayList<>();
         Province provinceA = CFG.core.getProv(fromProvinceID);

         for (int i = 0; i < provinceA.getNeighProvincesSize(); i++) {
            if (canBeUsedInPath(nCivID, provinceA.getNeighProvinces(i), isFriendlyProvince(nCivID, toProvinceID), toProvinceID)) {
               in.add(CFG.core.getProv(provinceA.getNeighProvinces(i)).getProvID());
               List<Integer> tP = new ArrayList<>();
               tP.add(CFG.core.getProv(provinceA.getNeighProvinces(i)).getProvID());
               inPath.add(tP);
               wasBool.set(CFG.core.getProv(provinceA.getNeighProvinces(i)).getProvID(), true);
            }
         }

         if (!provinceA.getSeaProv() && provinceA.getLvlOfPort() > 0) {
            for (int i = 0; i < provinceA.getNeighSeaProvincesSize(); i++) {
               in.add(CFG.core.getProv(provinceA.getNeighSeaProvinces(i)).getProvID());
               List<Integer> tP = new ArrayList<>();
               tP.add(CFG.core.getProv(provinceA.getNeighSeaProvinces(i)).getProvID());
               inPath.add(tP);
               wasBool.set(CFG.core.getProv(provinceA.getNeighSeaProvinces(i)).getProvID(), true);
            }
         }

         for (int i = 0; i < in.size(); i++) {
            if (CFG.core.getProv(in.get(i)).getProvID() == toProvinceID) {
               this.setPath(fromProvinceID, toProvinceID, inPath.get(i), toProvinceID);
               return true;
            }
         }

         List<Integer> nIN = new ArrayList<>();
         List<List<Integer>> nINPath = new ArrayList<>();
         return this.buildPath2(nCivID, in, inPath, fromProvinceID, toProvinceID, true, false, wasBool, nIN, nINPath);
      } else {
         List<Integer> was = new ArrayList<>();
         was.add(fromProvinceID);
         CFG.core.getProv(fromProvinceID).wasInProv = true;
         List<Integer> in = new ArrayList<>();
         List<List<Integer>> inPath = new ArrayList<>();

         for (int i = 0; i < CFG.core.getProv(fromProvinceID).getNeighProvincesSize(); i++) {
            if (canBeUsedInPath(nCivID, CFG.core.getProv(fromProvinceID).getNeighProvinces(i), isFriendlyProvince(nCivID, toProvinceID), toProvinceID)) {
               in.add(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getProvID());
               List<Integer> tP = new ArrayList<>();
               tP.add(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getProvID());
               inPath.add(tP);
               was.add(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getProvID());
               CFG.core.getProv(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighProvinces(i)).getProvID()).wasInProv = true;
            }
         }

         if (!CFG.core.getProv(fromProvinceID).getSeaProv() && CFG.core.getProv(fromProvinceID).getLvlOfPort() > 0) {
            for (int i = 0; i < CFG.core.getProv(fromProvinceID).getNeighSeaProvincesSize(); i++) {
               in.add(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighSeaProvinces(i)).getProvID());
               List<Integer> tP = new ArrayList<>();
               tP.add(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighSeaProvinces(i)).getProvID());
               inPath.add(tP);
               was.add(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighSeaProvinces(i)).getProvID());
               CFG.core.getProv(CFG.core.getProv(CFG.core.getProv(fromProvinceID).getNeighSeaProvinces(i)).getProvID()).wasInProv = true;
            }
         }

         this.buildPath(nCivID, was, in, inPath, fromProvinceID, toProvinceID);
         return true;
      }
   }

   public boolean buildPath2(
      int civID,
      List<Integer> in,
      List<List<Integer>> inPath,
      int from,
      int lookingFor,
      boolean forDirection,
      boolean landOnly,
      List<Boolean> wasBool,
      List<Integer> nIN,
      List<List<Integer>> nINPath
   ) {
      try {
         nIN.clear();
         nINPath.clear();
         if (forDirection) {
            for (int i = 0; i < in.size(); i++) {
               for (int j = 0; j < CFG.core.getProv(in.get(i)).getNeighProvincesSize(); j++) {
                  if (!wasBool.get(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID())
                     && canBeUsedInPath(
                        civID,
                        CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID(),
                        isFriendlyProvince(civID, lookingFor),
                        lookingFor
                     )) {
                     if (CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID() == lookingFor) {
                        this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                        return true;
                     }

                     nIN.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID());
                     List<Integer> tPL = new ArrayList<>(inPath.get(i));
                     tPL.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID());
                     nINPath.add(tPL);
                     wasBool.set(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID(), true);
                  }
               }

               if (!CFG.core.getProv(in.get(i)).getSeaProv() && CFG.core.getProv(in.get(i)).getLvlOfPort() > 0) {
                  for (int j = 0; j < CFG.core.getProv(in.get(i)).getNeighSeaProvincesSize(); j++) {
                     if (!wasBool.get(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID())) {
                        if (CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID() == lookingFor) {
                           this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                           return true;
                        }

                        nIN.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID());
                        List<Integer> tPL = new ArrayList<>(inPath.get(i));
                        tPL.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID());
                        nINPath.add(tPL);
                        wasBool.set(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID(), true);
                     }
                  }
               }
            }
         } else {
            for (int i = 0; i < in.size(); i++) {
               for (int j = CFG.core.getProv(in.get(i)).getNeighProvincesSize() - 1; j >= 0; j--) {
                  if (!wasBool.get(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID())
                     && canBeUsedInPath(
                        civID,
                        CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID(),
                        isFriendlyProvince(civID, lookingFor),
                        lookingFor
                     )) {
                     if (CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID() == lookingFor) {
                        this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                        return true;
                     }

                     nIN.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID());
                     List<Integer> tPL = new ArrayList<>(inPath.get(i));
                     tPL.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID());
                     nINPath.add(tPL);
                     wasBool.set(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID(), true);
                  }
               }

               if (!CFG.core.getProv(in.get(i)).getSeaProv() && CFG.core.getProv(in.get(i)).getLvlOfPort() > 0) {
                  for (int j = CFG.core.getProv(in.get(i)).getNeighSeaProvincesSize() - 1; j >= 0; j--) {
                     if (!wasBool.get(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID())) {
                        if (CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID() == lookingFor) {
                           this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                           return true;
                        }

                        nIN.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID());
                        List<Integer> tPL = new ArrayList<>(inPath.get(i));
                        tPL.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID());
                        nINPath.add(tPL);
                        wasBool.set(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID(), true);
                     }
                  }
               }
            }
         }

         if (nIN.isEmpty()) {
            return false;
         }
      } catch (Exception ex) {
         return false;
      }

      try {
         return this.buildPath2(civID, nIN, nINPath, from, lookingFor, !forDirection, landOnly, wasBool, in, inPath);
      } catch (StackOverflowError ex) {
         return false;
      } catch (Exception ex) {
         return false;
      }
   }

   public boolean buildPath(int nCivID, List<Integer> was, List<Integer> in, List<List<Integer>> inPath, int from, int lookingFor) {
      List<Integer> nIN = new ArrayList<>();
      List<List<Integer>> nINPath = new ArrayList<>();

      for (int i = 0; i < in.size(); i++) {
         if (CFG.core.getProv(in.get(i)).getProvID() == lookingFor) {
            this.setPath(from, lookingFor, inPath.get(i), lookingFor);
            this.clearWas(was);
            return true;
         }
      }

      for (int i = 0; i < in.size(); i++) {
         for (int j = 0; j < CFG.core.getProv(in.get(i)).getNeighProvincesSize(); j++) {
            if (canBeUsedInPath(
                  nCivID, CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID(), isFriendlyProvince(nCivID, lookingFor), lookingFor
               )
               && !CFG.core.getProv(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID()).wasInProv) {
               if (CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID() == lookingFor) {
                  this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                  this.clearWas(was);
                  return true;
               }

               nIN.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID());
               List<Integer> tPL = new ArrayList<>();

               for (int u = 0; u < inPath.get(i).size(); u++) {
                  tPL.add(inPath.get(i).get(u));
               }

               tPL.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID());
               nINPath.add(tPL);
               CFG.core.getProv(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID()).wasInProv = true;
               was.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighProvinces(j)).getProvID());
            }
         }

         if (!CFG.core.getProv(in.get(i)).getSeaProv() && CFG.core.getProv(in.get(i)).getLvlOfPort() > 0) {
            for (int j = 0; j < CFG.core.getProv(in.get(i)).getNeighSeaProvincesSize(); j++) {
               if (!CFG.core.getProv(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID()).wasInProv) {
                  if (CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID() == lookingFor) {
                     this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                     this.clearWas(was);
                     return true;
                  }

                  nIN.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID());
                  List<Integer> tPL = new ArrayList<>();

                  for (int u = 0; u < inPath.get(i).size(); u++) {
                     tPL.add(inPath.get(i).get(u));
                  }

                  tPL.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID());
                  nINPath.add(tPL);
                  CFG.core.getProv(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID()).wasInProv = true;
                  was.add(CFG.core.getProv(CFG.core.getProv(in.get(i)).getNeighSeaProvinces(j)).getProvID());
               }
            }
         }
      }

      try {
         return this.buildPath(nCivID, was, nIN, nINPath, from, lookingFor);
      } catch (StackOverflowError ex) {
         this.clearWas(was);
         return false;
      }
   }

   public final void clearWas(List<Integer> was) {
      for (int i = was.size() - 1; i >= 0; i--) {
         CFG.core.getProv(was.get(i)).wasInProv = false;
      }
   }

   public final void setPath(int p1, int p2, List<Integer> lPath, int toProvinceID) {
      for (int i = 0; i < lPath.size(); i++) {
         this.route.add(lPath.get(i));
      }

      if (toProvinceID != this.route.get(this.route.size() - 1)) {
         this.route.add(toProvinceID);
      }

      this.routeSize = this.route.size();
      this.iObsolete = Math.max(10, (int)(this.routeSize * 1.5F + 1.0F));
   }

   public static final boolean isFriendlyProvince(int nCivID, int toProvinceID) {
      return CFG.core.getProv(toProvinceID).getCivId() == nCivID
         || CFG.core.getProv(toProvinceID).getSeaProv()
         || CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getAlliance() > 0
            && CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getAlliance() == CFG.core.getCiv(nCivID).getAlliance()
         || CFG.core.getCiv(nCivID).getPuppetOfCiv() == CFG.core.getProv(toProvinceID).getCivId()
         || CFG.core.getCiv(CFG.core.getProv(toProvinceID).getCivId()).getPuppetOfCiv() == nCivID
         || CFG.core.getMilitaryAccess(nCivID, CFG.core.getProv(toProvinceID).getCivId()) > 0;
   }

   public static boolean canBeUsedInPath(int nCivID, int nProvinceID, boolean moveToFriendlyProvince, int toProvinceID) {
      if (CFG.core.getProv(nProvinceID).getWastelandLvl() >= 0) {
         return false;
      } else {
         return nCivID == CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getCivId()
               && CFG.FOG_OF_WAR == 2
               && !CFG.core.getProv(nProvinceID).getSeaProv()
               && nProvinceID != toProvinceID
               && !CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(nProvinceID)
            ? false
            : CFG.core.getProv(nProvinceID).getCivId() == nCivID
               || CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getPuppetOfCiv() == nCivID
               || CFG.core.getCiv(nCivID).getPuppetOfCiv() == CFG.core.getProv(nProvinceID).getCivId()
               || !moveToFriendlyProvince
                  && CFG.core.getProv(nProvinceID).getCivId() == 0
                  && !GameCalendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES
                  && (CFG.FOG_OF_WAR != 2 || CFG.core.getPlayer(CFG.PLAYER_TURN_ID).getMetProv(nProvinceID))
               || CFG.core.getProv(nProvinceID).getSeaProv()
               || CFG.core.getCiv(nCivID).getAlliance() > 0
                  && CFG.core.getCiv(nCivID).getAlliance() == CFG.core.getCiv(CFG.core.getProv(nProvinceID).getCivId()).getAlliance()
               || CFG.core.getMilitaryAccess(nCivID, CFG.core.getProv(nProvinceID).getCivId()) > 0
               || !moveToFriendlyProvince
                  && (int)CFG.core.getCivRelationOfCivB(nCivID, CFG.core.getProv(nProvinceID).getCivId()) == GameValues.gvDiplomacy.RELATION_AT_WAR;
      }
   }

   public final int getFromProvinceID() {
      return this.fromProvinceID;
   }

   public final void setFromProvinceID(int iFromProvinceID) {
      this.fromProvinceID = iFromProvinceID;
   }

   public final int getNumOfUnits() {
      return this.numOfUnits;
   }

   public final void setNumOfUnits(int iNumOfUnits) {
      this.numOfUnits = iNumOfUnits;
   }

   public final int getRouteSize() {
      return this.routeSize;
   }

   public final int getRoute(int i) {
      return this.route.get(i);
   }

   public final void removeRoute(int i) {
      this.route.remove(i);
      this.routeSize = this.route.size();
   }

   public final int getToProvinceID() {
      return this.route.get(this.getRouteSize() - 1);
   }

   public final int getObsolate() {
      return this.iObsolete;
   }

   public final void updateObsolate() {
      this.iObsolete--;
   }
}
