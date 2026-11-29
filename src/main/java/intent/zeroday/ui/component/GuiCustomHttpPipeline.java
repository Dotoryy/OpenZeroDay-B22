// 
// Decompiled by Procyon v0.6.0
// 

package intent.zeroday.ui.component;
import intent.zeroday.util.StoreApi;
import intent.zeroday.util.module.KillAuraMapEntry;


import java.util.Iterator;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Arrays;
import java.util.StringJoiner;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import intent.zeroday.ZeroDayClient;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public final class GuiCustomHttpPipeline implements StoreApi
{
    public static final String transformString(final String spec, final String str) {
        
        try {
            final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL(spec).openConnection();
            httpsURLConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/102.0.0.0 Safari/537.36");
            httpsURLConnection.addRequestProperty("Accept", "application/json");
            httpsURLConnection.addRequestProperty("Authorization", "Bearer " + str);
            if (httpsURLConnection.getResponseCode() == 200) {
                final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                String str2 = "";
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    str2 = String.valueOf(str2) + line;
                }
                return str2;
            }
            final BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpsURLConnection.getErrorStream()));
            String str3 = "";
            String line2;
            while ((line2 = bufferedReader2.readLine()) != null) {
                str3 = String.valueOf(str3) + line2;
            }
            return str3;
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static final String transformString2(final String str) throws IOException {
        
        final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL("https://intent.store/api/" + str).openConnection();
        httpsURLConnection.addRequestProperty("User-Agent", "Intent-API/1.0 ZeroDay");
        httpsURLConnection.addRequestProperty("X-ApiKey", ZeroDayClient.nameText);
        if (httpsURLConnection.getResponseCode() == 200) {
            final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
            String str2 = "";
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                str2 = String.valueOf(str2) + line;
            }
            return str2;
        }
        final BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpsURLConnection.getErrorStream()));
        String str3 = "";
        String line2;
        while ((line2 = bufferedReader2.readLine()) != null) {
            str3 = String.valueOf(str3) + line2;
        }
        return str3;
    }
    
    public static final String transformString3(final String s, final String str, final boolean b) {
        
        try {
            final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL(s).openConnection();
            httpsURLConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/102.0.0.0 Safari/537.36");
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setDoOutput(true);
            final byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            final int length = bytes.length;
            HttpsURLConnection httpsURLConnection2 = null;
            String key = null;
            String value = null;
            Label_0081: {
                try {
                    httpsURLConnection.setFixedLengthStreamingMode(length);
                    httpsURLConnection2 = httpsURLConnection;
                    key = "Content-Type";
                    if (b) {
                        value = "application/json";
                        break Label_0081;
                    }
                }
                catch (final Exception ex) {
                    throw ex;
                }
                value = "application/x-www-form-urlencoded; charset=UTF-8";
            }
            httpsURLConnection2.addRequestProperty(key, value);
            httpsURLConnection.addRequestProperty("Accept", "application/json");
            httpsURLConnection.connect();
            try (final OutputStream outputStream = httpsURLConnection.getOutputStream()) {
                outputStream.write(bytes);
            }
            final int responseCode = httpsURLConnection.getResponseCode();
            final InputStream inputStream = (responseCode / 100 == 2 || responseCode / 100 == 3) ? httpsURLConnection.getInputStream() : httpsURLConnection.getErrorStream();
            final InputStream in = inputStream;
            if (in == null) {
                System.err.println(String.valueOf(responseCode) + ": " + s);
                return null;
            }
            final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(in));
            String str2 = "";
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                str2 = String.valueOf(str2) + line;
            }
            bufferedReader.close();
            return str2;
        }
        catch (final Exception ex6) {
            ex6.printStackTrace();
            return null;
        }
    }
    
    @SafeVarargs
    public static final String transformString4(final String str, final KillAuraMapEntry... a) throws IOException {
        
        final HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL("https://intent.store/api/" + str).openConnection();
        httpsURLConnection.addRequestProperty("User-Agent", "Intent-API/1.0 ZeroDay");
        
        httpsURLConnection.addRequestProperty("X-ApiKey", ZeroDayClient.nameText);
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setDoOutput(true);
        final StringJoiner stringJoiner = new StringJoiner("&");
        for (final Map.Entry<String, Object> mapEntry : Arrays.asList(a)) {
            stringJoiner.add(String.valueOf(URLEncoder.encode(mapEntry.getKey(), "UTF-8")) + "=" + URLEncoder.encode((String)mapEntry.getValue(), "UTF-8"));
        }
        final byte[] bytes = stringJoiner.toString().getBytes(StandardCharsets.UTF_8);
        httpsURLConnection.setFixedLengthStreamingMode(bytes.length);
        httpsURLConnection.addRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        httpsURLConnection.connect();
        try (final OutputStream outputStream = httpsURLConnection.getOutputStream()) {
            outputStream.write(bytes);
        }
        if (httpsURLConnection.getResponseCode() == 200) {
            final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
            String str2 = "";
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                str2 = String.valueOf(str2) + line;
            }
            return str2;
        }
        final BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpsURLConnection.getErrorStream()));
        String str3 = "";
        String line2;
        while ((line2 = bufferedReader2.readLine()) != null) {
            str3 = String.valueOf(str3) + line2;
        }
        return str3;
    }
}
