package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cpo  reason: default package */
/* loaded from: classes.dex */
public final class cpo {
    public static final cpn a = cpn.NO_RECENT_CHOICE;
    public final cpn b;
    public final Optional c;
    public final long d;

    public cpo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cpo) {
            cpo cpoVar = (cpo) obj;
            if (this.b.equals(cpoVar.b) && this.c.equals(cpoVar.c) && this.d == cpoVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode();
        long j = this.d;
        return ((int) (j ^ (j >>> 32))) ^ (hashCode * 1000003);
    }

    public final String toString() {
        Optional optional = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(optional);
        return "ConfirmationDialogChoice{choiceType=" + valueOf + ", packageName=" + valueOf2 + ", timestamp=" + this.d + "}";
    }

    public cpo(cpn cpnVar, Optional optional, long j) {
        this.b = cpnVar;
        this.c = optional;
        this.d = j;
    }
}
