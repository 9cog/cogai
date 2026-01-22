package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: gaq  reason: default package */
/* loaded from: classes.dex */
public final class gaq implements Parcelable {
    public static final Parcelable.Creator CREATOR = new gap();
    public final String a;
    public final int b;

    public gaq(String str, int i) {
        ogo.e(str, "pkg");
        this.a = str;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gaq)) {
            return false;
        }
        gaq gaqVar = (gaq) obj;
        if (ogo.i(this.a, gaqVar.a) && this.b == gaqVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "AppId(pkg=" + this.a + ", userId=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ogo.e(parcel, "dest");
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
    }
}
