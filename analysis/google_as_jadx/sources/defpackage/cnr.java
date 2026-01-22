package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cnr  reason: default package */
/* loaded from: classes.dex */
public final class cnr {
    public final Optional a;
    public final Optional b;
    public final Optional c;
    public final Optional d;
    public final Optional e;

    public cnr() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cnr) {
            cnr cnrVar = (cnr) obj;
            if (this.a.equals(cnrVar.a) && this.b.equals(cnrVar.b) && this.c.equals(cnrVar.c) && this.d.equals(cnrVar.d) && this.e.equals(cnrVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        return this.e.hashCode() ^ (((hashCode * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.e;
        Optional optional2 = this.d;
        Optional optional3 = this.c;
        Optional optional4 = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(optional4);
        String valueOf3 = String.valueOf(optional3);
        String valueOf4 = String.valueOf(optional2);
        String valueOf5 = String.valueOf(optional);
        return "CaptionsDownloadLoggingInfo{durationMillis=" + valueOf + ", locale=" + valueOf2 + ", errorCode=" + valueOf3 + ", modelDownloadSource=" + valueOf4 + ", downloadMode=" + valueOf5 + "}";
    }

    public cnr(Optional optional, Optional optional2, Optional optional3, Optional optional4, Optional optional5) {
        this.a = optional;
        this.b = optional2;
        this.c = optional3;
        this.d = optional4;
        this.e = optional5;
    }
}
