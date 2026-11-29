package baritone.pathing;

import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.MineProcess;
import baritone.pathing.BaritoneCore;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.util.module.AutoEatBlockHelper;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.movement.CalculationContext;
import baritone.api.process.PathingCommandType;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.utils.IBaritone;
import baritone.api.process.IFishProcess;
import intent.zeroday.util.MinecraftUtilHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class FishProcess
extends BaritoneProcessBase
implements IFishProcess {
    public transient AutoEatBlockHelper autoEatBlockHelper = new AutoEatBlockHelper();
    private transient int value;
    private transient boolean active;
    public transient BlockPos blockPos;
    public transient boolean hasEmpty;
    public transient BlockPos blockPos2;
    private transient List<BlockPos> water;
    private transient int count;
    public transient boolean active2;

    public static final float[] resolveAngleArray(BlockPos blockPos) {
        double deltaX = (double)blockPos.getX() + 0.5 - FishProcess.c_.thePlayer.posX;
        double deltaZ = (double)blockPos.getZ() + 0.5 - FishProcess.c_.thePlayer.posZ;
        double amountD = (float)blockPos.getY() + FishProcess.c_.thePlayer.getEyeHeight();
        double amountD2 = MathHelper.sqrt_double((double)(deltaX * deltaX + deltaZ * deltaZ));
        float angleDeg = (float)Math.toDegrees(-Math.atan(deltaX / deltaZ));
        float amountF = (float)(-Math.toDegrees(Math.atan(amountD / amountD2)));
        if (deltaZ < 0.0 && deltaX < 0.0) {
            angleDeg = (float)(90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX)));
        } else if (deltaZ < 0.0 && deltaX > 0.0) {
            angleDeg = (float)(-90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX)));
        }
        return new float[]{angleDeg >= -180.0f && angleDeg <= 180.0f && Float.isFinite(angleDeg) ? angleDeg : angleDeg, amountF >= -90.0f && amountF <= 90.0f && Float.isFinite(amountF) ? amountF : amountF};
    }

    public boolean isActive2() {
        return this.active;
    }

    public String getString() {
        return "Fishing";
    }

    public FishProcess(BaritoneCore baritone) {
        super(baritone);
    }

    private void updateState() {
        ItemStack itemStack;
        if (FishProcess.c_.thePlayer.getHeldItem() != null && FishProcess.c_.thePlayer.getHeldItem().getItem() instanceof ItemFishingRod) {
            this.playerContext.player().rotationYaw = FishProcess.resolveAngleArray(this.water.get(0))[0];
            float yaw = FishProcess.c_.thePlayer.rotationYaw;
            float horseJumpPower = FishProcess.c_.thePlayer.horseJumpPower;
            double amountD = RenderManager.renderPosX - MathHelper.wrapAngleTo180Double2((double)Math.toRadians(yaw)) * (double)0.16f;
            double amountD2 = RenderManager.renderPosY + (double)FishProcess.c_.thePlayer.getEyeHeight() - 0.1000000014901161;
            double amountD3 = RenderManager.renderPosZ - MathHelper.wrapAngleTo180Double4((double)Math.toRadians(yaw)) * (double)0.16f;
            double amountD4 = -MathHelper.wrapAngleTo180Double4((double)Math.toRadians(yaw)) * MathHelper.wrapAngleTo180Double2((double)Math.toRadians(horseJumpPower)) * 0.4;
            double amountD5 = -MathHelper.wrapAngleTo180Double4((double)Math.toRadians(horseJumpPower)) * 0.4;
            double amountD6 = MathHelper.wrapAngleTo180Double2((double)Math.toRadians(yaw)) * MathHelper.wrapAngleTo180Double2((double)Math.toRadians(horseJumpPower)) * 0.4;
            float amountF = (float)(72000 - FishProcess.c_.thePlayer.getItemInUseCount()) / 20.0f;
            float amountF2 = (amountF * amountF + amountF * 2.0f) / 3.0f;
            if ((double)amountF2 >= 0.1) {
                if (amountF2 > 1.0f) {
                    float amountF3 = 1.0f;
                }
                float amountF4 = MathHelper.sqrt_double((double)(amountD4 * amountD4 + amountD5 * amountD5 + amountD6 * amountD6));
                boolean enabled = false;
                Object target = null;
                ArrayList<Integer> list = new ArrayList<Integer>();
                int value = 90;
                while (value > -90) {
                    float amountF5 = value;
                    boolean enabled2 = false;
                    Object target2 = null;
                    double amountD7 = RenderManager.renderPosX - MathHelper.wrapAngleTo180Double2((double)Math.toRadians(yaw)) * (double)0.16f;
                    double amountD8 = RenderManager.renderPosY + (double)this.playerContext.player().getEyeHeight() - 0.1000000014901161;
                    double amountD9 = RenderManager.renderPosZ - MathHelper.wrapAngleTo180Double4((double)Math.toRadians(yaw)) * (double)0.16f;
                    double amountD10 = -MathHelper.wrapAngleTo180Double4((double)Math.toRadians(yaw)) * MathHelper.wrapAngleTo180Double2((double)Math.toRadians(amountF5)) * 0.4;
                    double amountD11 = -MathHelper.wrapAngleTo180Double4((double)Math.toRadians(amountF5)) * 0.4;
                    double amountD12 = MathHelper.wrapAngleTo180Double2((double)Math.toRadians(yaw)) * MathHelper.wrapAngleTo180Double2((double)Math.toRadians(amountF5)) * 0.4;
                    double amountD13 = amountD10 / (double)amountF4;
                    double amountD14 = amountD11 / (double)amountF4;
                    double amountD15 = amountD12 / (double)amountF4;
                    double amountD16 = amountD13 * 1.5;
                    double amountD17 = amountD14 * 1.5;
                    double amountD18 = amountD15 * 1.5;
                    while (!enabled2 && amountD8 > 0.0) {
                        MovingObjectPosition movingObjectPosition;
                        Vec3 vec3 = new Vec3(amountD7, amountD8, amountD9);
                        Vec3 vec32 = new Vec3(amountD7 + amountD16, amountD8 + amountD17, amountD9 + amountD18);
                        MovingObjectPosition movingObjectPosition2 = this.playerContext.world().rayTraceBlocks(vec3, vec32, true, true, false);
                        if (this.playerContext.world().getBlockState(new BlockPos(vec32)).getBlock() == Blocks.water && (movingObjectPosition = movingObjectPosition2) == null) {
                            enabled2 = true;
                            if (amountF5 > 0.0f) {
                                list.add((int)amountF5);
                            }
                        }
                        if (movingObjectPosition2 != null) {
                            if (movingObjectPosition2.typeOfHit != MovingObjectPosition.MovingObjectType.MISS) {
                                MovingObjectPosition movingObjectPosition3 = movingObjectPosition2;
                                enabled2 = true;
                            }
                        } else {
                            Entity entity = this.resolveEntity(false, vec3, vec32);
                            if (entity != null) {
                                MovingObjectPosition movingObjectPosition4 = new MovingObjectPosition(entity);
                                enabled2 = true;
                            }
                        }
                        amountD7 += amountD16;
                        amountD8 += amountD17;
                        amountD9 += amountD18;
                        float amountF6 = 0.92f;
                        amountD16 *= (double)amountF6;
                        double amountD19 = amountD17 * (double)amountF6;
                        amountD18 *= (double)amountF6;
                        amountD17 = amountD19 - 0.04;
                    }
                    --value;
                }
                if (!list.isEmpty()) {
                    this.playerContext.player().horseJumpPower = ((Integer)list.get(list.size() / 2)).intValue();
                }
            }
        }
        if (!MinecraftUtilHandler.canAcceptItemStack((ItemStack)(itemStack = this.playerContext.player().inventory.getCurrentItem())) && itemStack.getItem() instanceof ItemFishingRod) {
            c_.rightClickMouse();
            this.count = 15;
            return;
        }
    }

    public boolean isActive3() {
        int value = -2;
        while (value < 2) {
            int value2 = -2;
            while (value2 < 2) {
                int value3 = -2;
                while (value3 < 2) {
                    Block block = FishProcess.c_.theWorld.getBlockState(new BlockPos(FishProcess.c_.thePlayer.posX + (double)value, FishProcess.c_.thePlayer.posY + (double)value2, FishProcess.c_.thePlayer.posZ + (double)value3)).getBlock();
                    if (block == Blocks.water) {
                        return true;
                    }
                    ++value3;
                }
                ++value2;
            }
            ++value;
        }
        return false;
    }

    public void handleBlockPos(BlockPos blockPos, BlockPos blockPos2) {
        EventBus.register((Object)this);
        this.blockPos = blockPos;
        this.blockPos2 = blockPos2;
        this.active = true;
        this.water = null;
        this.hasEmpty = false;
    }

    public GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        if (this.playerContext.player().inventory.getFirstEmptyStack() == -1) {
            this.updateString2("Fishing failed; Inventory full.");
            this.resetState();
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        if (!this.isActive4() && !this.isActive5()) {
            this.updateString2("Fishing failed; No fishing rods.");
            this.resetState();
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        if (!this.hasEmpty) {
            if (!this.isActive3() || this.water == null) {
                if ((Integer)BaritoneCore.getBaritoneSettings().mineGoalUpdateInterval.value != 0 && this.value++ % (Integer)BaritoneCore.getBaritoneSettings().mineGoalUpdateInterval.value == 0) {
                    CalculationContext calcContext = new CalculationContext((IBaritone)this.baritoneCore, true);
                    this.water = MineProcess.resolveList2(calcContext, Arrays.asList(Blocks.water), 64, Arrays.asList(new BlockPos[0]), Arrays.asList(new BlockPos[0]));
                }
                if (this.water != null && !this.water.isEmpty()) {
                    return new GuiClientBlockUtil((IGoal)new GoalNear(this.water.get(0), 2), PathingCommandType.REVALIDATE_GOAL_AND_PATH);
                }
            } else {
                this.hasEmpty = true;
            }
        }
        if (this.water != null && !this.water.isEmpty()) {
            if (this.playerContext.player().fishEntity != null && this.playerContext.player().fishEntity.posY == (double)((int)this.playerContext.player().fishEntity.posY) && this.playerContext.player().fishEntity.posY == this.playerContext.player().fishEntity.lastTickPosY) {
                this.updateState();
            }
            int value = -1;
            int value2 = 0;
            while (value2 < 9) {
                ItemStack itemStack = this.playerContext.player().inventory.getStackInSlot(value2);
                if (!MinecraftUtilHandler.canAcceptItemStack((ItemStack)itemStack) && itemStack.getItem() instanceof ItemFishingRod) {
                    value = value2;
                    break;
                }
                ++value2;
            }
            if (value != -1) {
                if (this.playerContext.player().inventory.currentItem != value) {
                    this.playerContext.player().inventory.currentItem = value;
                } else if (this.count > 0) {
                    --this.count;
                } else if (this.playerContext.player().fishEntity == null) {
                    this.updateState();
                }
            } else {
                int value3 = -1;
                int value4 = 9;
                while (value4 < 36) {
                    ItemStack itemStack = this.playerContext.player().inventory.getStackInSlot(value4);
                    if (!MinecraftUtilHandler.canAcceptItemStack((ItemStack)itemStack) && itemStack.getItem() instanceof ItemFishingRod) {
                        value3 = value4;
                        break;
                    }
                    ++value4;
                }
                if (value3 == -1) {
                    this.updateString2("Fishing failed; No fishing rods.");
                    this.resetState();
                    return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
                }
                int value5 = -1;
                int value6 = 0;
                while (value6 < 9) {
                    if (MinecraftUtilHandler.canAcceptIndex((int)value6)) {
                        value5 = value6;
                        break;
                    }
                    ++value6;
                }
                boolean enabled3 = false;
                if (value5 == -1) {
                    value5 = this.playerContext.player().inventory.currentItem;
                    enabled3 = true;
                }
                this.resolveItemStack(value3);
                this.resolveItemStack(36 + value5);
                if (enabled3) {
                    this.resolveItemStack(value3);
                }
            }
        }
        return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
    }

    public void onPacket(EventPacket eventPacket) {
        if (!(eventPacket.getPacket() instanceof S29PacketSoundEffect)) {
            return;
        }
        if (!((S29PacketSoundEffect)eventPacket.getPacket()).getSoundName().equals("random.splash")) {
            return;
        }
        S29PacketSoundEffect s29PacketSoundEffect = (S29PacketSoundEffect)eventPacket.getPacket();
        if (this.playerContext.player().fishEntity != null && this.playerContext.player().fishEntity.getDistance(s29PacketSoundEffect.getX(), this.playerContext.player().fishEntity.posY, s29PacketSoundEffect.getZ()) < 2.0) {
            this.updateState();
        }
    }

    private ArrayList<EntityLivingBase> getArrayList() {
        ArrayList<EntityLivingBase> list = new ArrayList<EntityLivingBase>();
        for (Entity entity : FishProcess.c_.theWorld.loadedEntityList) {
            if (entity == FishProcess.c_.thePlayer || !(entity instanceof EntityLivingBase)) continue;
            list.add((EntityLivingBase)entity);
        }
        return list;
    }

    public boolean isActive4() {
        int value = 9;
        while (value <= 35) {
            ItemStack itemStack = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(value).getStack();
            if (itemStack != null && itemStack.getItem() instanceof ItemFishingRod) {
                return true;
            }
            ++value;
        }
        return false;
    }

    public boolean isActive5() {
        int value = 0;
        while (value <= 9) {
            ItemStack itemStack = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(value);
            if (itemStack != null && itemStack.getItem() instanceof ItemFishingRod) {
                return true;
            }
            ++value;
        }
        return false;
    }

    public void resetState() {
        EventBus.unregister((Object)this);
        this.active = false;
    }

    private Entity resolveEntity(boolean enabled, Vec3 vec3, Vec3 vec32) {
        for (EntityLivingBase entityLivingBase : this.getArrayList()) {
            float amountF;
            MovingObjectPosition movingObjectPosition;
            if (entityLivingBase == FishProcess.c_.thePlayer || (movingObjectPosition = entityLivingBase.boundingBox.expand((double)(amountF = 0.2f), (double)amountF, (double)amountF).calculateIntercept(vec3, vec32)) == null) continue;
            return entityLivingBase;
        }
        return null;
    }

    public ItemStack resolveItemStack(int value) {
        return this.playerContext.playerController().resolveItemStack(0, value, 0, 0, (EntityPlayer)this.playerContext.player());
    }
}

