package n8;
/* loaded from: classes.dex */
public final class h {
    public static final void a(q7.g gVar, Throwable th) {
        for (i8.h0 h0Var : g.a()) {
            try {
                h0Var.p(gVar, th);
            } catch (Throwable th2) {
                g.b(i8.i0.b(th, th2));
            }
        }
        try {
            o7.b.a(th, new i(gVar));
        } catch (Throwable unused) {
        }
        g.b(th);
    }
}
