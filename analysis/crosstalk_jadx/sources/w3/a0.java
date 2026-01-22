package w3;
/* loaded from: classes.dex */
final class a0 implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ l f15839e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ b0 f15840f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(b0 b0Var, l lVar) {
        this.f15840f = b0Var;
        this.f15839e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        g gVar;
        g gVar2;
        obj = this.f15840f.f15843b;
        synchronized (obj) {
            b0 b0Var = this.f15840f;
            gVar = b0Var.f15844c;
            if (gVar != null) {
                gVar2 = b0Var.f15844c;
                gVar2.d((Exception) b3.r.k(this.f15839e.i()));
            }
        }
    }
}
