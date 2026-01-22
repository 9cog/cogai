package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.IntFunction;
/* renamed from: j$.util.stream.h1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0109h1 extends AbstractC0129l1 implements L0 {
    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final /* bridge */ /* synthetic */ R0 b(int i) {
        b(i);
        throw null;
    }

    @Override // j$.util.stream.Q0
    public final Object d() {
        double[] dArr;
        dArr = F0.g;
        return dArr;
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void forEach(Consumer consumer) {
        F0.q(this, consumer);
    }

    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.t(this, j, j2);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void i(Object[] objArr, int i) {
        F0.n(this, (Double[]) objArr, i);
    }

    @Override // j$.util.stream.R0
    public final j$.util.Z spliterator() {
        return Spliterators.b();
    }

    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final Q0 b(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.R0
    public final Spliterator spliterator() {
        return Spliterators.b();
    }
}
