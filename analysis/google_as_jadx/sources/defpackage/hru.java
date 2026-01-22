package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hru  reason: default package */
/* loaded from: classes.dex */
public final class hru extends lyo implements Runnable, map {
    final long a;
    final long b;
    final boolean c;
    final AtomicLong d = new AtomicLong(0);
    Runnable e;
    final /* synthetic */ hrx f;

    public hru(hrx hrxVar, Runnable runnable, long j, long j2, boolean z) {
        this.f = hrxVar;
        this.e = runnable;
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    private final long e() {
        return Math.max(0L, ((this.d.get() * this.b) + this.a) - SystemClock.elapsedRealtime());
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Delayed delayed) {
        return hrx.h(this, delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(e(), TimeUnit.MILLISECONDS);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (isDone()) {
            return;
        }
        this.d.incrementAndGet();
        try {
            this.e.run();
            if (this.c) {
                hrx hrxVar = this.f;
                hrxVar.a.postDelayed(this, e());
                return;
            }
            hrx hrxVar2 = this.f;
            hrxVar2.a.postDelayed(this, this.b);
        } catch (Throwable th) {
            this.e = null;
            n(th);
        }
    }
}
