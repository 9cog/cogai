package o3;
/* loaded from: classes.dex */
final class t0 extends r0 {

    /* renamed from: g  reason: collision with root package name */
    private final v0 f12319g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t0(v0 v0Var, int i10) {
        super(v0Var.size(), i10);
        this.f12319g = v0Var;
    }

    @Override // o3.r0
    protected final Object b(int i10) {
        return this.f12319g.get(i10);
    }
}
