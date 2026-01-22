package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: adl  reason: default package */
/* loaded from: classes.dex */
public final class adl extends aeb {
    public static final Parcelable.Creator CREATOR = new adk();
    public String a;

    public adl(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
    }

    public adl(Parcelable parcelable) {
        super(parcelable);
    }
}
