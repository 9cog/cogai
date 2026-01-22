package b3;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class o0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        IBinder iBinder = null;
        y2.a aVar = null;
        int i10 = 0;
        boolean z9 = false;
        boolean z10 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 2) {
                iBinder = c3.b.p(parcel, o10);
            } else if (k10 == 3) {
                aVar = (y2.a) c3.b.d(parcel, o10, y2.a.CREATOR);
            } else if (k10 == 4) {
                z9 = c3.b.l(parcel, o10);
            } else if (k10 != 5) {
                c3.b.u(parcel, o10);
            } else {
                z10 = c3.b.l(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new n0(i10, iBinder, aVar, z9, z10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new n0[i10];
    }
}
