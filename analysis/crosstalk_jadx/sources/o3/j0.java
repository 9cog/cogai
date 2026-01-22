package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class j0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        LocationRequest locationRequest = null;
        ArrayList arrayList = null;
        String str = null;
        long j10 = Long.MAX_VALUE;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                locationRequest = (LocationRequest) c3.b.d(parcel, o10, LocationRequest.CREATOR);
            } else if (k10 == 5) {
                arrayList = c3.b.i(parcel, o10, b3.d.CREATOR);
            } else if (k10 == 8) {
                z9 = c3.b.l(parcel, o10);
            } else if (k10 != 9) {
                switch (k10) {
                    case 11:
                        z11 = c3.b.l(parcel, o10);
                        continue;
                    case 12:
                        z12 = c3.b.l(parcel, o10);
                        continue;
                    case 13:
                        str = c3.b.e(parcel, o10);
                        continue;
                    case 14:
                        j10 = c3.b.r(parcel, o10);
                        continue;
                    default:
                        c3.b.u(parcel, o10);
                        continue;
                }
            } else {
                z10 = c3.b.l(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new i0(locationRequest, arrayList, z9, z10, z11, z12, str, j10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new i0[i10];
    }
}
