package intent.zeroday.ui.component;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;

public final class GuiZeroKeybindHelper extends GuiZeroClientUtil {
   public void updateIndex(int value) {
      this.entries.set(0, (double)value);
   }

   public GuiZeroKeybindHelper(int value, boolean enabled, GuiZeroMinecraftHelper... guiZeroMinecraftHelperArr) {
      super();
      
      this.entries = Arrays.asList(0.0, 1.0);
      this.updateIndex(value);
      this.updateFlag(enabled);
      this.setLabelText("Keybind State");
      this.setLabelText2("Hold or release Minecraft Keybinds.");
      this.copyOnWriteArrayList.addAll(Arrays.asList(guiZeroMinecraftHelperArr));
   }

   public String getString() {
      
      int entries = (int)this.entries.get(0).doubleValue();
         if (entries >= 0 && (int)this.entries.get(0).doubleValue() < Minecraft.getMinecraft().gameSettings.keyBindings.length) {
            Object target = new ArrayList<>(Arrays.asList(Minecraft.getMinecraft().gameSettings.keyBindings)).get((int)this.entries.get(0).doubleValue());
            if (target == null) {
               return "UKNOWN";
            }

            KeyBinding keyBinding = new ArrayList<>(Arrays.asList(Minecraft.getMinecraft().gameSettings.keyBindings)).get((int)this.entries.get(0).doubleValue());
            String keyDescription = keyBinding.getKeyDescription();
            String str = "Zoom";
            String str2 = keyDescription;
            return str2.equals(str)
               ? "ZOOM"
               : new ArrayList<>(Arrays.asList(Minecraft.getMinecraft().gameSettings.keyBindings))
                  .get((int)this.entries.get(0).doubleValue())
                  .getKeyDescription()
                  .replace("key.", "")
                  .toUpperCase();
         } else {
            return "UNKNOWN";
         }
   }

   public void updateFlag(boolean enabled) {
      this.entries.set(1, enabled ? 1.0 : 0.0);
   }

   public int getIndex() {
      return (int)this.entries.get(0).doubleValue();
   }

   public boolean isActive() {
      return this.entries.get(1) == 1.0;
   }
}
