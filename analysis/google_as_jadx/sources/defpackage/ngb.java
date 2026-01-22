package defpackage;
/* compiled from: PG */
/* renamed from: ngb  reason: default package */
/* loaded from: classes.dex */
public final class ngb extends nfx {
    private final nfx a;
    private final nga b;

    public ngb(nfx nfxVar, nga ngaVar) {
        this.a = nfxVar;
        a.x(ngaVar, "interceptor");
        this.b = ngaVar;
    }

    @Override // defpackage.nfx
    public final nfz a(njc njcVar, nfw nfwVar) {
        return this.b.a(njcVar, nfwVar, this.a);
    }

    @Override // defpackage.nfx
    public final String b() {
        return this.a.b();
    }
}
