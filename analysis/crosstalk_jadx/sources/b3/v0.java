package b3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class v0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        int i10 = 0;
        boolean z9 = false;
        boolean z10 = false;
        int i11 = 0;
        int i12 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 2) {
                z9 = c3.b.l(parcel, o10);
            } else if (k10 == 3) {
                z10 = c3.b.l(parcel, o10);
            } else if (k10 == 4) {
                i11 = c3.b.q(parcel, o10);
            } else if (k10 != 5) {
                c3.b.u(parcel, o10);
            } else {
                i12 = c3.b.q(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new t(i10, z9, z10, i11, i12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new t[i10];
    }
}
