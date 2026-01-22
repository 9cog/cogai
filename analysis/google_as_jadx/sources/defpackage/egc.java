package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: egc  reason: default package */
/* loaded from: classes.dex */
public final class egc implements Parcelable, dyk {
    public static final Parcelable.Creator CREATOR = new egb();
    public final long a;
    public final int b;

    public egc(long j, int i) {
        this.a = j;
        this.b = i;
    }

    @Override // defpackage.dyk
    public final /* bridge */ /* synthetic */ lhz a(Object obj) {
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egc)) {
            return false;
        }
        egc egcVar = (egc) obj;
        if (this.a == egcVar.a && this.b == egcVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (a.l(this.a) * 31) + this.b;
    }

    public final String toString() {
        return "LocationConfig(minUpdateIntervalSeconds=" + this.a + ", minTravelDistanceMeters=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ogo.e(parcel, "dest");
        parcel.writeLong(this.a);
        parcel.writeInt(this.b);
    }
}
