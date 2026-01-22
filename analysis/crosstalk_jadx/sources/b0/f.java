package b0;

import androidx.concurrent.futures.c;
import b0.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final n.a<?, ?> f5464a = new b();

    /* JADX INFO: Add missing generic type declarations: [I, O] */
    /* loaded from: classes.dex */
    class a<I, O> implements b0.a<I, O> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n.a f5465a;

        a(n.a aVar) {
            this.f5465a = aVar;
        }

        @Override // b0.a
        public b5.a<O> apply(I i10) {
            return f.h(this.f5465a.apply(i10));
        }
    }

    /* loaded from: classes.dex */
    class b implements n.a<Object, Object> {
        b() {
        }

        @Override // n.a
        public Object apply(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [I] */
    /* loaded from: classes.dex */
    public class c<I> implements b0.c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f5466a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n.a f5467b;

        c(c.a aVar, n.a aVar2) {
            this.f5466a = aVar;
            this.f5467b = aVar2;
        }

        @Override // b0.c
        public void a(I i10) {
            try {
                this.f5466a.c(this.f5467b.apply(i10));
            } catch (Throwable th) {
                this.f5466a.f(th);
            }
        }

        @Override // b0.c
        public void b(Throwable th) {
            this.f5466a.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b5.a f5468e;

        d(b5.a aVar) {
            this.f5468e = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5468e.cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e<V> implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final Future<V> f5469e;

        /* renamed from: f  reason: collision with root package name */
        final b0.c<? super V> f5470f;

        e(Future<V> future, b0.c<? super V> cVar) {
            this.f5469e = future;
            this.f5470f = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5470f.a(f.d(this.f5469e));
            } catch (Error e10) {
                e = e10;
                this.f5470f.b(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f5470f.b(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null) {
                    this.f5470f.b(e12);
                } else {
                    this.f5470f.b(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.f5470f;
        }
    }

    public static <V> void b(b5.a<V> aVar, b0.c<? super V> cVar, Executor executor) {
        w0.h.k(cVar);
        aVar.g(new e(aVar, cVar), executor);
    }

    public static <V> b5.a<List<V>> c(Collection<? extends b5.a<? extends V>> collection) {
        return new h(new ArrayList(collection), true, a0.a.a());
    }

    public static <V> V d(Future<V> future) {
        boolean isDone = future.isDone();
        w0.h.n(isDone, "Future was expected to be done, " + future);
        return (V) e(future);
    }

    public static <V> V e(Future<V> future) {
        V v9;
        boolean z9 = false;
        while (true) {
            try {
                v9 = future.get();
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
        return v9;
    }

    public static <V> b5.a<V> f(Throwable th) {
        return new g.a(th);
    }

    public static <V> ScheduledFuture<V> g(Throwable th) {
        return new g.b(th);
    }

    public static <V> b5.a<V> h(V v9) {
        return v9 == null ? g.i() : new g.c(v9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object i(b5.a aVar, c.a aVar2) {
        m(false, aVar, f5464a, aVar2, a0.a.a());
        return "nonCancellationPropagating[" + aVar + "]";
    }

    public static <V> b5.a<V> j(final b5.a<V> aVar) {
        w0.h.k(aVar);
        return aVar.isDone() ? aVar : androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: b0.e
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar2) {
                Object i10;
                i10 = f.i(b5.a.this, aVar2);
                return i10;
            }
        });
    }

    public static <V> void k(b5.a<V> aVar, c.a<V> aVar2) {
        l(aVar, f5464a, aVar2, a0.a.a());
    }

    public static <I, O> void l(b5.a<I> aVar, n.a<? super I, ? extends O> aVar2, c.a<O> aVar3, Executor executor) {
        m(true, aVar, aVar2, aVar3, executor);
    }

    private static <I, O> void m(boolean z9, b5.a<I> aVar, n.a<? super I, ? extends O> aVar2, c.a<O> aVar3, Executor executor) {
        w0.h.k(aVar);
        w0.h.k(aVar2);
        w0.h.k(aVar3);
        w0.h.k(executor);
        b(aVar, new c(aVar3, aVar2), executor);
        if (z9) {
            aVar3.a(new d(aVar), a0.a.a());
        }
    }

    public static <V> b5.a<List<V>> n(Collection<? extends b5.a<? extends V>> collection) {
        return new h(new ArrayList(collection), false, a0.a.a());
    }

    public static <I, O> b5.a<O> o(b5.a<I> aVar, n.a<? super I, ? extends O> aVar2, Executor executor) {
        w0.h.k(aVar2);
        return p(aVar, new a(aVar2), executor);
    }

    public static <I, O> b5.a<O> p(b5.a<I> aVar, b0.a<? super I, ? extends O> aVar2, Executor executor) {
        b0.b bVar = new b0.b(aVar2, aVar);
        aVar.g(bVar, executor);
        return bVar;
    }
}
