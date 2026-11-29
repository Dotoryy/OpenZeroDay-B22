package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.BaritoneCore;
import baritone.pathing.MovementBase;
import com.google.common.base.Predicate;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.player.AutoEat;
import intent.zeroday.module.impl.player.Baritone;
import intent.zeroday.module.impl.player.Scaffold;
import baritone.api.utils.IPlayerContext;
import baritone.api.movement.BlockStateInterface;
import baritone.api.utils.BaritoneEntityPlayerSP;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneRotationUtil;
import baritone.api.movement.ActionCostValues;
import baritone.api.movement.MovementTarget;
import baritone.api.movement.MovementState;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.MovementStatus;
import intent.zeroday.util.EntityUtilHelper;
import baritone.api.utils.IBaritone;
import intent.zeroday.util.MovingObjectPositionUtil;
import baritone.api.utils.PlayerRotation;
import java.util.List;
import java.util.Optional;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraft.block.BlockEndPortal;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLilyPad;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public interface MovementHelper
extends BaritoneHelperCore,
ActionCostValues {
    public static final PropertyDirection facingPropertyDirection = PropertyDirection.create((String)"facing", (Predicate)EnumFacing.Plane.HORIZONTAL);

    public static boolean canAcceptBlock(Block block) {
        return block == Blocks.flowing_water || block == Blocks.water;
    }

    public static boolean canAcceptPlayerContext(IPlayerContext playerContext, BlockPos blockPos) {
        return BlockStateInterface.resolveBlock((IPlayerContext)playerContext, (BlockPos)blockPos) instanceof BlockLiquid;
    }

    public static boolean canAcceptBlockState(IBlockState iBlockState) {
        Block block = iBlockState.getBlock();
        Material material = iBlockState.getBlock().getMaterial();
        return block == Blocks.fire || material == Material.air || material == Material.water || material == Material.lava;
    }

    public static boolean canAcceptBlockStateInterface(BlockStateInterface blockStateInterface, int posX, int posY, int posZ) {
        return MovementHelper.canAcceptBlockStateInterface3(blockStateInterface, posX, posY, posZ, blockStateInterface.resolveBlockState(posX, posY, posZ));
    }

    public static boolean canAcceptBlock2(Block block) {
        return block instanceof BlockLiquid || block instanceof BlockDynamicLiquid || block == Blocks.cactus || block == Blocks.fire || block == Blocks.end_portal || block == Blocks.web;
    }

    public static boolean canAcceptBlockPos(BlockPos blockPos, IBlockState iBlockState, BlockPos blockPos2, PropertyBool propertyBool) {
        EnumFacing.Axis axis;
        if (blockPos2.equals((Object)blockPos)) {
            return false;
        }
        EnumFacing.Axis axis2 = ((EnumFacing)iBlockState.getValue((IProperty)facingPropertyDirection)).getAxis();
        boolean value = (Boolean)iBlockState.getValue((IProperty)propertyBool);
        if (blockPos2.north().equals((Object)blockPos) || blockPos2.south().equals((Object)blockPos)) {
            axis = EnumFacing.Axis.Z;
        } else {
            if (!blockPos2.east().equals((Object)blockPos) && !blockPos2.west().equals((Object)blockPos)) {
                return true;
            }
            axis = EnumFacing.Axis.X;
        }
        return axis2 == axis == value;
    }

    public static boolean canAcceptBlockState2(IBlockState iBlockState) {
        Block block = iBlockState.getBlock();
        if (block == Blocks.air) {
            return true;
        }
        if (!(block == Blocks.fire || block == Blocks.tripwire || block == Blocks.web || block == Blocks.vine || block == Blocks.ladder || block == Blocks.cocoa || block instanceof BlockDoor || block instanceof BlockFenceGate || block instanceof BlockSnow || block instanceof BlockLiquid || block instanceof BlockTrapDoor || block instanceof BlockEndPortal || block instanceof BlockSkull)) {
            return block.isPassable(null, null);
        }
        return false;
    }

    public static boolean canAcceptIndex(int posX, int posY, int posZ, IBlockState iBlockState, BlockStateInterface blockStateInterface) {
        Block block = iBlockState.getBlock();
        if (block == Blocks.air || MovementHelper.canAcceptBlock(block)) {
            return true;
        }
        if (block instanceof BlockSnow) {
            if (!blockStateInterface.canAcceptIndex2(posX, posZ)) {
                return true;
            }
            return (Integer)iBlockState.getValue((IProperty)BlockSnow.LAYERS) == 1;
        }
        if (!(block instanceof BlockDoublePlant)) {
            return iBlockState.getBlock().getMaterial().isReplaceable();
        }
        BlockDoublePlant.EnumPlantType enumPlantType = (BlockDoublePlant.EnumPlantType)iBlockState.getValue((IProperty)BlockDoublePlant.VARIANT);
        return enumPlantType == BlockDoublePlant.EnumPlantType.FERN || enumPlantType == BlockDoublePlant.EnumPlantType.GRASS;
    }

    public static void handlePlayerContext(IPlayerContext playerContext, IBlockState iBlockState, BaritoneEntityPlayerSP baritoneEntityPlayerSP) {
        playerContext.player().inventory.currentItem = baritoneEntityPlayerSP.resolveByte(iBlockState.getBlock());
    }

    public static boolean canAcceptBlockState3(IBlockState iBlockState) {
        return iBlockState.getBlock() instanceof BlockSlab && !((BlockSlab)iBlockState.getBlock()).isDouble() && iBlockState.getValue((IProperty)BlockSlab.HALF) == BlockSlab.EnumBlockHalf.BOTTOM;
    }

    public static boolean canAcceptPlayerContext2(IPlayerContext playerContext, BlockPos blockPos) {
        return MovementHelper.canAcceptBlock(BlockStateInterface.resolveBlock((IPlayerContext)playerContext, (BlockPos)blockPos));
    }

    public static Inner1 resolveMovementHelperInner1(MovementState movementState, IBaritone baritone, BlockPos blockPos, boolean enabled) {
        IPlayerContext playerContext = baritone.getBaritoneApiUtil();
        Optional optional = BaritoneRotationUtil.resolveOptional2((IPlayerContext)playerContext, (BlockPos)blockPos);
        boolean enabled2 = false;
        if (optional.isPresent()) {
            movementState.resolveMovementState(new MovementTarget((PlayerRotation)optional.get(), true));
            enabled2 = true;
        }
        int value = 0;
        while (value < 5) {
            BlockPos blockPos2 = blockPos.offset(MovementBase.enumFacingArray[value]);
            if (MovementHelper.canAcceptPlayerContext4(playerContext, blockPos2)) {
                if (!((BaritoneCore)baritone).getBaritoneItemStackUtil().canAcceptFlag(false, blockPos.getX(), blockPos.getY(), blockPos.getZ())) {
                    BaritoneHelperCore.a_.updateString("bb pls get me some blocks. dirt, netherrack, cobble");
                    movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
                    return Inner1.NO_OPTION;
                }
                double amountD = ((double)(blockPos.getX() + blockPos2.getX()) + 1.0) * 0.5;
                double amountD2 = ((double)(blockPos.getY() + blockPos2.getY()) + 1.0) * 0.5;
                double amountD3 = ((double)(blockPos.getZ() + blockPos2.getZ()) + 1.0) * 0.5;
                PlayerRotation rotation = BaritoneRotationUtil.resolvePlayerRotation3((Vec3)playerContext.playerHead(), (Vec3)new Vec3(amountD, amountD2, amountD3), (PlayerRotation)playerContext.playerRotations());
                MovingObjectPosition movingObjectPosition = MovingObjectPositionUtil.resolveMovingObjectPosition((Entity)playerContext.player(), (PlayerRotation)rotation, (double)playerContext.playerController().getDistance());
                if (movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK && movingObjectPosition.getBlockPos().equals((Object)blockPos2) && movingObjectPosition.getBlockPos().offset(movingObjectPosition.sideHit).equals((Object)blockPos)) {
                    movementState.resolveMovementState(new MovementTarget(rotation, true));
                    enabled2 = true;
                    if (!enabled) break;
                }
            }
            ++value;
        }
        if (playerContext.getOptional().isPresent()) {
            BlockPos blockPos3 = (BlockPos)playerContext.getOptional().get();
            EnumFacing enumFacing = playerContext.objectMouseOver().sideHit;
            if (blockPos3.equals((Object)blockPos) || MovementHelper.canAcceptPlayerContext4(playerContext, blockPos3) && blockPos3.offset(enumFacing).equals((Object)blockPos)) {
                ((BaritoneCore)baritone).getBaritoneItemStackUtil().canAcceptFlag(true, blockPos.getX(), blockPos.getY(), blockPos.getZ());
                return Inner1.READY_TO_PLACE;
            }
        }
        if (enabled2) {
            ((BaritoneCore)baritone).getBaritoneItemStackUtil().canAcceptFlag(true, blockPos.getX(), blockPos.getY(), blockPos.getZ());
            return Inner1.WAITING;
        }
        return Inner1.NO_OPTION;
    }

    public static boolean canAcceptBlockStateInterface2(BlockStateInterface blockStateInterface, int posX, int posY, int posZ, IBlockState iBlockState) {
        Block block = iBlockState.getBlock();
        if (block == Blocks.air) {
            return true;
        }
        if (block == Blocks.fire || block == Blocks.tripwire || block == Blocks.web || block == Blocks.end_portal || block == Blocks.cocoa || block instanceof BlockSkull || block instanceof BlockTrapDoor) {
            return false;
        }
        if (((List)BaritoneCore.getBaritoneSettings().blocksToAvoid.value).contains(block)) {
            return false;
        }
        if (block instanceof BlockDoor || block instanceof BlockFenceGate) {
            return block != Blocks.iron_door;
        }
        if (block == Blocks.carpet) {
            return MovementHelper.canAcceptBlockStateInterface(blockStateInterface, posX, posY - 1, posZ);
        }
        if (block instanceof BlockSnow) {
            if (!blockStateInterface.canAcceptIndex2(posX, posZ)) {
                return true;
            }
            if ((Integer)iBlockState.getValue((IProperty)BlockSnow.LAYERS) >= 3) {
                return false;
            }
            return MovementHelper.canAcceptBlockStateInterface(blockStateInterface, posX, posY - 1, posZ);
        }
        if (MovementHelper.canAcceptIndex2(posX, posY, posZ, iBlockState, blockStateInterface)) {
            return false;
        }
        if (!(block instanceof BlockLiquid)) {
            return block.isPassable(null, null);
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().assumeWalkOnWater.value).booleanValue()) {
            return false;
        }
        IBlockState iBlockState2 = blockStateInterface.resolveBlockState(posX, posY + 1, posZ);
        if (iBlockState2.getBlock() instanceof BlockLiquid || iBlockState2.getBlock() instanceof BlockLilyPad) {
            return false;
        }
        return block == Blocks.water || block == Blocks.flowing_water;
    }

    public static boolean canAcceptBlock3(Block block) {
        return block == Blocks.flowing_lava || block == Blocks.lava;
    }

    public static boolean canAcceptPlayerContext3(IPlayerContext playerContext, BetterBlockPos betterBlockPos, IBlockState iBlockState) {
        return MovementHelper.canAcceptBlockStateInterface3(new BlockStateInterface(playerContext), betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, iBlockState);
    }

    public static boolean canAcceptBlockStateInterface3(BlockStateInterface blockStateInterface, int posX, int posY, int posZ, IBlockState state2) {
        Block block2 = state2.getBlock();
        if (block2 == Blocks.air) {
            if (!((Baritone)ZeroDayClient.computeObjectFromClass(Baritone.class)).assumeScaffoldSetting.isActive()) {
                return false;
            }
            boolean enabled = true;
            int value = 0;
            int value2 = posY + 1;
            while (value2 > 0) {
                Block block3 = MovementHelper.c_.theWorld.getBlockState(new BlockPos(posX, value2, posZ)).getBlock();
                if (block3 instanceof BlockAir || block3 instanceof BlockVine || block3 instanceof BlockLadder || block3 instanceof BlockLiquid) {
                    ++value;
                    --value2;
                    continue;
                }
                enabled = false;
                break;
            }
            boolean condition = enabled && KillAura.entityLivingBase2 == null && !AutoEat.hasKeyBindUseItem && (!Scaffold.hasHotbarSlot || MovementHelper.c_.thePlayer.getPosition().getY() - 1 <= posY);
            return condition;
        }
        if (state2.getBlock().isBlockNormalCube()) {
            return true;
        }
        if (block2 == Blocks.ladder || block2 == Blocks.vine && ((Boolean)BaritoneCore.getBaritoneSettings().allowVines.value).booleanValue()) {
            return true;
        }
        if (block2 == Blocks.farmland) {
            return true;
        }
        if (block2 == Blocks.ender_chest || block2 == Blocks.chest) {
            return true;
        }
        if (MovementHelper.canAcceptBlock(block2)) {
            Block block4 = blockStateInterface.resolveBlockState(posX, posY + 1, posZ).getBlock();
            if (block4 == Blocks.waterlily || block4 == Blocks.carpet) {
                return true;
            }
            if (!MovementHelper.canAcceptIndex2(posX, posY, posZ, state2, blockStateInterface) && block2 != Blocks.flowing_water) {
                return MovementHelper.canAcceptBlock(block4) ^ (Boolean)BaritoneCore.getBaritoneSettings().assumeWalkOnWater.value;
            }
            return MovementHelper.canAcceptBlock(block4) && !(Boolean)BaritoneCore.getBaritoneSettings().assumeWalkOnWater.value;
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().assumeWalkOnLava.value).booleanValue() && MovementHelper.canAcceptBlock3(block2) && !MovementHelper.canAcceptIndex2(posX, posY, posZ, state2, blockStateInterface)) {
            return true;
        }
        if (block2 == Blocks.glass || block2 == Blocks.stained_glass) {
            return true;
        }
        if (!(block2 instanceof BlockSlab)) {
            return block2 instanceof BlockStairs;
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().allowWalkOnBottomSlab.value).booleanValue()) {
            return true;
        }
        if (((BlockSlab)block2).isDouble()) {
            return true;
        }
        return state2.getValue((IProperty)BlockSlab.HALF) != BlockSlab.EnumBlockHalf.BOTTOM;
    }

    public static boolean canAcceptBlockStateInterface4(BlockStateInterface blockStateInterface, int posX, int posY, int posZ) {
        return MovementHelper.canAcceptBlockStateInterface9(blockStateInterface, posX, posY, posZ, blockStateInterface.resolveBlockState(posX, posY, posZ));
    }

    public static boolean canAcceptPlayerContext4(IPlayerContext playerContext, BlockPos blockPos) {
        return MovementHelper.canAcceptBlockStateInterface6(new BlockStateInterface(playerContext), blockPos);
    }

    public static boolean canAcceptBlockStateInterface5(BlockStateInterface blockStateInterface, int posX, int posY, int posZ, boolean enabled) {
        IBlockState iBlockState = blockStateInterface.resolveBlockState(posX, posY, posZ);
        Block block = iBlockState.getBlock();
        if (!enabled && block instanceof BlockFalling && ((Boolean)BaritoneCore.getBaritoneSettings().avoidUpdatingFallingBlocks.value).booleanValue() && MovementHelper.canAcceptBlockState(blockStateInterface.resolveBlockState(posX, posY - 1, posZ))) {
            return true;
        }
        return block instanceof BlockLiquid;
    }

    public static boolean canAcceptPlayerContext5(IPlayerContext playerContext, BetterBlockPos betterBlockPos) {
        return MovementHelper.canAcceptBlockStateInterface(new BlockStateInterface(playerContext), betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ);
    }

    public static double resolveDistance(CalculationContext calcContext, int posX, int posY, int posZ, IBlockState iBlockState, boolean enabled) {
        IBlockState iBlockState2;
        double amountD;
        Block block = iBlockState.getBlock();
        if (MovementHelper.canAcceptBlockStateInterface2(calcContext.blockStateInterface, posX, posY, posZ, iBlockState)) {
            return 0.0;
        }
        if (block instanceof BlockLiquid) {
            return 1000000.0;
        }
        double amountD2 = calcContext.resolveDistance2(posX, posY, posZ);
        if (amountD2 >= 1000000.0) {
            return 1000000.0;
        }
        if (MovementHelper.canAcceptBlockStateInterface8(calcContext.blockStateInterface, posX, posY, posZ, iBlockState)) {
            return 1000000.0;
        }
        double amountD3 = amountD = block == Blocks.bedrock ? 0.0 : Math.max(0.0, calcContext.baritoneEntityPlayerSP.resolveDistance(iBlockState)) + 0.01;
        if (amountD <= 0.0) {
            return 1000000.0;
        }
        double amountD4 = 1.0 / amountD;
        double amountD5 = amountD4 + calcContext.value7;
        double amountD6 = amountD5 * amountD2;
        if (enabled && (iBlockState2 = calcContext.resolveBlockState(posX, posY + 1, posZ)).getBlock() instanceof BlockFalling) {
            amountD6 += MovementHelper.resolveDistance(calcContext, posX, posY + 1, posZ, iBlockState2, true);
        }
        return amountD6;
    }

    public static boolean canAcceptBlockState4(IBlockState iBlockState) {
        return iBlockState.getBlock() instanceof BlockLiquid && (Integer)iBlockState.getValue((IProperty)BlockLiquid.LEVEL) != 0;
    }

    public static boolean canAcceptPlayerContext6(IPlayerContext playerContext, BlockPos blockPos, BlockPos blockPos2) {
        if (blockPos2.equals((Object)blockPos)) {
            return false;
        }
        IBlockState iBlockState = BlockStateInterface.resolveBlockState3((IPlayerContext)playerContext, (BlockPos)blockPos);
        if (!(iBlockState.getBlock() instanceof BlockDoor)) {
            return true;
        }
        return MovementHelper.canAcceptBlockPos(blockPos, iBlockState, blockPos2, BlockDoor.OPEN);
    }

    public static boolean canAcceptPlayerContext7(IPlayerContext playerContext, BlockPos blockPos, BlockPos blockPos2) {
        if (blockPos2.equals((Object)blockPos)) {
            return false;
        }
        IBlockState iBlockState = BlockStateInterface.resolveBlockState3((IPlayerContext)playerContext, (BlockPos)blockPos);
        if (!(iBlockState.getBlock() instanceof BlockFenceGate)) {
            return true;
        }
        return (Boolean)iBlockState.getValue((IProperty)BlockFenceGate.OPEN);
    }

    public static boolean canAcceptCalculationContext(CalculationContext calcContext, int posX, int posY, int posZ) {
        return MovementHelper.canAcceptBlockState2(calcContext.resolveBlockState(posX, posY, posZ));
    }

    public static boolean canAcceptBlockStateInterface6(BlockStateInterface blockStateInterface, BlockPos blockPos) {
        return MovementHelper.canAcceptBlockStateInterface4(blockStateInterface, blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public static void handlePlayerContext2(IPlayerContext playerContext, MovementState movementState, BlockPos blockPos) {
        movementState.resolveMovementState(new MovementTarget(new PlayerRotation(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)playerContext.playerHead(), (Vec3)EntityUtilHelper.resolveVec32((BlockPos)blockPos), (PlayerRotation)playerContext.playerRotations()).getYaw(), playerContext.player().horseJumpPower), false)).resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
    }

    public static boolean canAcceptBlockStateInterface7(BlockStateInterface blockStateInterface, int posX, int posY, int posZ) {
        return MovementHelper.canAcceptBlockStateInterface2(blockStateInterface, posX, posY, posZ, blockStateInterface.resolveBlockState(posX, posY, posZ));
    }

    public static boolean canAcceptBlockStateInterface8(BlockStateInterface blockStateInterface, int posX, int posY, int posZ, IBlockState iBlockState) {
        Block block = iBlockState.getBlock();
        return block == Blocks.ice || block instanceof BlockSilverfish || MovementHelper.canAcceptBlockStateInterface5(blockStateInterface, posX, posY + 1, posZ, true) || MovementHelper.canAcceptBlockStateInterface5(blockStateInterface, posX + 1, posY, posZ, false) || MovementHelper.canAcceptBlockStateInterface5(blockStateInterface, posX - 1, posY, posZ, false) || MovementHelper.canAcceptBlockStateInterface5(blockStateInterface, posX, posY, posZ + 1, false) || MovementHelper.canAcceptBlockStateInterface5(blockStateInterface, posX, posY, posZ - 1, false);
    }

    public static boolean canAcceptIndex2(int posX, int posY, int posZ, IBlockState iBlockState, BlockStateInterface blockStateInterface) {
        if (!(iBlockState.getBlock() instanceof BlockLiquid)) {
            return false;
        }
        if ((Integer)iBlockState.getValue((IProperty)BlockLiquid.LEVEL) != 0) {
            return true;
        }
        return MovementHelper.canAcceptBlockState4(blockStateInterface.resolveBlockState(posX + 1, posY, posZ)) || MovementHelper.canAcceptBlockState4(blockStateInterface.resolveBlockState(posX - 1, posY, posZ)) || MovementHelper.canAcceptBlockState4(blockStateInterface.resolveBlockState(posX, posY, posZ + 1)) || MovementHelper.canAcceptBlockState4(blockStateInterface.resolveBlockState(posX, posY, posZ - 1));
    }

    public static double resolveDistance2(CalculationContext calcContext, int posX, int posY, int posZ, boolean enabled) {
        return MovementHelper.resolveDistance(calcContext, posX, posY, posZ, calcContext.resolveBlockState(posX, posY, posZ), enabled);
    }

    public static void handlePlayerContext3(IPlayerContext playerContext, IBlockState iBlockState) {
        MovementHelper.handlePlayerContext(playerContext, iBlockState, new BaritoneEntityPlayerSP(playerContext.player()));
    }

    public static boolean canAcceptPlayerContext8(IPlayerContext playerContext, BlockPos blockPos) {
        return MovementHelper.canAcceptBlockStateInterface(new BlockStateInterface(playerContext), blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public static boolean canAcceptBlockStateInterface9(BlockStateInterface blockStateInterface, int posX, int posY, int posZ, IBlockState iBlockState) {
        return iBlockState.getBlock().isBlockNormalCube() || iBlockState.getBlock().isFullBlock() || iBlockState.getBlock() == Blocks.glass || iBlockState.getBlock() == Blocks.stained_glass;
    }

    public static boolean canAcceptPlayerContext9(IPlayerContext playerContext, BetterBlockPos betterBlockPos) {
        return MovementHelper.canAcceptBlockStateInterface7(new BlockStateInterface(playerContext), betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ);
    }

    public static enum Inner1 {
        READY_TO_PLACE,
        WAITING,
        NO_OPTION;

    }
}

