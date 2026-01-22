package defpackage;
/* compiled from: PG */
/* renamed from: obc  reason: default package */
/* loaded from: classes.dex */
final class obc extends nxl {
    final /* synthetic */ obd a;
    private final njv b;
    private final oba c;
    private boolean d;
    private boolean e;
    private Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public obc(obd obdVar, oba obaVar, njv njvVar) {
        super(null, null);
        this.a = obdVar;
        this.d = true;
        this.b = njvVar;
        this.c = obaVar;
    }

    @Override // defpackage.nxl
    public final void b() {
        this.c.b = true;
    }

    @Override // defpackage.nxl
    public final void d() {
        if (this.d) {
            Object obj = this.f;
            if (obj == null) {
                this.b.a(nkf.j.f("Half-closed without a request"), new niy());
                return;
            }
            obd obdVar = this.a;
            obdVar.a.a(obj, this.c);
            this.f = null;
            if (this.e) {
                f();
            }
        }
    }

    @Override // defpackage.nxl
    public final void e(Object obj) {
        if (this.f != null) {
            this.b.a(nkf.j.f("Too many requests"), new niy());
            this.d = false;
            return;
        }
        this.f = obj;
    }

    @Override // defpackage.nxl
    public final void f() {
        this.e = true;
    }

    @Override // defpackage.nxl
    public final void c() {
    }
}
