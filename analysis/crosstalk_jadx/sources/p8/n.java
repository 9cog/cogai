package p8;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.t;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f12696b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "lastScheduledTask");

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f12697c = AtomicIntegerFieldUpdater.newUpdater(n.class, "producerIndex");

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f12698d = AtomicIntegerFieldUpdater.newUpdater(n.class, "consumerIndex");

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f12699e = AtomicIntegerFieldUpdater.newUpdater(n.class, "blockingTasksInBuffer");

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReferenceArray<h> f12700a = new AtomicReferenceArray<>((int) RecognitionOptions.ITF);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    private final h b(h hVar) {
        if (d() == 127) {
            return hVar;
        }
        if (hVar.f12684f.b() == 1) {
            f12699e.incrementAndGet(this);
        }
        int i10 = f12697c.get(this) & 127;
        while (this.f12700a.get(i10) != null) {
            Thread.yield();
        }
        this.f12700a.lazySet(i10, hVar);
        f12697c.incrementAndGet(this);
        return null;
    }

    private final void c(h hVar) {
        if (hVar != null) {
            if (hVar.f12684f.b() == 1) {
                f12699e.decrementAndGet(this);
            }
        }
    }

    private final int d() {
        return f12697c.get(this) - f12698d.get(this);
    }

    private final h i() {
        h andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12698d;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 - f12697c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1) && (andSet = this.f12700a.getAndSet(i11, null)) != null) {
                c(andSet);
                return andSet;
            }
        }
    }

    private final boolean j(d dVar) {
        h i10 = i();
        if (i10 == null) {
            return false;
        }
        dVar.a(i10);
        return true;
    }

    private final h k(boolean z9) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h hVar;
        do {
            atomicReferenceFieldUpdater = f12696b;
            hVar = (h) atomicReferenceFieldUpdater.get(this);
            if (hVar != null) {
                if ((hVar.f12684f.b() == 1) == z9) {
                }
            }
            int i10 = f12698d.get(this);
            int i11 = f12697c.get(this);
            while (i10 != i11) {
                if (z9 && f12699e.get(this) == 0) {
                    return null;
                }
                i11--;
                h m10 = m(i11, z9);
                if (m10 != null) {
                    return m10;
                }
            }
            return null;
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, hVar, null));
        return hVar;
    }

    private final h l(int i10) {
        int i11 = f12698d.get(this);
        int i12 = f12697c.get(this);
        boolean z9 = i10 == 1;
        while (i11 != i12) {
            if (z9 && f12699e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            h m10 = m(i11, z9);
            if (m10 != null) {
                return m10;
            }
            i11 = i13;
        }
        return null;
    }

    private final h m(int i10, boolean z9) {
        int i11 = i10 & 127;
        h hVar = this.f12700a.get(i11);
        if (hVar != null) {
            if ((hVar.f12684f.b() == 1) == z9 && k8.h.a(this.f12700a, i11, hVar, null)) {
                if (z9) {
                    f12699e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [p8.h, T, java.lang.Object] */
    private final long o(int i10, t<h> tVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? r12;
        do {
            atomicReferenceFieldUpdater = f12696b;
            r12 = (h) atomicReferenceFieldUpdater.get(this);
            if (r12 == 0) {
                return -2L;
            }
            if (((r12.f12684f.b() == 1 ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long a10 = l.f12692f.a() - r12.f12683e;
            long j10 = l.f12688b;
            if (a10 < j10) {
                return j10 - a10;
            }
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, r12, null));
        tVar.f11466e = r12;
        return -1L;
    }

    public final h a(h hVar, boolean z9) {
        if (z9) {
            return b(hVar);
        }
        h hVar2 = (h) f12696b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return b(hVar2);
    }

    public final int e() {
        return f12696b.get(this) != null ? d() + 1 : d();
    }

    public final void f(d dVar) {
        h hVar = (h) f12696b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        do {
        } while (j(dVar));
    }

    public final h g() {
        h hVar = (h) f12696b.getAndSet(this, null);
        return hVar == null ? i() : hVar;
    }

    public final h h() {
        return k(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long n(int i10, t<h> tVar) {
        T i11 = i10 == 3 ? i() : l(i10);
        if (i11 != 0) {
            tVar.f11466e = i11;
            return -1L;
        }
        return o(i10, tVar);
    }
}
