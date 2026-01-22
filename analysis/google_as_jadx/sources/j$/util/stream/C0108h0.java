package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.h0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0108h0 extends AbstractC0118j0 {
    @Override // j$.util.stream.AbstractC0073b
    final boolean M() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        throw new UnsupportedOperationException();
    }

    @Override // j$.util.stream.AbstractC0118j0, j$.util.stream.IntStream
    public final void forEach(IntConsumer intConsumer) {
        Spliterator.OfInt V;
        if (!isParallel()) {
            V = AbstractC0118j0.V(P());
            V.forEachRemaining(intConsumer);
            return;
        }
        super.forEach(intConsumer);
    }

    @Override // j$.util.stream.AbstractC0118j0, j$.util.stream.IntStream
    public final void forEachOrdered(IntConsumer intConsumer) {
        Spliterator.OfInt V;
        if (!isParallel()) {
            V = AbstractC0118j0.V(P());
            V.forEachRemaining(intConsumer);
            return;
        }
        super.forEachOrdered(intConsumer);
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final /* bridge */ /* synthetic */ IntStream parallel() {
        parallel();
        return this;
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final /* bridge */ /* synthetic */ IntStream sequential() {
        sequential();
        return this;
    }
}
