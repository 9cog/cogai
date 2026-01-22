package o3;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        PendingIntent pendingIntent = null;
        String str = null;
        int i10 = 0;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            int k10 = c3.b.k(o10);
            if (k10 == 1) {
                i10 = c3.b.q(parcel, o10);
            } else if (k10 == 2) {
                iBinder = c3.b.p(parcel, o10);
            } else if (k10 == 3) {
                iBinder2 = c3.b.p(parcel, o10);
            } else if (k10 == 4) {
                pendingIntent = (PendingIntent) c3.b.d(parcel, o10, PendingIntent.CREATOR);
            } else if (k10 != 6) {
                c3.b.u(parcel, o10);
            } else {
                str = c3.b.e(parcel, o10);
            }
        }
        c3.b.j(parcel, v9);
        return new g0(i10, iBinder, iBinder2, pendingIntent, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g0[i10];
    }
}
