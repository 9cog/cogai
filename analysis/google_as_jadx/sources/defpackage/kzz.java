package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: kzz  reason: default package */
/* loaded from: classes.dex */
public final class kzz {
    private final lai a;
    private boolean b;
    private long c;

    public kzz() {
        this.a = lai.a;
    }

    public static kzz b(lai laiVar) {
        kzz kzzVar = new kzz(laiVar);
        kzzVar.d();
        return kzzVar;
    }

    private final long e() {
        if (this.b) {
            return this.a.a() - this.c;
        }
        return 0L;
    }

    public final long a(TimeUnit timeUnit) {
        return timeUnit.convert(e(), TimeUnit.NANOSECONDS);
    }

    public final void c() {
        this.b = false;
    }

    public final void d() {
        hgz.an(!this.b, "This stopwatch is already running.");
        this.b = true;
        this.c = this.a.a();
    }

    public final String toString() {
        TimeUnit timeUnit;
        String str;
        long e = e();
        if (TimeUnit.DAYS.convert(e, TimeUnit.NANOSECONDS) > 0) {
            timeUnit = TimeUnit.DAYS;
        } else if (TimeUnit.HOURS.convert(e, TimeUnit.NANOSECONDS) > 0) {
            timeUnit = TimeUnit.HOURS;
        } else if (TimeUnit.MINUTES.convert(e, TimeUnit.NANOSECONDS) > 0) {
            timeUnit = TimeUnit.MINUTES;
        } else if (TimeUnit.SECONDS.convert(e, TimeUnit.NANOSECONDS) > 0) {
            timeUnit = TimeUnit.SECONDS;
        } else if (TimeUnit.MILLISECONDS.convert(e, TimeUnit.NANOSECONDS) > 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        } else if (TimeUnit.MICROSECONDS.convert(e, TimeUnit.NANOSECONDS) > 0) {
            timeUnit = TimeUnit.MICROSECONDS;
        } else {
            timeUnit = TimeUnit.NANOSECONDS;
        }
        String format = String.format(Locale.ROOT, "%.4g", Double.valueOf(e / TimeUnit.NANOSECONDS.convert(1L, timeUnit)));
        switch (kzy.a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case Barcode.PRODUCT /* 5 */:
                str = "min";
                break;
            case Barcode.SMS /* 6 */:
                str = "h";
                break;
            case Barcode.TEXT /* 7 */:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return a.ap(str, format, " ");
    }

    public kzz(lai laiVar) {
        a.x(laiVar, "ticker");
        this.a = laiVar;
    }
}
