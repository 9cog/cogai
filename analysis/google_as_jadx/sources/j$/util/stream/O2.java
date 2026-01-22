package j$.util.stream;

import java.util.Comparator;
/* loaded from: classes2.dex */
abstract class O2 extends AbstractC0179v2 {
    protected final Comparator b;
    protected boolean c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public O2(InterfaceC0199z2 interfaceC0199z2, Comparator comparator) {
        super(interfaceC0199z2);
        this.b = comparator;
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        this.c = true;
        return false;
    }
}
