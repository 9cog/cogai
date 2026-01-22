package o3;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public abstract class h1 extends d implements i1 {
    public h1() {
        super("com.google.android.gms.location.internal.ILocationStatusCallback");
    }

    @Override // o3.d
    protected final boolean g(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            n.d(parcel);
            G((Status) n.a(parcel, Status.CREATOR), (Location) n.a(parcel, Location.CREATOR));
            return true;
        }
        return false;
    }
}
