package intent.zeroday.util;

import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public final class ZeroDayLoggerHelper extends Logger {
   private transient org.apache.logging.log4j.Logger loggerField;
   

   @Override
   public void log(Level level, String str, Object target) {
      
      if (level == Level.FINE) {
         this.loggerField.debug(str, new Object[]{target});
      } else if (level == Level.WARNING) {
         this.loggerField.warn(str, new Object[]{target});
      } else if (level == Level.SEVERE) {
         this.loggerField.error(str, new Object[]{target});
      } else if (level == Level.INFO) {
         this.loggerField.info(str, new Object[]{target});
      } else {
         this.loggerField.trace(str, new Object[]{target});
      }
   }

   @Override
   public void log(Level level2, String str, Object[] objArr) {
      this.log(level2, MessageFormat.format(str, objArr));
   }

   

   @Override
   public void log(Level level3, String str) {
      if (level3 == Level.FINE) {
         this.loggerField.debug(str);
      } else if (level3 == Level.WARNING) {
         this.loggerField.warn(str);
      } else if (level3 == Level.SEVERE) {
         this.loggerField.error(str);
      } else if (level3 == Level.INFO) {
         this.loggerField.info(str);
      } else {
         this.loggerField.trace(str);
      }
   }

   

   public ZeroDayLoggerHelper(org.apache.logging.log4j.Logger logger) {
      super("logger", null);
      
      this.loggerField = logger;
   }

   @Override
   public void log(LogRecord logRecord) {
      this.log(logRecord.getLevel(), logRecord.getMessage());
   }

   @Override
   public void log(Level level4, String str, Throwable throwable) {
      if (level4 == Level.FINE) {
         this.loggerField.debug(str, throwable);
      } else if (level4 == Level.WARNING) {
         this.loggerField.warn(str, throwable);
      } else if (level4 == Level.SEVERE) {
         this.loggerField.error(str, throwable);
      } else if (level4 == Level.INFO) {
         this.loggerField.info(str, throwable);
      } else {
         this.loggerField.trace(str, throwable);
      }
   }
}
