package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    private final String f108e;

    /* renamed from: f  reason: collision with root package name */
    private final CharSequence f109f;

    /* renamed from: g  reason: collision with root package name */
    private final CharSequence f110g;

    /* renamed from: h  reason: collision with root package name */
    private final CharSequence f111h;

    /* renamed from: i  reason: collision with root package name */
    private final Bitmap f112i;

    /* renamed from: j  reason: collision with root package name */
    private final Uri f113j;

    /* renamed from: k  reason: collision with root package name */
    private final Bundle f114k;

    /* renamed from: l  reason: collision with root package name */
    private final Uri f115l;

    /* renamed from: m  reason: collision with root package name */
    private MediaDescription f116m;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        static MediaDescription a(MediaDescription.Builder builder) {
            return builder.build();
        }

        static MediaDescription.Builder b() {
            return new MediaDescription.Builder();
        }

        static CharSequence c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        static Bundle d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        static Bitmap e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        static Uri f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        static String g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        static CharSequence h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        static CharSequence i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        static void j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        static void m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        static void n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        static void o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        static Uri a(MediaDescription mediaDescription) {
            Uri mediaUri;
            mediaUri = mediaDescription.getMediaUri();
            return mediaUri;
        }

        static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private String f117a;

        /* renamed from: b  reason: collision with root package name */
        private CharSequence f118b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f119c;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f120d;

        /* renamed from: e  reason: collision with root package name */
        private Bitmap f121e;

        /* renamed from: f  reason: collision with root package name */
        private Uri f122f;

        /* renamed from: g  reason: collision with root package name */
        private Bundle f123g;

        /* renamed from: h  reason: collision with root package name */
        private Uri f124h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f117a, this.f118b, this.f119c, this.f120d, this.f121e, this.f122f, this.f123g, this.f124h);
        }

        public d b(CharSequence charSequence) {
            this.f120d = charSequence;
            return this;
        }

        public d c(Bundle bundle) {
            this.f123g = bundle;
            return this;
        }

        public d d(Bitmap bitmap) {
            this.f121e = bitmap;
            return this;
        }

        public d e(Uri uri) {
            this.f122f = uri;
            return this;
        }

        public d f(String str) {
            this.f117a = str;
            return this;
        }

        public d g(Uri uri) {
            this.f124h = uri;
            return this;
        }

        public d h(CharSequence charSequence) {
            this.f119c = charSequence;
            return this;
        }

        public d i(CharSequence charSequence) {
            this.f118b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f108e = str;
        this.f109f = charSequence;
        this.f110g = charSequence2;
        this.f111h = charSequence3;
        this.f112i = bitmap;
        this.f113j = uri;
        this.f114k = bundle;
        this.f115l = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaDescriptionCompat a(Object obj) {
        Bundle bundle = null;
        if (obj != null) {
            int i10 = Build.VERSION.SDK_INT;
            d dVar = new d();
            MediaDescription mediaDescription = (MediaDescription) obj;
            dVar.f(b.g(mediaDescription));
            dVar.i(b.i(mediaDescription));
            dVar.h(b.h(mediaDescription));
            dVar.b(b.c(mediaDescription));
            dVar.d(b.e(mediaDescription));
            dVar.e(b.f(mediaDescription));
            Bundle d10 = b.d(mediaDescription);
            if (d10 != null) {
                d10 = MediaSessionCompat.h(d10);
            }
            Uri uri = d10 != null ? (Uri) d10.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
            if (uri != null) {
                if (!d10.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || d10.size() != 2) {
                    d10.remove("android.support.v4.media.description.MEDIA_URI");
                    d10.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
                dVar.c(bundle);
                if (uri == null) {
                    dVar.g(uri);
                } else if (i10 >= 23) {
                    dVar.g(c.a(mediaDescription));
                }
                MediaDescriptionCompat a10 = dVar.a();
                a10.f116m = mediaDescription;
                return a10;
            }
            bundle = d10;
            dVar.c(bundle);
            if (uri == null) {
            }
            MediaDescriptionCompat a102 = dVar.a();
            a102.f116m = mediaDescription;
            return a102;
        }
        return null;
    }

    public Object b() {
        Bundle bundle;
        MediaDescription mediaDescription = this.f116m;
        if (mediaDescription == null) {
            int i10 = Build.VERSION.SDK_INT;
            MediaDescription.Builder b10 = b.b();
            b.n(b10, this.f108e);
            b.p(b10, this.f109f);
            b.o(b10, this.f110g);
            b.j(b10, this.f111h);
            b.l(b10, this.f112i);
            b.m(b10, this.f113j);
            if (i10 >= 23 || this.f115l == null) {
                bundle = this.f114k;
            } else {
                if (this.f114k == null) {
                    bundle = new Bundle();
                    bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
                } else {
                    bundle = new Bundle(this.f114k);
                }
                bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f115l);
            }
            b.k(b10, bundle);
            if (i10 >= 23) {
                c.b(b10, this.f115l);
            }
            MediaDescription a10 = b.a(b10);
            this.f116m = a10;
            return a10;
        }
        return mediaDescription;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f109f) + ", " + ((Object) this.f110g) + ", " + ((Object) this.f111h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ((MediaDescription) b()).writeToParcel(parcel, i10);
    }
}
