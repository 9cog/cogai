package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hmn  reason: default package */
/* loaded from: classes.dex */
public final class hmn extends hmw {
    public static final Parcelable.Creator CREATOR = new hmo();
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String g;
    public final int h;
    public final int i;

    public hmn(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, i2);
        hnd.h(parcel, 2, this.b);
        hnd.h(parcel, 3, this.c);
        hnd.i(parcel, 4, this.d);
        hnd.i(parcel, 5, this.e);
        hnd.p(parcel, 6, this.f);
        hnd.p(parcel, 7, this.g);
        hnd.h(parcel, 8, this.h);
        hnd.h(parcel, 9, this.i);
        hnd.e(parcel, c);
    }
}
