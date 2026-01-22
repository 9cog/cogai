package defpackage;

import java.io.Closeable;
/* compiled from: PG */
/* renamed from: cqp  reason: default package */
/* loaded from: classes.dex */
final class cqp implements Closeable {
    public final Object a = new Object();
    public float[][][] b;
    public int[] c;
    public lgy d;
    public char[] e;
    public int f;
    public paq g;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        synchronized (this.a) {
            paq paqVar = this.g;
            if (paqVar != null) {
                paqVar.close();
            }
        }
    }
}
