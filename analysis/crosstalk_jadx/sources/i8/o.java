package i8;
/* loaded from: classes.dex */
public final class o {
    public static final void a(l<?> lVar, x0 x0Var) {
        lVar.j(new y0(x0Var));
    }

    public static final <T> m<T> b(q7.d<? super T> dVar) {
        if (dVar instanceof n8.j) {
            m<T> m10 = ((n8.j) dVar).m();
            if (m10 != null) {
                if (!m10.J()) {
                    m10 = null;
                }
                if (m10 != null) {
                    return m10;
                }
            }
            return new m<>(dVar, 2);
        }
        return new m<>(dVar, 1);
    }
}
