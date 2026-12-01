package age.of.civilizations2.jakowski.lukasz.RegroupArmy;

import age.of.civilizations2.jakowski.lukasz.CFG;
import java.util.ArrayList;
import java.util.List;

public class RegroupArmy_PortToBuild extends RegroupArmy {
   public RegroupArmy_PortToBuild(int nCivID, int fromProvinceID, int toProvinceID) {
      super(nCivID, fromProvinceID, toProvinceID);
   }

   @Override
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

      if (!CFG.core.getProv(fromProvinceID).getSeaProv()) {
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

   @Override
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

         if (!CFG.core.getProv(in.get(i)).getSeaProv()) {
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
}
