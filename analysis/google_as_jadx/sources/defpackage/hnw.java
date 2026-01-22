package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hnw  reason: default package */
/* loaded from: classes.dex */
public final class hnw extends hmw implements Comparable {
    public static final Parcelable.Creator CREATOR = new hnx();
    public final int a;
    public final int b;

    public hnw(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(hnw hnwVar) {
        int i = this.a;
        int i2 = hnwVar.a;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int i3 = this.b;
        int i4 = hnwVar.b;
        if (i3 < i4) {
            return -1;
        }
        if (i3 > i4) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hnw) || compareTo((hnw) obj) != 0) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return "GenericDimension(" + this.a + ", " + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, this.a);
        hnd.h(parcel, 2, this.b);
        hnd.e(parcel, c);
    }
}
