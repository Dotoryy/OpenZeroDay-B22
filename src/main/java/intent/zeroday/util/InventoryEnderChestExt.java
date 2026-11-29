package intent.zeroday.util;
import baritone.api.event.BaritoneEventState;
import baritone.api.event.BaritoneTickEvent;
import baritone.api.event.BaritoneTickType;
import baritone.api.event.BlockClickAction;
import baritone.api.event.PlayerUpdateEvent;
import baritone.api.movement.BlockStateInterface;
import baritone.api.utils.BaritoneBaritoneApiUtil;
import baritone.api.utils.ContainerMemoryStore;
import baritone.api.utils.TrackedInventory;
import baritone.api.utils.WaypointTag;


import baritone.pathing.BaritoneCore;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumFacing;

public final class InventoryEnderChestExt extends BaritoneBaritoneApiUtil {
   private transient List<FutureHelper> entries = new ArrayList<>();
   private transient Integer integer;

   private static final boolean canAcceptS2DPacketOpenWindow(S2DPacketOpenWindow s2DPacketOpenWindow, FutureHelper futureHelper) {
      return FutureHelper.resolveString(futureHelper).equals(s2DPacketOpenWindow.getGuiId()) && FutureHelper.resolveIndex(futureHelper) == s2DPacketOpenWindow.getSlotCount();
   }

   private BlockPos transformBlockPos(BlockPos pos) {
      
      
      BlockStateInterface blockStateInterface = this.baritoneCore.blockStateInterface;
      Block block2 = blockStateInterface.resolveBlockState2(pos).getBlock();
      if (block2 != Blocks.trapped_chest && block2 != Blocks.chest) {
         return null;
      }

      for (int idx = 0; idx < 4; idx++) {
         BlockPos pos2 = pos.offset(EnumFacing.getHorizontal(idx));
         if (blockStateInterface.resolveBlockState2(pos2).getBlock() == block2) {
            return pos2;
         }
      }

      return null;
   }

   @Override
   public synchronized void onPlayerUpdate(PlayerUpdateEvent playerUpdateEvent) {
      
      if (playerUpdateEvent.getBaritoneEventState() == BaritoneEventState.PRE) {
         this.updateState2();
      }
   }

   @Override
   public synchronized void updatePacketHelper(PacketHelper packetHelper) {
      
      
      
      if (BaritoneCore.getBaritoneSettings().containerMemory.value) {
         Packet packet = packetHelper.getPacket();
         if (packetHelper.getBaritoneEventState() == BaritoneEventState.PRE) {
            boolean matchesType = packet instanceof S2DPacketOpenWindow;
            if (matchesType) {
                  S2DPacketOpenWindow s2DPacketOpenWindow2 = packetHelper.getPacket2();
                  this.entries.removeIf((java.util.function.Predicate<intent.zeroday.util.FutureHelper>) InventoryEnderChestExt::canAcceptFutureHelper);
                  System.out
                     .println("Received packet " + s2DPacketOpenWindow2.getGuiId() + " " + s2DPacketOpenWindow2.getEntityId() + " " + s2DPacketOpenWindow2.getSlotCount() + " " + s2DPacketOpenWindow2.getWindowId());
                  System.out.println(s2DPacketOpenWindow2.getWindowTitle());
                  if (s2DPacketOpenWindow2.getWindowTitle() instanceof ChatComponentTranslation
                     && ((ChatComponentTranslation)s2DPacketOpenWindow2.getWindowTitle()).getKey().equals("container.enderchest")) {
                     this.integer = s2DPacketOpenWindow2.getWindowId();
                     return;
                  }

                  this.entries.stream().filter((FutureHelper futureHelper4) -> InventoryEnderChestExt.canAcceptS2DPacketOpenWindow(s2DPacketOpenWindow2, futureHelper4)).findFirst().ifPresent((FutureHelper futureHelper5) -> this.handleS2DPacketOpenWindow(s2DPacketOpenWindow2, futureHelper5));
               }

               matchesType = packet instanceof S2EPacketCloseWindow;

            if (matchesType) {
               this.getEchestsHelper().syncStorage();
            }
         }
      }
   }

   private static final boolean canAcceptFutureHelper(FutureHelper futureHelper2) {
      return System.nanoTime() / 1000000L - FutureHelper.resolveTime(futureHelper2) > 1000L;
   }

   @Override
   public synchronized void updatePacketHelper2(PacketHelper packetHelper2) {
      
      
      
      
      
      
      
      if (BaritoneCore.getBaritoneSettings().containerMemory.value) {
         Packet packet2 = packetHelper2.getPacket();
         if (packetHelper2.getBaritoneEventState() == BaritoneEventState.PRE) {
            boolean matchesType = packet2 instanceof C08PacketPlayerBlockPlacement;
            if (matchesType) {
                  C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlac = packetHelper2.getPacket2();
                  TileEntity tileEntity = this.playerContext.world().getTileEntity(c08PacketPlayerBlockPlac.getPosition());
                  if (tileEntity instanceof TileEntityLockable) {
                     TileEntityLockable tileEntityLockable = (TileEntityLockable)tileEntity;
                     int sizeInventory = tileEntityLockable.getSizeInventory();
                     BlockPos pos3 = tileEntity.getPos();
                     BlockPos pos4 = this.transformBlockPos(pos3);
                     System.out.println(pos3 + " " + pos4);
                     if (pos4 != null) {
                        sizeInventory *= 2;
                        if (pos4.getX() < pos3.getX() || pos4.getZ() < pos3.getZ()) {
                           pos3 = pos4;
                        }
                     }

                     this.entries.add(new FutureHelper(System.nanoTime() / 1000000L, sizeInventory, tileEntityLockable.getGuiID(), pos3, null));
                  }
               }

               matchesType = packet2 instanceof C0DPacketCloseWindow;

            if (matchesType) {
               this.getEchestsHelper().syncStorage();
            }
         }
      }
   }

   public InventoryEnderChestExt(BaritoneCore baritone) {
      super(baritone);
   }

   private void updateState2() {
      
      
      
      if (BaritoneCore.getBaritoneSettings().containerMemory.value) {
         int windowId = this.playerContext.player().openContainer.windowId;
         if (this.integer != null) {
            if (windowId == this.integer) {
               EchestsHelper.handleEchestsHelper(this.getEchestsHelper(), this.playerContext.player().openContainer.getInventory().subList(0, 27));
            } else {
               this.getEchestsHelper().syncStorage();
               this.integer = null;
            }
         }

         if (this.getContainerMemoryStore() != null) {
            this.getContainerMemoryStore().resolveOptional(windowId).ifPresent((java.util.function.Consumer<baritone.api.utils.TrackedInventory>) this::updateTrackedInventory);
         }
      }
   }

   private void handleS2DPacketOpenWindow(S2DPacketOpenWindow s2DPacketOpenWindow3, FutureHelper futureHelper3) {
      this.entries.remove(futureHelper3);
      this.getContainerMemoryStore().handleBlockPos(FutureHelper.resolveBlockPos(futureHelper3), s2DPacketOpenWindow3.getWindowId(), s2DPacketOpenWindow3.getSlotCount());
   }

   private ContainerMemoryStore getContainerMemoryStore() {
      return this.baritoneCore.getBaritoneWorldProvider().getBaritoneBaritoneComponent022Helper() == null ? null : (ContainerMemoryStore)this.baritoneCore.getBaritoneWorldProvider().getBaritoneBaritoneComponent022Helper().getContainersBaritoneHelper2();
   }

   public EchestsHelper getEchestsHelper() {
      
      
      Path path2 = this.baritoneCore.getBaritoneWorldProvider().getBaritoneBaritoneComponent022Helper().path;
      return EchestsHelper.resolveEchestsHelper2(path2.getParent(), this.playerContext.player().getUniqueID());
   }

   @Override
   public synchronized void onBaritoneTick(BaritoneTickEvent baritoneTickEvent) {
      if (BaritoneCore.getBaritoneSettings().containerMemory.value) {
         if (baritoneTickEvent.getBaritoneTickType() == BaritoneTickType.OUT) {
            this.integer = null;
            this.entries.clear();
         }
      }
   }

   @Override
   public void updateState() {
      
      
      this.baritoneCore
         .getBaritoneWorldProvider()
         .getBaritoneBaritoneComponent022Helper()
         .getWaypointsWouldHelper()
         .updateBlockPosApi(new BlockPosApiHelper("death", WaypointTag.DEATH, this.playerContext.playerFeet()));
   }

   public Optional getOptional() {
      
      
      return Optional.ofNullable(EchestsHelper.resolveList(this.getEchestsHelper())).map((java.util.function.Function<java.util.List, java.util.List>) Collections::unmodifiableList);
   }

   @Override
   public void updateBlockPosHelper(BlockPosHelper blockPosHelper) {
      
      
      if (blockPosHelper.getBlockClickAction() == BlockClickAction.USE
         && BlockStateInterface.resolveBlock(this.playerContext, blockPosHelper.getBlockPos()) instanceof BlockBed) {
         this.baritoneCore
            .getBaritoneWorldProvider()
            .getBaritoneBaritoneComponent022Helper()
            .getWaypointsWouldHelper()
            .updateBlockPosApi(new BlockPosApiHelper("bed", WaypointTag.BED, blockPosHelper.getBlockPos()));
      }
   }

   private void updateTrackedInventory(TrackedInventory trackedInventory) {
      trackedInventory.updatePlayerContext(this.playerContext);
   }
}
