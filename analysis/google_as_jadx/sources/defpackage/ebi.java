package defpackage;
/* compiled from: PG */
/* renamed from: ebi  reason: default package */
/* loaded from: classes.dex */
public final class ebi {
    private final String a;
    private final lab b;

    public ebi() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ebi) {
            ebi ebiVar = (ebi) obj;
            if (this.a.equals(ebiVar.a) && this.b.equals(ebiVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "SamplingFilter{suffix=" + this.a + ", filter=" + obj + "}";
    }

    public ebi(lab labVar) {
        this.a = "";
        this.b = labVar;
    }
}
