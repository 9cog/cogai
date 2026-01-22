package defpackage;
/* compiled from: PG */
/* renamed from: iio  reason: default package */
/* loaded from: classes.dex */
final class iio {
    public final lgq a;
    public final String b;

    public iio() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iio) {
            iio iioVar = (iio) obj;
            lgq lgqVar = this.a;
            if (lgqVar != null ? hie.T(lgqVar, iioVar.a) : iioVar.a == null) {
                String str = this.b;
                if (str != null ? str.equals(iioVar.b) : iioVar.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        lgq lgqVar = this.a;
        int i = 0;
        if (lgqVar == null) {
            hashCode = 0;
        } else {
            hashCode = lgqVar.hashCode();
        }
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode ^ 1000003) * 1000003) ^ i;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "CustomValues{downloadUrls=" + valueOf + ", downloadPackingScheme=" + this.b + "}";
    }

    public iio(lgq lgqVar, String str) {
        this.a = lgqVar;
        this.b = str;
    }
}
