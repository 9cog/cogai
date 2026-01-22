package j$.util.stream;

import java.util.function.IntFunction;
/* renamed from: j$.util.stream.c1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0081c1 extends T0 implements Q0 {
    @Override // j$.util.stream.Q0
    public final Object d() {
        long count = count();
        if (count < 2147483639) {
            Object c = c((int) count);
            s(0, c);
            return c;
        }
        throw new IllegalArgumentException("Stream size exceeds max array size");
    }

    @Override // j$.util.stream.Q0
    public final void e(Object obj) {
        ((Q0) this.a).e(obj);
        ((Q0) this.b).e(obj);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ Object[] o(IntFunction intFunction) {
        return F0.m(this, intFunction);
    }

    @Override // j$.util.stream.Q0
    public final void s(int i, Object obj) {
        R0 r0 = this.a;
        ((Q0) r0).s(i, obj);
        ((Q0) this.b).s(i + ((int) ((Q0) r0).count()), obj);
    }

    public final String toString() {
        if (count() < 32) {
            return String.format("%s[%s.%s]", getClass().getName(), this.a, this.b);
        }
        return String.format("%s[size=%d]", getClass().getName(), Long.valueOf(count()));
    }
}
