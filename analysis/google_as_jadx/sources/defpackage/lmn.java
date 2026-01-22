package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lmn  reason: default package */
/* loaded from: classes.dex */
final class lmn extends lls implements Serializable {
    static final lmn a = new lmn();
    private static final long serialVersionUID = 0;

    private lmn() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.lls
    public final lls a() {
        return llr.a;
    }

    @Override // defpackage.lls, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        hgz.at(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
