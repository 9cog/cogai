package defpackage;
/* compiled from: PG */
/* renamed from: apt  reason: default package */
/* loaded from: classes.dex */
public final class apt {
    public static final Object a = new Object();
    public static volatile apt b;

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (str.length() >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void b() {
        synchronized (a) {
            if (b == null) {
                b = new apt();
            }
        }
    }
}
