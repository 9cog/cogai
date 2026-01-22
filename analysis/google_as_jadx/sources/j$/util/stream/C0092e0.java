package j$.util.stream;

import java.util.function.IntConsumer;
/* renamed from: j$.util.stream.e0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0092e0 extends AbstractC0113i0 {
    public final /* synthetic */ int m;
    final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0092e0(AbstractC0073b abstractC0073b, int i, Object obj, int i2) {
        super(abstractC0073b, i, 1);
        this.m = i2;
        this.n = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        switch (this.m) {
            case 0:
                return new C0086d0(this, interfaceC0199z2, 1);
            case 1:
                return new C0086d0(this, interfaceC0199z2, 2);
            case 2:
                return new C0103g0(this, interfaceC0199z2);
            case 3:
                return new C0086d0(this, interfaceC0199z2, 5);
            case 4:
                return new C0176v(this, interfaceC0199z2, 4);
            default:
                return new C0145o2(this, interfaceC0199z2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0092e0(AbstractC0118j0 abstractC0118j0, IntConsumer intConsumer) {
        super(abstractC0118j0, 0, 1);
        this.m = 0;
        this.n = intConsumer;
    }
}
