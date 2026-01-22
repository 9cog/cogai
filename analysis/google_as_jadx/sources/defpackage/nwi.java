package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nwi  reason: default package */
/* loaded from: classes.dex */
public final class nwi implements Executor, Runnable {
    private static final Logger b = Logger.getLogger(nwi.class.getName());
    private static final nwf c;
    private final Executor d;
    private final Queue e = new ConcurrentLinkedQueue();
    public volatile int a = 0;

    static {
        nwf nwhVar;
        try {
            nwhVar = new nwg(AtomicIntegerFieldUpdater.newUpdater(nwi.class, "a"));
        } catch (Throwable th) {
            b.logp(Level.SEVERE, "io.grpc.internal.SerializingExecutor", "getAtomicHelper", "FieldUpdaterAtomicHelper failed", th);
            nwhVar = new nwh();
        }
        c = nwhVar;
    }

    public nwi(Executor executor) {
        a.x(executor, "'executor' must not be null.");
        this.d = executor;
    }

    private final void a(Runnable runnable) {
        if (c.a(this)) {
            try {
                this.d.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.e.remove(runnable);
                }
                c.b(this);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        a.x(runnable, "'r' must not be null.");
        this.e.add(runnable);
        a(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        try {
            Executor executor = this.d;
            while (executor == this.d && (runnable = (Runnable) this.e.poll()) != null) {
                try {
                    runnable.run();
                } catch (RuntimeException e) {
                    Logger logger = b;
                    Level level = Level.SEVERE;
                    String obj = runnable.toString();
                    logger.logp(level, "io.grpc.internal.SerializingExecutor", "run", "Exception while executing runnable " + obj, (Throwable) e);
                }
            }
            c.b(this);
            if (!this.e.isEmpty()) {
                a(null);
            }
        } catch (Throwable th) {
            c.b(this);
            throw th;
        }
    }
}
