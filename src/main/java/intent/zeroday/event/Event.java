package intent.zeroday.event;

public abstract class Event<T> {
   public transient EventDirection eventDirection;
   public transient EventState eventState = EventState.PRE;
   public transient boolean cancelled;

   public T setOutgoing() {
      this.eventDirection = EventDirection.SENDING;
      return (T)this;
   }

   public T setIncoming() {
      this.eventDirection = EventDirection.RECEIVING;
      return (T)this;
   }

   public EventState getState() {
      return this.eventState;
   }

   public T setPre() {
      this.eventState = EventState.PRE;
      return (T)this;
   }

   public boolean isIncoming() {
      return this.eventDirection == EventDirection.RECEIVING;
   }

   public T fire() {
      EventBus.eventBus.post(this);
      return (T)this;
   }

   public void setEventDirection(EventDirection eventDirection2) {
      this.eventDirection = eventDirection2;
   }

   public boolean isPost() {
      return this.eventState == EventState.POST;
   }

   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   public Event() {
      this.eventDirection = EventDirection.RECEIVING;
   }

   public boolean isPre() {
      return this.eventState == EventState.PRE;
   }

   public boolean isCancelled() {
      return this.cancelled;
   }

   public EventDirection getDirection() {
      return this.eventDirection;
   }

   public void setEventState(EventState eventState2) {
      this.eventState = eventState2;
   }

   public T setPost() {
      this.eventState = EventState.POST;
      return (T)this;
   }

   public boolean isOutgoing() {
      return this.eventDirection == EventDirection.SENDING;
   }
}
