package f3;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public abstract class g extends m3.b implements h {
    public g() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // m3.b
    protected final boolean G1(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            m3.c.b(parcel);
            m((Status) m3.c.a(parcel, Status.CREATOR), (e3.b) m3.c.a(parcel, e3.b.CREATOR));
        } else if (i10 == 2) {
            m3.c.b(parcel);
            S((Status) m3.c.a(parcel, Status.CREATOR), (e3.g) m3.c.a(parcel, e3.g.CREATOR));
        } else if (i10 == 3) {
            m3.c.b(parcel);
            r1((Status) m3.c.a(parcel, Status.CREATOR), (e3.e) m3.c.a(parcel, e3.e.CREATOR));
        } else if (i10 != 4) {
            return false;
        } else {
            m3.c.b(parcel);
            j1((Status) m3.c.a(parcel, Status.CREATOR));
        }
        return true;
    }
}
