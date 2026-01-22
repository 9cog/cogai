package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: dwy  reason: default package */
/* loaded from: classes.dex */
public final class dwy {
    private static final Executor b;
    public static final lph a = fkx.a;
    private static final ndp c = new ndp();

    static {
        nhh nhhVar = new nhh(null, null);
        nhhVar.h("aiai-bounded-exs-%d");
        nhhVar.i(5);
        b = Executors.newSingleThreadExecutor(nhh.j(nhhVar));
    }

    public static mar a(String str, int i) {
        nhh nhhVar = new nhh(null, null);
        nhhVar.c = new dvo(str, i);
        nhhVar.h(str);
        nhhVar.i(i);
        return j(new duq(nhh.j(nhhVar)), str);
    }

    public static void b(Runnable runnable, Throwable th) {
        if (th == null && (runnable instanceof Future)) {
            Future future = (Future) runnable;
            if (future.isDone()) {
                try {
                    mgb.P(future);
                } catch (CancellationException unused) {
                } catch (ExecutionException e) {
                    th = e.getCause();
                }
            }
        }
        if (th != null) {
            ((lpe) ((lpe) ((lpe) a.g()).i(th)).j("com/google/android/apps/miphone/aiai/common/AiAiExecutors", "onAfterExecute", 636, "AiAiExecutors.java")).v("Uncaught exception from thread %s", Thread.currentThread().getName());
        }
    }

    public static void c(Runnable runnable, Executor executor, String str) {
        executor.execute(new dvn(runnable, str, 1));
    }

    public static void d(Executor executor, Runnable runnable) {
        c(runnable, executor, "autofill");
    }

    public static void e(Runnable runnable) {
        c(runnable, dvz.a, "minPriorityShared");
    }

    public static void f(Runnable runnable) {
        c(runnable, dwa.a, "normPriorityShared");
    }

    public static void g(Runnable runnable) {
        c(runnable, dwj.a, "screenContent");
    }

    public static void h(Runnable runnable) {
        c(runnable, dwr.a, "textclassifier");
    }

    public static mar i(String str, int i, int i2) {
        nhh nhhVar = new nhh(null, null);
        nhhVar.c = new dvo(str, i);
        nhhVar.h(str);
        nhhVar.i(i);
        dur durVar = new dur(i2, nhh.j(nhhVar));
        durVar.setKeepAliveTime(60L, TimeUnit.SECONDS);
        durVar.allowCoreThreadTimeOut(true);
        return j(durVar, str);
    }

    private static mar j(ScheduledExecutorService scheduledExecutorService, String str) {
        mar C = mgb.C(scheduledExecutorService);
        Object obj = c.a;
        return new eeg(C, new eeo(b, ees.a, str));
    }
}
