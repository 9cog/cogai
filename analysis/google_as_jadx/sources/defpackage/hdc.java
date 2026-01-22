package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hdc  reason: default package */
/* loaded from: classes.dex */
final class hdc implements eil {
    private final TimeUnit a;
    private final TimeUnit b;
    private long f;
    private boolean e = false;
    private long d = 0;
    private long c = 0;

    public hdc(TimeUnit timeUnit, TimeUnit timeUnit2) {
        this.b = timeUnit;
        this.a = timeUnit2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static hdc g() {
        int i = hdb.a;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        int i2 = hdb.a;
        return new hdc(timeUnit, TimeUnit.MILLISECONDS);
    }

    private final long h() {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long convert = this.b.convert(SystemClock.uptimeMillis() - this.c, this.a);
        long j = elapsedRealtimeNanos - this.d;
        if (j > 0 && j < this.b.convert(1L, this.a) + convert) {
            return j;
        }
        return convert;
    }

    @Override // defpackage.eil
    public final long a(TimeUnit timeUnit) {
        long j;
        if (this.e) {
            j = h();
        } else {
            j = 0;
        }
        return timeUnit.convert(j + this.f, this.b);
    }

    @Override // defpackage.eil
    public final long b(TimeUnit timeUnit) {
        if (this.e) {
            f();
        }
        return timeUnit.convert(this.f, this.b);
    }

    @Override // defpackage.eil
    public final void c(long j, TimeUnit timeUnit) {
        this.f += this.b.convert(j, timeUnit);
    }

    @Override // defpackage.eil
    public final void d() {
        this.f = 0L;
        this.e = false;
    }

    @Override // defpackage.eil
    public final void e() {
        if (this.e) {
            return;
        }
        this.c = SystemClock.uptimeMillis();
        this.d = SystemClock.elapsedRealtimeNanos();
        this.e = true;
    }

    @Override // defpackage.eil
    public final void f() {
        if (!this.e) {
            return;
        }
        this.f += h();
        this.e = false;
    }
}
