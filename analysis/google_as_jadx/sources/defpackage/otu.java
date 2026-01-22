package defpackage;

import java.io.Closeable;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: otu  reason: default package */
/* loaded from: classes.dex */
public abstract class otu implements Closeable {
    public abstract long a();

    public abstract oyl b();

    public final InputStream c() {
        return b().j();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        oty.q(b());
    }
}
