package b0;

import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h<V> implements b5.a<List<V>> {

    /* renamed from: e  reason: collision with root package name */
    List<? extends b5.a<? extends V>> f5474e;

    /* renamed from: f  reason: collision with root package name */
    List<V> f5475f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f5476g;

    /* renamed from: h  reason: collision with root package name */
    private final AtomicInteger f5477h;

    /* renamed from: i  reason: collision with root package name */
    private final b5.a<List<V>> f5478i = androidx.concurrent.futures.c.a(new a());

    /* renamed from: j  reason: collision with root package name */
    c.a<List<V>> f5479j;

    /* loaded from: classes.dex */
    class a implements c.InterfaceC0024c<List<V>> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0024c
        public Object a(c.a<List<V>> aVar) {
            w0.h.n(h.this.f5479j == null, "The result can only set once!");
            h.this.f5479j = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f5475f = null;
            hVar.f5474e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f5482e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ b5.a f5483f;

        c(int i10, b5.a aVar) {
            this.f5482e = i10;
            this.f5483f = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.e(this.f5482e, this.f5483f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(List<? extends b5.a<? extends V>> list, boolean z9, Executor executor) {
        this.f5474e = (List) w0.h.k(list);
        this.f5475f = new ArrayList(list.size());
        this.f5476g = z9;
        this.f5477h = new AtomicInteger(list.size());
        d(executor);
    }

    private void a() {
        List<? extends b5.a<? extends V>> list = this.f5474e;
        if (list == null || isDone()) {
            return;
        }
        for (b5.a<? extends V> aVar : list) {
            while (!aVar.isDone()) {
                try {
                    aVar.get();
                } catch (Error e10) {
                    throw e10;
                } catch (InterruptedException e11) {
                    throw e11;
                } catch (Throwable unused) {
                    if (this.f5476g) {
                        return;
                    }
                }
            }
        }
    }

    private void d(Executor executor) {
        g(new b(), a0.a.a());
        if (this.f5474e.isEmpty()) {
            this.f5479j.c(new ArrayList(this.f5475f));
            return;
        }
        for (int i10 = 0; i10 < this.f5474e.size(); i10++) {
            this.f5475f.add(null);
        }
        List<? extends b5.a<? extends V>> list = this.f5474e;
        for (int i11 = 0; i11 < list.size(); i11++) {
            b5.a<? extends V> aVar = list.get(i11);
            aVar.g(new c(i11, aVar), executor);
        }
    }

    @Override // java.util.concurrent.Future
    /* renamed from: b */
    public List<V> get() {
        a();
        return this.f5478i.get();
    }

    @Override // java.util.concurrent.Future
    /* renamed from: c */
    public List<V> get(long j10, TimeUnit timeUnit) {
        return this.f5478i.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        List<? extends b5.a<? extends V>> list = this.f5474e;
        if (list != null) {
            for (b5.a<? extends V> aVar : list) {
                aVar.cancel(z9);
            }
        }
        return this.f5478i.cancel(z9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void e(int i10, Future<? extends V> future) {
        c.a<List<V>> aVar;
        ArrayList arrayList;
        int decrementAndGet;
        List<V> list = this.f5475f;
        if (isDone() || list == 0) {
            w0.h.n(this.f5476g, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        w0.h.n(future.isDone(), "Tried to set value from future which is not done");
                        list.set(i10, f.e(future));
                        decrementAndGet = this.f5477h.decrementAndGet();
                        w0.h.n(decrementAndGet >= 0, "Less than 0 remaining futures");
                    } catch (ExecutionException e10) {
                        if (this.f5476g) {
                            this.f5479j.f(e10.getCause());
                        }
                        int decrementAndGet2 = this.f5477h.decrementAndGet();
                        w0.h.n(decrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (decrementAndGet2 != 0) {
                            return;
                        }
                        List<V> list2 = this.f5475f;
                        if (list2 != null) {
                            aVar = this.f5479j;
                            arrayList = new ArrayList(list2);
                        }
                    }
                } catch (RuntimeException e11) {
                    if (this.f5476g) {
                        this.f5479j.f(e11);
                    }
                    int decrementAndGet3 = this.f5477h.decrementAndGet();
                    w0.h.n(decrementAndGet3 >= 0, "Less than 0 remaining futures");
                    if (decrementAndGet3 != 0) {
                        return;
                    }
                    List<V> list3 = this.f5475f;
                    if (list3 != null) {
                        aVar = this.f5479j;
                        arrayList = new ArrayList(list3);
                    }
                }
            } catch (Error e12) {
                this.f5479j.f(e12);
                int decrementAndGet4 = this.f5477h.decrementAndGet();
                w0.h.n(decrementAndGet4 >= 0, "Less than 0 remaining futures");
                if (decrementAndGet4 != 0) {
                    return;
                }
                List<V> list4 = this.f5475f;
                if (list4 != null) {
                    aVar = this.f5479j;
                    arrayList = new ArrayList(list4);
                }
            } catch (CancellationException unused) {
                if (this.f5476g) {
                    cancel(false);
                }
                int decrementAndGet5 = this.f5477h.decrementAndGet();
                w0.h.n(decrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (decrementAndGet5 != 0) {
                    return;
                }
                List<V> list5 = this.f5475f;
                if (list5 != null) {
                    aVar = this.f5479j;
                    arrayList = new ArrayList(list5);
                }
            }
            if (decrementAndGet == 0) {
                List<V> list6 = this.f5475f;
                if (list6 != null) {
                    aVar = this.f5479j;
                    arrayList = new ArrayList(list6);
                    aVar.c(arrayList);
                    return;
                }
                w0.h.m(isDone());
            }
        } catch (Throwable th) {
            int decrementAndGet6 = this.f5477h.decrementAndGet();
            w0.h.n(decrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (decrementAndGet6 == 0) {
                List<V> list7 = this.f5475f;
                if (list7 != null) {
                    this.f5479j.c(new ArrayList(list7));
                } else {
                    w0.h.m(isDone());
                }
            }
            throw th;
        }
    }

    @Override // b5.a
    public void g(Runnable runnable, Executor executor) {
        this.f5478i.g(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f5478i.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f5478i.isDone();
    }
}
