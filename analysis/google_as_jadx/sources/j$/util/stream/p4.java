package j$.util.stream;

import java.util.function.DoublePredicate;
/* loaded from: classes2.dex */
final class p4 extends AbstractC0164s2 {
    boolean b;

    @Override // j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        if (!this.b) {
            return;
        }
        DoublePredicate doublePredicate = null;
        doublePredicate.test(d);
        throw null;
    }

    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(-1L);
    }

    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        if (this.b && !this.a.n()) {
            return false;
        }
        return true;
    }
}
