package i8;
/* loaded from: classes.dex */
public abstract class a2 extends g0 {
    public abstract a2 S();

    /* JADX INFO: Access modifiers changed from: protected */
    public final String T() {
        a2 a2Var;
        a2 c10 = w0.c();
        if (this == c10) {
            return "Dispatchers.Main";
        }
        try {
            a2Var = c10.S();
        } catch (UnsupportedOperationException unused) {
            a2Var = null;
        }
        if (this == a2Var) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // i8.g0
    public String toString() {
        String T = T();
        if (T == null) {
            return n0.a(this) + '@' + n0.b(this);
        }
        return T;
    }
}
