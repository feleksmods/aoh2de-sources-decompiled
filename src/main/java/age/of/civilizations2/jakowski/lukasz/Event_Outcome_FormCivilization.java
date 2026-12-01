package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Core.Core;
import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.MEHover_2E;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Flag;
import age.of.civilizations2.jakowski.lukasz.MenuE_HoverP.ME_Hover_2Type_Text;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Event_Outcome_FormCivilization extends Event_Outcome {
   private static final long serialVersionUID = 1156723329409849606L;
   public int iCivID = -1;
   public String sTag = "";

   @Override
   public int getCivID() {
      return this.iCivID;
   }

   @Override
   public void setCivID(int nCivID) {
      this.iCivID = nCivID;
   }

   @Override
   public String getText() {
      return this.sTag;
   }

   @Override
   public void setText(String nText) {
      this.sTag = nText;
   }

   @Override
   public boolean updateCivIDAfterRemove(int nRemovedCivID) {
      if (this.iCivID == nRemovedCivID) {
         this.iCivID = -1;
         return true;
      }

      if (nRemovedCivID < this.iCivID) {
         this.iCivID--;
      }

      return false;
   }

   @Override
   public void outcomeAction() {
      if (this.canMakeAction()) {
         int civAlreadyIsAdded = -1;
         int i = 0;

         while (true) {
            if (i < CFG.core.getCivsSize()) {
               if (!CFG.core.getCiv(i).getCivTag().equals(this.sTag)) {
                  i++;
                  continue;
               }

               civAlreadyIsAdded = i;
               if (CFG.core.getCiv(i).getNumOfProvs() > 0 || civAlreadyIsAdded == this.getCivID()) {
                  return;
               }
            }

            if (civAlreadyIsAdded > 0) {
               String tempTag = CFG.core.getCiv(this.getCivID()).getCivTag();
               CFG.core.getCiv(this.getCivID()).setCivTag(CFG.core.getCiv(civAlreadyIsAdded).getCivTag());
               CFG.core.getCiv(civAlreadyIsAdded).setCivTag(tempTag);
               Core.addSimpleTask(new Core.SimpleTask("loadFlag" + this.getCivID(), this.getCivID()) {
                  @Override
                  public void update() {
                     CFG.core.getCiv(this.id).loadFlag();
                  }
               });
               Core.addSimpleTask(new Core.SimpleTask("loadFlag" + civAlreadyIsAdded, civAlreadyIsAdded) {
                  @Override
                  public void update() {
                     CFG.core.getCiv(this.id).loadFlag();
                  }
               });

               for (int ix = 0; ix < CFG.core.getCiv(this.getCivID()).getCivRegionsSize(); ix++) {
                  CFG.core.getCiv(this.getCivID()).getCivRegion(ix).buildScaleOfText();
               }

               for (int ix = 0; ix < CFG.core.getCiv(civAlreadyIsAdded).getCivRegionsSize(); ix++) {
                  CFG.core.getCiv(civAlreadyIsAdded).getCivRegion(ix).buildScaleOfText();
               }

               int tColor = CFG.core.getCiv(this.getCivID()).getR();
               CFG.core.getCiv(this.getCivID()).setR(CFG.core.getCiv(civAlreadyIsAdded).getR());
               CFG.core.getCiv(civAlreadyIsAdded).setR(tColor);
               tColor = CFG.core.getCiv(this.getCivID()).getG();
               CFG.core.getCiv(this.getCivID()).setG(CFG.core.getCiv(civAlreadyIsAdded).getG());
               CFG.core.getCiv(civAlreadyIsAdded).setG(tColor);
               tColor = CFG.core.getCiv(this.getCivID()).getB();
               CFG.core.getCiv(this.getCivID()).setB(CFG.core.getCiv(civAlreadyIsAdded).getB());
               CFG.core.getCiv(civAlreadyIsAdded).setB(tColor);
               CFG.core.getCiv(this.getCivID()).updateCivilizationIdeology();
               CFG.core.getCiv(civAlreadyIsAdded).updateCivilizationIdeology();
               CFG.gameNewGame.updateFormableCivilizations(this.getCivID());
               CFG.gameNewGame.updateFormableCivilizations(civAlreadyIsAdded);

               for (int ix = 0; ix < CFG.core.getCiv(this.getCivID()).getNumOfProvs(); ix++) {
                  CFG.core.getProv(CFG.core.getCiv(this.getCivID()).getProvID(ix)).setFromCivID(0);
               }

               for (int ix = 0; ix < CFG.core.getCiv(civAlreadyIsAdded).getNumOfProvs(); ix++) {
                  CFG.core.getProv(CFG.core.getCiv(civAlreadyIsAdded).getProvID(ix)).setFromCivID(0);
               }

               for (int ix = 0; ix < CFG.core.getPlayersSize(); ix++) {
                  if (CFG.core.getPlayer(ix).getCivId() == this.getCivID() || CFG.core.getPlayer(ix).getCivId() == civAlreadyIsAdded) {
                     Core.addSimpleTask(new Core.SimpleTask("updatePlayerFlag" + ix, ix) {
                        @Override
                        public void update() {
                           CFG.core.getPlayer(this.id).loadPlayersFlag();
                        }
                     });
                  }
               }

               CFG.eventsManager.swapIDsOfCivs(this.getCivID(), civAlreadyIsAdded);
               if (CFG.core.getActiveProvID() >= 0) {
                  int tID = CFG.core.getActiveProvID();
                  CFG.core.setActiveProvID(-1);
                  CFG.core.setActiveProvID(tID);
               }
            } else {
               CFG.core.getCiv(this.getCivID()).setCivTag(this.getText());
               CFG.core.getCiv(this.getCivID()).setCivName(CFG.lang.getCiv(CFG.core.getCiv(this.getCivID()).getCivTag()));
               Core.addSimpleTask(new Core.SimpleTask("loadFlag" + this.getCivID(), this.getCivID()) {
                  @Override
                  public void update() {
                     CFG.core.getCiv(this.id).loadFlag();
                  }
               });

               for (int ix = 0; ix < CFG.core.getCiv(this.getCivID()).getCivRegionsSize(); ix++) {
                  CFG.core.getCiv(this.getCivID()).getCivRegion(ix).buildScaleOfText();
               }

               CFG.core.getCiv(this.getCivID()).updateCivilizationIdeology();

               try {
                  try {
                     try {
                        FileHandle fileCiv = FileManager.loadFile("game/civilizations/" + this.getText());
                        Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                        CFG.core.getCiv(this.getCivID()).setR(tempCivData.getR());
                        CFG.core.getCiv(this.getCivID()).setG(tempCivData.getG());
                        CFG.core.getCiv(this.getCivID()).setB(tempCivData.getB());
                     } catch (GdxRuntimeException e) {
                        FileHandle fileCiv = FileManager.loadFile("game/civilizations/" + CFG.ideologiesMgr.getRealTag(this.getText()));
                        Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                        int tempIdeologyID = CFG.ideologiesMgr.getIdeologyID(this.getText());
                        Color tempColor = CFG.getColorMixed(
                           new Color(tempCivData.getR() / 255.0F, tempCivData.getG() / 255.0F, tempCivData.getB() / 255.0F, 0.775F),
                           new Color(
                              CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().r,
                              CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().g,
                              CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().b,
                              0.225F
                           )
                        );
                        CFG.core.getCiv(this.getCivID()).setR((int)(tempColor.r * 255.0F));
                        CFG.core.getCiv(this.getCivID()).setG((int)(tempColor.g * 255.0F));
                        CFG.core.getCiv(this.getCivID()).setB((int)(tempColor.b * 255.0F));
                     }
                  } catch (GdxRuntimeException ex) {
                     try {
                        FileHandle fileCiv = Gdx.files.local("game/civilizations/" + this.getText());
                        Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                        CFG.core.getCiv(this.getCivID()).setR(tempCivData.getR());
                        CFG.core.getCiv(this.getCivID()).setG(tempCivData.getG());
                        CFG.core.getCiv(this.getCivID()).setB(tempCivData.getB());
                     } catch (GdxRuntimeException e) {
                        try {
                           FileHandle fileCiv = Gdx.files.local("game/civilizations/" + CFG.ideologiesMgr.getRealTag(this.getText()));
                           Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                           int tempIdeologyID = CFG.ideologiesMgr.getIdeologyID(this.getText());
                           Color tempColor = CFG.getColorMixed(
                              new Color(tempCivData.getR() / 255.0F, tempCivData.getG() / 255.0F, tempCivData.getB() / 255.0F, 0.775F),
                              new Color(
                                 CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().r,
                                 CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().g,
                                 CFG.ideologiesMgr.getIdeologyID(tempIdeologyID).getColor().b,
                                 0.225F
                              )
                           );
                           CFG.core.getCiv(this.getCivID()).setR((int)(tempColor.r * 255.0F));
                           CFG.core.getCiv(this.getCivID()).setG((int)(tempColor.g * 255.0F));
                           CFG.core.getCiv(this.getCivID()).setB((int)(tempColor.b * 255.0F));
                        } catch (GdxRuntimeException eee) {
                           try {
                              if (CFG.isAndroid()) {
                                 try {
                                    FileHandle fileCiv = Gdx.files
                                       .local(
                                          "game/civilizations_editor/"
                                             + CFG.ideologiesMgr.getRealTag(this.getText())
                                             + "/"
                                             + CFG.ideologiesMgr.getRealTag(this.getText())
                                       );
                                    Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                    CFG.core.getCiv(this.getCivID()).setR(tempCivData.getR());
                                    CFG.core.getCiv(this.getCivID()).setG(tempCivData.getG());
                                    CFG.core.getCiv(this.getCivID()).setB(tempCivData.getB());
                                 } catch (GdxRuntimeException erq) {
                                    FileHandle fileCiv = FileManager.loadFile(
                                       "game/civilizations_editor/"
                                          + CFG.ideologiesMgr.getRealTag(this.getText())
                                          + "/"
                                          + CFG.ideologiesMgr.getRealTag(this.getText())
                                    );
                                    Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                    CFG.core.getCiv(this.getCivID()).setR(tempCivData.getR());
                                    CFG.core.getCiv(this.getCivID()).setG(tempCivData.getG());
                                    CFG.core.getCiv(this.getCivID()).setB(tempCivData.getB());
                                 }
                              } else {
                                 FileHandle fileCiv = FileManager.loadFile(
                                    "game/civilizations_editor/"
                                       + CFG.ideologiesMgr.getRealTag(this.getText())
                                       + "/"
                                       + CFG.ideologiesMgr.getRealTag(this.getText())
                                 );
                                 Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                 CFG.core.getCiv(this.getCivID()).setR(tempCivData.getR());
                                 CFG.core.getCiv(this.getCivID()).setG(tempCivData.getG());
                                 CFG.core.getCiv(this.getCivID()).setB(tempCivData.getB());
                              }
                           } catch (GdxRuntimeException var9) {
                           }
                        }
                     }
                  }
               } catch (ClassNotFoundException var14) {
               } catch (IOException var15) {
               }

               CFG.gameNewGame.updateFormableCivilizations(this.getCivID());

               for (int ix = 0; ix < CFG.core.getCiv(this.getCivID()).getNumOfProvs(); ix++) {
                  CFG.core.getProv(CFG.core.getCiv(this.getCivID()).getProvID(ix)).setFromCivID(0);
               }

               if (CFG.core.getActiveProvID() >= 0) {
                  i = CFG.core.getActiveProvID();
                  CFG.core.setActiveProvID(-1);
                  CFG.core.setActiveProvID(i);
               }
            }
            break;
         }
      }
   }

   public boolean canMakeAction() {
      try {
         for (int i = 0; i < CFG.core.getCivsSize(); i++) {
            if (CFG.core.getCiv(i).getCivTag().equals(this.sTag)) {
               if (CFG.core.getCiv(i).getNumOfProvs() > 0) {
                  return false;
               }
               break;
            }
         }

         return this.getCivID() >= 0 && this.getCivID() < CFG.core.getCivsSize() && !this.sTag.equals("");
      } catch (IndexOutOfBoundsException var2) {
         return false;
      }
   }

   @Override
   public List<MEHover_2E> getHoverText() {
      try {
         List<MEHover_2E> tElements = new ArrayList<>();
         List<ME_Hover_2Type> tData = new ArrayList<>();
         if (this.canMakeAction()) {
            tData.add(new ME_Hover_2Type_Text(CFG.lang.get("FormCivilization") + ": ", CFG.COLOR_HOVER_TITLE));
            tData.add(new ME_Hover_2Type_Flag(this.getCivID(), 0, CFG.PADD));
            tData.add(new ME_Hover_2Type_Text(CFG.core.getCiv(this.getCivID()).getCivName()));
            tData.add(new ME_Hover_2Type_Text(" -> ", CFG.COLOR_NEUTRAL));
            tData.add(new ME_Hover_2Type_Text(CFG.lang.getCiv(this.getText())));
            tElements.add(new MEHover_2E(tData));
            tData.clear();
         }

         return tElements;
      } catch (IndexOutOfBoundsException var3) {
      } catch (NullPointerException var4) {
      }

      return new ArrayList<>();
   }

   @Override
   public String getConditionText() {
      try {
         return CFG.lang.get("FormCivilization") + ": " + CFG.core.getCiv(this.getCivID()).getCivName() + " -> " + CFG.lang.getCiv(this.getText());
      } catch (IndexOutOfBoundsException ex) {
         return CFG.lang.get("FormCivilization");
      }
   }

   @Override
   public final void editViewID() {
      CFG.menus.setMenuID(View.eCREATE_SCENARIO_EVENTS_OUT_FORM_CIV);
   }
}
