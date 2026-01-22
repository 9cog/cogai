package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: aeq  reason: default package */
/* loaded from: classes.dex */
public final class aeq extends aeb {
    public static final Parcelable.Creator CREATOR = new aep();
    public final int a;

    public aeq(Parcel parcel) {
        super(parcel);
        this.a = parcel.readInt();
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
    }

    public aeq(Parcelable parcelable, int i) {
        super(parcelable);
        this.a = i;
    }
}
