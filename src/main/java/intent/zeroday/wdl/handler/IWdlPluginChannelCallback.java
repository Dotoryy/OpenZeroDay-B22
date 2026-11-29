package intent.zeroday.wdl.handler;

import java.util.Map;

public interface IWdlPluginChannelCallback extends GuiWdlApi {
   Map<String, WDLManagerEnumChat> getMap();
}
