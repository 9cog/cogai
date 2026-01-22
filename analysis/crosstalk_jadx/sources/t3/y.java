package t3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
/* loaded from: classes.dex */
public abstract class y extends o3.d implements z {
    public y() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static z j(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return queryLocalInterface instanceof z ? (z) queryLocalInterface : new x(iBinder);
    }

    @Override // o3.d
    protected final boolean g(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            o3.n.d(parcel);
            z((LocationResult) o3.n.a(parcel, LocationResult.CREATOR));
        } else if (i10 == 2) {
            o3.n.d(parcel);
            d0((LocationAvailability) o3.n.a(parcel, LocationAvailability.CREATOR));
        } else if (i10 != 3) {
            return false;
        } else {
            e();
        }
        return true;
    }
}
