package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: le  reason: default package */
/* loaded from: classes.dex */
public final class le extends yo {
    public static final Parcelable.Creator CREATOR = new ld();
    public Parcelable a;

    public le(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.a = parcel.readParcelable(classLoader == null ? kw.class.getClassLoader() : classLoader);
    }

    @Override // defpackage.yo, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.a, 0);
    }

    public le(Parcelable parcelable) {
        super(parcelable);
    }
}
