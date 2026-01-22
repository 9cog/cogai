package b3;

import android.os.IBinder;
import android.os.Parcel;
/* loaded from: classes.dex */
final class s0 implements n {

    /* renamed from: f  reason: collision with root package name */
    private final IBinder f5680f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s0(IBinder iBinder) {
        this.f5680f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5680f;
    }

    @Override // b3.n
    public final void s1(m mVar, g gVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(mVar != null ? mVar.asBinder() : null);
            if (gVar != null) {
                obtain.writeInt(1);
                f1.a(gVar, obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f5680f.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
