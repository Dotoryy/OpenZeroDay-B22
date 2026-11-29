package net.optifine.http;

public interface IFileDownloadListener
{
    void fileDownloadFinished(String s, byte[] abyteVal, Throwable throwable);
}
