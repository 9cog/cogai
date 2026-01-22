package o3;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class l0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int v9 = c3.b.v(parcel);
        i0 i0Var = null;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinder3 = null;
        String str = null;
        int i10 = 1;
        while (parcel.dataPosition() < v9) {
            int o10 = c3.b.o(parcel);
            switch (c3.b.k(o10)) {
                case 1:
                    i10 = c3.b.q(parcel, o10);
                    break;
                case 2:
                    i0Var = (i0) c3.b.d(parcel, o10, i0.CREATOR);
                    break;
                case 3:
                    iBinder = c3.b.p(parcel, o10);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) c3.b.d(parcel, o10, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinder2 = c3.b.p(parcel, o10);
                    break;
                case 6:
                    iBinder3 = c3.b.p(parcel, o10);
                    break;
                case 7:
                default:
                    c3.b.u(parcel, o10);
                    break;
                case 8:
                    str = c3.b.e(parcel, o10);
                    break;
            }
        }
        c3.b.j(parcel, v9);
        return new k0(i10, i0Var, iBinder, iBinder2, pendingIntent, iBinder3, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new k0[i10];
    }
}
