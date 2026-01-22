package defpackage;
/* compiled from: PG */
/* renamed from: ini  reason: default package */
/* loaded from: classes.dex */
public final class ini {
    public final String a;

    public ini() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ini)) {
            return false;
        }
        ini iniVar = (ini) obj;
        String str = this.a;
        if (str == null) {
            if (iniVar.a == null) {
                return true;
            }
            return false;
        }
        return str.equals(iniVar.a);
    }

    public final int hashCode() {
        int hashCode;
        String str = this.a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode ^ 1000003;
    }

    public final String toString() {
        String str = this.a;
        if (str == null) {
            return "";
        }
        return str;
    }

    public ini(String str) {
        this.a = str;
    }
}
