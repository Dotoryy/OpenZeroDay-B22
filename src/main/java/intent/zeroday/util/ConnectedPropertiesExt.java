package intent.zeroday.util;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.Set;

public final class ConnectedPropertiesExt {
   public transient long alive;
   public transient int asInt;
   private transient Consumer<Exception> consumer;
   public transient Thread threadRef;
   public transient boolean hasAsString;
   public transient String nameText;
   public transient int count;
   public transient volatile int count2;
   public transient volatile boolean hasBytes;
   public transient Map<Integer, BiConsumer<String, String>> lookupMap;
   public transient Map<Integer, String> lookupMap2;
   private transient Consumer<Exception> consumer2;
   public transient Socket socket;
   public transient String nameText2;
   public transient volatile int count3;
   public transient Thread threadRef2;
   public transient Consumer<Exception> consumer3;
   public transient int asInt2;
   public transient BiConsumer<String, String> biConsumer;
   public transient Thread threadRef3;
   public transient JsonParser jsonParser;
   public transient List<Integer> entries;
   public transient int asInt3;
   public transient boolean active;
   public static long lastTimeMs;
   public transient HttpUtilsExtEntry httpUtilsExtEntry;
   public static long lastTimeMs2;
   public transient volatile boolean active2;
   public transient Gson gson;
   public transient Consumer<Exception> consumer4;
   public transient String localhostText;
   public transient int asInt4;
   public transient DataInputStream dataInputStream;
   public transient boolean active3;
   public transient Consumer<ConnectedPropertiesExt> consumer5;
   public transient DataOutputStream dataOutputStream;
   public transient String nameText3;
   public transient HttpUtilsExtHelper httpUtilsExtHelper;
   public transient boolean hasDataInputStream;

   public void updateString(String nameText2) {
      
      
      if (nameText2 != null) {
         if (!nameText2.equals(this.nameText2)) {
            this.nameText2 = nameText2;
            this.handleString4("setIGN", nameText2);
         }
      }
   }

   public void handleString(String str, String str2, BiConsumer biConsumer2) {
      
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("id", ++this.count3);
      if (biConsumer2 != null) {
         this.lookupMap.put(this.count3, biConsumer2);
      }

      jsonObject.addProperty("type", str);
      jsonObject.addProperty("message", str2);
      this.updateString4(jsonObject.toString());
   }

   public ConnectedPropertiesExt(HttpUtilsExtEntry httpUtilsExtEntry2) {
      
      this.lookupMap2 = new ConcurrentHashMap<>();
      this.entries = Collections.synchronizedList(new ArrayList<>());
      this.alive = 1000L;
      this.gson = new Gson();
      this.jsonParser = new JsonParser();
      this.lookupMap = new HashMap<>();
      this.nameText = "";
      this.localhostText = "localhost";
      this.count = 8564;
      this.httpUtilsExtEntry = httpUtilsExtEntry2;
   }

   public void handleString2(String str, String str2) {
      
      
      this.handleString(str, str2, null);
   }

   public void updateJsonObject(JsonObject jsonObject2) {
      
      if (jsonObject2.has("type")) {
         if (jsonObject2.has("message")) {
            String asString = jsonObject2.get("type").getAsString();
            String asString2 = jsonObject2.get("message").getAsString();
            String str = asString;
            switch (asString.hashCode()) {
               case -1745954712:
                  if (str.equals("keepalive")) {
                     return;
                  }
                  break;
               case -1500711525:
                  if (str.equals("authorized")) {
                     this.hasAsString = true;
                     this.alive = 1000L;
                     if (this.consumer5 != null) {
                        this.consumer5.accept(this);
                     }

                     return;
                  }
                  break;
               case -450004177:
                  if (str.equals("metadata")) {
                     try {
                        JsonObject jsonObject3 = this.jsonParser.parse(asString2).getAsJsonObject();
                        this.asInt4 = jsonObject3.get("product_online").getAsInt();
                        this.asInt3 = jsonObject3.get("global_online").getAsInt();
                        this.asInt = jsonObject3.get("product_on_same_server").getAsInt();
                        this.asInt2 = jsonObject3.get("global_on_same_server").getAsInt();
                     } catch (Exception ex2) {
                     }

                     return;
                  }
            }

            int value = -1;
            if (jsonObject2.has("id")) {
               value = jsonObject2.get("id").getAsInt();
               if (this.lookupMap.containsKey(value)) {
                  this.lookupMap.get(value).accept(asString, asString2);
                  this.lookupMap.remove(value);
               }
            }

            this.handleString3(asString, asString2);
         }
      }
   }

   private void updateState() {
      

      do {
         try {
            Thread.sleep(1L);
         } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
         }
      } while (
         this.threadRef2 != null && this.threadRef2.isAlive()
            || this.threadRef3 != null && this.threadRef3.isAlive()
            || this.threadRef != null && this.threadRef.isAlive()
      );

      try {
         Thread.sleep(this.alive);
      } catch (InterruptedException interruptedException2) {
         interruptedException2.printStackTrace();
      }

      if (this.alive < 10000L) {
         this.alive += 2500L;
      }

      this.isActive2();
      this.active2 = false;
   }

   public ConnectedPropertiesExt resolveConnectedPropertiesExt(String localhostText, int count) {
      this.localhostText = localhostText;
      this.count = count;
      this.active3 = true;
      return this;
   }

   public void updateString2(String nameText3) {
      
      
      if (nameText3 != null) {
         if (!nameText3.equals(this.nameText3)) {
            this.nameText3 = nameText3;
            this.handleString4("setServer", nameText3);
         }
      }
   }

   public int getAsInt() {
      return this.asInt;
   }

   public void updateState2() {
      this.hasDataInputStream = true;
      this.active = false;
      this.threadRef.interrupt();
      this.threadRef3.interrupt();
      this.threadRef2.interrupt();
   }

   private void syncStorage() {
      
      
      

      try {
         this.dataInputStream = new DataInputStream(this.socket.getInputStream());
      } catch (IOException ioException) {
         if (this.consumer3 != null) {
            this.consumer3.accept(ioException);
            this.consumer3 = null;
            this.consumer4 = null;
         } else {
            ioException.printStackTrace();
         }

         this.active2 = false;
         this.updateState3();
         return;
      }

      try {
         this.dataOutputStream = new DataOutputStream(this.socket.getOutputStream());
      } catch (IOException ioException2) {
         if (this.consumer3 != null) {
            this.consumer3.accept(ioException2);
            this.consumer3 = null;
            this.consumer4 = null;
         } else {
            ioException2.printStackTrace();
         }

         this.active2 = false;
         this.updateState3();
         return;
      }

      this.threadRef3 = new Thread(this::syncStorage2);
      this.threadRef3.setDaemon(true);
      this.threadRef3.start();
      if (this.httpUtilsExtHelper != null) {
         this.handleString4("authorize", this.httpUtilsExtHelper.getNameText2());
         this.threadRef = new Thread(this::updateState4);
         this.threadRef.setDaemon(true);
         this.threadRef.start();

         while (!this.hasDataInputStream) {
            int value;
            try {
               while (!this.hasDataInputStream && (value = this.dataInputStream.read()) != -1) {
                  this.updateChar((char)value);
               }
            } catch (IOException ioException3) {
               this.hasDataInputStream = true;
               if (this.consumer4 != null) {
                  this.consumer4.accept(ioException3);
                  this.consumer3 = null;
                  this.consumer4 = null;
               } else {
                  ioException3.printStackTrace();
               }

               this.active2 = false;
               this.updateState3();
            }

            try {
               Thread.sleep(1L);
            } catch (InterruptedException interruptedException3) {
            }
         }
      }
   }

   public ConnectedPropertiesExt resolveConnectedPropertiesExt2(Consumer<ConnectedPropertiesExt> consumer6) {
      this.consumer5 = consumer6;
      return this;
   }

   public void updateChar(char charCode) {
      
      
      if (charCode == '\n') {
         this.nameText = "";
      } else if (charCode == '\r') {
         this.updateString3(this.nameText);
         this.nameText = "";
      } else {
         this.nameText = this.nameText + charCode;
      }
   }

   public ConnectedPropertiesExt resolveConnectedPropertiesExt3(Consumer<Exception> consumer7) {
      this.consumer = this.consumer4 = consumer7;
      return this;
   }

   public void updateState3() {
      this.nameText2 = null;
      this.nameText3 = null;
      if (this.active) {
         if (this.active2) {
            return;
         }

         this.active2 = true;
         new Thread(this::updateState).start();
      }
   }

   public void handleString3(String str, String str2) {
      if (this.biConsumer != null) {
         this.biConsumer.accept(str, str2);
      }
   }

   public void handleString4(String str, String str2) {
      
      
      this.handleString(str, str2, null);
   }

   public int getAsInt4() {
      return this.asInt4;
   }

   public ConnectedPropertiesExt resolveConnectedPropertiesExt4(Consumer<Exception> consumer8) {
      this.consumer2 = this.consumer3 = consumer8;
      return this;
   }

   public void updateString3(String str) {
      
      
      str = new String(Base64.getDecoder().decode(str), StandardCharsets.UTF_8);

      try {
         this.updateJsonObject(this.jsonParser.parse(str).getAsJsonObject());
      } catch (JsonParseException jsonParseException) {
         jsonParseException.printStackTrace();
      }
   }

   public void handleString5(String str, String str2, BiConsumer biConsumer3) {
      
      
      this.handleString(str, str2, biConsumer3);
   }

   public int getAsInt2() {
      return this.asInt2;
   }

   public boolean isActive() {
      
      

      try {
         this.httpUtilsExtHelper = this.httpUtilsExtEntry.getHttpUtilsExtHelper();
         return true;
      } catch (Exception ex3) {
         if (this.consumer3 != null) {
            this.consumer3.accept(ex3);
            this.consumer3 = null;
            this.consumer4 = null;
         } else {
            ex3.printStackTrace();
         }

         this.active2 = false;
         this.updateState3();
         return false;
      }
   }

   private void updateState4() {
      

      while (!this.hasDataInputStream) {
         try {
            Thread.sleep(5000L);
         } catch (InterruptedException interruptedException4) {
         }

         this.handleString4("keepalive", String.valueOf(System.currentTimeMillis()));
      }
   }

   public int getAsInt3() {
      return this.asInt3;
   }

   public boolean isActive2() {
      
      
      this.count2 = 0;
      this.count3 = 0;
      this.lookupMap.clear();
      this.hasBytes = false;
      this.hasDataInputStream = false;
      this.hasAsString = false;
      this.consumer4 = this.consumer;
      this.consumer3 = this.consumer2;
      if (!this.isActive()) {
         return false;
      }

      try {
         this.socket = new Socket(this.localhostText, this.count);
         this.socket.setKeepAlive(true);
         this.socket.setSoTimeout(30000);
         this.socket.setSoLinger(true, 1);
      } catch (IOException ioException4) {
         if (this.consumer3 != null) {
            this.consumer3.accept(ioException4);
            this.consumer3 = null;
            this.consumer4 = null;
         } else {
            ioException4.printStackTrace();
         }

         this.active2 = false;
         this.updateState3();
         return false;
      }

      this.threadRef2 = new Thread(this::syncStorage);
      this.threadRef2.start();
      return true;
   }

   private void updateString4(String str) {
      this.hasBytes = true;
      this.count2++;
      this.entries.forEach(this.lookupMap2::remove);
      this.entries.clear();
      this.lookupMap2.put(this.count2, "\n" + Base64.getEncoder().encodeToString(str.getBytes(StandardCharsets.UTF_8)) + "\r");
      this.hasBytes = false;
   }

   public static final ConnectedPropertiesExt resolveConnectedPropertiesExt5(HttpUtilsExtEntry httpUtilsExtEntry3) {
      
      
      return new ConnectedPropertiesExt(httpUtilsExtEntry3);
   }

   public ConnectedPropertiesExt getConnectedPropertiesExt() {
      this.active = true;
      return this;
   }

   public ConnectedPropertiesExt resolveConnectedPropertiesExt6(BiConsumer<String, String> biConsumer4) {
      this.biConsumer = biConsumer4;
      return this;
   }

   private void syncStorage2() {
        try {
            while (!this.hasDataInputStream) {
                if (this.hasBytes) {
                    continue;
                }
                Set<Map.Entry<Integer, String>> entries = this.lookupMap2.entrySet();
                if (!entries.isEmpty()) {
                    for (Map.Entry<Integer, String> mapEntry : entries) {
                        if (this.entries.contains(mapEntry.getKey())) {
                            continue;
                        }
                        byte[] bytes = mapEntry.getValue().getBytes();
                        this.entries.add(mapEntry.getKey());
                        for (byte b : bytes) {
                            this.dataOutputStream.write(b);
                        }
                    }
                }
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException ignored) {
                }
            }
        } catch (IOException ex) {
            this.hasDataInputStream = true;
            if (this.consumer4 != null) {
                this.consumer4.accept(ex);
                this.consumer3 = null;
                this.consumer4 = null;
            } else {
                ex.printStackTrace();
            }
            this.active2 = false;
            this.updateState3();
        }
    }
}
