package defpackage;
/* compiled from: PG */
/* renamed from: eqq  reason: default package */
/* loaded from: classes.dex */
final class eqq implements brk {
    private final lhz a;
    private final bqk b;

    public eqq(dyt[] dytVarArr, bqk bqkVar) {
        this.a = lhz.H(dytVarArr);
        this.b = bqkVar;
    }

    @Override // defpackage.bre
    public final /* bridge */ /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        if (this.a.contains(dytVar)) {
            dyw b = bqqVar.b(dytVar);
            bqk bqkVar = this.b;
            bqqVar.a().d();
            bqkVar.a(b);
        }
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
