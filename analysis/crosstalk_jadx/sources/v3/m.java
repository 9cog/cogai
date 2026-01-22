package v3;

import android.os.Parcel;
import android.os.Parcelable;
import b3.n0;
/* loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        y2.a aVar = null;
        n0 n0Var = null;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 2) {
                aVar = (y2.a) c3.b.d(parcel, o10, y2.a.CREATOR);
            } else if (k10 != 3) {
                c3.b.u(parcel, o10);
            } else {
                n0Var = (n0) c3.b.d(parcel, o10, n0.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new l(i10, aVar, n0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new l[i10];
    }
}
