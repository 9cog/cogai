package defpackage;

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.scheduling.CoroutineScheduler$Worker;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TaskImpl;
/* compiled from: PG */
/* renamed from: osb  reason: default package */
/* loaded from: classes.dex */
public final class osb implements Executor, Closeable {
    public static final orr a = new orr("NOT_IN_STACK");
    public final int b;
    public final int c;
    public final long d;
    public final String e;
    public final ojb f;
    public final orn g;
    public final ojb h;
    public final ftc i;
    public final ftc j;
    private final oiz k;

    public osb(int i, int i2, long j, String str) {
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = str;
        if (i > 0) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.i = new ftc(null, null, null);
                        this.j = new ftc(null, null, null);
                        this.f = new ojb(0L, ojd.a);
                        int i3 = i + 1;
                        this.g = new orn(i3 + i3);
                        ojd ojdVar = ojd.a;
                        this.h = new ojb(i << 42, ojdVar);
                        this.k = new oiz(false, ojdVar);
                        return;
                    }
                    throw new IllegalArgumentException("Idle worker keep alive time " + j + " must be positive");
                }
                throw new IllegalArgumentException(a.ar(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            }
            throw new IllegalArgumentException(bfn.d(i, i2, "Max pool size ", " should be greater than or equals to core pool size "));
        }
        throw new IllegalArgumentException(a.ar(i, "Core pool size ", " should be at least 1"));
    }

    public static /* synthetic */ void e(osb osbVar, Runnable runnable, boolean z, int i) {
        boolean z2;
        if ((i & 4) != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        osbVar.a(runnable, false, z & z2);
    }

    public static final void f(Task task) {
        try {
            task.run();
        } catch (Throwable th) {
            Thread currentThread = Thread.currentThread();
            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
        }
    }

    private final int g() {
        synchronized (this.g) {
            if (d()) {
                return -1;
            }
            long j = this.h.b;
            int i = (int) (j & 2097151);
            int i2 = ogl.i(i - ((int) ((j & 4398044413952L) >> 21)), 0);
            if (i2 >= this.b) {
                return 0;
            }
            if (i >= this.c) {
                return 0;
            }
            int i3 = ((int) (this.h.b & 2097151)) + 1;
            if (this.g.a(i3) == null) {
                CoroutineScheduler$Worker coroutineScheduler$Worker = new CoroutineScheduler$Worker(this, i3);
                this.g.b(i3, coroutineScheduler$Worker);
                if (i3 == ((int) (2097151 & ojb.a.incrementAndGet(this.h)))) {
                    int i4 = i2 + 1;
                    coroutineScheduler$Worker.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    private final CoroutineScheduler$Worker h() {
        CoroutineScheduler$Worker coroutineScheduler$Worker;
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof CoroutineScheduler$Worker) {
            coroutineScheduler$Worker = (CoroutineScheduler$Worker) currentThread;
        } else {
            coroutineScheduler$Worker = null;
        }
        if (coroutineScheduler$Worker == null || !ogo.i(coroutineScheduler$Worker.d, this)) {
            return null;
        }
        return coroutineScheduler$Worker;
    }

    private final boolean i(long j) {
        if (ogl.i(((int) (j & 2097151)) - ((int) ((4398044413952L & j) >> 21)), 0) < this.b) {
            int g = g();
            if (g == 1) {
                if (this.b > 1) {
                    g();
                }
            } else if (g <= 0) {
            }
            return true;
        }
        return false;
    }

    private final boolean j() {
        CoroutineScheduler$Worker coroutineScheduler$Worker;
        do {
            ojb ojbVar = this.f;
            while (true) {
                long j = ojbVar.b;
                coroutineScheduler$Worker = (CoroutineScheduler$Worker) this.g.a((int) (2097151 & j));
                if (coroutineScheduler$Worker == null) {
                    coroutineScheduler$Worker = null;
                    break;
                }
                long j2 = 2097152 + j;
                int k = k(coroutineScheduler$Worker);
                if (k >= 0 && this.f.c(j, (j2 & (-2097152)) | k)) {
                    coroutineScheduler$Worker.nextParkedWorker = a;
                    break;
                }
            }
            if (coroutineScheduler$Worker == null) {
                return false;
            }
        } while (!coroutineScheduler$Worker.b.c(-1, 0));
        LockSupport.unpark(coroutineScheduler$Worker);
        return true;
    }

    private static final int k(CoroutineScheduler$Worker coroutineScheduler$Worker) {
        int i;
        do {
            Object obj = coroutineScheduler$Worker.nextParkedWorker;
            if (obj == a) {
                return -1;
            }
            if (obj == null) {
                return 0;
            }
            coroutineScheduler$Worker = (CoroutineScheduler$Worker) obj;
            i = coroutineScheduler$Worker.indexInArray;
        } while (i == 0);
        return i;
    }

    public final void a(Runnable runnable, boolean z, boolean z2) {
        Task taskImpl;
        long j;
        boolean ab;
        int i;
        String str = osf.a;
        long nanoTime = System.nanoTime();
        if (runnable instanceof Task) {
            taskImpl = (Task) runnable;
            taskImpl.g = nanoTime;
            taskImpl.h = z;
        } else {
            taskImpl = new TaskImpl(runnable, nanoTime, z);
        }
        boolean z3 = taskImpl.h;
        if (z3) {
            j = this.h.a(2097152L);
        } else {
            j = 0;
        }
        CoroutineScheduler$Worker h = h();
        boolean z4 = true;
        if (h != null && (i = h.e) != 5 && (taskImpl.h || i != 2)) {
            h.c = true;
            osh oshVar = h.a;
            if (z2) {
                taskImpl = oshVar.b(taskImpl);
            } else {
                Task task = (Task) ((ojc) oshVar.b).a(taskImpl);
                if (task == null) {
                    taskImpl = null;
                } else {
                    taskImpl = oshVar.b(task);
                }
            }
        }
        if (taskImpl != null) {
            if (taskImpl.h) {
                ab = this.j.ab(taskImpl);
            } else {
                ab = this.i.ab(taskImpl);
            }
            if (!ab) {
                throw new RejectedExecutionException(String.valueOf(this.e).concat(" was terminated"));
            }
        }
        if (!z2 || h == null) {
            z4 = false;
        }
        if (z3) {
            if (!z4 && !j() && !i(j)) {
                j();
            }
        } else if (!z4) {
            c();
        }
    }

    public final void b(CoroutineScheduler$Worker coroutineScheduler$Worker, int i, int i2) {
        while (true) {
            long j = this.f.b;
            long j2 = 2097152 + j;
            int i3 = (int) (2097151 & j);
            if (i3 == i) {
                if (i2 == 0) {
                    i3 = k(coroutineScheduler$Worker);
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0 && this.f.c(j, (j2 & (-2097152)) | i3)) {
                return;
            }
        }
    }

    public final void c() {
        if (!j() && !i(this.h.b)) {
            j();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        Task task;
        if (!this.k.a(false, true)) {
            return;
        }
        CoroutineScheduler$Worker h = h();
        synchronized (this.g) {
            j = this.h.b & 2097151;
        }
        int i = (int) j;
        if (i > 0) {
            int i2 = 1;
            while (true) {
                Object a2 = this.g.a(i2);
                ogo.b(a2);
                CoroutineScheduler$Worker coroutineScheduler$Worker = (CoroutineScheduler$Worker) a2;
                if (coroutineScheduler$Worker != h) {
                    while (coroutineScheduler$Worker.getState() != Thread.State.TERMINATED) {
                        LockSupport.unpark(coroutineScheduler$Worker);
                        coroutineScheduler$Worker.join(10000L);
                    }
                    boolean z = okk.a;
                    osh oshVar = coroutineScheduler$Worker.a;
                    ftc ftcVar = this.j;
                    Task task2 = (Task) ((ojc) oshVar.b).a(null);
                    if (task2 != null) {
                        ftcVar.ab(task2);
                    }
                    while (true) {
                        Task c = oshVar.c();
                        if (c == null) {
                            break;
                        }
                        ftcVar.ab(c);
                    }
                }
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        this.j.aa();
        this.i.aa();
        while (true) {
            if (h != null) {
                task = h.b(true);
                if (task != null) {
                    continue;
                    f(task);
                }
            }
            task = (Task) this.i.Z();
            if (task == null && (task = (Task) this.j.Z()) == null) {
                break;
            }
            f(task);
        }
        if (h != null) {
            h.d(5);
        }
        boolean z2 = okk.a;
        this.f.b = 0L;
        this.h.b = 0L;
    }

    public final boolean d() {
        return this.k.b();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        e(this, runnable, false, 6);
    }

    public final String toString() {
        int a2;
        ArrayList arrayList = new ArrayList();
        int length = this.g.array.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < length; i6++) {
            CoroutineScheduler$Worker coroutineScheduler$Worker = (CoroutineScheduler$Worker) this.g.a(i6);
            if (coroutineScheduler$Worker != null) {
                osh oshVar = coroutineScheduler$Worker.a;
                if (((ojc) oshVar.b).a != null) {
                    a2 = oshVar.a() + 1;
                } else {
                    a2 = oshVar.a();
                }
                int i7 = coroutineScheduler$Worker.e;
                int i8 = i7 - 1;
                if (i7 != 0) {
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3) {
                                    if (i8 == 4) {
                                        i5++;
                                    } else {
                                        throw new obz();
                                    }
                                } else {
                                    i4++;
                                    if (a2 > 0) {
                                        arrayList.add(a2 + "d");
                                    }
                                }
                            } else {
                                i3++;
                            }
                        } else {
                            arrayList.add(a2 + "b");
                            i2++;
                        }
                    } else {
                        arrayList.add(a2 + "c");
                        i++;
                    }
                } else {
                    throw null;
                }
            }
        }
        ojb ojbVar = this.h;
        String str = this.e;
        long j = ojbVar.b;
        String b = okl.b(this);
        int i9 = this.b;
        int i10 = this.c;
        ftc ftcVar = this.i;
        ftc ftcVar2 = this.j;
        long j2 = 2097151 & j;
        long j3 = j & 4398044413952L;
        long j4 = j & 9223367638808264704L;
        return str + "@" + b + "[Pool Size {core = " + i9 + ", max = " + i10 + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + ftcVar.Y() + ", global blocking queue size = " + ftcVar2.Y() + ", Control State {created workers= " + ((int) j2) + ", blocking tasks = " + ((int) (j3 >> 21)) + ", CPUs acquired = " + (i9 - ((int) (j4 >> 42))) + "}]";
    }
}
