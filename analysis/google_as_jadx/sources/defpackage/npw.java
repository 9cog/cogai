package defpackage;
/* compiled from: PG */
/* renamed from: npw  reason: default package */
/* loaded from: classes.dex */
final class npw implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public npw(npy npyVar, nkf nkfVar, niy niyVar, int i) {
        this.d = i;
        this.a = nkfVar;
        this.b = niyVar;
        this.c = npyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d != 0) {
            Object obj = this.a;
            ((npz) this.c).b.e((ogl) this.b, (niy) obj);
            return;
        }
        Object obj2 = this.b;
        ((npy) this.c).c.ad((nkf) this.a, (niy) obj2);
    }

    public npw(npz npzVar, ogl oglVar, niy niyVar, int i) {
        this.d = i;
        this.b = oglVar;
        this.a = niyVar;
        this.c = npzVar;
    }
}
