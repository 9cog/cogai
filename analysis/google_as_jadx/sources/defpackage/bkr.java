package defpackage;

import java.nio.charset.Charset;
import java.util.Calendar;
/* compiled from: PG */
/* renamed from: bkr  reason: default package */
/* loaded from: classes.dex */
public final class bkr {
    public static final /* synthetic */ int a = 0;

    static {
        int i = ltd.b;
        lta ltaVar = ltn.a;
        ogo.d(Charset.forName("UTF-8"), "forName(...)");
        ogo.d(fmf.a, "textClassifier(...)");
    }

    public static final int a(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        ogo.d(calendar, "getInstance(...)");
        b(calendar, Long.valueOf(j));
        Calendar calendar2 = Calendar.getInstance();
        ogo.d(calendar2, "getInstance(...)");
        b(calendar2, Long.valueOf(j2));
        return (int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000);
    }

    public static final void b(Calendar calendar, Long l) {
        ogo.e(calendar, "<this>");
        calendar.setTimeInMillis(l.longValue());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.set(15, 0);
        calendar.set(16, 0);
    }

    public static final double c(int i, double d) {
        if (i == 0) {
            return d;
        }
        double exp = d * Math.exp(i * (-0.2d));
        if (exp < 1.0E-6d) {
            return 0.0d;
        }
        return exp;
    }
}
