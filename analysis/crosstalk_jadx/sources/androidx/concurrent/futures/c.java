package androidx.concurrent.futures;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class c {

    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        Object f2651a;

        /* renamed from: b  reason: collision with root package name */
        d<T> f2652b;

        /* renamed from: c  reason: collision with root package name */
        private androidx.concurrent.futures.d<Void> f2653c = androidx.concurrent.futures.d.s();

        /* renamed from: d  reason: collision with root package name */
        private boolean f2654d;

        a() {
        }

        private void e() {
            this.f2651a = null;
            this.f2652b = null;
            this.f2653c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            androidx.concurrent.futures.d<Void> dVar = this.f2653c;
            if (dVar != null) {
                dVar.g(runnable, executor);
            }
        }

        void b() {
            this.f2651a = null;
            this.f2652b = null;
            this.f2653c.p(null);
        }

        public boolean c(T t9) {
            boolean z9 = true;
            this.f2654d = true;
            d<T> dVar = this.f2652b;
            z9 = (dVar == null || !dVar.b(t9)) ? false : false;
            if (z9) {
                e();
            }
            return z9;
        }

        public boolean d() {
            boolean z9 = true;
            this.f2654d = true;
            d<T> dVar = this.f2652b;
            z9 = (dVar == null || !dVar.a(true)) ? false : false;
            if (z9) {
                e();
            }
            return z9;
        }

        public boolean f(Throwable th) {
            boolean z9 = true;
            this.f2654d = true;
            d<T> dVar = this.f2652b;
            z9 = (dVar == null || !dVar.c(th)) ? false : false;
            if (z9) {
                e();
            }
            return z9;
        }

        protected void finalize() {
            androidx.concurrent.futures.d<Void> dVar;
            d<T> dVar2 = this.f2652b;
            if (dVar2 != null && !dVar2.isDone()) {
                dVar2.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f2651a));
            }
            if (this.f2654d || (dVar = this.f2653c) == null) {
                return;
            }
            dVar.p(null);
        }
    }

    /* loaded from: classes.dex */
    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: androidx.concurrent.futures.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0024c<T> {
        Object a(a<T> aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d<T> implements b5.a<T> {

        /* renamed from: e  reason: collision with root package name */
        final WeakReference<a<T>> f2655e;

        /* renamed from: f  reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f2656f = new a();

        /* loaded from: classes.dex */
        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String m() {
                a<T> aVar = d.this.f2655e.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f2651a + "]";
            }
        }

        d(a<T> aVar) {
            this.f2655e = new WeakReference<>(aVar);
        }

        boolean a(boolean z9) {
            return this.f2656f.cancel(z9);
        }

        boolean b(T t9) {
            return this.f2656f.p(t9);
        }

        boolean c(Throwable th) {
            return this.f2656f.q(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z9) {
            a<T> aVar = this.f2655e.get();
            boolean cancel = this.f2656f.cancel(z9);
            if (cancel && aVar != null) {
                aVar.b();
            }
            return cancel;
        }

        @Override // b5.a
        public void g(Runnable runnable, Executor executor) {
            this.f2656f.g(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public T get() {
            return this.f2656f.get();
        }

        @Override // java.util.concurrent.Future
        public T get(long j10, TimeUnit timeUnit) {
            return this.f2656f.get(j10, timeUnit);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f2656f.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f2656f.isDone();
        }

        public String toString() {
            return this.f2656f.toString();
        }
    }

    public static <T> b5.a<T> a(InterfaceC0024c<T> interfaceC0024c) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f2652b = dVar;
        aVar.f2651a = interfaceC0024c.getClass();
        try {
            Object a10 = interfaceC0024c.a(aVar);
            if (a10 != null) {
                aVar.f2651a = a10;
            }
        } catch (Exception e10) {
            dVar.c(e10);
        }
        return dVar;
    }
}
