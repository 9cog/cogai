package e3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        Long l10 = null;
        Long l11 = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 2) {
                i11 = c3.b.q(parcel, o10);
            } else if (k10 == 3) {
                l10 = c3.b.s(parcel, o10);
            } else if (k10 == 4) {
                l11 = c3.b.s(parcel, o10);
            } else if (k10 != 5) {
                c3.b.u(parcel, o10);
            } else {
                i12 = c3.b.q(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new h(i10, i11, l10, l11, i12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new h[i10];
    }
}
