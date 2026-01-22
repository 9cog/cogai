package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: da  reason: default package */
/* loaded from: classes.dex */
public final class da implements Executor {
    final Executor b;
    Runnable c;
    private final Object d = new Object();
    final Queue a = new ArrayDeque();

    public da(Executor executor) {
        this.b = executor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a() {
        synchronized (this.d) {
            Runnable runnable = (Runnable) this.a.poll();
            this.c = runnable;
            if (runnable != null) {
                this.b.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        synchronized (this.d) {
            this.a.add(new Runnable() { // from class: cz
                @Override // java.lang.Runnable
                public final void run() {
                    da daVar = da.this;
                    try {
                        runnable.run();
                    } finally {
                        daVar.a();
                    }
                }
            });
            if (this.c == null) {
                a();
            }
        }
    }
}
