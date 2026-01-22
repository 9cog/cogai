package j$.util.stream;

import j$.util.Optional;
/* loaded from: classes2.dex */
final class P extends Q {
    static final L c;
    static final L d;

    static {
        EnumC0170t3 enumC0170t3 = EnumC0170t3.REFERENCE;
        c = new L(true, enumC0170t3, Optional.empty(), new C0152q(20), new C0122k(14));
        d = new L(false, enumC0170t3, Optional.empty(), new C0152q(20), new C0122k(14));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.a) {
            return Optional.of(this.b);
        }
        return null;
    }
}
