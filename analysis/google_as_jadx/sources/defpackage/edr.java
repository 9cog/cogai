package defpackage;
/* compiled from: PG */
/* renamed from: edr  reason: default package */
/* loaded from: classes.dex */
public final class edr implements edh {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flf.a;
    private final hei c;

    public edr(hei heiVar) {
        this.c = heiVar;
    }

    @Override // defpackage.edh
    public final hei a() {
        return this.c;
    }

    @Override // defpackage.jin
    public final boolean b(String str, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Boolean c = hfc.c(this.c, new heb(str, valueOf));
        b.l().K("Device Config Flag Read; Flag %s: %s (default = %s)", str, c, valueOf);
        return c.booleanValue();
    }

    @Override // defpackage.jin
    public final double c(String str, double d) {
        double floatValue = hfc.d(this.c, new hed(str, Float.valueOf((float) d))).floatValue();
        b.l().K("Device Config Flag Read; Flag %s: %s (default = %s)", str, Double.valueOf(floatValue), Double.valueOf(d));
        return floatValue;
    }

    @Override // defpackage.jin
    public final long d(String str, long j) {
        Long valueOf = Long.valueOf(j);
        Long f = hfc.f(this.c, new hef(str, valueOf));
        b.l().K("Device Config Flag Read; Flag %s: %s (default = %s)", str, f, valueOf);
        return f.longValue();
    }

    @Override // defpackage.jin
    public final String e(String str, String str2) {
        String g = hfc.g(this.c, new heg(str, str2));
        b.l().K("Device Config Flag Read; Flag %s: %s\t\t\t(default = %s)", str, g, str2);
        ogo.d(g, "also(...)");
        return g;
    }
}
