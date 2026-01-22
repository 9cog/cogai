package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class pj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                str = c3.b.e(parcel, o10);
            } else if (k10 == 2) {
                str2 = c3.b.e(parcel, o10);
            } else if (k10 != 3) {
                c3.b.u(parcel, o10);
            } else {
                i10 = c3.b.q(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new vi(str, str2, i10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new vi[i10];
    }
}
