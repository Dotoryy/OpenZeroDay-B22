package net.optifine.http;

public interface HttpListener
{
    void finished(HttpRequest httprequest, HttpResponse httpresponse);

    void failed(HttpRequest httprequest1, Exception exception);
}
