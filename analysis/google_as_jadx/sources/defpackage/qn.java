package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: qn  reason: default package */
/* loaded from: classes.dex */
public abstract class qn implements man {
    static final qe b;
    public static final /* synthetic */ int c = 0;
    private static final Object e;
    volatile qi listeners;
    volatile Object value;
    volatile qm waiters;
    static final boolean a = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger d = Logger.getLogger(qn.class.getName());

    static {
        qe qlVar;
        try {
            qlVar = new qj(AtomicReferenceFieldUpdater.newUpdater(qm.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(qm.class, qm.class, "next"), AtomicReferenceFieldUpdater.newUpdater(qn.class, qm.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(qn.class, qi.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(qn.class, Object.class, "value"));
            th = null;
        } catch (Throwable th) {
            th = th;
            qlVar = new ql();
        }
        b = qlVar;
        if (th != null) {
            d.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        e = new Object();
    }

    static Object a(man manVar) {
        if (manVar instanceof qn) {
            Object obj = ((qn) manVar).value;
            if (obj instanceof qf) {
                qf qfVar = (qf) obj;
                if (qfVar.c) {
                    Throwable th = qfVar.d;
                    if (th != null) {
                        return new qf(false, th);
                    }
                    return qf.b;
                }
                return obj;
            }
            return obj;
        }
        boolean isCancelled = manVar.isCancelled();
        if (!((!a) & isCancelled)) {
            try {
                Object i = a.i(manVar);
                if (i == null) {
                    return e;
                }
                return i;
            } catch (CancellationException e2) {
                if (!isCancelled) {
                    Objects.toString(manVar);
                    return new qh(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(manVar)), e2));
                }
                return new qf(false, e2);
            } catch (ExecutionException e3) {
                return new qh(e3.getCause());
            } catch (Throwable th2) {
                return new qh(th2);
            }
        }
        return qf.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(qn qnVar) {
        qi qiVar;
        qi qiVar2;
        qi qiVar3 = null;
        while (true) {
            qm qmVar = qnVar.waiters;
            if (b.e(qnVar, qmVar, qm.a)) {
                while (qmVar != null) {
                    Thread thread = qmVar.thread;
                    if (thread != null) {
                        qmVar.thread = null;
                        LockSupport.unpark(thread);
                    }
                    qmVar = qmVar.next;
                }
                do {
                    qiVar = qnVar.listeners;
                } while (!b.c(qnVar, qiVar, qi.a));
                while (true) {
                    qiVar2 = qiVar3;
                    qiVar3 = qiVar;
                    if (qiVar3 == null) {
                        break;
                    }
                    qiVar = qiVar3.next;
                    qiVar3.next = qiVar2;
                }
                while (qiVar2 != null) {
                    Runnable runnable = qiVar2.b;
                    qi qiVar4 = qiVar2.next;
                    if (runnable instanceof qk) {
                        qk qkVar = (qk) runnable;
                        qnVar = qkVar.a;
                        if (qnVar.value == qkVar) {
                            if (b.d(qnVar, qkVar, a(qkVar.b))) {
                                qiVar3 = qiVar4;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        i(runnable, qiVar2.c);
                    }
                    qiVar2 = qiVar4;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(Object obj) {
        obj.getClass();
    }

    private final String g(Object obj) {
        if (obj == this) {
            return "this future";
        }
        return String.valueOf(obj);
    }

    private final void h(StringBuilder sb) {
        try {
            Object i = a.i(this);
            sb.append("SUCCESS, result=[");
            sb.append(g(i));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    private static void i(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            d.log(Level.SEVERE, a.ao(executor, runnable, "RuntimeException while executing runnable ", " with executor "), (Throwable) e2);
        }
    }

    private final void j(qm qmVar) {
        qmVar.thread = null;
        while (true) {
            qm qmVar2 = this.waiters;
            if (qmVar2 != qm.a) {
                qm qmVar3 = null;
                while (qmVar2 != null) {
                    qm qmVar4 = qmVar2.next;
                    if (qmVar2.thread != null) {
                        qmVar3 = qmVar2;
                    } else if (qmVar3 != null) {
                        qmVar3.next = qmVar4;
                        if (qmVar3.thread == null) {
                            break;
                        }
                    } else if (!b.e(this, qmVar2, qmVar4)) {
                        break;
                    }
                    qmVar2 = qmVar4;
                }
                return;
            }
            return;
        }
    }

    private static final Object k(Object obj) {
        if (!(obj instanceof qf)) {
            if (!(obj instanceof qh)) {
                if (obj == e) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((qh) obj).b);
        }
        Throwable th = ((qf) obj).d;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    protected String b() {
        Object obj = this.value;
        if (obj instanceof qk) {
            return "setFuture=[" + g(((qk) obj).b) + "]";
        } else if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        } else {
            return null;
        }
    }

    @Override // defpackage.man
    public final void c(Runnable runnable, Executor executor) {
        f(executor);
        qi qiVar = this.listeners;
        if (qiVar != qi.a) {
            qi qiVar2 = new qi(runnable, executor);
            do {
                qiVar2.next = qiVar;
                if (b.c(this, qiVar, qiVar2)) {
                    return;
                }
                qiVar = this.listeners;
            } while (qiVar != qi.a);
            i(runnable, executor);
        }
        i(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2;
        qf qfVar;
        boolean z3;
        Object obj = this.value;
        boolean z4 = obj instanceof qk;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z4 | z2)) {
            return false;
        }
        if (a) {
            qfVar = new qf(z, new CancellationException("Future.cancel() was called."));
        } else if (z) {
            qfVar = qf.a;
        } else {
            qfVar = qf.b;
        }
        boolean z5 = false;
        while (true) {
            if (b.d(this, obj, qfVar)) {
                d(this);
                if (!(obj instanceof qk)) {
                    break;
                }
                man manVar = ((qk) obj).b;
                if (manVar instanceof qn) {
                    this = (qn) manVar;
                    obj = this.value;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof qk)) {
                        break;
                    }
                    z5 = true;
                } else {
                    manVar.cancel(z);
                    break;
                }
            } else {
                obj = this.value;
                if (!(obj instanceof qk)) {
                    return z5;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean e(Object obj) {
        if (obj == null) {
            obj = e;
        }
        if (b.d(this, null, obj)) {
            d(this);
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) && (!(obj2 instanceof qk))) {
                return k(obj2);
            }
            qm qmVar = this.waiters;
            if (qmVar != qm.a) {
                qm qmVar2 = new qm();
                do {
                    qmVar2.a(qmVar);
                    if (b.e(this, qmVar, qmVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                j(qmVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof qk))));
                        return k(obj);
                    }
                    qmVar = this.waiters;
                } while (qmVar != qm.a);
                return k(this.value);
            }
            return k(this.value);
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof qf;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z;
        Object obj = this.value;
        boolean z2 = obj instanceof qk;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return z & (!z2);
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            h(sb);
        } else {
            try {
                concat = b();
            } catch (RuntimeException e2) {
                Class<?> cls = e2.getClass();
                Objects.toString(cls);
                concat = "Exception thrown from implementation: ".concat(String.valueOf(cls));
            }
            if (concat != null && !concat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(concat);
                sb.append("]");
            } else if (isDone()) {
                h(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.value;
            boolean z = true;
            if ((obj != null) & (!(obj instanceof qk))) {
                return k(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                qm qmVar = this.waiters;
                if (qmVar != qm.a) {
                    qm qmVar2 = new qm();
                    do {
                        qmVar2.a(qmVar);
                        if (b.e(this, qmVar, qmVar2)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.value;
                                    if ((obj2 != null) & (!(obj2 instanceof qk))) {
                                        return k(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    j(qmVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            j(qmVar2);
                        } else {
                            qmVar = this.waiters;
                        }
                    } while (qmVar != qm.a);
                    return k(this.value);
                }
                return k(this.value);
            }
            while (nanos > 0) {
                Object obj3 = this.value;
                if ((obj3 != null) & (!(obj3 instanceof qk))) {
                    return k(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String qnVar = toString();
            String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(Locale.ROOT);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j2 = -nanos;
                long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(convert);
                int i = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
                if (i != 0 && nanos2 <= 1000) {
                    z = false;
                }
                if (i > 0) {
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
            throw new TimeoutException(a.ap(qnVar, str, " for "));
        }
        throw new InterruptedException();
    }
}
