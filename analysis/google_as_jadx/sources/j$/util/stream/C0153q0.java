package j$.util.stream;

import java.util.function.LongConsumer;
/* renamed from: j$.util.stream.q0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0153q0 extends AbstractC0157r0 {
    public final /* synthetic */ int m;
    final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0153q0(AbstractC0073b abstractC0073b, int i, Object obj, int i2) {
        super(abstractC0073b, i, 1);
        this.m = i2;
        this.n = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        switch (this.m) {
            case 0:
                return new C0148p0(this, interfaceC0199z2);
            case 1:
                return new C0138n0(this, interfaceC0199z2, 5);
            case 2:
                return new C0130l2(this, interfaceC0199z2);
            default:
                return new C0176v(this, interfaceC0199z2, 5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0153q0(AbstractC0157r0 abstractC0157r0, LongConsumer longConsumer) {
        super(abstractC0157r0, 0, 1);
        this.m = 1;
        this.n = longConsumer;
    }
}
