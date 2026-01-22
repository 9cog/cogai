package t3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    z9 = c3.b.l(parcel, o10);
                    break;
                case 2:
                    z10 = c3.b.l(parcel, o10);
                    break;
                case 3:
                    z11 = c3.b.l(parcel, o10);
                    break;
                case 4:
                    z12 = c3.b.l(parcel, o10);
                    break;
                case 5:
                    z13 = c3.b.l(parcel, o10);
                    break;
                case 6:
                    z14 = c3.b.l(parcel, o10);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new j(z9, z10, z11, z12, z13, z14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new j[i10];
    }
}
