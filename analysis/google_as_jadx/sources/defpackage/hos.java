package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: hos  reason: default package */
/* loaded from: classes.dex */
public final class hos extends hmw {
    public static final Parcelable.Creator CREATOR = new hot();
    final int a;
    final hmq b;

    public hos(int i, hmq hmqVar) {
        this.a = i;
        this.b = hmqVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, this.a);
        hnd.o(parcel, 2, this.b, i);
        hnd.e(parcel, c);
    }
}
