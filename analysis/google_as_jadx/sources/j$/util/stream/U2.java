package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Arrays;
import java.util.function.IntFunction;
/* loaded from: classes2.dex */
final class U2 extends AbstractC0157r0 {
    @Override // j$.util.stream.AbstractC0073b
    public final R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        if (EnumC0165s3.SORTED.w(abstractC0073b.G())) {
            return abstractC0073b.u(spliterator, false, intFunction);
        }
        long[] jArr = (long[]) ((P0) abstractC0073b.u(spliterator, true, intFunction)).d();
        Arrays.sort(jArr);
        return new C0183w1(jArr);
    }

    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        Objects.requireNonNull(interfaceC0199z2);
        if (EnumC0165s3.SORTED.w(i)) {
            return interfaceC0199z2;
        }
        if (EnumC0165s3.SIZED.w(i)) {
            return new AbstractC0174u2(interfaceC0199z2);
        }
        return new AbstractC0174u2(interfaceC0199z2);
    }
}
