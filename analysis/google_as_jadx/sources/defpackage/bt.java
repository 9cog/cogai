package defpackage;

import android.app.Notification;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: bt  reason: default package */
/* loaded from: classes.dex */
public final class bt implements bv {
    private final IBinder a;

    public bt(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // defpackage.bv
    public final void a(String str, int i, Notification notification) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(b);
            obtain.writeString(str);
            obtain.writeInt(i);
            obtain.writeString(null);
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
