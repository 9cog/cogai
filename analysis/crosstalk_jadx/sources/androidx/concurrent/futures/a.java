package androidx.concurrent.futures;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class a<V> implements b5.a<V> {

    /* renamed from: h  reason: collision with root package name */
    static final boolean f2624h = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f2625i = Logger.getLogger(a.class.getName());

    /* renamed from: j  reason: collision with root package name */
    static final b f2626j;

    /* renamed from: k  reason: collision with root package name */
    private static final Object f2627k;

    /* renamed from: e  reason: collision with root package name */
    volatile Object f2628e;

    /* renamed from: f  reason: collision with root package name */
    volatile e f2629f;

    /* renamed from: g  reason: collision with root package name */
    volatile i f2630g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: c  reason: collision with root package name */
        static final c f2631c;

        /* renamed from: d  reason: collision with root package name */
        static final c f2632d;

        /* renamed from: a  reason: collision with root package name */
        final boolean f2633a;

        /* renamed from: b  reason: collision with root package name */
        final Throwable f2634b;

        static {
            if (a.f2624h) {
                f2632d = null;
                f2631c = null;
                return;
            }
            f2632d = new c(false, null);
            f2631c = new c(true, null);
        }

        c(boolean z9, Throwable th) {
            this.f2633a = z9;
            this.f2634b = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: b  reason: collision with root package name */
        static final d f2635b = new d(new C0023a("Failure occurred while trying to finish a future."));

        /* renamed from: a  reason: collision with root package name */
        final Throwable f2636a;

        /* renamed from: androidx.concurrent.futures.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0023a extends Throwable {
            C0023a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f2636a = (Throwable) a.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: d  reason: collision with root package name */
        static final e f2637d = new e(null, null);

        /* renamed from: a  reason: collision with root package name */
        final Runnable f2638a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f2639b;

        /* renamed from: c  reason: collision with root package name */
        e f2640c;

        e(Runnable runnable, Executor executor) {
            this.f2638a = runnable;
            this.f2639b = executor;
        }
    }

    /* loaded from: classes.dex */
    private static final class f extends b {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f2641a;

        /* renamed from: b  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f2642b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f2643c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f2644d;

        /* renamed from: e  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f2645e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f2641a = atomicReferenceFieldUpdater;
            this.f2642b = atomicReferenceFieldUpdater2;
            this.f2643c = atomicReferenceFieldUpdater3;
            this.f2644d = atomicReferenceFieldUpdater4;
            this.f2645e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f2644d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f2645e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f2643c, aVar, iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            this.f2642b.lazySet(iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            this.f2641a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class g<V> implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final a<V> f2646e;

        /* renamed from: f  reason: collision with root package name */
        final b5.a<? extends V> f2647f;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2646e.f2628e != this) {
                return;
            }
            if (a.f2626j.b(this.f2646e, this, a.j(this.f2647f))) {
                a.f(this.f2646e);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                if (aVar.f2629f == eVar) {
                    aVar.f2629f = eVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f2628e == obj) {
                    aVar.f2628e = obj2;
                    return true;
                }
                return false;
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                if (aVar.f2630g == iVar) {
                    aVar.f2630g = iVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f2650b = iVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f2649a = thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: c  reason: collision with root package name */
        static final i f2648c = new i(false);

        /* renamed from: a  reason: collision with root package name */
        volatile Thread f2649a;

        /* renamed from: b  reason: collision with root package name */
        volatile i f2650b;

        i() {
            a.f2626j.e(this, Thread.currentThread());
        }

        i(boolean z9) {
        }

        void a(i iVar) {
            a.f2626j.d(this, iVar);
        }

        void b() {
            Thread thread = this.f2649a;
            if (thread != null) {
                this.f2649a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "g"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "f"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "e"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f2626j = hVar;
        if (th != null) {
            f2625i.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f2627k = new Object();
    }

    private void a(StringBuilder sb) {
        String str = "]";
        try {
            Object k10 = k(this);
            sb.append("SUCCESS, result=[");
            sb.append(r(k10));
            sb.append("]");
        } catch (CancellationException unused) {
            str = "CANCELLED";
            sb.append(str);
        } catch (RuntimeException e10) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e10.getClass());
            str = " thrown from get()]";
            sb.append(str);
        } catch (ExecutionException e11) {
            sb.append("FAILURE, cause=[");
            sb.append(e11.getCause());
            sb.append(str);
        }
    }

    private static CancellationException c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static <T> T d(T t9) {
        t9.getClass();
        return t9;
    }

    private e e(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f2629f;
        } while (!f2626j.a(this, eVar2, e.f2637d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f2640c;
            eVar4.f2640c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.concurrent.futures.a$b] */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.concurrent.futures.a<?>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.concurrent.futures.a] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.concurrent.futures.a<V>, androidx.concurrent.futures.a] */
    static void f(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.n();
            aVar.b();
            e e10 = aVar.e(eVar);
            while (e10 != null) {
                eVar = e10.f2640c;
                Runnable runnable = e10.f2638a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f2646e;
                    if (aVar.f2628e == gVar) {
                        if (f2626j.b(aVar, gVar, j(gVar.f2647f))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    h(runnable, e10.f2639b);
                }
                e10 = eVar;
            }
            return;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Logger logger = f2625i;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V i(Object obj) {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f2634b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f2636a);
        }
        if (obj == f2627k) {
            return null;
        }
        return obj;
    }

    static Object j(b5.a<?> aVar) {
        if (aVar instanceof a) {
            Object obj = ((a) aVar).f2628e;
            if (obj instanceof c) {
                c cVar = (c) obj;
                return cVar.f2633a ? cVar.f2634b != null ? new c(false, cVar.f2634b) : c.f2632d : obj;
            }
            return obj;
        }
        boolean isCancelled = aVar.isCancelled();
        if ((!f2624h) && isCancelled) {
            return c.f2632d;
        }
        try {
            Object k10 = k(aVar);
            return k10 == null ? f2627k : k10;
        } catch (CancellationException e10) {
            if (isCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    static <V> V k(Future<V> future) {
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

    private void n() {
        i iVar;
        do {
            iVar = this.f2630g;
        } while (!f2626j.c(this, iVar, i.f2648c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f2650b;
        }
    }

    private void o(i iVar) {
        iVar.f2649a = null;
        while (true) {
            i iVar2 = this.f2630g;
            if (iVar2 == i.f2648c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f2650b;
                if (iVar2.f2649a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f2650b = iVar4;
                    if (iVar3.f2649a == null) {
                        break;
                    }
                } else if (!f2626j.c(this, iVar2, iVar4)) {
                    break;
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String r(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    protected void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        Object obj = this.f2628e;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        c cVar = f2624h ? new c(z9, new CancellationException("Future.cancel() was called.")) : z9 ? c.f2631c : c.f2632d;
        boolean z10 = false;
        a<V> aVar = this;
        while (true) {
            if (f2626j.b(aVar, obj, cVar)) {
                if (z9) {
                    aVar.l();
                }
                f(aVar);
                if (!(obj instanceof g)) {
                    return true;
                }
                b5.a<? extends V> aVar2 = ((g) obj).f2647f;
                if (!(aVar2 instanceof a)) {
                    aVar2.cancel(z9);
                    return true;
                }
                aVar = (a) aVar2;
                obj = aVar.f2628e;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z10 = true;
            } else {
                obj = aVar.f2628e;
                if (!(obj instanceof g)) {
                    return z10;
                }
            }
        }
    }

    @Override // b5.a
    public final void g(Runnable runnable, Executor executor) {
        d(runnable);
        d(executor);
        e eVar = this.f2629f;
        if (eVar == e.f2637d) {
            h(runnable, executor);
        }
        e eVar2 = new e(runnable, executor);
        do {
            eVar2.f2640c = eVar;
            if (f2626j.a(this, eVar, eVar2)) {
                return;
            }
            eVar = this.f2629f;
        } while (eVar != e.f2637d);
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f2628e;
        if ((obj2 != null) && (!(obj2 instanceof g))) {
            return i(obj2);
        }
        i iVar = this.f2630g;
        if (iVar != i.f2648c) {
            i iVar2 = new i();
            do {
                iVar2.a(iVar);
                if (f2626j.c(this, iVar, iVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            o(iVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f2628e;
                    } while (!((obj != null) & (!(obj instanceof g))));
                    return i(obj);
                }
                iVar = this.f2630g;
            } while (iVar != i.f2648c);
            return i(this.f2628e);
        }
        return i(this.f2628e);
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) {
        Locale locale;
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f2628e;
        if ((obj != null) && (!(obj instanceof g))) {
            return i(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f2630g;
            if (iVar != i.f2648c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f2626j.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f2628e;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return i(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        o(iVar2);
                    } else {
                        iVar = this.f2630g;
                    }
                } while (iVar != i.f2648c);
                return i(this.f2628e);
            }
            return i(this.f2628e);
        }
        while (nanos > 0) {
            Object obj3 = this.f2628e;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return i(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String aVar = toString();
        String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long convert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(convert);
            int i10 = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
            boolean z9 = i10 == 0 || nanos2 > 1000;
            if (i10 > 0) {
                String str3 = str2 + convert + " " + lowerCase;
                if (z9) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z9) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + aVar);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f2628e instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f2628e;
        return (!(obj instanceof g)) & (obj != null);
    }

    protected void l() {
    }

    protected String m() {
        Object obj = this.f2628e;
        if (obj instanceof g) {
            return "setFuture=[" + r(((g) obj).f2647f) + "]";
        } else if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean p(V v9) {
        if (v9 == null) {
            v9 = (V) f2627k;
        }
        if (f2626j.b(this, null, v9)) {
            f(this);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean q(Throwable th) {
        if (f2626j.b(this, null, new d((Throwable) d(th)))) {
            f(this);
            return true;
        }
        return false;
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (!isCancelled()) {
            if (!isDone()) {
                try {
                    str = m();
                } catch (RuntimeException e10) {
                    str = "Exception thrown from implementation: " + e10.getClass();
                }
                if (str != null && !str.isEmpty()) {
                    sb.append("PENDING, info=[");
                    sb.append(str);
                    sb.append("]");
                    sb.append("]");
                    return sb.toString();
                }
                str2 = isDone() ? "PENDING" : "PENDING";
            }
            a(sb);
            sb.append("]");
            return sb.toString();
        }
        str2 = "CANCELLED";
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }
}
