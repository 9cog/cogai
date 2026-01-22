package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import java.util.List;
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* renamed from: android.support.v4.media.session.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0004a extends Binder implements a {

        /* renamed from: android.support.v4.media.session.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0005a implements a {

            /* renamed from: f  reason: collision with root package name */
            private IBinder f227f;

            C0005a(IBinder iBinder) {
                this.f227f = iBinder;
            }

            @Override // android.support.v4.media.session.a
            public void D1(PlaybackStateCompat playbackStateCompat) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    b.d(obtain, playbackStateCompat, 0);
                    this.f227f.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.a
            public void G0() {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    this.f227f.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.a
            public void J0(MediaMetadataCompat mediaMetadataCompat) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    b.d(obtain, mediaMetadataCompat, 0);
                    this.f227f.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f227f;
            }
        }

        public AbstractBinderC0004a() {
            attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        }

        public static a g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0005a(iBinder) : (a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i10) {
                case 1:
                    onEvent(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 2:
                    G0();
                    break;
                case 3:
                    D1((PlaybackStateCompat) b.c(parcel, PlaybackStateCompat.CREATOR));
                    break;
                case 4:
                    J0((MediaMetadataCompat) b.c(parcel, MediaMetadataCompat.CREATOR));
                    break;
                case 5:
                    T(parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR));
                    break;
                case 6:
                    B0((CharSequence) b.c(parcel, TextUtils.CHAR_SEQUENCE_CREATOR));
                    break;
                case 7:
                    R((Bundle) b.c(parcel, Bundle.CREATOR));
                    break;
                case 8:
                    F1((ParcelableVolumeInfo) b.c(parcel, ParcelableVolumeInfo.CREATOR));
                    break;
                case 9:
                    N0(parcel.readInt());
                    break;
                case 10:
                    A0(parcel.readInt() != 0);
                    break;
                case 11:
                    r0(parcel.readInt() != 0);
                    break;
                case 12:
                    Z0(parcel.readInt());
                    break;
                case 13:
                    Q();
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

    void A0(boolean z9);

    void B0(CharSequence charSequence);

    void D1(PlaybackStateCompat playbackStateCompat);

    void F1(ParcelableVolumeInfo parcelableVolumeInfo);

    void G0();

    void J0(MediaMetadataCompat mediaMetadataCompat);

    void N0(int i10);

    void Q();

    void R(Bundle bundle);

    void T(List<MediaSessionCompat.QueueItem> list);

    void Z0(int i10);

    void onEvent(String str, Bundle bundle);

    void r0(boolean z9);
}
