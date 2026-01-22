package g9;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import me.carda.awesome_notifications.core.enumerators.n;
/* loaded from: classes.dex */
public class f extends a {
    public Integer A;
    public String B;
    public Long C;
    public Boolean D;
    public Boolean E;
    public Boolean F;
    public n G;

    /* renamed from: i  reason: collision with root package name */
    public String f9046i;

    /* renamed from: j  reason: collision with root package name */
    public String f9047j;

    /* renamed from: k  reason: collision with root package name */
    public String f9048k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f9049l;

    /* renamed from: m  reason: collision with root package name */
    public String f9050m;

    /* renamed from: n  reason: collision with root package name */
    public me.carda.awesome_notifications.core.enumerators.i f9051n;

    /* renamed from: o  reason: collision with root package name */
    public Boolean f9052o;

    /* renamed from: p  reason: collision with root package name */
    public String f9053p;

    /* renamed from: q  reason: collision with root package name */
    public me.carda.awesome_notifications.core.enumerators.b f9054q;

    /* renamed from: r  reason: collision with root package name */
    public Boolean f9055r;

    /* renamed from: s  reason: collision with root package name */
    public long[] f9056s;

    /* renamed from: t  reason: collision with root package name */
    public Boolean f9057t;

    /* renamed from: u  reason: collision with root package name */
    public Integer f9058u;

    /* renamed from: v  reason: collision with root package name */
    public Integer f9059v;

    /* renamed from: w  reason: collision with root package name */
    public Integer f9060w;

    /* renamed from: x  reason: collision with root package name */
    public String f9061x;

    /* renamed from: y  reason: collision with root package name */
    public me.carda.awesome_notifications.core.enumerators.f f9062y;

    /* renamed from: z  reason: collision with root package name */
    public me.carda.awesome_notifications.core.enumerators.e f9063z;

    @Override // g9.a
    public String O() {
        return N();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [long[], java.io.Serializable] */
    @Override // g9.a
    public Map<String, Object> P() {
        HashMap hashMap = new HashMap();
        G("iconResourceId", hashMap, this.A);
        G("icon", hashMap, this.B);
        G("defaultColor", hashMap, this.C);
        G("channelKey", hashMap, this.f9046i);
        G("channelName", hashMap, this.f9047j);
        G("channelDescription", hashMap, this.f9048k);
        G("channelShowBadge", hashMap, this.f9049l);
        G("channelGroupKey", hashMap, this.f9050m);
        G("playSound", hashMap, this.f9052o);
        G("soundSource", hashMap, this.f9053p);
        G("enableVibration", hashMap, this.f9055r);
        G("vibrationPattern", hashMap, this.f9056s);
        G("enableLights", hashMap, this.f9057t);
        G("ledColor", hashMap, this.f9058u);
        G("ledOnMs", hashMap, this.f9059v);
        G("ledOffMs", hashMap, this.f9060w);
        G("groupKey", hashMap, this.f9061x);
        G("groupSort", hashMap, this.f9062y);
        G("importance", hashMap, this.f9051n);
        G("groupAlertBehavior", hashMap, this.f9063z);
        G("defaultPrivacy", hashMap, this.G);
        G("defaultRingtoneType", hashMap, this.f9054q);
        G("locked", hashMap, this.D);
        G("onlyAlertOnce", hashMap, this.E);
        G("criticalAlerts", hashMap, this.F);
        return hashMap;
    }

    @Override // g9.a
    public void Q(Context context) {
        if (this.B != null && k9.b.k().b(this.B) != me.carda.awesome_notifications.core.enumerators.g.Resource) {
            throw b9.b.e().c("NotificationChannelModel", "INVALID_ARGUMENTS", "Icon is not a Resource media type", "arguments.invalid.notificationContent");
        }
        if (this.f9014f.e(this.f9046i).booleanValue()) {
            throw b9.b.e().c("NotificationChannelModel", "INVALID_ARGUMENTS", "Channel key cannot be null or empty", "arguments.invalid.channel.key");
        }
        if (this.f9014f.e(this.f9047j).booleanValue()) {
            throw b9.b.e().c("NotificationChannelModel", "INVALID_ARGUMENTS", "Channel name cannot be null or empty", "arguments.invalid.channel.name");
        }
        if (this.f9014f.e(this.f9048k).booleanValue()) {
            throw b9.b.e().c("NotificationChannelModel", "INVALID_ARGUMENTS", "Channel description cannot be null or empty", "arguments.invalid.channel.description");
        }
        if (this.f9052o == null) {
            throw b9.b.e().c("NotificationChannelModel", "INVALID_ARGUMENTS", "Play sound selector cannot be null or empty", "arguments.invalid.channel.playSound");
        }
        if (this.f9058u != null && (this.f9059v == null || this.f9060w == null)) {
            throw b9.b.e().c("NotificationChannelModel", "INVALID_ARGUMENTS", "Standard led on and off times cannot be null or empty", "arguments.invalid.channel.led");
        }
        if (k9.c.a().b(this.f9052o) && !this.f9014f.e(this.f9053p).booleanValue() && !k9.a.f().g(context, this.f9053p).booleanValue()) {
            throw b9.b.e().c("NotificationChannelModel", "INVALID_ARGUMENTS", "Audio media is not valid", "arguments.invalid.channel.sound");
        }
    }

    /* renamed from: R */
    public f clone() {
        f fVar = new f();
        fVar.A = this.A;
        fVar.C = this.C;
        fVar.f9046i = this.f9046i;
        fVar.f9047j = this.f9047j;
        fVar.f9048k = this.f9048k;
        fVar.f9049l = this.f9049l;
        fVar.f9051n = this.f9051n;
        fVar.f9052o = this.f9052o;
        fVar.f9053p = this.f9053p;
        fVar.f9055r = this.f9055r;
        fVar.f9056s = this.f9056s;
        fVar.f9057t = this.f9057t;
        fVar.f9058u = this.f9058u;
        fVar.f9059v = this.f9059v;
        fVar.f9060w = this.f9060w;
        fVar.f9061x = this.f9061x;
        fVar.D = this.D;
        fVar.E = this.E;
        fVar.G = this.G;
        fVar.f9054q = this.f9054q;
        fVar.f9062y = this.f9062y;
        fVar.f9063z = this.f9063z;
        fVar.F = this.F;
        return fVar;
    }

    @Override // g9.a
    /* renamed from: S */
    public f c(String str) {
        return (f) super.M(str);
    }

    @Override // g9.a
    /* renamed from: T */
    public f d(Map<String, Object> map) {
        this.A = h(map, "iconResourceId", Integer.class, null);
        this.B = j(map, "icon", String.class, null);
        this.C = i(map, "defaultColor", Long.class, 4278190080L);
        this.f9046i = j(map, "channelKey", String.class, "miscellaneous");
        this.f9047j = j(map, "channelName", String.class, "Notifications");
        this.f9048k = j(map, "channelDescription", String.class, "Notifications");
        Boolean bool = Boolean.FALSE;
        this.f9049l = e(map, "channelShowBadge", Boolean.class, bool);
        this.f9050m = j(map, "channelGroupKey", String.class, null);
        Boolean bool2 = Boolean.TRUE;
        this.f9052o = e(map, "playSound", Boolean.class, bool2);
        this.f9053p = j(map, "soundSource", String.class, null);
        this.F = e(map, "criticalAlerts", Boolean.class, bool);
        this.f9055r = e(map, "enableVibration", Boolean.class, bool2);
        this.f9056s = B(map, "vibrationPattern", long[].class, null);
        this.f9058u = h(map, "ledColor", Integer.class, -1);
        this.f9057t = e(map, "enableLights", Boolean.class, bool2);
        this.f9059v = h(map, "ledOnMs", Integer.class, 300);
        this.f9060w = h(map, "ledOffMs", Integer.class, 700);
        this.f9051n = w(map, "importance", me.carda.awesome_notifications.core.enumerators.i.class, me.carda.awesome_notifications.core.enumerators.i.Default);
        this.f9062y = u(map, "groupSort", me.carda.awesome_notifications.core.enumerators.f.class, me.carda.awesome_notifications.core.enumerators.f.Desc);
        this.f9063z = t(map, "groupAlertBehavior", me.carda.awesome_notifications.core.enumerators.e.class, me.carda.awesome_notifications.core.enumerators.e.All);
        this.G = z(map, "defaultPrivacy", n.class, n.Private);
        this.f9054q = p(map, "defaultRingtoneType", me.carda.awesome_notifications.core.enumerators.b.class, me.carda.awesome_notifications.core.enumerators.b.Notification);
        this.f9061x = j(map, "groupKey", String.class, null);
        this.D = e(map, "locked", Boolean.class, bool);
        this.E = e(map, "onlyAlertOnce", Boolean.class, bool);
        return this;
    }

    public String U(Context context, boolean z9) {
        W(context);
        if (z9) {
            return this.f9014f.a(O());
        }
        f clone = clone();
        clone.f9047j = "";
        clone.f9048k = "";
        clone.f9061x = null;
        String O = clone.O();
        return this.f9046i + "_" + this.f9014f.a(O);
    }

    public boolean V() {
        me.carda.awesome_notifications.core.enumerators.i iVar = this.f9051n;
        return (iVar == null || iVar == me.carda.awesome_notifications.core.enumerators.i.None) ? false : true;
    }

    public void W(Context context) {
        if (this.A == null && this.B != null && k9.b.k().b(this.B) == me.carda.awesome_notifications.core.enumerators.g.Resource) {
            int j10 = k9.b.k().j(context, this.B);
            this.A = j10 > 0 ? Integer.valueOf(j10) : null;
        }
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return k9.e.d(fVar.A, this.A) && k9.e.d(fVar.C, this.C) && k9.e.d(fVar.f9046i, this.f9046i) && k9.e.d(fVar.f9047j, this.f9047j) && k9.e.d(fVar.f9048k, this.f9048k) && k9.e.d(fVar.f9049l, this.f9049l) && k9.e.d(fVar.f9051n, this.f9051n) && k9.e.d(fVar.f9052o, this.f9052o) && k9.e.d(fVar.f9053p, this.f9053p) && k9.e.d(fVar.f9055r, this.f9055r) && k9.e.d(fVar.f9056s, this.f9056s) && k9.e.d(fVar.f9057t, this.f9057t) && k9.e.d(fVar.f9058u, this.f9058u) && k9.e.d(fVar.f9059v, this.f9059v) && k9.e.d(fVar.f9060w, this.f9060w) && k9.e.d(fVar.f9061x, this.f9061x) && k9.e.d(fVar.D, this.D) && k9.e.d(fVar.F, this.F) && k9.e.d(fVar.E, this.E) && k9.e.d(fVar.G, this.G) && k9.e.d(fVar.f9054q, this.f9054q) && k9.e.d(fVar.f9062y, this.f9062y) && k9.e.d(fVar.f9063z, this.f9063z);
        }
        return false;
    }
}
