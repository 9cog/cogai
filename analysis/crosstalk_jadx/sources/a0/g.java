package a0;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import w0.h;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g implements Executor {

    /* renamed from: f  reason: collision with root package name */
    private final Executor f23f;

    /* renamed from: e  reason: collision with root package name */
    final Deque<Runnable> f22e = new ArrayDeque();

    /* renamed from: g  reason: collision with root package name */
    private final b f24g = new b();

    /* renamed from: h  reason: collision with root package name */
    c f25h = c.IDLE;

    /* renamed from: i  reason: collision with root package name */
    long f26i = 0;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Runnable f27e;

        a(Runnable runnable) {
            this.f27e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27e.run();
        }
    }

    /* loaded from: classes.dex */
    final class b implements Runnable {
        b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
            if (r1 == false) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
            java.lang.Thread.currentThread().interrupt();
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
            x.r0.d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a() {
            boolean z9 = false;
            boolean z10 = false;
            while (true) {
                try {
                    synchronized (g.this.f22e) {
                        if (!z9) {
                            g gVar = g.this;
                            c cVar = gVar.f25h;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                gVar.f26i++;
                                gVar.f25h = cVar2;
                                z9 = true;
                            }
                        }
                        Runnable poll = g.this.f22e.poll();
                        if (poll == null) {
                            g.this.f25h = c.IDLE;
                        }
                    }
                    if (z10) {
                        return;
                    }
                    return;
                } finally {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a();
            } catch (Error e10) {
                synchronized (g.this.f22e) {
                    g.this.f25h = c.IDLE;
                    throw e10;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Executor executor) {
        this.f23f = (Executor) h.k(executor);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        h.k(runnable);
        synchronized (this.f22e) {
            c cVar2 = this.f25h;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f26i;
                a aVar = new a(runnable);
                this.f22e.add(aVar);
                c cVar3 = c.QUEUING;
                this.f25h = cVar3;
                try {
                    this.f23f.execute(this.f24g);
                    if (this.f25h != cVar3) {
                        return;
                    }
                    synchronized (this.f22e) {
                        if (this.f26i == j10 && this.f25h == cVar3) {
                            this.f25h = cVar;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f22e) {
                        c cVar4 = this.f25h;
                        if ((cVar4 != c.IDLE && cVar4 != c.QUEUING) || !this.f22e.removeLastOccurrence(aVar)) {
                            r0 = false;
                        }
                        if (!(e10 instanceof RejectedExecutionException) || r0) {
                            throw e10;
                        }
                    }
                    return;
                }
            }
            this.f22e.add(runnable);
        }
    }
}
