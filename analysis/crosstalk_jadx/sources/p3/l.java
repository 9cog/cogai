package p3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l extends f {

    /* renamed from: g  reason: collision with root package name */
    private final n f12539g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(n nVar, int i10) {
        super(nVar.size(), i10);
        this.f12539g = nVar;
    }

    @Override // p3.f
    protected final Object b(int i10) {
        return this.f12539g.get(i10);
    }
}
