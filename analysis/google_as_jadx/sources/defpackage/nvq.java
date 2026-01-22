package defpackage;
/* compiled from: PG */
/* renamed from: nvq  reason: default package */
/* loaded from: classes.dex */
final class nvq implements Runnable {
    final nvp a;
    final /* synthetic */ nvy b;

    public nvq(nvy nvyVar, nvp nvpVar) {
        this.b = nvyVar;
        this.a = nvpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nvy nvyVar = this.b;
        nvw p = nvyVar.p(nvyVar.q.e, false);
        if (p == null) {
            return;
        }
        nvy nvyVar2 = this.b;
        nvyVar2.f.execute(new nvt(this, p, 1));
    }
}
