package r3;
/* loaded from: classes.dex */
final class kc extends h6 {

    /* renamed from: g  reason: collision with root package name */
    private final mc f14497g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public kc(mc mcVar, int i10) {
        super(mcVar.size(), i10);
        this.f14497g = mcVar;
    }

    @Override // r3.h6
    protected final Object b(int i10) {
        return this.f14497g.get(i10);
    }
}
