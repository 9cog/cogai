package defpackage;
/* compiled from: PG */
/* renamed from: jjz  reason: default package */
/* loaded from: classes.dex */
public final class jjz {
    public final osl a;
    public final boolean b;
    private final lhz c;
    private final jjk d;
    private final lgq e;

    public jjz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjz) {
            jjz jjzVar = (jjz) obj;
            if (this.a.equals(jjzVar.a) && this.c.equals(jjzVar.c) && this.d.equals(jjzVar.d)) {
                boolean z = jjzVar.b;
                if (hie.T(this.e, jjzVar.e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode();
        return this.e.hashCode() ^ (((((hashCode * 1000003) ^ this.d.hashCode()) * 1000003) ^ 1237) * 1000003);
    }

    public final String toString() {
        lgq lgqVar = this.e;
        jjk jjkVar = this.d;
        lhz lhzVar = this.c;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(lhzVar);
        String valueOf3 = String.valueOf(jjkVar);
        String valueOf4 = String.valueOf(lgqVar);
        return "AppFlowLoggingData{appFlow=" + valueOf + ", testCodes=" + valueOf2 + ", appFlowType=" + valueOf3 + ", sampledOut=false, globalMetadata=" + valueOf4 + "}";
    }

    public jjz(osl oslVar, lhz lhzVar, jjk jjkVar, boolean z, lgq lgqVar) {
        this.a = oslVar;
        this.c = lhzVar;
        this.d = jjkVar;
        this.b = false;
        this.e = lgqVar;
    }
}
