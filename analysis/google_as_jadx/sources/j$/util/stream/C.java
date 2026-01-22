package j$.util.stream;
/* loaded from: classes2.dex */
final class C extends AbstractC0113i0 {
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(AbstractC0073b abstractC0073b, int i, int i2) {
        super(abstractC0073b, i, 1);
        this.m = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        switch (this.m) {
            case 0:
                return new C0196z(this, interfaceC0199z2, 2);
            case 1:
                return interfaceC0199z2;
            default:
                return new C0138n0(this, interfaceC0199z2, 2);
        }
    }
}
