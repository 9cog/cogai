package x5;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f16361b = new AtomicInteger(0);

    /* renamed from: c  reason: collision with root package name */
    private final AtomicBoolean f16362c = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    protected final o f16360a = new o();

    public <T> w3.l<T> a(final Executor executor, final Callable<T> callable, final w3.a aVar) {
        b3.r.n(this.f16361b.get() > 0);
        if (aVar.a()) {
            return w3.o.b();
        }
        final w3.b bVar = new w3.b();
        final w3.m mVar = new w3.m(bVar.b());
        this.f16360a.a(new Executor() { // from class: x5.z
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Executor executor2 = executor;
                w3.a aVar2 = aVar;
                w3.b bVar2 = bVar;
                w3.m mVar2 = mVar;
                try {
                    executor2.execute(runnable);
                } catch (RuntimeException e10) {
                    if (aVar2.a()) {
                        bVar2.a();
                    } else {
                        mVar2.b(e10);
                    }
                    throw e10;
                }
            }
        }, new Runnable() { // from class: x5.a0
            @Override // java.lang.Runnable
            public final void run() {
                k.this.g(aVar, bVar, callable, mVar);
            }
        });
        return mVar.a();
    }

    public abstract void b();

    public void c() {
        this.f16361b.incrementAndGet();
    }

    protected abstract void d();

    public void e(Executor executor) {
        f(executor);
    }

    public w3.l<Void> f(Executor executor) {
        b3.r.n(this.f16361b.get() > 0);
        final w3.m mVar = new w3.m();
        this.f16360a.a(executor, new Runnable() { // from class: x5.y
            @Override // java.lang.Runnable
            public final void run() {
                k.this.h(mVar);
            }
        });
        return mVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(w3.a aVar, w3.b bVar, Callable callable, w3.m mVar) {
        try {
            if (aVar.a()) {
                bVar.a();
                return;
            }
            try {
                if (!this.f16362c.get()) {
                    b();
                    this.f16362c.set(true);
                }
                if (aVar.a()) {
                    bVar.a();
                    return;
                }
                Object call = callable.call();
                if (aVar.a()) {
                    bVar.a();
                } else {
                    mVar.c(call);
                }
            } catch (RuntimeException e10) {
                throw new t5.a("Internal error has occurred when executing ML Kit tasks", 13, e10);
            }
        } catch (Exception e11) {
            if (aVar.a()) {
                bVar.a();
            } else {
                mVar.b(e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(w3.m mVar) {
        int decrementAndGet = this.f16361b.decrementAndGet();
        b3.r.n(decrementAndGet >= 0);
        if (decrementAndGet == 0) {
            d();
            this.f16362c.set(false);
        }
        p3.e0.a();
        mVar.c(null);
    }
}
