package defpackage;
/* compiled from: PG */
/* renamed from: axv  reason: default package */
/* loaded from: classes.dex */
public final class axv {
    public static final String a = apt.a("NetworkRequestCompat");
    public final Object b;

    public axv() {
        this((byte[]) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof axv) && ogo.i(this.b, ((axv) obj).b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.b + ')';
    }

    public axv(Object obj) {
        this.b = obj;
    }

    public /* synthetic */ axv(byte[] bArr) {
        this((Object) null);
    }
}
