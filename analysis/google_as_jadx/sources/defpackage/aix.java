package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: aix  reason: default package */
/* loaded from: classes.dex */
public final class aix {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public aix(String str, String str2, String str3, List list, List list2) {
        ogo.e(str, "referenceTable");
        ogo.e(str2, "onDelete");
        ogo.e(str3, "onUpdate");
        ogo.e(list, "columnNames");
        ogo.e(list2, "referenceColumnNames");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aix) {
            aix aixVar = (aix) obj;
            if (ogo.i(this.a, aixVar.a) && ogo.i(this.b, aixVar.b) && ogo.i(this.c, aixVar.c) && ogo.i(this.d, aixVar.d)) {
                return ogo.i(this.e, aixVar.e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        String q;
        StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(this.a);
        sb.append("',\n            |   onDelete = '");
        sb.append(this.b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(this.c);
        sb.append("',\n            |   columnNames = {");
        wo.k(obr.ao(this.d));
        sb.append(ocn.a);
        sb.append("\n            |   referenceColumnNames = {");
        wo.j(obr.ao(this.e));
        sb.append(ocn.a);
        sb.append("\n            |}\n        ");
        q = ogo.q(new oim(ogy.u(ogy.S(sb.toString())), new oit(0)), "\n");
        return q;
    }
}
