package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: jdi  reason: default package */
/* loaded from: classes.dex */
public final class jdi implements Parcelable {
    public static final jdh CREATOR = new jdh();
    private final String a;

    public jdi(Parcel parcel) {
        ogo.e(parcel, "parcel");
        String readString = parcel.readString();
        if (readString != null) {
            this.a = readString;
            return;
        }
        throw new IllegalStateException();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jdi) && ogo.i(this.a, ((jdi) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ContextDataReadyEvent(packageName=" + this.a + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ogo.e(parcel, "parcel");
        parcel.writeString(this.a);
    }
}
