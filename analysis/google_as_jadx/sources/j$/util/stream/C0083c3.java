package j$.util.stream;

import j$.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
/* renamed from: j$.util.stream.c3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0083c3 extends AbstractC0116i3 implements j$.util.P {
    final /* synthetic */ C0089d3 g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0083c3(C0089d3 c0089d3, int i, int i2, int i3, int i4) {
        super(c0089d3, i, i2, i3, i4);
        this.g = c0089d3;
    }

    @Override // j$.util.stream.AbstractC0116i3
    final void a(int i, Object obj, Object obj2) {
        ((DoubleConsumer) obj2).accept(((double[]) obj)[i]);
    }

    @Override // j$.util.stream.AbstractC0116i3
    final j$.util.Z b(Object obj, int i, int i2) {
        return Spliterators.j((double[]) obj, i, i2 + i);
    }

    @Override // j$.util.stream.AbstractC0116i3
    final j$.util.Z c(int i, int i2, int i3, int i4) {
        return new C0083c3(this.g, i, i2, i3, i4);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.a(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.e(this, consumer);
    }
}
