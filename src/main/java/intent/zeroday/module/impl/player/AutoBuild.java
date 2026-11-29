package intent.zeroday.module.impl.player;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.util.Vec3i;
import java.util.ArrayList;
import net.minecraft.init.Blocks;
import java.util.Comparator;
import java.util.Collections;
import net.minecraft.client.gui.GuiScreen;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.ActionSetting;
import intent.zeroday.setting.impl.ToggleableNumberSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.screen.GuiAutoBuildEditor;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.KillAuraChestESP;
import intent.zeroday.util.module.BedNukerBlockPos;
import intent.zeroday.util.ChestStealEntityHelper;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import java.awt.Color;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;

public final class AutoBuild extends Module {
   public transient NumberSetting distanceSetting;
   public transient float factor;
   transient int count;
   transient int intValueArray22;
   public transient int posZ;
   public static boolean hasIntValueArray2 = false;
   transient TimerUtil automaticallyconstructs3DmodelsTimerUtil;
   public transient NumberSetting msSetting;
   transient List<BlockPos> intValueArray3;
   public transient ToggleableNumberSetting motionSetting;
   public transient NumberSetting msSetting2;
   transient List<BlockPos> entries;
   public transient int[][] intValueArray;
   public transient double empty;
   transient int motionSetting2;
   public transient float factor2;
   transient List<BlockPos> intValueArray23;
   public transient int[][] intValueArray2;
   public transient ActionSetting editBlueprintSetting;
   public transient String targetYaw;
   transient Vec3 vec3;

   @Override
   public void renderOverlay() {
      
      
      
      
      
      if (this.isEnabled()) {
         if (this.intValueArray != null && this.intValueArray2 != null && !(mc.currentScreen instanceof GuiAutoBuildEditor)) {
            int value = (int)this.distanceSetting.getValue();
            double posX = mc.thePlayer.posX;
            double posY = mc.thePlayer.posY;
            double posZ = mc.thePlayer.posZ;
            double amountD = this.transformDistance(mc.thePlayer.rotationYaw, (-180.0), 180.0);
            double amountD2 = mc.thePlayer.lastTickPosX + (mc.thePlayer.posX - mc.thePlayer.lastTickPosX) * mc.timer.renderPartialTicks;
            double amountD3 = mc.thePlayer.lastTickPosY + (mc.thePlayer.posY - mc.thePlayer.lastTickPosY) * mc.timer.renderPartialTicks;
            double amountD4 = mc.thePlayer.lastTickPosZ + (mc.thePlayer.posZ - mc.thePlayer.lastTickPosZ) * mc.timer.renderPartialTicks;
            String str = "";
            if (amountD > (-135.0) && amountD < (-45.0)) {
               str = "X+";
            }

            if (amountD < (-135.0) || amountD > 135.0) {
               str = "Z-";
            }

            if (amountD < 135.0 && amountD > 45.0) {
               str = "X-";
            }

            if (amountD < 45.0 && amountD > (-45.0)) {
               str = "Z+";
            }

            if (this.posZ != 1) {
               str = this.targetYaw;
            }

            posY = Math.min(
               mc.thePlayer.posY,
               mc.thePlayer.posY
                  - resolveAngle(
                     str.equals("X+") ? posX + value : (str.equals("X-") ? posX - value : mc.thePlayer.posX),
                     mc.thePlayer.posY,
                     str.equals("Z+") ? posZ + value : (str.equals("Z-") ? posZ - value : mc.thePlayer.posZ)
                  )
            );
            if (!this.intValueArray23.isEmpty()) {
               posY = this.empty;
            }

            Color color = new Color(ZeroDayClient.getIndex());
            Color color2 = new Color(color.getRed(), color.getGreen(), color.getBlue(), 80);
            if (this.count < this.intValueArray22 && this.intValueArray23.isEmpty()) {
               for (int idx = 0; idx < this.intValueArray2.length; idx++) {
                  for (int idx2 = 0; idx2 < this.intValueArray2[idx].length; idx2++) {
                     boolean condition = this.intValueArray2[idx][idx2] == 1;
                     double amountD5 = posX + idx2 - (this.intValueArray2[idx].length / 2.0F - 0.5F);
                     double amountD6 = posY + (this.intValueArray2.length - idx) - (1.0);
                     double amountD7 = posZ + idx2 - (this.intValueArray2[idx].length / 2.0F - 0.5F);
                     if (str.equals("Z+") || str.equals("X-")) {
                        amountD5 = posX - idx2 + (this.intValueArray2[idx].length / 2.0F - 0.5F);
                        amountD6 = posY + (this.intValueArray2.length - idx) - (1.0);
                        amountD7 = posZ - idx2 + (this.intValueArray2[idx].length / 2.0F - 0.5F);
                     }

                     if (condition) {
                        BlockPos pos = null;
                        Block block2 = null;
                        if (str.equals("X+")) {
                           pos = new BlockPos(posX + value, amountD6, amountD7);
                           block2 = mc.theWorld.getBlockState(pos).getBlock();
                        }

                        if (str.equals("Z-")) {
                           pos = new BlockPos(amountD5, amountD6, posZ - value);
                           block2 = mc.theWorld.getBlockState(pos).getBlock();
                        }

                        if (str.equals("X-")) {
                           pos = new BlockPos(posX - value, amountD6, amountD7);
                           block2 = mc.theWorld.getBlockState(pos).getBlock();
                        }

                        if (str.equals("Z+")) {
                           pos = new BlockPos(amountD5, amountD6, posZ + value);
                           block2 = mc.theWorld.getBlockState(pos).getBlock();
                        }

                        this.renderDistance(amountD2, amountD3, amountD4, color2, pos, block2);
                     }
                  }
               }
            }

            if (!this.intValueArray23.isEmpty()) {
               BlockPos[] posArr = this.resolveBlockPosArray(this.intValueArray23, str);
               BlockPos pos2 = posArr[0];
               BlockPos pos3 = posArr[1];
               if (!str.equals("Z-") && !str.equals("X+")) {
                  for (int idx3 = pos3.getX(); idx3 <= pos2.getX(); idx3++) {
                     for (int idx4 = pos2.getY(); idx4 <= pos3.getY(); idx4++) {
                        for (int idx5 = pos3.getZ(); idx5 <= pos2.getZ(); idx5++) {
                           BlockPos pos4 = new BlockPos(idx3, idx4, idx5);
                           Block block3 = mc.theWorld.getBlockState(pos4).getBlock();
                           this.renderDistance(amountD2, amountD3, amountD4, color2, pos4, block3);
                        }
                     }
                  }
               } else {
                  for (int idx6 = pos2.getX(); idx6 <= pos3.getX(); idx6++) {
                     for (int idx7 = pos2.getY(); idx7 <= pos3.getY(); idx7++) {
                        for (int idx8 = pos2.getZ(); idx8 <= pos3.getZ(); idx8++) {
                           BlockPos pos5 = new BlockPos(idx6, idx7, idx8);
                           Block block4 = mc.theWorld.getBlockState(pos5).getBlock();
                           this.renderDistance(amountD2, amountD3, amountD4, color2, pos5, block4);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      
      
      if (this.intValueArray != null && this.intValueArray2 != null) {
         hasIntValueArray2 = true;
         this.intValueArray22 = 0;
         this.count = 0;
         this.posZ = 1;
         this.vec3 = mc.thePlayer.getPositionVector();

         for (int idx = 0; idx < this.intValueArray2.length; idx++) {
            for (int idx2 = 0; idx2 < this.intValueArray2[idx].length; idx2++) {
               this.intValueArray22++;
            }
         }

         this.entries.clear();
         this.intValueArray23.clear();
         this.intValueArray3.clear();
      } else {
         ZeroDayClient.guiAutoBuildEditor.mainMenuText = "Main Menu";
         Minecraft.getMinecraft().displayGuiScreen(ZeroDayClient.guiAutoBuildEditor);
         this.toggle();
      }
   }

   @Override
   public void updateState() {
        
        
        
        
        
        
        if (!this.isEnabled()) {
            return;
        }
        if (this.intValueArray == null || this.intValueArray2 == null || AutoBuild.mc.currentScreen instanceof GuiAutoBuildEditor) {
            return;
        }
        final int value = (int)this.distanceSetting.getValue();
        final double posX = AutoBuild.mc.thePlayer.posX;
        double empty = AutoBuild.mc.thePlayer.posY;
        final double posZ = AutoBuild.mc.thePlayer.posZ;
        final double amountD = this.transformDistance(AutoBuild.mc.thePlayer.rotationYaw, (-180.0), 180.0);
        String targetYaw = "";
        if (amountD > (-135.0) && amountD < (-45.0)) {
            targetYaw = "X+";
        }
        if (amountD < (-135.0) || amountD > 135.0) {
            targetYaw = "Z-";
        }
        if (amountD < 135.0 && amountD > 45.0) {
            targetYaw = "X-";
        }
        if (amountD < 45.0 && amountD > (-45.0)) {
            targetYaw = "Z+";
        }
        Label_0296: {
            if (this.posZ == 1) {
                this.targetYaw = targetYaw;
                break Label_0296;
            }
            targetYaw = this.targetYaw;
            try {
                double posY = 0.0;
                double posY2 = 0.0;
                double posX2 = 0.0;
                double posY3 = 0.0;
                double posZ2 = 0.0;
                Label_0429: {
                    Label_0390: {
                        boolean equals3 = false;
                        Label_0367: {
                            posY = AutoBuild.mc.thePlayer.posY;
                            posY2 = AutoBuild.mc.thePlayer.posY;
                            if (targetYaw.equals("X+")) {
                                posX2 = posX + value;
                                break Label_0367;
                            }
                            final boolean equals2 = targetYaw.equals("X-");
                            try {
                                if (equals2) {
                                    posX2 = posX - value;
                                    break Label_0367;
                                }
                            }
                            catch (final Exception ex3) {
                                throw ex3;
                            }
                            posX2 = AutoBuild.mc.thePlayer.posX;
                            try {
                                posY3 = AutoBuild.mc.thePlayer.posY;
                                equals3 = targetYaw.equals("Z+");
                                if (equals3) {
                                    break Label_0390;
                                }
                                break Label_0390;
                            }
                            catch (final Exception ex4) {
                                throw ex4;
                            }
                        }
                        try {
                            if (equals3) {
                                posZ2 = posZ + value;
                                break Label_0429;
                            }
                        }
                        catch (final Exception ex5) {
                            throw ex5;
                        }
                    }
                    final boolean equals4 = targetYaw.equals("Z-");
                    try {
                        if (equals4) {
                            posZ2 = posZ - value;
                            break Label_0429;
                        }
                    }
                    catch (final Exception ex6) {
                        throw ex6;
                    }
                    posZ2 = AutoBuild.mc.thePlayer.posZ;
                }
                empty = Math.min(posY, posY2 - resolveAngle(posX2, posY3, posZ2));
            }
            catch (final Exception ex7) {}
        }
        if (this.intValueArray23.isEmpty()) {
            this.empty = empty;
        }
        else {
            empty = this.empty;
        }
        final ArrayList intValueArray23 = Lists.newArrayList();
        final ArrayList intValueArray3 = Lists.newArrayList();
        if (this.posZ == 1) {
            if (this.count < this.intValueArray22 && AutoBuild.mc.gameSettings.keyBindSneak.isKeyDown() && this.intValueArray23.isEmpty()) {
                for (int i = 0; i < this.intValueArray2.length; ++i) {
                    for (int j = 0; j < this.intValueArray2[i].length; ++j) {
                        final boolean b = this.intValueArray2[i][j] == 1;
                        double deltaX = posX + j - (this.intValueArray2[i].length / 2.0f - 0.5f);
                        double amountD2 = empty + (this.intValueArray2.length - i) - (1.0);
                        double deltaZ = posZ + j - (this.intValueArray2[i].length / 2.0f - 0.5f);
                        if (targetYaw.equals("Z+") || targetYaw.equals("X-")) {
                            deltaX = posX - j + (this.intValueArray2[i].length / 2.0f - 0.5f);
                            amountD2 = empty + (this.intValueArray2.length - i) - (1.0);
                            deltaZ = posZ - j + (this.intValueArray2[i].length / 2.0f - 0.5f);
                        }
                        if (b) {
                            if (targetYaw.equals("X+")) {
                                intValueArray23.add(new BlockPos(posX + value, amountD2, deltaZ));
                            }
                            if (targetYaw.equals("Z-")) {
                                intValueArray23.add(new BlockPos(deltaX, amountD2, posZ - value));
                            }
                            if (targetYaw.equals("X-")) {
                                intValueArray23.add(new BlockPos(posX - value, amountD2, deltaZ));
                            }
                            if (targetYaw.equals("Z+")) {
                                intValueArray23.add(new BlockPos(deltaX, amountD2, posZ + value));
                            }
                        }
                    }
                }
                Collections.sort((List<Object>)intValueArray23, (Comparator<? super Object>)new AutoBuild$ComparatorImpl());
                this.intValueArray23 = intValueArray23;
                this.motionSetting2 = 0;
            }
            if (AutoBuild.mc.gameSettings.keyBindSneak.isKeyDown() && this.intValueArray3.isEmpty()) {
                for (int k = 0; k < this.intValueArray.length; ++k) {
                    for (int idx = 0; idx < this.intValueArray[k].length; ++idx) {
                        final boolean b2 = this.intValueArray[k][idx] == 1;
                        double deltaX2 = posX + idx - (this.intValueArray[k].length / 2.0f - 0.5f);
                        double amountD3 = empty + (this.intValueArray.length - k) - (1.0);
                        double deltaZ2 = posZ + idx - (this.intValueArray[k].length / 2.0f - 0.5f);
                        if (targetYaw.equals("Z+") || targetYaw.equals("X-")) {
                            deltaX2 = posX - idx + (this.intValueArray[k].length / 2.0f - 0.5f);
                            amountD3 = empty + (this.intValueArray.length - k) - (1.0);
                            deltaZ2 = posZ - idx + (this.intValueArray[k].length / 2.0f - 0.5f);
                        }
                        if (b2) {
                            if (targetYaw.equals("X+")) {
                                intValueArray3.add(new BlockPos(posX + value, amountD3, deltaZ2));
                            }
                            if (targetYaw.equals("Z-")) {
                                intValueArray3.add(new BlockPos(deltaX2, amountD3, posZ - value));
                            }
                            if (targetYaw.equals("X-")) {
                                intValueArray3.add(new BlockPos(posX - value, amountD3, deltaZ2));
                            }
                            if (targetYaw.equals("Z+")) {
                                intValueArray3.add(new BlockPos(deltaX2, amountD3, posZ + value));
                            }
                        }
                    }
                }
                Collections.sort((List<Object>)intValueArray3, (Comparator<? super Object>)new AutoBuild$ComparatorImpl());
                this.intValueArray3 = intValueArray3;
                this.motionSetting2 = 0;
            }
        }
        if (this.posZ == 1 && !this.intValueArray23.isEmpty()) {
            final BlockPos[] posArr2 = this.resolveBlockPosArray(this.intValueArray23, targetYaw);
            final BlockPos blockPos = posArr2[0];
            final BlockPos blockPos2 = posArr2[1];
            if (targetYaw.equals("Z-") || targetYaw.equals("X+")) {
                for (int x = blockPos.getX(); x <= blockPos2.getX(); ++x) {
                    for (int y = blockPos.getY(); y <= blockPos2.getY(); ++y) {
                        for (int z = blockPos.getZ(); z <= blockPos2.getZ(); ++z) {
                            this.entries.add(new BlockPos(x, y, z));
                        }
                    }
                }
            }
            else {
                for (int x2 = blockPos2.getX(); x2 <= blockPos.getX(); ++x2) {
                    for (int y2 = blockPos.getY(); y2 <= blockPos2.getY(); ++y2) {
                        for (int z2 = blockPos2.getZ(); z2 <= blockPos.getZ(); ++z2) {
                            this.entries.add(new BlockPos(x2, y2, z2));
                        }
                    }
                }
            }
            Collections.sort(this.entries, (Comparator<? super BlockPos>)new AutoBuild$ComparatorImpl());
            this.posZ = 2;
        }
        if (this.posZ == 2) {
            if (this.automaticallyconstructs3DmodelsTimerUtil.hasTimeElapsed((long)this.msSetting.getValue(), true) && this.entries.size() > this.motionSetting2) {
                if (AutoBuild.mc.thePlayer.posY < this.entries.get(this.motionSetting2).getY() && this.motionSetting.isActive()) {
                    if (this.motionSetting.getDistance() <= 0.1) {
                        if (AutoBuild.mc.thePlayer.onGround) {
                            AutoBuild.mc.thePlayer.jump();
                            this.resetState2();
                        }
                    }
                    else {
                        AutoBuild.mc.thePlayer.motionY = this.motionSetting.getDistance();
                        this.resetState2();
                    }
                }
                canAcceptBlockPos4(this.entries.get(this.motionSetting2));
                this.resetState2();
                ++this.motionSetting2;
                ++this.count;
            }
            else if (this.motionSetting2 == this.entries.size()) {
                this.posZ = 3;
                this.motionSetting2 = 0;
                this.count = 0;
            }
        }
        if (this.posZ == 3) {
            if (this.automaticallyconstructs3DmodelsTimerUtil.hasTimeElapsed((long)this.msSetting2.getValue(), true) && this.intValueArray3.size() > this.motionSetting2) {
                if (!AutoBuild.mc.thePlayer.onGround) {
                    return;
                }
                this.handleBlockPos(this.intValueArray3.get(this.motionSetting2), false);
                this.resetState2();
                AutoBuild.mc.gameSettings.keyBindAttack.pressed = true;
                if (AutoBuild.mc.theWorld.getBlockState((BlockPos)this.intValueArray3.get(this.motionSetting2)).getBlock() != Blocks.air) {
                    return;
                }
                AutoBuild.mc.gameSettings.keyBindAttack.pressed = false;
                ++this.motionSetting2;
                ++this.count;
                if (this.intValueArray3.size() > this.motionSetting2) {
                    this.handleBlockPos(this.intValueArray3.get(this.motionSetting2), false);
                    this.resetState2();
                }
            }
            else if (this.motionSetting2 == this.intValueArray3.size()) {
                this.posZ = 4;
                AutoBuild.mc.gameSettings.keyBindAttack.pressed = false;
            }
        }
    }

   public static final boolean canAcceptBlockPos(BlockPos pos6) {
      
      
      EnumFacing[] enumFacingArr = EnumFacing.values();
      int length = enumFacingArr.length;
      if (0 < length) {
         EnumFacing enumFacing = enumFacingArr[0];
         if (!mc.playerController.onPlayerDamageBlock(pos6, enumFacing)) {
            return false;
         }

         mc.thePlayer.swingItem();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      hasIntValueArray2 = false;
      this.intValueArray22 = 0;
      mc.gameSettings.keyBindAttack.pressed = false;
   }

   public AutoBuild() {
      super("AutoBuild", "Automatically constructs 3D models.", 0, -16640, Category.PLAYER);
      
      
      
      this.automaticallyconstructs3DmodelsTimerUtil = new TimerUtil();
      this.intValueArray23 = Lists.newArrayList();
      this.entries = Lists.newArrayList();
      this.intValueArray3 = Lists.newArrayList();
      this.distanceSetting = new NumberSetting("Distance", 2.0, 1.0, 4.0, 1.0, this);
      this.msSetting = new NumberSetting("Build Delay", 90.0, 0.0, 250.0, 10.0, "ms", this);
      this.msSetting2 = new NumberSetting("Break Delay", 0.0, 0.0, 250.0, 10.0, "ms", this);
      this.motionSetting = new ToggleableNumberSetting("Trail", "Motion", true, 0.1, 0.1, 0.5, 0.1, this);
      this.editBlueprintSetting = new ActionSetting("Edit Blueprint", (java.lang.Runnable) AutoBuild::updateState2, this);
      this.active12 = true;
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   public void updateBlockPos(BlockPos pos7) {
      
      
      float[] floatValArr = resolveAngleArray(pos7, false);
      mc.thePlayer.rotationYaw = (float)this.transformDistance(-floatValArr[0], (-180.0), 180.0);
      mc.thePlayer.rotationPitch = (float)this.transformDistance(floatValArr[1], (-180.0), 180.0);
   }

   private static final void updateState2() {
      
      ZeroDayClient.guiAutoBuildEditor.guiScreen = mc.currentScreen;
      mc.displayGuiScreen(ZeroDayClient.guiAutoBuildEditor);
   }

   public void handleBlockPos(BlockPos pos8, boolean enabled) {
      
      
      float[] floatValArr2 = resolveAngleArray(pos8, enabled);
      mc.thePlayer.rotationYaw = (float)this.transformDistance(-floatValArr2[0] + (new Random().nextFloat() * 1.0F - 0.5F), (-180.0), 180.0);
      mc.thePlayer.rotationPitch = (float)this.transformDistance(floatValArr2[1] + (new Random().nextFloat() * 1.0F - 0.5F), (-180.0), 180.0);
   }

   public static final boolean canAcceptBlockPos2(BlockPos pos9) {
      
      
      Vec3 vec = new Vec3(pos9).addVector(0.5, 0.5, 0.5);
      EnumFacing[] enumFacingArr2 = EnumFacing.values();
      int length = enumFacingArr2.length;
      if (0 < length) {
         EnumFacing enumFacing2 = enumFacingArr2[0];
         Vec3 vec2 = vec.add(new Vec3(enumFacing2.getDirectionVec()).computeVec3FromDouble(0.5));
         BedNukerBlockPos.updateVec3(vec2);
         return true;
      } else {
         return false;
      }
   }

   public static final float resolveAngle(double posX, double posY, double posZ) {
      
      

      for (float amountF = (float)posY; amountF > 0.0F; amountF--) {
         int[] intValArr = new int[]{53, 67, 108, 109, 114, 128, 134, 135, 136, 156, 163, 164, 180};
         int[] intValArr2 = new int[]{
            6,
            27,
            28,
            30,
            31,
            32,
            37,
            38,
            39,
            40,
            50,
            51,
            55,
            59,
            63,
            65,
            66,
            68,
            69,
            70,
            72,
            75,
            76,
            77,
            83,
            92,
            93,
            94,
            104,
            105,
            106,
            115,
            119,
            131,
            132,
            143,
            147,
            148,
            149,
            150,
            157,
            171,
            175,
            176,
            177
         };
         Block block5 = mc.theWorld.getBlockState(new BlockPos(posX, amountF - 1.0F, posZ)).getBlock();
         if (!(block5 instanceof BlockAir)) {
            if (Block.getIdFromBlock(block5) != 44 && Block.getIdFromBlock(block5) != 126) {
               for (int value : intValArr) {
                  if (Block.getIdFromBlock(block5) == value) {
                     return (float)(posY - amountF - (1.0)) < 0.0F ? 0.0F : (float)(posY - amountF - (1.0));
                  }
               }

               for (int value2 : intValArr2) {
                  if (Block.getIdFromBlock(block5) == value2) {
                     return (float)(posY - amountF) < 0.0F ? 0.0F : (float)(posY - amountF);
                  }
               }

               return (float)(posY - amountF + block5.getBlockBoundsMaxY() - (1.0));
            }

            return (float)(posY - amountF - (0.5)) < 0.0F ? 0.0F : (float)(posY - amountF - (0.5));
         }
      }

      return 0.0F;
   }

   double transformDistance(double posX, double posY, double posZ) {
      double amountD = posZ - posY;
      double amountD2 = posX - posY;
      return amountD2 - Math.floor(amountD2 / amountD) * amountD + posY;
   }

   public static final float[] resolveAngleArray(BlockPos pos10, boolean enabled) {
      
      
      return ChestStealEntityHelper.resolveAngleArray2(pos10.getX(), pos10.getY(), pos10.getZ(), enabled ? 2 : 0, null);
   }

   public void renderDistance(double posX, double posY, double posZ, Color color3, BlockPos pos11, Block block6) {
      
      
      HudRendererMinecraftUtil.renderFlag2(false);
      KillAuraChestESP.renderAxisAlignedBB3(
         block6.getSelectedBoundingBox(mc.theWorld, pos11).expand(0.0020000000949949026, 0.0020000000949949026, 0.0020000000949949026).offset(-posX, -posY, -posZ),
         -16777216,
         false
      );
      HudRendererMinecraftUtil.renderFlag4(false);
      KillAuraChestESP.renderAxisAlignedBB4(
         block6.getSelectedBoundingBox(mc.theWorld, pos11).expand(0.0020000000949949026, 0.0020000000949949026, 0.0020000000949949026).offset(-posX, -posY, -posZ),
         color3.getRGB(),
         false
      );
      HudRendererMinecraftUtil.renderOverlay2();
      KillAuraChestESP.renderAxisAlignedBB3(
         block6.getSelectedBoundingBox(mc.theWorld, pos11).expand(0.0020000000949949026, 0.0020000000949949026, 0.0020000000949949026).offset(-posX, -posY, -posZ),
         -16777216,
         false
      );
   }

   public BlockPos[] resolveBlockPosArray(List list, String str) {
      
      BlockPos pos12 = null;
      BlockPos pos13 = null;

      for (BlockPos pos14 : (java.lang.Iterable<net.minecraft.util.BlockPos>) (java.lang.Iterable<?>) (list)) {
         if (str.equals("X+")) {
            if (pos12 == null) {
               pos12 = pos14;
            } else if (pos12.getZ() > pos14.getZ()) {
               pos12 = new BlockPos(pos12.getX(), pos12.getY(), pos14.getZ());
            } else if (pos12.getY() > pos14.getY()) {
               pos12 = new BlockPos(pos12.getX(), pos14.getY(), pos12.getZ());
            }

            if (pos13 == null) {
               pos13 = pos14;
            } else if (pos13.getZ() < pos14.getZ()) {
               pos13 = new BlockPos(pos13.getX(), pos13.getY(), pos14.getZ());
            } else if (pos13.getY() < pos14.getY()) {
               pos13 = new BlockPos(pos13.getX(), pos14.getY(), pos13.getZ());
            }
         }

         if (str.equals("Z-")) {
            if (pos12 == null) {
               pos12 = pos14;
            } else if (pos12.getX() > pos14.getX()) {
               pos12 = new BlockPos(pos14.getX(), pos12.getY(), pos12.getZ());
            } else if (pos12.getY() > pos14.getY()) {
               pos12 = new BlockPos(pos12.getX(), pos14.getY(), pos12.getZ());
            }

            if (pos13 == null) {
               pos13 = pos14;
            } else if (pos13.getX() < pos14.getX()) {
               pos13 = new BlockPos(pos14.getX(), pos13.getY(), pos13.getZ());
            } else if (pos13.getY() < pos14.getY()) {
               pos13 = new BlockPos(pos13.getX(), pos14.getY(), pos13.getZ());
            }
         }

         if (str.equals("X-")) {
            if (pos12 == null) {
               pos12 = pos14;
            } else if (pos12.getZ() < pos14.getZ()) {
               pos12 = new BlockPos(pos12.getX(), pos12.getY(), pos14.getZ());
            } else if (pos12.getY() > pos14.getY()) {
               pos12 = new BlockPos(pos12.getX(), pos14.getY(), pos12.getZ());
            }

            if (pos13 == null) {
               pos13 = pos14;
            } else if (pos13.getZ() > pos14.getZ()) {
               pos13 = new BlockPos(pos13.getX(), pos13.getY(), pos14.getZ());
            } else if (pos13.getY() < pos14.getY()) {
               pos13 = new BlockPos(pos13.getX(), pos14.getY(), pos13.getZ());
            }
         }

         if (str.equals("Z+")) {
            if (pos12 == null) {
               pos12 = pos14;
            } else if (pos12.getX() < pos14.getX()) {
               pos12 = new BlockPos(pos14.getX(), pos12.getY(), pos12.getZ());
            } else if (pos12.getY() > pos14.getY()) {
               pos12 = new BlockPos(pos12.getX(), pos14.getY(), pos12.getZ());
            }

            if (pos13 == null) {
               pos13 = pos14;
            } else if (pos13.getX() > pos14.getX()) {
               pos13 = new BlockPos(pos14.getX(), pos13.getY(), pos13.getZ());
            } else if (pos13.getY() < pos14.getY()) {
               pos13 = new BlockPos(pos13.getX(), pos14.getY(), pos13.getZ());
            }
         }
      }

      return new BlockPos[]{pos12, pos13};
   }

   public static final boolean canAcceptBlockPos3(BlockPos pos15) {
      
      
      
      IBlockState state2 = mc.theWorld.getBlockState(pos15);
      return state2.getBlock().canCollideCheck(state2, false);
   }

   public static final boolean canAcceptBlockPos4(BlockPos pos16) {
      
      
      
      Vec3 vec4 = new Vec3(mc.thePlayer.posX, mc.thePlayer.posY + mc.thePlayer.getEyeHeight(), mc.thePlayer.posZ);
      Vec3 vec5 = new Vec3(pos16).addVector(0.5, 0.5, 0.5);

      for (EnumFacing enumFacing3 : EnumFacing.values()) {
         BlockPos pos17 = pos16.offset(enumFacing3);
         Vec3 vec6;
         if (vec4.distanceTo(vec6 = vec5.add(new Vec3(enumFacing3.getDirectionVec()).computeVec3FromDouble(0.5))) <= 4.25) {
            float[] floatValArr3 = ChestStealEntityHelper.resolveAngleArray2(pos17.getX(), pos17.getY(), pos17.getZ(), 0, enumFacing3);
            mc.thePlayer.rotationYaw = (float)MinerBot.transformDistance(-floatValArr3[0], (-180.0), 180.0);
            mc.thePlayer.rotationPitch = (float)MinerBot.transformDistance(floatValArr3[1], (-180.0), 180.0);
            mc.playerController.onPlayerRightClick(mc.thePlayer, mc.theWorld, mc.thePlayer.getHeldItem(), pos17, enumFacing3.getOpposite(), vec6);
            mc.thePlayer.swingItem();
            mc.rightClickDelayTimer = 4;
            return true;
         }
      }

      return false;
   }
}
