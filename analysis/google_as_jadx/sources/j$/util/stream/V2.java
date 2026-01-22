package j$.util.stream;

import j$.util.Comparator;
import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.IntFunction;
/* loaded from: classes2.dex */
final class V2 extends AbstractC0155q2 {
    private final boolean m;
    private final Comparator n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public V2(AbstractC0159r2 abstractC0159r2) {
        super(abstractC0159r2, EnumC0165s3.q | EnumC0165s3.o, 0);
        this.m = true;
        this.n = Comparator.CC.a();
    }

    @Override // j$.util.stream.AbstractC0073b
    public final R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        if (EnumC0165s3.SORTED.w(abstractC0073b.G()) && this.m) {
            return abstractC0073b.u(spliterator, false, intFunction);
        }
        Object[] o = abstractC0073b.u(spliterator, true, intFunction).o(intFunction);
        Arrays.sort(o, this.n);
        return new U0(o);
    }

    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        Objects.requireNonNull(interfaceC0199z2);
        if (EnumC0165s3.SORTED.w(i) && this.m) {
            return interfaceC0199z2;
        }
        boolean w = EnumC0165s3.SIZED.w(i);
        java.util.Comparator comparator = this.n;
        if (w) {
            return new O2(interfaceC0199z2, comparator);
        }
        return new O2(interfaceC0199z2, comparator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public V2(AbstractC0159r2 abstractC0159r2, java.util.Comparator comparator) {
        super(abstractC0159r2, EnumC0165s3.q | EnumC0165s3.p, 0);
        this.m = false;
        this.n = (java.util.Comparator) Objects.requireNonNull(comparator);
    }
}
