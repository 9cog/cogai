package j$.util.stream;

import java.util.function.LongBinaryOperator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class J1 extends F0 {
    final /* synthetic */ LongBinaryOperator h;
    final /* synthetic */ long i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public J1(EnumC0170t3 enumC0170t3, LongBinaryOperator longBinaryOperator, long j) {
        this.h = longBinaryOperator;
        this.i = j;
    }

    @Override // j$.util.stream.F0
    public final InterfaceC0088d2 T() {
        return new C0076b2(this.i, this.h);
    }
}
