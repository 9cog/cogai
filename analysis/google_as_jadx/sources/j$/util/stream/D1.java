package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import java.util.concurrent.CountedCompleter;
import java.util.function.Consumer;
/* loaded from: classes2.dex */
abstract class D1 extends CountedCompleter implements InterfaceC0199z2 {
    protected final Spliterator a;
    protected final AbstractC0073b b;
    protected final long c;
    protected long d;
    protected long e;
    protected int f;
    protected int g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public D1(Spliterator spliterator, AbstractC0073b abstractC0073b, int i) {
        this.a = spliterator;
        this.b = abstractC0073b;
        this.c = AbstractC0091e.g(spliterator.estimateSize());
        this.d = 0L;
        this.e = i;
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public /* synthetic */ void accept(double d) {
        F0.a();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    abstract D1 b(Spliterator spliterator, long j, long j2);

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.a;
        D1 d1 = this;
        while (spliterator.estimateSize() > d1.c && (trySplit = spliterator.trySplit()) != null) {
            d1.setPendingCount(1);
            long estimateSize = trySplit.estimateSize();
            d1.b(trySplit, d1.d, estimateSize).fork();
            d1 = d1.b(spliterator, d1.d + estimateSize, d1.e - estimateSize);
        }
        d1.b.R(spliterator, d1);
        d1.propagateCompletion();
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        long j2 = this.e;
        if (j <= j2) {
            int i = (int) this.d;
            this.f = i;
            this.g = i + ((int) j2);
            return;
        }
        throw new IllegalStateException("size passed to Sink.begin exceeds array length");
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ boolean n() {
        return false;
    }

    public /* synthetic */ void accept(int i) {
        F0.k();
        throw null;
    }

    public /* synthetic */ void accept(long j) {
        F0.l();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public D1(D1 d1, Spliterator spliterator, long j, long j2, int i) {
        super(d1);
        this.a = spliterator;
        this.b = d1.b;
        this.c = d1.c;
        this.d = j;
        this.e = j2;
        if (j < 0 || j2 < 0 || (j + j2) - 1 >= i) {
            throw new IllegalArgumentException(String.format("offset and length interval [%d, %d + %d) is not within array size interval [0, %d)", Long.valueOf(j), Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i)));
        }
    }
}
