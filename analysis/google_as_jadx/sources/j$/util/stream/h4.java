package j$.util.stream;
/* loaded from: classes2.dex */
final class h4 extends AbstractC0169t2 {
    boolean b;
    final /* synthetic */ i4 c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(i4 i4Var, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.c = i4Var;
        this.b = true;
    }

    @Override // j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        if (this.b) {
            boolean test = this.c.m.test(i);
            this.b = test;
            if (test) {
                this.a.accept(i);
            }
        }
    }

    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(-1L);
    }

    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        if (this.b && !this.a.n()) {
            return false;
        }
        return true;
    }
}
