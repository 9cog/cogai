package j$.util.stream;

import java.util.function.DoubleBinaryOperator;
/* loaded from: classes2.dex */
final class R1 extends F0 {
    final /* synthetic */ DoubleBinaryOperator h;
    final /* synthetic */ double i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public R1(EnumC0170t3 enumC0170t3, DoubleBinaryOperator doubleBinaryOperator, double d) {
        this.h = doubleBinaryOperator;
        this.i = d;
    }

    @Override // j$.util.stream.F0
    public final InterfaceC0088d2 T() {
        return new M1(this.i, this.h);
    }
}
