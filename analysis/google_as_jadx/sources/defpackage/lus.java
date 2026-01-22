package defpackage;

import java.util.concurrent.locks.LockSupport;
/* compiled from: PG */
/* renamed from: lus  reason: default package */
/* loaded from: classes.dex */
final class lus implements Runnable {
    final int a;
    Thread b;
    volatile Thread c;
    lur d;
    int e;
    long f;
    volatile long g;
    final /* synthetic */ lut h;
    volatile int i = 2;

    public lus(lut lutVar, int i) {
        this.h = lutVar;
        this.a = i;
    }

    private final void d() {
        if (this.h.j) {
            long j = this.f + 1;
            this.f = j;
            this.g = j;
        }
    }

    public final void a() {
        if (this.b != null) {
            this.h.f.incrementAndGet();
        }
        this.b = null;
        this.c = null;
        this.i = 3;
        this.h.o.countDown();
    }

    public final void b() {
        this.h.i.newThread(this).start();
    }

    public final void c(lur lurVar) {
        int i = this.e;
        if (i < 5) {
            lurVar.a = this.d;
            lurVar.b = this.a;
            this.d = lurVar;
            this.e = i + 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0117, code lost:
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x011a, code lost:
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        int i2;
        Thread currentThread = Thread.currentThread();
        this.b = currentThread;
        this.c = currentThread;
        if (this.h.h.get()) {
            a();
            return;
        }
        loop0: while (true) {
            lur lurVar = (lur) this.h.c.poll();
            if (lurVar != null) {
                this.h.a();
                Runnable runnable = (Runnable) lurVar.a;
                c(lurVar);
                try {
                    this.h.k.run();
                    runnable.run();
                    this.h.l.run();
                    d();
                    Thread.interrupted();
                    if (this.h.g) {
                        break;
                    }
                } catch (Error | RuntimeException e) {
                    if (this.h.h.get()) {
                        a();
                    } else {
                        b();
                    }
                    throw e;
                }
            } else {
                this.i = 2;
                lut lutVar = this.h;
                lur lurVar2 = null;
                while (true) {
                    lur lurVar3 = (lur) lutVar.p.get();
                    Object obj = lurVar3.a;
                    z = false;
                    if (obj == lut.a) {
                        int i3 = lurVar3.b;
                        if (i3 == 0) {
                            i = 3;
                            break;
                        } else if (a.s(lutVar.p, lurVar3, lutVar.n[i3 - 1])) {
                            if (lurVar2 != null) {
                                c(lurVar2);
                            }
                        }
                    } else if (obj == lut.b && (i2 = lurVar3.b) > 0) {
                        if (a.s(lutVar.p, lurVar3, lutVar.m[i2 - 1])) {
                            if (lurVar2 != null) {
                                c(lurVar2);
                            }
                        }
                    } else {
                        if (lurVar2 == null) {
                            lurVar2 = this.d;
                            if (lurVar2 == null) {
                                lurVar2 = new lur(this.h.m[0], this.a);
                            } else {
                                this.d = (lur) lurVar2.a;
                                this.e--;
                            }
                        }
                        lurVar2.a = lurVar3;
                        if (a.s(lutVar.p, lurVar3, lurVar2)) {
                            i = 2;
                            break;
                        }
                    }
                }
                i = 1;
                int i4 = i - 1;
                if (i4 != 0) {
                    if (i4 == 2) {
                        this.i = 3;
                        break;
                    }
                    while (true) {
                        LockSupport.park(this.h);
                        int i5 = this.i;
                        int i6 = i5 - 1;
                        if (i5 != 0) {
                            if (i6 != 0) {
                                if (i6 != 1) {
                                    if (i6 == 2) {
                                        break loop0;
                                    }
                                } else {
                                    z |= Thread.interrupted();
                                }
                            } else if (z) {
                                this.b.interrupt();
                            }
                        } else {
                            throw null;
                        }
                    }
                } else {
                    this.i = 1;
                }
            }
        }
    }
}
