package q3;

import e5.c;
/* loaded from: classes.dex */
final class ma implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final ma f13318a = new ma();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f13319b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f13320c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f13321d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f13322e;

    /* renamed from: f  reason: collision with root package name */
    private static final e5.c f13323f;

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f13324g;

    static {
        c.b a10 = e5.c.a("appName");
        n2 n2Var = new n2();
        n2Var.a(1);
        f13319b = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("sessionId");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f13320c = a11.b(n2Var2.b()).a();
        c.b a12 = e5.c.a("startZoomLevel");
        n2 n2Var3 = new n2();
        n2Var3.a(3);
        f13321d = a12.b(n2Var3.b()).a();
        c.b a13 = e5.c.a("endZoomLevel");
        n2 n2Var4 = new n2();
        n2Var4.a(4);
        f13322e = a13.b(n2Var4.b()).a();
        c.b a14 = e5.c.a("durationMs");
        n2 n2Var5 = new n2();
        n2Var5.a(5);
        f13323f = a14.b(n2Var5.b()).a();
        c.b a15 = e5.c.a("predictedArea");
        n2 n2Var6 = new n2();
        n2Var6.a(6);
        f13324g = a15.b(n2Var6.b()).a();
    }

    private ma() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        zf zfVar = (zf) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f13319b, zfVar.e());
        eVar.b(f13320c, zfVar.f());
        eVar.b(f13321d, zfVar.c());
        eVar.b(f13322e, zfVar.b());
        eVar.b(f13323f, zfVar.d());
        eVar.b(f13324g, zfVar.a());
    }
}
