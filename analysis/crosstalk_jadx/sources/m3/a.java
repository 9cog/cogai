package m3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes.dex */
public class a implements IInterface {

    /* renamed from: f  reason: collision with root package name */
    private final IBinder f11677f;

    /* renamed from: g  reason: collision with root package name */
    private final String f11678g;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(IBinder iBinder, String str) {
        this.f11677f = iBinder;
        this.f11678g = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f11677f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Parcel g() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f11678g);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void j(int i10, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f11677f.transact(i10, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void l(int i10, Parcel parcel) {
        try {
            this.f11677f.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
