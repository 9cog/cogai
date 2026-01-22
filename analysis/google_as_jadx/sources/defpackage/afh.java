package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: afh  reason: default package */
/* loaded from: classes.dex */
public final class afh extends aeb {
    public static final Parcelable.Creator CREATOR = new afg();
    public int a;
    public int b;
    public int c;

    public afh(Parcel parcel) {
        super(parcel);
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public afh(Parcelable parcelable) {
        super(parcelable);
    }
}
