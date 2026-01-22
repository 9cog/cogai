package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hms  reason: default package */
/* loaded from: classes.dex */
public final class hms extends hmw {
    public static final Parcelable.Creator CREATOR = new hmt();
    final int a;
    final IBinder b;
    public final his c;
    public final boolean d;
    public final boolean e;

    public hms(int i, IBinder iBinder, his hisVar, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = hisVar;
        this.d = z;
        this.e = z2;
    }

    public final hmh a() {
        IBinder iBinder = this.b;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if (queryLocalInterface instanceof hmh) {
            return (hmh) queryLocalInterface;
        }
        return new hmh(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hms)) {
            return false;
        }
        hms hmsVar = (hms) obj;
        if (!this.c.equals(hmsVar.c) || !a.m(a(), hmsVar.a())) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, this.a);
        hnd.m(parcel, 2, this.b);
        hnd.o(parcel, 3, this.c, i);
        hnd.f(parcel, 4, this.d);
        hnd.f(parcel, 5, this.e);
        hnd.e(parcel, c);
    }
}
