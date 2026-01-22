package defpackage;

import java.io.Serializable;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: lep  reason: default package */
/* loaded from: classes.dex */
final class lep extends lls implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator a;

    public lep(Comparator comparator) {
        hgz.at(comparator);
        this.a = comparator;
    }

    @Override // defpackage.lls, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lep) {
            return this.a.equals(((lep) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
