package j$.util.stream;

import j$.util.OptionalDouble;
import java.util.function.DoubleConsumer;
/* loaded from: classes2.dex */
final class M extends Q implements InterfaceC0184w2 {
    static final L c;
    static final L d;

    static {
        EnumC0170t3 enumC0170t3 = EnumC0170t3.DOUBLE_VALUE;
        c = new L(true, enumC0170t3, OptionalDouble.a(), new C0152q(17), new C0122k(11));
        d = new L(false, enumC0170t3, OptionalDouble.a(), new C0152q(17), new C0122k(11));
    }

    @Override // j$.util.stream.Q, j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d2) {
        q(Double.valueOf(d2));
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.nio.channels.c.a(this, doubleConsumer);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.a) {
            return OptionalDouble.d(((Double) this.b).doubleValue());
        }
        return null;
    }
}
