package defpackage;
/* compiled from: PG */
/* renamed from: jfz  reason: default package */
/* loaded from: classes.dex */
public final class jfz {
    private final jfv a;

    public jfz() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jfz) && ogo.i(this.a, ((jfz) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public /* synthetic */ jfz(byte[] bArr) {
        this.a = new jfv(obr.H(new jfv((byte[]) null).a));
    }
}
