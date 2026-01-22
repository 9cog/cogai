package q3;
/* loaded from: classes.dex */
final class i1 extends y {

    /* renamed from: g  reason: collision with root package name */
    private final k1 f13142g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i1(k1 k1Var, int i10) {
        super(k1Var.size(), i10);
        this.f13142g = k1Var;
    }

    @Override // q3.y
    protected final Object b(int i10) {
        return this.f13142g.get(i10);
    }
}
