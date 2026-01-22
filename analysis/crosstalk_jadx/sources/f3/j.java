package f3;

import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class j extends m3.b implements k {
    public j() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // m3.b
    protected final boolean G1(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            m3.c.b(parcel);
            U((e3.h) m3.c.a(parcel, e3.h.CREATOR));
            return true;
        }
        return false;
    }
}
