package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: afl  reason: default package */
/* loaded from: classes.dex */
public final class afl extends aeb {
    public static final Parcelable.Creator CREATOR = new afk();
    public boolean a;

    public afl(Parcel parcel) {
        super(parcel);
        this.a = parcel.readInt() == 1;
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a ? 1 : 0);
    }

    public afl(Parcelable parcelable) {
        super(parcelable);
    }
}
