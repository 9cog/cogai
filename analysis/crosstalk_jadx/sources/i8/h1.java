package i8;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
/* loaded from: classes.dex */
public final class h1 extends g1 implements r0 {

    /* renamed from: h  reason: collision with root package name */
    private final Executor f9728h;

    public h1(Executor executor) {
        this.f9728h = executor;
        n8.c.a(T());
    }

    private final void S(q7.g gVar, RejectedExecutionException rejectedExecutionException) {
        u1.c(gVar, f1.a("The task was rejected", rejectedExecutionException));
    }

    @Override // i8.g0
    public void P(q7.g gVar, Runnable runnable) {
        try {
            Executor T = T();
            c.a();
            T.execute(runnable);
        } catch (RejectedExecutionException e10) {
            c.a();
            S(gVar, e10);
            w0.b().P(gVar, runnable);
        }
    }

    public Executor T() {
        return this.f9728h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor T = T();
        ExecutorService executorService = T instanceof ExecutorService ? (ExecutorService) T : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof h1) && ((h1) obj).T() == T();
    }

    public int hashCode() {
        return System.identityHashCode(T());
    }

    @Override // i8.g0
    public String toString() {
        return T().toString();
    }
}
