package j$.util.stream;

import java.util.function.DoublePredicate;
/* loaded from: classes2.dex */
final class r4 extends AbstractC0164s2 implements u4 {
    final /* synthetic */ s4 b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(s4 s4Var, InterfaceC0199z2 interfaceC0199z2, boolean z) {
        super(interfaceC0199z2);
        this.b = s4Var;
    }

    @Override // j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        this.b.getClass();
        DoublePredicate doublePredicate = null;
        doublePredicate.test(d);
        throw null;
    }

    @Override // j$.util.stream.u4
    public final long f() {
        return 0L;
    }
}
