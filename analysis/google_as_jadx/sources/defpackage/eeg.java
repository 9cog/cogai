package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: eeg  reason: default package */
/* loaded from: classes.dex */
public final class eeg implements mar {
    private final mar a;
    private final eem b;

    public eeg(mar marVar, eem eemVar) {
        ogo.e(marVar, "executor");
        this.a = marVar;
        this.b = eemVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.Future, java.lang.Object, man] */
    @Override // java.util.concurrent.ExecutorService
    /* renamed from: a */
    public final man submit(Runnable runnable) {
        ogo.e(runnable, "task");
        ?? submit = this.a.submit(runnable);
        ogo.d(submit, "submit(...)");
        this.b.g(runnable, submit);
        ogo.d(submit, "processTask(...)");
        return submit;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        ogo.e(timeUnit, "unit");
        return this.a.awaitTermination(j, timeUnit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.Future, java.lang.Object, man] */
    @Override // java.util.concurrent.ExecutorService
    /* renamed from: b */
    public final man submit(Callable callable) {
        ogo.e(callable, "task");
        ?? submit = this.a.submit(callable);
        ogo.d(submit, "submit(...)");
        this.b.h(callable, submit);
        ogo.d(submit, "processTask(...)");
        return submit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.concurrent.Future, java.lang.Object, man] */
    @Override // java.util.concurrent.ExecutorService
    /* renamed from: c */
    public final man submit(Runnable runnable, Object obj) {
        ogo.e(runnable, "task");
        ?? submit = this.a.submit(runnable, obj);
        ogo.d(submit, "submit(...)");
        this.b.g(runnable, submit);
        ogo.d(submit, "processTask(...)");
        return submit;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: d */
    public final map schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ogo.e(runnable, "command");
        ogo.e(timeUnit, "unit");
        map d = this.a.d(runnable, j, timeUnit);
        ogo.d(d, "schedule(...)");
        this.b.g(runnable, d);
        ogo.d(d, "processTask(...)");
        return d;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: e */
    public final map schedule(Callable callable, long j, TimeUnit timeUnit) {
        ogo.e(callable, "callable");
        ogo.e(timeUnit, "unit");
        map e = this.a.e(callable, j, timeUnit);
        ogo.d(e, "schedule(...)");
        this.b.h(callable, e);
        ogo.d(e, "processTask(...)");
        return e;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ogo.e(runnable, "command");
        submit(runnable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: f */
    public final map scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ogo.e(runnable, "command");
        ogo.e(timeUnit, "unit");
        map f = this.a.f(runnable, j, j2, timeUnit);
        ogo.d(f, "scheduleAtFixedRate(...)");
        this.b.g(runnable, f);
        ogo.d(f, "processTask(...)");
        return f;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: g */
    public final map scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ogo.e(runnable, "command");
        ogo.e(timeUnit, "unit");
        map g = this.a.g(runnable, j, j2, timeUnit);
        ogo.d(g, "scheduleWithFixedDelay(...)");
        this.b.g(runnable, g);
        ogo.d(g, "processTask(...)");
        return g;
    }

    @Override // java.util.concurrent.ExecutorService, defpackage.maq
    public final List invokeAll(Collection collection) {
        ogo.e(collection, "tasks");
        List invokeAll = this.a.invokeAll(collection);
        if (true != (invokeAll instanceof List)) {
            invokeAll = null;
        }
        if (invokeAll != null) {
            for (ocb ocbVar : obr.av(collection, invokeAll)) {
                this.b.h((Callable) ocbVar.a, (man) ocbVar.b);
            }
            return invokeAll;
        }
        throw new IllegalStateException("Expected to have a List<ListenableFuture<T>>");
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection) {
        ogo.e(collection, "tasks");
        ArrayList arrayList = new ArrayList(obr.aC(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(this.b.e((Callable) it.next())));
        }
        Object invokeAny = this.a.invokeAny(collection);
        for (ocb ocbVar : obr.av(collection, arrayList)) {
            Callable callable = (Callable) ocbVar.a;
            if (((Boolean) ocbVar.b).booleanValue()) {
                this.b.b(callable);
            }
        }
        return invokeAny;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        List shutdownNow = this.a.shutdownNow();
        ogo.d(shutdownNow, "shutdownNow(...)");
        return shutdownNow;
    }

    @Override // java.util.concurrent.ExecutorService, defpackage.maq
    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        ogo.e(collection, "tasks");
        ogo.e(timeUnit, "unit");
        List invokeAll = this.a.invokeAll(collection, j, timeUnit);
        if (true != (invokeAll instanceof List)) {
            invokeAll = null;
        }
        if (invokeAll != null) {
            for (ocb ocbVar : obr.av(collection, invokeAll)) {
                this.b.h((Callable) ocbVar.a, (man) ocbVar.b);
            }
            return invokeAll;
        }
        throw new IllegalStateException("Expected to have a List<ListenableFuture<T>>");
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        ogo.e(collection, "tasks");
        ogo.e(timeUnit, "unit");
        ArrayList arrayList = new ArrayList(obr.aC(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(this.b.e((Callable) it.next())));
        }
        Object invokeAny = this.a.invokeAny(collection, j, timeUnit);
        for (ocb ocbVar : obr.av(collection, arrayList)) {
            Callable callable = (Callable) ocbVar.a;
            if (((Boolean) ocbVar.b).booleanValue()) {
                this.b.b(callable);
            }
        }
        return invokeAny;
    }
}
