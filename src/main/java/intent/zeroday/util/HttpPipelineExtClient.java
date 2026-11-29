package intent.zeroday.util;
import intent.zeroday.auth.model.CloudConfigVisibility;
import intent.zeroday.ui.component.GuiConfigException;


import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;

public final class HttpPipelineExtClient {
   private transient OptionHelperUtil optionHelperUtil;
   private transient int sizeField;
   private transient String titleText;
   
   public static String nameText;
   private transient URL urlField;
   
   public static String userAgent;
   private transient CloudConfigVisibility cloudConfigVisibility;
   private transient BlockStateExt formatLongBlockStateExt;
   private transient int hitsField;
   
   private transient Date expireDateField;
   private transient Date dateField;
   private transient String keyText;

   public String transformString(String str) throws GuiConfigException {
      
      
      StringBuffer stringBuffer = new StringBuffer();
      String[] textArr;
      int length = (textArr = this.getStringArray()).length;

      for (int idx = 0; idx < length; idx++) {
         String str2 = textArr[idx];
         stringBuffer.append(str2 + str);
      }

      return stringBuffer.toString();
   }

   public int getSizeField() {
      return this.sizeField;
   }

   public String[] getStringArray() throws GuiConfigException {
      
      
      HttpUtilExt httpUtilExt = this.optionHelperUtil.getHttpUtilExt();

      try {
         return httpUtilExt.resolveHttpUtilExt2(new URL("http://pastebin.com/raw.php?i=" + this.keyText)).getStringArray();
      } catch (MalformedURLException malformedURLException) {
         return null;
      }
   }

   public int getHitsField() {
      return this.hitsField;
   }

   public Date getDate() {
      return new Date(this.dateField.getTime());
   }

   public String getKeyText() {
      return this.keyText;
   }

   

   private String transformString2(String str) {
      return str.substring(str.indexOf(">") + 1);
   }

   

   public HttpPipelineExtClient(OptionHelperUtil optionHelperUtil2, ArrayList list) throws GuiConfigException {
      
      
      this.optionHelperUtil = optionHelperUtil2;

      for (String substring : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (list)) {
         substring = substring.substring(substring.indexOf("_") + 1, substring.lastIndexOf("<"));
         if (substring.startsWith("key")) {
            this.keyText = this.transformString2(substring);
         } else if (substring.startsWith("date")) {
            this.dateField = new Date(Long.valueOf(this.transformString2(substring)));
         } else if (substring.startsWith("title")) {
            this.titleText = this.transformString2(substring);
         } else if (substring.startsWith("size")) {
            this.sizeField = Integer.valueOf(this.transformString2(substring));
         } else if (substring.startsWith("expire_date")) {
            this.expireDateField = new Date(Long.valueOf(this.transformString2(substring)));
         } else if (substring.startsWith("private")) {
            this.cloudConfigVisibility = CloudConfigVisibility.resolveCloudConfigVisibility(Integer.parseInt(this.transformString2(substring)));
         } else if (substring.startsWith("format_long")) {
            this.formatLongBlockStateExt = BlockStateExt.valueOf(this.transformString2(substring));
         } else if (substring.startsWith("url")) {
            try {
               this.urlField = new URL(this.transformString2(substring));
            } catch (MalformedURLException malformedURLException2) {
               throw new GuiConfigException("Invalid URL returned!");
            }
         } else if (substring.startsWith("hits")) {
            this.hitsField = Integer.valueOf(this.transformString2(substring));
         }
      }
   }

   public Date getDate2() {
      return new Date(this.expireDateField.getTime());
   }

   static {
      userAgent = "User-Agent";
      nameText = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";
   }




   public URL getUrlField() {
      return this.urlField;
   }

   public CloudConfigVisibility getCloudConfigVisibility() {
      return this.cloudConfigVisibility;
   }

   public String getTitleText() {
      return this.titleText;
   }

   public BlockStateExt getFormatLongBlockStateExt() {
      return this.formatLongBlockStateExt;
   }
}
