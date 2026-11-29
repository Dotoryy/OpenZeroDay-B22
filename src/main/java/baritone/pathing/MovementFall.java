package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.MovementBase;
import baritone.pathing.MovementDescend;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneRotationUtil;
import baritone.api.movement.MutableMoveResult;
import baritone.api.movement.MovementTarget;
import baritone.api.movement.MovementState;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.MovementStatus;
import intent.zeroday.util.EntityUtilHelper;
import baritone.api.utils.IBaritone;
import baritone.api.utils.PlayerRotation;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;

public final class MovementFall
extends MovementBase {
    private static ItemStack itemStack = new ItemStack(Items.water_bucket);
    private static ItemStack itemStack2 = new ItemStack(Items.bucket);

    private static final BetterBlockPos[] resolveBetterBlockPosArray(BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2) {
        int deltaX = betterBlockPos.getX() - betterBlockPos2.getX();
        int deltaZ = betterBlockPos.getZ() - betterBlockPos2.getZ();
        int deltaY = betterBlockPos.getY() - betterBlockPos2.getY();
        BetterBlockPos[] betterBlockPosArray = new BetterBlockPos[deltaY + 2];
        int value = 0;
        while (value < betterBlockPosArray.length) {
            betterBlockPosArray[value] = new BetterBlockPos(betterBlockPos.getX() - deltaX, betterBlockPos.getY() + 1 - value, betterBlockPos.getZ() - deltaZ);
            ++value;
        }
        return betterBlockPosArray;
    }

    @Override
    public MovementState transformMovementState(MovementState movementState) {
        Vec3i vec3i;
        boolean condition;
        super.transformMovementState(movementState);
        if (movementState.getMovementStatus() != MovementStatus.RUNNING) {
            return movementState;
        }
        BetterBlockPos betterBlockPos = this.playerContext.playerFeet();
        PlayerRotation rotation = BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)EntityUtilHelper.resolveVec32((BlockPos)this.betterBlockPos3), (PlayerRotation)this.playerContext.playerRotations());
        PlayerRotation rotation2 = null;
        Block block = this.playerContext.world().getBlockState((BlockPos)this.betterBlockPos3).getBlock();
        boolean enabled = condition = block == Blocks.water || block == Blocks.flowing_water;
        if (condition) {
            Vec3i vec3i2;
            movementState.resolveMovementState(new MovementTarget(rotation, false));
            if (betterBlockPos.equals((Object)this.betterBlockPos3)) {
                if (!(this.playerContext.player().posY - (double)betterBlockPos.getY() < 0.094)) {
                    // empty if block
                }
                if (!condition) {
                    return movementState.resolveMovementState3(MovementStatus.SUCCESS);
                }
                if (MovementFall.canAcceptIndex3(this.playerContext.player().inventory.getInventorySlotContainItem(itemStack2.getItem()))) {
                    this.playerContext.player().inventory.currentItem = this.playerContext.player().inventory.getInventorySlotContainItem(itemStack2.getItem());
                    if (this.playerContext.player().motionY >= 0.0) {
                        return movementState.resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
                    }
                    return movementState;
                }
                if (this.playerContext.player().motionY >= 0.0) {
                    return movementState.resolveMovementState3(MovementStatus.SUCCESS);
                }
            }
            Vec3 vec3 = EntityUtilHelper.resolveVec32((BlockPos)this.betterBlockPos3);
            if (Math.abs(this.playerContext.player().posX + this.playerContext.player().motionX - vec3.xCoord) > 0.1 || Math.abs(this.playerContext.player().posZ + this.playerContext.player().motionZ - vec3.zCoord) > 0.1) {
                if (!this.playerContext.player().onGround && Math.abs(this.playerContext.player().motionY) > 0.4) {
                    movementState.resolveMovementState2(BaritoneInput.SNEAK, true);
                }
                movementState.resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
            }
            if ((vec3i2 = (Vec3i)Optional.ofNullable(this.getEnumFacing()).map(EnumFacing::getDirectionVec).orElse(null)) == null) {
                vec3i2 = this.betterBlockPos.subtract((Vec3i)this.betterBlockPos3);
            } else {
                double amountD = Math.abs((double)vec3i2.getX() * (vec3.xCoord - (double)vec3i2.getX() / 2.0 - this.playerContext.player().posX)) + Math.abs((double)vec3i2.getZ() * (vec3.zCoord - (double)vec3i2.getZ() / 2.0 - this.playerContext.player().posZ));
                if (amountD < 0.6) {
                    movementState.resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
                } else if (!this.playerContext.player().onGround) {
                    movementState.resolveMovementState2(BaritoneInput.SNEAK, false);
                }
            }
            Vec3 vec32 = new Vec3(vec3.xCoord + 0.125 * (double)vec3i2.getX(), vec3.yCoord, vec3.zCoord + 0.125 * (double)vec3i2.getZ());
            movementState.resolveMovementState(new MovementTarget(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)vec32, (PlayerRotation)this.playerContext.playerRotations()), false));
            return movementState;
        }
        if (this.isActive4() && !betterBlockPos.equals((Object)this.betterBlockPos3)) {
            if (!MovementFall.canAcceptIndex3(this.playerContext.player().inventory.getInventorySlotContainItem(itemStack.getItem())) || this.playerContext.world().provider.isHellWorld) {
                return movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
            }
            if (this.playerContext.player().posY - (double)this.betterBlockPos3.getY() < this.playerContext.playerController().getDistance() && !this.playerContext.player().onGround) {
                this.playerContext.player().inventory.currentItem = this.playerContext.player().inventory.getInventorySlotContainItem(itemStack.getItem());
                rotation2 = new PlayerRotation(rotation.getYaw(), 90.0f);
                if (this.playerContext.canAcceptBlockPos((BlockPos)this.betterBlockPos3) || this.playerContext.canAcceptBlockPos((BlockPos)this.betterBlockPos3.downPos())) {
                    movementState.resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
                }
            }
        }
        if (rotation2 != null) {
            movementState.resolveMovementState(new MovementTarget(rotation2, true));
        } else {
            movementState.resolveMovementState(new MovementTarget(rotation, false));
        }
        if (betterBlockPos.equals((Object)this.betterBlockPos3) && this.playerContext.player().posY - (double)betterBlockPos.getY() < 0.094) {
            if (!condition) {
                return movementState.resolveMovementState3(MovementStatus.SUCCESS);
            }
            if (MovementFall.canAcceptIndex3(this.playerContext.player().inventory.getInventorySlotContainItem(itemStack2.getItem()))) {
                this.playerContext.player().inventory.currentItem = this.playerContext.player().inventory.getInventorySlotContainItem(itemStack2.getItem());
                if (this.playerContext.player().motionY >= 0.0) {
                    return movementState.resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
                }
                return movementState;
            }
            if (this.playerContext.player().motionY >= 0.0) {
                return movementState.resolveMovementState3(MovementStatus.SUCCESS);
            }
        }
        Vec3 vec3 = EntityUtilHelper.resolveVec32((BlockPos)this.betterBlockPos3);
        if (Math.abs(this.playerContext.player().posX + this.playerContext.player().motionX - vec3.xCoord) > 0.1 || Math.abs(this.playerContext.player().posZ + this.playerContext.player().motionZ - vec3.zCoord) > 0.1) {
            if (!this.playerContext.player().onGround && Math.abs(this.playerContext.player().motionY) > 0.4) {
                movementState.resolveMovementState2(BaritoneInput.SNEAK, true);
            }
            movementState.resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
        }
        if ((vec3i = (Vec3i)Optional.ofNullable(this.getEnumFacing()).map(EnumFacing::getDirectionVec).orElse(null)) == null) {
            vec3i = this.betterBlockPos.subtract((Vec3i)this.betterBlockPos3);
        } else {
            double amountD2 = Math.abs((double)vec3i.getX() * (vec3.xCoord - (double)vec3i.getX() / 2.0 - this.playerContext.player().posX)) + Math.abs((double)vec3i.getZ() * (vec3.zCoord - (double)vec3i.getZ() / 2.0 - this.playerContext.player().posZ));
            if (amountD2 < 0.6) {
                movementState.resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
            } else if (!this.playerContext.player().onGround) {
                movementState.resolveMovementState2(BaritoneInput.SNEAK, false);
            }
        }
        if (rotation2 == null) {
            Vec3 vec33 = new Vec3(vec3.xCoord + 0.125 * (double)vec3i.getX(), vec3.yCoord, vec3.zCoord + 0.125 * (double)vec3i.getZ());
            movementState.resolveMovementState(new MovementTarget(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)vec33, (PlayerRotation)this.playerContext.playerRotations()), false));
        }
        return movementState;
    }

    private EnumFacing getEnumFacing() {
        int value = 0;
        while (value < 15) {
            IBlockState iBlockState = this.playerContext.world().getBlockState((BlockPos)this.playerContext.playerFeet().downBy(value));
            if (iBlockState.getBlock() == Blocks.ladder) {
                return (EnumFacing)iBlockState.getValue((IProperty)BlockLadder.FACING);
            }
            ++value;
        }
        return null;
    }

    public MovementFall(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2) {
        super(baritone, betterBlockPos, betterBlockPos2, MovementFall.resolveBetterBlockPosArray(betterBlockPos, betterBlockPos2));
    }

    private boolean isActive4() {
        CalculationContext calcContext = new CalculationContext(this.baritone);
        MutableMoveResult mutableMoveResult = new MutableMoveResult();
        return MovementDescend.canAcceptCalculationContext2(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ, this.betterBlockPos3.blockX, this.betterBlockPos3.blockZ, 0.0, calcContext.resolveBlockState(this.betterBlockPos3.blockX, this.betterBlockPos.blockY - 2, this.betterBlockPos3.blockZ), mutableMoveResult);
    }

    @Override
    protected Set<BetterBlockPos> getSet2() {
        HashSet<BetterBlockPos> set = new HashSet<BetterBlockPos>();
        set.add(this.betterBlockPos);
        int value = this.betterBlockPos.blockY - this.betterBlockPos3.blockY;
        while (value >= 0) {
            set.add(this.betterBlockPos3.upBy(value));
            --value;
        }
        return set;
    }

    @Override
    public boolean canAcceptMovementState2(MovementState movementState) {
        return this.playerContext.playerFeet().equals((Object)this.betterBlockPos) || movementState.getMovementStatus() != MovementStatus.RUNNING;
    }

    public static final boolean canAcceptIndex3(int value) {
        return value >= 0 && value < 9;
    }

    @Override
    public double resolveDistance4(CalculationContext calcContext) {
        MutableMoveResult mutableMoveResult = new MutableMoveResult();
        MovementDescend.handleCalculationContext(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ, this.betterBlockPos3.blockX, this.betterBlockPos3.blockZ, mutableMoveResult);
        if (mutableMoveResult.destY != this.betterBlockPos3.blockY) {
            return 1000000.0;
        }
        return mutableMoveResult.cost;
    }

    @Override
    protected boolean canAcceptMovementState(MovementState movementState) {
        if (movementState.getMovementStatus() == MovementStatus.WAITING) {
            return true;
        }
        int value = 0;
        while (value < 4 && value < this.betterBlockPosArray.length) {
            if (!MovementHelper.canAcceptPlayerContext9(this.playerContext, this.betterBlockPosArray[value])) {
                return super.canAcceptMovementState(movementState);
            }
            ++value;
        }
        return true;
    }
}

