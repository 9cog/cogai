package defpackage;
/* compiled from: PG */
/* renamed from: ios  reason: default package */
/* loaded from: classes.dex */
public final class ios {
    public final ily a;
    public final String b;

    public ios() {
        throw null;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ios) {
            ios iosVar = (ios) obj;
            if (this.a.equals(iosVar.a) && ((str = this.b) != null ? str.equals(iosVar.b) : iosVar.b == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() ^ 1000003;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode ^ (hashCode2 * 1000003);
    }

    public final String toString() {
        kzh kzhVar = new kzh("");
        kzhVar.d();
        kzhVar.b("name", this.a);
        kzhVar.b("scheme", this.b);
        return kzhVar.toString();
    }

    public ios(ily ilyVar, String str) {
        if (ilyVar == null) {
            throw new NullPointerException("Null name");
        }
        this.a = ilyVar;
        this.b = str;
    }
}
