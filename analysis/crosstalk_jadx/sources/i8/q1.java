package i8;

import java.util.concurrent.CancellationException;
import q7.g;
/* loaded from: classes.dex */
public interface q1 extends g.b {

    /* renamed from: b  reason: collision with root package name */
    public static final b f9756b = b.f9757e;

    /* loaded from: classes.dex */
    public static final class a {
        public static /* synthetic */ void a(q1 q1Var, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            q1Var.K(cancellationException);
        }

        public static <R> R b(q1 q1Var, R r9, y7.p<? super R, ? super g.b, ? extends R> pVar) {
            return (R) g.b.a.a(q1Var, r9, pVar);
        }

        public static <E extends g.b> E c(q1 q1Var, g.c<E> cVar) {
            return (E) g.b.a.b(q1Var, cVar);
        }

        public static /* synthetic */ x0 d(q1 q1Var, boolean z9, boolean z10, y7.l lVar, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    z9 = false;
                }
                if ((i10 & 2) != 0) {
                    z10 = true;
                }
                return q1Var.I(z9, z10, lVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }

        public static q7.g e(q1 q1Var, g.c<?> cVar) {
            return g.b.a.c(q1Var, cVar);
        }

        public static q7.g f(q1 q1Var, q7.g gVar) {
            return g.b.a.d(q1Var, gVar);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements g.c<q1> {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ b f9757e = new b();

        private b() {
        }
    }

    r F(t tVar);

    x0 I(boolean z9, boolean z10, y7.l<? super Throwable, o7.r> lVar);

    void K(CancellationException cancellationException);

    boolean a();

    q1 getParent();

    x0 h(y7.l<? super Throwable, o7.r> lVar);

    CancellationException n();

    boolean start();
}
