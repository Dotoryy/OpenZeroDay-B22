package intent.zeroday.auth.model;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class GuiApiHourUtil {
   
   public static List<String> second;
   
   public static List<Long> entries;
   

   public static final String resolveString(long timestampMs) {
      
      long elapsedMs = timestampMs * 1000L - System.currentTimeMillis();
      
      long timestampMs2 = elapsedMs / 86400000L;
      elapsedMs %= 86400000L;
      long timestampMs3 = elapsedMs / 3600000L;
      elapsedMs %= 3600000L;
         long timestampMs4 = elapsedMs / 60000L;
         elapsedMs %= 60000L;
         long timestampMs5 = elapsedMs / 1000L;
         String str = "";
         long timestampMs6;
         int value = (timestampMs6 = timestampMs2 - 0L) == 0L ? 0 : (timestampMs6 < 0L ? -1 : 1);
         if (value > 0) {
            str = str
               + String.format(
                  "%d day"
                     + (timestampMs2 == 1L ? "" : "s")
                     + (timestampMs3 <= 0L && timestampMs4 <= 0L && timestampMs5 <= 0L ? "" : ", "),
                  timestampMs2
               );
         }

         long timestampMs7;
         int value2 = (timestampMs7 = timestampMs3 - 0L) == 0L ? 0 : (timestampMs7 < 0L ? -1 : 1);
         if (value2 > 0) {
            str = str
               + String.format(
                  "%d hour" + (timestampMs3 == 1L ? "" : "s") + (timestampMs4 <= 0L && timestampMs5 <= 0L ? "" : ", "),
                  timestampMs3
               );
         }

         long timestampMs8;
         int value3 = (timestampMs8 = timestampMs4 - 0L) == 0L ? 0 : (timestampMs8 < 0L ? -1 : 1);
         if (value3 > 0) {
            str = str
               + String.format(
                  "%d minute" + (timestampMs4 == 1L ? "" : "s") + (timestampMs5 > 0L ? ", " : ""), timestampMs4
               );
         }

         if (timestampMs5 > 0L) {
            str = str + String.format("%d second" + (timestampMs5 == 1L ? "" : "s"), timestampMs5);
         }

         return str;
   }

   static {
      entries = Arrays.asList(
                        TimeUnit.DAYS.toMillis(365L),
                        TimeUnit.DAYS.toMillis(30L),
                        TimeUnit.DAYS.toMillis(1L),
                        TimeUnit.HOURS.toMillis(1L),
                        TimeUnit.MINUTES.toMillis(1L),
                        TimeUnit.SECONDS.toMillis(1L)
                     );
      second = Arrays.asList("year", "month", "day", "hour", "minute", "second");
   }




   public static final String resolveString2(long timestampMs) {
      
      long elapsedMs = timestampMs * 1000L - System.currentTimeMillis();
      long timestampMs2 = elapsedMs / 86400000L;
      elapsedMs %= 86400000L;
      long timestampMs3 = elapsedMs / 3600000L;
      elapsedMs %= 3600000L;
      long timestampMs4 = elapsedMs / 60000L;
      elapsedMs %= 60000L;
      long timestampMs5 = elapsedMs / 1000L;
      String str = "";
      if (timestampMs2 > 0L) {
         return str + String.format("%d day" + (timestampMs2 == 1L ? "" : "s"), timestampMs2);
      } else if (timestampMs3 > 0L) {
         return str + String.format("%d hour" + (timestampMs3 == 1L ? "" : "s"), timestampMs3);
      } else if (timestampMs4 > 0L) {
         return str + String.format("%d minute" + (timestampMs4 == 1L ? "" : "s"), timestampMs4);
      } else {
         return timestampMs5 > 0L ? str + String.format("%d second" + (timestampMs5 == 1L ? "" : "s"), timestampMs5) : str;
      }
   }

   

   public static final String resolveString3(long timestampMs) {
      
      StringBuffer stringBuffer = new StringBuffer();

      for (int idx = 0; idx < entries.size(); idx++) {
         Long longVal = entries.get(idx);
         long timestampMs2 = (System.currentTimeMillis() - timestampMs * 1000L) / longVal;
         if (timestampMs2 > 0L) {
            stringBuffer.append(timestampMs2).append(" ").append(second.get(idx)).append(timestampMs2 != 1L ? "s" : "").append(" ago");
            break;
         }
      }

      return "".equals(stringBuffer.toString()) ? "0 seconds ago" : stringBuffer.toString();
   }

   
}
