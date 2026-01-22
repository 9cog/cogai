package b3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class e1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        t tVar = null;
        int[] iArr = null;
        int[] iArr2 = null;
        boolean z9 = false;
        boolean z10 = false;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    tVar = (t) c3.b.d(parcel, o10, t.CREATOR);
                    break;
                case 2:
                    z9 = c3.b.l(parcel, o10);
                    break;
                case 3:
                    z10 = c3.b.l(parcel, o10);
                    break;
                case 4:
                    iArr = c3.b.c(parcel, o10);
                    break;
                case 5:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 6:
                    iArr2 = c3.b.c(parcel, o10);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new f(tVar, z9, z10, iArr, i10, iArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new f[i10];
    }
}
