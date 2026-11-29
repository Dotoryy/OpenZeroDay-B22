package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import net.minecraft.client.gui.GuiScreen;

public final class EventMcDisplayGui extends Event<EventMcDisplayGui> {
   private transient GuiScreen guiScreen;

   public void setGuiScreen(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   public GuiScreen getGuiScreen() {
      return this.guiScreen;
   }

   public EventMcDisplayGui(GuiScreen guiScreen3) {
      this.guiScreen = guiScreen3;
   }
}
