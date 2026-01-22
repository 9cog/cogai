package defpackage;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ngu  reason: default package */
/* loaded from: classes.dex */
public final class ngu implements Comparable {
    public static final ogl c = new ogl(null);
    private static final long d;
    private static final long e;
    private static final long f;
    public final long a;
    public final ogl b;
    private volatile boolean g;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        d = nanos;
        e = -nanos;
        f = TimeUnit.SECONDS.toNanos(1L);
    }

    private ngu(ogl oglVar, long j, long j2) {
        boolean z;
        this.b = oglVar;
        long min = Math.min(d, Math.max(e, j2));
        this.a = j + min;
        if (min <= 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
    }

    public static ngu f(long j, TimeUnit timeUnit, ogl oglVar) {
        a.x(timeUnit, "units");
        return new ngu(oglVar, System.nanoTime(), timeUnit.toNanos(j));
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(ngu nguVar) {
        c(nguVar);
        int i = ((this.a - nguVar.a) > 0L ? 1 : ((this.a - nguVar.a) == 0L ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        if (i > 0) {
            return 1;
        }
        return 0;
    }

    public final long b(TimeUnit timeUnit) {
        long nanoTime = System.nanoTime();
        if (!this.g && this.a - nanoTime <= 0) {
            this.g = true;
        }
        return timeUnit.convert(this.a - nanoTime, TimeUnit.NANOSECONDS);
    }

    public final void c(ngu nguVar) {
        ogl oglVar = this.b;
        if (oglVar == nguVar.b) {
            return;
        }
        String obj = oglVar.toString();
        String obj2 = nguVar.b.toString();
        throw new AssertionError("Tickers (" + obj + " and " + obj2 + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean d(ngu nguVar) {
        c(nguVar);
        if (this.a - nguVar.a < 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (!this.g) {
            if (this.a - System.nanoTime() <= 0) {
                this.g = true;
            } else {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ngu)) {
            return false;
        }
        ngu nguVar = (ngu) obj;
        if (this.b == nguVar.b && this.a == nguVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.asList(this.b, Long.valueOf(this.a)).hashCode();
    }

    public final String toString() {
        long b = b(TimeUnit.NANOSECONDS);
        long abs = Math.abs(b);
        long j = f;
        long j2 = abs / j;
        long abs2 = Math.abs(b) % j;
        StringBuilder sb = new StringBuilder();
        if (b < 0) {
            sb.append('-');
        }
        sb.append(j2);
        if (abs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
        }
        sb.append("s from now");
        ogl oglVar = this.b;
        if (oglVar != c) {
            sb.append(bfn.c(oglVar, " (ticker=", ")"));
        }
        return sb.toString();
    }
}
