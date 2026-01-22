package q3;

import e5.c;
/* loaded from: classes.dex */
final class a7 implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final a7 f12816a = new a7();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f12817b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f12818c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f12819d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f12820e;

    /* renamed from: f  reason: collision with root package name */
    private static final e5.c f12821f;

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f12822g;

    static {
        c.b a10 = e5.c.a("maxMs");
        n2 n2Var = new n2();
        n2Var.a(1);
        f12817b = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("minMs");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f12818c = a11.b(n2Var2.b()).a();
        c.b a12 = e5.c.a("avgMs");
        n2 n2Var3 = new n2();
        n2Var3.a(3);
        f12819d = a12.b(n2Var3.b()).a();
        c.b a13 = e5.c.a("firstQuartileMs");
        n2 n2Var4 = new n2();
        n2Var4.a(4);
        f12820e = a13.b(n2Var4.b()).a();
        c.b a14 = e5.c.a("medianMs");
        n2 n2Var5 = new n2();
        n2Var5.a(5);
        f12821f = a14.b(n2Var5.b()).a();
        c.b a15 = e5.c.a("thirdQuartileMs");
        n2 n2Var6 = new n2();
        n2Var6.a(6);
        f12822g = a15.b(n2Var6.b()).a();
    }

    private a7() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        ec ecVar = (ec) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f12817b, ecVar.c());
        eVar.b(f12818c, ecVar.e());
        eVar.b(f12819d, ecVar.a());
        eVar.b(f12820e, ecVar.b());
        eVar.b(f12821f, ecVar.d());
        eVar.b(f12822g, ecVar.f());
    }
}
