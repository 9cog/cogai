package defpackage;
/* compiled from: PG */
/* renamed from: nyn  reason: default package */
/* loaded from: classes.dex */
public final class nyn extends nnx {
    public static final oyj d = new oyj();
    public final njc e;
    public final String f;
    public final nxr g;
    public final String h;
    public final boolean i;
    public final nrk j;
    private final nfs k;
    private final pac l;

    public nyn(njc njcVar, niy niyVar, nye nyeVar, nyu nyuVar, nzf nzfVar, Object obj, int i, int i2, String str, String str2, nxr nxrVar, nxx nxxVar, nfw nfwVar) {
        super(nxrVar, nxxVar, niyVar, nfwVar);
        this.l = new pac(this, null);
        this.i = false;
        this.g = nxrVar;
        this.e = njcVar;
        this.h = str;
        this.f = str2;
        this.k = nyuVar.o;
        String str3 = njcVar.b;
        this.j = new nrk(this, i, nxrVar, obj, nyeVar, nzfVar, nyuVar, i2);
    }

    @Override // defpackage.npb
    public final nfs a() {
        return this.k;
    }

    @Override // defpackage.nnx, defpackage.nob
    protected final /* synthetic */ noa p() {
        return this.j;
    }

    @Override // defpackage.nnx
    protected final /* synthetic */ noa r() {
        return this.j;
    }

    @Override // defpackage.nnx
    protected final /* synthetic */ pac t() {
        return this.l;
    }

    public final njb u() {
        return this.e.a;
    }
}
