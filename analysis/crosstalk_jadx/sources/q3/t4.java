package q3;

import e5.c;
/* loaded from: classes.dex */
final class t4 implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final t4 f13639a = new t4();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f13640b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f13641c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f13642d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f13643e;

    /* renamed from: f  reason: collision with root package name */
    private static final e5.c f13644f;

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f13645g;

    /* renamed from: h  reason: collision with root package name */
    private static final e5.c f13646h;

    static {
        c.b a10 = e5.c.a("errorCode");
        n2 n2Var = new n2();
        n2Var.a(1);
        f13640b = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("hasResult");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f13641c = a11.b(n2Var2.b()).a();
        c.b a12 = e5.c.a("isColdCall");
        n2 n2Var3 = new n2();
        n2Var3.a(3);
        f13642d = a12.b(n2Var3.b()).a();
        c.b a13 = e5.c.a("imageInfo");
        n2 n2Var4 = new n2();
        n2Var4.a(4);
        f13643e = a13.b(n2Var4.b()).a();
        c.b a14 = e5.c.a("options");
        n2 n2Var5 = new n2();
        n2Var5.a(5);
        f13644f = a14.b(n2Var5.b()).a();
        c.b a15 = e5.c.a("detectedBarcodeFormats");
        n2 n2Var6 = new n2();
        n2Var6.a(6);
        f13645g = a15.b(n2Var6.b()).a();
        c.b a16 = e5.c.a("detectedBarcodeValueTypes");
        n2 n2Var7 = new n2();
        n2Var7.a(7);
        f13646h = a16.b(n2Var7.b()).a();
    }

    private t4() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        g3 g3Var = (g3) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f13640b, g3Var.c());
        eVar.b(f13641c, null);
        eVar.b(f13642d, g3Var.e());
        eVar.b(f13643e, null);
        eVar.b(f13644f, g3Var.d());
        eVar.b(f13645g, g3Var.a());
        eVar.b(f13646h, g3Var.b());
    }
}
