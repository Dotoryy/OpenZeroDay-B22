package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementBase;
import baritone.pathing.MovementDiagonal;
import baritone.pathing.MovementAscend;
import baritone.pathing.MovementDescend;
import baritone.pathing.MovementParkour;
import baritone.pathing.MovementPillar;
import baritone.pathing.MovementDownward;
import baritone.pathing.MovementFall;
import baritone.pathing.MovementTraverse;
import baritone.api.movement.CalculationContext;
import baritone.api.movement.MutableMoveResult;
import net.minecraft.util.EnumFacing;

public enum Moves {
    DOWNWARD(0, -1, 0){

        @Override
        public double resolveDistance(CalculationContext calcContext, int posX2, int posY2, int posZ2) {
            return MovementDownward.resolveDistance6(calcContext, posX2, posY2, posZ2);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            return new MovementDownward(calcContext2.getBaritone(), betterBlockPos, betterBlockPos.downPos());
        }
    }
    ,
    PILLAR(0, 1, 0){

        @Override
        public double resolveDistance(CalculationContext calcContext, int posX2, int posY2, int posZ2) {
            return MovementPillar.resolveDistance6(calcContext, posX2, posY2, posZ2);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            return new MovementPillar(calcContext2.getBaritone(), betterBlockPos, betterBlockPos.upPos());
        }
    }
    ,
    TRAVERSE_NORTH(0, 0, -1){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            return new MovementTraverse(calcContext.getBaritone(), betterBlockPos, betterBlockPos.northPos());
        }

        @Override
        public double resolveDistance(CalculationContext calcContext2, int posX2, int posY2, int posZ2) {
            return MovementTraverse.resolveDistance6(calcContext2, posX2, posY2, posZ2, posX2, posZ2 - 1);
        }
    }
    ,
    TRAVERSE_SOUTH(0, 0, 1){

        @Override
        public double resolveDistance(CalculationContext calcContext, int posX2, int posY2, int posZ2) {
            return MovementTraverse.resolveDistance6(calcContext, posX2, posY2, posZ2, posX2, posZ2 + 1);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            return new MovementTraverse(calcContext2.getBaritone(), betterBlockPos, betterBlockPos.southPos());
        }
    }
    ,
    TRAVERSE_EAST(1, 0, 0){

        @Override
        public double resolveDistance(CalculationContext calcContext, int posX2, int posY2, int posZ2) {
            return MovementTraverse.resolveDistance6(calcContext, posX2, posY2, posZ2, posX2 + 1, posZ2);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            return new MovementTraverse(calcContext2.getBaritone(), betterBlockPos, betterBlockPos.eastPos());
        }
    }
    ,
    TRAVERSE_WEST(-1, 0, 0){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            return new MovementTraverse(calcContext.getBaritone(), betterBlockPos, betterBlockPos.westPos());
        }

        @Override
        public double resolveDistance(CalculationContext calcContext2, int posX2, int posY2, int posZ2) {
            return MovementTraverse.resolveDistance6(calcContext2, posX2, posY2, posZ2, posX2 - 1, posZ2);
        }
    }
    ,
    ASCEND_NORTH(0, 1, -1){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            return new MovementAscend(calcContext.getBaritone(), betterBlockPos, new BetterBlockPos(betterBlockPos.blockX, betterBlockPos.blockY + 1, betterBlockPos.blockZ - 1));
        }

        @Override
        public double resolveDistance(CalculationContext calcContext2, int posX2, int posY2, int posZ2) {
            return MovementAscend.resolveDistance6(calcContext2, posX2, posY2, posZ2, posX2, posZ2 - 1);
        }
    }
    ,
    ASCEND_SOUTH(0, 1, 1){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            return new MovementAscend(calcContext.getBaritone(), betterBlockPos, new BetterBlockPos(betterBlockPos.blockX, betterBlockPos.blockY + 1, betterBlockPos.blockZ + 1));
        }

        @Override
        public double resolveDistance(CalculationContext calcContext2, int posX2, int posY2, int posZ2) {
            return MovementAscend.resolveDistance6(calcContext2, posX2, posY2, posZ2, posX2, posZ2 + 1);
        }
    }
    ,
    ASCEND_EAST(1, 1, 0){

        @Override
        public double resolveDistance(CalculationContext calcContext, int posX2, int posY2, int posZ2) {
            return MovementAscend.resolveDistance6(calcContext, posX2, posY2, posZ2, posX2 + 1, posZ2);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            return new MovementAscend(calcContext2.getBaritone(), betterBlockPos, new BetterBlockPos(betterBlockPos.blockX + 1, betterBlockPos.blockY + 1, betterBlockPos.blockZ));
        }
    }
    ,
    ASCEND_WEST(-1, 1, 0){

        @Override
        public double resolveDistance(CalculationContext calcContext, int posX2, int posY2, int posZ2) {
            return MovementAscend.resolveDistance6(calcContext, posX2, posY2, posZ2, posX2 - 1, posZ2);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            return new MovementAscend(calcContext2.getBaritone(), betterBlockPos, new BetterBlockPos(betterBlockPos.blockX - 1, betterBlockPos.blockY + 1, betterBlockPos.blockZ));
        }
    }
    ,
    DESCEND_EAST(1, -1, 0, false, true){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            MutableMoveResult mutableMoveResult = new MutableMoveResult();
            this.handleCalculationContext(calcContext, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, mutableMoveResult);
            if (mutableMoveResult.destY == betterBlockPos.blockY - 1) {
                return new MovementDescend(calcContext.getBaritone(), betterBlockPos, new BetterBlockPos(mutableMoveResult.destX, mutableMoveResult.destY, mutableMoveResult.destZ));
            }
            return new MovementFall(calcContext.getBaritone(), betterBlockPos, new BetterBlockPos(mutableMoveResult.destX, mutableMoveResult.destY, mutableMoveResult.destZ));
        }

        @Override
        public void handleCalculationContext(CalculationContext calcContext2, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult2) {
            MovementDescend.handleCalculationContext(calcContext2, posX2, posY2, posZ2, posX2 + 1, posZ2, mutableMoveResult2);
        }
    }
    ,
    DESCEND_WEST(-1, -1, 0, false, true){

        @Override
        public void handleCalculationContext(CalculationContext calcContext, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult) {
            MovementDescend.handleCalculationContext(calcContext, posX2, posY2, posZ2, posX2 - 1, posZ2, mutableMoveResult);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            MutableMoveResult mutableMoveResult2 = new MutableMoveResult();
            this.handleCalculationContext(calcContext2, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, mutableMoveResult2);
            if (mutableMoveResult2.destY == betterBlockPos.blockY - 1) {
                return new MovementDescend(calcContext2.getBaritone(), betterBlockPos, new BetterBlockPos(mutableMoveResult2.destX, mutableMoveResult2.destY, mutableMoveResult2.destZ));
            }
            return new MovementFall(calcContext2.getBaritone(), betterBlockPos, new BetterBlockPos(mutableMoveResult2.destX, mutableMoveResult2.destY, mutableMoveResult2.destZ));
        }
    }
    ,
    DESCEND_NORTH(0, -1, -1, false, true){

        @Override
        public void handleCalculationContext(CalculationContext calcContext, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult) {
            MovementDescend.handleCalculationContext(calcContext, posX2, posY2, posZ2, posX2, posZ2 - 1, mutableMoveResult);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            MutableMoveResult mutableMoveResult2 = new MutableMoveResult();
            this.handleCalculationContext(calcContext2, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, mutableMoveResult2);
            if (mutableMoveResult2.destY == betterBlockPos.blockY - 1) {
                return new MovementDescend(calcContext2.getBaritone(), betterBlockPos, new BetterBlockPos(mutableMoveResult2.destX, mutableMoveResult2.destY, mutableMoveResult2.destZ));
            }
            return new MovementFall(calcContext2.getBaritone(), betterBlockPos, new BetterBlockPos(mutableMoveResult2.destX, mutableMoveResult2.destY, mutableMoveResult2.destZ));
        }
    }
    ,
    DESCEND_SOUTH(0, -1, 1, false, true){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            MutableMoveResult mutableMoveResult = new MutableMoveResult();
            this.handleCalculationContext(calcContext, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, mutableMoveResult);
            if (mutableMoveResult.destY == betterBlockPos.blockY - 1) {
                return new MovementDescend(calcContext.getBaritone(), betterBlockPos, new BetterBlockPos(mutableMoveResult.destX, mutableMoveResult.destY, mutableMoveResult.destZ));
            }
            return new MovementFall(calcContext.getBaritone(), betterBlockPos, new BetterBlockPos(mutableMoveResult.destX, mutableMoveResult.destY, mutableMoveResult.destZ));
        }

        @Override
        public void handleCalculationContext(CalculationContext calcContext2, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult2) {
            MovementDescend.handleCalculationContext(calcContext2, posX2, posY2, posZ2, posX2, posZ2 + 1, mutableMoveResult2);
        }
    }
    ,
    DIAGONAL_NORTHEAST(1, 0, -1, false, true){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            MutableMoveResult mutableMoveResult = new MutableMoveResult();
            this.handleCalculationContext(calcContext, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, mutableMoveResult);
            return new MovementDiagonal(calcContext.getBaritone(), betterBlockPos, EnumFacing.NORTH, EnumFacing.EAST, mutableMoveResult.destY - betterBlockPos.blockY);
        }

        @Override
        public void handleCalculationContext(CalculationContext calcContext2, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult2) {
            MovementDiagonal.handleCalculationContext(calcContext2, posX2, posY2, posZ2, posX2 + 1, posZ2 - 1, mutableMoveResult2);
        }
    }
    ,
    DIAGONAL_NORTHWEST(-1, 0, -1, false, true){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            MutableMoveResult mutableMoveResult = new MutableMoveResult();
            this.handleCalculationContext(calcContext, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, mutableMoveResult);
            return new MovementDiagonal(calcContext.getBaritone(), betterBlockPos, EnumFacing.NORTH, EnumFacing.WEST, mutableMoveResult.destY - betterBlockPos.blockY);
        }

        @Override
        public void handleCalculationContext(CalculationContext calcContext2, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult2) {
            MovementDiagonal.handleCalculationContext(calcContext2, posX2, posY2, posZ2, posX2 - 1, posZ2 - 1, mutableMoveResult2);
        }
    }
    ,
    DIAGONAL_SOUTHEAST(1, 0, 1, false, true){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            MutableMoveResult mutableMoveResult = new MutableMoveResult();
            this.handleCalculationContext(calcContext, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, mutableMoveResult);
            return new MovementDiagonal(calcContext.getBaritone(), betterBlockPos, EnumFacing.SOUTH, EnumFacing.EAST, mutableMoveResult.destY - betterBlockPos.blockY);
        }

        @Override
        public void handleCalculationContext(CalculationContext calcContext2, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult2) {
            MovementDiagonal.handleCalculationContext(calcContext2, posX2, posY2, posZ2, posX2 + 1, posZ2 + 1, mutableMoveResult2);
        }
    }
    ,
    DIAGONAL_SOUTHWEST(-1, 0, 1, false, true){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            MutableMoveResult mutableMoveResult = new MutableMoveResult();
            this.handleCalculationContext(calcContext, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, mutableMoveResult);
            return new MovementDiagonal(calcContext.getBaritone(), betterBlockPos, EnumFacing.SOUTH, EnumFacing.WEST, mutableMoveResult.destY - betterBlockPos.blockY);
        }

        @Override
        public void handleCalculationContext(CalculationContext calcContext2, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult2) {
            MovementDiagonal.handleCalculationContext(calcContext2, posX2, posY2, posZ2, posX2 - 1, posZ2 + 1, mutableMoveResult2);
        }
    }
    ,
    PARKOUR_NORTH(0, 0, -4, true, false){

        @Override
        public void handleCalculationContext(CalculationContext calcContext, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult) {
            MovementParkour.handleCalculationContext(calcContext, posX2, posY2, posZ2, EnumFacing.NORTH, mutableMoveResult);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            return MovementParkour.resolveMovementParkour(calcContext2, betterBlockPos, EnumFacing.NORTH);
        }
    }
    ,
    PARKOUR_SOUTH(0, 0, 4, true, false){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            return MovementParkour.resolveMovementParkour(calcContext, betterBlockPos, EnumFacing.SOUTH);
        }

        @Override
        public void handleCalculationContext(CalculationContext calcContext2, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult) {
            MovementParkour.handleCalculationContext(calcContext2, posX2, posY2, posZ2, EnumFacing.SOUTH, mutableMoveResult);
        }
    }
    ,
    PARKOUR_EAST(4, 0, 0, true, false){

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
            return MovementParkour.resolveMovementParkour(calcContext, betterBlockPos, EnumFacing.EAST);
        }

        @Override
        public void handleCalculationContext(CalculationContext calcContext2, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult) {
            MovementParkour.handleCalculationContext(calcContext2, posX2, posY2, posZ2, EnumFacing.EAST, mutableMoveResult);
        }
    }
    ,
    PARKOUR_WEST(-4, 0, 0, true, false){

        @Override
        public void handleCalculationContext(CalculationContext calcContext, int posX2, int posY2, int posZ2, MutableMoveResult mutableMoveResult) {
            MovementParkour.handleCalculationContext(calcContext, posX2, posY2, posZ2, EnumFacing.WEST, mutableMoveResult);
        }

        @Override
        public MovementBase resolveMovementBase(CalculationContext calcContext2, BetterBlockPos betterBlockPos) {
            return MovementParkour.resolveMovementParkour(calcContext2, betterBlockPos, EnumFacing.WEST);
        }
    };

    public transient int count;
    public transient boolean active;
    public transient int count2;
    public transient boolean active2;
    public transient int count3;

    Moves(int posX, int posY, int posZ, Moves moves) {
        this(posX, posY, posZ);
    }

    private Moves(int count3, int count, int count2, boolean active, boolean active2) {
        this.count3 = count3;
        this.count = count;
        this.count2 = count2;
        this.active = active;
        this.active2 = active2;
    }

    public double resolveDistance(CalculationContext calcContext, int posX, int posY, int posZ) {
        throw new UnsupportedOperationException();
    }

    Moves(int posX, int posY, int posZ, boolean enabled, boolean enabled2, Moves moves) {
        this(posX, posY, posZ, enabled, enabled2);
    }

    public void handleCalculationContext(CalculationContext calcContext, int posX, int posY, int posZ, MutableMoveResult mutableMoveResult) {
        if (!this.active && !this.active2) {
            mutableMoveResult.destX = posX + this.count3;
            mutableMoveResult.destY = posY + this.count;
            mutableMoveResult.destZ = posZ + this.count2;
            mutableMoveResult.cost = this.resolveDistance(calcContext, posX, posY, posZ);
            return;
        }
        throw new UnsupportedOperationException();
    }

    private Moves(int posX, int posY, int posZ) {
        this(posX, posY, posZ, false, false);
    }

    public abstract MovementBase resolveMovementBase(CalculationContext calcContext, BetterBlockPos pos);
}

