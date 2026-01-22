package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class b1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        Status status = null;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            if (c3.b.k(o10) != 1) {
                c3.b.u(parcel, o10);
            } else {
                status = (Status) c3.b.d(parcel, o10, Status.CREATOR);
            }
        }
        c3.b.j(parcel, v9);
        return new a1(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a1[i10];
    }
}
