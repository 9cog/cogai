package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: llr  reason: default package */
/* loaded from: classes.dex */
public final class llr extends lls implements Serializable {
    public static final llr a = new llr();
    private static final long serialVersionUID = 0;

    private llr() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.lls
    public final lls a() {
        return lmn.a;
    }

    @Override // defpackage.lls, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        hgz.at(comparable);
        hgz.at(comparable2);
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
