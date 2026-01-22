package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hlu  reason: default package */
/* loaded from: classes.dex */
public final class hlu extends hmw {
    public static final Parcelable.Creator CREATOR = new hlv();
    public final hmu a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public hlu(hmu hmuVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = hmuVar;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        hmu hmuVar = this.a;
        int c = hnd.c(parcel);
        hnd.o(parcel, 1, hmuVar, i);
        hnd.f(parcel, 2, this.b);
        hnd.f(parcel, 3, this.c);
        hnd.n(parcel, 4, this.d);
        hnd.h(parcel, 5, this.e);
        hnd.n(parcel, 6, this.f);
        hnd.e(parcel, c);
    }
}
