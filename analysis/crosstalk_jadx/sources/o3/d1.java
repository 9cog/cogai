package o3;

import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class d1 extends d implements e1 {
    public d1() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // o3.d
    protected final boolean g(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            n.d(parcel);
            w((a1) n.a(parcel, a1.CREATOR));
        } else if (i10 != 2) {
            return false;
        } else {
            b();
        }
        return true;
    }
}
