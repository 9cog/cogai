package b;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5449a = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');

    /* renamed from: b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0072a extends Binder implements a {
        public AbstractBinderC0072a() {
            attachInterface(this, a.f5449a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = a.f5449a;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 2:
                    e1(parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 3:
                    Q0(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 4:
                    y1((Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 5:
                    u1(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 6:
                    A1(parcel.readInt(), (Uri) b.c(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 7:
                    Bundle Z = Z(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, Z, 1);
                    break;
                case 8:
                    E0(parcel.readInt(), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 9:
                    Y0((Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 10:
                    H(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 11:
                    t0((Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 12:
                    w0((Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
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

    void A1(int i10, Uri uri, boolean z9, Bundle bundle);

    void E0(int i10, int i11, Bundle bundle);

    void H(int i10, int i11, int i12, int i13, int i14, Bundle bundle);

    void Q0(String str, Bundle bundle);

    void Y0(Bundle bundle);

    Bundle Z(String str, Bundle bundle);

    void e1(int i10, Bundle bundle);

    void t0(Bundle bundle);

    void u1(String str, Bundle bundle);

    void w0(Bundle bundle);

    void y1(Bundle bundle);
}
