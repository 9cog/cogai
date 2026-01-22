package defpackage;

import java.io.Closeable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: dft  reason: default package */
/* loaded from: classes.dex */
public final class dft implements Closeable {
    private static final lph b = flc.a;
    public final cuh a;
    private final mar c;
    private final int d;
    private map e;

    public dft(mar marVar, cuh cuhVar, int i) {
        this.c = marVar;
        this.a = cuhVar;
        this.d = i;
    }

    private final synchronized void c(boolean z) {
        map mapVar = this.e;
        if (mapVar != null) {
            mapVar.cancel(z);
            this.e = null;
        }
    }

    private final synchronized void d() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.e = this.c.d(new Runnable() { // from class: dfs
            @Override // java.lang.Runnable
            public final void run() {
                dft.this.a();
            }
        }, this.d, timeUnit);
    }

    public final synchronized void a() {
        ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallTurnTracker", "generateTurnIndicator", 76, "CallTurnTracker.java")).s("CallTurnTracker: Silence detected in the call, generating turn indicator");
        this.a.a(new chf());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void b(chu chuVar) {
        c(false);
        if (chu.i(chuVar)) {
            d();
        }
        this.a.a(chuVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        c(true);
    }
}
