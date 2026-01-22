package g9;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: i  reason: collision with root package name */
    public String f9022i;

    /* renamed from: j  reason: collision with root package name */
    public String f9023j;

    /* renamed from: k  reason: collision with root package name */
    public String f9024k;

    /* renamed from: l  reason: collision with root package name */
    public Integer f9025l;

    /* renamed from: m  reason: collision with root package name */
    public Boolean f9026m;

    /* renamed from: n  reason: collision with root package name */
    public Boolean f9027n;

    /* renamed from: o  reason: collision with root package name */
    public Boolean f9028o;

    /* renamed from: p  reason: collision with root package name */
    public Boolean f9029p;

    /* renamed from: q  reason: collision with root package name */
    public Boolean f9030q;

    /* renamed from: r  reason: collision with root package name */
    public Boolean f9031r;

    /* renamed from: s  reason: collision with root package name */
    public me.carda.awesome_notifications.core.enumerators.a f9032s;

    public c() {
        Boolean bool = Boolean.FALSE;
        this.f9027n = bool;
        this.f9028o = bool;
        this.f9029p = Boolean.TRUE;
        this.f9030q = bool;
        this.f9031r = bool;
    }

    private void R() {
        if (this.f9032s == me.carda.awesome_notifications.core.enumerators.a.InputField) {
            e9.a.a("AwesomeNotifications", "InputField is deprecated. Please use requireInputText instead.");
            this.f9032s = me.carda.awesome_notifications.core.enumerators.a.SilentAction;
            this.f9027n = Boolean.TRUE;
        }
    }

    private void U(Map<String, Object> map) {
        if (map.containsKey("autoCancel")) {
            e9.a.e("AwesomeNotifications", "autoCancel is deprecated. Please use autoDismissible instead.");
            this.f9029p = e(map, "autoCancel", Boolean.class, Boolean.TRUE);
        }
        if (map.containsKey("buttonType")) {
            e9.a.e("AwesomeNotifications", "buttonType is deprecated. Please use actionType instead.");
            this.f9032s = n(map, "buttonType", me.carda.awesome_notifications.core.enumerators.a.class, me.carda.awesome_notifications.core.enumerators.a.Default);
        }
        R();
    }

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.a
    public Map<String, Object> P() {
        HashMap hashMap = new HashMap();
        G("key", hashMap, this.f9022i);
        G("key", hashMap, this.f9022i);
        G("icon", hashMap, this.f9023j);
        G("label", hashMap, this.f9024k);
        G("color", hashMap, this.f9025l);
        G("actionType", hashMap, this.f9032s);
        G("enabled", hashMap, this.f9026m);
        G("requireInputText", hashMap, this.f9027n);
        G("autoDismissible", hashMap, this.f9029p);
        G("showInCompactView", hashMap, this.f9030q);
        G("isDangerousOption", hashMap, this.f9031r);
        G("isAuthenticationRequired", hashMap, this.f9028o);
        return hashMap;
    }

    @Override // g9.a
    public void Q(Context context) {
        if (this.f9014f.e(this.f9022i).booleanValue()) {
            throw b9.b.e().c("NotificationButtonModel", "MISSING_ARGUMENTS", "Button key is required", "arguments.invalid.button.actionKey");
        }
        if (this.f9014f.e(this.f9024k).booleanValue()) {
            throw b9.b.e().c("NotificationButtonModel", "MISSING_ARGUMENTS", "Button label is required", "arguments.invalid.button.label");
        }
    }

    @Override // g9.a
    /* renamed from: S */
    public c c(String str) {
        return (c) super.M(str);
    }

    @Override // g9.a
    /* renamed from: T */
    public c d(Map<String, Object> map) {
        U(map);
        this.f9022i = j(map, "key", String.class, null);
        this.f9023j = j(map, "icon", String.class, null);
        this.f9024k = j(map, "label", String.class, null);
        this.f9025l = h(map, "color", Integer.class, null);
        this.f9032s = n(map, "actionType", me.carda.awesome_notifications.core.enumerators.a.class, me.carda.awesome_notifications.core.enumerators.a.Default);
        Boolean bool = Boolean.TRUE;
        this.f9026m = e(map, "enabled", Boolean.class, bool);
        Boolean bool2 = Boolean.FALSE;
        this.f9027n = e(map, "requireInputText", Boolean.class, bool2);
        this.f9031r = e(map, "isDangerousOption", Boolean.class, bool2);
        this.f9029p = e(map, "autoDismissible", Boolean.class, bool);
        this.f9030q = e(map, "showInCompactView", Boolean.class, bool2);
        this.f9028o = e(map, "isAuthenticationRequired", Boolean.class, bool2);
        return this;
    }
}
