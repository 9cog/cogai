package c;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* renamed from: d  reason: collision with root package name */
    public static final String f5771d = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    /* renamed from: c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0078a extends Binder implements a {

        /* renamed from: c.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0079a implements a {

            /* renamed from: f  reason: collision with root package name */
            private IBinder f5772f;

            C0079a(IBinder iBinder) {
                this.f5772f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5772f;
            }

            @Override // c.a
            public void z1(String str, int i10, String str2, Notification notification) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f5771d);
                    obtain.writeString(str);
                    obtain.writeInt(i10);
                    obtain.writeString(str2);
                    b.b(obtain, notification, 0);
                    this.f5772f.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static a g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a.f5771d);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0079a(iBinder) : (a) queryLocalInterface;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void b(Parcel parcel, T t9, int i10) {
            if (t9 == null) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            t9.writeToParcel(parcel, i10);
        }
    }

    void z1(String str, int i10, String str2, Notification notification);
}
