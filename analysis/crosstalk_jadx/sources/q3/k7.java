package q3;

import e5.c;
/* loaded from: classes.dex */
final class k7 implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final k7 f13222a = new k7();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f13223b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f13224c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f13225d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f13226e;

    /* renamed from: f  reason: collision with root package name */
    private static final e5.c f13227f;

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f13228g;

    /* renamed from: h  reason: collision with root package name */
    private static final e5.c f13229h;

    /* renamed from: i  reason: collision with root package name */
    private static final e5.c f13230i;

    /* renamed from: j  reason: collision with root package name */
    private static final e5.c f13231j;

    /* renamed from: k  reason: collision with root package name */
    private static final e5.c f13232k;

    static {
        c.b a10 = e5.c.a("durationMs");
        n2 n2Var = new n2();
        n2Var.a(1);
        f13223b = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("errorCode");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f13224c = a11.b(n2Var2.b()).a();
        c.b a12 = e5.c.a("isColdCall");
        n2 n2Var3 = new n2();
        n2Var3.a(3);
        f13225d = a12.b(n2Var3.b()).a();
        c.b a13 = e5.c.a("autoManageModelOnBackground");
        n2 n2Var4 = new n2();
        n2Var4.a(4);
        f13226e = a13.b(n2Var4.b()).a();
        c.b a14 = e5.c.a("autoManageModelOnLowMemory");
        n2 n2Var5 = new n2();
        n2Var5.a(5);
        f13227f = a14.b(n2Var5.b()).a();
        c.b a15 = e5.c.a("isNnApiEnabled");
        n2 n2Var6 = new n2();
        n2Var6.a(6);
        f13228g = a15.b(n2Var6.b()).a();
        c.b a16 = e5.c.a("eventsCount");
        n2 n2Var7 = new n2();
        n2Var7.a(7);
        f13229h = a16.b(n2Var7.b()).a();
        c.b a17 = e5.c.a("otherErrors");
        n2 n2Var8 = new n2();
        n2Var8.a(8);
        f13230i = a17.b(n2Var8.b()).a();
        c.b a18 = e5.c.a("remoteConfigValueForAcceleration");
        n2 n2Var9 = new n2();
        n2Var9.a(9);
        f13231j = a18.b(n2Var9.b()).a();
        c.b a19 = e5.c.a("isAccelerated");
        n2 n2Var10 = new n2();
        n2Var10.a(10);
        f13232k = a19.b(n2Var10.b()).a();
    }

    private k7() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        rc rcVar = (rc) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f13223b, rcVar.e());
        eVar.b(f13224c, rcVar.a());
        eVar.b(f13225d, rcVar.d());
        eVar.b(f13226e, rcVar.b());
        eVar.b(f13227f, rcVar.c());
        eVar.b(f13228g, null);
        eVar.b(f13229h, null);
        eVar.b(f13230i, null);
        eVar.b(f13231j, null);
        eVar.b(f13232k, null);
    }
}
