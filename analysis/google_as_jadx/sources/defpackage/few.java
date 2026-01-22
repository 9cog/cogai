package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: few  reason: default package */
/* loaded from: classes.dex */
public final class few implements Comparator {
    final /* synthetic */ Comparator a;

    public few(Comparator comparator) {
        this.a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare = this.a.compare(obj, obj2);
        if (compare != 0) {
            return compare;
        }
        return obr.n(Integer.valueOf(((Number) ((ocb) obj2).b).intValue()), Integer.valueOf(((Number) ((ocb) obj).b).intValue()));
    }
}
