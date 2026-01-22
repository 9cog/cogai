package i8;
/* loaded from: classes.dex */
final class y0 extends j {

    /* renamed from: e  reason: collision with root package name */
    private final x0 f9787e;

    public y0(x0 x0Var) {
        this.f9787e = x0Var;
    }

    @Override // i8.k
    public void g(Throwable th) {
        this.f9787e.dispose();
    }

    @Override // y7.l
    public /* bridge */ /* synthetic */ o7.r invoke(Throwable th) {
        g(th);
        return o7.r.f12379a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f9787e + ']';
    }
}
