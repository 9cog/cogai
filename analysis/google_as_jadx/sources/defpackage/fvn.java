package defpackage;
/* compiled from: PG */
/* renamed from: fvn  reason: default package */
/* loaded from: classes.dex */
public final class fvn extends fvq {
    public final String a;

    public fvn(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fvn) && ogo.i(this.a, ((fvn) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ParticipantId(id=" + this.a + ")";
    }

    @Override // defpackage.fvq
    public final void a() {
    }
}
