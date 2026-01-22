package defpackage;

import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hrg  reason: default package */
/* loaded from: classes.dex */
public final class hrg implements Runnable {
    final Runnable a = this;
    final /* synthetic */ Runnable b;
    final /* synthetic */ mbc c;
    final /* synthetic */ hri d;
    final /* synthetic */ long e;
    final /* synthetic */ TimeUnit f;
    final /* synthetic */ hrk g;

    public hrg(hrk hrkVar, Runnable runnable, mbc mbcVar, hri hriVar, long j, TimeUnit timeUnit) {
        this.b = runnable;
        this.c = mbcVar;
        this.d = hriVar;
        this.e = j;
        this.f = timeUnit;
        this.g = hrkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final Runnable runnable = this.b;
        final mbc mbcVar = this.c;
        final hri hriVar = this.d;
        final long j = this.e;
        final TimeUnit timeUnit = this.f;
        this.g.execute(new Runnable() { // from class: hrf
            @Override // java.lang.Runnable
            public final void run() {
                long j2 = j;
                hrg hrgVar = hrg.this;
                Runnable runnable2 = runnable;
                mbc mbcVar2 = mbcVar;
                hri hriVar2 = hriVar;
                TimeUnit timeUnit2 = timeUnit;
                try {
                    runnable2.run();
                    if (!mbcVar2.isDone()) {
                        map d = hrgVar.g.a.d(hrgVar.a, j2, timeUnit2);
                        hriVar2.a = d;
                        if (hriVar2.isDone()) {
                            d.cancel(false);
                        }
                    }
                } catch (Throwable th) {
                    mbcVar2.n(th);
                }
            }
        });
    }
}
