package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: mao  reason: default package */
/* loaded from: classes.dex */
public final class mao extends FutureTask implements man {
    private final lzn a;

    public mao(Runnable runnable) {
        super(runnable, null);
        this.a = new lzn();
    }

    @Override // defpackage.man
    public final void c(Runnable runnable, Executor executor) {
        a.x(executor, "Executor was null.");
        lzn lznVar = this.a;
        synchronized (lznVar) {
            if (!lznVar.b) {
                lznVar.a = new lzm(runnable, executor, lznVar.a);
            } else {
                lzn.a(runnable, executor);
            }
        }
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        lzn lznVar = this.a;
        synchronized (lznVar) {
            if (lznVar.b) {
                return;
            }
            lznVar.b = true;
            lzm lzmVar = lznVar.a;
            lzm lzmVar2 = null;
            lznVar.a = null;
            while (lzmVar != null) {
                lzm lzmVar3 = lzmVar.c;
                lzmVar.c = lzmVar2;
                lzmVar2 = lzmVar;
                lzmVar = lzmVar3;
            }
            while (lzmVar2 != null) {
                lzn.a(lzmVar2.a, lzmVar2.b);
                lzmVar2 = lzmVar2.c;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (nanos <= 2147483647999999999L) {
            return super.get(j, timeUnit);
        }
        return super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }

    public mao(Callable callable) {
        super(callable);
        this.a = new lzn();
    }
}
