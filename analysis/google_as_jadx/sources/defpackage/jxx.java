package defpackage;

import java.io.Closeable;
/* compiled from: PG */
/* renamed from: jxx  reason: default package */
/* loaded from: classes.dex */
public final class jxx implements Closeable {
    public Closeable a;

    public jxx(Closeable closeable) {
        this.a = closeable;
    }

    public final Closeable a() {
        Closeable closeable = this.a;
        this.a = null;
        return closeable;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Closeable closeable = this.a;
        if (closeable != null) {
            closeable.close();
        }
    }
}
