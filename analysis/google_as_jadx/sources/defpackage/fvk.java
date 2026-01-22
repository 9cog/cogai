package defpackage;
/* compiled from: PG */
/* renamed from: fvk  reason: default package */
/* loaded from: classes.dex */
public final class fvk extends fvq {
    public final String a;

    public fvk(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fvk) && ogo.i(this.a, ((fvk) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ConversationFragmentId(id=" + this.a + ")";
    }

    @Override // defpackage.fvq
    public final void a() {
    }
}
