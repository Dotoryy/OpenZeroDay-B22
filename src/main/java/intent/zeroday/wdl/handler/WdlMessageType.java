package intent.zeroday.wdl.handler;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumChatFormatting;

public enum WdlMessageType implements WDLManagerEnumChat {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") INFO("wdl.messages.message.info", EnumChatFormatting.RED, EnumChatFormatting.GOLD, true, WdlCategoryHelper.corerecommendedWdlCategoryHelper),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") ERROR("wdl.messages.message.error",
                        EnumChatFormatting.DARK_GREEN,
                        EnumChatFormatting.DARK_RED,
                        true,
                        WdlCategoryHelper.corerecommendedWdlCategoryHelper),
   @com.google.gson.annotations.SerializedName("AMwtKG") UPDATES("wdl.messages.message.updates",
                        EnumChatFormatting.RED,
                        EnumChatFormatting.GOLD,
                        true,
                        WdlCategoryHelper.corerecommendedWdlCategoryHelper),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") LOADING_TILE_ENTITY("wdl.messages.message.loadingTileEntity", false),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") ON_WORLD_LOAD("wdl.messages.message.onWorldLoad", false),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jguzpujkrqgvzajwxtd") BLOCK_EVENT("wdl.messages.message.blockEvent", true),
   @com.google.gson.annotations.SerializedName("hrmikrlnmnhyj") MAP_DATA_SAVED("wdl.messages.message.mapDataSaved", false),
   @com.google.gson.annotations.SerializedName("PJBpSG3xmzdDO2") CHUNK_UNLOADED("wdl.messages.message.chunkUnloaded", false),
   @com.google.gson.annotations.SerializedName("PJBpSG3xmzdDO25134669") GUI_CLOSED_INFO("wdl.messages.message.guiClosedInfo", true),
   @com.google.gson.annotations.SerializedName("wY1IDyjPF") GUI_CLOSED_WARNING("wdl.messages.message.guiClosedWarning", true),
   @com.google.gson.annotations.SerializedName("wY1IDyjPF62jednNIZZa") SAVING("wdl.messages.message.saving", true),
   @com.google.gson.annotations.SerializedName("jwvoxjbsxaajht") REMOVE_ENTITY("wdl.messages.message.removeEntity", false),
   @com.google.gson.annotations.SerializedName("jwvoxjbsxaajhtezDAfq9vYpVttEd") PLUGIN_CHANNEL("wdl.messages.message.pluginChannel", false),
   @com.google.gson.annotations.SerializedName("vjtez") UPDATE_DEBUG("wdl.messages.message.updateDebug", false);

   private transient String descriptionText;
   private transient boolean active;
   private transient String textField;
   
   
   private transient EnumChatFormatting enumChatFormatting;
   
   private transient EnumChatFormatting enumChatFormatting2;

   private static final String a(byte[] byteValArr) {
      int value = 0;
      int length;
      char[] charValArr = new char[length = byteValArr.length];

      for (int idx = 0; idx < length; idx++) {
         int value2;
         if ((value2 = 255 & byteValArr[idx]) < 192) {
            charValArr[value++] = (char)value2;
         } else if (value2 < 224) {
            char charCode = (char)((char)(value2 & 31) << 6);
            byte byteData = byteValArr[++idx];
            charCode = (char)(charCode | (char)(byteData & 63));
            charValArr[value++] = charCode;
         } else if (idx < length - 2) {
            char charCode2 = (char)((char)(value2 & 15) << '\f');
            byte byteData2 = byteValArr[++idx];
            charCode2 = (char)(charCode2 | (char)(byteData2 & 63) << 6);
            byteData2 = byteValArr[++idx];
            charCode2 = (char)(charCode2 | (char)(byteData2 & 63));
            charValArr[value++] = charCode2;
         }
      }

      return new String(charValArr, 0, value);
   }


   WdlMessageType(String str, EnumChatFormatting enumChatFormatting3, EnumChatFormatting enumChatFormatting4, boolean active, WdlCategoryHelper wdlCategoryHelper) {
      
      
      this.textField = str + ".text";
      this.enumChatFormatting2 = enumChatFormatting3;
      this.enumChatFormatting = enumChatFormatting4;
      this.descriptionText = str + ".description";
      this.active = active;
      WdlEntityTypeAnd.handleString(this.name(), this, wdlCategoryHelper);
   }

   WdlMessageType(String str, boolean enabled) {
      this(str, EnumChatFormatting.DARK_GREEN, EnumChatFormatting.GOLD, enabled, WdlCategoryHelper.coredebugWdlCategoryHelper);
      
      
   }

   public EnumChatFormatting getEnumChatFormatting() {
      return this.enumChatFormatting;
   }

   public EnumChatFormatting getEnumChatFormatting2() {
      return this.enumChatFormatting2;
   }

   public String getString() {
      
      return I18n.format(this.textField, new Object[0]);
   }

   public boolean isActive() {
      return this.active;
   }

   public String getString2() {
      
      return I18n.format(this.descriptionText, new Object[0]);
   }
}
