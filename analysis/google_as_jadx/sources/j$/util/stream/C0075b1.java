package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.b1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0075b1 extends AbstractC0081c1 implements P0 {
    @Override // j$.util.stream.Q0
    public final Object c(int i) {
        return new long[i];
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void forEach(Consumer consumer) {
        F0.s(this, consumer);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.v(this, j, j2);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void i(Object[] objArr, int i) {
        F0.p(this, (Long[]) objArr, i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.Z, j$.util.stream.v1] */
    @Override // j$.util.stream.R0
    public final j$.util.Z spliterator() {
        return new AbstractC0178v1(this);
    }

    @Override // j$.util.stream.R0
    public final Spliterator spliterator() {
        return new AbstractC0178v1(this);
    }
}
