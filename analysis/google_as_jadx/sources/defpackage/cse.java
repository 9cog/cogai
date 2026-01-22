package defpackage;
/* compiled from: PG */
/* renamed from: cse  reason: default package */
/* loaded from: classes.dex */
final class cse {
    public final cre a;
    public final man b;

    public cse() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cse) {
            cse cseVar = (cse) obj;
            if (this.a.equals(cseVar.a) && this.b.equals(cseVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        man manVar = this.b;
        String obj = this.a.toString();
        String obj2 = manVar.toString();
        return "DownloadMetadata{downloadMode=" + obj + ", downloadFuture=" + obj2 + "}";
    }

    public cse(cre creVar, man manVar) {
        if (creVar == null) {
            throw new NullPointerException("Null downloadMode");
        }
        this.a = creVar;
        this.b = manVar;
    }
}
