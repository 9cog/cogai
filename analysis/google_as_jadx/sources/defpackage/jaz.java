package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jaz  reason: default package */
/* loaded from: classes.dex */
public final class jaz {
    public final List a;
    public final Set b;
    public final Map c;
    public final List d;
    private final List e;

    /* JADX WARN: Removed duplicated region for block: B:5:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jaz(List list, Set set, Map map, List list2, List list3) {
        ogo.e(list, "fieldPath");
        ogo.e(list2, "subfields");
        ogo.e(list3, "annotations");
        this.a = list;
        this.b = set;
        this.c = map;
        this.d = list2;
        this.e = list3;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            jaz jazVar = (jaz) it.next();
            if (this.a.size() >= jazVar.a.size() || !ogo.i(jazVar.a.subList(0, this.a.size()), this.a)) {
                List list4 = this.a;
                List list5 = jazVar.a;
                throw new IllegalArgumentException("Subfield's field path must be nested inside parent's field path, but got parent: '" + list4 + "', child: '" + list5 + "'.");
            }
            while (it.hasNext()) {
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jaz)) {
            return false;
        }
        jaz jazVar = (jaz) obj;
        if (ogo.i(this.a, jazVar.a) && ogo.i(this.b, jazVar.b) && ogo.i(this.c, jazVar.c) && ogo.i(this.d, jazVar.d) && ogo.i(this.e, jazVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "PolicyField(fieldPath=" + this.a + ", rawUsages=" + this.b + ", redactedUsages=" + this.c + ", subfields=" + this.d + ", annotations=" + this.e + ")";
    }
}
