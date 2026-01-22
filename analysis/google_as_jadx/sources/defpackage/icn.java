package defpackage;
/* compiled from: PG */
/* renamed from: icn  reason: default package */
/* loaded from: classes.dex */
public final class icn {
    public final hvj a;
    public final hvj b;

    public icn() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof icn) {
            icn icnVar = (icn) obj;
            hvj hvjVar = this.a;
            if (hvjVar != null ? hvjVar.equals(icnVar.a) : icnVar.a == null) {
                hvj hvjVar2 = this.b;
                if (hvjVar2 != null ? hvjVar2.equals(icnVar.b) : icnVar.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        hvj hvjVar = this.a;
        int i = 0;
        if (hvjVar == null) {
            hashCode = 0;
        } else {
            hashCode = hvjVar.hashCode();
        }
        hvj hvjVar2 = this.b;
        if (hvjVar2 != null) {
            i = hvjVar2.hashCode();
        }
        return ((hashCode ^ 1000003) * 1000003) ^ i;
    }

    public final String toString() {
        hvj hvjVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(hvjVar);
        return "GroupPair{pendingGroup=" + valueOf + ", downloadedGroup=" + valueOf2 + "}";
    }

    public icn(hvj hvjVar, hvj hvjVar2) {
        this.a = hvjVar;
        this.b = hvjVar2;
    }
}
