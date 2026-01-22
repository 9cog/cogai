package q3;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class tj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        tc tcVar = null;
        String str = null;
        String str2 = null;
        ud[] udVarArr = null;
        ra[] raVarArr = null;
        String[] strArr = null;
        m5[] m5VarArr = null;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 2:
                    tcVar = (tc) c3.b.d(parcel, o10, tc.CREATOR);
                    break;
                case 3:
                    str = c3.b.e(parcel, o10);
                    break;
                case 4:
                    str2 = c3.b.e(parcel, o10);
                    break;
                case 5:
                    udVarArr = (ud[]) c3.b.h(parcel, o10, ud.CREATOR);
                    break;
                case 6:
                    raVarArr = (ra[]) c3.b.h(parcel, o10, ra.CREATOR);
                    break;
                case 7:
                    strArr = c3.b.f(parcel, o10);
                    break;
                case 8:
                    m5VarArr = (m5[]) c3.b.h(parcel, o10, m5.CREATOR);
                    break;
                default:
                    c3.b.u(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new p8(tcVar, str, str2, udVarArr, raVarArr, strArr, m5VarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new p8[i10];
    }
}
