package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hrn  reason: default package */
/* loaded from: classes.dex */
public abstract class hrn extends lzz implements mar {
    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: d */
    public final map schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return k().d(runnable, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: e */
    public final map schedule(Callable callable, long j, TimeUnit timeUnit) {
        return k().e(callable, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: f */
    public final map scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return k().f(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: g */
    public final map scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return k().g(runnable, j, j2, timeUnit);
    }

    @Override // defpackage.lzz
    protected /* bridge */ /* synthetic */ maq h() {
        throw null;
    }

    protected abstract mar k();
}
