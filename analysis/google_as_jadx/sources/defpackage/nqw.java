package defpackage;
/* compiled from: PG */
/* renamed from: nqw  reason: default package */
/* loaded from: classes.dex */
abstract class nqw implements npd {
    @Override // defpackage.npd
    public void a(nkf nkfVar, npc npcVar, niy niyVar) {
        throw null;
    }

    protected abstract npd b();

    @Override // defpackage.npd
    public final void c(niy niyVar) {
        b().c(niyVar);
    }

    @Override // defpackage.nxu
    public final void d(nxt nxtVar) {
        b().d(nxtVar);
    }

    @Override // defpackage.nxu
    public final void e() {
        b().e();
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", b());
        return aA.toString();
    }
}
