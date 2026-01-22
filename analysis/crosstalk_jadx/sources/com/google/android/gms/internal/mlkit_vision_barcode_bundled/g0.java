package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        boolean z9 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 2:
                    i11 = c3.b.q(parcel, o10);
                    break;
                case 3:
                    i12 = c3.b.q(parcel, o10);
                    break;
                case 4:
                    i13 = c3.b.q(parcel, o10);
                    break;
                case 5:
                    i14 = c3.b.q(parcel, o10);
                    break;
                case 6:
                    i15 = c3.b.q(parcel, o10);
                    break;
                case 7:
                    z9 = c3.b.l(parcel, o10);
                    break;
                case 8:
                    str = c3.b.e(parcel, o10);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new q(i10, i11, i12, i13, i14, i15, z9, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new q[i10];
    }
}
