package x5;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public class o {

    /* renamed from: b  reason: collision with root package name */
    private boolean f16391b;

    /* renamed from: a  reason: collision with root package name */
    private final Object f16390a = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final Queue f16392c = new ArrayDeque();

    /* renamed from: d  reason: collision with root package name */
    private final AtomicReference f16393d = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        synchronized (this.f16390a) {
            if (this.f16392c.isEmpty()) {
                this.f16391b = false;
                return;
            }
            i0 i0Var = (i0) this.f16392c.remove();
            e(i0Var.f16356a, i0Var.f16357b);
        }
    }

    private final void e(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable() { // from class: x5.g0
                @Override // java.lang.Runnable
                public final void run() {
                    o oVar = o.this;
                    Runnable runnable2 = runnable;
                    k0 k0Var = new k0(oVar, null);
                    try {
                        runnable2.run();
                        k0Var.close();
                    } catch (Throwable th) {
                        try {
                            k0Var.close();
                        } catch (Throwable th2) {
                            try {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            d();
        }
    }

    public void a(Executor executor, Runnable runnable) {
        synchronized (this.f16390a) {
            if (this.f16391b) {
                this.f16392c.add(new i0(executor, runnable, null));
                return;
            }
            this.f16391b = true;
            e(executor, runnable);
        }
    }
}
