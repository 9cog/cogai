package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lfh  reason: default package */
/* loaded from: classes.dex */
final class lfh extends lfi implements Serializable {
    public static final lfh a = new lfh();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.lfi
    public final /* bridge */ /* synthetic */ Comparable a(Comparable comparable) {
        int intValue = ((Integer) comparable).intValue();
        if (intValue == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(intValue + 1);
    }

    @Override // defpackage.lfi
    public final /* bridge */ /* synthetic */ Comparable b(Comparable comparable) {
        int intValue = ((Integer) comparable).intValue();
        if (intValue == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(intValue - 1);
    }

    public final Integer c() {
        return Integer.MAX_VALUE;
    }

    public final Integer d() {
        return Integer.MIN_VALUE;
    }

    public final String toString() {
        return "DiscreteDomain.integers()";
    }
}
