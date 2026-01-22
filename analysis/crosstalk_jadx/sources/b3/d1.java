package b3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class d1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        Bundle bundle = null;
        y2.c[] cVarArr = null;
        f fVar = null;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                bundle = c3.b.a(parcel, o10);
            } else if (k10 == 2) {
                cVarArr = (y2.c[]) c3.b.h(parcel, o10, y2.c.CREATOR);
            } else if (k10 == 3) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 != 4) {
                c3.b.u(parcel, o10);
            } else {
                fVar = (f) c3.b.d(parcel, o10, f.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new c1(bundle, cVarArr, i10, fVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c1[i10];
    }
}
