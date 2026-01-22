package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import o3.f0;
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        WorkSource workSource = new WorkSource();
        f0 f0Var = null;
        long j10 = -1;
        long j11 = Long.MAX_VALUE;
        long j12 = Long.MAX_VALUE;
        long j13 = 0;
        long j14 = 600000;
        long j15 = 3600000;
        int i10 = 102;
        int i11 = Integer.MAX_VALUE;
        float f10 = 0.0f;
        boolean z9 = false;
        int i12 = 0;
        int i13 = 0;
        boolean z10 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 2:
                    j15 = c3.b.r(parcel, o10);
                    break;
                case 3:
                    j14 = c3.b.r(parcel, o10);
                    break;
                case 4:
                case 14:
                default:
                    c3.b.u(parcel, o10);
                    break;
                case 5:
                    j11 = c3.b.r(parcel, o10);
                    break;
                case 6:
                    i11 = c3.b.q(parcel, o10);
                    break;
                case 7:
                    f10 = c3.b.n(parcel, o10);
                    break;
                case 8:
                    j13 = c3.b.r(parcel, o10);
                    break;
                case 9:
                    z9 = c3.b.l(parcel, o10);
                    break;
                case 10:
                    j12 = c3.b.r(parcel, o10);
                    break;
                case 11:
                    j10 = c3.b.r(parcel, o10);
                    break;
                case 12:
                    i12 = c3.b.q(parcel, o10);
                    break;
                case 13:
                    i13 = c3.b.q(parcel, o10);
                    break;
                case 15:
                    z10 = c3.b.l(parcel, o10);
                    break;
                case 16:
                    workSource = (WorkSource) c3.b.d(parcel, o10, WorkSource.CREATOR);
                    break;
                case 17:
                    f0Var = (f0) c3.b.d(parcel, o10, f0.CREATOR);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new LocationRequest(i10, j15, j14, j13, j11, j12, i11, f10, z9, j10, i12, i13, z10, workSource, f0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
