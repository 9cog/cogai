package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 2) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 3) {
                str = c3.b.e(parcel, o10);
            } else if (k10 == 4) {
                str2 = c3.b.e(parcel, o10);
            } else if (k10 != 5) {
                c3.b.u(parcel, o10);
            } else {
                str3 = c3.b.e(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new ra(i10, str, str2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ra[i10];
    }
}
