package j$.util.stream;
/* loaded from: classes2.dex */
final class G2 extends AbstractC0164s2 {
    long b;
    long c;
    final /* synthetic */ H2 d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G2(H2 h2, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.d = h2;
        this.b = h2.m;
        long j = h2.n;
        this.c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        long j = this.b;
        if (j == 0) {
            long j2 = this.c;
            if (j2 > 0) {
                this.c = j2 - 1;
                this.a.accept(d);
                return;
            }
            return;
        }
        this.b = j - 1;
    }

    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(K2.a(j, this.d.m, this.c));
    }

    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        if (this.c != 0 && !this.a.n()) {
            return false;
        }
        return true;
    }
}
