package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: maw  reason: default package */
/* loaded from: classes.dex */
public final class maw extends mat implements mar {
    final ScheduledExecutorService a;

    public maw(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        hgz.at(scheduledExecutorService);
        this.a = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: d */
    public final map schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorService = this.a;
        mbj e = mbj.e(runnable, null);
        return new mau(e, scheduledExecutorService.schedule(e, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: e */
    public final map schedule(Callable callable, long j, TimeUnit timeUnit) {
        mbj mbjVar = new mbj(callable);
        return new mau(mbjVar, this.a.schedule(mbjVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: f */
    public final map scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mav mavVar = new mav(runnable);
        return new mau(mavVar, this.a.scheduleAtFixedRate(mavVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: g */
    public final map scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mav mavVar = new mav(runnable);
        return new mau(mavVar, this.a.scheduleWithFixedDelay(mavVar, j, j2, timeUnit));
    }
}
