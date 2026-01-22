package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    final int f195e;

    /* renamed from: f  reason: collision with root package name */
    final long f196f;

    /* renamed from: g  reason: collision with root package name */
    final long f197g;

    /* renamed from: h  reason: collision with root package name */
    final float f198h;

    /* renamed from: i  reason: collision with root package name */
    final long f199i;

    /* renamed from: j  reason: collision with root package name */
    final int f200j;

    /* renamed from: k  reason: collision with root package name */
    final CharSequence f201k;

    /* renamed from: l  reason: collision with root package name */
    final long f202l;

    /* renamed from: m  reason: collision with root package name */
    List<CustomAction> f203m;

    /* renamed from: n  reason: collision with root package name */
    final long f204n;

    /* renamed from: o  reason: collision with root package name */
    final Bundle f205o;

    /* renamed from: p  reason: collision with root package name */
    private PlaybackState f206p;

    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        private final String f207e;

        /* renamed from: f  reason: collision with root package name */
        private final CharSequence f208f;

        /* renamed from: g  reason: collision with root package name */
        private final int f209g;

        /* renamed from: h  reason: collision with root package name */
        private final Bundle f210h;

        /* renamed from: i  reason: collision with root package name */
        private PlaybackState.CustomAction f211i;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        /* loaded from: classes.dex */
        public static final class b {

            /* renamed from: a  reason: collision with root package name */
            private final String f212a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f213b;

            /* renamed from: c  reason: collision with root package name */
            private final int f214c;

            /* renamed from: d  reason: collision with root package name */
            private Bundle f215d;

            public b(String str, CharSequence charSequence, int i10) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(charSequence)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                if (i10 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f212a = str;
                this.f213b = charSequence;
                this.f214c = i10;
            }

            public CustomAction a() {
                return new CustomAction(this.f212a, this.f213b, this.f214c, this.f215d);
            }

            public b b(Bundle bundle) {
                this.f215d = bundle;
                return this;
            }
        }

        CustomAction(Parcel parcel) {
            this.f207e = parcel.readString();
            this.f208f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f209g = parcel.readInt();
            this.f210h = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f207e = str;
            this.f208f = charSequence;
            this.f209g = i10;
            this.f210h = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj != null) {
                PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
                Bundle l10 = b.l(customAction);
                MediaSessionCompat.a(l10);
                CustomAction customAction2 = new CustomAction(b.f(customAction), b.o(customAction), b.m(customAction), l10);
                customAction2.f211i = customAction;
                return customAction2;
            }
            return null;
        }

        public Object b() {
            PlaybackState.CustomAction customAction = this.f211i;
            if (customAction == null) {
                PlaybackState.CustomAction.Builder e10 = b.e(this.f207e, this.f208f, this.f209g);
                b.w(e10, this.f210h);
                return b.b(e10);
            }
            return customAction;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f208f) + ", mIcon=" + this.f209g + ", mExtras=" + this.f210h;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f207e);
            TextUtils.writeToParcel(this.f208f, parcel, i10);
            parcel.writeInt(this.f209g);
            parcel.writeBundle(this.f210h);
        }
    }

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        static void a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        static PlaybackState.CustomAction b(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        static PlaybackState c(PlaybackState.Builder builder) {
            return builder.build();
        }

        static PlaybackState.Builder d() {
            return new PlaybackState.Builder();
        }

        static PlaybackState.CustomAction.Builder e(String str, CharSequence charSequence, int i10) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i10);
        }

        static String f(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        static long g(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        static long h(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        static long i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        static List<PlaybackState.CustomAction> j(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        static CharSequence k(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        static Bundle l(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        static int m(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        static long n(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        static CharSequence o(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        static float p(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        static long q(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        static int r(PlaybackState playbackState) {
            return playbackState.getState();
        }

        static void s(PlaybackState.Builder builder, long j10) {
            builder.setActions(j10);
        }

        static void t(PlaybackState.Builder builder, long j10) {
            builder.setActiveQueueItemId(j10);
        }

        static void u(PlaybackState.Builder builder, long j10) {
            builder.setBufferedPosition(j10);
        }

        static void v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        static void w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void x(PlaybackState.Builder builder, int i10, long j10, float f10, long j11) {
            builder.setState(i10, j10, f10, j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        static Bundle a(PlaybackState playbackState) {
            Bundle extras;
            extras = playbackState.getExtras();
            return extras;
        }

        static void b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final List<CustomAction> f216a;

        /* renamed from: b  reason: collision with root package name */
        private int f217b;

        /* renamed from: c  reason: collision with root package name */
        private long f218c;

        /* renamed from: d  reason: collision with root package name */
        private long f219d;

        /* renamed from: e  reason: collision with root package name */
        private float f220e;

        /* renamed from: f  reason: collision with root package name */
        private long f221f;

        /* renamed from: g  reason: collision with root package name */
        private int f222g;

        /* renamed from: h  reason: collision with root package name */
        private CharSequence f223h;

        /* renamed from: i  reason: collision with root package name */
        private long f224i;

        /* renamed from: j  reason: collision with root package name */
        private long f225j;

        /* renamed from: k  reason: collision with root package name */
        private Bundle f226k;

        public d() {
            this.f216a = new ArrayList();
            this.f225j = -1L;
        }

        public d(PlaybackStateCompat playbackStateCompat) {
            ArrayList arrayList = new ArrayList();
            this.f216a = arrayList;
            this.f225j = -1L;
            this.f217b = playbackStateCompat.f195e;
            this.f218c = playbackStateCompat.f196f;
            this.f220e = playbackStateCompat.f198h;
            this.f224i = playbackStateCompat.f202l;
            this.f219d = playbackStateCompat.f197g;
            this.f221f = playbackStateCompat.f199i;
            this.f222g = playbackStateCompat.f200j;
            this.f223h = playbackStateCompat.f201k;
            List<CustomAction> list = playbackStateCompat.f203m;
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f225j = playbackStateCompat.f204n;
            this.f226k = playbackStateCompat.f205o;
        }

        public d a(CustomAction customAction) {
            if (customAction != null) {
                this.f216a.add(customAction);
                return this;
            }
            throw new IllegalArgumentException("You may not add a null CustomAction to PlaybackStateCompat");
        }

        public PlaybackStateCompat b() {
            return new PlaybackStateCompat(this.f217b, this.f218c, this.f219d, this.f220e, this.f221f, this.f222g, this.f223h, this.f224i, this.f216a, this.f225j, this.f226k);
        }

        public d c(int i10, long j10, float f10, long j11) {
            this.f217b = i10;
            this.f218c = j10;
            this.f224i = j11;
            this.f220e = f10;
            return this;
        }
    }

    PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List<CustomAction> list, long j14, Bundle bundle) {
        this.f195e = i10;
        this.f196f = j10;
        this.f197g = j11;
        this.f198h = f10;
        this.f199i = j12;
        this.f200j = i11;
        this.f201k = charSequence;
        this.f202l = j13;
        this.f203m = new ArrayList(list);
        this.f204n = j14;
        this.f205o = bundle;
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f195e = parcel.readInt();
        this.f196f = parcel.readLong();
        this.f198h = parcel.readFloat();
        this.f202l = parcel.readLong();
        this.f197g = parcel.readLong();
        this.f199i = parcel.readLong();
        this.f201k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f203m = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f204n = parcel.readLong();
        this.f205o = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f200j = parcel.readInt();
    }

    public static PlaybackStateCompat a(Object obj) {
        ArrayList arrayList;
        Bundle bundle = null;
        if (obj != null) {
            PlaybackState playbackState = (PlaybackState) obj;
            List<PlaybackState.CustomAction> j10 = b.j(playbackState);
            if (j10 != null) {
                ArrayList arrayList2 = new ArrayList(j10.size());
                for (PlaybackState.CustomAction customAction : j10) {
                    arrayList2.add(CustomAction.a(customAction));
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            if (Build.VERSION.SDK_INT >= 22) {
                bundle = c.a(playbackState);
                MediaSessionCompat.a(bundle);
            }
            PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(b.r(playbackState), b.q(playbackState), b.i(playbackState), b.p(playbackState), b.g(playbackState), 0, b.k(playbackState), b.n(playbackState), arrayList, b.h(playbackState), bundle);
            playbackStateCompat.f206p = playbackState;
            return playbackStateCompat;
        }
        return null;
    }

    public long b() {
        return this.f199i;
    }

    public long c() {
        return this.f202l;
    }

    public float d() {
        return this.f198h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object e() {
        if (this.f206p == null) {
            PlaybackState.Builder d10 = b.d();
            b.x(d10, this.f195e, this.f196f, this.f198h, this.f202l);
            b.u(d10, this.f197g);
            b.s(d10, this.f199i);
            b.v(d10, this.f201k);
            for (CustomAction customAction : this.f203m) {
                b.a(d10, (PlaybackState.CustomAction) customAction.b());
            }
            b.t(d10, this.f204n);
            if (Build.VERSION.SDK_INT >= 22) {
                c.b(d10, this.f205o);
            }
            this.f206p = b.c(d10);
        }
        return this.f206p;
    }

    public long f() {
        return this.f196f;
    }

    public int h() {
        return this.f195e;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f195e + ", position=" + this.f196f + ", buffered position=" + this.f197g + ", speed=" + this.f198h + ", updated=" + this.f202l + ", actions=" + this.f199i + ", error code=" + this.f200j + ", error message=" + this.f201k + ", custom actions=" + this.f203m + ", active item id=" + this.f204n + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f195e);
        parcel.writeLong(this.f196f);
        parcel.writeFloat(this.f198h);
        parcel.writeLong(this.f202l);
        parcel.writeLong(this.f197g);
        parcel.writeLong(this.f199i);
        TextUtils.writeToParcel(this.f201k, parcel, i10);
        parcel.writeTypedList(this.f203m);
        parcel.writeLong(this.f204n);
        parcel.writeBundle(this.f205o);
        parcel.writeInt(this.f200j);
    }
}
