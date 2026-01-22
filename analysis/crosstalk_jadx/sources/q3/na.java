package q3;

import e5.c;
/* loaded from: classes.dex */
final class na implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final na f13366a = new na();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f13367b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f13368c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f13369d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f13370e;

    /* renamed from: f  reason: collision with root package name */
    private static final e5.c f13371f;

    static {
        c.b a10 = e5.c.a("xMin");
        n2 n2Var = new n2();
        n2Var.a(1);
        f13367b = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("yMin");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f13368c = a11.b(n2Var2.b()).a();
        c.b a12 = e5.c.a("xMax");
        n2 n2Var3 = new n2();
        n2Var3.a(3);
        f13369d = a12.b(n2Var3.b()).a();
        c.b a13 = e5.c.a("yMax");
        n2 n2Var4 = new n2();
        n2Var4.a(4);
        f13370e = a13.b(n2Var4.b()).a();
        c.b a14 = e5.c.a("confidenceScore");
        n2 n2Var5 = new n2();
        n2Var5.a(5);
        f13371f = a14.b(n2Var5.b()).a();
    }

    private na() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        yf yfVar = (yf) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f13367b, yfVar.c());
        eVar.b(f13368c, yfVar.e());
        eVar.b(f13369d, yfVar.b());
        eVar.b(f13370e, yfVar.d());
        eVar.b(f13371f, yfVar.a());
    }
}
