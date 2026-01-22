package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
/* loaded from: classes2.dex */
final class O3 extends R3 implements j$.util.P, DoubleConsumer {
    double f;

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d) {
        this.f = d;
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.nio.channels.c.a(this, doubleConsumer);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.U3, j$.util.Spliterator] */
    @Override // j$.util.stream.U3
    protected final Spliterator c(Spliterator spliterator) {
        return new U3((j$.util.P) spliterator, this);
    }

    @Override // j$.util.stream.R3
    protected final void e(Object obj) {
        ((DoubleConsumer) obj).accept(this.f);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.a(this, consumer);
    }

    @Override // j$.util.stream.R3
    protected final AbstractC0195y3 h(int i) {
        return new C0180v3(i);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.e(this, consumer);
    }
}
