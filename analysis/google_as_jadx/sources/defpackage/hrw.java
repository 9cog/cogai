package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hrw  reason: default package */
/* loaded from: classes.dex */
public final class hrw extends lyo implements Runnable, map {
    public static final /* synthetic */ int b = 0;
    final /* synthetic */ hrx a;
    private Callable c;
    private final long d;

    public hrw(hrx hrxVar, Callable callable, long j) {
        this.a = hrxVar;
        this.c = callable;
        this.d = j;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Delayed delayed) {
        return hrx.h(this, delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return Math.max(0L, TimeUnit.MILLISECONDS.convert(this.d - SystemClock.elapsedRealtime(), timeUnit));
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (isDone()) {
            return;
        }
        try {
            Callable callable = this.c;
            this.c = null;
            d(callable.call());
        } catch (Throwable th) {
            n(th);
            hrx hrxVar = this.a;
            hrv hrvVar = new hrv(0);
            hrxVar.b.c(hrvVar);
            ((Boolean) hrvVar.a()).booleanValue();
            throw new RuntimeException(th);
        }
    }
}
