package n3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes.dex */
public class a implements IInterface {

    /* renamed from: f  reason: collision with root package name */
    private final IBinder f11884f;

    /* renamed from: g  reason: collision with root package name */
    private final String f11885g;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(IBinder iBinder, String str) {
        this.f11884f = iBinder;
        this.f11885g = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f11884f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Parcel g(int i10, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f11884f.transact(i10, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e10) {
                obtain.recycle();
                throw e10;
            }
        } finally {
            parcel.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Parcel j() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f11885g);
        return obtain;
    }
}
