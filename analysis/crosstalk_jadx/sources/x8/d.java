package x8;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.Spanned;
import androidx.core.app.o1;
import androidx.core.app.q1;
import androidx.core.app.w;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f9.e;
import g9.f;
import g9.g;
import g9.k;
import g9.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import k9.o;
import me.carda.awesome_notifications.core.enumerators.h;
import me.carda.awesome_notifications.core.enumerators.i;
import me.carda.awesome_notifications.core.enumerators.j;
import me.carda.awesome_notifications.core.enumerators.m;
import me.carda.awesome_notifications.core.enumerators.n;
import me.carda.awesome_notifications.core.managers.StatusBarManager;
/* loaded from: classes.dex */
public class d {

    /* renamed from: d  reason: collision with root package name */
    public static String f16417d = "NotificationBuilder";

    /* renamed from: e  reason: collision with root package name */
    private static String f16418e;

    /* renamed from: f  reason: collision with root package name */
    private static MediaSessionCompat f16419f;

    /* renamed from: g  reason: collision with root package name */
    public static final ConcurrentHashMap<String, List<k>> f16420g = new ConcurrentHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private final k9.b f16421a;

    /* renamed from: b  reason: collision with root package name */
    private final o f16422b;

    /* renamed from: c  reason: collision with root package name */
    private final f9.o f16423c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends MediaSessionCompat.b {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Context f16424f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Intent f16425g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ l f16426h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ f f16427i;

        a(Context context, Intent intent, l lVar, f fVar) {
            this.f16424f = context;
            this.f16425g = intent;
            this.f16426h = lVar;
            this.f16427i = fVar;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void e(String str, Bundle bundle) {
            String str2;
            Class cls;
            super.e(str, bundle);
            boolean z9 = bundle.getBoolean("enabled");
            boolean z10 = bundle.getBoolean("autoDismissible");
            boolean z11 = bundle.getBoolean("isAuthenticationRequired");
            boolean z12 = bundle.getBoolean("showInCompactView");
            me.carda.awesome_notifications.core.enumerators.a i10 = me.carda.awesome_notifications.core.enumerators.a.i(bundle.getString("actionType"));
            d dVar = d.this;
            Context context = this.f16424f;
            Intent intent = this.f16425g;
            String str3 = "ACTION_NOTIFICATION_" + str;
            l lVar = this.f16426h;
            f fVar = this.f16427i;
            me.carda.awesome_notifications.core.enumerators.a aVar = me.carda.awesome_notifications.core.enumerators.a.Default;
            if (i10 == aVar) {
                str2 = "showInCompactView";
                cls = d.this.l(this.f16424f);
            } else {
                str2 = "showInCompactView";
                cls = t8.a.f15587i;
            }
            Intent c10 = dVar.c(context, intent, str3, lVar, fVar, i10, cls);
            if (i10 == aVar) {
                c10.addFlags(268435456);
            }
            c10.putExtra("autoDismissible", z10);
            c10.putExtra("isAuthenticationRequired", z11);
            c10.putExtra(str2, z12);
            c10.putExtra("enabled", z9);
            c10.putExtra("key", str);
            c10.putExtra("actionType", i10 == null ? aVar.g() : i10.g());
            if (i10 == null || !z9) {
                return;
            }
            if (i10 == aVar) {
                this.f16424f.startActivity(c10);
            } else {
                this.f16424f.sendBroadcast(c10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16429a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f16430b;

        static {
            int[] iArr = new int[h.values().length];
            f16430b = iArr;
            try {
                iArr[h.Alarm.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16430b[h.Call.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[j.values().length];
            f16429a = iArr2;
            try {
                iArr2[j.Inbox.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16429a[j.BigText.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16429a[j.BigPicture.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16429a[j.ProgressBar.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16429a[j.MediaPlayer.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16429a[j.Default.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f16429a[j.Messaging.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f16429a[j.MessagingGroup.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    d(o oVar, k9.b bVar, f9.o oVar2) {
        this.f16422b = oVar;
        this.f16421a = bVar;
        this.f16423c = oVar2;
    }

    private void A(l lVar, w.e eVar) {
        Integer num = lVar.f9105k.F;
        if (num == null || num.intValue() < 0 || !lVar.f9105k.f9076p.booleanValue()) {
            return;
        }
        eVar.O(System.currentTimeMillis() - (lVar.f9105k.F.intValue() * 1000));
        eVar.L(true);
    }

    private void B(Context context, f fVar) {
        if (fVar.F.booleanValue()) {
            f(context);
        }
    }

    private void C(Context context, l lVar) {
        String m10;
        g9.j jVar;
        List<g9.c> list;
        String b10 = f9.k.a().b(context);
        Resources k10 = k(context, b10);
        g gVar = lVar.f9105k;
        if (gVar != null) {
            String str = gVar.P;
            if (str != null) {
                try {
                    String string = k10.getString(context.getResources().getIdentifier(str, "string", context.getPackageName()));
                    if (!o.c().e(string).booleanValue()) {
                        String replaceAll = string.replaceAll("(?<!\\\\\\\\)%@", "%s");
                        List<String> list2 = lVar.f9105k.R;
                        if (list2 != null) {
                            Iterator<String> it = list2.iterator();
                            while (it.hasNext()) {
                                replaceAll = String.format(replaceAll, it.next());
                            }
                        }
                        lVar.f9105k.f9073m = replaceAll;
                    }
                } catch (Exception e10) {
                    b9.b.e().i(f16417d, "INVALID_ARGUMENTS", "The key or args requested are invalid for title translation", "arguments.invalid", e10);
                }
            }
            String str2 = lVar.f9105k.Q;
            if (str2 != null) {
                try {
                    String string2 = k10.getString(context.getResources().getIdentifier(str2, "string", context.getPackageName()));
                    if (!o.c().e(string2).booleanValue()) {
                        String replaceAll2 = string2.replaceAll("(?<!\\\\\\\\)%@", "%s");
                        List<String> list3 = lVar.f9105k.S;
                        if (list3 != null) {
                            Iterator<String> it2 = list3.iterator();
                            while (it2.hasNext()) {
                                replaceAll2 = String.format(replaceAll2, it2.next());
                            }
                        }
                        lVar.f9105k.f9074n = replaceAll2;
                    }
                } catch (Exception e11) {
                    b9.b.e().i(f16417d, "INVALID_ARGUMENTS", "The key or args requested are invalid for body translation", "arguments.invalid", e11);
                }
            }
        }
        Map<String, g9.j> map = lVar.f9108n;
        if (map == null || map.isEmpty() || (m10 = m(lVar.f9108n, b10)) == null || (jVar = lVar.f9108n.get(m10)) == null) {
            return;
        }
        if (!o.c().e(jVar.f9092i).booleanValue()) {
            lVar.f9105k.f9073m = jVar.f9092i;
        }
        if (!o.c().e(jVar.f9093j).booleanValue()) {
            lVar.f9105k.f9074n = jVar.f9093j;
        }
        if (!o.c().e(jVar.f9094k).booleanValue()) {
            lVar.f9105k.f9075o = jVar.f9094k;
        }
        if (!o.c().e(jVar.f9095l).booleanValue()) {
            lVar.f9105k.f9083w = jVar.f9095l;
        }
        if (!o.c().e(jVar.f9096m).booleanValue()) {
            lVar.f9105k.f9085y = jVar.f9096m;
        }
        if (jVar.f9097n == null || (list = lVar.f9107m) == null) {
            return;
        }
        for (g9.c cVar : list) {
            if (jVar.f9097n.containsKey(cVar.f9022i)) {
                cVar.f9024k = jVar.f9097n.get(cVar.f9022i);
            }
        }
    }

    private void D(Context context, PendingIntent pendingIntent, l lVar, w.e eVar) {
        if (k9.c.a().b(lVar.f9105k.A)) {
            eVar.q(pendingIntent, true);
        }
    }

    private void E(l lVar, f fVar) {
        g gVar = lVar.f9105k;
        gVar.f9079s = i(gVar, fVar);
    }

    private void F(Context context, l lVar, f fVar, w.e eVar) {
        g gVar = lVar.f9105k;
        j jVar = gVar.Y;
        if (jVar == j.Messaging || jVar == j.MessagingGroup) {
            return;
        }
        String i10 = i(gVar, fVar);
        if (this.f16422b.e(i10).booleanValue()) {
            return;
        }
        eVar.r(i10);
        if (lVar.f9103i) {
            eVar.t(true);
        }
        String num = lVar.f9105k.f9071k.toString();
        String l10 = Long.toString(fVar.f9062y == me.carda.awesome_notifications.core.enumerators.f.Asc ? System.currentTimeMillis() : Long.MAX_VALUE - System.currentTimeMillis());
        eVar.F(l10 + num);
        eVar.s(fVar.f9063z.ordinal());
    }

    private void G(f fVar, w.e eVar) {
        eVar.A(i.m(fVar.f9051n));
    }

    private Boolean H(Context context, g gVar, w.e eVar) {
        w.g gVar2 = new w.g();
        if (this.f16422b.e(gVar.f9074n).booleanValue()) {
            return Boolean.FALSE;
        }
        ArrayList<String> arrayList = new ArrayList(Arrays.asList(gVar.f9074n.split("\\r?\\n")));
        if (k9.k.a(arrayList)) {
            return Boolean.FALSE;
        }
        gVar2.j(this.f16422b.e(gVar.f9075o).booleanValue() ? "+ " + arrayList.size() + " more" : k9.h.b(gVar.f9074n));
        if (!this.f16422b.e(gVar.f9073m).booleanValue()) {
            gVar2.i(k9.h.b(gVar.f9073m));
        }
        String str = gVar.f9075o;
        if (str != null) {
            gVar2.j(k9.h.b(str));
        }
        for (String str2 : arrayList) {
            gVar2.h(k9.h.b(str2));
        }
        eVar.H(gVar2);
        return Boolean.TRUE;
    }

    private void I(Context context, l lVar, w.e eVar) {
        Bitmap h10;
        g gVar = lVar.f9105k;
        if (gVar.Y == j.BigPicture) {
            return;
        }
        String str = gVar.f9083w;
        if (this.f16422b.e(str).booleanValue() || (h10 = this.f16421a.h(context, str, lVar.f9105k.T.booleanValue())) == null) {
            return;
        }
        eVar.u(h10);
    }

    private void J(Context context, Intent intent, l lVar, f fVar, w.e eVar) {
        try {
            switch (b.f16429a[lVar.f9105k.Y.ordinal()]) {
                case 1:
                    H(context, lVar.f9105k, eVar).booleanValue();
                    return;
                case 2:
                    v(context, lVar.f9105k, eVar).booleanValue();
                    return;
                case 3:
                    u(context, lVar, eVar).booleanValue();
                    return;
                case 4:
                    T(lVar, eVar);
                    return;
                case 5:
                    N(context, lVar, eVar, intent, fVar).booleanValue();
                    return;
                case 6:
                default:
                    return;
                case 7:
                    P(context, false, lVar.f9105k, fVar, eVar).booleanValue();
                    return;
                case 8:
                    P(context, true, lVar.f9105k, fVar, eVar).booleanValue();
                    return;
            }
        } catch (Exception e10) {
            e9.a.b(f16417d, e10.getMessage());
        }
    }

    private void K(Context context, l lVar, f fVar, w.e eVar) {
        eVar.j((lVar.f9105k.H == null ? j(lVar, fVar) : h(lVar, fVar, eVar)).intValue());
    }

    private void L(f fVar, w.e eVar) {
        if (k9.c.a().b(fVar.f9057t)) {
            eVar.v(k9.i.b(fVar.f9058u, -1).intValue(), k9.i.b(fVar.f9059v, 300).intValue(), k9.i.b(fVar.f9060w, 700).intValue());
        }
    }

    private void M(l lVar, f fVar, w.e eVar) {
        boolean c10;
        boolean b10 = k9.c.a().b(lVar.f9105k.f9084x);
        boolean b11 = k9.c.a().b(fVar.D);
        if (b10) {
            c10 = true;
        } else if (!b11) {
            return;
        } else {
            c10 = k9.c.a().c(lVar.f9105k.f9084x, Boolean.TRUE);
        }
        eVar.y(c10);
    }

    private Boolean N(Context context, l lVar, w.e eVar, Intent intent, f fVar) {
        List<String> list;
        g gVar = lVar.f9105k;
        if (gVar == null) {
            return Boolean.FALSE;
        }
        List list2 = lVar.f9107m;
        if (list2 == null) {
            list2 = new ArrayList();
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Boolean bool = ((g9.c) list2.get(i10)).f9030q;
            if (bool != null && bool.booleanValue()) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        if (!StatusBarManager.k(context).n(gVar.f9079s) && (list = StatusBarManager.k(context).f11831g.get(gVar.f9079s)) != null && list.size() > 0) {
            gVar.f9071k = Integer.valueOf(Integer.parseInt(list.get(0)));
        }
        int[] f02 = f0(arrayList);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            if (f16419f == null) {
                throw b9.b.e().c(f16417d, "INITIALIZATION_EXCEPTION", "There is no valid media session available", "insufficientRequirements");
            }
            MediaMetadataCompat.b bVar = new MediaMetadataCompat.b();
            String str = gVar.f9073m;
            if (str != null) {
                bVar.c("android.media.metadata.TITLE", str);
            }
            String str2 = gVar.f9074n;
            if (str2 != null) {
                bVar.c("android.media.metadata.ARTIST", str2);
            }
            Integer num = gVar.M;
            if (num != null) {
                bVar.b("android.media.metadata.DURATION", num.intValue() * 1000);
            }
            f16419f.f(bVar.a());
            if (gVar.I == null) {
                gVar.I = Float.valueOf(0.0f);
            }
            if (gVar.O == null) {
                gVar.O = m.playing;
            }
            if (gVar.N == null) {
                gVar.N = Float.valueOf(0.0f);
            }
            if (gVar.M == null) {
                gVar.M = 0;
            }
            PlaybackStateCompat.d c10 = new PlaybackStateCompat.d().c(gVar.O.rawValue, gVar.I.floatValue() * gVar.M.intValue() * 10.0f, gVar.N.floatValue(), SystemClock.elapsedRealtime());
            if (i11 >= 30) {
                for (int i12 = 0; i12 < list2.size(); i12++) {
                    g9.c cVar = (g9.c) list2.get(i12);
                    PlaybackStateCompat.CustomAction.b bVar2 = new PlaybackStateCompat.CustomAction.b(cVar.f9022i, cVar.f9024k, !this.f16422b.e(cVar.f9023j).booleanValue() ? this.f16421a.j(context, cVar.f9023j) : 0);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("enabled", cVar.f9026m.booleanValue());
                    bundle.putBoolean("autoDismissible", cVar.f9029p.booleanValue());
                    bundle.putBoolean("showInCompactView", cVar.f9030q.booleanValue());
                    bundle.putString("actionType", cVar.f9032s.g());
                    bVar2.b(bundle);
                    c10.a(bVar2.a());
                }
                f16419f.d(new a(context, intent, lVar, fVar));
            }
            f16419f.g(c10.b());
        }
        eVar.H(new androidx.media.app.c().h(f16419f.b()).i(f02).j(true));
        if (!this.f16422b.e(gVar.f9075o).booleanValue()) {
            eVar.I(gVar.f9075o);
        }
        Float f10 = gVar.I;
        if (f10 != null && k9.i.d(Integer.valueOf(f10.intValue()), 0, 100).booleanValue()) {
            eVar.B(100, Math.max(0, Math.min(100, k9.i.b(gVar.I, 0).intValue())), gVar.I == null);
        }
        eVar.D(false);
        return Boolean.TRUE;
    }

    private Boolean P(Context context, boolean z9, g gVar, f fVar, w.e eVar) {
        Bitmap h10;
        String str = gVar.f9073m;
        String str2 = gVar.f9075o;
        if (o.c().e(str).booleanValue()) {
            return Boolean.FALSE;
        }
        String i10 = i(gVar, fVar);
        StringBuilder sb = new StringBuilder();
        sb.append(i10);
        sb.append(z9 ? ".Gr" : "");
        String sb2 = sb.toString();
        int intValue = gVar.f9071k.intValue();
        List<String> list = StatusBarManager.k(context).f11831g.get(i10);
        if (list == null || list.isEmpty()) {
            f16420g.remove(sb2);
        } else {
            intValue = Integer.parseInt(list.get(0));
        }
        k kVar = new k(str, str2, gVar.f9074n, gVar.f9083w);
        List<k> list2 = gVar.f9077q;
        if (k9.k.a(list2) && (list2 = f16420g.get(sb2)) == null) {
            list2 = new ArrayList<>();
        }
        list2.add(kVar);
        f16420g.put(sb2, list2);
        gVar.f9071k = Integer.valueOf(intValue);
        gVar.f9077q = list2;
        w.h hVar = new w.h(str);
        for (k kVar2 : gVar.f9077q) {
            if (Build.VERSION.SDK_INT >= 28) {
                o1.b f10 = new o1.b().f(str);
                String str3 = kVar2.f9101l;
                if (str3 == null) {
                    str3 = gVar.f9083w;
                }
                if (!this.f16422b.e(str3).booleanValue() && (h10 = this.f16421a.h(context, str3, gVar.T.booleanValue())) != null) {
                    f10.c(IconCompat.e(h10));
                }
                hVar.i(kVar2.f9100k, kVar2.f9102m.longValue(), f10.a());
            } else {
                hVar.j(kVar2.f9100k, kVar2.f9102m.longValue(), kVar2.f9098i);
            }
        }
        if (Build.VERSION.SDK_INT >= 28 && gVar.Y == j.MessagingGroup) {
            hVar.p(str2);
            hVar.q(z9);
        }
        eVar.H(hVar);
        return Boolean.TRUE;
    }

    private void Q(l lVar) {
        Integer num = lVar.f9105k.f9071k;
        if (num == null || num.intValue() < 0) {
            lVar.f9105k.f9071k = Integer.valueOf(k9.i.c());
        }
    }

    private void R(l lVar, PendingIntent pendingIntent, PendingIntent pendingIntent2, w.e eVar) {
        eVar.l(pendingIntent);
        if (lVar.f9103i) {
            return;
        }
        eVar.o(pendingIntent2);
    }

    private void S(l lVar, f fVar, w.e eVar) {
        eVar.z(k9.c.a().b(Boolean.valueOf(lVar.f9105k.Y == j.ProgressBar || fVar.E.booleanValue())));
    }

    private void T(l lVar, w.e eVar) {
        eVar.B(100, Math.max(0, Math.min(100, k9.i.b(lVar.f9105k.I, 0).intValue())), lVar.f9105k.I == null);
    }

    private void U(l lVar, w.e eVar) {
        if (this.f16422b.e(lVar.f9104j).booleanValue() || lVar.f9105k.Y != j.Default) {
            return;
        }
        eVar.C(new CharSequence[]{lVar.f9104j});
    }

    private void V(l lVar, w.e eVar) {
        eVar.D(k9.c.a().c(lVar.f9105k.f9076p, Boolean.TRUE));
    }

    private void W(Context context, l lVar, f fVar, w.e eVar) {
        int j10;
        if (!this.f16422b.e(lVar.f9105k.f9082v).booleanValue()) {
            j10 = this.f16421a.j(context, lVar.f9105k.f9082v);
        } else if (this.f16422b.e(fVar.B).booleanValue()) {
            String d10 = f9.g.f(context).d(context);
            if (this.f16422b.e(d10).booleanValue()) {
                Integer num = fVar.A;
                if (num == null) {
                    try {
                        int identifier = context.getResources().getIdentifier("ic_launcher", "mipmap", t8.a.K(context));
                        if (identifier > 0) {
                            eVar.E(identifier);
                            return;
                        }
                        return;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return;
                    }
                }
                j10 = num.intValue();
            } else {
                j10 = this.f16421a.j(context, d10);
                if (j10 <= 0) {
                    return;
                }
            }
        } else {
            j10 = this.f16421a.j(context, fVar.B);
        }
        eVar.E(j10);
    }

    private void X(Context context, l lVar, f fVar, w.e eVar) {
        Uri uri;
        if (!lVar.f9105k.f9069i && lVar.f9104j == null && k9.c.a().b(fVar.f9052o)) {
            uri = e.h().m(context, fVar.f9054q, this.f16422b.e(lVar.f9105k.f9080t).booleanValue() ? fVar.f9053p : lVar.f9105k.f9080t);
        } else {
            uri = null;
        }
        eVar.G(uri);
    }

    private void Y(l lVar, w.e eVar) {
        String str = lVar.f9105k.f9075o;
        if (str == null) {
            return;
        }
        eVar.I(k9.h.b(str));
    }

    private void Z(l lVar, w.e eVar) {
        eVar.J(this.f16422b.d(this.f16422b.d(this.f16422b.d(this.f16422b.d(lVar.f9105k.L, ""), lVar.f9105k.f9075o), lVar.f9105k.f9074n), lVar.f9105k.f9073m));
    }

    private void a0(l lVar, w.e eVar) {
        Integer num = lVar.f9105k.K;
        if (num != null && num.intValue() >= 1) {
            eVar.K(lVar.f9105k.K.intValue() * 1000);
        }
    }

    private void b0(l lVar, w.e eVar) {
        String str = lVar.f9105k.f9073m;
        if (str == null) {
            return;
        }
        eVar.n(k9.h.b(str));
    }

    private void c0(f fVar, w.e eVar) {
        if (!k9.c.a().b(fVar.f9055r)) {
            eVar.M(new long[]{0});
            return;
        }
        long[] jArr = fVar.f9056s;
        if (jArr == null || jArr.length <= 0) {
            return;
        }
        eVar.M(jArr);
    }

    private void d0(Context context, l lVar, f fVar, w.e eVar) {
        n nVar = lVar.f9105k.W;
        if (nVar == null) {
            nVar = fVar.G;
        }
        eVar.N(n.k(nVar));
    }

    private void e0(Context context, l lVar) {
        if (lVar.f9105k.f9086z.booleanValue()) {
            k0(context);
        }
    }

    private int[] f0(ArrayList<Integer> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return new int[0];
        }
        int[] iArr = new int[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            iArr[i10] = arrayList.get(i10).intValue();
        }
        return iArr;
    }

    private Class g0(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            b9.b.e().h(f16417d, "CLASS_NOT_FOUND", "Was not possible to resolve the class named '" + str + "'", "class.notFound." + str);
            return null;
        }
    }

    private Integer h(l lVar, f fVar, w.e eVar) {
        Integer b10 = k9.i.b(lVar.f9105k.H, null);
        if (b10 != null) {
            eVar.k(true);
            return b10;
        }
        return j(lVar, fVar);
    }

    private Integer j(l lVar, f fVar) {
        return k9.i.b(k9.i.b(lVar.f9105k.G, fVar.C), -16777216);
    }

    private void j0(l lVar, f fVar, Bundle bundle) {
        String i10 = i(lVar.f9105k, fVar);
        bundle.putInt("id", lVar.f9105k.f9071k.intValue());
        bundle.putString("channelKey", this.f16422b.a(lVar.f9105k.f9072l));
        bundle.putString("groupKey", this.f16422b.a(i10));
        bundle.putBoolean("autoDismissible", lVar.f9105k.C.booleanValue());
        bundle.putBoolean("isAuthenticationRequired", false);
        me.carda.awesome_notifications.core.enumerators.a aVar = lVar.f9105k.V;
        if (aVar == null) {
            aVar = me.carda.awesome_notifications.core.enumerators.a.Default;
        }
        bundle.putString("actionType", aVar.toString());
        if (k9.k.a(lVar.f9105k.f9077q)) {
            return;
        }
        Map<String, Object> P = lVar.f9105k.P();
        List list = P.get("messages") instanceof List ? (List) P.get("messages") : null;
        if (list != null) {
            bundle.putSerializable("messages", (Serializable) list);
        }
    }

    private Resources k(Context context, String str) {
        String[] split = str.split("-");
        String lowerCase = split[0].toLowerCase();
        String upperCase = split.length > 1 ? split[1].toUpperCase() : "";
        Locale locale = upperCase.isEmpty() ? new Locale(lowerCase) : new Locale(lowerCase, upperCase);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration).getResources();
    }

    private String m(Map<String, g9.j> map, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (map.containsKey(lowerCase)) {
            return lowerCase;
        }
        String replace = lowerCase.replace("-", "_");
        TreeSet<String> treeSet = new TreeSet(new x8.a());
        treeSet.addAll(map.keySet());
        String str2 = null;
        String str3 = null;
        String str4 = null;
        for (String str5 : treeSet) {
            String replace2 = str5.toLowerCase(Locale.ROOT).replace("-", "_");
            if (replace2.equals(replace)) {
                str2 = str5;
            } else {
                if (replace2.startsWith(replace + "_")) {
                    str3 = str5;
                } else {
                    if (replace.startsWith(replace2 + "_")) {
                        str4 = str5;
                    }
                }
            }
        }
        if (o.c().e(str2).booleanValue()) {
            if (o.c().e(str3).booleanValue()) {
                if (o.c().e(str4).booleanValue()) {
                    return null;
                }
                return str4;
            }
            return str3;
        }
        return str2;
    }

    public static d n() {
        return new d(o.c(), k9.b.k(), f9.o.e());
    }

    private w.e o(Context context, Intent intent, f fVar, l lVar) {
        w.e eVar = new w.e(context, lVar.f9105k.f9072l);
        z(context, fVar, eVar);
        Q(lVar);
        C(context, lVar);
        b0(lVar, eVar);
        w(lVar, eVar);
        Y(lVar, eVar);
        E(lVar, fVar);
        W(context, lVar, fVar, eVar);
        U(lVar, eVar);
        F(context, lVar, fVar, eVar);
        d0(context, lVar, fVar, eVar);
        V(lVar, eVar);
        J(context, intent, lVar, fVar, eVar);
        s(lVar, eVar);
        Z(lVar, eVar);
        S(lVar, fVar, eVar);
        M(lVar, fVar, eVar);
        G(fVar, eVar);
        x(lVar, eVar);
        A(lVar, eVar);
        a0(lVar, eVar);
        X(context, lVar, fVar, eVar);
        c0(fVar, eVar);
        L(fVar, eVar);
        W(context, lVar, fVar, eVar);
        I(context, lVar, eVar);
        K(context, lVar, fVar, eVar);
        PendingIntent p10 = p(context, intent, lVar, fVar);
        PendingIntent q10 = q(context, intent, lVar, fVar);
        D(context, p10, lVar, eVar);
        R(lVar, p10, q10, eVar);
        d(context, intent, lVar, fVar, eVar);
        return eVar;
    }

    private PendingIntent p(Context context, Intent intent, l lVar, f fVar) {
        me.carda.awesome_notifications.core.enumerators.a aVar = lVar.f9105k.V;
        me.carda.awesome_notifications.core.enumerators.a aVar2 = me.carda.awesome_notifications.core.enumerators.a.Default;
        Intent c10 = c(context, intent, "SELECT_NOTIFICATION", lVar, fVar, aVar, aVar == aVar2 ? l(context) : t8.a.f15587i);
        if (aVar == aVar2) {
            c10.addFlags(67108864);
        }
        int intValue = lVar.f9105k.f9071k.intValue();
        if (aVar == aVar2) {
            return PendingIntent.getActivity(context, intValue, c10, Build.VERSION.SDK_INT < 23 ? 134217728 : 167772160);
        }
        return PendingIntent.getBroadcast(context, intValue, c10, Build.VERSION.SDK_INT < 23 ? 134217728 : 167772160);
    }

    private PendingIntent q(Context context, Intent intent, l lVar, f fVar) {
        return PendingIntent.getBroadcast(context, lVar.f9105k.f9071k.intValue(), c(context, intent, "DISMISSED_NOTIFICATION", lVar, fVar, lVar.f9105k.V, t8.a.f15588j), Build.VERSION.SDK_INT >= 23 ? 167772160 : 134217728);
    }

    private void s(l lVar, w.e eVar) {
        eVar.g(k9.c.a().c(lVar.f9105k.C, Boolean.TRUE));
    }

    private void t(Context context, l lVar, f fVar, w.e eVar) {
        if (lVar.f9105k.J != null) {
            f9.b.c().i(context, lVar.f9105k.J.intValue());
        } else if (lVar.f9103i || !k9.c.a().b(fVar.f9049l)) {
        } else {
            f9.b.c().d(context);
            eVar.x(1);
        }
    }

    private Boolean u(Context context, l lVar, w.e eVar) {
        Bitmap h10;
        g gVar = lVar.f9105k;
        String str = gVar.f9085y;
        String str2 = gVar.f9083w;
        Bitmap h11 = !this.f16422b.e(str).booleanValue() ? this.f16421a.h(context, str, gVar.U.booleanValue()) : null;
        boolean z9 = true;
        if (gVar.B.booleanValue()) {
            if (h11 == null) {
                if (!this.f16422b.e(str2).booleanValue()) {
                    k9.b bVar = this.f16421a;
                    if (!gVar.T.booleanValue() && !gVar.U.booleanValue()) {
                        z9 = false;
                    }
                    h10 = bVar.h(context, str2, z9);
                }
                h10 = null;
            }
            h10 = h11;
        } else {
            if (!((this.f16422b.e(str2).booleanValue() || !str2.equals(str)) ? false : false)) {
                if (!this.f16422b.e(str2).booleanValue()) {
                    h10 = this.f16421a.h(context, str2, gVar.T.booleanValue());
                }
                h10 = null;
            }
            h10 = h11;
        }
        if (h10 != null) {
            eVar.u(h10);
        }
        if (h11 == null) {
            return Boolean.FALSE;
        }
        w.b bVar2 = new w.b();
        bVar2.i(h11);
        bVar2.h(gVar.B.booleanValue() ? null : h10);
        if (!this.f16422b.e(gVar.f9073m).booleanValue()) {
            bVar2.j(k9.h.b(gVar.f9073m));
        }
        if (!this.f16422b.e(gVar.f9074n).booleanValue()) {
            bVar2.k(k9.h.b(gVar.f9074n));
        }
        eVar.H(bVar2);
        return Boolean.TRUE;
    }

    private Boolean v(Context context, g gVar, w.e eVar) {
        w.c cVar = new w.c();
        if (this.f16422b.e(gVar.f9074n).booleanValue()) {
            return Boolean.FALSE;
        }
        cVar.h(k9.h.b(gVar.f9074n));
        if (!this.f16422b.e(gVar.f9075o).booleanValue()) {
            cVar.j(k9.h.b(gVar.f9075o));
        }
        if (!this.f16422b.e(gVar.f9073m).booleanValue()) {
            cVar.i(k9.h.b(gVar.f9073m));
        }
        eVar.H(cVar);
        return Boolean.TRUE;
    }

    private void w(l lVar, w.e eVar) {
        String str = lVar.f9105k.f9074n;
        if (str == null) {
            return;
        }
        eVar.m(k9.h.b(str));
    }

    private void x(l lVar, w.e eVar) {
        h hVar = lVar.f9105k.f9068e0;
        if (hVar != null) {
            eVar.h(hVar.rawValue);
        }
    }

    private void y(Context context, l lVar, Notification notification) {
        int i10;
        h hVar = lVar.f9105k.f9068e0;
        if (hVar != null) {
            int i11 = b.f16430b[hVar.ordinal()];
            if (i11 == 1) {
                i10 = notification.flags | 4;
            } else if (i11 != 2) {
                return;
            } else {
                i10 = notification.flags | 4 | RecognitionOptions.ITF;
            }
            notification.flags = i10 | 32;
        }
    }

    private void z(Context context, f fVar, w.e eVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            eVar.i(e.h().d(context, fVar.f9046i).getId());
        }
    }

    public d O(MediaSessionCompat mediaSessionCompat) {
        f16419f = mediaSessionCompat;
        return this;
    }

    public h9.a a(Context context, Intent intent, me.carda.awesome_notifications.core.enumerators.k kVar) {
        h9.a c10;
        String action = intent.getAction();
        if (action == null) {
            return null;
        }
        boolean z9 = "SELECT_NOTIFICATION".equals(action) || "DISMISSED_NOTIFICATION".equals(action);
        boolean startsWith = action.startsWith("ACTION_NOTIFICATION");
        if (z9 || startsWith) {
            String stringExtra = intent.getStringExtra("notificationActionJson");
            if (!this.f16422b.e(stringExtra).booleanValue() && (c10 = new h9.a().c(stringExtra)) != null) {
                c10.f9644j0 = Boolean.valueOf(intent.getBooleanExtra("isAuthenticationRequired", false));
                return c10;
            }
            l c11 = new l().c(intent.getStringExtra("notificationJson"));
            if (c11 == null) {
                return null;
            }
            h9.a aVar = new h9.a(c11.f9105k, intent);
            aVar.g0(kVar);
            if (aVar.f9067d0 == null) {
                aVar.W(kVar);
            }
            aVar.C = Boolean.valueOf(intent.getBooleanExtra("autoDismissible", true));
            aVar.f9644j0 = Boolean.valueOf(intent.getBooleanExtra("isAuthenticationRequired", false));
            aVar.f9643i0 = aVar.C.booleanValue();
            aVar.V = (me.carda.awesome_notifications.core.enumerators.a) this.f16422b.b(me.carda.awesome_notifications.core.enumerators.a.class, intent.getStringExtra("actionType"));
            if (startsWith) {
                aVar.f9641g0 = intent.getStringExtra("key");
                Bundle j10 = q1.j(intent);
                aVar.f9642h0 = j10 != null ? j10.getCharSequence(aVar.f9641g0).toString() : "";
                if (!this.f16422b.e(aVar.f9642h0).booleanValue()) {
                    i0(context, c11, aVar, null);
                }
            }
            return aVar;
        }
        return null;
    }

    public Intent b(Context context, Intent intent, String str, h9.a aVar, Class<?> cls) {
        Intent intent2 = new Intent(context, cls);
        if (intent != null) {
            intent2.putExtras(intent.getExtras());
        }
        intent2.setAction(str);
        Bundle extras = intent2.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("notificationActionJson", aVar.O());
        extras.putBoolean("isAuthenticationRequired", aVar.f9644j0.booleanValue());
        intent2.putExtras(extras);
        return intent2;
    }

    public Intent c(Context context, Intent intent, String str, l lVar, f fVar, me.carda.awesome_notifications.core.enumerators.a aVar, Class cls) {
        Intent intent2 = new Intent(context, cls);
        if (intent != null) {
            intent2.putExtras(intent.getExtras());
        }
        intent2.setAction(str);
        if (aVar == me.carda.awesome_notifications.core.enumerators.a.Default) {
            intent2.addFlags(268435456);
        }
        Bundle extras = intent2.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("notificationJson", lVar.O());
        j0(lVar, fVar, extras);
        intent2.putExtras(extras);
        return intent2;
    }

    @SuppressLint({"WrongConstant"})
    public void d(Context context, Intent intent, l lVar, f fVar, w.e eVar) {
        String str;
        StringBuilder sb;
        String str2;
        Spanned a10;
        Boolean bool;
        Boolean bool2;
        w.e eVar2;
        w.a b10;
        PendingIntent broadcast;
        if (k9.k.a(lVar.f9107m)) {
            return;
        }
        Iterator<g9.c> it = lVar.f9107m.iterator();
        while (it.hasNext()) {
            g9.c next = it.next();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24 || !next.f9027n.booleanValue()) {
                String str3 = next.f9024k;
                if (str3 != null) {
                    me.carda.awesome_notifications.core.enumerators.a aVar = next.f9032s;
                    String str4 = "ACTION_NOTIFICATION_" + next.f9022i;
                    me.carda.awesome_notifications.core.enumerators.a aVar2 = next.f9032s;
                    me.carda.awesome_notifications.core.enumerators.a aVar3 = me.carda.awesome_notifications.core.enumerators.a.Default;
                    Iterator<g9.c> it2 = it;
                    Intent c10 = c(context, intent, str4, lVar, fVar, aVar2, aVar == aVar3 ? l(context) : t8.a.f15587i);
                    if (next.f9032s == aVar3) {
                        c10.addFlags(268435456);
                    }
                    c10.putExtra("autoDismissible", next.f9029p);
                    c10.putExtra("isAuthenticationRequired", next.f9028o);
                    c10.putExtra("showInCompactView", next.f9030q);
                    c10.putExtra("enabled", next.f9026m);
                    c10.putExtra("key", next.f9022i);
                    me.carda.awesome_notifications.core.enumerators.a aVar4 = next.f9032s;
                    c10.putExtra("actionType", aVar4 != null ? aVar4.toString() : aVar3.toString());
                    PendingIntent pendingIntent = null;
                    if (next.f9026m.booleanValue()) {
                        int intValue = lVar.f9105k.f9071k.intValue();
                        if (aVar == aVar3) {
                            broadcast = PendingIntent.getActivity(context, intValue, c10, i10 < 31 ? 134217728 : 167772160);
                        } else {
                            broadcast = PendingIntent.getBroadcast(context, intValue, c10, i10 < 31 ? 134217728 : 167772160);
                        }
                        pendingIntent = broadcast;
                    }
                    boolean z9 = false;
                    int j10 = !this.f16422b.e(next.f9023j).booleanValue() ? this.f16421a.j(context, next.f9023j) : 0;
                    if (next.f9031r.booleanValue()) {
                        sb = new StringBuilder();
                        str2 = "<font color=\"16711680\">";
                    } else if (next.f9025l != null) {
                        sb = new StringBuilder();
                        sb.append("<font color=\"");
                        sb.append(next.f9025l.toString());
                        str2 = "\">";
                    } else {
                        str = str3;
                        a10 = androidx.core.text.e.a(str, 0);
                        bool = next.f9028o;
                        if (bool != null && bool.booleanValue()) {
                            z9 = true;
                        }
                        bool2 = next.f9027n;
                        if (bool2 == null && bool2.booleanValue()) {
                            b10 = new w.a.C0028a(j10, a10, pendingIntent).d(z9).a(new q1.d(next.f9022i).b(str3).a()).b();
                            eVar2 = eVar;
                        } else {
                            eVar2 = eVar;
                            b10 = new w.a.C0028a(j10, a10, pendingIntent).d(z9).b();
                        }
                        eVar2.b(b10);
                        it = it2;
                    }
                    sb.append(str2);
                    sb.append(str3);
                    sb.append("</font>");
                    str = sb.toString();
                    a10 = androidx.core.text.e.a(str, 0);
                    bool = next.f9028o;
                    if (bool != null) {
                        z9 = true;
                    }
                    bool2 = next.f9027n;
                    if (bool2 == null) {
                    }
                    eVar2 = eVar;
                    b10 = new w.a.C0028a(j10, a10, pendingIntent).d(z9).b();
                    eVar2.b(b10);
                    it = it2;
                }
            }
        }
    }

    public Notification e(Context context, Intent intent, l lVar) {
        f g10 = e.h().g(context, lVar.f9105k.f9072l);
        if (g10 == null) {
            throw b9.b.e().c(f16417d, "INVALID_ARGUMENTS", "Channel '" + lVar.f9105k.f9072l + "' does not exist", "arguments.invalid.channel.notFound." + lVar.f9105k.f9072l);
        } else if (e.h().i(context, lVar.f9105k.f9072l)) {
            w.e o10 = o(context, intent, g10, lVar);
            Notification c10 = o10.c();
            if (c10.extras == null) {
                c10.extras = new Bundle();
            }
            j0(lVar, g10, c10.extras);
            e0(context, lVar);
            B(context, g10);
            y(context, lVar, c10);
            t(context, lVar, g10, o10);
            return c10;
        } else {
            throw b9.b.e().c(f16417d, "INSUFFICIENT_PERMISSIONS", "Channel '" + lVar.f9105k.f9072l + "' is disabled", "insufficientPermissions.channel.disabled." + lVar.f9105k.f9072l);
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [android.app.NotificationManager$Policy] */
    public void f(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 23) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (!f9.o.e().n(context) || this.f16423c.q(context, me.carda.awesome_notifications.core.enumerators.l.CriticalAlert)) {
                return;
            }
            notificationManager.setInterruptionFilter(2);
            if (i10 >= 28) {
                notificationManager.setNotificationPolicy(new Parcelable(32, 0, 0) { // from class: android.app.NotificationManager$Policy
                    static {
                        throw new NoClassDefFoundError();
                    }
                });
            }
        }
    }

    public String g(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i10 = applicationInfo.labelRes;
        return i10 == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(i10);
    }

    public d h0(Context context) {
        String K = t8.a.K(context);
        Intent intent = new Intent();
        intent.setPackage(K);
        intent.addCategory("android.intent.category.LAUNCHER");
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities.size() > 0) {
            f16418e = queryIntentActivities.get(0).activityInfo.name;
        }
        return this;
    }

    public String i(g gVar, f fVar) {
        return !this.f16422b.e(gVar.f9079s).booleanValue() ? gVar.f9079s : fVar.f9061x;
    }

    public void i0(Context context, l lVar, h9.a aVar, y8.c cVar) {
        if (this.f16422b.e(aVar.f9642h0).booleanValue() || Build.VERSION.SDK_INT < 24) {
            return;
        }
        aVar.f9643i0 = false;
        switch (b.f16429a[lVar.f9105k.Y.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                lVar.f9104j = aVar.f9642h0;
                j9.f.l(context, this, lVar.f9105k.f9066c0, lVar, cVar);
                return;
            default:
                return;
        }
    }

    public void k0(Context context) {
        String g10 = g(context);
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager.isInteractive()) {
            return;
        }
        powerManager.newWakeLock(268435466, g10 + ":" + f16417d + ":WakeupLock").acquire(3000L);
    }

    public Class l(Context context) {
        if (f16418e == null) {
            h0(context);
        }
        if (f16418e == null) {
            f16418e = t8.a.K(context) + ".MainActivity";
        }
        Class g02 = g0(f16418e);
        return g02 != null ? g02 : g0("MainActivity");
    }

    public boolean r(h9.a aVar) {
        return o.c().e(aVar.f9642h0).booleanValue() && aVar.f9643i0 && aVar.C.booleanValue();
    }
}
