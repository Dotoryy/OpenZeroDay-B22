package intent.zeroday.ui.screen;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.screen.GuiZeroDevelopManager;
import intent.zeroday.ui.screen.GuiZeroDevelopManager$ModuleEntry;
import intent.zeroday.ui.screen.GuiZeroDevelopManager$1;
import intent.zeroday.ui.screen.GuiZeroDevelopManager$ModuleEntry;
import intent.zeroday.ui.component.GuiZeroGroundHelper;
import intent.zeroday.ui.component.GuiZeroJumpUtil;
import intent.zeroday.util.EntityExt;
import intent.zeroday.ui.component.GuiZeroSpeedHelper;
import intent.zeroday.ui.component.GuiZeroMotionHelper;
import intent.zeroday.ui.component.GuiZeroTimerHelper;
import intent.zeroday.ui.component.GuiZeroKeybindHelper;
import intent.zeroday.ui.component.GuiZeroBlockingHelper;
import intent.zeroday.ui.component.GuiZeroEatingHelper;
import intent.zeroday.ui.component.GuiZeroGroundUtil;
import intent.zeroday.ui.component.GuiZeroSolidHelper;
import intent.zeroday.ui.component.GuiZeroMovingHelper;
import intent.zeroday.ui.component.GuiZeroMotionUtil;
import intent.zeroday.ui.component.GuiZeroTouchingHelper;
import intent.zeroday.ui.component.GuiZeroFallHelper;
import intent.zeroday.ui.component.GuiZeroGuiHelper;
import intent.zeroday.ui.component.GuiZeroUtil;
import intent.zeroday.ui.component.GuiZeroGuiUtil;
import intent.zeroday.util.ShaderPackParserExt;
import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.impl.render.Gui;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.clickgui.GuiClickGui;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.VertexFormatElementExt;
import intent.zeroday.ui.component.GuiZeroClientUtil;
import intent.zeroday.ui.component.GuiZeroVertexFormat;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroEditorHelper;
import intent.zeroday.ui.component.GuiZeroHelper;
import intent.zeroday.ui.component.GuiZeroHelperUtil;
import intent.zeroday.ui.component.GuiClickHelper;
import intent.zeroday.ui.component.GuiClickAnimationTimer;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.ui.component.GuiZeroMinecraftHelper;
import intent.zeroday.ui.component.GuiZeroGroundEntry;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.util.VertexFormatElementHelper;
import intent.zeroday.ui.component.GuiZeroMapEntry;
import intent.zeroday.ui.component.GuiClickRoundHelper;
import intent.zeroday.ui.component.GuiZeroClickGUI;
import intent.zeroday.ui.component.GuiZeroHelperHandler;
import intent.zeroday.ui.component.GuiZeroClassHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.JFileChooser;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.commons.io.FileUtils;
import store.intent.zerodevelop.api.ZeroDevelop;
import store.intent.zerodevelop.executor.Module;
import store.intent.zerodevelop.executor.settings.ModeSetting;
import store.intent.zerodevelop.executor.settings.NumberSetting;
import store.intent.zerodevelop.executor.settings.Setting;
import store.intent.zerodevelop.executor.settings.ToggleSetting;

public final class GuiZeroDevelopManager extends GuiScreen {
   public transient GuiZeroClientUtil guiZeroClientUtil;
   public transient File selectedFile;
   public transient AnimationTimer animationTimer;
   public transient String guiZeroClientUtil2;
   public transient GuiZeroEditorHelper guiZeroEditorHelper;
   public transient GuiZeroHelperHandler guiZeroHelperHandler;
   public transient List<GuiZeroDevelopManager$ModuleEntry> entries;
   public transient GuiZeroHelperUtil guiZeroHelperUtil;
   public transient int offsetPx;
   public transient GuiZeroHelper guiZeroHelper;
   public transient TimerUtil timerUtil;
   public transient List<GuiZeroHelperHandler> entries2;
   public transient boolean hasScaledHeight;
   public transient Double valueRef;
   public transient String shaderResourceLocations;
   public transient GuiZeroGroundEntry guiZeroGroundEntry;
   public transient TimerUtil timerUtil2;
   public transient boolean expanded2;
   public static List<String> entries3 = Arrays.asList(
      "a",
      "b",
      "c",
      "d",
      "e",
      "f",
      "g",
      "h",
      "i",
      "j",
      "k",
      "l",
      "m",
      "n",
      "o",
      "p",
      "q",
      "r",
      "s",
      "t",
      "u",
      "v",
      "w",
      "x",
      "y",
      "z",
      " ",
      "1",
      "2",
      "3",
      "4",
      "5",
      "6",
      "7",
      "8",
      "9",
      "0",
      "!",
      "@",
      "#",
      "$",
      "%",
      "^",
      "&",
      "*",
      "(",
      ")",
      "<",
      ">",
      "?",
      "-",
      "=",
      "_",
      "+",
      "[",
      "]",
      "{",
      "}",
      ";",
      "'",
      ",",
      ".",
      ":",
      "`",
      "~",
      "|",
      "/"
   );
   public transient int shaderPackParserExt;
   private transient float animationTimer2;
   public transient GuiZeroMapEntry<Integer, Double> guiZeroMapEntry;
   public transient GuiZeroMinecraftHelper guiZeroMinecraftHelper;
   public transient GuiZeroVertexFormat guiZeroVertexFormat;
   transient int offsetPx2;
   public transient GuiScreen guiScreen;
   public transient boolean expanded3;

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void initGui() {
      
      if (((Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.isEnabled()
         && OpenGlHelper.shadersSupported
         && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.mc.entityRenderer.theShaderGroup != null) {
            this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         this.mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[18]);
      }

      this.shaderResourceLocations = "Main Menu";
   }

   public boolean canAcceptGuiZeroClientUtil(GuiZeroClientUtil guiZeroClientUtil2, GuiZeroClientUtil guiZeroClientUtil3) {
      String str = "";

      for (GuiZeroMinecraftHelper guiZeroMinecraftHelper2 : guiZeroClientUtil2.copyOnWriteArrayList) {
         str = str + guiZeroMinecraftHelper2.toString();
      }

      String str2 = "";

      for (GuiZeroMinecraftHelper guiZeroMinecraftHelper3 : guiZeroClientUtil3.copyOnWriteArrayList) {
         str2 = str2 + guiZeroMinecraftHelper3.toString();
      }

      return str2.equals(str);
   }

   public GuiZeroDevelopManager() {
      super();
      
      
      
      
      this.offsetPx2 = 0;
      this.guiZeroClientUtil2 = "";
      this.timerUtil = new TimerUtil();
      this.timerUtil2 = new TimerUtil();
      this.shaderResourceLocations = "xd";
      this.entries2 = Lists.newArrayList();
      this.guiZeroVertexFormat = new GuiZeroVertexFormat();
      this.guiZeroGroundEntry = new GuiZeroGroundEntry();
      this.guiZeroEditorHelper = new GuiZeroEditorHelper();
      this.guiZeroHelper = this.guiZeroEditorHelper.entries.get(0);
      this.animationTimer = new AnimationTimer();
      this.entries = new ArrayList<>();
   }

   public void writeFile(File file) {
      
      
      
      
      String substring = file.getName().substring(0, file.getName().length() - ".class".length());

      try {
         String str = "store.intent.zerodevelop.custom." + substring;

         try {
            GuiZeroDevelopManager.class.getClassLoader().loadClass(str);
         } catch (ClassNotFoundException classNotFoundException) {
         }

         GuiZeroClassHelper guiZeroClassHelper = new GuiZeroClassHelper(file.getParent(), substring);
         Class targetClass = null;

         try {
            targetClass = guiZeroClassHelper.loadClass(str);
         } catch (ClassNotFoundException classNotFoundException2) {
         }

         try {
            guiZeroClassHelper.writeString(str);
         } catch (NoClassDefFoundError noClassDefFoundError) {
            if (noClassDefFoundError.getMessage().contains("wrong name: ")) {
               String labelText2 = guiZeroClassHelper.labelText2;
               String replace = noClassDefFoundError.getMessage().split("/")[noClassDefFoundError.getMessage().split("/").length - 1].replace(")", "");
               if (!labelText2.equals(replace)) {
                  GuiZeroCustomUtil.handleString(
                     "Class name mismatch", "Rename " + labelText2 + ".class to " + replace + ".class and try again", 2000L, GuiZeroModeType.DEVELOP
                  );
                  return;
               }
            }

            GuiZeroCustomUtil.handleString("Failed to load " + guiZeroClassHelper.labelText2, "Invalid package declaration", 2000L, GuiZeroModeType.DEVELOP);
            return;
         } catch (IOException ioException) {
            GuiZeroCustomUtil.handleString("Failed to load " + guiZeroClassHelper.labelText2, "Could not read module", 2000L, GuiZeroModeType.DEVELOP);
            return;
         }

         targetClass = guiZeroClassHelper.loadClass(str);
         Module module2 = null;

         try {
            module2 = (Module)targetClass.newInstance();
         } catch (VerifyError verifyError) {
            
            verifyError.printStackTrace();
            
            GuiZeroCustomUtil.handleString("Failed to load", guiZeroClassHelper.labelText2 + " contains invalid bytecode", 2000L, GuiZeroModeType.DEVELOP);
            return;
         }

         label180: {
            try {
               if (module2.getBuildVersion() == null || ZeroDevelop.version.isOlder(module2.getBuildVersion())) {
                  break label180;
               }
            } catch (RuntimeException runtimeException) { throw runtimeException; }

            if (ZeroDevelop.version.isNewer(module2.getBuildVersion())) {
               GuiZeroCustomUtil.handleString(
                  "Outdated Client", "Please update to the latest version of ZeroDay to use " + guiZeroClassHelper.labelText2, 2000L, GuiZeroModeType.DEVELOP
               );
               return;
            }

            intent.zeroday.module.Module module3;
            intent.zeroday.module.Module module4;
            String str2;
            String description;
            byte byteData;
            byte byteData2;
            Category category2;
            label134: {
               try {
                  module2.registerSettings();
                 module3 = null;
                  module4 = module3;
                  str2 = substring;
                  description = module2.getDescription();
                  byteData = 0;
                  byteData2 = -1;
                  if (module2.getCategory() == store.intent.zerodevelop.executor.Module.Category.COMBAT) {
                     category2 = Category.COMBAT;
                     break label134;
                  }
               } catch (RuntimeException runtimeException2) { throw runtimeException2; }

               category2 = module2.getCategory() == store.intent.zerodevelop.executor.Module.Category.MOVEMENT
                  ? Category.MOVEMENT
                  : (
                     module2.getCategory() == store.intent.zerodevelop.executor.Module.Category.RENDER
                        ? Category.RENDER
                        : (
                           module2.getCategory() == store.intent.zerodevelop.executor.Module.Category.ZERODAYS
                              ? Category.ZERODAYS
                              : (
                                 module2.getCategory() == store.intent.zerodevelop.executor.Module.Category.GHOST
                                    ? Category.GHOST
                                    : (
                                       module2.getCategory() == store.intent.zerodevelop.executor.Module.Category.MEME
                                          ? Category.MEME
                                          : (
                                             module2.getCategory() == store.intent.zerodevelop.executor.Module.Category.PLAYER
                                                ? Category.PLAYER
                                                : Category.DEVELOP
                                          )
                                    )
                              )
                        )
                  );
            }

            module3 = new intent.zeroday.module.Module(str2, description, byteData, byteData2, category2, module2);
            intent.zeroday.module.Module module5 = module3;

            for (Setting setting2 : module2.settings) {
               if (setting2 instanceof NumberSetting) {
                  NumberSetting numberSetting = (NumberSetting)setting2;
                  intent.zeroday.setting.impl.NumberSetting numberSetting2 = new intent.zeroday.setting.impl.NumberSetting(
                     numberSetting.getName(), numberSetting.getValue(), numberSetting.getMinimum(), numberSetting.getMaximum(), numberSetting.getIncrement(), module5
                  );
                  module5.updateSetting(numberSetting2);
               }

               if (setting2 instanceof ModeSetting) {
                  ModeSetting modeSetting = (ModeSetting)setting2;
                  intent.zeroday.setting.impl.ModeSetting modeSetting2 = new intent.zeroday.setting.impl.ModeSetting(
                     modeSetting.getName(), module5, modeSetting.names.toArray(new String[modeSetting.names.size()])
                  );
                  modeSetting2.canAcceptString(modeSetting.getCurrent());
                  module5.updateSetting(modeSetting2);
               }

               if (setting2 instanceof ToggleSetting) {
                  ToggleSetting toggleSetting = (ToggleSetting)setting2;
                  BooleanSetting booleanSetting = new BooleanSetting(toggleSetting.getName(), toggleSetting.isEnabled(), module5);
                  module5.updateSetting(booleanSetting);
               }
            }

            ZeroDayClient.registerModule(module5);
            this.entries.add(new GuiZeroDevelopManager$ModuleEntry(this, module5, file));

            for (GuiClickAnimationTimer guiClickAnimationTimer : GuiClickGui.entries) {
               try {
                  if (!(guiClickAnimationTimer instanceof GuiClickRoundHelper) || !((GuiClickRoundHelper)guiClickAnimationTimer).category.equals(module5.getCategory())) {
                     continue;
                  }
               } catch (RuntimeException runtimeException3) { throw runtimeException3; }

               ((GuiClickRoundHelper)guiClickAnimationTimer).updateModule(module5);
               break;
            }

            GuiZeroCustomUtil.handleString("Loaded " + guiZeroClassHelper.labelText2, "Successfully loaded custom java module", 2000L, GuiZeroModeType.DEVELOP);
            return;
         }

         GuiZeroCustomUtil.handleString(
            "Outdated Version",
            "Please update " + guiZeroClassHelper.labelText2 + " to SDK version " + ZeroDevelop.version.getVersion(),
            2000L,
            GuiZeroModeType.DEVELOP
         );
      } catch (ClassNotFoundException | InstantiationException | IllegalAccessException reflectiveOperationException) {
         if (reflectiveOperationException instanceof ClassNotFoundException) {
            GuiZeroCustomUtil.handleString("Security Exception", "Module failed to pass security audit", 2000L, GuiZeroModeType.SECURITY);
         }
      }
   }

   @Override
   public void updateScreen() {
      
      super.updateScreen();
   }

   public void writeGuiZeroDevelopManagerModuleEntry(GuiZeroDevelopManager$ModuleEntry moduleEntry) {
      
      
      
      
      
      String substring = moduleEntry.dataFile.getName().substring(0, moduleEntry.dataFile.getName().length() - ".class".length());

      try {
         String str = "store.intent.zerodevelop.custom." + substring;

         try {
            GuiZeroDevelopManager.class.getClassLoader().loadClass(str);
         } catch (ClassNotFoundException classNotFoundException3) {
         }

         GuiZeroClassHelper guiZeroClassHelper2 = new GuiZeroClassHelper(moduleEntry.dataFile.getParent(), substring);
         Class targetClass = null;

         try {
            targetClass = guiZeroClassHelper2.loadClass(str);
         } catch (ClassNotFoundException classNotFoundException4) {
         }

         try {
            guiZeroClassHelper2.writeString(str);
         } catch (NoClassDefFoundError noClassDefFoundError2) {
            if (noClassDefFoundError2.getMessage().contains("wrong name: ")) {
               String labelText2 = guiZeroClassHelper2.labelText2;
               String replace = noClassDefFoundError2.getMessage().split("/")[noClassDefFoundError2.getMessage().split("/").length - 1].replace(")", "");
               if (!labelText2.equals(replace)) {
                  GuiZeroCustomUtil.handleString(
                     "Class name mismatch", "Rename " + labelText2 + ".class to " + replace + ".class and try again", 2000L, GuiZeroModeType.DEVELOP
                  );
                  return;
               }
            }

            GuiZeroCustomUtil.handleString("Failed to load " + guiZeroClassHelper2.labelText2, "Invalid package declaration", 2000L, GuiZeroModeType.DEVELOP);
            return;
         } catch (IOException ioException2) {
            GuiZeroCustomUtil.handleString("Failed to load " + guiZeroClassHelper2.labelText2, "Could not read module", 2000L, GuiZeroModeType.DEVELOP);
            return;
         }

         targetClass = guiZeroClassHelper2.loadClass(str);
         Module module6 = (Module)targetClass.newInstance();

         label190: {
            try {
               if (module6.getBuildVersion() == null || ZeroDevelop.version.isOlder(module6.getBuildVersion())) {
                  break label190;
               }
            } catch (RuntimeException runtimeException4) { throw runtimeException4; }

            if (ZeroDevelop.version.isNewer(module6.getBuildVersion())) {
               GuiZeroCustomUtil.handleString(
                  "Outdated Client", "Please update to the latest version of ZeroDay to use " + guiZeroClassHelper2.labelText2, 2000L, GuiZeroModeType.DEVELOP
               );
               return;
            }

            intent.zeroday.module.Module module7;
            intent.zeroday.module.Module module8;
            String str2;
            String description;
            byte byteData;
            byte byteData2;
            Category category3;
            label133: {
               try {
                  module6.registerSettings();
                 module7 = null;
                  module8 = module7;
                  str2 = substring;
                  description = module6.getDescription();
                  byteData = 0;
                  byteData2 = -1;
                  if (module6.getCategory() == store.intent.zerodevelop.executor.Module.Category.COMBAT) {
                     category3 = Category.COMBAT;
                     break label133;
                  }
               } catch (RuntimeException runtimeException5) { throw runtimeException5; }

               category3 = module6.getCategory() == store.intent.zerodevelop.executor.Module.Category.MOVEMENT
                  ? Category.MOVEMENT
                  : (
                     module6.getCategory() == store.intent.zerodevelop.executor.Module.Category.RENDER
                        ? Category.RENDER
                        : (
                           module6.getCategory() == store.intent.zerodevelop.executor.Module.Category.ZERODAYS
                              ? Category.ZERODAYS
                              : (
                                 module6.getCategory() == store.intent.zerodevelop.executor.Module.Category.GHOST
                                    ? Category.GHOST
                                    : (
                                       module6.getCategory() == store.intent.zerodevelop.executor.Module.Category.MEME
                                          ? Category.MEME
                                          : (
                                             module6.getCategory() == store.intent.zerodevelop.executor.Module.Category.PLAYER
                                                ? Category.PLAYER
                                                : Category.DEVELOP
                                          )
                                    )
                              )
                        )
                  );
            }

            module7 = new intent.zeroday.module.Module(str2, description, byteData, byteData2, category3, module6);
            intent.zeroday.module.Module module9 = module7;

            for (Setting setting3 : module6.settings) {
               if (setting3 instanceof NumberSetting) {
                  NumberSetting numberSetting3 = (NumberSetting)setting3;
                  intent.zeroday.setting.impl.NumberSetting numberSetting4 = new intent.zeroday.setting.impl.NumberSetting(
                     numberSetting3.getName(), numberSetting3.getValue(), numberSetting3.getMinimum(), numberSetting3.getMaximum(), numberSetting3.getIncrement(), module9
                  );
                  module9.updateSetting(numberSetting4);
               }

               if (setting3 instanceof ModeSetting) {
                  ModeSetting modeSetting3 = (ModeSetting)setting3;
                  intent.zeroday.setting.impl.ModeSetting modeSetting4 = new intent.zeroday.setting.impl.ModeSetting(
                     modeSetting3.getName(), module9, modeSetting3.names.toArray(new String[modeSetting3.names.size()])
                  );
                  modeSetting4.canAcceptString(modeSetting3.getCurrent());
                  module9.updateSetting(modeSetting4);
               }

               if (setting3 instanceof ToggleSetting) {
                  ToggleSetting toggleSetting2 = (ToggleSetting)setting3;
                  BooleanSetting booleanSetting2 = new BooleanSetting(toggleSetting2.getName(), toggleSetting2.isEnabled(), module9);
                  module9.updateSetting(booleanSetting2);
               }
            }

            ZeroDayClient.registerModule(module9);
            moduleEntry.module = module9;

            for (GuiClickAnimationTimer guiClickAnimationTimer2 : GuiClickGui.entries) {
               try {
                  if (!(guiClickAnimationTimer2 instanceof GuiClickRoundHelper) || !((GuiClickRoundHelper)guiClickAnimationTimer2).category.equals(module9.getCategory())) {
                     continue;
                  }
               } catch (RuntimeException runtimeException6) { throw runtimeException6; }

               ((GuiClickRoundHelper)guiClickAnimationTimer2).updateModule(module9);
               break;
            }

            IOException ioException3;
            try {
               if (moduleEntry.dataFile.getAbsolutePath().equals(new File(GuiFalseZeroDevelop.getFile(), substring + ".class").getAbsolutePath())) {
                  return;
               }

               try {
                  FileUtils.copyFile(moduleEntry.dataFile, new File(GuiFalseZeroDevelop.getFile(), substring + ".class"));
                  return;
               } catch (IOException ioException4) {
                  ioException3 = ioException4;
               }
            } catch (RuntimeException runtimeException7) { throw runtimeException7; }

            ioException3.printStackTrace();
            return;
         }

         GuiZeroCustomUtil.handleString(
            "Outdated Version",
            "Please update " + guiZeroClassHelper2.labelText2 + " to SDK version " + ZeroDevelop.version.getVersion(),
            2000L,
            GuiZeroModeType.DEVELOP
         );
      } catch (ClassNotFoundException | InstantiationException | IllegalAccessException reflectiveOperationException2) {
         if (reflectiveOperationException2 instanceof ClassNotFoundException) {
            GuiZeroCustomUtil.handleString("Security Exception", "Module failed to pass security audit", 2000L, GuiZeroModeType.SECURITY);
         }
      }
   }

   public static final boolean canAcceptString(String str) {
      try {
         Double.parseDouble(str);
         return true;
      } catch (NumberFormatException numberFormatException) {
         numberFormatException.printStackTrace();
         return false;
      }
   }

   private void syncStorage() {
      JFileChooser jFileChooser = new JFileChooser();
      jFileChooser.setCurrentDirectory(new File(System.getProperty("user.home"), "Downloads"));
      jFileChooser.requestFocus();
      jFileChooser.setFileFilter(new GuiZeroDevelopManager$1(this));
      int value = jFileChooser.showOpenDialog(jFileChooser);
      if (value == 0) {
         this.selectedFile = jFileChooser.getSelectedFile();
         this.hasScaledHeight = true;
      }
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      this.guiZeroClientUtil = null;
      this.guiZeroMapEntry = null;
      this.guiZeroMinecraftHelper = null;
      this.guiZeroClientUtil2 = "";
   }

   @Override
   public void onGuiClosed() {
      VertexFormatElementHelper.updateState();
      this.mc.entityRenderer.theShaderGroup = null;
   }

   public void writeGuiZeroDevelopManagerModuleEntry2(GuiZeroDevelopManager$ModuleEntry moduleEntry2) {
      
      
      
      moduleEntry2.module.setEnabled(false);

      for (GuiClickAnimationTimer guiClickAnimationTimer3 : GuiClickGui.entries) {
         if (guiClickAnimationTimer3 instanceof GuiClickRoundHelper && ((GuiClickRoundHelper)guiClickAnimationTimer3).category.equals(moduleEntry2.module.getCategory())) {
            GuiZeroClickGUI guiZeroClickGUI = null;

            for (GuiClickHelper guiClickHelper : ((GuiClickRoundHelper)guiClickAnimationTimer3).getCopyOnWriteArrayList()) {
               if (guiClickHelper instanceof GuiZeroClickGUI && ((GuiZeroClickGUI)guiClickHelper).module == moduleEntry2.module) {
                  guiZeroClickGUI = (GuiZeroClickGUI)guiClickHelper;
               }
            }

            if (guiZeroClickGUI != null) {
               ((GuiClickRoundHelper)guiClickAnimationTimer3).getCopyOnWriteArrayList().remove(guiZeroClickGUI);
               break;
            }
         }
      }

      ZeroDayClient.modules.remove(moduleEntry2.module);
      FileUtils.deleteQuietly(new File(GuiFalseZeroDevelop.getFile(), moduleEntry2.module.name + ".class"));
      this.entries.remove(moduleEntry2);
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
      
      switch (guiButton.id) {
         case 1:
            this.mc.displayGuiScreen(this.guiScreen);
      }
   }

   @Override
   public void processFloat(float amountF) {
      this.animationTimer.interpolate(this.expanded2 ? 0.56F : 0.0F, 2.0F);
      if (this.animationTimer2 < this.offsetPx) {
         this.animationTimer2 = (float)(
            this.animationTimer2 + ((this.offsetPx - this.animationTimer2) / 3.0F + (0.01))
         );
      }

      if (this.animationTimer2 > this.offsetPx) {
         this.animationTimer2 = (float)(
            this.animationTimer2 + ((this.offsetPx - this.animationTimer2) / 3.0F - (0.01))
         );
      }
   }

   public float resolveAngle(String str) {
      
      
      return FontManager.customFontRenderer26.getStringWidth(str);
   }

   private void writeString(String str) {
      

      try {
         FileUtils.copyFile(this.selectedFile, new File(GuiFalseZeroDevelop.getFile(), str + ".class"));
      } catch (IOException ioException5) {
         ioException5.printStackTrace();
      }
   }

   public List<GuiZeroClientUtil> resolveList(GuiZeroClientUtil guiZeroClientUtil4) {
      ArrayList newArrayList = Lists.newArrayList();

      for (GuiZeroClientUtil guiZeroClientUtil5 : this.guiZeroHelperHandler.copyOnWriteArrayList) {
         if (this.canAcceptGuiZeroClientUtil(guiZeroClientUtil4, guiZeroClientUtil5)) {
            newArrayList.add(guiZeroClientUtil5);
         }
      }

      return newArrayList;
   }

   public void updateFile(File file2) {
      this.selectedFile = file2;
      this.hasScaledHeight = true;
   }

   @Override
   public void mouseClicked(int mouseX, int shaderPackParserExt, int mouseButton) throws IOException {
        block129: {
            ScaledResolution scaledResolution;
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            block128: {
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                scaledResolution = new ScaledResolution(this.mc);
                boolean condition = this.entries2.isEmpty() && this.entries.isEmpty();
                boolean condition2 = this.guiZeroHelperHandler == null;
                float amountF = condition ? 0 : 75;
                if (!condition2) break block128;
                if (this.hasScaledHeight && this.selectedFile != null) {
                    float amountF2;
                    float amountF3 = 200.0f;
                    float amountF4 = 80.0f;
                    float amountF5 = (float)scaledResolution.getScaledWidth() / 2.0f - amountF3 / 2.0f;
                    if (this.checkFloat(amountF5 + amountF3 - 7.0f - 5.5f, (amountF2 = (float)scaledResolution.getScaledHeight() / 2.0f - amountF4 / 2.0f) + 5.5f, amountF5 + amountF3 - 5.5f, amountF2 + 5.5f + 7.0f, mouseX, shaderPackParserExt)) {
                        this.hasScaledHeight = false;
                        this.selectedFile = null;
                        return;
                    }
                    if (GuiZeroDevelopManager.checkFloat2(amountF5 + amountF3 / 2.0f - FontManager.customFontRenderer26.getStringWidth("INSTALL") / 2.0f, amountF2 + amountF4 - (float)FontManager.customFontRenderer26.getHeight() - 10.0f, FontManager.customFontRenderer26.getStringWidth("INSTALL"), (float)FontManager.customFontRenderer26.getHeight(), mouseX, shaderPackParserExt)) {
                        String substring = this.selectedFile.getName().substring(0, this.selectedFile.getName().length() - ".class".length());
                        new Thread(() -> this.writeString(substring)).start();
                        this.writeFile(this.selectedFile);
                        this.hasScaledHeight = false;
                        this.selectedFile = null;
                        return;
                    }
                }
                if (this.hasScaledHeight) {
                    return;
                }
                if (this.checkFloat((float)(scaledResolution.getScaledWidth() / 2 + 17 - 57) + amountF - 17.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 127.0f, (float)(scaledResolution.getScaledWidth() / 2 + 17 - 57) + amountF + 98.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 129.5f + 11.0f, mouseX, shaderPackParserExt)) {
                    GuiZeroHelperHandler zDClass671 = new GuiZeroHelperHandler("Module " + (this.entries2.size() + 1));
                    this.entries2.add(zDClass671);
                    this.guiZeroHelperHandler = zDClass671;
                }
                this.checkFloat((float)(scaledResolution.getScaledWidth() / 2 + 17 - 57) + amountF - 17.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 127.0f + 18.0f, (float)(scaledResolution.getScaledWidth() / 2 + 17 - 57) + amountF + 72.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 129.5f + 30.0f, mouseX, shaderPackParserExt);
                boolean enabled = this.checkFloat((float)(scaledResolution.getScaledWidth() / 2 + 17 - 57) + amountF - 17.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 127.0f + 18.0f + 20.0f, (float)(scaledResolution.getScaledWidth() / 2 + 17 - 57) + amountF + 72.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 129.5f + 30.0f + 20.0f, mouseX, shaderPackParserExt);
                if (enabled) {
                    new Thread((java.lang.Runnable) this::syncStorage).start();
                }
                if (condition) break block129;
                GuiZeroHelperHandler guiZeroHelperHandler = null;
                GuiZeroDevelopManager$ModuleEntry moduleEntry = null;
                int value = 0;
                for (GuiZeroHelperHandler guiZeroHelperHandler2 : this.entries2) {
                    if (mouseX >= scaledResolution.getScaledWidth() / 2 - 331 && shaderPackParserExt >= scaledResolution.getScaledHeight() / 2 - 191 + 30 * value && mouseX <= scaledResolution.getScaledWidth() / 2 - 331 + 150 && shaderPackParserExt <= scaledResolution.getScaledHeight() / 2 - 191 + 29 + 30 * value) {
                        if (this.checkFloat((float)(scaledResolution.getScaledWidth() / 2 - 331 + 150 - 7) - 5.5f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 5.5f + (float)(30 * value), (float)(scaledResolution.getScaledWidth() / 2 - 331 + 150 - 7) - 5.5f + 7.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 5.5f + (float)(29 * value) + 7.0f, mouseX, shaderPackParserExt)) {
                            guiZeroHelperHandler = guiZeroHelperHandler2;
                        } else {
                            this.guiZeroHelperHandler = guiZeroHelperHandler2;
                        }
                    }
                    ++value;
                }
                for (GuiZeroDevelopManager$ModuleEntry moduleEntry2 : this.entries) {
                    if (mouseX >= scaledResolution.getScaledWidth() / 2 - 331 && shaderPackParserExt >= scaledResolution.getScaledHeight() / 2 - 191 + 30 * value && mouseX <= scaledResolution.getScaledWidth() / 2 - 331 + 150 && shaderPackParserExt <= scaledResolution.getScaledHeight() / 2 - 191 + 29 + 30 * value && this.checkFloat((float)(scaledResolution.getScaledWidth() / 2 - 331 + 150 - 7) - 5.5f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 5.5f + (float)(30 * value), (float)(scaledResolution.getScaledWidth() / 2 - 331 + 150 - 7) - 5.5f + 7.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191) + 5.5f + (float)(29 * value) + 7.0f, mouseX, shaderPackParserExt)) {
                        moduleEntry = moduleEntry2;
                    }
                    ++value;
                }
                if (guiZeroHelperHandler != null) {
                    FileUtils.deleteQuietly((File)new File(GuiFalseZeroDevelop.getFile(), String.valueOf(guiZeroHelperHandler.labelText) + ".txt"));
                    this.entries2.remove(guiZeroHelperHandler);
                }
                if (moduleEntry == null) break block129;
                this.writeGuiZeroDevelopManagerModuleEntry2(moduleEntry);
                break block129;
            }
            int value2 = 0;
            for (GuiZeroHelper zDClass077 : this.guiZeroEditorHelper.entries) {
                if (this.guiZeroHelper != zDClass077 && mouseX >= scaledResolution.getScaledWidth() / 2 - 331 && shaderPackParserExt >= scaledResolution.getScaledHeight() / 2 - 191 + 30 * value2 && mouseX <= scaledResolution.getScaledWidth() / 2 - 331 + 149 && (float)shaderPackParserExt <= (float)(scaledResolution.getScaledHeight() / 2 - 191 + 30 + 30 * value2) - 0.5f) {
                    this.guiZeroHelper = zDClass077;
                    this.guiZeroHelperUtil = null;
                }
                ++value2;
            }
            if (this.guiZeroHelper == this.guiZeroEditorHelper.entries.get(0)) {
                GuiZeroClientUtil guiZeroClientUtil8 = null;
                if (this.guiZeroHelperHandler != null && this.checkFloat((float)(scaledResolution.getScaledWidth() / 2 + 331) - 29.0f - 11.0f, scaledResolution.getScaledHeight() / 2 - 191 + 11, (float)(scaledResolution.getScaledWidth() / 2 + 331) - 29.0f - 11.0f + 7.0f, (float)(scaledResolution.getScaledHeight() / 2 - 191 + 11 + 7), mouseX, shaderPackParserExt)) {
                    VertexFormatElementHelper.updateState();
                    this.guiZeroHelperHandler = null;
                    return;
                }
                float amountF6 = (float)(scaledResolution.getScaledWidth() / 2 - 331 + 150) + 45.5f;
                float amountF7 = scaledResolution.getScaledHeight() / 2 - 191 + 45;
                float amountF8 = -15.0f;
                Object target = null;
                for (GuiZeroClientUtil zDClass010 : this.guiZeroHelperHandler.copyOnWriteArrayList) {
                    String str = "";
                    Object iterator;
                    int value3;
                    double valueRef;
                    boolean enabled2;
                    boolean enabled3;
                    float amountF9;
                    float amountF10;
                    String str2;
                    String str3;
                    String str4;
                    Object target2;
                    if (zDClass010.expanded) {
                        amountF8 += 15.0f;
                    }
                    if (guiZeroClientUtil8 == null || !this.canAcceptGuiZeroClientUtil(zDClass010, (GuiZeroClientUtil)guiZeroClientUtil8)) {
                        amountF8 += 15.0f;
                        if ((float)mouseX >= amountF6 + 2.0f - 1.0f && (float)shaderPackParserExt >= amountF7 + 2.0f + amountF8 - 1.0f && (float)mouseX <= amountF6 + 2.0f + 150.0f && (float)shaderPackParserExt <= amountF7 + 2.0f + amountF8 + 13.0f && this.guiZeroHelperUtil != null) {
                            CopyOnWriteArrayList copyOnWriteArrayList;
                            if (this.guiZeroHelperUtil.getLabelText2().equals("On Ground")) {
                                copyOnWriteArrayList = (CopyOnWriteArrayList)zDClass010.copyOnWriteArrayList.clone();
                                copyOnWriteArrayList.add(new GuiZeroGroundUtil(true));
                                for (GuiZeroClientUtil zDClass0102 : this.resolveList(zDClass010)) {
                                    zDClass0102.copyOnWriteArrayList = copyOnWriteArrayList;
                                }
                                for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                                    if (!zDClass263.tRUE.equals("TRUE")) continue;
                                    zDClass010.copyOnWriteArrayList.remove(zDClass263);
                                }
                            }
                            if (this.guiZeroHelperUtil.getLabelText2().equals("Is Moving")) {
                                copyOnWriteArrayList = (CopyOnWriteArrayList)zDClass010.copyOnWriteArrayList.clone();
                                copyOnWriteArrayList.add(new GuiZeroMovingHelper(true));
                                for (GuiZeroClientUtil zDClass0103 : this.resolveList(zDClass010)) {
                                    zDClass0103.copyOnWriteArrayList = copyOnWriteArrayList;
                                }
                                for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                                    if (!zDClass263.tRUE.equals("TRUE")) continue;
                                    zDClass010.copyOnWriteArrayList.remove(zDClass263);
                                }
                            }
                            if (this.guiZeroHelperUtil.getLabelText2().equals("Fall Distance")) {
                                copyOnWriteArrayList = (CopyOnWriteArrayList)zDClass010.copyOnWriteArrayList.clone();
                                copyOnWriteArrayList.add(new GuiZeroFallHelper(0.0, ShaderPackParserExt.STATE_2));
                                for (GuiZeroClientUtil zDClass0104 : this.resolveList(zDClass010)) {
                                    zDClass0104.copyOnWriteArrayList = copyOnWriteArrayList;
                                }
                                for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                                    if (!zDClass263.tRUE.equals("TRUE")) continue;
                                    zDClass010.copyOnWriteArrayList.remove(zDClass263);
                                }
                            }
                            if (this.guiZeroHelperUtil.getLabelText2().equals("Motion Y")) {
                                copyOnWriteArrayList = (CopyOnWriteArrayList)zDClass010.copyOnWriteArrayList.clone();
                                copyOnWriteArrayList.add(new GuiZeroMotionUtil(0.0, ShaderPackParserExt.STATE_2));
                                for (GuiZeroClientUtil zDClass0105 : this.resolveList(zDClass010)) {
                                    zDClass0105.copyOnWriteArrayList = copyOnWriteArrayList;
                                }
                                for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                                    if (!zDClass263.tRUE.equals("TRUE")) continue;
                                    zDClass010.copyOnWriteArrayList.remove(zDClass263);
                                }
                            }
                            if (this.guiZeroHelperUtil.getLabelText2().equals("Touching Wall")) {
                                copyOnWriteArrayList = (CopyOnWriteArrayList)zDClass010.copyOnWriteArrayList.clone();
                                copyOnWriteArrayList.add(new GuiZeroTouchingHelper(true));
                                for (GuiZeroClientUtil zDClass0106 : this.resolveList(zDClass010)) {
                                    zDClass0106.copyOnWriteArrayList = copyOnWriteArrayList;
                                }
                                for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                                    if (!zDClass263.tRUE.equals("TRUE")) continue;
                                    zDClass010.copyOnWriteArrayList.remove(zDClass263);
                                }
                            }
                            if (this.guiZeroHelperUtil.getLabelText2().equals("Solid Block Below")) {
                                copyOnWriteArrayList = (CopyOnWriteArrayList)zDClass010.copyOnWriteArrayList.clone();
                                copyOnWriteArrayList.add(new GuiZeroSolidHelper(true));
                                for (GuiZeroClientUtil zDClass0107 : this.resolveList(zDClass010)) {
                                    zDClass0107.copyOnWriteArrayList = copyOnWriteArrayList;
                                }
                                for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                                    if (!zDClass263.tRUE.equals("TRUE")) continue;
                                    zDClass010.copyOnWriteArrayList.remove(zDClass263);
                                }
                            }
                            if (this.guiZeroHelperUtil.getLabelText2().equals("Blocking")) {
                                copyOnWriteArrayList = (CopyOnWriteArrayList)zDClass010.copyOnWriteArrayList.clone();
                                copyOnWriteArrayList.add(new GuiZeroBlockingHelper(true));
                                for (GuiZeroClientUtil zDClass0108 : this.resolveList(zDClass010)) {
                                    zDClass0108.copyOnWriteArrayList = copyOnWriteArrayList;
                                }
                                for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                                    if (!zDClass263.tRUE.equals("TRUE")) continue;
                                    zDClass010.copyOnWriteArrayList.remove(zDClass263);
                                }
                            }
                            if (this.guiZeroHelperUtil.getLabelText2().equals("Eating")) {
                                copyOnWriteArrayList = (CopyOnWriteArrayList)zDClass010.copyOnWriteArrayList.clone();
                                copyOnWriteArrayList.add(new GuiZeroEatingHelper(true));
                                for (GuiZeroClientUtil zDClass0109 : this.resolveList(zDClass010)) {
                                    zDClass0109.copyOnWriteArrayList = copyOnWriteArrayList;
                                }
                                for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                                    if (!zDClass263.tRUE.equals("TRUE")) continue;
                                    zDClass010.copyOnWriteArrayList.remove(zDClass263);
                                }
                            }
                        }
                    }
                    float amountF11 = this.resolveAngle("IF  ");
                    for (GuiZeroMinecraftHelper zDClass263 : zDClass010.copyOnWriteArrayList) {
                        boolean enabled4;
                        float amountF12;
                        if (zDClass263 instanceof GuiZeroMovingHelper) {
                            target2 = (GuiZeroMovingHelper)zDClass263;
                            str4 = "\u00a7b" + ((GuiZeroMovingHelper)target2).tRUE + "\u00a7r  IS  ";
                            str3 = String.valueOf(((GuiZeroMovingHelper)target2).isActive() ? "\u00a7a" : "\u00a7c") + (((GuiZeroMovingHelper)target2).isActive() ? "TRUE" : "FALSE");
                            str2 = String.valueOf(str4) + str3 + "\u00a7r  AND  ";
                            amountF12 = amountF6 + 2.0f;
                            amountF10 = amountF7 + 2.0f + amountF8 - 1.0f;
                            amountF9 = amountF10 + 12.0f;
                            enabled4 = this.checkFloat(amountF12 + amountF11 + this.resolveAngle(str4), amountF10, amountF12 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3), amountF9, mouseX, shaderPackParserExt);
                            if (enabled4) {
                                ((GuiZeroMovingHelper)zDClass263).updateFlag(!((GuiZeroMovingHelper)zDClass263).isActive());
                                this.guiZeroHelperHandler.expanded = true;
                            }
                            amountF11 += this.resolveAngle(str2);
                        }
                        if (zDClass263 instanceof GuiZeroGroundUtil) {
                            target2 = (GuiZeroGroundUtil)zDClass263;
                            str4 = "\u00a7b" + ((GuiZeroGroundUtil)target2).tRUE + "\u00a7r  IS  ";
                            str3 = String.valueOf(((GuiZeroGroundUtil)target2).isActive() ? "\u00a7a" : "\u00a7c") + (((GuiZeroGroundUtil)target2).isActive() ? "TRUE" : "FALSE");
                            str2 = String.valueOf(str4) + str3 + "\u00a7r  AND  ";
                            amountF12 = amountF6 + 2.0f;
                            amountF10 = amountF7 + 2.0f + amountF8 - 1.0f;
                            amountF9 = amountF10 + 12.0f;
                            enabled4 = this.checkFloat(amountF12 + amountF11 + this.resolveAngle(str4), amountF10, amountF12 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3), amountF9, mouseX, shaderPackParserExt);
                            if (enabled4) {
                                ((GuiZeroGroundUtil)zDClass263).updateFlag(!((GuiZeroGroundUtil)zDClass263).isActive());
                                this.guiZeroHelperHandler.expanded = true;
                            }
                            amountF11 += this.resolveAngle(str2);
                        }
                        if (zDClass263 instanceof GuiZeroTouchingHelper) {
                            target2 = (GuiZeroTouchingHelper)zDClass263;
                            str4 = "\u00a7b" + ((GuiZeroTouchingHelper)target2).tRUE + "\u00a7r  IS  ";
                            str3 = String.valueOf(((GuiZeroTouchingHelper)target2).isActive() ? "\u00a7a" : "\u00a7c") + (((GuiZeroTouchingHelper)target2).isActive() ? "TRUE" : "FALSE");
                            str2 = String.valueOf(str4) + str3 + "\u00a7r  AND  ";
                            amountF12 = amountF6 + 2.0f;
                            amountF10 = amountF7 + 2.0f + amountF8 - 1.0f;
                            amountF9 = amountF10 + 12.0f;
                            enabled4 = this.checkFloat(amountF12 + amountF11 + this.resolveAngle(str4), amountF10, amountF12 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3), amountF9, mouseX, shaderPackParserExt);
                            if (enabled4) {
                                ((GuiZeroTouchingHelper)zDClass263).updateFlag(!((GuiZeroTouchingHelper)zDClass263).isActive());
                                this.guiZeroHelperHandler.expanded = true;
                            }
                            amountF11 += this.resolveAngle(str2);
                        }
                        if (zDClass263 instanceof GuiZeroSolidHelper) {
                            target2 = (GuiZeroSolidHelper)zDClass263;
                            str4 = "\u00a7b" + ((GuiZeroSolidHelper)target2).tRUE + "\u00a7r  IS  ";
                            str3 = String.valueOf(((GuiZeroSolidHelper)target2).isActive() ? "\u00a7a" : "\u00a7c") + (((GuiZeroSolidHelper)target2).isActive() ? "TRUE" : "FALSE");
                            str2 = String.valueOf(str4) + str3 + "\u00a7r  AND  ";
                            amountF12 = amountF6 + 2.0f;
                            amountF10 = amountF7 + 2.0f + amountF8 - 1.0f;
                            amountF9 = amountF10 + 12.0f;
                            enabled4 = this.checkFloat(amountF12 + amountF11 + this.resolveAngle(str4), amountF10, amountF12 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3), amountF9, mouseX, shaderPackParserExt);
                            if (enabled4) {
                                ((GuiZeroSolidHelper)zDClass263).updateFlag(!((GuiZeroSolidHelper)zDClass263).isActive());
                                this.guiZeroHelperHandler.expanded = true;
                            }
                            amountF11 += this.resolveAngle(str2);
                        }
                        if (zDClass263 instanceof GuiZeroBlockingHelper) {
                            target2 = (GuiZeroBlockingHelper)zDClass263;
                            str4 = "\u00a7b" + ((GuiZeroBlockingHelper)target2).tRUE + "\u00a7r  IS  ";
                            str3 = String.valueOf(((GuiZeroBlockingHelper)target2).isActive() ? "\u00a7a" : "\u00a7c") + (((GuiZeroBlockingHelper)target2).isActive() ? "TRUE" : "FALSE");
                            str2 = String.valueOf(str4) + str3 + "\u00a7r  AND  ";
                            amountF12 = amountF6 + 2.0f;
                            amountF10 = amountF7 + 2.0f + amountF8 - 1.0f;
                            amountF9 = amountF10 + 12.0f;
                            enabled4 = this.checkFloat(amountF12 + amountF11 + this.resolveAngle(str4), amountF10, amountF12 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3), amountF9, mouseX, shaderPackParserExt);
                            if (enabled4) {
                                ((GuiZeroBlockingHelper)zDClass263).updateFlag(!((GuiZeroBlockingHelper)zDClass263).isActive());
                                this.guiZeroHelperHandler.expanded = true;
                            }
                            amountF11 += this.resolveAngle(str2);
                        }
                        if (zDClass263 instanceof GuiZeroEatingHelper) {
                            target2 = (GuiZeroEatingHelper)zDClass263;
                            str4 = "\u00a7b" + ((GuiZeroEatingHelper)target2).tRUE + "\u00a7r  IS  ";
                            str3 = String.valueOf(((GuiZeroEatingHelper)target2).isActive() ? "\u00a7a" : "\u00a7c") + (((GuiZeroEatingHelper)target2).isActive() ? "TRUE" : "FALSE");
                            str2 = String.valueOf(str4) + str3 + "\u00a7r  AND  ";
                            amountF12 = amountF6 + 2.0f;
                            amountF10 = amountF7 + 2.0f + amountF8 - 1.0f;
                            amountF9 = amountF10 + 12.0f;
                            enabled4 = this.checkFloat(amountF12 + amountF11 + this.resolveAngle(str4), amountF10, amountF12 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3), amountF9, mouseX, shaderPackParserExt);
                            if (enabled4) {
                                ((GuiZeroEatingHelper)zDClass263).updateFlag(!((GuiZeroEatingHelper)zDClass263).isActive());
                                this.guiZeroHelperHandler.expanded = true;
                            }
                            amountF11 += this.resolveAngle(str2);
                        }
                        if (zDClass263 instanceof GuiZeroFallHelper) {
                            target2 = (GuiZeroFallHelper)zDClass263;
                            str4 = "\u00a7b" + ((GuiZeroFallHelper)target2).tRUE + "\u00a7r  IS  ";
                            str3 = ((GuiZeroFallHelper)target2).shaderPackParserExt.nameText;
                            str2 = String.valueOf(((GuiZeroFallHelper)target2).getDistance() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((GuiZeroFallHelper)target2).getDistance(), 2));
                            String str5 = String.valueOf(str4) + str3 + "  " + str2 + "\u00a7r  AND  ";
                            amountF10 = amountF6 + 2.0f;
                            amountF9 = amountF7 + 2.0f + amountF8 - 1.0f;
                            float amountF13 = amountF9 + 12.0f;
                            enabled3 = this.checkFloat(amountF10 + amountF11 + this.resolveAngle(str4), amountF9, amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3), amountF13, mouseX, shaderPackParserExt);
                            enabled2 = this.checkFloat(amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3 + "  "), amountF9, amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3 + "  " + str2), amountF13, mouseX, shaderPackParserExt);
                            if (enabled3 && mouseButton == 1) {
                                ((GuiZeroFallHelper)zDClass263).shaderPackParserExt = ((GuiZeroFallHelper)zDClass263).transformShaderPackParserExt(((GuiZeroFallHelper)zDClass263).shaderPackParserExt);
                                this.guiZeroHelperHandler.expanded = true;
                            }
                            if (enabled2 && mouseButton == 1) {
                                this.shaderPackParserExt = shaderPackParserExt;
                                this.guiZeroMinecraftHelper = zDClass263;
                                valueRef = (Double)((GuiZeroFallHelper)target2).entries.get(0);
                                value3 = 0;
                                this.valueRef = valueRef;
                                this.guiZeroMapEntry = new GuiZeroMapEntry<Integer, Double>(value3, (Double)((GuiZeroFallHelper)target2).entries.get(0));
                                this.guiZeroHelperHandler.expanded = true;
                            }
                            amountF11 += this.resolveAngle(str5);
                        }
                        if (!(zDClass263 instanceof GuiZeroMotionUtil)) continue;
                        target2 = (GuiZeroMotionUtil)zDClass263;
                        str4 = "\u00a7b" + ((GuiZeroMotionUtil)target2).tRUE + "\u00a7r  IS  ";
                        str3 = ((GuiZeroMotionUtil)target2).shaderPackParserExt.nameText;
                        str2 = String.valueOf(((GuiZeroMotionUtil)target2).getDistance() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((GuiZeroMotionUtil)target2).getDistance(), 2));
                        String str6 = String.valueOf(str4) + str3 + "  " + str2 + "\u00a7r  AND  ";
                        amountF10 = amountF6 + 2.0f;
                        amountF9 = amountF7 + 2.0f + amountF8 - 1.0f;
                        float amountF14 = amountF9 + 12.0f;
                        enabled3 = this.checkFloat(amountF10 + amountF11 + this.resolveAngle(str4), amountF9, amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3), amountF14, mouseX, shaderPackParserExt);
                        enabled2 = this.checkFloat(amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3 + "  "), amountF9, amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3 + "  " + str2), amountF14, mouseX, shaderPackParserExt);
                        if (enabled3) {
                            net.minecraft.client.gui.Gui.processDouble9((double)(amountF10 + amountF11 + this.resolveAngle(str4)), (double)amountF9, (double)(amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3)), (double)amountF14, -1862270977);
                        }
                        if (enabled2) {
                            net.minecraft.client.gui.Gui.processDouble9((double)(amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3 + "  ")), (double)amountF9, (double)(amountF10 + amountF11 + this.resolveAngle(String.valueOf(str4) + str3 + "  " + str2)), (double)amountF14, -1862270977);
                        }
                        amountF11 += this.resolveAngle(str6);
                    }
                    String str7 = "";
                    if (zDClass010 instanceof GuiZeroMotionHelper) {
                        iterator = (GuiZeroMotionHelper)zDClass010;
                        target2 = "SET \u00a7b" + zDClass010.labelText + "\u00a7r  X ";
                        str4 = String.valueOf(((GuiZeroMotionHelper)((Object)iterator)).getDistance3() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((GuiZeroMotionHelper)((Object)iterator)).getDistance3(), 2));
                        str3 = String.valueOf(((GuiZeroMotionHelper)((Object)iterator)).getDistance() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((GuiZeroMotionHelper)((Object)iterator)).getDistance(), 2));
                        str2 = String.valueOf(((GuiZeroMotionHelper)((Object)iterator)).getDistance2() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((GuiZeroMotionHelper)((Object)iterator)).getDistance2(), 2));
                        String str8 = String.valueOf(target2) + str4 + " Y " + str3 + " Z " + str2;
                        float amountF15 = amountF6 + 16.0f + 2.0f;
                        amountF10 = amountF7 + 2.0f + amountF8 + 16.0f - 1.0f;
                        amountF9 = amountF10 + 12.0f;
                        boolean enabled5 = this.checkFloat(amountF15 + this.resolveAngle((String)target2), amountF10, amountF15 + this.resolveAngle(String.valueOf(target2) + str4), amountF9, mouseX, shaderPackParserExt);
                        enabled3 = this.checkFloat(amountF15 + this.resolveAngle(String.valueOf(target2) + str4 + " Y "), amountF10, amountF15 + this.resolveAngle(String.valueOf(target2) + str4 + " Y " + str3), amountF9, mouseX, shaderPackParserExt);
                        enabled2 = this.checkFloat(amountF15 + this.resolveAngle(String.valueOf(target2) + str4 + " Y " + str3 + " Z "), amountF10, amountF15 + this.resolveAngle(String.valueOf(target2) + str4 + " Y " + str3 + " Z " + str2), amountF9, mouseX, shaderPackParserExt);
                        if ((enabled5 || enabled3 || enabled2) && mouseButton == 1) {
                            Double entries;
                            Integer integer;
                            GuiZeroMapEntry<Integer, Double> zDClass614 = null;
                            GuiZeroMapEntry<Integer, Double> zDClass6142 = null;
                            GuiZeroDevelopManager guiZeroDevelopManager;
                            GuiZeroMapEntry<Integer, Double> zDClass6143 = null;
                            this.shaderPackParserExt = shaderPackParserExt;
                            this.guiZeroClientUtil = zDClass010;
                            valueRef = enabled5 ? (Double)((GuiZeroMotionHelper)((Object)iterator)).entries.get(0) : (enabled3 ? (Double)((GuiZeroMotionHelper)((Object)iterator)).entries.get(1) : (Double)((GuiZeroMotionHelper)((Object)iterator)).entries.get(2));
                            value3 = enabled5 ? 0 : (enabled3 ? 1 : 2);
                            this.valueRef = valueRef;
                            Integer integer2 = value3;
                            GuiZeroMapEntry<Integer, Double> zDClass6144 = zDClass6143;
                            GuiZeroMapEntry<Integer, Double> zDClass6145 = zDClass6143;
                            GuiZeroDevelopManager guiZeroDevelopManager2 = this;
                            if (enabled5) {
                                guiZeroDevelopManager = guiZeroDevelopManager2;
                                zDClass6142 = zDClass6145;
                                zDClass614 = zDClass6144;
                                integer = integer2;
                                entries = (Double)((GuiZeroMotionHelper)((Object)iterator)).entries.get(0);
                            } else {
                                Integer integer3 = integer2;
                                GuiZeroMapEntry<Integer, Double> zDClass6146 = zDClass6144;
                                GuiZeroMapEntry<Integer, Double> zDClass6147 = zDClass6145;
                                GuiZeroDevelopManager guiZeroDevelopManager3 = guiZeroDevelopManager2;
                                if (enabled3) {
                                    guiZeroDevelopManager = guiZeroDevelopManager3;
                                    zDClass6142 = zDClass6147;
                                    zDClass614 = zDClass6146;
                                    integer = integer3;
                                    entries = (Double)((GuiZeroMotionHelper)((Object)iterator)).entries.get(1);
                                } else {
                                    guiZeroDevelopManager = guiZeroDevelopManager3;
                                    zDClass6142 = zDClass6147;
                                    zDClass614 = zDClass6146;
                                    integer = integer3;
                                    entries = (Double)((GuiZeroMotionHelper)((Object)iterator)).entries.get(2);
                                }
                            }
                            guiZeroDevelopManager.guiZeroMapEntry = new GuiZeroMapEntry<Integer, Double>(integer, entries);
                            this.guiZeroHelperHandler.expanded = true;
                        }
                    }
                    if (zDClass010 instanceof VertexFormatElementExt) {
                        iterator = (VertexFormatElementExt)zDClass010;
                        target2 = "SET \u00a7b" + zDClass010.labelText + "\u00a7r  X ";
                        str4 = String.valueOf(((VertexFormatElementExt)((Object)iterator)).getDistance() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((VertexFormatElementExt)((Object)iterator)).getDistance(), 4));
                        str3 = String.valueOf(((VertexFormatElementExt)((Object)iterator)).getDistance2() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((VertexFormatElementExt)((Object)iterator)).getDistance2(), 6));
                        str2 = String.valueOf(((VertexFormatElementExt)((Object)iterator)).getDistance3() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((VertexFormatElementExt)((Object)iterator)).getDistance3(), 4));
                        String str9 = str = String.valueOf(target2) + str4 + " Y " + str3 + " Z " + str2;
                        float amountF16 = amountF6 + 16.0f + 2.0f;
                        amountF10 = amountF7 + 2.0f + amountF8 + 16.0f - 1.0f;
                        amountF9 = amountF10 + 12.0f;
                        boolean enabled6 = this.checkFloat(amountF16 + this.resolveAngle((String)target2), amountF10, amountF16 + this.resolveAngle(String.valueOf(target2) + str4), amountF9, mouseX, shaderPackParserExt);
                        enabled3 = this.checkFloat(amountF16 + this.resolveAngle(String.valueOf(target2) + str4 + " Y "), amountF10, amountF16 + this.resolveAngle(String.valueOf(target2) + str4 + " Y " + str3), amountF9, mouseX, shaderPackParserExt);
                        enabled2 = this.checkFloat(amountF16 + this.resolveAngle(String.valueOf(target2) + str4 + " Y " + str3 + " Z "), amountF10, amountF16 + this.resolveAngle(String.valueOf(target2) + str4 + " Y " + str3 + " Z " + str2), amountF9, mouseX, shaderPackParserExt);
                        if ((enabled6 || enabled3 || enabled2) && mouseButton == 1) {
                            Double entries2;
                            Integer integer4;
                            GuiZeroMapEntry<Integer, Double> zDClass614 = null;
                            GuiZeroMapEntry<Integer, Double> zDClass6148 = null;
                            GuiZeroDevelopManager guiZeroDevelopManager;
                            GuiZeroMapEntry<Integer, Double> zDClass6149 = null;
                            this.shaderPackParserExt = shaderPackParserExt;
                            this.guiZeroClientUtil = zDClass010;
                            valueRef = enabled6 ? (Double)((VertexFormatElementExt)((Object)iterator)).entries.get(0) : (enabled3 ? (Double)((VertexFormatElementExt)((Object)iterator)).entries.get(1) : (Double)((VertexFormatElementExt)((Object)iterator)).entries.get(2));
                            value3 = enabled6 ? 0 : (enabled3 ? 1 : 2);
                            this.valueRef = valueRef;
                            Integer integer5 = value3;
                            GuiZeroMapEntry<Integer, Double> zDClass61410 = zDClass6149;
                            GuiZeroMapEntry<Integer, Double> zDClass61411 = zDClass6149;
                            GuiZeroDevelopManager guiZeroDevelopManager4 = this;
                            if (enabled6) {
                                guiZeroDevelopManager = guiZeroDevelopManager4;
                                zDClass6148 = zDClass61411;
                                zDClass614 = zDClass61410;
                                integer4 = integer5;
                                entries2 = (Double)((VertexFormatElementExt)((Object)iterator)).entries.get(0);
                            } else {
                                Integer integer6 = integer5;
                                GuiZeroMapEntry<Integer, Double> zDClass61412 = zDClass61410;
                                GuiZeroMapEntry<Integer, Double> zDClass61413 = zDClass61411;
                                GuiZeroDevelopManager guiZeroDevelopManager5 = guiZeroDevelopManager4;
                                if (enabled3) {
                                    guiZeroDevelopManager = guiZeroDevelopManager5;
                                    zDClass6148 = zDClass61413;
                                    zDClass614 = zDClass61412;
                                    integer4 = integer6;
                                    entries2 = (Double)((VertexFormatElementExt)((Object)iterator)).entries.get(1);
                                } else {
                                    guiZeroDevelopManager = guiZeroDevelopManager5;
                                    zDClass6148 = zDClass61413;
                                    zDClass614 = zDClass61412;
                                    integer4 = integer6;
                                    entries2 = (Double)((VertexFormatElementExt)((Object)iterator)).entries.get(2);
                                }
                            }
                            guiZeroDevelopManager.guiZeroMapEntry = new GuiZeroMapEntry<Integer, Double>(integer4, entries2);
                            this.guiZeroHelperHandler.expanded = true;
                        }
                    }
                    if (zDClass010 instanceof GuiZeroJumpUtil) {
                        String str10 = str = "DO  \u00a7b" + zDClass010.labelText;
                    }
                    if (zDClass010 instanceof GuiZeroKeybindHelper) {
                        iterator = (GuiZeroKeybindHelper)zDClass010;
                        target2 = "SET \u00a7b" + zDClass010.labelText + "\u00a7r  ";
                        str4 = ((GuiZeroKeybindHelper)((Object)iterator)).isActive() ? "PRESS" : "RELEASE";
                        str3 = String.valueOf(((GuiZeroKeybindHelper)((Object)iterator)).getString());
                        String str11 = str = String.valueOf(target2) + str4 + "  " + str3;
                        float amountF17 = amountF6 + 16.0f + 2.0f;
                        float amountF18 = amountF7 + 2.0f + amountF8 + 16.0f - 1.0f;
                        amountF10 = amountF18 + 12.0f;
                        boolean enabled7 = this.checkFloat(amountF17 + this.resolveAngle((String)target2), amountF18, amountF17 + this.resolveAngle(String.valueOf(target2) + str4), amountF10, mouseX, shaderPackParserExt);
                        boolean enabled8 = this.checkFloat(amountF17 + this.resolveAngle(String.valueOf(target2) + str4 + "  "), amountF18, amountF17 + this.resolveAngle(String.valueOf(target2) + str4 + "  " + str3), amountF10, mouseX, shaderPackParserExt);
                        if (enabled7 && mouseButton == 1) {
                            zDClass010.entries.set(1, zDClass010.entries.get(1) == 0.0 ? 1.0 : 0.0);
                            this.guiZeroHelperHandler.expanded = true;
                        }
                        if (enabled8 && mouseButton == 1) {
                            Double entries3;
                            Integer integer7;
                            GuiZeroMapEntry<Integer, Double> zDClass614 = null;
                            GuiZeroMapEntry<Integer, Double> zDClass61414 = null;
                            GuiZeroDevelopManager guiZeroDevelopManager;
                            GuiZeroMapEntry<Integer, Double> zDClass61415 = null;
                            this.shaderPackParserExt = shaderPackParserExt;
                            this.guiZeroClientUtil = zDClass010;
                            double valueRef2 = enabled7 ? (Double)((GuiZeroKeybindHelper)((Object)iterator)).entries.get(1) : (Double)((GuiZeroKeybindHelper)((Object)iterator)).entries.get(0);
                            int value4 = enabled7 ? 1 : 0;
                            this.valueRef = valueRef2;
                            Integer integer8 = value4;
                            GuiZeroMapEntry<Integer, Double> zDClass61416 = zDClass61415;
                            GuiZeroMapEntry<Integer, Double> zDClass61417 = zDClass61415;
                            GuiZeroDevelopManager guiZeroDevelopManager6 = this;
                            if (enabled7) {
                                guiZeroDevelopManager = guiZeroDevelopManager6;
                                zDClass61414 = zDClass61417;
                                zDClass614 = zDClass61416;
                                integer7 = integer8;
                                entries3 = (Double)((GuiZeroKeybindHelper)((Object)iterator)).entries.get(1);
                            } else {
                                guiZeroDevelopManager = guiZeroDevelopManager6;
                                zDClass61414 = zDClass61417;
                                zDClass614 = zDClass61416;
                                integer7 = integer8;
                                entries3 = (Double)((GuiZeroKeybindHelper)((Object)iterator)).entries.get(0);
                            }
                            guiZeroDevelopManager.guiZeroMapEntry = new GuiZeroMapEntry<Integer, Double>(integer7, entries3);
                            this.guiZeroHelperHandler.expanded = true;
                        }
                    }
                    if (zDClass010 instanceof GuiZeroSpeedHelper) {
                        iterator = (GuiZeroSpeedHelper)zDClass010;
                        target2 = "SET \u00a7b" + zDClass010.labelText + "\u00a7r  " + "TO  ";
                        str4 = String.valueOf(((GuiZeroSpeedHelper)((Object)iterator)).getDistance() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((GuiZeroSpeedHelper)((Object)iterator)).getDistance(), 2));
                        String str12 = str = String.valueOf(target2) + str4;
                        float amountF19 = amountF6 + 16.0f + 2.0f;
                        float amountF20 = amountF7 + 2.0f + amountF8 + 16.0f - 1.0f;
                        float amountF21 = amountF20 + 12.0f;
                        boolean enabled9 = this.checkFloat(amountF19 + this.resolveAngle((String)target2), amountF20, amountF19 + this.resolveAngle(String.valueOf(target2) + str4), amountF21, mouseX, shaderPackParserExt);
                        if (enabled9 && mouseButton == 1) {
                            this.shaderPackParserExt = shaderPackParserExt;
                            this.guiZeroClientUtil = zDClass010;
                            double valueRef3 = (Double)((GuiZeroSpeedHelper)((Object)iterator)).entries.get(0);
                            int value5 = 0;
                            this.valueRef = valueRef3;
                            this.guiZeroMapEntry = new GuiZeroMapEntry<Integer, Double>(value5, (Double)((GuiZeroSpeedHelper)((Object)iterator)).entries.get(0));
                            this.guiZeroHelperHandler.expanded = true;
                        }
                    }
                    if (zDClass010 instanceof EntityExt) {
                        iterator = (EntityExt)zDClass010;
                        target2 = "SET \u00a7b" + zDClass010.labelText + "\u00a7r  YAW ";
                        str4 = String.valueOf(((EntityExt)((Object)iterator)).getDistance() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((EntityExt)((Object)iterator)).getDistance(), 2));
                        String str13 = str = String.valueOf(((EntityExt)((Object)iterator)).getDistance2() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((EntityExt)((Object)iterator)).getDistance2(), 2));
                        String str14 = str = String.valueOf(target2) + str4 + " PITCH " + str13;
                        float amountF22 = amountF6 + 16.0f + 2.0f;
                        float amountF23 = amountF7 + 2.0f + amountF8 + 16.0f - 1.0f;
                        float amountF24 = amountF23 + 12.0f;
                        boolean enabled10 = this.checkFloat(amountF22 + this.resolveAngle((String)target2), amountF23, amountF22 + this.resolveAngle(String.valueOf(target2) + str4), amountF24, mouseX, shaderPackParserExt);
                        boolean enabled11 = this.checkFloat(amountF22 + this.resolveAngle(String.valueOf(target2) + str4 + " PITCH "), amountF23, amountF22 + this.resolveAngle(String.valueOf(target2) + str4 + " PITCH " + str13), amountF24, mouseX, shaderPackParserExt);
                        if ((enabled10 || enabled11) && mouseButton == 1) {
                            Double entries4;
                            Integer integer9;
                            GuiZeroMapEntry<Integer, Double> zDClass614 = null;
                            GuiZeroMapEntry<Integer, Double> zDClass61418 = null;
                            GuiZeroDevelopManager guiZeroDevelopManager;
                            GuiZeroMapEntry<Integer, Double> zDClass61419 = null;
                            this.shaderPackParserExt = shaderPackParserExt;
                            this.guiZeroClientUtil = zDClass010;
                            double valueRef4 = enabled10 ? (Double)((EntityExt)((Object)iterator)).entries.get(0) : (Double)((EntityExt)((Object)iterator)).entries.get(1);
                            int value6 = enabled10 ? 0 : 1;
                            this.valueRef = valueRef4;
                            Integer integer10 = value6;
                            GuiZeroMapEntry<Integer, Double> zDClass61420 = zDClass61419;
                            GuiZeroMapEntry<Integer, Double> zDClass61421 = zDClass61419;
                            GuiZeroDevelopManager guiZeroDevelopManager7 = this;
                            if (enabled10) {
                                guiZeroDevelopManager = guiZeroDevelopManager7;
                                zDClass61418 = zDClass61421;
                                zDClass614 = zDClass61420;
                                integer9 = integer10;
                                entries4 = (Double)((EntityExt)((Object)iterator)).entries.get(0);
                            } else {
                                guiZeroDevelopManager = guiZeroDevelopManager7;
                                zDClass61418 = zDClass61421;
                                zDClass614 = zDClass61420;
                                integer9 = integer10;
                                entries4 = (Double)((EntityExt)((Object)iterator)).entries.get(1);
                            }
                            guiZeroDevelopManager.guiZeroMapEntry = new GuiZeroMapEntry<Integer, Double>(integer9, entries4);
                            this.guiZeroHelperHandler.expanded = true;
                        }
                    }
                    if (zDClass010 instanceof GuiZeroGroundHelper) {
                        iterator = (GuiZeroGroundHelper)zDClass010;
                        target2 = "SET \u00a7b" + zDClass010.labelText + "\u00a7r  TO ";
                        str4 = ((GuiZeroGroundHelper)((Object)iterator)).isActive() ? "TRUE" : "FALSE";
                        String str15 = str = String.valueOf(target2) + str4;
                        float amountF25 = amountF6 + 16.0f + 2.0f;
                        float amountF26 = amountF7 + 2.0f + amountF8 + 16.0f - 1.0f;
                        float amountF27 = amountF26 + 12.0f;
                        boolean enabled12 = this.checkFloat(amountF25 + this.resolveAngle((String)target2), amountF26, amountF25 + this.resolveAngle(String.valueOf(target2) + str4), amountF27, mouseX, shaderPackParserExt);
                        if (enabled12 && mouseButton == 1) {
                            zDClass010.entries.set(0, zDClass010.entries.get(0) == 0.0 ? 1.0 : 0.0);
                            this.guiZeroHelperHandler.expanded = true;
                        }
                    }
                    if (zDClass010 instanceof GuiZeroTimerHelper) {
                        iterator = (GuiZeroTimerHelper)zDClass010;
                        target2 = "SET \u00a7b" + zDClass010.labelText + "\u00a7r  " + "TO  ";
                        str4 = String.valueOf(((GuiZeroTimerHelper)((Object)iterator)).getDistance() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(((GuiZeroTimerHelper)((Object)iterator)).getDistance(), 2));
                        String str16 = str = String.valueOf(target2) + str4;
                        float amountF28 = amountF6 + 16.0f + 2.0f;
                        float amountF29 = amountF7 + 2.0f + amountF8 + 16.0f - 1.0f;
                        float amountF30 = amountF29 + 12.0f;
                        boolean enabled13 = this.checkFloat(amountF28 + this.resolveAngle((String)target2), amountF29, amountF28 + this.resolveAngle(String.valueOf(target2) + str4), amountF30, mouseX, shaderPackParserExt);
                        if (enabled13 && mouseButton == 1) {
                            this.shaderPackParserExt = shaderPackParserExt;
                            this.guiZeroClientUtil = zDClass010;
                            double valueRef5 = (Double)((GuiZeroTimerHelper)((Object)iterator)).entries.get(0);
                            int value7 = 0;
                            this.valueRef = valueRef5;
                            this.guiZeroMapEntry = new GuiZeroMapEntry<Integer, Double>(value7, (Double)((GuiZeroTimerHelper)((Object)iterator)).entries.get(0));
                            this.guiZeroHelperHandler.expanded = true;
                        }
                    }
                    if ((float)mouseX >= amountF6 + 2.0f + 16.0f + FontManager.customFontRenderer26.getStringWidth((String)str) + 16.0f && (float)shaderPackParserExt >= amountF7 + 2.0f + amountF8 + 16.0f && (float)mouseX <= amountF6 + 2.0f + 16.0f + FontManager.customFontRenderer26.getStringWidth((String)str) + 16.0f + (float)FontManager.customFontRenderer14.resolveIndex4("Remove") && (float)shaderPackParserExt <= amountF7 + 2.0f + amountF8 + 16.0f + 14.0f && mouseButton == 0) {
                        this.guiZeroHelperHandler.copyOnWriteArrayList.remove(zDClass010);
                        this.guiZeroHelperHandler.expanded = true;
                    }
                    amountF8 += 15.0f;
                    guiZeroClientUtil8 = zDClass010;
                }
                if (this.guiZeroHelperUtil != null) {
                    amountF8 += 15.0f;
                    if ((float)mouseX >= amountF6 + 16.0f && (float)mouseX <= amountF6 + 300.0f && guiZeroClientUtil8 != null) {
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Position")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new VertexFormatElementExt(0.0, 0.0, 0.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()])));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Motion")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroMotionHelper(0.0, 0.0, 0.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()])));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Jump")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroJumpUtil(guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()])));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Keybind State")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroKeybindHelper(7, true, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()])));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Speed")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroSpeedHelper(0.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()])));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Rotation")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new EntityExt(0.0, 0.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()])));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Ground State")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroGroundHelper(false, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()])));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Timer Speed")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroTimerHelper(1.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()])));
                        }
                        this.guiZeroHelperHandler.expanded = true;
                    } else if ((float)mouseX >= amountF6 - 30.0f && (float)shaderPackParserExt <= amountF7 + amountF8 + 14.5f + 26.0f && guiZeroClientUtil8 != null) {
                        GuiZeroClientUtil zDClass010;
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Position")) {
                            zDClass010 = new VertexFormatElementExt(0.0, 0.0, 0.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()]));
                            zDClass010.setExpanded(true);
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(zDClass010);
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Motion")) {
                            zDClass010 = new GuiZeroMotionHelper(0.0, 0.0, 0.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()]));
                            zDClass010.setExpanded(true);
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(zDClass010);
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Jump")) {
                            zDClass010 = new GuiZeroJumpUtil(guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()]));
                            zDClass010.setExpanded(true);
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(zDClass010);
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Keybind State")) {
                            zDClass010 = new GuiZeroKeybindHelper(7, true, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()]));
                            zDClass010.setExpanded(true);
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(zDClass010);
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Speed")) {
                            zDClass010 = new GuiZeroSpeedHelper(0.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()]));
                            zDClass010.setExpanded(true);
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(zDClass010);
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Rotation")) {
                            zDClass010 = new EntityExt(0.0, 0.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()]));
                            zDClass010.setExpanded(true);
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(zDClass010);
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Ground State")) {
                            zDClass010 = new GuiZeroGroundHelper(false, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()]));
                            zDClass010.setExpanded(true);
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(zDClass010);
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Timer Speed")) {
                            zDClass010 = new GuiZeroTimerHelper(1.0, guiZeroClientUtil8.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroClientUtil8.copyOnWriteArrayList.size()]));
                            zDClass010.setExpanded(true);
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(zDClass010);
                        }
                        this.guiZeroHelperHandler.expanded = true;
                    } else if ((float)mouseX >= amountF6 - 30.0f) {
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Position")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new VertexFormatElementExt(0.0, 0.0, 0.0, new GuiZeroMinecraftHelper()));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Motion")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroMotionHelper(0.0, 0.0, 0.0, new GuiZeroMinecraftHelper()));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Jump")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroJumpUtil(new GuiZeroMinecraftHelper()));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Keybind State")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroKeybindHelper(7, true, new GuiZeroMinecraftHelper()));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Speed")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroSpeedHelper(0.0, new GuiZeroMinecraftHelper()));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Rotation")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new EntityExt(0.0, 0.0, new GuiZeroMinecraftHelper()));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Ground State")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroGroundHelper(false, new GuiZeroMinecraftHelper()));
                        }
                        if (this.guiZeroHelperUtil.getLabelText2().equals("Timer Speed")) {
                            this.guiZeroHelperHandler.copyOnWriteArrayList.add(new GuiZeroTimerHelper(1.0, new GuiZeroMinecraftHelper()));
                        }
                        this.guiZeroHelperHandler.expanded = true;
                    }
                    this.guiZeroHelperUtil = null;
                }
            }
            if (this.guiZeroHelper == this.guiZeroEditorHelper.entries.get(1)) {
                int value8 = 0;
                for (GuiZeroGuiUtil zDClass642 : this.guiZeroVertexFormat.entries) {
                    boolean condition3;
                    boolean enabled14 = condition3 = (float)mouseX >= (float)(scaledResolution.getScaledWidth() / 2 - 331 + 150) + 45.5f && shaderPackParserExt >= scaledResolution.getScaledHeight() / 2 - 191 + 33 * value8 + 45 && (float)mouseX <= (float)(scaledResolution.getScaledWidth() / 2 - 331 + 150) + 45.5f + 400.0f && (float)shaderPackParserExt <= (float)(scaledResolution.getScaledHeight() / 2 - 191 + 30 + 33 * value8) - 0.5f + 45.0f;
                    if (condition3) {
                        this.guiZeroHelperUtil = zDClass642;
                        this.guiZeroHelper = this.guiZeroEditorHelper.entries.get(0);
                    }
                    ++value8;
                }
            }
            if (this.guiZeroHelper == this.guiZeroEditorHelper.entries.get(3)) {
                int value9 = 0;
                for (GuiZeroGuiHelper zDClass264 : this.guiZeroGroundEntry.entries) {
                    boolean condition4;
                    boolean enabled15 = condition4 = (float)mouseX >= (float)(scaledResolution.getScaledWidth() / 2 - 331 + 150) + 45.5f && shaderPackParserExt >= scaledResolution.getScaledHeight() / 2 - 191 + 33 * value9 + 45 && (float)mouseX <= (float)(scaledResolution.getScaledWidth() / 2 - 331 + 150) + 45.5f + 400.0f && (float)shaderPackParserExt <= (float)(scaledResolution.getScaledHeight() / 2 - 191 + 30 + 33 * value9) - 0.5f + 45.0f;
                    if (condition4) {
                        this.guiZeroHelperUtil = zDClass264;
                        this.guiZeroHelper = this.guiZeroEditorHelper.entries.get(0);
                    }
                    ++value9;
                }
            }
        }
    }

   public void updateGuiZeroDevelopManagerModuleEntry(GuiZeroDevelopManager$ModuleEntry moduleEntry3) {
      
      
      moduleEntry3.module.setEnabled(false);

      for (GuiClickAnimationTimer guiClickAnimationTimer4 : GuiClickGui.entries) {
         if (guiClickAnimationTimer4 instanceof GuiClickRoundHelper && ((GuiClickRoundHelper)guiClickAnimationTimer4).category.equals(moduleEntry3.module.getCategory())) {
            GuiZeroClickGUI guiZeroClickGUI2 = null;

            for (GuiClickHelper guiClickHelper2 : ((GuiClickRoundHelper)guiClickAnimationTimer4).getCopyOnWriteArrayList()) {
               if (guiClickHelper2 instanceof GuiZeroClickGUI && ((GuiZeroClickGUI)guiClickHelper2).module == moduleEntry3.module) {
                  guiZeroClickGUI2 = (GuiZeroClickGUI)guiClickHelper2;
               }
            }

            if (guiZeroClickGUI2 != null) {
               ((GuiClickRoundHelper)guiClickAnimationTimer4).getCopyOnWriteArrayList().remove(guiZeroClickGUI2);
               break;
            }
         }
      }

      ZeroDayClient.modules.remove(moduleEntry3.module);
      moduleEntry3.module = null;
   }

   @Override
   public boolean checkString2(String str, float amountF, float amountF2, int value, int value2) {
      
      
      return value >= amountF
         && value2 >= amountF2
         && value <= FontManager.customFontRenderer15.resolveIndex4(str) + amountF
         && value2 <= FontManager.customFontRenderer15.getHeight() + amountF2;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      ScaledResolution scaledRes;
      boolean enabled;
      label688: {
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         GlStateManager.enableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         scaledRes = new ScaledResolution(this.mc);
         GlStateManager.disableAlpha();
         boolean empty = this.entries2.isEmpty();
         if (empty) {
            boolean empty2 = this.entries.isEmpty();
            if (empty2) {
               enabled = true;
               break label688;
            }
         }

         enabled = false;
      }

      boolean enabled2 = enabled;
      boolean condition = this.guiZeroHelperHandler == null;
      boolean enabled3 = enabled2;
      float amountF = enabled3 ? 0 : 75;
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/zerodevelop-background.png"));
      net.minecraft.client.gui.Gui.processDouble10(
         scaledRes.getScaledWidth() / 2 - 331 - 10,
         scaledRes.getScaledHeight() / 2 - 191 - (9.5),
         0.0,
         0.0,
         663.0,
         383.0,
         663.0,
         383.0
      );
      boolean enabled4 = condition;
      if (enabled4) {
         if (!enabled2) {
            net.minecraft.client.gui.Gui.processDouble9(
               (double)(scaledRes.getScaledWidth() / 2 - 331),
               (double)(scaledRes.getScaledHeight() / 2 - 191),
               (double)(scaledRes.getScaledWidth() / 2 - 331 + 150),
               (double)(scaledRes.getScaledHeight() / 2 - 191 - 23 + 383),
               -13027015
            );
            int value = 0;

            for (GuiZeroHelperHandler guiZeroHelperHandler2 : this.entries2) {
               if (mouseX >= scaledRes.getScaledWidth() / 2 - 331
                  && mouseY >= scaledRes.getScaledHeight() / 2 - 191 + 30 * value
                  && mouseX <= scaledRes.getScaledWidth() / 2 - 331 + 150
                  && mouseY <= scaledRes.getScaledHeight() / 2 - 191 + 29 + 30 * value) {
                  net.minecraft.client.gui.Gui.processDouble9(
                     (double)(scaledRes.getScaledWidth() / 2 - 331),
                     (double)(scaledRes.getScaledHeight() / 2 - 191 + 30 * value),
                     (double)(scaledRes.getScaledWidth() / 2 - 331 + 150),
                     (double)(scaledRes.getScaledHeight() / 2 - 191 + 30 + 30 * value),
                     -11833681
                  );
               }

               GlStateManager.disableAlpha();
               GlStateManager.enableBlend();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               if (this.checkFloat(
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F,
                  scaledRes.getScaledHeight() / 2 - 191 + 4.5F + 30 * value,
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F + 7.0F,
                  scaledRes.getScaledHeight() / 2 - 191 + 5.5F + 30 * value + 7.0F,
                  mouseX,
                  mouseY
               )) {
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 0.6F);
               }

               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/zerodeveloper-x.png"));
               net.minecraft.client.gui.Gui.processDouble10(
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F,
                  scaledRes.getScaledHeight() / 2 - 191 + 5.5F + 30 * value,
                  0.0,
                  0.0,
                  7.0,
                  7.0,
                  7.0,
                  7.0
               );
               if (this.checkFloat(
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F,
                  scaledRes.getScaledHeight() / 2 - 191 + 4.5F + 30 * value,
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F + 7.0F,
                  scaledRes.getScaledHeight() / 2 - 191 + 5.5F + 30 * value + 7.0F,
                  mouseX,
                  mouseY
               )) {
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               }

               String format = new SimpleDateFormat("h:mm a M/d/yyyy").format(new Date(guiZeroHelperHandler2.timestampMs * 1000L));
               FontManager.customFontRenderer27
                  .resolveIndex10(
                     guiZeroHelperHandler2.labelText,
                     scaledRes.getScaledWidth() / 2 - 331 - 0.5F + 17.5F,
                     scaledRes.getScaledHeight() / 2 - 191 + 1 + 6 + 30 * value,
                     -1
                  );
               FontManager.customFontRenderer34
                  .resolveIndex10(format, scaledRes.getScaledWidth() / 2 - 331 - 0.5F + 17.5F, scaledRes.getScaledHeight() / 2 - 191 + 1 + 17 + 30 * value, -1);
               value++;
            }

            for (GuiZeroDevelopManager$ModuleEntry moduleEntry4 : this.entries) {
               if (mouseX >= scaledRes.getScaledWidth() / 2 - 331
                  && mouseY >= scaledRes.getScaledHeight() / 2 - 191 + 30 * value
                  && mouseX <= scaledRes.getScaledWidth() / 2 - 331 + 150
                  && mouseY <= scaledRes.getScaledHeight() / 2 - 191 + 29 + 30 * value) {
                  net.minecraft.client.gui.Gui.processDouble9(
                     (double)(scaledRes.getScaledWidth() / 2 - 331),
                     (double)(scaledRes.getScaledHeight() / 2 - 191 + 30 * value),
                     (double)(scaledRes.getScaledWidth() / 2 - 331 + 150),
                     (double)(scaledRes.getScaledHeight() / 2 - 191 + 30 + 30 * value),
                     -11833681
                  );
               }

               GlStateManager.disableAlpha();
               GlStateManager.enableBlend();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               if (this.checkFloat(
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F,
                  scaledRes.getScaledHeight() / 2 - 191 + 4.5F + 30 * value,
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F + 7.0F,
                  scaledRes.getScaledHeight() / 2 - 191 + 5.5F + 30 * value + 7.0F,
                  mouseX,
                  mouseY
               )) {
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 0.6F);
               }

               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/zerodeveloper-x.png"));
               net.minecraft.client.gui.Gui.processDouble10(
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F,
                  scaledRes.getScaledHeight() / 2 - 191 + 5.5F + 30 * value,
                  0.0,
                  0.0,
                  7.0,
                  7.0,
                  7.0,
                  7.0
               );
               if (this.checkFloat(
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F,
                  scaledRes.getScaledHeight() / 2 - 191 + 4.5F + 30 * value,
                  scaledRes.getScaledWidth() / 2 - 331 + 150 - 7 - 5.5F + 7.0F,
                  scaledRes.getScaledHeight() / 2 - 191 + 5.5F + 30 * value + 7.0F,
                  mouseX,
                  mouseY
               )) {
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               }

               String format2 = new SimpleDateFormat("h:mm a M/d/yyyy").format(new Date(moduleEntry4.lastTimeMs));
               FontManager.customFontRenderer27
                  .resolveIndex10(
                     "\u00a77Java \u00a7r/ " + moduleEntry4.module.name,
                     scaledRes.getScaledWidth() / 2 - 331 - 0.5F + 17.5F,
                     scaledRes.getScaledHeight() / 2 - 191 + 1 + 6 + 30 * value,
                     -1
                  );
               FontManager.customFontRenderer34
                  .resolveIndex10(format2, scaledRes.getScaledWidth() / 2 - 331 - 0.5F + 17.5F, scaledRes.getScaledHeight() / 2 - 191 + 1 + 17 + 30 * value, -1);
               value++;
            }
         }

         GlStateManager.disableAlpha();
         GlStateManager.enableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/ZeroDevelop-Title.png"));
         net.minecraft.client.gui.Gui.processDouble10(
            scaledRes.getScaledWidth() / 2 - 97 + amountF,
            scaledRes.getScaledHeight() / 2 - 191 + 51.5F,
            0.0,
            0.0,
            194.5,
            34.5,
            194.5,
            34.5
         );
         FontManager.customFontRenderer30
            .resolveIndex10(
               "Version 1.1  |  SDK " + ZeroDevelop.version.getVersion(),
               scaledRes.getScaledWidth() / 2
                     - FontManager.customFontRenderer30.resolveIndex4("Version 1.1  |  SDK " + ZeroDevelop.version.getVersion()) / 2
                  + amountF,
               scaledRes.getScaledHeight() / 2 - 191 + 90.5F,
               -5592406
            );
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         boolean enabled5 = this.checkFloat(
            scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF - 17.0F,
            scaledRes.getScaledHeight() / 2 - 191 + 127.0F,
            scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF + 98.0F,
            scaledRes.getScaledHeight() / 2 - 191 + 129.5F + 11.0F,
            mouseX,
            mouseY
         );
         FontManager.customFontRenderer14
            .resolveIndex10(
               "Create New Module", scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF, scaledRes.getScaledHeight() / 2 - 191 + 129.5F, enabled5 ? -1862270977 : -1
            );
         if (enabled5) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 0.6F);
         }

         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/zerodeveloper-plus.png"));
         net.minecraft.client.gui.Gui.processDouble10(
            scaledRes.getScaledWidth() / 2 - 57 + amountF,
            scaledRes.getScaledHeight() / 2 - 191 + 129.5F - 1.0F,
            0.0,
            0.0,
            9.0,
            9.0,
            9.0,
            9.0
         );
         if (enabled5) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         boolean enabled6 = this.checkFloat(
            scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF - 17.0F,
            scaledRes.getScaledHeight() / 2 - 191 + 127.0F + 18.0F,
            scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF + 72.0F,
            scaledRes.getScaledHeight() / 2 - 191 + 129.5F + 30.0F,
            mouseX,
            mouseY
         );
         FontManager.customFontRenderer14
            .resolveIndex10(
               "Import Module",
               scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF,
               scaledRes.getScaledHeight() / 2 - 191 + 129.5F + 20.0F,
               enabled6 ? -1862270977 : -1
            );
         if (enabled6) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 0.6F);
         }

         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/zerodeveloper-import.png"));
         net.minecraft.client.gui.Gui.processDouble10(
            scaledRes.getScaledWidth() / 2 - 57 + amountF,
            scaledRes.getScaledHeight() / 2 - 191 + 129.5F - 1.0F + 16.0F,
            0.0,
            0.0,
            10.0,
            14.5,
            10.0,
            14.5
         );
         if (enabled6) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         boolean enabled7 = this.checkFloat(
            scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF - 17.0F,
            scaledRes.getScaledHeight() / 2 - 191 + 127.0F + 18.0F + 20.0F,
            scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF + 72.0F,
            scaledRes.getScaledHeight() / 2 - 191 + 129.5F + 30.0F + 20.0F,
            mouseX,
            mouseY
         );
         FontManager.customFontRenderer14
            .resolveIndex10(
               "Import Java Module",
               scaledRes.getScaledWidth() / 2 + 17 - 57 + amountF,
               scaledRes.getScaledHeight() / 2 - 191 + 129.5F + 20.0F + 20.0F,
               enabled7 ? -1862270977 : -1
            );
         if (enabled7) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 0.6F);
         }

         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/zerodeveloper-import.png"));
         net.minecraft.client.gui.Gui.processDouble10(
            scaledRes.getScaledWidth() / 2 - 57 + amountF,
            scaledRes.getScaledHeight() / 2 - 191 + 129.5F - 1.0F + 16.0F + 20.0F,
            0.0,
            0.0,
            10.0,
            14.5,
            10.0,
            14.5
         );
         if (enabled7) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         if (!this.hasScaledHeight) {
            net.minecraft.client.gui.Gui.processInt14(
               0,
               0,
               scaledRes.getScaledWidth(),
               scaledRes.getScaledHeight(),
               new Color(0.0F, 0.0F, 0.0F, this.animationTimer.getOutput()).getRGB()
            );
         }

         if (this.hasScaledHeight && this.selectedFile != null) {
            float amountF2 = 200.0F;
            float amountF3 = 80.0F;
            float amountF4 = scaledRes.getScaledWidth() / 2.0F - amountF2 / 2.0F;
            float amountF5 = scaledRes.getScaledHeight() / 2.0F - amountF3 / 2.0F;
            net.minecraft.client.gui.Gui.processInt14(0, 0, scaledRes.getScaledWidth(), scaledRes.getScaledHeight(), -1879048192);
            net.minecraft.client.gui.Gui.processDouble9(amountF4, amountF5, amountF4 + amountF2, amountF5 + amountF3, -13750738);
            FontManager.customFontRenderer26
               .resolveIndex8(
                  "Install " + this.selectedFile.getName().substring(0, this.selectedFile.getName().length() - ".class".length()) + "?",
                  amountF4 + 8.0F,
                  amountF5 + 8.0F,
                  -1
               );
            FontManager.customFontRenderer27.resolveIndex8("Install java modules at your own risk.", amountF4 + 8.0F, amountF5 + 8.0F + 16.0F, -1325400065);
            FontManager.customFontRenderer26
               .resolveIndex8(
                  "INSTALL",
                  amountF4 + amountF2 / 2.0F - FontManager.customFontRenderer26.getStringWidth("INSTALL") / 2.0F,
                  amountF5 + amountF3 - FontManager.customFontRenderer26.getHeight() - 10.0F,
                  checkFloat2(
                        amountF4 + amountF2 / 2.0F - FontManager.customFontRenderer26.getStringWidth("INSTALL") / 2.0F,
                        amountF5 + amountF3 - FontManager.customFontRenderer26.getHeight() - 10.0F,
                        FontManager.customFontRenderer26.getStringWidth("INSTALL"),
                        FontManager.customFontRenderer26.getHeight(),
                        mouseX,
                        mouseY
                     )
                     ? -1862270977
                     : -1
               );
            if (this.checkFloat(amountF4 + amountF2 - 7.0F - 5.5F, amountF5 + 5.5F, amountF4 + amountF2 - 5.5F, amountF5 + 5.5F + 7.0F, mouseX, mouseY)) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 0.6F);
            }

            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/zerodeveloper-x.png"));
            net.minecraft.client.gui.Gui.processDouble10(
               amountF4 + amountF2 - 7.0F - 5.5F, amountF5 + 5.5F, 0.0, 0.0, 7.0, 7.0, 7.0, 7.0
            );
            if (this.checkFloat(amountF4 + amountF2 - 7.0F - 5.5F, amountF5 + 5.5F, amountF4 + amountF2 - 5.5F, amountF5 + 5.5F + 7.0F, mouseX, mouseY)) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      } else {
         net.minecraft.client.gui.Gui.processDouble9(
            (double)(scaledRes.getScaledWidth() / 2 - 331),
            (double)(scaledRes.getScaledHeight() / 2 - 191),
            (double)(scaledRes.getScaledWidth() / 2 - 331 + 150),
            (double)(scaledRes.getScaledHeight() / 2 - 191 - 23 + 383),
            -13027015
         );
         GlStateManager.disableAlpha();
         GlStateManager.enableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         int value2 = 0;

         for (GuiZeroHelper guiZeroHelper2 : this.guiZeroEditorHelper.entries) {
            GuiZeroHelper guiZeroHelper3 = guiZeroHelper2;
            GuiZeroHelper guiZeroHelper4 = this.guiZeroHelper;
            if (guiZeroHelper4 != guiZeroHelper3
               && mouseX >= scaledRes.getScaledWidth() / 2 - 331
               && mouseY >= scaledRes.getScaledHeight() / 2 - 191 + 30 * value2
               && mouseX <= scaledRes.getScaledWidth() / 2 - 331 + 149
               && mouseY <= scaledRes.getScaledHeight() / 2 - 191 + 30 + 30 * value2 - 0.5F) {
               net.minecraft.client.gui.Gui.processDouble9(
                  (double)(scaledRes.getScaledWidth() / 2 - 331),
                  (double)(scaledRes.getScaledHeight() / 2 - 191 + 30 * value2),
                  (double)(scaledRes.getScaledWidth() / 2 - 331 + 150),
                  (double)(scaledRes.getScaledHeight() / 2 - 191 + 30 + 30 * value2),
                  -1874104657
               );
            } else if (this.guiZeroHelper == guiZeroHelper2) {
               net.minecraft.client.gui.Gui.processDouble9(
                  (double)(scaledRes.getScaledWidth() / 2 - 331),
                  (double)(scaledRes.getScaledHeight() / 2 - 191 + 30 * value2),
                  (double)(scaledRes.getScaledWidth() / 2 - 331 + 150),
                  (double)(scaledRes.getScaledHeight() / 2 - 191 + 30 + 30 * value2),
                  -11833681
               );
            }

            FontManager.customFontRenderer27
               .resolveIndex8(
                  guiZeroHelper2.getLabelText(), scaledRes.getScaledWidth() / 2 - 331 + 16.5F, scaledRes.getScaledHeight() / 2 - 191 + 7 + 30 * value2, -1
               );
            FontManager.customFontRenderer34
               .resolveIndex8(
                  guiZeroHelper2.getLabelText2(),
                  scaledRes.getScaledWidth() / 2 - 331 + 16.5F,
                  scaledRes.getScaledHeight() / 2 - 191 + 7 + 7.5F + 3.5F + 30 * value2,
                  -2434085
               );
            value2++;
         }

         CustomFontRenderer font2 = FontManager.customFontRenderer26;
         font2.resolveIndex8(
            this.guiZeroHelper.getLabelText().equals("Editor")
               ? "Editor: " + this.guiZeroHelperHandler.labelText
               : this.guiZeroHelper.getLabelText(),
            scaledRes.getScaledWidth() / 2
               - FontManager.customFontRenderer26
                     .getStringWidth(
                        this.guiZeroHelper.getLabelText().equals("Editor")
                           ? "Editor: " + this.guiZeroHelperHandler.labelText
                           : this.guiZeroHelper.getLabelText()
                     )
                  / 2.0F
               + 75.0F,
            scaledRes.getScaledHeight() / 2 - 191 + 10.5F,
            -1
         );
         if (this.guiZeroHelper == this.guiZeroEditorHelper.entries.get(0)) {
            if (this.checkFloat(
               scaledRes.getScaledWidth() / 2 + 331 - 29.0F - 11.0F,
               scaledRes.getScaledHeight() / 2 - 191 + 11,
               scaledRes.getScaledWidth() / 2 + 331 - 29.0F - 11.0F + 7.0F,
               scaledRes.getScaledHeight() / 2 - 191 + 11 + 7,
               mouseX,
               mouseY
            )) {
               FontManager.customFontRenderer27
                  .resolveIndex8(
                     "Save & Exit",
                     scaledRes.getScaledWidth() / 2 + 331 - 29.0F - 11.0F - FontManager.customFontRenderer27.getStringWidth("Save & Exit") - 4.0F,
                     scaledRes.getScaledHeight() / 2 - 191 + 11.5F,
                     1627389951
                  );
               GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
            }

            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/zerodeveloper-x.png"));
            net.minecraft.client.gui.Gui.processDouble10(
               scaledRes.getScaledWidth() / 2 + 331 - 29.0F - 11.0F,
               scaledRes.getScaledHeight() / 2 - 191 + 11,
               0.0,
               0.0,
               7.0,
               7.0,
               7.0,
               7.0
            );
         }

         if (this.guiZeroHelper == this.guiZeroEditorHelper.entries.get(0)) {
            float amountF6 = scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F;
            float amountF7 = scaledRes.getScaledHeight() / 2 - 191 + 45;
            float amountF8 = -15.0F;
            GuiZeroClientUtil guiZeroClientUtil6 = null;

            for (GuiZeroClientUtil guiZeroClientUtil7 : this.guiZeroHelperHandler.copyOnWriteArrayList) {
               if (guiZeroClientUtil7.expanded) {
                  FontManager.customFontRenderer26.resolveIndex8("ELSE", amountF6 + 2.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
                  amountF8 += 15.0F;
               }

               if (guiZeroClientUtil6 == null || !this.canAcceptGuiZeroClientUtil(guiZeroClientUtil7, guiZeroClientUtil6)) {
                  amountF8 += 15.0F;
                  if (this.guiZeroHelperUtil != null
                     && this.guiZeroHelperUtil instanceof GuiZeroGuiHelper
                     && mouseX >= amountF6 + 2.0F - 1.0F
                     && mouseY >= amountF7 + 2.0F + amountF8 - 1.0F
                     && mouseX <= amountF6 + 2.0F + 150.0F
                     && mouseY <= amountF7 + 2.0F + amountF8 + 13.0F) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF6 + 2.0F - 1.0F, amountF7 + 2.0F + amountF8 - 1.0F, amountF6 + 2.0F + 150.0F, amountF7 + 2.0F + amountF8 + 13.0F, -1862270977
                     );
                  }

                  float amountF9 = this.resolveAngle("IF  ");
                  String str = "";

                  for (GuiZeroMinecraftHelper guiZeroMinecraftHelper4 : guiZeroClientUtil7.copyOnWriteArrayList) {
                     if (guiZeroMinecraftHelper4 instanceof GuiZeroMovingHelper) {
                        GuiZeroMovingHelper guiZeroMovingHelper = (GuiZeroMovingHelper)guiZeroMinecraftHelper4;
                        String str2 = "\u00a7b" + guiZeroMovingHelper.tRUE + "\u00a7r  IS  ";
                        String str3 = (guiZeroMovingHelper.isActive() ? "\u00a7a" : "\u00a7c") + (guiZeroMovingHelper.isActive() ? "TRUE" : "FALSE");
                        String str4 = str2 + str3 + "\u00a7r  AND  ";
                        str = str + str4;
                        float amountF10 = amountF6 + 2.0F;
                        float amountF11 = amountF7 + 2.0F + amountF8 - 1.0F;
                        float amountF12 = amountF11 + 12.0F;
                        boolean enabled8 = this.checkFloat(
                           amountF10 + amountF9 + this.resolveAngle(str2),
                           amountF11,
                           amountF10 + amountF9 + this.resolveAngle(str2 + str3),
                           amountF12,
                           mouseX,
                           mouseY
                        );
                        if (enabled8) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF10 + amountF9 + this.resolveAngle(str2),
                              amountF11,
                              amountF10 + amountF9 + this.resolveAngle(str2 + str3),
                              amountF12,
                              -1862270977
                           );
                        }

                        amountF9 += this.resolveAngle(str4);
                     }

                     if (guiZeroMinecraftHelper4 instanceof GuiZeroGroundUtil) {
                        GuiZeroGroundUtil guiZeroGroundUtil = (GuiZeroGroundUtil)guiZeroMinecraftHelper4;
                        String str5 = "\u00a7b" + guiZeroGroundUtil.tRUE + "\u00a7r  IS  ";
                        String str6 = (guiZeroGroundUtil.isActive() ? "\u00a7a" : "\u00a7c") + (guiZeroGroundUtil.isActive() ? "TRUE" : "FALSE");
                        String str7 = str5 + str6 + "\u00a7r  AND  ";
                        str = str + str7;
                        float amountF13 = amountF6 + 2.0F;
                        float amountF14 = amountF7 + 2.0F + amountF8 - 1.0F;
                        float amountF15 = amountF14 + 12.0F;
                        boolean enabled9 = this.checkFloat(
                           amountF13 + amountF9 + this.resolveAngle(str5),
                           amountF14,
                           amountF13 + amountF9 + this.resolveAngle(str5 + str6),
                           amountF15,
                           mouseX,
                           mouseY
                        );
                        if (enabled9) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF13 + amountF9 + this.resolveAngle(str5),
                              amountF14,
                              amountF13 + amountF9 + this.resolveAngle(str5 + str6),
                              amountF15,
                              -1862270977
                           );
                        }

                        amountF9 += this.resolveAngle(str7);
                     }

                     if (guiZeroMinecraftHelper4 instanceof GuiZeroFallHelper) {
                        GuiZeroFallHelper guiZeroFallHelper = (GuiZeroFallHelper)guiZeroMinecraftHelper4;
                        String str8 = "\u00a7b" + guiZeroFallHelper.tRUE + "\u00a7r  IS  ";
                        String nameText = guiZeroFallHelper.shaderPackParserExt.nameText;
                        String str9 = (guiZeroFallHelper.getDistance() >= 0.0 ? "+" : "")
                           + String.valueOf(GuiZeroUtil.transformDistance(guiZeroFallHelper.getDistance(), 2));
                        String str10 = str8 + nameText + "  " + str9 + "\u00a7r  AND  ";
                        str = str + str10;
                        float amountF16 = amountF6 + 2.0F;
                        float amountF17 = amountF7 + 2.0F + amountF8 - 1.0F;
                        float amountF18 = amountF17 + 12.0F;
                        boolean enabled10 = this.checkFloat(
                           amountF16 + amountF9 + this.resolveAngle(str8),
                           amountF17,
                           amountF16 + amountF9 + this.resolveAngle(str8 + nameText),
                           amountF18,
                           mouseX,
                           mouseY
                        );
                        boolean enabled11 = this.checkFloat(
                           amountF16 + amountF9 + this.resolveAngle(str8 + nameText + "  "),
                           amountF17,
                           amountF16 + amountF9 + this.resolveAngle(str8 + nameText + "  " + str9),
                           amountF18,
                           mouseX,
                           mouseY
                        );
                        double amountD = (mouseY - this.shaderPackParserExt) / 10.0F;
                        if (this.guiZeroMinecraftHelper != null && this.guiZeroMinecraftHelper instanceof GuiZeroFallHelper) {
                           GuiZeroFallHelper guiZeroFallHelper2 = (GuiZeroFallHelper)this.guiZeroMinecraftHelper;
                           guiZeroFallHelper2.entries.set(this.guiZeroMapEntry.getKey(), this.valueRef - amountD);
                        }

                        if (enabled10) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF16 + amountF9 + this.resolveAngle(str8),
                              amountF17,
                              amountF16 + amountF9 + this.resolveAngle(str8 + nameText),
                              amountF18,
                              -1862270977
                           );
                        }

                        if (enabled11) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF16 + amountF9 + this.resolveAngle(str8 + nameText + "  "),
                              amountF17,
                              amountF16 + amountF9 + this.resolveAngle(str8 + nameText + "  " + str9),
                              amountF18,
                              -1862270977
                           );
                        }

                        amountF9 += this.resolveAngle(str10);
                     }

                     if (guiZeroMinecraftHelper4 instanceof GuiZeroMotionUtil) {
                        GuiZeroMotionUtil guiZeroMotionUtil = (GuiZeroMotionUtil)guiZeroMinecraftHelper4;
                        String str11 = "\u00a7b" + guiZeroMotionUtil.tRUE + "\u00a7r  IS  ";
                        String nameText2 = guiZeroMotionUtil.shaderPackParserExt.nameText;
                        String str12 = (guiZeroMotionUtil.getDistance() >= 0.0 ? "+" : "")
                           + String.valueOf(GuiZeroUtil.transformDistance(guiZeroMotionUtil.getDistance(), 2));
                        String str13 = str11 + nameText2 + "  " + str12 + "\u00a7r  AND  ";
                        str = str + str13;
                        float amountF19 = amountF6 + 2.0F;
                        float amountF20 = amountF7 + 2.0F + amountF8 - 1.0F;
                        float amountF21 = amountF20 + 12.0F;
                        boolean enabled12 = this.checkFloat(
                           amountF19 + amountF9 + this.resolveAngle(str11),
                           amountF20,
                           amountF19 + amountF9 + this.resolveAngle(str11 + nameText2),
                           amountF21,
                           mouseX,
                           mouseY
                        );
                        boolean enabled13 = this.checkFloat(
                           amountF19 + amountF9 + this.resolveAngle(str11 + nameText2 + "  "),
                           amountF20,
                           amountF19 + amountF9 + this.resolveAngle(str11 + nameText2 + "  " + str12),
                           amountF21,
                           mouseX,
                           mouseY
                        );
                        if (enabled12) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF19 + amountF9 + this.resolveAngle(str11),
                              amountF20,
                              amountF19 + amountF9 + this.resolveAngle(str11 + nameText2),
                              amountF21,
                              -1862270977
                           );
                        }

                        if (enabled13) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF19 + amountF9 + this.resolveAngle(str11 + nameText2 + "  "),
                              amountF20,
                              amountF19 + amountF9 + this.resolveAngle(str11 + nameText2 + "  " + str12),
                              amountF21,
                              -1862270977
                           );
                        }

                        amountF9 += this.resolveAngle(str13);
                     }

                     if (guiZeroMinecraftHelper4 instanceof GuiZeroTouchingHelper) {
                        GuiZeroTouchingHelper guiZeroTouchingHelper = (GuiZeroTouchingHelper)guiZeroMinecraftHelper4;
                        String str14 = "\u00a7b" + guiZeroTouchingHelper.tRUE + "\u00a7r  IS  ";
                        String str15 = (guiZeroTouchingHelper.isActive() ? "\u00a7a" : "\u00a7c") + (guiZeroTouchingHelper.isActive() ? "TRUE" : "FALSE");
                        String str16 = str14 + str15 + "\u00a7r  AND  ";
                        str = str + str16;
                        float amountF22 = amountF6 + 2.0F;
                        float amountF23 = amountF7 + 2.0F + amountF8 - 1.0F;
                        float amountF24 = amountF23 + 12.0F;
                        boolean enabled14 = this.checkFloat(
                           amountF22 + amountF9 + this.resolveAngle(str14),
                           amountF23,
                           amountF22 + amountF9 + this.resolveAngle(str14 + str15),
                           amountF24,
                           mouseX,
                           mouseY
                        );
                        if (enabled14) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF22 + amountF9 + this.resolveAngle(str14),
                              amountF23,
                              amountF22 + amountF9 + this.resolveAngle(str14 + str15),
                              amountF24,
                              -1862270977
                           );
                        }

                        amountF9 += this.resolveAngle(str16);
                     }

                     if (guiZeroMinecraftHelper4 instanceof GuiZeroSolidHelper) {
                        GuiZeroSolidHelper guiZeroSolidHelper = (GuiZeroSolidHelper)guiZeroMinecraftHelper4;
                        String str17 = "\u00a7b" + guiZeroSolidHelper.tRUE + "\u00a7r  IS  ";
                        String str18 = (guiZeroSolidHelper.isActive() ? "\u00a7a" : "\u00a7c") + (guiZeroSolidHelper.isActive() ? "TRUE" : "FALSE");
                        String str19 = str17 + str18 + "\u00a7r  AND  ";
                        str = str + str19;
                        float amountF25 = amountF6 + 2.0F;
                        float amountF26 = amountF7 + 2.0F + amountF8 - 1.0F;
                        float amountF27 = amountF26 + 12.0F;
                        boolean enabled15 = this.checkFloat(
                           amountF25 + amountF9 + this.resolveAngle(str17),
                           amountF26,
                           amountF25 + amountF9 + this.resolveAngle(str17 + str18),
                           amountF27,
                           mouseX,
                           mouseY
                        );
                        if (enabled15) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF25 + amountF9 + this.resolveAngle(str17),
                              amountF26,
                              amountF25 + amountF9 + this.resolveAngle(str17 + str18),
                              amountF27,
                              -1862270977
                           );
                        }

                        amountF9 += this.resolveAngle(str19);
                     }

                     if (guiZeroMinecraftHelper4 instanceof GuiZeroBlockingHelper) {
                        GuiZeroBlockingHelper guiZeroBlockingHelper = (GuiZeroBlockingHelper)guiZeroMinecraftHelper4;
                        String str20 = "\u00a7b" + guiZeroBlockingHelper.tRUE + "\u00a7r  IS  ";
                        String str21 = (guiZeroBlockingHelper.isActive() ? "\u00a7a" : "\u00a7c") + (guiZeroBlockingHelper.isActive() ? "TRUE" : "FALSE");
                        String str22 = str20 + str21 + "\u00a7r  AND  ";
                        str = str + str22;
                        float amountF28 = amountF6 + 2.0F;
                        float amountF29 = amountF7 + 2.0F + amountF8 - 1.0F;
                        float amountF30 = amountF29 + 12.0F;
                        boolean enabled16 = this.checkFloat(
                           amountF28 + amountF9 + this.resolveAngle(str20),
                           amountF29,
                           amountF28 + amountF9 + this.resolveAngle(str20 + str21),
                           amountF30,
                           mouseX,
                           mouseY
                        );
                        if (enabled16) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF28 + amountF9 + this.resolveAngle(str20),
                              amountF29,
                              amountF28 + amountF9 + this.resolveAngle(str20 + str21),
                              amountF30,
                              -1862270977
                           );
                        }

                        amountF9 += this.resolveAngle(str22);
                     }

                     if (guiZeroMinecraftHelper4 instanceof GuiZeroEatingHelper) {
                        GuiZeroEatingHelper guiZeroEatingHelper = (GuiZeroEatingHelper)guiZeroMinecraftHelper4;
                        String str23 = "\u00a7b" + guiZeroEatingHelper.tRUE + "\u00a7r  IS  ";
                        String str24 = (guiZeroEatingHelper.isActive() ? "\u00a7a" : "\u00a7c") + (guiZeroEatingHelper.isActive() ? "TRUE" : "FALSE");
                        String str25 = str23 + str24 + "\u00a7r  AND  ";
                        str = str + str25;
                        float amountF31 = amountF6 + 2.0F;
                        float amountF32 = amountF7 + 2.0F + amountF8 - 1.0F;
                        float amountF33 = amountF32 + 12.0F;
                        boolean enabled17 = this.checkFloat(
                           amountF31 + amountF9 + this.resolveAngle(str23),
                           amountF32,
                           amountF31 + amountF9 + this.resolveAngle(str23 + str24),
                           amountF33,
                           mouseX,
                           mouseY
                        );
                        if (enabled17) {
                           net.minecraft.client.gui.Gui.processDouble9(
                              amountF31 + amountF9 + this.resolveAngle(str23),
                              amountF32,
                              amountF31 + amountF9 + this.resolveAngle(str23 + str24),
                              amountF33,
                              -1862270977
                           );
                        }

                        amountF9 += this.resolveAngle(str25);
                     }
                  }

                  FontManager.customFontRenderer26
                     .resolveIndex8(
                        "IF"
                           + (guiZeroClientUtil7.copyOnWriteArrayList.get(0).tRUE == "TRUE" ? "  \u00a7aTRUE" : "  ")
                           + (!str.isEmpty() ? str.substring(0, str.length() - 7) : ""),
                        amountF6 + 2.0F,
                        amountF7 + 2.0F + amountF8,
                        -1
                     );
               }

               String str26 = "";
               if (guiZeroClientUtil7 instanceof VertexFormatElementExt) {
                  VertexFormatElementExt vertexFormatElementExt = (VertexFormatElementExt)guiZeroClientUtil7;
                  String str27 = "SET \u00a7b" + guiZeroClientUtil7.labelText + "\u00a7r  X ";
                  String str28 = (vertexFormatElementExt.getDistance() >= 0.0 ? "+" : "")
                     + String.valueOf(GuiZeroUtil.transformDistance(vertexFormatElementExt.getDistance(), 4));
                  String str29 = (vertexFormatElementExt.getDistance2() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(vertexFormatElementExt.getDistance2(), 16));
                  String str30 = (vertexFormatElementExt.getDistance3() >= 0.0 ? "+" : "")
                     + String.valueOf(GuiZeroUtil.transformDistance(vertexFormatElementExt.getDistance3(), 4));
                  str26 = str27 + str28 + " Y " + str29 + " Z " + str30;
                  float amountF34 = amountF6 + 16.0F + 2.0F;
                  float amountF35 = amountF7 + 2.0F + amountF8 + 16.0F - 1.0F;
                  float amountF36 = amountF35 + 12.0F;
                  boolean enabled18 = this.checkFloat(
                     amountF34 + this.resolveAngle(str27),
                     amountF35,
                     amountF34 + this.resolveAngle(str27 + str28),
                     amountF36,
                     mouseX,
                     mouseY
                  );
                  boolean enabled19 = this.checkFloat(
                     amountF34 + this.resolveAngle(str27 + str28 + " Y "),
                     amountF35,
                     amountF34 + this.resolveAngle(str27 + str28 + " Y " + str29),
                     amountF36,
                     mouseX,
                     mouseY
                  );
                  boolean enabled20 = this.checkFloat(
                     amountF34 + this.resolveAngle(str27 + str28 + " Y " + str29 + " Z "),
                     amountF35,
                     amountF34 + this.resolveAngle(str27 + str28 + " Y " + str29 + " Z " + str30),
                     amountF36,
                     mouseX,
                     mouseY
                  );
                  double amountD2 = this.valueRef == null
                     ? (mouseY - this.shaderPackParserExt) / 50.0F
                     : (mouseY - this.shaderPackParserExt) / 200.0F
                        * Math.abs(this.valueRef - (mouseY - this.shaderPackParserExt) / 200.0F);
                  if (this.guiZeroClientUtil != null && this.guiZeroClientUtil instanceof VertexFormatElementExt) {
                     VertexFormatElementExt vertexFormatElementExt2 = (VertexFormatElementExt)this.guiZeroClientUtil;
                     if (this.guiZeroClientUtil2 == null || this.guiZeroClientUtil2.isEmpty()) {
                        vertexFormatElementExt2.entries.set(this.guiZeroMapEntry.getKey(), this.valueRef - amountD2);
                     }
                  }

                  if (enabled18) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF34 + this.resolveAngle(str27),
                        amountF35,
                        amountF34 + this.resolveAngle(str27 + str28),
                        amountF36,
                        -1862270977
                     );
                  }

                  if (enabled19) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF34 + this.resolveAngle(str27 + str28 + " Y "),
                        amountF35,
                        amountF34 + this.resolveAngle(str27 + str28 + " Y " + str29),
                        amountF36,
                        -1862270977
                     );
                  }

                  if (enabled20) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF34 + this.resolveAngle(str27 + str28 + " Y " + str29 + " Z "),
                        amountF35,
                        amountF34 + this.resolveAngle(str27 + str28 + " Y " + str29 + " Z " + str30),
                        amountF36,
                        -1862270977
                     );
                  }

                  FontManager.customFontRenderer26.resolveIndex8(str26, amountF6 + 2.0F + 16.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
               }

               if (guiZeroClientUtil7 instanceof GuiZeroMotionHelper) {
                  GuiZeroMotionHelper guiZeroMotionHelper = (GuiZeroMotionHelper)guiZeroClientUtil7;
                  String str31 = "SET \u00a7b" + guiZeroClientUtil7.labelText + "\u00a7r  X ";
                  String str32 = (guiZeroMotionHelper.getDistance3() >= 0.0 ? "+" : "")
                     + String.valueOf(GuiZeroUtil.transformDistance(guiZeroMotionHelper.getDistance3(), 2));
                  String str33 = (guiZeroMotionHelper.getDistance() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(guiZeroMotionHelper.getDistance(), 2));
                  String str34 = (guiZeroMotionHelper.getDistance2() >= 0.0 ? "+" : "")
                     + String.valueOf(GuiZeroUtil.transformDistance(guiZeroMotionHelper.getDistance2(), 2));
                  str26 = str31 + str32 + " Y " + str33 + " Z " + str34;
                  float amountF37 = amountF6 + 16.0F + 2.0F;
                  float amountF38 = amountF7 + 2.0F + amountF8 + 16.0F - 1.0F;
                  float amountF39 = amountF38 + 12.0F;
                  boolean enabled21 = this.checkFloat(
                     amountF37 + this.resolveAngle(str31),
                     amountF38,
                     amountF37 + this.resolveAngle(str31 + str32),
                     amountF39,
                     mouseX,
                     mouseY
                  );
                  boolean enabled22 = this.checkFloat(
                     amountF37 + this.resolveAngle(str31 + str32 + " Y "),
                     amountF38,
                     amountF37 + this.resolveAngle(str31 + str32 + " Y " + str33),
                     amountF39,
                     mouseX,
                     mouseY
                  );
                  boolean enabled23 = this.checkFloat(
                     amountF37 + this.resolveAngle(str31 + str32 + " Y " + str33 + " Z "),
                     amountF38,
                     amountF37 + this.resolveAngle(str31 + str32 + " Y " + str33 + " Z " + str34),
                     amountF39,
                     mouseX,
                     mouseY
                  );
                  double amountD3 = (mouseY - this.shaderPackParserExt) / 50.0F;
                  if (this.guiZeroClientUtil != null && this.guiZeroClientUtil instanceof GuiZeroMotionHelper) {
                     GuiZeroMotionHelper guiZeroMotionHelper2 = (GuiZeroMotionHelper)this.guiZeroClientUtil;
                     guiZeroMotionHelper2.entries.set(this.guiZeroMapEntry.getKey(), this.valueRef - amountD3);
                  }

                  if (enabled21) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF37 + this.resolveAngle(str31),
                        amountF38,
                        amountF37 + this.resolveAngle(str31 + str32),
                        amountF39,
                        -1862270977
                     );
                  }

                  if (enabled22) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF37 + this.resolveAngle(str31 + str32 + " Y "),
                        amountF38,
                        amountF37 + this.resolveAngle(str31 + str32 + " Y " + str33),
                        amountF39,
                        -1862270977
                     );
                  }

                  if (enabled23) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF37 + this.resolveAngle(str31 + str32 + " Y " + str33 + " Z "),
                        amountF38,
                        amountF37 + this.resolveAngle(str31 + str32 + " Y " + str33 + " Z " + str34),
                        amountF39,
                        -1862270977
                     );
                  }

                  FontManager.customFontRenderer26.resolveIndex8(str26, amountF6 + 2.0F + 16.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
               }

               if (guiZeroClientUtil7 instanceof GuiZeroJumpUtil) {
                  str26 = "DO  \u00a7b" + guiZeroClientUtil7.labelText;
                  FontManager.customFontRenderer26.resolveIndex8(str26, amountF6 + 2.0F + 16.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
               }

               if (guiZeroClientUtil7 instanceof GuiZeroKeybindHelper) {
                  GuiZeroKeybindHelper guiZeroKeybindHelper = (GuiZeroKeybindHelper)guiZeroClientUtil7;
                  String str35 = "SET \u00a7b" + guiZeroClientUtil7.labelText + "\u00a7r  ";
                  String str36 = guiZeroKeybindHelper.isActive() ? "PRESS" : "RELEASE";
                  String str37 = String.valueOf(guiZeroKeybindHelper.getString());
                  str26 = str35 + str36 + "  " + str37;
                  float amountF40 = amountF6 + 16.0F + 2.0F;
                  float amountF41 = amountF7 + 2.0F + amountF8 + 16.0F - 1.0F;
                  float amountF42 = amountF41 + 12.0F;
                  boolean enabled24 = this.checkFloat(
                     amountF40 + this.resolveAngle(str35),
                     amountF41,
                     amountF40 + this.resolveAngle(str35 + str36),
                     amountF42,
                     mouseX,
                     mouseY
                  );
                  boolean enabled25 = this.checkFloat(
                     amountF40 + this.resolveAngle(str35 + str36 + "  "),
                     amountF41,
                     amountF40 + this.resolveAngle(str35 + str36 + "  " + str37),
                     amountF42,
                     mouseX,
                     mouseY
                  );
                  double amountD4 = (mouseY - this.shaderPackParserExt) / 10.0F;
                  if (this.guiZeroClientUtil != null && this.guiZeroClientUtil instanceof GuiZeroKeybindHelper) {
                     GuiZeroKeybindHelper guiZeroKeybindHelper2 = (GuiZeroKeybindHelper)this.guiZeroClientUtil;
                     guiZeroKeybindHelper2.entries.set(this.guiZeroMapEntry.getKey(), this.valueRef - amountD4);
                  }

                  if (enabled24) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF40 + this.resolveAngle(str35),
                        amountF41,
                        amountF40 + this.resolveAngle(str35 + str36),
                        amountF42,
                        -1862270977
                     );
                  }

                  if (enabled25) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF40 + this.resolveAngle(str35 + str36 + "  "),
                        amountF41,
                        amountF40 + this.resolveAngle(str35 + str36 + "  " + str37),
                        amountF42,
                        -1862270977
                     );
                  }

                  FontManager.customFontRenderer26.resolveIndex8(str26, amountF6 + 2.0F + 16.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
               }

               if (guiZeroClientUtil7 instanceof GuiZeroSpeedHelper) {
                  GuiZeroSpeedHelper guiZeroSpeedHelper = (GuiZeroSpeedHelper)guiZeroClientUtil7;
                  String str38 = "SET \u00a7b" + guiZeroClientUtil7.labelText + "\u00a7r  " + "TO  ";
                  String str39 = (guiZeroSpeedHelper.getDistance() >= 0.0 ? "+" : "")
                     + String.valueOf(GuiZeroUtil.transformDistance(guiZeroSpeedHelper.getDistance(), 2));
                  str26 = str38 + str39;
                  float amountF43 = amountF6 + 16.0F + 2.0F;
                  float amountF44 = amountF7 + 2.0F + amountF8 + 16.0F - 1.0F;
                  float amountF45 = amountF44 + 12.0F;
                  boolean enabled26 = this.checkFloat(
                     amountF43 + this.resolveAngle(str38),
                     amountF44,
                     amountF43 + this.resolveAngle(str38 + str39),
                     amountF45,
                     mouseX,
                     mouseY
                  );
                  double amountD5 = (mouseY - this.shaderPackParserExt) / 50.0F;
                  if (this.guiZeroClientUtil != null && this.guiZeroClientUtil instanceof GuiZeroSpeedHelper) {
                     GuiZeroSpeedHelper guiZeroSpeedHelper2 = (GuiZeroSpeedHelper)this.guiZeroClientUtil;
                     guiZeroSpeedHelper2.entries.set(this.guiZeroMapEntry.getKey(), this.valueRef - amountD5);
                  }

                  if (enabled26) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF43 + this.resolveAngle(str38),
                        amountF44,
                        amountF43 + this.resolveAngle(str38 + str39),
                        amountF45,
                        -1862270977
                     );
                  }

                  FontManager.customFontRenderer26.resolveIndex8(str26, amountF6 + 2.0F + 16.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
               }

               if (guiZeroClientUtil7 instanceof EntityExt) {
                  EntityExt entityExt = (EntityExt)guiZeroClientUtil7;
                  String str40 = "SET \u00a7b" + guiZeroClientUtil7.labelText + "\u00a7r  YAW ";
                  String str41 = (entityExt.getDistance() >= 0.0 ? "+" : "")
                     + String.valueOf(GuiZeroUtil.transformDistance(entityExt.getDistance(), 2));
                  String str42 = (entityExt.getDistance2() >= 0.0 ? "+" : "") + String.valueOf(GuiZeroUtil.transformDistance(entityExt.getDistance2(), 2));
                  str26 = str40 + str41 + " PITCH " + str42;
                  float amountF46 = amountF6 + 16.0F + 2.0F;
                  float amountF47 = amountF7 + 2.0F + amountF8 + 16.0F - 1.0F;
                  float amountF48 = amountF47 + 12.0F;
                  boolean enabled27 = this.checkFloat(
                     amountF46 + this.resolveAngle(str40),
                     amountF47,
                     amountF46 + this.resolveAngle(str40 + str41),
                     amountF48,
                     mouseX,
                     mouseY
                  );
                  boolean enabled28 = this.checkFloat(
                     amountF46 + this.resolveAngle(str40 + str41 + " PITCH "),
                     amountF47,
                     amountF46 + this.resolveAngle(str40 + str41 + " PITCH " + str42),
                     amountF48,
                     mouseX,
                     mouseY
                  );
                  double amountD6 = (mouseY - this.shaderPackParserExt) / 5.0F;
                  if (this.guiZeroClientUtil != null && this.guiZeroClientUtil instanceof EntityExt) {
                     EntityExt entityExt2 = (EntityExt)this.guiZeroClientUtil;
                     entityExt2.entries.set(this.guiZeroMapEntry.getKey(), this.valueRef - amountD6);
                  }

                  if (enabled27) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF46 + this.resolveAngle(str40),
                        amountF47,
                        amountF46 + this.resolveAngle(str40 + str41),
                        amountF48,
                        -1862270977
                     );
                  }

                  if (enabled28) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF46 + this.resolveAngle(str40 + str41 + " PITCH "),
                        amountF47,
                        amountF46 + this.resolveAngle(str40 + str41 + " PITCH " + str42),
                        amountF48,
                        -1862270977
                     );
                  }

                  FontManager.customFontRenderer26.resolveIndex8(str26, amountF6 + 2.0F + 16.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
               }

               if (guiZeroClientUtil7 instanceof GuiZeroGroundHelper) {
                  GuiZeroGroundHelper guiZeroGroundHelper = (GuiZeroGroundHelper)guiZeroClientUtil7;
                  String str43 = "SET \u00a7b" + guiZeroClientUtil7.labelText + "\u00a7r  TO ";
                  String str44 = guiZeroGroundHelper.isActive() ? "TRUE" : "FALSE";
                  str26 = str43 + str44;
                  float amountF49 = amountF6 + 16.0F + 2.0F;
                  float amountF50 = amountF7 + 2.0F + amountF8 + 16.0F - 1.0F;
                  float amountF51 = amountF50 + 12.0F;
                  boolean enabled29 = this.checkFloat(
                     amountF49 + this.resolveAngle(str43),
                     amountF50,
                     amountF49 + this.resolveAngle(str43 + str44),
                     amountF51,
                     mouseX,
                     mouseY
                  );
                  if (enabled29) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF49 + this.resolveAngle(str43),
                        amountF50,
                        amountF49 + this.resolveAngle(str43 + str44),
                        amountF51,
                        -1862270977
                     );
                  }

                  FontManager.customFontRenderer26.resolveIndex8(str26, amountF6 + 2.0F + 16.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
               }

               if (guiZeroClientUtil7 instanceof GuiZeroTimerHelper) {
                  GuiZeroTimerHelper guiZeroTimerHelper = (GuiZeroTimerHelper)guiZeroClientUtil7;
                  String str45 = "SET \u00a7b" + guiZeroClientUtil7.labelText + "\u00a7r  " + "TO  ";
                  String str46 = (guiZeroTimerHelper.getDistance() >= 0.0 ? "+" : "")
                     + String.valueOf(GuiZeroUtil.transformDistance(guiZeroTimerHelper.getDistance(), 2));
                  str26 = str45 + str46;
                  float amountF52 = amountF6 + 16.0F + 2.0F;
                  float amountF53 = amountF7 + 2.0F + amountF8 + 16.0F - 1.0F;
                  float amountF54 = amountF53 + 12.0F;
                  boolean enabled30 = this.checkFloat(
                     amountF52 + this.resolveAngle(str45),
                     amountF53,
                     amountF52 + this.resolveAngle(str45 + str46),
                     amountF54,
                     mouseX,
                     mouseY
                  );
                  double amountD7 = (mouseY - this.shaderPackParserExt) / 50.0F;
                  if (this.guiZeroClientUtil != null && this.guiZeroClientUtil instanceof GuiZeroTimerHelper) {
                     GuiZeroTimerHelper guiZeroTimerHelper2 = (GuiZeroTimerHelper)this.guiZeroClientUtil;
                     guiZeroTimerHelper2.entries.set(this.guiZeroMapEntry.getKey(), this.valueRef - amountD7);
                  }

                  if (enabled30) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF52 + this.resolveAngle(str45),
                        amountF53,
                        amountF52 + this.resolveAngle(str45 + str46),
                        amountF54,
                        -1862270977
                     );
                  }

                  FontManager.customFontRenderer26.resolveIndex8(str26, amountF6 + 2.0F + 16.0F, amountF7 + 2.0F + amountF8 + 16.0F, -1);
               }

               if (mouseX >= amountF6 + 2.0F + 16.0F
                  && mouseY >= amountF7 + 2.0F + amountF8 + 16.0F
                  && mouseX
                     <= amountF6
                        + 2.0F
                        + 16.0F
                        + FontManager.customFontRenderer26.getStringWidth(str26)
                        + 16.0F
                        + FontManager.customFontRenderer14.resolveIndex4("Remove")
                  && mouseY <= amountF7 + 2.0F + amountF8 + 16.0F + 14.0F) {
                  net.minecraft.client.gui.Gui.processDouble9(
                     amountF6 + 8.0F + 16.0F + FontManager.customFontRenderer26.getStringWidth(str26),
                     amountF7 + 2.0F + amountF8 + 20.0F,
                     amountF6 + 8.0F + 16.0F + FontManager.customFontRenderer26.getStringWidth(str26) + 8.0F,
                     amountF7 + 2.0F + amountF8 + 20.0F + 2.0F,
                     -40864
                  );
                  FontManager.customFontRenderer14
                     .resolveIndex10(
                        "Remove",
                        amountF6 + 8.0F + 16.0F + FontManager.customFontRenderer26.getStringWidth(str26) + 8.0F + 4.0F,
                        amountF7 + 2.0F + amountF8 + 21.0F - FontManager.customFontRenderer14.getHeight() / 2,
                        -40864
                     );
               }

               amountF8 += 15.0F;
               guiZeroClientUtil6 = guiZeroClientUtil7;
            }

            if (this.guiZeroHelperUtil != null) {
               if (!(this.guiZeroHelperUtil instanceof GuiZeroGuiHelper)) {
                  amountF8 += 15.0F;
                  if (mouseX >= amountF6 + 16.0F && mouseX <= amountF6 + 300.0F) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF6 + 16.0F, amountF7 + amountF8 + 3.0F, amountF6 + 16.0F + 200.0F, amountF7 + amountF8 + 14.5F - 10.0F, -1862270977
                     );
                  } else if (mouseX >= amountF6 - 30.0F && mouseY <= amountF7 + amountF8 + 14.5F + 26.0F) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF6 + 34.0F, amountF7 + amountF8 + 11.0F, amountF6 + 16.0F + 200.0F, amountF7 + amountF8 + 14.5F - 2.0F, -1862270977
                     );
                     FontManager.customFontRenderer26.resolveIndex8("ELSE", amountF6 + 2.0F, amountF7 + 3.0F + amountF8, -1);
                  } else if (mouseX >= amountF6 - 30.0F) {
                     net.minecraft.client.gui.Gui.processDouble9(
                        amountF6, amountF7 + amountF8 + 19.0F, amountF6 + 16.0F + 200.0F, amountF7 + amountF8 + 14.5F - 4.0F + 10.0F, -1862270977
                     );
                  }
               }

               FontManager.customFontRenderer26
                  .resolveIndex8(
                     this.guiZeroHelperUtil.getLabelText2(),
                     mouseX - FontManager.customFontRenderer26.getStringWidth(this.guiZeroHelperUtil.getLabelText2()) / 2.0F,
                     mouseY - 4,
                     -1
                  );
            }
         }

         if (this.guiZeroHelper == this.guiZeroEditorHelper.entries.get(1)) {
            int value3 = 0;

            for (GuiZeroGuiUtil guiZeroGuiUtil : this.guiZeroVertexFormat.entries) {
               boolean condition2 = mouseX >= scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F
                  && mouseY >= scaledRes.getScaledHeight() / 2 - 191 + 33 * value3 + 45
                  && mouseX <= scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F + 400.0F
                  && mouseY <= scaledRes.getScaledHeight() / 2 - 191 + 30 + 33 * value3 - 0.5F + 45.0F;
               CustomFontRenderer font3 = FontManager.customFontRenderer26;
               String labelText2 = guiZeroGuiUtil.getLabelText2();
               float amountF55 = scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F;
               float amountF56 = scaledRes.getScaledHeight() / 2 - 191 + 45 + 33 * value3;
               float amountF57 = amountF55;
               String str47 = labelText2;
               CustomFontRenderer font4 = font3;
               CustomFontRenderer font5;
               float amountF58;
               int value4;
               if (condition2) {
                  font5 = font4;
                  labelText2 = str47;
                  amountF55 = amountF57;
                  amountF58 = amountF56;
                  value4 = -1862270977;
               } else {
                  font5 = font4;
                  labelText2 = str47;
                  amountF55 = amountF57;
                  amountF58 = amountF56;
                  value4 = -1;
               }

               font5.resolveIndex8(labelText2, amountF55, amountF58, value4);
               CustomFontRenderer font6 = FontManager.customFontRenderer14;
               labelText2 = guiZeroGuiUtil.getLabelText();
               amountF55 = scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F;
               float amountF59 = scaledRes.getScaledHeight() / 2 - 191 + 45 + 9.5F + 6.5F + 33 * value3;
               float amountF60 = amountF55;
               String str48 = labelText2;
               CustomFontRenderer font7 = font6;
               CustomFontRenderer font8;
               if (condition2) {
                  font8 = font7;
                  labelText2 = str48;
                  amountF55 = amountF60;
                  amountF58 = amountF59;
                  value4 = -1864705061;
               } else {
                  font8 = font7;
                  labelText2 = str48;
                  amountF55 = amountF60;
                  amountF58 = amountF59;
                  value4 = -2434085;
               }

               font8.resolveIndex8(labelText2, amountF55, amountF58, value4);
               value3++;
            }
         }

         if (this.guiZeroHelper == this.guiZeroEditorHelper.entries.get(3)) {
            int value5 = 0;

            for (GuiZeroGuiHelper guiZeroGuiHelper : this.guiZeroGroundEntry.entries) {
               boolean condition3 = mouseX >= scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F
                  && mouseY >= scaledRes.getScaledHeight() / 2 - 191 + 33 * value5 + 45
                  && mouseX <= scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F + 400.0F
                  && mouseY <= scaledRes.getScaledHeight() / 2 - 191 + 30 + 33 * value5 - 0.5F + 45.0F;
               CustomFontRenderer font9 = FontManager.customFontRenderer26;
               String labelText3 = guiZeroGuiHelper.getLabelText2();
               float amountF61 = scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F;
               float amountF62 = scaledRes.getScaledHeight() / 2 - 191 + 45 + 33 * value5;
               float amountF63 = amountF61;
               String str49 = labelText3;
               CustomFontRenderer font10 = font9;
               CustomFontRenderer font11;
               float amountF64;
               int value6;
               if (condition3) {
                  font11 = font10;
                  labelText3 = str49;
                  amountF61 = amountF63;
                  amountF64 = amountF62;
                  value6 = -1862270977;
               } else {
                  font11 = font10;
                  labelText3 = str49;
                  amountF61 = amountF63;
                  amountF64 = amountF62;
                  value6 = -1;
               }

               font11.resolveIndex8(labelText3, amountF61, amountF64, value6);
               CustomFontRenderer font12 = FontManager.customFontRenderer14;
               labelText3 = guiZeroGuiHelper.getLabelText();
               amountF61 = scaledRes.getScaledWidth() / 2 - 331 + 150 + 45.5F;
               float amountF65 = scaledRes.getScaledHeight() / 2 - 191 + 45 + 9.5F + 6.5F + 33 * value5;
               float amountF66 = amountF61;
               String str50 = labelText3;
               CustomFontRenderer font13 = font12;
               CustomFontRenderer font14;
               if (condition3) {
                  font14 = font13;
                  labelText3 = str50;
                  amountF61 = amountF66;
                  amountF64 = amountF65;
                  value6 = -1864705061;
               } else {
                  font14 = font13;
                  labelText3 = str50;
                  amountF61 = amountF66;
                  amountF64 = amountF65;
                  value6 = -2434085;
               }

               font14.resolveIndex8(labelText3, amountF61, amountF64, value6);
               value5++;
            }
         }
      }

      GuiZeroCustomUtil.renderGuiScreen(this, 1.0F);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public boolean checkFloat(float amountF, float amountF2, float amountF3, float amountF4, int value, int value2) {
      return value >= amountF && value2 >= amountF2 && value <= amountF3 && value2 <= amountF4;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      if (keyCode == 1) {
         this.mc.displayGuiScreen(this.guiScreen);
      }

      if (this.guiZeroClientUtil != null && this.guiZeroClientUtil instanceof VertexFormatElementExt) {
         VertexFormatElementExt vertexFormatElementExt3 = (VertexFormatElementExt)this.guiZeroClientUtil;
         this.guiZeroClientUtil2 = this.guiZeroClientUtil2 + typedChar;
         if (canAcceptString(this.guiZeroClientUtil2)) {
            vertexFormatElementExt3.entries.set(this.guiZeroMapEntry.getKey(), Double.valueOf(this.guiZeroClientUtil2));
         }
      }
   }
}
