package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
/* loaded from: classes2.dex */
final class D3 extends AbstractC0175u3 implements j$.util.P {
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.j3, java.lang.Object, java.util.function.DoubleConsumer, j$.util.stream.d] */
    @Override // j$.util.stream.AbstractC0175u3
    final void d() {
        ?? abstractC0121j3 = new AbstractC0121j3();
        this.h = abstractC0121j3;
        Objects.requireNonNull(abstractC0121j3);
        this.e = this.b.S(new C3(abstractC0121j3, 0));
        this.f = new C0067a(4, this);
    }

    @Override // j$.util.stream.AbstractC0175u3
    final AbstractC0175u3 e(Spliterator spliterator) {
        return new AbstractC0175u3(this.b, spliterator, this.a);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.a(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.e(this, consumer);
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final j$.util.P trySplit() {
        return (j$.util.P) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final j$.util.Z trySplit() {
        return (j$.util.P) super.trySplit();
    }

    @Override // j$.util.Z
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        if (this.h == null && !this.i) {
            Objects.requireNonNull(doubleConsumer);
            c();
            Objects.requireNonNull(doubleConsumer);
            C3 c3 = new C3(doubleConsumer, 1);
            this.b.R(this.d, c3);
            this.i = true;
            return;
        }
        do {
        } while (tryAdvance(doubleConsumer));
    }

    @Override // j$.util.Z
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        double d;
        Objects.requireNonNull(doubleConsumer);
        boolean a = a();
        if (a) {
            C0089d3 c0089d3 = (C0089d3) this.h;
            long j = this.g;
            int y = c0089d3.y(j);
            if (c0089d3.c == 0 && y == 0) {
                d = ((double[]) c0089d3.e)[(int) j];
            } else {
                d = ((double[][]) c0089d3.f)[y][(int) (j - c0089d3.d[y])];
            }
            doubleConsumer.accept(d);
        }
        return a;
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (j$.util.P) super.trySplit();
    }
}
