package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: jjj  reason: default package */
/* loaded from: classes.dex */
public final class jjj {
    public final int a;

    public jjj() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof jjj) && this.a == ((jjj) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        a.Q(i);
        return i ^ (-74378018);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("app ID: 1673");
        if (this.a != 1) {
            sb.append("product ID: ");
            switch (this.a) {
                case 1:
                    str = "UNKNOWN";
                    break;
                case 2:
                    str = "FAKE_APP";
                    break;
                case 3:
                    str = "AGSA_STARTUP";
                    break;
                case 4:
                    str = "DISCOVER";
                    break;
                case Barcode.PRODUCT /* 5 */:
                    str = "TEST";
                    break;
                case Barcode.SMS /* 6 */:
                    str = "ASSISTANT_LITE";
                    break;
                case Barcode.TEXT /* 7 */:
                    str = "XBLEND";
                    break;
                case 8:
                    str = "SEARCHBOX";
                    break;
                default:
                    str = "AGSA_RUBIDIUM";
                    break;
            }
            sb.append(str);
            sb.append(" (ID ");
            sb.append(this.a - 1);
            sb.append(")");
        }
        return sb.toString();
    }

    public jjj(int i) {
        if (i == 0) {
            throw new NullPointerException("Null productId");
        }
        this.a = i;
    }
}
