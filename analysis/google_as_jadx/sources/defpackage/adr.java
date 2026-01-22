package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: adr  reason: default package */
/* loaded from: classes.dex */
public final class adr extends aeb {
    public static final Parcelable.Creator CREATOR = new adq();
    public String a;

    public adr(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
    }

    public adr(Parcelable parcelable) {
        super(parcelable);
    }
}
