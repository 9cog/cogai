package b3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        ArrayList arrayList = null;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 != 2) {
                c3.b.u(parcel, o10);
            } else {
                arrayList = c3.b.i(parcel, o10, p.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new u(i10, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new u[i10];
    }
}
