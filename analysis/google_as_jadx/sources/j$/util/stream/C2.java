package j$.util.stream;
/* loaded from: classes2.dex */
final class C2 extends AbstractC0169t2 {
    long b;
    long c;
    final /* synthetic */ D2 d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2(D2 d2, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.d = d2;
        this.b = d2.m;
        long j = d2.n;
        this.c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        long j = this.b;
        if (j == 0) {
            long j2 = this.c;
            if (j2 > 0) {
                this.c = j2 - 1;
                this.a.accept(i);
                return;
            }
            return;
        }
        this.b = j - 1;
    }

    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(K2.a(j, this.d.m, this.c));
    }

    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        if (this.c != 0 && !this.a.n()) {
            return false;
        }
        return true;
    }
}
