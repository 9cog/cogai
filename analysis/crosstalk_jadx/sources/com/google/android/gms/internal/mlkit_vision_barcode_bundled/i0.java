package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class i0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        w wVar = null;
        String str = null;
        String str2 = null;
        x[] xVarArr = null;
        u[] uVarArr = null;
        String[] strArr = null;
        p[] pVarArr = null;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    wVar = (w) c3.b.d(parcel, o10, w.CREATOR);
                    break;
                case 2:
                    str = c3.b.e(parcel, o10);
                    break;
                case 3:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 4:
                    xVarArr = (x[]) c3.b.h(parcel, o10, x.CREATOR);
                    break;
                case 5:
                    uVarArr = (u[]) c3.b.h(parcel, o10, u.CREATOR);
                    break;
                case 6:
                    strArr = c3.b.f(parcel, o10);
                    break;
                case 7:
                    pVarArr = (p[]) c3.b.h(parcel, o10, p.CREATOR);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new s(wVar, str, str2, xVarArr, uVarArr, strArr, pVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new s[i10];
    }
}
