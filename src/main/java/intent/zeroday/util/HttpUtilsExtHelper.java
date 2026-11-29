// 
// Decompiled by Procyon v0.6.0
// 

package intent.zeroday.util;

import java.io.IOException;
import com.google.gson.JsonObject;
import java.io.OutputStream;
import java.util.Iterator;
import com.google.gson.JsonParser;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.net.URLEncoder;
import java.util.Map;
import java.util.StringJoiner;
import java.util.HashMap;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public final class HttpUtilsExtHelper
{
    public static String intentApiText;
    public static String nameText;
    public transient String nameText2;
    public transient Exception exceptionRef;
    public static String storeapiircText;
    public static String nameText3;
    
    static {
        HttpUtilsExtHelper.nameText = "1.0";
        HttpUtilsExtHelper.intentApiText = "Intent-API/1.0 IRC";
        HttpUtilsExtHelper.storeapiircText = "https://intent.store/api/irc/";
        HttpUtilsExtHelper.nameText3 = "1.1";
    }
    
    public HttpUtilsExtHelper(final String nameText2) {
        this.nameText2 = nameText2;
    }
    
    public static final HttpUtilsExtHelper resolveHttpUtilsExtHelper(final String s, final String str) throws ExceptionUtil, IOException {
        
        final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL("https://intent.store/api/irc/authorize").openConnection();
        httpsURLConnection.addRequestProperty("User-Agent", "Intent-API/1.0 IRC");
        httpsURLConnection.addRequestProperty("X-Irc-Version", "1.1");
        
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setDoOutput(true);
        final HashMap map = new HashMap();
        map.put("game", "1");
        map.put("product", str);
        map.put("api_key", s);
        final StringJoiner stringJoiner = new StringJoiner("&");
        for (final Map.Entry<String, Object> mapEntry : (java.lang.Iterable<java.util.Map.Entry<java.lang.String,Object>>) (java.lang.Iterable<?>) (map.entrySet())) {
            stringJoiner.add(String.valueOf(URLEncoder.encode(mapEntry.getKey(), "UTF-8")) + "=" + URLEncoder.encode((String)mapEntry.getValue(), "UTF-8"));
        }
        final byte[] bytes = stringJoiner.toString().getBytes(StandardCharsets.UTF_8);
        httpsURLConnection.setFixedLengthStreamingMode(bytes.length);
        httpsURLConnection.addRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        httpsURLConnection.connect();
        Throwable t = null;
        try (final OutputStream outputStream = httpsURLConnection.getOutputStream()) {
            outputStream.write(bytes);
        }
        final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((httpsURLConnection.getResponseCode() / 100 == 2) ? httpsURLConnection.getInputStream() : httpsURLConnection.getErrorStream()));
        String str2 = "";
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            str2 = String.valueOf(str2) + line;
        }
        final JsonObject asJsonObject = new JsonParser().parse(str2).getAsJsonObject();
        if (asJsonObject.has("success")) {
            return new HttpUtilsExtHelper(asJsonObject.get("success").getAsString());
        }
        if (asJsonObject.has("error") && asJsonObject.has("message")) {
            throw new ExceptionUtil(asJsonObject.get("message").getAsString());
        }
        return null;
    }
    
    public String getNameText2() {
        return this.nameText2;
    }
}
