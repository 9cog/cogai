package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: buq  reason: default package */
/* loaded from: classes.dex */
public final class buq {
    public final bvx a;
    public final boc b;

    public buq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof buq) {
            buq buqVar = (buq) obj;
            if (this.a.equals(buqVar.a) && this.b.equals(buqVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        boc bocVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(bocVar);
        return "EvaluationContext{unpackedModel=" + valueOf + ", autofillContext=" + valueOf2 + "}";
    }

    public buq(bvx bvxVar, boc bocVar) {
        this.a = bvxVar;
        this.b = bocVar;
    }
}
