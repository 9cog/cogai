package j$.util.stream;

import java.util.function.LongPredicate;
/* loaded from: classes2.dex */
final class n4 extends AbstractC0174u2 implements u4 {
    final /* synthetic */ o4 b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(o4 o4Var, InterfaceC0199z2 interfaceC0199z2, boolean z) {
        super(interfaceC0199z2);
        this.b = o4Var;
    }

    @Override // j$.util.stream.InterfaceC0194y2, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        this.b.getClass();
        LongPredicate longPredicate = null;
        longPredicate.test(j);
        throw null;
    }

    @Override // j$.util.stream.u4
    public final long f() {
        return 0L;
    }
}
