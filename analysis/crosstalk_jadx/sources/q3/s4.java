package q3;

import e5.c;
/* loaded from: classes.dex */
final class s4 implements e5.d {

    /* renamed from: a  reason: collision with root package name */
    static final s4 f13591a = new s4();

    /* renamed from: b  reason: collision with root package name */
    private static final e5.c f13592b;

    /* renamed from: c  reason: collision with root package name */
    private static final e5.c f13593c;

    /* renamed from: d  reason: collision with root package name */
    private static final e5.c f13594d;

    static {
        c.b a10 = e5.c.a("logEventKey");
        n2 n2Var = new n2();
        n2Var.a(1);
        f13592b = a10.b(n2Var.b()).a();
        c.b a11 = e5.c.a("eventCount");
        n2 n2Var2 = new n2();
        n2Var2.a(2);
        f13593c = a11.b(n2Var2.b()).a();
        c.b a12 = e5.c.a("inferenceDurationStats");
        n2 n2Var3 = new n2();
        n2Var3.a(3);
        f13594d = a12.b(n2Var3.b()).a();
    }

    private s4() {
    }

    @Override // e5.d
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        i3 i3Var = (i3) obj;
        e5.e eVar = (e5.e) obj2;
        eVar.b(f13592b, i3Var.a());
        eVar.b(f13593c, i3Var.c());
        eVar.b(f13594d, i3Var.b());
    }
}
