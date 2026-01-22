package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        q qVar = null;
        q qVar2 = null;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    str = c3.b.e(parcel, o10);
                    break;
                case 2:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 3:
                    str3 = c3.b.e(parcel, o10);
                    break;
                case 4:
                    str4 = c3.b.e(parcel, o10);
                    break;
                case 5:
                    str5 = c3.b.e(parcel, o10);
                    break;
                case 6:
                    qVar = (q) c3.b.d(parcel, o10, q.CREATOR);
                    break;
                case 7:
                    qVar2 = (q) c3.b.d(parcel, o10, q.CREATOR);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new r(str, str2, str3, str4, str5, qVar, qVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new r[i10];
    }
}
