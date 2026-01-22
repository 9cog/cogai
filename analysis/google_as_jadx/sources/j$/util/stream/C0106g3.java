package j$.util.stream;

import j$.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
/* renamed from: j$.util.stream.g3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0106g3 extends AbstractC0116i3 implements j$.util.W {
    final /* synthetic */ C0111h3 g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0106g3(C0111h3 c0111h3, int i, int i2, int i3, int i4) {
        super(c0111h3, i, i2, i3, i4);
        this.g = c0111h3;
    }

    @Override // j$.util.stream.AbstractC0116i3
    final void a(int i, Object obj, Object obj2) {
        ((LongConsumer) obj2).accept(((long[]) obj)[i]);
    }

    @Override // j$.util.stream.AbstractC0116i3
    final j$.util.Z b(Object obj, int i, int i2) {
        return Spliterators.k((long[]) obj, i, i2 + i);
    }

    @Override // j$.util.stream.AbstractC0116i3
    final j$.util.Z c(int i, int i2, int i3, int i4) {
        return new C0106g3(this.g, i, i2, i3, i4);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.c(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.g(this, consumer);
    }
}
