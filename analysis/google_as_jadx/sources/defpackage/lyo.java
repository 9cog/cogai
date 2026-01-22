package defpackage;

import j$.util.Objects;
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
/* compiled from: PG */
/* renamed from: lyo  reason: default package */
/* loaded from: classes.dex */
public abstract class lyo extends mbl implements man {
    private static final Object a;
    static final boolean h;
    static final mam i;
    public static final lya j;
    public volatile lye listeners;
    public volatile Object value;
    public volatile lyn waiters;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        lya lyhVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        h = z;
        i = new mam(lyo.class);
        try {
            lyhVar = new lym();
            th2 = null;
            th = null;
        } catch (Error | Exception e) {
            try {
                th = null;
                th2 = e;
                lyhVar = new lyf(AtomicReferenceFieldUpdater.newUpdater(lyn.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(lyn.class, lyn.class, "next"), AtomicReferenceFieldUpdater.newUpdater(lyo.class, lyn.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(lyo.class, lye.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(lyo.class, Object.class, "value"));
            } catch (Error | Exception e2) {
                th = e2;
                th2 = e;
                lyhVar = new lyh();
            }
        }
        j = lyhVar;
        if (th != null) {
            mam mamVar = i;
            mamVar.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            mamVar.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        a = new Object();
    }

    private final void e(StringBuilder sb) {
        try {
            Object i2 = a.i(this);
            sb.append("SUCCESS, result=[");
            if (i2 == null) {
                sb.append("null");
            } else if (i2 == this) {
                sb.append("this future");
            } else {
                sb.append(i2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(i2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    private final void f(StringBuilder sb) {
        String concat;
        int length = sb.length();
        sb.append("PENDING");
        Object obj = this.value;
        if (obj instanceof lyg) {
            sb.append(", setFuture=[");
            g(sb, ((lyg) obj).b);
            sb.append("]");
        } else {
            try {
                concat = a();
                if (true == hgz.ay(concat)) {
                    concat = null;
                }
            } catch (Exception | StackOverflowError e) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(String.valueOf(e.getClass())));
            }
            if (concat != null) {
                sb.append(", info=[");
                sb.append(concat);
                sb.append("]");
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            e(sb);
        }
    }

    private final void g(StringBuilder sb, Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (Exception | StackOverflowError e) {
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger a2 = i.a();
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            a2.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + valueOf + " with executor " + valueOf2, (Throwable) e);
        }
    }

    public static Object i(man manVar) {
        Throwable j2;
        if (manVar instanceof lyi) {
            Object obj = ((lyo) manVar).value;
            if (obj instanceof lyb) {
                lyb lybVar = (lyb) obj;
                if (lybVar.c) {
                    Throwable th = lybVar.d;
                    obj = th != null ? new lyb(false, th) : lyb.b;
                }
            }
            return Objects.requireNonNull(obj);
        } else if ((manVar instanceof mbl) && (j2 = ((mbl) manVar).j()) != null) {
            return new lyd(j2);
        } else {
            boolean isCancelled = manVar.isCancelled();
            if (!((!h) & isCancelled)) {
                try {
                    Object i2 = a.i(manVar);
                    if (isCancelled) {
                        String valueOf = String.valueOf(manVar);
                        return new lyb(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + valueOf));
                    } else if (i2 == null) {
                        return a;
                    } else {
                        return i2;
                    }
                } catch (Error | Exception e) {
                    return new lyd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new lyd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(String.valueOf(manVar))), e2));
                    }
                    return new lyb(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new lyb(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(String.valueOf(manVar))), e3));
                    }
                    return new lyd(e3.getCause());
                }
            }
            return Objects.requireNonNull(lyb.b);
        }
    }

    public static void k(lyo lyoVar, boolean z) {
        lye lyeVar = null;
        while (true) {
            for (lyn b = j.b(lyoVar, lyn.a); b != null; b = b.next) {
                Thread thread = b.thread;
                if (thread != null) {
                    b.thread = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                lyoVar.l();
            }
            lyoVar.b();
            lye lyeVar2 = lyeVar;
            lye a2 = j.a(lyoVar, lye.a);
            lye lyeVar3 = lyeVar2;
            while (a2 != null) {
                lye lyeVar4 = a2.next;
                a2.next = lyeVar3;
                lyeVar3 = a2;
                a2 = lyeVar4;
            }
            while (lyeVar3 != null) {
                lyeVar = lyeVar3.next;
                Runnable runnable = (Runnable) Objects.requireNonNull(lyeVar3.b);
                if (runnable instanceof lyg) {
                    lyg lygVar = (lyg) runnable;
                    lyoVar = lygVar.a;
                    if (lyoVar.value == lygVar) {
                        if (j.f(lyoVar, lygVar, i(lygVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    h(runnable, (Executor) Objects.requireNonNull(lyeVar3.c));
                }
                lyeVar3 = lyeVar;
            }
            return;
            z = false;
        }
    }

    private final void q(lyn lynVar) {
        lynVar.thread = null;
        while (true) {
            lyn lynVar2 = this.waiters;
            if (lynVar2 != lyn.a) {
                lyn lynVar3 = null;
                while (lynVar2 != null) {
                    lyn lynVar4 = lynVar2.next;
                    if (lynVar2.thread != null) {
                        lynVar3 = lynVar2;
                    } else if (lynVar3 != null) {
                        lynVar3.next = lynVar4;
                        if (lynVar3.thread == null) {
                            break;
                        }
                    } else if (!j.g(this, lynVar2, lynVar4)) {
                        break;
                    }
                    lynVar2 = lynVar4;
                }
                return;
            }
            return;
        }
    }

    private static final Object r(Object obj) {
        if (!(obj instanceof lyb)) {
            if (!(obj instanceof lyd)) {
                if (obj == a) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((lyd) obj).b);
        }
        Throwable th = ((lyb) obj).d;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a() {
        if (this instanceof ScheduledFuture) {
            long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
            return "remaining delay=[" + delay + " ms]";
        }
        return null;
    }

    @Override // defpackage.man
    public void c(Runnable runnable, Executor executor) {
        lye lyeVar;
        a.x(executor, "Executor was null.");
        if (!isDone() && (lyeVar = this.listeners) != lye.a) {
            lye lyeVar2 = new lye(runnable, executor);
            do {
                lyeVar2.next = lyeVar;
                if (j.e(this, lyeVar, lyeVar2)) {
                    return;
                }
                lyeVar = this.listeners;
            } while (lyeVar != lye.a);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean cancel(boolean z) {
        boolean z2;
        lyb lybVar;
        Object requireNonNull;
        boolean z3;
        Object obj = this.value;
        boolean z4 = obj instanceof lyg;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z4 | z2)) {
            return false;
        }
        if (h) {
            requireNonNull = new lyb(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                lybVar = lyb.a;
            } else {
                lybVar = lyb.b;
            }
            requireNonNull = Objects.requireNonNull(lybVar);
        }
        boolean z5 = false;
        while (true) {
            if (j.f(this, obj, requireNonNull)) {
                k(this, z);
                if (!(obj instanceof lyg)) {
                    break;
                }
                man manVar = ((lyg) obj).b;
                if (manVar instanceof lyi) {
                    this = (lyo) manVar;
                    obj = this.value;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof lyg)) {
                        break;
                    }
                    z5 = true;
                } else {
                    manVar.cancel(z);
                    break;
                }
            } else {
                obj = this.value;
                if (!(obj instanceof lyg)) {
                    return z5;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean d(Object obj) {
        if (obj == null) {
            obj = a;
        }
        if (!j.f(this, null, obj)) {
            return false;
        }
        k(this, false);
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) && (!(obj2 instanceof lyg))) {
                return r(obj2);
            }
            lyn lynVar = this.waiters;
            if (lynVar != lyn.a) {
                lyn lynVar2 = new lyn();
                do {
                    lynVar2.a(lynVar);
                    if (j.g(this, lynVar, lynVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                q(lynVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof lyg))));
                        return r(obj);
                    }
                    lynVar = this.waiters;
                } while (lynVar != lyn.a);
                return r(Objects.requireNonNull(this.value));
            }
            return r(Objects.requireNonNull(this.value));
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof lyb;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        boolean z;
        Object obj = this.value;
        boolean z2 = obj instanceof lyg;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return z & (!z2);
    }

    @Override // defpackage.mbl
    public final Throwable j() {
        if (this instanceof lyi) {
            Object obj = this.value;
            if (obj instanceof lyd) {
                return ((lyd) obj).b;
            }
            return null;
        }
        return null;
    }

    public final void m(Future future) {
        boolean z;
        if (future != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & isCancelled()) {
            future.cancel(o());
        }
    }

    public final boolean n(Throwable th) {
        hgz.at(th);
        if (!j.f(this, null, new lyd(th))) {
            return false;
        }
        k(this, false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean o() {
        Object obj = this.value;
        if ((obj instanceof lyb) && ((lyb) obj).c) {
            return true;
        }
        return false;
    }

    public final void p(man manVar) {
        lyd lydVar;
        hgz.at(manVar);
        Object obj = this.value;
        if (obj == null) {
            if (manVar.isDone()) {
                if (j.f(this, null, i(manVar))) {
                    k(this, false);
                    return;
                }
                return;
            }
            lyg lygVar = new lyg(this, manVar);
            if (j.f(this, null, lygVar)) {
                try {
                    manVar.c(lygVar, lzj.a);
                    return;
                } catch (Throwable th) {
                    try {
                        lydVar = new lyd(th);
                    } catch (Error | Exception unused) {
                        lydVar = lyd.a;
                    }
                    j.f(this, lygVar, lydVar);
                    return;
                }
            }
            obj = this.value;
        }
        if (obj instanceof lyb) {
            manVar.cancel(((lyb) obj).c);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            f(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j2, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j2);
        if (!Thread.interrupted()) {
            Object obj = this.value;
            boolean z = true;
            if ((obj != null) & (!(obj instanceof lyg))) {
                return r(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                lyn lynVar = this.waiters;
                if (lynVar != lyn.a) {
                    lyn lynVar2 = new lyn();
                    do {
                        lynVar2.a(lynVar);
                        if (j.g(this, lynVar, lynVar2)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.value;
                                    if ((obj2 != null) & (!(obj2 instanceof lyg))) {
                                        return r(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    q(lynVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            q(lynVar2);
                        } else {
                            lynVar = this.waiters;
                        }
                    } while (lynVar != lyn.a);
                    return r(Objects.requireNonNull(this.value));
                }
                return r(Objects.requireNonNull(this.value));
            }
            while (nanos > 0) {
                Object obj3 = this.value;
                if ((obj3 != null) & (!(obj3 instanceof lyg))) {
                    return r(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String lyoVar = toString();
            String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
            String str = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(Locale.ROOT);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j3 = -nanos;
                long convert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
                long nanos2 = j3 - timeUnit.toNanos(convert);
                int i2 = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
                if (i2 != 0 && nanos2 <= 1000) {
                    z = false;
                }
                if (i2 > 0) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(a.ap(lyoVar, str, " for "));
        }
        throw new InterruptedException();
    }

    protected void b() {
    }

    protected void l() {
    }
}
