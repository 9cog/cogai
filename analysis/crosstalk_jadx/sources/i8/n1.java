package i8;
/* loaded from: classes.dex */
final class n1 extends j {

    /* renamed from: e  reason: collision with root package name */
    private final y7.l<Throwable, o7.r> f9743e;

    /* JADX WARN: Multi-variable type inference failed */
    public n1(y7.l<? super Throwable, o7.r> lVar) {
        this.f9743e = lVar;
    }

    @Override // i8.k
    public void g(Throwable th) {
        this.f9743e.invoke(th);
    }

    @Override // y7.l
    public /* bridge */ /* synthetic */ o7.r invoke(Throwable th) {
        g(th);
        return o7.r.f12379a;
    }

    public String toString() {
        return "InvokeOnCancel[" + n0.a(this.f9743e) + '@' + n0.b(this) + ']';
    }
}
