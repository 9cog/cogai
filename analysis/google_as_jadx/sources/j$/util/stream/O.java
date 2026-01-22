package j$.util.stream;

import j$.util.OptionalLong;
import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
final class O extends Q implements InterfaceC0194y2 {
    static final L c;
    static final L d;

    static {
        EnumC0170t3 enumC0170t3 = EnumC0170t3.LONG_VALUE;
        c = new L(true, enumC0170t3, OptionalLong.empty(), new C0152q(19), new C0122k(13));
        d = new L(false, enumC0170t3, OptionalLong.empty(), new C0152q(19), new C0122k(13));
    }

    @Override // j$.util.stream.Q, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        q(Long.valueOf(j));
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.nio.channels.c.b(this, longConsumer);
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.a) {
            return OptionalLong.of(((Long) this.b).longValue());
        }
        return null;
    }
}
