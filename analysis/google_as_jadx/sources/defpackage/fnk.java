package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: fnk  reason: default package */
/* loaded from: classes.dex */
public final class fnk implements Parcelable {
    public static final Parcelable.Creator CREATOR = new fnj();
    public final fnq a;

    public fnk(fnq fnqVar) {
        this.a = fnqVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.a.toByteArray());
    }
}
