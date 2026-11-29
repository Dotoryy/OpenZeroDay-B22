package intent.zeroday.util;

import net.minecraft.util.ChatComponentText;

public final class ChatComponentTextHelper extends ChatComponentText {
   public transient boolean active;

   public ChatComponentTextHelper(String str, boolean active) {
      super(str);
      this.active = active;
   }

   public ChatComponentTextHelper(String str) {
      this(str, false);
   }
}
