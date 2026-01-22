package o3;

import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class b extends d implements c {
    public b() {
        super("com.google.android.gms.location.internal.ISettingsCallbacks");
    }

    @Override // o3.d
    protected final boolean g(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            n.d(parcel);
            N((t3.i) n.a(parcel, t3.i.CREATOR));
            return true;
        }
        return false;
    }
}
