package defpackage;

import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lmo  reason: default package */
/* loaded from: classes.dex */
public final class lmo extends lls implements Serializable {
    private static final long serialVersionUID = 0;
    final lls a;

    public lmo(lls llsVar) {
        this.a = llsVar;
    }

    @Override // defpackage.lls
    public final lls a() {
        return this.a;
    }

    @Override // defpackage.lls, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lmo) {
            return this.a.equals(((lmo) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString().concat(".reverse()");
    }
}
