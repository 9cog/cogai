package defpackage;
/* compiled from: PG */
/* renamed from: fvm  reason: default package */
/* loaded from: classes.dex */
public final class fvm extends fvq {
    private final String a;

    public fvm(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fvm) && ogo.i(this.a, ((fvm) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MessageId(id=" + this.a + ")";
    }

    @Override // defpackage.fvq
    public final void a() {
    }
}
