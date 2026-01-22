package t3;

import android.os.Parcel;
import android.os.Parcelable;
import o3.f0;
/* loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        f0 f0Var = null;
        long j10 = Long.MAX_VALUE;
        int i10 = 0;
        boolean z9 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                j10 = c3.b.r(parcel, o10);
            } else if (k10 == 2) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 3) {
                z9 = c3.b.l(parcel, o10);
            } else if (k10 != 5) {
                c3.b.u(parcel, o10);
            } else {
                f0Var = (f0) c3.b.d(parcel, o10, f0.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new d(j10, i10, z9, f0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new d[i10];
    }
}
