package j$.util.stream;
/* loaded from: classes2.dex */
final class E2 extends AbstractC0174u2 {
    long b;
    long c;
    final /* synthetic */ F2 d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E2(F2 f2, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.d = f2;
        this.b = f2.m;
        long j = f2.n;
        this.c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.InterfaceC0194y2, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        long j2 = this.b;
        if (j2 == 0) {
            long j3 = this.c;
            if (j3 > 0) {
                this.c = j3 - 1;
                this.a.accept(j);
                return;
            }
            return;
        }
        this.b = j2 - 1;
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(K2.a(j, this.d.m, this.c));
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        if (this.c != 0 && !this.a.n()) {
            return false;
        }
        return true;
    }
}
