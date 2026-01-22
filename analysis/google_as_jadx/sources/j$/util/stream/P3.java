package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.IntConsumer$CC;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
/* loaded from: classes2.dex */
final class P3 extends R3 implements Spliterator.OfInt, IntConsumer {
    int f;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        this.f = i;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.U3, j$.util.Spliterator] */
    @Override // j$.util.stream.U3
    protected final Spliterator c(Spliterator spliterator) {
        return new U3((Spliterator.OfInt) spliterator, this);
    }

    @Override // j$.util.stream.R3
    protected final void e(Object obj) {
        ((IntConsumer) obj).accept(this.f);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.b(this, consumer);
    }

    @Override // j$.util.stream.R3
    protected final AbstractC0195y3 h(int i) {
        return new C0185w3(i);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.f(this, consumer);
    }
}
