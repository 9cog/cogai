package kotlinx.coroutines.scheduling;

import java.util.concurrent.locks.LockSupport;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class CoroutineScheduler$Worker extends Thread {
    public final osh a;
    public final oja b;
    public boolean c;
    public final /* synthetic */ osb d;
    public int e;
    private final ogw f;
    private long g;
    private long h;
    private int i;
    public volatile int indexInArray;
    public volatile Object nextParkedWorker;

    public CoroutineScheduler$Worker(osb osbVar, int i) {
        this.d = osbVar;
        setDaemon(true);
        setContextClassLoader(osbVar.getClass().getClassLoader());
        this.a = new osh();
        this.f = new ogw();
        this.e = 4;
        this.b = new oja(0, ojd.a);
        this.nextParkedWorker = osb.a;
        int nanoTime = (int) System.nanoTime();
        this.i = nanoTime == 0 ? 42 : nanoTime;
        c(i);
    }

    private final Task e() {
        if (a(2) == 0) {
            Task task = (Task) this.d.i.Z();
            if (task != null) {
                return task;
            }
            return (Task) this.d.j.Z();
        }
        Task task2 = (Task) this.d.j.Z();
        if (task2 != null) {
            return task2;
        }
        return (Task) this.d.i.Z();
    }

    private final Task f(int i) {
        Task task;
        boolean z;
        long j;
        long j2;
        long j3;
        int i2;
        int i3 = (int) (this.d.h.b & 2097151);
        if (i3 < 2) {
            return null;
        }
        int a = a(i3);
        osb osbVar = this.d;
        long j4 = Long.MAX_VALUE;
        for (int i4 = 0; i4 < i3; i4++) {
            a++;
            if (a > i3) {
                a = 1;
            }
            CoroutineScheduler$Worker coroutineScheduler$Worker = (CoroutineScheduler$Worker) osbVar.g.a(a);
            if (coroutineScheduler$Worker != null && coroutineScheduler$Worker != this) {
                osh oshVar = coroutineScheduler$Worker.a;
                ogw ogwVar = this.f;
                if (i == 3) {
                    task = oshVar.c();
                } else {
                    int i5 = ((oja) oshVar.d).b;
                    int i6 = ((oja) oshVar.c).b;
                    while (i5 != i6) {
                        if (i == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z && ((oja) oshVar.e).b == 0) {
                            break;
                        }
                        int i7 = i5 + 1;
                        task = oshVar.d(i5, z);
                        if (task != null) {
                            break;
                        }
                        i5 = i7;
                    }
                    task = null;
                }
                if (task != null) {
                    ogwVar.a = task;
                    j3 = -1;
                    j2 = -1;
                } else {
                    while (true) {
                        Task task2 = (Task) ((ojc) oshVar.b).a;
                        j = -2;
                        if (task2 == null) {
                            break;
                        }
                        if (true != task2.h) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                        if ((i2 & i) == 0) {
                            break;
                        }
                        String str = osf.a;
                        long nanoTime = System.nanoTime() - task2.g;
                        long j5 = osf.b;
                        if (nanoTime < j5) {
                            j = j5 - nanoTime;
                            break;
                        } else if (((ojc) oshVar.b).d(task2, null)) {
                            ogwVar.a = task2;
                            j = -1;
                            break;
                        }
                    }
                    j2 = j;
                    j3 = -1;
                }
                if (j2 == j3) {
                    ogw ogwVar2 = this.f;
                    Task task3 = (Task) ogwVar2.a;
                    ogwVar2.a = null;
                    return task3;
                } else if (j2 > 0) {
                    j4 = Math.min(j4, j2);
                }
            }
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.h = j4;
        return null;
    }

    private final boolean g() {
        if (this.nextParkedWorker != osb.a) {
            return true;
        }
        return false;
    }

    public final int a(int i) {
        int i2 = this.i;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.i = i5;
        int i6 = i - 1;
        if ((i6 & i) == 0) {
            return i6 & i5;
        }
        return (Integer.MAX_VALUE & i5) % i;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Task b(boolean z) {
        Task task;
        Task e;
        Task e2;
        long j;
        Task task2;
        Task task3 = null;
        boolean z2 = true;
        if (this.e != 1) {
            osb osbVar = this.d;
            do {
                j = osbVar.h.b;
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    osh oshVar = this.a;
                    do {
                        task2 = (Task) ((ojc) oshVar.b).a;
                        if (task2 == null || !task2.h) {
                            int i = ((oja) oshVar.d).b;
                            int i2 = ((oja) oshVar.c).b;
                            while (true) {
                                if (i != i2 && ((oja) oshVar.e).b != 0) {
                                    i2--;
                                    Task d = oshVar.d(i2, true);
                                    if (d != null) {
                                        task3 = d;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                        if (task3 != null) {
                            Task task4 = (Task) this.d.j.Z();
                            if (task4 == null) {
                                return f(1);
                            }
                            return task4;
                        }
                        return task3;
                    } while (!((ojc) oshVar.b).d(task2, null));
                    task3 = task2;
                    if (task3 != null) {
                    }
                }
            } while (!osbVar.h.c(j, (-4398046511104L) + j));
            this.e = 1;
        }
        if (z) {
            int i3 = this.d.b;
            if (a(i3 + i3) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            osh oshVar2 = this.a;
            Task task5 = (Task) ((ojc) oshVar2.b).a(null);
            if (task5 == null) {
                task = oshVar2.c();
            } else {
                task = task5;
            }
            if (task == null) {
                if (!z2 && (e = e()) != null) {
                    return e;
                }
            } else {
                return task;
            }
        } else {
            Task e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return f(3);
    }

    public final void c(int i) {
        String valueOf;
        if (i == 0) {
            valueOf = "TERMINATED";
        } else {
            valueOf = String.valueOf(i);
        }
        osb osbVar = this.d;
        setName(osbVar.e + "-worker-" + valueOf);
        this.indexInArray = i;
    }

    public final boolean d(int i) {
        int i2 = this.e;
        boolean z = true;
        if (i2 != 1) {
            z = false;
        }
        if (z) {
            this.d.h.a(4398046511104L);
        }
        if (i2 != i) {
            this.e = i;
        }
        return z;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2 = false;
        loop0: while (true) {
            boolean z3 = z2;
            while (!this.d.d() && this.e != 5) {
                Task b = b(this.c);
                if (b != null) {
                    this.h = 0L;
                    this.g = 0L;
                    if (this.e == 3) {
                        boolean z4 = okk.a;
                        this.e = 2;
                    }
                    if (b.h) {
                        if (d(2)) {
                            this.d.c();
                        }
                        osb.f(b);
                        this.d.h.a(-2097152L);
                        if (this.e != 5) {
                            boolean z5 = okk.a;
                            this.e = 4;
                        }
                    } else {
                        osb.f(b);
                    }
                } else {
                    this.c = z2;
                    if (this.h != 0) {
                        if (!z3) {
                            z3 = true;
                        } else {
                            d(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.h);
                            this.h = 0L;
                        }
                    } else {
                        if (!g()) {
                            osb osbVar = this.d;
                            if (this.nextParkedWorker == osb.a) {
                                ojb ojbVar = osbVar.f;
                                while (true) {
                                    long j = ojbVar.b;
                                    int i = this.indexInArray;
                                    boolean z6 = okk.a;
                                    this.nextParkedWorker = osbVar.g.a((int) (j & 2097151));
                                    if (osbVar.f.c(j, ((2097152 + j) & (-2097152)) | i)) {
                                        break;
                                    }
                                }
                            } else {
                                z = z2;
                                z2 = z;
                            }
                        } else {
                            int i2 = -1;
                            this.b.b = -1;
                            while (g() && this.b.b == i2 && !this.d.d() && this.e != 5) {
                                d(3);
                                Thread.interrupted();
                                if (this.g == 0) {
                                    this.g = System.nanoTime() + this.d.d;
                                }
                                LockSupport.parkNanos(this.d.d);
                                if (System.nanoTime() - this.g >= 0) {
                                    this.g = 0L;
                                    osb osbVar2 = this.d;
                                    synchronized (osbVar2.g) {
                                        if (!osbVar2.d()) {
                                            if (((int) (osbVar2.h.b & 2097151)) > osbVar2.b) {
                                                if (this.b.c(i2, 1)) {
                                                    int i3 = this.indexInArray;
                                                    c(0);
                                                    osbVar2.b(this, i3, 0);
                                                    int andDecrement = (int) (ojb.a.getAndDecrement(osbVar2.h) & 2097151);
                                                    if (andDecrement != i3) {
                                                        Object a = osbVar2.g.a(andDecrement);
                                                        ogo.b(a);
                                                        CoroutineScheduler$Worker coroutineScheduler$Worker = (CoroutineScheduler$Worker) a;
                                                        osbVar2.g.b(i3, coroutineScheduler$Worker);
                                                        coroutineScheduler$Worker.c(i3);
                                                        osbVar2.b(coroutineScheduler$Worker, andDecrement, i3);
                                                    }
                                                    osbVar2.g.b(andDecrement, null);
                                                    this.e = 5;
                                                    i2 = -1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                    }
                }
            }
        }
        d(5);
    }
}
