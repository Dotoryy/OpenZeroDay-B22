package intent.zeroday.wdl.handler;

import intent.zeroday.wdl.WDLModInfo;

public final class WdlCategoryHelperLog extends WdlCategoryHelper {
   private transient WDLModInfo<?> log;

   @Override
   public String getString() {
      
      return this.log.getString2();
   }

   public WdlCategoryHelperLog(WDLModInfo<?> wdlModInfo) {
      super(wdlModInfo.nameText);
   }
}
