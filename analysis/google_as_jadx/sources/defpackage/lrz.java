package defpackage;

import java.io.Closeable;
/* compiled from: PG */
/* renamed from: lrz  reason: default package */
/* loaded from: classes.dex */
public final class lrz implements Closeable {
    private static final ThreadLocal b = new lry();
    public int a = 0;

    public static lrz a() {
        return (lrz) b.get();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.a;
        if (i > 0) {
            this.a = i - 1;
            return;
        }
        throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
    }
}
