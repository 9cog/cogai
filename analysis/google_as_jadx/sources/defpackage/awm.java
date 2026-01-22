package defpackage;
/* compiled from: PG */
/* renamed from: awm  reason: default package */
/* loaded from: classes.dex */
public final class awm implements awi {
    public final agp a;
    public final agz b;
    private final agz c;

    public awm(agp agpVar) {
        this.a = agpVar;
        new awj(agpVar);
        this.c = new awk(agpVar);
        this.b = new awl(agpVar);
    }

    @Override // defpackage.awi
    public final void a(String str) {
        this.a.o();
        akg d = this.c.d();
        d.g(1, str);
        try {
            this.a.p();
            d.a();
            this.a.s();
            this.a.q();
        } finally {
            this.c.f(d);
        }
    }
}
