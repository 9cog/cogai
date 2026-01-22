package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class x0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 2) {
                i11 = c3.b.q(parcel, o10);
            } else if (k10 == 3) {
                i12 = c3.b.q(parcel, o10);
            } else if (k10 == 4) {
                i13 = c3.b.q(parcel, o10);
            } else if (k10 != 5) {
                c3.b.u(parcel, o10);
            } else {
                j10 = c3.b.r(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new w0(i10, i11, i12, i13, j10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new w0[i10];
    }
}
