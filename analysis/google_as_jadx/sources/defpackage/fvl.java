package defpackage;
/* compiled from: PG */
/* renamed from: fvl  reason: default package */
/* loaded from: classes.dex */
public final class fvl extends fvq {
    public final String a;

    public fvl(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fvl) && ogo.i(this.a, ((fvl) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ConversationThreadId(id=" + this.a + ")";
    }

    @Override // defpackage.fvq
    public final void a() {
    }
}
