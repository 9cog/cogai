package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        byte[] bArr = null;
        Point[] pointArr = null;
        u uVar = null;
        x xVar = null;
        y yVar = null;
        a0 a0Var = null;
        z zVar = null;
        v vVar = null;
        r rVar = null;
        s sVar = null;
        t tVar = null;
        int i10 = 0;
        int i11 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 2:
                    str = c3.b.e(parcel, o10);
                    break;
                case 3:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 4:
                    bArr = c3.b.b(parcel, o10);
                    break;
                case 5:
                    pointArr = (Point[]) c3.b.h(parcel, o10, Point.CREATOR);
                    break;
                case 6:
                    i11 = c3.b.q(parcel, o10);
                    break;
                case 7:
                    uVar = (u) c3.b.d(parcel, o10, u.CREATOR);
                    break;
                case 8:
                    xVar = (x) c3.b.d(parcel, o10, x.CREATOR);
                    break;
                case 9:
                    yVar = (y) c3.b.d(parcel, o10, y.CREATOR);
                    break;
                case 10:
                    a0Var = (a0) c3.b.d(parcel, o10, a0.CREATOR);
                    break;
                case 11:
                    zVar = (z) c3.b.d(parcel, o10, z.CREATOR);
                    break;
                case 12:
                    vVar = (v) c3.b.d(parcel, o10, v.CREATOR);
                    break;
                case 13:
                    rVar = (r) c3.b.d(parcel, o10, r.CREATOR);
                    break;
                case 14:
                    sVar = (s) c3.b.d(parcel, o10, s.CREATOR);
                    break;
                case 15:
                    tVar = (t) c3.b.d(parcel, o10, t.CREATOR);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new c0(i10, str, str2, bArr, pointArr, i11, uVar, xVar, yVar, a0Var, zVar, vVar, rVar, sVar, tVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c0[i10];
    }
}
