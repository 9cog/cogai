package w3;
/* loaded from: classes.dex */
final class y implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ l f15881e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ z f15882f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(z zVar, l lVar) {
        this.f15882f = zVar;
        this.f15881e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        f fVar;
        f fVar2;
        obj = this.f15882f.f15884b;
        synchronized (obj) {
            z zVar = this.f15882f;
            fVar = zVar.f15885c;
            if (fVar != null) {
                fVar2 = zVar.f15885c;
                fVar2.a(this.f15881e);
            }
        }
    }
}
