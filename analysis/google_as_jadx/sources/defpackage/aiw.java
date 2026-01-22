package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: aiw  reason: default package */
/* loaded from: classes.dex */
public final class aiw {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public aiw(String str, String str2, boolean z, int i, String str3, int i2) {
        ogo.e(str, "name");
        ogo.e(str2, "type");
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        int i3 = 5;
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.ROOT);
            ogo.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (ogy.y(upperCase, "INT")) {
                i3 = 3;
            } else if (!ogy.y(upperCase, "CHAR") && !ogy.y(upperCase, "CLOB") && !ogy.y(upperCase, "TEXT")) {
                if (!ogy.y(upperCase, "BLOB")) {
                    i3 = (ogy.y(upperCase, "REAL") || ogy.y(upperCase, "FLOA") || ogy.y(upperCase, "DOUB")) ? 4 : 1;
                }
            } else {
                i3 = 2;
            }
        }
        this.g = i3;
    }

    public final boolean a() {
        if (this.d > 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (this == obj) {
            return true;
        }
        if (obj instanceof aiw) {
            aiw aiwVar = (aiw) obj;
            if (a() == aiwVar.a() && ogo.i(this.a, aiwVar.a) && this.c == aiwVar.c && ((this.f != 1 || aiwVar.f != 2 || (str3 = this.e) == null || wo.l(str3, aiwVar.e)) && ((this.f != 2 || aiwVar.f != 1 || (str2 = aiwVar.e) == null || wo.l(str2, this.e)) && ((this.f != aiwVar.f || ((str = this.e) == null ? aiwVar.e == null : wo.l(str, aiwVar.e))) && this.g == aiwVar.g)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() * 31;
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        return ((((hashCode + this.g) * 31) + i) * 31) + this.d;
    }

    public final String toString() {
        String q;
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        q = ogo.q(new oim(ogy.u(ogy.S(sb.toString())), new oit(0)), "\n");
        return q;
    }
}
