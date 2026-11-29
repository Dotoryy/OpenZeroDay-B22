package baritone.api.utils;

import baritone.pathing.BaritoneCore;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.BlockPos;

public final class ContainerMemoryStore implements IContainerMemory {
   private transient Map<BlockPos, TrackedInventory> lookupMap;
   private transient Path path;

   public synchronized void syncStorage() throws IOException {
      
      if (BaritoneCore.getBaritoneSettings().containerMemory.value) {
         ByteBuf byteBuf = Unpooled.buffer(0, Integer.MAX_VALUE);
         PacketBuffer packetBuffer = new PacketBuffer(byteBuf);
         packetBuffer.writeInt(this.lookupMap.size());

         for (Entry mapEntry : this.lookupMap.entrySet()) {
            packetBuffer = new PacketBuffer(packetBuffer.writeInt(((BlockPos)mapEntry.getKey()).getX()));
            packetBuffer = new PacketBuffer(packetBuffer.writeInt(((BlockPos)mapEntry.getKey()).getY()));
            packetBuffer = new PacketBuffer(packetBuffer.writeInt(((BlockPos)mapEntry.getKey()).getZ()));
            packetBuffer = resolvePacketBuffer(((TrackedInventory)mapEntry.getValue()).getList(), packetBuffer);
         }

         Files.write(this.path, packetBuffer.array());
      }
   }

   public static final byte[] resolveByteArray(List<ItemStack> list) {
      ByteBuf byteBuf2 = Unpooled.buffer(0, Integer.MAX_VALUE);
      PacketBuffer packetBuffer2 = new PacketBuffer(byteBuf2);
      packetBuffer2 = resolvePacketBuffer(list, packetBuffer2);
      return packetBuffer2.array();
   }

   public static final PacketBuffer resolvePacketBuffer(List<ItemStack> list2, PacketBuffer packetBuffer3) {
      PacketBuffer packetBuffer4 = packetBuffer3;
      packetBuffer4 = new PacketBuffer(packetBuffer4.writeInt(list2.size()));

      for (ItemStack stack : list2) {
         packetBuffer4.writeItemStackToBuffer(stack);
      }

      return packetBuffer4;
   }

   private void updateByteArray(byte[] byteValArr) throws IOException {
      
      
      PacketBuffer packetBuffer5 = new PacketBuffer(Unpooled.wrappedBuffer(byteValArr));
      int value = packetBuffer5.readInt();

      for (int idx = 0; idx < value; idx++) {
         int value2 = packetBuffer5.readInt();
         int value3 = packetBuffer5.readInt();
         int value4 = packetBuffer5.readInt();
         TrackedInventory trackedInventory = new TrackedInventory(null);
         TrackedInventory.resolveList(trackedInventory).addAll(resolveList(packetBuffer5));
         TrackedInventory.handleTrackedInventory(trackedInventory, TrackedInventory.resolveList(trackedInventory).size());
         TrackedInventory.handleTrackedInventory2(trackedInventory, -1);
         if (!TrackedInventory.resolveList(trackedInventory).isEmpty()) {
            this.lookupMap.put(new BlockPos(value2, value3, value4), trackedInventory);
         }
      }
   }

   public synchronized void handleBlockPos(BlockPos pos, int value, int value2) {
      TrackedInventory trackedInventory = this.lookupMap.computeIfAbsent(pos, ContainerMemoryStore::resolveTrackedInventory);
      TrackedInventory.handleTrackedInventory2(trackedInventory, value);
      TrackedInventory.handleTrackedInventory(trackedInventory, value2);
   }

   private static final TrackedInventory resolveTrackedInventory(BlockPos pos2) {
      return new TrackedInventory(null);
   }

   @Override
   public final synchronized Map<BlockPos, ITrackedInventory> getMap() {
      return new HashMap<>(this.lookupMap);
   }

   public synchronized Optional<TrackedInventory> resolveOptional(int value) {
      return this.lookupMap.values().stream().filter(((trackedInventory) -> ContainerMemoryStore.canAcceptIndex(value, trackedInventory))).findFirst();
   }

   public static final List resolveList(PacketBuffer packetBuffer6) throws IOException {
      
      
      int value = packetBuffer6.readInt();
      ArrayList list = new ArrayList();

      for (int idx = 0; idx < value; idx++) {
         list.add(packetBuffer6.readItemStackFromBuffer());
      }

      return list;
   }

   public ContainerMemoryStore(Path path2) {
      
      
      this.lookupMap = new HashMap<>();
      this.path = path2;

      try {
         this.updateByteArray(Files.readAllBytes(path2));
      } catch (NoSuchFileException noSuchFileException) {
         this.lookupMap.clear();
      } catch (Exception ex) {
         ex.printStackTrace();
         this.lookupMap.clear();
      }
   }

   public final synchronized TrackedInventory resolveTrackedInventory2(BlockPos pos3) {
      return this.lookupMap.get(pos3);
   }

   private static final boolean canAcceptIndex(int value, TrackedInventory trackedInventory) {
      return TrackedInventory.resolveIndex(trackedInventory) == value;
   }

   public static final List resolveList2(byte[] byteValArr2) throws IOException {
      
      
      PacketBuffer packetBuffer7 = new PacketBuffer(Unpooled.wrappedBuffer(byteValArr2));
      return resolveList(packetBuffer7);
   }

   public ITrackedInventory resolveTrackedInventory3(BlockPos pos4) {
      return this.resolveTrackedInventory2(pos4);
   }
}
