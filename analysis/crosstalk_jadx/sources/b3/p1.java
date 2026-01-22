package b3;

import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class p1 extends n3.b implements q0 {
    public p1() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // n3.b
    protected final boolean g(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            k3.a c10 = c();
            parcel2.writeNoException();
            n3.c.c(parcel2, c10);
        } else if (i10 != 2) {
            return false;
        } else {
            int a10 = a();
            parcel2.writeNoException();
            parcel2.writeInt(a10);
        }
        return true;
    }
}
