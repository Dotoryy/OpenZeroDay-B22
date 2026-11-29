package net.minecraft.client.entity;

import baritone.pathing.GoalBlock;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.event.impl.EventEntityPlayerSP;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPlayerIsEntity;
import intent.zeroday.event.impl.EventPlayerLivingHelper;
import intent.zeroday.event.impl.EventPlayerLivingUpdate;
import intent.zeroday.event.impl.EventPlayerLivingUtil;
import intent.zeroday.event.impl.EventPlayerMove;
import intent.zeroday.event.impl.EventPushOutOf;
import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventWalkingPlayerEvent;
import intent.zeroday.module.impl.movement.Freecam;
import intent.zeroday.module.impl.movement.Sprint;
import intent.zeroday.module.impl.player.Baritone;
import intent.zeroday.module.impl.player.IRC;
import intent.zeroday.module.impl.player.Scaffold;
import intent.zeroday.module.impl.zerodays.Phase;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.event.BaritoneChatEvent;
import baritone.api.event.SprintStateEvent;
import baritone.api.event.BaritoneEventState;
import baritone.api.event.PlayerUpdateEvent;
import intent.zeroday.util.EventMotionBlockPos;
import baritone.api.pathing.goals.GoalYLevelHelper;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import baritone.api.utils.IBaritone;
import intent.zeroday.ui.component.GuiZeroModeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSoundMinecartRiding;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiCommandBlock;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.EntityCritFX;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.potion.Potion;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Timer;
import net.minecraft.util.Vec3;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.World;
import store.intent.zerodevelop.api.Player;
import store.intent.zerodevelop.packet.client.PacketAction;
import store.intent.zerodevelop.packet.client.PacketChat;
import store.intent.zerodevelop.packet.client.PacketDigging;
import store.intent.zerodevelop.packet.client.PacketHotbar;
import store.intent.zerodevelop.packet.client.PacketInput;
import store.intent.zerodevelop.packet.client.PacketInteract;
import store.intent.zerodevelop.packet.client.PacketKeepAlive;
import store.intent.zerodevelop.packet.client.PacketPlace;
import store.intent.zerodevelop.packet.client.PacketPlayer;
import store.intent.zerodevelop.packet.client.PacketSwing;
import store.intent.zerodevelop.packet.server.PacketCloseWindow;
import store.intent.zerodevelop.packet.server.PacketExplosion;
import store.intent.zerodevelop.packet.server.PacketPosition;
import store.intent.zerodevelop.packet.server.PacketTime;
import store.intent.zerodevelop.packet.server.PacketVelocity;
import store.intent.zerodevelop.util.NotificationType;

public class EntityPlayerSP extends AbstractClientPlayer implements Player
{
    public final NetHandlerPlayClient sendQueue;
    public Map<String, ItemStack> entryMap = new HashMap<String, ItemStack>();
    private final StatFileWriter statWriter;
    private double lastReportedPosX;
    private double lastReportedPosY;
    private double lastReportedPosZ;
    private float lastReportedYaw;
    public float lastReportedPitch;
    private boolean serverSneakState;
    public static boolean serverSprintState;
    private int positionUpdateTicks;
    private boolean hasValidHealth;
    private String clientBrand;
    public MovementInput movementInput;
    protected Minecraft mc;
    protected int sprintToggleTimer;
    public int sprintingTicksLeft;
    public float renderArmYaw;
    public float renderArmPitch;
    public float prevRenderArmYaw;
    public float prevRenderArmPitch;
    private int horseJumpPowerCounter;
    public float horseJumpPower;
    public float timeInPortal;
    public float prevTimeInPortal;

    public EntityPlayerSP(Minecraft mcIn, World worldIn, NetHandlerPlayClient netHandler, StatFileWriter statFile)
    {
        super(worldIn, netHandler.getGameProfile());
        this.sendQueue = netHandler;
        this.statWriter = statFile;
        this.mc = mcIn;
        this.dimension = 0;
    }

    public boolean attackEntityFrom(DamageSource source, float amount)
    {
        return false;
    }

    public void heal(float healAmount)
    {
    }

    public void mountEntity(Entity entityIn)
    {
        super.mountEntity(entityIn);

        if (entityIn instanceof EntityMinecart)
        {
            this.mc.getSoundHandler().playSound(new MovingSoundMinecartRiding(this, (EntityMinecart)entityIn));
        }
    }

    public void onUpdate()
    {
        if (this.worldObj.isBlockLoaded(new BlockPos(this.posX, 0.0D, this.posZ)))
        {
            super.onUpdate();

            if (this.isRiding())
            {
                this.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(this.rotationYaw, this.rotationPitch, this.onGround));
                this.sendQueue.addToSendQueue(new C0CPacketInput(this.moveStrafing, this.moveForward, this.movementInput.jump, this.movementInput.sneak));
            }
            else
            {
                IBaritone baritone = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().resolveBaritone(this);

                if (baritone != null)
                {
                    baritone.getGameEventHandler().onPlayerUpdate(new PlayerUpdateEvent(BaritoneEventState.PRE));
                }

                this.onUpdateWalkingPlayer();

                if (baritone != null)
                {
                    baritone.getGameEventHandler().onPlayerUpdate(new PlayerUpdateEvent(BaritoneEventState.POST));
                }
            }
        }
    }

    public void onUpdateWalkingPlayer()
    {
        boolean flag = this.isSprinting();
        EventWalkingPlayer walkingEvent = (new EventWalkingPlayer(this.fetchEventMotionBlockPos(), this.onGround, this.rotationYaw, this.rotationPitch)).fire();
        EventMotion motionEvent = (new EventMotion(this.fetchEventMotionBlockPos(), this.onGround, this.rotationYaw, this.rotationPitch)).setPre();
        ZeroDayClient.onMotion(motionEvent);
        motionEvent.fire();

        if (!walkingEvent.isCancelled() && !motionEvent.isCancelled())
        {
            EventMotionBlockPos savedPos = this.fetchEventMotionBlockPos();
            boolean savedOnGround = this.onGround;
            float savedYaw = this.rotationYaw;
            float savedPitch = this.rotationPitch;
            this.applyEventMotionBlockPos(walkingEvent.getEventMotionBlockPos());
            this.onGround = walkingEvent.isOnGround();
            this.applyEventMotionBlockPos(savedPos);
            this.onGround = savedOnGround;
            this.rotationYaw = savedYaw;
            this.rotationPitch = savedPitch;

            if (flag != serverSprintState)
            {
                if (flag)
                {
                    this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SPRINTING));
                }
                else
                {
                    this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SPRINTING));
                }

                serverSprintState = flag;
            }

            boolean flag1 = this.isSneaking();

            if (flag1 != this.serverSneakState)
            {
                if (flag1)
                {
                    this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SNEAKING));
                }
                else
                {
                    this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SNEAKING));
                }

                this.serverSneakState = flag1;
            }

            if (this.isCurrentViewEntity())
            {
                double d0 = this.posX - this.lastReportedPosX;
                double d1 = motionEvent.getPosY() - this.lastReportedPosY;
                double d2 = this.posZ - this.lastReportedPosZ;
                double d3 = (double)(motionEvent.getYaw() - this.lastReportedYaw);
                double d4 = (double)(motionEvent.getPitch() - this.lastReportedPitch);
                boolean flag2 = d0 * d0 + d1 * d1 + d2 * d2 > 9.0E-4D || this.positionUpdateTicks >= 20;
                boolean flag3 = d3 != 0.0D || d4 != 0.0D;

                if (this.ridingEntity == null)
                {
                    if (flag2 && flag3)
                    {
                        this.sendQueue.addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(this.posX, motionEvent.getPosY(), this.posZ, motionEvent.getYaw(), motionEvent.getPitch(), motionEvent.isOnGround()));
                    }
                    else if (flag2)
                    {
                        this.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(this.posX, motionEvent.getPosY(), this.posZ, motionEvent.isOnGround()));
                    }
                    else if (flag3)
                    {
                        this.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(motionEvent.getYaw(), motionEvent.getPitch(), motionEvent.isOnGround()));
                    }
                    else
                    {
                        this.sendQueue.addToSendQueue(new C03PacketPlayer(motionEvent.isOnGround()));
                    }
                }
                else
                {
                    this.sendQueue.addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(this.motionX, -999.0D, this.motionZ, motionEvent.getYaw(), motionEvent.getPitch(), motionEvent.isOnGround()));
                    flag2 = false;
                }

                ++this.positionUpdateTicks;

                if (flag2)
                {
                    this.lastReportedPosX = this.posX;
                    this.lastReportedPosY = motionEvent.getPosY();
                    this.lastReportedPosZ = this.posZ;
                    this.positionUpdateTicks = 0;
                }

                if (flag3)
                {
                    this.lastReportedYaw = motionEvent.getYaw();
                    this.lastReportedPitch = motionEvent.getPitch();
                }
            }

            this.applyEventMotionBlockPos(savedPos);
            this.onGround = savedOnGround;
            this.rotationYaw = savedYaw;
            this.rotationPitch = savedPitch;
            EventMotion postMotion = (new EventMotion(this.fetchEventMotionBlockPos(), this.onGround, this.rotationYaw, this.rotationPitch)).setPost();
            ZeroDayClient.onMotion(postMotion);
            postMotion.fire();
            (new EventWalkingPlayerEvent()).fire();
        }
    }

    public EntityItem dropOneItem(boolean dropAll)
    {
        C07PacketPlayerDigging.Action c07packetplayerdigging$action = dropAll ? C07PacketPlayerDigging.Action.DROP_ALL_ITEMS : C07PacketPlayerDigging.Action.DROP_ITEM;
        this.sendQueue.addToSendQueue(new C07PacketPlayerDigging(c07packetplayerdigging$action, BlockPos.ORIGIN, EnumFacing.DOWN));
        return null;
    }

    protected void joinEntityItemWithWorld(EntityItem itemIn)
    {
    }

    public void sendChatMessage(String message)
    {
        if (Baritone.hasThePlayer)
        {
            try
            {
                BaritoneChatEvent chatEvent = new BaritoneChatEvent(message);
                IBaritone baritone = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().resolveBaritone(this);

                if (baritone == null)
                {
                    return;
                }

                baritone.getGameEventHandler().onBaritoneChat(chatEvent);

                if (chatEvent.isActive())
                {
                    return;
                }
            }
            catch (Exception exception)
            {
                exception.printStackTrace();
            }
        }

        if (ZeroDayClient.canAcceptString(message))
        {
            if (!SelfdestructCommand.hasShowGUISetting && IRC.ircChatHelper != null && IRC.ircChatHelper.canAcceptString(message))
            {
                return;
            }

            this.sendQueue.addToSendQueue(new C01PacketChatMessage(message));
        }
    }

    public void swingItem()
    {
        super.swingItem();
        this.sendQueue.addToSendQueue(new C0APacketAnimation());
    }

    public void respawnPlayer()
    {
        this.sendQueue.addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.PERFORM_RESPAWN));
    }

    protected void damageEntity(DamageSource damageSrc, float damageAmount)
    {
        if (!this.isEntityInvulnerable(damageSrc))
        {
            this.setHealth(this.getHealth() - damageAmount);
        }
    }

    public void closeScreen()
    {
        this.sendQueue.addToSendQueue(new C0DPacketCloseWindow(this.openContainer.windowId));
        this.closeScreenAndDropStack();
    }

    public void closeScreenAndDropStack()
    {
        this.inventory.setItemStack((ItemStack)null);
        super.closeScreen();
        this.mc.displayGuiScreen((GuiScreen)null);
    }

    public void setPlayerSPHealth(float health)
    {
        if (this.hasValidHealth)
        {
            float f = this.getHealth() - health;

            if (f <= 0.0F)
            {
                this.setHealth(health);

                if (f < 0.0F)
                {
                    this.hurtResistantTime = this.maxHurtResistantTime / 2;
                }
            }
            else
            {
                this.lastDamage = f;
                this.setHealth(this.getHealth());
                this.hurtResistantTime = this.maxHurtResistantTime;
                this.damageEntity(DamageSource.generic, f);
                this.hurtTime = this.maxHurtTime = 10;
            }
        }
        else
        {
            this.setHealth(health);
            this.hasValidHealth = true;
        }
    }

    public void addStat(StatBase stat, int amount)
    {
        if (stat != null)
        {
            if (stat.isIndependent)
            {
                super.addStat(stat, amount);
            }
        }
    }

    public void sendPlayerAbilities()
    {
        this.sendQueue.addToSendQueue(new C13PacketPlayerAbilities(this.capabilities));
    }

    public boolean isUser()
    {
        return true;
    }

    protected void sendHorseJump()
    {
        this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.RIDING_JUMP, (int)(this.getHorseJumpPower() * 100.0F)));
    }

    public void sendHorseInventory()
    {
        this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.OPEN_INVENTORY));
    }

    public void setClientBrand(String brand)
    {
        this.clientBrand = brand;
    }

    public String getClientBrand()
    {
        return this.clientBrand;
    }

    public StatFileWriter getStatFileWriter()
    {
        return this.statWriter;
    }

    public void addChatComponentMessage(IChatComponent chatComponent)
    {
        this.mc.ingameGUI.getChatGUI().printChatMessage(chatComponent);
    }

    public boolean pushOutOfBlocks(double x, double y, double z)
    {
        EventPushOutOf pushEvent = (new EventPushOutOf()).fire();

        if (this.noClip || pushEvent.isCancelled() || Freecam.activeState)
        {
            return false;
        }
        else
        {
            BlockPos blockpos = new BlockPos(x, y, z);
            double d0 = x - (double)blockpos.getX();
            double d1 = z - (double)blockpos.getZ();

            if (!this.isOpenBlockSpace(blockpos))
            {
                int i = -1;
                double d2 = 9999.0D;

                if (this.isOpenBlockSpace(blockpos.west()) && d0 < d2)
                {
                    d2 = d0;
                    i = 0;
                }

                if (this.isOpenBlockSpace(blockpos.east()) && 1.0D - d0 < d2)
                {
                    d2 = 1.0D - d0;
                    i = 1;
                }

                if (this.isOpenBlockSpace(blockpos.north()) && d1 < d2)
                {
                    d2 = d1;
                    i = 4;
                }

                if (this.isOpenBlockSpace(blockpos.south()) && 1.0D - d1 < d2)
                {
                    d2 = 1.0D - d1;
                    i = 5;
                }

                float f = 0.1F;

                if (i == 0)
                {
                    this.motionX = (double)(-f);
                }

                if (i == 1)
                {
                    this.motionX = (double)f;
                }

                if (i == 4)
                {
                    this.motionZ = (double)(-f);
                }

                if (i == 5)
                {
                    this.motionZ = (double)f;
                }
            }

            return false;
        }
    }

    private boolean isOpenBlockSpace(BlockPos pos)
    {
        return !this.worldObj.getBlockState(pos).getBlock().isNormalCube() && !this.worldObj.getBlockState(pos.up()).getBlock().isNormalCube();
    }

    public void setSprinting(boolean sprinting)
    {
        super.setSprinting(sprinting);
        this.sprintingTicksLeft = sprinting ? 600 : 0;
    }

    public void setXPStats(float currentXP, int maxXP, int level)
    {
        this.experience = currentXP;
        this.experienceTotal = maxXP;
        this.experienceLevel = level;
    }

    public void addChatMessage(IChatComponent component)
    {
        this.mc.ingameGUI.getChatGUI().printChatMessage(component);
    }

    public boolean canCommandSenderUseCommand(int permLevel, String commandName)
    {
        return permLevel <= 0;
    }

    public BlockPos getPosition()
    {
        return new BlockPos(this.posX + 0.5D, this.posY + 0.5D, this.posZ + 0.5D);
    }

    public void playSound(String name, float volume, float pitch)
    {
        this.worldObj.playSound(this.posX, this.posY, this.posZ, name, volume, pitch, false);
    }

    public boolean isServerWorld()
    {
        return true;
    }

    public boolean isRidingHorse()
    {
        return this.ridingEntity != null && this.ridingEntity instanceof EntityHorse && ((EntityHorse)this.ridingEntity).isHorseSaddled();
    }

    public float getHorseJumpPower()
    {
        return this.horseJumpPower;
    }

    public void openEditSign(TileEntitySign signTile)
    {
        this.mc.displayGuiScreen(new GuiEditSign(signTile));
    }

    public void openEditCommandBlock(CommandBlockLogic cmdBlockLogic)
    {
        this.mc.displayGuiScreen(new GuiCommandBlock(cmdBlockLogic));
    }

    public void displayGUIBook(ItemStack bookStack)
    {
        Item item = bookStack.getItem();

        if (item == Items.writable_book)
        {
            this.mc.displayGuiScreen(new GuiScreenBook(this, bookStack, true));
        }
    }

    public void displayGUIChest(IInventory chestInventory)
    {
        String s = chestInventory instanceof IInteractionObject ? ((IInteractionObject)chestInventory).getGuiID() : "minecraft:container";

        if ("minecraft:chest".equals(s))
        {
            this.mc.displayGuiScreen(new GuiChest(this.inventory, chestInventory));
        }
        else if ("minecraft:hopper".equals(s))
        {
            this.mc.displayGuiScreen(new GuiHopper(this.inventory, chestInventory));
        }
        else if ("minecraft:furnace".equals(s))
        {
            this.mc.displayGuiScreen(new GuiFurnace(this.inventory, chestInventory));
        }
        else if ("minecraft:brewing_stand".equals(s))
        {
            this.mc.displayGuiScreen(new GuiBrewingStand(this.inventory, chestInventory));
        }
        else if ("minecraft:beacon".equals(s))
        {
            this.mc.displayGuiScreen(new GuiBeacon(this.inventory, chestInventory));
        }
        else if (!"minecraft:dispenser".equals(s) && !"minecraft:dropper".equals(s))
        {
            this.mc.displayGuiScreen(new GuiChest(this.inventory, chestInventory));
        }
        else
        {
            this.mc.displayGuiScreen(new GuiDispenser(this.inventory, chestInventory));
        }
    }

    public void displayGUIHorse(EntityHorse horse, IInventory horseInventory)
    {
        this.mc.displayGuiScreen(new GuiScreenHorseInventory(this.inventory, horseInventory, horse));
    }

    public void displayGui(IInteractionObject guiOwner)
    {
        String s = guiOwner.getGuiID();

        if ("minecraft:crafting_table".equals(s))
        {
            this.mc.displayGuiScreen(new GuiCrafting(this.inventory, this.worldObj));
        }
        else if ("minecraft:enchanting_table".equals(s))
        {
            this.mc.displayGuiScreen(new GuiEnchantment(this.inventory, this.worldObj, guiOwner));
        }
        else if ("minecraft:anvil".equals(s))
        {
            this.mc.displayGuiScreen(new GuiRepair(this.inventory, this.worldObj));
        }
    }

    public void displayVillagerTradeGui(IMerchant villager)
    {
        this.mc.displayGuiScreen(new GuiMerchant(this.inventory, villager, this.worldObj));
    }

    public void onCriticalHit(Entity entityHit)
    {
        this.mc.effectRenderer.emitParticleAtEntity(entityHit, EnumParticleTypes.CRIT);
    }

    public void onEnchantmentCritical(Entity entityHit)
    {
        this.mc.effectRenderer.emitParticleAtEntity(entityHit, EnumParticleTypes.CRIT_MAGIC);
    }

    public boolean isSneaking()
    {
        Scaffold scaffold = ZeroDayClient.computeObjectFromClass(Scaffold.class);
        boolean flag = this.movementInput != null ? (!scaffold.isEnabled() || !scaffold.downwardSetting.isEnabled()) && this.movementInput.sneak : false;
        return flag && !this.sleeping;
    }

    public void updateEntityActionState()
    {
        super.updateEntityActionState();

        if (this.isCurrentViewEntity())
        {
            this.moveStrafing = MovementInput.moveStrafe;
            this.moveForward = MovementInput.moveForward;
            this.isJumping = this.movementInput.jump;
            this.prevRenderArmYaw = this.renderArmYaw;
            this.prevRenderArmPitch = this.renderArmPitch;
            this.renderArmPitch = (float)((double)this.renderArmPitch + (double)(this.rotationPitch - this.renderArmPitch) * 0.5D);
            this.renderArmYaw = (float)((double)this.renderArmYaw + (double)(this.rotationYaw - this.renderArmYaw) * 0.5D);
        }
    }

    protected boolean isCurrentViewEntity()
    {
        return this.mc.getRenderViewEntity() == this;
    }

    public void onLivingUpdate()
    {
        ZeroDayClient.updateState();
        (new EventEntityPlayerSP()).fire();
        (new EventPlayerLivingUtil(0.0F, 0.0F)).fire();

        if (this.sprintingTicksLeft > 0)
        {
            --this.sprintingTicksLeft;

            if (this.sprintingTicksLeft == 0)
            {
                this.setSprinting(false);
            }
        }

        if (this.sprintToggleTimer > 0)
        {
            --this.sprintToggleTimer;
        }

        this.prevTimeInPortal = this.timeInPortal;

        if (this.inPortal)
        {
            if (this.mc.currentScreen != null && !this.mc.currentScreen.doesGuiPauseGame())
            {
                this.mc.displayGuiScreen((GuiScreen)null);
            }

            if (this.timeInPortal == 0.0F)
            {
                this.mc.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation("portal.trigger"), this.rand.nextFloat() * 0.4F + 0.8F));
            }

            this.timeInPortal += 0.0125F;

            if (this.timeInPortal >= 1.0F)
            {
                this.timeInPortal = 1.0F;
            }

            this.inPortal = false;
        }
        else if (this.isPotionActive(Potion.confusion) && this.getActivePotionEffect(Potion.confusion).getDuration() > 60)
        {
            this.timeInPortal += 0.006666667F;

            if (this.timeInPortal > 1.0F)
            {
                this.timeInPortal = 1.0F;
            }
        }
        else
        {
            if (this.timeInPortal > 0.0F)
            {
                this.timeInPortal -= 0.05F;
            }

            if (this.timeInPortal < 0.0F)
            {
                this.timeInPortal = 0.0F;
            }
        }

        if (this.timeUntilPortal > 0)
        {
            --this.timeUntilPortal;
        }

        boolean flag = this.movementInput.jump;
        boolean flag1 = this.movementInput.sneak;
        float f = 0.8F;
        boolean flag2 = MovementInput.moveForward >= f;
        this.movementInput.updatePlayerMoveState();
        EventPlayerLivingUpdate livingUpdateEvent = (new EventPlayerLivingUpdate()).fire();

        if (this.isUsingItem() && !this.isRiding())
        {
            if (!livingUpdateEvent.isCancelled())
            {
                MovementInput.moveStrafe *= 0.2F;
                MovementInput.moveForward *= 0.2F;
            }

            this.sprintToggleTimer = 0;
        }

        this.pushOutOfBlocks(this.posX - (double)this.width * 0.35D, this.getEntityBoundingBox().minY + 0.5D, this.posZ + (double)this.width * 0.35D);
        this.pushOutOfBlocks(this.posX - (double)this.width * 0.35D, this.getEntityBoundingBox().minY + 0.5D, this.posZ - (double)this.width * 0.35D);
        this.pushOutOfBlocks(this.posX + (double)this.width * 0.35D, this.getEntityBoundingBox().minY + 0.5D, this.posZ - (double)this.width * 0.35D);
        this.pushOutOfBlocks(this.posX + (double)this.width * 0.35D, this.getEntityBoundingBox().minY + 0.5D, this.posZ + (double)this.width * 0.35D);
        boolean flag3 = (float)this.getFoodStats().getFoodLevel() > 6.0F || this.checkPlayerCapabilities(this.capabilities);

        if (this.onGround && !flag1 && !flag2 && MovementInput.moveForward >= f && !this.isSprinting() && flag3 && !this.isUsingItem() && !this.isPotionActive(Potion.blindness))
        {
            if (this.sprintToggleTimer <= 0 && !this.checkKeyBinding(this.mc.gameSettings.keyBindSprint))
            {
                this.sprintToggleTimer = 7;
            }
            else
            {
                this.setSprinting(true);
            }
        }

        if (!this.isSprinting() && MovementInput.moveForward >= f && flag3 && !this.isUsingItem() && !this.isPotionActive(Potion.blindness) && this.checkKeyBinding(this.mc.gameSettings.keyBindSprint))
        {
            this.setSprinting(true);
        }

        if (this.isSprinting() && (MovementInput.moveForward < f || this.isCollidedHorizontally || !flag3))
        {
            Sprint sprint = ZeroDayClient.computeObjectFromClass(Sprint.class);

            if (Sprint.hasThePlayer && sprint.omniSetting.isEnabled())
            {
                if ((this.isCollidedHorizontally || (float)this.getFoodStats().getFoodLevel() < 6.0F || !this.isMoving()) && sprint.omniSetting.isEnabled())
                {
                    this.setSprinting(false);

                    if (this.isMoving())
                    {
                        sprint.resetState2();
                    }
                }
            }
            else
            {
                this.setSprinting(false);

                if (this.isMoving())
                {
                    sprint.resetState2();
                }
            }
        }

        if (this.checkPlayerCapabilities(this.capabilities))
        {
            if (this.mc.playerController.isSpectatorMode())
            {
                if (!this.capabilities.isFlying)
                {
                    this.capabilities.isFlying = true;
                    this.sendPlayerAbilities();
                }
            }
            else if (!flag && this.movementInput.jump)
            {
                if (this.flyToggleTimer == 0)
                {
                    this.flyToggleTimer = 7;
                }
                else
                {
                    this.capabilities.isFlying = !this.capabilities.isFlying;
                    this.sendPlayerAbilities();
                    this.flyToggleTimer = 0;
                }
            }
        }

        if (this.capabilities.isFlying && this.isCurrentViewEntity())
        {
            if (this.movementInput.sneak)
            {
                this.motionY -= (double)(this.capabilities.getFlySpeed() * 3.0F);
            }

            if (this.movementInput.jump)
            {
                this.motionY += (double)(this.capabilities.getFlySpeed() * 3.0F);
            }
        }

        if (this.isRidingHorse())
        {
            if (this.horseJumpPowerCounter < 0)
            {
                ++this.horseJumpPowerCounter;

                if (this.horseJumpPowerCounter == 0)
                {
                    this.horseJumpPower = 0.0F;
                }
            }

            if (flag && !this.movementInput.jump)
            {
                this.horseJumpPowerCounter = -10;
                this.sendHorseJump();
            }
            else if (!flag && this.movementInput.jump)
            {
                this.horseJumpPowerCounter = 0;
                this.horseJumpPower = 0.0F;
            }
            else if (flag)
            {
                ++this.horseJumpPowerCounter;

                if (this.horseJumpPowerCounter < 10)
                {
                    this.horseJumpPower = (float)this.horseJumpPowerCounter * 0.1F;
                }
                else
                {
                    this.horseJumpPower = 0.8F + 2.0F / (float)(this.horseJumpPowerCounter - 9) * 0.1F;
                }
            }
        }
        else
        {
            this.horseJumpPower = 0.0F;
        }

        super.onLivingUpdate();

        if (this.onGround && this.capabilities.isFlying && !this.mc.playerController.isSpectatorMode())
        {
            this.capabilities.isFlying = false;
            this.sendPlayerAbilities();
        }

        (new EventPlayerLivingHelper()).fire();
    }

    @Override
    public void moveEntity(double x, double y, double z)
    {
        EventPlayerMove moveEvent = new EventPlayerMove(x, y, z);
        ZeroDayClient.onPlayerMove(moveEvent);
        moveEvent.fire();

        if (!moveEvent.isCancelled())
        {
            super.moveEntity(moveEvent.x, moveEvent.y, moveEvent.z);
        }
    }

    @Override
    public boolean isEntityInsideOpaqueBlock()
    {
        EventPlayerIsEntity insideEvent = (new EventPlayerIsEntity()).fire();
        return insideEvent.isCancelled() ? false : super.isEntityInsideOpaqueBlock();
    }

    private boolean checkKeyBinding(KeyBinding keyBinding)
    {
        if (!Baritone.hasThePlayer)
        {
            return keyBinding.isKeyDown();
        }
        else
        {
            IBaritone baritone = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().resolveBaritone(this);

            if (baritone == null)
            {
                return keyBinding.isKeyDown();
            }
            else
            {
                SprintStateEvent sprintStateEvent = new SprintStateEvent();
                baritone.getGameEventHandler().onSprintState(sprintStateEvent);

                if (sprintStateEvent.getValueRef() != null)
                {
                    return sprintStateEvent.getValueRef().booleanValue();
                }
                else
                {
                    return baritone != BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore() ? false : keyBinding.isKeyDown();
                }
            }
        }
    }

    private boolean checkPlayerCapabilities(PlayerCapabilities capabilities)
    {
        if (!Baritone.hasThePlayer)
        {
            return capabilities.allowFlying;
        }
        else
        {
            IBaritone baritone = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().resolveBaritone(this);
            return baritone == null ? capabilities.allowFlying : !baritone.getPathingBehavior2().isActive4() && capabilities.allowFlying;
        }
    }

    public void applyLong()
    {
        this.attackTargetEntityWithCurrentItem(new EntityCritFX(this.worldObj, this.posX, this.posY, this.posZ, 0.0D, 0.0D, 0.0D));
    }

    public EventMotionBlockPos fetchEventMotionBlockPos()
    {
        return new EventMotionBlockPos(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
    }

    public void applyEventMotionBlockPos(EventMotionBlockPos pos)
    {
        this.posX = pos.getCoordVal3();
        this.posY = pos.getCoordVal();
        this.posZ = pos.getCoordVal2();
        this.rotationYaw = pos.getFactor();
        this.rotationPitch = pos.getFactor2();
        float halfWidth = this.width / 2.0F;
        float entityHeight = this.height;
        this.setEntityBoundingBox(new AxisAlignedBB(this.posX - (double)halfWidth, this.posY, this.posZ - (double)halfWidth, this.posX + (double)halfWidth, this.posY + (double)entityHeight, this.posZ + (double)halfWidth));
    }

    public static Block computeBlockFromInt(int x, int y, int z)
    {
        return Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(x, y, z)).getBlock();
    }

    public static Block computeBlockFromBlockPos(BlockPos pos)
    {
        return Minecraft.getMinecraft().theWorld.getBlockState(pos).getBlock();
    }

    public static BlockPos computeBlockPosFromBlockPos2(store.intent.zerodevelop.util.BlockPos pos)
    {
        return new BlockPos(pos.getX(), pos.getY(), pos.getZ());
    }

    public store.intent.zerodevelop.util.BlockPos computeBlockPosFromBlockPos(BlockPos pos)
    {
        return new store.intent.zerodevelop.util.BlockPos(pos.getX(), pos.getY(), pos.getZ());
    }

    public Vec3 computeVec3FromVec3(store.intent.zerodevelop.util.Vec3 vec)
    {
        return new Vec3(vec.getX(), vec.getY(), vec.getZ());
    }

    public store.intent.zerodevelop.util.Vec3 computeVec3FromVec32(Vec3 vec)
    {
        return new store.intent.zerodevelop.util.Vec3(vec.xCoord, vec.yCoord, vec.zCoord);
    }

    public ItemStack computeItemStackFromItemStack(store.intent.zerodevelop.util.ItemStack stack)
    {
        return stack == null ? null : (ItemStack)this.entryMap.get(stack.hashCode);
    }

    public store.intent.zerodevelop.util.ItemStack computeItemStackFromItemStack2(ItemStack stack)
    {
        if (stack == null)
        {
            return null;
        }
        else
        {
            String key = "" + stack.hashCode();
            this.entryMap.put(key, stack);
            return new store.intent.zerodevelop.util.ItemStack(Item.getIdFromItem(stack.getItem()), stack.stackSize, stack.getMetadata(), stack.getDisplayName(), key);
        }
    }

    public store.intent.zerodevelop.util.EnumFacing computeEnumFacingFromEnumFacing(EnumFacing facing)
    {
        switch (facing)
        {
            case DOWN:
                return store.intent.zerodevelop.util.EnumFacing.DOWN;
            case UP:
                return store.intent.zerodevelop.util.EnumFacing.UP;
            case NORTH:
                return store.intent.zerodevelop.util.EnumFacing.NORTH;
            case SOUTH:
                return store.intent.zerodevelop.util.EnumFacing.SOUTH;
            case WEST:
                return store.intent.zerodevelop.util.EnumFacing.WEST;
            case EAST:
                return store.intent.zerodevelop.util.EnumFacing.EAST;
            default:
                return null;
        }
    }

    public EnumFacing computeEnumFacingFromEnumFacing2(store.intent.zerodevelop.util.EnumFacing facing)
    {
        switch (facing)
        {
            case DOWN:
                return EnumFacing.DOWN;
            case UP:
                return EnumFacing.UP;
            case NORTH:
                return EnumFacing.NORTH;
            case SOUTH:
                return EnumFacing.SOUTH;
            case WEST:
                return EnumFacing.WEST;
            case EAST:
                return EnumFacing.EAST;
            default:
                return null;
        }
    }

    public C02PacketUseEntity.Action computeC02PacketUseEntityActionFromPacketInteractAction(PacketInteract.Action action)
    {
        switch (action)
        {
            case INTERACT:
                return C02PacketUseEntity.Action.INTERACT;
            case ATTACK:
                return C02PacketUseEntity.Action.ATTACK;
            case INTERACT_AT:
                return C02PacketUseEntity.Action.INTERACT_AT;
            default:
                return null;
        }
    }

    public PacketInteract.Action computePacketInteractActionFromC02PacketUseEntityAction(C02PacketUseEntity.Action action)
    {
        switch (action)
        {
            case INTERACT:
                return PacketInteract.Action.INTERACT;
            case ATTACK:
                return PacketInteract.Action.ATTACK;
            case INTERACT_AT:
                return PacketInteract.Action.INTERACT_AT;
            default:
                return null;
        }
    }

    public C07PacketPlayerDigging.Action computeC07PacketPlayerDiggingActionFromPacketDiggingAction(PacketDigging.Action action)
    {
        switch (action)
        {
            case START_DESTROY_BLOCK:
                return C07PacketPlayerDigging.Action.START_DESTROY_BLOCK;
            case ABORT_DESTROY_BLOCK:
                return C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK;
            case STOP_DESTROY_BLOCK:
                return C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
            case DROP_ALL_ITEMS:
                return C07PacketPlayerDigging.Action.DROP_ALL_ITEMS;
            case DROP_ITEM:
                return C07PacketPlayerDigging.Action.DROP_ITEM;
            case RELEASE_USE_ITEM:
                return C07PacketPlayerDigging.Action.RELEASE_USE_ITEM;
            default:
                return null;
        }
    }

    public PacketDigging.Action computePacketDiggingActionFromC07PacketPlayerDiggingAction(C07PacketPlayerDigging.Action action)
    {
        switch (action)
        {
            case START_DESTROY_BLOCK:
                return PacketDigging.Action.START_DESTROY_BLOCK;
            case ABORT_DESTROY_BLOCK:
                return PacketDigging.Action.ABORT_DESTROY_BLOCK;
            case STOP_DESTROY_BLOCK:
                return PacketDigging.Action.STOP_DESTROY_BLOCK;
            case DROP_ALL_ITEMS:
                return PacketDigging.Action.DROP_ALL_ITEMS;
            case DROP_ITEM:
                return PacketDigging.Action.DROP_ITEM;
            case RELEASE_USE_ITEM:
                return PacketDigging.Action.RELEASE_USE_ITEM;
            default:
                return null;
        }
    }

    public Packet computePacketFromPacket(store.intent.zerodevelop.packet.Packet packet)
    {
        if (packet instanceof PacketAction)
        {
            PacketAction actionPacket = (PacketAction)packet;

            switch (actionPacket.action)
            {
                case START_SNEAKING:
                    return new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SNEAKING);
                case STOP_SNEAKING:
                    return new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SNEAKING);
                case STOP_SLEEPING:
                    return new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SLEEPING);
                case START_SPRINTING:
                    return new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SPRINTING);
                case STOP_SPRINTING:
                    return new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SPRINTING);
                case RIDING_JUMP:
                    return new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.RIDING_JUMP);
                case OPEN_INVENTORY:
                    return new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.OPEN_INVENTORY);
            }
        }

        if (packet instanceof PacketDigging)
        {
            PacketDigging diggingPacket = (PacketDigging)packet;
            return new C07PacketPlayerDigging(this.computeC07PacketPlayerDiggingActionFromPacketDiggingAction(diggingPacket.action), computeBlockPosFromBlockPos2(diggingPacket.position), this.computeEnumFacingFromEnumFacing2(diggingPacket.facing));
        }
        else if (packet instanceof PacketPlace)
        {
            PacketPlace placePacket = (PacketPlace)packet;
            return new C08PacketPlayerBlockPlacement(computeBlockPosFromBlockPos2(placePacket.position), placePacket.placeDirection, this.computeItemStackFromItemStack(placePacket.stack), placePacket.facingX, placePacket.facingY, placePacket.facingZ);
        }
        else if (packet instanceof PacketInteract)
        {
            PacketInteract interactPacket = (PacketInteract)packet;
            C02PacketUseEntity usePacket = new C02PacketUseEntity(Minecraft.getMinecraft().theWorld.getEntityByID(interactPacket.entityId), this.computeC02PacketUseEntityActionFromPacketInteractAction(interactPacket.action));

            if (interactPacket.getHitVec() != null)
            {
                usePacket.hitVec = this.computeVec3FromVec3(interactPacket.getHitVec());
            }

            return usePacket;
        }
        else if (packet instanceof PacketInput)
        {
            PacketInput inputPacket = (PacketInput)packet;
            return new C0CPacketInput(inputPacket.strafeSpeed, inputPacket.forwardSpeed, inputPacket.jumping, inputPacket.sneaking);
        }
        else if (packet instanceof PacketChat)
        {
            PacketChat chatPacket = (PacketChat)packet;
            return new C01PacketChatMessage(chatPacket.message);
        }
        else if (packet instanceof PacketHotbar)
        {
            PacketHotbar hotbarPacket = (PacketHotbar)packet;
            return new C09PacketHeldItemChange(hotbarPacket.slot);
        }
        else if (packet instanceof PacketKeepAlive)
        {
            PacketKeepAlive keepAlivePacket = (PacketKeepAlive)packet;
            return new C00PacketKeepAlive(keepAlivePacket.key);
        }
        else if (packet instanceof PacketSwing)
        {
            return new C0APacketAnimation();
        }
        else if (packet instanceof PacketPlayer)
        {
            PacketPlayer playerPacket = (PacketPlayer)packet;

            if (playerPacket instanceof PacketPlayer.Position)
            {
                return new C03PacketPlayer.C04PacketPlayerPosition(playerPacket.x, playerPacket.y, playerPacket.z, playerPacket.onGround);
            }
            else if (playerPacket instanceof PacketPlayer.Rotation)
            {
                return new C03PacketPlayer.C05PacketPlayerLook(playerPacket.yaw, playerPacket.pitch, playerPacket.onGround);
            }
            else
            {
                return (Packet)(playerPacket instanceof PacketPlayer.PositionRotation ? new C03PacketPlayer.C06PacketPlayerPosLook(playerPacket.x, playerPacket.y, playerPacket.z, playerPacket.yaw, playerPacket.pitch, playerPacket.onGround) : new C03PacketPlayer(playerPacket.onGround));
            }
        }
        else
        {
            return null;
        }
    }

    public store.intent.zerodevelop.packet.Packet computePacketFromPacket2(Packet packet)
    {
        if (packet instanceof S02PacketChat)
        {
            S02PacketChat chatPacket = (S02PacketChat)packet;
            return new store.intent.zerodevelop.packet.server.PacketChat(chatPacket.getChatComponent().getFormattedText());
        }
        else if (packet instanceof S00PacketKeepAlive)
        {
            S00PacketKeepAlive keepAlivePacket = (S00PacketKeepAlive)packet;
            return new store.intent.zerodevelop.packet.server.PacketKeepAlive(keepAlivePacket.getId());
        }
        else if (packet instanceof S2EPacketCloseWindow)
        {
            S2EPacketCloseWindow closePacket = (S2EPacketCloseWindow)packet;
            return new PacketCloseWindow(closePacket.windowId);
        }
        else if (packet instanceof S27PacketExplosion)
        {
            S27PacketExplosion explosionPacket = (S27PacketExplosion)packet;
            ArrayList<store.intent.zerodevelop.util.BlockPos> positions = new ArrayList<store.intent.zerodevelop.util.BlockPos>();

            for (BlockPos pos : explosionPacket.getAffectedBlockPositions())
            {
                positions.add(this.computeBlockPosFromBlockPos(pos));
            }

            return new PacketExplosion(explosionPacket.getX(), explosionPacket.getY(), explosionPacket.getZ(), explosionPacket.getStrength(), positions, explosionPacket.getFloatValue(), explosionPacket.getFloatValue2(), explosionPacket.getFloatValue3());
        }
        else if (packet instanceof S08PacketPlayerPosLook)
        {
            S08PacketPlayerPosLook posLookPacket = (S08PacketPlayerPosLook)packet;
            return new PacketPosition(posLookPacket.getX(), posLookPacket.getY(), posLookPacket.getZ(), posLookPacket.getYaw(), posLookPacket.getPitch(), (short)S08PacketPlayerPosLook.EnumFlags.computeIntFromSet(posLookPacket.getEntrySet()));
        }
        else if (packet instanceof S12PacketEntityVelocity)
        {
            S12PacketEntityVelocity velocityPacket = (S12PacketEntityVelocity)packet;
            return new PacketVelocity(velocityPacket.getEntityID(), velocityPacket.getMotionX(), velocityPacket.getMotionY(), velocityPacket.getMotionZ());
        }
        else if (packet instanceof S03PacketTimeUpdate)
        {
            S03PacketTimeUpdate timePacket = (S03PacketTimeUpdate)packet;
            return new PacketTime(timePacket.getTotalWorldTime(), timePacket.getWorldTime());
        }
        else
        {
            return null;
        }
    }

    public store.intent.zerodevelop.packet.Packet computePacketFromPacket3(Packet packet)
    {
        if (packet instanceof C0BPacketEntityAction)
        {
            C0BPacketEntityAction actionPacket = (C0BPacketEntityAction)packet;

            switch (actionPacket.getAction())
            {
                case START_SNEAKING:
                    return new PacketAction(PacketAction.Action.START_SNEAKING);
                case STOP_SNEAKING:
                    return new PacketAction(PacketAction.Action.STOP_SNEAKING);
                case STOP_SLEEPING:
                    return new PacketAction(PacketAction.Action.STOP_SLEEPING);
                case START_SPRINTING:
                    return new PacketAction(PacketAction.Action.START_SPRINTING);
                case STOP_SPRINTING:
                    return new PacketAction(PacketAction.Action.STOP_SPRINTING);
                case RIDING_JUMP:
                    return new PacketAction(PacketAction.Action.RIDING_JUMP);
                case OPEN_INVENTORY:
                    return new PacketAction(PacketAction.Action.OPEN_INVENTORY);
            }
        }

        if (packet instanceof C07PacketPlayerDigging)
        {
            C07PacketPlayerDigging diggingPacket = (C07PacketPlayerDigging)packet;
            return new PacketDigging(this.computeBlockPosFromBlockPos(diggingPacket.getPosition()), this.computeEnumFacingFromEnumFacing(diggingPacket.getFacing()), this.computePacketDiggingActionFromC07PacketPlayerDiggingAction(diggingPacket.getStatus()));
        }
        else if (packet instanceof C08PacketPlayerBlockPlacement)
        {
            C08PacketPlayerBlockPlacement placePacket = (C08PacketPlayerBlockPlacement)packet;
            return new PacketPlace(this.computeBlockPosFromBlockPos(placePacket.getPosition()), this.computeItemStackFromItemStack2(placePacket.getStack()), placePacket.getPlacedBlockOffsetX(), placePacket.getPlacedBlockOffsetY(), placePacket.getPlacedBlockOffsetZ(), placePacket.getPlacedBlockDirection());
        }
        else if (packet instanceof C02PacketUseEntity)
        {
            C02PacketUseEntity usePacket = (C02PacketUseEntity)packet;
            PacketInteract interactPacket = new PacketInteract(usePacket.getEntityFromWorld(this.mc.theWorld).getEntityId(), this.computePacketInteractActionFromC02PacketUseEntityAction(usePacket.getAction()));

            if (usePacket.getHitVec() != null)
            {
                interactPacket.hitVec = this.computeVec3FromVec32(usePacket.getHitVec());
            }

            return interactPacket;
        }
        else if (packet instanceof C0CPacketInput)
        {
            C0CPacketInput inputPacket = (C0CPacketInput)packet;
            return new PacketInput(inputPacket.strafeSpeed, inputPacket.forwardSpeed, inputPacket.jumping, inputPacket.sneaking);
        }
        else if (packet instanceof C01PacketChatMessage)
        {
            C01PacketChatMessage chatPacket = (C01PacketChatMessage)packet;
            return new PacketChat(chatPacket.getMessage());
        }
        else if (packet instanceof C09PacketHeldItemChange)
        {
            C09PacketHeldItemChange hotbarPacket = (C09PacketHeldItemChange)packet;
            return new PacketHotbar(hotbarPacket.getSlotId());
        }
        else if (packet instanceof C00PacketKeepAlive)
        {
            C00PacketKeepAlive keepAlivePacket = (C00PacketKeepAlive)packet;
            return new PacketKeepAlive(keepAlivePacket.key);
        }
        else if (packet instanceof C0APacketAnimation)
        {
            return new PacketSwing();
        }
        else if (packet instanceof C03PacketPlayer)
        {
            C03PacketPlayer playerPacket = (C03PacketPlayer)packet;

            if (playerPacket instanceof C03PacketPlayer.C04PacketPlayerPosition)
            {
                return new PacketPlayer.Position(playerPacket.getPositionX(), playerPacket.getPositionY(), playerPacket.getPositionZ(), playerPacket.onGround);
            }
            else if (playerPacket instanceof C03PacketPlayer.C05PacketPlayerLook)
            {
                return new PacketPlayer.Rotation(playerPacket.yaw, playerPacket.pitch, playerPacket.onGround);
            }
            else
            {
                return (store.intent.zerodevelop.packet.Packet)(playerPacket instanceof C03PacketPlayer.C06PacketPlayerPosLook ? new PacketPlayer.PositionRotation(playerPacket.getPositionX(), playerPacket.getPositionY(), playerPacket.getPositionZ(), playerPacket.yaw, playerPacket.pitch, playerPacket.onGround) : new PacketPlayer(playerPacket.onGround));
            }
        }
        else
        {
            return null;
        }
    }

    public Packet<INetHandlerPlayClient> computePacketFromPacket4(store.intent.zerodevelop.packet.Packet packet)
    {
        if (packet instanceof PacketChat)
        {
            return null;
        }
        else if (packet instanceof PacketKeepAlive)
        {
            PacketKeepAlive keepAlivePacket = (PacketKeepAlive)packet;
            return new S00PacketKeepAlive(keepAlivePacket.key);
        }
        else if (packet instanceof PacketCloseWindow)
        {
            PacketCloseWindow closePacket = (PacketCloseWindow)packet;
            return new S2EPacketCloseWindow(closePacket.windowId);
        }
        else if (packet instanceof PacketExplosion)
        {
            PacketExplosion explosionPacket = (PacketExplosion)packet;
            ArrayList<BlockPos> positions = new ArrayList<BlockPos>();

            for (store.intent.zerodevelop.util.BlockPos pos : explosionPacket.getAffectedBlockPositions())
            {
                positions.add(computeBlockPosFromBlockPos2(pos));
            }

            return new S27PacketExplosion(explosionPacket.getPosX(), explosionPacket.getPosY(), explosionPacket.getPosZ(), explosionPacket.getStrength(), positions, new Vec3(explosionPacket.getMotionX(), explosionPacket.getMotionY(), explosionPacket.getMotionZ()));
        }
        else if (packet instanceof PacketPosition)
        {
            PacketPosition posPacket = (PacketPosition)packet;
            return new S08PacketPlayerPosLook(posPacket.getX(), posPacket.getY(), posPacket.getZ(), posPacket.getYaw(), posPacket.getPitch(), S08PacketPlayerPosLook.EnumFlags.computeSetFromInt(posPacket.getFlags()));
        }
        else if (packet instanceof PacketVelocity)
        {
            PacketVelocity velocityPacket = (PacketVelocity)packet;
            S12PacketEntityVelocity s12 = new S12PacketEntityVelocity();
            s12.entityID = velocityPacket.getEntityID();
            s12.motionX = velocityPacket.getMotionX();
            s12.motionY = velocityPacket.getMotionY();
            s12.motionZ = velocityPacket.getMotionZ();
            return s12;
        }
        else if (packet instanceof PacketTime)
        {
            PacketTime timePacket = (PacketTime)packet;
            S03PacketTimeUpdate s03 = new S03PacketTimeUpdate();
            s03.totalWorldTime = timePacket.totalWorldTime;
            s03.worldTime = timePacket.worldTime;
            return s03;
        }
        else
        {
            return null;
        }
    }

    @Override
    public void postNotification(String title, String description, long duration, NotificationType type)
    {
        GuiZeroCustomUtil.handleString(title, description, duration, type == NotificationType.INFO ? GuiZeroModeType.INFO : (type == NotificationType.IMPORTANT ? GuiZeroModeType.IMPORTANT : GuiZeroModeType.DEVELOP));
    }

    @Override
    public void gotoPosition(int x, int y, int z)
    {
        BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getCustomGoalProcess2().updateGoal2(new GoalBlock(new BlockPos(x, y, z)));
    }

    @Override
    public void gotoLevel(int level)
    {
        BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getCustomGoalProcess2().updateGoal2(new GoalYLevelHelper(level));
    }

    @Override
    public void moveForward(double distance)
    {
        GoalXZ goal = GoalXZ.resolveGoalXZ(this.mc.thePlayer.getPositionVector(), this.rotationYaw, distance);
        BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getCustomGoalProcess2().updateGoal2(goal);
    }

    @Override
    public void followPlayer(String name)
    {
        Optional<EntityPlayer> target = Optional.empty();

        for (EntityPlayer player : this.mc.theWorld.playerEntities)
        {
            String candidate = player.getName().trim().toLowerCase();

            if (!candidate.equals(this.getName().trim().toLowerCase()) && (candidate.contains(name) || name.contains(candidate)))
            {
                target = Optional.of(player);
            }
        }

        if (target.isPresent())
        {
            Entity entity = (Entity)target.get();
            BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getFollowProcess().setPredicate(entity::equals);
        }
    }

    @Override
    public void setMotionX(double motionX)
    {
        this.motionX = motionX;
    }

    @Override
    public void setMotionY(double motionY)
    {
        this.motionY = motionY;
    }

    @Override
    public void setMotionZ(double motionZ)
    {
        this.motionZ = motionZ;
    }

    @Override
    public void setPosX(double posX)
    {
        this.posX = posX;
    }

    @Override
    public void setPosY(double posY)
    {
        this.posY = posY;
    }

    @Override
    public void setPosZ(double posZ)
    {
        this.posZ = posZ;
    }

    @Override
    public void setRotationYaw(float yaw)
    {
        this.rotationYaw = yaw;
    }

    @Override
    public void setRotationPitch(float pitch)
    {
        this.rotationPitch = pitch;
    }

    @Override
    public float getRotationYaw()
    {
        return this.rotationYaw;
    }

    @Override
    public float getRotationPitch()
    {
        return this.rotationPitch;
    }

    @Override
    public float getFallDistance()
    {
        return this.fallDistance;
    }

    @Override
    public void setFallDistance(float fallDistance)
    {
        this.fallDistance = fallDistance;
    }

    @Override
    public float getStepHeight()
    {
        return this.stepHeight;
    }

    @Override
    public void setStepHeight(float stepHeight)
    {
        this.stepHeight = stepHeight;
    }

    @Override
    public double getMotionX()
    {
        return this.motionX;
    }

    @Override
    public double getMotionY()
    {
        return this.motionY;
    }

    @Override
    public double getMotionZ()
    {
        return this.motionZ;
    }

    @Override
    public double getPosX()
    {
        return this.posX;
    }

    @Override
    public double getPosY()
    {
        return this.posY;
    }

    @Override
    public double getPosZ()
    {
        return this.posZ;
    }

    @Override
    public boolean isDead()
    {
        return this.isDead;
    }

    @Override
    public boolean isOnGround()
    {
        return this.onGround;
    }

    @Override
    public void setOnGround(boolean onGround)
    {
        this.onGround = onGround;
    }

    @Override
    public boolean isNoClip()
    {
        return this.noClip;
    }

    @Override
    public void setNoClip(boolean noClip)
    {
        this.noClip = noClip;
    }

    @Override
    public void setFlying(boolean flying)
    {
        this.capabilities.isFlying = flying;
    }

    @Override
    public boolean getFlying()
    {
        return this.capabilities.isFlying;
    }

    @Override
    public void setFlySpeed(float flySpeed)
    {
        this.capabilities.setFlySpeed(flySpeed);
    }

    @Override
    public float getFlySpeed()
    {
        return this.capabilities.getFlySpeed();
    }

    @Override
    public float getMoveForward()
    {
        return this.moveForward;
    }

    @Override
    public float getMoveStrafing()
    {
        return this.moveStrafing;
    }

    @Override
    public void setMoveForward(float moveForward)
    {
        this.moveForward = moveForward;
    }

    @Override
    public void setMoveStrafing(float moveStrafing)
    {
        this.moveStrafing = moveStrafing;
    }

    @Override
    public void setSpeed(float speed)
    {
        this.motionX = -Math.sin((double)this.getDirection()) * (double)speed;
        this.motionZ = Math.cos((double)this.getDirection()) * (double)speed;
    }

    @Override
    public float getSpeed()
    {
        return (float)Math.hypot(this.mc.thePlayer.motionX, this.mc.thePlayer.motionZ);
    }

    @Override
    public float getDirection()
    {
        float yaw = this.rotationYaw;

        if (this.moveForward < 0.0F)
        {
            yaw += 180.0F;
        }

        float forwardFactor = this.moveForward < 0.0F ? -0.5F : (this.moveForward > 0.0F ? 0.5F : 1.0F);

        if (this.moveStrafing > 0.0F)
        {
            yaw -= 90.0F * forwardFactor;
        }

        if (this.moveStrafing < 0.0F)
        {
            yaw += 90.0F * forwardFactor;
        }

        return (float)((double)yaw * (Math.PI / 180.0D));
    }

    @Override
    public boolean isInLiquid()
    {
        if (Minecraft.getMinecraft().thePlayer == null)
        {
            return false;
        }
        else
        {
            boolean inLiquid = false;
            AxisAlignedBB box = Minecraft.getMinecraft().thePlayer.getEntityBoundingBox();
            int minY = (int)box.minY;

            for (int blockX = MathHelper.floor_double(box.minX); blockX < MathHelper.floor_double(box.maxX) + 1; ++blockX)
            {
                for (int blockZ = MathHelper.floor_double(box.minZ); blockZ < MathHelper.floor_double(box.maxZ) + 1; ++blockZ)
                {
                    Block block = Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(blockX, minY, blockZ)).getBlock();

                    if (block != null && !(block instanceof BlockAir))
                    {
                        if (!(block instanceof BlockLiquid))
                        {
                            return false;
                        }

                        inLiquid = true;
                    }
                }
            }

            return inLiquid;
        }
    }

    @Override
    public boolean isOnLiquid()
    {
        if (Minecraft.getMinecraft().thePlayer == null)
        {
            return false;
        }
        else
        {
            boolean onLiquid = false;
            AxisAlignedBB box = Minecraft.getMinecraft().thePlayer.getEntityBoundingBox();
            int minY = (int)box.offset(0.0D, -0.01D, 0.0D).minY;

            for (int blockX = MathHelper.floor_double(box.minX); blockX < MathHelper.floor_double(box.maxX) + 1; ++blockX)
            {
                for (int blockZ = MathHelper.floor_double(box.minZ); blockZ < MathHelper.floor_double(box.maxZ) + 1; ++blockZ)
                {
                    Block block = Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(blockX, minY, blockZ)).getBlock();

                    if (block != null && !(block instanceof BlockAir))
                    {
                        if (!(block instanceof BlockLiquid))
                        {
                            return false;
                        }

                        onLiquid = true;
                    }
                }
            }

            return onLiquid;
        }
    }

    @Override
    public boolean isMoving()
    {
        return this.moveForward != 0.0F || this.moveStrafing != 0.0F;
    }

    @Override
    public boolean isCollidedHorizontally()
    {
        return this.isCollidedHorizontally;
    }

    @Override
    public boolean isCollidedVertically()
    {
        return this.isCollidedVertically;
    }

    @Override
    public boolean isSwingInProgress()
    {
        return this.isSwingInProgress;
    }

    @Override
    public int getTicksExisted()
    {
        return this.ticksExisted;
    }

    @Override
    public float getHealthLevel()
    {
        return this.getHealth();
    }

    @Override
    public int getFoodLevel()
    {
        return this.getFoodStats().getFoodLevel();
    }

    @Override
    public void sendPacket(store.intent.zerodevelop.packet.Packet packet)
    {
        Packet mcPacket = this.computePacketFromPacket(packet);

        if (mcPacket != null)
        {
            this.sendQueue.getNetworkManager().sendPacket(mcPacket);
        }
    }

    @Override
    public void sendPacketBypassEvent(store.intent.zerodevelop.packet.Packet packet)
    {
        Packet mcPacket = this.computePacketFromPacket(packet);

        if (mcPacket != null)
        {
            this.sendQueue.getNetworkManager().processPacket2(mcPacket);
        }
    }

    @Override
    public int getHurtTime()
    {
        return this.hurtTime;
    }

    @Override
    public boolean isInsideBlock()
    {
        return Phase.isActive();
    }

    @Override
    public void setJumpMovementFactor(float factor)
    {
        this.jumpMovementFactor = factor;
    }

    @Override
    public float getJumpMovementFactor()
    {
        return this.jumpMovementFactor;
    }

    @Override
    public void setTimerSpeed(float speed)
    {
        Timer.timerSpeed = speed;
    }

    @Override
    public float getTimerSpeed()
    {
        return Timer.timerSpeed;
    }

    @Override
    public store.intent.zerodevelop.util.ItemStack getHoldingItem()
    {
        return this.getHeldItem() == null ? null : this.computeItemStackFromItemStack2(this.getHeldItem());
    }

    @Override
    public int getHeldItemId()
    {
        ItemStack stack = Minecraft.getMinecraft().thePlayer.getHeldItem();
        return stack == null ? -1 : Item.getIdFromItem(stack.getItem());
    }

    @Override
    public String getHeldItemName()
    {
        return this.getHeldItem().getDisplayName();
    }

    @Override
    public void syncCurrentPlayItem()
    {
        Minecraft.getMinecraft().playerController.syncCurrentPlayItem();
    }

    @Override
    public void addChatMessage(String message)
    {
        ZeroDayClient.updateString3(message);
    }

    @Override
    public void addChatZeroDayMessage(String message)
    {
        ZeroDayClient.updateString2(message);
    }

    @Override
    public void setItemInUseCount(int count)
    {
        this.itemInUseCount = count;
    }

    @Override
    public void attack(store.intent.zerodevelop.entity.Entity entity)
    {
        Minecraft.getMinecraft().playerController.attackEntity(this, Minecraft.getMinecraft().theWorld.getEntityByID(entity.entityId));
    }

    @Override
    public double getBaseMoveSpeed()
    {
        double speed = 0.2873D;

        if (this.isPotionActive(Potion.moveSpeed))
        {
            speed *= 1.0D + 0.2D * (double)this.getActivePotionEffect(Potion.moveSpeed).getAmplifier();
        }

        return speed;
    }

    @Override
    public int getJumpBoostAmplifier()
    {
        return this.isPotionActive(Potion.jump) ? this.getActivePotionEffect(Potion.jump).getAmplifier() + 1 : 0;
    }

    @Override
    public int getSpeedAmplifier()
    {
        return this.isPotionActive(Potion.moveSpeed) ? this.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1 : 0;
    }

    @Override
    public float[] getRotations(double x, double y, double z, double lastX, double lastY, double lastZ, double eyeOffset, double minYawJitter, double maxYawJitter, double minPitchJitter, double maxPitchJitter)
    {
        double diffX = x + (x - lastX) - this.mc.thePlayer.posX;
        double diffZ = z + (z - lastZ) - this.mc.thePlayer.posZ;
        double diffY = y - 3.5D + eyeOffset - this.mc.thePlayer.posY + (double)this.mc.thePlayer.getEyeHeight();
        double dist = (double)MathHelper.sqrt_double(diffX * diffX + diffZ * diffZ);
        float yaw = (float)Math.toDegrees(-Math.atan(diffX / diffZ));
        float pitch = (float)(-Math.toDegrees(Math.atan(diffY / dist)));
        Random random = new Random();

        if (diffZ < 0.0D && diffX < 0.0D)
        {
            yaw = (float)(90.0D + Math.toDegrees(Math.atan(diffZ / diffX)));
        }
        else if (diffZ < 0.0D && diffX > 0.0D)
        {
            yaw = (float)(-90.0D + Math.toDegrees(Math.atan(diffZ / diffX)));
        }

        return new float[] {(float)this.normalize((double)yaw + (double)(random.nextFloat() - 0.5F) * (maxYawJitter - minYawJitter), -180.0D, 180.0D), (float)this.normalize((double)pitch + (double)(random.nextFloat() - 0.5F) * (maxPitchJitter - minPitchJitter), -90.0D, 90.0D)};
    }

    @Override
    public float[] getRotations(double x, double y, double z, double lastX, double lastY, double lastZ, double eyeOffset)
    {
        return this.getRotations(x, y, z, lastX, lastY, lastZ, eyeOffset, 0.0D, 0.0D, 0.0D, 0.0D);
    }

    @Override
    public float[] getRotationsBlock(double x, double y, double z, store.intent.zerodevelop.util.EnumFacing facing)
    {
        double targetX = x + (facing == store.intent.zerodevelop.util.EnumFacing.WEST ? -0.5D : (facing == store.intent.zerodevelop.util.EnumFacing.EAST ? 0.5D : 0.0D)) + 0.5D;
        double targetY = y + (facing == store.intent.zerodevelop.util.EnumFacing.DOWN ? -0.5D : (facing == store.intent.zerodevelop.util.EnumFacing.UP ? 0.5D : 0.0D)) + 0.25D;
        double targetZ = z + (facing == store.intent.zerodevelop.util.EnumFacing.NORTH ? -0.5D : (facing == store.intent.zerodevelop.util.EnumFacing.SOUTH ? 0.5D : 0.0D)) + 0.5D;
        return this.getRotations(targetX, targetY, targetZ, targetX, targetY, targetZ, 0.5D, 0.0D, 0.0D, 0.0D, 0.0D);
    }

    @Override
    public float[] getRotationsBlockCenter(double x, double y, double z)
    {
        double targetX = x + 0.5D;
        double targetY = y + 0.25D;
        double targetZ = z + 0.5D;
        return this.getRotations(targetX, targetY, targetZ, targetX, targetY, targetZ, 0.5D, 0.0D, 0.0D, 0.0D, 0.0D);
    }

    @Override
    public float[] getRotations(double x, double y, double z, double yawJitter, double pitchJitter)
    {
        return this.getRotations(x, y, z, x, y, z, 0.5D, yawJitter, pitchJitter, yawJitter, pitchJitter);
    }

    @Override
    public float[] getRotations(double x, double y, double z, double eyeOffset)
    {
        return this.getRotations(x, y, z, x, y, z, eyeOffset, 0.0D, 0.0D, 0.0D, 0.0D);
    }

    @Override
    public double normalize(double value, double min, double max)
    {
        double span = max - min;
        double shifted = value - min;
        return shifted - Math.floor(shifted / span) * span + min;
    }
}
