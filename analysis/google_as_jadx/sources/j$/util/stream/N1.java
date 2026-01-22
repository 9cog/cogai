package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class N1 extends F0 {
    public final /* synthetic */ int h;
    final /* synthetic */ Object i;
    final /* synthetic */ Object j;
    final /* synthetic */ Object k;

    public /* synthetic */ N1(EnumC0170t3 enumC0170t3, Object obj, Object obj2, Object obj3, int i) {
        this.h = i;
        this.j = obj;
        this.k = obj2;
        this.i = obj3;
    }

    @Override // j$.util.stream.F0
    public final InterfaceC0088d2 T() {
        switch (this.h) {
            case 0:
                return new K1((Supplier) this.i, (ObjLongConsumer) this.k, (C0191y) this.j);
            case 1:
                return new Q1((Supplier) this.i, (ObjDoubleConsumer) this.k, (C0191y) this.j);
            case 2:
                return new S1(this.i, (BiFunction) this.k, (BinaryOperator) this.j);
            case 3:
                return new W1((Supplier) this.i, (BiConsumer) this.k, (BiConsumer) this.j);
            default:
                return new C0070a2((Supplier) this.i, (ObjIntConsumer) this.k, (C0191y) this.j);
        }
    }
}
