package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
final class Q3 extends R3 implements j$.util.W, LongConsumer {
    long f;

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        this.f = j;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.nio.channels.c.b(this, longConsumer);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.U3, j$.util.Spliterator] */
    @Override // j$.util.stream.U3
    protected final Spliterator c(Spliterator spliterator) {
        return new U3((j$.util.W) spliterator, this);
    }

    @Override // j$.util.stream.R3
    protected final void e(Object obj) {
        ((LongConsumer) obj).accept(this.f);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.c(this, consumer);
    }

    @Override // j$.util.stream.R3
    protected final AbstractC0195y3 h(int i) {
        return new C0190x3(i);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.g(this, consumer);
    }
}
