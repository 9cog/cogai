package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hns  reason: default package */
/* loaded from: classes.dex */
public final class hns extends hmw {
    public static final Parcelable.Creator CREATOR = new hnt();
    public final String a;
    public final String b;
    public final hnq c;
    public final boolean d;

    public hns(String str, String str2, hnq hnqVar, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = hnqVar;
        this.d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(StringBuilder sb) {
        sb.append("FlagOverride(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        this.c.a(sb);
        sb.append(", ");
        sb.append(this.d);
        sb.append(")");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hns)) {
            return false;
        }
        hns hnsVar = (hns) obj;
        if (a.m(this.a, hnsVar.a) && a.m(this.b, hnsVar.b) && a.m(this.c, hnsVar.c) && this.d == hnsVar.d) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.p(parcel, 2, this.a);
        hnd.p(parcel, 3, this.b);
        hnd.o(parcel, 4, this.c, i);
        hnd.f(parcel, 5, this.d);
        hnd.e(parcel, c);
    }
}
