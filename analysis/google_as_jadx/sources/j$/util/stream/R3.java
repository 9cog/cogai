package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
abstract class R3 extends U3 implements j$.util.Z {
    protected abstract void e(Object obj);

    @Override // j$.util.Z
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        AbstractC0195y3 abstractC0195y3 = null;
        while (true) {
            T3 d = d();
            if (d == T3.NO_MORE) {
                return;
            }
            T3 t3 = T3.MAYBE_MORE;
            Spliterator spliterator = this.a;
            if (d == t3) {
                int i = this.c;
                if (abstractC0195y3 == null) {
                    abstractC0195y3 = h(i);
                } else {
                    abstractC0195y3.b = 0;
                }
                long j = 0;
                while (((j$.util.Z) spliterator).tryAdvance(abstractC0195y3)) {
                    j++;
                    if (j >= i) {
                        break;
                    }
                }
                if (j == 0) {
                    return;
                }
                abstractC0195y3.b(obj, b(j));
            } else {
                ((j$.util.Z) spliterator).forEachRemaining(obj);
                return;
            }
        }
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return Spliterator.CC.$default$getComparator(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return Spliterator.CC.$default$getExactSizeIfKnown(this);
    }

    protected abstract AbstractC0195y3 h(int i);

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i) {
        return Spliterator.CC.$default$hasCharacteristics(this, i);
    }

    @Override // j$.util.Z
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        while (d() != T3.NO_MORE && ((j$.util.Z) this.a).tryAdvance(this)) {
            if (b(1L) == 1) {
                e(obj);
                return true;
            }
        }
        return false;
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }
}
