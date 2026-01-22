package a3;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public interface d extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class a extends m3.b implements d {
        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @Override // m3.b
        protected final boolean G1(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1) {
                m3.c.b(parcel);
                X((Status) m3.c.a(parcel, Status.CREATOR));
                return true;
            }
            return false;
        }
    }

    void X(Status status);
}
