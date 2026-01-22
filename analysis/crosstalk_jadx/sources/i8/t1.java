package i8;
/* loaded from: classes.dex */
public class t1 extends x1 implements x {

    /* renamed from: g  reason: collision with root package name */
    private final boolean f9762g;

    public t1(q1 q1Var) {
        super(true);
        d0(q1Var);
        this.f9762g = F0();
    }

    private final boolean F0() {
        x1 v9;
        r Z = Z();
        s sVar = Z instanceof s ? (s) Z : null;
        if (sVar != null && (v9 = sVar.v()) != null) {
            while (!v9.W()) {
                r Z2 = v9.Z();
                s sVar2 = Z2 instanceof s ? (s) Z2 : null;
                if (sVar2 != null) {
                    v9 = sVar2.v();
                    if (v9 == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // i8.x1
    public boolean W() {
        return this.f9762g;
    }

    @Override // i8.x1
    public boolean X() {
        return true;
    }
}
