package defpackage;
/* compiled from: PG */
/* renamed from: cag  reason: default package */
/* loaded from: classes.dex */
public final class cag extends cah {
    public final bol a;
    public final bol b;
    private volatile transient lhz d;

    public cag(bol bolVar, bol bolVar2) {
        if (bolVar != null) {
            this.a = bolVar;
            if (bolVar2 != null) {
                this.b = bolVar2;
                return;
            }
            throw new NullPointerException("Null fromFinalRanker");
        }
        throw new NullPointerException("Null fromCandidateProviders");
    }

    @Override // defpackage.cah
    public final bol a() {
        return this.a;
    }

    @Override // defpackage.cah
    public final bol b() {
        return this.b;
    }

    @Override // defpackage.cah
    public final lhz c() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    lhx lhxVar = new lhx();
                    lhxVar.i(this.a.f());
                    lhxVar.i(this.b.f());
                    this.d = lhxVar.f();
                    if (this.d == null) {
                        throw new NullPointerException("allCandidates() cannot return null");
                    }
                }
            }
        }
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cah) {
            cah cahVar = (cah) obj;
            if (this.a.equals(cahVar.a()) && this.b.equals(cahVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        bol bolVar = this.b;
        String obj = this.a.toString();
        String obj2 = bolVar.toString();
        return "AllCandidateEvaluations{fromCandidateProviders=" + obj + ", fromFinalRanker=" + obj2 + "}";
    }
}
