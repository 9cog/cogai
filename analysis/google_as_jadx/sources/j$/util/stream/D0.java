package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Supplier;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class D0 implements InterfaceC0072a4 {
    final C0 a;
    final Supplier b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public D0(EnumC0170t3 enumC0170t3, C0 c0, Supplier supplier) {
        this.a = c0;
        this.b = supplier;
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final Object b(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        B0 b0 = (B0) this.b.get();
        abstractC0073b.R(spliterator, b0);
        return Boolean.valueOf(b0.b);
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final Object c(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        return (Boolean) new E0(this, abstractC0073b, spliterator).invoke();
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final int d() {
        return EnumC0165s3.u | EnumC0165s3.r;
    }
}
