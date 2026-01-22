package defpackage;
/* compiled from: PG */
/* renamed from: fvo  reason: default package */
/* loaded from: classes.dex */
public final class fvo extends fvq {
    private final String a = "DEVICE_USER";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fvo) && ogo.i(this.a, ((fvo) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PersonId(id=" + this.a + ")";
    }

    @Override // defpackage.fvq
    public final void a() {
    }
}
