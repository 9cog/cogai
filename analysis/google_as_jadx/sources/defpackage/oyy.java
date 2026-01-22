package defpackage;
/* compiled from: PG */
/* renamed from: oyy  reason: default package */
/* loaded from: classes.dex */
public final class oyy implements ozi {
    final /* synthetic */ oyz a;
    private final ozk b = new ozk();

    public oyy(oyz oyzVar) {
        this.a = oyzVar;
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.concurrent.locks.Condition, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.concurrent.locks.Condition, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.concurrent.locks.Lock, java.lang.Object] */
    @Override // defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        oyz oyzVar = this.a;
        ?? r8 = oyzVar.d;
        r8.lock();
        try {
            if (oyzVar.b) {
                throw new IllegalStateException("closed");
            }
            while (true) {
                Object obj = oyzVar.c;
                if (((oyj) obj).b == 0) {
                    if (oyzVar.a) {
                        r8.unlock();
                        return -1L;
                    }
                    this.b.i(oyzVar.e);
                } else {
                    long b = ((oyj) obj).b(oyjVar, 8192L);
                    oyzVar.e.signalAll();
                    return b;
                }
            }
        } finally {
            r8.unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.locks.Lock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.concurrent.locks.Condition, java.lang.Object] */
    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        oyz oyzVar = this.a;
        ?? r0 = oyzVar.d;
        r0.lock();
        try {
            oyzVar.b = true;
            oyzVar.e.signalAll();
        } finally {
            r0.unlock();
        }
    }
}
