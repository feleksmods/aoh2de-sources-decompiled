package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Files.FileManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.List;

public class UnionFlagsToGenerate {
   public int iID = -1;
   public List<String> lTags = new ArrayList<>();
   public UnionFlagsToGenerate_TypesOfAction typeOfAction = UnionFlagsToGenerate_TypesOfAction.ACTIVE_CIV_INFO;

   public final boolean generateFlag(SpriteBatch oSB) {
      try {
         List<Image> tempFlags = new ArrayList<>();

         for (int i = 0; i < this.lTags.size(); i++) {
            if (FileManager.loadFile("game/flagsXH/" + this.lTags.get(i) + ".png").exists()) {
               tempFlags.add(new Image(new Texture(FileManager.loadFile("game/flagsXH/" + this.lTags.get(i) + ".png")), TextureFilter.Linear));
            } else if (FileManager.loadFile("game/flagsXH/" + CFG.ideologiesMgr.getRealTag(this.lTags.get(i)) + ".png").exists()) {
               tempFlags.add(
                  new Image(new Texture(FileManager.loadFile("game/flagsXH/" + CFG.ideologiesMgr.getRealTag(this.lTags.get(i)) + ".png")), TextureFilter.Linear)
               );
            } else {
               try {
                  try {
                     tempFlags.add(new Image(new Texture(FileManager.loadFile("game/flagsH/" + this.lTags.get(i) + ".png")), TextureFilter.Linear));
                  } catch (GdxRuntimeException e) {
                     try {
                        try {
                           try {
                              tempFlags.add(
                                 new Image(
                                    new Texture(FileManager.loadFile("game/flagsH/" + CFG.ideologiesMgr.getRealTag(this.lTags.get(i)) + ".png")),
                                    TextureFilter.Linear
                                 )
                              );
                           } catch (Exception exr) {
                              tempFlags.add(new Image(new Texture(FileManager.loadFile("game/flagsXH/" + this.lTags.get(i) + ".png")), TextureFilter.Linear));
                           }
                        } catch (Exception ex) {
                           tempFlags.add(
                              new Image(
                                 new Texture(FileManager.loadFile("game/flagsXH/" + CFG.ideologiesMgr.getRealTag(this.lTags.get(i)) + ".png")),
                                 TextureFilter.Linear
                              )
                           );
                        }
                     } catch (GdxRuntimeException er) {
                        if (CFG.isAndroid()) {
                           try {
                              tempFlags.add(
                                 new Image(
                                    new Texture(
                                       Gdx.files
                                          .local(
                                             "game/civilizations_editor/"
                                                + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                                + "/"
                                                + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                                + "_FLH.png"
                                          )
                                    ),
                                    TextureFilter.Linear
                                 )
                              );
                           } catch (GdxRuntimeException erq) {
                              tempFlags.add(
                                 new Image(
                                    new Texture(
                                       FileManager.loadFile(
                                          "game/civilizations_editor/"
                                             + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                             + "/"
                                             + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                             + "_FLH.png"
                                       )
                                    ),
                                    TextureFilter.Linear
                                 )
                              );
                           }
                        } else {
                           tempFlags.add(
                              new Image(
                                 new Texture(
                                    FileManager.loadFile(
                                       "game/civilizations_editor/"
                                          + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                          + "/"
                                          + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                          + "_FLH.png"
                                    )
                                 ),
                                 TextureFilter.Linear
                              )
                           );
                        }
                     }
                  }
               } catch (GdxRuntimeException ex) {
                  try {
                     try {
                        tempFlags.add(new Image(new Texture(FileManager.loadFile("game/flags/" + this.lTags.get(i) + ".png")), TextureFilter.Nearest));
                     } catch (GdxRuntimeException e) {
                        try {
                           tempFlags.add(
                              new Image(
                                 new Texture(FileManager.loadFile("game/flags/" + CFG.ideologiesMgr.getRealTag(this.lTags.get(i)) + ".png")),
                                 TextureFilter.Nearest
                              )
                           );
                        } catch (GdxRuntimeException exw) {
                           if (CFG.isAndroid()) {
                              try {
                                 tempFlags.add(
                                    new Image(
                                       new Texture(
                                          Gdx.files
                                             .local(
                                                "game/civilizations_editor/"
                                                   + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                                   + "/"
                                                   + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                                   + "_FL.png"
                                             )
                                       ),
                                       TextureFilter.Nearest
                                    )
                                 );
                              } catch (GdxRuntimeException erq) {
                                 tempFlags.add(
                                    new Image(
                                       new Texture(
                                          FileManager.loadFile(
                                             "game/civilizations_editor/"
                                                + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                                + "/"
                                                + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                                + "_FL.png"
                                          )
                                       ),
                                       TextureFilter.Nearest
                                    )
                                 );
                              }
                           } else {
                              tempFlags.add(
                                 new Image(
                                    new Texture(
                                       FileManager.loadFile(
                                          "game/civilizations_editor/"
                                             + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                             + "/"
                                             + CFG.ideologiesMgr.getRealTag(this.lTags.get(i))
                                             + "_FL.png"
                                       )
                                    ),
                                    TextureFilter.Nearest
                                 )
                              );
                           }
                        }
                     }
                  } catch (GdxRuntimeException exe) {
                     tempFlags.add(new Image(new Texture(FileManager.loadFile("game/flagsXH/ran.png")), TextureFilter.Nearest));
                  }
               } catch (OutOfMemoryError var21) {
               }
            }
         }

         if (this.typeOfAction == UnionFlagsToGenerate_TypesOfAction.CIV_ID_SMALL) {
            oSB.setColor(Color.BLACK);
            IMGManager.getIMG(Images.pix255).drawO(oSB, 0, IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);
            oSB.setColor(Color.WHITE);

            for (int i = 0; i < tempFlags.size() && i < 4; i++) {
               oSB.setShader(AoCGame.shaderAlpha4);
               CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).getTexture().bind(2);
               tempFlags.get(i).getTexture().bind(1);
               Gdx.gl.glActiveTexture(33984);
               CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).drawO(oSB, 0, 0, false, true);
               oSB.setShader(AoCGame.shaderDef);
            }

            Image tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 100, 154, 100)));
            tGenerated.drawO(oSB, 0, 0, false, true);

            try {
               oSB.flush();
               ScissorStack.popScissors();
            } catch (IllegalStateException var10) {
            }

            oSB.end();
            oSB.begin();
            oSB.setColor(Color.WHITE);
            tGenerated.getTexture().dispose();
            Image var26 = null;
            var26 = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 100, 154, 100)));
            CFG.core.getCiv(this.iID).setFlag(var26);
         } else if (this.typeOfAction == UnionFlagsToGenerate_TypesOfAction.ACTIVE_CIV_INFO) {
            oSB.setColor(Color.BLACK);
            IMGManager.getIMG(Images.pix255).drawO(oSB, 0, IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);
            oSB.setColor(Color.WHITE);

            for (int i = 0; i < tempFlags.size() && i < 4; i++) {
               oSB.setShader(AoCGame.shaderAlpha4);
               CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).getTexture().bind(2);
               tempFlags.get(i).getTexture().bind(1);
               Gdx.gl.glActiveTexture(33984);
               CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).drawO(oSB, 0, 0, false, true);
               oSB.setShader(AoCGame.shaderDef);
            }

            Image tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 100, 154, 100)));
            tGenerated.drawO(oSB, 0, 0, false, true);

            try {
               oSB.flush();
               ScissorStack.popScissors();
            } catch (IllegalStateException var9) {
            }

            oSB.end();
            oSB.begin();
            oSB.setColor(Color.WHITE);
            tGenerated.getTexture().dispose();
            Image var30 = null;
            var30 = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 100, 154, 100)));
            CFG.setActiveCivInfoFlag(var30);
         } else if (this.typeOfAction == UnionFlagsToGenerate_TypesOfAction.PLAYER_ID) {
            oSB.setColor(Color.BLACK);
            IMGManager.getIMG(Images.pix255).drawO(oSB, 0, IMGManager.getIMG(Images.pix255).getHeight(), 154, 100);
            oSB.setColor(Color.WHITE);

            for (int i = 0; i < tempFlags.size() && i < 4; i++) {
               oSB.setShader(AoCGame.shaderAlpha4);
               CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).getTexture().bind(2);
               tempFlags.get(i).getTexture().bind(1);
               Gdx.gl.glActiveTexture(33984);
               CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).drawO(oSB, 0, 0, false, true);
               oSB.setShader(AoCGame.shaderDef);
            }

            Image tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 100, 154, 100)));
            tGenerated.drawO(oSB, 0, 0, false, true);

            try {
               oSB.flush();
               ScissorStack.popScissors();
            } catch (IllegalStateException var8) {
            }

            oSB.end();
            oSB.begin();
            oSB.setColor(Color.WHITE);
            tGenerated.getTexture().dispose();
            Image var34 = null;
            var34 = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAMEHEIGHT - 100, 154, 100)));

            for (int i = 0; i < CFG.core.getPlayersSize(); i++) {
               if (CFG.core.getPlayer(i).getCivId() == this.iID) {
                  CFG.core.getPlayer(i).loadPlayersFlag(var34);
                  break;
               }
            }
         }

         for (int i = 0; i < tempFlags.size(); i++) {
            tempFlags.get(i).getTexture().dispose();
         }

         tempFlags.clear();
         List<Image> var23 = null;
         return true;
      } catch (RuntimeException ex) {
         return false;
      }
   }
}
