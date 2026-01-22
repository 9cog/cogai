package b3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        long j10 = 0;
        long j11 = 0;
        String str = null;
        String str2 = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = -1;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 2:
                    i11 = c3.b.q(parcel, o10);
                    break;
                case 3:
                    i12 = c3.b.q(parcel, o10);
                    break;
                case 4:
                    j10 = c3.b.r(parcel, o10);
                    break;
                case 5:
                    j11 = c3.b.r(parcel, o10);
                    break;
                case 6:
                    str = c3.b.e(parcel, o10);
                    break;
                case 7:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 8:
                    i13 = c3.b.q(parcel, o10);
                    break;
                case 9:
                    i14 = c3.b.q(parcel, o10);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new p(i10, i11, i12, j10, j11, str, str2, i13, i14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new p[i10];
    }
}
