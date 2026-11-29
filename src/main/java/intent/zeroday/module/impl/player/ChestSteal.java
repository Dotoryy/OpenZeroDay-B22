package intent.zeroday.module.impl.player;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.EnumModeSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.util.TimerUtil;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.util.BlockPos;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.util.ChestStealEntityHelper;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockChest;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;

public final class ChestSteal extends Module {
   transient Random random;
   private transient EnumModeSetting enumModeSetting;
   public transient BooleanSetting hypixelSetting;
   public transient BooleanSetting noGUISetting;
   private transient int targetY;
   public transient ModeSetting slowSetting;
   private transient ArrayList<BlockPos> automaticallyLootArrayList;
   public transient BooleanSetting auraSetting;
   public transient BooleanSetting autoCloseSetting;
   transient int enabled2;
   public static TimerUtil timerUtil = new TimerUtil();
   public transient BooleanSetting prioritySetting;
   private transient ArrayList<BlockPos> entries;
   private transient int targetX;
   public static boolean activeState;
   private transient int targetZ;
   public transient int enabled3;
   public static boolean hasAutomaticallyLootArrayList = false;

   @Override
   public void updateState() {
        block30: {
            boolean enabled = this.isEnabled();
            if (!enabled) {
                return;
            }
            boolean enabled2 = this.auraSetting.isEnabled();
            if (enabled2 && !this.slowSetting.getMode().equals("Normal")) {
                this.setDisplayName("ChestSteal\u00a77 Aura | " + this.slowSetting.getMode());
            } else {
                boolean enabled3 = this.auraSetting.isEnabled();
                if (!enabled3 && !this.slowSetting.getMode().equals("Normal")) {
                    this.setDisplayName("ChestSteal\u00a77 " + this.slowSetting.getMode());
                } else {
                    boolean enabled4 = this.auraSetting.isEnabled();
                    if (enabled4 && this.slowSetting.getMode().equals("Normal")) {
                        this.setDisplayName("ChestSteal\u00a77 Aura");
                    } else {
                        boolean enabled5 = this.auraSetting.isEnabled();
                        if (!enabled5 && this.slowSetting.getMode().equals("Normal")) {
                            this.setDisplayName("ChestSteal");
                        }
                    }
                }
            }
            try {
                int value;
                int enabled6;
                boolean matchesType;
                int value2;
                GuiChest guiChest;
                boolean matchesType2 = ChestSteal.mc.currentScreen instanceof GuiChest;
                if (matchesType2 && !ZeroDayClient.zeroDayHelperUtil.isActive() && !ZeroDayClient.inventorySlotHelper.canAcceptGuiChest(guiChest = (GuiChest)ChestSteal.mc.currentScreen)) {
                    ZeroDayClient.inventorySlotHelper.entries.clear();
                    ZeroDayClient.inventorySlotHelper.updateGuiChest(guiChest);
                    if ((!this.hypixelSetting.isEnabled() || guiChest.lowerChestInventory.getDisplayName().getUnformattedText().equals("Large Chest") || guiChest.lowerChestInventory.getDisplayName().getUnformattedText().equals("Chest") || guiChest.lowerChestInventory.getDisplayName().getUnformattedText().equals("LOW")) && !ZeroDayClient.inventorySlotHelper.entries.isEmpty()) {
                        Random random = new Random();
                        value2 = random.nextInt(ZeroDayClient.inventorySlotHelper.entries.size());
                        float amountF = KillAura.resolveAngle((double)50.0, (double)130.0);
                        float amountF2 = KillAura.resolveAngle((double)50.0, (double)90.0);
                        float amountF3 = KillAura.resolveAngle((double)100.0, (double)300.0);
                        if (this.hypixelSetting.isEnabled() && this.enabled3 > 5) {
                            --this.enabled3;
                            return;
                        }
                        if (this.slowSetting.getMode().equals("Normal") ? timerUtil.hasTimeElapsed((long)amountF, true) : (this.slowSetting.getMode().equals("Fast") ? timerUtil.hasTimeElapsed((long)amountF2, true) : timerUtil.hasTimeElapsed((long)amountF3, true))) {
                            ChestSteal.mc.playerController.windowClick(guiChest.inventorySlots.windowId, ((Integer)ZeroDayClient.inventorySlotHelper.entries.get(value2)).intValue(), 0, 1, (EntityPlayer)ChestSteal.mc.thePlayer);
                            this.resetState2();
                        }
                    }
                } else {
                    boolean enabled7 = this.autoCloseSetting.isEnabled();
                    if (enabled7 && ChestSteal.mc.currentScreen instanceof GuiChest) {
                        guiChest = (GuiChest)ChestSteal.mc.currentScreen;
                        if (!guiChest.lowerChestInventory.getDisplayName().getUnformattedText().equals("Play again?") && (!this.hypixelSetting.isEnabled() || guiChest.lowerChestInventory.getDisplayName().getUnformattedText().equals("Large Chest") || guiChest.lowerChestInventory.getDisplayName().getUnformattedText().equals("Chest") || guiChest.lowerChestInventory.getDisplayName().getUnformattedText().equals("LOW"))) {
                            if (this.hypixelSetting.isEnabled()) {
                                if (this.enabled3 < 8) {
                                    ++this.enabled3;
                                    return;
                                }
                                if (this.enabled3 > 8) {
                                    --this.enabled3;
                                    return;
                                }
                            }
                            ChestSteal.mc.thePlayer.closeScreen();
                            this.resetState2();
                            int keyCode = ChestSteal.mc.gameSettings.keyBindForward.getKeyCode();
                            value2 = ChestSteal.mc.gameSettings.keyBindBack.getKeyCode();
                            int keyCode2 = ChestSteal.mc.gameSettings.keyBindLeft.getKeyCode();
                            int keyCode3 = ChestSteal.mc.gameSettings.keyBindRight.getKeyCode();
                            if (Keyboard.isKeyDown(keyCode)) {
                                ChestSteal.mc.gameSettings.keyBindForward.pressed = true;
                                this.resetState2();
                            }
                            if (Keyboard.isKeyDown(value2)) {
                                ChestSteal.mc.gameSettings.keyBindBack.pressed = true;
                                this.resetState2();
                            }
                            if (Keyboard.isKeyDown(keyCode2)) {
                                ChestSteal.mc.gameSettings.keyBindLeft.pressed = true;
                                this.resetState2();
                            }
                            if (Keyboard.isKeyDown(keyCode3)) {
                                ChestSteal.mc.gameSettings.keyBindRight.pressed = true;
                                this.resetState2();
                            }
                        }
                    }
                }
                if (!this.auraSetting.isEnabled()) break block30;
                ++this.enabled2;
                GuiScreen guiScreen = ChestSteal.mc.currentScreen;
                if (guiScreen != null || (matchesType = ChestSteal.mc.currentScreen instanceof GuiChest) || (enabled6 = this.enabled2) < (value = 3)) break block30;
                int value3 = 30;
                value2 = 30;
                while (value2 >= -value3) {
                    int value4 = -value3;
                    while (value4 < value3) {
                        int value5 = -value3;
                        while (value5 < value3) {
                            this.targetX = (int)Math.floor(ChestSteal.mc.thePlayer.posX) + value4;
                            this.targetY = (int)Math.floor(ChestSteal.mc.thePlayer.posY) + value2;
                            this.targetZ = (int)Math.floor(ChestSteal.mc.thePlayer.posZ) + value5;
                            double deltaX = ChestSteal.mc.thePlayer.getDistanceSq(ChestSteal.mc.thePlayer.posX + (double)value4, ChestSteal.mc.thePlayer.posY + (double)value2, ChestSteal.mc.thePlayer.posZ + (double)value5) - 16.0;
                            double amountD = deltaX == 0.0 ? 0 : (deltaX < 0.0 ? -1 : 1);
                            if (amountD <= 0) {
                                float amountF4;
                                float amountF5;
                                boolean matchesType3;
                                boolean enabled8;
                                BlockChest blockChest;
                                boolean condition;
                                Block block = ChestStealEntityHelper.resolveBlock2((int)this.targetX, (int)this.targetY, (int)this.targetZ);
                                Block block2 = block;
                                boolean enabled9 = condition = block2 == (blockChest = Blocks.chest) || block == Blocks.trapped_chest;
                                boolean enabled10 = condition = enabled9 && (enabled8 = ChestStealEntityHelper.canAcceptIndex((int)this.targetX, (int)this.targetY, (int)this.targetZ)) && !(matchesType3 = block instanceof BlockAir);
                                boolean enabled11 = condition = enabled10 && (block.getBlockHardness((World)ChestSteal.mc.theWorld, BlockPos.ORIGIN) != -1.0f || ChestSteal.mc.playerController.isInCreativeMode());
                                if (condition && ChestSteal.mc.currentScreen == null) {
                                    this.enumModeSetting = new EnumModeSetting(new BlockPos(this.targetX, this.targetY, this.targetZ), ChestStealEntityHelper.resolveEnumFacing((BlockPos)new BlockPos(this.targetX, this.targetY, this.targetZ)));
                                    boolean enabled12 = this.entries.contains(this.enumModeSetting.blockPos);
                                    if (!enabled12) {
                                        float[] fArray = ChestStealEntityHelper.resolveAngleArray2((int)this.targetX, (int)this.targetY, (int)this.targetZ, (int)1, (EnumFacing)this.enumModeSetting.enumFacing);
                                        float amountF6 = fArray[0];
                                        float amountF7 = fArray[1] + 10.0f;
                                        Entity entity = mc.getRenderViewEntity();
                                        EnumFacing enumFacing = entity.getHorizontalFacing();
                                        int value6 = enumFacing.getIndex();
                                        ChestSteal.mc.thePlayer.sendQueue.addToSendQueue((Packet)new C03PacketPlayer.C05PacketPlayerLook(amountF6, amountF7, ChestSteal.mc.thePlayer.onGround));
                                        ChestSteal.mc.thePlayer.sendQueue.addToSendQueue((Packet)new C03PacketPlayer.C05PacketPlayerLook(amountF6, amountF7, ChestSteal.mc.thePlayer.onGround));
                                        ChestSteal.mc.thePlayer.sendQueue.addToSendQueue((Packet)new C0APacketAnimation());
                                        ChestSteal.mc.thePlayer.sendQueue.addToSendQueue((Packet)new C08PacketPlayerBlockPlacement(this.enumModeSetting.blockPos, value6, ChestSteal.mc.thePlayer.getHeldItem(), (float)ChestSteal.mc.thePlayer.posX, (float)ChestSteal.mc.thePlayer.posY, (float)ChestSteal.mc.thePlayer.posZ));
                                        this.resetState2();
                                        this.entries.add(this.enumModeSetting.blockPos);
                                        this.enabled2 = 0;
                                        return;
                                    }
                                }
                            }
                            ++value5;
                        }
                        ++value4;
                    }
                    --value2;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

   @Override
   public void onEnable() {
      this.enabled3 = 13;
      this.enabled2 = 20;
      this.automaticallyLootArrayList.clear();
      this.entries.clear();
      hasAutomaticallyLootArrayList = true;
   }

   @Override
   public void onDisable() {
      hasAutomaticallyLootArrayList = false;
   }

   public ChestSteal() {
      super("ChestSteal", "Automatically loot chests (And open nearby ones)", 0, -13638656, Category.PLAYER);
      
      
      
      this.automaticallyLootArrayList = new ArrayList<>();
      this.entries = new ArrayList<>();
      this.random = new Random();
      this.enumModeSetting = null;
      this.slowSetting = new ModeSetting("Speed", this, "Fast", "Normal", "Slow");
      this.autoCloseSetting = new BooleanSetting("AutoClose", true, this);
      this.auraSetting = new BooleanSetting("Aura", false, this);
      this.noGUISetting = new BooleanSetting("NoGUI", false, this);
      this.hypixelSetting = new BooleanSetting("Hypixel", true, this);
      this.prioritySetting = new BooleanSetting("Priority", true, this);
      this.updateState13();
   }
}
