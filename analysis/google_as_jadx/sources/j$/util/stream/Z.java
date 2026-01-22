package j$.util.stream;

import j$.util.Spliterator;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountedCompleter;
/* loaded from: classes2.dex */
final class Z extends CountedCompleter {
    private final AbstractC0073b a;
    private Spliterator b;
    private final long c;
    private final ConcurrentHashMap d;
    private final X e;
    private final Z f;
    private R0 g;

    /* JADX INFO: Access modifiers changed from: protected */
    public Z(AbstractC0073b abstractC0073b, Spliterator spliterator, X x) {
        super(null);
        this.a = abstractC0073b;
        this.b = spliterator;
        this.c = AbstractC0091e.g(spliterator.estimateSize());
        this.d = new ConcurrentHashMap(Math.max(16, AbstractC0091e.b() << 1));
        this.e = x;
        this.f = null;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        int pendingCount;
        Spliterator trySplit;
        Spliterator spliterator = this.b;
        long j = this.c;
        boolean z = false;
        Z z2 = this;
        while (spliterator.estimateSize() > j && (trySplit = spliterator.trySplit()) != null) {
            Z z3 = new Z(z2, trySplit, z2.f);
            Z z4 = new Z(z2, spliterator, z3);
            z2.addToPendingCount(1);
            z4.addToPendingCount(1);
            z2.d.put(z3, z4);
            if (z2.f != null) {
                z3.addToPendingCount(1);
                if (z2.d.replace(z2.f, z2, z3)) {
                    z2.addToPendingCount(-1);
                } else {
                    z3.addToPendingCount(-1);
                }
            }
            if (z) {
                spliterator = trySplit;
                z2 = z3;
                z3 = z4;
            } else {
                z2 = z4;
            }
            z = !z;
            z3.fork();
        }
        pendingCount = z2.getPendingCount();
        if (pendingCount > 0) {
            C0152q c0152q = new C0152q(21);
            AbstractC0073b abstractC0073b = z2.a;
            J0 J = abstractC0073b.J(abstractC0073b.C(spliterator), c0152q);
            z2.a.R(spliterator, J);
            z2.g = J.a();
            z2.b = null;
        }
        H.p(z2);
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        R0 r0 = this.g;
        if (r0 != null) {
            r0.forEach(this.e);
            this.g = null;
        } else {
            Spliterator spliterator = this.b;
            if (spliterator != null) {
                this.a.R(spliterator, this.e);
                this.b = null;
            }
        }
        Z z = (Z) this.d.remove(this);
        if (z != null) {
            H.p(z);
        }
    }

    Z(Z z, Spliterator spliterator, Z z2) {
        super(z);
        this.a = z.a;
        this.b = spliterator;
        this.c = z.c;
        this.d = z.d;
        this.e = z.e;
        this.f = z2;
    }
}
