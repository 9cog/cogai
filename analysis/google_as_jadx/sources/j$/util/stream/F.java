package j$.util.stream;

import java.util.function.DoubleConsumer;
/* loaded from: classes2.dex */
final class F extends G {
    public final /* synthetic */ int m;
    final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(AbstractC0073b abstractC0073b, int i, Object obj, int i2) {
        super(abstractC0073b, i, 1);
        this.m = i2;
        this.n = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        switch (this.m) {
            case 0:
                return new E(this, interfaceC0199z2);
            case 1:
                return new C0196z(this, interfaceC0199z2, 5);
            case 2:
                return new C0176v(this, interfaceC0199z2, 6);
            default:
                return new C0130l2(this, interfaceC0199z2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(G g, DoubleConsumer doubleConsumer) {
        super(g, 0, 1);
        this.m = 1;
        this.n = doubleConsumer;
    }
}
