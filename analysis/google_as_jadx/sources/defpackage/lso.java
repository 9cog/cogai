package defpackage;
/* compiled from: PG */
/* renamed from: lso  reason: default package */
/* loaded from: classes.dex */
public final class lso {
    public static final lsn[] a;

    static {
        Math.sqrt(2.0d);
        Math.sqrt(2.0d);
        Math.sqrt(2.0d);
        Math.sqrt(2.0d);
        a = new lsn[]{new lsh(), new lsi(), new lsj(), new lsk(), new lsl(), new lsm()};
        Math.sqrt(3.0d);
    }

    public static double a(double d) {
        int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
        double d2 = d * 3.0d;
        if (i >= 0) {
            return Math.sqrt(d2 + 1.0d) * 0.5d;
        }
        return 1.0d - (Math.sqrt(1.0d - d2) * 0.5d);
    }

    public static int b(double d) {
        return Math.max(0, Math.min(1073741823, (int) Math.round((d * 1.073741824E9d) - 0.5d)));
    }
}
