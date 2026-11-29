package intent.zeroday.wdl.handler;

import java.util.List;

public interface GuiWdlApiHelper extends GuiWdlApi {
   int resolveIndex(String str);

   List<String> getList();

   String transformString2(String str);
}
