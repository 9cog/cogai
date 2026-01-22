package f3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        ArrayList arrayList = null;
        String str = null;
        String str2 = null;
        boolean z9 = false;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                arrayList = c3.b.i(parcel, o10, y2.c.CREATOR);
            } else if (k10 == 2) {
                z9 = c3.b.l(parcel, o10);
            } else if (k10 == 3) {
                str = c3.b.e(parcel, o10);
            } else if (k10 != 4) {
                c3.b.u(parcel, o10);
            } else {
                str2 = c3.b.e(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new a(arrayList, z9, str, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
