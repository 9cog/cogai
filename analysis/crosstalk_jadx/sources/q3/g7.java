package q3;

import e5.c;
/* loaded from: classes.dex */
final class g7 implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final g7 f13082a = new g7();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f13083b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f13084c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f13085d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f13086e;

    static {
        c.b a10 = e5.c.a("imageFormat");
        n2 n2Var = new n2();
        n2Var.a(1);
        f13083b = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("originalImageSize");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f13084c = a11.b(n2Var2.b()).a();
        c.b a12 = e5.c.a("compressedImageSize");
        n2 n2Var3 = new n2();
        n2Var3.a(3);
        f13085d = a12.b(n2Var3.b()).a();
        c.b a13 = e5.c.a("isOdmlImage");
        n2 n2Var4 = new n2();
        n2Var4.a(4);
        f13086e = a13.b(n2Var4.b()).a();
    }

    private g7() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        lc lcVar = (lc) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f13083b, lcVar.a());
        eVar.b(f13084c, lcVar.b());
        eVar.b(f13085d, null);
        eVar.b(f13086e, null);
    }
}
