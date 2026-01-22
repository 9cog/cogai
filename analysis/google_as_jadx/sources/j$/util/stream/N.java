package j$.util.stream;

import j$.util.OptionalInt;
import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;
/* loaded from: classes2.dex */
final class N extends Q implements InterfaceC0189x2 {
    static final L c;
    static final L d;

    static {
        EnumC0170t3 enumC0170t3 = EnumC0170t3.INT_VALUE;
        c = new L(true, enumC0170t3, OptionalInt.a(), new C0152q(18), new C0122k(12));
        d = new L(false, enumC0170t3, OptionalInt.a(), new C0152q(18), new C0122k(12));
    }

    @Override // j$.util.stream.Q, j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        q(Integer.valueOf(i));
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.a) {
            return OptionalInt.d(((Integer) this.b).intValue());
        }
        return null;
    }
}
