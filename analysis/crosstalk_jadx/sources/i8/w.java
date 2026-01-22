package i8;
/* loaded from: classes.dex */
public final class w {
    public static final <T> u<T> a(q1 q1Var) {
        return new v(q1Var);
    }

    public static /* synthetic */ u b(q1 q1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            q1Var = null;
        }
        return a(q1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean c(u<T> uVar, Object obj) {
        Throwable b10 = o7.k.b(obj);
        return b10 == null ? uVar.D(obj) : uVar.B(b10);
    }
}
