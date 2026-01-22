package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class Z0 extends AbstractC0081c1 implements L0 {
    @Override // j$.util.stream.Q0
    public final Object c(int i) {
        return new double[i];
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void forEach(Consumer consumer) {
        F0.q(this, consumer);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.t(this, j, j2);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void i(Object[] objArr, int i) {
        F0.n(this, (Double[]) objArr, i);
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
