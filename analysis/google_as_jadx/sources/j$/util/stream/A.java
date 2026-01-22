package j$.util.stream;

import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class A extends AbstractC0155q2 {
    public final /* synthetic */ int m;
    final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(AbstractC0073b abstractC0073b, int i, Object obj, int i2) {
        super(abstractC0073b, i, 1);
        this.m = i2;
        this.n = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        switch (this.m) {
            case 0:
                return new C0196z(this, interfaceC0199z2, 0);
            case 1:
                return new C0086d0(this, interfaceC0199z2, 0);
            case 2:
                return new C0138n0(this, interfaceC0199z2, 0);
            case 3:
                return new C0176v(this, interfaceC0199z2, 1);
            default:
                return new C0176v(this, interfaceC0199z2, 2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(AbstractC0159r2 abstractC0159r2, Consumer consumer) {
        super(abstractC0159r2, 0, 1);
        this.m = 3;
        this.n = consumer;
    }
}
