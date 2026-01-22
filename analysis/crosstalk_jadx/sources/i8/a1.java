package i8;
/* loaded from: classes.dex */
public abstract class a1 extends g0 {

    /* renamed from: g  reason: collision with root package name */
    private long f9701g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f9702h;

    /* renamed from: i  reason: collision with root package name */
    private p7.e<t0<?>> f9703i;

    public static /* synthetic */ void T(a1 a1Var, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        a1Var.S(z9);
    }

    private final long U(boolean z9) {
        return z9 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void Y(a1 a1Var, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        a1Var.X(z9);
    }

    public final void S(boolean z9) {
        long U = this.f9701g - U(z9);
        this.f9701g = U;
        if (U <= 0 && this.f9702h) {
            shutdown();
        }
    }

    public final void V(t0<?> t0Var) {
        p7.e<t0<?>> eVar = this.f9703i;
        if (eVar == null) {
            eVar = new p7.e<>();
            this.f9703i = eVar;
        }
        eVar.addLast(t0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long W() {
        p7.e<t0<?>> eVar = this.f9703i;
        return (eVar == null || eVar.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void X(boolean z9) {
        this.f9701g += U(z9);
        if (z9) {
            return;
        }
        this.f9702h = true;
    }

    public final boolean Z() {
        return this.f9701g >= U(true);
    }

    public final boolean a0() {
        p7.e<t0<?>> eVar = this.f9703i;
        if (eVar != null) {
            return eVar.isEmpty();
        }
        return true;
    }

    public long b0() {
        return !c0() ? Long.MAX_VALUE : 0L;
    }

    public final boolean c0() {
        t0<?> z9;
        p7.e<t0<?>> eVar = this.f9703i;
        if (eVar == null || (z9 = eVar.z()) == null) {
            return false;
        }
        z9.run();
        return true;
    }

    public boolean d0() {
        return false;
    }

    public void shutdown() {
    }
}
