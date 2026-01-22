package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nnt  reason: default package */
/* loaded from: classes.dex */
public final class nnt {
    public final nnq a;
    public final nns b;
    public final niy c;
    public final njc d;
    public volatile String e;
    final /* synthetic */ nnv f;
    private final nfw g;

    public nnt(nnv nnvVar, njc njcVar, niy niyVar, nfw nfwVar, String str, nxr nxrVar) {
        this.f = nnvVar;
        a.x(njcVar, "method");
        this.d = njcVar;
        a.x(niyVar, "headers");
        this.c = niyVar;
        a.x(nfwVar, "callOptions");
        this.g = nfwVar;
        this.e = str;
        this.a = new nnq(this, nfwVar, nxrVar);
        this.b = new nns(this, njcVar);
    }

    public final void a() {
        synchronized (this.f) {
            boolean remove = this.f.j.remove(this);
            if (nrh.h(this.g)) {
                this.f.m.c(this, false);
            }
            if (this.f.j.isEmpty() && remove) {
                nnv nnvVar = this.f;
                if (nnvVar.i) {
                    nnvVar.h();
                }
            }
        }
    }
}
