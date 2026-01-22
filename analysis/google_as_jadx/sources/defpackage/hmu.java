package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hmu  reason: default package */
/* loaded from: classes.dex */
public final class hmu extends hmw {
    public static final Parcelable.Creator CREATOR = new hmv();
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public hmu(int i, boolean z, boolean z2, int i2, int i3) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, i2);
        hnd.f(parcel, 2, this.b);
        hnd.f(parcel, 3, this.c);
        hnd.h(parcel, 4, this.d);
        hnd.h(parcel, 5, this.e);
        hnd.e(parcel, c);
    }
}
