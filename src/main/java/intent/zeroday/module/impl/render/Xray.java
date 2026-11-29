package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.KillAuraChestESP;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;

public final class Xray extends Module {
   public transient NumberSetting horizontalRangeSetting;
   public transient ModeSetting cavesSetting;
   public transient BooleanSetting blocksSetting;
   public transient TimerUtil timerUtil;
   public transient BooleanSetting cratesSetting;
   public transient CopyOnWriteArrayList<Xray$BlockPosEntry> copyOnWriteArrayList;
   public transient Thread threadRef;
   public transient NumberSetting verticalRangeSetting;
   public transient BooleanSetting coresSetting;
   public static boolean hasGameSettings = false;
   public static java.util.ArrayList<Block> entries = new java.util.ArrayList<>();
   public transient CopyOnWriteArrayList<Xray$BlockPosEntry> copyOnWriteArrayList2;
   public transient volatile boolean active;

   private Boolean getBoolean() {
      return this.cavesSetting.is("ESP");
   }

   static final Minecraft getMc() {
      return mc;
   }

   @Override
   public void updateState() {
      if (this.isEnabled()) {
         this.setDisplayName("Xray \u00a77" + this.cavesSetting.getMode());
      }
   }

   @Override
   public void onDisable() {
      
      mc.renderGlobal.loadRenderers();
      mc.gameSettings.ambientOcclusion = 1;
      hasGameSettings = false;
   }

   public Xray() {
      super("Xray", "Only render valuable blocks.", 0, -597760, Category.RENDER);
      
      
      
      this.cavesSetting = new ModeSetting("Mode", this, "Xray", "ESP", "Caves");
      this.coresSetting = new BooleanSetting("Cores", true, this, this::getBoolean2);
      this.blocksSetting = new BooleanSetting("Blocks", true, this, this::getBoolean);
      this.cratesSetting = new BooleanSetting("Crates", true, this, this::getBoolean3);
      this.timerUtil = new TimerUtil();
      this.copyOnWriteArrayList = new CopyOnWriteArrayList<>();
      this.copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
      this.horizontalRangeSetting = new NumberSetting("Horizontal Range", 50.0, 1.0, 200.0, 1.0, this);
      this.verticalRangeSetting = new NumberSetting("Vertical Range", 50.0, 1.0, 255.0, 1.0, this);
      this.updateModuleStateTypeArray(Module$StateType.NCP, Module$StateType.AAC, Module$StateType.GWEN, Module$StateType.CUBECRAFT);
      this.updateState13();
   }

   private Boolean getBoolean2() {
      return this.cavesSetting.is("ESP");
   }

   private Boolean getBoolean3() {
      return this.cavesSetting.is("ESP");
   }

   @Override
   public void renderOverlay() {
      
      
      if (this.isEnabled()) {
         if (this.cavesSetting.getMode().equals("ESP")) {
            synchronized (this.copyOnWriteArrayList) {
               for (Object target : this.copyOnWriteArrayList) {
                  try {
                     ;
                  } catch (RuntimeException runtimeException) {
                     throw runtimeException;
                  }

                  Xray$BlockPosEntry blockPosEntry = (Xray$BlockPosEntry)target;
                  KillAuraChestESP.renderBlockPos2(blockPosEntry.blockPos, blockPosEntry.stateType);
               }
            }

            if ((this.threadRef == null || !this.threadRef.isAlive()) && this.timerUtil.hasTimeElapsed(2000L, true)) {
               try {
                  (this.threadRef = new Thread(new Xray$1(this))).start();
               } catch (RuntimeException runtimeException2) {
               }
            }

            if (!this.threadRef.isAlive()) {
               this.copyOnWriteArrayList = this.copyOnWriteArrayList2;
            }
         }
      }
   }

   @Override
   public void onEnable() {
      
      if (this.cavesSetting.getMode().equals("Xray")) {
         mc.renderGlobal.loadRenderers();
         mc.gameSettings.ambientOcclusion = 0;
      } else {
         mc.gameSettings.ambientOcclusion = 1;
      }

      hasGameSettings = true;
   }
}
