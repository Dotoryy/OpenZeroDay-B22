package net.optifine.http;

public interface IFileUploadListener
{
    void fileUploadFinished(String s, byte[] abyteVal, Throwable throwable);
}
