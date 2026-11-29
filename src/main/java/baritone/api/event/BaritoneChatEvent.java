package baritone.api.event;

public final class BaritoneChatEvent extends CancelableBaritoneEvent {
   private transient String nameText;

   public final String getNameText() {
      return this.nameText;
   }

   public BaritoneChatEvent(String nameText) {
      this.nameText = nameText;
   }
}
