package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
/* renamed from: j$.util.stream.i3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0116i3 implements j$.util.Z {
    int a;
    final int b;
    int c;
    final int d;
    Object e;
    final /* synthetic */ AbstractC0121j3 f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0116i3(AbstractC0121j3 abstractC0121j3, int i, int i2, int i3, int i4) {
        Object obj;
        this.f = abstractC0121j3;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        Object[] objArr = abstractC0121j3.f;
        if (objArr == null) {
            obj = abstractC0121j3.e;
        } else {
            obj = objArr[i];
        }
        this.e = obj;
    }

    abstract void a(int i, Object obj, Object obj2);

    abstract j$.util.Z b(Object obj, int i, int i2);

    abstract j$.util.Z c(int i, int i2, int i3, int i4);

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        int i = this.a;
        int i2 = this.d;
        int i3 = this.b;
        if (i == i3) {
            return i2 - this.c;
        }
        long[] jArr = this.f.d;
        return ((jArr[i3] + i2) - jArr[i]) - this.c;
    }

    @Override // j$.util.Z
    public final void forEachRemaining(Object obj) {
        AbstractC0121j3 abstractC0121j3;
        Objects.requireNonNull(obj);
        int i = this.a;
        int i2 = this.d;
        int i3 = this.b;
        if (i < i3 || (i == i3 && this.c < i2)) {
            int i4 = this.c;
            while (true) {
                abstractC0121j3 = this.f;
                if (i >= i3) {
                    break;
                }
                Object obj2 = abstractC0121j3.f[i];
                abstractC0121j3.v(obj2, i4, abstractC0121j3.w(obj2), obj);
                i++;
                i4 = 0;
            }
            abstractC0121j3.v(this.a == i3 ? this.e : abstractC0121j3.f[i3], i4, i2, obj);
            this.a = i3;
            this.c = i2;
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

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i) {
        return Spliterator.CC.$default$hasCharacteristics(this, i);
    }

    @Override // j$.util.Z
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        int i = this.a;
        int i2 = this.b;
        if (i < i2 || (i == i2 && this.c < this.d)) {
            Object obj2 = this.e;
            int i3 = this.c;
            this.c = i3 + 1;
            a(i3, obj2, obj);
            int i4 = this.c;
            Object obj3 = this.e;
            AbstractC0121j3 abstractC0121j3 = this.f;
            if (i4 == abstractC0121j3.w(obj3)) {
                this.c = 0;
                int i5 = this.a + 1;
                this.a = i5;
                Object[] objArr = abstractC0121j3.f;
                if (objArr != null && i5 <= i2) {
                    this.e = objArr[i5];
                }
            }
            return true;
        }
        return false;
    }

    @Override // j$.util.Spliterator
    public final j$.util.Z trySplit() {
        int i = this.a;
        int i2 = this.b;
        if (i < i2) {
            int i3 = i2 - 1;
            int i4 = this.c;
            AbstractC0121j3 abstractC0121j3 = this.f;
            j$.util.Z c = c(i, i3, i4, abstractC0121j3.w(abstractC0121j3.f[i3]));
            this.a = i2;
            this.c = 0;
            this.e = abstractC0121j3.f[i2];
            return c;
        } else if (i == i2) {
            int i5 = this.c;
            int i6 = (this.d - i5) / 2;
            if (i6 == 0) {
                return null;
            }
            j$.util.Z b = b(this.e, i5, i6);
            this.c += i6;
            return b;
        } else {
            return null;
        }
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    @Override // j$.util.Z, j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    @Override // j$.util.Z, j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.W trySplit() {
        return (j$.util.W) trySplit();
    }

    @Override // j$.util.Z, j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.P trySplit() {
        return (j$.util.P) trySplit();
    }
}
