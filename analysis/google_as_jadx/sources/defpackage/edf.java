package defpackage;
/* compiled from: PG */
/* renamed from: edf  reason: default package */
/* loaded from: classes.dex */
public final class edf {
    public final Object a;
    public final int b;

    public edf() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof edf) {
            edf edfVar = (edf) obj;
            if (this.a.equals(edfVar.a) && this.b == edfVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "SuppliedModel{model=" + obj + ", version=" + this.b + "}";
    }

    public edf(Object obj, int i) {
        if (obj == null) {
            throw new NullPointerException("Null model");
        }
        this.a = obj;
        this.b = i;
    }
}
