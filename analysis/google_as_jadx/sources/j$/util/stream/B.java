package j$.util.stream;

import com.google.android.libraries.barhopper.Barcode;
/* loaded from: classes2.dex */
final class B extends G {
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(AbstractC0073b abstractC0073b, int i, int i2) {
        super(abstractC0073b, i, 1);
        this.m = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        switch (this.m) {
            case 0:
                return new C0196z(this, interfaceC0199z2, 1);
            case 1:
                return interfaceC0199z2;
            case 2:
                return new C0196z(this, interfaceC0199z2, 4);
            case 3:
                return new C0098f0(1, interfaceC0199z2);
            case 4:
                return new C0086d0(this, interfaceC0199z2, 4);
            case Barcode.PRODUCT /* 5 */:
                return new AbstractC0174u2(interfaceC0199z2);
            default:
                return new C0138n0(this, interfaceC0199z2, 3);
        }
    }
}
