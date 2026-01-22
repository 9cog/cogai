package j$.util.stream;

import j$.util.stream.Collector;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;
/* loaded from: classes2.dex */
final class U1 extends F0 {
    final /* synthetic */ BinaryOperator h;
    final /* synthetic */ BiConsumer i;
    final /* synthetic */ Supplier j;
    final /* synthetic */ Collector k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public U1(EnumC0170t3 enumC0170t3, BinaryOperator binaryOperator, BiConsumer biConsumer, Supplier supplier, Collector collector) {
        this.h = binaryOperator;
        this.i = biConsumer;
        this.j = supplier;
        this.k = collector;
    }

    @Override // j$.util.stream.F0
    public final InterfaceC0088d2 T() {
        return new V1(this.j, this.i, this.h);
    }

    @Override // j$.util.stream.F0, j$.util.stream.InterfaceC0072a4
    public final int d() {
        if (this.k.characteristics().contains(Collector.Characteristics.UNORDERED)) {
            return EnumC0165s3.r;
        }
        return 0;
    }
}
