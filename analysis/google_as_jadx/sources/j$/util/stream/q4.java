package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
/* loaded from: classes2.dex */
final class q4 extends G {
    @Override // j$.util.stream.AbstractC0073b
    final R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        Object invoke;
        invoke = new w4(this, abstractC0073b, spliterator, intFunction).invoke();
        return (R0) invoke;
    }

    @Override // j$.util.stream.AbstractC0073b
    final Spliterator L(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            return K(abstractC0073b, spliterator, new C0080c0(26)).spliterator();
        }
        return new x4((j$.util.P) abstractC0073b.T(spliterator), 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r1v1, types: [j$.util.stream.z2, j$.util.stream.p4, j$.util.stream.s2] */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        ?? abstractC0164s2 = new AbstractC0164s2(interfaceC0199z2);
        abstractC0164s2.b = true;
        return abstractC0164s2;
    }
}
