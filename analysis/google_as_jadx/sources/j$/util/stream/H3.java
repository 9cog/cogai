package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
final class H3 extends AbstractC0175u3 implements j$.util.W {
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.j3, java.lang.Object, j$.util.stream.d, java.util.function.LongConsumer] */
    @Override // j$.util.stream.AbstractC0175u3
    final void d() {
        ?? abstractC0121j3 = new AbstractC0121j3();
        this.h = abstractC0121j3;
        Objects.requireNonNull(abstractC0121j3);
        this.e = this.b.S(new G3(abstractC0121j3, 0));
        this.f = new C0067a(6, this);
    }

    @Override // j$.util.stream.AbstractC0175u3
    final AbstractC0175u3 e(Spliterator spliterator) {
        return new AbstractC0175u3(this.b, spliterator, this.a);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.L.c(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.L.g(this, consumer);
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final j$.util.W trySplit() {
        return (j$.util.W) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final j$.util.Z trySplit() {
        return (j$.util.W) super.trySplit();
    }

    @Override // j$.util.Z
    public final void forEachRemaining(LongConsumer longConsumer) {
        if (this.h == null && !this.i) {
            Objects.requireNonNull(longConsumer);
            c();
            Objects.requireNonNull(longConsumer);
            G3 g3 = new G3(longConsumer, 1);
            this.b.R(this.d, g3);
            this.i = true;
            return;
        }
        do {
        } while (tryAdvance(longConsumer));
    }

    @Override // j$.util.Z
    public final boolean tryAdvance(LongConsumer longConsumer) {
        long j;
        Objects.requireNonNull(longConsumer);
        boolean a = a();
        if (a) {
            C0111h3 c0111h3 = (C0111h3) this.h;
            long j2 = this.g;
            int y = c0111h3.y(j2);
            if (c0111h3.c == 0 && y == 0) {
                j = ((long[]) c0111h3.e)[(int) j2];
            } else {
                j = ((long[][]) c0111h3.f)[y][(int) (j2 - c0111h3.d[y])];
            }
            longConsumer.accept(j);
        }
        return a;
    }

    @Override // j$.util.stream.AbstractC0175u3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (j$.util.W) super.trySplit();
    }
}
