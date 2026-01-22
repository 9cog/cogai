package r3;

import e5.c;
/* loaded from: classes.dex */
final class o3 implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final o3 f14617a = new o3();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f14618b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f14619c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f14620d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f14621e;

    /* renamed from: f  reason: collision with root package name */
    private static final e5.c f14622f;

    /* renamed from: g  reason: collision with root package name */
    private static final e5.c f14623g;

    /* renamed from: h  reason: collision with root package name */
    private static final e5.c f14624h;

    static {
        c.b a10 = e5.c.a("durationMs");
        f fVar = new f();
        fVar.a(1);
        f14618b = a10.b(fVar.b()).a();
        c.b a11 = e5.c.a("imageSource");
        f fVar2 = new f();
        fVar2.a(2);
        f14619c = a11.b(fVar2.b()).a();
        c.b a12 = e5.c.a("imageFormat");
        f fVar3 = new f();
        fVar3.a(3);
        f14620d = a12.b(fVar3.b()).a();
        c.b a13 = e5.c.a("imageByteSize");
        f fVar4 = new f();
        fVar4.a(4);
        f14621e = a13.b(fVar4.b()).a();
        c.b a14 = e5.c.a("imageWidth");
        f fVar5 = new f();
        fVar5.a(5);
        f14622f = a14.b(fVar5.b()).a();
        c.b a15 = e5.c.a("imageHeight");
        f fVar6 = new f();
        fVar6.a(6);
        f14623g = a15.b(fVar6.b()).a();
        c.b a16 = e5.c.a("rotationDegrees");
        f fVar7 = new f();
        fVar7.a(7);
        f14624h = a16.b(fVar7.b()).a();
    }

    private o3() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        z7 z7Var = (z7) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f14618b, z7Var.g());
        eVar.b(f14619c, z7Var.b());
        eVar.b(f14620d, z7Var.a());
        eVar.b(f14621e, z7Var.c());
        eVar.b(f14622f, z7Var.e());
        eVar.b(f14623g, z7Var.d());
        eVar.b(f14624h, z7Var.f());
    }
}
