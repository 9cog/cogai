package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
/* renamed from: j$.util.stream.a0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0068a0 extends CountedCompleter {
    private Spliterator a;
    private final InterfaceC0199z2 b;
    private final AbstractC0073b c;
    private long d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0068a0(AbstractC0073b abstractC0073b, Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2) {
        super(null);
        this.b = interfaceC0199z2;
        this.c = abstractC0073b;
        this.a = spliterator;
        this.d = 0L;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.a;
        long estimateSize = spliterator.estimateSize();
        long j = this.d;
        if (j == 0) {
            j = AbstractC0091e.g(estimateSize);
            this.d = j;
        }
        boolean w = EnumC0165s3.SHORT_CIRCUIT.w(this.c.G());
        InterfaceC0199z2 interfaceC0199z2 = this.b;
        boolean z = false;
        C0068a0 c0068a0 = this;
        while (true) {
            if (w && interfaceC0199z2.n()) {
                break;
            } else if (estimateSize <= j || (trySplit = spliterator.trySplit()) == null) {
                break;
            } else {
                C0068a0 c0068a02 = new C0068a0(c0068a0, trySplit);
                c0068a0.addToPendingCount(1);
                if (z) {
                    spliterator = trySplit;
                } else {
                    C0068a0 c0068a03 = c0068a0;
                    c0068a0 = c0068a02;
                    c0068a02 = c0068a03;
                }
                z = !z;
                c0068a0.fork();
                c0068a0 = c0068a02;
                estimateSize = spliterator.estimateSize();
            }
        }
        c0068a0.c.p(spliterator, interfaceC0199z2);
        c0068a0.a = null;
        c0068a0.propagateCompletion();
    }

    C0068a0(C0068a0 c0068a0, Spliterator spliterator) {
        super(c0068a0);
        this.a = spliterator;
        this.b = c0068a0.b;
        this.d = c0068a0.d;
        this.c = c0068a0.c;
    }
}
