package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
/* loaded from: classes2.dex */
final class F3 extends AbstractC0175u3 implements Spliterator.OfInt {
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.j3, java.util.function.IntConsumer, java.lang.Object, j$.util.stream.d] */
    @Override // j$.util.stream.AbstractC0175u3
    final void d() {
        ?? abstractC0121j3 = new AbstractC0121j3();
        this.h = abstractC0121j3;
        Objects.requireNonNull(abstractC0121j3);
        this.e = this.b.S(new E3(abstractC0121j3, 0));
        this.f = new C0067a(5, this);
    }

    @Override // j$.util.stream.AbstractC0175u3
    final AbstractC0175u3 e(Spliterator spliterator) {
        return new AbstractC0175u3(this.b, spliterator, this.a);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.b(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.f(this, consumer);
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final j$.util.Z trySplit() {
        return (Spliterator.OfInt) super.trySplit();
    }

    @Override // j$.util.Z
    public final void forEachRemaining(IntConsumer intConsumer) {
        if (this.h == null && !this.i) {
            Objects.requireNonNull(intConsumer);
            c();
            Objects.requireNonNull(intConsumer);
            E3 e3 = new E3(intConsumer, 1);
            this.b.R(this.d, e3);
            this.i = true;
            return;
        }
        do {
        } while (tryAdvance(intConsumer));
    }

    @Override // j$.util.Z
    public final boolean tryAdvance(IntConsumer intConsumer) {
        int i;
        Objects.requireNonNull(intConsumer);
        boolean a = a();
        if (a) {
            C0101f3 c0101f3 = (C0101f3) this.h;
            long j = this.g;
            int y = c0101f3.y(j);
            if (c0101f3.c == 0 && y == 0) {
                i = ((int[]) c0101f3.e)[(int) j];
            } else {
                i = ((int[][]) c0101f3.f)[y][(int) (j - c0101f3.d[y])];
            }
            intConsumer.accept(i);
        }
        return a;
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (Spliterator.OfInt) super.trySplit();
    }
}
