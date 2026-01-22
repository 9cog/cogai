package r3;

import e5.c;
/* loaded from: classes.dex */
final class b6 implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final b6 f14219a = new b6();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f14220b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f14221c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f14222d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f14223e;

    /* renamed from: f  reason: collision with root package name */
    private static final e5.c f14224f;

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f14225g;

    /* renamed from: h  reason: collision with root package name */
    private static final e5.c f14226h;

    /* renamed from: i  reason: collision with root package name */
    private static final e5.c f14227i;

    /* renamed from: j  reason: collision with root package name */
    private static final e5.c f14228j;

    /* renamed from: k  reason: collision with root package name */
    private static final e5.c f14229k;

    /* renamed from: l  reason: collision with root package name */
    private static final e5.c f14230l;

    /* renamed from: m  reason: collision with root package name */
    private static final e5.c f14231m;

    /* renamed from: n  reason: collision with root package name */
    private static final e5.c f14232n;

    /* renamed from: o  reason: collision with root package name */
    private static final e5.c f14233o;

    static {
        c.b a10 = e5.c.a("appId");
        f fVar = new f();
        fVar.a(1);
        f14220b = a10.b(fVar.b()).a();
        c.b a11 = e5.c.a("appVersion");
        f fVar2 = new f();
        fVar2.a(2);
        f14221c = a11.b(fVar2.b()).a();
        c.b a12 = e5.c.a("firebaseProjectId");
        f fVar3 = new f();
        fVar3.a(3);
        f14222d = a12.b(fVar3.b()).a();
        c.b a13 = e5.c.a("mlSdkVersion");
        f fVar4 = new f();
        fVar4.a(4);
        f14223e = a13.b(fVar4.b()).a();
        c.b a14 = e5.c.a("tfliteSchemaVersion");
        f fVar5 = new f();
        fVar5.a(5);
        f14224f = a14.b(fVar5.b()).a();
        c.b a15 = e5.c.a("gcmSenderId");
        f fVar6 = new f();
        fVar6.a(6);
        f14225g = a15.b(fVar6.b()).a();
        c.b a16 = e5.c.a("apiKey");
        f fVar7 = new f();
        fVar7.a(7);
        f14226h = a16.b(fVar7.b()).a();
        c.b a17 = e5.c.a("languages");
        f fVar8 = new f();
        fVar8.a(8);
        f14227i = a17.b(fVar8.b()).a();
        c.b a18 = e5.c.a("mlSdkInstanceId");
        f fVar9 = new f();
        fVar9.a(9);
        f14228j = a18.b(fVar9.b()).a();
        c.b a19 = e5.c.a("isClearcutClient");
        f fVar10 = new f();
        fVar10.a(10);
        f14229k = a19.b(fVar10.b()).a();
        c.b a20 = e5.c.a("isStandaloneMlkit");
        f fVar11 = new f();
        fVar11.a(11);
        f14230l = a20.b(fVar11.b()).a();
        c.b a21 = e5.c.a("isJsonLogging");
        f fVar12 = new f();
        fVar12.a(12);
        f14231m = a21.b(fVar12.b()).a();
        c.b a22 = e5.c.a("buildLevel");
        f fVar13 = new f();
        fVar13.a(13);
        f14232n = a22.b(fVar13.b()).a();
        c.b a23 = e5.c.a("optionalModuleVersion");
        f fVar14 = new f();
        fVar14.a(14);
        f14233o = a23.b(fVar14.b()).a();
    }

    private b6() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        ma maVar = (ma) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f14220b, maVar.g());
        eVar.b(f14221c, maVar.h());
        eVar.b(f14222d, null);
        eVar.b(f14223e, maVar.j());
        eVar.b(f14224f, maVar.k());
        eVar.b(f14225g, null);
        eVar.b(f14226h, null);
        eVar.b(f14227i, maVar.a());
        eVar.b(f14228j, maVar.i());
        eVar.b(f14229k, maVar.b());
        eVar.b(f14230l, maVar.d());
        eVar.b(f14231m, maVar.c());
        eVar.b(f14232n, maVar.e());
        eVar.b(f14233o, maVar.f());
    }
}
