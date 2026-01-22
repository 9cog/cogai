package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: gag  reason: default package */
/* loaded from: classes.dex */
public final class gag implements Parcelable {
    public static final Parcelable.Creator CREATOR = new gae(3);
    private final String a;
    private final String b;

    public gag(String str, String str2) {
        ogo.e(str, "name");
        ogo.e(str2, "label");
        this.a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gag)) {
            return false;
        }
        gag gagVar = (gag) obj;
        if (ogo.i(this.a, gagVar.a) && ogo.i(this.b, gagVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "Relation(name=" + this.a + ", label=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ogo.e(parcel, "dest");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }
}
