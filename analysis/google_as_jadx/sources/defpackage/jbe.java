package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: jbe  reason: default package */
/* loaded from: classes.dex */
public final class jbe {
    public final String a = "deletionTrigger";
    private final Map b;

    public jbe(String str, Map map) {
        this.b = map;
    }

    public final String a(String str) {
        Object obj = this.b.get(str);
        if (obj != null) {
            return ((jbf) obj).a;
        }
        throw new IllegalArgumentException("Annotation '" + this + ".name' missing '" + str + "' parameter");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jbe)) {
            return false;
        }
        jbe jbeVar = (jbe) obj;
        if (ogo.i(this.a, jbeVar.a) && ogo.i(this.b, jbeVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "Annotation(name=" + this.a + ", params=" + this.b + ")";
    }
}
