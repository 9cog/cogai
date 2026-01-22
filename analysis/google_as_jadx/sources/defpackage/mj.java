package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: mj  reason: default package */
/* loaded from: classes.dex */
public final class mj extends yo {
    public static final Parcelable.Creator CREATOR = new mi();
    public int a;
    public boolean b;

    public mj(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.a = parcel.readInt();
        this.b = parcel.readInt() != 0;
    }

    @Override // defpackage.yo, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeInt(this.b ? 1 : 0);
    }

    public mj(Parcelable parcelable) {
        super(parcelable);
    }
}
