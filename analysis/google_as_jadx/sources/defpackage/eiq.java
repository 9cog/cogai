package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongSupplier;
/* compiled from: PG */
/* renamed from: eiq  reason: default package */
/* loaded from: classes.dex */
public final class eiq implements eil {
    private final eil a = new eim(new LongSupplier() { // from class: eip
        @Override // java.util.function.LongSupplier
        public final long getAsLong() {
            return SystemClock.elapsedRealtimeNanos();
        }
    }, TimeUnit.NANOSECONDS);
    private final AtomicLong b;

    public eiq() {
        AtomicLong atomicLong = new AtomicLong();
        this.b = atomicLong;
        atomicLong.set(0L);
    }

    @Override // defpackage.eil
    public final long a(TimeUnit timeUnit) {
        return this.a.a(timeUnit);
    }

    @Override // defpackage.eil
    public final long b(TimeUnit timeUnit) {
        throw null;
    }

    @Override // defpackage.eil
    public final void c(long j, TimeUnit timeUnit) {
        throw null;
    }

    @Override // defpackage.eil
    public final void d() {
        throw null;
    }

    @Override // defpackage.eil
    public final void e() {
        this.a.e();
    }

    @Override // defpackage.eil
    public final void f() {
        this.a.f();
    }
}
