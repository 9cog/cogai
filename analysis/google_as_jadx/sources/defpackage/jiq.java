package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: jiq  reason: default package */
/* loaded from: classes.dex */
public final class jiq {
    public final String a;
    private final List b;

    public jiq() {
        throw null;
    }

    public final String[] a() {
        return (String[]) this.b.toArray(new String[0]);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jiq) {
            jiq jiqVar = (jiq) obj;
            if (this.a.equals(jiqVar.a) && this.b.equals(jiqVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "SafeSql{query=" + this.a + ", queryArgs=" + obj + "}";
    }

    public jiq(String str, List list) {
        this.a = str;
        this.b = list;
    }
}
