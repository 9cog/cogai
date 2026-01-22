package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
/* compiled from: PG */
/* renamed from: ozk  reason: default package */
/* loaded from: classes.dex */
public class ozk {
    public static final ozk j = new ozj();
    private boolean a;
    private long b;
    private long c;
    private volatile Object d;

    public void g() {
        if (!Thread.currentThread().isInterrupted()) {
            if (this.a && this.b - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    public boolean h() {
        return this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        if (r1 == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
        r1 = java.lang.Math.min(r1, j() - java.lang.System.nanoTime());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Condition condition) {
        ogo.e(condition, "condition");
        try {
            boolean h = h();
            long o = o();
            if (!h && o == 0) {
                condition.await();
                return;
            }
            if (h) {
                o = j() - System.nanoTime();
            }
            if (o > 0) {
                if (condition.awaitNanos(o) > 0) {
                    return;
                }
                throw new InterruptedIOException("timeout");
            }
            throw new InterruptedIOException("timeout");
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public long j() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline");
    }

    public ozk k() {
        this.a = false;
        return this;
    }

    public ozk l() {
        this.c = 0L;
        return this;
    }

    public ozk m(long j2) {
        this.a = true;
        this.b = j2;
        return this;
    }

    public ozk n(long j2, TimeUnit timeUnit) {
        ogo.e(timeUnit, "unit");
        if (j2 >= 0) {
            this.c = timeUnit.toNanos(j2);
            return this;
        }
        throw new IllegalArgumentException(a.as(j2, "timeout < 0: "));
    }

    public long o() {
        return this.c;
    }
}
