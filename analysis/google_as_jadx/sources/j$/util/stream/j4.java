package j$.util.stream;
/* loaded from: classes2.dex */
final class j4 extends AbstractC0169t2 implements u4 {
    long b;
    boolean c;
    final /* synthetic */ boolean d;
    final /* synthetic */ k4 e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(k4 k4Var, InterfaceC0199z2 interfaceC0199z2, boolean z) {
        super(interfaceC0199z2);
        this.d = z;
        this.e = k4Var;
    }

    @Override // j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        boolean z;
        boolean z2;
        if (!this.c) {
            boolean test = this.e.m.test(i);
            this.c = !test;
            if (test) {
                z = false;
                z2 = this.d;
                if (z2 && !z) {
                    this.b++;
                }
                if (!z2 || z) {
                    this.a.accept(i);
                }
                return;
            }
        }
        z = true;
        z2 = this.d;
        if (z2) {
            this.b++;
        }
        if (!z2) {
        }
        this.a.accept(i);
    }

    @Override // j$.util.stream.u4
    public final long f() {
        return this.b;
    }
}
