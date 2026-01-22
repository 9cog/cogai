package i8;

import q7.e;
import q7.g;
/* loaded from: classes.dex */
public abstract class g0 extends q7.a implements q7.e {

    /* renamed from: f  reason: collision with root package name */
    public static final a f9722f = new a(null);

    /* loaded from: classes.dex */
    public static final class a extends q7.b<q7.e, g0> {

        /* renamed from: i8.g0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0138a extends kotlin.jvm.internal.l implements y7.l<g.b, g0> {

            /* renamed from: e  reason: collision with root package name */
            public static final C0138a f9723e = new C0138a();

            C0138a() {
                super(1);
            }

            @Override // y7.l
            /* renamed from: a */
            public final g0 invoke(g.b bVar) {
                if (bVar instanceof g0) {
                    return (g0) bVar;
                }
                return null;
            }
        }

        private a() {
            super(q7.e.f14061d, C0138a.f9723e);
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public g0() {
        super(q7.e.f14061d);
    }

    @Override // q7.e
    public final <T> q7.d<T> G(q7.d<? super T> dVar) {
        return new n8.j(this, dVar);
    }

    public abstract void P(q7.g gVar, Runnable runnable);

    public boolean Q(q7.g gVar) {
        return true;
    }

    public g0 R(int i10) {
        n8.p.a(i10);
        return new n8.o(this, i10);
    }

    @Override // q7.a, q7.g.b, q7.g
    public <E extends g.b> E b(g.c<E> cVar) {
        return (E) e.a.a(this, cVar);
    }

    @Override // q7.a, q7.g
    public q7.g i(g.c<?> cVar) {
        return e.a.b(this, cVar);
    }

    @Override // q7.e
    public final void r(q7.d<?> dVar) {
        kotlin.jvm.internal.k.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((n8.j) dVar).q();
    }

    public String toString() {
        return n0.a(this) + '@' + n0.b(this);
    }
}
