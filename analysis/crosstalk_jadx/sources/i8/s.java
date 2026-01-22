package i8;
/* loaded from: classes.dex */
public final class s extends s1 implements r {

    /* renamed from: i  reason: collision with root package name */
    public final t f9759i;

    public s(t tVar) {
        this.f9759i = tVar;
    }

    @Override // i8.r
    public q1 getParent() {
        return v();
    }

    @Override // i8.r
    public boolean i(Throwable th) {
        return v().M(th);
    }

    @Override // y7.l
    public /* bridge */ /* synthetic */ o7.r invoke(Throwable th) {
        u(th);
        return o7.r.f12379a;
    }

    @Override // i8.b0
    public void u(Throwable th) {
        this.f9759i.c(v());
    }
}
