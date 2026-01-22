package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: oyh  reason: default package */
/* loaded from: classes.dex */
public class oyh extends ozk {
    public static final ReentrantLock b;
    public static final Condition c;
    public static final long d;
    public static final long e;
    public static oyh f;
    public int g;
    public oyh h;
    public long i;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        b = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        ogo.d(newCondition, "newCondition(...)");
        c = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        d = millis;
        e = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final long c(long j) {
        return this.i - j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IOException d(IOException iOException) {
        throw null;
    }

    public final void e() {
        oyh oyhVar;
        long o = o();
        int i = (o > 0L ? 1 : (o == 0L ? 0 : -1));
        boolean h = h();
        if (i == 0) {
            if (h) {
                o = 0;
            } else {
                return;
            }
        }
        ReentrantLock reentrantLock = b;
        reentrantLock.lock();
        try {
            if (this.g == 0) {
                this.g = 1;
                if (f == null) {
                    f = new oyh();
                    new oye().start();
                }
                long nanoTime = System.nanoTime();
                int i2 = (o > 0L ? 1 : (o == 0L ? 0 : -1));
                if (i2 != 0 && h) {
                    this.i = Math.min(o, j() - nanoTime) + nanoTime;
                } else if (i2 != 0) {
                    this.i = o + nanoTime;
                } else if (h) {
                    this.i = j();
                } else {
                    throw new AssertionError();
                }
                long c2 = c(nanoTime);
                oyh oyhVar2 = f;
                ogo.b(oyhVar2);
                while (true) {
                    oyhVar = oyhVar2.h;
                    if (oyhVar == null || c2 < oyhVar.c(nanoTime)) {
                        break;
                    }
                    oyhVar2 = oyhVar;
                }
                this.h = oyhVar;
                oyhVar2.h = this;
                if (oyhVar2 == f) {
                    c.signal();
                }
                return;
            }
            throw new IllegalStateException("Unbalanced enter/exit");
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean f() {
        ReentrantLock reentrantLock = b;
        reentrantLock.lock();
        try {
            int i = this.g;
            boolean z = false;
            this.g = 0;
            if (i != 1) {
                if (i == 2) {
                    z = true;
                }
                return z;
            }
            oyh oyhVar = f;
            while (oyhVar != null) {
                oyh oyhVar2 = oyhVar.h;
                if (oyhVar2 == this) {
                    oyhVar.h = this.h;
                    this.h = null;
                    return false;
                }
                oyhVar = oyhVar2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
    }
}
