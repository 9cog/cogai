package defpackage;
/* compiled from: PG */
/* renamed from: iuh  reason: default package */
/* loaded from: classes.dex */
public final class iuh {
    public final ivr a;
    public final ivc b;
    public final mar c;
    public final iri d;
    public final idq e;

    public iuh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        ivc ivcVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof iuh) {
            iuh iuhVar = (iuh) obj;
            if (this.a.equals(iuhVar.a) && ((ivcVar = this.b) != null ? ivcVar.equals(iuhVar.b) : iuhVar.b == null) && this.c.equals(iuhVar.c) && this.d.equals(iuhVar.d) && this.e.equals(iuhVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() ^ 1000003;
        ivc ivcVar = this.b;
        if (ivcVar == null) {
            hashCode = 0;
        } else {
            hashCode = ivcVar.hashCode();
        }
        return this.e.hashCode() ^ (((((((hashCode2 * 1000003) ^ hashCode) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        idq idqVar = this.e;
        iri iriVar = this.d;
        mar marVar = this.c;
        ivc ivcVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(ivcVar);
        String valueOf3 = String.valueOf(marVar);
        String valueOf4 = String.valueOf(iriVar);
        String valueOf5 = String.valueOf(idqVar);
        return "DownloadJobConfig{scheduler=" + valueOf + ", retryParameters=" + valueOf2 + ", controlExecutor=" + valueOf3 + ", downloadFetcher=" + valueOf4 + ", downloadQueue=" + valueOf5 + "}";
    }

    public iuh(ivr ivrVar, ivc ivcVar, mar marVar, iri iriVar, idq idqVar) {
        this.a = ivrVar;
        this.b = ivcVar;
        this.c = marVar;
        this.d = iriVar;
        this.e = idqVar;
    }
}
