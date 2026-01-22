package b;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
/* loaded from: classes.dex */
public interface b extends IInterface {

    /* renamed from: b  reason: collision with root package name */
    public static final String f5450b = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements b {

        /* renamed from: b.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0073a implements b {

            /* renamed from: f  reason: collision with root package name */
            private IBinder f5451f;

            C0073a(IBinder iBinder) {
                this.f5451f = iBinder;
            }

            @Override // b.b
            public int A(b.a aVar, String str, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    obtain.writeString(str);
                    C0074b.d(obtain, bundle, 0);
                    this.f5451f.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean C0(b.a aVar, Uri uri) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    C0074b.d(obtain, uri, 0);
                    this.f5451f.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean L0(b.a aVar, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    C0074b.d(obtain, bundle, 0);
                    this.f5451f.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean R0(b.a aVar, int i10, Uri uri, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    obtain.writeInt(i10);
                    C0074b.d(obtain, uri, 0);
                    C0074b.d(obtain, bundle, 0);
                    this.f5451f.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean T0(b.a aVar, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    C0074b.d(obtain, bundle, 0);
                    this.f5451f.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean X0(b.a aVar, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    C0074b.d(obtain, bundle, 0);
                    this.f5451f.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5451f;
            }

            @Override // b.b
            public boolean g0(b.a aVar, Uri uri, Bundle bundle, List<Bundle> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    C0074b.d(obtain, uri, 0);
                    C0074b.d(obtain, bundle, 0);
                    C0074b.c(obtain, list, 0);
                    this.f5451f.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean s0(long j10) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeLong(j10);
                    this.f5451f.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean t(b.a aVar, Uri uri, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    C0074b.d(obtain, uri, 0);
                    C0074b.d(obtain, bundle, 0);
                    this.f5451f.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean u0(b.a aVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    this.f5451f.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean x0(b.a aVar, IBinder iBinder, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f5450b);
                    obtain.writeStrongInterface(aVar);
                    obtain.writeStrongBinder(iBinder);
                    C0074b.d(obtain, bundle, 0);
                    this.f5451f.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static b g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(b.f5450b);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new C0073a(iBinder) : (b) queryLocalInterface;
        }
    }

    /* renamed from: b.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0074b {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void c(Parcel parcel, List<T> list, int i10) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                d(parcel, list.get(i11), i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void d(Parcel parcel, T t9, int i10) {
            if (t9 == null) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            t9.writeToParcel(parcel, i10);
        }
    }

    int A(b.a aVar, String str, Bundle bundle);

    boolean C0(b.a aVar, Uri uri);

    boolean L0(b.a aVar, Bundle bundle);

    boolean R0(b.a aVar, int i10, Uri uri, Bundle bundle);

    boolean T0(b.a aVar, Bundle bundle);

    boolean X0(b.a aVar, Bundle bundle);

    boolean g0(b.a aVar, Uri uri, Bundle bundle, List<Bundle> list);

    boolean s0(long j10);

    boolean t(b.a aVar, Uri uri, Bundle bundle);

    boolean u0(b.a aVar);

    boolean x0(b.a aVar, IBinder iBinder, Bundle bundle);
}
