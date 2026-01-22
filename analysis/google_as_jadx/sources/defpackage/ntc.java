package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ntc  reason: default package */
/* loaded from: classes.dex */
public final class ntc extends npz {
    final ngt c;
    final njc d;
    final nfw e;
    final /* synthetic */ ntd f;
    private final long g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ntc(ntd ntdVar, ngt ngtVar, njc njcVar, nfw nfwVar) {
        super(r3.e(nfwVar), r3.j, nfwVar.b);
        this.f = ntdVar;
        ntg ntgVar = ntdVar.c;
        this.c = ngtVar;
        this.d = njcVar;
        this.e = nfwVar;
        this.g = System.nanoTime();
    }

    @Override // defpackage.npz
    protected final void f() {
        this.f.c.m.execute(new nsn(this, 6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j() {
        npq npqVar;
        ngt a = this.c.a();
        try {
            nfz c = this.f.c(this.d, this.e.d(ngc.a, Long.valueOf(System.nanoTime() - this.g)));
            synchronized (this) {
                if (this.b != null) {
                    npqVar = null;
                } else {
                    super.i(c);
                    npqVar = new npq(this, this.a);
                }
            }
            if (npqVar == null) {
                ntd ntdVar = this.f;
                ntdVar.c.m.execute(new nsn(this, 6));
                return;
            }
            ntd ntdVar2 = this.f;
            ntdVar2.c.e(this.e).execute(new nsy(this, (Runnable) npqVar, 3));
        } finally {
            this.c.f(a);
        }
    }
}
