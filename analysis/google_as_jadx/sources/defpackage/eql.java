package defpackage;
/* compiled from: PG */
/* renamed from: eql  reason: default package */
/* loaded from: classes.dex */
public final class eql {
    public final bpv a;
    public final String b;
    public final iir c;

    public eql() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eql) {
            eql eqlVar = (eql) obj;
            if (this.a.equals(eqlVar.a) && this.b.equals(eqlVar.b) && this.c.equals(eqlVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        iir iirVar = this.c;
        String obj = this.a.toString();
        String obj2 = iirVar.toString();
        return "Entity{entity=" + obj + ", requestText=" + this.b + ", metadata=" + obj2 + "}";
    }

    public eql(bpv bpvVar, String str, iir iirVar) {
        if (bpvVar == null) {
            throw new NullPointerException("Null entity");
        }
        this.a = bpvVar;
        this.b = str;
        if (iirVar != null) {
            this.c = iirVar;
            return;
        }
        throw new NullPointerException("Null metadata");
    }
}
