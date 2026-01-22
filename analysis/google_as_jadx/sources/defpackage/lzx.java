package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: lzx  reason: default package */
/* loaded from: classes.dex */
public abstract class lzx extends lfv implements Future, man {
    @Override // defpackage.man
    public final void c(Runnable runnable, Executor executor) {
        h().c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return j().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return j().get();
    }

    protected abstract man h();

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return j().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return j().isDone();
    }

    protected /* bridge */ /* synthetic */ Future j() {
        throw null;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return j().get(j, timeUnit);
    }
}
