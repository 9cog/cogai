package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes2.dex */
abstract class U3 {
    protected final Spliterator a;
    protected final boolean b;
    protected final int c;
    private final long d;
    private final AtomicLong e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public U3(Spliterator spliterator, long j, long j2) {
        this.a = spliterator;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        this.b = i < 0;
        this.d = i >= 0 ? j2 : 0L;
        this.c = 128;
        this.e = new AtomicLong(i >= 0 ? j + j2 : j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long b(long j) {
        AtomicLong atomicLong;
        long j2;
        boolean z;
        long min;
        do {
            atomicLong = this.e;
            j2 = atomicLong.get();
            z = this.b;
            if (j2 == 0) {
                if (!z) {
                    return 0L;
                }
                return j;
            }
            min = Math.min(j2, j);
            if (min <= 0) {
                break;
            }
        } while (!atomicLong.compareAndSet(j2, j2 - min));
        if (z) {
            return Math.max(j - min, 0L);
        }
        long j3 = this.d;
        if (j2 > j3) {
            return Math.max(min - (j2 - j3), 0L);
        }
        return min;
    }

    protected abstract Spliterator c(Spliterator spliterator);

    public final int characteristics() {
        return this.a.characteristics() & (-16465);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final T3 d() {
        if (this.e.get() > 0) {
            return T3.MAYBE_MORE;
        }
        if (this.b) {
            return T3.UNLIMITED;
        }
        return T3.NO_MORE;
    }

    public final long estimateSize() {
        return this.a.estimateSize();
    }

    /* renamed from: trySplit  reason: collision with other method in class */
    public final Spliterator m36trySplit() {
        Spliterator trySplit;
        if (this.e.get() == 0 || (trySplit = this.a.trySplit()) == null) {
            return null;
        }
        return c(trySplit);
    }

    /* renamed from: trySplit  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.Z m38trySplit() {
        return (j$.util.Z) m36trySplit();
    }

    /* renamed from: trySplit  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Spliterator.OfInt m35trySplit() {
        return (Spliterator.OfInt) m36trySplit();
    }

    /* renamed from: trySplit  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.W m37trySplit() {
        return (j$.util.W) m36trySplit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public U3(Spliterator spliterator, U3 u3) {
        this.a = spliterator;
        this.b = u3.b;
        this.e = u3.e;
        this.d = u3.d;
        this.c = u3.c;
    }

    public /* bridge */ /* synthetic */ j$.util.P trySplit() {
        return (j$.util.P) m36trySplit();
    }
}
