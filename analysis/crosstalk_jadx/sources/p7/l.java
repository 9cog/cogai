package p7;

import java.util.List;
/* loaded from: classes.dex */
public final class l extends v {
    public static /* bridge */ /* synthetic */ int e(List list) {
        return n.e(list);
    }

    public static /* bridge */ /* synthetic */ void h() {
        n.h();
    }

    public static /* bridge */ /* synthetic */ int i(Iterable iterable, int i10) {
        return o.i(iterable, i10);
    }

    public static /* bridge */ /* synthetic */ Appendable t(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, y7.l lVar, int i11, Object obj) {
        Appendable s9;
        s9 = v.s(iterable, appendable, (r14 & 2) != 0 ? ", " : charSequence, (r14 & 4) != 0 ? "" : charSequence2, (r14 & 8) == 0 ? charSequence3 : "", (r14 & 16) != 0 ? -1 : i10, (r14 & 32) != 0 ? "..." : charSequence4, (r14 & 64) != 0 ? null : lVar);
        return s9;
    }

    public static /* bridge */ /* synthetic */ Comparable x(Iterable iterable) {
        return v.x(iterable);
    }
}
