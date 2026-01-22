package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.IntFunction;
/* renamed from: j$.util.stream.j1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0119j1 extends AbstractC0129l1 implements P0 {
    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final /* bridge */ /* synthetic */ R0 b(int i) {
        b(i);
        throw null;
    }

    @Override // j$.util.stream.Q0
    public final Object d() {
        long[] jArr;
        jArr = F0.f;
        return jArr;
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void forEach(Consumer consumer) {
        F0.s(this, consumer);
    }

    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.v(this, j, j2);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void i(Object[] objArr, int i) {
        F0.p(this, (Long[]) objArr, i);
    }

    @Override // j$.util.stream.R0
    public final j$.util.Z spliterator() {
        return Spliterators.d();
    }

    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final Q0 b(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.R0
    public final Spliterator spliterator() {
        return Spliterators.d();
    }
}
