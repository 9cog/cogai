package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
/* renamed from: j$.util.stream.e3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0095e3 extends AbstractC0116i3 implements Spliterator.OfInt {
    final /* synthetic */ C0101f3 g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0095e3(C0101f3 c0101f3, int i, int i2, int i3, int i4) {
        super(c0101f3, i, i2, i3, i4);
        this.g = c0101f3;
    }

    @Override // j$.util.stream.AbstractC0116i3
    final void a(int i, Object obj, Object obj2) {
        ((IntConsumer) obj2).accept(((int[]) obj)[i]);
    }

    @Override // j$.util.stream.AbstractC0116i3
    final j$.util.Z b(Object obj, int i, int i2) {
        return Spliterators.spliterator((int[]) obj, i, i2 + i, 1040);
    }

    @Override // j$.util.stream.AbstractC0116i3
    final j$.util.Z c(int i, int i2, int i3, int i4) {
        return new C0095e3(this.g, i, i2, i3, i4);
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
