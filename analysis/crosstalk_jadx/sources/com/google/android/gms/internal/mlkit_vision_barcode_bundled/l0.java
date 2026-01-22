package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class l0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        double d10 = 0.0d;
        double d11 = 0.0d;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                d10 = c3.b.m(parcel, o10);
            } else if (k10 != 2) {
                c3.b.u(parcel, o10);
            } else {
                d11 = c3.b.m(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new v(d10, d11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new v[i10];
    }
}
