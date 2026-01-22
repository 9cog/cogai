package g9;

import android.content.Context;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.carda.awesome_notifications.core.enumerators.n;
import me.carda.awesome_notifications.core.enumerators.o;
/* loaded from: classes.dex */
public class g extends a {
    public Boolean A;
    public Boolean B;
    public Boolean C;
    public Boolean D;
    public Boolean E;
    public Integer F;
    public Integer G;
    public Integer H;
    public Float I;
    public Integer J;
    public Integer K;
    public String L;
    public Integer M;
    public Float N;
    public me.carda.awesome_notifications.core.enumerators.m O;
    public String P;
    public String Q;
    public List<String> R;
    public List<String> S;
    public Boolean T;
    public Boolean U;
    public me.carda.awesome_notifications.core.enumerators.a V;
    public n W;
    public String X;
    public me.carda.awesome_notifications.core.enumerators.j Y;
    public o Z;

    /* renamed from: a0  reason: collision with root package name */
    public me.carda.awesome_notifications.core.enumerators.k f9064a0;

    /* renamed from: b0  reason: collision with root package name */
    public Calendar f9065b0;

    /* renamed from: c0  reason: collision with root package name */
    public me.carda.awesome_notifications.core.enumerators.k f9066c0;

    /* renamed from: d0  reason: collision with root package name */
    public Calendar f9067d0;

    /* renamed from: e0  reason: collision with root package name */
    public me.carda.awesome_notifications.core.enumerators.h f9068e0;

    /* renamed from: i  reason: collision with root package name */
    public boolean f9069i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f9070j = false;

    /* renamed from: k  reason: collision with root package name */
    public Integer f9071k;

    /* renamed from: l  reason: collision with root package name */
    public String f9072l;

    /* renamed from: m  reason: collision with root package name */
    public String f9073m;

    /* renamed from: n  reason: collision with root package name */
    public String f9074n;

    /* renamed from: o  reason: collision with root package name */
    public String f9075o;

    /* renamed from: p  reason: collision with root package name */
    public Boolean f9076p;

    /* renamed from: q  reason: collision with root package name */
    public List<k> f9077q;

    /* renamed from: r  reason: collision with root package name */
    public Map<String, String> f9078r;

    /* renamed from: s  reason: collision with root package name */
    public String f9079s;

    /* renamed from: t  reason: collision with root package name */
    public String f9080t;

    /* renamed from: u  reason: collision with root package name */
    public Boolean f9081u;

    /* renamed from: v  reason: collision with root package name */
    public String f9082v;

    /* renamed from: w  reason: collision with root package name */
    public String f9083w;

    /* renamed from: x  reason: collision with root package name */
    public Boolean f9084x;

    /* renamed from: y  reason: collision with root package name */
    public String f9085y;

    /* renamed from: z  reason: collision with root package name */
    public Boolean f9086z;

    public static List<k> T(List<Map> list) {
        ArrayList arrayList = new ArrayList();
        if (!k9.k.a(list)) {
            Iterator<Map> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new k().d(it.next()));
            }
        }
        return arrayList;
    }

    private void X(Context context) {
    }

    private void Y(Context context) {
        if (this.f9014f.e(this.f9082v).booleanValue()) {
            return;
        }
        if (k9.b.k().b(this.f9082v) == me.carda.awesome_notifications.core.enumerators.g.Resource && k9.b.k().l(context, this.f9082v).booleanValue()) {
            return;
        }
        b9.b e10 = b9.b.e();
        throw e10.c("NotificationContentModel", "INVALID_ARGUMENTS", "Small icon ('" + this.f9082v + "') must be a valid media native resource type.", "arguments.invalid.smallIcon");
    }

    private void Z(Context context) {
    }

    private void a0(Context context) {
        X(context);
        Z(context);
    }

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.a
    public Map<String, Object> P() {
        HashMap hashMap = new HashMap();
        G("id", hashMap, this.f9071k);
        G("randomId", hashMap, Boolean.valueOf(this.f9070j));
        G("title", hashMap, this.f9073m);
        G("body", hashMap, this.f9074n);
        G("summary", hashMap, this.f9075o);
        G("showWhen", hashMap, this.f9076p);
        G("wakeUpScreen", hashMap, this.f9086z);
        G("fullScreenIntent", hashMap, this.A);
        G("actionType", hashMap, this.V);
        G("locked", hashMap, this.f9084x);
        G("playSound", hashMap, this.f9081u);
        G("customSound", hashMap, this.f9080t);
        G("ticker", hashMap, this.L);
        J("payload", hashMap, this.f9078r);
        G("autoDismissible", hashMap, this.C);
        G("notificationLayout", hashMap, this.Y);
        G("createdSource", hashMap, this.Z);
        G("createdLifeCycle", hashMap, this.f9064a0);
        G("displayedLifeCycle", hashMap, this.f9066c0);
        H("displayedDate", hashMap, this.f9067d0);
        H("createdDate", hashMap, this.f9065b0);
        G("channelKey", hashMap, this.f9072l);
        G("category", hashMap, this.f9068e0);
        G("autoDismissible", hashMap, this.C);
        G("displayOnForeground", hashMap, this.D);
        G("displayOnBackground", hashMap, this.E);
        G("color", hashMap, this.G);
        G("backgroundColor", hashMap, this.H);
        G("icon", hashMap, this.f9082v);
        G("largeIcon", hashMap, this.f9083w);
        G("bigPicture", hashMap, this.f9085y);
        G("progress", hashMap, this.I);
        G("badge", hashMap, this.J);
        G("timeoutAfter", hashMap, this.K);
        G("groupKey", hashMap, this.f9079s);
        G("privacy", hashMap, this.W);
        G("chronometer", hashMap, this.F);
        G("privateMessage", hashMap, this.X);
        G("roundedLargeIcon", hashMap, this.T);
        G("roundedBigPicture", hashMap, this.U);
        G("duration", hashMap, this.M);
        G("playState", hashMap, this.O);
        G("playbackSpeed", hashMap, this.N);
        I("messages", hashMap, this.f9077q);
        return hashMap;
    }

    @Override // g9.a
    public void Q(Context context) {
        if (this.f9071k == null) {
            throw b9.b.e().c("NotificationContentModel", "MISSING_ARGUMENTS", "Notification id is required", "arguments.required.notificationContent.id");
        }
        Integer num = this.K;
        if (num != null && num.intValue() < 1) {
            this.K = null;
        }
        if (f9.e.h().g(context, this.f9072l) != null) {
            Y(context);
            me.carda.awesome_notifications.core.enumerators.j jVar = this.Y;
            if (jVar == null) {
                this.Y = me.carda.awesome_notifications.core.enumerators.j.Default;
                return;
            } else if (jVar == me.carda.awesome_notifications.core.enumerators.j.BigPicture) {
                a0(context);
                return;
            } else {
                return;
            }
        }
        throw b9.b.e().c("NotificationContentModel", "INVALID_ARGUMENTS", "Notification channel '" + this.f9072l + "' does not exist.", "arguments.invalid.notificationContent." + this.f9072l);
    }

    @Override // g9.a
    /* renamed from: R */
    public g c(String str) {
        return (g) super.M(str);
    }

    @Override // g9.a
    /* renamed from: S */
    public g d(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        U(map);
        this.f9071k = h(map, "id", Integer.class, 0);
        this.V = n(map, "actionType", me.carda.awesome_notifications.core.enumerators.a.class, me.carda.awesome_notifications.core.enumerators.a.Default);
        this.f9065b0 = k(map, "createdDate", Calendar.class, null);
        this.f9067d0 = k(map, "displayedDate", Calendar.class, null);
        this.f9064a0 = y(map, "createdLifeCycle", me.carda.awesome_notifications.core.enumerators.k.class, null);
        this.f9066c0 = y(map, "displayedLifeCycle", me.carda.awesome_notifications.core.enumerators.k.class, null);
        this.Z = A(map, "createdSource", o.class, o.Local);
        this.f9072l = j(map, "channelKey", String.class, "miscellaneous");
        this.G = h(map, "color", Integer.class, null);
        this.H = h(map, "backgroundColor", Integer.class, null);
        this.f9073m = j(map, "title", String.class, null);
        this.f9074n = j(map, "body", String.class, null);
        this.f9075o = j(map, "summary", String.class, null);
        Boolean bool = Boolean.TRUE;
        this.f9081u = e(map, "playSound", Boolean.class, bool);
        this.f9080t = j(map, "customSound", String.class, null);
        Boolean bool2 = Boolean.FALSE;
        this.f9086z = e(map, "wakeUpScreen", Boolean.class, bool2);
        this.A = e(map, "fullScreenIntent", Boolean.class, bool2);
        this.f9076p = e(map, "showWhen", Boolean.class, bool);
        this.f9084x = e(map, "locked", Boolean.class, bool2);
        this.D = e(map, "displayOnForeground", Boolean.class, bool);
        this.E = e(map, "displayOnBackground", Boolean.class, bool);
        this.B = e(map, "hideLargeIconOnExpand", Boolean.class, bool2);
        this.Y = x(map, "notificationLayout", me.carda.awesome_notifications.core.enumerators.j.class, me.carda.awesome_notifications.core.enumerators.j.Default);
        this.W = z(map, "privacy", n.class, n.Private);
        this.f9068e0 = v(map, "category", me.carda.awesome_notifications.core.enumerators.h.class, null);
        this.X = j(map, "privateMessage", String.class, null);
        this.f9082v = j(map, "icon", String.class, null);
        this.f9083w = j(map, "largeIcon", String.class, null);
        this.f9085y = j(map, "bigPicture", String.class, null);
        this.f9078r = E(map, "payload", null);
        this.C = e(map, "autoDismissible", Boolean.class, bool);
        this.I = f(map, "progress", Float.class, null);
        this.J = h(map, "badge", Integer.class, null);
        this.K = h(map, "timeoutAfter", Integer.class, null);
        this.f9079s = j(map, "groupKey", String.class, null);
        this.F = h(map, "chronometer", Integer.class, null);
        this.L = j(map, "ticker", String.class, null);
        this.T = e(map, "roundedLargeIcon", Boolean.class, bool2);
        this.U = e(map, "roundedBigPicture", Boolean.class, bool2);
        this.M = h(map, "duration", Integer.class, null);
        this.N = f(map, "playbackSpeed", Float.class, null);
        this.O = me.carda.awesome_notifications.core.enumerators.m.i(map.get("playState"));
        this.P = j(map, "titleLocKey", String.class, null);
        this.Q = j(map, "bodyLocKey", String.class, null);
        this.R = D(map, "titleLocArgs", null);
        this.S = D(map, "bodyLocArgs", null);
        this.f9077q = T(D(map, "messages", null));
        return this;
    }

    public void U(Map<String, Object> map) {
        if (map.containsKey("autoCancel")) {
            e9.a.d("AwesomeNotifications", "autoCancel is now deprecated. Please use autoDismissible instead.");
            this.C = e(map, "autoCancel", Boolean.class, Boolean.TRUE);
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null && value.equals("AppKilled")) {
                e9.a.d("AwesomeNotifications", "AppKilled is now deprecated. Please use Terminated instead.");
                map.put(entry.getKey(), me.carda.awesome_notifications.core.enumerators.k.Terminated);
            }
        }
    }

    public boolean V(me.carda.awesome_notifications.core.enumerators.k kVar, o oVar) {
        if (this.f9065b0 == null) {
            this.f9065b0 = k9.d.g().e();
            this.f9064a0 = kVar;
            this.Z = oVar;
            return true;
        }
        return false;
    }

    public boolean W(me.carda.awesome_notifications.core.enumerators.k kVar) {
        this.f9067d0 = k9.d.g().e();
        this.f9066c0 = kVar;
        return true;
    }
}
