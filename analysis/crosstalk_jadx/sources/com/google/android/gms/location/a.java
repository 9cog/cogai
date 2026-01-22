package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import t3.r;
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        r[] rVarArr = null;
        long j10 = 0;
        int i10 = 1000;
        int i11 = 1;
        int i12 = 1;
        boolean z9 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    i11 = c3.b.q(parcel, o10);
                    break;
                case 2:
                    i12 = c3.b.q(parcel, o10);
                    break;
                case 3:
                    j10 = c3.b.r(parcel, o10);
                    break;
                case 4:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 5:
                    rVarArr = (r[]) c3.b.h(parcel, o10, r.CREATOR);
                    break;
                case 6:
                    z9 = c3.b.l(parcel, o10);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new LocationAvailability(i10, i11, i12, j10, rVarArr, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationAvailability[i10];
    }
}
