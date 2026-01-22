package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hrk  reason: default package */
/* loaded from: classes.dex */
public final class hrk extends lzz implements mar {
    public static final /* synthetic */ int b = 0;
    public final mar a;
    private final maq c;

    public hrk(maq maqVar, mar marVar) {
        this.c = maqVar;
        this.a = marVar;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: d */
    public final map schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        mao maoVar = new mao(runnable);
        if (j <= 0) {
            return new hrj(this.c.a(runnable), System.nanoTime());
        }
        return new hri(maoVar, this.a.d(new hre(this, maoVar, 1), j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: e */
    public final map schedule(Callable callable, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            return new hrj(this.c.b(callable), System.nanoTime());
        }
        mao maoVar = new mao(callable);
        return new hri(maoVar, this.a.d(new hre(this, maoVar, 0), j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: f */
    public final map scheduleAtFixedRate(final Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        final mbb mbbVar = new mbb(this);
        final mbc mbcVar = new mbc();
        return new hri(mbcVar, this.a.f(new Runnable() { // from class: hrd
            @Override // java.lang.Runnable
            public final void run() {
                int i = hrk.b;
                final Runnable runnable2 = runnable;
                final mbc mbcVar2 = mbcVar;
                mbbVar.execute(new Runnable() { // from class: hrc
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2 = hrk.b;
                        try {
                            runnable2.run();
                        } catch (Throwable th) {
                            mbcVar2.n(th);
                        }
                    }
                });
            }
        }, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: g */
    public final map scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mbc mbcVar = new mbc();
        hri hriVar = new hri(mbcVar, null);
        hriVar.a = this.a.d(new hrg(this, runnable, mbcVar, hriVar, j2, timeUnit), j, timeUnit);
        return hriVar;
    }

    @Override // defpackage.lzz
    public final maq h() {
        return this.c;
    }

    @Override // defpackage.lfv
    public final /* synthetic */ Object i() {
        return this.c;
    }

    @Override // defpackage.lzz, defpackage.lzv
    public final /* synthetic */ ExecutorService j() {
        return this.c;
    }
}
