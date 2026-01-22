package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: kjb  reason: default package */
/* loaded from: classes.dex */
public final class kjb extends yo {
    public static final Parcelable.Creator CREATOR = new kja();
    public boolean a;

    public kjb(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            getClass().getClassLoader();
        }
        this.a = parcel.readInt() == 1;
    }

    @Override // defpackage.yo, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a ? 1 : 0);
    }

    public kjb(Parcelable parcelable) {
        super(parcelable);
    }
}
