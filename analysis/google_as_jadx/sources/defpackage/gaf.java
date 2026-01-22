package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: gaf  reason: default package */
/* loaded from: classes.dex */
public final class gaf implements Parcelable {
    public static final Parcelable.Creator CREATOR = new gae(2);
    private final String a;
    private final String b;
    private final boolean c;

    public gaf(String str, String str2, boolean z) {
        ogo.e(str, "address");
        ogo.e(str2, "label");
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gaf)) {
            return false;
        }
        gaf gafVar = (gaf) obj;
        if (ogo.i(this.a, gafVar.a) && ogo.i(this.b, gafVar.b) && this.c == gafVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + a.g(this.c);
    }

    public final String toString() {
        return "EmailAddress(address=" + this.a + ", label=" + this.b + ", isPrimary=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ogo.e(parcel, "dest");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c ? 1 : 0);
    }
}
