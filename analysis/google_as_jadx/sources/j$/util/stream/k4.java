package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class k4 extends AbstractC0113i0 implements t4 {
    final /* synthetic */ IntPredicate m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(AbstractC0118j0 abstractC0118j0, int i, IntPredicate intPredicate) {
        super(abstractC0118j0, i, 0);
        this.m = intPredicate;
    }

    @Override // j$.util.stream.AbstractC0073b
    final R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        Object invoke;
        invoke = new v4(this, abstractC0073b, spliterator, intFunction).invoke();
        return (R0) invoke;
    }

    @Override // j$.util.stream.AbstractC0073b
    final Spliterator L(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            return K(abstractC0073b, spliterator, new C0080c0(23)).spliterator();
        }
        return new A4((Spliterator.OfInt) abstractC0073b.T(spliterator), this.m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        return new j4(this, interfaceC0199z2, false);
    }

    @Override // j$.util.stream.t4
    public final u4 j(J0 j0, boolean z) {
        return new j4(this, j0, z);
    }
}
