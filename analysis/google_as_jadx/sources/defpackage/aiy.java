package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: aiy  reason: default package */
/* loaded from: classes.dex */
public final class aiy {
    public final String a;
    public final boolean b;
    public final List c;
    public List d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public aiy(String str, boolean z, List list, List list2) {
        ogo.e(str, "name");
        ogo.e(list, "columns");
        ogo.e(list2, "orders");
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                list2.add("ASC");
            }
        }
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aiy) {
            aiy aiyVar = (aiy) obj;
            if (this.b == aiyVar.b && ogo.i(this.c, aiyVar.c) && ogo.i(this.d, aiyVar.d)) {
                if (ogy.Q(this.a, "index_")) {
                    return ogy.Q(aiyVar.a, "index_");
                }
                return ogo.i(this.a, aiyVar.a);
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        if (ogy.Q(this.a, "index_")) {
            hashCode = -1184239155;
        } else {
            hashCode = this.a.hashCode();
        }
        return (((((hashCode * 31) + (this.b ? 1 : 0)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final String toString() {
        String q;
        StringBuilder sb = new StringBuilder("\n            |Index {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   unique = '");
        sb.append(this.b);
        sb.append("',\n            |   columns = {");
        wo.k(this.c);
        sb.append(ocn.a);
        sb.append("\n            |   orders = {");
        wo.j(this.d);
        sb.append(ocn.a);
        sb.append("\n            |}\n        ");
        q = ogo.q(new oim(ogy.u(ogy.S(sb.toString())), new oit(0)), "\n");
        return q;
    }
}
