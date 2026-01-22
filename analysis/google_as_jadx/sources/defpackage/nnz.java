package defpackage;
/* compiled from: PG */
/* renamed from: nnz  reason: default package */
/* loaded from: classes.dex */
final class nnz implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ noa b;

    public nnz(noa noaVar, int i) {
        this.a = i;
        this.b = noaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = obq.a;
            ntx ntxVar = this.b.p;
            int i2 = this.a;
            hgz.ab(true, "numMessages must be > 0");
            if (ntxVar.b()) {
                return;
            }
            ntxVar.e += i2;
            ntxVar.a();
        } catch (Throwable th) {
            this.b.n(th);
        }
    }
}
