package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        PendingIntent pendingIntent = null;
        y2.a aVar = null;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 2) {
                str = c3.b.e(parcel, o10);
            } else if (k10 == 3) {
                pendingIntent = (PendingIntent) c3.b.d(parcel, o10, PendingIntent.CREATOR);
            } else if (k10 != 4) {
                c3.b.u(parcel, o10);
            } else {
                aVar = (y2.a) c3.b.d(parcel, o10, y2.a.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new Status(i10, str, pendingIntent, aVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
