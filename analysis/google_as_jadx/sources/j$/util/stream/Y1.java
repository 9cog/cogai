package j$.util.stream;

import java.util.function.IntBinaryOperator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class Y1 extends F0 {
    final /* synthetic */ IntBinaryOperator h;
    final /* synthetic */ int i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Y1(EnumC0170t3 enumC0170t3, IntBinaryOperator intBinaryOperator, int i) {
        this.h = intBinaryOperator;
        this.i = i;
    }

    @Override // j$.util.stream.F0
    public final InterfaceC0088d2 T() {
        return new X1(this.i, this.h);
    }
}
