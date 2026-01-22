package androidx.core.app;

import android.app.Notification;
import android.app.Notification$CallStyle;
import android.app.Notification$MessagingStyle;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.app.o1;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class w {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Bundle f3213a;

        /* renamed from: b  reason: collision with root package name */
        private IconCompat f3214b;

        /* renamed from: c  reason: collision with root package name */
        private final q1[] f3215c;

        /* renamed from: d  reason: collision with root package name */
        private final q1[] f3216d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f3217e;

        /* renamed from: f  reason: collision with root package name */
        boolean f3218f;

        /* renamed from: g  reason: collision with root package name */
        private final int f3219g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f3220h;
        @Deprecated

        /* renamed from: i  reason: collision with root package name */
        public int f3221i;

        /* renamed from: j  reason: collision with root package name */
        public CharSequence f3222j;

        /* renamed from: k  reason: collision with root package name */
        public PendingIntent f3223k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f3224l;

        /* renamed from: androidx.core.app.w$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0028a {

            /* renamed from: a  reason: collision with root package name */
            private final IconCompat f3225a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f3226b;

            /* renamed from: c  reason: collision with root package name */
            private final PendingIntent f3227c;

            /* renamed from: d  reason: collision with root package name */
            private boolean f3228d;

            /* renamed from: e  reason: collision with root package name */
            private final Bundle f3229e;

            /* renamed from: f  reason: collision with root package name */
            private ArrayList<q1> f3230f;

            /* renamed from: g  reason: collision with root package name */
            private int f3231g;

            /* renamed from: h  reason: collision with root package name */
            private boolean f3232h;

            /* renamed from: i  reason: collision with root package name */
            private boolean f3233i;

            /* renamed from: j  reason: collision with root package name */
            private boolean f3234j;

            public C0028a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i10 != 0 ? IconCompat.i(null, "", i10) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            public C0028a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private C0028a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, q1[] q1VarArr, boolean z9, int i10, boolean z10, boolean z11, boolean z12) {
                this.f3228d = true;
                this.f3232h = true;
                this.f3225a = iconCompat;
                this.f3226b = e.f(charSequence);
                this.f3227c = pendingIntent;
                this.f3229e = bundle;
                this.f3230f = q1VarArr == null ? null : new ArrayList<>(Arrays.asList(q1VarArr));
                this.f3228d = z9;
                this.f3231g = i10;
                this.f3232h = z10;
                this.f3233i = z11;
                this.f3234j = z12;
            }

            private void c() {
                if (this.f3233i && this.f3227c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C0028a a(q1 q1Var) {
                if (this.f3230f == null) {
                    this.f3230f = new ArrayList<>();
                }
                if (q1Var != null) {
                    this.f3230f.add(q1Var);
                }
                return this;
            }

            public a b() {
                c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<q1> arrayList3 = this.f3230f;
                if (arrayList3 != null) {
                    Iterator<q1> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        q1 next = it.next();
                        if (next.k()) {
                            arrayList.add(next);
                        } else {
                            arrayList2.add(next);
                        }
                    }
                }
                q1[] q1VarArr = arrayList.isEmpty() ? null : (q1[]) arrayList.toArray(new q1[arrayList.size()]);
                return new a(this.f3225a, this.f3226b, this.f3227c, this.f3229e, arrayList2.isEmpty() ? null : (q1[]) arrayList2.toArray(new q1[arrayList2.size()]), q1VarArr, this.f3228d, this.f3231g, this.f3232h, this.f3233i, this.f3234j);
            }

            public C0028a d(boolean z9) {
                this.f3234j = z9;
                return this;
            }
        }

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.i(null, "", i10) : null, charSequence, pendingIntent);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, q1[] q1VarArr, q1[] q1VarArr2, boolean z9, int i10, boolean z10, boolean z11, boolean z12) {
            this.f3218f = true;
            this.f3214b = iconCompat;
            if (iconCompat != null && iconCompat.m() == 2) {
                this.f3221i = iconCompat.k();
            }
            this.f3222j = e.f(charSequence);
            this.f3223k = pendingIntent;
            this.f3213a = bundle == null ? new Bundle() : bundle;
            this.f3215c = q1VarArr;
            this.f3216d = q1VarArr2;
            this.f3217e = z9;
            this.f3219g = i10;
            this.f3218f = z10;
            this.f3220h = z11;
            this.f3224l = z12;
        }

        public PendingIntent a() {
            return this.f3223k;
        }

        public boolean b() {
            return this.f3217e;
        }

        public Bundle c() {
            return this.f3213a;
        }

        public IconCompat d() {
            int i10;
            if (this.f3214b == null && (i10 = this.f3221i) != 0) {
                this.f3214b = IconCompat.i(null, "", i10);
            }
            return this.f3214b;
        }

        public q1[] e() {
            return this.f3215c;
        }

        public int f() {
            return this.f3219g;
        }

        public boolean g() {
            return this.f3218f;
        }

        public CharSequence h() {
            return this.f3222j;
        }

        public boolean i() {
            return this.f3224l;
        }

        public boolean j() {
            return this.f3220h;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends i {

        /* renamed from: e  reason: collision with root package name */
        private IconCompat f3235e;

        /* renamed from: f  reason: collision with root package name */
        private IconCompat f3236f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f3237g;

        /* renamed from: h  reason: collision with root package name */
        private CharSequence f3238h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f3239i;

        /* loaded from: classes.dex */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* renamed from: androidx.core.app.w$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0029b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z9) {
                bigPictureStyle.showBigPictureWhenCollapsed(z9);
            }
        }

        @Override // androidx.core.app.w.i
        public void b(v vVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(vVar.a()).setBigContentTitle(this.f3290b);
            IconCompat iconCompat = this.f3235e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0029b.a(bigContentTitle, this.f3235e.t(vVar instanceof g0 ? ((g0) vVar).f() : null));
                } else if (iconCompat.m() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f3235e.j());
                }
            }
            if (this.f3237g) {
                IconCompat iconCompat2 = this.f3236f;
                if (iconCompat2 != null) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        a.a(bigContentTitle, this.f3236f.t(vVar instanceof g0 ? ((g0) vVar).f() : null));
                    } else if (iconCompat2.m() == 1) {
                        bigContentTitle.bigLargeIcon(this.f3236f.j());
                    }
                }
                bigContentTitle.bigLargeIcon((Bitmap) null);
            }
            if (this.f3292d) {
                bigContentTitle.setSummaryText(this.f3291c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0029b.c(bigContentTitle, this.f3239i);
                C0029b.b(bigContentTitle, this.f3238h);
            }
        }

        @Override // androidx.core.app.w.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f3236f = bitmap == null ? null : IconCompat.e(bitmap);
            this.f3237g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f3235e = bitmap == null ? null : IconCompat.e(bitmap);
            return this;
        }

        public b j(CharSequence charSequence) {
            this.f3290b = e.f(charSequence);
            return this;
        }

        public b k(CharSequence charSequence) {
            this.f3291c = e.f(charSequence);
            this.f3292d = true;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends i {

        /* renamed from: e  reason: collision with root package name */
        private CharSequence f3240e;

        @Override // androidx.core.app.w.i
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.w.i
        public void b(v vVar) {
            Notification.BigTextStyle bigText = new Notification.BigTextStyle(vVar.a()).setBigContentTitle(this.f3290b).bigText(this.f3240e);
            if (this.f3292d) {
                bigText.setSummaryText(this.f3291c);
            }
        }

        @Override // androidx.core.app.w.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f3240e = e.f(charSequence);
            return this;
        }

        public c i(CharSequence charSequence) {
            this.f3290b = e.f(charSequence);
            return this;
        }

        public c j(CharSequence charSequence) {
            this.f3291c = e.f(charSequence);
            this.f3292d = true;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        int E;
        int F;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        int L;
        String M;
        long N;
        int O;
        int P;
        boolean Q;
        Notification R;
        boolean S;
        Object T;
        @Deprecated
        public ArrayList<String> U;

        /* renamed from: a  reason: collision with root package name */
        public Context f3241a;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<a> f3242b;

        /* renamed from: c  reason: collision with root package name */
        public ArrayList<o1> f3243c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<a> f3244d;

        /* renamed from: e  reason: collision with root package name */
        CharSequence f3245e;

        /* renamed from: f  reason: collision with root package name */
        CharSequence f3246f;

        /* renamed from: g  reason: collision with root package name */
        PendingIntent f3247g;

        /* renamed from: h  reason: collision with root package name */
        PendingIntent f3248h;

        /* renamed from: i  reason: collision with root package name */
        RemoteViews f3249i;

        /* renamed from: j  reason: collision with root package name */
        IconCompat f3250j;

        /* renamed from: k  reason: collision with root package name */
        CharSequence f3251k;

        /* renamed from: l  reason: collision with root package name */
        int f3252l;

        /* renamed from: m  reason: collision with root package name */
        int f3253m;

        /* renamed from: n  reason: collision with root package name */
        boolean f3254n;

        /* renamed from: o  reason: collision with root package name */
        boolean f3255o;

        /* renamed from: p  reason: collision with root package name */
        i f3256p;

        /* renamed from: q  reason: collision with root package name */
        CharSequence f3257q;

        /* renamed from: r  reason: collision with root package name */
        CharSequence f3258r;

        /* renamed from: s  reason: collision with root package name */
        CharSequence[] f3259s;

        /* renamed from: t  reason: collision with root package name */
        int f3260t;

        /* renamed from: u  reason: collision with root package name */
        int f3261u;

        /* renamed from: v  reason: collision with root package name */
        boolean f3262v;

        /* renamed from: w  reason: collision with root package name */
        String f3263w;

        /* renamed from: x  reason: collision with root package name */
        boolean f3264x;

        /* renamed from: y  reason: collision with root package name */
        String f3265y;

        /* renamed from: z  reason: collision with root package name */
        boolean f3266z;

        /* loaded from: classes.dex */
        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
                return builder.setLegacyStreamType(i10);
            }

            static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }

        public e(Context context, String str) {
            this.f3242b = new ArrayList<>();
            this.f3243c = new ArrayList<>();
            this.f3244d = new ArrayList<>();
            this.f3254n = true;
            this.f3266z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.O = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.f3241a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.f3253m = 0;
            this.U = new ArrayList<>();
            this.Q = true;
        }

        protected static CharSequence f(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void p(int i10, boolean z9) {
            Notification notification;
            int i11;
            if (z9) {
                notification = this.R;
                i11 = i10 | notification.flags;
            } else {
                notification = this.R;
                i11 = (~i10) & notification.flags;
            }
            notification.flags = i11;
        }

        public e A(int i10) {
            this.f3253m = i10;
            return this;
        }

        public e B(int i10, int i11, boolean z9) {
            this.f3260t = i10;
            this.f3261u = i11;
            this.f3262v = z9;
            return this;
        }

        public e C(CharSequence[] charSequenceArr) {
            this.f3259s = charSequenceArr;
            return this;
        }

        public e D(boolean z9) {
            this.f3254n = z9;
            return this;
        }

        public e E(int i10) {
            this.R.icon = i10;
            return this;
        }

        public e F(String str) {
            this.f3265y = str;
            return this;
        }

        public e G(Uri uri) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder e10 = a.e(a.c(a.b(), 4), 5);
            this.R.audioAttributes = a.a(e10);
            return this;
        }

        public e H(i iVar) {
            if (this.f3256p != iVar) {
                this.f3256p = iVar;
                if (iVar != null) {
                    iVar.g(this);
                }
            }
            return this;
        }

        public e I(CharSequence charSequence) {
            this.f3257q = f(charSequence);
            return this;
        }

        public e J(CharSequence charSequence) {
            this.R.tickerText = f(charSequence);
            return this;
        }

        public e K(long j10) {
            this.N = j10;
            return this;
        }

        public e L(boolean z9) {
            this.f3255o = z9;
            return this;
        }

        public e M(long[] jArr) {
            this.R.vibrate = jArr;
            return this;
        }

        public e N(int i10) {
            this.F = i10;
            return this;
        }

        public e O(long j10) {
            this.R.when = j10;
            return this;
        }

        public e a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f3242b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f3242b.add(aVar);
            }
            return this;
        }

        public Notification c() {
            return new g0(this).c();
        }

        public int d() {
            return this.E;
        }

        public Bundle e() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public e g(boolean z9) {
            p(16, z9);
            return this;
        }

        public e h(String str) {
            this.C = str;
            return this;
        }

        public e i(String str) {
            this.K = str;
            return this;
        }

        public e j(int i10) {
            this.E = i10;
            return this;
        }

        public e k(boolean z9) {
            this.A = z9;
            this.B = true;
            return this;
        }

        public e l(PendingIntent pendingIntent) {
            this.f3247g = pendingIntent;
            return this;
        }

        public e m(CharSequence charSequence) {
            this.f3246f = f(charSequence);
            return this;
        }

        public e n(CharSequence charSequence) {
            this.f3245e = f(charSequence);
            return this;
        }

        public e o(PendingIntent pendingIntent) {
            this.R.deleteIntent = pendingIntent;
            return this;
        }

        public e q(PendingIntent pendingIntent, boolean z9) {
            this.f3248h = pendingIntent;
            p(RecognitionOptions.ITF, z9);
            return this;
        }

        public e r(String str) {
            this.f3263w = str;
            return this;
        }

        public e s(int i10) {
            this.O = i10;
            return this;
        }

        public e t(boolean z9) {
            this.f3264x = z9;
            return this;
        }

        public e u(Bitmap bitmap) {
            this.f3250j = bitmap == null ? null : IconCompat.e(w.b(this.f3241a, bitmap));
            return this;
        }

        public e v(int i10, int i11, int i12) {
            Notification notification = this.R;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e w(boolean z9) {
            this.f3266z = z9;
            return this;
        }

        public e x(int i10) {
            this.f3252l = i10;
            return this;
        }

        public e y(boolean z9) {
            p(2, z9);
            return this;
        }

        public e z(boolean z9) {
            p(8, z9);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class f extends i {

        /* renamed from: e  reason: collision with root package name */
        private int f3267e;

        /* renamed from: f  reason: collision with root package name */
        private o1 f3268f;

        /* renamed from: g  reason: collision with root package name */
        private PendingIntent f3269g;

        /* renamed from: h  reason: collision with root package name */
        private PendingIntent f3270h;

        /* renamed from: i  reason: collision with root package name */
        private PendingIntent f3271i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f3272j;

        /* renamed from: k  reason: collision with root package name */
        private Integer f3273k;

        /* renamed from: l  reason: collision with root package name */
        private Integer f3274l;

        /* renamed from: m  reason: collision with root package name */
        private IconCompat f3275m;

        /* renamed from: n  reason: collision with root package name */
        private CharSequence f3276n;

        /* loaded from: classes.dex */
        static class a {
            static Notification.Builder a(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            static Notification.Builder b(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* loaded from: classes.dex */
        static class b {
            static Parcelable a(Icon icon) {
                return icon;
            }

            static Notification.Action.Builder b(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }

            static void c(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }
        }

        /* loaded from: classes.dex */
        static class c {
            static Notification.Builder a(Notification.Builder builder, Person person) {
                return c0.a(builder, person);
            }

            static Parcelable b(Person person) {
                return person;
            }
        }

        /* loaded from: classes.dex */
        static class d {
            static Notification$CallStyle a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification$CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            static Notification$CallStyle b(Person person, PendingIntent pendingIntent) {
                return Notification$CallStyle.forOngoingCall(person, pendingIntent);
            }

            static Notification$CallStyle c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification$CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            static Notification$CallStyle d(Notification$CallStyle notification$CallStyle, int i10) {
                return notification$CallStyle.setAnswerButtonColorHint(i10);
            }

            static Notification.Action.Builder e(Notification.Action.Builder builder, boolean z9) {
                Notification.Action.Builder authenticationRequired;
                authenticationRequired = builder.setAuthenticationRequired(z9);
                return authenticationRequired;
            }

            static Notification$CallStyle f(Notification$CallStyle notification$CallStyle, int i10) {
                return notification$CallStyle.setDeclineButtonColorHint(i10);
            }

            static Notification$CallStyle g(Notification$CallStyle notification$CallStyle, boolean z9) {
                return notification$CallStyle.setIsVideo(z9);
            }

            static Notification$CallStyle h(Notification$CallStyle notification$CallStyle, Icon icon) {
                return notification$CallStyle.setVerificationIcon(icon);
            }

            static Notification$CallStyle i(Notification$CallStyle notification$CallStyle, CharSequence charSequence) {
                return notification$CallStyle.setVerificationText(charSequence);
            }
        }

        private String i() {
            Resources resources;
            int i10;
            int i11 = this.f3267e;
            if (i11 == 1) {
                resources = this.f3289a.f3241a.getResources();
                i10 = s0.f.call_notification_incoming_text;
            } else if (i11 == 2) {
                resources = this.f3289a.f3241a.getResources();
                i10 = s0.f.call_notification_ongoing_text;
            } else if (i11 != 3) {
                return null;
            } else {
                resources = this.f3289a.f3241a.getResources();
                i10 = s0.f.call_notification_screening_text;
            }
            return resources.getString(i10);
        }

        private boolean j(a aVar) {
            return aVar != null && aVar.c().getBoolean("key_action_priority");
        }

        private a k(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(androidx.core.content.a.b(this.f3289a.f3241a, i12));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f3289a.f3241a.getResources().getString(i11));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a b10 = new a.C0028a(IconCompat.h(this.f3289a.f3241a, i10), spannableStringBuilder, pendingIntent).b();
            b10.c().putBoolean("key_action_priority", true);
            return b10;
        }

        private a l() {
            int i10 = s0.d.f15237b;
            int i11 = s0.d.f15236a;
            PendingIntent pendingIntent = this.f3269g;
            if (pendingIntent == null) {
                return null;
            }
            boolean z9 = this.f3272j;
            return k(z9 ? i10 : i11, z9 ? s0.f.call_notification_answer_video_action : s0.f.call_notification_answer_action, this.f3273k, s0.b.call_notification_answer_color, pendingIntent);
        }

        private a m() {
            int i10;
            Integer num;
            int i11;
            int i12 = s0.d.f15238c;
            PendingIntent pendingIntent = this.f3270h;
            if (pendingIntent == null) {
                i10 = s0.f.call_notification_hang_up_action;
                num = this.f3274l;
                i11 = s0.b.call_notification_decline_color;
                pendingIntent = this.f3271i;
            } else {
                i10 = s0.f.call_notification_decline_action;
                num = this.f3274l;
                i11 = s0.b.call_notification_decline_color;
            }
            return k(i12, i10, num, i11, pendingIntent);
        }

        @Override // androidx.core.app.w.i
        public void a(Bundle bundle) {
            Parcelable r9;
            String str;
            Parcelable i10;
            String str2;
            super.a(bundle);
            bundle.putInt("android.callType", this.f3267e);
            bundle.putBoolean("android.callIsVideo", this.f3272j);
            o1 o1Var = this.f3268f;
            if (o1Var != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    i10 = c.b(o1Var.h());
                    str2 = "android.callPerson";
                } else {
                    i10 = o1Var.i();
                    str2 = "android.callPersonCompat";
                }
                bundle.putParcelable(str2, i10);
            }
            IconCompat iconCompat = this.f3275m;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    r9 = b.a(iconCompat.t(this.f3289a.f3241a));
                    str = "android.verificationIcon";
                } else {
                    r9 = iconCompat.r();
                    str = "android.verificationIconCompat";
                }
                bundle.putParcelable(str, r9);
            }
            bundle.putCharSequence("android.verificationText", this.f3276n);
            bundle.putParcelable("android.answerIntent", this.f3269g);
            bundle.putParcelable("android.declineIntent", this.f3270h);
            bundle.putParcelable("android.hangUpIntent", this.f3271i);
            Integer num = this.f3273k;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f3274l;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.w.i
        public void b(v vVar) {
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequence = null;
            r1 = null;
            Notification$CallStyle a10 = null;
            charSequence = null;
            if (i10 < 31) {
                Notification.Builder a11 = vVar.a();
                o1 o1Var = this.f3268f;
                a11.setContentTitle(o1Var != null ? o1Var.c() : null);
                Bundle bundle = this.f3289a.D;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequence = this.f3289a.D.getCharSequence("android.text");
                }
                if (charSequence == null) {
                    charSequence = i();
                }
                a11.setContentText(charSequence);
                o1 o1Var2 = this.f3268f;
                if (o1Var2 != null) {
                    if (i10 >= 23 && o1Var2.a() != null) {
                        b.c(a11, this.f3268f.a().t(this.f3289a.f3241a));
                    }
                    if (i10 >= 28) {
                        c.a(a11, this.f3268f.h());
                    } else {
                        a.a(a11, this.f3268f.d());
                    }
                }
                a.b(a11, "call");
                return;
            }
            int i11 = this.f3267e;
            if (i11 == 1) {
                a10 = d.a(this.f3268f.h(), this.f3270h, this.f3269g);
            } else if (i11 == 2) {
                a10 = d.b(this.f3268f.h(), this.f3271i);
            } else if (i11 == 3) {
                a10 = d.c(this.f3268f.h(), this.f3271i, this.f3269g);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f3267e));
            }
            if (a10 != null) {
                a10.setBuilder(vVar.a());
                Integer num = this.f3273k;
                if (num != null) {
                    d.d(a10, num.intValue());
                }
                Integer num2 = this.f3274l;
                if (num2 != null) {
                    d.f(a10, num2.intValue());
                }
                d.i(a10, this.f3276n);
                IconCompat iconCompat = this.f3275m;
                if (iconCompat != null) {
                    d.h(a10, iconCompat.t(this.f3289a.f3241a));
                }
                d.g(a10, this.f3272j);
            }
        }

        @Override // androidx.core.app.w.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        public ArrayList<a> h() {
            a m10 = m();
            a l10 = l();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(m10);
            int i10 = 2;
            ArrayList<a> arrayList2 = this.f3289a.f3242b;
            if (arrayList2 != null) {
                for (a aVar : arrayList2) {
                    if (aVar.j()) {
                        arrayList.add(aVar);
                    } else if (!j(aVar) && i10 > 1) {
                        arrayList.add(aVar);
                        i10--;
                    }
                    if (l10 != null && i10 == 1) {
                        arrayList.add(l10);
                        i10--;
                    }
                }
            }
            if (l10 != null && i10 >= 1) {
                arrayList.add(l10);
            }
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static class g extends i {

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<CharSequence> f3277e = new ArrayList<>();

        @Override // androidx.core.app.w.i
        public void b(v vVar) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(vVar.a()).setBigContentTitle(this.f3290b);
            if (this.f3292d) {
                bigContentTitle.setSummaryText(this.f3291c);
            }
            Iterator<CharSequence> it = this.f3277e.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine(it.next());
            }
        }

        @Override // androidx.core.app.w.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        public g h(CharSequence charSequence) {
            if (charSequence != null) {
                this.f3277e.add(e.f(charSequence));
            }
            return this;
        }

        public g i(CharSequence charSequence) {
            this.f3290b = e.f(charSequence);
            return this;
        }

        public g j(CharSequence charSequence) {
            this.f3291c = e.f(charSequence);
            this.f3292d = true;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class h extends i {

        /* renamed from: e  reason: collision with root package name */
        private final List<d> f3278e = new ArrayList();

        /* renamed from: f  reason: collision with root package name */
        private final List<d> f3279f = new ArrayList();

        /* renamed from: g  reason: collision with root package name */
        private o1 f3280g;

        /* renamed from: h  reason: collision with root package name */
        private CharSequence f3281h;

        /* renamed from: i  reason: collision with root package name */
        private Boolean f3282i;

        /* loaded from: classes.dex */
        static class a {
            static Notification$MessagingStyle a(Notification$MessagingStyle notification$MessagingStyle, Notification$MessagingStyle.Message message) {
                return notification$MessagingStyle.addMessage(message);
            }

            static Notification$MessagingStyle b(CharSequence charSequence) {
                return new Notification$MessagingStyle(charSequence);
            }

            static Notification$MessagingStyle c(Notification$MessagingStyle notification$MessagingStyle, CharSequence charSequence) {
                return notification$MessagingStyle.setConversationTitle(charSequence);
            }
        }

        /* loaded from: classes.dex */
        static class b {
            static Notification$MessagingStyle a(Notification$MessagingStyle notification$MessagingStyle, Notification$MessagingStyle.Message message) {
                return e0.a(notification$MessagingStyle, message);
            }
        }

        /* loaded from: classes.dex */
        static class c {
            static Notification$MessagingStyle a(Person person) {
                return new Notification$MessagingStyle(person);
            }

            static Notification$MessagingStyle b(Notification$MessagingStyle notification$MessagingStyle, boolean z9) {
                return f0.a(notification$MessagingStyle, z9);
            }
        }

        /* loaded from: classes.dex */
        public static final class d {

            /* renamed from: a  reason: collision with root package name */
            private final CharSequence f3283a;

            /* renamed from: b  reason: collision with root package name */
            private final long f3284b;

            /* renamed from: c  reason: collision with root package name */
            private final o1 f3285c;

            /* renamed from: d  reason: collision with root package name */
            private Bundle f3286d = new Bundle();

            /* renamed from: e  reason: collision with root package name */
            private String f3287e;

            /* renamed from: f  reason: collision with root package name */
            private Uri f3288f;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: classes.dex */
            public static class a {
                static Notification$MessagingStyle.Message a(CharSequence charSequence, long j10, CharSequence charSequence2) {
                    return new Notification$MessagingStyle.Message(charSequence, j10, charSequence2);
                }

                static Notification$MessagingStyle.Message b(Notification$MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: classes.dex */
            public static class b {
                static Parcelable a(Person person) {
                    return person;
                }

                static Notification$MessagingStyle.Message b(CharSequence charSequence, long j10, Person person) {
                    return new Notification$MessagingStyle.Message(charSequence, j10, person);
                }
            }

            public d(CharSequence charSequence, long j10, o1 o1Var) {
                this.f3283a = charSequence;
                this.f3284b = j10;
                this.f3285c = o1Var;
            }

            static Bundle[] a(List<d> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bundleArr[i10] = list.get(i10).h();
                }
                return bundleArr;
            }

            private Bundle h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f3283a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f3284b);
                o1 o1Var = this.f3285c;
                if (o1Var != null) {
                    bundle.putCharSequence("sender", o1Var.c());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", b.a(this.f3285c.h()));
                    } else {
                        bundle.putBundle("person", this.f3285c.i());
                    }
                }
                String str = this.f3287e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f3288f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f3286d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public String b() {
                return this.f3287e;
            }

            public Uri c() {
                return this.f3288f;
            }

            public o1 d() {
                return this.f3285c;
            }

            public CharSequence e() {
                return this.f3283a;
            }

            public long f() {
                return this.f3284b;
            }

            Notification$MessagingStyle.Message g() {
                Notification$MessagingStyle.Message a10;
                o1 d10 = d();
                if (Build.VERSION.SDK_INT >= 28) {
                    a10 = b.b(e(), f(), d10 != null ? d10.h() : null);
                } else {
                    a10 = a.a(e(), f(), d10 != null ? d10.c() : null);
                }
                if (b() != null) {
                    a.b(a10, b(), c());
                }
                return a10;
            }
        }

        @Deprecated
        public h(CharSequence charSequence) {
            this.f3280g = new o1.b().f(charSequence).a();
        }

        private d k() {
            List<d> list;
            for (int size = this.f3278e.size() - 1; size >= 0; size--) {
                d dVar = this.f3278e.get(size);
                if (dVar.d() != null && !TextUtils.isEmpty(dVar.d().c())) {
                    return dVar;
                }
            }
            if (this.f3278e.isEmpty()) {
                return null;
            }
            return this.f3278e.get(list.size() - 1);
        }

        private boolean l() {
            for (int size = this.f3278e.size() - 1; size >= 0; size--) {
                d dVar = this.f3278e.get(size);
                if (dVar.d() != null && dVar.d().c() == null) {
                    return true;
                }
            }
            return false;
        }

        private TextAppearanceSpan n(int i10) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i10), null);
        }

        private CharSequence o(d dVar) {
            androidx.core.text.a c10 = androidx.core.text.a.c();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i10 = -16777216;
            String c11 = dVar.d() == null ? "" : dVar.d().c();
            if (TextUtils.isEmpty(c11)) {
                c11 = this.f3280g.c();
                if (this.f3289a.d() != 0) {
                    i10 = this.f3289a.d();
                }
            }
            CharSequence h10 = c10.h(c11);
            spannableStringBuilder.append(h10);
            spannableStringBuilder.setSpan(n(i10), spannableStringBuilder.length() - h10.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(c10.h(dVar.e() != null ? dVar.e() : ""));
            return spannableStringBuilder;
        }

        @Override // androidx.core.app.w.i
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f3280g.c());
            bundle.putBundle("android.messagingStyleUser", this.f3280g.i());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f3281h);
            if (this.f3281h != null && this.f3282i.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f3281h);
            }
            if (!this.f3278e.isEmpty()) {
                bundle.putParcelableArray("android.messages", d.a(this.f3278e));
            }
            if (!this.f3279f.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", d.a(this.f3279f));
            }
            Boolean bool = this.f3282i;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00f3  */
        @Override // androidx.core.app.w.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void b(v vVar) {
            Notification.Builder a10;
            CharSequence c10;
            int size;
            q(m());
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                Notification$MessagingStyle a11 = i10 >= 28 ? c.a(this.f3280g.h()) : a.b(this.f3280g.c());
                for (d dVar : this.f3278e) {
                    a.a(a11, dVar.g());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    for (d dVar2 : this.f3279f) {
                        b.a(a11, dVar2.g());
                    }
                }
                if (this.f3282i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    a.c(a11, this.f3281h);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    c.b(a11, this.f3282i.booleanValue());
                }
                a11.setBuilder(vVar.a());
                return;
            }
            d k10 = k();
            if (this.f3281h == null || !this.f3282i.booleanValue()) {
                if (k10 != null) {
                    vVar.a().setContentTitle("");
                    if (k10.d() != null) {
                        a10 = vVar.a();
                        c10 = k10.d().c();
                    }
                }
                if (k10 != null) {
                    vVar.a().setContentText(this.f3281h != null ? o(k10) : k10.e());
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z9 = this.f3281h == null || l();
                for (size = this.f3278e.size() - 1; size >= 0; size--) {
                    d dVar3 = this.f3278e.get(size);
                    CharSequence o10 = z9 ? o(dVar3) : dVar3.e();
                    if (size != this.f3278e.size() - 1) {
                        spannableStringBuilder.insert(0, (CharSequence) "\n");
                    }
                    spannableStringBuilder.insert(0, o10);
                }
                new Notification.BigTextStyle(vVar.a()).setBigContentTitle(null).bigText(spannableStringBuilder);
            }
            a10 = vVar.a();
            c10 = this.f3281h;
            a10.setContentTitle(c10);
            if (k10 != null) {
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (this.f3281h == null) {
            }
            while (size >= 0) {
            }
            new Notification.BigTextStyle(vVar.a()).setBigContentTitle(null).bigText(spannableStringBuilder2);
        }

        @Override // androidx.core.app.w.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        public h h(d dVar) {
            if (dVar != null) {
                this.f3278e.add(dVar);
                if (this.f3278e.size() > 25) {
                    this.f3278e.remove(0);
                }
            }
            return this;
        }

        public h i(CharSequence charSequence, long j10, o1 o1Var) {
            h(new d(charSequence, j10, o1Var));
            return this;
        }

        @Deprecated
        public h j(CharSequence charSequence, long j10, CharSequence charSequence2) {
            this.f3278e.add(new d(charSequence, j10, new o1.b().f(charSequence2).a()));
            if (this.f3278e.size() > 25) {
                this.f3278e.remove(0);
            }
            return this;
        }

        public boolean m() {
            e eVar = this.f3289a;
            if (eVar != null && eVar.f3241a.getApplicationInfo().targetSdkVersion < 28 && this.f3282i == null) {
                return this.f3281h != null;
            }
            Boolean bool = this.f3282i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public h p(CharSequence charSequence) {
            this.f3281h = charSequence;
            return this;
        }

        public h q(boolean z9) {
            this.f3282i = Boolean.valueOf(z9);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class i {

        /* renamed from: a  reason: collision with root package name */
        protected e f3289a;

        /* renamed from: b  reason: collision with root package name */
        CharSequence f3290b;

        /* renamed from: c  reason: collision with root package name */
        CharSequence f3291c;

        /* renamed from: d  reason: collision with root package name */
        boolean f3292d = false;

        public void a(Bundle bundle) {
            if (this.f3292d) {
                bundle.putCharSequence("android.summaryText", this.f3291c);
            }
            CharSequence charSequence = this.f3290b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String c10 = c();
            if (c10 != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c10);
            }
        }

        public abstract void b(v vVar);

        protected String c() {
            return null;
        }

        public RemoteViews d(v vVar) {
            return null;
        }

        public RemoteViews e(v vVar) {
            return null;
        }

        public RemoteViews f(v vVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.f3289a != eVar) {
                this.f3289a = eVar;
                if (eVar != null) {
                    eVar.H(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static Bitmap b(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(s0.c.f15235b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(s0.c.f15234a);
        if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
            double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
        }
        return bitmap;
    }
}
