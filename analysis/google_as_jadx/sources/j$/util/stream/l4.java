package j$.util.stream;

import java.util.function.LongPredicate;
/* loaded from: classes2.dex */
final class l4 extends AbstractC0174u2 {
    boolean b;

    @Override // j$.util.stream.InterfaceC0194y2, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        if (!this.b) {
            return;
        }
        LongPredicate longPredicate = null;
        longPredicate.test(j);
        throw null;
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(-1L);
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        if (this.b && !this.a.n()) {
            return false;
        }
        return true;
    }
}
