package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
/* compiled from: PG */
/* renamed from: hnh  reason: default package */
/* loaded from: classes.dex */
public final class hnh extends hmw implements Comparable {
    public static final Parcelable.Creator CREATOR = new hni();
    public final int a;
    public final hnq[] b;
    public final String[] c;
    public final Map d = new TreeMap();

    public hnh(int i, hnq[] hnqVarArr, String[] strArr) {
        this.a = i;
        this.b = hnqVarArr;
        for (hnq hnqVar : hnqVarArr) {
            this.d.put(hnqVar.a, hnqVar);
        }
        this.c = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.a - ((hnh) obj).a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hnh) {
            hnh hnhVar = (hnh) obj;
            if (this.a == hnhVar.a && a.m(this.d, hnhVar.d) && Arrays.equals(this.c, hnhVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configuration(");
        sb.append(this.a);
        sb.append(", (");
        for (hnq hnqVar : this.d.values()) {
            sb.append(hnqVar);
            sb.append(", ");
        }
        sb.append("), (");
        String[] strArr = this.c;
        if (strArr != null) {
            for (String str : strArr) {
                sb.append(str);
                sb.append(", ");
            }
        } else {
            sb.append("null");
        }
        sb.append("))");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 2, this.a);
        hnd.q(parcel, 3, this.b, i);
        String[] strArr = this.c;
        if (strArr != null) {
            int d = hnd.d(parcel, 4);
            parcel.writeStringArray(strArr);
            hnd.e(parcel, d);
        }
        hnd.e(parcel, c);
    }
}
