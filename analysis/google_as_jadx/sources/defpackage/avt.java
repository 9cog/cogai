package defpackage;
/* compiled from: PG */
/* renamed from: avt  reason: default package */
/* loaded from: classes.dex */
public final class avt {
    public final String a;
    public final Long b;

    public avt(String str, Long l) {
        this.a = str;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof avt)) {
            return false;
        }
        avt avtVar = (avt) obj;
        if (ogo.i(this.a, avtVar.a) && ogo.i(this.b, avtVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "Preference(key=" + this.a + ", value=" + this.b + ')';
    }
}
