package defpackage;
/* compiled from: PG */
/* renamed from: nqy  reason: default package */
/* loaded from: classes.dex */
class nqy extends nim {
    public final nim a;

    public nqy(nim nimVar) {
        this.a = nimVar;
    }

    @Override // defpackage.nfx
    public final nfz a(njc njcVar, nfw nfwVar) {
        return this.a.a(njcVar, nfwVar);
    }

    @Override // defpackage.nfx
    public final String b() {
        return this.a.b();
    }

    @Override // defpackage.nim
    public void d() {
        throw null;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", this.a);
        return aA.toString();
    }
}
