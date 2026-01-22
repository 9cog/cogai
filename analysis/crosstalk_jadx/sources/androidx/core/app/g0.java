package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.w;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g0 implements v {

    /* renamed from: a  reason: collision with root package name */
    private final Context f3127a;

    /* renamed from: b  reason: collision with root package name */
    private final Notification.Builder f3128b;

    /* renamed from: c  reason: collision with root package name */
    private final w.e f3129c;

    /* renamed from: d  reason: collision with root package name */
    private RemoteViews f3130d;

    /* renamed from: e  reason: collision with root package name */
    private RemoteViews f3131e;

    /* renamed from: f  reason: collision with root package name */
    private final List<Bundle> f3132f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final Bundle f3133g = new Bundle();

    /* renamed from: h  reason: collision with root package name */
    private int f3134h;

    /* renamed from: i  reason: collision with root package name */
    private RemoteViews f3135i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static Notification.Action.Builder e(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i10, charSequence, pendingIntent);
        }

        static String f(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z9) {
            return builder.setGroupSummary(z9);
        }

        static Notification.Builder i(Notification.Builder builder, boolean z9) {
            return builder.setLocalOnly(z9);
        }

        static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            Notification.Builder largeIcon;
            largeIcon = builder.setLargeIcon(icon);
            return largeIcon;
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            Notification.Builder smallIcon;
            smallIcon = builder.setSmallIcon((Icon) obj);
            return smallIcon;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z9) {
            Notification.Action.Builder allowGeneratedReplies;
            allowGeneratedReplies = builder.setAllowGeneratedReplies(z9);
            return allowGeneratedReplies;
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            Notification.Builder customBigContentView;
            customBigContentView = builder.setCustomBigContentView(remoteViews);
            return customBigContentView;
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            Notification.Builder customContentView;
            customContentView = builder.setCustomContentView(remoteViews);
            return customContentView;
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            Notification.Builder customHeadsUpContentView;
            customHeadsUpContentView = builder.setCustomHeadsUpContentView(remoteViews);
            return customHeadsUpContentView;
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            Notification.Builder remoteInputHistory;
            remoteInputHistory = builder.setRemoteInputHistory(charSequenceArr);
            return remoteInputHistory;
        }
    }

    /* loaded from: classes.dex */
    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            Notification.Builder badgeIconType;
            badgeIconType = builder.setBadgeIconType(i10);
            return badgeIconType;
        }

        static Notification.Builder c(Notification.Builder builder, boolean z9) {
            Notification.Builder colorized;
            colorized = builder.setColorized(z9);
            return colorized;
        }

        static Notification.Builder d(Notification.Builder builder, int i10) {
            Notification.Builder groupAlertBehavior;
            groupAlertBehavior = builder.setGroupAlertBehavior(i10);
            return groupAlertBehavior;
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            Notification.Builder settingsText;
            settingsText = builder.setSettingsText(charSequence);
            return settingsText;
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            Notification.Builder shortcutId;
            shortcutId = builder.setShortcutId(str);
            return shortcutId;
        }

        static Notification.Builder g(Notification.Builder builder, long j10) {
            Notification.Builder timeoutAfter;
            timeoutAfter = builder.setTimeoutAfter(j10);
            return timeoutAfter;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            Notification.Builder addPerson;
            addPerson = builder.addPerson(person);
            return addPerson;
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
            Notification.Action.Builder semanticAction;
            semanticAction = builder.setSemanticAction(i10);
            return semanticAction;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z9) {
            Notification.Builder allowSystemGeneratedContextualActions;
            allowSystemGeneratedContextualActions = builder.setAllowSystemGeneratedContextualActions(z9);
            return allowSystemGeneratedContextualActions;
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            Notification.Builder bubbleMetadata2;
            bubbleMetadata2 = builder.setBubbleMetadata(bubbleMetadata);
            return bubbleMetadata2;
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z9) {
            Notification.Action.Builder contextual;
            contextual = builder.setContextual(z9);
            return contextual;
        }

        static Notification.Builder d(Notification.Builder builder, Object obj) {
            Notification.Builder locusId;
            locusId = builder.setLocusId((LocusId) obj);
            return locusId;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z9) {
            Notification.Action.Builder authenticationRequired;
            authenticationRequired = builder.setAuthenticationRequired(z9);
            return authenticationRequired;
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            Notification.Builder foregroundServiceBehavior;
            foregroundServiceBehavior = builder.setForegroundServiceBehavior(i10);
            return foregroundServiceBehavior;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g0(w.e eVar) {
        int i10;
        Object obj;
        this.f3129c = eVar;
        Context context = eVar.f3241a;
        this.f3127a = context;
        int i11 = Build.VERSION.SDK_INT;
        this.f3128b = i11 >= 26 ? e.a(context, eVar.K) : new Notification.Builder(eVar.f3241a);
        Notification notification = eVar.R;
        this.f3128b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f3249i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f3245e).setContentText(eVar.f3246f).setContentInfo(eVar.f3251k).setContentIntent(eVar.f3247g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f3248h, (notification.flags & RecognitionOptions.ITF) != 0).setNumber(eVar.f3252l).setProgress(eVar.f3260t, eVar.f3261u, eVar.f3262v);
        if (i11 < 23) {
            Notification.Builder builder = this.f3128b;
            IconCompat iconCompat = eVar.f3250j;
            builder.setLargeIcon(iconCompat == null ? null : iconCompat.j());
        } else {
            Notification.Builder builder2 = this.f3128b;
            IconCompat iconCompat2 = eVar.f3250j;
            c.b(builder2, iconCompat2 == null ? null : iconCompat2.t(context));
        }
        this.f3128b.setSubText(eVar.f3257q).setUsesChronometer(eVar.f3255o).setPriority(eVar.f3253m);
        w.i iVar = eVar.f3256p;
        if (iVar instanceof w.f) {
            for (w.a aVar : ((w.f) iVar).h()) {
                b(aVar);
            }
        } else {
            Iterator<w.a> it = eVar.f3242b.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }
        Bundle bundle = eVar.D;
        if (bundle != null) {
            this.f3133g.putAll(bundle);
        }
        int i12 = Build.VERSION.SDK_INT;
        this.f3130d = eVar.H;
        this.f3131e = eVar.I;
        this.f3128b.setShowWhen(eVar.f3254n);
        a.i(this.f3128b, eVar.f3266z);
        a.g(this.f3128b, eVar.f3263w);
        a.j(this.f3128b, eVar.f3265y);
        a.h(this.f3128b, eVar.f3264x);
        this.f3134h = eVar.O;
        b.b(this.f3128b, eVar.C);
        b.c(this.f3128b, eVar.E);
        b.f(this.f3128b, eVar.F);
        b.d(this.f3128b, eVar.G);
        b.e(this.f3128b, notification.sound, notification.audioAttributes);
        List<String> e10 = i12 < 28 ? e(g(eVar.f3243c), eVar.U) : eVar.U;
        if (e10 != null && !e10.isEmpty()) {
            for (String str : e10) {
                b.a(this.f3128b, str);
            }
        }
        this.f3135i = eVar.J;
        if (eVar.f3244d.size() > 0) {
            Bundle bundle2 = eVar.e().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i13 = 0; i13 < eVar.f3244d.size(); i13++) {
                bundle4.putBundle(Integer.toString(i13), z0.a(eVar.f3244d.get(i13)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.e().putBundle("android.car.EXTENSIONS", bundle2);
            this.f3133g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 23 && (obj = eVar.T) != null) {
            c.c(this.f3128b, obj);
        }
        if (i14 >= 24) {
            this.f3128b.setExtras(eVar.D);
            d.e(this.f3128b, eVar.f3259s);
            RemoteViews remoteViews = eVar.H;
            if (remoteViews != null) {
                d.c(this.f3128b, remoteViews);
            }
            RemoteViews remoteViews2 = eVar.I;
            if (remoteViews2 != null) {
                d.b(this.f3128b, remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.J;
            if (remoteViews3 != null) {
                d.d(this.f3128b, remoteViews3);
            }
        }
        if (i14 >= 26) {
            e.b(this.f3128b, eVar.L);
            e.e(this.f3128b, eVar.f3258r);
            e.f(this.f3128b, eVar.M);
            e.g(this.f3128b, eVar.N);
            e.d(this.f3128b, eVar.O);
            if (eVar.B) {
                e.c(this.f3128b, eVar.A);
            }
            if (!TextUtils.isEmpty(eVar.K)) {
                this.f3128b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i14 >= 28) {
            Iterator<o1> it2 = eVar.f3243c.iterator();
            while (it2.hasNext()) {
                f.a(this.f3128b, it2.next().h());
            }
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 29) {
            g.a(this.f3128b, eVar.Q);
            g.b(this.f3128b, w.d.a(null));
        }
        if (i15 >= 31 && (i10 = eVar.P) != 0) {
            h.b(this.f3128b, i10);
        }
        if (eVar.S) {
            if (this.f3129c.f3264x) {
                this.f3134h = 2;
            } else {
                this.f3134h = 1;
            }
            this.f3128b.setVibrate(null);
            this.f3128b.setSound(null);
            int i16 = notification.defaults & (-2) & (-3);
            notification.defaults = i16;
            this.f3128b.setDefaults(i16);
            if (i15 >= 26) {
                if (TextUtils.isEmpty(this.f3129c.f3263w)) {
                    a.g(this.f3128b, "silent");
                }
                e.d(this.f3128b, this.f3134h);
            }
        }
    }

    private void b(w.a aVar) {
        int i10 = Build.VERSION.SDK_INT;
        IconCompat d10 = aVar.d();
        Notification.Action.Builder a10 = i10 >= 23 ? c.a(d10 != null ? d10.s() : null, aVar.h(), aVar.a()) : a.e(d10 != null ? d10.k() : 0, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : q1.b(aVar.e())) {
                a.c(a10, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            d.a(a10, aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i11 >= 28) {
            f.b(a10, aVar.f());
        }
        if (i11 >= 29) {
            g.c(a10, aVar.j());
        }
        if (i11 >= 31) {
            h.a(a10, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(a10, bundle);
        a.a(this.f3128b, a.d(a10));
    }

    private static List<String> e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        l0.b bVar = new l0.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List<String> g(List<o1> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (o1 o1Var : list) {
            arrayList.add(o1Var.g());
        }
        return arrayList;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults = notification.defaults & (-2) & (-3);
    }

    @Override // androidx.core.app.v
    public Notification.Builder a() {
        return this.f3128b;
    }

    public Notification c() {
        Bundle a10;
        RemoteViews f10;
        RemoteViews d10;
        w.i iVar = this.f3129c.f3256p;
        if (iVar != null) {
            iVar.b(this);
        }
        RemoteViews e10 = iVar != null ? iVar.e(this) : null;
        Notification d11 = d();
        if (e10 != null || (e10 = this.f3129c.H) != null) {
            d11.contentView = e10;
        }
        if (iVar != null && (d10 = iVar.d(this)) != null) {
            d11.bigContentView = d10;
        }
        if (iVar != null && (f10 = this.f3129c.f3256p.f(this)) != null) {
            d11.headsUpContentView = f10;
        }
        if (iVar != null && (a10 = w.a(d11)) != null) {
            iVar.a(a10);
        }
        return d11;
    }

    protected Notification d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            return this.f3128b.build();
        }
        if (i10 >= 24) {
            Notification build = this.f3128b.build();
            if (this.f3134h != 0) {
                if (a.f(build) != null && (build.flags & RecognitionOptions.UPC_A) != 0 && this.f3134h == 2) {
                    h(build);
                }
                if (a.f(build) != null && (build.flags & RecognitionOptions.UPC_A) == 0 && this.f3134h == 1) {
                    h(build);
                }
            }
            return build;
        }
        this.f3128b.setExtras(this.f3133g);
        Notification build2 = this.f3128b.build();
        RemoteViews remoteViews = this.f3130d;
        if (remoteViews != null) {
            build2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f3131e;
        if (remoteViews2 != null) {
            build2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f3135i;
        if (remoteViews3 != null) {
            build2.headsUpContentView = remoteViews3;
        }
        if (this.f3134h != 0) {
            if (a.f(build2) != null && (build2.flags & RecognitionOptions.UPC_A) != 0 && this.f3134h == 2) {
                h(build2);
            }
            if (a.f(build2) != null && (build2.flags & RecognitionOptions.UPC_A) == 0 && this.f3134h == 1) {
                h(build2);
            }
        }
        return build2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context f() {
        return this.f3127a;
    }
}
