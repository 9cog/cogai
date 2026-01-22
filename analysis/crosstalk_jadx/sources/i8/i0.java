package i8;
/* loaded from: classes.dex */
public final class i0 {
    public static final void a(q7.g gVar, Throwable th) {
        try {
            h0 h0Var = (h0) gVar.b(h0.f9726a);
            if (h0Var != null) {
                h0Var.p(gVar, th);
            } else {
                n8.h.a(gVar, th);
            }
        } catch (Throwable th2) {
            n8.h.a(gVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        o7.b.a(runtimeException, th);
        return runtimeException;
    }
}
