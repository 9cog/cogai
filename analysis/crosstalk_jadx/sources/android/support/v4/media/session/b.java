package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.List;
/* loaded from: classes.dex */
public interface b extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements b {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: android.support.v4.media.session.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0006a implements b {

            /* renamed from: f  reason: collision with root package name */
            private IBinder f228f;

            C0006a(IBinder iBinder) {
                this.f228f = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f228f;
            }

            @Override // android.support.v4.media.session.b
            public void o(android.support.v4.media.session.a aVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    obtain.writeStrongInterface(aVar);
                    this.f228f.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "android.support.v4.media.session.IMediaSession");
        }

        public static b g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new C0006a(iBinder) : (b) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String B1;
            Parcelable F;
            int i12;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 1:
                    d1(parcel.readString(), (Bundle) C0007b.d(parcel, Bundle.CREATOR), (MediaSessionCompat.ResultReceiverWrapper) C0007b.d(parcel, MediaSessionCompat.ResultReceiverWrapper.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 2:
                    i12 = z0((KeyEvent) C0007b.d(parcel, KeyEvent.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(i12);
                    break;
                case 3:
                    o(a.AbstractBinderC0004a.g(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    break;
                case 4:
                    f0(a.AbstractBinderC0004a.g(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    break;
                case 5:
                    i12 = D();
                    parcel2.writeNoException();
                    parcel2.writeInt(i12);
                    break;
                case 6:
                    B1 = B1();
                    parcel2.writeNoException();
                    parcel2.writeString(B1);
                    break;
                case 7:
                    B1 = h();
                    parcel2.writeNoException();
                    parcel2.writeString(B1);
                    break;
                case 8:
                    F = F();
                    parcel2.writeNoException();
                    C0007b.f(parcel2, F, 1);
                    break;
                case 9:
                    long k10 = k();
                    parcel2.writeNoException();
                    parcel2.writeLong(k10);
                    break;
                case 10:
                    F = t1();
                    parcel2.writeNoException();
                    C0007b.f(parcel2, F, 1);
                    break;
                case 11:
                    D0(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    break;
                case 12:
                    v(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    break;
                case 13:
                    c1();
                    parcel2.writeNoException();
                    break;
                case 14:
                    h0(parcel.readString(), (Bundle) C0007b.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 15:
                    i0(parcel.readString(), (Bundle) C0007b.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 16:
                    m0((Uri) C0007b.d(parcel, Uri.CREATOR), (Bundle) C0007b.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 17:
                    m1(parcel.readLong());
                    parcel2.writeNoException();
                    break;
                case 18:
                    f();
                    parcel2.writeNoException();
                    break;
                case 19:
                    stop();
                    parcel2.writeNoException();
                    break;
                case 20:
                    next();
                    parcel2.writeNoException();
                    break;
                case 21:
                    previous();
                    parcel2.writeNoException();
                    break;
                case 22:
                    l0();
                    parcel2.writeNoException();
                    break;
                case 23:
                    i1();
                    parcel2.writeNoException();
                    break;
                case 24:
                    q0(parcel.readLong());
                    parcel2.writeNoException();
                    break;
                case 25:
                    s((RatingCompat) C0007b.d(parcel, RatingCompat.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 26:
                    n(parcel.readString(), (Bundle) C0007b.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 27:
                    F = a0();
                    parcel2.writeNoException();
                    C0007b.f(parcel2, F, 1);
                    break;
                case 28:
                    F = i();
                    parcel2.writeNoException();
                    C0007b.f(parcel2, F, 1);
                    break;
                case 29:
                    List<MediaSessionCompat.QueueItem> f12 = f1();
                    parcel2.writeNoException();
                    C0007b.e(parcel2, f12, 1);
                    break;
                case 30:
                    CharSequence W = W();
                    parcel2.writeNoException();
                    if (W == null) {
                        parcel2.writeInt(0);
                        break;
                    } else {
                        parcel2.writeInt(1);
                        TextUtils.writeToParcel(W, parcel2, 1);
                        break;
                    }
                case 31:
                    F = getExtras();
                    parcel2.writeNoException();
                    C0007b.f(parcel2, F, 1);
                    break;
                case 32:
                    i12 = J();
                    parcel2.writeNoException();
                    parcel2.writeInt(i12);
                    break;
                case 33:
                    P();
                    parcel2.writeNoException();
                    break;
                case 34:
                    c0(parcel.readString(), (Bundle) C0007b.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 35:
                    L(parcel.readString(), (Bundle) C0007b.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 36:
                    x((Uri) C0007b.d(parcel, Uri.CREATOR), (Bundle) C0007b.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 37:
                    i12 = l1();
                    parcel2.writeNoException();
                    parcel2.writeInt(i12);
                    break;
                case 38:
                    i12 = r();
                    parcel2.writeNoException();
                    parcel2.writeInt(i12);
                    break;
                case 39:
                    g1(parcel.readInt());
                    parcel2.writeNoException();
                    break;
                case 40:
                    n1(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    break;
                case 41:
                    E((MediaDescriptionCompat) C0007b.d(parcel, MediaDescriptionCompat.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 42:
                    I0((MediaDescriptionCompat) C0007b.d(parcel, MediaDescriptionCompat.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    break;
                case 43:
                    B((MediaDescriptionCompat) C0007b.d(parcel, MediaDescriptionCompat.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 44:
                    U0(parcel.readInt());
                    parcel2.writeNoException();
                    break;
                case 45:
                    i12 = V0();
                    parcel2.writeNoException();
                    parcel2.writeInt(i12);
                    break;
                case 46:
                    K0(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    break;
                case 47:
                    i12 = S0();
                    parcel2.writeNoException();
                    parcel2.writeInt(i12);
                    break;
                case 48:
                    x1(parcel.readInt());
                    parcel2.writeNoException();
                    break;
                case 49:
                    v0(parcel.readFloat());
                    parcel2.writeNoException();
                    break;
                case 50:
                    F = e0();
                    parcel2.writeNoException();
                    C0007b.f(parcel2, F, 1);
                    break;
                case 51:
                    F0((RatingCompat) C0007b.d(parcel, RatingCompat.CREATOR), (Bundle) C0007b.d(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
            return true;
        }
    }

    /* renamed from: android.support.v4.media.session.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0007b {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T d(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void e(Parcel parcel, List<T> list, int i10) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                f(parcel, list.get(i11), i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void f(Parcel parcel, T t9, int i10) {
            if (t9 == null) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            t9.writeToParcel(parcel, i10);
        }
    }

    void B(MediaDescriptionCompat mediaDescriptionCompat);

    String B1();

    boolean D();

    void D0(int i10, int i11, String str);

    void E(MediaDescriptionCompat mediaDescriptionCompat);

    PendingIntent F();

    void F0(RatingCompat ratingCompat, Bundle bundle);

    void I0(MediaDescriptionCompat mediaDescriptionCompat, int i10);

    int J();

    void K0(boolean z9);

    void L(String str, Bundle bundle);

    void P();

    int S0();

    void U0(int i10);

    boolean V0();

    CharSequence W();

    MediaMetadataCompat a0();

    void c0(String str, Bundle bundle);

    void c1();

    void d1(String str, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper);

    Bundle e0();

    void f();

    void f0(android.support.v4.media.session.a aVar);

    List<MediaSessionCompat.QueueItem> f1();

    void g1(int i10);

    Bundle getExtras();

    String h();

    void h0(String str, Bundle bundle);

    PlaybackStateCompat i();

    void i0(String str, Bundle bundle);

    void i1();

    long k();

    void l0();

    int l1();

    void m0(Uri uri, Bundle bundle);

    void m1(long j10);

    void n(String str, Bundle bundle);

    void n1(boolean z9);

    void next();

    void o(android.support.v4.media.session.a aVar);

    void previous();

    void q0(long j10);

    boolean r();

    void s(RatingCompat ratingCompat);

    void stop();

    ParcelableVolumeInfo t1();

    void v(int i10, int i11, String str);

    void v0(float f10);

    void x(Uri uri, Bundle bundle);

    void x1(int i10);

    boolean z0(KeyEvent keyEvent);
}
