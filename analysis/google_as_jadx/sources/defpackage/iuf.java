package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iuf  reason: default package */
/* loaded from: classes.dex */
public final class iuf {
    public final iuh a;
    public final iug b;
    public long c = 0;

    public iuf(iuh iuhVar, iug iugVar) {
        this.a = iuhVar;
        this.b = iugVar;
    }

    public final void a(imh imhVar, Object obj) {
        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/DownloadJob", "finishJob", 161, "DownloadJob.java")).F("<==== Finishing job %s, %d ms. elapsed since start", imhVar, SystemClock.elapsedRealtime() - this.c);
        ilh.a();
        imhVar.toString();
        this.b.a(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(final imh imhVar, final boolean z, final Object obj) {
        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/DownloadJob", "onStartJob", 45, "DownloadJob.java")).v("====> Starting job %s", imhVar);
        this.c = SystemClock.elapsedRealtime();
        ilh.a();
        imhVar.toString();
        ilh.a();
        imhVar.toString();
        iuh iuhVar = this.a;
        final ivr ivrVar = iuhVar.a;
        final idq idqVar = iuhVar.e;
        Callable callable = new Callable() { // from class: iuc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ivo ivoVar;
                final iuf iufVar = iuf.this;
                long elapsedRealtime = SystemClock.elapsedRealtime() - iufVar.c;
                final imh imhVar2 = imhVar;
                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/DownloadJob", "onStartJob", 73, "DownloadJob.java")).F("Job %s starting work, %d ms. elapsed since job start", imhVar2, elapsedRealtime);
                if (z) {
                    final Object obj2 = obj;
                    Runnable runnable = new Runnable() { // from class: iub
                        @Override // java.lang.Runnable
                        public final void run() {
                            iuf.this.a(imhVar2, obj2);
                        }
                    };
                    nfu nfuVar = new nfu(null);
                    iuh iuhVar2 = iufVar.a;
                    nfuVar.d = iuhVar2.a;
                    nfuVar.c = iuhVar2.c;
                    nfuVar.a = iuhVar2.e;
                    nfuVar.g = iuhVar2.b;
                    nfuVar.e = imhVar2;
                    nfuVar.b = runnable;
                    nfuVar.f = iuhVar2.d;
                    ivo ivoVar2 = new ivo(nfuVar);
                    iufVar.b.b(obj2);
                    ivoVar = ivoVar2;
                } else {
                    ivoVar = null;
                }
                ivl.b(ivrVar, idqVar, ivoVar, System.currentTimeMillis(), "job start");
                return null;
            }
        };
        mar marVar = iuhVar.c;
        gsc.l(lxz.h(marVar.b(callable), Throwable.class, new lzc() { // from class: iud
            @Override // defpackage.lzc
            public final man a(Object obj2) {
                boolean z2 = z;
                imh imhVar2 = imhVar;
                Throwable th = (Throwable) obj2;
                if (z2) {
                    iuf.this.a(imhVar2, obj);
                }
                ((lpe) ((lpe) ((lpe) ilj.a.g()).i(th)).j("com/google/android/libraries/micore/superpacks/scheduling/DownloadJob", "onStartJob", 109, "DownloadJob.java")).v("DownloadJob#onStartJob: failure for %s", imhVar2);
                return mgb.I(null);
            }
        }, marVar), new Callable() { // from class: iue
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (!z) {
                    Object obj2 = obj;
                    iuf.this.a(imhVar, obj2);
                }
                return mgb.I(null);
            }
        }, marVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    public final void c(imh imhVar) {
        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/DownloadJob", "onStopJob", 129, "DownloadJob.java")).F("<<<<< Stopping job %s, %d ms. elapsed since start", imhVar, SystemClock.elapsedRealtime() - this.c);
        ilh.a();
        imhVar.toString();
        synchronized (ivl.b) {
            izc izcVar = ivl.f;
            izcVar.b.remove(imhVar);
            for (ity ityVar : izcVar.c(imhVar)) {
                ityVar.a(itq.JOB_STOPPED, (ilm) izcVar.a);
            }
        }
    }
}
