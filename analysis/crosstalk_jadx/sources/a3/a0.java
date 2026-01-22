package a3;
/* loaded from: classes.dex */
final class a0 implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ v3.l f39e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ c0 f40f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(c0 c0Var, v3.l lVar) {
        this.f40f = c0Var;
        this.f39e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0.I1(this.f40f, this.f39e);
    }
}
