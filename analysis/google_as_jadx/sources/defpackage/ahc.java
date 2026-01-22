package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ahc  reason: default package */
/* loaded from: classes.dex */
public final class ahc implements Executor {
    private final Executor a;
    private Runnable c;
    private final ArrayDeque b = new ArrayDeque();
    private final Object d = new Object();

    public ahc(Executor executor) {
        this.a = executor;
    }

    public final void a() {
        synchronized (this.d) {
            Object poll = this.b.poll();
            Runnable runnable = (Runnable) poll;
            this.c = runnable;
            if (poll != null) {
                this.a.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        ogo.e(runnable, "command");
        synchronized (this.d) {
            this.b.offer(new Runnable() { // from class: ahb
                @Override // java.lang.Runnable
                public final void run() {
                    Runnable runnable2 = runnable;
                    ahc ahcVar = this;
                    try {
                        runnable2.run();
                    } finally {
                        ahcVar.a();
                    }
                }
            });
            if (this.c == null) {
                a();
            }
        }
    }
}
