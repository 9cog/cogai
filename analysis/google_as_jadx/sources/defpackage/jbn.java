package defpackage;
/* compiled from: PG */
/* renamed from: jbn  reason: default package */
/* loaded from: classes.dex */
public final class jbn {
    public final jbm a;
    public final Object b;

    public jbn(jbm jbmVar, Object obj) {
        ogo.e(jbmVar, "metadata");
        this.a = jbmVar;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jbn)) {
            return false;
        }
        jbn jbnVar = (jbn) obj;
        if (ogo.i(this.a, jbnVar.a) && ogo.i(this.b, jbnVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        Object obj = this.b;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "WrappedEntity(metadata=" + this.a + ", entity=" + this.b + ")";
    }
}
