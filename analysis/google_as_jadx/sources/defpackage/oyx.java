package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: oyx  reason: default package */
/* loaded from: classes.dex */
public final class oyx implements ozg {
    final /* synthetic */ oyz a;
    private final ozk b = new ozk();

    public oyx(oyz oyzVar) {
        this.a = oyzVar;
    }

    @Override // defpackage.ozg
    public final ozk a() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.concurrent.locks.Lock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.concurrent.locks.Condition, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.concurrent.locks.Condition, java.lang.Object] */
    @Override // defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        oyz oyzVar = this.a;
        ?? r1 = oyzVar.d;
        r1.lock();
        try {
            if (!oyzVar.a) {
                while (j > 0) {
                    if (!oyzVar.b) {
                        long j2 = 8192 - ((oyj) oyzVar.c).b;
                        if (j2 == 0) {
                            this.b.i(oyzVar.e);
                        } else {
                            long min = Math.min(j2, j);
                            ((oyj) oyzVar.c).bV(oyjVar, min);
                            j -= min;
                            oyzVar.e.signalAll();
                        }
                    } else {
                        throw new IOException("source is closed");
                    }
                }
                return;
            }
            throw new IllegalStateException("closed");
        } finally {
            r1.unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.locks.Lock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.concurrent.locks.Condition, java.lang.Object] */
    @Override // defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        oyz oyzVar = this.a;
        ?? r0 = oyzVar.d;
        r0.lock();
        try {
            if (!oyzVar.a) {
                if (oyzVar.b && ((oyj) oyzVar.c).b > 0) {
                    throw new IOException("source is closed");
                }
                oyzVar.a = true;
                oyzVar.e.signalAll();
            }
        } finally {
            r0.unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.locks.Lock, java.lang.Object] */
    @Override // defpackage.ozg, java.io.Flushable
    public final void flush() {
        oyz oyzVar = this.a;
        ?? r0 = oyzVar.d;
        r0.lock();
        try {
            if (!oyzVar.a) {
                if (oyzVar.b && ((oyj) oyzVar.c).b > 0) {
                    throw new IOException("source is closed");
                }
                return;
            }
            throw new IllegalStateException("closed");
        } finally {
            r0.unlock();
        }
    }
}
