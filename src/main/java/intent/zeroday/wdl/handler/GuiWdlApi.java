package intent.zeroday.wdl.handler;

public interface GuiWdlApi {
   boolean canAcceptString(String str);

   String transformString(String str);
}
