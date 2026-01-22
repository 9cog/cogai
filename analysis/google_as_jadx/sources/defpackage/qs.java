package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: qs  reason: default package */
/* loaded from: classes.dex */
public final class qs implements man {
    final WeakReference a;
    public final qn b = new qr(this);

    public qs(qo qoVar) {
        this.a = new WeakReference(qoVar);
    }

    public final boolean a(Throwable th) {
        qh qhVar = new qh(th);
        qe qeVar = qn.b;
        qn qnVar = this.b;
        if (qeVar.d(qnVar, null, qhVar)) {
            qn.d(qnVar);
            return true;
        }
        return false;
    }

    @Override // defpackage.man
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        qo qoVar = (qo) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && qoVar != null) {
            qoVar.a = null;
            qoVar.b = null;
            qoVar.c.e(null);
            return true;
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}
