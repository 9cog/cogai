package j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.IntBinaryOperator;
import java.util.function.LongBinaryOperator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class L1 extends F0 {
    public final /* synthetic */ int h;
    final /* synthetic */ Object i;

    public /* synthetic */ L1(EnumC0170t3 enumC0170t3, Object obj, int i) {
        this.h = i;
        this.i = obj;
    }

    @Override // j$.util.stream.F0
    public final InterfaceC0088d2 T() {
        switch (this.h) {
            case 0:
                return new C0082c2((LongBinaryOperator) this.i);
            case 1:
                return new O1((DoubleBinaryOperator) this.i);
            case 2:
                return new T1((BinaryOperator) this.i);
            default:
                return new Z1((IntBinaryOperator) this.i);
        }
    }
}
