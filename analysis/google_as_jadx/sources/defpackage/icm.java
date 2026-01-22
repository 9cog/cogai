package defpackage;
/* compiled from: PG */
/* renamed from: icm  reason: default package */
/* loaded from: classes.dex */
public final class icm {
    public final hvs a;
    public final hvj b;

    public icm() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof icm) {
            icm icmVar = (icm) obj;
            if (this.a.equals(icmVar.a) && this.b.equals(icmVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        hvj hvjVar = this.b;
        String obj = this.a.toString();
        String obj2 = hvjVar.toString();
        return "GroupKeyAndGroup{groupKey=" + obj + ", dataFileGroup=" + obj2 + "}";
    }

    public icm(hvs hvsVar, hvj hvjVar) {
        if (hvsVar == null) {
            throw new NullPointerException("Null groupKey");
        }
        this.a = hvsVar;
        if (hvjVar != null) {
            this.b = hvjVar;
            return;
        }
        throw new NullPointerException("Null dataFileGroup");
    }
}
