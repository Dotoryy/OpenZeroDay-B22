package intent.zeroday.wdl.handler;
import intent.zeroday.util.GuiSendChunkRange;


import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import intent.zeroday.wdl.WDLManager;
import io.netty.buffer.Unpooled;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.world.chunk.Chunk;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class WdlPermissionsUtil {
   private static String nameText = "";
   private static boolean activeState = true;
   private static HashSet<Integer> minecraft = new HashSet<>();
   private static int count = -1;
   private static Map<String, Multimap<String, GuiSendChunkRange>> lookupMap = new HashMap<>();
   public static List<String> getentityrangesList = Arrays.asList(
      "downloadInGeneral", "cacheChunks", "saveEntities", "saveTileEntities", "saveContainers", "getEntityRanges"
   );
   private static Logger logger = LogManager.getLogger();
   public static List<String> saveradiusList = Arrays.asList("saveRadius");
   private static Map<String, Integer> lookupMap2 = new HashMap<>();
   private static Map<String, String> lookupMap3 = new HashMap<>();
   private static boolean activeState2 = true;
   private static boolean activeState3 = true;
   private static boolean activeState4 = false;
   private static boolean activeState5 = true;
   private static boolean activeState6 = true;
   private static List<GuiSendChunkRange> entries = new ArrayList<>();
   private static boolean activeState7 = true;

   public static final boolean isActive() {
      if (!isActive11()) {
         return false;
      } else {
         return minecraft.contains(1) ? activeState3 : isActive5();
      }
   }

   public static final boolean isActive2() {
      return isActive3() ? true : isActive11();
   }

   public static final Map<String, Multimap<String, GuiSendChunkRange>> getMap() {
      HashMap map = new HashMap();

      for (Entry mapEntry : lookupMap.entrySet()) {
         ImmutableMultimap immutableMultimap = ImmutableMultimap.copyOf((Multimap)mapEntry.getValue());
         map.put((String)mapEntry.getKey(), immutableMultimap);
      }

      return ImmutableMap.copyOf(map);
   }

   public static final boolean isActive3() {
      if (!minecraft.contains(4)) {
         return false;
      }

      if (lookupMap != null && !lookupMap.isEmpty()) {
         for (Multimap multimap : lookupMap.values()) {
            if (!multimap.isEmpty()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static final boolean canAcceptChunk(Chunk chunk2) {
      return chunk2 == null ? false : canAcceptIndex(chunk2.xPosition, chunk2.zPosition);
   }

   public static final boolean isActive4() {
      if (!isActive11()) {
         return false;
      } else if (!isActive()) {
         return false;
      } else {
         return minecraft.contains(1) ? activeState : isActive5();
      }
   }

   public static final boolean canAcceptChunk2(Chunk chunk3) {
      return canAcceptChunk(chunk3) ? true : isActive4();
   }

   public static final String getString() {
      return minecraft.contains(3) ? nameText : null;
   }

   public static final boolean isActive5() {
      return minecraft.contains(0) ? activeState7 : true;
   }

   public static final void sendPacketUpdate() {
      
      
      
      if (!lookupMap3.isEmpty() || !entries.isEmpty()) {
         ByteArrayDataOutput byteArrayDataOutput = ByteStreams.newDataOutput();
         byteArrayDataOutput.writeUTF("REQUEST REASON WILL GO HERE");
         byteArrayDataOutput.writeInt(lookupMap3.size());

         for (Entry mapEntry : lookupMap3.entrySet()) {
            byteArrayDataOutput.writeUTF((String)mapEntry.getKey());
            byteArrayDataOutput.writeUTF((String)mapEntry.getValue());
         }

         byteArrayDataOutput.writeInt(entries.size());

         for (GuiSendChunkRange guiSendChunkRange : entries) {
            guiSendChunkRange.updateByteArrayDataOutput(byteArrayDataOutput);
         }

         PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
         packetBuffer.writeBytes(byteArrayDataOutput.toByteArray());
         C17PacketCustomPayload c17PacketCustomPayload = new C17PacketCustomPayload("WDL|REQUEST", packetBuffer);
         Minecraft.getMinecraft().getNetHandler().addToSendQueue(c17PacketCustomPayload);
      }
   }

   public static final boolean isActive6() {
      return minecraft != null && !minecraft.isEmpty();
   }

   public static final void updateGuiSendChunkRange(GuiSendChunkRange guiSendChunkRange2) {
      entries.add(guiSendChunkRange2);
   }

   public static final void updateState() {
      
      
      Minecraft mcClient = Minecraft.getMinecraft();
      minecraft = new HashSet<>();
      lookupMap3 = new HashMap<>();
      entries = new ArrayList<>();
      activeState7 = true;
      WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.init");
      PacketBuffer packetBuffer2 = new PacketBuffer(Unpooled.buffer());
      packetBuffer2.writeBytes(
         new byte[]{87, 68, 76, 124, 73, 78, 73, 84, 0, 87, 68, 76, 124, 67, 79, 78, 84, 82, 79, 76, 0, 87, 68, 76, 124, 82, 69, 81, 85, 69, 83, 84, 0}
      );
   }

   public static final boolean canAcceptChunk3(Chunk chunk4) {
      return canAcceptChunk(chunk4) ? true : isActive10();
   }

   public static final boolean canAcceptIndex(int value, int value2) {
      for (Multimap multimap2 : lookupMap.values()) {
         for (GuiSendChunkRange guiSendChunkRange3 : (java.lang.Iterable<intent.zeroday.util.GuiSendChunkRange>) (java.lang.Iterable<?>) (multimap2.values())) {
            if (value >= guiSendChunkRange3.offsetPx3 && value <= guiSendChunkRange3.offsetPx && value2 >= guiSendChunkRange3.offsetPx4 && value2 <= guiSendChunkRange3.offsetPx2) {
               return true;
            }
         }
      }

      return false;
   }

   public static final boolean isActive7() {
      return minecraft.contains(3) && activeState4;
   }

   public static final boolean isActive8() {
      return minecraft.contains(2) && lookupMap2.size() > 0;
   }

   public static final Map<String, String> getMap2() {
      return ImmutableMap.copyOf(lookupMap3);
   }

   public static final int resolveIndex(String str) {
      if (!canAcceptChunk3(null)) {
         return -1;
      } else if (minecraft.contains(2)) {
         return lookupMap2.containsKey(str) ? lookupMap2.get(str) : -1;
      } else {
         return -1;
      }
   }

   public static final boolean canAcceptString(String str, String str2) {
      
      if (str == null || str2 == null) {
         return false;
      }

      if (getentityrangesList.contains(str)) {
         return str2.equals("true") || str2.equals("false");
      }

      if (saveradiusList.contains(str)) {
         try {
            Integer.parseInt(str2);
            return true;
         } catch (NumberFormatException numberFormatException) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static final boolean canAcceptIndex2(int value, int value2) {
      return canAcceptIndex(value, value2) ? true : isActive10();
   }

   public static final void handleString(String str, String str2) {
      
      
      if (canAcceptString(str, str2)) {
         lookupMap3.put(str, str2);
      }
   }

   public static final boolean isActive9() {
      if (!isActive11()) {
         return false;
      } else {
         return minecraft.contains(1) ? activeState3 : isActive5();
      }
   }

   public static final boolean canAcceptIndex3(int value, int value2) {
      return canAcceptIndex(value, value2) ? true : isActive4();
   }

   public static final boolean canAcceptChunk4(Chunk chunk5) {
      if (canAcceptChunk(chunk5)) {
         return true;
      }

      if (!isActive11()) {
         return false;
      }

      if (!minecraft.contains(1)) {
         return isActive5();
      }

      if (!activeState5 && count >= 0) {
         int value = chunk5.xPosition - WDLManager.entityPlayerSP.chunkCoordX;
         int value2 = chunk5.zPosition - WDLManager.entityPlayerSP.chunkCoordZ;
         if (Math.abs(value) > count || Math.abs(value2) > count) {
            return false;
         }
      }

      return true;
   }

   public static final List<GuiSendChunkRange> getList() {
      return ImmutableList.copyOf(entries);
   }

   public static final int getCount() {
      return count;
   }

   public static final Map<String, Integer> getMap3() {
      return new HashMap<>(lookupMap2);
   }

   public static final boolean isActiveState5() {
      return activeState5;
   }

   public static final boolean isActive10() {
      if (!isActive11()) {
         return false;
      } else {
         return minecraft.contains(1) ? activeState2 : isActive5();
      }
   }

   public static final boolean canAcceptIndex4(int value, int value2) {
      return canAcceptIndex(value, value2) ? true : isActive();
   }

   public static final boolean canAcceptChunk5(Chunk chunk6) {
      return canAcceptChunk(chunk6) ? true : isActive();
   }

   public static final void handleString2(String str, byte[] byteValArr) {
      
      
      
      
      if ("WDL|CONTROL".equals(str)) {
         ByteArrayDataInput byteArrayDataInput = ByteStreams.newDataInput(byteValArr);
         int value = byteArrayDataInput.readInt();
         minecraft.add(value);
         switch (value) {
            case 0:
               activeState7 = byteArrayDataInput.readBoolean();
               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.packet0", activeState7);
               break;
            case 1:
               activeState6 = byteArrayDataInput.readBoolean();
               count = byteArrayDataInput.readInt();
               activeState5 = byteArrayDataInput.readBoolean();
               activeState2 = byteArrayDataInput.readBoolean();
               activeState3 = byteArrayDataInput.readBoolean();
               activeState = byteArrayDataInput.readBoolean();
               WdlEntityTypeAnd.writeWDLManagerEnumChat(
                  WdlMessageType.PLUGIN_CHANNEL,
                  "wdl.messages.permissions.packet1",
                  activeState6,
                  count,
                  activeState5,
                  activeState2,
                  activeState3,
                  activeState
               );
               if (!activeState6 && WDLManager.activeState3) {
                  WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.ERROR, "wdl.messages.generalError.forbidden");
                  WDLManager.updateState5();
               }
               break;
            case 2:
               lookupMap2.clear();
               int value2 = byteArrayDataInput.readInt();

               for (int idx = 0; idx < value2; idx++) {
                  String readUTF = byteArrayDataInput.readUTF();
                  int value3 = byteArrayDataInput.readInt();
                  lookupMap2.put(readUTF, value3);
               }

               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.packet2", lookupMap2.size());
               break;
            case 3:
               activeState4 = byteArrayDataInput.readBoolean();
               nameText = byteArrayDataInput.readUTF();
               WdlEntityTypeAnd.writeWDLManagerEnumChat(
                  WdlMessageType.PLUGIN_CHANNEL,
                  "wdl.messages.permissions.packet3",
                  activeState4,
                  nameText.length(),
                  Integer.toHexString(nameText.hashCode())
               );
               break;
            case 4:
               lookupMap.clear();
               int value4 = byteArrayDataInput.readInt();
               int value5 = 0;

               for (int idx2 = 0; idx2 < value4; idx2++) {
                  String readUTF2 = byteArrayDataInput.readUTF();
                  int value6 = byteArrayDataInput.readInt();
                  HashMultimap hashMultimap = HashMultimap.create();

                  for (int idx3 = 0; idx3 < value6; idx3++) {
                     GuiSendChunkRange guiSendChunkRange4 = GuiSendChunkRange.resolveGuiSendChunkRange(byteArrayDataInput);
                     hashMultimap.put(guiSendChunkRange4.labelText, guiSendChunkRange4);
                  }

                  lookupMap.put(readUTF2, hashMultimap);
                  value5 += value6;
               }

               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.packet4", value4, value5);
               break;
            case 5:
               String readUTF3 = byteArrayDataInput.readUTF();
               boolean enabled = byteArrayDataInput.readBoolean();
               int value7 = byteArrayDataInput.readInt();
               HashMultimap hashMultimap2 = HashMultimap.create();
               if (!enabled) {
                  hashMultimap2.putAll(lookupMap.get(readUTF3));
               }

               for (int idx4 = 0; idx4 < value7; idx4++) {
                  GuiSendChunkRange guiSendChunkRange5 = GuiSendChunkRange.resolveGuiSendChunkRange(byteArrayDataInput);
                  hashMultimap2.put(guiSendChunkRange5.labelText, guiSendChunkRange5);
               }

               lookupMap.put(readUTF3, hashMultimap2);
               if (enabled) {
                  WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.packet5.set", value7, readUTF3);
               } else {
                  WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.packet5.added", value7, readUTF3);
               }
               break;
            case 6:
               String readUTF4 = byteArrayDataInput.readUTF();
               int value8 = byteArrayDataInput.readInt();
               String[] textArr = new String[value8];

               for (int idx5 = 0; idx5 < value8; idx5++) {
                  textArr[idx5] = byteArrayDataInput.readUTF();
               }

               int value9 = 0;
               String[] textArr2 = textArr;
               int length = textArr.length;

               for (int idx6 = 0; idx6 < length; idx6++) {
                  String str2 = textArr2[idx6];
                  value9 += lookupMap.get(readUTF4).get(str2).size();
                  lookupMap.get(readUTF4).removeAll(str2);
               }

               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.packet6", value9, readUTF4, Arrays.toString(textArr));
               break;
            case 7:
               String readUTF5 = byteArrayDataInput.readUTF();
               String readUTF6 = byteArrayDataInput.readUTF();
               int value10 = byteArrayDataInput.readInt();
               Collection collection = lookupMap.get(readUTF5).removeAll(readUTF6);
               int count2 = collection.size();

               for (int idx7 = 0; idx7 < value10; idx7++) {
                  lookupMap.get(readUTF5).put(readUTF6, GuiSendChunkRange.resolveGuiSendChunkRange(byteArrayDataInput));
               }

               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.packet7", count2, readUTF5, readUTF6, value10);
               break;
            default:
               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.PLUGIN_CHANNEL, "wdl.messages.permissions.unknownPacket", value);
               StringBuilder builder = new StringBuilder();
               byte[] byteValArr2 = byteValArr;
               int length2 = byteValArr.length;

               for (int idx8 = 0; idx8 < length2; idx8++) {
                  byte byteData = byteValArr2[idx8];
                  builder.append(byteData).append(' ');
               }

               logger.info(builder.toString());
         }
      }
   }

   public static final boolean isActive11() {
      return minecraft.contains(1) ? activeState6 : isActive5();
   }
}
