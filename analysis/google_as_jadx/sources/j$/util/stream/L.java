package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* loaded from: classes2.dex */
final class L implements InterfaceC0072a4 {
    final int a;
    final Object b;
    final Predicate c;
    final Supplier d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public L(boolean z, EnumC0170t3 enumC0170t3, Object obj, Predicate predicate, Supplier supplier) {
        int i;
        int i2 = EnumC0165s3.u;
        if (z) {
            i = 0;
        } else {
            i = EnumC0165s3.r;
        }
        this.a = i | i2;
        this.b = obj;
        this.c = predicate;
        this.d = supplier;
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final Object b(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        InterfaceC0078b4 interfaceC0078b4 = (InterfaceC0078b4) this.d.get();
        abstractC0073b.R(spliterator, interfaceC0078b4);
        Object obj = interfaceC0078b4.get();
        if (obj == null) {
            return this.b;
        }
        return obj;
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final Object c(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        return new S(this, EnumC0165s3.ORDERED.w(abstractC0073b.G()), abstractC0073b, spliterator).invoke();
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final int d() {
        return this.a;
    }
}
