package o3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class y0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        ArrayList arrayList = null;
        f0 f0Var = null;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 3) {
                str = c3.b.e(parcel, o10);
            } else if (k10 == 4) {
                str2 = c3.b.e(parcel, o10);
            } else if (k10 == 6) {
                str3 = c3.b.e(parcel, o10);
            } else if (k10 == 7) {
                f0Var = (f0) c3.b.d(parcel, o10, f0.CREATOR);
            } else if (k10 != 8) {
                c3.b.u(parcel, o10);
            } else {
                arrayList = c3.b.i(parcel, o10, y2.c.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new f0(i10, str, str2, str3, arrayList, f0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new f0[i10];
    }
}
