package b0;

import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class d<V> implements b5.a<V> {

    /* renamed from: e  reason: collision with root package name */
    private final b5.a<V> f5460e;

    /* renamed from: f  reason: collision with root package name */
    c.a<V> f5461f;

    /* loaded from: classes.dex */
    class a implements c.InterfaceC0024c<V> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0024c
        public Object a(c.a<V> aVar) {
            w0.h.n(d.this.f5461f == null, "The result can only set once!");
            d.this.f5461f = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d() {
        this.f5460e = androidx.concurrent.futures.c.a(new a());
    }

    d(b5.a<V> aVar) {
        this.f5460e = (b5.a) w0.h.k(aVar);
    }

    public static <V> d<V> a(b5.a<V> aVar) {
        return aVar instanceof d ? (d) aVar : new d<>(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(V v9) {
        c.a<V> aVar = this.f5461f;
        if (aVar != null) {
            return aVar.c(v9);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(Throwable th) {
        c.a<V> aVar = this.f5461f;
        if (aVar != null) {
            return aVar.f(th);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        return this.f5460e.cancel(z9);
    }

    public final <T> d<T> d(n.a<? super V, T> aVar, Executor executor) {
        return (d) f.o(this, aVar, executor);
    }

    public final <T> d<T> e(b0.a<? super V, T> aVar, Executor executor) {
        return (d) f.p(this, aVar, executor);
    }

    @Override // b5.a
    public void g(Runnable runnable, Executor executor) {
        this.f5460e.g(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f5460e.get();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return this.f5460e.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f5460e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f5460e.isDone();
    }
}
