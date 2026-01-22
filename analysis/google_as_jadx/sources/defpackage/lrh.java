package defpackage;

import java.util.Comparator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lrh  reason: default package */
/* loaded from: classes.dex */
final class lrh implements Comparator {
    private final /* synthetic */ int a;

    public lrh(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (this.a != 0) {
            lrl a = lrl.a(obj);
            lrl a2 = lrl.a(obj2);
            if (a == a2) {
                int ordinal = a.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal == 3) {
                                return ((Double) obj).compareTo((Double) obj2);
                            }
                            throw null;
                        }
                        return ((Long) obj).compareTo((Long) obj2);
                    }
                    return ((String) obj).compareTo((String) obj2);
                }
                return ((Boolean) obj).compareTo((Boolean) obj2);
            }
            return a.compareTo(a2);
        }
        return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
    }
}
