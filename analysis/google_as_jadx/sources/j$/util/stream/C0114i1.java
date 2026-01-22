package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.IntFunction;
/* renamed from: j$.util.stream.i1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0114i1 extends AbstractC0129l1 implements N0 {
    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final /* bridge */ /* synthetic */ R0 b(int i) {
        b(i);
        throw null;
    }

    @Override // j$.util.stream.Q0
    public final Object d() {
        int[] iArr;
        iArr = F0.e;
        return iArr;
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void forEach(Consumer consumer) {
        F0.r(this, consumer);
    }

    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.u(this, j, j2);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void i(Object[] objArr, int i) {
        F0.o(this, (Integer[]) objArr, i);
    }

    @Override // j$.util.stream.R0
    public final j$.util.Z spliterator() {
        return Spliterators.c();
    }

    @Override // j$.util.stream.AbstractC0129l1, j$.util.stream.R0
    public final Q0 b(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.R0
    public final Spliterator spliterator() {
        return Spliterators.c();
    }
}
