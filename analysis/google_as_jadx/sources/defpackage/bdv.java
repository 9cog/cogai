package defpackage;

import java.io.Closeable;
import java.net.HttpURLConnection;
/* compiled from: PG */
/* renamed from: bdv  reason: default package */
/* loaded from: classes.dex */
public final class bdv implements Closeable {
    public final HttpURLConnection a;

    public bdv(HttpURLConnection httpURLConnection) {
        this.a = httpURLConnection;
    }

    public final boolean a() {
        if (this.a.getResponseCode() / 100 != 2) {
            return false;
        }
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.disconnect();
    }
}
