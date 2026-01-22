package defpackage;

import android.content.Context;
import j$.util.Optional;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: cnw  reason: default package */
/* loaded from: classes.dex */
public final class cnw {
    public static final long a = TimeUnit.SECONDS.toMillis(5);
    public static final long b = TimeUnit.SECONDS.toMillis(10);
    public static final long c = TimeUnit.SECONDS.toMillis(15);
    public static final long d = TimeUnit.SECONDS.toMillis(30);
    public static final long e = TimeUnit.SECONDS.toMillis(45);
    public static final long f = TimeUnit.MINUTES.toMillis(1);
    public static final long g = TimeUnit.MINUTES.toMillis(3);
    public static final long h = TimeUnit.MINUTES.toMillis(5);
    public static final long i = TimeUnit.MINUTES.toMillis(7);
    public static final long j = TimeUnit.MINUTES.toMillis(10);
    public static final long k = TimeUnit.MINUTES.toMillis(15);
    public static final long l = TimeUnit.MINUTES.toMillis(20);
    public static final long m = TimeUnit.MINUTES.toMillis(30);
    public static final long n = TimeUnit.MINUTES.toMillis(40);
    public static final long o = TimeUnit.MINUTES.toMillis(50);
    public static final long p = TimeUnit.HOURS.toMillis(1);
    public static final long q = TimeUnit.HOURS.toMillis(1) + TimeUnit.MINUTES.toMillis(10);
    public static final long r = TimeUnit.HOURS.toMillis(1) + TimeUnit.MINUTES.toMillis(20);
    public static final long s = TimeUnit.HOURS.toMillis(1) + TimeUnit.MINUTES.toMillis(30);
    public static final long t = TimeUnit.HOURS.toMillis(1) + TimeUnit.MINUTES.toMillis(40);
    public static final long u = TimeUnit.HOURS.toMillis(1) + TimeUnit.MINUTES.toMillis(50);
    public static final long v = TimeUnit.HOURS.toMillis(2);
    public static final long w = TimeUnit.HOURS.toMillis(5);
    public static final long x = TimeUnit.HOURS.toMillis(10);
    public static final long y = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a(egq egqVar, long j2) {
        return egqVar.a(egqVar.b(j2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(Context context) {
        if (context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(fqf fqfVar, String str) {
        if (fqfVar.c(str)) {
            return str;
        }
        return "NON-LOGGABLE";
    }

    public static void d(Throwable th, oto otoVar) {
        if (th instanceof cri) {
            cri criVar = (cri) th;
            crg crgVar = criVar.a;
            crh crhVar = criVar.b;
            Optional optional = criVar.c;
            Optional of = Optional.of(crgVar);
            if (of != null) {
                otoVar.a = of;
                otoVar.p(Optional.of(crhVar));
                otoVar.m(optional);
                return;
            }
            throw new NullPointerException("Null errorCode");
        }
    }
}
