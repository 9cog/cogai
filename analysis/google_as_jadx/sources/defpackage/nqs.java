package defpackage;
/* compiled from: PG */
/* renamed from: nqs  reason: default package */
/* loaded from: classes.dex */
public final class nqs extends nuc {
    private boolean a;
    private final nkf b;
    private final npc d;
    private final ngc[] e;

    public nqs(nkf nkfVar, npc npcVar, ngc[] ngcVarArr) {
        hgz.ab(!nkfVar.h(), "error must not be OK");
        this.b = nkfVar;
        this.d = npcVar;
        this.e = ngcVarArr;
    }

    @Override // defpackage.nuc, defpackage.npb
    public final void b(nrp nrpVar) {
        nrpVar.b("error", this.b);
        nrpVar.b("progress", this.d);
    }

    @Override // defpackage.nuc, defpackage.npb
    public final void m(npd npdVar) {
        hgz.an(!this.a, "already started");
        this.a = true;
        int i = 0;
        while (true) {
            ngc[] ngcVarArr = this.e;
            if (i < ngcVarArr.length) {
                ngc ngcVar = ngcVarArr[i];
                i++;
            } else {
                npdVar.a(this.b, this.d, new niy());
                return;
            }
        }
    }

    public nqs(nkf nkfVar, ngc[] ngcVarArr) {
        this(nkfVar, npc.PROCESSED, ngcVarArr);
    }
}
