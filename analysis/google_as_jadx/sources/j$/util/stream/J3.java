package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;
/* loaded from: classes2.dex */
final class J3 extends L3 implements Spliterator.OfInt {
    /* JADX WARN: Type inference failed for: r10v0, types: [j$.util.stream.N3, j$.util.Spliterator] */
    @Override // j$.util.stream.N3
    protected final Spliterator a(Spliterator spliterator, long j, long j2, long j3, long j4) {
        return new N3((Spliterator.OfInt) spliterator, j, j2, j3, j4);
    }

    @Override // j$.util.stream.L3
    protected final Object b() {
        return new M0(1);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.b(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.f(this, consumer);
    }
}
