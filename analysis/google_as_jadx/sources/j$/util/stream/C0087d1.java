package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.d1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0087d1 extends T0 {
    @Override // j$.util.stream.R0
    public final void forEach(Consumer consumer) {
        this.a.forEach(consumer);
        this.b.forEach(consumer);
    }

    @Override // j$.util.stream.R0
    public final R0 h(long j, long j2, IntFunction intFunction) {
        if (j == 0 && j2 == count()) {
            return this;
        }
        long count = this.a.count();
        if (j >= count) {
            return this.b.h(j - count, j2 - count, intFunction);
        } else if (j2 <= count) {
            return this.a.h(j, j2, intFunction);
        } else {
            return F0.F(EnumC0170t3.REFERENCE, this.a.h(j, count, intFunction), this.b.h(0L, j2 - count, intFunction));
        }
    }

    @Override // j$.util.stream.R0
    public final void i(Object[] objArr, int i) {
        Objects.requireNonNull(objArr);
        R0 r0 = this.a;
        r0.i(objArr, i);
        this.b.i(objArr, i + ((int) r0.count()));
    }

    @Override // j$.util.stream.R0
    public final Object[] o(IntFunction intFunction) {
        long count = count();
        if (count < 2147483639) {
            Object[] objArr = (Object[]) intFunction.apply((int) count);
            i(objArr, 0);
            return objArr;
        }
        throw new IllegalArgumentException("Stream size exceeds max array size");
    }

    @Override // j$.util.stream.R0
    public final Spliterator spliterator() {
        return new AbstractC0178v1(this);
    }

    public final String toString() {
        if (count() < 32) {
            return String.format("ConcNode[%s.%s]", this.a, this.b);
        }
        return String.format("ConcNode[size=%d]", Long.valueOf(count()));
    }
}
