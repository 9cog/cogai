package j$.util.stream;
/* loaded from: classes2.dex */
final class f4 extends AbstractC0179v2 implements u4 {
    long b;
    boolean c;
    final /* synthetic */ boolean d;
    final /* synthetic */ g4 e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(g4 g4Var, InterfaceC0199z2 interfaceC0199z2, boolean z) {
        super(interfaceC0199z2);
        this.d = z;
        this.e = g4Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z;
        boolean z2;
        if (!this.c) {
            boolean test = this.e.m.test(obj);
            this.c = !test;
            if (test) {
                z = false;
                z2 = this.d;
                if (z2 && !z) {
                    this.b++;
                }
                if (!z2 || z) {
                    this.a.accept((InterfaceC0199z2) obj);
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
        this.a.accept((InterfaceC0199z2) obj);
    }

    @Override // j$.util.stream.u4
    public final long f() {
        return this.b;
    }
}
