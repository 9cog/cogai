package i8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public final class s0<T> extends n8.d0<T> {

    /* renamed from: i  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9760i = AtomicIntegerFieldUpdater.newUpdater(s0.class, "_decision");
    private volatile int _decision;

    public s0(q7.g gVar, q7.d<? super T> dVar) {
        super(gVar, dVar);
    }

    private final boolean K0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9760i;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f9760i.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean L0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9760i;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f9760i.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // n8.d0, i8.a
    protected void F0(Object obj) {
        q7.d b10;
        if (K0()) {
            return;
        }
        b10 = r7.c.b(this.f12113h);
        n8.k.c(b10, d0.a(obj, this.f12113h), null, 2, null);
    }

    public final Object J0() {
        Object c10;
        if (L0()) {
            c10 = r7.d.c();
            return c10;
        }
        Object h10 = y1.h(a0());
        if (h10 instanceof z) {
            throw ((z) h10).f9796a;
        }
        return h10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n8.d0, i8.x1
    public void s(Object obj) {
        F0(obj);
    }
}
