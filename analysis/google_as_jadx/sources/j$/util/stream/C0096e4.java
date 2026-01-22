package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.Predicate;
/* renamed from: j$.util.stream.e4  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0096e4 extends AbstractC0155q2 {
    final /* synthetic */ Predicate m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0096e4(AbstractC0159r2 abstractC0159r2, int i, Predicate predicate) {
        super(abstractC0159r2, i, 0);
        this.m = predicate;
    }

    @Override // j$.util.stream.AbstractC0073b
    final R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        Object invoke;
        invoke = new w4(this, abstractC0073b, spliterator, intFunction).invoke();
        return (R0) invoke;
    }

    @Override // j$.util.stream.AbstractC0073b
    final Spliterator L(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            return K(abstractC0073b, spliterator, new C0080c0(15)).spliterator();
        }
        return new C4(abstractC0073b.T(spliterator), this.m, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        return new C0171u(this, interfaceC0199z2);
    }
}
