package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: gad  reason: default package */
/* loaded from: classes.dex */
public final class gad implements Parcelable {
    public static final Parcelable.Creator CREATOR = new gae(1);
    public final String a;
    private final String b;
    private final String c;

    public gad(String str, String str2, String str3) {
        ogo.e(str, "displayName");
        ogo.e(str2, "givenName");
        ogo.e(str3, "familyName");
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gad)) {
            return false;
        }
        gad gadVar = (gad) obj;
        if (ogo.i(this.a, gadVar.a) && ogo.i(this.b, gadVar.b) && ogo.i(this.c, gadVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return "ContactName(displayName=" + this.a + ", givenName=" + this.b + ", familyName=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ogo.e(parcel, "dest");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }
}
