package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: jss  reason: default package */
/* loaded from: classes.dex */
public final class jss {
    public final int a;
    public final int b;
    public final ArrayList c;

    public jss() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jss) {
            jss jssVar = (jss) obj;
            if (this.a == jssVar.a && this.b == jssVar.b && this.c.equals(jssVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        ArrayList arrayList = this.c;
        return ((this.b ^ ((i ^ 1000003) * 1000003)) * 1000003) ^ arrayList.hashCode();
    }

    public final String toString() {
        String obj = this.c.toString();
        return "AlternativeSpan{start=" + this.a + ", end=" + this.b + ", alternatives=" + obj + "}";
    }

    public jss(int i, int i2, ArrayList arrayList) {
        this.a = i;
        this.b = i2;
        this.c = arrayList;
    }
}
