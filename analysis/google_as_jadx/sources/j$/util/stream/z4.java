package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;
/* loaded from: classes2.dex */
final class z4 extends A4 {
    @Override // j$.util.stream.D4
    final Spliterator c(Spliterator spliterator) {
        return new A4((Spliterator.OfInt) spliterator, this);
    }

    @Override // j$.util.Spliterator.OfInt
    public final boolean tryAdvance(IntConsumer intConsumer) {
        boolean z;
        if (this.c && b() && ((Spliterator.OfInt) this.a).tryAdvance((IntConsumer) this)) {
            z = this.e.test(this.f);
            if (z) {
                intConsumer.accept(this.f);
                return true;
            }
        } else {
            z = true;
        }
        this.c = false;
        if (!z) {
            this.b.set(true);
        }
        return false;
    }

    @Override // j$.util.stream.D4, j$.util.Spliterator
    public final Spliterator.OfInt trySplit() {
        if (this.b.get()) {
            return null;
        }
        return (Spliterator.OfInt) super.trySplit();
    }
}
