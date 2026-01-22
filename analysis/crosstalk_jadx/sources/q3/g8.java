package q3;

import e5.c;
/* loaded from: classes.dex */
final class g8 implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final g8 f13087a = new g8();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f13088b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f13089c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f13090d;

    /* renamed from: e  reason: collision with root package name */
    private static final e5.c f13091e;

    /* renamed from: f  reason: collision with root package name */
    private static final e5.c f13092f;

    static {
        c.b a10 = e5.c.a("inferenceCommonLogEvent");
        n2 n2Var = new n2();
        n2Var.a(1);
        f13088b = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("options");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f13089c = a11.b(n2Var2.b()).a();
        c.b a12 = e5.c.a("detectedBarcodeFormats");
        n2 n2Var3 = new n2();
        n2Var3.a(3);
        f13090d = a12.b(n2Var3.b()).a();
        c.b a13 = e5.c.a("detectedBarcodeValueTypes");
        n2 n2Var4 = new n2();
        n2Var4.a(4);
        f13091e = a13.b(n2Var4.b()).a();
        c.b a14 = e5.c.a("imageInfo");
        n2 n2Var5 = new n2();
        n2Var5.a(5);
        f13092f = a14.b(n2Var5.b()).a();
    }

    private g8() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        td tdVar = (td) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f13088b, tdVar.d());
        eVar.b(f13089c, tdVar.e());
        eVar.b(f13090d, tdVar.a());
        eVar.b(f13091e, tdVar.b());
        eVar.b(f13092f, tdVar.c());
    }
}
