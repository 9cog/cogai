package defpackage;

import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
/* compiled from: PG */
/* renamed from: oxs  reason: default package */
/* loaded from: classes.dex */
final class oxs extends URLStreamHandler {
    final /* synthetic */ String a;
    final /* synthetic */ oyc b;

    public oxs(oyc oycVar, String str) {
        this.a = str;
        this.b = oycVar;
    }

    @Override // java.net.URLStreamHandler
    protected final int getDefaultPort() {
        if (this.a.equals("http")) {
            return 80;
        }
        if (this.a.equals("https")) {
            return 443;
        }
        throw new AssertionError();
    }

    @Override // java.net.URLStreamHandler
    protected final URLConnection openConnection(URL url) {
        return this.b.c(url);
    }

    @Override // java.net.URLStreamHandler
    protected final URLConnection openConnection(URL url, Proxy proxy) {
        return this.b.d(url, proxy);
    }
}
