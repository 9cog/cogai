package defpackage;
/* compiled from: PG */
/* renamed from: ilj  reason: default package */
/* loaded from: classes.dex */
public final class ilj {
    public static volatile lph a;
    public static volatile lph b;
    public static volatile lph c;
    public static volatile lph d;
    public static volatile lph e;
    private static volatile lph f;
    private static volatile lph g;

    static {
        a("");
    }

    public static void a(String str) {
        if (!str.isEmpty()) {
            str = ".".concat(str);
        }
        a = lph.p("SP".concat(str));
        b = lph.p("SP.XP".concat(str));
        c = lph.p("SP.FP".concat(str));
        f = lph.p("SP.Model".concat(str));
        d = lph.p("SP.PIR".concat(str));
        g = lph.p("SP.Test".concat(str));
        e = lph.p("SP.Service".concat(str));
    }
}
