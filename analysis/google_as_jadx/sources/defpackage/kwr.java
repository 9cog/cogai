package defpackage;

import java.io.Closeable;
/* compiled from: PG */
/* renamed from: kwr  reason: default package */
/* loaded from: classes.dex */
public final class kwr implements Closeable {
    public final long a;

    public kwr(long j) {
        this.a = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        jxe.a().postDelayed(new Runnable() { // from class: kwq
            @Override // java.lang.Runnable
            public final void run() {
                kwr kwrVar = kwr.this;
                synchronized (kwy.b) {
                    kwl kwlVar = (kwl) kwy.b.remove(Long.valueOf(kwrVar.a));
                }
            }
        }, 5000L);
    }
}
