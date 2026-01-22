package j$.util.stream;
/* loaded from: classes2.dex */
final class A2 extends AbstractC0179v2 {
    long b;
    long c;
    final /* synthetic */ B2 d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(B2 b2, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.d = b2;
        this.b = b2.m;
        long j = b2.n;
        this.c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        long j = this.b;
        if (j == 0) {
            long j2 = this.c;
            if (j2 > 0) {
                this.c = j2 - 1;
                this.a.accept((InterfaceC0199z2) obj);
                return;
            }
            return;
        }
        this.b = j - 1;
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(K2.a(j, this.d.m, this.c));
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        if (this.c != 0 && !this.a.n()) {
            return false;
        }
        return true;
    }
}
