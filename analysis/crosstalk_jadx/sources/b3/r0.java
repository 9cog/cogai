package b3;

import android.os.Bundle;
import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class r0 extends n3.b implements m {
    public r0() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // n3.b
    protected final boolean g(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            n3.c.b(parcel);
            y0(parcel.readInt(), parcel.readStrongBinder(), (Bundle) n3.c.a(parcel, Bundle.CREATOR));
        } else if (i10 == 2) {
            n3.c.b(parcel);
            Y(parcel.readInt(), (Bundle) n3.c.a(parcel, Bundle.CREATOR));
        } else if (i10 != 3) {
            return false;
        } else {
            n3.c.b(parcel);
            p0(parcel.readInt(), parcel.readStrongBinder(), (c1) n3.c.a(parcel, c1.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
