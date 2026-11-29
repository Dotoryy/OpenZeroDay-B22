package store.intent.hwid;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;

public class HWID {
    public static int a;

    private static native Character f(int index);

    private static native Character k(int index);

    private static native Character h(int index);

    private static native Character l(int index);

    private static native Character g(int index);

    private static native Character j(int index);

    private static native Character m(int index);

    private static native boolean a(Map.Entry entry);

    private static native void a();

    private static native String d(String value);

    private static native Character a(int index);

    private static native Character[] b(int index);

    private static native String b(Map.Entry entry);

    public static native String getHardwareID();

    private static native Character e(int index);

    private static native Character i(int index);

    private static native Character c(int index);

    private static native boolean c(String value);

    private static native Character d(int index);

    private static native boolean a(String value);

    private static native String b(String value);

    public static native String base64(String input, String key);

    static {
        File nativeFile;
        boolean is64Bit = System.getProperty("os.arch").contains("64");
        String osName = System.getProperty("os.name").toLowerCase();
        String resourcePath = null;
        if (osName.contains("win") && is64Bit) {
            resourcePath = "/dev/jnic/lib/c59e16fc-7301-4078-af88-f2fdcee853ce.dat";
        }
        if (osName.contains("mac") && is64Bit) {
            resourcePath = "/dev/jnic/lib/5e533778-4b7a-437b-9c65-67cebe8dd97b.dat";
        }
        if (osName.contains("linux") && is64Bit) {
            resourcePath = "/dev/jnic/lib/28dee0ca-58dc-4c35-8727-391752544be4.dat";
        }
        if (resourcePath == null) {
            throw new RuntimeException("Failed to load");
        }
        try {
            nativeFile = File.createTempFile("lib", null);
            nativeFile.deleteOnExit();
            if (!nativeFile.exists()) {
                throw new IOException();
            }
        } catch (IOException ioException) {
            throw new UnsatisfiedLinkError("Failed to create temp file");
        }
        byte[] buffer = new byte[2048];
        try (InputStream inputStream = HWID.class.getResourceAsStream(resourcePath);
             FileOutputStream fileOutputStream = new FileOutputStream(nativeFile)) {
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                ((OutputStream) fileOutputStream).write(buffer, 0, bytesRead);
            }
        } catch (IOException ioException) {
            throw new UnsatisfiedLinkError("Failed to copy file: " + ioException.getMessage());
        }
        System.load(nativeFile.getAbsolutePath());
    }
}
