package n8;

import i8.r0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public final class o extends i8.g0 implements r0 {

    /* renamed from: l  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f12144l = AtomicIntegerFieldUpdater.newUpdater(o.class, "runningWorkers");

    /* renamed from: g  reason: collision with root package name */
    private final i8.g0 f12145g;

    /* renamed from: h  reason: collision with root package name */
    private final int f12146h;

    /* renamed from: i  reason: collision with root package name */
    private final /* synthetic */ r0 f12147i;

    /* renamed from: j  reason: collision with root package name */
    private final t<Runnable> f12148j;

    /* renamed from: k  reason: collision with root package name */
    private final Object f12149k;
    private volatile int runningWorkers;

    /* loaded from: classes.dex */
    private final class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private Runnable f12150e;

        public a(Runnable runnable) {
            this.f12150e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f12150e.run();
                } catch (Throwable th) {
                    i8.i0.a(q7.h.f14064e, th);
                }
                Runnable U = o.this.U();
                if (U == null) {
                    return;
                }
                this.f12150e = U;
                i10++;
                if (i10 >= 16 && o.this.f12145g.Q(o.this)) {
                    o.this.f12145g.P(o.this, this);
                    return;
                }
            }
        }
    }

    public o(i8.g0 g0Var, int i10) {
        this.f12145g = g0Var;
        this.f12146h = i10;
        r0 r0Var = g0Var instanceof r0 ? (r0) g0Var : null;
        this.f12147i = r0Var == null ? i8.p0.a() : r0Var;
        this.f12148j = new t<>(false);
        this.f12149k = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable U() {
        while (true) {
            Runnable d10 = this.f12148j.d();
            if (d10 != null) {
                return d10;
            }
            synchronized (this.f12149k) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12144l;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f12148j.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    private final boolean V() {
        boolean z9;
        synchronized (this.f12149k) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12144l;
            if (atomicIntegerFieldUpdater.get(this) >= this.f12146h) {
                z9 = false;
            } else {
                atomicIntegerFieldUpdater.incrementAndGet(this);
                z9 = true;
            }
        }
        return z9;
    }

    @Override // i8.g0
    public void P(q7.g gVar, Runnable runnable) {
        Runnable U;
        this.f12148j.a(runnable);
        if (f12144l.get(this) >= this.f12146h || !V() || (U = U()) == null) {
            return;
        }
        this.f12145g.P(this, new a(U));
    }
}
