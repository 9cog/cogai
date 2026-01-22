package w3;
/* loaded from: classes.dex */
final class u implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ l f15872e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ v f15873f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(v vVar, l lVar) {
        this.f15873f = vVar;
        this.f15872e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var;
        l0 l0Var2;
        l0 l0Var3;
        c cVar;
        l0 l0Var4;
        l0 l0Var5;
        if (this.f15872e.k()) {
            l0Var5 = this.f15873f.f15876c;
            l0Var5.q();
            return;
        }
        try {
            cVar = this.f15873f.f15875b;
            Object a10 = cVar.a(this.f15872e);
            l0Var4 = this.f15873f.f15876c;
            l0Var4.p(a10);
        } catch (j e10) {
            if (e10.getCause() instanceof Exception) {
                l0Var3 = this.f15873f.f15876c;
                l0Var3.o((Exception) e10.getCause());
                return;
            }
            l0Var2 = this.f15873f.f15876c;
            l0Var2.o(e10);
        } catch (Exception e11) {
            l0Var = this.f15873f.f15876c;
            l0Var.o(e11);
        }
    }
}
