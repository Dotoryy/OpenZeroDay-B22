package net.optifine.shaders;

import java.io.InputStream;

public interface IShaderPack
{
    String getName();

    InputStream getResourceAsStream(String s);

    boolean hasDirectory(String s1);

    void close();
}
