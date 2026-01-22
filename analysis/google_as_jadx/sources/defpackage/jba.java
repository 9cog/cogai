package defpackage;
/* compiled from: PG */
/* renamed from: jba  reason: default package */
/* loaded from: classes.dex */
public final class jba {
    public final jbc a;
    private final boolean b;

    public jba(jbc jbcVar) {
        ogo.e(jbcVar, "medium");
        this.a = jbcVar;
        this.b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jba)) {
            return false;
        }
        jba jbaVar = (jba) obj;
        if (this.a != jbaVar.a) {
            return false;
        }
        boolean z = jbaVar.b;
        return true;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 1237;
    }

    public final String toString() {
        return "PolicyRetention(medium=" + this.a + ", encryptionRequired=false)";
    }
}
