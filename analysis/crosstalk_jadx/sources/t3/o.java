package t3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        Status status = null;
        j jVar = null;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                status = (Status) c3.b.d(parcel, o10, Status.CREATOR);
            } else if (k10 != 2) {
                c3.b.u(parcel, o10);
            } else {
                jVar = (j) c3.b.d(parcel, o10, j.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new i(status, jVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new i[i10];
    }
}
