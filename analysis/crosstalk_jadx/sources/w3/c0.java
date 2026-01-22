package w3;
/* loaded from: classes.dex */
final class c0 implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ l f15845e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ d0 f15846f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0(d0 d0Var, l lVar) {
        this.f15846f = d0Var;
        this.f15845e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        h hVar;
        h hVar2;
        obj = this.f15846f.f15848b;
        synchronized (obj) {
            d0 d0Var = this.f15846f;
            hVar = d0Var.f15849c;
            if (hVar != null) {
                hVar2 = d0Var.f15849c;
                hVar2.a(this.f15845e.j());
            }
        }
    }
}
