package u1;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* renamed from: u1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0218a extends Binder implements a {

        /* renamed from: u1.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0219a implements a {

            /* renamed from: f  reason: collision with root package name */
            private IBinder f15643f;

            C0219a(IBinder iBinder) {
                this.f15643f = iBinder;
            }

            @Override // u1.a
            public void K(String[] strArr) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                    obtain.writeStringArray(strArr);
                    this.f15643f.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15643f;
            }
        }

        public static a g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0219a(iBinder) : (a) queryLocalInterface;
        }
    }

    void K(String[] strArr);
}
