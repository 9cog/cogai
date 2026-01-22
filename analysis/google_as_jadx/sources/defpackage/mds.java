package defpackage;
/* compiled from: PG */
/* renamed from: mds  reason: default package */
/* loaded from: classes.dex */
abstract class mds extends mdp {
    protected final nim c;
    protected final obe d;

    /* JADX INFO: Access modifiers changed from: protected */
    public mds(mei meiVar, nim nimVar, obe obeVar) {
        super(meiVar);
        this.c = nimVar;
        this.d = obeVar;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* bridge */ /* synthetic */ mdl b(Throwable th) {
        return b(th);
    }

    @Override // defpackage.mdp
    public final mdp f(Throwable th) {
        this.d.c(th);
        this.c.d();
        return super.b(th);
    }
}
