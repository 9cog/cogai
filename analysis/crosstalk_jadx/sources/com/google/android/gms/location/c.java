package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        List list = LocationResult.f7020f;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            if (c3.b.k(o10) != 1) {
                c3.b.u(parcel, o10);
            } else {
                list = c3.b.i(parcel, o10, Location.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new LocationResult(list);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationResult[i10];
    }
}
