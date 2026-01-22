package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nrz  reason: default package */
/* loaded from: classes.dex */
public final class nrz extends nqx {
    public final noq a;
    private final npn b;

    public nrz(npn npnVar, noq noqVar) {
        this.b = npnVar;
        this.a = noqVar;
    }

    @Override // defpackage.nqx
    protected final npn a() {
        return this.b;
    }

    @Override // defpackage.nqx, defpackage.npe
    public final npb b(njc njcVar, niy niyVar, nfw nfwVar, ngc[] ngcVarArr) {
        return new nry(this, this.b.b(njcVar, niyVar, nfwVar, ngcVarArr));
    }
}
