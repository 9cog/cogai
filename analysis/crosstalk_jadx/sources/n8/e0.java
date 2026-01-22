package n8;

import i8.d2;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import n8.e0;
/* loaded from: classes.dex */
public abstract class e0<S extends e0<S>> extends e<S> implements d2 {

    /* renamed from: h  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f12116h = AtomicIntegerFieldUpdater.newUpdater(e0.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    /* renamed from: g  reason: collision with root package name */
    public final long f12117g;

    public e0(long j10, S s9, int i10) {
        super(s9);
        this.f12117g = j10;
        this.cleanedAndPointers = i10 << 16;
    }

    @Override // n8.e
    public boolean h() {
        return f12116h.get(this) == n() && !i();
    }

    public final boolean m() {
        return f12116h.addAndGet(this, -65536) == n() && !i();
    }

    public abstract int n();

    public abstract void o(int i10, Throwable th, q7.g gVar);

    public final void p() {
        if (f12116h.incrementAndGet(this) == n()) {
            k();
        }
    }

    public final boolean q() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12116h;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (!(i10 != n() || i())) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }
}
