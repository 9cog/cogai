package defpackage;
/* compiled from: PG */
/* renamed from: nqz  reason: default package */
/* loaded from: classes.dex */
class nqz extends njj {
    public final njj a;

    public nqz(njj njjVar) {
        this.a = njjVar;
    }

    @Override // defpackage.njj
    public final String a() {
        return this.a.a();
    }

    @Override // defpackage.njj
    public void b() {
        throw null;
    }

    @Override // defpackage.njj
    public final void d() {
        this.a.d();
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", this.a);
        return aA.toString();
    }
}
