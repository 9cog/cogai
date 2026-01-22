package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nqt  reason: default package */
/* loaded from: classes.dex */
public final class nqt implements npe {
    final nkf a;
    private final npc b;

    public nqt(nkf nkfVar, npc npcVar) {
        hgz.ab(!nkfVar.h(), "error must not be OK");
        this.a = nkfVar;
        this.b = npcVar;
    }

    @Override // defpackage.npe
    public final npb b(njc njcVar, niy niyVar, nfw nfwVar, ngc[] ngcVarArr) {
        return new nqs(this.a, this.b, ngcVarArr);
    }

    @Override // defpackage.nht
    public final nho c() {
        throw new UnsupportedOperationException("Not a real transport");
    }
}
