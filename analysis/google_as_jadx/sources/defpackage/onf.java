package defpackage;
/* compiled from: PG */
/* renamed from: onf  reason: default package */
/* loaded from: classes.dex */
public final class onf extends ong {
    public final Throwable a;

    public onf(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof onf) && ogo.i(this.a, ((onf) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // defpackage.ong
    public final String toString() {
        return "Closed(" + this.a + ")";
    }
}
