package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: kyg  reason: default package */
/* loaded from: classes.dex */
public final class kyg implements Runnable {
    final /* synthetic */ mbc a;
    final /* synthetic */ Runnable b;
    final /* synthetic */ AtomicReference c;
    final /* synthetic */ mar d;
    final /* synthetic */ long e;
    final /* synthetic */ long f;

    public kyg(mbc mbcVar, Runnable runnable, AtomicReference atomicReference, mar marVar, long j, long j2) {
        this.a = mbcVar;
        this.b = runnable;
        this.c = atomicReference;
        this.d = marVar;
        this.e = j;
        this.f = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        try {
            if (!this.a.isDone()) {
                this.b.run();
                mbc mbcVar = new mbc();
                this.c.set(mbcVar);
                if (!this.a.isDone()) {
                    mar marVar = this.d;
                    long j2 = this.e;
                    long j3 = this.f;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime < j2) {
                        j = (j2 + j3) - elapsedRealtime;
                    } else {
                        j = j3 - ((elapsedRealtime - j2) % j3);
                    }
                    mbcVar.p(marVar.d(this, j, TimeUnit.MILLISECONDS));
                }
            }
        } catch (Throwable th) {
            this.a.n(th);
        }
    }

    public final String toString() {
        return this.b.toString();
    }
}
