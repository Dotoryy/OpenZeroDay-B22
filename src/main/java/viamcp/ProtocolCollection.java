package viamcp;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import intent.zeroday.util.ZeroDaySeptemberUtil;
import intent.zeroday.util.ZeroDayHelper;

public enum ProtocolCollection {
   R1_9(ProtocolVersion.v1_9, ZeroDaySeptemberUtil.zeroDayHelper26),
   R1_16(ProtocolVersion.v1_16, ZeroDaySeptemberUtil.zeroDayHelper2),
   R1_13(ProtocolVersion.v1_13, ZeroDaySeptemberUtil.zeroDayHelper28),
   R1_11_1(ProtocolVersion.v1_11_1, ZeroDaySeptemberUtil.zeroDayHelper33),
   R1_12(ProtocolVersion.v1_12, ZeroDaySeptemberUtil.zeroDayHelper31),
   R1_16_2(ProtocolVersion.v1_16_2, ZeroDaySeptemberUtil.zeroDayHelper19),
   R1_7_1(ProtocolVersion.v1_7_1, ZeroDaySeptemberUtil.zeroDayHelper30),
   R1_9_2(ProtocolVersion.v1_9_2, ZeroDaySeptemberUtil.zeroDayHelper24),
   R1_11(ProtocolVersion.v1_11, ZeroDaySeptemberUtil.zeroDayHelper18),
   R1_14(ProtocolVersion.v1_14, ZeroDaySeptemberUtil.zeroDayHelper22),
   R1_18(ProtocolVersion.v1_18, ZeroDaySeptemberUtil.zeroDayHelper),
   R1_16_4(ProtocolVersion.v1_16_4, ZeroDaySeptemberUtil.zeroDayHelper12),
   R1_14_4(ProtocolVersion.v1_14_4, ZeroDaySeptemberUtil.zeroDayHelper8),
   R1_14_3(ProtocolVersion.v1_14_3, ZeroDaySeptemberUtil.zeroDayHelper14),
   R1_17_1(ProtocolVersion.v1_17_1, ZeroDaySeptemberUtil.zeroDayHelper16),
   R1_12_1(ProtocolVersion.v1_12_1, ZeroDaySeptemberUtil.zeroDayHelper29),
   R1_19(ProtocolVersion.v1_19, ZeroDaySeptemberUtil.zeroDayHelper10),
   R1_10(ProtocolVersion.v1_10, ZeroDaySeptemberUtil.zeroDayHelper25),
   R1_14_2(ProtocolVersion.v1_14_2, ZeroDaySeptemberUtil.zeroDayHelper27),
   R1_9_3(ProtocolVersion.v1_9_3, ZeroDaySeptemberUtil.zeroDayHelper9),
   R1_14_1(ProtocolVersion.v1_14_1, ZeroDaySeptemberUtil.zeroDayHelper4),
   R1_9_1(ProtocolVersion.v1_9_1, ZeroDaySeptemberUtil.zeroDayHelper34),
   R1_18_2(ProtocolVersion.v1_18_2, ZeroDaySeptemberUtil.zeroDayHelper17),
   R1_17(ProtocolVersion.v1_17, ZeroDaySeptemberUtil.zeroDayHelper5),
   R1_13_1(ProtocolVersion.v1_13_1, ZeroDaySeptemberUtil.zeroDayHelper11),
   R1_7_6(ProtocolVersion.v1_7_6, ZeroDaySeptemberUtil.zeroDayHelper32),
   R1_15_1(ProtocolVersion.v1_15_1, ZeroDaySeptemberUtil.zeroDayHelper3),
   R1_15_2(ProtocolVersion.v1_15_2, ZeroDaySeptemberUtil.zeroDayHelper13),
   R1_12_2(ProtocolVersion.v1_12_2, ZeroDaySeptemberUtil.zeroDayHelper7),
   R1_13_2(ProtocolVersion.v1_13_2, ZeroDaySeptemberUtil.zeroDayHelper23),
   R1_16_3(ProtocolVersion.v1_16_3, ZeroDaySeptemberUtil.zeroDayHelper20),
   R1_15(ProtocolVersion.v1_15, ZeroDaySeptemberUtil.zeroDayHelper21),
   R1_16_1(ProtocolVersion.v1_16_1, ZeroDaySeptemberUtil.zeroDayHelper6),
   R1_8(ProtocolVersion.v1_8, ZeroDaySeptemberUtil.zeroDayHelper15);

   private transient ProtocolVersion protocolVersion;
   private transient ZeroDayHelper zeroDayHelper;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final ZeroDayHelper resolveZeroDayHelper(int value) {
      viamcp.ProtocolCollection protocolCollection;
      
      ProtocolCollection[] protocolCollectionArr;
      int length = (protocolCollectionArr = values()).length;
      
      int value2 = 0;
      if ((value2 >= length)) {
         return null;
      }

      while (true) {
         ProtocolCollection protocolCollection2 = protocolCollectionArr[value2];
         protocolCollection = protocolCollection2;
         

         if (protocolCollection2.getProtocolVersion().getVersion() == value) {
            protocolCollection = protocolCollection2;
            break;
         }

         if (++value2 >= length) {
            return null;
         }
      }

      return protocolCollection.getZeroDayHelper();
   }

   public ProtocolVersion getProtocolVersion() {
      return this.protocolVersion;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final ProtocolVersion resolveProtocolVersion(int value) {
      com.viaversion.viaversion.api.protocol.version.ProtocolVersion protocolVersion2;
      
      ProtocolCollection[] protocolCollectionArr2;
      int length = (protocolCollectionArr2 = values()).length;
      
      int value2 = 0;
      if ((value2 >= length)) {
         return null;
      }

      while (true) {
         ProtocolCollection protocolCollection3 = protocolCollectionArr2[value2];
         protocolVersion2 = protocolCollection3.getProtocolVersion();
         

         if (protocolVersion2.getVersion() == value) {
            protocolVersion2 = protocolCollection3.getProtocolVersion();
            break;
         }

         if (++value2 >= length) {
            return null;
         }
      }

      return protocolVersion2;
   }

   public static final ProtocolCollection resolveProtocolCollection(int value) {
      ProtocolCollection[] protocolCollectionArr3;
      int length = (protocolCollectionArr3 = values()).length;

      for (int idx = 0; idx < length; idx++) {
         ProtocolCollection protocolCollection4 = protocolCollectionArr3[idx];
         if (protocolCollection4.getProtocolVersion().getVersion() == value) {
            return protocolCollection4;
         }
      }

      return null;
   }

   ProtocolCollection(ProtocolVersion protocolVersion3, ZeroDayHelper zeroDayHelper35) {
      this.protocolVersion = protocolVersion3;
      this.zeroDayHelper = zeroDayHelper35;
   }

   static {
      String[] textArr = new String[]{
         "R1_10",
         "R1_12",
         "R1_15",
         "R1_12_1",
         "R1_9_2",
         "R1_16_4",
         "R1_18",
         "R1_13",
         "R1_16_3",
         "R1_7",
         "R1_14",
         "R1_14_4",
         "R1_12_2",
         "R1_9",
         "R1_14_2",
         "R1_11_1",
         "R1_16_2",
         "R1_15_2",
         "R1_18_2",
         "R1_13_1",
         "R1_13_2",
         "R1_7_6",
         "R1_17",
         "R1_8",
         "R1_9_1",
         "R1_17_1",
         "R1_14_1",
         "R1_14_3",
         "R_1_19",
         "R1_15_1",
         "R1_16",
         "R1_11",
         "R1_16_1",
         "R1_9_3"
      };
   }

   public ZeroDayHelper getZeroDayHelper() {
      return this.zeroDayHelper;
   }
}
