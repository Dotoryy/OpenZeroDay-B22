package intent.zeroday.util;
import intent.zeroday.util.IAssetTaskCallback;
import intent.zeroday.browser.CefBrowserAdapter;
import intent.zeroday.util.NoopAssetTaskCallback;
import intent.zeroday.util.MCEFUtil;
import intent.zeroday.util.InputStreamHelper;
import intent.zeroday.util.HttpPipelineExtEntry;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public final class FontRendererExt {
   private static NoopAssetTaskCallback noopAssetTaskCallback = new NoopAssetTaskCallback();
   private static String abcdefText = "0123456789abcdef";

   public static final String resolveString(File file2) {
      
      
      
      

      FileInputStream fileInputStream;
      try {
         fileInputStream = new FileInputStream(file2);
      } catch (FileNotFoundException fileNotFoundException2) {
         
         
         MCEFUtil.handleString("Couldn't hash %s: File not found.", file2.getName());
         fileNotFoundException2.printStackTrace();
         return null;
      }

      try {
         MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
         messageDigest.reset();
         int value = 0;
         byte[] byteValArr = new byte[65536];

         while ((value = fileInputStream.read(byteValArr)) > 0) {
            MessageDigest messageDigest2;
            try {
               messageDigest2 = messageDigest;
            } catch (RuntimeException runtimeException) { throw runtimeException; }

            messageDigest2.update(byteValArr, 0, value);
         }

         byte[] byteValArr2 = messageDigest.digest();
         String str = "";

         for (int idx = 0; idx < byteValArr2.length; idx++) {
            int value2 = byteValArr2[idx] & 255;
            int value3 = value2 >>> 4;
            int value4 = value2 & 15;
            str = str + "0123456789abcdef".charAt(value3);
            str = str + "0123456789abcdef".charAt(value4);
         }

         return str;
      } catch (IOException ioException) {
         
         
         MCEFUtil.handleString("IOException while hashing file %s", file2.getName());
         ioException.printStackTrace();
         return null;
      } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
         
         
         MCEFUtil.handleString("Holy crap this shouldn't happen. SHA-1 not found!!!!");
         noSuchAlgorithmException.printStackTrace();
      } finally {
         updateObject(fileInputStream);
      }

      return null;
   }

   public static final File transformFile(File file3, String str) {
      File file4 = new File(file3.getParentFile(), str);
      return file3.renameTo(file4) ? file4 : null;
   }

   public static final double transformDistance(double posX, double posY, double posZ) {
      if (posX < posY) {
         return posY;
      } else {
         return posX > posZ ? posZ : posX;
      }
   }

   public static final void updateObject(Object target) {
      

      try {
         target.getClass().getMethod("close").invoke(target);
      } catch (Throwable err) {
      }
   }

   public static final boolean canAcceptString(String str, File file5, IAssetTaskCallback assetTaskCallback) {
      
      
      return canAcceptString2(str, file5, false, assetTaskCallback);
   }

   public static final IAssetTaskCallback transformAssetTaskCallback(IAssetTaskCallback assetTaskCallback) {
      return assetTaskCallback == null ? noopAssetTaskCallback : assetTaskCallback;
   }

   public static final void writeFile(File file6) {
      
      
      if (file6.exists() && !file6.delete()) {
         File file7 = new File(file6.getParentFile(), "deleteme" + (int)(Math.random() * (100000.0)));
         if (file6.renameTo(file7)) {
            if (!file7.delete()) {
               file7.deleteOnExit();
            }
         } else {
            MCEFUtil.processString2(
               "Couldn't delete file! If there's any problems, please try to remove it yourself. Path: %s", file6.getAbsolutePath()
            );
         }
      }
   }

   public static final InputStreamHelper resolveInputStreamHelper(String str, String str2) {
      
      
      
      

      while (true) {
         HttpURLConnection httpURLConnection;
         try {
            HttpPipelineExtEntry httpPipelineExtEntry = CefBrowserAdapter.cefBrowserAdapter.getHttpPipelineExtEntry();
            httpURLConnection = httpPipelineExtEntry.resolveHttpURLConnection(str);
         } catch (MalformedURLException malformedURLException) {
            
            
            MCEFUtil.handleString("%s Is the mirror list broken?", str2);
            malformedURLException.printStackTrace();
            return null;
         } catch (IOException ioException2) {
            
            
            MCEFUtil.handleString("%s Is your antivirus or firewall blocking the connection?", str2);
            ioException2.printStackTrace();
            return null;
         }

         try {
            long timestampMs = -1L;
            boolean enabled = true;

            try {
               Method method = HttpURLConnection.class.getMethod("getContentLengthLong");
               timestampMs = (Long)method.invoke(httpURLConnection);
               enabled = false;
            } catch (NoSuchMethodException noSuchMethodException) {
            } catch (IllegalAccessException illegalAccessException) {
            } catch (InvocationTargetException invocationTargetException) {
               InvocationTargetException invocationTargetExceptio = invocationTargetException;

               try {
                  if (invocationTargetExceptio.getTargetException() instanceof IOException) {
                     throw (IOException)invocationTargetExceptio.getTargetException();
                  }
               } catch (RuntimeException runtimeException2) { throw runtimeException2; }
            }

            if (enabled) {
               timestampMs = httpURLConnection.getContentLength();
            }

            return new InputStreamHelper(httpURLConnection.getInputStream(), timestampMs);
         } catch (IOException ioException3) {
            int responseCode;
            try {
               responseCode = httpURLConnection.getResponseCode();
            } catch (IOException ioException4) {
               
               
               MCEFUtil.handleString("%s Couldn't even get the HTTP response code!", str2);
               ioException4.printStackTrace();
               return null;
            }

            MCEFUtil.handleString("%s HTTP response is %d; trying with another mirror.", str2, responseCode);
            if (!CefBrowserAdapter.cefBrowserAdapter.isActive()) {
               MCEFUtil.handleString("%s All mirrors seems broken.", str2);
               return null;
            }
         }
      }
   }

   public static final void writeFile2(File file8) {
      File file9 = file8.getParentFile();
      if (!file9.exists()) {
         file9.mkdirs();
      }
   }

   public static final boolean canAcceptFile(File file10, File file11) {
      
      
      
      

      ZipInputStream zipInputStream;
      try {
         zipInputStream = new ZipInputStream(new FileInputStream(file10));
      } catch (FileNotFoundException fileNotFoundException3) {
         
         
         MCEFUtil.handleString("Couldn't extract %s: File not found.", file10.getName());
         fileNotFoundException3.printStackTrace();
         return false;
      }

      try {
         ZipEntry zipEntry;
         while ((zipEntry = zipInputStream.getNextEntry()) != null) {
            try {
               if (zipEntry.isDirectory()) {
                  continue;
               }
            } catch (RuntimeException runtimeException3) { throw runtimeException3; }

            File file12 = new File(file11, zipEntry.getName());
            writeFile(file12);
            writeFile2(file12);
            FileOutputStream fileOutputStream2 = new FileOutputStream(file12);
            byte[] byteValArr3 = new byte[65536];

            while (true) {
               int value;
               int value2 = value = zipInputStream.read(byteValArr3);

               try {
                  if (value2 <= 0) {
                     updateObject(fileOutputStream2);
                     break;
                  }
               } catch (RuntimeException runtimeException4) { throw runtimeException4; }

               fileOutputStream2.write(byteValArr3, 0, value);
            }
         }

         return true;
      } catch (FileNotFoundException fileNotFoundException4) {
         
         
         MCEFUtil.handleString("Couldn't extract a file from %s. Maybe you're missing some permissions?", file10.getName());
         fileNotFoundException4.printStackTrace();
         return false;
      } catch (IOException ioException5) {
         
         
         MCEFUtil.handleString("IOException while extracting %s.", file10.getName());
         ioException5.printStackTrace();
      } finally {
         updateObject(zipInputStream);
      }

      return false;
   }

   public static final boolean canAcceptString2(String str, File file, boolean enabled, IAssetTaskCallback zDClass128) {
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        
        
        
        
        
        
        
        String str2 = "Couldn't download " + file.getName() + "!";
        zDClass128 = FontRendererExt.transformAssetTaskCallback(zDClass128);
        zDClass128.updateString("Downloading " + file.getName());
        
        InputStreamHelper zDClass450 = FontRendererExt.resolveInputStreamHelper(str, str2);
        if (zDClass450 == null) {
            return false;
        }
        if (enabled) {
            try {
                inputStream = new GZIPInputStream(zDClass450);
            }
            catch (IOException iOException) {
                
                MCEFUtil.handleString("Couldn't create GZIPInputStream: IOException.", new Object[0]);
                iOException.printStackTrace();
                FontRendererExt.updateObject(zDClass450);
                return false;
            }
        } else {
            inputStream = zDClass450;
        }
        FontRendererExt.writeFile(file);
        FontRendererExt.writeFile2(file);
        try {
            fileOutputStream = new FileOutputStream(file);
        }
        catch (FileNotFoundException fileNotFoundException) {
            
            MCEFUtil.handleString("%s Couldn't open the destination file. Maybe you're missing rights.", str2);
            fileNotFoundException.printStackTrace();
            FontRendererExt.updateObject(inputStream);
            return false;
        }
        byte[] byArray = new byte[65536];
        double lastTimeMs = zDClass450.getLastTimeMs();
        double amountD = 0.0;
        try {
            while (true) {
                int value;
                if ((value = inputStream.read(byArray)) <= 0) {
                    return true;
                } else {
                    fileOutputStream.write(byArray, 0, value);
                    amountD += (double)zDClass450.getTime();
                }
                zDClass128.updateDistance(amountD / lastTimeMs * (100.0));
            }
        }
        catch (IOException iOException) {
            
            MCEFUtil.handleString("%s IOException while downloading.", str2);
            iOException.printStackTrace();
            return false;
        }
        finally {
            FontRendererExt.updateObject(inputStream);
            FontRendererExt.updateObject(fileOutputStream);
        }
    }

   public static final void renderString(String str) {
      
      
      writeFile(new File(str));
   }
}
