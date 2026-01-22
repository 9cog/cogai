package j$.util.stream;

import java.util.function.Function;
/* renamed from: j$.util.stream.n2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0140n2 extends AbstractC0155q2 {
    public final /* synthetic */ int m;
    final /* synthetic */ Function n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0140n2(AbstractC0159r2 abstractC0159r2, int i, Function function, int i2) {
        super(abstractC0159r2, i, 1);
        this.m = i2;
        this.n = function;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        switch (this.m) {
            case 0:
                return new C0176v(this, interfaceC0199z2, 3);
            default:
                return new C0171u(this, interfaceC0199z2);
        }
    }
}
