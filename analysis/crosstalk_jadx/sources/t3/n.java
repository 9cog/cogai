package t3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        boolean z9 = false;
        ArrayList arrayList = null;
        boolean z10 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                arrayList = c3.b.i(parcel, o10, LocationRequest.CREATOR);
            } else if (k10 == 2) {
                z9 = c3.b.l(parcel, o10);
            } else if (k10 != 3) {
                c3.b.u(parcel, o10);
            } else {
                z10 = c3.b.l(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new g(arrayList, z9, z10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
