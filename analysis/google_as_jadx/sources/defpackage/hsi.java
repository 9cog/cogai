package defpackage;

import android.os.Process;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;
/* compiled from: PG */
/* renamed from: hsi  reason: default package */
/* loaded from: classes.dex */
public final class hsi {
    public int a = -1;
    public final AtomicLong b = new AtomicLong(gsc.g(false, false, false, -21, -21, -21, 0));
    private final Thread c;

    public hsi(Thread thread) {
        this.c = thread;
    }

    public final void a(int i) {
        long j;
        do {
            j = this.b.get();
            int d = hsh.d(j);
            if (hsh.f(j)) {
                if (hsh.g(j)) {
                    if (d != i) {
                        Process.setThreadPriority(this.a, d);
                        i = d;
                    }
                } else {
                    int a = hsd.a(d);
                    if (a != hsd.a(i)) {
                        this.c.setPriority(a);
                    }
                }
            } else {
                throw new IllegalStateException("Unexpected not set, saw " + ("State{started=" + hsh.g(j) + ", setting=" + hsh.f(j) + ", pool=" + hsh.c(j) + ", local=" + hsh.b(j) + ", inherited=" + hsh.a(j) + "}") + " " + Long.toBinaryString(j));
            }
        } while (!this.b.compareAndSet(j, hsh.h(j, false, false, false, 0, 121)));
        if (hsh.e(j)) {
            LockSupport.unpark(this.c);
        }
    }

    public final void b() {
        AtomicLong atomicLong;
        long j;
        do {
            atomicLong = this.b;
            j = atomicLong.get();
        } while (!atomicLong.compareAndSet(j, hsh.h(j, false, false, hsh.f(j), 0, 122)));
        if (hsh.f(j)) {
            boolean z = false;
            while (true) {
                try {
                    LockSupport.park(this);
                    if (!hsh.e(this.b.get())) {
                        break;
                    }
                    z |= Thread.interrupted();
                } catch (Throwable th) {
                    if (z) {
                        this.c.interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                this.c.interrupt();
            }
        }
    }

    public final String toString() {
        String name = this.c.getName();
        int i = this.a;
        return name + " " + i;
    }
}
