package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: kkr  reason: default package */
/* loaded from: classes.dex */
public final class kkr extends yo {
    public static final Parcelable.Creator CREATOR = new kkq();
    public boolean a;

    public kkr(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.a = parcel.readInt() == 1;
    }

    @Override // defpackage.yo, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a ? 1 : 0);
    }

    public kkr(Parcelable parcelable) {
        super(parcelable);
    }
}
