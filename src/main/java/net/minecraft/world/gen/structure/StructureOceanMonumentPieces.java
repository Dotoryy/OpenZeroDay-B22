package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockPrismarine;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class StructureOceanMonumentPieces
{
    public static void registerOceanMonumentPieces()
    {
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.MonumentBuilding.class, "OMB");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.MonumentCoreRoom.class, "OMCR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleXRoom.class, "OMDXR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleXYRoom.class, "OMDXYR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleYRoom.class, "OMDYR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleYZRoom.class, "OMDYZR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleZRoom.class, "OMDZR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.EntryRoom.class, "OMEntry");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.Penthouse.class, "OMPenthouse");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.SimpleRoom.class, "OMSimple");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.SimpleTopRoom.class, "OMSimpleT");
    }

    public static class DoubleXRoom extends StructureOceanMonumentPieces.Piece
    {
        public DoubleXRoom()
        {
        }

        public DoubleXRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            super(1, facing, roomDefinition, 2, 1, 1);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition = this.roomDefinition3.roomDefinitionArray[EnumFacing.EAST.getIndex()];
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition1 = this.roomDefinition3;

            if (this.roomDefinition3.intValue / 25 > 0)
            {
                this.processWorld9(worldIn, structureBoundingBoxIn, 8, 0, structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 0, structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
            }

            if (structureoceanmonumentpieces$roomdefinition1.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 4, 1, 7, 4, 6, iBlockState);
            }

            if (structureoceanmonumentpieces$roomdefinition.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 8, 4, 1, 14, 4, 6, iBlockState);
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 0, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 3, 0, 15, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 15, 3, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 7, 14, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 7, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 2, 0, 15, 2, 7, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 15, 2, 0, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 14, 2, 7, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 1, 0, 15, 1, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 15, 1, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 7, 14, 1, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 0, 10, 1, 4, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 2, 0, 9, 2, 3, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 3, 0, 10, 3, 4, iBlockState2, iBlockState2, false);
            this.setBlockState(worldIn, iBlockState5, 6, 2, 3, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState5, 9, 2, 3, structureBoundingBoxIn);

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 11, 1, 0, 12, 2, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 11, 1, 7, 12, 2, 7, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 15, 1, 3, 15, 2, 4, false);
            }

            return true;
        }
    }

    public static class DoubleXYRoom extends StructureOceanMonumentPieces.Piece
    {
        public DoubleXYRoom()
        {
        }

        public DoubleXYRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            super(1, facing, roomDefinition, 2, 2, 1);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition = this.roomDefinition3.roomDefinitionArray[EnumFacing.EAST.getIndex()];
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition1 = this.roomDefinition3;
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition2 = structureoceanmonumentpieces$roomdefinition1.roomDefinitionArray[EnumFacing.UP.getIndex()];
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition3 = structureoceanmonumentpieces$roomdefinition.roomDefinitionArray[EnumFacing.UP.getIndex()];

            if (this.roomDefinition3.intValue / 25 > 0)
            {
                this.processWorld9(worldIn, structureBoundingBoxIn, 8, 0, structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 0, structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
            }

            if (structureoceanmonumentpieces$roomdefinition2.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 8, 1, 7, 8, 6, iBlockState);
            }

            if (structureoceanmonumentpieces$roomdefinition3.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 8, 8, 1, 14, 8, 6, iBlockState);
            }

            for (int i = 1; i <= 7; ++i)
            {
                IBlockState iblockstate = iBlockState2;

                if (i == 2 || i == 6)
                {
                    iblockstate = iBlockState;
                }

                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, 0, 0, i, 7, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, i, 0, 15, i, 7, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 0, 15, i, 0, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 7, 14, i, 7, iblockstate, iblockstate, false);
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 3, 2, 7, 4, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 2, 4, 7, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 5, 4, 7, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 3, 13, 7, 4, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 11, 1, 2, 12, 7, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 11, 1, 5, 12, 7, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 3, 5, 3, 4, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 1, 3, 10, 3, 4, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 7, 2, 10, 7, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 5, 2, 5, 7, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 5, 2, 10, 7, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 5, 5, 5, 7, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 5, 5, 10, 7, 5, iBlockState2, iBlockState2, false);
            this.setBlockState(worldIn, iBlockState2, 6, 6, 2, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 9, 6, 2, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 6, 6, 5, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 9, 6, 5, structureBoundingBoxIn);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 3, 6, 4, 4, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 4, 3, 10, 4, 4, iBlockState2, iBlockState2, false);
            this.setBlockState(worldIn, iBlockState5, 5, 4, 2, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState5, 5, 4, 5, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState5, 10, 4, 2, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState5, 10, 4, 5, structureBoundingBoxIn);

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 11, 1, 0, 12, 2, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 11, 1, 7, 12, 2, 7, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 15, 1, 3, 15, 2, 4, false);
            }

            if (structureoceanmonumentpieces$roomdefinition2.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 5, 0, 4, 6, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition2.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 5, 7, 4, 6, 7, false);
            }

            if (structureoceanmonumentpieces$roomdefinition2.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 5, 3, 0, 6, 4, false);
            }

            if (structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 11, 5, 0, 12, 6, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 11, 5, 7, 12, 6, 7, false);
            }

            if (structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 15, 5, 3, 15, 6, 4, false);
            }

            return true;
        }
    }

    public static class DoubleYRoom extends StructureOceanMonumentPieces.Piece
    {
        public DoubleYRoom()
        {
        }

        public DoubleYRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            super(1, facing, roomDefinition, 1, 2, 1);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            if (this.roomDefinition3.intValue / 25 > 0)
            {
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 0, this.roomDefinition3.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
            }

            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition = this.roomDefinition3.roomDefinitionArray[EnumFacing.UP.getIndex()];

            if (structureoceanmonumentpieces$roomdefinition.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 8, 1, 6, 8, 6, iBlockState);
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 4, 0, 0, 4, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 4, 0, 7, 4, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 0, 6, 4, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 7, 6, 4, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 4, 1, 2, 4, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 2, 1, 4, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 1, 5, 4, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 4, 2, 6, 4, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 4, 5, 2, 4, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 5, 1, 4, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 5, 5, 4, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 4, 5, 6, 4, 5, iBlockState2, iBlockState2, false);
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition1 = this.roomDefinition3;

            for (int i = 1; i <= 5; i += 4)
            {
                int j = 0;

                if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, i, j, 2, i + 2, j, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, i, j, 5, i + 2, j, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, i + 2, j, 4, i + 2, j, iBlockState2, iBlockState2, false);
                }
                else
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, j, 7, i + 2, j, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i + 1, j, 7, i + 1, j, iBlockState, iBlockState, false);
                }

                j = 7;

                if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.NORTH.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, i, j, 2, i + 2, j, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, i, j, 5, i + 2, j, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, i + 2, j, 4, i + 2, j, iBlockState2, iBlockState2, false);
                }
                else
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, j, 7, i + 2, j, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i + 1, j, 7, i + 1, j, iBlockState, iBlockState, false);
                }

                int k = 0;

                if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.WEST.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i, 2, k, i + 2, 2, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i, 5, k, i + 2, 5, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i + 2, 3, k, i + 2, 4, iBlockState2, iBlockState2, false);
                }
                else
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i, 0, k, i + 2, 7, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i + 1, 0, k, i + 1, 7, iBlockState, iBlockState, false);
                }

                k = 7;

                if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.EAST.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i, 2, k, i + 2, 2, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i, 5, k, i + 2, 5, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i + 2, 3, k, i + 2, 4, iBlockState2, iBlockState2, false);
                }
                else
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i, 0, k, i + 2, 7, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, k, i + 1, 0, k, i + 1, 7, iBlockState, iBlockState, false);
                }

                structureoceanmonumentpieces$roomdefinition1 = structureoceanmonumentpieces$roomdefinition;
            }

            return true;
        }
    }

    public static class DoubleYZRoom extends StructureOceanMonumentPieces.Piece
    {
        public DoubleYZRoom()
        {
        }

        public DoubleYZRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            super(1, facing, roomDefinition, 1, 2, 2);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition = this.roomDefinition3.roomDefinitionArray[EnumFacing.NORTH.getIndex()];
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition1 = this.roomDefinition3;
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition2 = structureoceanmonumentpieces$roomdefinition.roomDefinitionArray[EnumFacing.UP.getIndex()];
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition3 = structureoceanmonumentpieces$roomdefinition1.roomDefinitionArray[EnumFacing.UP.getIndex()];

            if (this.roomDefinition3.intValue / 25 > 0)
            {
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 8, structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 0, structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
            }

            if (structureoceanmonumentpieces$roomdefinition3.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 8, 1, 6, 8, 7, iBlockState);
            }

            if (structureoceanmonumentpieces$roomdefinition2.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 8, 8, 6, 8, 14, iBlockState);
            }

            for (int i = 1; i <= 7; ++i)
            {
                IBlockState iblockstate = iBlockState2;

                if (i == 2 || i == 6)
                {
                    iblockstate = iBlockState;
                }

                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, 0, 0, i, 15, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, i, 0, 7, i, 15, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 0, 6, i, 0, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 15, 6, i, 15, iblockstate, iblockstate, false);
            }

            for (int j = 1; j <= 7; ++j)
            {
                IBlockState iblockstate1 = iBlockState3;

                if (j == 2 || j == 6)
                {
                    iblockstate1 = iBlockState5;
                }

                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, j, 7, 4, j, 8, iblockstate1, iblockstate1, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 15, 4, 2, 15, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 1, 11, 0, 2, 12, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 7, 1, 11, 7, 2, 12, false);
            }

            if (structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 5, 0, 4, 6, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 7, 5, 3, 7, 6, 4, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 2, 6, 4, 5, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 2, 6, 3, 2, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 5, 6, 3, 5, iBlockState2, iBlockState2, false);
            }

            if (structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 5, 3, 0, 6, 4, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 2, 2, 4, 5, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 2, 1, 3, 2, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 5, 1, 3, 5, iBlockState2, iBlockState2, false);
            }

            if (structureoceanmonumentpieces$roomdefinition2.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 5, 15, 4, 6, 15, false);
            }

            if (structureoceanmonumentpieces$roomdefinition2.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 5, 11, 0, 6, 12, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 10, 2, 4, 13, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 10, 1, 3, 10, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 13, 1, 3, 13, iBlockState2, iBlockState2, false);
            }

            if (structureoceanmonumentpieces$roomdefinition2.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 7, 5, 11, 7, 6, 12, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 10, 6, 4, 13, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 10, 6, 3, 10, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 13, 6, 3, 13, iBlockState2, iBlockState2, false);
            }

            return true;
        }
    }

    public static class DoubleZRoom extends StructureOceanMonumentPieces.Piece
    {
        public DoubleZRoom()
        {
        }

        public DoubleZRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            super(1, facing, roomDefinition, 1, 1, 2);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition = this.roomDefinition3.roomDefinitionArray[EnumFacing.NORTH.getIndex()];
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition1 = this.roomDefinition3;

            if (this.roomDefinition3.intValue / 25 > 0)
            {
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 8, structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 0, structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
            }

            if (structureoceanmonumentpieces$roomdefinition1.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 4, 1, 6, 4, 7, iBlockState);
            }

            if (structureoceanmonumentpieces$roomdefinition.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 4, 8, 6, 4, 14, iBlockState);
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 0, 3, 15, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 0, 7, 3, 15, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 7, 3, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 15, 6, 3, 15, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 15, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 0, 7, 2, 15, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 7, 2, 0, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 15, 6, 2, 15, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 15, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 0, 7, 1, 15, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 7, 1, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 15, 6, 1, 15, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 1, 1, 1, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 1, 6, 1, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 1, 1, 3, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 3, 1, 6, 3, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 13, 1, 1, 14, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 13, 6, 1, 14, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 13, 1, 3, 14, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 3, 13, 6, 3, 14, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 6, 2, 3, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 6, 5, 3, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 9, 2, 3, 9, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 9, 5, 3, 9, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 6, 4, 2, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 9, 4, 2, 9, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 2, 7, 2, 2, 8, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 7, 5, 2, 8, iBlockState2, iBlockState2, false);
            this.setBlockState(worldIn, iBlockState5, 2, 2, 5, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState5, 5, 2, 5, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState5, 2, 2, 10, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState5, 5, 2, 10, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 2, 3, 5, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 5, 3, 5, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 2, 3, 10, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 5, 3, 10, structureBoundingBoxIn);

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, false);
            }

            if (structureoceanmonumentpieces$roomdefinition1.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 15, 4, 2, 15, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 1, 11, 0, 2, 12, false);
            }

            if (structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 7, 1, 11, 7, 2, 12, false);
            }

            return true;
        }
    }

    public static class EntryRoom extends StructureOceanMonumentPieces.Piece
    {
        public EntryRoom()
        {
        }

        public EntryRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            super(1, facing, roomDefinition, 1, 1, 1);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 2, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 3, 0, 7, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 1, 2, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 2, 0, 7, 2, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 0, 7, 1, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 7, 7, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 2, 3, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 0, 6, 3, 0, iBlockState2, iBlockState2, false);

            if (this.roomDefinition3.enabledFlagArray[EnumFacing.NORTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, false);
            }

            if (this.roomDefinition3.enabledFlagArray[EnumFacing.WEST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 0, 1, 3, 1, 2, 4, false);
            }

            if (this.roomDefinition3.enabledFlagArray[EnumFacing.EAST.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 6, 1, 3, 7, 2, 4, false);
            }

            return true;
        }
    }

    static class FitSimpleRoomHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper
    {
        private FitSimpleRoomHelper()
        {
        }

        public boolean checkStructureOceanMonumentPiecesRoomDefinition(StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            return true;
        }

        public StructureOceanMonumentPieces.Piece computeStructureOceanMonumentPiecesPieceFromEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            roomDefinition.enabledFlag = true;
            return new StructureOceanMonumentPieces.SimpleRoom(facing, roomDefinition, random);
        }
    }

    static class FitSimpleRoomTopHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper
    {
        private FitSimpleRoomTopHelper()
        {
        }

        public boolean checkStructureOceanMonumentPiecesRoomDefinition(StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            return !roomDefinition.enabledFlagArray[EnumFacing.WEST.getIndex()] && !roomDefinition.enabledFlagArray[EnumFacing.EAST.getIndex()] && !roomDefinition.enabledFlagArray[EnumFacing.NORTH.getIndex()] && !roomDefinition.enabledFlagArray[EnumFacing.SOUTH.getIndex()] && !roomDefinition.enabledFlagArray[EnumFacing.UP.getIndex()];
        }

        public StructureOceanMonumentPieces.Piece computeStructureOceanMonumentPiecesPieceFromEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            roomDefinition.enabledFlag = true;
            return new StructureOceanMonumentPieces.SimpleTopRoom(facing, roomDefinition, random);
        }
    }

    public static class MonumentBuilding extends StructureOceanMonumentPieces.Piece
    {
        private StructureOceanMonumentPieces.RoomDefinition roomDefinition;
        private StructureOceanMonumentPieces.RoomDefinition roomDefinition2;
        private List<StructureOceanMonumentPieces.Piece> itemList = Lists.<StructureOceanMonumentPieces.Piece>newArrayList();

        public MonumentBuilding()
        {
        }

        public MonumentBuilding(Random random, int value, int value2, EnumFacing coordBaseMode)
        {
            super(0);
            this.coordBaseMode = coordBaseMode;

            switch (this.coordBaseMode)
            {
                case NORTH:
                case SOUTH:
                    this.boundingBox = new StructureBoundingBox(value, 39, value2, value + 58 - 1, 61, value2 + 58 - 1);
                    break;

                default:
                    this.boundingBox = new StructureBoundingBox(value, 39, value2, value + 58 - 1, 61, value2 + 58 - 1);
            }

            List<StructureOceanMonumentPieces.RoomDefinition> list = this.computeListFromRandom(random);
            this.roomDefinition.enabledFlag = true;
            this.itemList.add(new StructureOceanMonumentPieces.EntryRoom(this.coordBaseMode, this.roomDefinition));
            this.itemList.add(new StructureOceanMonumentPieces.MonumentCoreRoom(this.coordBaseMode, this.roomDefinition2, random));
            List<StructureOceanMonumentPieces.MonumentRoomFitHelper> list1 = Lists.<StructureOceanMonumentPieces.MonumentRoomFitHelper>newArrayList();
            list1.add(new StructureOceanMonumentPieces.XYDoubleRoomFitHelper());
            list1.add(new StructureOceanMonumentPieces.YZDoubleRoomFitHelper());
            list1.add(new StructureOceanMonumentPieces.ZDoubleRoomFitHelper());
            list1.add(new StructureOceanMonumentPieces.XDoubleRoomFitHelper());
            list1.add(new StructureOceanMonumentPieces.YDoubleRoomFitHelper());
            list1.add(new StructureOceanMonumentPieces.FitSimpleRoomTopHelper());
            list1.add(new StructureOceanMonumentPieces.FitSimpleRoomHelper());
            label319:

            for (StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition : list)
            {
                if (!structureoceanmonumentpieces$roomdefinition.enabledFlag && !structureoceanmonumentpieces$roomdefinition.checkState())
                {
                    Iterator iterator = list1.iterator();
                    StructureOceanMonumentPieces.MonumentRoomFitHelper structureoceanmonumentpieces$monumentroomfithelper;

                    while (true)
                    {
                        if (!iterator.hasNext())
                        {
                            continue label319;
                        }

                        structureoceanmonumentpieces$monumentroomfithelper = (StructureOceanMonumentPieces.MonumentRoomFitHelper)iterator.next();

                        if (structureoceanmonumentpieces$monumentroomfithelper.checkStructureOceanMonumentPiecesRoomDefinition(structureoceanmonumentpieces$roomdefinition))
                        {
                            break;
                        }
                    }

                    this.itemList.add(structureoceanmonumentpieces$monumentroomfithelper.computeStructureOceanMonumentPiecesPieceFromEnumFacing(this.coordBaseMode, structureoceanmonumentpieces$roomdefinition, random));
                }
            }

            int j = this.boundingBox.minY;
            int k = this.getXWithOffset(9, 22);
            int l = this.getZWithOffset(9, 22);

            for (StructureOceanMonumentPieces.Piece structureoceanmonumentpieces$piece : this.itemList)
            {
                structureoceanmonumentpieces$piece.getBoundingBox().offset(k, j, l);
            }

            StructureBoundingBox structureboundingbox1 = StructureBoundingBox.computeStructureBoundingBoxFromInt(this.getXWithOffset(1, 1), this.getYWithOffset(1), this.getZWithOffset(1, 1), this.getXWithOffset(23, 21), this.getYWithOffset(8), this.getZWithOffset(23, 21));
            StructureBoundingBox structureboundingbox2 = StructureBoundingBox.computeStructureBoundingBoxFromInt(this.getXWithOffset(34, 1), this.getYWithOffset(1), this.getZWithOffset(34, 1), this.getXWithOffset(56, 21), this.getYWithOffset(8), this.getZWithOffset(56, 21));
            StructureBoundingBox structureboundingbox = StructureBoundingBox.computeStructureBoundingBoxFromInt(this.getXWithOffset(22, 22), this.getYWithOffset(13), this.getZWithOffset(22, 22), this.getXWithOffset(35, 35), this.getYWithOffset(17), this.getZWithOffset(35, 35));
            int i = random.nextInt();
            this.itemList.add(new StructureOceanMonumentPieces.WingRoom(this.coordBaseMode, structureboundingbox1, i++));
            this.itemList.add(new StructureOceanMonumentPieces.WingRoom(this.coordBaseMode, structureboundingbox2, i++));
            this.itemList.add(new StructureOceanMonumentPieces.Penthouse(this.coordBaseMode, structureboundingbox));
        }

        private List<StructureOceanMonumentPieces.RoomDefinition> computeListFromRandom(Random random)
        {
            StructureOceanMonumentPieces.RoomDefinition[] astructureoceanmonumentpieces$roomdefinition = new StructureOceanMonumentPieces.RoomDefinition[75];

            for (int i = 0; i < 5; ++i)
            {
                for (int j = 0; j < 4; ++j)
                {
                    int k = 0;
                    int l = computeIntFromInt(i, k, j);
                    astructureoceanmonumentpieces$roomdefinition[l] = new StructureOceanMonumentPieces.RoomDefinition(l);
                }
            }

            for (int i2 = 0; i2 < 5; ++i2)
            {
                for (int l2 = 0; l2 < 4; ++l2)
                {
                    int k3 = 1;
                    int j4 = computeIntFromInt(i2, k3, l2);
                    astructureoceanmonumentpieces$roomdefinition[j4] = new StructureOceanMonumentPieces.RoomDefinition(j4);
                }
            }

            for (int j2 = 1; j2 < 4; ++j2)
            {
                for (int i3 = 0; i3 < 2; ++i3)
                {
                    int l3 = 2;
                    int k4 = computeIntFromInt(j2, l3, i3);
                    astructureoceanmonumentpieces$roomdefinition[k4] = new StructureOceanMonumentPieces.RoomDefinition(k4);
                }
            }

            this.roomDefinition = astructureoceanmonumentpieces$roomdefinition[intValue];

            for (int k2 = 0; k2 < 5; ++k2)
            {
                for (int j3 = 0; j3 < 5; ++j3)
                {
                    for (int i4 = 0; i4 < 3; ++i4)
                    {
                        int l4 = computeIntFromInt(k2, i4, j3);

                        if (astructureoceanmonumentpieces$roomdefinition[l4] != null)
                        {
                            for (EnumFacing enumfacing : EnumFacing.values())
                            {
                                int i1 = k2 + enumfacing.getFrontOffsetX();
                                int j1 = i4 + enumfacing.getFrontOffsetY();
                                int k1 = j3 + enumfacing.getFrontOffsetZ();

                                if (i1 >= 0 && i1 < 5 && k1 >= 0 && k1 < 5 && j1 >= 0 && j1 < 3)
                                {
                                    int l1 = computeIntFromInt(i1, j1, k1);

                                    if (astructureoceanmonumentpieces$roomdefinition[l1] != null)
                                    {
                                        if (k1 != j3)
                                        {
                                            astructureoceanmonumentpieces$roomdefinition[l4].processEnumFacing(enumfacing.getOpposite(), astructureoceanmonumentpieces$roomdefinition[l1]);
                                        }
                                        else
                                        {
                                            astructureoceanmonumentpieces$roomdefinition[l4].processEnumFacing(enumfacing, astructureoceanmonumentpieces$roomdefinition[l1]);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition;
            astructureoceanmonumentpieces$roomdefinition[intValue2].processEnumFacing(EnumFacing.UP, structureoceanmonumentpieces$roomdefinition = new StructureOceanMonumentPieces.RoomDefinition(1003));
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition1;
            astructureoceanmonumentpieces$roomdefinition[intValue3].processEnumFacing(EnumFacing.SOUTH, structureoceanmonumentpieces$roomdefinition1 = new StructureOceanMonumentPieces.RoomDefinition(1001));
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition2;
            astructureoceanmonumentpieces$roomdefinition[intValue4].processEnumFacing(EnumFacing.SOUTH, structureoceanmonumentpieces$roomdefinition2 = new StructureOceanMonumentPieces.RoomDefinition(1002));
            structureoceanmonumentpieces$roomdefinition.enabledFlag = true;
            structureoceanmonumentpieces$roomdefinition1.enabledFlag = true;
            structureoceanmonumentpieces$roomdefinition2.enabledFlag = true;
            this.roomDefinition.enabledFlag2 = true;
            this.roomDefinition2 = astructureoceanmonumentpieces$roomdefinition[computeIntFromInt(random.nextInt(4), 0, 2)];
            this.roomDefinition2.enabledFlag = true;
            this.roomDefinition2.roomDefinitionArray[EnumFacing.EAST.getIndex()].enabledFlag = true;
            this.roomDefinition2.roomDefinitionArray[EnumFacing.NORTH.getIndex()].enabledFlag = true;
            this.roomDefinition2.roomDefinitionArray[EnumFacing.EAST.getIndex()].roomDefinitionArray[EnumFacing.NORTH.getIndex()].enabledFlag = true;
            this.roomDefinition2.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            this.roomDefinition2.roomDefinitionArray[EnumFacing.EAST.getIndex()].roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            this.roomDefinition2.roomDefinitionArray[EnumFacing.NORTH.getIndex()].roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            this.roomDefinition2.roomDefinitionArray[EnumFacing.EAST.getIndex()].roomDefinitionArray[EnumFacing.NORTH.getIndex()].roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            List<StructureOceanMonumentPieces.RoomDefinition> list = Lists.<StructureOceanMonumentPieces.RoomDefinition>newArrayList();

            for (StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition4 : astructureoceanmonumentpieces$roomdefinition)
            {
                if (structureoceanmonumentpieces$roomdefinition4 != null)
                {
                    structureoceanmonumentpieces$roomdefinition4.handleAction();
                    list.add(structureoceanmonumentpieces$roomdefinition4);
                }
            }

            structureoceanmonumentpieces$roomdefinition.handleAction();
            Collections.shuffle(list, random);
            int i5 = 1;

            for (StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition3 : list)
            {
                int j5 = 0;
                int k5 = 0;

                while (j5 < 2 && k5 < 5)
                {
                    ++k5;
                    int l5 = random.nextInt(6);

                    if (structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[l5])
                    {
                        int i6 = EnumFacing.getFront(l5).getOpposite().getIndex();
                        structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[l5] = false;
                        structureoceanmonumentpieces$roomdefinition3.roomDefinitionArray[l5].enabledFlagArray[i6] = false;

                        if (structureoceanmonumentpieces$roomdefinition3.checkInt(i5++) && structureoceanmonumentpieces$roomdefinition3.roomDefinitionArray[l5].checkInt(i5++))
                        {
                            ++j5;
                        }
                        else
                        {
                            structureoceanmonumentpieces$roomdefinition3.enabledFlagArray[l5] = true;
                            structureoceanmonumentpieces$roomdefinition3.roomDefinitionArray[l5].enabledFlagArray[i6] = true;
                        }
                    }
                }
            }

            list.add(structureoceanmonumentpieces$roomdefinition);
            list.add(structureoceanmonumentpieces$roomdefinition1);
            list.add(structureoceanmonumentpieces$roomdefinition2);
            return list;
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            int i = Math.max(worldIn.getSeaLevel(), 64) - this.boundingBox.minY;
            this.processWorld8(worldIn, structureBoundingBoxIn, 0, 0, 0, 58, i, 58, false);
            this.processFlag(false, 0, worldIn, randomIn, structureBoundingBoxIn);
            this.processFlag(true, 33, worldIn, randomIn, structureBoundingBoxIn);
            this.processWorld2(worldIn, randomIn, structureBoundingBoxIn);
            this.processWorld3(worldIn, randomIn, structureBoundingBoxIn);
            this.processWorld4(worldIn, randomIn, structureBoundingBoxIn);
            this.processWorld5(worldIn, randomIn, structureBoundingBoxIn);
            this.processWorld6(worldIn, randomIn, structureBoundingBoxIn);
            this.processWorld7(worldIn, randomIn, structureBoundingBoxIn);

            for (int j = 0; j < 7; ++j)
            {
                int k = 0;

                while (k < 7)
                {
                    if (k == 0 && j == 3)
                    {
                        k = 6;
                    }

                    int l = j * 9;
                    int i1 = k * 9;

                    for (int j1 = 0; j1 < 4; ++j1)
                    {
                        for (int k1 = 0; k1 < 4; ++k1)
                        {
                            this.setBlockState(worldIn, iBlockState2, l + j1, 0, i1 + k1, structureBoundingBoxIn);
                            this.replaceAirAndLiquidDownwards(worldIn, iBlockState2, l + j1, -1, i1 + k1, structureBoundingBoxIn);
                        }
                    }

                    if (j != 0 && j != 6)
                    {
                        k += 6;
                    }
                    else
                    {
                        ++k;
                    }
                }
            }

            for (int l1 = 0; l1 < 5; ++l1)
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, -1 - l1, 0 + l1 * 2, -1 - l1, -1 - l1, 23, 58 + l1, false);
                this.processWorld8(worldIn, structureBoundingBoxIn, 58 + l1, 0 + l1 * 2, -1 - l1, 58 + l1, 23, 58 + l1, false);
                this.processWorld8(worldIn, structureBoundingBoxIn, 0 - l1, 0 + l1 * 2, -1 - l1, 57 + l1, 23, -1 - l1, false);
                this.processWorld8(worldIn, structureBoundingBoxIn, 0 - l1, 0 + l1 * 2, 58 + l1, 57 + l1, 23, 58 + l1, false);
            }

            for (StructureOceanMonumentPieces.Piece structureoceanmonumentpieces$piece : this.itemList)
            {
                if (structureoceanmonumentpieces$piece.getBoundingBox().intersectsWith(structureBoundingBoxIn))
                {
                    structureoceanmonumentpieces$piece.addComponentParts(worldIn, randomIn, structureBoundingBoxIn);
                }
            }

            return true;
        }

        private void processFlag(boolean enabled, int value, World worldIn, Random random, StructureBoundingBox structureBoundingBox)
        {
            int i = 24;

            if (this.checkStructureBoundingBox(structureBoundingBox, value, 0, value + 23, 20))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 0, 0, 0, value + 24, 0, 20, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, value + 0, 1, 0, value + 24, 10, 20, false);

                for (int j = 0; j < 4; ++j)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, value + j, j + 1, j, value + j, j + 1, 20, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, value + j + 7, j + 5, j + 7, value + j + 7, j + 5, 20, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, value + 17 - j, j + 5, j + 7, value + 17 - j, j + 5, 20, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, value + 24 - j, j + 1, j, value + 24 - j, j + 1, 20, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, value + j + 1, j + 1, j, value + 23 - j, j + 1, j, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, value + j + 8, j + 5, j + 7, value + 16 - j, j + 5, j + 7, iBlockState2, iBlockState2, false);
                }

                this.fillWithBlocks(worldIn, structureBoundingBox, value + 4, 4, 4, value + 6, 4, 20, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 7, 4, 4, value + 17, 4, 6, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 18, 4, 4, value + 20, 4, 20, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 11, 8, 11, value + 13, 8, 20, iBlockState, iBlockState, false);
                this.setBlockState(worldIn, iBlockState4, value + 12, 9, 12, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState4, value + 12, 9, 15, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState4, value + 12, 9, 18, structureBoundingBox);
                int j1 = enabled ? value + 19 : value + 5;
                int k = enabled ? value + 5 : value + 19;

                for (int l = 20; l >= 5; l -= 3)
                {
                    this.setBlockState(worldIn, iBlockState4, j1, 5, l, structureBoundingBox);
                }

                for (int k1 = 19; k1 >= 7; k1 -= 3)
                {
                    this.setBlockState(worldIn, iBlockState4, k, 5, k1, structureBoundingBox);
                }

                for (int l1 = 0; l1 < 4; ++l1)
                {
                    int i1 = enabled ? value + (24 - (17 - l1 * 3)) : value + 17 - l1 * 3;
                    this.setBlockState(worldIn, iBlockState4, i1, 5, 5, structureBoundingBox);
                }

                this.setBlockState(worldIn, iBlockState4, k, 5, 5, structureBoundingBox);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 11, 1, 12, value + 13, 7, 12, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 12, 1, 11, value + 12, 7, 13, iBlockState, iBlockState, false);
            }
        }

        private void processWorld2(World worldIn, Random random, StructureBoundingBox structureBoundingBox)
        {
            if (this.checkStructureBoundingBox(structureBoundingBox, 22, 5, 35, 17))
            {
                this.processWorld8(worldIn, structureBoundingBox, 25, 0, 0, 32, 8, 20, false);

                for (int i = 0; i < 4; ++i)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, 24, 2, 5 + i * 4, 24, 4, 5 + i * 4, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, 22, 4, 5 + i * 4, 23, 4, 5 + i * 4, iBlockState2, iBlockState2, false);
                    this.setBlockState(worldIn, iBlockState2, 25, 5, 5 + i * 4, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState2, 26, 6, 5 + i * 4, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState5, 26, 5, 5 + i * 4, structureBoundingBox);
                    this.fillWithBlocks(worldIn, structureBoundingBox, 33, 2, 5 + i * 4, 33, 4, 5 + i * 4, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, 34, 4, 5 + i * 4, 35, 4, 5 + i * 4, iBlockState2, iBlockState2, false);
                    this.setBlockState(worldIn, iBlockState2, 32, 5, 5 + i * 4, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState2, 31, 6, 5 + i * 4, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState5, 31, 5, 5 + i * 4, structureBoundingBox);
                    this.fillWithBlocks(worldIn, structureBoundingBox, 27, 6, 5 + i * 4, 30, 6, 5 + i * 4, iBlockState, iBlockState, false);
                }
            }
        }

        private void processWorld3(World worldIn, Random random, StructureBoundingBox structureBoundingBox)
        {
            if (this.checkStructureBoundingBox(structureBoundingBox, 15, 20, 42, 21))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 15, 0, 21, 42, 0, 21, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 26, 1, 21, 31, 3, 21, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 21, 12, 21, 36, 12, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 17, 11, 21, 40, 11, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 16, 10, 21, 41, 10, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 15, 7, 21, 42, 9, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 16, 6, 21, 41, 6, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 17, 5, 21, 40, 5, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 21, 4, 21, 36, 4, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 22, 3, 21, 26, 3, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 31, 3, 21, 35, 3, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 23, 2, 21, 25, 2, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 32, 2, 21, 34, 2, 21, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 28, 4, 20, 29, 4, 21, iBlockState2, iBlockState2, false);
                this.setBlockState(worldIn, iBlockState2, 27, 3, 21, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 30, 3, 21, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 26, 2, 21, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 31, 2, 21, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 25, 1, 21, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 32, 1, 21, structureBoundingBox);

                for (int i = 0; i < 7; ++i)
                {
                    this.setBlockState(worldIn, iBlockState3, 28 - i, 6 + i, 21, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState3, 29 + i, 6 + i, 21, structureBoundingBox);
                }

                for (int j = 0; j < 4; ++j)
                {
                    this.setBlockState(worldIn, iBlockState3, 28 - j, 9 + j, 21, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState3, 29 + j, 9 + j, 21, structureBoundingBox);
                }

                this.setBlockState(worldIn, iBlockState3, 28, 12, 21, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState3, 29, 12, 21, structureBoundingBox);

                for (int k = 0; k < 3; ++k)
                {
                    this.setBlockState(worldIn, iBlockState3, 22 - k * 2, 8, 21, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState3, 22 - k * 2, 9, 21, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState3, 35 + k * 2, 8, 21, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState3, 35 + k * 2, 9, 21, structureBoundingBox);
                }

                this.processWorld8(worldIn, structureBoundingBox, 15, 13, 21, 42, 15, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 15, 1, 21, 15, 6, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 16, 1, 21, 16, 5, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 17, 1, 21, 20, 4, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 21, 1, 21, 21, 3, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 22, 1, 21, 22, 2, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 23, 1, 21, 24, 1, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 42, 1, 21, 42, 6, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 41, 1, 21, 41, 5, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 37, 1, 21, 40, 4, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 36, 1, 21, 36, 3, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 33, 1, 21, 34, 1, 21, false);
                this.processWorld8(worldIn, structureBoundingBox, 35, 1, 21, 35, 2, 21, false);
            }
        }

        private void processWorld4(World worldIn, Random random, StructureBoundingBox structureBoundingBox)
        {
            if (this.checkStructureBoundingBox(structureBoundingBox, 21, 21, 36, 36))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 21, 0, 22, 36, 0, 36, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 21, 1, 22, 36, 23, 36, false);

                for (int i = 0; i < 4; ++i)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, 21 + i, 13 + i, 21 + i, 36 - i, 13 + i, 21 + i, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, 21 + i, 13 + i, 36 - i, 36 - i, 13 + i, 36 - i, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, 21 + i, 13 + i, 22 + i, 21 + i, 13 + i, 35 - i, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBox, 36 - i, 13 + i, 22 + i, 36 - i, 13 + i, 35 - i, iBlockState2, iBlockState2, false);
                }

                this.fillWithBlocks(worldIn, structureBoundingBox, 25, 16, 25, 32, 16, 32, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 25, 17, 25, 25, 19, 25, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 32, 17, 25, 32, 19, 25, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 25, 17, 32, 25, 19, 32, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 32, 17, 32, 32, 19, 32, iBlockState2, iBlockState2, false);
                this.setBlockState(worldIn, iBlockState2, 26, 20, 26, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 27, 21, 27, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState5, 27, 20, 27, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 26, 20, 31, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 27, 21, 30, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState5, 27, 20, 30, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 31, 20, 31, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 30, 21, 30, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState5, 30, 20, 30, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 31, 20, 26, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState2, 30, 21, 27, structureBoundingBox);
                this.setBlockState(worldIn, iBlockState5, 30, 20, 27, structureBoundingBox);
                this.fillWithBlocks(worldIn, structureBoundingBox, 28, 21, 27, 29, 21, 27, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 27, 21, 28, 27, 21, 29, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 28, 21, 30, 29, 21, 30, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 30, 21, 28, 30, 21, 29, iBlockState, iBlockState, false);
            }
        }

        private void processWorld5(World worldIn, Random random, StructureBoundingBox structureBoundingBox)
        {
            if (this.checkStructureBoundingBox(structureBoundingBox, 0, 21, 6, 58))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 0, 0, 21, 6, 0, 57, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 0, 1, 21, 6, 7, 57, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 4, 4, 21, 6, 4, 53, iBlockState, iBlockState, false);

                for (int i = 0; i < 4; ++i)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, i, i + 1, 21, i, i + 1, 57 - i, iBlockState2, iBlockState2, false);
                }

                for (int j = 23; j < 53; j += 3)
                {
                    this.setBlockState(worldIn, iBlockState4, 5, 5, j, structureBoundingBox);
                }

                this.setBlockState(worldIn, iBlockState4, 5, 5, 52, structureBoundingBox);

                for (int k = 0; k < 4; ++k)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, k, k + 1, 21, k, k + 1, 57 - k, iBlockState2, iBlockState2, false);
                }

                this.fillWithBlocks(worldIn, structureBoundingBox, 4, 1, 52, 6, 3, 52, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 5, 1, 51, 5, 3, 53, iBlockState, iBlockState, false);
            }

            if (this.checkStructureBoundingBox(structureBoundingBox, 51, 21, 58, 58))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 51, 0, 21, 57, 0, 57, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 51, 1, 21, 57, 7, 57, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 51, 4, 21, 53, 4, 53, iBlockState, iBlockState, false);

                for (int l = 0; l < 4; ++l)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, 57 - l, l + 1, 21, 57 - l, l + 1, 57 - l, iBlockState2, iBlockState2, false);
                }

                for (int i1 = 23; i1 < 53; i1 += 3)
                {
                    this.setBlockState(worldIn, iBlockState4, 52, 5, i1, structureBoundingBox);
                }

                this.setBlockState(worldIn, iBlockState4, 52, 5, 52, structureBoundingBox);
                this.fillWithBlocks(worldIn, structureBoundingBox, 51, 1, 52, 53, 3, 52, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 52, 1, 51, 52, 3, 53, iBlockState, iBlockState, false);
            }

            if (this.checkStructureBoundingBox(structureBoundingBox, 0, 51, 57, 57))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 7, 0, 51, 50, 0, 57, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 7, 1, 51, 50, 10, 57, false);

                for (int j1 = 0; j1 < 4; ++j1)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, j1 + 1, j1 + 1, 57 - j1, 56 - j1, j1 + 1, 57 - j1, iBlockState2, iBlockState2, false);
                }
            }
        }

        private void processWorld6(World worldIn, Random random, StructureBoundingBox structureBoundingBox)
        {
            if (this.checkStructureBoundingBox(structureBoundingBox, 7, 21, 13, 50))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 7, 0, 21, 13, 0, 50, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 7, 1, 21, 13, 10, 50, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 11, 8, 21, 13, 8, 53, iBlockState, iBlockState, false);

                for (int i = 0; i < 4; ++i)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, i + 7, i + 5, 21, i + 7, i + 5, 54, iBlockState2, iBlockState2, false);
                }

                for (int j = 21; j <= 45; j += 3)
                {
                    this.setBlockState(worldIn, iBlockState4, 12, 9, j, structureBoundingBox);
                }
            }

            if (this.checkStructureBoundingBox(structureBoundingBox, 44, 21, 50, 54))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 44, 0, 21, 50, 0, 50, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 44, 1, 21, 50, 10, 50, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 44, 8, 21, 46, 8, 53, iBlockState, iBlockState, false);

                for (int k = 0; k < 4; ++k)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, 50 - k, k + 5, 21, 50 - k, k + 5, 54, iBlockState2, iBlockState2, false);
                }

                for (int l = 21; l <= 45; l += 3)
                {
                    this.setBlockState(worldIn, iBlockState4, 45, 9, l, structureBoundingBox);
                }
            }

            if (this.checkStructureBoundingBox(structureBoundingBox, 8, 44, 49, 54))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 14, 0, 44, 43, 0, 50, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 14, 1, 44, 43, 10, 50, false);

                for (int i1 = 12; i1 <= 45; i1 += 3)
                {
                    this.setBlockState(worldIn, iBlockState4, i1, 9, 45, structureBoundingBox);
                    this.setBlockState(worldIn, iBlockState4, i1, 9, 52, structureBoundingBox);

                    if (i1 == 12 || i1 == 18 || i1 == 24 || i1 == 33 || i1 == 39 || i1 == 45)
                    {
                        this.setBlockState(worldIn, iBlockState4, i1, 9, 47, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 9, 50, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 10, 45, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 10, 46, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 10, 51, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 10, 52, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 11, 47, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 11, 50, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 12, 48, structureBoundingBox);
                        this.setBlockState(worldIn, iBlockState4, i1, 12, 49, structureBoundingBox);
                    }
                }

                for (int j1 = 0; j1 < 3; ++j1)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, 8 + j1, 5 + j1, 54, 49 - j1, 5 + j1, 54, iBlockState, iBlockState, false);
                }

                this.fillWithBlocks(worldIn, structureBoundingBox, 11, 8, 54, 46, 8, 54, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 14, 8, 44, 43, 8, 53, iBlockState, iBlockState, false);
            }
        }

        private void processWorld7(World worldIn, Random random, StructureBoundingBox structureBoundingBox)
        {
            if (this.checkStructureBoundingBox(structureBoundingBox, 14, 21, 20, 43))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 14, 0, 21, 20, 0, 43, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 14, 1, 22, 20, 14, 43, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 18, 12, 22, 20, 12, 39, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 18, 12, 21, 20, 12, 21, iBlockState2, iBlockState2, false);

                for (int i = 0; i < 4; ++i)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, i + 14, i + 9, 21, i + 14, i + 9, 43 - i, iBlockState2, iBlockState2, false);
                }

                for (int j = 23; j <= 39; j += 3)
                {
                    this.setBlockState(worldIn, iBlockState4, 19, 13, j, structureBoundingBox);
                }
            }

            if (this.checkStructureBoundingBox(structureBoundingBox, 37, 21, 43, 43))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 37, 0, 21, 43, 0, 43, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 37, 1, 22, 43, 14, 43, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 37, 12, 22, 39, 12, 39, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 37, 12, 21, 39, 12, 21, iBlockState2, iBlockState2, false);

                for (int k = 0; k < 4; ++k)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, 43 - k, k + 9, 21, 43 - k, k + 9, 43 - k, iBlockState2, iBlockState2, false);
                }

                for (int l = 23; l <= 39; l += 3)
                {
                    this.setBlockState(worldIn, iBlockState4, 38, 13, l, structureBoundingBox);
                }
            }

            if (this.checkStructureBoundingBox(structureBoundingBox, 15, 37, 42, 43))
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, 21, 0, 37, 36, 0, 43, iBlockState, iBlockState, false);
                this.processWorld8(worldIn, structureBoundingBox, 21, 1, 37, 36, 14, 43, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, 21, 12, 37, 36, 12, 39, iBlockState, iBlockState, false);

                for (int i1 = 0; i1 < 4; ++i1)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBox, 15 + i1, i1 + 9, 43 - i1, 42 - i1, i1 + 9, 43 - i1, iBlockState2, iBlockState2, false);
                }

                for (int j1 = 21; j1 <= 36; j1 += 3)
                {
                    this.setBlockState(worldIn, iBlockState4, j1, 13, 38, structureBoundingBox);
                }
            }
        }
    }

    public static class MonumentCoreRoom extends StructureOceanMonumentPieces.Piece
    {
        public MonumentCoreRoom()
        {
        }

        public MonumentCoreRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            super(1, facing, roomDefinition, 2, 2, 2);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            this.processWorld10(worldIn, structureBoundingBoxIn, 1, 8, 0, 14, 8, 14, iBlockState);
            int i = 7;
            IBlockState iblockstate = iBlockState2;
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, 0, 0, i, 15, iblockstate, iblockstate, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, i, 0, 15, i, 15, iblockstate, iblockstate, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 0, 15, i, 0, iblockstate, iblockstate, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 15, 14, i, 15, iblockstate, iblockstate, false);

            for (i = 1; i <= 6; ++i)
            {
                iblockstate = iBlockState2;

                if (i == 2 || i == 6)
                {
                    iblockstate = iBlockState;
                }

                for (int j = 0; j <= 15; j += 15)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, j, i, 0, j, i, 1, iblockstate, iblockstate, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, j, i, 6, j, i, 9, iblockstate, iblockstate, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, j, i, 14, j, i, 15, iblockstate, iblockstate, false);
                }

                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 0, 1, i, 0, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, i, 0, 9, i, 0, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 14, i, 0, 14, i, 0, iblockstate, iblockstate, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 15, 14, i, 15, iblockstate, iblockstate, false);
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 3, 6, 9, 6, 9, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 4, 7, 8, 5, 8, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);

            for (i = 3; i <= 6; i += 3)
            {
                for (int k = 6; k <= 9; k += 3)
                {
                    this.setBlockState(worldIn, iBlockState5, k, i, 6, structureBoundingBoxIn);
                    this.setBlockState(worldIn, iBlockState5, k, i, 9, structureBoundingBoxIn);
                }
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 6, 5, 2, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 9, 5, 2, 9, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 1, 6, 10, 2, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 1, 9, 10, 2, 9, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 5, 6, 2, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 1, 5, 9, 2, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 10, 6, 2, 10, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 1, 10, 9, 2, 10, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 5, 5, 6, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 10, 5, 6, 10, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 2, 5, 10, 6, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 2, 10, 10, 6, 10, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 7, 1, 5, 7, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 7, 1, 10, 7, 6, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 7, 9, 5, 7, 14, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 7, 9, 10, 7, 14, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 7, 5, 6, 7, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 7, 10, 6, 7, 10, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 7, 5, 14, 7, 5, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 7, 10, 14, 7, 10, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 2, 2, 1, 3, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 2, 3, 1, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 2, 13, 1, 3, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 12, 1, 2, 12, 1, 2, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 12, 2, 1, 13, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 13, 3, 1, 13, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 12, 13, 1, 13, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 12, 1, 13, 12, 1, 13, iBlockState2, iBlockState2, false);
            return true;
        }
    }

    interface MonumentRoomFitHelper
    {
        boolean checkStructureOceanMonumentPiecesRoomDefinition(StructureOceanMonumentPieces.RoomDefinition roomDefinition);

        StructureOceanMonumentPieces.Piece computeStructureOceanMonumentPiecesPieceFromEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random);
    }

    public static class Penthouse extends StructureOceanMonumentPieces.Piece
    {
        public Penthouse()
        {
        }

        public Penthouse(EnumFacing facing, StructureBoundingBox structureBoundingBox)
        {
            super(facing, structureBoundingBox);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, -1, 2, 11, -1, 11, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, -1, 0, 1, -1, 11, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 12, -1, 0, 13, -1, 11, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, -1, 0, 11, -1, 1, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, -1, 12, 11, -1, 13, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 0, 0, 0, 0, 13, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 0, 0, 13, 0, 13, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 0, 0, 12, 0, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 0, 13, 12, 0, 13, iBlockState2, iBlockState2, false);

            for (int i = 2; i <= 11; i += 3)
            {
                this.setBlockState(worldIn, iBlockState5, 0, 0, i, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 13, 0, i, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, i, 0, 0, structureBoundingBoxIn);
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 0, 3, 4, 0, 9, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 0, 3, 11, 0, 9, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 4, 0, 9, 9, 0, 11, iBlockState2, iBlockState2, false);
            this.setBlockState(worldIn, iBlockState2, 5, 0, 8, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 8, 0, 8, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 10, 0, 10, structureBoundingBoxIn);
            this.setBlockState(worldIn, iBlockState2, 3, 0, 10, structureBoundingBoxIn);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 0, 3, 3, 0, 7, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 0, 3, 10, 0, 7, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 0, 10, 7, 0, 10, iBlockState3, iBlockState3, false);
            int l = 3;

            for (int j = 0; j < 2; ++j)
            {
                for (int k = 2; k <= 8; k += 3)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, l, 0, k, l, 2, k, iBlockState2, iBlockState2, false);
                }

                l = 10;
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 0, 10, 5, 2, 10, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 8, 0, 10, 8, 2, 10, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, -1, 7, 7, -1, 8, iBlockState3, iBlockState3, false);
            this.processWorld8(worldIn, structureBoundingBoxIn, 6, -1, 3, 7, -1, 4, false);
            this.checkWorld(worldIn, structureBoundingBoxIn, 6, 1, 6);
            return true;
        }
    }

    public abstract static class Piece extends StructureComponent
    {
        protected static final IBlockState iBlockState = Blocks.prismarine.getStateFromMeta(BlockPrismarine.ROUGH_META);
        protected static final IBlockState iBlockState2 = Blocks.prismarine.getStateFromMeta(BlockPrismarine.BRICKS_META);
        protected static final IBlockState iBlockState3 = Blocks.prismarine.getStateFromMeta(BlockPrismarine.DARK_META);
        protected static final IBlockState iBlockState4 = iBlockState2;
        protected static final IBlockState iBlockState5 = Blocks.sea_lantern.getDefaultState();
        protected static final IBlockState iBlockState6 = Blocks.water.getDefaultState();
        protected static final int intValue = computeIntFromInt(2, 0, 0);
        protected static final int intValue2 = computeIntFromInt(2, 2, 0);
        protected static final int intValue3 = computeIntFromInt(0, 1, 0);
        protected static final int intValue4 = computeIntFromInt(4, 1, 0);
        protected StructureOceanMonumentPieces.RoomDefinition roomDefinition3;

        protected static final int computeIntFromInt(int posX, int posY, int posZ)
        {
            return posY * 25 + posZ * 5 + posX;
        }

        public Piece()
        {
            super(0);
        }

        public Piece(int value)
        {
            super(value);
        }

        public Piece(EnumFacing coordBaseMode, StructureBoundingBox boundingBox)
        {
            super(1);
            this.coordBaseMode = coordBaseMode;
            this.boundingBox = boundingBox;
        }

        protected Piece(int value, EnumFacing coordBaseMode, StructureOceanMonumentPieces.RoomDefinition roomDefinition3, int posX, int posY, int posZ)
        {
            super(value);
            this.coordBaseMode = coordBaseMode;
            this.roomDefinition3 = roomDefinition3;
            int i = roomDefinition3.intValue;
            int j = i % 5;
            int k = i / 5 % 5;
            int l = i / 25;

            if (coordBaseMode != EnumFacing.NORTH && coordBaseMode != EnumFacing.SOUTH)
            {
                this.boundingBox = new StructureBoundingBox(0, 0, 0, posZ * 8 - 1, posY * 4 - 1, posX * 8 - 1);
            }
            else
            {
                this.boundingBox = new StructureBoundingBox(0, 0, 0, posX * 8 - 1, posY * 4 - 1, posZ * 8 - 1);
            }

            switch (coordBaseMode)
            {
                case NORTH:
                    this.boundingBox.offset(j * 8, l * 4, -(k + posZ) * 8 + 1);
                    break;

                case SOUTH:
                    this.boundingBox.offset(j * 8, l * 4, k * 8);
                    break;

                case WEST:
                    this.boundingBox.offset(-(k + posZ) * 8 + 1, l * 4, j * 8);
                    break;

                default:
                    this.boundingBox.offset(k * 8, l * 4, j * 8);
            }
        }

        protected void writeStructureToNBT(NBTTagCompound tagCompound)
        {
        }

        protected void readStructureFromNBT(NBTTagCompound tagCompound)
        {
        }

        protected void processWorld8(World world, StructureBoundingBox structureBoundingBox, int srcX, int srcY, int srcZ, int destX, int destY, int destZ, boolean enabled)
        {
            for (int i = srcY; i <= destY; ++i)
            {
                for (int j = srcX; j <= destX; ++j)
                {
                    for (int k = srcZ; k <= destZ; ++k)
                    {
                        if (!enabled || this.getBlockStateFromPos(world, j, i, k, structureBoundingBox).getBlock().getMaterial() != Material.air)
                        {
                            if (this.getYWithOffset(i) >= world.getSeaLevel())
                            {
                                this.setBlockState(world, Blocks.air.getDefaultState(), j, i, k, structureBoundingBox);
                            }
                            else
                            {
                                this.setBlockState(world, iBlockState6, j, i, k, structureBoundingBox);
                            }
                        }
                    }
                }
            }
        }

        protected void processWorld9(World worldIn, StructureBoundingBox structureBoundingBox, int value, int value2, boolean enabled)
        {
            if (enabled)
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 0, 0, value2 + 0, value + 2, 0, value2 + 8 - 1, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 5, 0, value2 + 0, value + 8 - 1, 0, value2 + 8 - 1, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 3, 0, value2 + 0, value + 4, 0, value2 + 2, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 3, 0, value2 + 5, value + 4, 0, value2 + 8 - 1, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 3, 0, value2 + 2, value + 4, 0, value2 + 2, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 3, 0, value2 + 5, value + 4, 0, value2 + 5, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 2, 0, value2 + 3, value + 2, 0, value2 + 4, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 5, 0, value2 + 3, value + 5, 0, value2 + 4, iBlockState2, iBlockState2, false);
            }
            else
            {
                this.fillWithBlocks(worldIn, structureBoundingBox, value + 0, 0, value2 + 0, value + 8 - 1, 0, value2 + 8 - 1, iBlockState, iBlockState, false);
            }
        }

        protected void processWorld10(World worldIn, StructureBoundingBox structureBoundingBox, int srcX, int srcY, int srcZ, int destX, int destY, int destZ, IBlockState blockState)
        {
            for (int i = srcY; i <= destY; ++i)
            {
                for (int j = srcX; j <= destX; ++j)
                {
                    for (int k = srcZ; k <= destZ; ++k)
                    {
                        if (this.getBlockStateFromPos(worldIn, j, i, k, structureBoundingBox) == iBlockState6)
                        {
                            this.setBlockState(worldIn, blockState, j, i, k, structureBoundingBox);
                        }
                    }
                }
            }
        }

        protected boolean checkStructureBoundingBox(StructureBoundingBox structureBoundingBox, int value, int value2, int value3, int value4)
        {
            int i = this.getXWithOffset(value, value2);
            int j = this.getZWithOffset(value, value2);
            int k = this.getXWithOffset(value3, value4);
            int l = this.getZWithOffset(value3, value4);
            return structureBoundingBox.intersectsWith(Math.min(i, k), Math.min(j, l), Math.max(i, k), Math.max(j, l));
        }

        protected boolean checkWorld(World worldIn, StructureBoundingBox structureBoundingBox, int posX, int posY, int posZ)
        {
            int i = this.getXWithOffset(posX, posZ);
            int j = this.getYWithOffset(posY);
            int k = this.getZWithOffset(posX, posZ);

            if (structureBoundingBox.isVecInside(new BlockPos(i, j, k)))
            {
                EntityGuardian entityguardian = new EntityGuardian(worldIn);
                entityguardian.setElder(true);
                entityguardian.heal(entityguardian.getMaxHealth());
                entityguardian.setLocationAndAngles((double)i + 0.5D, (double)j, (double)k + 0.5D, 0.0F, 0.0F);
                entityguardian.onInitialSpawn(worldIn.getDifficultyForLocation(new BlockPos(entityguardian)), (IEntityLivingData)null);
                worldIn.spawnEntityInWorld(entityguardian);
                return true;
            }
            else
            {
                return false;
            }
        }
    }

    static class RoomDefinition
    {
        int intValue;
        StructureOceanMonumentPieces.RoomDefinition[] roomDefinitionArray = new StructureOceanMonumentPieces.RoomDefinition[6];
        boolean[] enabledFlagArray = new boolean[6];
        boolean enabledFlag;
        boolean enabledFlag2;
        int intValue2;

        public RoomDefinition(int intValue)
        {
            this.intValue = intValue;
        }

        public void processEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            this.roomDefinitionArray[facing.getIndex()] = roomDefinition;
            roomDefinition.roomDefinitionArray[facing.getOpposite().getIndex()] = this;
        }

        public void handleAction()
        {
            for (int i = 0; i < 6; ++i)
            {
                this.enabledFlagArray[i] = this.roomDefinitionArray[i] != null;
            }
        }

        public boolean checkInt(int intValue2)
        {
            if (this.enabledFlag2)
            {
                return true;
            }
            else
            {
                this.intValue2 = intValue2;

                for (int i = 0; i < 6; ++i)
                {
                    if (this.roomDefinitionArray[i] != null && this.enabledFlagArray[i] && this.roomDefinitionArray[i].intValue2 != intValue2 && this.roomDefinitionArray[i].checkInt(intValue2))
                    {
                        return true;
                    }
                }

                return false;
            }
        }

        public boolean checkState()
        {
            return this.intValue >= 75;
        }

        public int fetchInt()
        {
            int i = 0;

            for (int j = 0; j < 6; ++j)
            {
                if (this.enabledFlagArray[j])
                {
                    ++i;
                }
            }

            return i;
        }
    }

    public static class SimpleRoom extends StructureOceanMonumentPieces.Piece
    {
        private int intValue5;

        public SimpleRoom()
        {
        }

        public SimpleRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            super(1, facing, roomDefinition, 1, 1, 1);
            this.intValue5 = random.nextInt(3);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            if (this.roomDefinition3.intValue / 25 > 0)
            {
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 0, this.roomDefinition3.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
            }

            if (this.roomDefinition3.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 4, 1, 6, 4, 6, iBlockState);
            }

            boolean flag = this.intValue5 != 0 && randomIn.nextBoolean() && !this.roomDefinition3.enabledFlagArray[EnumFacing.DOWN.getIndex()] && !this.roomDefinition3.enabledFlagArray[EnumFacing.UP.getIndex()] && this.roomDefinition3.fetchInt() > 1;

            if (this.intValue5 == 0)
            {
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 2, 1, 2, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 2, 3, 2, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 2, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 2, 2, 0, iBlockState, iBlockState, false);
                this.setBlockState(worldIn, iBlockState5, 1, 2, 1, structureBoundingBoxIn);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 0, 7, 1, 2, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 3, 0, 7, 3, 2, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 0, 7, 2, 2, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 0, 6, 2, 0, iBlockState, iBlockState, false);
                this.setBlockState(worldIn, iBlockState5, 6, 2, 1, structureBoundingBoxIn);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 5, 2, 1, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 5, 2, 3, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 5, 0, 2, 7, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 2, 2, 7, iBlockState, iBlockState, false);
                this.setBlockState(worldIn, iBlockState5, 1, 2, 6, structureBoundingBoxIn);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 5, 7, 1, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 3, 5, 7, 3, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 5, 7, 2, 7, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 7, 6, 2, 7, iBlockState, iBlockState, false);
                this.setBlockState(worldIn, iBlockState5, 6, 2, 6, structureBoundingBoxIn);

                if (this.roomDefinition3.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 0, 4, 3, 0, iBlockState2, iBlockState2, false);
                }
                else
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 0, 4, 3, 1, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 0, 4, 2, 0, iBlockState, iBlockState, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 1, 1, iBlockState2, iBlockState2, false);
                }

                if (this.roomDefinition3.enabledFlagArray[EnumFacing.NORTH.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 7, 4, 3, 7, iBlockState2, iBlockState2, false);
                }
                else
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 6, 4, 3, 7, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 7, 4, 2, 7, iBlockState, iBlockState, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 6, 4, 1, 7, iBlockState2, iBlockState2, false);
                }

                if (this.roomDefinition3.enabledFlagArray[EnumFacing.WEST.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 3, 0, 3, 4, iBlockState2, iBlockState2, false);
                }
                else
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 3, 1, 3, 4, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 3, 0, 2, 4, iBlockState, iBlockState, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 3, 1, 1, 4, iBlockState2, iBlockState2, false);
                }

                if (this.roomDefinition3.enabledFlagArray[EnumFacing.EAST.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 3, 7, 3, 4, iBlockState2, iBlockState2, false);
                }
                else
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 3, 3, 7, 3, 4, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 3, 7, 2, 4, iBlockState, iBlockState, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 3, 7, 1, 4, iBlockState2, iBlockState2, false);
                }
            }
            else if (this.intValue5 == 1)
            {
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 2, 2, 3, 2, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 5, 2, 3, 5, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 5, 5, 3, 5, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 2, 5, 3, 2, iBlockState2, iBlockState2, false);
                this.setBlockState(worldIn, iBlockState5, 2, 2, 2, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 2, 2, 5, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 5, 2, 5, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 5, 2, 2, structureBoundingBoxIn);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 1, 3, 0, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 1, 0, 3, 1, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 7, 1, 3, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 6, 0, 3, 6, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 7, 7, 3, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 6, 7, 3, 6, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 0, 7, 3, 0, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 1, 7, 3, 1, iBlockState2, iBlockState2, false);
                this.setBlockState(worldIn, iBlockState, 1, 2, 0, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState, 0, 2, 1, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState, 1, 2, 7, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState, 0, 2, 6, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState, 6, 2, 7, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState, 7, 2, 6, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState, 6, 2, 0, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState, 7, 2, 1, structureBoundingBoxIn);

                if (!this.roomDefinition3.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 6, 3, 0, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 6, 2, 0, iBlockState, iBlockState, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 6, 1, 0, iBlockState2, iBlockState2, false);
                }

                if (!this.roomDefinition3.enabledFlagArray[EnumFacing.NORTH.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 7, 6, 3, 7, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 6, 2, 7, iBlockState, iBlockState, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 7, 6, 1, 7, iBlockState2, iBlockState2, false);
                }

                if (!this.roomDefinition3.enabledFlagArray[EnumFacing.WEST.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 1, 0, 3, 6, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 1, 0, 2, 6, iBlockState, iBlockState, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 1, 0, 1, 6, iBlockState2, iBlockState2, false);
                }

                if (!this.roomDefinition3.enabledFlagArray[EnumFacing.EAST.getIndex()])
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 1, 7, 3, 6, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 1, 7, 2, 6, iBlockState, iBlockState, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 1, 7, 1, 6, iBlockState2, iBlockState2, false);
                }
            }
            else if (this.intValue5 == 2)
            {
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 0, 7, 1, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 6, 1, 0, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 7, 6, 1, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 7, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 0, 7, 2, 7, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 6, 2, 0, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 6, 2, 7, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 0, 3, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 0, 7, 3, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 6, 3, 0, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 7, 6, 3, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, iBlockState3, iBlockState3, false);

                if (this.roomDefinition3.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
                {
                    this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
                }

                if (this.roomDefinition3.enabledFlagArray[EnumFacing.NORTH.getIndex()])
                {
                    this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, false);
                }

                if (this.roomDefinition3.enabledFlagArray[EnumFacing.WEST.getIndex()])
                {
                    this.processWorld8(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
                }

                if (this.roomDefinition3.enabledFlagArray[EnumFacing.EAST.getIndex()])
                {
                    this.processWorld8(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, false);
                }
            }

            if (flag)
            {
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 3, 4, 1, 4, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 3, 4, 2, 4, iBlockState, iBlockState, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 3, 4, 3, 4, iBlockState2, iBlockState2, false);
            }

            return true;
        }
    }

    public static class SimpleTopRoom extends StructureOceanMonumentPieces.Piece
    {
        public SimpleTopRoom()
        {
        }

        public SimpleTopRoom(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            super(1, facing, roomDefinition, 1, 1, 1);
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            if (this.roomDefinition3.intValue / 25 > 0)
            {
                this.processWorld9(worldIn, structureBoundingBoxIn, 0, 0, this.roomDefinition3.enabledFlagArray[EnumFacing.DOWN.getIndex()]);
            }

            if (this.roomDefinition3.roomDefinitionArray[EnumFacing.UP.getIndex()] == null)
            {
                this.processWorld10(worldIn, structureBoundingBoxIn, 1, 4, 1, 6, 4, 6, iBlockState);
            }

            for (int i = 1; i <= 6; ++i)
            {
                for (int j = 1; j <= 6; ++j)
                {
                    if (randomIn.nextInt(3) != 0)
                    {
                        int k = 2 + (randomIn.nextInt(4) == 0 ? 0 : 1);
                        this.fillWithBlocks(worldIn, structureBoundingBoxIn, i, k, j, i, 3, j, Blocks.sponge.getStateFromMeta(1), Blocks.sponge.getStateFromMeta(1), false);
                    }
                }
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 0, 7, 1, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 6, 1, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 7, 6, 1, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 7, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 0, 7, 2, 7, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 6, 2, 0, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 6, 2, 7, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 0, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 0, 7, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 6, 3, 0, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 7, 6, 3, 7, iBlockState2, iBlockState2, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, iBlockState3, iBlockState3, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, iBlockState3, iBlockState3, false);

            if (this.roomDefinition3.enabledFlagArray[EnumFacing.SOUTH.getIndex()])
            {
                this.processWorld8(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
            }

            return true;
        }
    }

    public static class WingRoom extends StructureOceanMonumentPieces.Piece
    {
        private int intValue5;

        public WingRoom()
        {
        }

        public WingRoom(EnumFacing facing, StructureBoundingBox structureBoundingBox, int value)
        {
            super(facing, structureBoundingBox);
            this.intValue5 = value & 1;
        }

        public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn)
        {
            if (this.intValue5 == 0)
            {
                for (int i = 0; i < 4; ++i)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10 - i, 3 - i, 20 - i, 12 + i, 3 - i, 20, iBlockState2, iBlockState2, false);
                }

                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 0, 6, 15, 0, 16, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 0, 6, 6, 3, 20, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 16, 0, 6, 16, 3, 20, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 7, 7, 1, 20, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 1, 7, 15, 1, 20, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 6, 9, 3, 6, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 6, 15, 3, 6, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 8, 1, 7, 9, 1, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 7, 14, 1, 7, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 0, 5, 13, 0, 5, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 0, 7, 12, 0, 7, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 8, 0, 10, 8, 0, 12, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 14, 0, 10, 14, 0, 12, iBlockState3, iBlockState3, false);

                for (int i1 = 18; i1 >= 7; i1 -= 3)
                {
                    this.setBlockState(worldIn, iBlockState5, 6, 3, i1, structureBoundingBoxIn);
                    this.setBlockState(worldIn, iBlockState5, 16, 3, i1, structureBoundingBoxIn);
                }

                this.setBlockState(worldIn, iBlockState5, 10, 0, 10, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 12, 0, 10, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 10, 0, 12, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 12, 0, 12, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 8, 3, 6, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 14, 3, 6, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 4, 2, 4, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 4, 1, 4, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 4, 0, 4, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 18, 2, 4, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 18, 1, 4, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 18, 0, 4, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 4, 2, 18, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 4, 1, 18, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 4, 0, 18, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 18, 2, 18, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState5, 18, 1, 18, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 18, 0, 18, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 9, 7, 20, structureBoundingBoxIn);
                this.setBlockState(worldIn, iBlockState2, 13, 7, 20, structureBoundingBoxIn);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 0, 21, 7, 4, 21, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 0, 21, 16, 4, 21, iBlockState2, iBlockState2, false);
                this.checkWorld(worldIn, structureBoundingBoxIn, 11, 2, 16);
            }
            else if (this.intValue5 == 1)
            {
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 3, 18, 13, 3, 20, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 0, 18, 9, 2, 18, iBlockState2, iBlockState2, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 0, 18, 13, 2, 18, iBlockState2, iBlockState2, false);
                int j1 = 9;
                int j = 20;
                int k = 5;

                for (int l = 0; l < 2; ++l)
                {
                    this.setBlockState(worldIn, iBlockState2, j1, k + 1, j, structureBoundingBoxIn);
                    this.setBlockState(worldIn, iBlockState5, j1, k, j, structureBoundingBoxIn);
                    this.setBlockState(worldIn, iBlockState2, j1, k - 1, j, structureBoundingBoxIn);
                    j1 = 13;
                }

                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 7, 15, 3, 14, iBlockState2, iBlockState2, false);
                j1 = 10;

                for (int k1 = 0; k1 < 2; ++k1)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, j1, 0, 10, j1, 6, 10, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, j1, 0, 12, j1, 6, 12, iBlockState2, iBlockState2, false);
                    this.setBlockState(worldIn, iBlockState5, j1, 0, 10, structureBoundingBoxIn);
                    this.setBlockState(worldIn, iBlockState5, j1, 0, 12, structureBoundingBoxIn);
                    this.setBlockState(worldIn, iBlockState5, j1, 4, 10, structureBoundingBoxIn);
                    this.setBlockState(worldIn, iBlockState5, j1, 4, 12, structureBoundingBoxIn);
                    j1 = 12;
                }

                j1 = 8;

                for (int l1 = 0; l1 < 2; ++l1)
                {
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, j1, 0, 7, j1, 2, 7, iBlockState2, iBlockState2, false);
                    this.fillWithBlocks(worldIn, structureBoundingBoxIn, j1, 0, 14, j1, 2, 14, iBlockState2, iBlockState2, false);
                    j1 = 14;
                }

                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 8, 3, 8, 8, 3, 13, iBlockState3, iBlockState3, false);
                this.fillWithBlocks(worldIn, structureBoundingBoxIn, 14, 3, 8, 14, 3, 13, iBlockState3, iBlockState3, false);
                this.checkWorld(worldIn, structureBoundingBoxIn, 11, 5, 13);
            }

            return true;
        }
    }

    static class XDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper
    {
        private XDoubleRoomFitHelper()
        {
        }

        public boolean checkStructureOceanMonumentPiecesRoomDefinition(StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            return roomDefinition.enabledFlagArray[EnumFacing.EAST.getIndex()] && !roomDefinition.roomDefinitionArray[EnumFacing.EAST.getIndex()].enabledFlag;
        }

        public StructureOceanMonumentPieces.Piece computeStructureOceanMonumentPiecesPieceFromEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            roomDefinition.enabledFlag = true;
            roomDefinition.roomDefinitionArray[EnumFacing.EAST.getIndex()].enabledFlag = true;
            return new StructureOceanMonumentPieces.DoubleXRoom(facing, roomDefinition, random);
        }
    }

    static class XYDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper
    {
        private XYDoubleRoomFitHelper()
        {
        }

        public boolean checkStructureOceanMonumentPiecesRoomDefinition(StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            if (roomDefinition.enabledFlagArray[EnumFacing.EAST.getIndex()] && !roomDefinition.roomDefinitionArray[EnumFacing.EAST.getIndex()].enabledFlag && roomDefinition.enabledFlagArray[EnumFacing.UP.getIndex()] && !roomDefinition.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag)
            {
                StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition = roomDefinition.roomDefinitionArray[EnumFacing.EAST.getIndex()];
                return structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.UP.getIndex()] && !structureoceanmonumentpieces$roomdefinition.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag;
            }
            else
            {
                return false;
            }
        }

        public StructureOceanMonumentPieces.Piece computeStructureOceanMonumentPiecesPieceFromEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            roomDefinition.enabledFlag = true;
            roomDefinition.roomDefinitionArray[EnumFacing.EAST.getIndex()].enabledFlag = true;
            roomDefinition.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            roomDefinition.roomDefinitionArray[EnumFacing.EAST.getIndex()].roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            return new StructureOceanMonumentPieces.DoubleXYRoom(facing, roomDefinition, random);
        }
    }

    static class YDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper
    {
        private YDoubleRoomFitHelper()
        {
        }

        public boolean checkStructureOceanMonumentPiecesRoomDefinition(StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            return roomDefinition.enabledFlagArray[EnumFacing.UP.getIndex()] && !roomDefinition.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag;
        }

        public StructureOceanMonumentPieces.Piece computeStructureOceanMonumentPiecesPieceFromEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            roomDefinition.enabledFlag = true;
            roomDefinition.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            return new StructureOceanMonumentPieces.DoubleYRoom(facing, roomDefinition, random);
        }
    }

    static class YZDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper
    {
        private YZDoubleRoomFitHelper()
        {
        }

        public boolean checkStructureOceanMonumentPiecesRoomDefinition(StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            if (roomDefinition.enabledFlagArray[EnumFacing.NORTH.getIndex()] && !roomDefinition.roomDefinitionArray[EnumFacing.NORTH.getIndex()].enabledFlag && roomDefinition.enabledFlagArray[EnumFacing.UP.getIndex()] && !roomDefinition.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag)
            {
                StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition = roomDefinition.roomDefinitionArray[EnumFacing.NORTH.getIndex()];
                return structureoceanmonumentpieces$roomdefinition.enabledFlagArray[EnumFacing.UP.getIndex()] && !structureoceanmonumentpieces$roomdefinition.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag;
            }
            else
            {
                return false;
            }
        }

        public StructureOceanMonumentPieces.Piece computeStructureOceanMonumentPiecesPieceFromEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            roomDefinition.enabledFlag = true;
            roomDefinition.roomDefinitionArray[EnumFacing.NORTH.getIndex()].enabledFlag = true;
            roomDefinition.roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            roomDefinition.roomDefinitionArray[EnumFacing.NORTH.getIndex()].roomDefinitionArray[EnumFacing.UP.getIndex()].enabledFlag = true;
            return new StructureOceanMonumentPieces.DoubleYZRoom(facing, roomDefinition, random);
        }
    }

    static class ZDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper
    {
        private ZDoubleRoomFitHelper()
        {
        }

        public boolean checkStructureOceanMonumentPiecesRoomDefinition(StructureOceanMonumentPieces.RoomDefinition roomDefinition)
        {
            return roomDefinition.enabledFlagArray[EnumFacing.NORTH.getIndex()] && !roomDefinition.roomDefinitionArray[EnumFacing.NORTH.getIndex()].enabledFlag;
        }

        public StructureOceanMonumentPieces.Piece computeStructureOceanMonumentPiecesPieceFromEnumFacing(EnumFacing facing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random)
        {
            StructureOceanMonumentPieces.RoomDefinition structureoceanmonumentpieces$roomdefinition = roomDefinition;

            if (!roomDefinition.enabledFlagArray[EnumFacing.NORTH.getIndex()] || roomDefinition.roomDefinitionArray[EnumFacing.NORTH.getIndex()].enabledFlag)
            {
                structureoceanmonumentpieces$roomdefinition = roomDefinition.roomDefinitionArray[EnumFacing.SOUTH.getIndex()];
            }

            structureoceanmonumentpieces$roomdefinition.enabledFlag = true;
            structureoceanmonumentpieces$roomdefinition.roomDefinitionArray[EnumFacing.NORTH.getIndex()].enabledFlag = true;
            return new StructureOceanMonumentPieces.DoubleZRoom(facing, structureoceanmonumentpieces$roomdefinition, random);
        }
    }
}
