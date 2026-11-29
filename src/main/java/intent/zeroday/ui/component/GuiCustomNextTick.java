package intent.zeroday.ui.component;
import intent.zeroday.util.GuiShadersExt;


import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import intent.zeroday.ui.screen.GuiCustomWidget;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import org.apache.commons.lang3.StringEscapeUtils;

public final class GuiCustomNextTick {
   public static List<String> comList = Arrays.asList(
      "fetishshrine.com",
      "katestube.com",
      "pervclips.com",
      "vikiporn.com",
      "perfectgirls.net",
      "sleazyneasy.com",
      "wankoz.com",
      "pornicom.com",
      "pornwhite.com",
      "xvideos.com"
   );

   public static final String transformString(String str, String str2) {
      
      return str.split(String.format("<%s>", str2))[1].split("<")[0];
   }

   public static final void handleString(String str, BiConsumer<Boolean, GuiShadersExt> biConsumer) {
      new Thread((() -> GuiCustomNextTick.writeString(str, biConsumer))).start();
   }

   public static final String transformString2(String str, String str2) {
      
      return str.split(String.format("<meta property=\"%s\" content=\"", str2))[1].split("\"")[0];
   }

   @SuppressWarnings({"unchecked", "rawtypes"})
   private static final void writeString(String urlArg, BiConsumer callback) {
        try {
            String urlStr = urlArg;
            URL url = new URL(urlStr);
            String domain = url.getAuthority().replace("www.", "");
            if (!GuiCustomNextTick.comList.contains(domain)) {
                Class<?>[] screens = new Class<?>[]{GuiCustomWidget.class};
                GuiZeroCustomUtil.handleString2(String.valueOf(domain) + " is not officially supported.", "Trying anyway, results may vary.", GuiZeroModeType.IMPORTANT, screens);
            }
            HttpURLConnection conn = urlStr.startsWith("https") ? (HttpsURLConnection) url.openConnection() : (HttpURLConnection) url.openConnection();
            conn.addRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/92.0.4515.107 Safari/537.36");
            if (conn.getResponseCode() == 200) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String html = "";
                String line = null;
                while ((line = reader.readLine()) != null) {
                    html = String.valueOf(html) + line + "\n";
                }
                if (html.contains("<meta property=\"og:image\" content=\"")) {
                    boolean notXvideos = !domain.contains("xvideos.com");
                    String cdnHost = html.contains("cdn0") ? "cdn0" : "cdn";
                    String ogImage = GuiCustomNextTick.transformString2(html, "og:image");
                    String seg0 = notXvideos ? ogImage.split("videos_screenshots/")[1].split("/")[0] : "";
                    String seg1 = notXvideos ? ogImage.split("videos_screenshots/")[1].split("/")[1] : "";
                    String videoUrl = domain.contains("xvideos.com")
                        ? html.split("html5player.setVideoUrlHigh\\('")[1].split("'\\);")[0]
                        : String.format("https://%s.%s/%scontents/videos/%s/%s/%s.mp4",
                            cdnHost,
                            domain,
                            domain.contains("pornicom.com") ? "storage/" : "",
                            seg0,
                            seg1,
                            String.valueOf(seg1) + (domain.contains("wankoz.com") ? "_s" : ""));
                    GuiShadersExt meta = new GuiShadersExt(videoUrl);
                    meta.labelText5 = domain;
                    if (html.contains("og:title")) {
                        String title = StringEscapeUtils.unescapeXml(GuiCustomNextTick.transformString2(html, "og:title"));
                        meta.labelText6 = title;
                    }
                    if (html.contains("og:video:duration")) {
                        String dur = GuiCustomNextTick.transformString2(html, "og:video:duration");
                        meta.offsetPx6 = Integer.parseInt(dur);
                        meta.labelText3 = GuiCustomNextTick.transformString3(dur);
                    }
                    if (html.contains("og:duration")) {
                        String dur = GuiCustomNextTick.transformString2(html, "og:duration");
                        meta.offsetPx6 = Integer.parseInt(dur);
                        meta.labelText3 = GuiCustomNextTick.transformString3(dur);
                    }
                    if (html.contains("og:video:release_date")) {
                        meta.labelText4 = GuiCustomNextTick.transformString2(html, "og:video:release_date");
                    }
                    if (html.contains("og:video:tag")) {
                        meta.labelText = GuiCustomNextTick.transformString2(html, "og:video:tag");
                    }
                    callback.accept(true, meta);
                } else {
                    Pattern pattern = Pattern.compile("src\\s*=\\s*\"(.+?)\"");
                    Matcher matcher = pattern.matcher(html);
                    String selectedSrc = null;
                    List<String> mp4Urls = new ArrayList<String>();
                    while (matcher.find()) {
                        String matched = matcher.group();
                        if (!matched.contains(".mp4")) continue;
                        matched = matched.split("src=\"")[1].split("\"")[0];
                        if (matched.startsWith("//")) {
                            matched = matched.substring(2);
                        }
                        mp4Urls.add(matched);
                        selectedSrc = matched;
                    }
                    for (String candidate : mp4Urls) {
                        if (candidate.contains("full.mp4")) {
                            selectedSrc = candidate;
                            break;
                        }
                    }
                    for (String candidate : mp4Urls) {
                        if (candidate.contains("hd.mp4")) {
                            selectedSrc = candidate;
                            break;
                        }
                    }
                    GuiShadersExt meta = new GuiShadersExt("https://" + selectedSrc);
                    meta.labelText5 = domain;
                    String title = GuiCustomNextTick.transformString(html, "title").replace(" ::: PERFECT GIRLS", "");
                    String added = html.split("Added: ")[1].split("<p>")[0].trim();
                    String runtime = html.split("Runtime: ")[1].split("<p>")[0].trim();
                    meta.labelText6 = title;
                    meta.labelText4 = added;
                    meta.labelText3 = runtime;
                    callback.accept(true, meta);
                }
            } else {
                System.out.println("Error " + conn.getResponseCode());
            }
            callback.accept(false, null);
        } catch (Exception ex) {
            ex.printStackTrace();
            callback.accept(false, null);
        }
    }

   public static final String transformString3(String str) {
      int value = Integer.parseInt(str);
      int value2 = value % 60;
      int value3 = value / 60;
      return value3 + ":" + (value2 < 10 ? "0" + value2 : value2);
   }
}
