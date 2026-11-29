package intent.zeroday.ui.screen;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.nio.file.OpenOption;
import java.awt.Component;
import javax.swing.filechooser.FileFilter;
import intent.zeroday.util.GuiFeaturesHelper;
import java.util.function.Function;
import java.util.function.Predicate;
import java.io.Serializable;
import com.google.gson.Gson;
import java.util.Collection;
import java.lang.reflect.Type;

import com.google.gson.GsonBuilder;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.render.HentaiExplorer;
import intent.zeroday.module.impl.render.StreamerMode;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.widget.CustomGuiTextField;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.EntityRendererExt;
import intent.zeroday.ui.component.GuiCustomNextTick;
import intent.zeroday.util.GuiShadersExt;
import intent.zeroday.auth.model.GuiCustomDataModel;
import intent.zeroday.ui.component.GuiCustomDataHelper;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.ui.component.GuiCustomDataUtil;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.browser.GuiDiscordLoginHelper;
import intent.zeroday.ui.component.GuiCustomUtil;
import intent.zeroday.ui.component.GuiCustomDataEntry;
import intent.zeroday.ui.component.GuiCustomFinishedHelper;
import intent.zeroday.ui.component.GuiCustomDataHandler;
import intent.zeroday.ui.component.GuiCustomUtilHelper;
import intent.zeroday.ui.component.GuiSlideAnimationTimer;
import intent.zeroday.ui.component.GuiCustomModeType;
import intent.zeroday.ui.component.GuiCustomGuiCustom;
import intent.zeroday.ui.component.GuiCustomAnimationTimer;
import intent.zeroday.ui.component.GuiCustomAnimationHelper;
import intent.zeroday.ui.component.GuiCustomTextureUtil;
import intent.zeroday.ui.component.GuiCustomGuiHelper;
import intent.zeroday.ui.component.GuiCustomHttpPipeline;
import intent.zeroday.util.HttpPipelineConnectionExt;
import intent.zeroday.ui.component.GuiCustomFramebufferHelper;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.main.Main;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class GuiCustomWidget extends GuiRender2DUtilScreen {
   public static String imagesFeedText = "images/feed?page=%s&seed=%s&group=%s&key=%s";
   public transient TimerUtil timerUtil;
   public static boolean hasCustomFontRenderer26;
   public static float viewHeight;
   public transient int offsetPx;
   transient boolean hasCustomFontRenderer262;
   public static float viewHeight2 = 0.6F;
   public static boolean activeState;
   public transient AnimationTimer animationTimer;
   public transient AnimationTimer animationTimer8;
   transient boolean hasCustomFontRenderer263;
   public static int offsetPx2 = new Random().nextInt(500) + 1;
   public static boolean hasEmpty;
   public static float animationTimer22;
   public static float viewHeight3 = 0.25F;
   public transient boolean hasAnimationTimer4;
   public static boolean activeState2;
   public transient boolean hasAnimationTimer2;
   public transient AnimationTimer animationTimer9;
   static String imagesVideosText = "images/videos?key=%s&seed=%s";
   public static boolean hasGuiCustomAnimationTimer;
   public static boolean hasGuiCustomAnimationTimer2;
   public static String imagesVideosText2 = "images/videos?page=%s&seed=%s&group=%s&key=%s";
   public static int offsetPx3;
   public transient AnimationTimer animationTimer2;
   public static boolean hasAnimationTimer11;
   public transient AnimationTimer animationTimer10;
   public transient AnimationTimer animationTimer3;
   public static boolean hasGuiCustomAnimationTimer3;
   static String musicHentaiText = "music/hentai?key=%s";
   public transient GuiCustomAnimationTimer guiCustomAnimationTimer;
   public static CustomGuiTextField customGuiTextField = new CustomGuiTextField(0, minecraft.fontRendererObj, 0.0F, 0.0F, 0.0F, 0.0F);
   transient boolean hasCustomFontRenderer264;
   public transient GuiSlideAnimationTimer guiSlideAnimationTimer;
   public static boolean hasCustomFontRenderer265;
   public static GuiCustomAnimationTimer guiCustomAnimationTimer2;
   public static GuiShadersExt guiShadersExt;
   public transient AnimationTimer animationTimer4;
   public static List<GuiCustomDataEntry> apiKey = new ArrayList<>();
   public transient AnimationTimer animationTimer5;
   public transient boolean expanded;
   public transient AnimationTimer animationTimer11;
   public transient AnimationTimer animationTimer12;
   public static float guiShadersExt2;
   public static String guiCustomAnimationTimer3;
   public transient AnimationTimer animationTimer13;
   public transient AnimationTimer animationTimer6;
   public static float viewHeight4;
   public static float guiCustomAnimationTimer22;
   public static float guiCustomAnimationTimer23;
   public static GuiCustomAnimationHelper guiCustomAnimationHelper;
   public static boolean hasViewHeight;
   public transient boolean hasGuiCustomAnimationTimer4;
   public transient GuiSlideAnimationTimer guiSlideAnimationTimer2;
   public transient boolean hasKeyBind;
   static String imagesFeedText2 = "images/feed?key=%s&seed=%s";
   public transient AnimationTimer animationTimer14;
   public static int offsetPx4;
   public static List<GuiCustomAnimationHelper> entries = new CopyOnWriteArrayList<>();
   public static GuiCustomFramebufferHelper guiCustomFramebufferHelper = new GuiCustomFramebufferHelper();
   public static List<GuiCustomAnimationTimer> entries2 = new CopyOnWriteArrayList<>();
   public transient int offsetPx5;
   public transient AnimationTimer animationTimer7;

   public void syncStorage() {
      
      
      if (GuiDiscordIntegrated.guiDiscordDataModel != null) {
         try {
            GuiCustomDataUtil guiCustomDataUtil = new GuiCustomDataUtil();
            guiCustomDataUtil.setCategory("Custom");
            if (GuiFalseZeroDevelop.getFile8().exists()) {
               File[] fileArr;
               int length = (fileArr = GuiFalseZeroDevelop.getFile8().listFiles()).length;

               for (int idx = 0; idx < length; idx++) {
                  File file2 = fileArr[idx];

                  try {
                     if (!file2.getAbsolutePath().endsWith(".zd")) {
                        continue;
                     }
                  } catch (Exception ex2) {
                     throw ex2;
                  }

                  File file3 = new File(file2.getAbsolutePath().replace(".zd", ".zdi"));

                  try {
                     if (!file3.exists()) {
                        continue;
                     }
                  } catch (Exception ex3) {
                     throw ex3;
                  }

                  GuiCustomDataHelper guiCustomDataHelper = new GuiCustomDataHelper();
                  guiCustomDataHelper.setUrl("file://" + file2.getAbsolutePath());
                  guiCustomDataHelper.setLabelText("file://" + file3.getAbsolutePath());
                  guiCustomDataUtil.getCopyOnWriteArrayList().add(guiCustomDataHelper);
                  guiCustomDataUtil.offsetPx4 = guiCustomDataUtil.offsetPx4 + 1;
               }
            }

            guiCustomDataUtil.size = guiCustomDataUtil.getCopyOnWriteArrayList().size();
            entries.add(guiCustomDataUtil);
         } catch (Exception ex4) {
            ex4.printStackTrace();
         }
      }
   }

   public void writeGuiCustomAnimationHelper(final GuiCustomAnimationHelper guiCustomAnimationHelper2, final int i) {
        
        
        
        
        if (GuiDiscordIntegrated.guiDiscordDataModel != null && !guiCustomAnimationHelper2.expanded && guiCustomAnimationHelper2.offsetPx >= guiCustomAnimationHelper2.offsetPx4) {
            try {
                final String transformString2 = GuiCustomHttpPipeline.transformString2(String.format(guiCustomAnimationHelper2.getString(), guiCustomAnimationHelper2.offsetPx2, i, guiCustomAnimationHelper2.getId(), GuiDiscordIntegrated.guiDiscordDataModel.apiKey));
                Gson create = null;
                String s = null;
                Object target = null;
                Label_0133: {
                    try {
                        create = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
                        s = transformString2;
                        if (guiCustomAnimationHelper2 instanceof GuiCustomDataModel) {
                            target = GuiCustomDataModel[].class;
                            break Label_0133;
                        }
                    }
                    catch (final Exception ex) {
                        throw ex;
                    }
                    target = GuiCustomDataUtil[].class;
                }
                final ArrayList list = new ArrayList(Arrays.asList((GuiCustomAnimationHelper[])create.fromJson(s, (Type)target)));
                if (list.isEmpty()) {
                    guiCustomAnimationHelper2.expanded = true;
                    return;
                }
                final Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    final GuiCustomAnimationHelper guiCustomAnimationHelper3 = (GuiCustomAnimationHelper)iterator.next();
                    if (guiCustomAnimationHelper3 instanceof GuiCustomDataModel) {
                        final Iterator iterator3 = ((GuiCustomDataModel)guiCustomAnimationHelper3).getContent().iterator();
                        while (iterator3.hasNext()) {
                            final GuiCustomDataHandler guiCustomDataHandler = (GuiCustomDataHandler)iterator3.next();
                            guiCustomDataHandler.setUrl("https://media.discordapp.net/attachments/" + guiCustomDataHandler.getUrl());
                            guiCustomAnimationHelper2.getCopyOnWriteArrayList().add(guiCustomDataHandler);
                            ++guiCustomAnimationHelper2.offsetPx4;
                            if (Main.AMwtKG) {
                                System.out.println("Started loading " + guiCustomDataHandler.getUrl());
                            }
                        }
                    } else {
                        final Iterator iterator2 = ((GuiCustomDataUtil)guiCustomAnimationHelper3).getVideos().iterator();
                        while (iterator2.hasNext()) {
                            final GuiCustomDataHelper guiCustomDataHelper2 = (GuiCustomDataHelper)iterator2.next();
                            guiCustomDataHelper2.setLabelText(String.valueOf(guiCustomDataHelper2.getUrl().replace("https://cdn.discordapp.com/", "https://media.discordapp.net/")) + "?format=jpeg");
                            guiCustomAnimationHelper2.getCopyOnWriteArrayList().add(guiCustomDataHelper2);
                            ++guiCustomAnimationHelper2.offsetPx4;
                            if (Main.AMwtKG) {
                                System.out.println("Started loading " + guiCustomDataHelper2.getUrl());
                            }
                        }
                    }
                }
                guiCustomAnimationHelper2.offsetPx3 = guiCustomAnimationHelper2.offsetPx2;
            }
            catch (final Exception ex6) {
                ex6.printStackTrace();
            }
        }
    }

   private static final boolean canAcceptGuiCustomAnimationTimer(GuiCustomAnimationTimer guiCustomAnimationTimer3) {
      return guiCustomAnimationTimer3.expanded2;
   }

   public void updateState() {
      this.entries4.clear();
   }

   public void updateState2() {
      
      
      
      
      
      if (GuiDiscordIntegrated.guiDiscordDataModel != null) {
         try {
            String transformString2 = GuiCustomHttpPipeline.transformString2(
               String.format("images/feed?key=%s&seed=%s", GuiDiscordIntegrated.guiDiscordDataModel.apiKey, offsetPx2)
            );

            for (GuiCustomDataModel guiCustomDataModel : (java.lang.Iterable<intent.zeroday.auth.model.GuiCustomDataModel>) (java.lang.Iterable<?>) (new ArrayList(
               Arrays.asList((GuiCustomDataModel[])new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create().fromJson(transformString2, GuiCustomDataModel[].class))
            ))) {
               Iterator iter = guiCustomDataModel.getContent().iterator();

               while (true) {
                  try {
                     if (!iter.hasNext()) {
                        entries.add(guiCustomDataModel);
                        break;
                     }
                  } catch (Exception ex5) {
                     throw ex5;
                  }

                  GuiCustomDataHandler guiCustomDataHandler2 = (GuiCustomDataHandler)iter.next();
                  guiCustomDataHandler2.setUrl("https://media.discordapp.net/attachments/" + guiCustomDataHandler2.getUrl());
                  guiCustomDataModel.offsetPx4 = guiCustomDataModel.offsetPx4 + 1;
                  guiCustomDataModel.getCopyOnWriteArrayList().add(guiCustomDataHandler2);
               }
            }
         } catch (Exception ex7) {
            ex7.printStackTrace();
         }
      }

      this.updateState5();
      this.updateState6();
      this.syncStorage();
   }

   @Override
   public void initGui() {
      
      super.initGui();
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      super.keyTyped(typedChar, keyCode);
   }

   private static final boolean canAcceptGuiCustomAnimationHelper(GuiCustomAnimationHelper guiCustomAnimationHelper4) {
      return guiCustomAnimationHelper4.getName().equals("Custom") && guiCustomAnimationHelper4 instanceof GuiCustomDataUtil;
   }

   private void updateState3() {
      
      
      GuiDiscordIntegrated.guiDiscordDataModel = new GuiDiscordLoginHelper().resolveGuiDiscordDataModel2(ZeroDayClient.nameText);
      if (GuiDiscordIntegrated.guiDiscordDataModel == GuiDiscordLoginHelper.guiDiscordDataModel) {
         GuiZeroCustomUtil.handleString2("Login Error", "Email or password was incorrect.", GuiZeroModeType.IMPORTANT, GuiDiscordIntegrated.class);
      } else if (GuiDiscordIntegrated.guiDiscordDataModel == GuiDiscordLoginHelper.guiDiscordDataModel2) {
         GuiZeroCustomUtil.handleString2("Account Error", "Unable to parse account data.", GuiZeroModeType.IMPORTANT, GuiDiscordIntegrated.class);
      } else if (GuiDiscordIntegrated.guiDiscordDataModel != null) {
         GuiZeroCustomUtil.handleString2(
            "Intent.Store", "Logged into " + GuiDiscordIntegrated.guiDiscordDataModel.username, GuiZeroModeType.INFO, GuiDiscordIntegrated.class
         );
         new Thread((java.lang.Runnable) this::updateState4).start();
      }

      GuiDiscordIntegrated.hasLoggedIn = GuiDiscordIntegrated.guiDiscordDataModel.loggedIn;
   }

   private void updateState4() {
      
      this.updateState2();
   }

   private static final boolean canAcceptString(String str, GuiCustomAnimationTimer guiCustomAnimationTimer4) {
      
      return guiCustomAnimationTimer4.getUrl2().equals(str);
   }

   private static final void writeBoolean(Boolean booleanVal, File file4) {
      guiShadersExt2 = booleanVal ? 1 : 0;
      if (!booleanVal) {
         if (file4 == null && guiShadersExt.bytes != null && new File(guiShadersExt.bytes.getAbsolutePath().replace(".zd", ".zdi")).exists()) {
            new File(guiShadersExt.bytes.getAbsolutePath().replace(".zd", ".zdi")).delete();
         }

         guiShadersExt = null;
      }
   }

   public void updateState5() {
      
      
      if (GuiDiscordIntegrated.guiDiscordDataModel != null) {
         try {
            String transformString2 = GuiCustomHttpPipeline.transformString2(String.format("music/hentai?key=%s", GuiDiscordIntegrated.guiDiscordDataModel.apiKey));
            apiKey = new ArrayList<>(
               Arrays.asList((GuiCustomDataEntry[])new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create().fromJson(transformString2, GuiCustomDataEntry[].class))
            );
         } catch (Exception ex8) {
            ex8.printStackTrace();
         }
      }
   }

   private static final void handleFloat(Float floatVal, Float floatVal2) {
      guiShadersExt2 = floatVal;
   }

   public void updateGuiCustomAnimationTimer(GuiCustomAnimationTimer guiCustomAnimationTimer5) {
      if (guiCustomAnimationTimer5 != guiCustomAnimationTimer2 && guiCustomAnimationTimer2 instanceof GuiCustomDataHelper) {
         ((GuiCustomDataHelper)guiCustomAnimationTimer2).updateState2();
      }

      guiCustomAnimationTimer2 = guiCustomAnimationTimer5;
   }

   private void updateGuiCustomAnimationHelper(GuiCustomAnimationHelper guiCustomAnimationHelper5) {
      
      this.writeGuiCustomAnimationHelper(guiCustomAnimationHelper5, offsetPx2);
   }

   @Override
   public void handleIndex(int offsetPx5, int offsetPx, GuiRender2DUtilScreen$StateType stateType, int value, char charCode, int value2) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
         this.animationTimer7.interpolate(this.hasKeyBind ? 0 : 1, 2.0F);
         GuiZeroCustomUtil.updateGuiScreen(this);
         if (this.hasKeyBind && this.animationTimer7.getOutput() < 0.01) {
            hasEmpty = !entries.isEmpty();
            if (guiCustomAnimationTimer2 != null && guiCustomAnimationTimer2 instanceof GuiCustomDataHelper && !((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.hasOut) {
               ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.updateState();
            }

            this.updateState8();
         }
      }

      if (stateType == GuiRender2DUtilScreen$StateType.TYPE) {
         if (this.guiCustomAnimationTimer != null && (value2 == 1 || value2 == ZeroDayClient.computeObjectFromClass(HentaiExplorer.class).getKeyBind())) {
            this.guiCustomAnimationTimer = null;
            return;
         }

         if (!customGuiTextField.isFocused() && (value2 == 1 || value2 == ZeroDayClient.computeObjectFromClass(HentaiExplorer.class).getKeyBind())) {
            this.hasKeyBind = true;
         }

         if (customGuiTextField.isFocused() && value2 == 1) {
            customGuiTextField.setFocused(false);
            return;
         }
      }

      if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
         EntityRendererExt.renderAngle3((int)(this.animationTimer7.getOutput() * 15.0F) + 1);
         processInt14(0, 0, this.width, this.height, (int)(this.animationTimer7.getOutput() * 160.0F) << 24);
      }

      float output = this.animationTimer7.getOutput();
      float amountF = this.animationTimer7.getOutput() / 4.0F + 0.75F;
      int rgbColor = new Color(1.0F, 1.0F, 1.0F, output).getRGB();
      int value3 = (int)(this.animationTimer7.getOutput() * 255.0F) << 24 | 45379;
      float amountF2 = this.width / 2.0F;
      float amountF3 = this.width / 4.0F;
      float amountF4 = 50.0F;
      if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
         this.animationTimer2.interpolate(guiCustomAnimationHelper != null && !this.hasGuiCustomAnimationTimer4 ? 1 : 0, 2.0F);
         this.animationTimer4.interpolate(guiCustomAnimationHelper == null ? 1 : 0, 2.0F);
         this.animationTimer.interpolate(this.hasAnimationTimer4 ? 1 : 0, 2.0F);
         this.animationTimer6.interpolate(guiShadersExt2, 2.0F);
         this.animationTimer10.interpolate(guiShadersExt2 > 0.0F ? 1 : 0, 3.0F);
         this.animationTimer14
            .interpolate(!hasCustomFontRenderer26 && (!(guiShadersExt2 <= 0.0F) || guiShadersExt == null || guiShadersExt.labelText2 == null) ? 0 : 1, 2.0F);
         this.animationTimer12.interpolate(hasCustomFontRenderer265 ? 1 : 0, 2.0F);
         this.animationTimer9
            .interpolate(guiShadersExt2 == 1.0F && guiShadersExt != null && guiShadersExt.hasAbsolutePath ? 1 : 0, 3.0F);
         this.animationTimer3.interpolate(this.hasCustomFontRenderer262 ? 1 : 0, 2.0F);
         this.animationTimer13.interpolate(this.hasCustomFontRenderer264 ? 1 : 0, 2.0F);
         this.animationTimer11.interpolate(this.hasCustomFontRenderer263 ? 1 : 0, 2.0F);
      }

      if (stateType == GuiRender2DUtilScreen$StateType.RELEASE && hasAnimationTimer11) {
         hasAnimationTimer11 = false;
      } else {
         if (this.hasGuiCustomAnimationTimer4 && this.animationTimer2.getOutput() <= 0.01) {
            guiCustomAnimationHelper = null;
            this.hasGuiCustomAnimationTimer4 = false;
         }

         FontManager.customFontRenderer33
            .resolveIndex2(
               "Back", 16.0, 16.0F, Render2DUtil.transformIndex3(rgbColor, this.animationTimer2.getOutput() * (1.0F - this.animationTimer5.getOutput() * 0.5F))
            );
         if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
            this.animationTimer5
               .interpolate(
                  checkFloat2(
                        16.0F,
                        16.0F,
                        FontManager.customFontRenderer33.resolveIndex4("Back"),
                        FontManager.customFontRenderer33.getHeight(),
                        offsetPx5,
                        offsetPx
                     )
                     ? 1
                     : 0,
                  2.0F
               );
         }

         if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
            this.animationTimer8.interpolate(entries.isEmpty() ? 0 : 1, 2.0F);
         }

         if (guiCustomAnimationHelper != null) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            FontManager.customFontRenderer33
               .resolveAngle5(
                  guiCustomAnimationHelper.getName(),
                  amountF2,
                  amountF4 + (1.0F - this.animationTimer2.getOutput()) * animationTimer22,
                  Render2DUtil.transformIndex3(rgbColor, 1.0F - guiCustomAnimationHelper.animationTimer2.getOutput() * 0.5F)
               );
            boolean condition = checkFloat2(
                  16.0F,
                  16.0F,
                  FontManager.customFontRenderer33.resolveIndex4("Back"),
                  FontManager.customFontRenderer33.getHeight(),
                  offsetPx5,
                  offsetPx
               )
               || checkFloat2(
                  amountF2 - FontManager.customFontRenderer33.resolveIndex4(guiCustomAnimationHelper.getName()) / 2.0F,
                  amountF4,
                  FontManager.customFontRenderer33.resolveIndex4(guiCustomAnimationHelper.getName()),
                  FontManager.customFontRenderer33.getHeight(),
                  offsetPx5,
                  offsetPx
               );
            if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
               guiCustomAnimationHelper.animationTimer2
                  .interpolate(
                     checkFloat2(
                           amountF2 - FontManager.customFontRenderer33.resolveIndex4(guiCustomAnimationHelper.getName()) / 2.0F,
                           amountF4,
                           FontManager.customFontRenderer33.resolveIndex4(guiCustomAnimationHelper.getName()),
                           FontManager.customFontRenderer33.getHeight(),
                           offsetPx5,
                           offsetPx
                        )
                        ? 1
                        : 0,
                     2.0F
                  );
            }

            boolean condition2 = guiCustomAnimationHelper.offsetPx3 != guiCustomAnimationHelper.offsetPx2;
            if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0 && condition && guiCustomAnimationTimer2 == null && this.guiCustomAnimationTimer == null) {
               this.hasGuiCustomAnimationTimer4 = true;
               return;
            }

            float amountF5 = -guiCustomAnimationHelper.guiSlideAnimationTimer.getAngle();
            int value4 = 0;
            float amountF6 = 0.0F;
            float amountF7 = 0.0F;
            float amountF8 = 6.0F;
            float amountF9 = this.width / 1.9F;
            float amountF10 = 0.0F;
            int value5 = (int)(viewHeight3 * 200.0F) + 100;
            int value6 = 0;
            boolean enabled = false;

            for (GuiCustomAnimationTimer guiCustomAnimationTimer6 : guiCustomAnimationHelper.getCopyOnWriteArrayList()) {
               String url2 = guiCustomAnimationTimer6.getUrl2();
               boolean matchesType = guiCustomAnimationTimer6 instanceof GuiCustomDataHelper;
               if (matchesType) {
                  ((GuiCustomDataHelper)guiCustomAnimationTimer6).getUrl();
               } else {
                  Object target = null;
               }

               GuiCustomFinishedHelper guiCustomFinishedHelper = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(url2);
               if (!guiCustomAnimationTimer6.expanded2 && guiCustomAnimationTimer6.renderPos3 > 0.0F) {
                  updateString(guiCustomAnimationTimer6.getUrl2());
               }

               if (guiCustomAnimationTimer6.renderPos3 == -1.0F) {
                  float[] floatValArr = GuiCustomTextureUtil.resolveAngleArray4(guiCustomFinishedHelper, value5, value5);
                  if (floatValArr != null) {
                     float amountF11 = floatValArr[0];
                     float amountF12 = floatValArr[1];
                     guiCustomAnimationTimer6.renderPos3 = amountF11;
                     guiCustomAnimationTimer6.renderPos6 = amountF12;
                  }
               } else {
                  if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
                     float[] floatValArr2 = GuiCustomTextureUtil.resolveAngleArray4(guiCustomFinishedHelper, value5, value5);
                     if (floatValArr2 != null) {
                        float amountF13 = floatValArr2[0];
                        float amountF14 = floatValArr2[1];
                        guiCustomAnimationTimer6.renderPos3 = amountF13;
                        guiCustomAnimationTimer6.renderPos6 = amountF14;
                     }
                  }

                  if (amountF6 + guiCustomAnimationTimer6.renderPos3 > amountF9) {
                     amountF7 += amountF10 + amountF8;
                     amountF6 = 0.0F;
                     amountF10 = 0.0F;
                  }

                  if (guiCustomAnimationTimer2 == null
                     && stateType == GuiRender2DUtilScreen$StateType.RELEASE
                     && this.guiCustomAnimationTimer == null
                     && value == 0
                     && checkFloat2(
                        (float)(amountF3 + amountF6), (float)(amountF4 + 50.0F + amountF7 + amountF5), (float)guiCustomAnimationTimer6.renderPos3, (float)guiCustomAnimationTimer6.renderPos6, offsetPx5, offsetPx
                     )) {
                     if (hasGuiCustomAnimationTimer) {
                        hasGuiCustomAnimationTimer = false;
                     } else {
                        this.updateGuiCustomAnimationTimer(guiCustomAnimationTimer6);
                        this.hasAnimationTimer2 = false;
                     }

                     return;
                  }

                  if (hasGuiCustomAnimationTimer3 && stateType == GuiRender2DUtilScreen$StateType.RELEASE) {
                     hasGuiCustomAnimationTimer3 = false;
                  }

                  if (guiCustomAnimationTimer2 == null
                     && stateType == GuiRender2DUtilScreen$StateType.CLICK
                     && this.guiCustomAnimationTimer == null
                     && value == 0
                     && checkFloat2(
                        (float)(amountF3 + amountF6), (float)(amountF4 + 50.0F + amountF7 + amountF5), (float)guiCustomAnimationTimer6.renderPos3, (float)guiCustomAnimationTimer6.renderPos6, offsetPx5, offsetPx
                     )) {
                     hasGuiCustomAnimationTimer3 = true;
                     offsetPx3 = offsetPx5;
                     offsetPx4 = offsetPx;
                  }

                  if (stateType == GuiRender2DUtilScreen$StateType.TYPE && value2 == 57 && guiCustomAnimationTimer2 != null && guiCustomAnimationTimer2 instanceof GuiCustomDataHelper) {
                     ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.updateState();
                     return;
                  }

                  boolean condition3 = guiCustomAnimationTimer2 != guiCustomAnimationTimer6 && amountF4 + 50.0F + amountF7 + amountF5 + guiCustomAnimationTimer6.renderPos6 < 0.0F
                     || amountF4 + 50.0F + amountF7 + amountF5 > this.height;
                  boolean enabled2 = checkFloat2(
                     (float)(amountF3 + amountF6), (float)(amountF4 + 50.0F + amountF7 + amountF5), (float)guiCustomAnimationTimer6.renderPos3, (float)guiCustomAnimationTimer6.renderPos6, offsetPx5, offsetPx
                  );
                  if (stateType == GuiRender2DUtilScreen$StateType.CLICK
                     && value == 1
                     && enabled2
                     && !condition3
                     && this.guiCustomAnimationTimer == null
                     && guiCustomAnimationTimer2 == null) {
                     if (!entries2.contains(guiCustomAnimationTimer6)) {
                        guiCustomAnimationTimer6.renderPos5 = amountF3 + amountF6;
                        guiCustomAnimationTimer6.renderPos4 = amountF4 + 50.0F + amountF7 + amountF5;
                     }

                     this.guiCustomAnimationTimer = guiCustomAnimationTimer6;
                     this.offsetPx5 = offsetPx5;
                     this.offsetPx = offsetPx;
                     return;
                  }

                  if (!condition3 && guiCustomFinishedHelper.width > 0) {
                     if (stateType == GuiRender2DUtilScreen$StateType.TICK && guiCustomFinishedHelper.offsetPx6 < 10) {
                        guiCustomFinishedHelper.offsetPx6++;
                        enabled = true;
                     }

                     if (guiCustomFinishedHelper.offsetPx6 >= 10) {
                        if (guiCustomAnimationTimer6.animationTimer.getOutput() >= 0.4 || value4 == 0) {
                           value6++;
                        }

                        if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
                           guiCustomAnimationTimer6.animationTimer
                              .interpolate(guiCustomAnimationTimer2 != guiCustomAnimationTimer6 && this.hasGuiCustomAnimationTimer4 ? 0.0F : 1.0F * (enabled2 && Mouse.isButtonDown(0) ? 0.95F : 1.0F), 2.0F);
                           if (guiCustomAnimationTimer2 != guiCustomAnimationTimer6) {
                              guiCustomAnimationTimer6.animationTimer2.interpolate(0.0F, 2.0F);
                           }
                        }

                        GlStateManager.pushMatrix();
                        processFloat4(
                           amountF3 + amountF6 + guiCustomAnimationTimer6.renderPos3 / 2.0F,
                           amountF4 + 50.0F + amountF7 + amountF5 + guiCustomAnimationTimer6.renderPos6 / 2.0F,
                           guiCustomAnimationTimer6.animationTimer.getOutput() * this.animationTimer7.getOutput()
                        );
                        if (enabled2) {
                           Gui.processFloat6(
                              amountF3 + amountF6 - 1.0F,
                              amountF4 + 50.0F + amountF7 + amountF5 - 1.0F,
                              guiCustomAnimationTimer6.renderPos3 + 2.0F,
                              guiCustomAnimationTimer6.renderPos6 + 2.0F,
                              Render2DUtil.transformIndex3(
                                 -1879048192,
                                 guiCustomAnimationTimer6.animationTimer.getOutput()
                                    * this.animationTimer7.getOutput()
                                    * (guiCustomAnimationTimer2 != null ? 1.0F - guiCustomAnimationTimer2.animationTimer2.getOutput() : 1.0F)
                              )
                           );
                        }

                        GL11.glEnable(3042);
                        GL11.glDisable(3008);
                        if (guiCustomFinishedHelper.resourceLocation != null) {
                           minecraft.getTextureManager().bindTexture(guiCustomFinishedHelper.resourceLocation);
                           GuiCustomTextureUtil.renderAngle6(
                              amountF3 + amountF6,
                              amountF4 + 50.0F + amountF7 + amountF5,
                              0.0F,
                              0.0F,
                              guiCustomFinishedHelper,
                              Render2DUtil.transformIndex3(
                                 rgbColor,
                                 guiCustomAnimationTimer6.animationTimer.getOutput()
                                    * this.animationTimer7.getOutput()
                                    * (guiCustomAnimationTimer2 != null ? 1.0F - guiCustomAnimationTimer2.animationTimer2.getOutput() : 1.0F)
                              ),
                              value5,
                              value5
                           );
                           if (matchesType) {
                              if (((GuiCustomDataHelper)guiCustomAnimationTimer6).getWidth() == 0 || ((GuiCustomDataHelper)guiCustomAnimationTimer6).getHeight() == 0) {
                                 ((GuiCustomDataHelper)guiCustomAnimationTimer6).setWidth(guiCustomFinishedHelper.width);
                                 ((GuiCustomDataHelper)guiCustomAnimationTimer6).setHeight(guiCustomFinishedHelper.height);
                              }

                              Render2DUtil.renderString2(
                                 "play.png",
                                 amountF3 + amountF6,
                                 amountF4 + 50.0F + amountF7 + amountF5,
                                 20.0F,
                                 20.0F,
                                 guiCustomAnimationTimer6.animationTimer.getOutput()
                                    * this.animationTimer7.getOutput()
                                    * (guiCustomAnimationTimer2 != null ? 1.0F - guiCustomAnimationTimer2.animationTimer2.getOutput() : 1.0F)
                              );
                           }
                        }

                        GlStateManager.popMatrix();
                     }
                  }

                  amountF6 += guiCustomAnimationTimer6.renderPos3 + amountF8;
                  if (guiCustomAnimationTimer6.renderPos6 > amountF10) {
                     amountF10 = guiCustomAnimationTimer6.renderPos6;
                  }

                  value4++;
               }
            }

            if (this.guiCustomAnimationTimer != null) {
               boolean condition4 = this.guiCustomAnimationTimer instanceof GuiCustomDataHelper && ((GuiCustomDataHelper)this.guiCustomAnimationTimer).getUrl().startsWith("file://");
               minecraft.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/dialog.png"));
               Gui.processDouble10(
                  this.offsetPx5 - 6,
                  this.offsetPx - 20,
                  0.0,
                  0.0,
                  87.0,
                  40.0,
                  87.0,
                  60.0
               );
               Gui.processDouble10(
                  this.offsetPx5 - 6,
                  this.offsetPx - 20 + (!condition4 && this.guiCustomAnimationTimer instanceof GuiCustomDataHelper ? 41.5F : 51.5F),
                  0.0,
                  41.5,
                  87.0,
                  17.0,
                  87.0,
                  60.0
               );
               Gui.processDouble10(
                  this.offsetPx5 - 6,
                  this.offsetPx - 20 + 40,
                  0.0,
                  30.0,
                  87.0,
                  !condition4 && this.guiCustomAnimationTimer instanceof GuiCustomDataHelper ? 1.5F : 11.5F,
                  87.0,
                  60.0
               );

               for (int idx = 0; idx < (condition4 ? 5 : (this.guiCustomAnimationTimer instanceof GuiCustomDataHelper ? 4 : 5)); idx++) {
                  if (checkFloat2(this.offsetPx5 + 7.5F, this.offsetPx - 10 + 10 * idx, 65.0F, 10.0F, offsetPx5, offsetPx)) {
                     Gui.processFloat6(this.offsetPx5 + 7.5F, this.offsetPx - 10 + 10 * idx, 65.0F, 10.0F, -16731837);
                  }
               }

               if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0) {
                  if (checkFloat2(this.offsetPx5 + 7.5F, this.offsetPx - 10, 65.0F, 10.0F, offsetPx5, offsetPx)) {
                     if (!entries2.contains(this.guiCustomAnimationTimer)) {
                        this.guiCustomAnimationTimer.renderPos2 = this.guiCustomAnimationTimer.renderPos3;
                        this.guiCustomAnimationTimer.renderPos = this.guiCustomAnimationTimer.renderPos6;
                        entries2.add(this.guiCustomAnimationTimer);
                     } else {
                        entries2.remove(this.guiCustomAnimationTimer);
                     }

                     this.guiCustomAnimationTimer = null;
                     hasGuiCustomAnimationTimer = true;
                     return;
                  }

                  if (checkFloat2(this.offsetPx5 + 7.5F, this.offsetPx - 10 + 10, 65.0F, 10.0F, offsetPx5, offsetPx)) {
                     GuiCustomAnimationTimer guiCustomAnimationTimer7 = this.guiCustomAnimationTimer;
                     new Thread((java.lang.Runnable) (() -> intent.zeroday.ui.screen.GuiCustomWidget.writeGuiCustomAnimationTimer(this.guiCustomAnimationTimer))).start();
                     this.guiCustomAnimationTimer = null;
                     hasGuiCustomAnimationTimer = true;
                     return;
                  }

                  if (checkFloat2(this.offsetPx5 + 7.5F, this.offsetPx - 10 + 20, 65.0F, 10.0F, offsetPx5, offsetPx)) {
                     GuiCustomUtilHelper.updateString(
                        this.guiCustomAnimationTimer instanceof GuiCustomDataHelper
                           ? ((GuiCustomDataHelper)this.guiCustomAnimationTimer).getUrl()
                           : this.guiCustomAnimationTimer.getUrl2()
                     );
                     this.guiCustomAnimationTimer = null;
                     hasGuiCustomAnimationTimer = true;
                     return;
                  }

                  if (!(this.guiCustomAnimationTimer instanceof GuiCustomDataHelper)
                     && checkFloat2(this.offsetPx5 + 7.5F, this.offsetPx - 10 + 30, 65.0F, 10.0F, offsetPx5, offsetPx)) {
                     if (guiCustomAnimationTimer3 != null && this.guiCustomAnimationTimer != null && guiCustomAnimationTimer3.equals(this.guiCustomAnimationTimer.getUrl2())) {
                        GuiCustomUtil.updateState();
                        guiCustomAnimationTimer3 = null;
                     } else {
                        GuiCustomUtil.updateString(guiCustomAnimationTimer3 = this.guiCustomAnimationTimer.getUrl2());
                     }

                     this.guiCustomAnimationTimer = null;
                     hasGuiCustomAnimationTimer = true;
                     return;
                  }

                  if (checkFloat2(
                     this.offsetPx5 + 7.5F,
                     this.offsetPx - 10 + (!condition4 && this.guiCustomAnimationTimer instanceof GuiCustomDataHelper ? 30 : 40),
                     65.0F,
                     10.0F,
                     offsetPx5,
                     offsetPx
                  )) {
                     if (!GuiCustomGuiCustom.guiCustomGuiCustom.expanded2
                        || GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType != GuiCustomModeType.IMAGE && GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType != GuiCustomModeType.GIF) {
                        if (GuiCustomGuiCustom.guiCustomGuiCustom.expanded2 && GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType == GuiCustomModeType.VIDEO) {
                           GuiCustomGuiCustom.guiCustomGuiCustom.updateState2();
                        } else if (this.guiCustomAnimationTimer instanceof GuiCustomDataHelper) {
                           GuiCustomDataHelper guiCustomDataHelper3 = (GuiCustomDataHelper)this.guiCustomAnimationTimer;
                           GuiCustomGuiCustom.guiCustomGuiCustom.handleString(guiCustomDataHelper3.getUrl(), guiCustomDataHelper3.getWidth(), guiCustomDataHelper3.getHeight(), false);
                        } else if (GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(this.guiCustomAnimationTimer.getUrl2()).hasByteValArray) {
                           GuiCustomGuiCustom.guiCustomGuiCustom.updateGuiCustomAnimationTimer(this.guiCustomAnimationTimer);
                        } else {
                           GuiCustomGuiCustom.guiCustomGuiCustom.updateGuiCustomAnimationTimer2(this.guiCustomAnimationTimer);
                        }
                     } else {
                        GuiCustomGuiCustom.guiCustomGuiCustom.expanded2 = false;
                        GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomAnimationTimer = null;
                     }

                     this.guiCustomAnimationTimer = null;
                     hasGuiCustomAnimationTimer = true;
                     return;
                  }

                  if (condition4 && checkFloat2(this.offsetPx5 + 7.5F, this.offsetPx - 10 + 30, 65.0F, 10.0F, offsetPx5, offsetPx)) {
                     synchronized (((GuiCustomDataUtil)guiCustomAnimationHelper).getCopyOnWriteArrayList()) {
                        File file5 = new File(this.guiCustomAnimationTimer.getUrl2().replace("file://", ""));
                        File file6 = new File(file5.getAbsolutePath().replace(".zdi", ".zd"));
                        file6.delete();
                        file5.delete();
                        ((GuiCustomDataUtil)guiCustomAnimationHelper).getCopyOnWriteArrayList().remove(this.guiCustomAnimationTimer);
                     }

                     this.guiCustomAnimationTimer = null;
                     hasGuiCustomAnimationTimer = true;
                     return;
                  }
               }

               if (stateType == GuiRender2DUtilScreen$StateType.CLICK) {
                  this.guiCustomAnimationTimer = null;
                  hasGuiCustomAnimationTimer = true;
                  return;
               }

               FontManager.customFontRenderer36
                  .resolveIndex2(
                     !entries2.contains(this.guiCustomAnimationTimer) ? "Pin Image" : "Unpin Image",
                     (double)(this.offsetPx5 + 7.5F + 2.5F),
                     (float)(this.offsetPx - 10 + 2),
                     -1
                  );
               FontManager.customFontRenderer36
                  .resolveIndex2("Save Image", (double)(this.offsetPx5 + 7.5F + 2.5F), (float)(this.offsetPx - 10 + 2 + 10), -1);
               FontManager.customFontRenderer36
                  .resolveIndex2("Copy URL", (double)(this.offsetPx5 + 7.5F + 2.5F), (float)(this.offsetPx - 10 + 2 + 20), -1);
               if (!(this.guiCustomAnimationTimer instanceof GuiCustomDataHelper)) {
                  FontManager.customFontRenderer36
                     .resolveIndex2(
                        guiCustomAnimationTimer3 != null && this.guiCustomAnimationTimer != null && guiCustomAnimationTimer3.equals(this.guiCustomAnimationTimer.getUrl2())
                           ? "Reset Cape"
                           : "Set Cape",
                        (double)(this.offsetPx5 + 7.5F + 2.5F),
                        (float)(this.offsetPx - 10 + 2 + 30),
                        -1
                     );
               }

               FontManager.customFontRenderer36
                  .resolveIndex2(
                     !GuiCustomGuiCustom.guiCustomGuiCustom.expanded2
                           || GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType != GuiCustomModeType.IMAGE
                              && GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType != GuiCustomModeType.GIF
                              && GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomModeType != GuiCustomModeType.VIDEO
                        ? "Set Sky"
                        : "Reset Sky",
                     (double)(this.offsetPx5 + 7.5F + 2.5F),
                     (float)(this.offsetPx - 10 + 2 + (!condition4 && this.guiCustomAnimationTimer instanceof GuiCustomDataHelper ? 30 : 40)),
                     -1
                  );
               if (condition4) {
                  FontManager.customFontRenderer36
                     .resolveIndex2("Delete Video", (double)(this.offsetPx5 + 7.5F + 2.5F), (float)(this.offsetPx - 10 + 2 + 30), -1);
               }
            }

            if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
               guiCustomAnimationHelper.animationTimer.interpolate(condition2 ? 1 : 0, 2.0F);
               guiCustomAnimationHelper.guiSlideAnimationTimer.updateState2();
               this.guiSlideAnimationTimer.updateState2();
               if (guiCustomAnimationHelper.guiSlideAnimationTimer.animationTimer2 - guiCustomAnimationHelper.guiSlideAnimationTimer.renderPos == 0.0F
                  && !enabled
                  && !guiCustomAnimationHelper.expanded) {
                  this.writeGuiCustomAnimationHelper2(guiCustomAnimationHelper);
               }
            }

            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               this.width - 24,
               amountF4 + Math.round(guiCustomAnimationHelper.guiSlideAnimationTimer.getAngle2() * ((this.height - amountF4 * 2.0F) / 2.0F) * 2.0F) / 2.0F,
               8.0F,
               28.0F,
               8.0F,
               4.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput() + 0.001F,
               false
            );
            
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               this.width - 24,
               amountF4
                  + Math.round(guiCustomAnimationHelper.guiSlideAnimationTimer.getAngle2() * ((this.height - amountF4 * 2.0F) / 2.0F) * 2.0F) / 2.0F
                  + (this.height - amountF4 * 2.0F) / 2.0F
                  - 4.0F,
               0.0F,
               28.0F,
               8.0F,
               4.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput() + 0.001F,
               false
            );
            
            Gui.processFloat6(
               this.width - 24,
               amountF4 + 4.0F + guiCustomAnimationHelper.guiSlideAnimationTimer.getAngle2() * ((this.height - amountF4 * 2.0F) / 2.0F),
               8.0F,
               (this.height - amountF4 * 2.0F) / 2.0F - 8.0F,
               Render2DUtil.transformIndex3(1342177280, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
            );
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               16.0F,
               amountF4,
               0.0F,
               12.0F,
               24.0F,
               12.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput(),
               false
            );
            
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               16.0F,
               this.height - amountF4 * 2.0F - 12.0F + amountF4,
               0.0F,
               0.0F,
               24.0F,
               12.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput(),
               false
            );
            
            Gui.processFloat6(
               16.0F,
               amountF4 + 12.0F,
               24.0F,
               this.height - amountF4 * 2.0F - 24.0F,
               Render2DUtil.transformIndex3(1073741824, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
            );
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               56.0F,
               amountF4,
               0.0F,
               12.0F,
               24.0F,
               12.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput(),
               false
            );
            
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               56.0F,
               this.height - amountF4 * 2.0F - 12.0F + amountF4,
               0.0F,
               0.0F,
               24.0F,
               12.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput(),
               false
            );
            Gui.processFloat6(
               56.0F,
               amountF4 + 12.0F,
               24.0F,
               this.height - amountF4 * 2.0F - 24.0F,
               Render2DUtil.transformIndex3(1073741824, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
            );
            FontManager.customFontRenderer26
               .resolveAngle5(
                  "Size",
                  28.0F,
                  this.height - amountF4 + 8.0F,
                  Render2DUtil.transformIndex3(rgbColor, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
               );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            FontManager.customFontRenderer26
               .resolveAngle5(
                  (int)(viewHeight3 * 200.0F) + 100 + "px",
                  28.0F,
                  this.height - amountF4 + 22.0F,
                  Render2DUtil.transformIndex3(rgbColor, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
               );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            FontManager.customFontRenderer26
               .resolveAngle5(
                  "Opacity",
                  68.0F,
                  this.height - amountF4 + 8.0F,
                  Render2DUtil.transformIndex3(rgbColor, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
               );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            FontManager.customFontRenderer26
               .resolveAngle5(
                  (int)(viewHeight2 * 100.0F) + "%",
                  68.0F,
                  this.height - amountF4 + 22.0F,
                  Render2DUtil.transformIndex3(rgbColor, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
               );
            boolean enabled3 = checkFloat2(this.width - 37 - 8, this.height - 37 - 8, 37.0F, 38.0F, offsetPx5, offsetPx);
            if (stateType == GuiRender2DUtilScreen$StateType.CLICK
               && value == 0
               && enabled3
               && guiCustomAnimationTimer2 == null
               && (HttpPipelineConnectionExt.isActive2() || HttpPipelineConnectionExt.isActive())) {
               if (HttpPipelineConnectionExt.isActive2()) {
                  HttpPipelineConnectionExt.updateState();
               } else if (HttpPipelineConnectionExt.isActive()) {
                  HttpPipelineConnectionExt.updateState2();
               }

               return;
            }

            if (HttpPipelineConnectionExt.isActive2() || HttpPipelineConnectionExt.isActive()) {
               Render2DUtil.renderString3(
                  "ui/music_controls.png",
                  this.width - 37 - 8,
                  this.height - 37 - 8,
                  HttpPipelineConnectionExt.isActive() ? 40 : 0,
                  0.0F,
                  38.5F,
                  37.0F,
                  77.0F,
                  37.0F,
                  output
                     * this.animationTimer2.getOutput()
                     * this.animationTimer7.getOutput()
                     * (1.0F - (guiCustomAnimationTimer2 != null ? guiCustomAnimationTimer2.animationTimer2.getOutput() : 0.0F))
                     * (enabled3 ? 0.7F : 1.0F),
                  true
               );
            }

            if (stateType == GuiRender2DUtilScreen$StateType.DRAW && condition2) {
               FontManager.customFontRenderer26
                  .resolveAngle5(
                     "Loading" + "...".substring(2 - (int)(System.currentTimeMillis() / 500L % 3L)),
                     amountF2 + 12.0F,
                     this.height - 50 + FontManager.customFontRenderer27.getHeight() / 2.0F,
                     Render2DUtil.transformIndex3(rgbColor, 0.9F * guiCustomAnimationHelper.animationTimer.getOutput())
                  );
               float amountF15 = amountF2 - 28.0F;
               float amountF16 = this.height - 50 + 4;
               minecraft.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/status-sheet.png"));
               GlStateManager.pushMatrix();
               GlStateManager.translate(amountF15 + 5.0F, amountF16 + 5.0F, 0.0F);
               GlStateManager.rotate((float)(System.currentTimeMillis() / 2L % 360L), 0.0F, 0.0F, 1.0F);
               GlStateManager.translate(-(amountF15 + 5.0F), -(amountF16 + 5.0F), 0.0F);
               GlStateManager.enableBlend();
               Render2DUtil.B_();
               GlStateManager.color(1.0F, 1.0F, 1.0F, output * guiCustomAnimationHelper.animationTimer.getOutput());
               Gui.processDouble10(amountF15, amountF16, 0.0, 0.0, 10.0, 10.0, 30.0, 10.0);
               GlStateManager.popMatrix();
            }

            guiCustomAnimationHelper.guiSlideAnimationTimer.renderPos2 = 40.0F;
            guiCustomAnimationHelper.guiSlideAnimationTimer.renderPos = amountF7 - amountF4 - amountF10 + 20.0F;
            enabled3 = checkFloat2(
               (float)16.0F,
               (float)(amountF4 + 8.0F + viewHeight3 * (this.height - amountF4 * 2.0F) / 2.0F),
               (float)24.0F,
               (float)((this.height - amountF4 * 2.0F - 32.0F) / 2.0F),
               offsetPx5,
               offsetPx
            );
            boolean enabled4 = checkFloat2(
               (float)56.0F,
               (float)(amountF4 + 8.0F + viewHeight2 * (this.height - amountF4 * 2.0F) / 2.0F),
               (float)24.0F,
               (float)((this.height - amountF4 * 2.0F - 32.0F) / 2.0F),
               offsetPx5,
               offsetPx
            );
            if (guiCustomAnimationTimer2 == null && stateType == GuiRender2DUtilScreen$StateType.RELEASE && value == 0) {
               hasGuiCustomAnimationTimer2 = false;
               activeState = false;
               return;
            }

            if (guiCustomAnimationTimer2 == null && hasGuiCustomAnimationTimer2 && stateType == GuiRender2DUtilScreen$StateType.DRAW) {
               float elapsedMs = offsetPx - guiCustomAnimationTimer23;
               viewHeight3 = Math.min((this.height - amountF4 * 2.0F) / 2.0F, Math.max(0.0F, viewHeight4 + elapsedMs))
                  / ((this.height - amountF4 * 2.0F) / 2.0F);
            }

            if (guiCustomAnimationTimer2 == null && activeState && stateType == GuiRender2DUtilScreen$StateType.DRAW) {
               float elapsedMs2 = offsetPx - guiCustomAnimationTimer22;
               viewHeight2 = Math.min((this.height - amountF4 * 2.0F) / 2.0F, Math.max(0.0F, viewHeight + elapsedMs2))
                  / ((this.height - amountF4 * 2.0F) / 2.0F);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               24.0F,
               amountF4 + 8.25F + viewHeight3 * (this.height - amountF4 * 2.0F) / 2.0F,
               8.0F,
               24.0F,
               8.0F,
               4.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput() * this.animationTimer7.getOutput() + 0.001F,
               false
            );
            
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               24.0F,
               amountF4 + 7.75F + viewHeight3 * (this.height - amountF4 * 2.0F) / 2.0F + (this.height - amountF4 * 2.0F - 32.0F) / 2.0F - 4.0F,
               0.0F,
               24.0F,
               8.0F,
               4.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput() * this.animationTimer7.getOutput() + 0.001F,
               false
            );
            
            Gui.processFloat6(
               24.0F,
               amountF4 + 8.0F + 4.0F + viewHeight3 * (this.height - amountF4 * 2.0F) / 2.0F,
               8.0F,
               (this.height - amountF4 * 2.0F - 32.0F) / 2.0F - 8.0F,
               Render2DUtil.transformIndex3(value3, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
            );
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               64.0F,
               amountF4 + 8.25F + viewHeight2 * (this.height - amountF4 * 2.0F) / 2.0F,
               8.0F,
               24.0F,
               8.0F,
               4.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput() * this.animationTimer7.getOutput() + 0.001F,
               false
            );
            
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               64.0F,
               amountF4 + 7.75F + viewHeight2 * (this.height - amountF4 * 2.0F) / 2.0F + (this.height - amountF4 * 2.0F - 32.0F) / 2.0F - 4.0F,
               0.0F,
               24.0F,
               8.0F,
               4.0F,
               24.0F,
               32.0F,
               this.animationTimer2.getOutput() * this.animationTimer7.getOutput() * this.animationTimer7.getOutput() + 0.001F,
               false
            );
            Gui.processFloat6(
               64.0F,
               amountF4 + 8.0F + 4.0F + viewHeight2 * (this.height - amountF4 * 2.0F) / 2.0F,
               8.0F,
               (this.height - amountF4 * 2.0F - 32.0F) / 2.0F - 8.0F,
               Render2DUtil.transformIndex3(value3, this.animationTimer2.getOutput() * this.animationTimer7.getOutput())
            );
            if (guiCustomAnimationTimer2 == null && enabled4) {
               if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0) {
                  guiCustomAnimationTimer22 = offsetPx;
                  viewHeight = viewHeight2 * (this.height - amountF4 * 2.0F) / 2.0F;
                  activeState = true;
               }
            } else if (guiCustomAnimationTimer2 == null && enabled3) {
               if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0) {
                  guiCustomAnimationTimer23 = offsetPx;
                  viewHeight4 = viewHeight3 * (this.height - amountF4 * 2.0F) / 2.0F;
                  hasGuiCustomAnimationTimer2 = true;
               }
            } else if (guiCustomAnimationTimer2 == null && !enabled3) {
               guiCustomAnimationHelper.guiSlideAnimationTimer.updateState();
            } else {
               this.guiSlideAnimationTimer.renderPos = 100.0F;
               this.guiSlideAnimationTimer.renderPos2 = 0.5F;
               this.guiSlideAnimationTimer.updateState();
            }

            if (guiCustomAnimationTimer2 != null) {
               if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
                  guiCustomAnimationTimer2.animationTimer2.interpolate(this.hasAnimationTimer2 ? 0 : 1, 1.5F);
               }

               if (this.hasAnimationTimer2 && guiCustomAnimationTimer2.animationTimer2.getOutput() <= 0.01) {
                  this.hasAnimationTimer2 = false;
                  this.updateGuiCustomAnimationTimer((GuiCustomAnimationTimer)null);
                  return;
               }

               if (stateType == GuiRender2DUtilScreen$StateType.TYPE) {
                  if (value2 == 205 || value2 == 208) {
                     int value7 = guiCustomAnimationHelper.getCopyOnWriteArrayList().indexOf(guiCustomAnimationTimer2);
                     if (guiCustomAnimationHelper.getCopyOnWriteArrayList().size() - 1 > value7) {
                        this.updateGuiCustomAnimationTimer(guiCustomAnimationHelper.getCopyOnWriteArrayList().get(value7 + 1));
                        guiCustomAnimationTimer2.animationTimer2.setImmediate(1.0F);
                        guiCustomAnimationTimer2.animationTimer.setImmediate(1.0F);
                     } else {
                        this.writeGuiCustomAnimationHelper2(guiCustomAnimationHelper);
                     }
                  }

                  if (value2 == 203 || value2 == 200) {
                     int value8 = guiCustomAnimationHelper.getCopyOnWriteArrayList().indexOf(guiCustomAnimationTimer2);
                     if (value8 > 0) {
                        this.updateGuiCustomAnimationTimer(guiCustomAnimationHelper.getCopyOnWriteArrayList().get(value8 - 1));
                        guiCustomAnimationTimer2.animationTimer2.setImmediate(1.0F);
                        guiCustomAnimationTimer2.animationTimer.setImmediate(1.0F);
                     }
                  }
               }

               String url3 = guiCustomAnimationTimer2.getUrl2();
               GuiCustomFinishedHelper guiCustomFinishedHelper2 = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(url3);
               if (guiCustomFinishedHelper2.offsetPx6 < 10) {
                  this.timerUtil.reset();
               }

               if (stateType == GuiRender2DUtilScreen$StateType.TICK
                  && hasViewHeight
                  && this.timerUtil.hasTimeElapsed(2500L, true)
                  && guiCustomAnimationTimer2.renderPos3 != -1.0F
                  && guiCustomFinishedHelper2.offsetPx6 >= 10) {
                  int value9 = guiCustomAnimationHelper.getCopyOnWriteArrayList().indexOf(guiCustomAnimationTimer2);
                  if (guiCustomAnimationHelper.getCopyOnWriteArrayList().size() - 1 > value9) {
                     this.updateGuiCustomAnimationTimer(guiCustomAnimationHelper.getCopyOnWriteArrayList().get(value9 + 1));
                     guiCustomAnimationTimer2.animationTimer2.setImmediate(1.0F);
                     guiCustomAnimationTimer2.animationTimer.setImmediate(1.0F);
                  } else {
                     this.writeGuiCustomAnimationHelper2(guiCustomAnimationHelper);
                  }
               }

               if (guiCustomFinishedHelper2.width != 0) {
                  if (stateType == GuiRender2DUtilScreen$StateType.TICK && guiCustomFinishedHelper2.offsetPx6 < 10) {
                     guiCustomFinishedHelper2.offsetPx6++;
                  }

                  if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 1) {
                     this.guiSlideAnimationTimer.animationTimer2 = 0.0F;
                  }

                  float[] floatValArr3 = GuiCustomTextureUtil.resolveAngleArray4(guiCustomFinishedHelper2, (int)(this.width / 1.2F), (int)(this.height / 1.2F));
                  int offsetPx2 = guiCustomFinishedHelper2.offsetPx3;
                  int offsetPx8 = guiCustomFinishedHelper2.offsetPx8;
                  if (floatValArr3 != null) {
                     offsetPx2 = (int)floatValArr3[0];
                     offsetPx8 = (int)floatValArr3[1];
                  }

                  if (guiCustomFinishedHelper2.offsetPx6 >= 10) {
                     Gui.processDouble9(
                        0.0,
                        0.0,
                        this.width,
                        this.height,
                        Render2DUtil.transformIndex3(-1879048192, this.animationTimer7.getOutput() * guiCustomAnimationTimer2.animationTimer2.getOutput())
                     );
                     GlStateManager.pushMatrix();
                     float amountF17 = this.hasAnimationTimer2 ? 0.0F : offsetPx5 - amountF2;
                     float amountF18 = this.hasAnimationTimer2 ? 0.0F : offsetPx - this.height / 2.0F;
                     float amountF19 = amountF17 < 0.0F ? -1 : 1;
                     float amountF20 = amountF18 < 0.0F ? -1 : 1;
                     processFloat4(
                        amountF2
                           + (float)(amountF19 * Math.pow(Math.abs(amountF17), 1.2000000000000002))
                              * (1.0F / (this.guiSlideAnimationTimer.getAngle3() + 0.1F))
                              * guiCustomAnimationTimer2.animationTimer2.getOutput(),
                        this.height / 2.0F
                           + (float)(amountF20 * Math.pow(Math.abs(amountF18), 1.2)) * (1.0F / (this.guiSlideAnimationTimer.getAngle3() + 0.1F)),
                        guiCustomAnimationTimer2.animationTimer.getOutput() * this.animationTimer7.getOutput() * guiCustomAnimationTimer2.animationTimer2.getOutput()
                           + this.guiSlideAnimationTimer.getAngle3()
                     );
                     GL11.glEnable(3042);
                     GL11.glDisable(3008);
                     if (guiCustomFinishedHelper2.resourceLocation != null) {
                        minecraft.getTextureManager().bindTexture(guiCustomFinishedHelper2.resourceLocation);
                        if (guiCustomAnimationTimer2 instanceof GuiCustomDataHelper) {
                           if (((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders != null
                              && this.guiSlideAnimationTimer.getAngle3() < 0.1F
                              && checkFloat2(amountF2 - offsetPx2 / 2.0F, this.height / 2.0F - offsetPx8 / 2.0F, offsetPx2, offsetPx8, offsetPx5, offsetPx)) {
                              float amountF21 = amountF2 - offsetPx2 / 2.0F;
                              float amountF22 = this.height / 2.0F - offsetPx8 / 2.0F;
                              int value10 = (int)(
                                 Math.max(0.0F, Math.min(1.0F, (offsetPx5 - amountF21) / offsetPx2)) * ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.offsetPx2
                              );
                              int value11 = (int)(
                                 Math.max(0.0F, Math.min(1.0F, (offsetPx - amountF22) / offsetPx8)) * ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.offsetPx
                              );
                              boolean enabled5 = false;
                              if (stateType == GuiRender2DUtilScreen$StateType.RELEASE && value == 1) {
                                 ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.guiClientApiHelper.injectMouseButton(value10, value11, 0, 1, false, 1);
                                 ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.guiClientApiHelper.injectMouseMove(0, -10, 0, true);
                                 enabled5 = true;
                              }

                              if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 1) {
                                 ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.guiClientApiHelper.injectMouseButton(value10, value11, 0, 1, true, 1);
                                 enabled5 = true;
                              }

                              if (Mouse.isButtonDown(1) && stateType == GuiRender2DUtilScreen$StateType.TICK) {
                                 ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.guiClientApiHelper.injectMouseMove(value10, value11, 0, false);
                                 ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.guiClientApiHelper.injectMouseButton(value10, value11, 0, 1, true, 1);
                                 enabled5 = true;
                              }

                              if (enabled5 && HentaiExplorer.hentaiExplorer != null) {
                                 ((GuiCustomDataHelper)guiCustomAnimationTimer2)
                                    .guiCustomGuiShaders
                                    .updateAngle((float)(HentaiExplorer.hentaiExplorer.volumeSetting.getValue() / (100.0)));
                              }
                           }

                           ((GuiCustomDataHelper)guiCustomAnimationTimer2).renderAngle(Math.min(1.0F, this.guiSlideAnimationTimer.animationTimer2 / 4.0F + 0.25F));
                        }

                        GuiCustomTextureUtil.renderAngle6(
                           amountF2 - offsetPx2 / 2.0F,
                           this.height / 2.0F - offsetPx8 / 2.0F,
                           0.0F,
                           0.0F,
                           guiCustomFinishedHelper2,
                           Render2DUtil.transformIndex3(
                              rgbColor,
                              guiCustomAnimationTimer2.animationTimer.getOutput()
                                 * this.animationTimer7.getOutput()
                                 * guiCustomAnimationTimer2.animationTimer2.getOutput()
                           ),
                           offsetPx2,
                           offsetPx8
                        );
                     }

                     GlStateManager.popMatrix();
                     GL11.glDisable(3042);
                  }
               }

               boolean enabled6 = checkFloat2(this.width - 77 - 8 - 37 - 3, this.height - 37 - 8, 37.0F, 38.0F, offsetPx5, offsetPx);
               boolean enabled7 = checkFloat2(this.width - 77 - 8 - 77 - 12 - 3 - (hasViewHeight ? 6 : 0), this.height - 37 - 8, 37.0F, 38.0F, offsetPx5, offsetPx);
               if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0 && enabled6) {
                  hasViewHeight = !hasViewHeight;
                  return;
               }

               if (stateType == GuiRender2DUtilScreen$StateType.CLICK
                  && value == 0
                  && enabled7
                  && (HttpPipelineConnectionExt.isActive2() || HttpPipelineConnectionExt.isActive())) {
                  if (HttpPipelineConnectionExt.isActive2()) {
                     HttpPipelineConnectionExt.updateState();
                  } else if (HttpPipelineConnectionExt.isActive()) {
                     HttpPipelineConnectionExt.updateState2();
                  }

                  return;
               }

               if (hasViewHeight) {
                  processFloat6(
                     this.width - 77 - 8 - 37 - 3 - 2,
                     this.height - 37 - 8 + 2,
                     2.0F,
                     32.0F * ((float)Math.min(2500L, Math.max(0L, this.timerUtil.getRelativeElapsedMs())) / 2500.0F),
                     Render2DUtil.transformIndex3(
                        rgbColor,
                        0.8F
                           * guiCustomAnimationTimer2.animationTimer.getOutput()
                           * this.animationTimer7.getOutput()
                           * guiCustomAnimationTimer2.animationTimer2.getOutput()
                     )
                  );
                  
                  
                  Render2DUtil.renderString2(
                     "ui/lightbox_autoplay.png",
                     this.width - 77 - 8 - 37 - 3,
                     this.height - 37 - 8,
                     37.0F,
                     38.0F,
                     output
                        * guiCustomAnimationTimer2.animationTimer.getOutput()
                        * this.animationTimer7.getOutput()
                        * guiCustomAnimationTimer2.animationTimer2.getOutput()
                        * (enabled6 ? 0.7F : 1.0F),
                     true
                  );
               }

               Render2DUtil.renderString2(
                  "ui/lightbox_autoplay.png",
                  this.width - 77 - 8 - 37 - 3,
                  this.height - 37 - 8,
                  37.0F,
                  38.0F,
                  output
                     * guiCustomAnimationTimer2.animationTimer.getOutput()
                     * this.animationTimer7.getOutput()
                     * guiCustomAnimationTimer2.animationTimer2.getOutput()
                     * (enabled6 ? 0.7F : 1.0F),
                  true
               );
               if (Keyboard.isKeyDown(203) || Keyboard.isKeyDown(205) || Keyboard.isKeyDown(200) || Keyboard.isKeyDown(208)) {
                  Render2DUtil.renderString2(
                     "ui/lightbox_controls.png",
                     this.width - 77 - 8,
                     this.height - 37 - 8,
                     77.0F,
                     37.0F,
                     output
                        * guiCustomAnimationTimer2.animationTimer.getOutput()
                        * this.animationTimer7.getOutput()
                        * guiCustomAnimationTimer2.animationTimer2.getOutput(),
                     true
                  );
               }

               Render2DUtil.renderString2(
                  "ui/lightbox_controls.png",
                  this.width - 77 - 8,
                  this.height - 37 - 8,
                  77.0F,
                  37.0F,
                  output
                     * guiCustomAnimationTimer2.animationTimer.getOutput()
                     * this.animationTimer7.getOutput()
                     * guiCustomAnimationTimer2.animationTimer2.getOutput(),
                  true
               );
               if (HttpPipelineConnectionExt.isActive2() || HttpPipelineConnectionExt.isActive()) {
                  processFloat6(
                     this.width - 77 - 8 - 37 - 7 - 3 - (hasViewHeight ? 6 : 0),
                     this.height - 37 - 8,
                     1.0F,
                     35.0F,
                     Render2DUtil.transformIndex3(
                        rgbColor,
                        0.3F
                           * guiCustomAnimationTimer2.animationTimer.getOutput()
                           * this.animationTimer7.getOutput()
                           * guiCustomAnimationTimer2.animationTimer2.getOutput()
                     )
                  );
                  
                  
                  Render2DUtil.renderString3(
                     "ui/music_controls.png",
                     this.width - 77 - 8 - 77 - 12 - 3 - (hasViewHeight ? 6 : 0),
                     this.height - 37 - 8,
                     HttpPipelineConnectionExt.isActive() ? 40 : 0,
                     0.0F,
                     38.5F,
                     37.0F,
                     77.0F,
                     37.0F,
                     output
                        * guiCustomAnimationTimer2.animationTimer.getOutput()
                        * this.animationTimer7.getOutput()
                        * guiCustomAnimationTimer2.animationTimer2.getOutput()
                        * (enabled7 ? 0.7F : 1.0F),
                     true
                  );
               }
            }

            if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0 && guiCustomAnimationTimer2 != null && !this.hasAnimationTimer2) {
               this.hasAnimationTimer2 = true;
            }
         } else {
            int value12 = 0;
            
            float amountF23 = -this.guiSlideAnimationTimer2.getAngle();
            
            float elapsedMs3 = 1.0F - this.animationTimer.getOutput();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            Render2DUtil.renderString2(
               "xxxlogo.png",
               amountF2 - 60.0F,
               24.0F + amountF23,
               120.0F,
               88.5F,
               0.8F * (this.animationTimer7.getOutput() + 0.01F) * (this.animationTimer4.getOutput() + 0.01F),
               true
            );
            if (!this.hasAnimationTimer4
               && stateType == GuiRender2DUtilScreen$StateType.CLICK
               && value == 0
               && checkFloat2((float)(amountF2 - 60.0F), (float)(24.0F + amountF23), (float)120.0F, (float)88.5F, offsetPx5, offsetPx)) {
               this.hasAnimationTimer4 = true;
               customGuiTextField.setFocused(true);
               customGuiTextField.setText("");
               return;
            }

            if (this.hasAnimationTimer4
               && stateType == GuiRender2DUtilScreen$StateType.CLICK
               && value == 0
               && checkFloat2((float)(amountF2 - 60.0F), (float)(24.0F + amountF23), (float)120.0F, (float)88.5F, offsetPx5, offsetPx)) {
               this.hasAnimationTimer4 = false;
               customGuiTextField.setFocused(false);
               customGuiTextField.setText("");
               return;
            }

            FontManager.customFontRenderer33
               .resolveAngle5("Import Video", this.width / 2.0F, 140.0F, Render2DUtil.transformIndex3(rgbColor, 1.0F - elapsedMs3));
            if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
               customGuiTextField.renderOverlay();
            }

            if (stateType == GuiRender2DUtilScreen$StateType.CLICK) {
               customGuiTextField.mouseClicked(offsetPx5, offsetPx, value);
            }

            if (stateType == GuiRender2DUtilScreen$StateType.RELEASE) {
               customGuiTextField.handleIndex(offsetPx5, offsetPx, value);
            }

            if (stateType == GuiRender2DUtilScreen$StateType.TYPE) {
               customGuiTextField.textboxKeyTyped(charCode, value2);
            }

            float amountF24 = this.width / 2.0F - 100.0F;
            float amountF25 = 170.0F;
            if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
               customGuiTextField.handleAngle(amountF24, amountF25, 200.0F, 20.0F);
               customGuiTextField.setLabelText("URL");
               customGuiTextField.setMaxStringLength(512);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               customGuiTextField.handleIndex2(offsetPx5, offsetPx, this.animationTimer7.getOutput() * (1.0F - elapsedMs3));
            }

            if (hasCustomFontRenderer26 || this.animationTimer14.getOutput() > 0.01F) {
               Render2DUtil.renderAngle2(
                  amountF24 + 208.0F, amountF25 + 5.0F, this.animationTimer7.getOutput() * (1.0F - elapsedMs3) * this.animationTimer14.getOutput(), 0L
               );
            }

            boolean condition5 = hasCustomFontRenderer26 || guiShadersExt != null && guiShadersExt.hasProcess && !guiShadersExt.hasAbsolutePath;
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            String str = condition5 ? "Cancel" : "Start";
            String str2 = condition5 ? "or press DEL" : "or press ENTER";
            
            hasCustomFontRenderer265 = this.checkCustomFontRenderer(
               FontManager.customFontRenderer26,
               str,
               this.width / 2.0F
                  - FontManager.customFontRenderer36.resolveIndex4(str2) / 2.0F
                  - 2.0F
                  - FontManager.customFontRenderer26.resolveIndex4(str) / 2.0F,
               200.0F,
               offsetPx5,
               offsetPx
            );
            
            FontManager.customFontRenderer26
               .resolveAngle5(
                  str,
                  this.width / 2.0F - FontManager.customFontRenderer36.resolveIndex4(str2) / 2.0F - 2.0F,
                  200.0F,
                  Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * (1.0F - this.animationTimer12.getOutput() / 3.0F))
               );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            FontManager.customFontRenderer36
               .resolveAngle5(
                  str2,
                  this.width / 2.0F + FontManager.customFontRenderer26.resolveIndex4(str) / 2.0F + 2.0F,
                  202.0F,
                  Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * 0.7F)
               );
            float output2 = this.animationTimer10.getOutput();
            float amountF26 = Math.round(-12.0F * (1.0F - this.animationTimer10.getOutput()) * 2.0F) / 2.0F;
            HudRendererMinecraftUtil.renderFlag2(true);
            float amountF27 = Math.round(this.width / 2.0F - 100.0F);
            float amountF28 = 240.0F + amountF26;
            float amountF29 = 8.0F + Math.round(192.0F * this.animationTimer6.getOutput() * 2.0F) / 2.0F;
            Render2DUtil.a_(-90.0F, amountF27, amountF28);
            GlStateManager.enableAlpha();
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               amountF27,
               amountF28,
               8.0F,
               24.0F,
               8.0F,
               4.0F,
               24.0F,
               32.0F,
               (1.0F - elapsedMs3) * output2 * this.animationTimer7.getOutput() * this.animationTimer7.getOutput() + 0.001F,
               false
            );
            
            
            Render2DUtil.renderString3(
               "ui/scroll_bar_sheet.png",
               amountF27,
               amountF28 + amountF29 - 4.0F,
               0.0F,
               24.0F,
               8.0F,
               4.0F,
               24.0F,
               32.0F,
               (1.0F - elapsedMs3) * output2 * this.animationTimer7.getOutput() * this.animationTimer7.getOutput() + 0.001F,
               false
            );
            Gui.processFloat6(
               amountF27,
               amountF28 + 4.0F,
               8.0F,
               amountF29 - 8.0F,
               Render2DUtil.transformIndex3(value3, (1.0F - elapsedMs3) * output2 * this.animationTimer7.getOutput())
            );
            Render2DUtil.a_(90.0F, amountF27, amountF28);
            HudRendererMinecraftUtil.renderFlag4(true);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            String str3 = (int)(guiShadersExt2 * 1000.0F) / 10.0F + "%";
            FontManager.customFontRenderer13
               .resolveIndex2(
                  str3,
                  (double)(amountF27 + amountF29 - FontManager.customFontRenderer13.resolveIndex4(str3) - 2.0F),
                  amountF28 - 5.5F,
                  Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2)
               );
            HudRendererMinecraftUtil.renderOverlay2();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (guiShadersExt != null) {
               FontManager.customFontRenderer36
                  .resolveAngle5(
                     guiShadersExt2 == 1.0F && guiShadersExt.hasAbsolutePath
                        ? "Download Complete"
                        : (int)guiShadersExt.timestampMs + String.format(" second%s remaining", (int)guiShadersExt.timestampMs == 1 ? "" : "s"),
                     this.width / 2.0F,
                     amountF28 + 9.0F,
                     Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2 * 0.7F)
                  );
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (guiShadersExt != null && guiShadersExt.labelText6 != null) {
               float amountF30 = 12.0F + amountF26;
               int value13 = 0;

               for (String str4 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (FontManager.customFontRenderer26.resolveList(guiShadersExt.labelText6, 200.0))) {
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  FontManager.customFontRenderer26
                     .resolveIndex2(
                        str4,
                        (double)amountF27,
                        amountF28 + 9.0F + FontManager.customFontRenderer36.getHeight() + 16.0F + amountF30 + value13 * 14,
                        Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2)
                     );
                  value13++;
               }

               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               if (guiShadersExt.labelText3 != null) {
                  FontManager.customFontRenderer36
                     .resolveIndex2(
                        guiShadersExt.labelText5,
                        (double)amountF27,
                        amountF28 + 9.0F + FontManager.customFontRenderer36.getHeight() + 4.0F + amountF30,
                        Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2 * 0.7F)
                     );
               }

               amountF30 += 14 * (value13 - 1);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               if (guiShadersExt.labelText3 != null) {
                  FontManager.customFontRenderer36
                     .resolveIndex2(
                        guiShadersExt.labelText3,
                        (double)amountF27,
                        amountF28 + 9.0F + FontManager.customFontRenderer36.getHeight() + 32.0F + amountF30,
                        Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2 * 0.7F)
                     );
               }

               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               if (guiShadersExt.labelText4 != null) {
                  FontManager.customFontRenderer36
                     .resolveIndex2(
                        guiShadersExt.labelText4,
                        (double)(amountF27 + 200.0F - FontManager.customFontRenderer36.resolveIndex4(guiShadersExt.labelText4)),
                        amountF28 + 9.0F + FontManager.customFontRenderer36.getHeight() + 32.0F + amountF30,
                        Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2 * 0.7F)
                     );
               }

               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               float output3 = this.animationTimer9.getOutput();
               float amountF31 = Math.round((-12.0F + output3 * 12.0F) * 2.0F) / 2.0F;
               this.hasCustomFontRenderer262 = guiShadersExt2 == 1.0F
                  && guiShadersExt.hasAbsolutePath
                  && this.checkCustomFontRenderer(FontManager.customFontRenderer26, "Delete", amountF27, 85.0F + amountF28 + amountF30 - 12.0F + amountF31, offsetPx5, offsetPx);
               this.hasCustomFontRenderer264 = guiShadersExt2 == 1.0F
                  && guiShadersExt.hasAbsolutePath
                  && this.checkCustomFontRenderer(
                     FontManager.customFontRenderer26,
                     "Play Now",
                     this.width / 2.0F - FontManager.customFontRenderer26.resolveIndex4("Play Now") / 2.0F,
                     85.0F + amountF28 + amountF30 - 12.0F + amountF31,
                     offsetPx5,
                     offsetPx
                  );
               this.hasCustomFontRenderer263 = guiShadersExt2 == 1.0F
                  && guiShadersExt.hasAbsolutePath
                  && this.checkCustomFontRenderer(
                     FontManager.customFontRenderer26,
                     "Save",
                     amountF27 + 200.0F - FontManager.customFontRenderer26.resolveIndex4("Save"),
                     85.0F + amountF28 + amountF30 - 12.0F + amountF31,
                     offsetPx5,
                     offsetPx
                  );
               FontManager.customFontRenderer26
                  .resolveIndex2(
                     "Delete",
                     (double)amountF27,
                     85.0F + amountF28 + amountF30 - 12.0F + amountF31,
                     Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2 * output3 * (1.0F - this.animationTimer3.getOutput() / 3.0F))
                  );
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer26
                  .resolveAngle5(
                     "Play Now",
                     this.width / 2.0F,
                     85.0F + amountF28 + amountF30 - 12.0F + amountF31,
                     Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2 * output3 * (1.0F - this.animationTimer13.getOutput() / 3.0F))
                  );
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer26
                  .resolveIndex2(
                     "Save",
                     (double)(amountF27 + 200.0F - FontManager.customFontRenderer26.resolveIndex4("Save")),
                     85.0F + amountF28 + amountF30 - 12.0F + amountF31,
                     Render2DUtil.transformIndex3(rgbColor, (1.0F - elapsedMs3) * output2 * output3 * (1.0F - this.animationTimer11.getOutput() / 3.0F))
                  );
               if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0 && this.hasCustomFontRenderer262) {
                  if (guiShadersExt.bytes.exists()) {
                     guiShadersExt.bytes.delete();
                  }

                  guiShadersExt = null;
                  guiShadersExt2 = 0.0F;
                  hasCustomFontRenderer26 = false;
                  return;
               }

               if (stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0 && (this.hasCustomFontRenderer263 || this.hasCustomFontRenderer264)) {
                  Optional optional = entries.stream().filter((java.util.function.Predicate<intent.zeroday.ui.component.GuiCustomAnimationHelper>) GuiCustomWidget::canAcceptGuiCustomAnimationHelper).map((java.util.function.Function<intent.zeroday.ui.component.GuiCustomAnimationHelper, intent.zeroday.ui.component.GuiCustomDataUtil>) GuiCustomDataUtil.class::cast).findFirst();
                  if (optional.isPresent()) {
                     GuiCustomDataUtil guiCustomDataUtil2 = (GuiCustomDataUtil)optional.get();
                     GuiCustomDataHelper guiCustomDataHelper4 = new GuiCustomDataHelper();
                     guiCustomDataHelper4.setUrl("file://" + guiShadersExt.bytes.getAbsolutePath());
                     guiCustomDataHelper4.setLabelText(guiShadersExt.getUrl2());
                     guiCustomDataUtil2.getCopyOnWriteArrayList().add(guiCustomDataHelper4);
                     guiCustomDataUtil2.offsetPx4 = guiCustomDataUtil2.offsetPx4 + 1;
                     if (this.hasCustomFontRenderer264) {
                        this.hasAnimationTimer4 = false;
                        
                        guiCustomAnimationHelper = guiCustomDataUtil2;
                        
                        this.updateGuiCustomAnimationTimer(guiCustomDataHelper4);
                        this.hasAnimationTimer2 = false;
                        GuiZeroCustomUtil.handleString(
                           "Controls", "Use right click to play/pause control video frame.", 2000L, GuiZeroModeType.INFO, GuiCustomWidget.class
                        );
                     }
                  }

                  guiShadersExt = null;
                  guiShadersExt2 = 0.0F;
                  hasCustomFontRenderer26 = false;
                  return;
               }
            }

            if (this.hasAnimationTimer4
               && (
                  (stateType == GuiRender2DUtilScreen$StateType.TYPE && condition5 ? value2 == 211 : value2 == 28 && customGuiTextField.isFocused())
                     || stateType == GuiRender2DUtilScreen$StateType.CLICK
                        && value == 0
                        && this.checkCustomFontRenderer(
                           FontManager.customFontRenderer26,
                           str,
                           this.width / 2.0F
                              - FontManager.customFontRenderer36.resolveIndex4(str2) / 2.0F
                              - 2.0F
                              - FontManager.customFontRenderer26.resolveIndex4(str) / 2.0F,
                           200.0F,
                           offsetPx5,
                           offsetPx
                        )
               )) {
               if (condition5) {
                  hasCustomFontRenderer26 = false;
                  if (guiShadersExt != null) {
                     guiShadersExt.syncStorage();
                  }

                  guiShadersExt2 = 0.0F;
                  return;
               }

               guiShadersExt2 = 0.0F;
               this.animationTimer6.setImmediate(0.0F);
               String str5 = customGuiTextField.getText();
               if (!str5.isEmpty()) {
                  hasCustomFontRenderer26 = true;
                  GuiCustomNextTick.handleString(str5, (java.util.function.BiConsumer<java.lang.Boolean, intent.zeroday.util.GuiShadersExt>) GuiCustomWidget::handleBoolean);
               }

               customGuiTextField.setFocused(false);
               return;
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (!this.expanded) {
               FontManager.customFontRenderer33
                  .resolveAngle5(
                     "Loading" + "...".substring(2 - (int)(System.currentTimeMillis() / 500L % 3L)),
                     amountF2,
                     amountF4 + 90.0F + value12 * 40 + amountF23,
                     Render2DUtil.transformIndex3(rgbColor, (1.0F - this.animationTimer8.getOutput()) * elapsedMs3)
                  );
            }

            float amountF32 = this.width < 600 && this.width > 400 ? this.width / 5.0F : 0.0F;

            for (GuiCustomAnimationHelper guiCustomAnimationHelper6 : entries) {
               hasEmpty = true;
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               boolean condition6 = animationTimer22 == 90 + value12 * 40;
               boolean enabled8 = checkFloat2(
                  amountF2 + amountF32 - FontManager.customFontRenderer33.resolveIndex4(guiCustomAnimationHelper6.getName()) / 2.0F,
                  amountF4 + 90.0F + value12 * 40 + amountF23,
                  FontManager.customFontRenderer33.resolveIndex4(guiCustomAnimationHelper6.getName()),
                  FontManager.customFontRenderer33.getHeight() + FontManager.customFontRenderer36.getHeight() + 4,
                  offsetPx5,
                  offsetPx
               );
               if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
                  guiCustomAnimationHelper6.animationTimer2.interpolate(enabled8 ? 1 : 0, 2.0F);
               }

               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer33
                  .resolveAngle5(
                     guiCustomAnimationHelper6.getName(),
                     amountF2 + amountF32,
                     amountF4 + 90.0F + value12 * 40 + amountF23,
                     Render2DUtil.transformIndex3(
                        rgbColor,
                        this.animationTimer8.getOutput()
                           * elapsedMs3
                           * (condition6 ? 1.0F : this.animationTimer4.getOutput())
                           * (1.0F - guiCustomAnimationHelper6.animationTimer2.getOutput() * 0.5F)
                     )
                  );
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer36
                  .resolveAngle5(
                     guiCustomAnimationHelper6 instanceof GuiCustomDataUtil
                        ? (((GuiCustomDataUtil)guiCustomAnimationHelper6).size > 0 ? ((GuiCustomDataUtil)guiCustomAnimationHelper6).getString2() + " " : "") + "videos"
                        : ((GuiCustomDataModel)guiCustomAnimationHelper6).getString2() + " " + "images",
                     amountF2 + amountF32,
                     amountF4 + 90.0F + FontManager.customFontRenderer33.getHeight() + 4.0F + value12 * 40 + amountF23,
                     Render2DUtil.transformIndex3(
                        rgbColor,
                        this.animationTimer8.getOutput()
                           * elapsedMs3
                           * 0.7F
                           * (condition6 ? 1.0F : this.animationTimer4.getOutput())
                           * (1.0F - guiCustomAnimationHelper6.animationTimer2.getOutput() * 0.5F)
                     )
                  );
               if (!this.hasAnimationTimer4 && stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0 && enabled8) {
                  animationTimer22 = 90 + value12 * 40 + amountF23;
                  hasAnimationTimer11 = true;
                  guiCustomAnimationHelper = guiCustomAnimationHelper6;
                  return;
               }

               value12++;
            }

            int value14 = 0;
            float amountF33 = 0.0F;
            float amountF34 = 0.0F;
            if (this.width > 400) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer36
                  .resolveIndex(
                     "Audio Library",
                     20.0F,
                     amountF4 + 90.0F - 16.0F + amountF23,
                     Render2DUtil.transformIndex3(rgbColor, this.animationTimer8.getOutput() * elapsedMs3 * this.animationTimer4.getOutput() * 0.7F)
                  );

               for (GuiCustomDataEntry guiCustomDataEntry : apiKey) {
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  boolean enabled9 = checkFloat2(
                     20.0F, amountF4 + 90.0F + amountF33 + amountF23, 164.0F, 8 + 3 * (FontManager.customFontRenderer16.getHeight() + 4), offsetPx5, offsetPx
                  );
                  if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
                     guiCustomDataEntry.animationTimer2.interpolate(enabled9 ? 1 : 0, 2.0F);
                  }

                  List list2 = FontManager.customFontRenderer14.resolveList(guiCustomDataEntry.getTitle(), 120.0);
                  String str6 = HttpPipelineConnectionExt.canAcceptString(guiCustomDataEntry.getLink())
                     ? (
                        guiCustomDataEntry.labelText = (
                              !HttpPipelineConnectionExt.transformString(guiCustomDataEntry.getLink()).isEmpty()
                                 ? HttpPipelineConnectionExt.transformString(guiCustomDataEntry.getLink()) + " / "
                                 : "0:00 / "
                           )
                           + HttpPipelineConnectionExt.guiCustomClientHelper.getString()
                     )
                     : guiCustomDataEntry.labelText;
                  boolean condition7 = str6 != null && !str6.isEmpty();
                  if (stateType == GuiRender2DUtilScreen$StateType.TICK && condition7) {
                     guiCustomDataEntry.animationTimer.interpolate(1.0F, 2.0F);
                  }

                  float amountF35 = 8.0F + Math.max(2.0F + guiCustomDataEntry.animationTimer.getOutput(), list2.size()) * (FontManager.customFontRenderer16.getHeight() + 4);
                  processFloat6(
                     (float)20.0F,
                     (float)(amountF4 + 90.0F + amountF33 + amountF23),
                     (float)164.0F,
                     (float)amountF35,
                     Render2DUtil.transformIndex3(1342177280, output * this.animationTimer8.getOutput() * this.animationTimer4.getOutput() * elapsedMs3)
                  );
                  Render2DUtil.renderString2(
                     HttpPipelineConnectionExt.canAcceptString(guiCustomDataEntry.getLink()) ? "pause.png" : "play.png",
                     25.5F,
                     amountF4 + 5.5F + 90.0F + amountF33 + amountF23,
                     20.0F,
                     20.0F,
                     output
                        * this.animationTimer8.getOutput()
                        * elapsedMs3
                        * this.animationTimer4.getOutput()
                        * (1.0F - guiCustomDataEntry.animationTimer2.getOutput() / 2.0F),
                     true
                  );
                  GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                  FontManager.customFontRenderer16
                     .resolveAngle7(
                        guiCustomDataEntry.getTitle(),
                        54.0F,
                        amountF4 + 95.5F + amountF33 + amountF23,
                        120.0,
                        Render2DUtil.transformIndex3(
                           rgbColor,
                           this.animationTimer8.getOutput()
                              * this.animationTimer4.getOutput()
                              * elapsedMs3
                              * (1.0F - guiCustomDataEntry.animationTimer2.getOutput() * 0.5F)
                        ),
                        FontManager.customFontRenderer16.getHeight() + 4,
                        new GuiCustomWidget$1(this)
                     );
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  FontManager.customFontRenderer36
                     .resolveIndex(
                        str6,
                        26.0F,
                        amountF4
                           + 97.5F
                           + amountF33
                           + amountF23
                           + 2 * (FontManager.customFontRenderer16.getHeight() + 4)
                           - (1.0F - guiCustomDataEntry.animationTimer.getOutput()) * (FontManager.customFontRenderer16.getHeight() + 4),
                        Render2DUtil.transformIndex3(
                           rgbColor, this.animationTimer8.getOutput() * this.animationTimer4.getOutput() * elapsedMs3 * guiCustomDataEntry.animationTimer.getOutput() * 0.7F
                        )
                     );
                  if (!this.hasAnimationTimer4 && stateType == GuiRender2DUtilScreen$StateType.CLICK && value == 0 && enabled9) {
                     HttpPipelineConnectionExt.updateAngle((float)(ZeroDayClient.computeObjectFromClass(HentaiExplorer.class).volumeSetting.getValue() / (100.0)));
                     HttpPipelineConnectionExt.updateString2(guiCustomDataEntry.getLink());
                     return;
                  }

                  value14++;
                  amountF33 += amountF34 = amountF35 + 4.0F;
               }
            }

            FontManager.customFontRenderer36
               .resolveAngle4(
                  "You must be 18 years or older to use this feature.",
                  this.width / 2.0F,
                  this.height - 14,
                  Render2DUtil.transformIndex3(rgbColor, this.animationTimer8.getOutput() * this.animationTimer4.getOutput() * elapsedMs3)
               );
            if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
               this.guiSlideAnimationTimer2.updateState2();
            }

            this.guiSlideAnimationTimer2.renderPos = Math.max(amountF33 - amountF34, value12 * 40) + (amountF4 + 90.0F) * 2.0F - this.height;
            this.guiSlideAnimationTimer2.updateState();
         }

         if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
            GuiZeroCustomUtil.renderGuiScreen(this, output);
            processFloat5((float)(this.width / 2.0F), (float)(this.height / 2.0F), amountF);
         }
      }
   }

   private static final void updateGuiCustomAnimationTimer2(GuiCustomAnimationTimer guiCustomAnimationTimer8) {
      guiCustomAnimationTimer8.expanded2 = true;
   }

   public void updateState6() {
      
      
      if (GuiDiscordIntegrated.guiDiscordDataModel != null) {
         try {
            String transformString2 = GuiCustomHttpPipeline.transformString2(
               String.format("images/videos?key=%s&seed=%s", GuiDiscordIntegrated.guiDiscordDataModel.apiKey, offsetPx2)
            );

            for (GuiCustomDataUtil guiCustomDataUtil3 : (java.lang.Iterable<intent.zeroday.ui.component.GuiCustomDataUtil>) (java.lang.Iterable<?>) (new ArrayList(
               Arrays.asList((GuiCustomDataUtil[])new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create().fromJson(transformString2, GuiCustomDataUtil[].class))
            ))) {
               Iterator iter2 = guiCustomDataUtil3.getVideos().iterator();

               while (true) {
                  try {
                     if (!iter2.hasNext()) {
                        entries.add(guiCustomDataUtil3);
                        break;
                     }
                  } catch (Exception ex9) {
                     throw ex9;
                  }

                  GuiCustomDataHelper guiCustomDataHelper5 = (GuiCustomDataHelper)iter2.next();
                  guiCustomDataHelper5.setLabelText(guiCustomDataHelper5.getUrl().replace("https://cdn.discordapp.com/", "https://media.discordapp.net/") + "?format=jpeg");
                  guiCustomDataUtil3.getCopyOnWriteArrayList().add(guiCustomDataHelper5);
                  guiCustomDataUtil3.offsetPx4 = guiCustomDataUtil3.offsetPx4 + 1;
               }
            }
         } catch (Exception ex10) {
            ex10.printStackTrace();
         }
      }
   }

   private static final void writeGuiCustomAnimationTimer(GuiCustomAnimationTimer guiCustomAnimationTimer9) {
      
      
      JFileChooser jFileChooser = new JFileChooser(System.getProperty("user.home"));
      jFileChooser.setDialogTitle("Save Image");
      String str = guiCustomAnimationTimer9.getUrl2().split("\\.")[guiCustomAnimationTimer9.getUrl2().split("\\.").length - 1];
      String str2 = guiCustomAnimationTimer9.getUrl2().split("\\\\")[guiCustomAnimationTimer9.getUrl2().split("\\\\").length - 1].split("\\." + str)[0];
      jFileChooser.setFileFilter(new FileNameExtensionFilter(String.format("Image file (*.%s)", str), str));
      jFileChooser.setSelectedFile(new File(str2 + "." + str));
      jFileChooser.grabFocus();
      int value = jFileChooser.showSaveDialog(jFileChooser);
      if (value == 0) {
         File file7 = jFileChooser.getSelectedFile();
         String absolutePath = file7.getAbsolutePath();
         if (!absolutePath.endsWith("." + str)) {
            absolutePath = absolutePath + "." + str;
            file7 = new File(absolutePath);
         }

         try {
            GuiCustomFinishedHelper guiCustomFinishedHelper3 = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(guiCustomAnimationTimer9.getUrl2());
            Files.write(file7.toPath(), guiCustomFinishedHelper3.byteValArray2);
         } catch (IOException ioException) {
            ioException.printStackTrace();
         }
      }
   }

   private void updateState7() {
      
      this.updateState2();
   }

   public static final void updateString(String str) {
      for (GuiCustomAnimationHelper guiCustomAnimationHelper7 : entries) {
         guiCustomAnimationHelper7.getCopyOnWriteArrayList().stream().filter(((guiCustomAnimationTimer10) -> GuiCustomWidget.canAcceptString(str, guiCustomAnimationTimer10))).forEach((java.util.function.Consumer<intent.zeroday.ui.component.GuiCustomAnimationTimer>) GuiCustomWidget::updateGuiCustomAnimationTimer2);
         guiCustomAnimationHelper7.offsetPx = (int)guiCustomAnimationHelper7.getCopyOnWriteArrayList().stream().filter((java.util.function.Predicate<intent.zeroday.ui.component.GuiCustomAnimationTimer>) GuiCustomWidget::canAcceptGuiCustomAnimationTimer).count();
      }
   }

   public static final void renderOverlay() {
      
      
      
      
      
      
      
      
      
      boolean condition = StreamerMode.activeState && ZeroDayClient.computeObjectFromClass(StreamerMode.class).hideHentaiSetting.isEnabled();
      ScaledResolution scaledRes = new ScaledResolution(minecraft);
      if (condition) {
         for (GuiCustomAnimationTimer guiCustomAnimationTimer11 : entries2) {
            String url2 = guiCustomAnimationTimer11.getUrl2();
            GuiCustomFinishedHelper guiCustomFinishedHelper4 = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(url2);
            float renderPos5 = guiCustomAnimationTimer11.renderPos5;
            float renderPos4 = guiCustomAnimationTimer11.renderPos4;
            float renderPos2 = guiCustomAnimationTimer11.renderPos2;
            float renderPos = guiCustomAnimationTimer11.renderPos;
            boolean condition2 = minecraft.currentScreen instanceof GuiChat
               && checkFloat2((float)renderPos5, (float)renderPos4, (float)renderPos2, (float)renderPos, GuiChat.intValue3, GuiChat.intValue6);
            if (condition2) {
               Gui.processFloat6(
                  renderPos5 - 1.0F,
                  renderPos4 - 1.0F,
                  renderPos2 + 2.0F,
                  renderPos + 2.0F,
                  Render2DUtil.transformIndex3(-1879048192, guiCustomAnimationTimer11.animationTimer.getOutput())
               );
            }

            GL11.glEnable(3042);
            GL11.glDisable(3008);
            if (guiCustomFinishedHelper4.resourceLocation != null) {
               minecraft.getTextureManager().bindTexture(guiCustomFinishedHelper4.resourceLocation);
               GuiCustomTextureUtil.renderAngle6(renderPos5, renderPos4, 0.0F, 0.0F, guiCustomFinishedHelper4, Render2DUtil.transformIndex3(-1, viewHeight2), (int)renderPos2, (int)renderPos);
            }
         }
      }

      if (condition) {
         guiCustomFramebufferHelper.updateState();
      }

      if (condition) {
         for (GuiCustomAnimationTimer guiCustomAnimationTimer12 : entries2) {
            String url3 = guiCustomAnimationTimer12.getUrl2();
            GuiCustomFinishedHelper guiCustomFinishedHelper5 = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(url3);
            float renderPos3 = guiCustomAnimationTimer12.renderPos5;
            float renderPos6 = guiCustomAnimationTimer12.renderPos4;
            float renderPos7 = guiCustomAnimationTimer12.renderPos2;
            float renderPos8 = guiCustomAnimationTimer12.renderPos;
            if (minecraft.currentScreen instanceof GuiChat
               && checkFloat2((float)renderPos3, (float)renderPos6, (float)renderPos7, (float)renderPos8, GuiChat.intValue3, GuiChat.intValue6)) {
               
            } else {
               
            }

            GL11.glEnable(3042);
            GL11.glDisable(3008);
            if (guiCustomFinishedHelper5.resourceLocation != null) {
               minecraft.getTextureManager().bindTexture(guiCustomFinishedHelper5.resourceLocation);
               GuiCustomTextureUtil.renderAngle6(renderPos3, renderPos6, 0.0F, 0.0F, guiCustomFinishedHelper5, Render2DUtil.transformIndex3(-1, viewHeight2), (int)renderPos7, (int)renderPos8);
            }
         }
      }

      if (condition) {
         guiCustomFramebufferHelper.updateState2();
         HudRendererMinecraftUtil.renderFlag2(true);
         guiCustomFramebufferHelper.renderOverlay();
         HudRendererMinecraftUtil.renderFlag4(true);
         EntityRendererExt.renderAngle2(0.0F, 0.0F, scaledRes.getScaledWidth(), scaledRes.getScaledHeight(), 15.0F, 1.0F, 0.0F);
         HudRendererMinecraftUtil.renderOverlay2();
         GL11.glEnable(3042);
         GL11.glDisable(3008);
      }

      for (GuiCustomAnimationTimer guiCustomAnimationTimer13 : entries2) {
         String url4 = guiCustomAnimationTimer13.getUrl2();
         GuiCustomFinishedHelper guiCustomFinishedHelper6 = GuiCustomGuiHelper.resolveGuiCustomFinishedHelper(url4);
         float renderPos9 = guiCustomAnimationTimer13.renderPos5;
         float renderPos10 = guiCustomAnimationTimer13.renderPos4;
         float renderPos11 = guiCustomAnimationTimer13.renderPos2;
         float renderPos12 = guiCustomAnimationTimer13.renderPos;
         boolean condition3 = minecraft.currentScreen instanceof GuiChat
            && checkFloat2((float)renderPos9, (float)renderPos10, (float)renderPos11, (float)renderPos12, GuiChat.intValue3, GuiChat.intValue6);
         if (!condition && condition3) {
            Gui.processFloat6(
               renderPos9 - 1.0F, renderPos10 - 1.0F, renderPos11 + 2.0F, renderPos12 + 2.0F, Render2DUtil.transformIndex3(-1879048192, guiCustomAnimationTimer13.animationTimer.getOutput())
            );
         }

         if (!condition) {
            GL11.glEnable(3042);
            GL11.glDisable(3008);
            if (guiCustomFinishedHelper6.resourceLocation != null) {
               minecraft.getTextureManager().bindTexture(guiCustomFinishedHelper6.resourceLocation);
               GuiCustomTextureUtil.renderAngle6(renderPos9, renderPos10, 0.0F, 0.0F, guiCustomFinishedHelper6, Render2DUtil.transformIndex3(-1, viewHeight2), (int)renderPos11, (int)renderPos12);
            }
         }

         if (condition3) {
            Render2DUtil.renderString2("rightclicktodelete.png", renderPos9, renderPos10, 69.0F, 28.0F, 1.0F, false);
         }
      }
   }

   private static final void handleBoolean(Boolean booleanVal2, GuiShadersExt guiShadersExt2) {
      
      if (hasCustomFontRenderer26) {
         hasCustomFontRenderer26 = false;
         if (booleanVal2) {
            guiShadersExt = guiShadersExt2;
            guiShadersExt.handleFile(GuiFalseZeroDevelop.getFile8(), GuiCustomWidget::handleFloat, GuiCustomWidget::writeBoolean);
         }
      }
   }

   public GuiCustomWidget(GuiScreen guiScreen2) {
      super();
      
      
      this.animationTimer7 = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer5 = new AnimationTimer();
      this.animationTimer8 = new AnimationTimer();
      this.guiSlideAnimationTimer = new GuiSlideAnimationTimer(0.0F, 10.0F);
      this.guiSlideAnimationTimer2 = new GuiSlideAnimationTimer(0.0F, 20.0F);
      this.animationTimer = new AnimationTimer();
      this.animationTimer6 = new AnimationTimer();
      this.animationTimer10 = new AnimationTimer();
      this.animationTimer14 = new AnimationTimer();
      this.animationTimer12 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.animationTimer13 = new AnimationTimer();
      this.animationTimer11 = new AnimationTimer();
      this.animationTimer9 = new AnimationTimer();
      this.timerUtil = new TimerUtil();
      this.expanded2 = true;
      this.guiScreen = guiScreen2;
      this.expanded = hasEmpty;
      if (!GuiDiscordIntegrated.hasLoggedIn && ZeroDayClient.nameText != null && !ZeroDayClient.nameText.isEmpty() && entries.isEmpty()) {
         new Thread((java.lang.Runnable) this::updateState3).start();
      }

      if (GuiDiscordIntegrated.hasLoggedIn && entries.isEmpty()) {
         new Thread((java.lang.Runnable) this::updateState7).start();
      }

      if (GuiDiscordIntegrated.hasLoggedIn && guiCustomAnimationTimer2 != null && guiCustomAnimationTimer2 instanceof GuiCustomDataHelper) {
         ((GuiCustomDataHelper)guiCustomAnimationTimer2).guiCustomGuiShaders.updateState();
      }
   }

   public void writeGuiCustomAnimationHelper2(GuiCustomAnimationHelper guiCustomAnimationHelper8) {
      if (Main.AMwtKG) {
         System.out.println(guiCustomAnimationHelper8.offsetPx + " " + guiCustomAnimationHelper8.offsetPx4 + " " + guiCustomAnimationHelper8.offsetPx2 + " " + guiCustomAnimationHelper8.offsetPx3);
      }

      if (guiCustomAnimationHelper8.timerUtil.hasTimeElapsed(1000L, true) && guiCustomAnimationHelper8.offsetPx >= guiCustomAnimationHelper8.offsetPx4 && !guiCustomAnimationHelper8.expanded) {
         guiCustomAnimationHelper8.offsetPx2++;
         new Thread((() -> this.updateGuiCustomAnimationHelper(guiCustomAnimationHelper8))).start();
      }
   }
}
