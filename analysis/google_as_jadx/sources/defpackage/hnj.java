package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
/* compiled from: PG */
/* renamed from: hnj  reason: default package */
/* loaded from: classes.dex */
public final class hnj extends hmw {
    public static final Parcelable.Creator CREATOR = new hnk();
    public final String a;
    public final byte[] b;
    public final String c;
    public final hnh[] d;
    public final Map e = new TreeMap();
    public final boolean f;
    public final long g;

    public hnj(String str, String str2, hnh[] hnhVarArr, boolean z, byte[] bArr, long j) {
        this.a = str;
        this.c = str2;
        this.d = hnhVarArr;
        this.f = z;
        this.b = bArr;
        this.g = j;
        for (hnh hnhVar : hnhVarArr) {
            this.e.put(Integer.valueOf(hnhVar.a), hnhVar);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hnj) {
            hnj hnjVar = (hnj) obj;
            if (a.m(this.a, hnjVar.a) && a.m(this.c, hnjVar.c) && this.e.equals(hnjVar.e) && this.f == hnjVar.f && Arrays.equals(this.b, hnjVar.b) && this.g == hnjVar.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, this.e, Boolean.valueOf(this.f), this.b, Long.valueOf(this.g)});
    }

    public final String toString() {
        String encodeToString;
        StringBuilder sb = new StringBuilder("Configurations('");
        sb.append(this.a);
        sb.append("', '");
        sb.append(this.c);
        sb.append("', (");
        for (hnh hnhVar : this.e.values()) {
            sb.append(hnhVar);
            sb.append(", ");
        }
        sb.append("), ");
        sb.append(this.f);
        sb.append(", ");
        byte[] bArr = this.b;
        if (bArr == null) {
            encodeToString = "null";
        } else {
            encodeToString = Base64.encodeToString(bArr, 3);
        }
        sb.append(encodeToString);
        sb.append(", ");
        sb.append(this.g);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.p(parcel, 2, this.a);
        hnd.p(parcel, 3, this.c);
        hnd.q(parcel, 4, this.d, i);
        hnd.f(parcel, 5, this.f);
        hnd.k(parcel, 6, this.b);
        hnd.i(parcel, 7, this.g);
        hnd.e(parcel, c);
    }
}
