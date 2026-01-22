package i8;
/* loaded from: classes.dex */
public final class l2 extends g0 {

    /* renamed from: g  reason: collision with root package name */
    public static final l2 f9734g = new l2();

    private l2() {
    }

    @Override // i8.g0
    public void P(q7.g gVar, Runnable runnable) {
        p2 p2Var = (p2) gVar.b(p2.f9753g);
        if (p2Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        p2Var.f9754f = true;
    }

    @Override // i8.g0
    public boolean Q(q7.g gVar) {
        return false;
    }

    @Override // i8.g0
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
